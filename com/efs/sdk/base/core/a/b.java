package com.efs.sdk.base.core.a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;

public final class b extends AbsHttpListener {
   private b() {
   }

   public static b a() {
      return b.a.a;
   }

   private static void a(HttpResponse var0) {
      f.a.a().a(String.valueOf(var0.getHttpCode()), var0.getBizCode(), var0.getReqUrl());
   }

   @Override
   public final void onError(HttpResponse var1) {
      if (var1 != null) {
         a(var1);
      }
   }

   @Override
   public final void onSuccess(HttpResponse var1) {
      a(var1);
      if (var1.extra.containsKey("cver")) {
         String var4 = var1.extra.get("cver");
         if (!TextUtils.isEmpty(var4)) {
            int var2 = Integer.parseInt(var4);
            f var3 = f.a.a();
            if (var3.b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
               com.efs.sdk.base.core.f.b var5 = new com.efs.sdk.base.core.f.b("efs_core", "config_coverage", var3.a.c);
               var5.put("cver", Integer.valueOf(var2));
               var3.b.send(var5);
            }
         }
      }
   }

   static final class a {
      private static final b a = new b((byte)0);
   }
}
