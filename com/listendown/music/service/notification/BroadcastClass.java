package com.listendown.music.service.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.nmmedit.protect.NativeUtil;

public class BroadcastClass extends BroadcastReceiver {
   static {
      NativeUtil.classes2Init0(901);
   }

   public native void onReceive(Context var1, Intent var2);
}
