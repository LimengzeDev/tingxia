package com.listendown.music.service.notification;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.RemoteViews;
import com.nmmedit.protect.NativeUtil;

public class NotificationOld {
   private static final String img = "com.yffoo.listen.util.NotificationOld.ACTION_IMG";
   private static final String like = "com.yffoo.listen.util.NotificationOld.ACTION_LIKE";
   private static final String lyric = "com.yffoo.listen.util.NotificationOld.ACTION_LYRIC";
   private static NotificationOld.EventCallback mEventCallback;
   private static final String next = "com.yffoo.listen.util.NotificationOld.ACTION_NEXT";
   private static NotificationOld.NotificationBroadcastReceiver notificationBroadcastReceiver;
   private static final String playOrPause = "com.yffoo.listen.util.NotificationOld.ACTION_PLAY_OR_PAUSE";
   private static final String prev = "com.yffoo.listen.util.NotificationOld.ACTION_PREV";
   private static final String root = "com.yffoo.listen.util.NotificationOld.ACTION_ROOT";
   private ImageView img_cover;
   private final Context mContext;
   private final RemoteViews remoteViews;

   static {
      NativeUtil.classes2Init0(82);
   }

   public NotificationOld(Context var1) {
      this.mContext = var1;
      this.remoteViews = new RemoteViews(var1.getPackageName(), 2131558623);
      notificationBroadcastReceiver = new NotificationOld.NotificationBroadcastReceiver();
      IntentFilter var2 = new IntentFilter();
      var2.addAction("com.yffoo.listen.util.NotificationOld.ACTION_PREV");
      var2.addAction("com.yffoo.listen.util.NotificationOld.ACTION_PLAY_OR_PAUSE");
      var2.addAction("com.yffoo.listen.util.NotificationOld.ACTION_NEXT");
      var2.addAction("com.yffoo.listen.util.NotificationOld.ACTION_ROOT");
      var2.addAction("com.yffoo.listen.util.NotificationOld.ACTION_LIKE");
      var2.addAction("com.yffoo.listen.util.NotificationOld.ACTION_LYRIC");
      var1.registerReceiver(notificationBroadcastReceiver, var2);
      this.registerOnClick();
   }

   private static native Bitmap bitmapRound(Bitmap var0, float var1);

   private native void registerOnClick();

   public native Notification build(String var1, String var2, String var3, boolean var4, PendingIntent var5);

   public native RemoteViews getImpl();

   public native void setBitmap(Bitmap var1);

   public native void setEventCallback(NotificationOld.EventCallback var1);

   public native void setLike(boolean var1);

   public native void setName(String var1);

   public native void setPlayState(boolean var1);

   public native void setTitle(String var1);

   public native void unregisterReceiver();

   public interface EventCallback {
      void onClick();

      void onLike();

      void onLyric();

      void onNext();

      void onPlayOrPause();

      void onPrev();
   }

   static class NotificationBroadcastReceiver extends BroadcastReceiver {
      static {
         NativeUtil.classes2Init0(689);
      }

      public native void onReceive(Context var1, Intent var2);
   }
}
