package com.umeng.analytics.pro;

import android.util.Log;

public class aj {
   private static final String a = "OpenId";
   private static boolean b;

   private static String a(Object var0, Object var1) {
      Object var2 = var0;
      if (var0 == null) {
         var2 = "";
      }

      var0 = var1;
      if (var1 == null) {
         var0 = "";
      }

      return String.format("%s:%s", var2, var0);
   }

   public static void a(String var0, Object... var1) {
      if (b) {
         Log.d("OpenId", e(var0, var1));
      }
   }

   public static void a(boolean var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("setDebug:");
      var1.append(var0);
      Log.d("OpenId", var1.toString());
      b = var0;
   }

   public static void b(String var0, Object... var1) {
      if (b) {
         Log.i("OpenId", e(var0, var1));
      }
   }

   public static void c(String var0, Object... var1) {
      if (b) {
         Log.w("OpenId", e(var0, var1));
      }
   }

   public static void d(String var0, Object... var1) {
      if (b) {
         Log.e("OpenId", e(var0, var1));
      }
   }

   private static String e(String var0, Object... var1) {
      if (var0 == null && var1 == null) {
         return "";
      } else {
         StringBuilder var6 = new StringBuilder();
         String var5 = var0;
         if (var0 == null) {
            var5 = "-";
         }

         int var2 = 0;
         var6.append(String.format("[%s] ", var5));
         if (var1 != null) {
            int var3 = var1.length;

            while (true) {
               int var4 = var2 + 1;
               if (var4 >= var1.length) {
                  if (var2 == var1.length - 1) {
                     var6.append(var1[var2]);
                  }
                  break;
               }

               var6.append(a(var1[var2], var1[var4]));
               if (var4 < var3 - 1) {
                  var6.append(",");
               }

               var2 = var4 + 1;
            }
         }

         return var6.toString();
      }
   }
}
