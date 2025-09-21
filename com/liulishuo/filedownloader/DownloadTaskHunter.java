package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

public class DownloadTaskHunter implements ITaskHunter, ITaskHunter.IStarter, ITaskHunter.IMessageHandler, BaseDownloadTask.LifeCycleCallback {
   private String mEtag;
   private boolean mIsLargeFile;
   private boolean mIsResuming;
   private boolean mIsReusedOldFile;
   private IFileDownloadMessenger mMessenger;
   private final Object mPauseLock;
   private int mRetryingTimes;
   private long mSoFarBytes;
   private final IDownloadSpeed.Lookup mSpeedLookup;
   private final IDownloadSpeed.Monitor mSpeedMonitor;
   private volatile byte mStatus = 0;
   private final DownloadTaskHunter.ICaptureTask mTask;
   private Throwable mThrowable = null;
   private long mTotalBytes;

   DownloadTaskHunter(DownloadTaskHunter.ICaptureTask var1, Object var2) {
      this.mIsReusedOldFile = false;
      this.mPauseLock = var2;
      this.mTask = var1;
      var2 = new DownloadSpeedMonitor();
      this.mSpeedMonitor = var2;
      this.mSpeedLookup = var2;
      this.mMessenger = new FileDownloadMessenger(var1.getRunningTask(), this);
   }

   private int getId() {
      return this.mTask.getRunningTask().getOrigin().getId();
   }

