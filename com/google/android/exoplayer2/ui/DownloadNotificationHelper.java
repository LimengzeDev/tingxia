package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat.BigTextStyle;
import androidx.core.app.NotificationCompat.Builder;
import com.google.android.exoplayer2.core.R.string;
import com.google.android.exoplayer2.offline.Download;
import java.util.List;

public final class DownloadNotificationHelper {
   private static final int NULL_STRING_ID = 0;
   private final Builder notificationBuilder;

   public DownloadNotificationHelper(Context var1, String var2) {
      this.notificationBuilder = new Builder(var1.getApplicationContext(), var2);
   }

   private Notification buildEndStateNotification(Context var1, int var2, PendingIntent var3, String var4, int var5) {
      return this.buildNotification(var1, var2, var3, var4, var5, 0, 0, false, false, true);
   }

   private Notification buildNotification(
      Context var1, int var2, PendingIntent var3, String var4, int var5, int var6, int var7, boolean var8, boolean var9, boolean var10
   ) {
      this.notificationBuilder.setSmallIcon(var2);
      Builder var12 = this.notificationBuilder;
      Object var11 = null;
      String var13;
      if (var5 == 0) {
         var13 = null;
      } else {
         var13 = var1.getResources().getString(var5);
      }

      var12.setContentTitle(var13);
      this.notificationBuilder.setContentIntent(var3);
      Builder var15 = this.notificationBuilder;
      BigTextStyle var14;
      if (var4 == null) {
         var14 = (BigTextStyle)var11;
      } else {
         var14 = new BigTextStyle().bigText(var4);
      }

      var15.setStyle(var14);
      this.notificationBuilder.setProgress(var6, var7, var8);
      this.notificationBuilder.setOngoing(var9);
      this.notificationBuilder.setShowWhen(var10);
      return this.notificationBuilder.build();
   }

   public Notification buildDownloadCompletedNotification(Context var1, int var2, PendingIntent var3, String var4) {
      return this.buildEndStateNotification(var1, var2, var3, var4, string.exo_download_completed);
   }

   public Notification buildDownloadFailedNotification(Context var1, int var2, PendingIntent var3, String var4) {
      return this.buildEndStateNotification(var1, var2, var3, var4, string.exo_download_failed);
   }

   @Deprecated
   public Notification buildProgressNotification(Context var1, int var2, PendingIntent var3, String var4, List<Download> var5) {
      return this.buildProgressNotification(var1, var2, var3, var4, var5, 0);
   }

   public Notification buildProgressNotification(Context var1, int var2, PendingIntent var3, String var4, List<Download> var5, int var6) {
      boolean var18 = true;
      float var7 = 0.0F;
      int var16 = 0;
      boolean var14 = false;
      boolean var15 = false;
      boolean var13 = false;
      int var11 = 0;
      int var12 = 0;

      boolean var10;
      for (var10 = 1; var16 < var5.size(); var16++) {
         Download var19 = (Download)var5.get(var16);
         int var17 = var19.state;
         if (var17 != 0) {
            if (var17 != 2) {
               if (var17 == 5) {
                  var11 = 1;
                  continue;
               }

               if (var17 != 7) {
                  continue;
               }
            }

            float var9 = var19.getPercentDownloaded();
            float var8 = var7;
            if (var9 != -1.0F) {
               var8 = var7 + var9;
               var10 = 0;
            }

            if (var19.getBytesDownloaded() > 0L) {
               var14 = true;
            } else {
               var14 = false;
            }

            var13 |= var14;
            var12++;
            var14 = true;
            var7 = var8;
         } else {
            var15 = true;
         }
      }

      label66: {
         if (var14) {
            var6 = string.exo_download_downloading;
         } else {
            if (var15 && var6 != 0) {
               if ((var6 & 2) != 0) {
                  var6 = string.exo_download_paused_for_wifi;
               } else if ((var6 & 1) != 0) {
                  var6 = string.exo_download_paused_for_network;
               } else {
                  var6 = string.exo_download_paused;
               }

               var11 = (boolean)0;
               break label66;
            }

            if (!var11) {
               var11 = (boolean)1;
               var6 = 0;
               break label66;
            }

            var6 = string.exo_download_removing;
         }

         var11 = (boolean)1;
      }

      if (var11) {
         if (var14) {
            var11 = (int)(var7 / (float)var12);
            if (!var10 || !var13) {
               var18 = false;
            }

            var10 = 100;
         } else {
            var10 = 100;
            var11 = 0;
            var18 = true;
         }
      } else {
         var10 = 0;
         var11 = 0;
         var18 = false;
      }

      return this.buildNotification(var1, var2, var3, var4, var6, var10, var11, var18, true, false);
   }
}
