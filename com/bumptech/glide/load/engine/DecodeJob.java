package com.bumptech.glide.load.engine;

import android.os.Build.VERSION;
import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.GlideTrace;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class DecodeJob<R> implements DataFetcherGenerator.FetcherReadyCallback, Runnable, Comparable<DecodeJob<?>>, FactoryPools.Poolable {
   private static final String TAG = "DecodeJob";
   private DecodeJob.Callback<R> callback;
   private Key currentAttemptingKey;
   private Object currentData;
   private DataSource currentDataSource;
   private DataFetcher<?> currentFetcher;
   private volatile DataFetcherGenerator currentGenerator;
   private Key currentSourceKey;
   private Thread currentThread;
   private final DecodeHelper<R> decodeHelper = new DecodeHelper<>();
   private final DecodeJob.DeferredEncodeManager<?> deferredEncodeManager;
   private final DecodeJob.DiskCacheProvider diskCacheProvider;
   private DiskCacheStrategy diskCacheStrategy;
   private GlideContext glideContext;
   private int height;
   private volatile boolean isCallbackNotified;
   private volatile boolean isCancelled;
   private boolean isLoadingFromAlternateCacheKey;
   private EngineKey loadKey;
   private Object model;
   private boolean onlyRetrieveFromCache;
   private Options options;
   private int order;
   private final Pools.Pool<DecodeJob<?>> pool;
   private Priority priority;
   private final DecodeJob.ReleaseManager releaseManager;
   private DecodeJob.RunReason runReason;
   private Key signature;
   private DecodeJob.Stage stage;
   private long startFetchTime;
   private final StateVerifier stateVerifier;
   private final List<Throwable> throwables = new ArrayList<>();
   private int width;

   DecodeJob(DecodeJob.DiskCacheProvider var1, Pools.Pool<DecodeJob<?>> var2) {
      this.stateVerifier = StateVerifier.newInstance();
      this.deferredEncodeManager = new DecodeJob.DeferredEncodeManager();
      this.releaseManager = new DecodeJob.ReleaseManager();
      this.diskCacheProvider = var1;
      this.pool = var2;
   }

   private <Data> Resource<R> decodeFromData(DataFetcher<?> var1, Data var2, DataSource var3) throws GlideException {
      if (var2 == null) {
         var1.cleanup();
         return null;
      } else {
         try {
            long var4 = LogTime.getLogTime();
            var2 = this.decodeFromFetcher(var2, var3);
            if (Log.isLoggable("DecodeJob", 2)) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Decoded result ");
               var9.append(var2);
               this.logWithTimeAndKey(var9.toString(), var4);
            }
         } finally {
            var1.cleanup();
         }

         return var2;
      }
   }

   private <Data> Resource<R> decodeFromFetcher(Data var1, DataSource var2) throws GlideException {
      return this.runLoadPath(var1, var2, this.decodeHelper.getLoadPath((Class<Object>)var1.getClass()));
   }

   private void decodeFromRetrievedData() {
      if (Log.isLoggable("DecodeJob", 2)) {
         long var1 = this.startFetchTime;
         StringBuilder var3 = new StringBuilder();
         var3.append("data: ");
         var3.append(this.currentData);
         var3.append(", cache key: ");
         var3.append(this.currentSourceKey);
         var3.append(", fetcher: ");
         var3.append(this.currentFetcher);
         this.logWithTimeAndKey("Retrieved data", var1, var3.toString());
      }

      Resource var6 = null;

      label20: {
         Resource var4;
         try {
            var4 = this.decodeFromData(this.currentFetcher, this.currentData, this.currentDataSource);
         } catch (GlideException var5) {
            var5.setLoggingDetails(this.currentAttemptingKey, this.currentDataSource);
            this.throwables.add(var5);
            break label20;
         }

         var6 = var4;
      }

      if (var6 != null) {
         this.notifyEncodeAndRelease(var6, this.currentDataSource, this.isLoadingFromAlternateCacheKey);
      } else {
         this.runGenerators();
      }
   }

   private DataFetcherGenerator getNextGenerator() {
      int var1 = <unrepresentable>.$SwitchMap$com$bumptech$glide$load$engine$DecodeJob$Stage[this.stage.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 == 4) {
                  return null;
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Unrecognized stage: ");
                  var2.append(this.stage);
                  throw new IllegalStateException(var2.toString());
               }
            } else {
               return new SourceGenerator(this.decodeHelper, this);
            }
         } else {
            return new DataCacheGenerator(this.decodeHelper, this);
         }
      } else {
         return new ResourceCacheGenerator(this.decodeHelper, this);
      }
   }

   private DecodeJob.Stage getNextStage(DecodeJob.Stage var1) {
      int var2 = <unrepresentable>.$SwitchMap$com$bumptech$glide$load$engine$DecodeJob$Stage[var1.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3 || var2 == 4) {
               return DecodeJob.Stage.FINISHED;
            } else if (var2 == 5) {
               if (this.diskCacheStrategy.decodeCachedResource()) {
                  var1 = DecodeJob.Stage.RESOURCE_CACHE;
               } else {
                  var1 = this.getNextStage(DecodeJob.Stage.RESOURCE_CACHE);
               }

               return var1;
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("Unrecognized stage: ");
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            }
         } else {
            if (this.onlyRetrieveFromCache) {
               var1 = DecodeJob.Stage.FINISHED;
            } else {
               var1 = DecodeJob.Stage.SOURCE;
            }

            return var1;
         }
      } else {
         if (this.diskCacheStrategy.decodeCachedData()) {
            var1 = DecodeJob.Stage.DATA_CACHE;
         } else {
            var1 = this.getNextStage(DecodeJob.Stage.DATA_CACHE);
         }

         return var1;
      }
   }

   private Options getOptionsWithHardwareConfig(DataSource var1) {
      Options var3 = this.options;
      if (VERSION.SDK_INT < 26) {
         return var3;
      } else {
         boolean var2;
         if (var1 != DataSource.RESOURCE_DISK_CACHE && !this.decodeHelper.isScaleOnlyOrNoTransform()) {
            var2 = false;
         } else {
            var2 = true;
         }

         Boolean var4 = var3.get(Downsampler.ALLOW_HARDWARE_CONFIG);
         if (var4 == null || var4 && !var2) {
            Options var5 = new Options();
            var5.putAll(this.options);
            var5.set(Downsampler.ALLOW_HARDWARE_CONFIG, var2);
            return var5;
         } else {
            return var3;
         }
      }
   }

   private int getPriority() {
      return this.priority.ordinal();
   }

   private void logWithTimeAndKey(String var1, long var2) {
      this.logWithTimeAndKey(var1, var2, null);
   }

   private void logWithTimeAndKey(String var1, long var2, String var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(" in ");
      var5.append(LogTime.getElapsedMillis(var2));
      var5.append(", load key: ");
      var5.append(this.loadKey);
      if (var4 != null) {
         StringBuilder var6 = new StringBuilder();
         var6.append(", ");
         var6.append(var4);
         var1 = var6.toString();
      } else {
         var1 = "";
      }

      var5.append(var1);
      var5.append(", thread: ");
      var5.append(Thread.currentThread().getName());
      Log.v("DecodeJob", var5.toString());
   }

   private void notifyComplete(Resource<R> var1, DataSource var2, boolean var3) {
      this.setNotifiedOrThrow();
      this.callback.onResourceReady(var1, var2, var3);
   }

   private void notifyEncodeAndRelease(Resource<R> var1, DataSource var2, boolean var3) {
      if (var1 instanceof Initializable) {
         ((Initializable)var1).initialize();
      }

      Object var4 = null;
      Object var5 = var1;
      if (this.deferredEncodeManager.hasResourceToEncode()) {
         var5 = LockedResource.obtain(var1);
         var4 = var5;
      }

      this.notifyComplete((Resource<R>)var5, var2, var3);
      this.stage = DecodeJob.Stage.ENCODE;

      try {
         if (this.deferredEncodeManager.hasResourceToEncode()) {
            this.deferredEncodeManager.encode(this.diskCacheProvider, this.options);
         }
      } finally {
         if (var4 != null) {
            ((LockedResource)var4).unlock();
         }
      }

      this.onEncodeComplete();
   }

   private void notifyFailed() {
      this.setNotifiedOrThrow();
      GlideException var1 = new GlideException("Failed to load resource", new ArrayList<>(this.throwables));
      this.callback.onLoadFailed(var1);
      this.onLoadFailed();
   }

   private void onEncodeComplete() {
      if (this.releaseManager.onEncodeComplete()) {
         this.releaseInternal();
      }
   }

   private void onLoadFailed() {
      if (this.releaseManager.onFailed()) {
         this.releaseInternal();
      }
   }

   private void releaseInternal() {
      this.releaseManager.reset();
      this.deferredEncodeManager.clear();
      this.decodeHelper.clear();
      this.isCallbackNotified = false;
      this.glideContext = null;
      this.signature = null;
      this.options = null;
      this.priority = null;
      this.loadKey = null;
      this.callback = null;
      this.stage = null;
      this.currentGenerator = null;
      this.currentThread = null;
      this.currentSourceKey = null;
      this.currentData = null;
      this.currentDataSource = null;
      this.currentFetcher = null;
      this.startFetchTime = 0L;
      this.isCancelled = false;
      this.model = null;
      this.throwables.clear();
      this.pool.release(this);
   }

   private void runGenerators() {
      this.currentThread = Thread.currentThread();
      this.startFetchTime = LogTime.getLogTime();
      boolean var1 = false;

      boolean var2;
      while (true) {
         var2 = var1;
         if (this.isCancelled) {
            break;
         }

         var2 = var1;
         if (this.currentGenerator == null) {
            break;
         }

         var1 = this.currentGenerator.startNext();
         var2 = var1;
         if (var1) {
            break;
         }

         this.stage = this.getNextStage(this.stage);
         this.currentGenerator = this.getNextGenerator();
         if (this.stage == DecodeJob.Stage.SOURCE) {
            this.reschedule();
            return;
         }
      }

      if ((this.stage == DecodeJob.Stage.FINISHED || this.isCancelled) && !var2) {
         this.notifyFailed();
      }
   }

   private <Data, ResourceType> Resource<R> runLoadPath(Data var1, DataSource var2, LoadPath<Data, ResourceType, R> var3) throws GlideException {
      Options var6 = this.getOptionsWithHardwareConfig(var2);
      var1 = this.glideContext.getRegistry().getRewinder(var1);

      try {
         int var4 = this.width;
         int var5 = this.height;
         DecodeJob.DecodeCallback var7 = new DecodeJob.DecodeCallback(this, var2);
         var11 = var3.load(var1, var6, var4, var5, var7);
      } finally {
         var1.cleanup();
      }

      return var11;
   }

   private void runWrapped() {
      int var1 = <unrepresentable>.$SwitchMap$com$bumptech$glide$load$engine$DecodeJob$RunReason[this.runReason.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unrecognized run reason: ");
               var2.append(this.runReason);
               throw new IllegalStateException(var2.toString());
            }

            this.decodeFromRetrievedData();
         } else {
            this.runGenerators();
         }
      } else {
         this.stage = this.getNextStage(DecodeJob.Stage.INITIALIZE);
         this.currentGenerator = this.getNextGenerator();
         this.runGenerators();
      }
   }

   private void setNotifiedOrThrow() {
      this.stateVerifier.throwIfRecycled();
      if (this.isCallbackNotified) {
         Throwable var1;
         if (this.throwables.isEmpty()) {
            var1 = null;
         } else {
            List var2 = this.throwables;
            var1 = (Throwable)var2.get(var2.size() - 1);
         }

         throw new IllegalStateException("Already notified", var1);
      } else {
         this.isCallbackNotified = true;
      }
   }

   public void cancel() {
      this.isCancelled = true;
      DataFetcherGenerator var1 = this.currentGenerator;
      if (var1 != null) {
         var1.cancel();
      }
   }

   public int compareTo(DecodeJob<?> var1) {
      int var3 = this.getPriority() - var1.getPriority();
      int var2 = var3;
      if (var3 == 0) {
         var2 = this.order - var1.order;
      }

      return var2;
   }

   @Override
   public StateVerifier getVerifier() {
      return this.stateVerifier;
   }

   DecodeJob<R> init(
      GlideContext var1,
      Object var2,
      EngineKey var3,
      Key var4,
      int var5,
      int var6,
      Class<?> var7,
      Class<R> var8,
      Priority var9,
      DiskCacheStrategy var10,
      Map<Class<?>, Transformation<?>> var11,
      boolean var12,
      boolean var13,
      boolean var14,
      Options var15,
      DecodeJob.Callback<R> var16,
      int var17
   ) {
      this.decodeHelper.init(var1, var2, var4, var5, var6, var10, var7, var8, var9, var15, var11, var12, var13, this.diskCacheProvider);
      this.glideContext = var1;
      this.signature = var4;
      this.priority = var9;
      this.loadKey = var3;
      this.width = var5;
      this.height = var6;
      this.diskCacheStrategy = var10;
      this.onlyRetrieveFromCache = var14;
      this.options = var15;
      this.callback = var16;
      this.order = var17;
      this.runReason = DecodeJob.RunReason.INITIALIZE;
      this.model = var2;
      return this;
   }

   @Override
   public void onDataFetcherFailed(Key var1, Exception var2, DataFetcher<?> var3, DataSource var4) {
      var3.cleanup();
      GlideException var5 = new GlideException("Fetching data failed", var2);
      var5.setLoggingDetails(var1, var4, var3.getDataClass());
      this.throwables.add(var5);
      if (Thread.currentThread() != this.currentThread) {
         this.runReason = DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE;
         this.callback.reschedule(this);
      } else {
         this.runGenerators();
      }
   }

   @Override
   public void onDataFetcherReady(Key var1, Object var2, DataFetcher<?> var3, DataSource var4, Key var5) {
      this.currentSourceKey = var1;
      this.currentData = var2;
      this.currentFetcher = var3;
      this.currentDataSource = var4;
      this.currentAttemptingKey = var5;
      var2 = this.decodeHelper.getCacheKeys();
      boolean var6 = false;
      if (var1 != var2.get(0)) {
         var6 = true;
      }

      this.isLoadingFromAlternateCacheKey = var6;
      if (Thread.currentThread() != this.currentThread) {
         this.runReason = DecodeJob.RunReason.DECODE_DATA;
         this.callback.reschedule(this);
      } else {
         GlideTrace.beginSection("DecodeJob.decodeFromRetrievedData");

         try {
            this.decodeFromRetrievedData();
         } finally {
            GlideTrace.endSection();
         }
      }
   }

   <Z> Resource<Z> onResourceDecoded(DataSource var1, Resource<Z> var2) {
      Class var9 = var2.get().getClass();
      DataSource var5 = DataSource.RESOURCE_DISK_CACHE;
      Object var8 = null;
      Transformation var6;
      Resource var13;
      if (var1 != var5) {
         var6 = this.decodeHelper.getTransformation(var9);
         var13 = var6.transform(this.glideContext, var2, this.width, this.height);
      } else {
         var13 = var2;
         var6 = null;
      }

      if (!var2.equals(var13)) {
         var2.recycle();
      }

      EncodeStrategy var7;
      ResourceEncoder var12;
      if (this.decodeHelper.isResourceEncoderAvailable(var13)) {
         var12 = this.decodeHelper.getResultEncoder(var13);
         var7 = var12.getEncodeStrategy(this.options);
      } else {
         var7 = EncodeStrategy.NONE;
         var12 = (ResourceEncoder)var8;
      }

      boolean var4 = this.decodeHelper.isSourceKey(this.currentSourceKey);
      var8 = var13;
      if (this.diskCacheStrategy.isResourceCacheable(var4 ^ true, var1, var7)) {
         if (var12 == null) {
            throw new Registry.NoResultEncoderAvailableException(var13.get().getClass());
         }

         int var3 = <unrepresentable>.$SwitchMap$com$bumptech$glide$load$EncodeStrategy[var7.ordinal()];
         Object var10;
         if (var3 != 1) {
            if (var3 != 2) {
               var10 = new StringBuilder();
               var10.append("Unknown strategy: ");
               var10.append(var7);
               throw new IllegalArgumentException(var10.toString());
            }

            var10 = new ResourceCacheKey(
               this.decodeHelper.getArrayPool(), this.currentSourceKey, this.signature, this.width, this.height, var6, var9, this.options
            );
         } else {
            var10 = new DataCacheKey(this.currentSourceKey, this.signature);
         }

         var8 = LockedResource.obtain(var13);
         this.deferredEncodeManager.init(var10, var12, (LockedResource)var8);
      }

      return (Resource<Z>)var8;
   }

   void release(boolean var1) {
      if (this.releaseManager.release(var1)) {
         this.releaseInternal();
      }
   }

   @Override
   public void reschedule() {
      this.runReason = DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE;
      this.callback.reschedule(this);
   }

   @Override
   public void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc_w "DecodeJob#run(model=%s)"
      // 03: aload 0
      // 04: getfield com/bumptech/glide/load/engine/DecodeJob.model Ljava/lang/Object;
      // 07: invokestatic com/bumptech/glide/util/pool/GlideTrace.beginSectionFormat (Ljava/lang/String;Ljava/lang/Object;)V
      // 0a: aload 0
      // 0b: getfield com/bumptech/glide/load/engine/DecodeJob.currentFetcher Lcom/bumptech/glide/load/data/DataFetcher;
      // 0e: astore 1
      // 0f: aload 0
      // 10: getfield com/bumptech/glide/load/engine/DecodeJob.isCancelled Z
      // 13: ifeq 28
      // 16: aload 0
      // 17: invokespecial com/bumptech/glide/load/engine/DecodeJob.notifyFailed ()V
      // 1a: aload 1
      // 1b: ifnull 24
      // 1e: aload 1
      // 1f: invokeinterface com/bumptech/glide/load/data/DataFetcher.cleanup ()V 1
      // 24: invokestatic com/bumptech/glide/util/pool/GlideTrace.endSection ()V
      // 27: return
      // 28: aload 0
      // 29: invokespecial com/bumptech/glide/load/engine/DecodeJob.runWrapped ()V
      // 2c: aload 1
      // 2d: ifnull 36
      // 30: aload 1
      // 31: invokeinterface com/bumptech/glide/load/data/DataFetcher.cleanup ()V 1
      // 36: invokestatic com/bumptech/glide/util/pool/GlideTrace.endSection ()V
      // 39: return
      // 3a: astore 2
      // 3b: ldc "DecodeJob"
      // 3d: bipush 3
      // 3e: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // 41: ifeq 79
      // 44: new java/lang/StringBuilder
      // 47: astore 3
      // 48: aload 3
      // 49: invokespecial java/lang/StringBuilder.<init> ()V
      // 4c: aload 3
      // 4d: ldc_w "DecodeJob threw unexpectedly, isCancelled: "
      // 50: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 53: pop
      // 54: aload 3
      // 55: aload 0
      // 56: getfield com/bumptech/glide/load/engine/DecodeJob.isCancelled Z
      // 59: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 5c: pop
      // 5d: aload 3
      // 5e: ldc_w ", stage: "
      // 61: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 64: pop
      // 65: aload 3
      // 66: aload 0
      // 67: getfield com/bumptech/glide/load/engine/DecodeJob.stage Lcom/bumptech/glide/load/engine/DecodeJob$Stage;
      // 6a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 6d: pop
      // 6e: ldc "DecodeJob"
      // 70: aload 3
      // 71: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 74: aload 2
      // 75: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 78: pop
      // 79: aload 0
      // 7a: getfield com/bumptech/glide/load/engine/DecodeJob.stage Lcom/bumptech/glide/load/engine/DecodeJob$Stage;
      // 7d: getstatic com/bumptech/glide/load/engine/DecodeJob$Stage.ENCODE Lcom/bumptech/glide/load/engine/DecodeJob$Stage;
      // 80: if_acmpeq 92
      // 83: aload 0
      // 84: getfield com/bumptech/glide/load/engine/DecodeJob.throwables Ljava/util/List;
      // 87: aload 2
      // 88: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 8d: pop
      // 8e: aload 0
      // 8f: invokespecial com/bumptech/glide/load/engine/DecodeJob.notifyFailed ()V
      // 92: aload 0
      // 93: getfield com/bumptech/glide/load/engine/DecodeJob.isCancelled Z
      // 96: ifne 9b
      // 99: aload 2
      // 9a: athrow
      // 9b: aload 2
      // 9c: athrow
      // 9d: astore 2
      // 9e: aload 2
      // 9f: athrow
      // a0: astore 2
      // a1: aload 1
      // a2: ifnull ab
      // a5: aload 1
      // a6: invokeinterface com/bumptech/glide/load/data/DataFetcher.cleanup ()V 1
      // ab: invokestatic com/bumptech/glide/util/pool/GlideTrace.endSection ()V
      // ae: aload 2
      // af: athrow
   }

   boolean willDecodeFromCache() {
      DecodeJob.Stage var2 = this.getNextStage(DecodeJob.Stage.INITIALIZE);
      boolean var1;
      if (var2 != DecodeJob.Stage.RESOURCE_CACHE && var2 != DecodeJob.Stage.DATA_CACHE) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   interface Callback<R> {
      void onLoadFailed(GlideException var1);

      void onResourceReady(Resource<R> var1, DataSource var2, boolean var3);

      void reschedule(DecodeJob<?> var1);
   }

   private final class DecodeCallback<Z> implements DecodePath.DecodeCallback<Z> {
      private final DataSource dataSource;
      final DecodeJob this$0;

      DecodeCallback(DecodeJob var1, DataSource var2) {
         this.this$0 = var1;
         this.dataSource = var2;
      }

      @Override
      public Resource<Z> onResourceDecoded(Resource<Z> var1) {
         return this.this$0.onResourceDecoded(this.dataSource, var1);
      }
   }

   private static class DeferredEncodeManager<Z> {
      private ResourceEncoder<Z> encoder;
      private Key key;
      private LockedResource<Z> toEncode;

      DeferredEncodeManager() {
      }

      void clear() {
         this.key = null;
         this.encoder = null;
         this.toEncode = null;
      }

      void encode(DecodeJob.DiskCacheProvider var1, Options var2) {
         GlideTrace.beginSection("DecodeJob.encode");

         try {
            DiskCache var7 = var1.getDiskCache();
            Key var4 = this.key;
            DataCacheWriter var3 = new DataCacheWriter<>(this.encoder, this.toEncode, var2);
            var7.put(var4, var3);
         } finally {
            this.toEncode.unlock();
            GlideTrace.endSection();
         }
      }

      boolean hasResourceToEncode() {
         boolean var1;
         if (this.toEncode != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      <X> void init(Key var1, ResourceEncoder<X> var2, LockedResource<X> var3) {
         this.key = var1;
         this.encoder = var2;
         this.toEncode = var3;
      }
   }

   interface DiskCacheProvider {
      DiskCache getDiskCache();
   }

   private static class ReleaseManager {
      private boolean isEncodeComplete;
      private boolean isFailed;
      private boolean isReleased;

      ReleaseManager() {
      }

      private boolean isComplete(boolean var1) {
         if ((this.isFailed || var1 || this.isEncodeComplete) && this.isReleased) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean onEncodeComplete() {
         synchronized (this){} // $VF: monitorenter 

         boolean var1;
         try {
            this.isEncodeComplete = true;
            var1 = this.isComplete(false);
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean onFailed() {
         synchronized (this){} // $VF: monitorenter 

         boolean var1;
         try {
            this.isFailed = true;
            var1 = this.isComplete(false);
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean release(boolean var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.isReleased = true;
            var1 = this.isComplete(var1);
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void reset() {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.isEncodeComplete = false;
            this.isReleased = false;
            this.isFailed = false;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   private static enum RunReason {
      DECODE_DATA,
      INITIALIZE,
      SWITCH_TO_SOURCE_SERVICE;
      private static final DecodeJob.RunReason[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         DecodeJob.RunReason var1 = new DecodeJob.RunReason();
         INITIALIZE = var1;
         DecodeJob.RunReason var2 = new DecodeJob.RunReason();
         SWITCH_TO_SOURCE_SERVICE = var2;
         DecodeJob.RunReason var0 = new DecodeJob.RunReason();
         DECODE_DATA = var0;
         $VALUES = new DecodeJob.RunReason[]{var1, var2, var0};
      }
   }

   private static enum Stage {
      DATA_CACHE,
      ENCODE,
      FINISHED,
      INITIALIZE,
      RESOURCE_CACHE,
      SOURCE;
      private static final DecodeJob.Stage[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         DecodeJob.Stage var5 = new DecodeJob.Stage();
         INITIALIZE = var5;
         DecodeJob.Stage var4 = new DecodeJob.Stage();
         RESOURCE_CACHE = var4;
         DecodeJob.Stage var0 = new DecodeJob.Stage();
         DATA_CACHE = var0;
         DecodeJob.Stage var3 = new DecodeJob.Stage();
         SOURCE = var3;
         DecodeJob.Stage var2 = new DecodeJob.Stage();
         ENCODE = var2;
         DecodeJob.Stage var1 = new DecodeJob.Stage();
         FINISHED = var1;
         $VALUES = new DecodeJob.Stage[]{var5, var4, var0, var3, var2, var1};
      }
   }
}
