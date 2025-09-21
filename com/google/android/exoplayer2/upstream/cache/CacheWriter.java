package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.CacheWriter.ProgressListener;
import java.io.IOException;
import java.io.InterruptedIOException;

public final class CacheWriter {
   public static final int DEFAULT_BUFFER_SIZE_BYTES = 131072;
   private long bytesCached;
   private final Cache cache;
   private final String cacheKey;
   private final CacheDataSource dataSource;
   private final DataSpec dataSpec;
   private long endPosition;
   private volatile boolean isCanceled;
   private long nextPosition;
   private final ProgressListener progressListener;
   private final byte[] temporaryBuffer;

   public CacheWriter(CacheDataSource var1, DataSpec var2, byte[] var3, ProgressListener var4) {
      this.dataSource = var1;
      this.cache = var1.getCache();
      this.dataSpec = var2;
      byte[] var5 = var3;
      if (var3 == null) {
         var5 = new byte[131072];
      }

      this.temporaryBuffer = var5;
      this.progressListener = var4;
      this.cacheKey = var1.getCacheKeyFactory().buildCacheKey(var2);
      this.nextPosition = var2.position;
   }

   private long getLength() {
      long var3 = this.endPosition;
      long var1 = -1L;
      if (var3 != -1L) {
         var1 = var3 - this.dataSpec.position;
      }

      return var1;
   }

   private void onNewBytesCached(long var1) {
      this.bytesCached += var1;
      ProgressListener var3 = this.progressListener;
      if (var3 != null) {
         var3.onProgress(this.getLength(), this.bytesCached, var1);
      }
   }

   private void onRequestEndPosition(long var1) {
      if (this.endPosition != var1) {
         this.endPosition = var1;
         ProgressListener var3 = this.progressListener;
         if (var3 != null) {
            var3.onProgress(this.getLength(), this.bytesCached, 0L);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private long readBlockToCache(long var1, long var3) throws IOException {
      long var9 = this.endPosition;
      int var6 = 1;
      boolean var5;
      if (var1 + var3 != var9 && var3 != -1L) {
         var5 = false;
      } else {
         var5 = true;
      }

      label80: {
         if (var3 != -1L) {
            DataSpec var11 = this.dataSpec.buildUpon().setPosition(var1).setLength(var3).build();

            try {
               var3 = this.dataSource.open(var11);
               break label80;
            } catch (IOException var18) {
               DataSourceUtil.closeQuietly(this.dataSource);
            }
         }

         var3 = -1L;
         var6 = 0;
      }

      if (!var6) {
         this.throwIfCanceled();
         DataSpec var21 = this.dataSpec.buildUpon().setPosition(var1).setLength(-1L).build();

         try {
            var3 = this.dataSource.open(var21);
         } catch (IOException var13) {
            DataSourceUtil.closeQuietly(this.dataSource);
            throw var13;
         }
      }

      label72: {
         IOException var10000;
         label88: {
            if (var5 && var3 != -1L) {
               try {
                  this.onRequestEndPosition(var3 + var1);
               } catch (IOException var17) {
                  var10000 = var17;
                  boolean var10001 = false;
                  break label88;
               }
            }

            int var7 = 0;
            var6 = 0;

            while (var7 != -1) {
               int var8;
               try {
                  this.throwIfCanceled();
                  CacheDataSource var12 = this.dataSource;
                  byte[] var22 = this.temporaryBuffer;
                  var8 = var12.read(var22, 0, var22.length);
               } catch (IOException var16) {
                  var10000 = var16;
                  boolean var24 = false;
                  break label88;
               }

               var7 = var8;
               if (var8 != -1) {
                  try {
                     this.onNewBytesCached((long)var8);
                  } catch (IOException var15) {
                     var10000 = var15;
                     boolean var25 = false;
                     break label88;
                  }

                  var6 += var8;
                  var7 = var8;
               }
            }

            if (!var5) {
               break label72;
            }

            try {
               this.onRequestEndPosition(var1 + (long)var6);
               break label72;
            } catch (IOException var14) {
               var10000 = var14;
               boolean var26 = false;
            }
         }

         IOException var23 = var10000;
         DataSourceUtil.closeQuietly(this.dataSource);
         throw var23;
      }

      this.dataSource.close();
      return (long)var6;
   }

   private void throwIfCanceled() throws InterruptedIOException {
      if (this.isCanceled) {
         throw new InterruptedIOException();
      }
   }

   public void cache() throws IOException {
      this.throwIfCanceled();
      this.bytesCached = this.cache.getCachedBytes(this.cacheKey, this.dataSpec.position, this.dataSpec.length);
      if (this.dataSpec.length != -1L) {
         this.endPosition = this.dataSpec.position + this.dataSpec.length;
      } else {
         long var3 = ContentMetadata$-CC.getContentLength(this.cache.getContentMetadata(this.cacheKey));
         long var1 = var3;
         if (var3 == -1L) {
            var1 = -1L;
         }

         this.endPosition = var1;
      }

      ProgressListener var5 = this.progressListener;
      if (var5 != null) {
         var5.onProgress(this.getLength(), this.bytesCached, 0L);
      }

      while (true) {
         long var6 = this.endPosition;
         if (var6 != -1L && this.nextPosition >= var6) {
            return;
         }

         this.throwIfCanceled();
         var6 = this.endPosition;
         if (var6 == -1L) {
            var6 = Long.MAX_VALUE;
         } else {
            var6 -= this.nextPosition;
         }

         var6 = this.cache.getCachedLength(this.cacheKey, this.nextPosition, var6);
         if (var6 > 0L) {
            this.nextPosition += var6;
         } else {
            long var11 = -var6;
            var6 = var11;
            if (var11 == Long.MAX_VALUE) {
               var6 = -1L;
            }

            var11 = this.nextPosition;
            this.nextPosition = var11 + this.readBlockToCache(var11, var6);
         }
      }
   }

   public void cancel() {
      this.isCanceled = true;
   }
}
