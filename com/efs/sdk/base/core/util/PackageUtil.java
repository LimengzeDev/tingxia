package com.efs.sdk.base.core.util;

import android.content.Context;

public class PackageUtil {
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppVersionCode(Context var0) {
      int var1;
      try {
         var1 = var0.getPackageManager().getPackageInfo(var0.getPackageName(), 16384).versionCode;
      } catch (Throwable var3) {
         Log.w("efs.util.pkg", "get version name error", var3);
         return "unknown";
      }

      return String.valueOf(var1);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppVersionName(Context var0) {
      try {
         return var0.getPackageManager().getPackageInfo(var0.getPackageName(), 16384).versionName;
      } catch (Throwable var2) {
         Log.w("efs.util.pkg", "get version name error", var2);
         return "unknown";
      }
   }

   public static String getPackageName(Context var0) {
      return var0.getPackageName();
   }
}
