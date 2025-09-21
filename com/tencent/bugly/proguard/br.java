package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

public final class br extends m {
   static byte[] i;
   static Map<String, String> j;
   public byte a = 0;
   public int b = 0;
   public byte[] c = null;
   public String d = "";
   public long e = 0L;
   public String f = "";
   public String g = "";
   public Map<String, String> h = null;

   static {
      byte[] var0 = new byte[1];
      i = var0;
      var0[0] = 0;
      HashMap var1 = new HashMap();
      j = var1;
      var1.put("", "");
   }

   @Override
   public final void a(k var1) {
      this.a = var1.a(this.a, 0, true);
      this.b = var1.a(this.b, 1, true);
      this.c = var1.c(2, false);
      this.d = var1.b(3, false);
      this.e = var1.a(this.e, 4, false);
      this.f = var1.b(5, false);
      this.g = var1.b(6, false);
      this.h = (Map<String, String>)var1.a(j, 7, false);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 0);
      var1.a(this.b, 1);
      byte[] var2 = this.c;
      if (var2 != null) {
         var1.a(var2, 2);
      }

      String var3 = this.d;
      if (var3 != null) {
         var1.a(var3, 3);
      }

      var1.a(this.e, 4);
      String var4 = this.f;
      if (var4 != null) {
         var1.a(var4, 5);
      }

      String var5 = this.g;
      if (var5 != null) {
         var1.a(var5, 6);
      }

      Map var6 = this.h;
      if (var6 != null) {
         var1.a(var6, 7);
      }
   }
}
