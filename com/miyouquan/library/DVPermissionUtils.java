package com.miyouquan.library;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import androidx.core.content.ContextCompat;
import com.miyouquan.library.DVPermissionUtils.OnPermissionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class DVPermissionUtils {
   public static final String[] PERMISSION_CALENDAR = new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};
   public static final String[] PERMISSION_CAMERA = new String[]{"android.permission.CAMERA"};
   public static final String[] PERMISSION_CONTACTS = new String[]{
      "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS", "android.permission.READ_CONTACTS"
   };
   public static final String[] PERMISSION_FILE_STORAGE = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
   public static final String[] PERMISSION_LOCATION = new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
   public static final String[] PERMISSION_MICROPHONE = new String[]{"android.permission.RECORD_AUDIO"};
   public static final String[] PERMISSION_PHONE = new String[]{
      "android.permission.READ_CALL_LOG",
      "android.permission.READ_PHONE_STATE",
      "android.permission.CALL_PHONE",
      "android.permission.WRITE_CALL_LOG",
      "android.permission.USE_SIP",
      "android.permission.PROCESS_OUTGOING_CALLS",
      "com.android.voicemail.permission.ADD_VOICEMAIL"
   };
   public static final String[] PERMISSION_SENSORS = new String[]{"android.permission.BODY_SENSORS"};
   public static final String[] PERMISSION_SMS = new String[]{
      "android.permission.READ_SMS",
      "android.permission.RECEIVE_WAP_PUSH",
      "android.permission.RECEIVE_MMS",
      "android.permission.RECEIVE_SMS",
      "android.permission.SEND_SMS"
   };
   private static OnPermissionListener mOnPermissionListener;

   public static <T> T[] arrayConcatAll(T[] var0, T[]... var1) {
      int var3 = var0.length;
      int var4 = var1.length;

      for (int var2 = 0; var2 < var4; var2++) {
         var3 += var1[var2].length;
      }

      Object[] var5 = Arrays.copyOf(var0, var3);
      var3 = var0.length;

      for (Object[] var6 : var1) {
         System.arraycopy(var6, 0, var5, var3, var6.length);
         var3 += var6.length;
      }

      return (T[])var5;
   }

   public static String[] findNotGrantedPermission(Context var0, String[] var1) {
      ArrayList var5;
      if (VERSION.SDK_INT >= 23) {
         int var3 = var1.length;
         int var2 = 0;
         ArrayList var4 = null;

         while (true) {
            var5 = var4;
            if (var2 >= var3) {
               break;
            }

            String var6 = var1[var2];
            var5 = var4;
            if (var0.checkSelfPermission(var6) != 0) {
               var5 = var4;
               if (var4 == null) {
                  var5 = new ArrayList();
               }

               var5.add(var6);
            }

            var2++;
            var4 = var5;
         }
      } else {
         var5 = null;
      }

      return var5 == null ? null : var5.toArray(new String[var5.size()]);
   }

   public static void requestPermissions(Context var0, String[] var1, OnPermissionListener var2) {
      if (var0 != null && var2 != null) {
         if (VERSION.SDK_INT < 23) {
            var2.onPermissionGranted();
         } else if (findNotGrantedPermission(var0, var1) == null) {
            if (var2 != null) {
               var2.onPermissionGranted();
            }
         } else {
            start(var0, var1, var2);
         }
      } else {
         throw new NullPointerException("context参数为空，或者listener参数为空");
      }
   }

   private static void start(Context var0, String[] var1, OnPermissionListener var2) {
      Intent var3 = new Intent(var0, DVPermissionUtils.RequestPermissionsActivity.class);
      var3.putExtra("permissions", var1);
      var3.addFlags(268435456);
      var0.startActivity(var3);
      mOnPermissionListener = var2;
   }

   public static boolean verifyHasPermission(Context var0, String var1) {
      return VERSION.SDK_INT < 23 || var0.checkSelfPermission(var1) == 0;
   }

   public static boolean verifyHasPermission(Context var0, String[] var1) {
      if (VERSION.SDK_INT >= 23) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (var0.checkSelfPermission(var1[var2]) != 0) {
               return false;
            }
         }
      }

      return true;
   }

   public static class RequestPermissionsActivity extends Activity {
      private int mRequestCode;

      private List<String> getDeniedPermissions(String[] var1) {
         ArrayList var4 = new ArrayList();

         for (String var5 : var1) {
            if (ContextCompat.checkSelfPermission(this, var5) == -1) {
               var4.add(var5);
            }
         }

         return var4;
      }

      private void getIntentData() {
         String[] var1 = this.getIntent().getStringArrayExtra("permissions");
         if (var1 != null && var1.length > 0) {
            this.requestPermissions(var1);
         } else {
            throw new NullPointerException("申请的权限列表不能为空！");
         }
      }

      private void requestPermissions(String[] var1) {
         this.mRequestCode = new Random().nextInt(1000);
         List var2 = this.getDeniedPermissions(var1);
         if (var2.size() > 0) {
            this.requestPermissions(var2.toArray(new String[var2.size()]), this.mRequestCode);
         } else {
            if (DVPermissionUtils.mOnPermissionListener != null) {
               DVPermissionUtils.mOnPermissionListener.onPermissionGranted();
            }

            if (!this.isFinishing()) {
               this.finish();
            }
         }
      }

      private boolean verifyPermissions(int[] var1) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (var1[var2] != 0) {
               return false;
            }
         }

         return true;
      }

      protected void onCreate(Bundle var1) {
         super.onCreate(var1);
         Window var3 = this.getWindow();
         var3.setGravity(51);
         LayoutParams var2 = var3.getAttributes();
         var2.x = 0;
         var2.y = 0;
         var2.height = 1;
         var2.width = 1;
         var3.setAttributes(var2);
         this.getIntentData();
      }

      protected void onDestroy() {
         super.onDestroy();
         DVPermissionUtils.mOnPermissionListener = null;
      }

      public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
         super.onRequestPermissionsResult(var1, var2, var3);
         this.requestPermissionsResult(var1, var3);
      }

      public void requestPermissionsResult(int var1, int[] var2) {
         if (var1 != -1 && this.mRequestCode == var1) {
            if (this.verifyPermissions(var2)) {
               if (DVPermissionUtils.mOnPermissionListener != null) {
                  DVPermissionUtils.mOnPermissionListener.onPermissionGranted();
               }

               this.finish();
            } else {
               if (DVPermissionUtils.mOnPermissionListener != null) {
                  DVPermissionUtils.mOnPermissionListener.onPermissionDenied();
               }

               this.finish();
            }
         }
      }
   }
}
