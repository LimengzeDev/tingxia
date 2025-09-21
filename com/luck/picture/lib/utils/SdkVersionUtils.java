package com.luck.picture.lib.utils;

import android.os.Build.VERSION;

public class SdkVersionUtils {
   public static final int R = 30;

   public static boolean isMaxN() {
      boolean var0;
      if (VERSION.SDK_INT >= 24) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isMinM() {
      boolean var0;
      if (VERSION.SDK_INT < 23) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isN() {
      boolean var0;
      if (VERSION.SDK_INT == 24) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isO() {
      boolean var0;
      if (VERSION.SDK_INT >= 26) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isQ() {
      boolean var0;
      if (VERSION.SDK_INT >= 29) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isR() {
      boolean var0;
      if (VERSION.SDK_INT >= 30) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }
}
