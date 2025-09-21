package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FileDownloadList {
   private final ArrayList<BaseDownloadTask.IRunningTask> mList = new ArrayList<>();

   private FileDownloadList() {
   }

   public static FileDownloadList getImpl() {
      return FileDownloadList.HolderClass.INSTANCE;
   }

   void add(BaseDownloadTask.IRunningTask var1) {
      if (!var1.getOrigin().isAttached()) {
         var1.setAttachKeyDefault();
      }

      if (var1.getMessageHandler().getMessenger().notifyBegin()) {
         this.addUnchecked(var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void addUnchecked(BaseDownloadTask.IRunningTask var1) {
      if (!var1.isMarkedAdded2List()) {
         ArrayList var2 = this.mList;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label163: {
            label155: {
               try {
                  if (this.mList.contains(var1)) {
                     FileDownloadLog.w(this, "already has %s", var1);
                     break label155;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var10001 = false;
                  break label163;
               }

               try {
                  var1.markAdded2List();
                  this.mList.add(var1);
                  if (FileDownloadLog.NEED_LOG) {
                     FileDownloadLog.v(this, "add list in all %s %d %d", var1, var1.getOrigin().getStatus(), this.mList.size());
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var24 = false;
                  break label163;
               }
            }

            label146:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var25 = false;
               break label146;
            }
         }

         while (true) {
            Throwable var23 = var10000;

            try {
               // $VF: monitorexit
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   List<BaseDownloadTask.IRunningTask> assembleTasksToStart(int var1, FileDownloadListener var2) {
      ArrayList var4 = new ArrayList();
      ArrayList var3 = this.mList;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label177: {
         Iterator var6;
         try {
            var6 = this.mList.iterator();
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var10001 = false;
            break label177;
         }

         while (true) {
            try {
               while (var6.hasNext()) {
                  BaseDownloadTask.IRunningTask var5 = (BaseDownloadTask.IRunningTask)var6.next();
                  if (var5.getOrigin().getListener() == var2 && !var5.getOrigin().isAttached()) {
                     var5.setAttachKeyByQueue(var1);
                     var4.add(var5);
                  }
               }
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var28 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return var4;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var29 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var27 = var10000;

         try {
            // $VF: monitorexit
            throw var27;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var30 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   List<BaseDownloadTask.IRunningTask> copy(FileDownloadListener var1) {
      ArrayList var5 = new ArrayList();
      ArrayList var2 = this.mList;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label166: {
         Iterator var3;
         try {
            var3 = this.mList.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label166;
         }

         while (true) {
            try {
               while (var3.hasNext()) {
                  BaseDownloadTask.IRunningTask var4 = (BaseDownloadTask.IRunningTask)var3.next();
                  if (var4.is(var1)) {
                     var5.add(var4);
                  }
               }
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var27 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return var5;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var28 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var29 = false;
            continue;
         }
      }
   }

   BaseDownloadTask.IRunningTask[] copy() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/FileDownloadList.mList Ljava/util/ArrayList;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/FileDownloadList.mList Ljava/util/ArrayList;
      // 0b: invokevirtual java/util/ArrayList.size ()I
      // 0e: anewarray 33
      // 11: astore 2
      // 12: aload 0
      // 13: getfield com/liulishuo/filedownloader/FileDownloadList.mList Ljava/util/ArrayList;
      // 16: aload 2
      // 17: invokevirtual java/util/ArrayList.toArray ([Ljava/lang/Object;)[Ljava/lang/Object;
      // 1a: checkcast [Lcom/liulishuo/filedownloader/BaseDownloadTask$IRunningTask;
      // 1d: astore 2
      // 1e: aload 1
      // 1f: monitorexit
      // 20: aload 2
      // 21: areturn
      // 22: astore 2
      // 23: aload 1
      // 24: monitorexit
      // 25: aload 2
      // 26: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   int count(int var1) {
      ArrayList var3 = this.mList;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label170: {
         Iterator var4;
         try {
            var4 = this.mList.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label170;
         }

         int var2 = 0;

         label161:
         while (true) {
            try {
               do {
                  if (!var4.hasNext()) {
                     break label161;
                  }
               } while (!((BaseDownloadTask.IRunningTask)var4.next()).is(var1));
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var26 = false;
               break label170;
            }

            var2++;
         }

         label151:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var27 = false;
            break label151;
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var28 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void divertAndIgnoreDuplicate(List<BaseDownloadTask.IRunningTask> var1) {
      ArrayList var2 = this.mList;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label166: {
         Iterator var4;
         try {
            var4 = this.mList.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label166;
         }

         while (true) {
            try {
               while (var4.hasNext()) {
                  BaseDownloadTask.IRunningTask var3 = (BaseDownloadTask.IRunningTask)var4.next();
                  if (!var1.contains(var3)) {
                     var1.add(var3);
                  }
               }
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var26 = false;
               break;
            }

            try {
               this.mList.clear();
               // $VF: monitorexit
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var28 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BaseDownloadTask.IRunningTask get(int var1) {
      ArrayList var2 = this.mList;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label150: {
         Iterator var3;
         try {
            var3 = this.mList.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label150;
         }

         try {
            while (var3.hasNext()) {
               BaseDownloadTask.IRunningTask var4 = (BaseDownloadTask.IRunningTask)var3.next();
               if (var4.is(var1)) {
                  // $VF: monitorexit
                  return var4;
               }
            }
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var26 = false;
            break label150;
         }

         label140:
         try {
            // $VF: monitorexit
            return null;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var27 = false;
            break label140;
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var28 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   List<BaseDownloadTask.IRunningTask> getDownloadingList(int var1) {
      ArrayList var5 = new ArrayList();
      ArrayList var2 = this.mList;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label177: {
         Iterator var3;
         try {
            var3 = this.mList.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label177;
         }

         while (true) {
            try {
               while (var3.hasNext()) {
                  BaseDownloadTask.IRunningTask var4 = (BaseDownloadTask.IRunningTask)var3.next();
                  if (var4.is(var1) && !var4.isOver()) {
                     var5.add(var4);
                  }
               }
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var27 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return var5;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var28 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var29 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   List<BaseDownloadTask.IRunningTask> getReceiveServiceTaskList(int var1) {
      ArrayList var4 = new ArrayList();
      ArrayList var3 = this.mList;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label247: {
         Iterator var6;
         try {
            var6 = this.mList.iterator();
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label247;
         }

         label241:
         while (true) {
            byte var2;
            BaseDownloadTask.IRunningTask var5;
            try {
               while (true) {
                  if (!var6.hasNext()) {
                     break label241;
                  }

                  var5 = (BaseDownloadTask.IRunningTask)var6.next();
                  if (var5.is(var1) && !var5.isOver()) {
                     var2 = var5.getOrigin().getStatus();
                     break;
                  }
               }
            } catch (Throwable var36) {
               var10000 = var36;
               boolean var38 = false;
               break label247;
            }

            if (var2 != 0 && var2 != 10) {
               try {
                  var4.add(var5);
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var39 = false;
                  break label247;
               }
            }
         }

         label222:
         try {
            // $VF: monitorexit
            return var4;
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var40 = false;
            break label222;
         }
      }

      while (true) {
         Throwable var37 = var10000;

         try {
            // $VF: monitorexit
            throw var37;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var41 = false;
            continue;
         }
      }
   }

   boolean isEmpty() {
      return this.mList.isEmpty();
   }

   boolean isNotContains(BaseDownloadTask.IRunningTask var1) {
      boolean var2;
      if (!this.mList.isEmpty() && this.mList.contains(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean remove(BaseDownloadTask.IRunningTask var1, MessageSnapshot var2) {
      byte var3 = var2.getStatus();
      ArrayList var5 = this.mList;
      synchronized (var5){} // $VF: monitorenter 

      boolean var4;
      label208: {
         Throwable var10000;
         label209: {
            try {
               var4 = this.mList.remove(var1);
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var10001 = false;
               break label209;
            }

            if (var4) {
               try {
                  if (this.mList.size() == 0 && FileDownloadServiceProxy.getImpl().isRunServiceForeground()) {
                     FileDownloader.getImpl().stopForeground(true);
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var28 = false;
                  break label209;
               }
            }

            label196:
            try {
               // $VF: monitorexit
               break label208;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var29 = false;
               break label196;
            }
         }

         while (true) {
            Throwable var26 = var10000;

            try {
               // $VF: monitorexit
               throw var26;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var30 = false;
               continue;
            }
         }
      }

      if (FileDownloadLog.NEED_LOG && this.mList.size() == 0) {
         FileDownloadLog.v(this, "remove %s left %d %d", var1, var3, this.mList.size());
      }

      if (var4) {
         IFileDownloadMessenger var27 = var1.getMessageHandler().getMessenger();
         if (var3 != -4) {
            if (var3 != -3) {
               if (var3 != -2) {
                  if (var3 == -1) {
                     var27.notifyError(var2);
                  }
               } else {
                  var27.notifyPaused(var2);
               }
            } else {
               var27.notifyBlockComplete(MessageSnapshotTaker.takeBlockCompleted(var2));
            }
         } else {
            var27.notifyWarn(var2);
         }
      } else {
         FileDownloadLog.e(this, "remove error, not exist: %s %d", var1, var3);
      }

      return var4;
   }

   int size() {
      return this.mList.size();
   }

   private static final class HolderClass {
      private static final FileDownloadList INSTANCE = new FileDownloadList();
   }
}
