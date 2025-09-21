package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

class FileDownloadMessenger implements IFileDownloadMessenger {
   private boolean mIsDiscard = false;
   private BaseDownloadTask.LifeCycleCallback mLifeCycleCallback;
   private BaseDownloadTask.IRunningTask mTask;
   private Queue<MessageSnapshot> parcelQueue;

   FileDownloadMessenger(BaseDownloadTask.IRunningTask var1, BaseDownloadTask.LifeCycleCallback var2) {
      this.init(var1, var2);
   }

   private void init(BaseDownloadTask.IRunningTask var1, BaseDownloadTask.LifeCycleCallback var2) {
      this.mTask = var1;
      this.mLifeCycleCallback = var2;
      this.parcelQueue = new LinkedBlockingQueue<>();
   }

   private void inspectAndHandleOverStatus(int var1) {
      if (FileDownloadStatus.isOver(var1)) {
         if (!this.parcelQueue.isEmpty()) {
            MessageSnapshot var2 = this.parcelQueue.peek();
            FileDownloadLog.w(
               this,
               "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]",
               this,
               var2.getId(),
               this.parcelQueue.size(),
               var2.getStatus()
            );
         }

         this.mTask = null;
      }
   }

   private void process(MessageSnapshot var1) {
      BaseDownloadTask.IRunningTask var2 = this.mTask;
      if (var2 == null) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(
               this,
               "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])",
               var1.getId(),
               var1.getStatus()
            );
         }
      } else {
         if (!this.mIsDiscard && var2.getOrigin().getListener() != null) {
            this.parcelQueue.offer(var1);
            FileDownloadMessageStation.getImpl().requestEnqueue(this);
         } else {
            if ((FileDownloadMonitor.isValid() || this.mTask.isContainFinishListener()) && var1.getStatus() == 4) {
               this.mLifeCycleCallback.onOver();
            }

            this.inspectAndHandleOverStatus(var1.getStatus());
         }
      }
   }

   @Override
   public void discard() {
      this.mIsDiscard = true;
   }

   @Override
   public boolean handoverDirectly() {
      return this.mTask.getOrigin().isSyncCallback();
   }

   @Override
   public void handoverMessage() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Block}:42 from source 23
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.<init>(VarDefinitionHelper.java:150)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.<init>(VarDefinitionHelper.java:51)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarDefinitions(VarProcessor.java:52)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:422)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/liulishuo/filedownloader/FileDownloadMessenger.mIsDiscard Z
      // 004: ifeq 008
      // 007: return
      // 008: aload 0
      // 009: getfield com/liulishuo/filedownloader/FileDownloadMessenger.parcelQueue Ljava/util/Queue;
      // 00c: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 011: checkcast com/liulishuo/filedownloader/message/MessageSnapshot
      // 014: astore 4
      // 016: aload 4
      // 018: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getStatus ()B
      // 01b: istore 1
      // 01c: aload 0
      // 01d: getfield com/liulishuo/filedownloader/FileDownloadMessenger.mTask Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;
      // 020: astore 2
      // 021: aload 2
      // 022: ifnull 1d5
      // 025: aload 2
      // 026: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getOrigin ()Lcom/liulishuo/filedownloader/BaseDownloadTask; 1
      // 02b: astore 3
      // 02c: aload 3
      // 02d: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getListener ()Lcom/liulishuo/filedownloader/FileDownloadListener; 1
      // 032: astore 5
      // 034: aload 2
      // 035: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getMessageHandler ()Lcom/liulishuo/filedownloader/ITaskHunter$IMessageHandler; 1
      // 03a: astore 2
      // 03b: aload 0
      // 03c: iload 1
      // 03d: invokespecial com/liulishuo/filedownloader/FileDownloadMessenger.inspectAndHandleOverStatus (I)V
      // 040: aload 5
      // 042: ifnull 1d4
      // 045: aload 5
      // 047: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.isInvalid ()Z
      // 04a: ifeq 050
      // 04d: goto 1d4
      // 050: iload 1
      // 051: bipush 4
      // 052: if_icmpne 07b
      // 055: aload 5
      // 057: aload 3
      // 058: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.blockComplete (Lcom/liulishuo/filedownloader/BaseDownloadTask;)V
      // 05b: aload 0
      // 05c: aload 4
      // 05e: checkcast com/liulishuo/filedownloader/message/BlockCompleteMessage
      // 061: invokeinterface com/liulishuo/filedownloader/message/BlockCompleteMessage.transmitToCompleted ()Lcom/liulishuo/filedownloader/message/MessageSnapshot; 1
      // 066: invokevirtual com/liulishuo/filedownloader/FileDownloadMessenger.notifyCompleted (Lcom/liulishuo/filedownloader/message/MessageSnapshot;)V
      // 069: goto 1d4
      // 06c: astore 3
      // 06d: aload 0
      // 06e: aload 2
      // 06f: aload 3
      // 070: invokeinterface com/liulishuo/filedownloader/ITaskHunter$IMessageHandler.prepareErrorMessage (Ljava/lang/Throwable;)Lcom/liulishuo/filedownloader/message/MessageSnapshot; 2
      // 075: invokevirtual com/liulishuo/filedownloader/FileDownloadMessenger.notifyError (Lcom/liulishuo/filedownloader/message/MessageSnapshot;)V
      // 078: goto 1d4
      // 07b: aconst_null
      // 07c: astore 2
      // 07d: aload 5
      // 07f: instanceof com/liulishuo/filedownloader/FileDownloadLargeFileListener
      // 082: ifeq 08b
      // 085: aload 5
      // 087: checkcast com/liulishuo/filedownloader/FileDownloadLargeFileListener
      // 08a: astore 2
      // 08b: iload 1
      // 08c: bipush -4
      // 08e: if_icmpeq 1ce
      // 091: iload 1
      // 092: bipush -3
      // 094: if_icmpeq 1c5
      // 097: iload 1
      // 098: bipush -2
      // 09a: if_icmpeq 19c
      // 09d: iload 1
      // 09e: bipush -1
      // 09f: if_icmpeq 18e
      // 0a2: iload 1
      // 0a3: bipush 1
      // 0a4: if_icmpeq 165
      // 0a7: iload 1
      // 0a8: bipush 2
      // 0a9: if_icmpeq 126
      // 0ac: iload 1
      // 0ad: bipush 3
      // 0ae: if_icmpeq 0fb
      // 0b1: iload 1
      // 0b2: bipush 5
      // 0b3: if_icmpeq 0c8
      // 0b6: iload 1
      // 0b7: bipush 6
      // 0b9: if_icmpeq 0bf
      // 0bc: goto 1d4
      // 0bf: aload 5
      // 0c1: aload 3
      // 0c2: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.started (Lcom/liulishuo/filedownloader/BaseDownloadTask;)V
      // 0c5: goto 1d4
      // 0c8: aload 2
      // 0c9: ifnull 0e3
      // 0cc: aload 2
      // 0cd: aload 3
      // 0ce: aload 4
      // 0d0: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getThrowable ()Ljava/lang/Throwable;
      // 0d3: aload 4
      // 0d5: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getRetryingTimes ()I
      // 0d8: aload 4
      // 0da: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getLargeSofarBytes ()J
      // 0dd: invokevirtual com/liulishuo/filedownloader/FileDownloadLargeFileListener.retry (Lcom/liulishuo/filedownloader/BaseDownloadTask;Ljava/lang/Throwable;IJ)V
      // 0e0: goto 1d4
      // 0e3: aload 5
      // 0e5: aload 3
      // 0e6: aload 4
      // 0e8: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getThrowable ()Ljava/lang/Throwable;
      // 0eb: aload 4
      // 0ed: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getRetryingTimes ()I
      // 0f0: aload 4
      // 0f2: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getSmallSofarBytes ()I
      // 0f5: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.retry (Lcom/liulishuo/filedownloader/BaseDownloadTask;Ljava/lang/Throwable;II)V
      // 0f8: goto 1d4
      // 0fb: aload 2
      // 0fc: ifnull 112
      // 0ff: aload 2
      // 100: aload 3
      // 101: aload 4
      // 103: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getLargeSofarBytes ()J
      // 106: aload 3
      // 107: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getLargeFileTotalBytes ()J 1
      // 10c: invokevirtual com/liulishuo/filedownloader/FileDownloadLargeFileListener.progress (Lcom/liulishuo/filedownloader/BaseDownloadTask;JJ)V
      // 10f: goto 1d4
      // 112: aload 5
      // 114: aload 3
      // 115: aload 4
      // 117: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getSmallSofarBytes ()I
      // 11a: aload 3
      // 11b: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getSmallFileTotalBytes ()I 1
      // 120: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.progress (Lcom/liulishuo/filedownloader/BaseDownloadTask;II)V
      // 123: goto 1d4
      // 126: aload 2
      // 127: ifnull 147
      // 12a: aload 2
      // 12b: aload 3
      // 12c: aload 4
      // 12e: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getEtag ()Ljava/lang/String;
      // 131: aload 4
      // 133: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.isResuming ()Z
      // 136: aload 3
      // 137: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getLargeFileSoFarBytes ()J 1
      // 13c: aload 4
      // 13e: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getLargeTotalBytes ()J
      // 141: invokevirtual com/liulishuo/filedownloader/FileDownloadLargeFileListener.connected (Lcom/liulishuo/filedownloader/BaseDownloadTask;Ljava/lang/String;ZJJ)V
      // 144: goto 1d4
      // 147: aload 5
      // 149: aload 3
      // 14a: aload 4
      // 14c: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getEtag ()Ljava/lang/String;
      // 14f: aload 4
      // 151: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.isResuming ()Z
      // 154: aload 3
      // 155: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getSmallFileSoFarBytes ()I 1
      // 15a: aload 4
      // 15c: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getSmallTotalBytes ()I
      // 15f: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.connected (Lcom/liulishuo/filedownloader/BaseDownloadTask;Ljava/lang/String;ZII)V
      // 162: goto 1d4
      // 165: aload 2
      // 166: ifnull 17b
      // 169: aload 2
      // 16a: aload 3
      // 16b: aload 4
      // 16d: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getLargeSofarBytes ()J
      // 170: aload 4
      // 172: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getLargeTotalBytes ()J
      // 175: invokevirtual com/liulishuo/filedownloader/FileDownloadLargeFileListener.pending (Lcom/liulishuo/filedownloader/BaseDownloadTask;JJ)V
      // 178: goto 1d4
      // 17b: aload 5
      // 17d: aload 3
      // 17e: aload 4
      // 180: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getSmallSofarBytes ()I
      // 183: aload 4
      // 185: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getSmallTotalBytes ()I
      // 188: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.pending (Lcom/liulishuo/filedownloader/BaseDownloadTask;II)V
      // 18b: goto 1d4
      // 18e: aload 5
      // 190: aload 3
      // 191: aload 4
      // 193: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getThrowable ()Ljava/lang/Throwable;
      // 196: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.error (Lcom/liulishuo/filedownloader/BaseDownloadTask;Ljava/lang/Throwable;)V
      // 199: goto 1d4
      // 19c: aload 2
      // 19d: ifnull 1b2
      // 1a0: aload 2
      // 1a1: aload 3
      // 1a2: aload 4
      // 1a4: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getLargeSofarBytes ()J
      // 1a7: aload 4
      // 1a9: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getLargeTotalBytes ()J
      // 1ac: invokevirtual com/liulishuo/filedownloader/FileDownloadLargeFileListener.paused (Lcom/liulishuo/filedownloader/BaseDownloadTask;JJ)V
      // 1af: goto 1d4
      // 1b2: aload 5
      // 1b4: aload 3
      // 1b5: aload 4
      // 1b7: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getSmallSofarBytes ()I
      // 1ba: aload 4
      // 1bc: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getSmallTotalBytes ()I
      // 1bf: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.paused (Lcom/liulishuo/filedownloader/BaseDownloadTask;II)V
      // 1c2: goto 1d4
      // 1c5: aload 5
      // 1c7: aload 3
      // 1c8: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.completed (Lcom/liulishuo/filedownloader/BaseDownloadTask;)V
      // 1cb: goto 1d4
      // 1ce: aload 5
      // 1d0: aload 3
      // 1d1: invokevirtual com/liulishuo/filedownloader/FileDownloadListener.warn (Lcom/liulishuo/filedownloader/BaseDownloadTask;)V
      // 1d4: return
      // 1d5: new java/lang/IllegalArgumentException
      // 1d8: dup
      // 1d9: ldc_w "can't handover the message, no master to receive this message(status[%d]) size[%d]"
      // 1dc: bipush 2
      // 1dd: anewarray 4
      // 1e0: dup
      // 1e1: bipush 0
      // 1e2: iload 1
      // 1e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e6: aastore
      // 1e7: dup
      // 1e8: bipush 1
      // 1e9: aload 0
      // 1ea: getfield com/liulishuo/filedownloader/FileDownloadMessenger.parcelQueue Ljava/util/Queue;
      // 1ed: invokeinterface java/util/Queue.size ()I 1
      // 1f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f5: aastore
      // 1f6: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 1f9: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 1fc: athrow
   }

   @Override
   public boolean isBlockingCompleted() {
      boolean var1;
      if (this.parcelQueue.peek().getStatus() == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean notifyBegin() {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify begin %s", this.mTask);
      }

      if (this.mTask == null) {
         FileDownloadLog.w(this, "can't begin the task, the holder fo the messenger is nil, %d", this.parcelQueue.size());
         return false;
      } else {
         this.mLifeCycleCallback.onBegin();
         return true;
      }
   }

   @Override
   public void notifyBlockComplete(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify block completed %s %s", this.mTask, Thread.currentThread().getName());
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   @Override
   public void notifyCompleted(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify completed %s", this.mTask);
      }

      this.mLifeCycleCallback.onOver();
      this.process(var1);
   }

   @Override
   public void notifyConnected(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify connected %s", this.mTask);
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   @Override
   public void notifyError(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         BaseDownloadTask.IRunningTask var2 = this.mTask;
         FileDownloadLog.d(this, "notify error %s %s", var2, var2.getOrigin().getErrorCause());
      }

      this.mLifeCycleCallback.onOver();
      this.process(var1);
   }

   @Override
   public void notifyPaused(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify paused %s", this.mTask);
      }

      this.mLifeCycleCallback.onOver();
      this.process(var1);
   }

   @Override
   public void notifyPending(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify pending %s", this.mTask);
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   @Override
   public void notifyProgress(MessageSnapshot var1) {
      BaseDownloadTask var2 = this.mTask.getOrigin();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify progress %s %d %d", var2, var2.getLargeFileSoFarBytes(), var2.getLargeFileTotalBytes());
      }

      if (var2.getCallbackProgressTimes() <= 0) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "notify progress but client not request notify %s", this.mTask);
         }
      } else {
         this.mLifeCycleCallback.onIng();
         this.process(var1);
      }
   }

   @Override
   public void notifyRetry(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         BaseDownloadTask var2 = this.mTask.getOrigin();
         FileDownloadLog.d(this, "notify retry %s %d %d %s", this.mTask, var2.getAutoRetryTimes(), var2.getRetryingTimes(), var2.getErrorCause());
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   @Override
   public void notifyStarted(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify started %s", this.mTask);
      }

      this.mLifeCycleCallback.onIng();
      this.process(var1);
   }

   @Override
   public void notifyWarn(MessageSnapshot var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "notify warn %s", this.mTask);
      }

      this.mLifeCycleCallback.onOver();
      this.process(var1);
   }

   @Override
   public void reAppointment(BaseDownloadTask.IRunningTask var1, BaseDownloadTask.LifeCycleCallback var2) {
      if (this.mTask == null) {
         this.init(var1, var2);
      } else {
         throw new IllegalStateException(FileDownloadUtils.formatString("the messenger is working, can't re-appointment for %s", var1));
      }
   }

   @Override
   public String toString() {
      BaseDownloadTask.IRunningTask var2 = this.mTask;
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = var2.getOrigin().getId();
      }

      return FileDownloadUtils.formatString("%d:%s", var1, super.toString());
   }
}
