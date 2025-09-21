package com.efs.sdk.base.core.a;

import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;

public final class d extends AbsHttpListener {
   private d() {
   }

   public static d a() {
      return d.a.a;
   }

   private static void a(HttpResponse var0) {
      if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
         String var3;
         if (var0 == null) {
            StringBuilder var2 = new StringBuilder();
            var2.append("upload result : ");
            var2.append("false");
            var3 = var2.toString();
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("upload result : ");
            var1.append(var0.succ);
            var1.append(", resp is ");
            var1.append(var0.toString());
            var3 = var1.toString();
         }

         Log.i("efs.px.api", var3);
      }
   }

   private static void b(HttpResponse var0) {
      f.a.a().a(String.valueOf(var0.getHttpCode()), var0.getBizCode(), var0.getReqUrl());
   }

   private static void c(HttpResponse var0) {
      if (var0.extra.containsKey("cver")) {
         String var2 = var0.extra.get("cver");
         if (!TextUtils.isEmpty(var2)) {
            int var1 = Integer.parseInt(var2);
            if (var1 > com.efs.sdk.base.core.config.a.c.a().d.a) {
               com.efs.sdk.base.core.config.a.c.a().a(var1);
            }
         }
      }
   }

   @Override
   public final void onError(HttpResponse var1) {
      a(var1);
      if (var1 != null) {
         b(var1);
         c(var1);
      }
   }

   @Override
   public final void onSuccess(HttpResponse var1) {
      if (!var1.extra.containsKey("flow_limit") || !Boolean.FALSE.toString().equals(var1.extra.get("flow_limit"))) {
         String var3;
         if (var1.extra.containsKey("type")) {
            var3 = var1.extra.get("type");
         } else {
            var3 = "";
         }

         int var2;
         label19: {
            if (var1.extra.containsKey("size")) {
               String var4 = var1.extra.get("size");
               if (!TextUtils.isEmpty(var4)) {
                  var2 = Integer.parseInt(var4);
                  break label19;
               }
            }

            var2 = 0;
         }

         com.efs.sdk.base.core.c.b var6 = com.efs.sdk.base.core.c.b.a();
         Message var5 = Message.obtain();
         var5.what = 0;
         var5.obj = var3;
         var5.arg1 = var2;
         var6.sendMessage(var5);
      }

      b(var1);
      f.a.a().c.b.incrementAndGet();
      c(var1);
      a(var1);
   }

   static final class a {
      private static final d a = new d((byte)0);
   }
}
