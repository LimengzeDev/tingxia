package com.luck.picture.lib.permissions;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.utils.SdkVersionUtils;

public class PermissionUtil {
   public static final String ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION = "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION";

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void goIntentSetting(Fragment var0, boolean var1, int var2) {
      Exception var10000;
      label30: {
         label29: {
            try {
               if (!SdkVersionUtils.isR()) {
                  break label29;
               }
            } catch (Exception var6) {
               var10000 = var6;
               boolean var10001 = false;
               break label30;
            }

            if (var1) {
               try {
                  Intent var3 = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
                  var0.startActivityForResult(var3, var2);
                  return;
               } catch (Exception var4) {
                  var10000 = var4;
                  boolean var9 = false;
                  break label30;
               }
            }
         }

         try {
            Intent var8 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            var8.setData(Uri.fromParts("package", var0.getActivity().getPackageName(), null));
            var0.startActivityForResult(var8, var2);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
   }

   public static boolean hasPermissions(Context var0, String... var1) {
      if (VERSION.SDK_INT < 23) {
         return true;
      } else {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (ContextCompat.checkSelfPermission(var0, var1[var2]) != 0) {
               return false;
            }
         }

         return true;
      }
   }

   public static boolean isAllGranted(int[] var0) {
      int var1 = var0.length;
      boolean var4 = false;
      boolean var3 = var4;
      if (var1 > 0) {
         int var2 = var0.length;
         var1 = 0;

         while (true) {
            if (var1 >= var2) {
               var3 = true;
               break;
            }

            if (var0[var1] != 0) {
               var3 = var4;
               break;
            }

            var1++;
         }
      }

      return var3;
   }
}
