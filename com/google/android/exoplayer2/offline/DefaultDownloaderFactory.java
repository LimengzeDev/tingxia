package com.google.android.exoplayer2.offline;

import android.util.SparseArray;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource.Factory;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;

public class DefaultDownloaderFactory implements DownloaderFactory {
   private static final SparseArray<Constructor<? extends Downloader>> CONSTRUCTORS = createDownloaderConstructors();
   private final Factory cacheDataSourceFactory;
   private final Executor executor;

   @Deprecated
   public DefaultDownloaderFactory(Factory var1) {
      this(var1, DefaultDownloaderFactory$$ExternalSyntheticLambda0.INSTANCE);
   }

   public DefaultDownloaderFactory(Factory var1, Executor var2) {
      this.cacheDataSourceFactory = (Factory)Assertions.checkNotNull(var1);
      this.executor = (Executor)Assertions.checkNotNull(var2);
   }

   private Downloader createDownloader(DownloadRequest var1, int var2) {
      Constructor var3 = (Constructor)CONSTRUCTORS.get(var2);
      if (var3 != null) {
         MediaItem var6 = new MediaItem.Builder().setUri(var1.uri).setStreamKeys(var1.streamKeys).setCustomCacheKey(var1.customCacheKey).build();

         try {
            return (Downloader)var3.newInstance(var6, this.cacheDataSourceFactory, this.executor);
         } catch (Exception var4) {
            StringBuilder var7 = new StringBuilder(61);
            var7.append("Failed to instantiate downloader for content type ");
            var7.append(var2);
            throw new IllegalStateException(var7.toString());
         }
      } else {
         StringBuilder var5 = new StringBuilder(43);
         var5.append("Module missing for content type ");
         var5.append(var2);
         throw new IllegalStateException(var5.toString());
      }
   }

   private static SparseArray<Constructor<? extends Downloader>> createDownloaderConstructors() {
      SparseArray var0 = new SparseArray();

      try {
         var0.put(0, getDownloaderConstructor(Class.forName("com.google.android.exoplayer2.source.dash.offline.DashDownloader")));
      } catch (ClassNotFoundException var4) {
      }

      try {
         var0.put(2, getDownloaderConstructor(Class.forName("com.google.android.exoplayer2.source.hls.offline.HlsDownloader")));
      } catch (ClassNotFoundException var3) {
      }

      try {
         var0.put(1, getDownloaderConstructor(Class.forName("com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloader")));
      } catch (ClassNotFoundException var2) {
      }

      return var0;
   }

   private static Constructor<? extends Downloader> getDownloaderConstructor(Class<?> var0) {
      try {
         return var0.asSubclass(Downloader.class).getConstructor(MediaItem.class, Factory.class, Executor.class);
      } catch (NoSuchMethodException var1) {
         throw new IllegalStateException("Downloader constructor missing", var1);
      }
   }

   @Override
   public Downloader createDownloader(DownloadRequest var1) {
      int var2 = Util.inferContentTypeForUriAndMimeType(var1.uri, var1.mimeType);
      if (var2 == 0 || var2 == 1 || var2 == 2) {
         return this.createDownloader(var1, var2);
      } else if (var2 == 4) {
         return new ProgressiveDownloader(
            new MediaItem.Builder().setUri(var1.uri).setCustomCacheKey(var1.customCacheKey).build(), this.cacheDataSourceFactory, this.executor
         );
      } else {
         StringBuilder var3 = new StringBuilder(29);
         var3.append("Unsupported type: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }
}
