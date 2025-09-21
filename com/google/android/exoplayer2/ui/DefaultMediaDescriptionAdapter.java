package com.google.android.exoplayer2.ui;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.google.android.exoplayer2.Player;

public final class DefaultMediaDescriptionAdapter implements PlayerNotificationManager.MediaDescriptionAdapter {
   private final PendingIntent pendingIntent;

   public DefaultMediaDescriptionAdapter(PendingIntent var1) {
      this.pendingIntent = var1;
   }

   @Override
   public PendingIntent createCurrentContentIntent(Player var1) {
      return this.pendingIntent;
   }

   @Override
   public CharSequence getCurrentContentText(Player var1) {
      CharSequence var2 = var1.getMediaMetadata().artist;
      return !TextUtils.isEmpty(var2) ? var2 : var1.getMediaMetadata().albumArtist;
   }

   @Override
   public CharSequence getCurrentContentTitle(Player var1) {
      CharSequence var2 = var1.getMediaMetadata().displayTitle;
      if (!TextUtils.isEmpty(var2)) {
         return var2;
      } else {
         Object var3 = var1.getMediaMetadata().title;
         if (var3 == null) {
            var3 = "";
         }

         return (CharSequence)var3;
      }
   }

   @Override
   public Bitmap getCurrentLargeIcon(Player var1, PlayerNotificationManager.BitmapCallback var2) {
      byte[] var3 = var1.getMediaMetadata().artworkData;
      return var3 == null ? null : BitmapFactory.decodeByteArray(var3, 0, var3.length);
   }
}
