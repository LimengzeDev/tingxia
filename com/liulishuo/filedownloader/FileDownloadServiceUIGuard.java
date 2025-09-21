package com.liulishuo.filedownloader;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;
import com.liulishuo.filedownloader.i.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.i.IFileDownloadIPCService;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.BaseFileServiceUIGuard;
import com.liulishuo.filedownloader.services.FileDownloadService;
import com.liulishuo.filedownloader.util.DownloadServiceNotConnectedHelper;

class FileDownloadServiceUIGuard extends BaseFileServiceUIGuard<FileDownloadServiceUIGuard.FileDownloadServiceCallback, IFileDownloadIPCService> {
   FileDownloadServiceUIGuard() {
      super(FileDownloadService.SeparateProcessService.class);
   }

   protected IFileDownloadIPCService asInterface(IBinder var1) {
      return IFileDownloadIPCService.Stub.asInterface(var1);
   }

   @Override
   public void clearAllTaskData() {
      if (!this.isConnected()) {
         DownloadServiceNotConnectedHelper.clearAllTaskData();
      } else {
         try {
            this.getService().clearAllTaskData();
         } catch (RemoteException var2) {
            var2.printStackTrace();
         }
      }
   }

   @Override
   public boolean clearTaskData(int var1) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.clearTaskData(var1);
      } else {
         try {
            return this.getService().clearTaskData(var1);
         } catch (RemoteException var4) {
            var4.printStackTrace();
            return false;
         }
      }
   }

   protected FileDownloadServiceUIGuard.FileDownloadServiceCallback createCallback() {
      return new FileDownloadServiceUIGuard.FileDownloadServiceCallback();
   }

   @Override
   public long getSofar(int var1) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.getSofar(var1);
      } else {
         long var4 = 0L;

         long var2;
         try {
            var2 = this.getService().getSofar(var1);
         } catch (RemoteException var7) {
            var7.printStackTrace();
            var2 = var4;
         }

         return var2;
      }
   }

   @Override
   public byte getStatus(int var1) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.getStatus(var1);
      } else {
         byte var2 = 0;

         byte var3;
         try {
            var3 = this.getService().getStatus(var1);
         } catch (RemoteException var5) {
            var5.printStackTrace();
            return var2;
         }

         return var3;
      }
   }

   @Override
   public long getTotal(int var1) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.getTotal(var1);
      } else {
         long var2 = 0L;

         long var4;
         try {
            var4 = this.getService().getTotal(var1);
         } catch (RemoteException var7) {
            var7.printStackTrace();
            return var2;
         }

         return var4;
      }
   }

   @Override
   public boolean isDownloading(String var1, String var2) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.isDownloading(var1, var2);
      } else {
         try {
            return this.getService().checkDownloading(var1, var2);
         } catch (RemoteException var4) {
            var4.printStackTrace();
            return false;
         }
      }
   }

   @Override
   public boolean isIdle() {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.isIdle();
      } else {
         try {
            this.getService().isIdle();
         } catch (RemoteException var2) {
            var2.printStackTrace();
         }

         return true;
      }
   }

   @Override
   public boolean pause(int var1) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.pause(var1);
      } else {
         try {
            return this.getService().pause(var1);
         } catch (RemoteException var4) {
            var4.printStackTrace();
            return false;
         }
      }
   }

   @Override
   public void pauseAllTasks() {
      if (!this.isConnected()) {
         DownloadServiceNotConnectedHelper.pauseAllTasks();
      } else {
         try {
            this.getService().pauseAllTasks();
         } catch (RemoteException var2) {
            var2.printStackTrace();
         }
      }
   }

   protected void registerCallback(IFileDownloadIPCService var1, FileDownloadServiceUIGuard.FileDownloadServiceCallback var2) throws RemoteException {
      var1.registerCallback(var2);
   }

   @Override
   public boolean setMaxNetworkThreadCount(int var1) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.setMaxNetworkThreadCount(var1);
      } else {
         try {
            return this.getService().setMaxNetworkThreadCount(var1);
         } catch (RemoteException var4) {
            var4.printStackTrace();
            return false;
         }
      }
   }

   @Override
   public boolean start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) {
      if (!this.isConnected()) {
         return DownloadServiceNotConnectedHelper.start(var1, var2, var3);
      } else {
         try {
            this.getService().start(var1, var2, var3, var4, var5, var6, var7, var8, var9);
            return true;
         } catch (RemoteException var10) {
            var10.printStackTrace();
            return false;
         }
      }
   }

   @Override
   public void startForeground(int var1, Notification var2) {
      if (!this.isConnected()) {
         DownloadServiceNotConnectedHelper.startForeground(var1, var2);
      } else {
         try {
            this.getService().startForeground(var1, var2);
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }
   }

   @Override
   public void stopForeground(boolean var1) {
      if (!this.isConnected()) {
         DownloadServiceNotConnectedHelper.stopForeground(var1);
      } else {
         try {
            this.getService().stopForeground(var1);
         } catch (RemoteException var5) {
            var5.printStackTrace();
         } finally {
            this.runServiceForeground = false;
         }
      }
   }

   protected void unregisterCallback(IFileDownloadIPCService var1, FileDownloadServiceUIGuard.FileDownloadServiceCallback var2) throws RemoteException {
      var1.unregisterCallback(var2);
   }

   protected static class FileDownloadServiceCallback extends IFileDownloadIPCCallback.Stub {
      @Override
      public void callback(MessageSnapshot var1) throws RemoteException {
         MessageSnapshotFlow.getImpl().inflow(var1);
      }
   }
}
