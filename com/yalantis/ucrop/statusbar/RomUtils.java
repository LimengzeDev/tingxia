package com.yalantis.ucrop.statusbar;

import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.regex.Pattern;

public class RomUtils {
   private static final String[] ROM_SAMSUNG = new String[]{"samsung"};
   private static final String UNKNOWN = "unknown";
   private static Integer romType;

   private static String getBrand() {
      try {
         String var0 = Build.BRAND;
         if (!TextUtils.isEmpty(var0)) {
            return var0.toLowerCase();
         }
      } finally {
         return "unknown";
      }

      return "unknown";
   }

   public static int getFlymeVersion() {
      String var0 = Build.DISPLAY;
      return !TextUtils.isEmpty(var0) && var0.contains("Flyme")
         ? stringToInt(var0.replaceAll("Flyme", "").replaceAll("OS", "").replaceAll(" ", "").substring(0, 1))
         : 0;
   }

   public static int getLightStatausBarAvailableRomType() {
      Integer var0 = romType;
      if (var0 != null) {
         return var0;
      } else if (isMIUIV6OrAbove()) {
         var0 = 1;
         romType = var0;
         return var0;
      } else if (isFlymeV4OrAbove()) {
         var0 = 2;
         romType = var0;
         return var0;
      } else if (isAndroid5OrAbove()) {
         var0 = 3;
         romType = var0;
         return var0;
      } else {
         var0 = 4;
         romType = var0;
         return var0;
      }
   }

   public static int getMIUIVersionCode() {
      String var1 = getSystemProperty();
      if (!TextUtils.isEmpty(var1)) {
         try {
            return toInt(var1);
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }

      return 0;
   }

   private static String getManufacturer() {
      try {
         String var0 = Build.MANUFACTURER;
         if (!TextUtils.isEmpty(var0)) {
            return var0.toLowerCase();
         }
      } finally {
         return "unknown";
      }

      return "unknown";
   }

   private static String getSystemProperty() {
      BufferedReader var0;
      Object var1;
      label114: {
         label110: {
            label109: {
               try {
                  Process var2 = Runtime.getRuntime().exec("getprop ro.miui.ui.version.code");
                  var1 = new InputStreamReader(var2.getInputStream());
                  var0 = new BufferedReader((Reader)var1, 1024);
                  break label109;
               } catch (IOException var22) {
               } finally {
                  ;
               }

               var0 = null;
               break label110;
            }

            try {
               var1 = var0.readLine();
               var0.close();
               break label114;
            } catch (IOException var20) {
               var1 = var20;
            } finally {
               if (var0 != null) {
                  try {
                     var0.close();
                  } catch (IOException var17) {
                     var17.printStackTrace();
                  }
               }

               throw var1;
            }
         }

         if (var0 != null) {
            try {
               var0.close();
            } catch (IOException var18) {
               var18.printStackTrace();
            }
         }

         return null;
      }

      try {
         var0.close();
      } catch (IOException var19) {
         var19.printStackTrace();
      }

      return (String)var1;
   }

   private static boolean isAndroid5OrAbove() {
      boolean var0;
      if (VERSION.SDK_INT >= 21) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static boolean isFlymeV4OrAbove() {
      boolean var0;
      if (getFlymeVersion() >= 4) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static boolean isMIUIV6OrAbove() {
      String var1 = getSystemProperty();
      if (!TextUtils.isEmpty(var1)) {
         int var0;
         try {
            var0 = toInt(var1);
         } catch (Exception var2) {
            var2.printStackTrace();
            return false;
         }

         if (var0 >= 4) {
            return true;
         }
      }

      return false;
   }

   private static boolean isRightRom(String var0, String var1, String... var2) {
      for (String var5 : var2) {
         if (var0.contains(var5) || var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   public static boolean isSamsung() {
      return isRightRom(getBrand(), getManufacturer(), ROM_SAMSUNG);
   }

   public static int stringToInt(String var0) {
      int var1;
      if (Pattern.compile("^[-\\+]?[\\d]+$").matcher(var0).matches()) {
         var1 = toInt(var0);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public static int toInt(Object var0) {
      return toInt(var0, 0);
   }

   public static int toInt(Object var0, int var1) {
      if (var0 == null) {
         return var1;
      } else {
         int var2;
         try {
            var0 = var0.toString().trim();
            if (var0.contains(".")) {
               return Integer.parseInt(var0.substring(0, var0.lastIndexOf(".")));
            }

            var2 = Integer.parseInt(var0);
         } catch (Exception var3) {
            return var1;
         }

         return var2;
      }
   }

   public static class AvailableRomType {
      public static final int ANDROID_NATIVE = 3;
      public static final int FLYME = 2;
      public static final int MIUI = 1;
      public static final int NA = 4;
   }
}
