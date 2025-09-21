package com.yfoo.appupdate.util;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.text.format.Formatter;
import android.util.Log;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;

public class Utils {
   private static final int MIN_CLICK_DELAY_TIME = 1000;
   protected static final String PREFS_DEVICE_ID = "device_id";
   protected static final String PREFS_FILE = "device_id";
   private static final String TAG = "Utils";
   private static final String TYPE_ANDROID_ID = "1";
   private static final String TYPE_DEVICE_ID = "2";
   private static final String TYPE_RANDOM_UUID = "3";
   private static String deviceType;
   private static long lastClickTime;
   protected static UUID uuid;

   public static void clearAllCache(Context var0) {
      deleteDir(var0.getCacheDir());
      if (Environment.getExternalStorageState().equals("mounted")) {
         deleteDir(var0.getExternalCacheDir());
      }
   }

   public static String covertSize(Context var0, long var1) {
      return Formatter.formatFileSize(var0, var1);
   }

   private static boolean deleteDir(File var0) {
      if (var0 != null && var0.isDirectory()) {
         String[] var2 = var0.list();

         for (int var1 = 0; var1 < var2.length; var1++) {
            if (!deleteDir(new File(var0, var2[var1]))) {
               return false;
            }
         }
      }

      return var0.delete();
   }

   public static String getAppSign(Context var0) {
      try {
         return var0.getPackageManager().getPackageInfo(var0.getPackageName(), 64).signatures[0].toCharsString();
      } catch (NameNotFoundException var1) {
         var1.printStackTrace();
         return "";
      }
   }

   public static int getAppVersionsCode(Context var0, String var1) {
      try {
         return var0.getPackageManager().getPackageInfo(var1, 0).versionCode;
      } catch (NameNotFoundException var3) {
         var3.printStackTrace();
         return 0;
      }
   }

   public static String getClipboardText(Context var0) {
      ClipboardManager var1 = (ClipboardManager)var0.getSystemService("clipboard");
      return var1.hasText() ? var1.getText().toString() : "";
   }

