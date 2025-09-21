package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

public class d {
   public static final long a = 1000L;
   public static final String b = "_LAST_FIELD";
   public static final String c = "3758096383";
   public static final String d = "2147483647";
   public static final String e = "262143";
   public static final String f = "2047";
   public static final int g = 64;
   public static String[] h = new String[com.umeng.commonsdk.config.d.a.values().length];
   public static String[] i = new String[com.umeng.commonsdk.config.d.b.values().length];
   public static String[] j = new String[com.umeng.commonsdk.config.d.c.values().length];
   public static String[] k = new String[com.umeng.commonsdk.config.d.d.values().length];
   private static Map<String, String[]> l = new HashMap<>();

   static {
      String[] var2 = h;
      byte var1 = 0;
      if (var2 != null && var2.length > 0) {
         for (int var0 = 0; var0 < com.umeng.commonsdk.config.d.a.values().length; var0++) {
            h[var0] = com.umeng.commonsdk.config.d.a.values()[var0].toString();
         }

         Map var6 = l;
         if (var6 != null) {
            var6.put(com.umeng.commonsdk.config.d.a.class.getName(), h);
         }
      }

      var2 = i;
      if (var2 != null && var2.length > 0) {
         for (int var3 = 0; var3 < com.umeng.commonsdk.config.d.b.values().length; var3++) {
            i[var3] = com.umeng.commonsdk.config.d.b.values()[var3].toString();
         }

         Map var8 = l;
         if (var8 != null) {
            var8.put(com.umeng.commonsdk.config.d.b.class.getName(), i);
         }
      }

      var2 = j;
      if (var2 != null && var2.length > 0) {
         for (int var4 = 0; var4 < com.umeng.commonsdk.config.d.c.values().length; var4++) {
            j[var4] = com.umeng.commonsdk.config.d.c.values()[var4].toString();
         }

         Map var10 = l;
         if (var10 != null) {
            var10.put(com.umeng.commonsdk.config.d.c.class.getName(), j);
         }
      }

      var2 = k;
      if (var2 != null && var2.length > 0) {
         for (int var5 = var1; var5 < com.umeng.commonsdk.config.d.d.values().length; var5++) {
            k[var5] = com.umeng.commonsdk.config.d.d.values()[var5].toString();
         }

         Map var12 = l;
         if (var12 != null) {
            var12.put(com.umeng.commonsdk.config.d.d.class.getName(), k);
         }
      }
   }

   public static boolean a(String var0) {
      return var0 != null && var0.length() > 0 && !"_LAST_FIELD".equalsIgnoreCase(var0);
   }

   public static String[] b(String var0) {
      return var0 != null && var0.length() > 0 && l.containsKey(var0) ? l.get(var0) : null;
   }

