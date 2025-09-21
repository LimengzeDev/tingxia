package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.DiskCacheAdapter;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.Map;
import java.util.concurrent.Executor;

public class Engine implements EngineJobListener, MemoryCache.ResourceRemovedListener, EngineResource.ResourceListener {
   private static final int JOB_POOL_SIZE = 150;
   private static final String TAG = "Engine";
   private static final boolean VERBOSE_IS_LOGGABLE = Log.isLoggable("Engine", 2);
   private final ActiveResources activeResources;
   private final MemoryCache cache;
   private final Engine.DecodeJobFactory decodeJobFactory;
   private final Engine.LazyDiskCacheProvider diskCacheProvider;
   private final Engine.EngineJobFactory engineJobFactory;
   private final Jobs jobs;
   private final EngineKeyFactory keyFactory;
   private final ResourceRecycler resourceRecycler;

   Engine(
      MemoryCache var1,
      DiskCache.Factory var2,
      GlideExecutor var3,
      GlideExecutor var4,
      GlideExecutor var5,
      GlideExecutor var6,
      Jobs var7,
      EngineKeyFactory var8,
      ActiveResources var9,
      Engine.EngineJobFactory var10,
      Engine.DecodeJobFactory var11,
      ResourceRecycler var12,
      boolean var13
   ) {
      this.cache = var1;
      Engine.LazyDiskCacheProvider var14 = new Engine.LazyDiskCacheProvider(var2);
      this.diskCacheProvider = var14;
      if (var9 == null) {
         var9 = new ActiveResources(var13);
      }

      this.activeResources = var9;
      var9.setListener(this);
      EngineKeyFactory var15;
      if (var8 == null) {
         var15 = new EngineKeyFactory();
      } else {
         var15 = var8;
      }

      this.keyFactory = var15;
      Jobs var16;
      if (var7 == null) {
         var16 = new Jobs();
      } else {
         var16 = var7;
      }

      this.jobs = var16;
      if (var10 == null) {
         var10 = new Engine.EngineJobFactory(var3, var4, var5, var6, this, this);
      }

      this.engineJobFactory = var10;
      if (var11 == null) {
         var11 = new Engine.DecodeJobFactory(var14);
      }

      this.decodeJobFactory = var11;
      ResourceRecycler var17;
      if (var12 == null) {
         var17 = new ResourceRecycler();
      } else {
         var17 = var12;
      }

      this.resourceRecycler = var17;
      var1.setResourceRemovedListener(this);
   }

   public Engine(MemoryCache var1, DiskCache.Factory var2, GlideExecutor var3, GlideExecutor var4, GlideExecutor var5, GlideExecutor var6, boolean var7) {
      this(var1, var2, var3, var4, var5, var6, null, null, null, null, null, null, var7);
   }

   private EngineResource<?> getEngineResourceFromCache(Key var1) {
      Resource var2 = this.cache.remove(var1);
      EngineResource var3;
      if (var2 == null) {
         var3 = null;
      } else if (var2 instanceof EngineResource) {
         var3 = (EngineResource)var2;
      } else {
         var3 = new EngineResource(var2, true, true, var1, this);
      }

      return var3;
   }

   private EngineResource<?> loadFromActiveResources(Key var1) {
      EngineResource var2 = this.activeResources.get(var1);
      if (var2 != null) {
         var2.acquire();
      }

      return var2;
   }

   private EngineResource<?> loadFromCache(Key var1) {
      EngineResource var2 = this.getEngineResourceFromCache(var1);
      if (var2 != null) {
         var2.acquire();
         this.activeResources.activate(var1, var2);
      }

      return var2;
   }

   private EngineResource<?> loadFromMemory(EngineKey var1, boolean var2, long var3) {
      if (!var2) {
         return null;
      } else {
         EngineResource var5 = this.loadFromActiveResources(var1);
         if (var5 != null) {
            if (VERBOSE_IS_LOGGABLE) {
               logWithTimeAndKey("Loaded resource from active resources", var3, var1);
            }

            return var5;
         } else {
            var5 = this.loadFromCache(var1);
            if (var5 != null) {
               if (VERBOSE_IS_LOGGABLE) {
                  logWithTimeAndKey("Loaded resource from cache", var3, var1);
               }

               return var5;
            } else {
               return null;
            }
         }
      }
   }

