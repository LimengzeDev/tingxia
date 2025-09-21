package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSource$Factory;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DummyDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.PriorityDataSource;
import com.google.android.exoplayer2.upstream.TeeDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class CacheDataSource implements DataSource {
   public static final int CACHE_IGNORED_REASON_ERROR = 0;
   public static final int CACHE_IGNORED_REASON_UNSET_LENGTH = 1;
   private static final int CACHE_NOT_IGNORED = -1;
   public static final int FLAG_BLOCK_ON_CACHE = 1;
   public static final int FLAG_IGNORE_CACHE_FOR_UNSET_LENGTH_REQUESTS = 4;
   public static final int FLAG_IGNORE_CACHE_ON_ERROR = 2;
   private static final long MIN_READ_BEFORE_CHECKING_CACHE = 102400L;
   private Uri actualUri;
   private final boolean blockOnCache;
   private long bytesRemaining;
   private final Cache cache;
   private final CacheKeyFactory cacheKeyFactory;
   private final DataSource cacheReadDataSource;
   private final DataSource cacheWriteDataSource;
   private long checkCachePosition;
   private DataSource currentDataSource;
   private long currentDataSourceBytesRead;
   private DataSpec currentDataSpec;
   private CacheSpan currentHoleSpan;
   private boolean currentRequestIgnoresCache;
   private final CacheDataSource.EventListener eventListener;
   private final boolean ignoreCacheForUnsetLengthRequests;
   private final boolean ignoreCacheOnError;
   private long readPosition;
   private DataSpec requestDataSpec;
   private boolean seenCacheError;
   private long totalCachedBytesRead;
   private final DataSource upstreamDataSource;

   public CacheDataSource(Cache var1, DataSource var2) {
      this(var1, var2, 0);
   }

   public CacheDataSource(Cache var1, DataSource var2, int var3) {
      this(var1, var2, new FileDataSource(), new CacheDataSink(var1, 5242880L), var3, null);
   }

   public CacheDataSource(Cache var1, DataSource var2, DataSource var3, DataSink var4, int var5, CacheDataSource.EventListener var6) {
      this(var1, var2, var3, var4, var5, var6, null);
   }

   public CacheDataSource(Cache var1, DataSource var2, DataSource var3, DataSink var4, int var5, CacheDataSource.EventListener var6, CacheKeyFactory var7) {
      this(var1, var2, var3, var4, var7, var5, null, 0, var6);
   }

   private CacheDataSource(
      Cache var1,
      DataSource var2,
      DataSource var3,
      DataSink var4,
      CacheKeyFactory var5,
      int var6,
      PriorityTaskManager var7,
      int var8,
      CacheDataSource.EventListener var9
   ) {
      this.cache = var1;
      this.cacheReadDataSource = var3;
      if (var5 == null) {
         var5 = CacheKeyFactory.DEFAULT;
      }

      this.cacheKeyFactory = var5;
      boolean var11 = false;
      boolean var10;
      if ((var6 & 1) != 0) {
         var10 = true;
      } else {
         var10 = false;
      }

      this.blockOnCache = var10;
      if ((var6 & 2) != 0) {
         var10 = true;
      } else {
         var10 = false;
      }

      this.ignoreCacheOnError = var10;
      var10 = var11;
      if ((var6 & 4) != 0) {
         var10 = true;
      }

      this.ignoreCacheForUnsetLengthRequests = var10;
      Object var14 = null;
      if (var2 != null) {
         Object var12 = var2;
         if (var7 != null) {
            var12 = new PriorityDataSource(var2, var7, var8);
         }

         this.upstreamDataSource = (DataSource)var12;
         TeeDataSource var13 = (TeeDataSource)var14;
         if (var4 != null) {
            var13 = new TeeDataSource((DataSource)var12, var4);
         }

         this.cacheWriteDataSource = var13;
      } else {
         this.upstreamDataSource = DummyDataSource.INSTANCE;
         this.cacheWriteDataSource = null;
      }

      this.eventListener = var9;
   }

   private void closeCurrentSource() throws IOException {
      DataSource var1 = this.currentDataSource;
      if (var1 != null) {
         try {
            var1.close();
         } finally {
            this.currentDataSpec = null;
            this.currentDataSource = null;
            CacheSpan var2 = this.currentHoleSpan;
            if (var2 != null) {
               this.cache.releaseHoleSpan(var2);
               this.currentHoleSpan = null;
            }
         }
      }
   }

   private static Uri getRedirectedUriOrDefault(Cache var0, String var1, Uri var2) {
      Uri var3 = ContentMetadata$-CC.getRedirectedUri(var0.getContentMetadata(var1));
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   private void handleBeforeThrow(Throwable var1) {
      if (this.isReadingFromCache() || var1 instanceof Cache.CacheException) {
         this.seenCacheError = true;
      }
   }

   private boolean isBypassingCache() {
      boolean var1;
      if (this.currentDataSource == this.upstreamDataSource) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isReadingFromCache() {
      boolean var1;
      if (this.currentDataSource == this.cacheReadDataSource) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isReadingFromUpstream() {
      return this.isReadingFromCache() ^ true;
   }

   private boolean isWritingToCache() {
      boolean var1;
      if (this.currentDataSource == this.cacheWriteDataSource) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void notifyBytesRead() {
      CacheDataSource.EventListener var1 = this.eventListener;
      if (var1 != null && this.totalCachedBytesRead > 0L) {
         var1.onCachedBytesRead(this.cache.getCacheSpace(), this.totalCachedBytesRead);
         this.totalCachedBytesRead = 0L;
      }
   }

   private void notifyCacheIgnored(int var1) {
      CacheDataSource.EventListener var2 = this.eventListener;
      if (var2 != null) {
         var2.onCacheIgnored(var1);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void openNextSource(DataSpec var1, boolean var2) throws IOException {
      String var19 = Util.castNonNull(var1.key);
      boolean var13 = this.currentRequestIgnoresCache;
      Object var17 = null;
      CacheSpan var14;
      if (var13) {
         var14 = null;
      } else if (this.blockOnCache) {
         try {
            var14 = this.cache.startReadWrite(var19, this.readPosition, this.bytesRemaining);
         } catch (InterruptedException var23) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
         }
      } else {
         var14 = this.cache.startReadWriteNonBlocking(var19, this.readPosition, this.bytesRemaining);
      }

      DataSpec var15;
      CacheSpan var16;
      DataSource var30;
      if (var14 == null) {
         DataSource var18 = this.upstreamDataSource;
         var15 = var1.buildUpon().setPosition(this.readPosition).setLength(this.bytesRemaining).build();
         var16 = var14;
         var30 = var18;
      } else if (var14.isCached) {
         Uri var32 = Uri.fromFile(Util.castNonNull(var14.file));
         long var7 = var14.position;
         long var9 = this.readPosition - var7;
         long var5 = var14.length - var9;
         long var11 = this.bytesRemaining;
         long var3 = var5;
         if (var11 != -1L) {
            var3 = Math.min(var5, var11);
         }

         var15 = var1.buildUpon().setUri(var32).setUriPositionOffset(var7).setPosition(var9).setLength(var3).build();
         DataSource var34 = this.cacheReadDataSource;
         var16 = var14;
         var30 = var34;
      } else {
         long var25;
         if (var14.isOpenEnded()) {
            var25 = this.bytesRemaining;
         } else {
            long var28 = var14.length;
            long var29 = this.bytesRemaining;
            var25 = var28;
            if (var29 != -1L) {
               var25 = Math.min(var28, var29);
            }
         }

         var15 = var1.buildUpon().setPosition(this.readPosition).setLength(var25).build();
         DataSource var35 = this.cacheWriteDataSource;
         if (var35 != null) {
            var16 = var14;
            var30 = var35;
         } else {
            var35 = this.upstreamDataSource;
            this.cache.releaseHoleSpan(var14);
            var16 = null;
            var30 = var35;
         }
      }

      long var26;
      if (!this.currentRequestIgnoresCache && var30 == this.upstreamDataSource) {
         var26 = this.readPosition + 102400L;
      } else {
         var26 = Long.MAX_VALUE;
      }

      this.checkCachePosition = var26;
      if (var2) {
         Assertions.checkState(this.isBypassingCache());
         if (var30 == this.upstreamDataSource) {
            return;
         }

         boolean var22 = false /* VF: Semaphore variable */;

         try {
            var22 = true;
            this.closeCurrentSource();
            var22 = false;
         } finally {
            if (var22) {
               if (Util.castNonNull(var16).isHoleSpan()) {
                  this.cache.releaseHoleSpan(var16);
               }
            }
         }
      }

      if (var16 != null && var16.isHoleSpan()) {
         this.currentHoleSpan = var16;
      }

      this.currentDataSource = var30;
      this.currentDataSpec = var15;
      this.currentDataSourceBytesRead = 0L;
      var26 = var30.open(var15);
      ContentMetadataMutations var33 = new ContentMetadataMutations();
      if (var15.length == -1L && var26 != -1L) {
         this.bytesRemaining = var26;
         ContentMetadataMutations.setContentLength(var33, this.readPosition + var26);
      }

      if (this.isReadingFromUpstream()) {
         this.actualUri = var30.getUri();
         Uri var31 = (Uri)var17;
         if (var1.uri.equals(this.actualUri) ^ true) {
            var31 = this.actualUri;
         }

         ContentMetadataMutations.setRedirectedUri(var33, var31);
      }

      if (this.isWritingToCache()) {
         this.cache.applyContentMetadataMutations(var19, var33);
      }
   }

   private void setNoBytesRemainingAndMaybeStoreLength(String var1) throws IOException {
      this.bytesRemaining = 0L;
      if (this.isWritingToCache()) {
         ContentMetadataMutations var2 = new ContentMetadataMutations();
         ContentMetadataMutations.setContentLength(var2, this.readPosition);
         this.cache.applyContentMetadataMutations(var1, var2);
      }
   }

   private int shouldIgnoreCacheForRequest(DataSpec var1) {
      if (this.ignoreCacheOnError && this.seenCacheError) {
         return 0;
      } else {
         return this.ignoreCacheForUnsetLengthRequests && var1.length == -1L ? 1 : -1;
      }
   }

   public void addTransferListener(TransferListener var1) {
      Assertions.checkNotNull(var1);
      this.cacheReadDataSource.addTransferListener(var1);
      this.upstreamDataSource.addTransferListener(var1);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void close() throws IOException {
      this.requestDataSpec = null;
      this.actualUri = null;
      this.readPosition = 0L;
      this.notifyBytesRead();

      try {
         this.closeCurrentSource();
      } catch (Throwable var3) {
         this.handleBeforeThrow(var3);
         throw var3;
      }
   }

   public Cache getCache() {
      return this.cache;
   }

   public CacheKeyFactory getCacheKeyFactory() {
      return this.cacheKeyFactory;
   }

   public Map<String, List<String>> getResponseHeaders() {
      Map var1;
      if (this.isReadingFromUpstream()) {
         var1 = this.upstreamDataSource.getResponseHeaders();
      } else {
         var1 = Collections.emptyMap();
      }

      return var1;
   }

   public Uri getUri() {
      return this.actualUri;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long open(DataSpec var1) throws IOException {
      Throwable var10000;
      label1274: {
         int var2;
         String var6;
         DataSpec var7;
         try {
            var6 = this.cacheKeyFactory.buildCacheKey(var1);
            var7 = var1.buildUpon().setKey(var6).build();
            this.requestDataSpec = var7;
            this.actualUri = getRedirectedUriOrDefault(this.cache, var6, var7.uri);
            this.readPosition = var1.position;
            var2 = this.shouldIgnoreCacheForRequest(var1);
         } catch (Throwable var279) {
            var10000 = var279;
            boolean var10001 = false;
            break label1274;
         }

         boolean var5;
         if (var2 != -1) {
            var5 = true;
         } else {
            var5 = false;
         }

         try {
            this.currentRequestIgnoresCache = var5;
         } catch (Throwable var278) {
            var10000 = var278;
            boolean var287 = false;
            break label1274;
         }

         if (var5) {
            try {
               this.notifyCacheIgnored(var2);
            } catch (Throwable var277) {
               var10000 = var277;
               boolean var288 = false;
               break label1274;
            }
         }

         label1271: {
            try {
               if (this.currentRequestIgnoresCache) {
                  this.bytesRemaining = -1L;
                  break label1271;
               }
            } catch (Throwable var276) {
               var10000 = var276;
               boolean var289 = false;
               break label1274;
            }

            long var3;
            try {
               var3 = ContentMetadata$-CC.getContentLength(this.cache.getContentMetadata(var6));
               this.bytesRemaining = var3;
            } catch (Throwable var275) {
               var10000 = var275;
               boolean var290 = false;
               break label1274;
            }

            if (var3 != -1L) {
               try {
                  var3 -= var1.position;
                  this.bytesRemaining = var3;
               } catch (Throwable var274) {
                  var10000 = var274;
                  boolean var291 = false;
                  break label1274;
               }

               if (var3 < 0L) {
                  try {
                     DataSourceException var280 = new DataSourceException(2008);
                     throw var280;
                  } catch (Throwable var264) {
                     var10000 = var264;
                     boolean var292 = false;
                     break label1274;
                  }
               }
            }
         }

         label1272: {
            long var283;
            try {
               if (var1.length == -1L) {
                  break label1272;
               }

               var283 = this.bytesRemaining;
            } catch (Throwable var273) {
               var10000 = var273;
               boolean var293 = false;
               break label1274;
            }

            if (var283 == -1L) {
               try {
                  var283 = var1.length;
               } catch (Throwable var272) {
                  var10000 = var272;
                  boolean var294 = false;
                  break label1274;
               }
            } else {
               try {
                  var283 = Math.min(var283, var1.length);
               } catch (Throwable var271) {
                  var10000 = var271;
                  boolean var295 = false;
                  break label1274;
               }
            }

            try {
               this.bytesRemaining = var283;
            } catch (Throwable var270) {
               var10000 = var270;
               boolean var296 = false;
               break label1274;
            }
         }

         long var285;
         try {
            var285 = this.bytesRemaining;
         } catch (Throwable var269) {
            var10000 = var269;
            boolean var297 = false;
            break label1274;
         }

         if (var285 > 0L || var285 == -1L) {
            try {
               this.openNextSource(var7, false);
            } catch (Throwable var268) {
               var10000 = var268;
               boolean var298 = false;
               break label1274;
            }
         }

         label1217: {
            try {
               if (var1.length != -1L) {
                  var285 = var1.length;
                  break label1217;
               }
            } catch (Throwable var267) {
               var10000 = var267;
               boolean var299 = false;
               break label1274;
            }

            try {
               var285 = this.bytesRemaining;
            } catch (Throwable var266) {
               var10000 = var266;
               boolean var300 = false;
               break label1274;
            }
         }

         label1209:
         try {
            return var285;
         } catch (Throwable var265) {
            var10000 = var265;
            boolean var301 = false;
            break label1209;
         }
      }

      Throwable var281 = var10000;
      this.handleBeforeThrow(var281);
      throw var281;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int read(byte[] var1, int var2, int var3) throws IOException {
      if (var3 == 0) {
         return 0;
      } else if (this.bytesRemaining == 0L) {
         return -1;
      } else {
         DataSpec var10 = Assertions.checkNotNull(this.requestDataSpec);
         DataSpec var9 = Assertions.checkNotNull(this.currentDataSpec);

         Throwable var10000;
         label775: {
            try {
               if (this.readPosition >= this.checkCachePosition) {
                  this.openNextSource(var10, true);
               }
            } catch (Throwable var120) {
               var10000 = var120;
               boolean var10001 = false;
               break label775;
            }

            int var4;
            try {
               var4 = Assertions.checkNotNull(this.currentDataSource).read(var1, var2, var3);
            } catch (Throwable var119) {
               var10000 = var119;
               boolean var124 = false;
               break label775;
            }

            if (var4 != -1) {
               try {
                  if (this.isReadingFromCache()) {
                     this.totalCachedBytesRead += (long)var4;
                  }
               } catch (Throwable var118) {
                  var10000 = var118;
                  boolean var125 = false;
                  break label775;
               }

               long var7;
               try {
                  var7 = this.readPosition;
               } catch (Throwable var117) {
                  var10000 = var117;
                  boolean var126 = false;
                  break label775;
               }

               long var5 = (long)var4;

               try {
                  this.readPosition = var7 + var5;
                  this.currentDataSourceBytesRead += var5;
                  var7 = this.bytesRemaining;
               } catch (Throwable var116) {
                  var10000 = var116;
                  boolean var127 = false;
                  break label775;
               }

               if (var7 == -1L) {
                  return var4;
               }

               try {
                  this.bytesRemaining = var7 - var5;
               } catch (Throwable var115) {
                  var10000 = var115;
                  boolean var128 = false;
                  break label775;
               }
            } else {
               label765: {
                  try {
                     if (this.isReadingFromUpstream() && (var9.length == -1L || this.currentDataSourceBytesRead < var9.length)) {
                        break label765;
                     }
                  } catch (Throwable var114) {
                     var10000 = var114;
                     boolean var129 = false;
                     break label775;
                  }

                  long var122;
                  try {
                     var122 = this.bytesRemaining;
                  } catch (Throwable var113) {
                     var10000 = var113;
                     boolean var130 = false;
                     break label775;
                  }

                  if (var122 <= 0L && var122 != -1L) {
                     return var4;
                  }

                  try {
                     this.closeCurrentSource();
                     this.openNextSource(var10, false);
                     return this.read(var1, var2, var3);
                  } catch (Throwable var111) {
                     var10000 = var111;
                     boolean var131 = false;
                     break label775;
                  }
               }

               try {
                  this.setNoBytesRemainingAndMaybeStoreLength(Util.castNonNull(var10.key));
               } catch (Throwable var112) {
                  var10000 = var112;
                  boolean var132 = false;
                  break label775;
               }
            }

            return var4;
         }

         Throwable var121 = var10000;
         this.handleBeforeThrow(var121);
         throw var121;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface CacheIgnoredReason {
   }

   public interface EventListener {
      void onCacheIgnored(int var1);

      void onCachedBytesRead(long var1, long var3);
   }

   public static final class Factory implements DataSource$Factory {
      private Cache cache;
      private boolean cacheIsReadOnly;
      private CacheKeyFactory cacheKeyFactory;
      private DataSource$Factory cacheReadDataSourceFactory = new FileDataSource.Factory();
      private DataSink.Factory cacheWriteDataSinkFactory;
      private CacheDataSource.EventListener eventListener;
      private int flags;
      private DataSource$Factory upstreamDataSourceFactory;
      private int upstreamPriority;
      private PriorityTaskManager upstreamPriorityTaskManager;

      public Factory() {
         this.cacheKeyFactory = CacheKeyFactory.DEFAULT;
      }

      private CacheDataSource createDataSourceInternal(DataSource var1, int var2, int var3) {
         Cache var5 = Assertions.checkNotNull(this.cache);
         DataSink var4;
         if (!this.cacheIsReadOnly && var1 != null) {
            DataSink.Factory var6 = this.cacheWriteDataSinkFactory;
            if (var6 != null) {
               var4 = var6.createDataSink();
            } else {
               var4 = new CacheDataSink.Factory().setCache(var5).createDataSink();
            }
         } else {
            var4 = null;
         }

         return new CacheDataSource(
            var5,
            var1,
            this.cacheReadDataSourceFactory.createDataSource(),
            var4,
            this.cacheKeyFactory,
            var2,
            this.upstreamPriorityTaskManager,
            var3,
            this.eventListener
         );
      }

      public CacheDataSource createDataSource() {
         DataSource$Factory var1 = this.upstreamDataSourceFactory;
         DataSource var2;
         if (var1 != null) {
            var2 = var1.createDataSource();
         } else {
            var2 = null;
         }

         return this.createDataSourceInternal(var2, this.flags, this.upstreamPriority);
      }

      public CacheDataSource createDataSourceForDownloading() {
         DataSource$Factory var1 = this.upstreamDataSourceFactory;
         DataSource var2;
         if (var1 != null) {
            var2 = var1.createDataSource();
         } else {
            var2 = null;
         }

         return this.createDataSourceInternal(var2, this.flags | 1, -1000);
      }

      public CacheDataSource createDataSourceForRemovingDownload() {
         return this.createDataSourceInternal(null, this.flags | 1, -1000);
      }

      public Cache getCache() {
         return this.cache;
      }

      public CacheKeyFactory getCacheKeyFactory() {
         return this.cacheKeyFactory;
      }

      public PriorityTaskManager getUpstreamPriorityTaskManager() {
         return this.upstreamPriorityTaskManager;
      }

      public CacheDataSource.Factory setCache(Cache var1) {
         this.cache = var1;
         return this;
      }

      public CacheDataSource.Factory setCacheKeyFactory(CacheKeyFactory var1) {
         this.cacheKeyFactory = var1;
         return this;
      }

      public CacheDataSource.Factory setCacheReadDataSourceFactory(DataSource$Factory var1) {
         this.cacheReadDataSourceFactory = var1;
         return this;
      }

      public CacheDataSource.Factory setCacheWriteDataSinkFactory(DataSink.Factory var1) {
         this.cacheWriteDataSinkFactory = var1;
         boolean var2;
         if (var1 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.cacheIsReadOnly = var2;
         return this;
      }

      public CacheDataSource.Factory setEventListener(CacheDataSource.EventListener var1) {
         this.eventListener = var1;
         return this;
      }

      public CacheDataSource.Factory setFlags(int var1) {
         this.flags = var1;
         return this;
      }

      public CacheDataSource.Factory setUpstreamDataSourceFactory(DataSource$Factory var1) {
         this.upstreamDataSourceFactory = var1;
         return this;
      }

      public CacheDataSource.Factory setUpstreamPriority(int var1) {
         this.upstreamPriority = var1;
         return this;
      }

      public CacheDataSource.Factory setUpstreamPriorityTaskManager(PriorityTaskManager var1) {
         this.upstreamPriorityTaskManager = var1;
         return this;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }
}
