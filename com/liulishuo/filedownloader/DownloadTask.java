package com.liulishuo.filedownloader;

import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.util.ArrayList;

public class DownloadTask implements BaseDownloadTask, BaseDownloadTask.IRunningTask, DownloadTaskHunter.ICaptureTask {
   public static final int DEFAULT_CALLBACK_PROGRESS_MIN_INTERVAL_MILLIS = 10;
   private final Object headerCreateLock;
   volatile int mAttachKey;
   private int mAutoRetryTimes = 0;
   private int mCallbackProgressMinIntervalMillis;
   private int mCallbackProgressTimes;
   private String mFilename;
   private ArrayList<BaseDownloadTask.FinishListener> mFinishListenerList;
   private FileDownloadHeader mHeader;
   private final ITaskHunter mHunter;
   private int mId;
   private boolean mIsForceReDownload;
   private boolean mIsInQueueTask;
   private volatile boolean mIsMarkedAdded2List;
   private boolean mIsWifiRequired;
   private SparseArray<Object> mKeyedTags;
   private FileDownloadListener mListener;
   private final ITaskHunter.IMessageHandler mMessageHandler;
   private String mPath;
   private boolean mPathAsDirectory;
   private final Object mPauseLock;
   private boolean mSyncCallback = false;
   private Object mTag;
   private final String mUrl;

   DownloadTask(String var1) {
      this.mIsWifiRequired = false;
      this.mCallbackProgressTimes = 100;
      this.mCallbackProgressMinIntervalMillis = 10;
      this.mIsForceReDownload = false;
      this.mAttachKey = 0;
      this.mIsInQueueTask = false;
      this.headerCreateLock = new Object();
      this.mIsMarkedAdded2List = false;
      this.mUrl = var1;
      Object var2 = new Object();
      this.mPauseLock = var2;
      var2 = new DownloadTaskHunter(this, var2);
      this.mHunter = (ITaskHunter)var2;
      this.mMessageHandler = (ITaskHunter.IMessageHandler)var2;
   }

