package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Message;
import android.os.Handler.Callback;
import android.util.SparseArray;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

class QueuesHandler implements IQueuesHandler {
   static final int WHAT_FREEZE = 2;
   static final int WHAT_SERIAL_NEXT = 1;
   static final int WHAT_UNFREEZE = 3;
   private final SparseArray<Handler> mRunningSerialMap = new SparseArray();

   private void freezeSerialHandler(Handler var1) {
      var1.sendEmptyMessage(2);
   }

   private boolean onAssembledTasksToStart(int var1, List<BaseDownloadTask.IRunningTask> var2, FileDownloadListener var3, boolean var4) {
      if (FileDownloadMonitor.isValid()) {
         FileDownloadMonitor.getMonitor().onRequestStart(var2.size(), true, var3);
      }

      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.v(FileDownloader.class, "start list attachKey[%d] size[%d] listener[%s] isSerial[%B]", var1, var2.size(), var3, var4);
      }

      if (var2 != null && !var2.isEmpty()) {
         return false;
      } else {
         FileDownloadLog.w(
            FileDownloader.class,
            "Tasks with the listener can't start, because can't find any task with the provided listener, maybe tasks instance has been started in the past, so they are all are inUsing, if in this case, you can use [BaseDownloadTask#reuse] to reuse theme first then start again: [%s, %B]",
            var3,
            var4
         );
         return true;
      }
   }

   private void unFreezeSerialHandler(Handler var1) {
      var1.sendEmptyMessage(3);
   }

   @Override
   public boolean contain(int var1) {
      boolean var2;
      if (this.mRunningSerialMap.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void freezeAllSerialQueues() {
      for (int var1 = 0; var1 < this.mRunningSerialMap.size(); var1++) {
         int var2 = this.mRunningSerialMap.keyAt(var1);
         this.freezeSerialHandler((Handler)this.mRunningSerialMap.get(var2));
      }
   }

   @Override
   public int serialQueueSize() {
      return this.mRunningSerialMap.size();
   }

   @Override
   public boolean startQueueParallel(FileDownloadListener var1) {
      int var2 = var1.hashCode();
      List var3 = FileDownloadList.getImpl().assembleTasksToStart(var2, var1);
      if (this.onAssembledTasksToStart(var2, var3, var1, false)) {
         return false;
      } else {
         Iterator var4 = var3.iterator();

         while (var4.hasNext()) {
            ((BaseDownloadTask.IRunningTask)var4.next()).startTaskByQueue();
         }

         return true;
      }
   }

   @Override
   public boolean startQueueSerial(FileDownloadListener param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: new com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback
      // 03: dup
      // 04: aload 0
      // 05: invokespecial com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.<init> (Lcom/liulishuo/filedownloader/QueuesHandler;)V
      // 08: astore 4
      // 0a: aload 4
      // 0c: invokevirtual java/lang/Object.hashCode ()I
      // 0f: istore 2
      // 10: invokestatic com/liulishuo/filedownloader/FileDownloadList.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadList;
      // 13: iload 2
      // 14: aload 1
      // 15: invokevirtual com/liulishuo/filedownloader/FileDownloadList.assembleTasksToStart (ILcom/liulishuo/filedownloader/FileDownloadListener;)Ljava/util/List;
      // 18: astore 3
      // 19: aload 0
      // 1a: iload 2
      // 1b: aload 3
      // 1c: aload 1
      // 1d: bipush 1
      // 1e: invokespecial com/liulishuo/filedownloader/QueuesHandler.onAssembledTasksToStart (ILjava/util/List;Lcom/liulishuo/filedownloader/FileDownloadListener;Z)Z
      // 21: ifeq 26
      // 24: bipush 0
      // 25: ireturn
      // 26: new android/os/HandlerThread
      // 29: dup
      // 2a: ldc "filedownloader serial thread %s-%d"
      // 2c: bipush 2
      // 2d: anewarray 4
      // 30: dup
      // 31: bipush 0
      // 32: aload 1
      // 33: aastore
      // 34: dup
      // 35: bipush 1
      // 36: iload 2
      // 37: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3a: aastore
      // 3b: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 3e: invokespecial android/os/HandlerThread.<init> (Ljava/lang/String;)V
      // 41: astore 1
      // 42: aload 1
      // 43: invokevirtual android/os/HandlerThread.start ()V
      // 46: new android/os/Handler
      // 49: dup
      // 4a: aload 1
      // 4b: invokevirtual android/os/HandlerThread.getLooper ()Landroid/os/Looper;
      // 4e: aload 4
      // 50: invokespecial android/os/Handler.<init> (Landroid/os/Looper;Landroid/os/Handler$Callback;)V
      // 53: astore 1
      // 54: aload 4
      // 56: aload 1
      // 57: invokevirtual com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.setHandler (Landroid/os/Handler;)V
      // 5a: aload 4
      // 5c: aload 3
      // 5d: invokevirtual com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.setList (Ljava/util/List;)V
      // 60: aload 4
      // 62: bipush 0
      // 63: invokestatic com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.access$000 (Lcom/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback;I)V
      // 66: aload 0
      // 67: getfield com/liulishuo/filedownloader/QueuesHandler.mRunningSerialMap Landroid/util/SparseArray;
      // 6a: astore 3
      // 6b: aload 3
      // 6c: monitorenter
      // 6d: aload 0
      // 6e: getfield com/liulishuo/filedownloader/QueuesHandler.mRunningSerialMap Landroid/util/SparseArray;
      // 71: iload 2
      // 72: aload 1
      // 73: invokevirtual android/util/SparseArray.put (ILjava/lang/Object;)V
      // 76: aload 3
      // 77: monitorexit
      // 78: bipush 1
      // 79: ireturn
      // 7a: astore 1
      // 7b: aload 3
      // 7c: monitorexit
      // 7d: aload 1
      // 7e: athrow
   }

   @Override
   public void unFreezeSerialQueues(List<Integer> var1) {
      for (Integer var3 : var1) {
         this.unFreezeSerialHandler((Handler)this.mRunningSerialMap.get(var3));
      }
   }

   private static class SerialFinishListener implements BaseDownloadTask.FinishListener {
      private int nextIndex;
      private final WeakReference<QueuesHandler.SerialHandlerCallback> wSerialHandlerCallback;

      private SerialFinishListener(WeakReference<QueuesHandler.SerialHandlerCallback> var1) {
         this.wSerialHandlerCallback = var1;
      }

      @Override
      public void over(BaseDownloadTask var1) {
         WeakReference var2 = this.wSerialHandlerCallback;
         if (var2 != null && var2.get() != null) {
            this.wSerialHandlerCallback.get().goNext(this.nextIndex);
         }
      }

      public BaseDownloadTask.FinishListener setNextIndex(int var1) {
         this.nextIndex = var1;
         return this;
      }
   }

   private class SerialHandlerCallback implements Callback {
      private Handler mHandler;
      private List<BaseDownloadTask.IRunningTask> mList;
      private int mRunningIndex;
      private QueuesHandler.SerialFinishListener mSerialFinishListener;
      final QueuesHandler this$0;

      SerialHandlerCallback(QueuesHandler var1) {
         this.this$0 = var1;
         this.mRunningIndex = 0;
         this.mSerialFinishListener = new QueuesHandler.SerialFinishListener(new WeakReference<>(this));
      }

      private void goNext(int var1) {
         Handler var2 = this.mHandler;
         if (var2 != null && this.mList != null) {
            Message var3 = var2.obtainMessage();
            var3.what = 1;
            var3.arg1 = var1;
            if (FileDownloadLog.NEED_LOG) {
               List var4 = this.mList;
               FileDownloadListener var5 = null;
               if (var4 != null && var4.get(0) != null) {
                  var5 = this.mList.get(0).getOrigin().getListener();
               }

               FileDownloadLog.d(QueuesHandler.SerialHandlerCallback.class, "start next %s %s", var5, var3.arg1);
            }

            this.mHandler.sendMessage(var3);
         } else {
            FileDownloadLog.w(this, "need go next %d, but params is not ready %s %s", var1, this.mHandler, this.mList);
         }
      }

      public void freeze() {
         this.mList.get(this.mRunningIndex).getOrigin().removeFinishListener(this.mSerialFinishListener);
         this.mHandler.removeCallbacksAndMessages(null);
      }

      public boolean handleMessage(Message param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 000: ldc com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback
         // 002: astore 4
         // 004: aload 1
         // 005: getfield android/os/Message.what I
         // 008: bipush 1
         // 009: if_icmpne 165
         // 00c: aload 1
         // 00d: getfield android/os/Message.arg1 I
         // 010: aload 0
         // 011: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mList Ljava/util/List;
         // 014: invokeinterface java/util/List.size ()I 1
         // 019: if_icmplt 0cc
         // 01c: aload 0
         // 01d: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.this$0 Lcom/liulishuo/filedownloader/QueuesHandler;
         // 020: invokestatic com/liulishuo/filedownloader/QueuesHandler.access$200 (Lcom/liulishuo/filedownloader/QueuesHandler;)Landroid/util/SparseArray;
         // 023: astore 3
         // 024: aload 3
         // 025: monitorenter
         // 026: aload 0
         // 027: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.this$0 Lcom/liulishuo/filedownloader/QueuesHandler;
         // 02a: invokestatic com/liulishuo/filedownloader/QueuesHandler.access$200 (Lcom/liulishuo/filedownloader/QueuesHandler;)Landroid/util/SparseArray;
         // 02d: aload 0
         // 02e: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mList Ljava/util/List;
         // 031: bipush 0
         // 032: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // 037: checkcast com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask
         // 03a: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getAttachKey ()I 1
         // 03f: invokevirtual android/util/SparseArray.remove (I)V
         // 042: aload 3
         // 043: monitorexit
         // 044: aload 0
         // 045: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mHandler Landroid/os/Handler;
         // 048: astore 5
         // 04a: aconst_null
         // 04b: astore 3
         // 04c: aload 5
         // 04e: ifnull 072
         // 051: aload 5
         // 053: invokevirtual android/os/Handler.getLooper ()Landroid/os/Looper;
         // 056: ifnull 072
         // 059: aload 0
         // 05a: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mHandler Landroid/os/Handler;
         // 05d: invokevirtual android/os/Handler.getLooper ()Landroid/os/Looper;
         // 060: invokevirtual android/os/Looper.quit ()V
         // 063: aload 0
         // 064: aconst_null
         // 065: putfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mHandler Landroid/os/Handler;
         // 068: aload 0
         // 069: aconst_null
         // 06a: putfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mList Ljava/util/List;
         // 06d: aload 0
         // 06e: aconst_null
         // 06f: putfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mSerialFinishListener Lcom/liulishuo/filedownloader/QueuesHandler$SerialFinishListener;
         // 072: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
         // 075: ifeq 0c5
         // 078: aload 0
         // 079: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mList Ljava/util/List;
         // 07c: astore 5
         // 07e: aload 5
         // 080: ifnonnull 086
         // 083: goto 0ac
         // 086: aload 5
         // 088: bipush 0
         // 089: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // 08e: ifnonnull 094
         // 091: goto 0ac
         // 094: aload 0
         // 095: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mList Ljava/util/List;
         // 098: bipush 0
         // 099: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // 09e: checkcast com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask
         // 0a1: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getOrigin ()Lcom/liulishuo/filedownloader/BaseDownloadTask; 1
         // 0a6: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getListener ()Lcom/liulishuo/filedownloader/FileDownloadListener; 1
         // 0ab: astore 3
         // 0ac: aload 4
         // 0ae: ldc "final serial %s %d"
         // 0b0: bipush 2
         // 0b1: anewarray 4
         // 0b4: dup
         // 0b5: bipush 0
         // 0b6: aload 3
         // 0b7: aastore
         // 0b8: dup
         // 0b9: bipush 1
         // 0ba: aload 1
         // 0bb: getfield android/os/Message.arg1 I
         // 0be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 0c1: aastore
         // 0c2: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
         // 0c5: bipush 1
         // 0c6: ireturn
         // 0c7: astore 1
         // 0c8: aload 3
         // 0c9: monitorexit
         // 0ca: aload 1
         // 0cb: athrow
         // 0cc: aload 1
         // 0cd: getfield android/os/Message.arg1 I
         // 0d0: istore 2
         // 0d1: aload 0
         // 0d2: iload 2
         // 0d3: putfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mRunningIndex I
         // 0d6: aload 0
         // 0d7: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mList Ljava/util/List;
         // 0da: iload 2
         // 0db: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // 0e0: checkcast com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask
         // 0e3: astore 5
         // 0e5: aload 5
         // 0e7: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getPauseLock ()Ljava/lang/Object; 1
         // 0ec: astore 3
         // 0ed: aload 3
         // 0ee: monitorenter
         // 0ef: aload 5
         // 0f1: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getOrigin ()Lcom/liulishuo/filedownloader/BaseDownloadTask; 1
         // 0f6: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getStatus ()B 1
         // 0fb: ifne 132
         // 0fe: invokestatic com/liulishuo/filedownloader/FileDownloadList.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadList;
         // 101: aload 5
         // 103: invokevirtual com/liulishuo/filedownloader/FileDownloadList.isNotContains (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)Z
         // 106: ifeq 10c
         // 109: goto 132
         // 10c: aload 5
         // 10e: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getOrigin ()Lcom/liulishuo/filedownloader/BaseDownloadTask; 1
         // 113: aload 0
         // 114: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mSerialFinishListener Lcom/liulishuo/filedownloader/QueuesHandler$SerialFinishListener;
         // 117: aload 0
         // 118: getfield com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.mRunningIndex I
         // 11b: bipush 1
         // 11c: iadd
         // 11d: invokevirtual com/liulishuo/filedownloader/QueuesHandler$SerialFinishListener.setNextIndex (I)Lcom/liulishuo/filedownloader/BaseDownloadTask$FinishListener;
         // 120: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.addFinishListener (Lcom/liulishuo/filedownloader/BaseDownloadTask$FinishListener;)Lcom/liulishuo/filedownloader/BaseDownloadTask; 2
         // 125: pop
         // 126: aload 5
         // 128: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.startTaskByQueue ()V 1
         // 12d: aload 3
         // 12e: monitorexit
         // 12f: goto 180
         // 132: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
         // 135: ifeq 152
         // 138: aload 4
         // 13a: ldc "direct go next by not contains %s %d"
         // 13c: bipush 2
         // 13d: anewarray 4
         // 140: dup
         // 141: bipush 0
         // 142: aload 5
         // 144: aastore
         // 145: dup
         // 146: bipush 1
         // 147: aload 1
         // 148: getfield android/os/Message.arg1 I
         // 14b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 14e: aastore
         // 14f: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
         // 152: aload 0
         // 153: aload 1
         // 154: getfield android/os/Message.arg1 I
         // 157: bipush 1
         // 158: iadd
         // 159: invokespecial com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.goNext (I)V
         // 15c: aload 3
         // 15d: monitorexit
         // 15e: bipush 1
         // 15f: ireturn
         // 160: astore 1
         // 161: aload 3
         // 162: monitorexit
         // 163: aload 1
         // 164: athrow
         // 165: aload 1
         // 166: getfield android/os/Message.what I
         // 169: bipush 2
         // 16a: if_icmpne 174
         // 16d: aload 0
         // 16e: invokevirtual com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.freeze ()V
         // 171: goto 180
         // 174: aload 1
         // 175: getfield android/os/Message.what I
         // 178: bipush 3
         // 179: if_icmpne 180
         // 17c: aload 0
         // 17d: invokevirtual com/liulishuo/filedownloader/QueuesHandler$SerialHandlerCallback.unfreeze ()V
         // 180: bipush 1
         // 181: ireturn
      }

      public void setHandler(Handler var1) {
         this.mHandler = var1;
      }

      public void setList(List<BaseDownloadTask.IRunningTask> var1) {
         this.mList = var1;
      }

      public void unfreeze() {
         this.goNext(this.mRunningIndex);
      }
   }
}
