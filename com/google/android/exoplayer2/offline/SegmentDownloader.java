package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.upstream.DataSpec.Builder;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;
import com.google.android.exoplayer2.upstream.cache.CacheWriter$ProgressListener;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource.Factory;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

public abstract class SegmentDownloader<M extends FilterableManifest<M>> implements Downloader {
   private static final int BUFFER_SIZE_BYTES = 131072;
   private static final long MAX_MERGED_SEGMENT_START_TIME_DIFF_US = 20000000L;
   private final ArrayList<RunnableFutureTask<?, ?>> activeRunnables;
   private final Cache cache;
   private final Factory cacheDataSourceFactory;
   private final CacheKeyFactory cacheKeyFactory;
   private final Executor executor;
   private volatile boolean isCanceled;
   private final DataSpec manifestDataSpec;
   private final ParsingLoadable$Parser<M> manifestParser;
   private final PriorityTaskManager priorityTaskManager;
   private final ArrayList<StreamKey> streamKeys;

   public SegmentDownloader(MediaItem var1, ParsingLoadable$Parser<M> var2, Factory var3, Executor var4) {
      Assertions.checkNotNull(var1.localConfiguration);
      this.manifestDataSpec = getCompressibleDataSpec(var1.localConfiguration.uri);
      this.manifestParser = var2;
      this.streamKeys = new ArrayList<>(var1.localConfiguration.streamKeys);
      this.cacheDataSourceFactory = var3;
      this.executor = var4;
      this.cache = (Cache)Assertions.checkNotNull(var3.getCache());
      this.cacheKeyFactory = var3.getCacheKeyFactory();
      this.priorityTaskManager = var3.getUpstreamPriorityTaskManager();
      this.activeRunnables = new ArrayList<>();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private <T> void addActiveRunnable(RunnableFutureTask<T, ?> var1) throws InterruptedException {
      ArrayList var2 = this.activeRunnables;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label92: {
         try {
            if (!this.isCanceled) {
               this.activeRunnables.add(var1);
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label92;
         }

         label86:
         try {
            InterruptedException var16 = new InterruptedException();
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label86;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            continue;
         }
      }
   }

   private static boolean canMergeSegments(DataSpec var0, DataSpec var1) {
      boolean var2;
      if (var0.uri.equals(var1.uri)
         && var0.length != -1L
         && var0.position + var0.length == var1.position
         && Util.areEqual(var0.key, var1.key)
         && var0.flags == var1.flags
         && var0.httpMethod == var1.httpMethod
         && var0.httpRequestHeaders.equals(var1.httpRequestHeaders)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected static DataSpec getCompressibleDataSpec(Uri var0) {
      return new Builder().setUri(var0).setFlags(1).build();
   }

   private static void mergeSegments(List<SegmentDownloader.Segment> var0, CacheKeyFactory var1) {
      HashMap var10 = new HashMap();
      int var2 = 0;

      int var3;
      for (var3 = 0; var2 < var0.size(); var2++) {
         SegmentDownloader.Segment var11 = (SegmentDownloader.Segment)var0.get(var2);
         String var12 = var1.buildCacheKey(var11.dataSpec);
         Integer var9 = (Integer)var10.get(var12);
         SegmentDownloader.Segment var8;
         if (var9 == null) {
            var8 = null;
         } else {
            var8 = (SegmentDownloader.Segment)var0.get(var9);
         }

         if (var8 != null && var11.startTimeUs <= var8.startTimeUs + 20000000L && canMergeSegments(var8.dataSpec, var11.dataSpec)) {
            long var6 = var11.dataSpec.length;
            long var4 = -1L;
            if (var6 != -1L) {
               var4 = var8.dataSpec.length + var11.dataSpec.length;
            }

            DataSpec var13 = var8.dataSpec.subrange(0L, var4);
            var0.set((Integer)Assertions.checkNotNull(var9), new SegmentDownloader.Segment(var8.startTimeUs, var13));
         } else {
            var10.put(var12, var3);
            var0.set(var3, var11);
            var3++;
         }
      }

      Util.removeRange(var0, var3, var0.size());
   }

   private void removeActiveRunnable(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 0b: iload 1
      // 0c: invokevirtual java/util/ArrayList.remove (I)Ljava/lang/Object;
      // 0f: pop
      // 10: aload 2
      // 11: monitorexit
      // 12: return
      // 13: astore 3
      // 14: aload 2
      // 15: monitorexit
      // 16: aload 3
      // 17: athrow
   }

   private void removeActiveRunnable(RunnableFutureTask<?, ?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 0b: aload 1
      // 0c: invokevirtual java/util/ArrayList.remove (Ljava/lang/Object;)Z
      // 0f: pop
      // 10: aload 2
      // 11: monitorexit
      // 12: return
      // 13: astore 1
      // 14: aload 2
      // 15: monitorexit
      // 16: aload 1
      // 17: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void cancel() {
      ArrayList var3 = this.activeRunnables;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label155: {
         try {
            this.isCanceled = true;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label155;
         }

         int var1 = 0;

         while (true) {
            try {
               if (var1 >= this.activeRunnables.size()) {
                  break;
               }

               this.activeRunnables.get(var1).cancel(true);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var24 = false;
               break label155;
            }

            var1++;
         }

         label139:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var25 = false;
            break label139;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var26 = false;
            continue;
         }
      }
   }

   @Override
   public final void download(Downloader.ProgressListener param1) throws IOException, InterruptedException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/util/ArrayDeque
      // 003: dup
      // 004: invokespecial java/util/ArrayDeque.<init> ()V
      // 007: astore 18
      // 009: new java/util/ArrayDeque
      // 00c: dup
      // 00d: invokespecial java/util/ArrayDeque.<init> ()V
      // 010: astore 21
      // 012: aload 0
      // 013: getfield com/google/android/exoplayer2/offline/SegmentDownloader.priorityTaskManager Lcom/google/android/exoplayer2/util/PriorityTaskManager;
      // 016: astore 17
      // 018: aload 17
      // 01a: ifnull 025
      // 01d: aload 17
      // 01f: sipush -1000
      // 022: invokevirtual com/google/android/exoplayer2/util/PriorityTaskManager.add (I)V
      // 025: aload 0
      // 026: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cacheDataSourceFactory Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource$Factory;
      // 029: invokevirtual com/google/android/exoplayer2/upstream/cache/CacheDataSource$Factory.createDataSourceForDownloading ()Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource;
      // 02c: astore 20
      // 02e: aload 0
      // 02f: aload 20
      // 031: aload 0
      // 032: getfield com/google/android/exoplayer2/offline/SegmentDownloader.manifestDataSpec Lcom/google/android/exoplayer2/upstream/DataSpec;
      // 035: bipush 0
      // 036: invokevirtual com/google/android/exoplayer2/offline/SegmentDownloader.getManifest (Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)Lcom/google/android/exoplayer2/offline/FilterableManifest;
      // 039: astore 19
      // 03b: aload 19
      // 03d: astore 17
      // 03f: aload 0
      // 040: getfield com/google/android/exoplayer2/offline/SegmentDownloader.streamKeys Ljava/util/ArrayList;
      // 043: invokevirtual java/util/ArrayList.isEmpty ()Z
      // 046: ifne 059
      // 049: aload 19
      // 04b: aload 0
      // 04c: getfield com/google/android/exoplayer2/offline/SegmentDownloader.streamKeys Ljava/util/ArrayList;
      // 04f: invokeinterface com/google/android/exoplayer2/offline/FilterableManifest.copy (Ljava/util/List;)Ljava/lang/Object; 2
      // 054: checkcast com/google/android/exoplayer2/offline/FilterableManifest
      // 057: astore 17
      // 059: aload 0
      // 05a: aload 20
      // 05c: aload 17
      // 05e: bipush 0
      // 05f: invokevirtual com/google/android/exoplayer2/offline/SegmentDownloader.getSegments (Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/offline/FilterableManifest;Z)Ljava/util/List;
      // 062: astore 19
      // 064: aload 19
      // 066: invokestatic java/util/Collections.sort (Ljava/util/List;)V
      // 069: aload 19
      // 06b: aload 0
      // 06c: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cacheKeyFactory Lcom/google/android/exoplayer2/upstream/cache/CacheKeyFactory;
      // 06f: invokestatic com/google/android/exoplayer2/offline/SegmentDownloader.mergeSegments (Ljava/util/List;Lcom/google/android/exoplayer2/upstream/cache/CacheKeyFactory;)V
      // 072: aload 19
      // 074: invokeinterface java/util/List.size ()I 1
      // 079: istore 5
      // 07b: aload 19
      // 07d: invokeinterface java/util/List.size ()I 1
      // 082: istore 2
      // 083: iload 2
      // 084: bipush 1
      // 085: isub
      // 086: istore 4
      // 088: lconst_0
      // 089: lstore 8
      // 08b: lconst_0
      // 08c: lstore 6
      // 08e: bipush 0
      // 08f: istore 2
      // 090: aload 18
      // 092: astore 17
      // 094: iload 4
      // 096: iflt 167
      // 099: aload 19
      // 09b: iload 4
      // 09d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0a2: checkcast com/google/android/exoplayer2/offline/SegmentDownloader$Segment
      // 0a5: getfield com/google/android/exoplayer2/offline/SegmentDownloader$Segment.dataSpec Lcom/google/android/exoplayer2/upstream/DataSpec;
      // 0a8: astore 20
      // 0aa: aload 0
      // 0ab: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cacheKeyFactory Lcom/google/android/exoplayer2/upstream/cache/CacheKeyFactory;
      // 0ae: aload 20
      // 0b0: invokeinterface com/google/android/exoplayer2/upstream/cache/CacheKeyFactory.buildCacheKey (Lcom/google/android/exoplayer2/upstream/DataSpec;)Ljava/lang/String; 2
      // 0b5: astore 18
      // 0b7: aload 20
      // 0b9: getfield com/google/android/exoplayer2/upstream/DataSpec.length J
      // 0bc: lstore 12
      // 0be: lload 12
      // 0c0: lstore 10
      // 0c2: lload 12
      // 0c4: ldc2_w -1
      // 0c7: lcmp
      // 0c8: ifne 0f6
      // 0cb: aload 0
      // 0cc: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cache Lcom/google/android/exoplayer2/upstream/cache/Cache;
      // 0cf: aload 18
      // 0d1: invokeinterface com/google/android/exoplayer2/upstream/cache/Cache.getContentMetadata (Ljava/lang/String;)Lcom/google/android/exoplayer2/upstream/cache/ContentMetadata; 2
      // 0d6: invokestatic com/google/android/exoplayer2/upstream/cache/ContentMetadata$-CC.getContentLength (Lcom/google/android/exoplayer2/upstream/cache/ContentMetadata;)J
      // 0d9: lstore 14
      // 0db: lload 12
      // 0dd: lstore 10
      // 0df: lload 14
      // 0e1: ldc2_w -1
      // 0e4: lcmp
      // 0e5: ifeq 0f6
      // 0e8: aload 20
      // 0ea: getfield com/google/android/exoplayer2/upstream/DataSpec.position J
      // 0ed: lstore 10
      // 0ef: lload 14
      // 0f1: lload 10
      // 0f3: lsub
      // 0f4: lstore 10
      // 0f6: aload 0
      // 0f7: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cache Lcom/google/android/exoplayer2/upstream/cache/Cache;
      // 0fa: aload 18
      // 0fc: aload 20
      // 0fe: getfield com/google/android/exoplayer2/upstream/DataSpec.position J
      // 101: lload 10
      // 103: invokeinterface com/google/android/exoplayer2/upstream/cache/Cache.getCachedBytes (Ljava/lang/String;JJ)J 6
      // 108: lstore 14
      // 10a: lload 6
      // 10c: lload 14
      // 10e: ladd
      // 10f: lstore 12
      // 111: lload 10
      // 113: ldc2_w -1
      // 116: lcmp
      // 117: ifeq 14d
      // 11a: iload 2
      // 11b: istore 3
      // 11c: lload 10
      // 11e: lload 14
      // 120: lcmp
      // 121: ifne 132
      // 124: iload 2
      // 125: bipush 1
      // 126: iadd
      // 127: istore 3
      // 128: aload 19
      // 12a: iload 4
      // 12c: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 131: pop
      // 132: lload 8
      // 134: lstore 6
      // 136: iload 3
      // 137: istore 2
      // 138: lload 8
      // 13a: ldc2_w -1
      // 13d: lcmp
      // 13e: ifeq 152
      // 141: lload 8
      // 143: lload 10
      // 145: ladd
      // 146: lstore 6
      // 148: iload 3
      // 149: istore 2
      // 14a: goto 152
      // 14d: ldc2_w -1
      // 150: lstore 6
      // 152: iinc 4 -1
      // 155: lload 6
      // 157: lstore 8
      // 159: lload 12
      // 15b: lstore 6
      // 15d: goto 094
      // 160: astore 1
      // 161: aload 0
      // 162: astore 17
      // 164: goto 317
      // 167: aload 1
      // 168: ifnull 183
      // 16b: new com/google/android/exoplayer2/offline/SegmentDownloader$ProgressNotifier
      // 16e: astore 18
      // 170: aload 18
      // 172: aload 1
      // 173: lload 8
      // 175: iload 5
      // 177: lload 6
      // 179: iload 2
      // 17a: invokespecial com/google/android/exoplayer2/offline/SegmentDownloader$ProgressNotifier.<init> (Lcom/google/android/exoplayer2/offline/Downloader$ProgressListener;JIJI)V
      // 17d: aload 18
      // 17f: astore 1
      // 180: goto 185
      // 183: aconst_null
      // 184: astore 1
      // 185: aload 17
      // 187: aload 19
      // 189: invokevirtual java/util/ArrayDeque.addAll (Ljava/util/Collection;)Z
      // 18c: pop
      // 18d: aload 0
      // 18e: astore 20
      // 190: aload 20
      // 192: getfield com/google/android/exoplayer2/offline/SegmentDownloader.isCanceled Z
      // 195: ifne 2ae
      // 198: aload 17
      // 19a: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 19d: ifne 2ae
      // 1a0: aload 20
      // 1a2: getfield com/google/android/exoplayer2/offline/SegmentDownloader.priorityTaskManager Lcom/google/android/exoplayer2/util/PriorityTaskManager;
      // 1a5: astore 18
      // 1a7: aload 18
      // 1a9: ifnull 1b4
      // 1ac: aload 18
      // 1ae: sipush -1000
      // 1b1: invokevirtual com/google/android/exoplayer2/util/PriorityTaskManager.proceed (I)V
      // 1b4: aload 21
      // 1b6: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 1b9: ifne 1d7
      // 1bc: aload 21
      // 1be: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 1c1: checkcast com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable
      // 1c4: astore 18
      // 1c6: aload 18
      // 1c8: getfield com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable.dataSource Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource;
      // 1cb: astore 19
      // 1cd: aload 18
      // 1cf: getfield com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable.temporaryBuffer [B
      // 1d2: astore 18
      // 1d4: goto 1e7
      // 1d7: aload 20
      // 1d9: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cacheDataSourceFactory Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource$Factory;
      // 1dc: invokevirtual com/google/android/exoplayer2/upstream/cache/CacheDataSource$Factory.createDataSourceForDownloading ()Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource;
      // 1df: astore 19
      // 1e1: ldc 131072
      // 1e3: newarray 8
      // 1e5: astore 18
      // 1e7: aload 17
      // 1e9: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 1ec: checkcast com/google/android/exoplayer2/offline/SegmentDownloader$Segment
      // 1ef: astore 23
      // 1f1: new com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable
      // 1f4: astore 22
      // 1f6: aload 22
      // 1f8: aload 23
      // 1fa: aload 19
      // 1fc: aload 1
      // 1fd: aload 18
      // 1ff: invokespecial com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable.<init> (Lcom/google/android/exoplayer2/offline/SegmentDownloader$Segment;Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource;Lcom/google/android/exoplayer2/offline/SegmentDownloader$ProgressNotifier;[B)V
      // 202: aload 20
      // 204: aload 22
      // 206: invokespecial com/google/android/exoplayer2/offline/SegmentDownloader.addActiveRunnable (Lcom/google/android/exoplayer2/util/RunnableFutureTask;)V
      // 209: aload 20
      // 20b: getfield com/google/android/exoplayer2/offline/SegmentDownloader.executor Ljava/util/concurrent/Executor;
      // 20e: aload 22
      // 210: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 215: aload 20
      // 217: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 21a: invokevirtual java/util/ArrayList.size ()I
      // 21d: bipush 1
      // 21e: isub
      // 21f: istore 2
      // 220: iload 2
      // 221: iflt 2a6
      // 224: aload 20
      // 226: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 229: iload 2
      // 22a: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 22d: checkcast com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable
      // 230: astore 18
      // 232: aload 17
      // 234: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 237: ifne 246
      // 23a: aload 18
      // 23c: invokevirtual com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable.isDone ()Z
      // 23f: istore 16
      // 241: iload 16
      // 243: ifeq 29a
      // 246: aload 18
      // 248: invokevirtual com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable.get ()Ljava/lang/Object;
      // 24b: pop
      // 24c: aload 20
      // 24e: iload 2
      // 24f: invokespecial com/google/android/exoplayer2/offline/SegmentDownloader.removeActiveRunnable (I)V
      // 252: aload 21
      // 254: aload 18
      // 256: invokevirtual java/util/ArrayDeque.addLast (Ljava/lang/Object;)V
      // 259: goto 29a
      // 25c: astore 19
      // 25e: aload 19
      // 260: invokevirtual java/util/concurrent/ExecutionException.getCause ()Ljava/lang/Throwable;
      // 263: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 266: checkcast java/lang/Throwable
      // 269: astore 19
      // 26b: aload 19
      // 26d: instanceof com/google/android/exoplayer2/util/PriorityTaskManager$PriorityTooLowException
      // 270: ifeq 28d
      // 273: aload 17
      // 275: aload 18
      // 277: getfield com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable.segment Lcom/google/android/exoplayer2/offline/SegmentDownloader$Segment;
      // 27a: invokevirtual java/util/ArrayDeque.addFirst (Ljava/lang/Object;)V
      // 27d: aload 20
      // 27f: iload 2
      // 280: invokespecial com/google/android/exoplayer2/offline/SegmentDownloader.removeActiveRunnable (I)V
      // 283: aload 21
      // 285: aload 18
      // 287: invokevirtual java/util/ArrayDeque.addLast (Ljava/lang/Object;)V
      // 28a: goto 29a
      // 28d: aload 19
      // 28f: instanceof java/io/IOException
      // 292: ifne 2a0
      // 295: aload 19
      // 297: invokestatic com/google/android/exoplayer2/util/Util.sneakyThrow (Ljava/lang/Throwable;)V
      // 29a: iinc 2 -1
      // 29d: goto 220
      // 2a0: aload 19
      // 2a2: checkcast java/io/IOException
      // 2a5: athrow
      // 2a6: aload 22
      // 2a8: invokevirtual com/google/android/exoplayer2/offline/SegmentDownloader$SegmentDownloadRunnable.blockUntilStarted ()V
      // 2ab: goto 190
      // 2ae: bipush 0
      // 2af: istore 2
      // 2b0: iload 2
      // 2b1: aload 20
      // 2b3: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 2b6: invokevirtual java/util/ArrayList.size ()I
      // 2b9: if_icmpge 2d3
      // 2bc: aload 20
      // 2be: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 2c1: iload 2
      // 2c2: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 2c5: checkcast com/google/android/exoplayer2/util/RunnableFutureTask
      // 2c8: bipush 1
      // 2c9: invokevirtual com/google/android/exoplayer2/util/RunnableFutureTask.cancel (Z)Z
      // 2cc: pop
      // 2cd: iinc 2 1
      // 2d0: goto 2b0
      // 2d3: aload 20
      // 2d5: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 2d8: invokevirtual java/util/ArrayList.size ()I
      // 2db: bipush 1
      // 2dc: isub
      // 2dd: istore 2
      // 2de: iload 2
      // 2df: iflt 2fd
      // 2e2: aload 20
      // 2e4: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 2e7: iload 2
      // 2e8: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 2eb: checkcast com/google/android/exoplayer2/util/RunnableFutureTask
      // 2ee: invokevirtual com/google/android/exoplayer2/util/RunnableFutureTask.blockUntilFinished ()V
      // 2f1: aload 20
      // 2f3: iload 2
      // 2f4: invokespecial com/google/android/exoplayer2/offline/SegmentDownloader.removeActiveRunnable (I)V
      // 2f7: iinc 2 -1
      // 2fa: goto 2de
      // 2fd: aload 20
      // 2ff: getfield com/google/android/exoplayer2/offline/SegmentDownloader.priorityTaskManager Lcom/google/android/exoplayer2/util/PriorityTaskManager;
      // 302: astore 1
      // 303: aload 1
      // 304: ifnull 30e
      // 307: aload 1
      // 308: sipush -1000
      // 30b: invokevirtual com/google/android/exoplayer2/util/PriorityTaskManager.remove (I)V
      // 30e: return
      // 30f: astore 1
      // 310: goto 317
      // 313: astore 1
      // 314: aload 0
      // 315: astore 17
      // 317: aload 0
      // 318: astore 17
      // 31a: bipush 0
      // 31b: istore 2
      // 31c: iload 2
      // 31d: aload 17
      // 31f: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 322: invokevirtual java/util/ArrayList.size ()I
      // 325: if_icmpge 33f
      // 328: aload 17
      // 32a: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 32d: iload 2
      // 32e: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 331: checkcast com/google/android/exoplayer2/util/RunnableFutureTask
      // 334: bipush 1
      // 335: invokevirtual com/google/android/exoplayer2/util/RunnableFutureTask.cancel (Z)Z
      // 338: pop
      // 339: iinc 2 1
      // 33c: goto 31c
      // 33f: aload 17
      // 341: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 344: invokevirtual java/util/ArrayList.size ()I
      // 347: bipush 1
      // 348: isub
      // 349: istore 2
      // 34a: iload 2
      // 34b: iflt 369
      // 34e: aload 17
      // 350: getfield com/google/android/exoplayer2/offline/SegmentDownloader.activeRunnables Ljava/util/ArrayList;
      // 353: iload 2
      // 354: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 357: checkcast com/google/android/exoplayer2/util/RunnableFutureTask
      // 35a: invokevirtual com/google/android/exoplayer2/util/RunnableFutureTask.blockUntilFinished ()V
      // 35d: aload 17
      // 35f: iload 2
      // 360: invokespecial com/google/android/exoplayer2/offline/SegmentDownloader.removeActiveRunnable (I)V
      // 363: iinc 2 -1
      // 366: goto 34a
      // 369: aload 17
      // 36b: getfield com/google/android/exoplayer2/offline/SegmentDownloader.priorityTaskManager Lcom/google/android/exoplayer2/util/PriorityTaskManager;
      // 36e: astore 17
      // 370: aload 17
      // 372: ifnull 37d
      // 375: aload 17
      // 377: sipush -1000
      // 37a: invokevirtual com/google/android/exoplayer2/util/PriorityTaskManager.remove (I)V
      // 37d: aload 1
      // 37e: athrow
   }

   protected final <T> T execute(RunnableFutureTask<T, ?> var1, boolean var2) throws InterruptedException, IOException {
      if (var2) {
         var1.run();

         try {
            return (T)var1.get();
         } catch (ExecutionException var10) {
            Throwable var4 = (Throwable)Assertions.checkNotNull(var10.getCause());
            if (var4 instanceof IOException) {
               throw (IOException)var4;
            }
         }

         Util.sneakyThrow(var10);
      }

      while (!this.isCanceled) {
         PriorityTaskManager var3 = this.priorityTaskManager;
         if (var3 != null) {
            var3.proceed(-1000);
         }

         this.addActiveRunnable(var1);
         this.executor.execute(var1);

         try {
            return (T)var1.get();
         } catch (ExecutionException var8) {
            Throwable var11 = (Throwable)Assertions.checkNotNull(var8.getCause());
            if (!(var11 instanceof PriorityTooLowException)) {
               if (var11 instanceof IOException) {
                  throw (IOException)var11;
               }

               Util.sneakyThrow(var8);
            }
         } finally {
            var1.blockUntilFinished();
            this.removeActiveRunnable(var1);
         }
      }

      throw new InterruptedException();
   }

   protected final M getManifest(DataSource var1, DataSpec var2, boolean var3) throws InterruptedException, IOException {
      return this.execute(new RunnableFutureTask<M, IOException>(this, var1, var2) {
         final SegmentDownloader this$0;
         final DataSource val$dataSource;
         final DataSpec val$dataSpec;

         {
            this.this$0 = var1;
            this.val$dataSource = var2;
            this.val$dataSpec = var3;
         }

         protected M doWork() throws IOException {
            return (M)ParsingLoadable.load(this.val$dataSource, this.this$0.manifestParser, this.val$dataSpec, 4);
         }
      }, var3);
   }

   protected abstract List<SegmentDownloader.Segment> getSegments(DataSource var1, M var2, boolean var3) throws IOException, InterruptedException;

   @Override
   public final void remove() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cacheDataSourceFactory Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource$Factory;
      // 04: invokevirtual com/google/android/exoplayer2/upstream/cache/CacheDataSource$Factory.createDataSourceForRemovingDownload ()Lcom/google/android/exoplayer2/upstream/cache/CacheDataSource;
      // 07: astore 2
      // 08: aload 0
      // 09: aload 2
      // 0a: aload 0
      // 0b: aload 2
      // 0c: aload 0
      // 0d: getfield com/google/android/exoplayer2/offline/SegmentDownloader.manifestDataSpec Lcom/google/android/exoplayer2/upstream/DataSpec;
      // 10: bipush 1
      // 11: invokevirtual com/google/android/exoplayer2/offline/SegmentDownloader.getManifest (Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)Lcom/google/android/exoplayer2/offline/FilterableManifest;
      // 14: bipush 1
      // 15: invokevirtual com/google/android/exoplayer2/offline/SegmentDownloader.getSegments (Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/offline/FilterableManifest;Z)Ljava/util/List;
      // 18: astore 2
      // 19: bipush 0
      // 1a: istore 1
      // 1b: iload 1
      // 1c: aload 2
      // 1d: invokeinterface java/util/List.size ()I 1
      // 22: if_icmpge 4e
      // 25: aload 0
      // 26: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cache Lcom/google/android/exoplayer2/upstream/cache/Cache;
      // 29: aload 0
      // 2a: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cacheKeyFactory Lcom/google/android/exoplayer2/upstream/cache/CacheKeyFactory;
      // 2d: aload 2
      // 2e: iload 1
      // 2f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 34: checkcast com/google/android/exoplayer2/offline/SegmentDownloader$Segment
      // 37: getfield com/google/android/exoplayer2/offline/SegmentDownloader$Segment.dataSpec Lcom/google/android/exoplayer2/upstream/DataSpec;
      // 3a: invokeinterface com/google/android/exoplayer2/upstream/cache/CacheKeyFactory.buildCacheKey (Lcom/google/android/exoplayer2/upstream/DataSpec;)Ljava/lang/String; 2
      // 3f: invokeinterface com/google/android/exoplayer2/upstream/cache/Cache.removeResource (Ljava/lang/String;)V 2
      // 44: iinc 1 1
      // 47: goto 1b
      // 4a: astore 2
      // 4b: goto 72
      // 4e: aload 0
      // 4f: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cache Lcom/google/android/exoplayer2/upstream/cache/Cache;
      // 52: aload 0
      // 53: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cacheKeyFactory Lcom/google/android/exoplayer2/upstream/cache/CacheKeyFactory;
      // 56: aload 0
      // 57: getfield com/google/android/exoplayer2/offline/SegmentDownloader.manifestDataSpec Lcom/google/android/exoplayer2/upstream/DataSpec;
      // 5a: invokeinterface com/google/android/exoplayer2/upstream/cache/CacheKeyFactory.buildCacheKey (Lcom/google/android/exoplayer2/upstream/DataSpec;)Ljava/lang/String; 2
      // 5f: invokeinterface com/google/android/exoplayer2/upstream/cache/Cache.removeResource (Ljava/lang/String;)V 2
      // 64: goto 71
      // 67: astore 2
      // 68: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 6b: invokevirtual java/lang/Thread.interrupt ()V
      // 6e: goto 4e
      // 71: return
      // 72: aload 0
      // 73: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cache Lcom/google/android/exoplayer2/upstream/cache/Cache;
      // 76: aload 0
      // 77: getfield com/google/android/exoplayer2/offline/SegmentDownloader.cacheKeyFactory Lcom/google/android/exoplayer2/upstream/cache/CacheKeyFactory;
      // 7a: aload 0
      // 7b: getfield com/google/android/exoplayer2/offline/SegmentDownloader.manifestDataSpec Lcom/google/android/exoplayer2/upstream/DataSpec;
      // 7e: invokeinterface com/google/android/exoplayer2/upstream/cache/CacheKeyFactory.buildCacheKey (Lcom/google/android/exoplayer2/upstream/DataSpec;)Ljava/lang/String; 2
      // 83: invokeinterface com/google/android/exoplayer2/upstream/cache/Cache.removeResource (Ljava/lang/String;)V 2
      // 88: aload 2
      // 89: athrow
      // 8a: astore 2
      // 8b: goto 4e
   }

   private static final class ProgressNotifier implements CacheWriter$ProgressListener {
      private long bytesDownloaded;
      private final long contentLength;
      private final Downloader.ProgressListener progressListener;
      private int segmentsDownloaded;
      private final int totalSegments;

      public ProgressNotifier(Downloader.ProgressListener var1, long var2, int var4, long var5, int var7) {
         this.progressListener = var1;
         this.contentLength = var2;
         this.totalSegments = var4;
         this.bytesDownloaded = var5;
         this.segmentsDownloaded = var7;
      }

      private float getPercentDownloaded() {
         long var2 = this.contentLength;
         if (var2 != -1L && var2 != 0L) {
            return (float)this.bytesDownloaded * 100.0F / (float)var2;
         } else {
            int var1 = this.totalSegments;
            return var1 != 0 ? (float)this.segmentsDownloaded * 100.0F / (float)var1 : -1.0F;
         }
      }

      @Override
      public void onProgress(long var1, long var3, long var5) {
         var1 = this.bytesDownloaded + var5;
         this.bytesDownloaded = var1;
         this.progressListener.onProgress(this.contentLength, var1, this.getPercentDownloaded());
      }

      public void onSegmentDownloaded() {
         this.segmentsDownloaded++;
         this.progressListener.onProgress(this.contentLength, this.bytesDownloaded, this.getPercentDownloaded());
      }
   }

   protected static class Segment implements Comparable<SegmentDownloader.Segment> {
      public final DataSpec dataSpec;
      public final long startTimeUs;

      public Segment(long var1, DataSpec var3) {
         this.startTimeUs = var1;
         this.dataSpec = var3;
      }

      public int compareTo(SegmentDownloader.Segment var1) {
         return Util.compareLong(this.startTimeUs, var1.startTimeUs);
      }
   }

   private static final class SegmentDownloadRunnable extends RunnableFutureTask<Void, IOException> {
      private final CacheWriter cacheWriter;
      public final CacheDataSource dataSource;
      private final SegmentDownloader.ProgressNotifier progressNotifier;
      public final SegmentDownloader.Segment segment;
      public final byte[] temporaryBuffer;

      public SegmentDownloadRunnable(SegmentDownloader.Segment var1, CacheDataSource var2, SegmentDownloader.ProgressNotifier var3, byte[] var4) {
         this.segment = var1;
         this.dataSource = var2;
         this.progressNotifier = var3;
         this.temporaryBuffer = var4;
         this.cacheWriter = new CacheWriter(var2, var1.dataSpec, var4, var3);
      }

      @Override
      protected void cancelWork() {
         this.cacheWriter.cancel();
      }

      protected Void doWork() throws IOException {
         this.cacheWriter.cache();
         SegmentDownloader.ProgressNotifier var1 = this.progressNotifier;
         if (var1 != null) {
            var1.onSegmentDownloaded();
         }

         return null;
      }
   }
}
