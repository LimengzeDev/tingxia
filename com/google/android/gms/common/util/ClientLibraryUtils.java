package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import com.google.android.gms.common.wrappers.Wrappers;

public class ClientLibraryUtils {
   private ClientLibraryUtils() {
   }

   public static int getClientVersion(Context var0, String var1) {
      PackageInfo var2 = getPackageInfo(var0, var1);
      if (var2 != null && var2.applicationInfo != null) {
         Bundle var3 = var2.applicationInfo.metaData;
         if (var3 != null) {
            return var3.getInt("com.google.android.gms.version", -1);
         }
      }

      return -1;
   }

   public static PackageInfo getPackageInfo(Context var0, String var1) {
      try {
         return Wrappers.packageManager(var0).getPackageInfo(var1, 128);
      } catch (NameNotFoundException var2) {
         return null;
      }
   }

   public static boolean isPackageSide() {
      return false;
   }
}
