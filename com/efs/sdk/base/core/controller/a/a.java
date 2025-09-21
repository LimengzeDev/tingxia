package com.efs.sdk.base.core.controller.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.efs.sdk.base.core.config.b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.a.d;

public final class a extends BroadcastReceiver implements Runnable {
   public final void onReceive(Context var1, Intent var2) {
      d.a(this);
   }

   @Override
   public final void run() {
      b var2 = b.a.a();
      String var1 = NetworkUtil.getNetworkType(ControllerCenter.getGlobalEnvStruct().mAppContext);
      Log.w("efs.info.manager", "network change: ".concat(String.valueOf(var1)));
      var2.a.a("net", var1);
   }
}
