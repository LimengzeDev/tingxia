package com.luck.picture.lib.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat.Builder;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.utils.SdkVersionUtils;

public class ForegroundService extends Service {
   private static final String CHANNEL_ID;
   private static final String CHANNEL_NAME = "com.luck.picture.lib";
   private static final int NOTIFICATION_ID = 1;
   private static boolean isForegroundServiceIng = false;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append("com.luck.picture.lib.");
      var0.append(ForegroundService.class.getName());
      CHANNEL_ID = var0.toString();
   }

   private Notification createForegroundNotification() {
      byte var1;
      if (SdkVersionUtils.isMaxN()) {
         var1 = 4;
      } else {
         var1 = 0;
      }

      if (SdkVersionUtils.isO()) {
         NotificationChannel var2 = new NotificationChannel(CHANNEL_ID, "com.luck.picture.lib", var1);
         var2.setLightColor(-16776961);
         var2.canBypassDnd();
         var2.setBypassDnd(true);
         var2.setLockscreenVisibility(0);
         ((NotificationManager)this.getSystemService("notification")).createNotificationChannel(var2);
      }

      if (PictureSelectionConfig.getInstance().chooseMode == SelectMimeType.ofAudio()) {
         var1 = R.string.ps_use_sound;
      } else {
         var1 = R.string.ps_use_camera;
      }

      String var4 = this.getString(var1);
      return new Builder(this, CHANNEL_ID)
         .setSmallIcon(R.drawable.ps_ic_trans_1px)
         .setContentTitle(this.getAppName())
         .setContentText(var4)
         .setOngoing(true)
         .build();
   }

   private String getAppName() {
      try {
         return this.getPackageManager().getPackageInfo(this.getPackageName(), 0).applicationInfo.loadLabel(this.getPackageManager()).toString();
      } catch (Exception var2) {
         var2.printStackTrace();
         return "";
      }
   }

   public static void startForegroundService(Context var0) {
      try {
         if (!isForegroundServiceIng && PictureSelectionConfig.getInstance().isCameraForegroundService) {
            Intent var1 = new Intent(var0, ForegroundService.class);
            if (SdkVersionUtils.isO()) {
               var0.startForegroundService(var1);
            } else {
               var0.startService(var1);
            }
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public static void stopService(Context var0) {
      try {
         if (isForegroundServiceIng) {
            Intent var1 = new Intent(var0, ForegroundService.class);
            var0.stopService(var1);
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public IBinder onBind(Intent var1) {
      return null;
   }

   public void onCreate() {
      super.onCreate();
      this.startForeground(1, this.createForegroundNotification());
   }

   public void onDestroy() {
      isForegroundServiceIng = false;
      this.stopForeground(true);
      super.onDestroy();
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      isForegroundServiceIng = true;
      return super.onStartCommand(var1, var2, var3);
   }
}
