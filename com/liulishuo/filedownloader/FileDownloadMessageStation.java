package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

public class FileDownloadMessageStation {
   private static final Executor BLOCK_COMPLETED_POOL = FileDownloadExecutors.newDefaultThreadPool(5, "BlockCompleted");
   public static final int DEFAULT_INTERVAL = 10;
   public static final int DEFAULT_SUB_PACKAGE_SIZE = 5;
   static final int DISPOSE_MESSENGER_LIST = 2;
   static final int HANDOVER_A_MESSENGER = 1;
   static int INTERVAL = 10;
   static int SUB_PACKAGE_SIZE = 5;
   private final ArrayList<IFileDownloadMessenger> disposingList;
   private final Handler handler;
   private final Object queueLock = new Object();
   private final LinkedBlockingQueue<IFileDownloadMessenger> waitingQueue;

   private FileDownloadMessageStation() {
      this.disposingList = new ArrayList<>();
      this.handler = new Handler(Looper.getMainLooper(), new FileDownloadMessageStation.UIHandlerCallback());
      this.waitingQueue = new LinkedBlockingQueue<>();
   }

   private void enqueue(IFileDownloadMessenger param1) {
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
      // 01: getfield com/liulishuo/filedownloader/FileDownloadMessageStation.queueLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/FileDownloadMessageStation.waitingQueue Ljava/util/concurrent/LinkedBlockingQueue;
      // 0b: aload 1
      // 0c: invokevirtual java/util/concurrent/LinkedBlockingQueue.offer (Ljava/lang/Object;)Z
      // 0f: pop
      // 10: aload 2
      // 11: monitorexit
      // 12: aload 0
      // 13: invokespecial com/liulishuo/filedownloader/FileDownloadMessageStation.push ()V
      // 16: return
      // 17: astore 1
      // 18: aload 2
      // 19: monitorexit
      // 1a: aload 1
      // 1b: athrow
   }

   public static FileDownloadMessageStation getImpl() {
      return FileDownloadMessageStation.HolderClass.INSTANCE;
   }

   private void handoverInUIThread(IFileDownloadMessenger var1) {
      Handler var2 = this.handler;
      var2.sendMessage(var2.obtainMessage(1, var1));
   }

   private static boolean interceptBlockCompleteMessage(IFileDownloadMessenger var0) {
      if (var0.isBlockingCompleted()) {
         BLOCK_COMPLETED_POOL.execute(new Runnable(var0) {
            final IFileDownloadMessenger val$messenger;

            {
               this.val$messenger = var1;
            }

            @Override
            public void run() {
               this.val$messenger.handoverMessage();
            }
         });
         return true;
      } else {
         return false;
      }
   }

