package com.liulishuo.filedownloader.services;

import android.util.SparseArray;
import com.liulishuo.filedownloader.download.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

class FileDownloadThreadPool {
   private int mIgnoreCheckTimes;
   private int mMaxThreadCount;
   private ThreadPoolExecutor mThreadPool;
   private SparseArray<DownloadLaunchRunnable> runnablePool = new SparseArray();
   private final String threadPrefix = "Network";

   FileDownloadThreadPool(int var1) {
      this.mIgnoreCheckTimes = 0;
      this.mThreadPool = FileDownloadExecutors.newDefaultThreadPool(var1, "Network");
      this.mMaxThreadCount = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void filterOutNoExist() {
      synchronized (this){} // $VF: monitorenter 

      label156: {
         Throwable var10000;
         label160: {
            int var2;
            SparseArray var4;
            try {
               var4 = new SparseArray();
               var2 = this.runnablePool.size();
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var10001 = false;
               break label160;
            }

            for (int var1 = 0; var1 < var2; var1++) {
               int var3;
               DownloadLaunchRunnable var5;
               try {
                  var3 = this.runnablePool.keyAt(var1);
                  var5 = (DownloadLaunchRunnable)this.runnablePool.get(var3);
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var27 = false;
                  break label160;
               }

               if (var5 != null) {
                  try {
                     if (var5.isAlive()) {
                        var4.put(var3, var5);
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var28 = false;
                     break label160;
                  }
               }
            }

            label140:
            try {
               this.runnablePool = var4;
               break label156;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label140;
            }
         }

         Throwable var26 = var10000;
         // $VF: monitorexit
         throw var26;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void cancel(int var1) {
      this.filterOutNoExist();
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label134: {
         DownloadLaunchRunnable var3;
         try {
            var3 = (DownloadLaunchRunnable)this.runnablePool.get(var1);
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label134;
         }

         if (var3 != null) {
            try {
               var3.pause();
               boolean var2 = this.mThreadPool.remove(var3);
               if (FileDownloadLog.NEED_LOG) {
                  FileDownloadLog.d(this, "successful cancel %d %B", var1, var2);
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var25 = false;
               break label134;
            }
         }

         label123:
         try {
            this.runnablePool.remove(var1);
            // $VF: monitorexit
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label123;
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int exactSize() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         this.filterOutNoExist();
         var1 = this.runnablePool.size();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public void execute(DownloadLaunchRunnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual com/liulishuo/filedownloader/download/DownloadLaunchRunnable.pending ()V
      // 04: aload 0
      // 05: monitorenter
      // 06: aload 0
      // 07: getfield com/liulishuo/filedownloader/services/FileDownloadThreadPool.runnablePool Landroid/util/SparseArray;
      // 0a: aload 1
      // 0b: invokevirtual com/liulishuo/filedownloader/download/DownloadLaunchRunnable.getId ()I
      // 0e: aload 1
      // 0f: invokevirtual android/util/SparseArray.put (ILjava/lang/Object;)V
      // 12: aload 0
      // 13: monitorexit
      // 14: aload 0
      // 15: getfield com/liulishuo/filedownloader/services/FileDownloadThreadPool.mThreadPool Ljava/util/concurrent/ThreadPoolExecutor;
      // 18: aload 1
      // 19: invokevirtual java/util/concurrent/ThreadPoolExecutor.execute (Ljava/lang/Runnable;)V
      // 1c: aload 0
      // 1d: getfield com/liulishuo/filedownloader/services/FileDownloadThreadPool.mIgnoreCheckTimes I
      // 20: istore 2
      // 21: iload 2
      // 22: sipush 600
      // 25: if_icmplt 34
      // 28: aload 0
      // 29: invokespecial com/liulishuo/filedownloader/services/FileDownloadThreadPool.filterOutNoExist ()V
      // 2c: aload 0
      // 2d: bipush 0
      // 2e: putfield com/liulishuo/filedownloader/services/FileDownloadThreadPool.mIgnoreCheckTimes I
      // 31: goto 3b
      // 34: aload 0
      // 35: iload 2
      // 36: bipush 1
      // 37: iadd
      // 38: putfield com/liulishuo/filedownloader/services/FileDownloadThreadPool.mIgnoreCheckTimes I
      // 3b: return
      // 3c: astore 1
      // 3d: aload 0
      // 3e: monitorexit
      // 3f: aload 1
      // 40: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int findRunningTaskIdBySameTempPath(String var1, int var2) {
      synchronized (this){} // $VF: monitorenter 
      if (var1 == null) {
         // $VF: monitorexit
         return 0;
      } else {
         Throwable var10000;
         label146: {
            int var4;
            try {
               var4 = this.runnablePool.size();
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label146;
            }

            int var3 = 0;

            while (true) {
               if (var3 >= var4) {
                  // $VF: monitorexit
                  return 0;
               }

               DownloadLaunchRunnable var5;
               try {
                  var5 = (DownloadLaunchRunnable)this.runnablePool.valueAt(var3);
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var20 = false;
                  break;
               }

               label134: {
                  if (var5 != null) {
                     try {
                        if (var5.isAlive() && var5.getId() != var2 && var1.equals(var5.getTempFilePath())) {
                           var2 = var5.getId();
                           break label134;
                        }
                     } catch (Throwable var16) {
                        var10000 = var16;
                        boolean var21 = false;
                        break;
                     }
                  }

                  var3++;
                  continue;
               }

               // $VF: monitorexit
               return var2;
            }
         }

         Throwable var18 = var10000;
         // $VF: monitorexit
         throw var18;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public List<Integer> getAllExactRunningDownloadIds() {
      synchronized (this){} // $VF: monitorenter 

      ArrayList var2;
      label66: {
         Throwable var10000;
         label70: {
            try {
               this.filterOutNoExist();
               var2 = new ArrayList();
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label70;
            }

            int var1 = 0;

            while (true) {
               try {
                  if (var1 >= this.runnablePool.size()) {
                     break label66;
                  }

                  SparseArray var3 = this.runnablePool;
                  var2.add(((DownloadLaunchRunnable)var3.get(var3.keyAt(var1))).getId());
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var11 = false;
                  break;
               }

               var1++;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isInThreadPool(int var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var10;
      label70: {
         label69: {
            Throwable var10000;
            label74: {
               DownloadLaunchRunnable var3;
               try {
                  var3 = (DownloadLaunchRunnable)this.runnablePool.get(var1);
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break label74;
               }

               if (var3 == null) {
                  break label69;
               }

               try {
                  var10 = var3.isAlive();
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var12 = false;
                  break label74;
               }

               if (var10) {
                  var10 = true;
                  break label70;
               }
               break label69;
            }

            Throwable var11 = var10000;
            // $VF: monitorexit
            throw var11;
         }

         var10 = false;
      }

      // $VF: monitorexit
      return var10;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean setMaxNetworkThreadCount(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.exactSize() <= 0) {
            var1 = FileDownloadProperties.getValidNetworkThreadCount(var1);
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "change the max network thread count, from %d to %d", this.mMaxThreadCount, var1);
            }

            List var2 = this.mThreadPool.shutdownNow();
            this.mThreadPool = FileDownloadExecutors.newDefaultThreadPool(var1, "Network");
            if (var2.size() > 0) {
               FileDownloadLog.w(this, "recreate the network thread pool and discard %d tasks", var2.size());
            }

            this.mMaxThreadCount = var1;
            return true;
         }

         FileDownloadLog.w(
            this,
            "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly."
         );
      } finally {
         // $VF: monitorexit
      }

      return false;
   }
}