   private void prepare() throws IOException {
      BaseDownloadTask var2 = this.mTask.getRunningTask().getOrigin();
      if (var2.getPath() == null) {
         var2.setPath(FileDownloadUtils.getDefaultSaveFilePath(var2.getUrl()));
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "save Path is null to %s", var2.getPath());
         }
      }

      File var1;
      if (var2.isPathAsDirectory()) {
         var1 = new File(var2.getPath());
      } else {
         String var3 = FileDownloadUtils.getParent(var2.getPath());
         if (var3 == null) {
            throw new InvalidParameterException(FileDownloadUtils.formatString("the provided mPath[%s] is invalid, can't find its directory", var2.getPath()));
         }

         var1 = new File(var3);
      }

      if (!var1.exists() && !var1.mkdirs() && !var1.exists()) {
         throw new IOException(
            FileDownloadUtils.formatString(
               "Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", var1.getAbsolutePath()
            )
         );
      }
   }

   private void update(MessageSnapshot var1) {
      BaseDownloadTask var8 = this.mTask.getRunningTask().getOrigin();
      byte var2 = var1.getStatus();
      this.mStatus = var2;
      this.mIsLargeFile = var1.isLargeFile();
      if (var2 != -4) {
         if (var2 != -3) {
            if (var2 != -1) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        if (var2 != 5) {
                           if (var2 == 6) {
                              this.mMessenger.notifyStarted(var1);
                           }
                        } else {
                           this.mSoFarBytes = var1.getLargeSofarBytes();
                           this.mThrowable = var1.getThrowable();
                           this.mRetryingTimes = var1.getRetryingTimes();
                           this.mSpeedMonitor.reset();
                           this.mMessenger.notifyRetry(var1);
                        }
                     } else {
                        this.mSoFarBytes = var1.getLargeSofarBytes();
                        this.mSpeedMonitor.update(var1.getLargeSofarBytes());
                        this.mMessenger.notifyProgress(var1);
                     }
                  } else {
                     this.mTotalBytes = var1.getLargeTotalBytes();
                     this.mIsResuming = var1.isResuming();
                     this.mEtag = var1.getEtag();
                     String var7 = var1.getFileName();
                     if (var7 != null) {
                        if (var8.getFilename() != null) {
                           FileDownloadLog.w(this, "already has mFilename[%s], but assign mFilename[%s] again", var8.getFilename(), var7);
                        }

                        this.mTask.setFileName(var7);
                     }

                     this.mSpeedMonitor.start(this.mSoFarBytes);
                     this.mMessenger.notifyConnected(var1);
                  }
               } else {
                  this.mSoFarBytes = var1.getLargeSofarBytes();
                  this.mTotalBytes = var1.getLargeTotalBytes();
                  this.mMessenger.notifyPending(var1);
               }
            } else {
               this.mThrowable = var1.getThrowable();
               this.mSoFarBytes = var1.getLargeSofarBytes();
               FileDownloadList.getImpl().remove(this.mTask.getRunningTask(), var1);
            }
         } else {
            this.mIsReusedOldFile = var1.isReusedDownloadedFile();
            this.mSoFarBytes = var1.getLargeTotalBytes();
            this.mTotalBytes = var1.getLargeTotalBytes();
            FileDownloadList.getImpl().remove(this.mTask.getRunningTask(), var1);
         }
      } else {
         this.mSpeedMonitor.reset();
         int var4 = FileDownloadList.getImpl().count(var8.getId());
         int var3;
         if (var4 <= 1 && var8.isPathAsDirectory()) {
            var3 = FileDownloadList.getImpl().count(FileDownloadUtils.generateId(var8.getUrl(), var8.getTargetFilePath()));
         } else {
            var3 = 0;
         }

         if (var4 + var3 <= 1) {
            byte var9 = FileDownloadServiceProxy.getImpl().getStatus(var8.getId());
            FileDownloadLog.w(this, "warn, but no mListener to receive, switch to pending %d %d", var8.getId(), Integer.valueOf(var9));
            if (FileDownloadStatus.isIng(var9)) {
               this.mStatus = 1;
               this.mTotalBytes = var1.getLargeTotalBytes();
               long var5 = var1.getLargeSofarBytes();
               this.mSoFarBytes = var5;
               this.mSpeedMonitor.start(var5);
               this.mMessenger.notifyPending(((MessageSnapshot.IWarnMessageSnapshot)var1).turnToPending());
               return;
            }
         }

         FileDownloadList.getImpl().remove(this.mTask.getRunningTask(), var1);
      }
   }

   @Override
   public boolean equalListener(FileDownloadListener var1) {
      boolean var2;
      if (this.mTask.getRunningTask().getOrigin().getListener() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void free() {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "free the task %d, when the status is %d", this.getId(), this.mStatus);
      }

      this.mStatus = 0;
   }

   @Override
   public Throwable getErrorCause() {
      return this.mThrowable;
   }

   @Override
   public String getEtag() {
      return this.mEtag;
   }

   @Override
   public IFileDownloadMessenger getMessenger() {
      return this.mMessenger;
   }

   @Override
   public int getRetryingTimes() {
      return this.mRetryingTimes;
   }

   @Override
   public long getSofarBytes() {
      return this.mSoFarBytes;
   }

   @Override
   public int getSpeed() {
      return this.mSpeedLookup.getSpeed();
   }

   @Override
   public byte getStatus() {
      return this.mStatus;
   }

   @Override
   public long getTotalBytes() {
      return this.mTotalBytes;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void intoLaunchPool() {
      BaseDownloadTask.IRunningTask var2 = (BaseDownloadTask.IRunningTask)this.mPauseLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label198: {
         try {
            if (this.mStatus != 0) {
               FileDownloadLog.w(
                  this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", this.getId(), this.mStatus
               );
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label198;
         }

         try {
            this.mStatus = 10;
            // $VF: monitorexit
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var26 = false;
            break label198;
         }

         var2 = this.mTask.getRunningTask();
         BaseDownloadTask var25 = var2.getOrigin();
         if (FileDownloadMonitor.isValid()) {
            FileDownloadMonitor.getMonitor().onRequestStart(var25);
         }

         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.v(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", var25.getUrl(), var25.getPath(), var25.getListener(), var25.getTag());
         }

         boolean var1;
         label180: {
            try {
               this.prepare();
            } catch (Throwable var21) {
               FileDownloadList.getImpl().add(var2);
               FileDownloadList.getImpl().remove(var2, this.prepareErrorMessage(var21));
               var1 = false;
               break label180;
            }

            var1 = true;
         }

         if (var1) {
            FileDownloadTaskLauncher.getImpl().launch(this);
         }

         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.v(this, "the task[%d] has been into the launch pool.", this.getId());
         }

         return;
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   @Override
   public boolean isLargeFile() {
      return this.mIsLargeFile;
   }

   @Override
   public boolean isResuming() {
      return this.mIsResuming;
   }

   @Override
   public boolean isReusedOldFile() {
      return this.mIsReusedOldFile;
   }

   @Override
   public void onBegin() {
      if (FileDownloadMonitor.isValid()) {
         FileDownloadMonitor.getMonitor().onTaskBegin(this.mTask.getRunningTask().getOrigin());
      }

      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.v(this, "filedownloader:lifecycle:start %s by %d ", this.toString(), this.getStatus());
      }
   }

   @Override
   public void onIng() {
      if (FileDownloadMonitor.isValid() && this.getStatus() == 6) {
         FileDownloadMonitor.getMonitor().onTaskStarted(this.mTask.getRunningTask().getOrigin());
      }
   }

   @Override
   public void onOver() {
      BaseDownloadTask var4 = this.mTask.getRunningTask().getOrigin();
      if (FileDownloadMonitor.isValid()) {
         FileDownloadMonitor.getMonitor().onTaskOver(var4);
      }

      boolean var3 = FileDownloadLog.NEED_LOG;
      int var1 = 0;
      if (var3) {
         FileDownloadLog.v(this, "filedownloader:lifecycle:over %s by %d ", this.toString(), this.getStatus());
      }

      this.mSpeedMonitor.end(this.mSoFarBytes);
      if (this.mTask.getFinishListenerList() != null) {
         ArrayList var5 = (ArrayList)this.mTask.getFinishListenerList().clone();

         for (int var2 = var5.size(); var1 < var2; var1++) {
            ((BaseDownloadTask.FinishListener)var5.get(var1)).over(var4);
         }
      }

      FileDownloader.getImpl().getLostConnectedHandler().taskWorkFine(this.mTask.getRunningTask());
   }

   @Override
   public boolean pause() {
      if (FileDownloadStatus.isOver(this.getStatus())) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(
               this, "High concurrent cause, Already is over, can't pause again, %d %d", this.getStatus(), this.mTask.getRunningTask().getOrigin().getId()
            );
         }

         return false;
      } else {
         this.mStatus = -2;
         BaseDownloadTask.IRunningTask var1 = this.mTask.getRunningTask();
         BaseDownloadTask var2 = var1.getOrigin();
         FileDownloadTaskLauncher.getImpl().expire(this);
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.v(this, "the task[%d] has been expired from the launch pool.", this.getId());
         }

         if (!FileDownloader.getImpl().isServiceConnected()) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "request pause the task[%d] to the download service, but the download service isn't connected yet.", var2.getId());
            }
         } else {
            FileDownloadServiceProxy.getImpl().pause(var2.getId());
         }

         FileDownloadList.getImpl().add(var1);
         FileDownloadList.getImpl().remove(var1, MessageSnapshotTaker.catchPause(var2));
         FileDownloader.getImpl().getLostConnectedHandler().taskWorkFine(var1);
         return true;
      }
   }

   @Override
   public MessageSnapshot prepareErrorMessage(Throwable var1) {
      this.mStatus = -1;
      this.mThrowable = var1;
      return MessageSnapshotTaker.catchException(this.getId(), this.getSofarBytes(), var1);
   }

   @Override
   public void reset() {
      this.mThrowable = null;
      this.mEtag = null;
      this.mIsResuming = false;
      this.mRetryingTimes = 0;
      this.mIsReusedOldFile = false;
      this.mIsLargeFile = false;
      this.mSoFarBytes = 0L;
      this.mTotalBytes = 0L;
      this.mSpeedMonitor.reset();
      if (FileDownloadStatus.isOver(this.mStatus)) {
         this.mMessenger.discard();
         this.mMessenger = new FileDownloadMessenger(this.mTask.getRunningTask(), this);
      } else {
         this.mMessenger.reAppointment(this.mTask.getRunningTask(), this);
      }

      this.mStatus = 0;
   }

   @Override
   public void setMinIntervalUpdateSpeed(int var1) {
      this.mSpeedLookup.setMinIntervalUpdateSpeed(var1);
   }

   @Override
   public void start() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/liulishuo/filedownloader/DownloadTaskHunter.mStatus B
      // 004: bipush 10
      // 006: if_icmpeq 029
      // 009: aload 0
      // 00a: ldc_w "High concurrent cause, this task %d will not start, because the of status isn't toLaunchPool: %d"
      // 00d: bipush 2
      // 00e: anewarray 4
      // 011: dup
      // 012: bipush 0
      // 013: aload 0
      // 014: invokespecial com/liulishuo/filedownloader/DownloadTaskHunter.getId ()I
      // 017: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 01a: aastore
      // 01b: dup
      // 01c: bipush 1
      // 01d: aload 0
      // 01e: getfield com/liulishuo/filedownloader/DownloadTaskHunter.mStatus B
      // 021: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 024: aastore
      // 025: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.w (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 028: return
      // 029: aload 0
      // 02a: getfield com/liulishuo/filedownloader/DownloadTaskHunter.mTask Lcom/liulishuo/filedownloader/DownloadTaskHunter$ICaptureTask;
      // 02d: invokeinterface com/liulishuo/filedownloader/DownloadTaskHunter$ICaptureTask.getRunningTask ()Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask; 1
      // 032: astore 2
      // 033: aload 2
      // 034: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getOrigin ()Lcom/liulishuo/filedownloader/BaseDownloadTask; 1
      // 039: astore 5
      // 03b: invokestatic com/liulishuo/filedownloader/FileDownloader.getImpl ()Lcom/liulishuo/filedownloader/FileDownloader;
      // 03e: invokevirtual com/liulishuo/filedownloader/FileDownloader.getLostConnectedHandler ()Lcom/liulishuo/filedownloader/ILostServiceConnectedHandler;
      // 041: astore 3
      // 042: aload 3
      // 043: aload 2
      // 044: invokeinterface com/liulishuo/filedownloader/ILostServiceConnectedHandler.dispatchTaskStart (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)Z 2
      // 049: ifeq 04d
      // 04c: return
      // 04d: aload 0
      // 04e: getfield com/liulishuo/filedownloader/DownloadTaskHunter.mPauseLock Ljava/lang/Object;
      // 051: astore 4
      // 053: aload 4
      // 055: monitorenter
      // 056: aload 0
      // 057: getfield com/liulishuo/filedownloader/DownloadTaskHunter.mStatus B
      // 05a: bipush 10
      // 05c: if_icmpeq 082
      // 05f: aload 0
      // 060: ldc_w "High concurrent cause, this task %d will not start, the status can't assign to toFileDownloadService, because the status isn't toLaunchPool: %d"
      // 063: bipush 2
      // 064: anewarray 4
      // 067: dup
      // 068: bipush 0
      // 069: aload 0
      // 06a: invokespecial com/liulishuo/filedownloader/DownloadTaskHunter.getId ()I
      // 06d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 070: aastore
      // 071: dup
      // 072: bipush 1
      // 073: aload 0
      // 074: getfield com/liulishuo/filedownloader/DownloadTaskHunter.mStatus B
      // 077: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 07a: aastore
      // 07b: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.w (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 07e: aload 4
      // 080: monitorexit
      // 081: return
      // 082: aload 0
      // 083: bipush 11
      // 085: putfield com/liulishuo/filedownloader/DownloadTaskHunter.mStatus B
      // 088: aload 4
      // 08a: monitorexit
      // 08b: invokestatic com/liulishuo/filedownloader/FileDownloadList.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadList;
      // 08e: aload 2
      // 08f: invokevirtual com/liulishuo/filedownloader/FileDownloadList.add (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)V
      // 092: aload 5
      // 094: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getId ()I 1
      // 099: aload 5
      // 09b: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getTargetFilePath ()Ljava/lang/String; 1
      // 0a0: aload 5
      // 0a2: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.isForceReDownload ()Z 1
      // 0a7: bipush 1
      // 0a8: invokestatic com/liulishuo/filedownloader/util/FileDownloadHelper.inspectAndInflowDownloaded (ILjava/lang/String;ZZ)Z
      // 0ab: ifeq 0af
      // 0ae: return
      // 0af: invokestatic com/liulishuo/filedownloader/FileDownloadServiceProxy.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadServiceProxy;
      // 0b2: aload 5
      // 0b4: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getUrl ()Ljava/lang/String; 1
      // 0b9: aload 5
      // 0bb: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getPath ()Ljava/lang/String; 1
      // 0c0: aload 5
      // 0c2: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.isPathAsDirectory ()Z 1
      // 0c7: aload 5
      // 0c9: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getCallbackProgressTimes ()I 1
      // 0ce: aload 5
      // 0d0: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getCallbackProgressMinInterval ()I 1
      // 0d5: aload 5
      // 0d7: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getAutoRetryTimes ()I 1
      // 0dc: aload 5
      // 0de: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.isForceReDownload ()Z 1
      // 0e3: aload 0
      // 0e4: getfield com/liulishuo/filedownloader/DownloadTaskHunter.mTask Lcom/liulishuo/filedownloader/DownloadTaskHunter$ICaptureTask;
      // 0e7: invokeinterface com/liulishuo/filedownloader/DownloadTaskHunter$ICaptureTask.getHeader ()Lcom/liulishuo/filedownloader/model/FileDownloadHeader; 1
      // 0ec: aload 5
      // 0ee: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.isWifiRequired ()Z 1
      // 0f3: invokevirtual com/liulishuo/filedownloader/FileDownloadServiceProxy.start (Ljava/lang/String;Ljava/lang/String;ZIIIZLcom/liulishuo/filedownloader/model/FileDownloadHeader;Z)Z
      // 0f6: istore 1
      // 0f7: aload 0
      // 0f8: getfield com/liulishuo/filedownloader/DownloadTaskHunter.mStatus B
      // 0fb: bipush -2
      // 0fd: if_icmpne 125
      // 100: aload 0
      // 101: ldc_w "High concurrent cause, this task %d will be paused,because of the status is paused, so the pause action must be applied"
      // 104: bipush 1
      // 105: anewarray 4
      // 108: dup
      // 109: bipush 0
      // 10a: aload 0
      // 10b: invokespecial com/liulishuo/filedownloader/DownloadTaskHunter.getId ()I
      // 10e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 111: aastore
      // 112: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.w (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 115: iload 1
      // 116: ifeq 124
      // 119: invokestatic com/liulishuo/filedownloader/FileDownloadServiceProxy.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadServiceProxy;
      // 11c: aload 0
      // 11d: invokespecial com/liulishuo/filedownloader/DownloadTaskHunter.getId ()I
      // 120: invokevirtual com/liulishuo/filedownloader/FileDownloadServiceProxy.pause (I)Z
      // 123: pop
      // 124: return
      // 125: iload 1
      // 126: ifne 16d
      // 129: aload 3
      // 12a: aload 2
      // 12b: invokeinterface com/liulishuo/filedownloader/ILostServiceConnectedHandler.dispatchTaskStart (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)Z 2
      // 130: ifne 18f
      // 133: new java/lang/RuntimeException
      // 136: astore 4
      // 138: aload 4
      // 13a: ldc_w "Occur Unknown Error, when request to start maybe some problem in binder, maybe the process was killed in unexpected."
      // 13d: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // 140: aload 0
      // 141: aload 4
      // 143: invokevirtual com/liulishuo/filedownloader/DownloadTaskHunter.prepareErrorMessage (Ljava/lang/Throwable;)Lcom/liulishuo/filedownloader/message/MessageSnapshot;
      // 146: astore 4
      // 148: invokestatic com/liulishuo/filedownloader/FileDownloadList.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadList;
      // 14b: aload 2
      // 14c: invokevirtual com/liulishuo/filedownloader/FileDownloadList.isNotContains (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)Z
      // 14f: ifeq 160
      // 152: aload 3
      // 153: aload 2
      // 154: invokeinterface com/liulishuo/filedownloader/ILostServiceConnectedHandler.taskWorkFine (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)V 2
      // 159: invokestatic com/liulishuo/filedownloader/FileDownloadList.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadList;
      // 15c: aload 2
      // 15d: invokevirtual com/liulishuo/filedownloader/FileDownloadList.add (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)V
      // 160: invokestatic com/liulishuo/filedownloader/FileDownloadList.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadList;
      // 163: aload 2
      // 164: aload 4
      // 166: invokevirtual com/liulishuo/filedownloader/FileDownloadList.remove (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;Lcom/liulishuo/filedownloader/message/MessageSnapshot;)Z
      // 169: pop
      // 16a: goto 18f
      // 16d: aload 3
      // 16e: aload 2
      // 16f: invokeinterface com/liulishuo/filedownloader/ILostServiceConnectedHandler.taskWorkFine (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)V 2
      // 174: goto 18f
      // 177: astore 3
      // 178: aload 4
      // 17a: monitorexit
      // 17b: aload 3
      // 17c: athrow
      // 17d: astore 3
      // 17e: aload 3
      // 17f: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 182: invokestatic com/liulishuo/filedownloader/FileDownloadList.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadList;
      // 185: aload 2
      // 186: aload 0
      // 187: aload 3
      // 188: invokevirtual com/liulishuo/filedownloader/DownloadTaskHunter.prepareErrorMessage (Ljava/lang/Throwable;)Lcom/liulishuo/filedownloader/message/MessageSnapshot;
      // 18b: invokevirtual com/liulishuo/filedownloader/FileDownloadList.remove (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;Lcom/liulishuo/filedownloader/message/MessageSnapshot;)Z
      // 18e: pop
      // 18f: return
   }

   @Override
   public boolean updateKeepAhead(MessageSnapshot var1) {
      if (!FileDownloadStatus.isKeepAhead(this.getStatus(), var1.getStatus())) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(
               this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", this.mStatus, this.getStatus(), this.getId()
            );
         }

         return false;
      } else {
         this.update(var1);
         return true;
      }
   }

   @Override
   public boolean updateKeepFlow(MessageSnapshot var1) {
      byte var2 = this.getStatus();
      byte var3 = var1.getStatus();
      if (-2 == var2 && FileDownloadStatus.isIng(var3)) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "High concurrent cause, callback pending, but has already be paused %d", this.getId());
         }

         return true;
      } else if (!FileDownloadStatus.isKeepFlow(var2, var3)) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(
               this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", this.mStatus, this.getStatus(), this.getId()
            );
         }

         return false;
      } else {
         this.update(var1);
         return true;
      }
   }

   @Override
   public boolean updateMoreLikelyCompleted(MessageSnapshot var1) {
      if (!FileDownloadStatus.isMoreLikelyCompleted(this.mTask.getRunningTask().getOrigin())) {
         return false;
      } else {
         this.update(var1);
         return true;
      }
   }

   @Override
   public boolean updateSameFilePathTaskRunning(MessageSnapshot var1) {
      if (!this.mTask.getRunningTask().getOrigin().isPathAsDirectory()) {
         return false;
      } else if (var1.getStatus() == -4 && this.getStatus() == 2) {
         this.update(var1);
         return true;
      } else {
         return false;
      }
   }

   interface ICaptureTask {
      ArrayList<BaseDownloadTask.FinishListener> getFinishListenerList();

      FileDownloadHeader getHeader();

      BaseDownloadTask.IRunningTask getRunningTask();

      void setFileName(String var1);
   }
}