   private static void logWithTimeAndKey(String var0, long var1, Key var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var0);
      var4.append(" in ");
      var4.append(LogTime.getElapsedMillis(var1));
      var4.append("ms, key: ");
      var4.append(var3);
      Log.v("Engine", var4.toString());
   }

   private <R> Engine.LoadStatus waitForExistingOrStartNewJob(
      GlideContext var1,
      Object var2,
      Key var3,
      int var4,
      int var5,
      Class<?> var6,
      Class<R> var7,
      Priority var8,
      DiskCacheStrategy var9,
      Map<Class<?>, Transformation<?>> var10,
      boolean var11,
      boolean var12,
      Options var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      ResourceCallback var18,
      Executor var19,
      EngineKey var20,
      long var21
   ) {
      EngineJob var23 = this.jobs.get(var20, var17);
      if (var23 != null) {
         var23.addCallback(var18, var19);
         if (VERBOSE_IS_LOGGABLE) {
            logWithTimeAndKey("Added to existing load", var21, var20);
         }

         return new Engine.LoadStatus(this, var18, var23);
      } else {
         var23 = this.engineJobFactory.build(var20, var14, var15, var16, var17);
         DecodeJob var24 = this.decodeJobFactory.build(var1, var2, var20, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var17, var13, var23);
         this.jobs.put(var20, var23);
         var23.addCallback(var18, var19);
         var23.start(var24);
         if (VERBOSE_IS_LOGGABLE) {
            logWithTimeAndKey("Started new load", var21, var20);
         }

         return new Engine.LoadStatus(this, var18, var23);
      }
   }

   public void clearDiskCache() {
      this.diskCacheProvider.getDiskCache().clear();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <R> Engine.LoadStatus load(
      GlideContext var1,
      Object var2,
      Key var3,
      int var4,
      int var5,
      Class<?> var6,
      Class<R> var7,
      Priority var8,
      DiskCacheStrategy var9,
      Map<Class<?>, Transformation<?>> var10,
      boolean var11,
      boolean var12,
      Options var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      ResourceCallback var18,
      Executor var19
   ) {
      long var20;
      if (VERBOSE_IS_LOGGABLE) {
         var20 = LogTime.getLogTime();
      } else {
         var20 = 0L;
      }

      EngineKey var23 = this.keyFactory.buildKey(var2, var3, var4, var5, var10, var6, var7, var13);
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label133: {
         EngineResource var22;
         try {
            var22 = this.loadFromMemory(var23, var14, var20);
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var10001 = false;
            break label133;
         }

         if (var22 == null) {
            label126:
            try {
               Engine.LoadStatus var44 = this.waitForExistingOrStartNewJob(
                  var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var23, var20
               );
               // $VF: monitorexit
               return var44;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var46 = false;
               break label126;
            }
         } else {
            label129: {
               try {
                  // $VF: monitorexit
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var47 = false;
                  break label129;
               }

               var18.onResourceReady(var22, DataSource.MEMORY_CACHE, false);
               return null;
            }
         }
      }

      while (true) {
         Throwable var45 = var10000;

         try {
            // $VF: monitorexit
            throw var45;
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var48 = false;
            continue;
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onEngineJobCancelled(EngineJob<?> var1, Key var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.jobs.removeIfCurrent(var2, var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onEngineJobComplete(EngineJob<?> var1, Key var2, EngineResource<?> var3) {
      label49: {
         Throwable var10000;
         label48: {
            synchronized (this){} // $VF: monitorenter 
            if (var3 != null) {
               try {
                  if (var3.isMemoryCacheable()) {
                     this.activeResources.activate(var2, var3);
                  }
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break label48;
               }
            }

            label44:
            try {
               this.jobs.removeIfCurrent(var2, var1);
               break label49;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label44;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
   }

   @Override
   public void onResourceReleased(Key var1, EngineResource<?> var2) {
      this.activeResources.deactivate(var1);
      if (var2.isMemoryCacheable()) {
         this.cache.put(var1, var2);
      } else {
         this.resourceRecycler.recycle(var2, false);
      }
   }

   @Override
   public void onResourceRemoved(Resource<?> var1) {
      this.resourceRecycler.recycle(var1, true);
   }

   public void release(Resource<?> var1) {
      if (var1 instanceof EngineResource) {
         ((EngineResource)var1).release();
      } else {
         throw new IllegalArgumentException("Cannot release anything but an EngineResource");
      }
   }

   public void shutdown() {
      this.engineJobFactory.shutdown();
      this.diskCacheProvider.clearDiskCacheIfCreated();
      this.activeResources.shutdown();
   }

   static class DecodeJobFactory {
      private int creationOrder;
      final DecodeJob.DiskCacheProvider diskCacheProvider;
      final Pools.Pool<DecodeJob<?>> pool = FactoryPools.threadSafe(150, new FactoryPools.Factory<DecodeJob<?>>(this) {
         final Engine.DecodeJobFactory this$0;

         {
            this.this$0 = var1;
         }

         public DecodeJob<?> create() {
            return new DecodeJob(this.this$0.diskCacheProvider, this.this$0.pool);
         }
      });

      DecodeJobFactory(DecodeJob.DiskCacheProvider var1) {
         this.diskCacheProvider = var1;
      }

      <R> DecodeJob<R> build(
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
         DecodeJob.Callback<R> var16
      ) {
         DecodeJob var18 = Preconditions.checkNotNull(this.pool.acquire());
         int var17 = this.creationOrder++;
         return var18.init(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      }
   }

   static class EngineJobFactory {
      final GlideExecutor animationExecutor;
      final GlideExecutor diskCacheExecutor;
      final EngineJobListener engineJobListener;
      final Pools.Pool<EngineJob<?>> pool = FactoryPools.threadSafe(
         150,
         new FactoryPools.Factory<EngineJob<?>>(this) {
            final Engine.EngineJobFactory this$0;

            {
               this.this$0 = var1;
            }

            public EngineJob<?> create() {
               return new EngineJob(
                  this.this$0.diskCacheExecutor,
                  this.this$0.sourceExecutor,
                  this.this$0.sourceUnlimitedExecutor,
                  this.this$0.animationExecutor,
                  this.this$0.engineJobListener,
                  this.this$0.resourceListener,
                  this.this$0.pool
               );
            }
         }
      );
      final EngineResource.ResourceListener resourceListener;
      final GlideExecutor sourceExecutor;
      final GlideExecutor sourceUnlimitedExecutor;

      EngineJobFactory(
         GlideExecutor var1, GlideExecutor var2, GlideExecutor var3, GlideExecutor var4, EngineJobListener var5, EngineResource.ResourceListener var6
      ) {
         this.diskCacheExecutor = var1;
         this.sourceExecutor = var2;
         this.sourceUnlimitedExecutor = var3;
         this.animationExecutor = var4;
         this.engineJobListener = var5;
         this.resourceListener = var6;
      }

      <R> EngineJob<R> build(Key var1, boolean var2, boolean var3, boolean var4, boolean var5) {
         return (EngineJob<R>)Preconditions.checkNotNull(this.pool.acquire()).init(var1, var2, var3, var4, var5);
      }

      void shutdown() {
         Executors.shutdownAndAwaitTermination(this.diskCacheExecutor);
         Executors.shutdownAndAwaitTermination(this.sourceExecutor);
         Executors.shutdownAndAwaitTermination(this.sourceUnlimitedExecutor);
         Executors.shutdownAndAwaitTermination(this.animationExecutor);
      }
   }

   private static class LazyDiskCacheProvider implements DecodeJob.DiskCacheProvider {
      private volatile DiskCache diskCache;
      private final DiskCache.Factory factory;

      LazyDiskCacheProvider(DiskCache.Factory var1) {
         this.factory = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void clearDiskCacheIfCreated() {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label60: {
            DiskCache var1;
            try {
               var1 = this.diskCache;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label60;
            }

            if (var1 == null) {
               // $VF: monitorexit
               return;
            }

            try {
               this.diskCache.clear();
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var9 = false;
               break label60;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public DiskCache getDiskCache() {
         if (this.diskCache == null) {
            synchronized (this){} // $VF: monitorenter 

            Throwable var10000;
            label166: {
               try {
                  if (this.diskCache == null) {
                     this.diskCache = this.factory.build();
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var10001 = false;
                  break label166;
               }

               try {
                  if (this.diskCache == null) {
                     DiskCacheAdapter var1 = new DiskCacheAdapter();
                     this.diskCache = var1;
                  }
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var23 = false;
                  break label166;
               }

               label154:
               try {
                  // $VF: monitorexit
                  return this.diskCache;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var24 = false;
                  break label154;
               }
            }

            while (true) {
               Throwable var22 = var10000;

               try {
                  // $VF: monitorexit
                  throw var22;
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var25 = false;
                  continue;
               }
            }
         } else {
            return this.diskCache;
         }
      }
   }

   public class LoadStatus {
      private final ResourceCallback cb;
      private final EngineJob<?> engineJob;
      final Engine this$0;

      LoadStatus(ResourceCallback var1, EngineJob<?> var2, EngineJob var3) {
         this.this$0 = var1;
         this.cb = var2;
         this.engineJob = var3;
      }

      public void cancel() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/bumptech/glide/load/engine/Engine$LoadStatus.this$0 Lcom/bumptech/glide/load/engine/Engine;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield com/bumptech/glide/load/engine/Engine$LoadStatus.engineJob Lcom/bumptech/glide/load/engine/EngineJob;
         // 0b: aload 0
         // 0c: getfield com/bumptech/glide/load/engine/Engine$LoadStatus.cb Lcom/bumptech/glide/request/ResourceCallback;
         // 0f: invokevirtual com/bumptech/glide/load/engine/EngineJob.removeCallback (Lcom/bumptech/glide/request/ResourceCallback;)V
         // 12: aload 1
         // 13: monitorexit
         // 14: return
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }
   }
}