   private void checkAndCreateHeader() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/DownloadTask.mHeader Lcom/liulishuo/filedownloader/model/FileDownloadHeader;
      // 04: ifnonnull 2c
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/DownloadTask.headerCreateLock Ljava/lang/Object;
      // 0b: astore 1
      // 0c: aload 1
      // 0d: monitorenter
      // 0e: aload 0
      // 0f: getfield com/liulishuo/filedownloader/DownloadTask.mHeader Lcom/liulishuo/filedownloader/model/FileDownloadHeader;
      // 12: ifnonnull 22
      // 15: new com/liulishuo/filedownloader/model/FileDownloadHeader
      // 18: astore 2
      // 19: aload 2
      // 1a: invokespecial com/liulishuo/filedownloader/model/FileDownloadHeader.<init> ()V
      // 1d: aload 0
      // 1e: aload 2
      // 1f: putfield com/liulishuo/filedownloader/DownloadTask.mHeader Lcom/liulishuo/filedownloader/model/FileDownloadHeader;
      // 22: aload 1
      // 23: monitorexit
      // 24: goto 2c
      // 27: astore 2
      // 28: aload 1
      // 29: monitorexit
      // 2a: aload 2
      // 2b: athrow
      // 2c: return
   }

   private int startTaskUnchecked() {
      if (this.isUsing()) {
         if (this.isRunning()) {
            throw new IllegalStateException(
               FileDownloadUtils.formatString(
                  "This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", this.getId()
               )
            );
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again.");
            var1.append(this.mHunter.toString());
            throw new IllegalStateException(var1.toString());
         }
      } else {
         if (!this.isAttached()) {
            this.setAttachKeyDefault();
         }

         this.mHunter.intoLaunchPool();
         return this.getId();
      }
   }

   @Override
   public BaseDownloadTask addFinishListener(BaseDownloadTask.FinishListener var1) {
      if (this.mFinishListenerList == null) {
         this.mFinishListenerList = new ArrayList<>();
      }

      if (!this.mFinishListenerList.contains(var1)) {
         this.mFinishListenerList.add(var1);
      }

      return this;
   }

   @Override
   public BaseDownloadTask addHeader(String var1) {
      this.checkAndCreateHeader();
      this.mHeader.add(var1);
      return this;
   }

   @Override
   public BaseDownloadTask addHeader(String var1, String var2) {
      this.checkAndCreateHeader();
      this.mHeader.add(var1, var2);
      return this;
   }

   @Override
   public BaseDownloadTask.InQueueTask asInQueueTask() {
      return new DownloadTask.InQueueTaskImpl(this);
   }

   @Override
   public boolean cancel() {
      return this.pause();
   }

   @Override
   public void free() {
      this.mHunter.free();
      if (FileDownloadList.getImpl().isNotContains(this)) {
         this.mIsMarkedAdded2List = false;
      }
   }

   @Override
   public int getAttachKey() {
      return this.mAttachKey;
   }

   @Override
   public int getAutoRetryTimes() {
      return this.mAutoRetryTimes;
   }

   @Override
   public int getCallbackProgressMinInterval() {
      return this.mCallbackProgressMinIntervalMillis;
   }

   @Override
   public int getCallbackProgressTimes() {
      return this.mCallbackProgressTimes;
   }

   @Override
   public int getDownloadId() {
      return this.getId();
   }

   @Override
   public Throwable getErrorCause() {
      return this.mHunter.getErrorCause();
   }

   @Override
   public String getEtag() {
      return this.mHunter.getEtag();
   }

   @Override
   public Throwable getEx() {
      return this.getErrorCause();
   }

   @Override
   public String getFilename() {
      return this.mFilename;
   }

   @Override
   public ArrayList<BaseDownloadTask.FinishListener> getFinishListenerList() {
      return this.mFinishListenerList;
   }

   @Override
   public FileDownloadHeader getHeader() {
      return this.mHeader;
   }

   @Override
   public int getId() {
      int var1 = this.mId;
      if (var1 != 0) {
         return var1;
      } else if (!TextUtils.isEmpty(this.mPath) && !TextUtils.isEmpty(this.mUrl)) {
         var1 = FileDownloadUtils.generateId(this.mUrl, this.mPath, this.mPathAsDirectory);
         this.mId = var1;
         return var1;
      } else {
         return 0;
      }
   }

   @Override
   public long getLargeFileSoFarBytes() {
      return this.mHunter.getSofarBytes();
   }

   @Override
   public long getLargeFileTotalBytes() {
      return this.mHunter.getTotalBytes();
   }

   @Override
   public FileDownloadListener getListener() {
      return this.mListener;
   }

   @Override
   public ITaskHunter.IMessageHandler getMessageHandler() {
      return this.mMessageHandler;
   }

   @Override
   public BaseDownloadTask getOrigin() {
      return this;
   }

   @Override
   public String getPath() {
      return this.mPath;
   }

   @Override
   public Object getPauseLock() {
      return this.mPauseLock;
   }

   @Override
   public int getRetryingTimes() {
      return this.mHunter.getRetryingTimes();
   }

   @Override
   public BaseDownloadTask.IRunningTask getRunningTask() {
      return this;
   }

   @Override
   public int getSmallFileSoFarBytes() {
      return this.mHunter.getSofarBytes() > 2147483647L ? Integer.MAX_VALUE : (int)this.mHunter.getSofarBytes();
   }

   @Override
   public int getSmallFileTotalBytes() {
      return this.mHunter.getTotalBytes() > 2147483647L ? Integer.MAX_VALUE : (int)this.mHunter.getTotalBytes();
   }

   @Override
   public int getSoFarBytes() {
      return this.getSmallFileSoFarBytes();
   }

   @Override
   public int getSpeed() {
      return this.mHunter.getSpeed();
   }

   @Override
   public byte getStatus() {
      return this.mHunter.getStatus();
   }

   @Override
   public Object getTag() {
      return this.mTag;
   }

   @Override
   public Object getTag(int var1) {
      SparseArray var2 = this.mKeyedTags;
      Object var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.get(var1);
      }

      return var3;
   }

   @Override
   public String getTargetFilePath() {
      return FileDownloadUtils.getTargetFilePath(this.getPath(), this.isPathAsDirectory(), this.getFilename());
   }

   @Override
   public int getTotalBytes() {
      return this.getSmallFileTotalBytes();
   }

   @Override
   public String getUrl() {
      return this.mUrl;
   }

   @Override
   public boolean is(int var1) {
      boolean var2;
      if (this.getId() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean is(FileDownloadListener var1) {
      boolean var2;
      if (this.getListener() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean isAttached() {
      boolean var1;
      if (this.mAttachKey != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isContainFinishListener() {
      ArrayList var2 = this.mFinishListenerList;
      boolean var1;
      if (var2 != null && var2.size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isContinue() {
      return this.isResuming();
   }

   @Override
   public boolean isForceReDownload() {
      return this.mIsForceReDownload;
   }

   @Override
   public boolean isLargeFile() {
      return this.mHunter.isLargeFile();
   }

   @Override
   public boolean isMarkedAdded2List() {
      return this.mIsMarkedAdded2List;
   }

   @Override
   public boolean isOver() {
      return FileDownloadStatus.isOver(this.getStatus());
   }

   @Override
   public boolean isPathAsDirectory() {
      return this.mPathAsDirectory;
   }

   @Override
   public boolean isResuming() {
      return this.mHunter.isResuming();
   }

   @Override
   public boolean isReusedOldFile() {
      return this.mHunter.isReusedOldFile();
   }

   @Override
   public boolean isRunning() {
      return FileDownloader.getImpl().getLostConnectedHandler().isInWaitingList(this) ? true : FileDownloadStatus.isIng(this.getStatus());
   }

   @Override
   public boolean isSyncCallback() {
      return this.mSyncCallback;
   }

   @Override
   public boolean isUsing() {
      boolean var1;
      if (this.mHunter.getStatus() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isWifiRequired() {
      return this.mIsWifiRequired;
   }

   @Override
   public void markAdded2List() {
      this.mIsMarkedAdded2List = true;
   }

   @Override
   public boolean pause() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/DownloadTask.mPauseLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/DownloadTask.mHunter Lcom/liulishuo/filedownloader/ITaskHunter;
      // 0b: invokeinterface com/liulishuo/filedownloader/ITaskHunter.pause ()Z 1
      // 10: istore 1
      // 11: aload 2
      // 12: monitorexit
      // 13: iload 1
      // 14: ireturn
      // 15: astore 3
      // 16: aload 2
      // 17: monitorexit
      // 18: aload 3
      // 19: athrow
   }

   @Override
   public int ready() {
      return this.asInQueueTask().enqueue();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public BaseDownloadTask removeAllHeaders(String var1) {
      label100:
      if (this.mHeader == null) {
         Object var2 = this.headerCreateLock;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label109: {
            try {
               if (this.mHeader == null) {
                  // $VF: monitorexit
                  return this;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label109;
            }

            label103:
            try {
               // $VF: monitorexit
               break label100;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      this.mHeader.removeAll(var1);
      return this;
   }

   @Override
   public boolean removeFinishListener(BaseDownloadTask.FinishListener var1) {
      ArrayList var3 = this.mFinishListenerList;
      boolean var2;
      if (var3 != null && var3.remove(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean reuse() {
      if (this.isRunning()) {
         FileDownloadLog.w(this, "This task[%d] is running, if you want start the same task, please create a new one by FileDownloader#create", this.getId());
         return false;
      } else {
         this.mAttachKey = 0;
         this.mIsInQueueTask = false;
         this.mIsMarkedAdded2List = false;
         this.mHunter.reset();
         return true;
      }
   }

   @Override
   public void setAttachKeyByQueue(int var1) {
      this.mAttachKey = var1;
   }

   @Override
   public void setAttachKeyDefault() {
      int var1;
      if (this.getListener() != null) {
         var1 = this.getListener().hashCode();
      } else {
         var1 = this.hashCode();
      }

      this.mAttachKey = var1;
   }

   @Override
   public BaseDownloadTask setAutoRetryTimes(int var1) {
      this.mAutoRetryTimes = var1;
      return this;
   }

   @Override
   public BaseDownloadTask setCallbackProgressIgnored() {
      return this.setCallbackProgressTimes(-1);
   }

   @Override
   public BaseDownloadTask setCallbackProgressMinInterval(int var1) {
      this.mCallbackProgressMinIntervalMillis = var1;
      return this;
   }

   @Override
   public BaseDownloadTask setCallbackProgressTimes(int var1) {
      this.mCallbackProgressTimes = var1;
      return this;
   }

   @Override
   public void setFileName(String var1) {
      this.mFilename = var1;
   }

   @Override
   public BaseDownloadTask setFinishListener(BaseDownloadTask.FinishListener var1) {
      this.addFinishListener(var1);
      return this;
   }

   @Override
   public BaseDownloadTask setForceReDownload(boolean var1) {
      this.mIsForceReDownload = var1;
      return this;
   }

   @Override
   public BaseDownloadTask setListener(FileDownloadListener var1) {
      this.mListener = var1;
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "setListener %s", var1);
      }

      return this;
   }

   @Override
   public BaseDownloadTask setMinIntervalUpdateSpeed(int var1) {
      this.mHunter.setMinIntervalUpdateSpeed(var1);
      return this;
   }

   @Override
   public BaseDownloadTask setPath(String var1) {
      return this.setPath(var1, false);
   }

   @Override
   public BaseDownloadTask setPath(String var1, boolean var2) {
      this.mPath = var1;
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "setPath %s", var1);
      }

      this.mPathAsDirectory = var2;
      if (var2) {
         this.mFilename = null;
      } else {
         this.mFilename = new File(var1).getName();
      }

      return this;
   }

   @Override
   public BaseDownloadTask setSyncCallback(boolean var1) {
      this.mSyncCallback = var1;
      return this;
   }

   @Override
   public BaseDownloadTask setTag(int var1, Object var2) {
      if (this.mKeyedTags == null) {
         this.mKeyedTags = new SparseArray(2);
      }

      this.mKeyedTags.put(var1, var2);
      return this;
   }

   @Override
   public BaseDownloadTask setTag(Object var1) {
      this.mTag = var1;
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "setTag %s", var1);
      }

      return this;
   }

   @Override
   public BaseDownloadTask setWifiRequired(boolean var1) {
      this.mIsWifiRequired = var1;
      return this;
   }

   @Override
   public int start() {
      if (!this.mIsInQueueTask) {
         return this.startTaskUnchecked();
      } else {
         throw new IllegalStateException(
            "If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically."
         );
      }
   }

   @Override
   public void startTaskByQueue() {
      this.startTaskUnchecked();
   }

   @Override
   public void startTaskByRescue() {
      this.startTaskUnchecked();
   }

   @Override
   public String toString() {
      return FileDownloadUtils.formatString("%d@%s", this.getId(), super.toString());
   }

   private static final class InQueueTaskImpl implements BaseDownloadTask.InQueueTask {
      private final DownloadTask mTask;

      private InQueueTaskImpl(DownloadTask var1) {
         this.mTask = var1;
         var1.mIsInQueueTask = true;
      }

      @Override
      public int enqueue() {
         int var1 = this.mTask.getId();
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "add the task[%d] to the queue", var1);
         }

         FileDownloadList.getImpl().addUnchecked(this.mTask);
         return var1;
      }
   }
}
