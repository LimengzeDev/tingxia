package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LostServiceConnectedHandler extends FileDownloadConnectListener implements ILostServiceConnectedHandler {
   private final ArrayList<BaseDownloadTask.IRunningTask> mWaitingList = new ArrayList<>();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void connected() {
      IQueuesHandler var4 = FileDownloader.getImpl().getQueuesHandler();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "The downloader service is connected.");
      }

      ArrayList var2 = this.mWaitingList;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label260: {
         ArrayList var3;
         Iterator var6;
         try {
            List var5 = (List)this.mWaitingList.clone();
            this.mWaitingList.clear();
            var3 = new ArrayList(var4.serialQueueSize());
            var6 = var5.iterator();
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label260;
         }

         label259:
         while (true) {
            label256:
            while (true) {
               BaseDownloadTask.IRunningTask var38;
               try {
                  while (true) {
                     if (!var6.hasNext()) {
                        break label256;
                     }

                     var38 = (BaseDownloadTask.IRunningTask)var6.next();
                     int var1 = var38.getAttachKey();
                     if (!var4.contain(var1)) {
                        break;
                     }

                     var38.getOrigin().asInQueueTask().enqueue();
                     if (!var3.contains(var1)) {
                        var3.add(var1);
                     }
                  }
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var39 = false;
                  break label259;
               }

               try {
                  var38.startTaskByRescue();
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var40 = false;
                  break label259;
               }
            }

            try {
               var4.unFreezeSerialQueues(var3);
               // $VF: monitorexit
               return;
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var41 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var37 = var10000;

         try {
            // $VF: monitorexit
            throw var37;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var42 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void disconnected() {
      if (this.getConnectStatus() == DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
         IQueuesHandler var2 = FileDownloader.getImpl().getQueuesHandler();
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "lost the connection to the file download service, and current active task size is %d", FileDownloadList.getImpl().size());
         }

         if (FileDownloadList.getImpl().size() > 0) {
            ArrayList var1 = this.mWaitingList;
            synchronized (var1){} // $VF: monitorenter 

            label224: {
               Throwable var10000;
               label215: {
                  Iterator var3;
                  try {
                     FileDownloadList.getImpl().divertAndIgnoreDuplicate(this.mWaitingList);
                     var3 = this.mWaitingList.iterator();
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var10001 = false;
                     break label215;
                  }

                  while (true) {
                     try {
                        if (var3.hasNext()) {
                           ((BaseDownloadTask.IRunningTask)var3.next()).free();
                           continue;
                        }
                     } catch (Throwable var28) {
                        var10000 = var28;
                        boolean var30 = false;
                        break;
                     }

                     try {
                        var2.freezeAllSerialQueues();
                        // $VF: monitorexit
                        break label224;
                     } catch (Throwable var26) {
                        var10000 = var26;
                        boolean var31 = false;
                        break;
                     }
                  }
               }

               while (true) {
                  Throwable var29 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var29;
                  } catch (Throwable var25) {
                     var10000 = var25;
                     boolean var32 = false;
                     continue;
                  }
               }
            }

            try {
               FileDownloader.getImpl().bindService();
            } catch (IllegalStateException var24) {
               FileDownloadLog.w(this, "restart service failed, you may need to restart downloading manually when the app comes back to foreground");
            }
         }
      } else if (FileDownloadList.getImpl().size() > 0) {
         FileDownloadLog.w(this, "file download service has be unbound but the size of active tasks are not empty %d ", FileDownloadList.getImpl().size());
      }
   }

   @Override
   public boolean dispatchTaskStart(BaseDownloadTask.IRunningTask param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: invokestatic com/liulishuo/filedownloader/FileDownloader.getImpl ()Lcom/liulishuo/filedownloader/FileDownloader;
      // 03: invokevirtual com/liulishuo/filedownloader/FileDownloader.isServiceConnected ()Z
      // 06: ifne 6b
      // 09: aload 0
      // 0a: getfield com/liulishuo/filedownloader/LostServiceConnectedHandler.mWaitingList Ljava/util/ArrayList;
      // 0d: astore 2
      // 0e: aload 2
      // 0f: monitorenter
      // 10: invokestatic com/liulishuo/filedownloader/FileDownloader.getImpl ()Lcom/liulishuo/filedownloader/FileDownloader;
      // 13: invokevirtual com/liulishuo/filedownloader/FileDownloader.isServiceConnected ()Z
      // 16: ifne 61
      // 19: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 1c: ifeq 3a
      // 1f: aload 0
      // 20: ldc "Waiting for connecting with the downloader service... %d"
      // 22: bipush 1
      // 23: anewarray 40
      // 26: dup
      // 27: bipush 0
      // 28: aload 1
      // 29: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getOrigin ()Lcom/liulishuo/filedownloader/BaseDownloadTask; 1
      // 2e: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask.getId ()I 1
      // 33: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 36: aastore
      // 37: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 3a: invokestatic com/liulishuo/filedownloader/FileDownloadServiceProxy.getImpl ()Lcom/liulishuo/filedownloader/FileDownloadServiceProxy;
      // 3d: invokestatic com/liulishuo/filedownloader/util/FileDownloadHelper.getAppContext ()Landroid/content/Context;
      // 40: invokevirtual com/liulishuo/filedownloader/FileDownloadServiceProxy.bindStartByContext (Landroid/content/Context;)V
      // 43: aload 0
      // 44: getfield com/liulishuo/filedownloader/LostServiceConnectedHandler.mWaitingList Ljava/util/ArrayList;
      // 47: aload 1
      // 48: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
      // 4b: ifne 5d
      // 4e: aload 1
      // 4f: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.free ()V 1
      // 54: aload 0
      // 55: getfield com/liulishuo/filedownloader/LostServiceConnectedHandler.mWaitingList Ljava/util/ArrayList;
      // 58: aload 1
      // 59: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 5c: pop
      // 5d: aload 2
      // 5e: monitorexit
      // 5f: bipush 1
      // 60: ireturn
      // 61: aload 2
      // 62: monitorexit
      // 63: goto 6b
      // 66: astore 1
      // 67: aload 2
      // 68: monitorexit
      // 69: aload 1
      // 6a: athrow
      // 6b: aload 0
      // 6c: aload 1
      // 6d: invokevirtual com/liulishuo/filedownloader/LostServiceConnectedHandler.taskWorkFine (Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;)V
      // 70: bipush 0
      // 71: ireturn
   }

   @Override
   public boolean isInWaitingList(BaseDownloadTask.IRunningTask var1) {
      boolean var2;
      if (!this.mWaitingList.isEmpty() && this.mWaitingList.contains(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void taskWorkFine(BaseDownloadTask.IRunningTask param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/LostServiceConnectedHandler.mWaitingList Ljava/util/ArrayList;
      // 04: invokevirtual java/util/ArrayList.isEmpty ()Z
      // 07: ifne 24
      // 0a: aload 0
      // 0b: getfield com/liulishuo/filedownloader/LostServiceConnectedHandler.mWaitingList Ljava/util/ArrayList;
      // 0e: astore 2
      // 0f: aload 2
      // 10: monitorenter
      // 11: aload 0
      // 12: getfield com/liulishuo/filedownloader/LostServiceConnectedHandler.mWaitingList Ljava/util/ArrayList;
      // 15: aload 1
      // 16: invokevirtual java/util/ArrayList.remove (Ljava/lang/Object;)Z
      // 19: pop
      // 1a: aload 2
      // 1b: monitorexit
      // 1c: goto 24
      // 1f: astore 1
      // 20: aload 2
      // 21: monitorexit
      // 22: aload 1
      // 23: athrow
      // 24: return
   }
}
