package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.liulishuo.filedownloader.i.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.i.IFileDownloadIPCService;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.lang.ref.WeakReference;

public class FDServiceSeparateHandler extends IFileDownloadIPCService.Stub implements MessageSnapshotFlow.MessageReceiver, IFileDownloadServiceHandler {
   private final RemoteCallbackList<IFileDownloadIPCCallback> callbackList = new RemoteCallbackList();
   private final FileDownloadManager downloadManager;
   private final WeakReference<FileDownloadService> wService;

   FDServiceSeparateHandler(WeakReference<FileDownloadService> var1, FileDownloadManager var2) {
      this.wService = var1;
      this.downloadManager = var2;
      MessageSnapshotFlow.getImpl().setReceiver(this);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private int callback(MessageSnapshot var1) {
      synchronized (this){} // $VF: monitorenter 

      int var3;
      label362: {
         Throwable var10000;
         label366: {
            try {
               var3 = this.callbackList.beginBroadcast();
            } catch (Throwable var67) {
               var10000 = var67;
               boolean var10001 = false;
               break label366;
            }

            int var2 = 0;

            while (true) {
               if (var2 >= var3) {
                  try {
                     var70 = this.callbackList;
                     break;
                  } catch (Throwable var62) {
                     var10000 = var62;
                     boolean var77 = false;
                     break label366;
                  }
               }

               label368: {
                  label369: {
                     try {
                        try {
                           ((IFileDownloadIPCCallback)this.callbackList.getBroadcastItem(var2)).callback(var1);
                           break label368;
                        } catch (RemoteException var65) {
                           var68 = var65;
                        }
                     } catch (Throwable var66) {
                        var10000 = var66;
                        boolean var73 = false;
                        break label369;
                     }

                     try {
                        FileDownloadLog.e(this, var68, "callback error");
                     } catch (Throwable var64) {
                        var10000 = var64;
                        boolean var74 = false;
                        break label369;
                     }

                     try {
                        var70 = this.callbackList;
                        break;
                     } catch (Throwable var63) {
                        var10000 = var63;
                        boolean var76 = false;
                        break label366;
                     }
                  }

                  Throwable var69 = var10000;

                  try {
                     this.callbackList.finishBroadcast();
                     throw var69;
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var75 = false;
                     break label366;
                  }
               }

               var2++;
            }

            label336:
            try {
               var70.finishBroadcast();
               break label362;
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var78 = false;
               break label336;
            }
         }

         Throwable var71 = var10000;
         // $VF: monitorexit
         throw var71;
      }

      // $VF: monitorexit
      return var3;
   }

   @Override
   public boolean checkDownloading(String var1, String var2) throws RemoteException {
      return this.downloadManager.isDownloading(var1, var2);
   }

   @Override
   public void clearAllTaskData() throws RemoteException {
      this.downloadManager.clearAllTaskData();
   }

   @Override
   public boolean clearTaskData(int var1) throws RemoteException {
      return this.downloadManager.clearTaskData(var1);
   }

   @Override
   public long getSofar(int var1) throws RemoteException {
      return this.downloadManager.getSoFar(var1);
   }

   @Override
   public byte getStatus(int var1) throws RemoteException {
      return this.downloadManager.getStatus(var1);
   }

   @Override
   public long getTotal(int var1) throws RemoteException {
      return this.downloadManager.getTotal(var1);
   }

   @Override
   public boolean isIdle() throws RemoteException {
      return this.downloadManager.isIdle();
   }

   @Override
   public IBinder onBind(Intent var1) {
      return this;
   }

   @Override
   public void onDestroy() {
      MessageSnapshotFlow.getImpl().setReceiver(null);
   }

   @Override
   public void onStartCommand(Intent var1, int var2, int var3) {
   }

   @Override
   public boolean pause(int var1) throws RemoteException {
      return this.downloadManager.pause(var1);
   }

   @Override
   public void pauseAllTasks() throws RemoteException {
      this.downloadManager.pauseAll();
   }

   @Override
   public void receive(MessageSnapshot var1) {
      this.callback(var1);
   }

   @Override
   public void registerCallback(IFileDownloadIPCCallback var1) throws RemoteException {
      this.callbackList.register(var1);
   }

   @Override
   public boolean setMaxNetworkThreadCount(int var1) throws RemoteException {
      return this.downloadManager.setMaxNetworkThreadCount(var1);
   }

   @Override
   public void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) throws RemoteException {
      this.downloadManager.start(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @Override
   public void startForeground(int var1, Notification var2) throws RemoteException {
      WeakReference var3 = this.wService;
      if (var3 != null && var3.get() != null) {
         this.wService.get().startForeground(var1, var2);
      }
   }

   @Override
   public void stopForeground(boolean var1) throws RemoteException {
      WeakReference var2 = this.wService;
      if (var2 != null && var2.get() != null) {
         this.wService.get().stopForeground(var1);
      }
   }

   @Override
   public void unregisterCallback(IFileDownloadIPCCallback var1) throws RemoteException {
      this.callbackList.unregister(var1);
   }
}
