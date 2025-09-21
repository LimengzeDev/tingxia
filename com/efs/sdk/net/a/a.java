package com.efs.sdk.net.a;

import java.util.HashMap;

public final class a {
   private static a c;
   private HashMap<String, b> a;
   private HashMap<String, c> b;

   private a() {
      this.b();
   }

   public static a a() {
      if (c == null) {
         c = new a();
      }

      return c;
   }

   private void b() {
      if (this.a == null) {
         this.a = new HashMap<>();
      }

      this.a.clear();
   }

   public final b a(String var1) {
      if (this.a == null) {
         this.b();
      }

      b var3 = this.a.get(var1);
      b var2 = var3;
      if (var3 == null) {
         var2 = new b();
         var2.a = var1;
         var2.b = System.currentTimeMillis();
         this.a.put(var1, var2);
      }

      return var2;
   }

   public final void b(String var1) {
      HashMap var2 = this.a;
      if (var2 != null && var2.containsKey(var1)) {
         this.a.remove(var1);
      }
   }

   public final c c(String var1) {
      if (this.b == null) {
         this.b = new HashMap<>();
      }

      if (this.b.containsKey(var1)) {
         return this.b.get(var1);
      } else {
         c var2 = new c();
         var2.A = var1;
         var2.C = System.currentTimeMillis();
         this.b.put(var1, var2);
         return var2;
      }
   }

   public final void d(String var1) {
      HashMap var2 = this.b;
      if (var2 != null && var2.containsKey(var1)) {
         this.b.remove(var1);
      }
   }
}
