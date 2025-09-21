package com.listendown.music.service.notification;

import android.app.NotificationManager;
import com.listendown.music.entity.music.Music;
import com.nmmedit.protect.NativeUtil;

public class NotificationHelper {
   public static final String ACTION_LIKE = "com.yfoo.newmusic.service.MusicNotification.like";
   public static final String ACTION_LYRIC = "com.yfoo.newmusic.service.MusicNotification.lyric";
   public static final String ACTION_NEXT = "com.yfoo.newmusic.service.MusicNotification.next";
   public static final String ACTION_PAUSE_PLAY = "com.yfoo.newmusic.service.MusicNotification.pausePlay";
   public static final String ACTION_PREVIOUS = "com.yfoo.newmusic.service.MusicNotification.previous";
   private static final long MEDIA_SESSION_ACTIONS = 823L;
   private static final String TAG = "NotificationHelper";
   private static final String id = "channel_1";
   private boolean isRunningForeground = false;
   private NotificationManager manager;
   private NotificationOld notificationOld;

   static {
      NativeUtil.classes2Init0(105);
   }

   public native void createNotification(boolean var1, Music var2);

   public native NotificationManager getManager();

   public native boolean isRunningForeground();

   public native void setPlaybackState();
}
