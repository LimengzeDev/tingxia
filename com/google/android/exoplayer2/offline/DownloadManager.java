package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.upstream.DataSource.Factory;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

public final class DownloadManager {
   public static final int DEFAULT_MAX_PARALLEL_DOWNLOADS = 3;
   public static final int DEFAULT_MIN_RETRY_COUNT = 5;
   public static final Requirements DEFAULT_REQUIREMENTS = new Requirements(1);
   private static final int MSG_ADD_DOWNLOAD = 6;
   private static final int MSG_CONTENT_LENGTH_CHANGED = 10;
   private static final int MSG_DOWNLOAD_UPDATE = 2;
   private static final int MSG_INITIALIZE = 0;
   private static final int MSG_INITIALIZED = 0;
   private static final int MSG_PROCESSED = 1;
   private static final int MSG_RELEASE = 12;
   private static final int MSG_REMOVE_ALL_DOWNLOADS = 8;
   private static final int MSG_REMOVE_DOWNLOAD = 7;
   private static final int MSG_SET_DOWNLOADS_PAUSED = 1;
   private static final int MSG_SET_MAX_PARALLEL_DOWNLOADS = 4;
   private static final int MSG_SET_MIN_RETRY_COUNT = 5;
   private static final int MSG_SET_NOT_MET_REQUIREMENTS = 2;
   private static final int MSG_SET_STOP_REASON = 3;
   private static final int MSG_TASK_STOPPED = 9;
   private static final int MSG_UPDATE_PROGRESS = 11;
   private static final String TAG = "DownloadManager";
   private int activeTaskCount;
   private final Handler applicationHandler;
   private final Context context;
   private final WritableDownloadIndex downloadIndex;
   private List<Download> downloads;
   private boolean downloadsPaused;
   private boolean initialized;
   private final DownloadManager.InternalHandler internalHandler;
   private final CopyOnWriteArraySet<DownloadManager.Listener> listeners;
   private int maxParallelDownloads;
   private int minRetryCount;
   private int notMetRequirements;
   private int pendingMessages;
   private final RequirementsWatcher.Listener requirementsListener;
   private RequirementsWatcher requirementsWatcher;
   private boolean waitingForRequirements;

   @Deprecated
   public DownloadManager(Context var1, DatabaseProvider var2, Cache var3, Factory var4) {
      this(var1, var2, var3, var4, DefaultDownloaderFactory$$ExternalSyntheticLambda0.INSTANCE);
   }

   public DownloadManager(Context var1, DatabaseProvider var2, Cache var3, Factory var4, Executor var5) {
      this(
         var1,
         new DefaultDownloadIndex(var2),
         new DefaultDownloaderFactory(
            new com.google.android.exoplayer2.upstream.cache.CacheDataSource.Factory().setCache(var3).setUpstreamDataSourceFactory(var4), var5
         )
      );
   }

   public DownloadManager(Context var1, WritableDownloadIndex var2, DownloaderFactory var3) {
      this.context = var1.getApplicationContext();
      this.downloadIndex = var2;
      this.maxParallelDownloads = 3;
      this.minRetryCount = 5;
      this.downloadsPaused = true;
      this.downloads = Collections.emptyList();
      this.listeners = new CopyOnWriteArraySet<>();
      Handler var5 = Util.createHandlerForCurrentOrMainLooper(new DownloadManager$$ExternalSyntheticLambda0(this));
      this.applicationHandler = var5;
      HandlerThread var6 = new HandlerThread("ExoPlayer:DownloadManager");
      var6.start();
      DownloadManager.InternalHandler var8 = new DownloadManager.InternalHandler(
         var6, var2, var3, var5, this.maxParallelDownloads, this.minRetryCount, this.downloadsPaused
      );
      this.internalHandler = var8;
      DownloadManager$$ExternalSyntheticLambda1 var9 = new DownloadManager$$ExternalSyntheticLambda1(this);
      this.requirementsListener = var9;
      RequirementsWatcher var7 = new RequirementsWatcher(var1, var9, DEFAULT_REQUIREMENTS);
      this.requirementsWatcher = var7;
      int var4 = var7.start();
      this.notMetRequirements = var4;
      this.pendingMessages = 1;
      var8.obtainMessage(0, var4, 0).sendToTarget();
   }

