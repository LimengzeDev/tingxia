package com.listendown.music.service.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.listendown.music.service.MusicBinder;
import com.nmmedit.protect.NativeUtil;
import java.lang.ref.WeakReference;

public class NotificationBroadcastReceiver extends BroadcastReceiver {
   private static final String TAG = "PlayerPresenter";
   WeakReference<MusicBinder> mMusicBinderWeakReference;

   static {
      NativeUtil.classes2Init0(253);
   }

   public NotificationBroadcastReceiver(MusicBinder var1) {
      this.mMusicBinderWeakReference = new WeakReference<>(var1);
   }

   public native void onReceive(Context var1, Intent var2);
}
