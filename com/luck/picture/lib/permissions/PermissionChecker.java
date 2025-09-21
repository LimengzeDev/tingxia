package com.luck.picture.lib.permissions;

import android.content.Context;
import android.os.Environment;
import android.os.Build.VERSION;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.utils.ActivityCompatHelper;
import com.luck.picture.lib.utils.SdkVersionUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PermissionChecker {
   private static final int REQUEST_CODE = 10086;
   private static PermissionChecker mInstance;

   private PermissionChecker() {
   }

   public static boolean checkSelfPermission(Context var0, String[] var1) {
      boolean var4 = false;
      if (var1 != null) {
         for (String var5 : var1) {
            if (ContextCompat.checkSelfPermission(var0.getApplicationContext(), var5) != 0) {
               return var4;
            }
         }
      }

      return true;
   }

   public static PermissionChecker getInstance() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/luck/picture/lib/permissions/PermissionChecker.mInstance Lcom/luck/picture/lib/permissions/PermissionChecker;
      // 03: ifnonnull 27
      // 06: ldc com/luck/picture/lib/permissions/PermissionChecker
      // 08: astore 0
      // 09: aload 0
      // 0a: monitorenter
      // 0b: getstatic com/luck/picture/lib/permissions/PermissionChecker.mInstance Lcom/luck/picture/lib/permissions/PermissionChecker;
      // 0e: ifnonnull 1d
      // 11: new com/luck/picture/lib/permissions/PermissionChecker
      // 14: astore 1
      // 15: aload 1
      // 16: invokespecial com/luck/picture/lib/permissions/PermissionChecker.<init> ()V
      // 19: aload 1
      // 1a: putstatic com/luck/picture/lib/permissions/PermissionChecker.mInstance Lcom/luck/picture/lib/permissions/PermissionChecker;
      // 1d: aload 0
      // 1e: monitorexit
      // 1f: goto 27
      // 22: astore 1
      // 23: aload 0
      // 24: monitorexit
      // 25: aload 1
      // 26: athrow
      // 27: getstatic com/luck/picture/lib/permissions/PermissionChecker.mInstance Lcom/luck/picture/lib/permissions/PermissionChecker;
      // 2a: areturn
   }

   public static boolean isCheckCamera(Context var0) {
      return checkSelfPermission(var0, new String[]{"android.permission.CAMERA"});
   }

   public static boolean isCheckReadStorage(Context var0) {
      boolean var1;
      if (SdkVersionUtils.isR()) {
         var1 = Environment.isExternalStorageManager();
      } else {
         var1 = checkSelfPermission(var0, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
      }

      return var1;
   }

   public static boolean isCheckSelfPermission(Context var0, String[] var1) {
      return checkSelfPermission(var0, var1);
   }

   public static boolean isCheckWriteStorage(Context var0) {
      boolean var1;
      if (SdkVersionUtils.isR()) {
         var1 = Environment.isExternalStorageManager();
      } else {
         var1 = checkSelfPermission(var0, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
      }

      return var1;
   }

   private void requestPermissions(Fragment var1, List<String[]> var2, int var3, PermissionResultCallback var4) {
      if (!ActivityCompatHelper.isDestroy(var1.getActivity())) {
         if (var1 instanceof PictureCommonFragment) {
            if (VERSION.SDK_INT < 23) {
               if (var4 != null) {
                  var4.onGranted();
               }

               return;
            }

            FragmentActivity var7 = var1.getActivity();
            ArrayList var8 = new ArrayList();
            Iterator var9 = var2.iterator();

            while (var9.hasNext()) {
               for (String var10 : (String[])var9.next()) {
                  if (ContextCompat.checkSelfPermission(var7, var10) != 0) {
                     var8.add(var10);
                  }
               }
            }

            if (var8.size() > 0) {
               ((PictureCommonFragment)var1).setPermissionsResultAction(var4);
               String[] var12 = new String[var8.size()];
               var8.toArray(var12);
               var1.requestPermissions(var12, var3);
               ActivityCompat.requestPermissions(var7, var12, var3);
            } else if (var4 != null) {
               var4.onGranted();
            }
         }
      }
   }

   public void onRequestPermissionsResult(int[] var1, PermissionResultCallback var2) {
      if (PermissionUtil.isAllGranted(var1)) {
         var2.onGranted();
      } else {
         var2.onDenied();
      }
   }

   public void requestPermissions(Fragment var1, List<String[]> var2, PermissionResultCallback var3) {
      this.requestPermissions(var1, var2, 10086, var3);
   }

   public void requestPermissions(Fragment var1, String[] var2, PermissionResultCallback var3) {
      ArrayList var4 = new ArrayList();
      var4.add(var2);
      this.requestPermissions(var1, var4, 10086, var3);
   }
}
