package com.one.yfoo.host.utils;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo.State;

public class UpdateManager {
   public static String TAG;

   public static int getVersionCode(Context var0) {
      if (var0 == null) {
         return 0;
      } else {
         try {
            return var0.getPackageManager().getPackageInfo(var0.getPackageName(), 0).versionCode;
         } catch (NameNotFoundException var2) {
            var2.printStackTrace();
            return 0;
         }
      }
   }

   public static String getVersionName(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         try {
            return var0.getPackageManager().getPackageInfo(var0.getPackageName(), 0).versionName;
         } catch (NameNotFoundException var1) {
            var1.printStackTrace();
            return "";
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean isNetworkAvailable(Context var0) {
      if (var0 == null) {
         return true;
      } else {
         Exception var10000;
         label46: {
            try {
               var5 = (ConnectivityManager)var0.getSystemService("connectivity");
            } catch (Exception var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label46;
            }

            if (var5 == null) {
               return false;
            }

            try {
               var6 = var5.getActiveNetworkInfo();
            } catch (Exception var3) {
               var10000 = var3;
               boolean var9 = false;
               break label46;
            }

            if (var6 != null) {
               State var1;
               try {
                  if (!var6.isConnected()) {
                     return false;
                  }

                  var1 = var6.getState();
                  var8 = State.CONNECTED;
               } catch (Exception var2) {
                  var10000 = var2;
                  boolean var10 = false;
                  break label46;
               }

               if (var1 == var8) {
                  return true;
               }
            }

            return false;
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         return true;
      }
   }
}
