package com.liulishuo.filedownloader;

import android.app.Notification;
import java.io.File;

public class FileDownloadLine {
   private void wait(FileDownloadLine.ConnectSubscriber param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new com/liulishuo/filedownloader/FileDownloadLine$ConnectListener
      // 03: dup
      // 04: aload 1
      // 05: invokespecial com/liulishuo/filedownloader/FileDownloadLine$ConnectListener.<init> (Lcom/liulishuo/filedownloader/FileDownloadLine$ConnectSubscriber;)V
      // 08: astore 1
      // 09: aload 1
      // 0a: monitorenter
      // 0b: invokestatic com/liulishuo/filedownloader/FileDownloader.getImpl ()Lcom/liulishuo/filedownloader/FileDownloader;
      // 0e: aload 1
      // 0f: invokevirtual com/liulishuo/filedownloader/FileDownloader.bindService (Ljava/lang/Runnable;)V
      // 12: aload 1
      // 13: invokevirtual com/liulishuo/filedownloader/FileDownloadLine$ConnectListener.isFinished ()Z
      // 16: ifne 47
      // 19: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 1c: astore 3
      // 1d: invokestatic android/os/Looper.getMainLooper ()Landroid/os/Looper;
      // 20: invokevirtual android/os/Looper.getThread ()Ljava/lang/Thread;
      // 23: astore 2
      // 24: aload 3
      // 25: aload 2
      // 26: if_acmpeq 3b
      // 29: aload 1
      // 2a: ldc2_w 200000
      // 2d: invokevirtual java/lang/Object.wait (J)V
      // 30: goto 47
      // 33: astore 2
      // 34: aload 2
      // 35: invokevirtual java/lang/InterruptedException.printStackTrace ()V
      // 38: goto 47
      // 3b: new java/lang/IllegalThreadStateException
      // 3e: astore 2
      // 3f: aload 2
      // 40: ldc "Sorry, FileDownloader can not block the main thread, because the system is also  callbacks ServiceConnection#onServiceConnected method in the main thread."
      // 42: invokespecial java/lang/IllegalThreadStateException.<init> (Ljava/lang/String;)V
      // 45: aload 2
      // 46: athrow
      // 47: aload 1
      // 48: monitorexit
      // 49: return
      // 4a: astore 2
      // 4b: aload 1
      // 4c: monitorexit
      // 4d: aload 2
      // 4e: athrow
   }

   public long getSoFar(int var1) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         return FileDownloader.getImpl().getSoFar(var1);
      } else {
         FileDownloadLine.ConnectSubscriber var2 = new FileDownloadLine.ConnectSubscriber(this, var1) {
            private long mValue;
            final FileDownloadLine this$0;
            final int val$id;

            {
               this.this$0 = var1;
               this.val$id = var2;
            }

            @Override
            public void connected() {
               this.mValue = FileDownloader.getImpl().getSoFar(this.val$id);
            }

            @Override
            public Object getValue() {
               return this.mValue;
            }
         };
         this.wait(var2);
         return (Long)var2.getValue();
      }
   }

   public byte getStatus(int var1, String var2) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         return FileDownloader.getImpl().getStatus(var1, var2);
      } else if (var2 != null && new File(var2).exists()) {
         return -3;
      } else {
         FileDownloadLine.ConnectSubscriber var3 = new FileDownloadLine.ConnectSubscriber(this, var1, var2) {
            private byte mValue;
            final FileDownloadLine this$0;
            final int val$id;
            final String val$path;

            {
               this.this$0 = var1;
               this.val$id = var2;
               this.val$path = var3;
            }

            @Override
            public void connected() {
               this.mValue = FileDownloader.getImpl().getStatus(this.val$id, this.val$path);
            }

            @Override
            public Object getValue() {
               return this.mValue;
            }
         };
         this.wait(var3);
         return (Byte)var3.getValue();
      }
   }

   public long getTotal(int var1) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         return FileDownloader.getImpl().getTotal(var1);
      } else {
         FileDownloadLine.ConnectSubscriber var2 = new FileDownloadLine.ConnectSubscriber(this, var1) {
            private long mValue;
            final FileDownloadLine this$0;
            final int val$id;

            {
               this.this$0 = var1;
               this.val$id = var2;
            }

            @Override
            public void connected() {
               this.mValue = FileDownloader.getImpl().getTotal(this.val$id);
            }

            @Override
            public Object getValue() {
               return this.mValue;
            }
         };
         this.wait(var2);
         return (Long)var2.getValue();
      }
   }

   public void startForeground(int var1, Notification var2) {
      if (FileDownloader.getImpl().isServiceConnected()) {
         FileDownloader.getImpl().startForeground(var1, var2);
      } else {
         this.wait(new FileDownloadLine.ConnectSubscriber(this, var1, var2) {
            final FileDownloadLine this$0;
            final int val$id;
            final Notification val$notification;

            {
               this.this$0 = var1;
               this.val$id = var2;
               this.val$notification = var3;
            }

            @Override
            public void connected() {
               FileDownloader.getImpl().startForeground(this.val$id, this.val$notification);
            }

            @Override
            public Object getValue() {
               return null;
            }
         });
      }
   }

   static class ConnectListener implements Runnable {
      private boolean mIsFinished = false;
      private final FileDownloadLine.ConnectSubscriber mSubscriber;

      ConnectListener(FileDownloadLine.ConnectSubscriber var1) {
         this.mSubscriber = var1;
      }

      public boolean isFinished() {
         return this.mIsFinished;
      }

      @Override
      public void run() {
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
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/liulishuo/filedownloader/FileDownloadLine$ConnectListener.mSubscriber Lcom/liulishuo/filedownloader/FileDownloadLine$ConnectSubscriber;
         // 06: invokeinterface com/liulishuo/filedownloader/FileDownloadLine$ConnectSubscriber.connected ()V 1
         // 0b: aload 0
         // 0c: bipush 1
         // 0d: putfield com/liulishuo/filedownloader/FileDownloadLine$ConnectListener.mIsFinished Z
         // 10: aload 0
         // 11: invokevirtual java/lang/Object.notifyAll ()V
         // 14: aload 0
         // 15: monitorexit
         // 16: return
         // 17: astore 1
         // 18: aload 0
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }
   }

   interface ConnectSubscriber {
      void connected();

      Object getValue();
   }
}
