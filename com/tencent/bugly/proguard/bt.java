package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

public final class bt extends m implements Cloneable {
   static bs m = new bs();
   static Map<String, String> n;
   static final boolean o = true;
   public boolean a = true;
   public boolean b = true;
   public boolean c = true;
   public String d = "";
   public String e = "";
   public bs f = null;
   public Map<String, String> g = null;
   public long h = 0L;
   public String i = "";
   public String j = "";
   public int k = 0;
   public int l = 0;

   static {
      HashMap var0 = new HashMap();
      n = var0;
      var0.put("", "");
   }

   @Override
   public final void a(k var1) {
      this.a = var1.a(0, true);
      this.b = var1.a(1, true);
      this.c = var1.a(2, true);
      this.d = var1.b(3, false);
      this.e = var1.b(4, false);
      this.f = (bs)var1.a(m, 5, false);
      this.g = (Map<String, String>)var1.a(n, 6, false);
      this.h = var1.a(this.h, 7, false);
      this.i = var1.b(8, false);
      this.j = var1.b(9, false);
      this.k = var1.a(this.k, 10, false);
      this.l = var1.a(this.l, 11, false);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 0);
      var1.a(this.b, 1);
      var1.a(this.c, 2);
      String var2 = this.d;
      if (var2 != null) {
         var1.a(var2, 3);
      }

      var2 = this.e;
      if (var2 != null) {
         var1.a(var2, 4);
      }

      bs var4 = this.f;
      if (var4 != null) {
         var1.a(var4, 5);
      }

      Map var5 = this.g;
      if (var5 != null) {
         var1.a(var5, 6);
      }

      var1.a(this.h, 7);
      var2 = this.i;
      if (var2 != null) {
         var1.a(var2, 8);
      }

      var2 = this.j;
      if (var2 != null) {
         var1.a(var2, 9);
      }

      var1.a(this.k, 10);
      var1.a(this.l, 11);
   }

   @Override
   public final void a(StringBuilder var1, int var2) {
      i var3 = new i(var1, var2);
      var3.a(this.a, "enable");
      var3.a(this.b, "enableUserInfo");
      var3.a(this.c, "enableQuery");
      var3.a(this.d, "url");
      var3.a(this.e, "expUrl");
      var3.a(this.f, "security");
      var3.a(this.g, "valueMap");
      var3.a(this.h, "strategylastUpdateTime");
      var3.a(this.i, "httpsUrl");
      var3.a(this.j, "httpsExpUrl");
      var3.a(this.k, "eventRecordCount");
      var3.a(this.l, "eventTimeInterval");
   }

   @Override
   public final Object clone() {
      Object var1;
      try {
         var1 = super.clone();
      } catch (CloneNotSupportedException var2) {
         if (!o) {
            throw new AssertionError();
         }

         var1 = null;
      }

      return var1;
   }

   @Override
   public final boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else {
         var1 = var1;
         return com.tencent.bugly.proguard.n.a(this.a, var1.a)
            && com.tencent.bugly.proguard.n.a(this.b, var1.b)
            && com.tencent.bugly.proguard.n.a(this.c, var1.c)
            && com.tencent.bugly.proguard.n.a(this.d, var1.d)
            && com.tencent.bugly.proguard.n.a(this.e, var1.e)
            && com.tencent.bugly.proguard.n.a(this.f, var1.f)
            && com.tencent.bugly.proguard.n.a(this.g, var1.g)
            && com.tencent.bugly.proguard.n.a(this.h, var1.h)
            && com.tencent.bugly.proguard.n.a(this.i, var1.i)
            && com.tencent.bugly.proguard.n.a(this.j, var1.j)
            && com.tencent.bugly.proguard.n.a(this.k, var1.k)
            && com.tencent.bugly.proguard.n.a(this.l, var1.l);
      }
   }

   @Override
   public final int hashCode() {
      try {
         Exception var1 = new Exception("Need define key first!");
         throw var1;
      } catch (Exception var2) {
         var2.printStackTrace();
         return 0;
      }
   }
}