   public static String getDeviceId() {
      try {
         StringBuilder var0 = new StringBuilder();
         var0.append("3883756");
         var0.append(Build.BOARD.length() % 10);
         var0.append(Build.BRAND.length() % 10);
         var0.append(Build.DEVICE.length() % 10);
         var0.append(Build.HARDWARE.length() % 10);
         var0.append(Build.ID.length() % 10);
         var0.append(Build.MODEL.length() % 10);
         var0.append(Build.PRODUCT.length() % 10);
         var0.append(Build.SERIAL.length() % 10);
         String var3 = var0.toString();
         UUID var1 = new UUID((long)var3.hashCode(), (long)Build.SERIAL.hashCode());
         return var1.toString();
      } catch (Exception var2) {
         var2.printStackTrace();
         return "";
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static long getFolderSize(File var0) throws Exception {
      long var2 = 0L;
      long var4 = var2;

      Exception var10000;
      label60: {
         try {
            var0 = var0.listFiles();
         } catch (Exception var12) {
            var10000 = var12;
            boolean var10001 = false;
            break label60;
         }

         int var1 = 0;

         while (true) {
            var4 = var2;
            long var6 = var2;

            try {
               if (var1 >= var0.length) {
                  return var6;
               }
            } catch (Exception var10) {
               var10000 = var10;
               boolean var18 = false;
               break;
            }

            var4 = var2;

            label62: {
               label63: {
                  try {
                     if (!var0[var1].isDirectory()) {
                        break label63;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     boolean var19 = false;
                     break;
                  }

                  var4 = var2;

                  try {
                     var6 = getFolderSize(var0[var1]);
                  } catch (Exception var9) {
                     var10000 = var9;
                     boolean var20 = false;
                     break;
                  }

                  var4 = var6;
                  break label62;
               }

               var4 = var2;

               try {
                  var6 = var0[var1].length();
               } catch (Exception var8) {
                  var10000 = var8;
                  boolean var21 = false;
                  break;
               }

               var4 = var6;
            }

            var2 += var4;
            var1++;
         }
      }

      Exception var14 = var10000;
      var14.printStackTrace();
      return var4;
   }

   public static String getTotalCacheSize(Context var0) throws Exception {
      long var3 = getFolderSize(var0.getCacheDir());
      long var1 = var3;
      if (Environment.getExternalStorageState().equals("mounted")) {
         var1 = var3 + getFolderSize(var0.getExternalCacheDir());
      }

      return covertSize(var0, var1);
   }

   private static void goHuaweiSetting(Context var0) {
      try {
         showActivity(var0, "com.huawei.systemmanager", "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity");
      } catch (Exception var2) {
         showActivity(var0, "com.huawei.systemmanager", "com.huawei.systemmanager.optimize.bootstart.BootStartActivity");
      }
   }

   private static void goLetvSetting(Context var0) {
      showActivity(var0, "com.letv.android.letvsafe", "com.letv.android.letvsafe.AutobootManageActivity");
   }

   private static void goMeizuSetting(Context var0) {
      openAPP(var0, "com.meizu.safe");
   }

   private static void goOPPOSetting(Context var0) {
      try {
         openAPP(var0, "com.coloros.phonemanager");
      } catch (Exception var4) {
         try {
            openAPP(var0, "com.oppo.safe");
         } catch (Exception var3) {
            try {
               openAPP(var0, "com.coloros.oppoguardelf");
            } catch (Exception var2) {
               openAPP(var0, "com.coloros.safecenter");
            }
         }
      }
   }

   private static void goSamsungSetting(Context var0) {
      try {
         openAPP(var0, "com.samsung.android.sm_cn");
      } catch (Exception var2) {
         openAPP(var0, "com.samsung.android.sm");
      }
   }

   private static void goSmartisanSetting(Context var0) {
      openAPP(var0, "com.smartisanos.security");
   }

   private static void goVIVOSetting(Context var0) {
      openAPP(var0, "com.iqoo.secure");
   }

   private static void goXiaomiSetting(Context var0) {
      showActivity(var0, "com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity");
   }

   public static void ignoreBatteryOptimization(Context var0) {
      try {
         Intent var4 = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
         StringBuilder var2 = new StringBuilder();
         var2.append("package:");
         var2.append(var0.getPackageName());
         var4.setData(Uri.parse(var2.toString()));
         var0.startActivity(var4);
      } catch (Exception var3) {
         StringBuilder var1 = new StringBuilder();
         var1.append(var3);
         var1.append("");
         Log.e("Utils", var1.toString());
      }
   }

   public static boolean isFastClick() {
      long var0 = System.currentTimeMillis();
      boolean var2;
      if (var0 - lastClickTime >= 1000L) {
         var2 = true;
      } else {
         var2 = false;
      }

      lastClickTime = var0;
      return var2;
   }

   public static boolean isHuawei() {
      String var1 = Build.BRAND;
      boolean var0 = false;
      if (var1 == null) {
         return false;
      } else {
         if (Build.BRAND.toLowerCase().equals("huawei") || Build.BRAND.toLowerCase().equals("honor")) {
            var0 = true;
         }

         return var0;
      }
   }

   public static boolean isIgnoringBatteryOptimizations(Context var0) {
      try {
         return ((PowerManager)var0.getSystemService("power")).isIgnoringBatteryOptimizations(var0.getPackageName());
      } catch (Exception var2) {
         return false;
      }
   }

   public static boolean isLeTV() {
      boolean var0;
      if (Build.BRAND != null && Build.BRAND.toLowerCase().equals("letv")) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isMeizu() {
      boolean var0;
      if (Build.BRAND != null && Build.BRAND.toLowerCase().equals("meizu")) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isOPPO() {
      boolean var0;
      if (Build.BRAND != null && Build.BRAND.toLowerCase().equals("oppo")) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isSamsung() {
      boolean var0;
      if (Build.BRAND != null && Build.BRAND.toLowerCase().equals("samsung")) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isSmartisan() {
      boolean var0;
      if (Build.BRAND != null && Build.BRAND.toLowerCase().equals("smartisan")) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isVIVO() {
      boolean var0;
      if (Build.BRAND != null && Build.BRAND.toLowerCase().equals("vivo")) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean isXiaomi() {
      boolean var0;
      if (Build.BRAND != null && Build.BRAND.toLowerCase().equals("xiaomi")) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static void openAPP(Context var0, String var1) {
      var0.startActivity(var0.getPackageManager().getLaunchIntentForPackage(var1));
   }

   public static void openBatteryActivity(Context var0) {
      try {
         if (isHuawei()) {
            goHuaweiSetting(var0);
         } else if (isXiaomi()) {
            goXiaomiSetting(var0);
         } else if (isOPPO()) {
            goOPPOSetting(var0);
         } else if (isVIVO()) {
            goVIVOSetting(var0);
         } else if (isMeizu()) {
            goMeizuSetting(var0);
         } else if (isSamsung()) {
            goSamsungSetting(var0);
         } else if (isSmartisan()) {
            goSmartisanSetting(var0);
         } else if (isLeTV()) {
            goLetvSetting(var0);
         } else {
            Intent var3 = new Intent("android.intent.action.MAIN");
            var3.addFlags(268435456);
            var3.addCategory("android.intent.category.LAUNCHER");
            var3.setComponent(ComponentName.unflattenFromString("com.android.settings/.Settings$HighPowerApplicationsActivity"));
            var0.startActivity(var3);
         }
      } catch (Exception var2) {
         StringBuilder var1 = new StringBuilder();
         var1.append(var2);
         var1.append("");
         Log.d("Utils", var1.toString());
      }
   }

   public static boolean openQQ(Context var0, String var1) {
      try {
         StringBuilder var3 = new StringBuilder();
         var3.append("mqqwpa://im/chat?chat_type=wpa&uin=");
         var3.append(var1);
         var3.append("&version=1");
         Intent var2 = new Intent("android.intent.action.VIEW", Uri.parse(var3.toString()));
         var0.startActivity(var2);
         return true;
      } catch (Exception var4) {
         return false;
      }
   }

   public static boolean openQQqun(Context var0, String var1) {
      Intent var2 = new Intent();
      StringBuilder var3 = new StringBuilder();
      var3.append("mqqopensdkapi://bizAgent/qm/qr?url=http%3A%2F%2Fqm.qq.com%2Fcgi-bin%2Fqm%2Fqr%3Ffrom%3Dapp%26p%3Dandroid%26k%3D");
      var3.append(var1);
      var2.setData(Uri.parse(var3.toString()));

      try {
         var0.startActivity(var2);
         return true;
      } catch (Exception var4) {
         return false;
      }
   }

   public static void openUrl(Context var0, String var1) {
      try {
         Intent var2 = new Intent("android.intent.action.VIEW", Uri.parse(var1));
         var0.startActivity(var2);
      } catch (Exception var4) {
         var4.printStackTrace();
         StringBuilder var3 = new StringBuilder();
         var3.append(var4);
         var3.append("");
         LogUtil.D("Utils.openUrl", var3.toString());
         if (var1.length() == 0) {
            Toast.makeText(var0, "打开网址失败", 0).show();
         } else {
            Toast.makeText(var0, "打开网址失败,已复制链接", 0).show();
            setClipboardText(var0, var1);
         }
      }
   }

   public static boolean outPutTextFile(String var0, String var1, String var2) {
      try {
         FileOutputStream var3 = new FileOutputStream(var0);
         var3.write(var1.getBytes(var2));
         var3.close();
         return true;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public static void putTextIntoClip(Context var0, String var1) {
      ((ClipboardManager)var0.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("HSFAppDemoClip", var1));
   }

   public static String secToTime(int var0) {
      if (var0 <= 0) {
         return "00:00";
      } else {
         int var2 = var0 / 60;
         String var5;
         if (var2 < 60) {
            StringBuilder var3 = new StringBuilder();
            var3.append(unitFormat(var2));
            var3.append(":");
            var3.append(unitFormat(var0 % 60));
            var5 = var3.toString();
         } else {
            int var1 = var2 / 60;
            if (var1 > 99) {
               return "99:59:59";
            }

            var2 %= 60;
            StringBuilder var6 = new StringBuilder();
            var6.append(unitFormat(var1));
            var6.append(":");
            var6.append(unitFormat(var2));
            var6.append(":");
            var6.append(unitFormat(var0 - var1 * 3600 - var2 * 60));
            var5 = var6.toString();
         }

         return var5;
      }
   }

   public static void setClipboardText(Context var0, String var1) {
      ((ClipboardManager)var0.getSystemService("clipboard")).setText(var1);
   }

   public static void shareMsg(Context var0, String var1, String var2, String var3, String var4) {
      Intent var5 = new Intent("android.intent.action.SEND");
      if (var4 != null && !var4.equals("")) {
         File var6 = new File(var4);
         if (var6.exists() && var6.isFile()) {
            var5.setType("image/jpg");
            var5.putExtra("android.intent.extra.STREAM", Uri.fromFile(var6));
         }
      } else {
         var5.setType("text/plain");
      }

      var5.putExtra("android.intent.extra.SUBJECT", var2);
      var5.putExtra("android.intent.extra.TEXT", var3);
      var5.setFlags(268435456);
      var0.startActivity(Intent.createChooser(var5, var1));
   }

   public static void showActivity(Context var0, String var1, String var2) {
      Intent var3 = new Intent();
      var3.setComponent(new ComponentName(var1, var2));
      var3.addFlags(268435456);
      var0.startActivity(var3);
   }

   public static String unitFormat(int var0) {
      String var2;
      if (var0 >= 0 && var0 < 10) {
         StringBuilder var3 = new StringBuilder();
         var3.append("0");
         var3.append(Integer.toString(var0));
         var2 = var3.toString();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("");
         var1.append(var0);
         var2 = var1.toString();
      }

      return var2;
   }
}
