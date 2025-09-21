package com.listendown.music.service.notification;

import android.content.Intent;
import android.support.v4.media.session.MediaSessionCompat.Callback;
import com.nmmedit.protect.NativeUtil;

public class MediaSessionCallback extends Callback {
   private static final String TAG = "MediaSessionCallback";

   static {
      NativeUtil.classes2Init0(997);
   }

   public native boolean onMediaButtonEvent(Intent var1);

   public native void onPause();

   public native void onPlay();

   public native void onSeekTo(long var1);

   public native void onSkipToNext();

   public native void onSkipToPrevious();

   public native void onStop();
}
