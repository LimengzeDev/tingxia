package com.efs.sdk.base.core.a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

public final class a {
   private static volatile long b;
   public boolean a = true;

   private a() {
   }

   public static com.efs.sdk.base.core.a.a a() {
      return com.efs.sdk.base.core.a.a.a.a;
   }

   public static String a(String var0, c var1) {
      byte var2 = var1.g;
      String var4;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               var4 = "/api/v1/raw/upload";
            } else {
               var4 = "/api/v1/mix/upload";
            }
         } else {
            var4 = "/perf_upload";
         }
      } else {
         var4 = "/apm_logs";
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(var0);
      var3.append(var4);
      return var3.toString();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(HttpResponse var0) {
      if (var0 != null) {
         if (var0.succ) {
            if (!TextUtils.isEmpty(var0.data)) {
               try {
                  JSONObject var4 = new JSONObject(var0.data);
                  String var3 = var4.optString("code", "-1");
                  var0.setBizCode(var3);
                  if (!"0".equals(var3)) {
                     var0.succ = false;
                  }

                  if (var4.has("cver")) {
                     var0.extra.put("cver", var4.getString("cver"));
                  }

                  long var1 = var4.getLong("stm") * 1000L;
                  if (Math.abs(var1 - b()) > 1500000L) {
                     b = var1 - SystemClock.elapsedRealtime();
                  }
               } catch (Throwable var6) {
                  Log.e("efs.px.api", "checkPxReturn error", var6);
                  return;
               }
            }
         }
      }
   }

   public static long b() {
      return b == -1L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + b;
   }

   public final HttpResponse a(String var1, c var2, File var3, boolean var4) {
      String var5 = var2.b();
      var1 = a(var1, var2);
      if (this.a) {
         Log.i("efs.px.api", "Upload file, url is ".concat(String.valueOf(var1)));
      }

      HashMap var6 = new HashMap(1);
      var6.put("wpk-header", var5);
      com.efs.sdk.base.core.util.b.d var8 = new com.efs.sdk.base.core.util.b.d(var1).a(var6);
      var8.a.d = var3;
      com.efs.sdk.base.core.util.b.d var10 = var8.a("type", var2.h);
      StringBuilder var9 = new StringBuilder();
      var9.append(var2.m);
      return var10.a("size", var9.toString()).a("flow_limit", Boolean.toString(var4)).a(d.a()).a().b();
   }

   static final class a {
      private static final com.efs.sdk.base.core.a.a a = new com.efs.sdk.base.core.a.a((byte)0);
   }
}
