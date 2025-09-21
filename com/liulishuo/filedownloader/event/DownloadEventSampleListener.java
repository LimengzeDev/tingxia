package com.liulishuo.filedownloader.event;

public class DownloadEventSampleListener extends IDownloadListener {
   private final DownloadEventSampleListener.IEventListener i;

   public DownloadEventSampleListener(DownloadEventSampleListener.IEventListener var1) {
      this.i = var1;
   }

   @Override
   public boolean callback(IDownloadEvent var1) {
      DownloadEventSampleListener.IEventListener var3 = this.i;
      boolean var2;
      if (var3 != null && var3.callback(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public interface IEventListener {
      boolean callback(IDownloadEvent var1);
   }
}
