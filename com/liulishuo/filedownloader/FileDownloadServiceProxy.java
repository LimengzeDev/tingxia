package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.services.FDServiceSharedHandler;
import com.liulishuo.filedownloader.util.FileDownloadProperties;

public class FileDownloadServiceProxy implements IFileDownloadServiceProxy {
   private final IFileDownloadServiceProxy handler;

   private FileDownloadServiceProxy() {
      Object var1;
      if (FileDownloadProperties.getImpl().processNonSeparate) {
         var1 = new FileDownloadServiceSharedTransmit();
      } else {
         var1 = new FileDownloadServiceUIGuard();
      }

      this.handler = (IFileDownloadServiceProxy)var1;
   }

   public static FDServiceSharedHandler.FileDownloadServiceSharedConnection getConnectionListener() {
      return getImpl().handler instanceof FileDownloadServiceSharedTransmit
         ? (FDServiceSharedHandler.FileDownloadServiceSharedConnection)getImpl().handler
         : null;
   }

   public static FileDownloadServiceProxy getImpl() {
      return FileDownloadServiceProxy.HolderClass.INSTANCE;
   }

   @Override
   public void bindStartByContext(Context var1) {
      this.handler.bindStartByContext(var1);
   }

   @Override
   public void bindStartByContext(Context var1, Runnable var2) {
      this.handler.bindStartByContext(var1, var2);
   }

   @Override
   public void clearAllTaskData() {
      this.handler.clearAllTaskData();
   }

   @Override
   public boolean clearTaskData(int var1) {
      return this.handler.clearTaskData(var1);
   }

   @Override
   public long getSofar(int var1) {
      return this.handler.getSofar(var1);
   }

   @Override
   public byte getStatus(int var1) {
      return this.handler.getStatus(var1);
   }

   @Override
   public long getTotal(int var1) {
      return this.handler.getTotal(var1);
   }

   @Override
   public boolean isConnected() {
      return this.handler.isConnected();
   }

   @Override
   public boolean isDownloading(String var1, String var2) {
      return this.handler.isDownloading(var1, var2);
   }

   @Override
   public boolean isIdle() {
      return this.handler.isIdle();
   }

   @Override
   public boolean isRunServiceForeground() {
      return this.handler.isRunServiceForeground();
   }

   @Override
   public boolean pause(int var1) {
      return this.handler.pause(var1);
   }

   @Override
   public void pauseAllTasks() {
      this.handler.pauseAllTasks();
   }

   @Override
   public boolean setMaxNetworkThreadCount(int var1) {
      return this.handler.setMaxNetworkThreadCount(var1);
   }

   @Override
   public boolean start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) {
      return this.handler.start(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @Override
   public void startForeground(int var1, Notification var2) {
      this.handler.startForeground(var1, var2);
   }

   @Override
   public void stopForeground(boolean var1) {
      this.handler.stopForeground(var1);
   }

   @Override
   public void unbindByContext(Context var1) {
      this.handler.unbindByContext(var1);
   }

   private static final class HolderClass {
      private static final FileDownloadServiceProxy INSTANCE = new FileDownloadServiceProxy();
   }
}
