package com.gyf.immersionbar;

import android.os.Build;
import android.text.TextUtils;

public class OSUtils {
   private static final String KEY_DISPLAY = "ro.build.display.id";
   private static final String KEY_EMUI_VERSION_NAME = "ro.build.version.emui";
   private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";

   public static String getEMUIVersion() {
      String var0;
      if (isEMUI()) {
         var0 = getSystemProperty("ro.build.version.emui");
      } else {
         var0 = "";
      }

      return var0;
   }

   private static String getFlymeOSFlag() {
      return getSystemProperty("ro.build.display.id");
   }

   public static String getFlymeOSVersion() {
      String var0;
      if (isFlymeOS()) {
         var0 = getSystemProperty("ro.build.display.id");
      } else {
         var0 = "";
      }

      return var0;
   }

   public static String getMIUIVersion() {
      String var0;
      if (isMIUI()) {
         var0 = getSystemProperty("ro.miui.ui.version.name");
      } else {
         var0 = "";
      }

      return var0;
   }

   private static String getSystemProperty(String var0) {
      try {
         Class var1 = Class.forName("android.os.SystemProperties");
         return (String)var1.getMethod("get", String.class, String.class).invoke(var1, var0, "");
      } catch (Exception var2) {
         var2.printStackTrace();
         return "";
      }
   }

   public static boolean isColorOs() {
      return TextUtils.isEmpty(getSystemProperty("ro.build.version.opporom")) ^ true;
   }

   public static boolean isEMUI() {
      return TextUtils.isEmpty(getSystemProperty("ro.build.version.emui")) ^ true;
   }

   public static boolean isEMUI3_0() {
      return getEMUIVersion().contains("EmotionUI_3.0");
   }

   public static boolean isEMUI3_1() {
      String var0 = getEMUIVersion();
      return "EmotionUI 3".equals(var0) || var0.contains("EmotionUI_3.1");
   }

   public static boolean isEMUI3_x() {
      boolean var0;
      if (!isEMUI3_0() && !isEMUI3_1()) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   public static boolean isFlymeOS() {
      return getFlymeOSFlag().toLowerCase().contains("flyme");
   }

   public static boolean isFlymeOS4Later() {
      String var4 = getFlymeOSVersion();
      boolean var3 = var4.isEmpty();
      boolean var2 = false;
      boolean var1 = var2;
      if (!var3) {
         int var0;
         try {
            if (var4.toLowerCase().contains("os")) {
               var0 = Integer.parseInt(var4.substring(9, 10));
            } else {
               var0 = Integer.parseInt(var4.substring(6, 7));
            }
         } catch (NumberFormatException var5) {
            return var2;
         }

         var1 = var2;
         if (var0 >= 4) {
            var1 = true;
         }
      }

      return var1;
   }

   public static boolean isFlymeOS5() {
      String var4 = getFlymeOSVersion();
      boolean var3 = var4.isEmpty();
      boolean var2 = false;
      boolean var1 = var2;
      if (!var3) {
         int var0;
         try {
            if (var4.toLowerCase().contains("os")) {
               var0 = Integer.parseInt(var4.substring(9, 10));
            } else {
               var0 = Integer.parseInt(var4.substring(6, 7));
            }
         } catch (NumberFormatException var5) {
            return var2;
         }

         var1 = var2;
         if (var0 == 5) {
            var1 = true;
         }
      }

      return var1;
   }

   public static boolean isFuntouchOrOriginOs() {
      return TextUtils.isEmpty(getSystemProperty("ro.vivo.os.version")) ^ true;
   }

   public static boolean isHuaWei() {
      return Build.MANUFACTURER.toLowerCase().contains("huawei");
   }

   public static boolean isLenovo() {
      return Build.MANUFACTURER.toLowerCase().contains("lenovo");
   }

   public static boolean isMIUI() {
      return TextUtils.isEmpty(getSystemProperty("ro.miui.ui.version.name")) ^ true;
   }

   public static boolean isMIUI6Later() {
      String var4 = getMIUIVersion();
      boolean var3 = var4.isEmpty();
      boolean var2 = false;
      boolean var1 = var2;
      if (!var3) {
         int var0;
         try {
            var0 = Integer.parseInt(var4.substring(1));
         } catch (NumberFormatException var5) {
            return var2;
         }

         var1 = var2;
         if (var0 >= 6) {
            var1 = true;
         }
      }

      return var1;
   }

   public static boolean isMeizu() {
      return Build.MANUFACTURER.toLowerCase().contains("meizu");
   }

   public static boolean isOppo() {
      return Build.MANUFACTURER.toLowerCase().contains("oppo");
   }

   public static boolean isSamsung() {
      return Build.MANUFACTURER.toLowerCase().contains("samsung");
   }

   public static boolean isVivo() {
      return Build.MANUFACTURER.toLowerCase().contains("vivo");
   }

   public static boolean isXiaoMi() {
      return Build.MANUFACTURER.toLowerCase().contains("xiaomi");
   }
}
