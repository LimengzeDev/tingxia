package com.efs.sdk.base.core.config.a;

import android.text.TextUtils;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

public final class a implements IConfigRefreshAction {
   public static com.efs.sdk.base.core.config.a.a a() {
      return com.efs.sdk.base.core.config.a.a.a.a;
   }

   @Override
   public final String refresh() {
      boolean var2 = NetworkUtil.isConnected(ControllerCenter.getGlobalEnvStruct().mAppContext);
      String var4 = "";
      if (!var2) {
         Log.i("efs.config", "Config refresh fail, network is disconnected.");
         return "";
      } else {
         String var6 = c.a().a(true);
         com.efs.sdk.base.core.a.c var5 = com.efs.sdk.base.core.a.c.a();
         int var1 = 0;

         while (true) {
            String var3 = var4;
            if (var1 < 3) {
               com.efs.sdk.base.core.a.a var8 = com.efs.sdk.base.core.a.a.a();
               var3 = var5.b();
               StringBuilder var7 = new StringBuilder();
               var7.append(var6);
               var7.append("/apm_cc");
               String var12 = var7.toString();
               if (var8.a) {
                  Log.i("efs.px.api", "get config from server, url is ".concat(String.valueOf(var12)));
               }

               HashMap var13 = new HashMap(1);
               var13.put("wpk-header", var3);
               com.efs.sdk.base.core.util.b.c var10 = new com.efs.sdk.base.core.util.b.d(var12).a(var13).a(com.efs.sdk.base.core.a.b.a()).a();
               var10.a.e = "get";
               HttpResponse var11 = var10.a();
               if (!var11.succ) {
                  if (!TextUtils.isEmpty(var11.getBizCode()) && "1000".equals(var11.getBizCode())) {
                     var1++;
                     continue;
                  }

                  return "";
               }

               var3 = var11.data;
            }

            Log.i("efs.config", "config request succ, config is:\n ".concat(String.valueOf(var3)));
            return var3;
         }
      }
   }

   static final class a {
      private static final com.efs.sdk.base.core.config.a.a a = new com.efs.sdk.base.core.config.a.a();
   }
}
