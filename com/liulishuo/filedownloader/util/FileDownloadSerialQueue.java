package com.liulishuo.filedownloader.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Handler.Callback;
import com.liulishuo.filedownloader.BaseDownloadTask;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class FileDownloadSerialQueue {
   public static final int ID_INVALID = 0;
   private static final int WHAT_NEXT = 1;
   final FileDownloadSerialQueue.SerialFinishCallback finishCallback;
   private final Handler mHandler;
   private final HandlerThread mHandlerThread;
   private final BlockingQueue<BaseDownloadTask> mTasks;
   private final Object operationLock = new Object();
   volatile boolean paused;
   private final List<BaseDownloadTask> pausedList;
   volatile BaseDownloadTask workingTask;

   public FileDownloadSerialQueue() {
      this.mTasks = new LinkedBlockingQueue<>();
      this.pausedList = new ArrayList<>();
      this.paused = false;
      HandlerThread var1 = new HandlerThread(FileDownloadUtils.getThreadPoolName("SerialDownloadManager"));
      this.mHandlerThread = var1;
      var1.start();
      this.mHandler = new Handler(var1.getLooper(), new FileDownloadSerialQueue.SerialLoop(this));
      this.finishCallback = new FileDownloadSerialQueue.SerialFinishCallback(new WeakReference<>(this));
      this.sendNext();
   }

   private void sendNext() {
      this.mHandler.sendEmptyMessage(1);
   }

   public void enqueue(BaseDownloadTask param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/util/FileDownloadSerialQueue.finishCallback Lcom/liulishuo/filedownloader/util/FileDownloadSerialQueue$SerialFinishCallback;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/util/FileDownloadSerialQueue.paused Z
      // 0b: ifeq 1c
      // 0e: aload 0
      // 0f: getfield com/liulishuo/filedownloader/util/FileDownloadSerialQueue.pausedList Ljava/util/List;
      // 12: aload 1
      // 13: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 18: pop
      // 19: aload 2
      // 1a: monitorexit
      // 1b: return
      // 1c: aload 0
      // 1d: getfield com/liulishuo/filedownloader/util/FileDownloadSerialQueue.mTasks Ljava/util/concurrent/BlockingQueue;
      // 20: aload 1
      // 21: invokeinterface java/util/concurrent/BlockingQueue.put (Ljava/lang/Object;)V 2
      // 26: goto 2e
      // 29: astore 1
      // 2a: aload 1
      // 2b: invokevirtual java/lang/InterruptedException.printStackTrace ()V
      // 2e: aload 2
      // 2f: monitorexit
      // 30: return
      // 31: astore 1
      // 32: aload 2
      // 33: monitorexit
      // 34: aload 1
      // 35: athrow
   }

   public int getWaitingTaskCount() {
      return this.mTasks.size() + this.pausedList.size();
   }

   public int getWorkingTaskId() {
      int var1;
      if (this.workingTask != null) {
         var1 = this.workingTask.getId();
      } else {
         var1 = 0;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void pause() {
      FileDownloadSerialQueue.SerialFinishCallback var1 = this.finishCallback;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label145: {
         try {
            if (this.paused) {
               FileDownloadLog.w(this, "require pause this queue(remain %d), but it has already been paused", this.mTasks.size());
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label145;
         }

         try {
            this.paused = true;
            this.mTasks.drainTo(this.pausedList);
            if (this.workingTask != null) {
               this.workingTask.removeFinishListener(this.finishCallback);
               this.workingTask.pause();
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var23 = false;
            break label145;
         }

         label135:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var24 = false;
            break label135;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var25 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void resume() {
      FileDownloadSerialQueue.SerialFinishCallback var1 = this.finishCallback;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label205: {
         try {
            if (!this.paused) {
               FileDownloadLog.w(this, "require resume this queue(remain %d), but it is still running", this.mTasks.size());
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label205;
         }

         label195: {
            try {
               this.paused = false;
               this.mTasks.addAll(this.pausedList);
               this.pausedList.clear();
               if (this.workingTask == null) {
                  this.sendNext();
                  break label195;
               }
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var33 = false;
               break label205;
            }

            try {
               this.workingTask.addFinishListener(this.finishCallback);
               this.workingTask.start();
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var34 = false;
               break label205;
            }
         }

         label186:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var35 = false;
            break label186;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var36 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public List<BaseDownloadTask> shutdown() {
      FileDownloadSerialQueue.SerialFinishCallback var1 = this.finishCallback;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.workingTask != null) {
               this.pause();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            ArrayList var15 = new ArrayList<>(this.pausedList);
            this.pausedList.clear();
            this.mHandler.removeMessages(1);
            this.mHandlerThread.interrupt();
            this.mHandlerThread.quit();
            // $VF: monitorexit
            return var15;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   private static class SerialFinishCallback implements BaseDownloadTask.FinishListener {
      private final WeakReference<FileDownloadSerialQueue> mQueueWeakReference;

      SerialFinishCallback(WeakReference<FileDownloadSerialQueue> var1) {
         this.mQueueWeakReference = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void over(BaseDownloadTask var1) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label152: {
            try {
               var1.removeFinishListener(this);
               var23 = this.mQueueWeakReference;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label152;
            }

            if (var23 == null) {
               // $VF: monitorexit
               return;
            }

            try {
               var24 = (FileDownloadSerialQueue)var23.get();
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label152;
            }

            if (var24 == null) {
               // $VF: monitorexit
               return;
            }

            boolean var2;
            try {
               var24.workingTask = null;
               var2 = var24.paused;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label152;
            }

            if (var2) {
               // $VF: monitorexit
               return;
            }

            try {
               var24.sendNext();
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var28 = false;
               break label152;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var25 = var10000;
         // $VF: monitorexit
         throw var25;
      }
   }

   private class SerialLoop implements Callback {
      final FileDownloadSerialQueue this$0;

      private SerialLoop(FileDownloadSerialQueue var1) {
         this.this$0 = var1;
      }

      public boolean handleMessage(Message var1) {
         if (var1.what == 1) {
            try {
               if (!this.this$0.paused) {
                  FileDownloadSerialQueue var3 = this.this$0;
                  var3.workingTask = var3.mTasks.take();
                  this.this$0.workingTask.addFinishListener(this.this$0.finishCallback).start();
               }
            } catch (InterruptedException var2) {
            }
         }

         return false;
      }
   }
}
