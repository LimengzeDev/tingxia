package com.listendown.music.utils;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.nmmedit.protect.NativeUtil;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.UUID;

public class Utils {
   private static final int MIN_CLICK_DELAY_TIME = 1000;
   private static final int MIN_CLICK_DELAY_TIME3s = 3000;
   protected static final String PREFS_DEVICE_ID = "device_id";
   protected static final String PREFS_FILE = "device_id";
   private static final String TAG = "Utils";
   private static final String TYPE_ANDROID_ID = "1";
   private static final String TYPE_DEVICE_ID = "2";
   private static final String TYPE_RANDOM_UUID = "3";
   private static String deviceType;
   private static long lastClickTime;
   protected static UUID uuid;

   static {
      NativeUtil.classes2Init0(392);
   }

   public static native void CallUp(Context var0, String var1);

   public static native boolean String2Boolean(String var0);

   public static native String boolean2String(boolean var0);

   public static native void clearAllCache(Context var0);

   public static native String covertSize(Context var0, long var1);

   private static native boolean deleteDir(File var0);

   public static native int dp(int var0);

   public static native float dp2px(float var0);

   public static native String getAppSign();

   public static native int getAppVersionsCode(Context var0, String var1);

   public static native String getAppVersionsName(Context var0, String var1);

   public static native long getAudioFileVoiceTime(String var0);

   public static native String getClipboardText(Context var0);

   public static native String getClipboardText2(Context var0);

   public static native String getDataColumn(Context var0, Uri var1, String var2, String[] var3);

   public static native String getDeviceId();

   public static native String getFileName(String var0);

   public static native long getFolderSize(File var0) throws Exception;

   public static native int getNum(int var0, int var1);

   public static native String getPath(Context var0, Uri var1);

   public static native String getRealPathFromUri(Context var0, Uri var1);

   private static native String getRealPathFromUriAboveApi19(Context var0, Uri var1);

   private static native String getRealPathFromUriBelowAPI19(Context var0, Uri var1);

   public static native int getScreenHigh(Activity var0);

   public static native String getTotalCacheSize(Context var0) throws Exception;

   public static native View getView(Context var0, int var1);

   private static native void goHuaweiSetting(Context var0);

   private static native void goLetvSetting(Context var0);

   private static native void goMeizuSetting(Context var0);

   private static native void goOPPOSetting(Context var0);

   private static native void goSamsungSetting(Context var0);

   private static native void goSmartisanSetting(Context var0);

   private static native void goVIVOSetting(Context var0);

   private static native void goXiaomiSetting(Context var0);

   public static native String hashMapToJson(HashMap<String, String> var0);

   public static native void ignoreBatteryOptimization(Context var0);

   public static native boolean isAppInstalled(Context var0, String var1);

   public static native boolean isChinese(char var0);

   public static native boolean isDownloadsDocument(Uri var0);

   public static native boolean isExternalStorageDocument(Uri var0);

   public static native boolean isFastClick();

   public static native boolean isFastClick3s();

   public static native boolean isHuawei();

   public static native boolean isIgnoringBatteryOptimizations(Context var0);

   public static native boolean isLeTV();

   public static native boolean isMediaDocument(Uri var0);

   public static native boolean isMeizu();

   public static native boolean isOPPO();

   public static native boolean isSamsung();

   public static native boolean isSmartisan();

   public static native boolean isVIVO();

   public static native boolean isXiaomi();

   public static native String md5(String var0);

   public static native void openApp(Context var0, String var1);

   public static native boolean openAppV2(Context var0, String var1);

   public static native void openBatteryActivity(Context var0);

   public static native void openCall(Context var0, String var1);

   public static native void openNotificationUsesPermission();

   public static native boolean openQQ(Context var0, String var1);

   public static native boolean openQQqun(Context var0, String var1);

   public static native void openUrl(Context var0, String var1);

   public static native boolean outAssetsFile(Context var0, String var1, String var2);

   public static native boolean outByteFile(String var0, byte[] var1);

   public static native boolean outPutTextFile(String var0, String var1, String var2);

   public static native void putTextIntoClip(Context var0, String var1);

   public static native void restartApp(Context var0);

   public static native String secToTime(int var0);

   public static native String secToTime2(int var0);

   public static native void setClipboardText(Context var0, String var1);

   public static native void shareMsg(Context var0, String var1, String var2, String var3, String var4);

   public static native void showActivity(Context var0, String var1);

   public static native void showActivity(Context var0, String var1, String var2);

   public static native String toHex(long var0);

   public static native String unitFormat(int var0);

   public static native void updateSystemPhoto(Context var0, String var1);

   private static native boolean writeStreamToFile(InputStream var0, File var1) throws Throwable;
}
