package com.umeng.analytics.pro;

public class as extends az {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 5;
   public static final int g = 6;
   public static final int h = 7;
   private static final bx j = new bx("TApplicationException");
   private static final bn k = new bn("message", (byte)11, (short)1);
   private static final bn l = new bn("type", (byte)8, (short)2);
   private static final long m = 1L;
   protected int i = 0;

   public as() {
   }

   public as(int var1) {
      this.i = var1;
   }

   public as(int var1, String var2) {
      super(var2);
      this.i = var1;
   }

   public as(String var1) {
      super(var1);
   }

   public static as a(bs var0) throws az {
      var0.j();
      String var3 = null;
      int var1 = 0;

      while (true) {
         bn var4 = var0.l();
         if (var4.b == 0) {
            var0.k();
            return new as(var1, var3);
         }

         short var2 = var4.c;
         if (var2 != 1) {
            if (var2 != 2) {
               bv.a(var0, var4.b);
            } else if (var4.b == 8) {
               var1 = var0.w();
            } else {
               bv.a(var0, var4.b);
            }
         } else if (var4.b == 11) {
            var3 = var0.z();
         } else {
            bv.a(var0, var4.b);
         }

         var0.m();
      }
   }

   public int a() {
      return this.i;
   }

   public void b(bs var1) throws az {
      var1.a(j);
      if (this.getMessage() != null) {
         var1.a(k);
         var1.a(this.getMessage());
         var1.c();
      }

      var1.a(l);
      var1.a(this.i);
      var1.c();
      var1.d();
      var1.b();
   }
}