   public static boolean isIntervalValid() {
      boolean var0;
      if (INTERVAL > 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void push() {
      Object var6 = this.queueLock;
      synchronized (var6){} // $VF: monitorenter 

      Throwable var10000;
      label441: {
         try {
            if (!this.disposingList.isEmpty()) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var77) {
            var10000 = var77;
            boolean var10001 = false;
            break label441;
         }

         try {
            if (this.waitingQueue.isEmpty()) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var78) {
            var10000 = var78;
            boolean var82 = false;
            break label441;
         }

         boolean var4;
         try {
            var4 = isIntervalValid();
         } catch (Throwable var76) {
            var10000 = var76;
            boolean var83 = false;
            break label441;
         }

         int var2 = 0;
         int var1 = 0;
         if (!var4) {
            try {
               this.waitingQueue.drainTo(this.disposingList);
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var84 = false;
               break label441;
            }

            var1 = var2;
         } else {
            int var3;
            try {
               var2 = INTERVAL;
               var3 = Math.min(this.waitingQueue.size(), SUB_PACKAGE_SIZE);
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var85 = false;
               break label441;
            }

            for (; var1 < var3; var1++) {
               try {
                  this.disposingList.add(this.waitingQueue.remove());
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var86 = false;
                  break label441;
               }
            }

            var1 = var2;
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var72) {
            var10000 = var72;
            boolean var87 = false;
            break label441;
         }

         Handler var81 = this.handler;
         var81.sendMessageDelayed(var81.obtainMessage(2, this.disposingList), (long)var1);
         return;
      }

      while (true) {
         Throwable var5 = var10000;

         try {
            // $VF: monitorexit
            throw var5;
         } catch (Throwable var71) {
            var10000 = var71;
            boolean var88 = false;
            continue;
         }
      }
   }

   void requestEnqueue(IFileDownloadMessenger var1) {
      this.requestEnqueue(var1, false);
   }

   void requestEnqueue(IFileDownloadMessenger param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokeinterface com/liulishuo/filedownloader/IFileDownloadMessenger.handoverDirectly ()Z 1
      // 06: ifeq 10
      // 09: aload 1
      // 0a: invokeinterface com/liulishuo/filedownloader/IFileDownloadMessenger.handoverMessage ()V 1
      // 0f: return
      // 10: aload 1
      // 11: invokestatic com/liulishuo/filedownloader/FileDownloadMessageStation.interceptBlockCompleteMessage (Lcom/liulishuo/filedownloader/IFileDownloadMessenger;)Z
      // 14: ifeq 18
      // 17: return
      // 18: invokestatic com/liulishuo/filedownloader/FileDownloadMessageStation.isIntervalValid ()Z
      // 1b: ifne 6e
      // 1e: aload 0
      // 1f: getfield com/liulishuo/filedownloader/FileDownloadMessageStation.waitingQueue Ljava/util/concurrent/LinkedBlockingQueue;
      // 22: invokevirtual java/util/concurrent/LinkedBlockingQueue.isEmpty ()Z
      // 25: ifne 6e
      // 28: aload 0
      // 29: getfield com/liulishuo/filedownloader/FileDownloadMessageStation.queueLock Ljava/lang/Object;
      // 2c: astore 3
      // 2d: aload 3
      // 2e: monitorenter
      // 2f: aload 0
      // 30: getfield com/liulishuo/filedownloader/FileDownloadMessageStation.waitingQueue Ljava/util/concurrent/LinkedBlockingQueue;
      // 33: invokevirtual java/util/concurrent/LinkedBlockingQueue.isEmpty ()Z
      // 36: ifne 5d
      // 39: aload 0
      // 3a: getfield com/liulishuo/filedownloader/FileDownloadMessageStation.waitingQueue Ljava/util/concurrent/LinkedBlockingQueue;
      // 3d: invokevirtual java/util/concurrent/LinkedBlockingQueue.iterator ()Ljava/util/Iterator;
      // 40: astore 4
      // 42: aload 4
      // 44: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 49: ifeq 5d
      // 4c: aload 0
      // 4d: aload 4
      // 4f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 54: checkcast com/liulishuo/filedownloader/IFileDownloadMessenger
      // 57: invokespecial com/liulishuo/filedownloader/FileDownloadMessageStation.handoverInUIThread (Lcom/liulishuo/filedownloader/IFileDownloadMessenger;)V
      // 5a: goto 42
      // 5d: aload 0
      // 5e: getfield com/liulishuo/filedownloader/FileDownloadMessageStation.waitingQueue Ljava/util/concurrent/LinkedBlockingQueue;
      // 61: invokevirtual java/util/concurrent/LinkedBlockingQueue.clear ()V
      // 64: aload 3
      // 65: monitorexit
      // 66: goto 6e
      // 69: astore 1
      // 6a: aload 3
      // 6b: monitorexit
      // 6c: aload 1
      // 6d: athrow
      // 6e: invokestatic com/liulishuo/filedownloader/FileDownloadMessageStation.isIntervalValid ()Z
      // 71: ifeq 81
      // 74: iload 2
      // 75: ifeq 7b
      // 78: goto 81
      // 7b: aload 0
      // 7c: aload 1
      // 7d: invokespecial com/liulishuo/filedownloader/FileDownloadMessageStation.enqueue (Lcom/liulishuo/filedownloader/IFileDownloadMessenger;)V
      // 80: return
      // 81: aload 0
      // 82: aload 1
      // 83: invokespecial com/liulishuo/filedownloader/FileDownloadMessageStation.handoverInUIThread (Lcom/liulishuo/filedownloader/IFileDownloadMessenger;)V
      // 86: return
   }

   private static final class HolderClass {
      private static final FileDownloadMessageStation INSTANCE = new FileDownloadMessageStation();
   }

   private static class UIHandlerCallback implements Callback {
      private UIHandlerCallback() {
      }

      private void dispose(ArrayList<IFileDownloadMessenger> var1) {
         for (IFileDownloadMessenger var2 : var1) {
            if (!FileDownloadMessageStation.interceptBlockCompleteMessage(var2)) {
               var2.handoverMessage();
            }
         }

         var1.clear();
      }

      public boolean handleMessage(Message var1) {
         if (var1.what == 1) {
            ((IFileDownloadMessenger)var1.obj).handoverMessage();
         } else if (var1.what == 2) {
            this.dispose((ArrayList<IFileDownloadMessenger>)var1.obj);
            FileDownloadMessageStation.getImpl().push();
         }

         return true;
      }
   }
}
