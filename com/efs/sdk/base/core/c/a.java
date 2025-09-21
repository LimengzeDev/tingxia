package com.efs.sdk.base.core.c;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

public final class a implements c {
   @Override
   public final HttpResponse a(com.efs.sdk.base.core.d.b var1, boolean var2) {
      com.efs.sdk.base.core.a.c var4 = com.efs.sdk.base.core.a.c.a();
      var4.d = var1.a.d;
      var4.e = var1.a.e;
      var4.g = var1.a.b;
      var4.h = var1.a.a;
      var4.m = var1.a();
      String var8 = com.efs.sdk.base.core.config.a.c.a().a(false);
      HttpResponse var9;
      if (var1.a.c == 0) {
         com.efs.sdk.base.core.a.a var7 = com.efs.sdk.base.core.a.a.a();
         byte[] var5 = var1.c;
         boolean var3 = var1.b.b;
         String var6 = var4.b();
         var8 = com.efs.sdk.base.core.a.a.a(var8, var4);
         if (var7.a) {
            Log.i("efs.px.api", "upload buffer file, url is ".concat(String.valueOf(var8)));
         }

         HashMap var13 = new HashMap(1);
         var13.put("wpk-header", var6);
         com.efs.sdk.base.core.util.b.d var11 = new com.efs.sdk.base.core.util.b.d(var8).a(var13);
         var11.a.c = var5;
         var11.a.g = true;
         com.efs.sdk.base.core.util.b.d var10 = var11.a("type", var4.h);
         StringBuilder var12 = new StringBuilder();
         var12.append(var4.m);
         var9 = var10.a("size", var12.toString()).a("flow_limit", Boolean.toString(var3)).a(com.efs.sdk.base.core.a.d.a()).a().b();
      } else if (1 == var1.a.c) {
         var9 = com.efs.sdk.base.core.a.a.a().a(var8, var4, var1.d, var1.b.b);
      } else {
         var9 = new HttpResponse();
      }

      if (var9.succ && var2) {
         com.efs.sdk.base.core.util.b.b(var1.d);
      }

      return var9;
   }
}