   public static enum a {
      A,
      B,
      C,
      D,
      E,
      F,
      G,
      H,
      I,
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k,
      l,
      m,
      n,
      o,
      p,
      q,
      r,
      s,
      t,
      u,
      v,
      w,
      x,
      y,
      z;
      private static final com.umeng.commonsdk.config.d.a[] J;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         com.umeng.commonsdk.config.d.a var22 = new com.umeng.commonsdk.config.d.a();
         a = var22;
         com.umeng.commonsdk.config.d.a var2 = new com.umeng.commonsdk.config.d.a();
         b = var2;
         com.umeng.commonsdk.config.d.a var26 = new com.umeng.commonsdk.config.d.a();
         c = var26;
         com.umeng.commonsdk.config.d.a var6 = new com.umeng.commonsdk.config.d.a();
         d = var6;
         com.umeng.commonsdk.config.d.a var23 = new com.umeng.commonsdk.config.d.a();
         e = var23;
         com.umeng.commonsdk.config.d.a var16 = new com.umeng.commonsdk.config.d.a();
         f = var16;
         com.umeng.commonsdk.config.d.a var17 = new com.umeng.commonsdk.config.d.a();
         g = var17;
         com.umeng.commonsdk.config.d.a var12 = new com.umeng.commonsdk.config.d.a();
         h = var12;
         com.umeng.commonsdk.config.d.a var9 = new com.umeng.commonsdk.config.d.a();
         i = var9;
         com.umeng.commonsdk.config.d.a var32 = new com.umeng.commonsdk.config.d.a();
         j = var32;
         com.umeng.commonsdk.config.d.a var8 = new com.umeng.commonsdk.config.d.a();
         k = var8;
         com.umeng.commonsdk.config.d.a var19 = new com.umeng.commonsdk.config.d.a();
         l = var19;
         com.umeng.commonsdk.config.d.a var3 = new com.umeng.commonsdk.config.d.a();
         m = var3;
         com.umeng.commonsdk.config.d.a var25 = new com.umeng.commonsdk.config.d.a();
         n = var25;
         com.umeng.commonsdk.config.d.a var21 = new com.umeng.commonsdk.config.d.a();
         o = var21;
         com.umeng.commonsdk.config.d.a var13 = new com.umeng.commonsdk.config.d.a();
         p = var13;
         com.umeng.commonsdk.config.d.a var20 = new com.umeng.commonsdk.config.d.a();
         q = var20;
         com.umeng.commonsdk.config.d.a var10 = new com.umeng.commonsdk.config.d.a();
         r = var10;
         com.umeng.commonsdk.config.d.a var33 = new com.umeng.commonsdk.config.d.a();
         s = var33;
         com.umeng.commonsdk.config.d.a var0 = new com.umeng.commonsdk.config.d.a();
         t = var0;
         com.umeng.commonsdk.config.d.a var11 = new com.umeng.commonsdk.config.d.a();
         u = var11;
         com.umeng.commonsdk.config.d.a var34 = new com.umeng.commonsdk.config.d.a();
         v = var34;
         com.umeng.commonsdk.config.d.a var24 = new com.umeng.commonsdk.config.d.a();
         w = var24;
         com.umeng.commonsdk.config.d.a var4 = new com.umeng.commonsdk.config.d.a();
         x = var4;
         com.umeng.commonsdk.config.d.a var28 = new com.umeng.commonsdk.config.d.a();
         y = var28;
         com.umeng.commonsdk.config.d.a var1 = new com.umeng.commonsdk.config.d.a();
         z = var1;
         com.umeng.commonsdk.config.d.a var30 = new com.umeng.commonsdk.config.d.a();
         A = var30;
         com.umeng.commonsdk.config.d.a var29 = new com.umeng.commonsdk.config.d.a();
         B = var29;
         com.umeng.commonsdk.config.d.a var27 = new com.umeng.commonsdk.config.d.a();
         C = var27;
         com.umeng.commonsdk.config.d.a var5 = new com.umeng.commonsdk.config.d.a();
         D = var5;
         com.umeng.commonsdk.config.d.a var7 = new com.umeng.commonsdk.config.d.a();
         E = var7;
         com.umeng.commonsdk.config.d.a var14 = new com.umeng.commonsdk.config.d.a();
         F = var14;
         com.umeng.commonsdk.config.d.a var15 = new com.umeng.commonsdk.config.d.a();
         G = var15;
         com.umeng.commonsdk.config.d.a var31 = new com.umeng.commonsdk.config.d.a();
         H = var31;
         com.umeng.commonsdk.config.d.a var18 = new com.umeng.commonsdk.config.d.a();
         I = var18;
         J = new com.umeng.commonsdk.config.d.a[]{
            var22,
            var2,
            var26,
            var6,
            var23,
            var16,
            var17,
            var12,
            var9,
            var32,
            var8,
            var19,
            var3,
            var25,
            var21,
            var13,
            var20,
            var10,
            var33,
            var0,
            var11,
            var34,
            var24,
            var4,
            var28,
            var1,
            var30,
            var29,
            var27,
            var5,
            var7,
            var14,
            var15,
            var31,
            var18
         };
      }
   }

   public static enum b {
      A,
      B,
      C,
      D,
      E,
      F,
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k,
      l,
      m,
      n,
      o,
      p,
      q,
      r,
      s,
      t,
      u,
      v,
      w,
      x,
      y,
      z;
      private static final com.umeng.commonsdk.config.d.b[] G;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         com.umeng.commonsdk.config.d.b var1 = new com.umeng.commonsdk.config.d.b();
         a = var1;
         com.umeng.commonsdk.config.d.b var21 = new com.umeng.commonsdk.config.d.b();
         b = var21;
         com.umeng.commonsdk.config.d.b var31 = new com.umeng.commonsdk.config.d.b();
         c = var31;
         com.umeng.commonsdk.config.d.b var22 = new com.umeng.commonsdk.config.d.b();
         d = var22;
         com.umeng.commonsdk.config.d.b var13 = new com.umeng.commonsdk.config.d.b();
         e = var13;
         com.umeng.commonsdk.config.d.b var26 = new com.umeng.commonsdk.config.d.b();
         f = var26;
         com.umeng.commonsdk.config.d.b var16 = new com.umeng.commonsdk.config.d.b();
         g = var16;
         com.umeng.commonsdk.config.d.b var18 = new com.umeng.commonsdk.config.d.b();
         h = var18;
         com.umeng.commonsdk.config.d.b var9 = new com.umeng.commonsdk.config.d.b();
         i = var9;
         com.umeng.commonsdk.config.d.b var5 = new com.umeng.commonsdk.config.d.b();
         j = var5;
         com.umeng.commonsdk.config.d.b var8 = new com.umeng.commonsdk.config.d.b();
         k = var8;
         com.umeng.commonsdk.config.d.b var17 = new com.umeng.commonsdk.config.d.b();
         l = var17;
         com.umeng.commonsdk.config.d.b var3 = new com.umeng.commonsdk.config.d.b();
         m = var3;
         com.umeng.commonsdk.config.d.b var29 = new com.umeng.commonsdk.config.d.b();
         n = var29;
         com.umeng.commonsdk.config.d.b var4 = new com.umeng.commonsdk.config.d.b();
         o = var4;
         com.umeng.commonsdk.config.d.b var10 = new com.umeng.commonsdk.config.d.b();
         p = var10;
         com.umeng.commonsdk.config.d.b var28 = new com.umeng.commonsdk.config.d.b();
         q = var28;
         com.umeng.commonsdk.config.d.b var23 = new com.umeng.commonsdk.config.d.b();
         r = var23;
         com.umeng.commonsdk.config.d.b var25 = new com.umeng.commonsdk.config.d.b();
         s = var25;
         com.umeng.commonsdk.config.d.b var20 = new com.umeng.commonsdk.config.d.b();
         t = var20;
         com.umeng.commonsdk.config.d.b var27 = new com.umeng.commonsdk.config.d.b();
         u = var27;
         com.umeng.commonsdk.config.d.b var14 = new com.umeng.commonsdk.config.d.b();
         v = var14;
         com.umeng.commonsdk.config.d.b var11 = new com.umeng.commonsdk.config.d.b();
         w = var11;
         com.umeng.commonsdk.config.d.b var7 = new com.umeng.commonsdk.config.d.b();
         x = var7;
         com.umeng.commonsdk.config.d.b var19 = new com.umeng.commonsdk.config.d.b();
         y = var19;
         com.umeng.commonsdk.config.d.b var6 = new com.umeng.commonsdk.config.d.b();
         z = var6;
         com.umeng.commonsdk.config.d.b var24 = new com.umeng.commonsdk.config.d.b();
         A = var24;
         com.umeng.commonsdk.config.d.b var0 = new com.umeng.commonsdk.config.d.b();
         B = var0;
         com.umeng.commonsdk.config.d.b var15 = new com.umeng.commonsdk.config.d.b();
         C = var15;
         com.umeng.commonsdk.config.d.b var2 = new com.umeng.commonsdk.config.d.b();
         D = var2;
         com.umeng.commonsdk.config.d.b var30 = new com.umeng.commonsdk.config.d.b();
         E = var30;
         com.umeng.commonsdk.config.d.b var12 = new com.umeng.commonsdk.config.d.b();
         F = var12;
         G = new com.umeng.commonsdk.config.d.b[]{
            var1,
            var21,
            var31,
            var22,
            var13,
            var26,
            var16,
            var18,
            var9,
            var5,
            var8,
            var17,
            var3,
            var29,
            var4,
            var10,
            var28,
            var23,
            var25,
            var20,
            var27,
            var14,
            var11,
            var7,
            var19,
            var6,
            var24,
            var0,
            var15,
            var2,
            var30,
            var12
         };
      }
   }

   public static enum c {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k,
      l,
      m,
      n,
      o,
      p,
      q,
      r,
      s;

      private static final com.umeng.commonsdk.config.d.c[] t;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         com.umeng.commonsdk.config.d.c var9 = new com.umeng.commonsdk.config.d.c();
         a = var9;
         com.umeng.commonsdk.config.d.c var6 = new com.umeng.commonsdk.config.d.c();
         b = var6;
         com.umeng.commonsdk.config.d.c var7 = new com.umeng.commonsdk.config.d.c();
         c = var7;
         com.umeng.commonsdk.config.d.c var0 = new com.umeng.commonsdk.config.d.c();
         d = var0;
         com.umeng.commonsdk.config.d.c var12 = new com.umeng.commonsdk.config.d.c();
         e = var12;
         com.umeng.commonsdk.config.d.c var5 = new com.umeng.commonsdk.config.d.c();
         f = var5;
         com.umeng.commonsdk.config.d.c var4 = new com.umeng.commonsdk.config.d.c();
         g = var4;
         com.umeng.commonsdk.config.d.c var10 = new com.umeng.commonsdk.config.d.c();
         h = var10;
         com.umeng.commonsdk.config.d.c var18 = new com.umeng.commonsdk.config.d.c();
         i = var18;
         com.umeng.commonsdk.config.d.c var11 = new com.umeng.commonsdk.config.d.c();
         j = var11;
         com.umeng.commonsdk.config.d.c var8 = new com.umeng.commonsdk.config.d.c();
         k = var8;
         com.umeng.commonsdk.config.d.c var2 = new com.umeng.commonsdk.config.d.c();
         l = var2;
         com.umeng.commonsdk.config.d.c var17 = new com.umeng.commonsdk.config.d.c();
         m = var17;
         com.umeng.commonsdk.config.d.c var3 = new com.umeng.commonsdk.config.d.c();
         n = var3;
         com.umeng.commonsdk.config.d.c var13 = new com.umeng.commonsdk.config.d.c();
         o = var13;
         com.umeng.commonsdk.config.d.c var15 = new com.umeng.commonsdk.config.d.c();
         p = var15;
         com.umeng.commonsdk.config.d.c var14 = new com.umeng.commonsdk.config.d.c();
         q = var14;
         com.umeng.commonsdk.config.d.c var1 = new com.umeng.commonsdk.config.d.c();
         r = var1;
         com.umeng.commonsdk.config.d.c var16 = new com.umeng.commonsdk.config.d.c();
         s = var16;
         t = new com.umeng.commonsdk.config.d.c[]{
            var9, var6, var7, var0, var12, var5, var4, var10, var18, var11, var8, var2, var17, var3, var13, var15, var14, var1, var16
         };
      }
   }

   public static enum d {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k,
      l;

      private static final com.umeng.commonsdk.config.d.d[] m;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         com.umeng.commonsdk.config.d.d var1 = new com.umeng.commonsdk.config.d.d();
         a = var1;
         com.umeng.commonsdk.config.d.d var4 = new com.umeng.commonsdk.config.d.d();
         b = var4;
         com.umeng.commonsdk.config.d.d var7 = new com.umeng.commonsdk.config.d.d();
         c = var7;
         com.umeng.commonsdk.config.d.d var8 = new com.umeng.commonsdk.config.d.d();
         d = var8;
         com.umeng.commonsdk.config.d.d var6 = new com.umeng.commonsdk.config.d.d();
         e = var6;
         com.umeng.commonsdk.config.d.d var5 = new com.umeng.commonsdk.config.d.d();
         f = var5;
         com.umeng.commonsdk.config.d.d var2 = new com.umeng.commonsdk.config.d.d();
         g = var2;
         com.umeng.commonsdk.config.d.d var11 = new com.umeng.commonsdk.config.d.d();
         h = var11;
         com.umeng.commonsdk.config.d.d var9 = new com.umeng.commonsdk.config.d.d();
         i = var9;
         com.umeng.commonsdk.config.d.d var10 = new com.umeng.commonsdk.config.d.d();
         j = var10;
         com.umeng.commonsdk.config.d.d var3 = new com.umeng.commonsdk.config.d.d();
         k = var3;
         com.umeng.commonsdk.config.d.d var0 = new com.umeng.commonsdk.config.d.d();
         l = var0;
         m = new com.umeng.commonsdk.config.d.d[]{var1, var4, var7, var8, var6, var5, var2, var11, var9, var10, var3, var0};
      }
   }
}
