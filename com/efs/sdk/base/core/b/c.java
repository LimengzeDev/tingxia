package com.efs.sdk.base.core.b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import java.io.File;

public final class c extends Handler implements Runnable {
   public boolean a = true;

   private c() {
      super(com.efs.sdk.base.core.util.a.a.a.getLooper());
      this.sendEmptyMessageDelayed(2, 60000L);
   }

   public static c a() {
      return c.a.a;
   }

   public final void handleMessage(Message var1) {
      if (var1.what != 2) {
         StringBuilder var2 = new StringBuilder("disk listener not support command: ");
         var2.append(var1.what);
         Log.w("efs.cache", var2.toString());
      } else {
         com.efs.sdk.base.core.util.a.d.a(this);
      }
   }

   @Override
   public final void run() {
      com.efs.sdk.base.core.b.a.b.a();
      File var6 = com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
      if (var6.exists()) {
         for (var6 : com.efs.sdk.base.core.util.b.d(var6)) {
            if (com.efs.sdk.base.core.b.a.a(var6.getName())) {
               com.efs.sdk.base.core.b.a.c(var6);
            }
         }
      }

      com.efs.sdk.base.core.config.a.c var9 = com.efs.sdk.base.core.config.a.c.a();
      String var13 = "4194304";
      String var10;
      if (var9.d.f.containsKey("disk_bytes")) {
         var10 = var9.d.f.get("disk_bytes");
      } else {
         var10 = "4194304";
      }

      if (TextUtils.isEmpty(var10)) {
         var10 = var13;
      }

      long var2 = Long.parseLong(var10);
      var6 = com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
      File var14 = com.efs.sdk.base.core.util.a.d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
      long var4 = com.efs.sdk.base.core.util.b.c(var6) + com.efs.sdk.base.core.util.b.c(var14);
      boolean var1;
      if (var4 < var2) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.a = var1;
      if (!var1) {
         StringBuilder var12 = new StringBuilder("Cache Limited! curr ");
         var12.append(var4);
         var12.append("byte, max ");
         var12.append(var2);
         var12.append(" byte.");
         Log.w("efs.cache", var12.toString());
      }

      this.sendEmptyMessageDelayed(2, 600000L);
   }

   static final class a {
      private static final c a = new c((byte)0);
   }
}