   private boolean handleMainMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               throw new IllegalStateException();
            }

            this.onDownloadUpdate((DownloadManager.DownloadUpdate)var1.obj);
         } else {
            this.onMessageProcessed(var1.arg1, var1.arg2);
         }
      } else {
         this.onInitialized((List<Download>)var1.obj);
      }

      return true;
   }

   static Download mergeRequest(Download var0, DownloadRequest var1, int var2, long var3) {
      int var5 = var0.state;
      long var6;
      if (var5 != 5 && !var0.isTerminalState()) {
         var6 = var0.startTimeMs;
      } else {
         var6 = var3;
      }

      byte var8;
      if (var5 == 5 || var5 == 7) {
         var8 = 7;
      } else if (var2 != 0) {
         var8 = 1;
      } else {
         var8 = 0;
      }

      return new Download(var0.request.copyWithMergedRequest(var1), var8, var6, var3, -1L, var2, 0);
   }

   private void notifyWaitingForRequirementsChanged() {
      Iterator var1 = this.listeners.iterator();

      while (var1.hasNext()) {
         ((DownloadManager.Listener)var1.next()).onWaitingForRequirementsChanged(this, this.waitingForRequirements);
      }
   }

   private void onDownloadUpdate(DownloadManager.DownloadUpdate var1) {
      this.downloads = Collections.unmodifiableList(var1.downloads);
      Download var3 = var1.download;
      boolean var2 = this.updateWaitingForRequirements();
      if (var1.isRemove) {
         Iterator var5 = this.listeners.iterator();

         while (var5.hasNext()) {
            ((DownloadManager.Listener)var5.next()).onDownloadRemoved(this, var3);
         }
      } else {
         Iterator var4 = this.listeners.iterator();

         while (var4.hasNext()) {
            ((DownloadManager.Listener)var4.next()).onDownloadChanged(this, var3, var1.finalException);
         }
      }

      if (var2) {
         this.notifyWaitingForRequirementsChanged();
      }
   }

   private void onInitialized(List<Download> var1) {
      this.initialized = true;
      this.downloads = Collections.unmodifiableList(var1);
      boolean var2 = this.updateWaitingForRequirements();
      Iterator var3 = this.listeners.iterator();

      while (var3.hasNext()) {
         ((DownloadManager.Listener)var3.next()).onInitialized(this);
      }

      if (var2) {
         this.notifyWaitingForRequirementsChanged();
      }
   }

   private void onMessageProcessed(int var1, int var2) {
      this.pendingMessages -= var1;
      this.activeTaskCount = var2;
      if (this.isIdle()) {
         Iterator var3 = this.listeners.iterator();

         while (var3.hasNext()) {
            ((DownloadManager.Listener)var3.next()).onIdle(this);
         }
      }
   }

   private void onRequirementsStateChanged(RequirementsWatcher var1, int var2) {
      Requirements var4 = var1.getRequirements();
      if (this.notMetRequirements != var2) {
         this.notMetRequirements = var2;
         this.pendingMessages++;
         this.internalHandler.obtainMessage(2, var2, 0).sendToTarget();
      }

      boolean var3 = this.updateWaitingForRequirements();
      Iterator var5 = this.listeners.iterator();

      while (var5.hasNext()) {
         ((DownloadManager.Listener)var5.next()).onRequirementsStateChanged(this, var4, var2);
      }

      if (var3) {
         this.notifyWaitingForRequirementsChanged();
      }
   }

   private void setDownloadsPaused(boolean var1) {
      if (this.downloadsPaused != var1) {
         this.downloadsPaused = (boolean)var1;
         this.pendingMessages++;
         this.internalHandler.obtainMessage(1, var1, 0).sendToTarget();
         boolean var2 = this.updateWaitingForRequirements();
         Iterator var3 = this.listeners.iterator();

         while (var3.hasNext()) {
            ((DownloadManager.Listener)var3.next()).onDownloadsPausedChanged(this, (boolean)var1);
         }

         if (var2) {
            this.notifyWaitingForRequirementsChanged();
         }
      }
   }

   private boolean updateWaitingForRequirements() {
      boolean var3;
      boolean var4;
      label28: {
         var4 = this.downloadsPaused;
         var3 = true;
         if (!var4 && this.notMetRequirements != 0) {
            for (int var1 = 0; var1 < this.downloads.size(); var1++) {
               if (this.downloads.get(var1).state == 0) {
                  var4 = true;
                  break label28;
               }
            }
         }

         var4 = false;
      }

      if (this.waitingForRequirements == var4) {
         var3 = false;
      }

      this.waitingForRequirements = var4;
      return var3;
   }

   public void addDownload(DownloadRequest var1) {
      this.addDownload(var1, 0);
   }

   public void addDownload(DownloadRequest var1, int var2) {
      this.pendingMessages++;
      this.internalHandler.obtainMessage(6, var2, 0, var1).sendToTarget();
   }

   public void addListener(DownloadManager.Listener var1) {
      Assertions.checkNotNull(var1);
      this.listeners.add(var1);
   }

   public Looper getApplicationLooper() {
      return this.applicationHandler.getLooper();
   }

   public List<Download> getCurrentDownloads() {
      return this.downloads;
   }

   public DownloadIndex getDownloadIndex() {
      return this.downloadIndex;
   }

   public boolean getDownloadsPaused() {
      return this.downloadsPaused;
   }

   public int getMaxParallelDownloads() {
      return this.maxParallelDownloads;
   }

   public int getMinRetryCount() {
      return this.minRetryCount;
   }

   public int getNotMetRequirements() {
      return this.notMetRequirements;
   }

   public Requirements getRequirements() {
      return this.requirementsWatcher.getRequirements();
   }

   public boolean isIdle() {
      boolean var1;
      if (this.activeTaskCount == 0 && this.pendingMessages == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isInitialized() {
      return this.initialized;
   }

   public boolean isWaitingForRequirements() {
      return this.waitingForRequirements;
   }

   public void pauseDownloads() {
      this.setDownloadsPaused(true);
   }

   public void release() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/offline/DownloadManager.internalHandler Lcom/google/android/exoplayer2/offline/DownloadManager$InternalHandler;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/offline/DownloadManager.internalHandler Lcom/google/android/exoplayer2/offline/DownloadManager$InternalHandler;
      // 0b: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.released Z
      // 0e: ifeq 14
      // 11: aload 3
      // 12: monitorexit
      // 13: return
      // 14: aload 0
      // 15: getfield com/google/android/exoplayer2/offline/DownloadManager.internalHandler Lcom/google/android/exoplayer2/offline/DownloadManager$InternalHandler;
      // 18: bipush 12
      // 1a: invokevirtual com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.sendEmptyMessage (I)Z
      // 1d: pop
      // 1e: bipush 0
      // 1f: istore 1
      // 20: aload 0
      // 21: getfield com/google/android/exoplayer2/offline/DownloadManager.internalHandler Lcom/google/android/exoplayer2/offline/DownloadManager$InternalHandler;
      // 24: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.released Z
      // 27: istore 2
      // 28: iload 2
      // 29: ifne 3d
      // 2c: aload 0
      // 2d: getfield com/google/android/exoplayer2/offline/DownloadManager.internalHandler Lcom/google/android/exoplayer2/offline/DownloadManager$InternalHandler;
      // 30: invokevirtual java/lang/Object.wait ()V
      // 33: goto 20
      // 36: astore 4
      // 38: bipush 1
      // 39: istore 1
      // 3a: goto 20
      // 3d: iload 1
      // 3e: ifeq 47
      // 41: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 44: invokevirtual java/lang/Thread.interrupt ()V
      // 47: aload 0
      // 48: getfield com/google/android/exoplayer2/offline/DownloadManager.applicationHandler Landroid/os/Handler;
      // 4b: aconst_null
      // 4c: invokevirtual android/os/Handler.removeCallbacksAndMessages (Ljava/lang/Object;)V
      // 4f: aload 0
      // 50: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 53: putfield com/google/android/exoplayer2/offline/DownloadManager.downloads Ljava/util/List;
      // 56: aload 0
      // 57: bipush 0
      // 58: putfield com/google/android/exoplayer2/offline/DownloadManager.pendingMessages I
      // 5b: aload 0
      // 5c: bipush 0
      // 5d: putfield com/google/android/exoplayer2/offline/DownloadManager.activeTaskCount I
      // 60: aload 0
      // 61: bipush 0
      // 62: putfield com/google/android/exoplayer2/offline/DownloadManager.initialized Z
      // 65: aload 0
      // 66: bipush 0
      // 67: putfield com/google/android/exoplayer2/offline/DownloadManager.notMetRequirements I
      // 6a: aload 0
      // 6b: bipush 0
      // 6c: putfield com/google/android/exoplayer2/offline/DownloadManager.waitingForRequirements Z
      // 6f: aload 3
      // 70: monitorexit
      // 71: return
      // 72: astore 4
      // 74: aload 3
      // 75: monitorexit
      // 76: aload 4
      // 78: athrow
   }

   public void removeAllDownloads() {
      this.pendingMessages++;
      this.internalHandler.obtainMessage(8).sendToTarget();
   }

   public void removeDownload(String var1) {
      this.pendingMessages++;
      this.internalHandler.obtainMessage(7, var1).sendToTarget();
   }

   public void removeListener(DownloadManager.Listener var1) {
      this.listeners.remove(var1);
   }

   public void resumeDownloads() {
      this.setDownloadsPaused(false);
   }

   public void setMaxParallelDownloads(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      if (this.maxParallelDownloads != var1) {
         this.maxParallelDownloads = var1;
         this.pendingMessages++;
         this.internalHandler.obtainMessage(4, var1, 0).sendToTarget();
      }
   }

   public void setMinRetryCount(int var1) {
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      if (this.minRetryCount != var1) {
         this.minRetryCount = var1;
         this.pendingMessages++;
         this.internalHandler.obtainMessage(5, var1, 0).sendToTarget();
      }
   }

   public void setRequirements(Requirements var1) {
      if (!var1.equals(this.requirementsWatcher.getRequirements())) {
         this.requirementsWatcher.stop();
         RequirementsWatcher var3 = new RequirementsWatcher(this.context, this.requirementsListener, var1);
         this.requirementsWatcher = var3;
         int var2 = var3.start();
         this.onRequirementsStateChanged(this.requirementsWatcher, var2);
      }
   }

   public void setStopReason(String var1, int var2) {
      this.pendingMessages++;
      this.internalHandler.obtainMessage(3, var2, 0, var1).sendToTarget();
   }

   private static final class DownloadUpdate {
      public final Download download;
      public final List<Download> downloads;
      public final Exception finalException;
      public final boolean isRemove;

      public DownloadUpdate(Download var1, boolean var2, List<Download> var3, Exception var4) {
         this.download = var1;
         this.isRemove = var2;
         this.downloads = var3;
         this.finalException = var4;
      }
   }

   private static final class InternalHandler extends Handler {
      private static final int UPDATE_PROGRESS_INTERVAL_MS = 5000;
      private int activeDownloadTaskCount;
      private final HashMap<String, DownloadManager.Task> activeTasks;
      private final WritableDownloadIndex downloadIndex;
      private final DownloaderFactory downloaderFactory;
      private final ArrayList<Download> downloads;
      private boolean downloadsPaused;
      private final Handler mainHandler;
      private int maxParallelDownloads;
      private int minRetryCount;
      private int notMetRequirements;
      public boolean released;
      private final HandlerThread thread;

      public InternalHandler(HandlerThread var1, WritableDownloadIndex var2, DownloaderFactory var3, Handler var4, int var5, int var6, boolean var7) {
         super(var1.getLooper());
         this.thread = var1;
         this.downloadIndex = var2;
         this.downloaderFactory = var3;
         this.mainHandler = var4;
         this.maxParallelDownloads = var5;
         this.minRetryCount = var6;
         this.downloadsPaused = var7;
         this.downloads = new ArrayList<>();
         this.activeTasks = new HashMap<>();
      }

      private void addDownload(DownloadRequest var1, int var2) {
         Download var6 = this.getDownload(var1.id, true);
         long var4 = System.currentTimeMillis();
         if (var6 != null) {
            this.putDownload(DownloadManager.mergeRequest(var6, var1, var2, var4));
         } else {
            byte var3;
            if (var2 != 0) {
               var3 = 1;
            } else {
               var3 = 0;
            }

            this.putDownload(new Download(var1, var3, var4, var4, -1L, var2, 0));
         }

         this.syncTasks();
      }

      private boolean canDownloadsRun() {
         boolean var1;
         if (!this.downloadsPaused && this.notMetRequirements == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private static int compareStartTimes(Download var0, Download var1) {
         return Util.compareLong(var0.startTimeMs, var1.startTimeMs);
      }

      private static Download copyDownloadWithState(Download var0, int var1, int var2) {
         return new Download(var0.request, var1, var0.startTimeMs, System.currentTimeMillis(), var0.contentLength, var2, 0, var0.progress);
      }

      private Download getDownload(String var1, boolean var2) {
         int var3 = this.getDownloadIndex(var1);
         if (var3 != -1) {
            return this.downloads.get(var3);
         } else {
            if (var2) {
               try {
                  return this.downloadIndex.getDownload(var1);
               } catch (IOException var5) {
                  var1 = String.valueOf(var1);
                  if (var1.length() != 0) {
                     var1 = "Failed to load download: ".concat(var1);
                  } else {
                     var1 = new String("Failed to load download: ");
                  }

                  Log.e("DownloadManager", var1, var5);
               }
            }

            return null;
         }
      }

      private int getDownloadIndex(String var1) {
         for (int var2 = 0; var2 < this.downloads.size(); var2++) {
            if (this.downloads.get(var2).request.id.equals(var1)) {
               return var2;
            }
         }

         return -1;
      }

      private void initialize(int param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: iload 1
         // 02: putfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.notMetRequirements I
         // 05: aconst_null
         // 06: astore 5
         // 08: aconst_null
         // 09: astore 4
         // 0b: aload 4
         // 0d: astore 3
         // 0e: aload 5
         // 10: astore 2
         // 11: aload 0
         // 12: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.downloadIndex Lcom/google/android/exoplayer2/offline/WritableDownloadIndex;
         // 15: invokeinterface com/google/android/exoplayer2/offline/WritableDownloadIndex.setDownloadingStatesToQueued ()V 1
         // 1a: aload 4
         // 1c: astore 3
         // 1d: aload 5
         // 1f: astore 2
         // 20: aload 0
         // 21: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.downloadIndex Lcom/google/android/exoplayer2/offline/WritableDownloadIndex;
         // 24: bipush 5
         // 25: newarray 10
         // 27: dup
         // 28: bipush 0
         // 29: bipush 0
         // 2a: iastore
         // 2b: dup
         // 2c: bipush 1
         // 2d: bipush 1
         // 2e: iastore
         // 2f: dup
         // 30: bipush 2
         // 31: bipush 2
         // 32: iastore
         // 33: dup
         // 34: bipush 3
         // 35: bipush 5
         // 36: iastore
         // 37: dup
         // 38: bipush 4
         // 39: bipush 7
         // 3b: iastore
         // 3c: invokeinterface com/google/android/exoplayer2/offline/WritableDownloadIndex.getDownloads ([I)Lcom/google/android/exoplayer2/offline/DownloadCursor; 2
         // 41: astore 4
         // 43: aload 4
         // 45: astore 3
         // 46: aload 4
         // 48: astore 2
         // 49: aload 4
         // 4b: astore 5
         // 4d: aload 4
         // 4f: invokeinterface com/google/android/exoplayer2/offline/DownloadCursor.moveToNext ()Z 1
         // 54: ifeq 8c
         // 57: aload 4
         // 59: astore 3
         // 5a: aload 4
         // 5c: astore 2
         // 5d: aload 0
         // 5e: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.downloads Ljava/util/ArrayList;
         // 61: aload 4
         // 63: invokeinterface com/google/android/exoplayer2/offline/DownloadCursor.getDownload ()Lcom/google/android/exoplayer2/offline/Download; 1
         // 68: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
         // 6b: pop
         // 6c: goto 43
         // 6f: astore 2
         // 70: goto ae
         // 73: astore 4
         // 75: aload 2
         // 76: astore 3
         // 77: ldc "DownloadManager"
         // 79: ldc "Failed to load index."
         // 7b: aload 4
         // 7d: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
         // 80: aload 2
         // 81: astore 3
         // 82: aload 0
         // 83: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.downloads Ljava/util/ArrayList;
         // 86: invokevirtual java/util/ArrayList.clear ()V
         // 89: aload 2
         // 8a: astore 5
         // 8c: aload 5
         // 8e: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 91: new java/util/ArrayList
         // 94: dup
         // 95: aload 0
         // 96: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.downloads Ljava/util/ArrayList;
         // 99: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
         // 9c: astore 2
         // 9d: aload 0
         // 9e: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.mainHandler Landroid/os/Handler;
         // a1: bipush 0
         // a2: aload 2
         // a3: invokevirtual android/os/Handler.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
         // a6: invokevirtual android/os/Message.sendToTarget ()V
         // a9: aload 0
         // aa: invokespecial com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.syncTasks ()V
         // ad: return
         // ae: aload 3
         // af: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // b2: aload 2
         // b3: athrow
      }

      private void onContentLengthChanged(DownloadManager.Task var1, long var2) {
         Download var4 = (Download)Assertions.checkNotNull(this.getDownload(var1.request.id, false));
         if (var2 != var4.contentLength && var2 != -1L) {
            this.putDownload(
               new Download(var4.request, var4.state, var4.startTimeMs, System.currentTimeMillis(), var2, var4.stopReason, var4.failureReason, var4.progress)
            );
         }
      }

      private void onDownloadTaskStopped(Download var1, Exception var2) {
         DownloadRequest var12 = var1.request;
         byte var3;
         if (var2 == null) {
            var3 = 3;
         } else {
            var3 = 4;
         }

         long var10 = var1.startTimeMs;
         long var8 = System.currentTimeMillis();
         long var6 = var1.contentLength;
         int var5 = var1.stopReason;
         byte var4;
         if (var2 == null) {
            var4 = 0;
         } else {
            var4 = 1;
         }

         var1 = new Download(var12, var3, var10, var8, var6, var5, var4, var1.progress);
         this.downloads.remove(this.getDownloadIndex(var1.request.id));

         try {
            this.downloadIndex.putDownload(var1);
         } catch (IOException var13) {
            Log.e("DownloadManager", "Failed to update index.", var13);
         }

         DownloadManager.DownloadUpdate var15 = new DownloadManager.DownloadUpdate(var1, false, new ArrayList<>(this.downloads), var2);
         this.mainHandler.obtainMessage(2, var15).sendToTarget();
      }

      private void onRemoveTaskStopped(Download var1) {
         int var3 = var1.state;
         int var2 = 1;
         if (var3 == 7) {
            if (var1.stopReason == 0) {
               var2 = 0;
            }

            this.putDownloadWithState(var1, var2, var1.stopReason);
            this.syncTasks();
         } else {
            var2 = this.getDownloadIndex(var1.request.id);
            this.downloads.remove(var2);

            try {
               this.downloadIndex.removeDownload(var1.request.id);
            } catch (IOException var5) {
               Log.e("DownloadManager", "Failed to remove from database");
            }

            DownloadManager.DownloadUpdate var6 = new DownloadManager.DownloadUpdate(var1, true, new ArrayList<>(this.downloads), null);
            this.mainHandler.obtainMessage(2, var6).sendToTarget();
         }
      }

      private void onTaskStopped(DownloadManager.Task var1) {
         String var5 = var1.request.id;
         this.activeTasks.remove(var5);
         boolean var3 = var1.isRemove;
         if (!var3) {
            int var2 = this.activeDownloadTaskCount - 1;
            this.activeDownloadTaskCount = var2;
            if (var2 == 0) {
               this.removeMessages(11);
            }
         }

         if (var1.isCanceled) {
            this.syncTasks();
         } else {
            Exception var4 = var1.finalException;
            if (var4 != null) {
               String var7 = String.valueOf(var1.request);
               StringBuilder var6 = new StringBuilder(String.valueOf(var7).length() + 20);
               var6.append("Task failed: ");
               var6.append(var7);
               var6.append(", ");
               var6.append(var3);
               Log.e("DownloadManager", var6.toString(), var4);
            }

            Download var8 = (Download)Assertions.checkNotNull(this.getDownload(var5, false));
            int var9 = var8.state;
            if (var9 != 2) {
               if (var9 != 5 && var9 != 7) {
                  throw new IllegalStateException();
               }

               Assertions.checkState(var3);
               this.onRemoveTaskStopped(var8);
            } else {
               Assertions.checkState(var3 ^ true);
               this.onDownloadTaskStopped(var8, var4);
            }

            this.syncTasks();
         }
      }

      private Download putDownload(Download var1) {
         int var3 = var1.state;
         boolean var2 = true;
         boolean var4;
         if (var3 != 3 && var1.state != 4) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkState(var4);
         var3 = this.getDownloadIndex(var1.request.id);
         if (var3 == -1) {
            this.downloads.add(var1);
            Collections.sort(this.downloads, DownloadManager$InternalHandler$$ExternalSyntheticLambda0.INSTANCE);
         } else {
            if (var1.startTimeMs == this.downloads.get(var3).startTimeMs) {
               var2 = false;
            }

            this.downloads.set(var3, var1);
            if (var2) {
               Collections.sort(this.downloads, DownloadManager$InternalHandler$$ExternalSyntheticLambda0.INSTANCE);
            }
         }

         try {
            this.downloadIndex.putDownload(var1);
         } catch (IOException var6) {
            Log.e("DownloadManager", "Failed to update index.", var6);
         }

         DownloadManager.DownloadUpdate var5 = new DownloadManager.DownloadUpdate(var1, false, new ArrayList<>(this.downloads), null);
         this.mainHandler.obtainMessage(2, var5).sendToTarget();
         return var1;
      }

      private Download putDownloadWithState(Download var1, int var2, int var3) {
         boolean var4;
         if (var2 != 3 && var2 != 4) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkState(var4);
         return this.putDownload(copyDownloadWithState(var1, var2, var3));
      }

      private void release() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.activeTasks Ljava/util/HashMap;
         // 04: invokevirtual java/util/HashMap.values ()Ljava/util/Collection;
         // 07: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
         // 0c: astore 1
         // 0d: aload 1
         // 0e: invokeinterface java/util/Iterator.hasNext ()Z 1
         // 13: ifeq 26
         // 16: aload 1
         // 17: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // 1c: checkcast com/google/android/exoplayer2/offline/DownloadManager$Task
         // 1f: bipush 1
         // 20: invokevirtual com/google/android/exoplayer2/offline/DownloadManager$Task.cancel (Z)V
         // 23: goto 0d
         // 26: aload 0
         // 27: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.downloadIndex Lcom/google/android/exoplayer2/offline/WritableDownloadIndex;
         // 2a: invokeinterface com/google/android/exoplayer2/offline/WritableDownloadIndex.setDownloadingStatesToQueued ()V 1
         // 2f: goto 3c
         // 32: astore 1
         // 33: ldc "DownloadManager"
         // 35: ldc_w "Failed to update index."
         // 38: aload 1
         // 39: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
         // 3c: aload 0
         // 3d: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.downloads Ljava/util/ArrayList;
         // 40: invokevirtual java/util/ArrayList.clear ()V
         // 43: aload 0
         // 44: getfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.thread Landroid/os/HandlerThread;
         // 47: invokevirtual android/os/HandlerThread.quit ()Z
         // 4a: pop
         // 4b: aload 0
         // 4c: monitorenter
         // 4d: aload 0
         // 4e: bipush 1
         // 4f: putfield com/google/android/exoplayer2/offline/DownloadManager$InternalHandler.released Z
         // 52: aload 0
         // 53: invokevirtual java/lang/Object.notifyAll ()V
         // 56: aload 0
         // 57: monitorexit
         // 58: return
         // 59: astore 1
         // 5a: aload 0
         // 5b: monitorexit
         // 5c: aload 1
         // 5d: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void removeAllDownloads() {
         ArrayList var2 = new ArrayList();

         label202: {
            label201: {
               DownloadCursor var4;
               try {
                  var4 = this.downloadIndex.getDownloads(new int[]{3, 4});
               } catch (IOException var24) {
                  boolean var10001 = false;
                  break label201;
               }

               while (true) {
                  try {
                     if (var4.moveToNext()) {
                        var2.add(var4.getDownload());
                        continue;
                     }
                  } catch (Throwable var25) {
                     Throwable var3 = var25;
                     if (var4 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var22) {
                           Throwable var31 = var22;

                           label181:
                           try {
                              var3.addSuppressed(var31);
                              break label181;
                           } catch (IOException var21) {
                              boolean var32 = false;
                              break;
                           }
                        }
                     }

                     try {
                        throw var3;
                     } catch (IOException var20) {
                        boolean var33 = false;
                        break;
                     }
                  }

                  if (var4 == null) {
                     break label202;
                  }

                  try {
                     var4.close();
                     break label202;
                  } catch (IOException var23) {
                     boolean var34 = false;
                     break;
                  }
               }
            }

            Log.e("DownloadManager", "Failed to load downloads.");
         }

         for (int var1 = 0; var1 < this.downloads.size(); var1++) {
            ArrayList var29 = this.downloads;
            var29.set(var1, copyDownloadWithState((Download)var29.get(var1), 5, 0));
         }

         for (int var26 = 0; var26 < var2.size(); var26++) {
            this.downloads.add(copyDownloadWithState((Download)var2.get(var26), 5, 0));
         }

         Collections.sort(this.downloads, DownloadManager$InternalHandler$$ExternalSyntheticLambda0.INSTANCE);

         try {
            this.downloadIndex.setStatesToRemoving();
         } catch (IOException var19) {
            Log.e("DownloadManager", "Failed to update index.", var19);
         }

         ArrayList var30 = new ArrayList<>(this.downloads);

         for (int var27 = 0; var27 < this.downloads.size(); var27++) {
            DownloadManager.DownloadUpdate var28 = new DownloadManager.DownloadUpdate(this.downloads.get(var27), false, var30, null);
            this.mainHandler.obtainMessage(2, var28).sendToTarget();
         }

         this.syncTasks();
      }

      private void removeDownload(String var1) {
         Download var2 = this.getDownload(var1, true);
         if (var2 == null) {
            var1 = String.valueOf(var1);
            if (var1.length() != 0) {
               var1 = "Failed to remove nonexistent download: ".concat(var1);
            } else {
               var1 = new String("Failed to remove nonexistent download: ");
            }

            Log.e("DownloadManager", var1);
         } else {
            this.putDownloadWithState(var2, 5, 0);
            this.syncTasks();
         }
      }

      private void setDownloadsPaused(boolean var1) {
         this.downloadsPaused = var1;
         this.syncTasks();
      }

      private void setMaxParallelDownloads(int var1) {
         this.maxParallelDownloads = var1;
         this.syncTasks();
      }

      private void setMinRetryCount(int var1) {
         this.minRetryCount = var1;
      }

      private void setNotMetRequirements(int var1) {
         this.notMetRequirements = var1;
         this.syncTasks();
      }

      private void setStopReason(Download var1, int var2) {
         if (var2 == 0) {
            if (var1.state == 1) {
               this.putDownloadWithState(var1, 0, 0);
            }
         } else if (var2 != var1.stopReason) {
            int var3;
            label17: {
               int var4 = var1.state;
               if (var4 != 0) {
                  var3 = var4;
                  if (var4 != 2) {
                     break label17;
                  }
               }

               var3 = 1;
            }

            this.putDownload(new Download(var1.request, var3, var1.startTimeMs, System.currentTimeMillis(), var1.contentLength, var2, 0, var1.progress));
         }
      }

      private void setStopReason(String var1, int var2) {
         int var3 = 0;
         if (var1 != null) {
            Download var4 = this.getDownload(var1, false);
            if (var4 != null) {
               this.setStopReason(var4, var2);
            } else {
               try {
                  this.downloadIndex.setStopReason(var1, var2);
               } catch (IOException var6) {
                  var1 = String.valueOf(var1);
                  if (var1.length() != 0) {
                     var1 = "Failed to set manual stop reason: ".concat(var1);
                  } else {
                     var1 = new String("Failed to set manual stop reason: ");
                  }

                  Log.e("DownloadManager", var1, var6);
               }
            }
         } else {
            while (var3 < this.downloads.size()) {
               this.setStopReason(this.downloads.get(var3), var2);
               var3++;
            }

            try {
               this.downloadIndex.setStopReason(var2);
            } catch (IOException var5) {
               Log.e("DownloadManager", "Failed to set manual stop reason", var5);
            }
         }

         this.syncTasks();
      }

      private void syncDownloadingDownload(DownloadManager.Task var1, Download var2, int var3) {
         Assertions.checkState(var1.isRemove ^ true);
         if (!this.canDownloadsRun() || var3 >= this.maxParallelDownloads) {
            this.putDownloadWithState(var2, 0, 0);
            var1.cancel(false);
         }
      }

      private DownloadManager.Task syncQueuedDownload(DownloadManager.Task var1, Download var2) {
         if (var1 != null) {
            Assertions.checkState(var1.isRemove ^ true);
            var1.cancel(false);
            return var1;
         } else if (this.canDownloadsRun() && this.activeDownloadTaskCount < this.maxParallelDownloads) {
            Download var4 = this.putDownloadWithState(var2, 2, 0);
            Downloader var5 = this.downloaderFactory.createDownloader(var4.request);
            DownloadManager.Task var6 = new DownloadManager.Task(var4.request, var5, var4.progress, false, this.minRetryCount, this);
            this.activeTasks.put(var4.request.id, var6);
            int var3 = this.activeDownloadTaskCount++;
            if (var3 == 0) {
               this.sendEmptyMessageDelayed(11, 5000L);
            }

            var6.start();
            return var6;
         } else {
            return null;
         }
      }

      private void syncRemovingDownload(DownloadManager.Task var1, Download var2) {
         if (var1 != null) {
            if (!var1.isRemove) {
               var1.cancel(false);
            }
         } else {
            Downloader var3 = this.downloaderFactory.createDownloader(var2.request);
            var1 = new DownloadManager.Task(var2.request, var3, var2.progress, true, this.minRetryCount, this);
            this.activeTasks.put(var2.request.id, var1);
            var1.start();
         }
      }

      private void syncStoppedDownload(DownloadManager.Task var1) {
         if (var1 != null) {
            Assertions.checkState(var1.isRemove ^ true);
            var1.cancel(false);
         }
      }

      private void syncTasks() {
         int var1 = 0;
         int var2 = 0;

         while (var1 < this.downloads.size()) {
            Download var5 = this.downloads.get(var1);
            DownloadManager.Task var4 = this.activeTasks.get(var5.request.id);
            int var3 = var5.state;
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     if (var3 != 5 && var3 != 7) {
                        throw new IllegalStateException();
                     }

                     this.syncRemovingDownload(var4, var5);
                  } else {
                     Assertions.checkNotNull(var4);
                     this.syncDownloadingDownload(var4, var5, var2);
                  }
               } else {
                  this.syncStoppedDownload(var4);
               }
            } else {
               var4 = this.syncQueuedDownload(var4, var5);
            }

            var3 = var2;
            if (var4 != null) {
               var3 = var2;
               if (!var4.isRemove) {
                  var3 = var2 + 1;
               }
            }

            var1++;
            var2 = var3;
         }
      }

      private void updateProgress() {
         for (int var1 = 0; var1 < this.downloads.size(); var1++) {
            Download var2 = this.downloads.get(var1);
            if (var2.state == 2) {
               try {
                  this.downloadIndex.putDownload(var2);
               } catch (IOException var3) {
                  Log.e("DownloadManager", "Failed to update index.", var3);
               }
            }
         }

         this.sendEmptyMessageDelayed(11, 5000L);
      }

      public void handleMessage(Message var1) {
         byte var2;
         label35: {
            int var3 = var1.what;
            var2 = 0;
            boolean var4 = false;
            switch (var3) {
               case 0:
                  this.initialize(var1.arg1);
                  break;
               case 1:
                  if (var1.arg1 != 0) {
                     var4 = true;
                  }

                  this.setDownloadsPaused(var4);
                  break;
               case 2:
                  this.setNotMetRequirements(var1.arg1);
                  break;
               case 3:
                  this.setStopReason((String)var1.obj, var1.arg1);
                  break;
               case 4:
                  this.setMaxParallelDownloads(var1.arg1);
                  break;
               case 5:
                  this.setMinRetryCount(var1.arg1);
                  break;
               case 6:
                  this.addDownload((DownloadRequest)var1.obj, var1.arg1);
                  break;
               case 7:
                  this.removeDownload((String)var1.obj);
                  break;
               case 8:
                  this.removeAllDownloads();
                  break;
               case 9:
                  this.onTaskStopped((DownloadManager.Task)var1.obj);
                  break label35;
               case 10:
                  this.onContentLengthChanged((DownloadManager.Task)var1.obj, Util.toLong(var1.arg1, var1.arg2));
                  return;
               case 11:
                  this.updateProgress();
                  return;
               case 12:
                  this.release();
                  return;
               default:
                  throw new IllegalStateException();
            }

            var2 = 1;
         }

         this.mainHandler.obtainMessage(1, var2, this.activeTasks.size()).sendToTarget();
      }
   }

   public interface Listener {
      void onDownloadChanged(DownloadManager var1, Download var2, Exception var3);

      void onDownloadRemoved(DownloadManager var1, Download var2);

      void onDownloadsPausedChanged(DownloadManager var1, boolean var2);

      void onIdle(DownloadManager var1);

      void onInitialized(DownloadManager var1);

      void onRequirementsStateChanged(DownloadManager var1, Requirements var2, int var3);

      void onWaitingForRequirementsChanged(DownloadManager var1, boolean var2);
   }

   private static class Task extends Thread implements Downloader.ProgressListener {
      private long contentLength;
      private final DownloadProgress downloadProgress;
      private final Downloader downloader;
      private Exception finalException;
      private volatile DownloadManager.InternalHandler internalHandler;
      private volatile boolean isCanceled;
      private final boolean isRemove;
      private final int minRetryCount;
      private final DownloadRequest request;

      private Task(DownloadRequest var1, Downloader var2, DownloadProgress var3, boolean var4, int var5, DownloadManager.InternalHandler var6) {
         this.request = var1;
         this.downloader = var2;
         this.downloadProgress = var3;
         this.isRemove = var4;
         this.minRetryCount = var5;
         this.internalHandler = var6;
         this.contentLength = -1L;
      }

      private static int getRetryDelayMillis(int var0) {
         return Math.min((var0 - 1) * 1000, 5000);
      }

      public void cancel(boolean var1) {
         if (var1) {
            this.internalHandler = null;
         }

         if (!this.isCanceled) {
            this.isCanceled = true;
            this.downloader.cancel();
            this.interrupt();
         }
      }

      @Override
      public void onProgress(long var1, long var3, float var5) {
         this.downloadProgress.bytesDownloaded = var3;
         this.downloadProgress.percentDownloaded = var5;
         if (var1 != this.contentLength) {
            this.contentLength = var1;
            DownloadManager.InternalHandler var6 = this.internalHandler;
            if (var6 != null) {
               var6.obtainMessage(10, (int)(var1 >> 32), (int)var1, this).sendToTarget();
            }
         }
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
         // 00: aload 0
         // 01: getfield com/google/android/exoplayer2/offline/DownloadManager$Task.isRemove Z
         // 04: ifeq 13
         // 07: aload 0
         // 08: getfield com/google/android/exoplayer2/offline/DownloadManager$Task.downloader Lcom/google/android/exoplayer2/offline/Downloader;
         // 0b: invokeinterface com/google/android/exoplayer2/offline/Downloader.remove ()V 1
         // 10: goto 83
         // 13: ldc2_w -1
         // 16: lstore 4
         // 18: bipush 0
         // 19: istore 1
         // 1a: aload 0
         // 1b: getfield com/google/android/exoplayer2/offline/DownloadManager$Task.isCanceled Z
         // 1e: istore 8
         // 20: iload 8
         // 22: ifne 83
         // 25: aload 0
         // 26: getfield com/google/android/exoplayer2/offline/DownloadManager$Task.downloader Lcom/google/android/exoplayer2/offline/Downloader;
         // 29: aload 0
         // 2a: invokeinterface com/google/android/exoplayer2/offline/Downloader.download (Lcom/google/android/exoplayer2/offline/Downloader$ProgressListener;)V 2
         // 2f: goto 83
         // 32: astore 9
         // 34: aload 0
         // 35: getfield com/google/android/exoplayer2/offline/DownloadManager$Task.isCanceled Z
         // 38: ifne 1a
         // 3b: aload 0
         // 3c: getfield com/google/android/exoplayer2/offline/DownloadManager$Task.downloadProgress Lcom/google/android/exoplayer2/offline/DownloadProgress;
         // 3f: getfield com/google/android/exoplayer2/offline/DownloadProgress.bytesDownloaded J
         // 42: lstore 6
         // 44: lload 4
         // 46: lstore 2
         // 47: lload 6
         // 49: lload 4
         // 4b: lcmp
         // 4c: ifeq 54
         // 4f: lload 6
         // 51: lstore 2
         // 52: bipush 0
         // 53: istore 1
         // 54: iinc 1 1
         // 57: iload 1
         // 58: aload 0
         // 59: getfield com/google/android/exoplayer2/offline/DownloadManager$Task.minRetryCount I
         // 5c: if_icmpgt 6d
         // 5f: iload 1
         // 60: invokestatic com/google/android/exoplayer2/offline/DownloadManager$Task.getRetryDelayMillis (I)I
         // 63: i2l
         // 64: invokestatic java/lang/Thread.sleep (J)V
         // 67: lload 2
         // 68: lstore 4
         // 6a: goto 1a
         // 6d: aload 9
         // 6f: athrow
         // 70: astore 9
         // 72: aload 0
         // 73: aload 9
         // 75: putfield com/google/android/exoplayer2/offline/DownloadManager$Task.finalException Ljava/lang/Exception;
         // 78: goto 83
         // 7b: astore 9
         // 7d: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 80: invokevirtual java/lang/Thread.interrupt ()V
         // 83: aload 0
         // 84: getfield com/google/android/exoplayer2/offline/DownloadManager$Task.internalHandler Lcom/google/android/exoplayer2/offline/DownloadManager$InternalHandler;
         // 87: astore 9
         // 89: aload 9
         // 8b: ifnull 99
         // 8e: aload 9
         // 90: bipush 9
         // 92: aload 0
         // 93: invokevirtual android/os/Handler.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
         // 96: invokevirtual android/os/Message.sendToTarget ()V
         // 99: return
      }
   }
}
