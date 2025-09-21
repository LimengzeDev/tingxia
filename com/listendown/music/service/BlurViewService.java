package com.listendown.music.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.nmmedit.protect.NativeUtil;

public class BlurViewService extends Service {
   static {
      NativeUtil.classes2Init0(882);
   }

   public native IBinder onBind(Intent var1);
}
