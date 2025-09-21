package com.efs.sdk.net.a.a;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;

public final class g implements f {
   private static AtomicInteger a = new AtomicInteger(0);
   private static g c;
   private com.efs.sdk.net.a.a.b b = new com.efs.sdk.net.a.a.b();

   private g() {
   }

   public static g c() {
      if (c == null) {
         c = new g();
      }

      return c;
   }

   @Override
   public final InputStream a(String var1, String var2, String var3, InputStream var4) {
      Log.d("NetTrace-Interceptor", "interpret response stream");
      return com.efs.sdk.net.a.a.b.a(var1, var2, var3, var4);
   }

   @Override
   public final void a() {
      Log.d("NetTrace-Interceptor", "data sent");
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void a(f.a var1) {
      Log.d("NetTrace-Interceptor", "request will be sent");
      com.efs.sdk.net.a.a.b var2 = this.b;

      try {
         String var3 = var1.a();
         var2.a.put(var1.a(), System.currentTimeMillis());
         Log.i("NetTrace-Interceptor", "save request");
         com.efs.sdk.net.a.b var6 = com.efs.sdk.net.a.a.a().a(var3);
         var3 = var1.b();
         if (!TextUtils.isEmpty(var3)) {
            var6.d = var3;
         }

         var6.e = var1.c();
         var6.f = com.efs.sdk.net.a.a.b.a(var1);
      } catch (Throwable var5) {
         var5.printStackTrace();
         return;
      }
   }

   @Override
   public final void a(f.c var1) {
      Log.d("NetTrace-Interceptor", "response headers received");
      com.efs.sdk.net.a.a.b var2 = this.b;
      Log.i("NetTrace-Interceptor", "save response");
      String var3 = var1.a();
      if (var2.a != null) {
         com.efs.sdk.net.a.a.a().a(var3).g = var1.b();
      }
   }

   @Override
   public final String b() {
      Log.d("NetTrace-Interceptor", "next request id");
      return String.valueOf(a.getAndIncrement());
   }
}
