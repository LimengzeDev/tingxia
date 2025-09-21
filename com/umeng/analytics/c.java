package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;

public class c {
   private static String[] a = new String[2];

   public static void a(Context var0, String var1, String var2) {
      String[] var3 = a;
      var3[0] = var1;
      var3[1] = var2;
      if (var0 != null) {
         com.umeng.common.b.a(var0).a(var1, var2);
      }
   }

   public static String[] a(Context var0) {
      if (!TextUtils.isEmpty(a[0]) && !TextUtils.isEmpty(a[1])) {
         return a;
      } else {
         if (var0 != null) {
            String[] var1 = com.umeng.common.b.a(var0).a();
            if (var1 != null) {
               String[] var2 = a;
               var2[0] = var1[0];
               var2[1] = var1[1];
               return var2;
            }
         }

         return null;
      }
   }

   public static void b(Context var0) {
      String[] var1 = a;
      var1[0] = null;
      var1[1] = null;
      if (var0 != null) {
         com.umeng.common.b.a(var0).b();
      }
   }
}
