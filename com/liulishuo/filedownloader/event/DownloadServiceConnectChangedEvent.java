package com.liulishuo.filedownloader.event;

public class DownloadServiceConnectChangedEvent extends IDownloadEvent {
   public static final String ID = "event.service.connect.changed";
   private final Class<?> serviceClass;
   private final DownloadServiceConnectChangedEvent.ConnectStatus status;

   public DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus var1, Class<?> var2) {
      super("event.service.connect.changed");
      this.status = var1;
      this.serviceClass = var2;
   }

   public DownloadServiceConnectChangedEvent.ConnectStatus getStatus() {
      return this.status;
   }

   public boolean isSuchService(Class<?> var1) {
      Class var3 = this.serviceClass;
      boolean var2;
      if (var3 != null && var3.getName().equals(var1.getName())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static enum ConnectStatus {
      connected,
      disconnected,
      lost;
      private static final DownloadServiceConnectChangedEvent.ConnectStatus[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         DownloadServiceConnectChangedEvent.ConnectStatus var0 = new DownloadServiceConnectChangedEvent.ConnectStatus();
         connected = var0;
         DownloadServiceConnectChangedEvent.ConnectStatus var2 = new DownloadServiceConnectChangedEvent.ConnectStatus();
         disconnected = var2;
         DownloadServiceConnectChangedEvent.ConnectStatus var1 = new DownloadServiceConnectChangedEvent.ConnectStatus();
         lost = var1;
         $VALUES = new DownloadServiceConnectChangedEvent.ConnectStatus[]{var0, var2, var1};
      }
   }
}
