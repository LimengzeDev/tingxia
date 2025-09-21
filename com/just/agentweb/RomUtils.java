package com.just.agentweb;

import android.os.Build;
import android.os.Environment;
import android.os.Build.VERSION;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

public final class RomUtils {
   private static final String[] ROM_HUAWEI = new String[]{"huawei"};
   private static final String UNKNOWN = "unknown";
   private static final String VERSION_PROPERTY_HUAWEI = "ro.build.version.emui";
   private static RomUtils.RomInfo bean;

   private RomUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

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

   public static RomUtils.RomInfo getRomInfo() {
      RomUtils.RomInfo var0 = bean;
      if (var0 != null) {
         return var0;
      } else {
         bean = new RomUtils.RomInfo();
         String var1 = getBrand();
         String var2 = getManufacturer();
         String[] var3 = ROM_HUAWEI;
         if (isRightRom(var1, var2, var3)) {
            bean.name = var3[0];
            var1 = getRomVersion("ro.build.version.emui");
            String[] var4 = var1.split("_");
            if (var4.length > 1) {
               bean.version = var4[1];
            } else {
               bean.version = var1;
            }

            return bean;
         } else {
            bean.name = var2;
            bean.version = getRomVersion("");
            return bean;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getRomVersion(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         var0 = getSystemProperty(var0);
      } else {
         var0 = "";
      }

      if (!TextUtils.isEmpty(var0) && !var0.equals("unknown")) {
         return TextUtils.isEmpty(var0) ? "unknown" : var0;
      } else {
         String var2;
         try {
            var2 = Build.DISPLAY;
         } catch (Throwable var8) {
            boolean var10001 = false;
            return TextUtils.isEmpty(var0) ? "unknown" : var0;
         }

         String var1 = var0;

         try {
            if (!TextUtils.isEmpty(var2)) {
               var1 = var2.toLowerCase();
            }

            return TextUtils.isEmpty(var1) ? "unknown" : var1;
         } catch (Throwable var7) {
            boolean var10 = false;
            return TextUtils.isEmpty(var0) ? "unknown" : var0;
         }
      }
   }

   private static String getSystemProperty(String var0) {
      String var1 = getSystemPropertyByShell(var0);
      if (!TextUtils.isEmpty(var1)) {
         return var1;
      } else {
         var1 = getSystemPropertyByStream(var0);
         if (!TextUtils.isEmpty(var1)) {
            return var1;
         } else {
            return VERSION.SDK_INT < 28 ? getSystemPropertyByReflect(var0) : var1;
         }
      }
   }

   private static String getSystemPropertyByReflect(String var0) {
      try {
         Class var1 = Class.forName("android.os.SystemProperties");
         return (String)var1.getMethod("get", String.class, String.class).invoke(var1, var0, "");
      } catch (Exception var2) {
         return "";
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static String getSystemPropertyByShell(String var0) {
      Object var1 = null;
      Object var2 = null;

      label170: {
         label153: {
            label152: {
               try {
                  Runtime var4 = Runtime.getRuntime();
                  StringBuilder var3 = new StringBuilder();
                  var3.append("getprop ");
                  var3.append(var0);
                  Process var31 = var4.exec(var3.toString());
                  InputStreamReader var30 = new InputStreamReader(var31.getInputStream());
                  var29 = new BufferedReader(var30, 1024);
                  break label152;
               } catch (IOException var27) {
               } finally {
                  ;
               }

               var29 = var1;
               break label153;
            }

            try {
               var1 = var29.readLine();
               break label170;
            } catch (IOException var25) {
               var1 = var25;
            } finally {
               if (var29 != null) {
                  try {
                     var29.close();
                  } catch (IOException var21) {
                  }
               }

               throw var1;
            }
         }

         if (var29 != null) {
            try {
               var29.close();
            } catch (IOException var23) {
               boolean var10001 = false;
            }

            return "";
         }

         return "";
      }

      if (var1 != null) {
         try {
            var29.close();
         } catch (IOException var22) {
         }

         return (String)var1;
      } else {
         try {
            var29.close();
         } catch (IOException var24) {
            boolean var32 = false;
         }

         return "";
      }
   }

   private static String getSystemPropertyByStream(String var0) {
      try {
         Properties var2 = new Properties();
         File var3 = new File(Environment.getRootDirectory(), "build.prop");
         FileInputStream var1 = new FileInputStream(var3);
         var2.load(var1);
         return var2.getProperty(var0, "");
      } catch (Exception var4) {
         return "";
      }
   }

   public static boolean isHuawei() {
      return ROM_HUAWEI[0].equals(getRomInfo().name);
   }

   private static boolean isRightRom(String var0, String var1, String... var2) {
      for (String var5 : var2) {
         if (var0.contains(var5) || var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   public static class RomInfo {
      private String name;
      private String version;

      public String getName() {
         return this.name;
      }

      public String getVersion() {
         return this.version;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("RomInfo{name=");
         var1.append(this.name);
         var1.append(", version=");
         var1.append(this.version);
         var1.append("}");
         return var1.toString();
      }
   }
}
