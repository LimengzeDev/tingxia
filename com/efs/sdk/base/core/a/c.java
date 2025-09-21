package com.efs.sdk.base.core.a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.PackageUtil;
import java.util.Locale;
import java.util.Random;
import java.util.TreeMap;
import java.util.Map.Entry;

public final class c {
   String a;
   String b;
   String c;
   public String d;
   public int e;
   public String f;
   public byte g;
   public String h;
   String i;
   String j;
   String k;
   String l;
   public long m = 0L;

   public static c a() {
      c var0 = new c();
      var0.a = ControllerCenter.getGlobalEnvStruct().getAppid();
      var0.b = ControllerCenter.getGlobalEnvStruct().getSecret();
      var0.l = ControllerCenter.getGlobalEnvStruct().getUid();
      var0.j = "1.3.9.umeng";
      var0.c = PackageUtil.getAppVersionName(ControllerCenter.getGlobalEnvStruct().mAppContext);
      var0.i = String.valueOf(com.efs.sdk.base.core.config.a.c.a().d.a);
      var0.k = "1.5.2";
      return var0;
   }

   public final String b() {
      com.efs.sdk.base.core.a.a.a();
      String var6 = String.valueOf(com.efs.sdk.base.core.a.a.b() / 1000L);
      StringBuilder var3 = new StringBuilder();
      var3.append(this.l);
      var3.append(var6);
      String var8 = com.efs.sdk.base.core.util.c.b.a(com.efs.sdk.base.core.util.c.a.a(var3.toString(), this.b));
      TreeMap var5 = new TreeMap();
      var5.put("app", this.a);
      var5.put("sd", var8);
      if (!TextUtils.isEmpty(this.d)) {
         var5.put("cp", this.d);
      }

      if (this.g != 0) {
         var5.put("de", String.valueOf(this.e));
         var5.put("type", this.h);
         String var4 = this.f;
         String var9 = var4;
         if (TextUtils.isEmpty(var4)) {
            com.efs.sdk.base.core.a.a.a();
            long var1 = com.efs.sdk.base.core.a.a.b();
            var9 = String.format(Locale.SIMPLIFIED_CHINESE, "%d%04d", var1, new Random(var1).nextInt(10000));
         }

         var5.put("seq", var9);
      }

      var5.put("cver", this.i);
      var5.put("os", "android");
      var5.put("sver", this.i);
      var5.put("tm", var6);
      var5.put("ver", this.c);
      var5.put("um_sdk_ver", this.k);
      var3 = new StringBuilder();
      StringBuilder var11 = new StringBuilder();

      for (Entry var7 : var5.entrySet()) {
         StringBuilder var15 = new StringBuilder();
         var15.append((String)var7.getKey());
         var15.append("=");
         var15.append((String)var7.getValue());
         var6 = var15.toString();
         var11.append(var6);
         var3.append(var6);
         var3.append("&");
      }

      StringBuilder var14 = new StringBuilder();
      var14.append(var11.toString());
      var14.append(this.b);
      String var12 = com.efs.sdk.base.core.util.c.b.a(var14.toString());
      var3.append("sign=");
      var3.append(var12);
      Log.d("efs.config", var3.toString());
      return com.efs.sdk.base.core.util.c.b.b(var3.toString());
   }
}
