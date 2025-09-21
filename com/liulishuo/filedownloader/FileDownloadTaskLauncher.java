package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

class FileDownloadTaskLauncher {
   private final FileDownloadTaskLauncher.LaunchTaskPool mLaunchTaskPool = new FileDownloadTaskLauncher.LaunchTaskPool();

   public static FileDownloadTaskLauncher getImpl() {
      return FileDownloadTaskLauncher.HolderClass.INSTANCE;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void expire(FileDownloadListener var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.mLaunchTaskPool.expire(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void expire(ITaskHunter.IStarter var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.mLaunchTaskPool.expire(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void expireAll() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.mLaunchTaskPool.expireAll();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void launch(ITaskHunter.IStarter var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.mLaunchTaskPool.asyncExecute(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   private static class HolderClass {
      private static final FileDownloadTaskLauncher INSTANCE = new FileDownloadTaskLauncher();

      static {
         MessageSnapshotFlow.getImpl().setReceiver(new MessageSnapshotGate());
      }
   }

   private static class LaunchTaskPool {
      private ThreadPoolExecutor mPool;
      private LinkedBlockingQueue<Runnable> mWorkQueue;

      LaunchTaskPool() {
         this.init();
      }

      private void init() {
         LinkedBlockingQueue var1 = new LinkedBlockingQueue();
         this.mWorkQueue = var1;
         this.mPool = FileDownloadExecutors.newDefaultThreadPool(3, var1, "LauncherTask");
      }

      public void asyncExecute(ITaskHunter.IStarter var1) {
         this.mPool.execute(new FileDownloadTaskLauncher.LaunchTaskRunnable(var1));
      }

      public void expire(FileDownloadListener var1) {
         if (var1 == null) {
            FileDownloadLog.w(this, "want to expire by listener, but the listener provided is null");
         } else {
            ArrayList var2 = new ArrayList();

            for (Runnable var3 : this.mWorkQueue) {
               FileDownloadTaskLauncher.LaunchTaskRunnable var5 = (FileDownloadTaskLauncher.LaunchTaskRunnable)var3;
               if (var5.isSameListener(var1)) {
                  var5.expire();
                  var2.add(var3);
               }
            }

            if (!var2.isEmpty()) {
               if (FileDownloadLog.NEED_LOG) {
                  FileDownloadLog.d(this, "expire %d tasks with listener[%s]", var2.size(), var1);
               }

               for (Runnable var6 : var2) {
                  this.mPool.remove(var6);
               }
            }
         }
      }

      public void expire(ITaskHunter.IStarter var1) {
         this.mWorkQueue.remove(var1);
      }

      public void expireAll() {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "expire %d tasks", this.mWorkQueue.size());
         }

         this.mPool.shutdownNow();
         this.init();
      }
   }

   private static class LaunchTaskRunnable implements Runnable {
      private boolean mExpired;
      private final ITaskHunter.IStarter mTaskStarter;

      LaunchTaskRunnable(ITaskHunter.IStarter var1) {
         this.mTaskStarter = var1;
         this.mExpired = false;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2;
         if (!super.equals(var1) && var1 != this.mTaskStarter) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public void expire() {
         this.mExpired = true;
      }

      public boolean isSameListener(FileDownloadListener var1) {
         ITaskHunter.IStarter var3 = this.mTaskStarter;
         boolean var2;
         if (var3 != null && var3.equalListener(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public void run() {
         if (!this.mExpired) {
            this.mTaskStarter.start();
         }
      }
   }
}
