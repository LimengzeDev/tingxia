package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DataSpec.Builder;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource.Factory;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import java.io.IOException;
import java.util.concurrent.Executor;

public final class ProgressiveDownloader implements Downloader {
   private final CacheWriter cacheWriter;
   private final CacheDataSource dataSource;
   private final DataSpec dataSpec;
   private volatile RunnableFutureTask<Void, IOException> downloadRunnable;
   private final Executor executor;
   private volatile boolean isCanceled;
   private final PriorityTaskManager priorityTaskManager;
   private Downloader.ProgressListener progressListener;

   public ProgressiveDownloader(MediaItem var1, Factory var2) {
      this(var1, var2, DefaultDownloaderFactory$$ExternalSyntheticLambda0.INSTANCE);
   }

   public ProgressiveDownloader(MediaItem var1, Factory var2, Executor var3) {
      this.executor = (Executor)Assertions.checkNotNull(var3);
      Assertions.checkNotNull(var1.localConfiguration);
      DataSpec var5 = new Builder().setUri(var1.localConfiguration.uri).setKey(var1.localConfiguration.customCacheKey).setFlags(4).build();
      this.dataSpec = var5;
      CacheDataSource var4 = var2.createDataSourceForDownloading();
      this.dataSource = var4;
      this.cacheWriter = new CacheWriter(var4, var5, null, new ProgressiveDownloader$$ExternalSyntheticLambda0(this));
      this.priorityTaskManager = var2.getUpstreamPriorityTaskManager();
   }

   private void onProgress(long var1, long var3, long var5) {
      Downloader.ProgressListener var8 = this.progressListener;
      if (var8 != null) {
         float var7;
         if (var1 != -1L && var1 != 0L) {
            var7 = (float)var3 * 100.0F / (float)var1;
         } else {
            var7 = -1.0F;
         }

         var8.onProgress(var1, var3, var7);
      }
   }

   @Override
   public void cancel() {
      this.isCanceled = true;
      RunnableFutureTask var1 = this.downloadRunnable;
      if (var1 != null) {
         var1.cancel(true);
      }
   }

   @Override
   public void download(Downloader.ProgressListener param1) throws IOException, InterruptedException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: putfield com/google/android/exoplayer2/offline/ProgressiveDownloader.progressListener Lcom/google/android/exoplayer2/offline/Downloader$ProgressListener;
      // 05: aload 0
      // 06: new com/google/android/exoplayer2/offline/ProgressiveDownloader$1
      // 09: dup
      // 0a: aload 0
      // 0b: invokespecial com/google/android/exoplayer2/offline/ProgressiveDownloader$1.<init> (Lcom/google/android/exoplayer2/offline/ProgressiveDownloader;)V
      // 0e: putfield com/google/android/exoplayer2/offline/ProgressiveDownloader.downloadRunnable Lcom/google/android/exoplayer2/util/RunnableFutureTask;
      // 11: aload 0
      // 12: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.priorityTaskManager Lcom/google/android/exoplayer2/util/PriorityTaskManager;
      // 15: astore 1
      // 16: aload 1
      // 17: ifnull 21
      // 1a: aload 1
      // 1b: sipush -1000
      // 1e: invokevirtual com/google/android/exoplayer2/util/PriorityTaskManager.add (I)V
      // 21: bipush 0
      // 22: istore 2
      // 23: iload 2
      // 24: ifne 9b
      // 27: aload 0
      // 28: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.isCanceled Z
      // 2b: ifne 9b
      // 2e: aload 0
      // 2f: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.priorityTaskManager Lcom/google/android/exoplayer2/util/PriorityTaskManager;
      // 32: astore 1
      // 33: aload 1
      // 34: ifnull 3e
      // 37: aload 1
      // 38: sipush -1000
      // 3b: invokevirtual com/google/android/exoplayer2/util/PriorityTaskManager.proceed (I)V
      // 3e: aload 0
      // 3f: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.executor Ljava/util/concurrent/Executor;
      // 42: aload 0
      // 43: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.downloadRunnable Lcom/google/android/exoplayer2/util/RunnableFutureTask;
      // 46: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 4b: aload 0
      // 4c: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.downloadRunnable Lcom/google/android/exoplayer2/util/RunnableFutureTask;
      // 4f: invokevirtual com/google/android/exoplayer2/util/RunnableFutureTask.get ()Ljava/lang/Object;
      // 52: pop
      // 53: bipush 1
      // 54: istore 2
      // 55: goto 23
      // 58: astore 1
      // 59: aload 1
      // 5a: invokevirtual java/util/concurrent/ExecutionException.getCause ()Ljava/lang/Throwable;
      // 5d: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 60: checkcast java/lang/Throwable
      // 63: astore 1
      // 64: aload 1
      // 65: instanceof com/google/android/exoplayer2/util/PriorityTaskManager$PriorityTooLowException
      // 68: ifeq 6e
      // 6b: goto 23
      // 6e: aload 1
      // 6f: instanceof java/io/IOException
      // 72: ifne 7c
      // 75: aload 1
      // 76: invokestatic com/google/android/exoplayer2/util/Util.sneakyThrow (Ljava/lang/Throwable;)V
      // 79: goto 23
      // 7c: aload 1
      // 7d: checkcast java/io/IOException
      // 80: athrow
      // 81: astore 1
      // 82: aload 0
      // 83: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.downloadRunnable Lcom/google/android/exoplayer2/util/RunnableFutureTask;
      // 86: invokevirtual com/google/android/exoplayer2/util/RunnableFutureTask.blockUntilFinished ()V
      // 89: aload 0
      // 8a: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.priorityTaskManager Lcom/google/android/exoplayer2/util/PriorityTaskManager;
      // 8d: astore 3
      // 8e: aload 3
      // 8f: ifnull 99
      // 92: aload 3
      // 93: sipush -1000
      // 96: invokevirtual com/google/android/exoplayer2/util/PriorityTaskManager.remove (I)V
      // 99: aload 1
      // 9a: athrow
      // 9b: aload 0
      // 9c: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.downloadRunnable Lcom/google/android/exoplayer2/util/RunnableFutureTask;
      // 9f: invokevirtual com/google/android/exoplayer2/util/RunnableFutureTask.blockUntilFinished ()V
      // a2: aload 0
      // a3: getfield com/google/android/exoplayer2/offline/ProgressiveDownloader.priorityTaskManager Lcom/google/android/exoplayer2/util/PriorityTaskManager;
      // a6: astore 1
      // a7: aload 1
      // a8: ifnull b2
      // ab: aload 1
      // ac: sipush -1000
      // af: invokevirtual com/google/android/exoplayer2/util/PriorityTaskManager.remove (I)V
      // b2: return
   }

   @Override
   public void remove() {
      this.dataSource.getCache().removeResource(this.dataSource.getCacheKeyFactory().buildCacheKey(this.dataSpec));
   }
}
