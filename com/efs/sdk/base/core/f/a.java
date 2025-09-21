package com.efs.sdk.base.core.f;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.controller.ControllerCenter;

public abstract class a extends Handler {
   public ControllerCenter a;

   a() {
      super(com.efs.sdk.base.core.util.a.a.a.getLooper());
      this.sendEmptyMessageDelayed(0, 60000L);
   }

   abstract void a();

   public void handleMessage(Message var1) {
      super.handleMessage(var1);
      this.a();
      this.sendEmptyMessageDelayed(0, 60000L);
   }
}
