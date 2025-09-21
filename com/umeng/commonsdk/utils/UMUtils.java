package com.umeng.commonsdk.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.c;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.MLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.khronos.opengles.GL10;

public class UMUtils {
   public static final int DEFAULT_TIMEZONE = 8;
   private static final String KEY_APP_KEY = "appkey";
   private static final String KEY_CHANNEL = "channel";
   private static final String KEY_LAST_APP_KEY = "last_appkey";
   private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
   private static final String KEY_SESSION_ID = "session_id";
   private static final String KEY_SHARED_PREFERENCES_NAME = "umeng_common_config";
   public static final String MOBILE_NETWORK = "2G/3G";
   private static final String SD_PERMISSION = "android.permission.WRITE_EXTERNAL_STORAGE";
   private static final String SP_FILE_NAME = "um_session_id";
   private static final String TAG = "UMUtils";
   public static final String UNKNOW = "";
   public static String VALUE_ABTEST_VERSION = "";
   public static String VALUE_ANALYTICS_VERSION = "";
   public static String VALUE_APM_VERSION = "";
   public static String VALUE_ASMS_VERSION = "";
   public static String VALUE_GAME_VERSION = "";
   public static String VALUE_LINK_VERSION = "";
   public static String VALUE_PUSH_VERSION = "";
   public static String VALUE_REC_VERSION_NAME = "";
   public static String VALUE_SHARE_VERSION = "";
   public static String VALUE_SMS_VERSION = "";
   public static String VALUE_VERIFY_VERSION = "";
   public static String VALUE_VISUAL_VERSION = "";
   public static final String WIFI = "Wi-Fi";
   private static final Pattern pattern = Pattern.compile("UTDID\">([^<]+)");
   private static Object spLock = new Object();

   public static String MD5(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 06
      // 04: aconst_null
      // 05: areturn
      // 06: aload 0
      // 07: invokevirtual java/lang/String.getBytes ()[B
      // 0a: astore 3
      // 0b: ldc "MD5"
      // 0d: invokestatic java/security/MessageDigest.getInstance (Ljava/lang/String;)Ljava/security/MessageDigest;
      // 10: astore 2
      // 11: aload 2
      // 12: invokevirtual java/security/MessageDigest.reset ()V
      // 15: aload 2
      // 16: aload 3
      // 17: invokevirtual java/security/MessageDigest.update ([B)V
      // 1a: aload 2
      // 1b: invokevirtual java/security/MessageDigest.digest ()[B
      // 1e: astore 3
      // 1f: new java/lang/StringBuffer
      // 22: astore 2
      // 23: aload 2
      // 24: invokespecial java/lang/StringBuffer.<init> ()V
      // 27: bipush 0
      // 28: istore 1
      // 29: iload 1
      // 2a: aload 3
      // 2b: arraylength
      // 2c: if_icmpge 4c
      // 2f: aload 2
      // 30: ldc "%02X"
      // 32: bipush 1
      // 33: anewarray 4
      // 36: dup
      // 37: bipush 0
      // 38: aload 3
      // 39: iload 1
      // 3a: baload
      // 3b: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 3e: aastore
      // 3f: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 42: invokevirtual java/lang/StringBuffer.append (Ljava/lang/String;)Ljava/lang/StringBuffer;
      // 45: pop
      // 46: iinc 1 1
      // 49: goto 29
      // 4c: aload 2
      // 4d: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
      // 50: astore 2
      // 51: aload 2
      // 52: areturn
      // 53: astore 0
      // 54: goto 63
      // 57: astore 2
      // 58: aload 0
      // 59: ldc "[^[a-z][A-Z][0-9][.][_]]"
      // 5b: ldc ""
      // 5d: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 60: astore 0
      // 61: aload 0
      // 62: areturn
      // 63: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 66: ifeq 88
      // 69: new java/lang/StringBuilder
      // 6c: dup
      // 6d: invokespecial java/lang/StringBuilder.<init> ()V
      // 70: astore 2
      // 71: aload 2
      // 72: ldc "MD5 e is "
      // 74: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 77: pop
      // 78: aload 2
      // 79: aload 0
      // 7a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7d: pop
      // 7e: ldc "UMUtils"
      // 80: aload 2
      // 81: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 84: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 87: pop
      // 88: aconst_null
      // 89: areturn
      // 8a: astore 0
      // 8b: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 8e: ifeq b0
      // 91: new java/lang/StringBuilder
      // 94: dup
      // 95: invokespecial java/lang/StringBuilder.<init> ()V
      // 98: astore 2
      // 99: aload 2
      // 9a: ldc "MD5 e is "
      // 9c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 9f: pop
      // a0: aload 2
      // a1: aload 0
      // a2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // a5: pop
      // a6: ldc "UMUtils"
      // a8: aload 2
      // a9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // ac: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // af: pop
      // b0: aconst_null
      // b1: areturn
   }

   private static String byte2HexFormatted(byte[] var0) {
      StringBuilder var5 = new StringBuilder(var0.length * 2);

      for (int var1 = 0; var1 < var0.length; var1++) {
         String var4 = Integer.toHexString(var0[var1]);
         int var2 = var4.length();
         String var3 = var4;
         if (var2 == 1) {
            StringBuilder var6 = new StringBuilder();
            var6.append("0");
            var6.append(var4);
            var3 = var6.toString();
         }

         var4 = var3;
         if (var2 > 2) {
            var4 = var3.substring(var2 - 2, var2);
         }

         var5.append(var4.toUpperCase());
         if (var1 < var0.length - 1) {
            var5.append(':');
         }
      }

      return var5.toString();
   }

   private static String bytes2Hex(byte[] var0) {
      String var2 = "";

      for (int var1 = 0; var1 < var0.length; var1++) {
         String var4 = Integer.toHexString(var0[var1] & 255);
         String var3 = var2;
         if (var4.length() == 1) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var2);
            var6.append("0");
            var3 = var6.toString();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var3);
         var5.append(var4);
         var2 = var5.toString();
      }

      return var2;
   }

   public static boolean checkAndroidManifest(Context var0, String var1) {
      try {
         ComponentName var2 = new ComponentName(var0.getApplicationContext().getPackageName(), var1);
         var0.getApplicationContext().getPackageManager().getActivityInfo(var2, 0);
         return true;
      } catch (NameNotFoundException var3) {
         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean checkIntentFilterData(Context var0, String var1) {
      Iterator var13;
      try {
         Intent var4 = new Intent();
         var4.setAction("android.intent.action.VIEW");
         var4.addCategory("android.intent.category.DEFAULT");
         var4.addCategory("android.intent.category.BROWSABLE");
         StringBuilder var3 = new StringBuilder();
         var3.append("tencent");
         var3.append(var1);
         var3.append(":");
         var4.setData(Uri.parse(var3.toString()));
         List var11 = var0.getApplicationContext().getPackageManager().queryIntentActivities(var4, 64);
         if (var11.size() <= 0) {
            return false;
         }

         var13 = var11.iterator();
      } catch (Throwable var10) {
         boolean var10001 = false;
         return false;
      }

      boolean var2;
      label75:
      do {
         try {
            while (var13.hasNext()) {
               ResolveInfo var12 = (ResolveInfo)var13.next();
               if (var12.activityInfo != null) {
                  var2 = var12.activityInfo.packageName.equals(var0.getApplicationContext().getPackageName());
                  continue label75;
               }
            }

            return false;
         } catch (Throwable var9) {
            boolean var14 = false;
            return false;
         }
      } while (!var2);

      return true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean checkMetaData(Context var0, String var1) {
      PackageManager var2 = var0.getApplicationContext().getPackageManager();

      try {
         var5 = var2.getApplicationInfo(var0.getApplicationContext().getPackageName(), 128);
      } catch (NameNotFoundException var4) {
         boolean var10001 = false;
         return false;
      }

      if (var5 != null) {
         try {
            var6 = var5.metaData.get(var1);
         } catch (NameNotFoundException var3) {
            boolean var7 = false;
            return false;
         }

         if (var6 != null) {
            return true;
         }
      }

      return false;
   }

   public static boolean checkPath(String var0) {
      try {
         var2 = Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         return false;
      }

      return var2 != null;
   }

   public static boolean checkPermission(Context var0, String var1) {
      boolean var3 = false;
      if (var0 == null) {
         return false;
      } else {
         if (VERSION.SDK_INT >= 23) {
            int var2;
            try {
               var2 = (Integer)Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(var0, var1);
            } catch (Exception var4) {
               UMCrashManager.reportCrash(var0, var4);
               return var3;
            }

            if (var2 != 0) {
               return var3;
            }
         } else if (var0.getPackageManager().checkPermission(var1, var0.getPackageName()) != 0) {
            return var3;
         }

         return true;
      }
   }

   public static boolean checkResource(Context var0, String var1, String var2) {
      boolean var4 = false;

      int var3;
      try {
         var3 = var0.getApplicationContext().getResources().getIdentifier(var1, var2, var0.getApplicationContext().getPackageName());
      } finally {
         return var4;
      }

      if (var3 > 0) {
         var4 = true;
      }

      return var4;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String encryptBySHA1(String var0) {
      Exception var1;
      try {
         label46: {
            try {
               var11 = var0.getBytes();
            } catch (Exception var6) {
               var1 = var6;
               break label46;
            }

            try {
               MessageDigest var10 = MessageDigest.getInstance("SHA1");
               var10.update(var11);
               return bytes2Hex(var10.digest());
            } catch (Exception var5) {
               return null;
            }
         }
      } catch (Throwable var7) {
         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var8 = new StringBuilder();
            var8.append("encrypt by SHA1 e is ");
            var8.append(var7);
            Log.e("UMUtils", var8.toString());
         }

         return null;
      }

      if (AnalyticsConstants.UM_DEBUG) {
         StringBuilder var9 = new StringBuilder();
         var9.append("encrypt by SHA1 e is ");
         var9.append(var1);
         Log.e("UMUtils", var9.toString());
      }

      return null;
   }

   public static String genId() {
      return "1234567890";
   }

   public static String[] getActiveUser(Context var0) {
      return c.a(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getApmFlag() {
      String var1 = "";

      Class var3;
      try {
         var3 = getClass("com.umeng.umcrash.UMCrash");
      } catch (Throwable var15) {
         boolean var10001 = false;
         return var1;
      }

      if (var3 == null) {
         return var1;
      } else {
         Method var2;
         try {
            var2 = var3.getDeclaredMethod("getUMAPMFlag");
         } catch (Throwable var14) {
            boolean var16 = false;
            return var1;
         }

         if (var2 == null) {
            return var1;
         } else {
            try {
               var2.setAccessible(true);
               return (String)var2.invoke(var3);
            } catch (Throwable var13) {
               boolean var17 = false;
               return var1;
            }
         }
      }
   }

   public static String getAppHashKey(Context var0) {
      return DeviceConfig.getAppHashKey(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppMD5Signature(Context var0) {
      String var1 = "";

      try {
         var15 = DeviceConfig.getAppMD5Signature(var0);
      } catch (Throwable var14) {
         boolean var10001 = false;
         return var1;
      }

      var1 = var15;

      String var2;
      try {
         if (TextUtils.isEmpty(var15)) {
            return var1;
         }

         var2 = var15.replace(":", "");
      } finally {
         return var15;
      }

      try {
         return var2.toLowerCase();
      } catch (Throwable var12) {
         boolean var18 = false;
         return var2;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppName(Context var0) {
      Object var1 = null;
      if (var0 == null) {
         return null;
      } else {
         Exception var9;
         try {
            try {
               return var0.getPackageManager().getPackageInfo(var0.getPackageName(), 0).applicationInfo.loadLabel(var0.getPackageManager()).toString();
            } catch (Exception var6) {
               var9 = var6;
            }
         } catch (Throwable var7) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var2 = new StringBuilder();
               var2.append("get app name e is ");
               var2.append(var7);
               Log.e("UMUtils", var2.toString());
            }

            UMCrashManager.reportCrash(var0, var7);
            return (String)var1;
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var3 = new StringBuilder();
            var3.append("get app name e is ");
            var3.append(var9);
            Log.e("UMUtils", var3.toString());
         }

         UMCrashManager.reportCrash(var0, var9);
         return (String)var1;
      }
   }

   public static String getAppSHA1Key(Context var0) {
      return DeviceConfig.getAppSHA1Key(var0);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppVersinoCode(Context var0, String var1) {
      if (var0 != null && var1 != null) {
         try {
            try {
               int var2 = var0.getPackageManager().getPackageInfo(var1, 0).versionCode;
               return String.valueOf(var2);
            } catch (Exception var5) {
               var9 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var8 = new StringBuilder();
               var8.append("get app version code e is ");
               var8.append(var6);
               Log.e("UMUtils", var8.toString());
            }

            return "";
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var7 = new StringBuilder();
            var7.append("get app version code e is ");
            var7.append(var9);
            Log.e("UMUtils", var7.toString());
         }

         return "";
      } else {
         return "";
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppVersionCode(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         Exception var8;
         try {
            try {
               int var1 = var0.getPackageManager().getPackageInfo(var0.getPackageName(), 0).versionCode;
               return String.valueOf(var1);
            } catch (Exception var5) {
               var8 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var2 = new StringBuilder();
               var2.append("get app version code e is ");
               var2.append(var6);
               Log.e("UMUtils", var2.toString());
            }

            return "";
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var7 = new StringBuilder();
            var7.append("get app version code e is ");
            var7.append(var8);
            Log.e("UMUtils", var7.toString());
         }

         return "";
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppVersionName(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         try {
            try {
               return var0.getPackageManager().getPackageInfo(var0.getPackageName(), 0).versionName;
            } catch (NameNotFoundException var4) {
               var6 = var4;
            }
         } catch (Throwable var5) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var1 = new StringBuilder();
               var1.append("get app version name e is ");
               var1.append(var5);
               Log.e("UMUtils", var1.toString());
            }

            return "";
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var7 = new StringBuilder();
            var7.append("get app version name e is ");
            var7.append(var6);
            Log.e("UMUtils", var7.toString());
         }

         return "";
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppVersionName(Context var0, String var1) {
      if (var0 != null && var1 != null) {
         try {
            try {
               return var0.getPackageManager().getPackageInfo(var1, 0).versionName;
            } catch (NameNotFoundException var5) {
               var7 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var2 = new StringBuilder();
               var2.append("get app version name e is ");
               var2.append(var6);
               Log.e("UMUtils", var2.toString());
            }

            UMCrashManager.reportCrash(var0, var6);
            return "";
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var8 = new StringBuilder();
            var8.append("get app version name e is ");
            var8.append(var7);
            Log.e("UMUtils", var8.toString());
         }

         UMCrashManager.reportCrash(var0, var7);
      }

      return "";
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppkey(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         Exception var7;
         try {
            try {
               if (!TextUtils.isEmpty(UMConfigure.sAppkey)) {
                  return UMConfigure.sAppkey;
               }

               return getMultiProcessSP(var0, "appkey");
            } catch (Exception var5) {
               var7 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var2 = new StringBuilder();
               var2.append("get app key e is ");
               var2.append(var6);
               Log.e("UMUtils", var2.toString());
            }

            UMCrashManager.reportCrash(var0, var6);
            return null;
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var1 = new StringBuilder();
            var1.append("get app key e is ");
            var1.append(var7);
            Log.e("UMUtils", var1.toString());
         }

         UMCrashManager.reportCrash(var0, var7);
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppkeyByXML(Context var0) {
      try {
         var21 = var0.getPackageManager().getApplicationInfo(var0.getPackageName(), 128);
      } catch (Throwable var20) {
         boolean var10001 = false;
         return null;
      }

      if (var21 != null) {
         try {
            var22 = var21.metaData.getString("UMENG_APPKEY");
         } catch (Throwable var19) {
            boolean var23 = false;
            return null;
         }

         if (var22 != null) {
            try {
               return var22.trim();
            } catch (Throwable var17) {
               boolean var24 = false;
               return null;
            }
         } else {
            try {
               if (AnalyticsConstants.UM_DEBUG) {
                  MLog.i("MobclickAgent", "Could not read UMENG_APPKEY meta-data from AndroidManifest.xml.");
               }
            } catch (Throwable var18) {
               boolean var25 = false;
               return null;
            }
         }
      }

      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Properties getBuildProp() {
      Properties var3 = new Properties();
      Object var2 = null;
      FileInputStream var1 = null;

      FileInputStream var0;
      label132: {
         label137: {
            label124: {
               label123: {
                  try {
                     File var4 = new File(Environment.getRootDirectory(), "build.prop");
                     var0 = new FileInputStream(var4);
                     break label123;
                  } catch (IOException var24) {
                  } finally {
                     break label137;
                  }

                  var0 = (FileInputStream)var2;
                  break label124;
               }

               try {
                  try {
                     var3.load(var0);
                     break label132;
                  } catch (IOException var22) {
                  }
               } catch (Throwable var23) {
                  var1 = var0;
                  break label137;
               }
            }

            if (var0 != null) {
               try {
                  var0.close();
               } catch (IOException var20) {
                  boolean var10001 = false;
               }

               return var3;
            }

            return var3;
         }

         if (var1 != null) {
            try {
               var1.close();
            } catch (IOException var19) {
            }
         }

         throw var0;
      }

      try {
         var0.close();
      } catch (IOException var21) {
         boolean var26 = false;
      }

      return var3;
   }

   public static String getCPU() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 3
      // 002: aconst_null
      // 003: astore 2
      // 004: aload 3
      // 005: astore 0
      // 006: new java/io/FileReader
      // 009: astore 4
      // 00b: aload 3
      // 00c: astore 0
      // 00d: aload 4
      // 00f: ldc_w "/proc/cpuinfo"
      // 012: invokespecial java/io/FileReader.<init> (Ljava/lang/String;)V
      // 015: aload 2
      // 016: astore 1
      // 017: aload 3
      // 018: astore 0
      // 019: new java/io/BufferedReader
      // 01c: astore 5
      // 01e: aload 2
      // 01f: astore 1
      // 020: aload 3
      // 021: astore 0
      // 022: aload 5
      // 024: aload 4
      // 026: sipush 1024
      // 029: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;I)V
      // 02c: aload 2
      // 02d: astore 1
      // 02e: aload 3
      // 02f: astore 0
      // 030: aload 5
      // 032: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 035: astore 2
      // 036: aload 2
      // 037: astore 1
      // 038: aload 2
      // 039: astore 0
      // 03a: aload 5
      // 03c: invokevirtual java/io/BufferedReader.close ()V
      // 03f: aload 2
      // 040: astore 1
      // 041: aload 2
      // 042: astore 0
      // 043: aload 4
      // 045: invokevirtual java/io/FileReader.close ()V
      // 048: goto 0b8
      // 04b: astore 3
      // 04c: aload 1
      // 04d: astore 0
      // 04e: aload 1
      // 04f: astore 2
      // 050: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 053: ifeq 0b8
      // 056: aload 1
      // 057: astore 0
      // 058: new java/lang/StringBuilder
      // 05b: astore 2
      // 05c: aload 1
      // 05d: astore 0
      // 05e: aload 2
      // 05f: invokespecial java/lang/StringBuilder.<init> ()V
      // 062: aload 1
      // 063: astore 0
      // 064: aload 2
      // 065: ldc_w "Could not read from file /proc/cpuinfo, e is "
      // 068: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 06b: pop
      // 06c: aload 1
      // 06d: astore 0
      // 06e: aload 2
      // 06f: aload 3
      // 070: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 073: pop
      // 074: aload 1
      // 075: astore 0
      // 076: ldc "UMUtils"
      // 078: aload 2
      // 079: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 07c: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 07f: pop
      // 080: aload 1
      // 081: astore 2
      // 082: goto 0b8
      // 085: astore 0
      // 086: goto 0d1
      // 089: astore 1
      // 08a: goto 0fa
      // 08d: astore 1
      // 08e: aload 0
      // 08f: astore 2
      // 090: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 093: ifeq 0b8
      // 096: new java/lang/StringBuilder
      // 099: astore 2
      // 09a: aload 2
      // 09b: invokespecial java/lang/StringBuilder.<init> ()V
      // 09e: aload 2
      // 09f: ldc_w "Could not read from file /proc/cpuinfo, e is "
      // 0a2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a5: pop
      // 0a6: aload 2
      // 0a7: aload 1
      // 0a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0ab: pop
      // 0ac: ldc "UMUtils"
      // 0ae: aload 2
      // 0af: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0b2: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 0b5: pop
      // 0b6: aload 0
      // 0b7: astore 2
      // 0b8: aload 2
      // 0b9: ifnull 0ce
      // 0bc: aload 2
      // 0bd: aload 2
      // 0be: bipush 58
      // 0c0: invokevirtual java/lang/String.indexOf (I)I
      // 0c3: bipush 1
      // 0c4: iadd
      // 0c5: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 0c8: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 0cb: astore 0
      // 0cc: aload 0
      // 0cd: areturn
      // 0ce: ldc ""
      // 0d0: areturn
      // 0d1: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 0d4: ifeq 0f7
      // 0d7: new java/lang/StringBuilder
      // 0da: dup
      // 0db: invokespecial java/lang/StringBuilder.<init> ()V
      // 0de: astore 1
      // 0df: aload 1
      // 0e0: ldc_w "get cpu e is "
      // 0e3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e6: pop
      // 0e7: aload 1
      // 0e8: aload 0
      // 0e9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0ec: pop
      // 0ed: ldc "UMUtils"
      // 0ef: aload 1
      // 0f0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0f3: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 0f6: pop
      // 0f7: ldc ""
      // 0f9: areturn
      // 0fa: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 0fd: ifeq 120
      // 100: new java/lang/StringBuilder
      // 103: dup
      // 104: invokespecial java/lang/StringBuilder.<init> ()V
      // 107: astore 0
      // 108: aload 0
      // 109: ldc_w "get cpu e is "
      // 10c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10f: pop
      // 110: aload 0
      // 111: aload 1
      // 112: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 115: pop
      // 116: ldc "UMUtils"
      // 118: aload 0
      // 119: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 11c: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 11f: pop
      // 120: ldc ""
      // 122: areturn
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getChannel(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         Exception var7;
         try {
            try {
               if (!TextUtils.isEmpty(UMConfigure.sChannel)) {
                  return UMConfigure.sChannel;
               }

               return getMultiProcessSP(var0, "channel");
            } catch (Exception var5) {
               var7 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var2 = new StringBuilder();
               var2.append("get channel e is ");
               var2.append(var6);
               Log.e("UMUtils", var2.toString());
            }

            UMCrashManager.reportCrash(var0, var6);
            return null;
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var1 = new StringBuilder();
            var1.append("get channel e is ");
            var1.append(var7);
            Log.e("UMUtils", var1.toString());
         }

         UMCrashManager.reportCrash(var0, var7);
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getChannelByXML(Context var0) {
      try {
         var31 = var0.getPackageManager().getApplicationInfo(var0.getPackageName(), 128);
      } catch (Throwable var30) {
         boolean var10001 = false;
         return null;
      }

      if (var31 != null) {
         try {
            if (var31.metaData == null) {
               return null;
            }

            var32 = var31.metaData.get("UMENG_CHANNEL");
         } catch (Throwable var29) {
            boolean var34 = false;
            return null;
         }

         if (var32 != null) {
            try {
               var33 = var32.toString();
            } catch (Throwable var28) {
               boolean var35 = false;
               return null;
            }

            if (var33 != null) {
               try {
                  return var33.trim();
               } catch (Throwable var26) {
                  boolean var36 = false;
                  return null;
               }
            } else {
               try {
                  if (AnalyticsConstants.UM_DEBUG) {
                     MLog.i("MobclickAgent", "Could not read UMENG_CHANNEL meta-data from AndroidManifest.xml.");
                  }
               } catch (Throwable var27) {
                  boolean var37 = false;
                  return null;
               }
            }
         }
      }

      return null;
   }

   private static Class<?> getClass(String var0) {
      try {
         var3 = Class.forName(var0);
      } finally {
         ;
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getDeviceToken(Context var0) {
      Object var2 = null;
      String var1 = (String)var2;
      if (var0 != null) {
         Context var4 = var0.getApplicationContext();

         label303: {
            try {
               var47 = Class.forName("com.umeng.message.MessageSharedPrefs");
            } catch (Throwable var46) {
               boolean var10001 = false;
               break label303;
            }

            if (var47 == null) {
               return (String)var2;
            }

            Method var3;
            try {
               var3 = var47.getMethod("getInstance", Context.class);
            } catch (Throwable var45) {
               boolean var51 = false;
               break label303;
            }

            if (var3 == null) {
               return (String)var2;
            }

            try {
               var50 = var3.invoke(var47, var4);
            } catch (Throwable var44) {
               boolean var52 = false;
               break label303;
            }

            if (var50 == null) {
               return (String)var2;
            }

            try {
               var48 = var47.getMethod("getDeviceToken");
            } catch (Throwable var43) {
               boolean var53 = false;
               break label303;
            }

            if (var48 == null) {
               return (String)var2;
            }

            try {
               var49 = var48.invoke(var50);
            } catch (Throwable var42) {
               boolean var54 = false;
               break label303;
            }

            if (var49 == null) {
               return (String)var2;
            }

            var1 = (String)var2;

            label277:
            try {
               if (var49 instanceof String) {
                  var1 = (String)var49;
               }

               return var1;
            } catch (Throwable var41) {
               boolean var55 = false;
               break label277;
            }
         }

         var1 = (String)var2;
      }

      return var1;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getDeviceType(Context var0) {
      String var2 = "Phone";
      if (var0 == null) {
         return "Phone";
      } else {
         boolean var1;
         label66: {
            label65: {
               label70: {
                  try {
                     try {
                        if ((var0.getResources().getConfiguration().screenLayout & 15) >= 3) {
                           break label65;
                        }
                        break label70;
                     } catch (Exception var6) {
                        var10 = var6;
                     }
                  } catch (Throwable var7) {
                     if (AnalyticsConstants.UM_DEBUG) {
                        StringBuilder var9 = new StringBuilder();
                        var9.append("get device type e is ");
                        var9.append(var7);
                        Log.e("UMUtils", var9.toString());
                     }

                     UMCrashManager.reportCrash(var0, var7);
                     return null;
                  }

                  if (AnalyticsConstants.UM_DEBUG) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("get device type e is ");
                     var3.append(var10);
                     Log.e("UMUtils", var3.toString());
                  }

                  UMCrashManager.reportCrash(var0, var10);
                  return null;
               }

               var1 = false;
               break label66;
            }

            var1 = true;
         }

         String var8 = var2;
         if (var1) {
            var8 = "Tablet";
         }

         return var8;
      }
   }

   public static String getDisplayResolution(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 07
      // 04: ldc ""
      // 06: areturn
      // 07: new android/util/DisplayMetrics
      // 0a: astore 3
      // 0b: aload 3
      // 0c: invokespecial android/util/DisplayMetrics.<init> ()V
      // 0f: aload 0
      // 10: ldc_w "window"
      // 13: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 16: checkcast android/view/WindowManager
      // 19: astore 4
      // 1b: aload 4
      // 1d: ifnonnull 23
      // 20: ldc ""
      // 22: areturn
      // 23: aload 4
      // 25: invokeinterface android/view/WindowManager.getDefaultDisplay ()Landroid/view/Display; 1
      // 2a: aload 3
      // 2b: invokevirtual android/view/Display.getMetrics (Landroid/util/DisplayMetrics;)V
      // 2e: aload 3
      // 2f: getfield android/util/DisplayMetrics.widthPixels I
      // 32: istore 2
      // 33: aload 3
      // 34: getfield android/util/DisplayMetrics.heightPixels I
      // 37: istore 1
      // 38: new java/lang/StringBuilder
      // 3b: astore 3
      // 3c: aload 3
      // 3d: invokespecial java/lang/StringBuilder.<init> ()V
      // 40: aload 3
      // 41: iload 1
      // 42: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 45: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 48: pop
      // 49: aload 3
      // 4a: ldc_w "*"
      // 4d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 50: pop
      // 51: aload 3
      // 52: iload 2
      // 53: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 56: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 59: pop
      // 5a: aload 3
      // 5b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5e: astore 3
      // 5f: aload 3
      // 60: areturn
      // 61: astore 4
      // 63: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 66: ifeq 8a
      // 69: new java/lang/StringBuilder
      // 6c: dup
      // 6d: invokespecial java/lang/StringBuilder.<init> ()V
      // 70: astore 3
      // 71: aload 3
      // 72: ldc_w "get display resolution e is "
      // 75: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 78: pop
      // 79: aload 3
      // 7a: aload 4
      // 7c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7f: pop
      // 80: ldc "UMUtils"
      // 82: aload 3
      // 83: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 86: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 89: pop
      // 8a: aload 0
      // 8b: aload 4
      // 8d: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 90: ldc ""
      // 92: areturn
      // 93: astore 3
      // 94: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 97: ifeq be
      // 9a: new java/lang/StringBuilder
      // 9d: dup
      // 9e: invokespecial java/lang/StringBuilder.<init> ()V
      // a1: astore 4
      // a3: aload 4
      // a5: ldc_w "get display resolution e is "
      // a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // ab: pop
      // ac: aload 4
      // ae: aload 3
      // af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // b2: pop
      // b3: ldc "UMUtils"
      // b5: aload 4
      // b7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // ba: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // bd: pop
      // be: aload 0
      // bf: aload 3
      // c0: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // c3: ldc ""
      // c5: areturn
   }

   public static String getFileMD5(File param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: sipush 1024
      // 03: newarray 8
      // 05: astore 4
      // 07: aload 0
      // 08: invokevirtual java/io/File.isFile ()Z
      // 0b: ifne 11
      // 0e: ldc ""
      // 10: areturn
      // 11: ldc "MD5"
      // 13: invokestatic java/security/MessageDigest.getInstance (Ljava/lang/String;)Ljava/security/MessageDigest;
      // 16: astore 2
      // 17: new java/io/FileInputStream
      // 1a: astore 3
      // 1b: aload 3
      // 1c: aload 0
      // 1d: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 20: aload 3
      // 21: aload 4
      // 23: bipush 0
      // 24: sipush 1024
      // 27: invokevirtual java/io/FileInputStream.read ([BII)I
      // 2a: istore 1
      // 2b: iload 1
      // 2c: bipush -1
      // 2d: if_icmpeq 3b
      // 30: aload 2
      // 31: aload 4
      // 33: bipush 0
      // 34: iload 1
      // 35: invokevirtual java/security/MessageDigest.update ([BII)V
      // 38: goto 20
      // 3b: aload 3
      // 3c: invokevirtual java/io/FileInputStream.close ()V
      // 3f: new java/math/BigInteger
      // 42: astore 0
      // 43: aload 0
      // 44: bipush 1
      // 45: aload 2
      // 46: invokevirtual java/security/MessageDigest.digest ()[B
      // 49: invokespecial java/math/BigInteger.<init> (I[B)V
      // 4c: ldc_w "%1$032x"
      // 4f: bipush 1
      // 50: anewarray 4
      // 53: dup
      // 54: bipush 0
      // 55: aload 0
      // 56: aastore
      // 57: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 5a: astore 0
      // 5b: aload 0
      // 5c: areturn
      // 5d: astore 0
      // 5e: aconst_null
      // 5f: areturn
      // 60: astore 0
      // 61: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 64: ifeq 87
      // 67: new java/lang/StringBuilder
      // 6a: dup
      // 6b: invokespecial java/lang/StringBuilder.<init> ()V
      // 6e: astore 2
      // 6f: aload 2
      // 70: ldc_w "get file MD5 e is "
      // 73: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 76: pop
      // 77: aload 2
      // 78: aload 0
      // 79: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7c: pop
      // 7d: ldc "UMUtils"
      // 7f: aload 2
      // 80: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 83: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 86: pop
      // 87: aconst_null
      // 88: areturn
      // 89: astore 2
      // 8a: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 8d: ifeq b0
      // 90: new java/lang/StringBuilder
      // 93: dup
      // 94: invokespecial java/lang/StringBuilder.<init> ()V
      // 97: astore 0
      // 98: aload 0
      // 99: ldc_w "get file MD5 e is "
      // 9c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 9f: pop
      // a0: aload 0
      // a1: aload 2
      // a2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // a5: pop
      // a6: ldc "UMUtils"
      // a8: aload 0
      // a9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // ac: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // af: pop
      // b0: aconst_null
      // b1: areturn
   }

   private static String getFlymeVersion(Properties var0) {
      try {
         String var2 = var0.getProperty("ro.build.display.id").toLowerCase(Locale.getDefault());
         if (var2.contains("flyme os")) {
            return var2.split(" ")[2];
         }
      } catch (Exception var1) {
      }

      return null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String[] getGPU(GL10 var0) {
      Exception var1;
      try {
         try {
            String var9 = var0.glGetString(7936);
            String var8 = var0.glGetString(7937);
            return new String[]{var9, var8};
         } catch (Exception var4) {
            var1 = var4;
         }
      } catch (Throwable var5) {
         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Could not read gpu infor, e is ");
            var6.append(var5);
            Log.e("UMUtils", var6.toString());
         }

         return new String[0];
      }

      if (AnalyticsConstants.UM_DEBUG) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Could not read gpu infor, e is ");
         var7.append(var1);
         Log.e("UMUtils", var7.toString());
      }

      return new String[0];
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getLastAppkey(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         Exception var1;
         try {
            try {
               return getMultiProcessSP(var0, "last_appkey");
            } catch (Exception var5) {
               var1 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var2 = new StringBuilder();
               var2.append("get last app key e is ");
               var2.append(var6);
               Log.e("UMUtils", var2.toString());
            }

            UMCrashManager.reportCrash(var0, var6);
            return null;
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var7 = new StringBuilder();
            var7.append("get last app key e is ");
            var7.append(var1);
            Log.e("UMUtils", var7.toString());
         }

         UMCrashManager.reportCrash(var0, var1);
         return null;
      }
   }

   public static Locale getLocale(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 06
      // 04: aconst_null
      // 05: areturn
      // 06: new android/content/res/Configuration
      // 09: astore 1
      // 0a: aload 1
      // 0b: invokespecial android/content/res/Configuration.<init> ()V
      // 0e: aload 1
      // 0f: invokevirtual android/content/res/Configuration.setToDefaults ()V
      // 12: aload 0
      // 13: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 16: aload 1
      // 17: invokestatic android/provider/Settings$System.getConfiguration (Landroid/content/ContentResolver;Landroid/content/res/Configuration;)V
      // 1a: aload 1
      // 1b: getfield android/content/res/Configuration.locale Ljava/util/Locale;
      // 1e: astore 1
      // 1f: goto 4f
      // 22: astore 2
      // 23: goto 5b
      // 26: astore 1
      // 27: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 2a: ifeq 4d
      // 2d: new java/lang/StringBuilder
      // 30: astore 2
      // 31: aload 2
      // 32: invokespecial java/lang/StringBuilder.<init> ()V
      // 35: aload 2
      // 36: ldc_w "fail to read user config locale, e is "
      // 39: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3c: pop
      // 3d: aload 2
      // 3e: aload 1
      // 3f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 42: pop
      // 43: ldc "UMUtils"
      // 45: aload 2
      // 46: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 49: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 4c: pop
      // 4d: aconst_null
      // 4e: astore 1
      // 4f: aload 1
      // 50: astore 2
      // 51: aload 1
      // 52: ifnonnull 59
      // 55: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 58: astore 2
      // 59: aload 2
      // 5a: areturn
      // 5b: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 5e: ifeq 81
      // 61: new java/lang/StringBuilder
      // 64: dup
      // 65: invokespecial java/lang/StringBuilder.<init> ()V
      // 68: astore 1
      // 69: aload 1
      // 6a: ldc_w "get locale e is "
      // 6d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 70: pop
      // 71: aload 1
      // 72: aload 2
      // 73: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 76: pop
      // 77: ldc "UMUtils"
      // 79: aload 1
      // 7a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 7d: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 80: pop
      // 81: aload 0
      // 82: aload 2
      // 83: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 86: aconst_null
      // 87: areturn
      // 88: astore 1
      // 89: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 8c: ifeq af
      // 8f: new java/lang/StringBuilder
      // 92: dup
      // 93: invokespecial java/lang/StringBuilder.<init> ()V
      // 96: astore 2
      // 97: aload 2
      // 98: ldc_w "get locale e is "
      // 9b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 9e: pop
      // 9f: aload 2
      // a0: aload 1
      // a1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // a4: pop
      // a5: ldc "UMUtils"
      // a7: aload 2
      // a8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // ab: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // ae: pop
      // af: aload 0
      // b0: aload 1
      // b1: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // b4: aconst_null
      // b5: areturn
   }

   public static String getMac(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 06
      // 04: aconst_null
      // 05: areturn
      // 06: aload 0
      // 07: ldc_w "wifi"
      // 0a: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 0d: checkcast android/net/wifi/WifiManager
      // 10: astore 1
      // 11: aload 1
      // 12: ifnonnull 17
      // 15: aconst_null
      // 16: areturn
      // 17: aload 0
      // 18: ldc_w "android.permission.ACCESS_WIFI_STATE"
      // 1b: invokestatic com/umeng/commonsdk/utils/UMUtils.checkPermission (Landroid/content/Context;Ljava/lang/String;)Z
      // 1e: ifeq 29
      // 21: aload 1
      // 22: invokevirtual android/net/wifi/WifiManager.getConnectionInfo ()Landroid/net/wifi/WifiInfo;
      // 25: invokevirtual android/net/wifi/WifiInfo.getMacAddress ()Ljava/lang/String;
      // 28: areturn
      // 29: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 2c: ifeq 38
      // 2f: ldc "UMUtils"
      // 31: ldc_w "Could not get mac address.[no permission android.permission.ACCESS_WIFI_STATE"
      // 34: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 37: pop
      // 38: ldc ""
      // 3a: areturn
      // 3b: astore 1
      // 3c: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 3f: ifeq 62
      // 42: new java/lang/StringBuilder
      // 45: dup
      // 46: invokespecial java/lang/StringBuilder.<init> ()V
      // 49: astore 2
      // 4a: aload 2
      // 4b: ldc_w "get mac e is "
      // 4e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 51: pop
      // 52: aload 2
      // 53: aload 1
      // 54: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 57: pop
      // 58: ldc "UMUtils"
      // 5a: aload 2
      // 5b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5e: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 61: pop
      // 62: aload 0
      // 63: aload 1
      // 64: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 67: aconst_null
      // 68: areturn
      // 69: astore 1
      // 6a: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 6d: ifeq 90
      // 70: new java/lang/StringBuilder
      // 73: dup
      // 74: invokespecial java/lang/StringBuilder.<init> ()V
      // 77: astore 2
      // 78: aload 2
      // 79: ldc_w "get mac e is "
      // 7c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7f: pop
      // 80: aload 2
      // 81: aload 1
      // 82: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 85: pop
      // 86: ldc "UMUtils"
      // 88: aload 2
      // 89: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 8c: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 8f: pop
      // 90: aload 0
      // 91: aload 1
      // 92: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 95: aconst_null
      // 96: areturn
   }

   public static String getMultiProcessSP(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/utils/UMUtils.spLock Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: aload 0
      // 07: ifnull 71
      // 0a: aload 1
      // 0b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0e: ifeq 14
      // 11: goto 71
      // 14: aload 0
      // 15: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 18: ifeq 29
      // 1b: aload 0
      // 1c: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 1f: ldc "umeng_common_config"
      // 21: bipush 0
      // 22: invokevirtual android/content/Context.getSharedPreferences (Ljava/lang/String;I)Landroid/content/SharedPreferences;
      // 25: astore 0
      // 26: goto 5c
      // 29: aload 0
      // 2a: invokestatic com/umeng/commonsdk/framework/UMFrUtils.getSubProcessName (Landroid/content/Context;)Ljava/lang/String;
      // 2d: astore 3
      // 2e: aload 0
      // 2f: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 32: astore 4
      // 34: new java/lang/StringBuilder
      // 37: astore 0
      // 38: aload 0
      // 39: invokespecial java/lang/StringBuilder.<init> ()V
      // 3c: aload 0
      // 3d: aload 3
      // 3e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 41: pop
      // 42: aload 0
      // 43: ldc_w "_"
      // 46: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 49: pop
      // 4a: aload 0
      // 4b: ldc "umeng_common_config"
      // 4d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 50: pop
      // 51: aload 4
      // 53: aload 0
      // 54: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 57: bipush 0
      // 58: invokevirtual android/content/Context.getSharedPreferences (Ljava/lang/String;I)Landroid/content/SharedPreferences;
      // 5b: astore 0
      // 5c: aload 0
      // 5d: ifnull 6d
      // 60: aload 0
      // 61: aload 1
      // 62: aconst_null
      // 63: invokeinterface android/content/SharedPreferences.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 68: astore 0
      // 69: aload 2
      // 6a: monitorexit
      // 6b: aload 0
      // 6c: areturn
      // 6d: aload 2
      // 6e: monitorexit
      // 6f: aconst_null
      // 70: areturn
      // 71: aload 2
      // 72: monitorexit
      // 73: aconst_null
      // 74: areturn
      // 75: astore 0
      // 76: aload 2
      // 77: monitorexit
      // 78: aload 0
      // 79: athrow
      // 7a: astore 0
      // 7b: aconst_null
      // 7c: areturn
   }

   public static String[] getNetworkAccessMode(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 2
      // 01: anewarray 108
      // 04: astore 1
      // 05: aload 1
      // 06: bipush 0
      // 07: ldc ""
      // 09: aastore
      // 0a: aload 1
      // 0b: bipush 1
      // 0c: ldc ""
      // 0e: aastore
      // 0f: aload 0
      // 10: ifnonnull 15
      // 13: aload 1
      // 14: areturn
      // 15: aload 0
      // 16: ldc_w "android.permission.ACCESS_NETWORK_STATE"
      // 19: invokestatic com/umeng/commonsdk/utils/UMUtils.checkPermission (Landroid/content/Context;Ljava/lang/String;)Z
      // 1c: ifne 26
      // 1f: aload 1
      // 20: bipush 0
      // 21: ldc ""
      // 23: aastore
      // 24: aload 1
      // 25: areturn
      // 26: aload 0
      // 27: ldc_w "connectivity"
      // 2a: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 2d: checkcast android/net/ConnectivityManager
      // 30: astore 2
      // 31: aload 2
      // 32: ifnonnull 3c
      // 35: aload 1
      // 36: bipush 0
      // 37: ldc ""
      // 39: aastore
      // 3a: aload 1
      // 3b: areturn
      // 3c: aload 2
      // 3d: bipush 1
      // 3e: invokevirtual android/net/ConnectivityManager.getNetworkInfo (I)Landroid/net/NetworkInfo;
      // 41: astore 3
      // 42: aload 3
      // 43: ifnull 57
      // 46: aload 3
      // 47: invokevirtual android/net/NetworkInfo.getState ()Landroid/net/NetworkInfo$State;
      // 4a: getstatic android/net/NetworkInfo$State.CONNECTED Landroid/net/NetworkInfo$State;
      // 4d: if_acmpne 57
      // 50: aload 1
      // 51: bipush 0
      // 52: ldc "Wi-Fi"
      // 54: aastore
      // 55: aload 1
      // 56: areturn
      // 57: aload 2
      // 58: bipush 0
      // 59: invokevirtual android/net/ConnectivityManager.getNetworkInfo (I)Landroid/net/NetworkInfo;
      // 5c: astore 2
      // 5d: aload 2
      // 5e: ifnull d4
      // 61: aload 2
      // 62: invokevirtual android/net/NetworkInfo.getState ()Landroid/net/NetworkInfo$State;
      // 65: getstatic android/net/NetworkInfo$State.CONNECTED Landroid/net/NetworkInfo$State;
      // 68: if_acmpne d4
      // 6b: aload 1
      // 6c: bipush 0
      // 6d: ldc "2G/3G"
      // 6f: aastore
      // 70: aload 1
      // 71: bipush 1
      // 72: aload 2
      // 73: invokevirtual android/net/NetworkInfo.getSubtypeName ()Ljava/lang/String;
      // 76: aastore
      // 77: aload 1
      // 78: areturn
      // 79: astore 2
      // 7a: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 7d: ifeq a0
      // 80: new java/lang/StringBuilder
      // 83: dup
      // 84: invokespecial java/lang/StringBuilder.<init> ()V
      // 87: astore 3
      // 88: aload 3
      // 89: ldc_w "get network access mode e is "
      // 8c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 8f: pop
      // 90: aload 3
      // 91: aload 2
      // 92: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 95: pop
      // 96: ldc "UMUtils"
      // 98: aload 3
      // 99: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 9c: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 9f: pop
      // a0: aload 0
      // a1: aload 2
      // a2: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // a5: goto d4
      // a8: astore 3
      // a9: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // ac: ifeq cf
      // af: new java/lang/StringBuilder
      // b2: dup
      // b3: invokespecial java/lang/StringBuilder.<init> ()V
      // b6: astore 2
      // b7: aload 2
      // b8: ldc_w "get network access mode e is "
      // bb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // be: pop
      // bf: aload 2
      // c0: aload 3
      // c1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // c4: pop
      // c5: ldc "UMUtils"
      // c7: aload 2
      // c8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // cb: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // ce: pop
      // cf: aload 0
      // d0: aload 3
      // d1: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // d4: aload 1
      // d5: areturn
   }

   public static String getNetworkOperatorName(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 06
      // 04: aconst_null
      // 05: areturn
      // 06: aload 0
      // 07: ldc_w "phone"
      // 0a: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 0d: checkcast android/telephony/TelephonyManager
      // 10: astore 1
      // 11: aload 0
      // 12: ldc_w "android.permission.READ_PHONE_STATE"
      // 15: invokestatic com/umeng/commonsdk/utils/UMUtils.checkPermission (Landroid/content/Context;Ljava/lang/String;)Z
      // 18: ifne 1e
      // 1b: ldc ""
      // 1d: areturn
      // 1e: aload 1
      // 1f: ifnonnull 25
      // 22: ldc ""
      // 24: areturn
      // 25: aload 1
      // 26: invokevirtual android/telephony/TelephonyManager.getNetworkOperatorName ()Ljava/lang/String;
      // 29: astore 1
      // 2a: aload 1
      // 2b: areturn
      // 2c: astore 1
      // 2d: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 30: ifeq 53
      // 33: new java/lang/StringBuilder
      // 36: dup
      // 37: invokespecial java/lang/StringBuilder.<init> ()V
      // 3a: astore 2
      // 3b: aload 2
      // 3c: ldc_w "get network operator e is "
      // 3f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 42: pop
      // 43: aload 2
      // 44: aload 1
      // 45: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 48: pop
      // 49: ldc "UMUtils"
      // 4b: aload 2
      // 4c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4f: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 52: pop
      // 53: aload 0
      // 54: aload 1
      // 55: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 58: ldc ""
      // 5a: areturn
      // 5b: astore 1
      // 5c: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 5f: ifeq 82
      // 62: new java/lang/StringBuilder
      // 65: dup
      // 66: invokespecial java/lang/StringBuilder.<init> ()V
      // 69: astore 2
      // 6a: aload 2
      // 6b: ldc_w "get network operator e is "
      // 6e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 71: pop
      // 72: aload 2
      // 73: aload 1
      // 74: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 77: pop
      // 78: ldc "UMUtils"
      // 7a: aload 2
      // 7b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 7e: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 81: pop
      // 82: aload 0
      // 83: aload 1
      // 84: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 87: ldc ""
      // 89: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getOaidRequiredTime(Context var0) {
      boolean var1 = FieldManager.allow("header_device_oaid");
      Object var3 = null;
      String var2 = (String)var3;
      if (var1) {
         var2 = (String)var3;
         if (VERSION.SDK_INT > 28) {
            label60: {
               try {
                  var10 = var0.getSharedPreferences("umeng_sp_oaid", 0);
               } catch (Throwable var9) {
                  boolean var10001 = false;
                  break label60;
               }

               if (var10 == null) {
                  return (String)var3;
               }

               label51:
               try {
                  var2 = var10.getString("key_umeng_sp_oaid_required_time", "");
                  return var2;
               } catch (Throwable var8) {
                  boolean var11 = false;
                  break label51;
               }
            }

            var2 = (String)var3;
         }
      }

      return var2;
   }

   public static String getOperator(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 08
      // 04: ldc_w "Unknown"
      // 07: areturn
      // 08: aload 0
      // 09: ldc_w "phone"
      // 0c: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 0f: checkcast android/telephony/TelephonyManager
      // 12: astore 1
      // 13: aload 1
      // 14: ifnonnull 1b
      // 17: ldc_w "Unknown"
      // 1a: areturn
      // 1b: aload 1
      // 1c: invokevirtual android/telephony/TelephonyManager.getNetworkOperator ()Ljava/lang/String;
      // 1f: astore 1
      // 20: aload 1
      // 21: areturn
      // 22: astore 1
      // 23: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 26: ifeq 49
      // 29: new java/lang/StringBuilder
      // 2c: dup
      // 2d: invokespecial java/lang/StringBuilder.<init> ()V
      // 30: astore 2
      // 31: aload 2
      // 32: ldc_w "get get operator e is "
      // 35: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38: pop
      // 39: aload 2
      // 3a: aload 1
      // 3b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 3e: pop
      // 3f: ldc "UMUtils"
      // 41: aload 2
      // 42: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 45: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 48: pop
      // 49: aload 0
      // 4a: aload 1
      // 4b: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 4e: goto 7d
      // 51: astore 1
      // 52: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 55: ifeq 78
      // 58: new java/lang/StringBuilder
      // 5b: dup
      // 5c: invokespecial java/lang/StringBuilder.<init> ()V
      // 5f: astore 2
      // 60: aload 2
      // 61: ldc_w "get get operator e is "
      // 64: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 67: pop
      // 68: aload 2
      // 69: aload 1
      // 6a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 6d: pop
      // 6e: ldc "UMUtils"
      // 70: aload 2
      // 71: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 74: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 77: pop
      // 78: aload 0
      // 79: aload 1
      // 7a: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 7d: ldc_w "Unknown"
      // 80: areturn
   }

   public static String getRegisteredOperator(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 1
      // 02: aload 0
      // 03: ifnonnull 08
      // 06: aconst_null
      // 07: areturn
      // 08: aload 0
      // 09: ldc_w "phone"
      // 0c: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 0f: checkcast android/telephony/TelephonyManager
      // 12: astore 2
      // 13: aload 2
      // 14: ifnonnull 19
      // 17: aconst_null
      // 18: areturn
      // 19: aload 0
      // 1a: ldc_w "android.permission.READ_PHONE_STATE"
      // 1d: invokestatic com/umeng/commonsdk/utils/UMUtils.checkPermission (Landroid/content/Context;Ljava/lang/String;)Z
      // 20: ifeq 28
      // 23: aload 2
      // 24: invokevirtual android/telephony/TelephonyManager.getNetworkOperator ()Ljava/lang/String;
      // 27: astore 1
      // 28: aload 1
      // 29: areturn
      // 2a: astore 1
      // 2b: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 2e: ifeq 51
      // 31: new java/lang/StringBuilder
      // 34: dup
      // 35: invokespecial java/lang/StringBuilder.<init> ()V
      // 38: astore 2
      // 39: aload 2
      // 3a: ldc_w "get registered operator e is "
      // 3d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 40: pop
      // 41: aload 2
      // 42: aload 1
      // 43: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 46: pop
      // 47: ldc "UMUtils"
      // 49: aload 2
      // 4a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4d: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 50: pop
      // 51: aload 0
      // 52: aload 1
      // 53: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 56: aconst_null
      // 57: areturn
      // 58: astore 2
      // 59: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 5c: ifeq 7f
      // 5f: new java/lang/StringBuilder
      // 62: dup
      // 63: invokespecial java/lang/StringBuilder.<init> ()V
      // 66: astore 1
      // 67: aload 1
      // 68: ldc_w "get registered operator e is "
      // 6b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6e: pop
      // 6f: aload 1
      // 70: aload 2
      // 71: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 74: pop
      // 75: ldc "UMUtils"
      // 77: aload 1
      // 78: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 7b: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 7e: pop
      // 7f: aload 0
      // 80: aload 2
      // 81: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 84: aconst_null
      // 85: areturn
   }

   public static String getSubOSName(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 1
      // 02: aload 0
      // 03: ifnonnull 08
      // 06: aconst_null
      // 07: areturn
      // 08: invokestatic com/umeng/commonsdk/utils/UMUtils.getBuildProp ()Ljava/util/Properties;
      // 0b: astore 3
      // 0c: aload 3
      // 0d: ldc "ro.miui.ui.version.name"
      // 0f: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 12: astore 2
      // 13: aload 2
      // 14: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 17: ifeq 3d
      // 1a: invokestatic com/umeng/commonsdk/utils/UMUtils.isFlyMe ()Z
      // 1d: ifeq 27
      // 20: ldc_w "Flyme"
      // 23: astore 0
      // 24: goto 41
      // 27: aload 3
      // 28: invokestatic com/umeng/commonsdk/utils/UMUtils.getYunOSVersion (Ljava/util/Properties;)Ljava/lang/String;
      // 2b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 2e: ifne 38
      // 31: ldc_w "YunOS"
      // 34: astore 0
      // 35: goto 41
      // 38: aload 2
      // 39: astore 0
      // 3a: goto 4c
      // 3d: ldc_w "MIUI"
      // 40: astore 0
      // 41: goto 4c
      // 44: astore 2
      // 45: aload 0
      // 46: aload 2
      // 47: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 4a: aload 1
      // 4b: astore 0
      // 4c: aload 0
      // 4d: areturn
      // 4e: astore 1
      // 4f: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 52: ifeq 75
      // 55: new java/lang/StringBuilder
      // 58: dup
      // 59: invokespecial java/lang/StringBuilder.<init> ()V
      // 5c: astore 2
      // 5d: aload 2
      // 5e: ldc_w "get sub os name e is "
      // 61: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 64: pop
      // 65: aload 2
      // 66: aload 1
      // 67: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 6a: pop
      // 6b: ldc "UMUtils"
      // 6d: aload 2
      // 6e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 71: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 74: pop
      // 75: aload 0
      // 76: aload 1
      // 77: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 7a: aconst_null
      // 7b: areturn
      // 7c: astore 2
      // 7d: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 80: ifeq a3
      // 83: new java/lang/StringBuilder
      // 86: dup
      // 87: invokespecial java/lang/StringBuilder.<init> ()V
      // 8a: astore 1
      // 8b: aload 1
      // 8c: ldc_w "get sub os name e is "
      // 8f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 92: pop
      // 93: aload 1
      // 94: aload 2
      // 95: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 98: pop
      // 99: ldc "UMUtils"
      // 9b: aload 1
      // 9c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 9f: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // a2: pop
      // a3: aload 0
      // a4: aload 2
      // a5: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // a8: aconst_null
      // a9: areturn
   }

   public static String getSubOSVersion(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 3
      // 02: aload 0
      // 03: ifnonnull 08
      // 06: aconst_null
      // 07: areturn
      // 08: invokestatic com/umeng/commonsdk/utils/UMUtils.getBuildProp ()Ljava/util/Properties;
      // 0b: astore 4
      // 0d: aload 4
      // 0f: ldc "ro.miui.ui.version.name"
      // 11: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 14: astore 2
      // 15: aload 2
      // 16: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 19: ifeq 3a
      // 1c: invokestatic com/umeng/commonsdk/utils/UMUtils.isFlyMe ()Z
      // 1f: istore 1
      // 20: iload 1
      // 21: ifeq 2f
      // 24: aload 4
      // 26: invokestatic com/umeng/commonsdk/utils/UMUtils.getFlymeVersion (Ljava/util/Properties;)Ljava/lang/String;
      // 29: astore 3
      // 2a: aload 3
      // 2b: astore 0
      // 2c: goto 37
      // 2f: aload 4
      // 31: invokestatic com/umeng/commonsdk/utils/UMUtils.getYunOSVersion (Ljava/util/Properties;)Ljava/lang/String;
      // 34: astore 3
      // 35: aload 3
      // 36: astore 0
      // 37: goto 47
      // 3a: aload 2
      // 3b: astore 0
      // 3c: goto 47
      // 3f: astore 2
      // 40: aload 0
      // 41: aload 2
      // 42: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 45: aload 3
      // 46: astore 0
      // 47: aload 0
      // 48: areturn
      // 49: astore 3
      // 4a: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 4d: ifeq 70
      // 50: new java/lang/StringBuilder
      // 53: dup
      // 54: invokespecial java/lang/StringBuilder.<init> ()V
      // 57: astore 2
      // 58: aload 2
      // 59: ldc_w "get sub os version e is "
      // 5c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5f: pop
      // 60: aload 2
      // 61: aload 3
      // 62: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 65: pop
      // 66: ldc "UMUtils"
      // 68: aload 2
      // 69: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 6c: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 6f: pop
      // 70: aload 0
      // 71: aload 3
      // 72: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 75: aconst_null
      // 76: areturn
      // 77: astore 3
      // 78: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 7b: ifeq 9e
      // 7e: new java/lang/StringBuilder
      // 81: dup
      // 82: invokespecial java/lang/StringBuilder.<init> ()V
      // 85: astore 2
      // 86: aload 2
      // 87: ldc_w "get sub os version e is "
      // 8a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 8d: pop
      // 8e: aload 2
      // 8f: aload 3
      // 90: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 93: pop
      // 94: ldc "UMUtils"
      // 96: aload 2
      // 97: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 9a: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 9d: pop
      // 9e: aload 0
      // 9f: aload 3
      // a0: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // a3: aconst_null
      // a4: areturn
      // a5: astore 0
      // a6: goto 3a
   }

   public static String getSystemProperty(String var0, String var1) {
      try {
         return (String)Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, var0, var1);
      } finally {
         ;
      }
   }

   public static int getTargetSdkVersion(Context var0) {
      int var1;
      try {
         var1 = var0.getApplicationInfo().targetSdkVersion;
      } finally {
         ;
      }

      return var1;
   }

   public static String getUMId(Context var0) {
      Object var2 = null;
      String var1 = (String)var2;
      if (var0 != null) {
         try {
            var1 = UMEnvelopeBuild.imprintProperty(var0.getApplicationContext(), "umid", null);
         } catch (Exception var3) {
            UMCrashManager.reportCrash(var0, var3);
            var1 = (String)var2;
         }
      }

      return var1;
   }

   public static String getUUIDForZid(Context var0) {
      SharedPreferences var1 = var0.getApplicationContext().getSharedPreferences("um_session_id", 0);
      String var2 = "";
      if (var1 != null) {
         var2 = var1.getString("session_id", "");
      }

      return var2;
   }

   public static String getUmengToken(Context var0) {
      Object var2 = null;
      String var1 = (String)var2;
      if (var0 != null) {
         try {
            var1 = UMEnvelopeBuild.imprintProperty(var0.getApplicationContext(), "ztoken", null);
         } catch (Exception var3) {
            UMCrashManager.reportCrash(var0, var3);
            var1 = (String)var2;
         }
      }

      return var1;
   }

   private static String getYunOSVersion(Properties var0) {
      boolean var1;
      try {
         var4 = var0.getProperty("ro.yunos.version");
         var1 = TextUtils.isEmpty(var4);
      } finally {
         return null;
      }

      return !var1 ? var4 : null;
   }

   public static String getZid(Context var0) {
      var0 = var0.getApplicationContext();
      String var2;
      if (!UMConfigure.needSendZcfgEnv(var0)) {
         var2 = com.umeng.commonsdk.internal.b.a(var0).a().a();
      } else {
         var2 = null;
      }

      return var2;
   }

   public static boolean isAppInstalled(Context var0, String var1) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else {
         try {
            var0.getPackageManager().getPackageInfo(var1, 1);
         } finally {
            return var2;
         }

         return true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean isApplication(Context var0) {
      boolean var2 = false;

      try {
         var6 = var0.getApplicationContext().getClass().getSuperclass().getName();
      } catch (Exception var5) {
         boolean var10001 = false;
         return var2;
      }

      boolean var1 = var2;

      boolean var3;
      try {
         if (TextUtils.isEmpty(var6)) {
            return var1;
         }

         var3 = var6.equals("android.app.Application");
      } catch (Exception var4) {
         boolean var7 = false;
         return var2;
      }

      var1 = var2;
      if (var3) {
         var1 = true;
      }

      return var1;
   }

   public static boolean isDebug(Context var0) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else {
         int var1;
         try {
            var1 = var0.getApplicationInfo().flags;
         } catch (Exception var4) {
            UMCrashManager.reportCrash(var0, var4);
            return false;
         }

         if ((var1 & 2) != 0) {
            var2 = true;
         }

         return var2;
      }
   }

   private static boolean isFlyMe() {
      boolean var0 = false;

      try {
         Build.class.getMethod("hasSmartBar");
      } catch (Exception var2) {
         return var0;
      }

      return true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean isMainProgress(Context var0) {
      boolean var2 = false;

      String var4;
      try {
         var4 = UMFrUtils.getCurrentProcessName(var0);
         var8 = var0.getApplicationContext().getPackageName();
      } catch (Exception var7) {
         boolean var10001 = false;
         return var2;
      }

      boolean var1 = var2;

      try {
         if (TextUtils.isEmpty(var4)) {
            return var1;
         }
      } catch (Exception var6) {
         boolean var9 = false;
         return var2;
      }

      var1 = var2;

      boolean var3;
      try {
         if (TextUtils.isEmpty(var8)) {
            return var1;
         }

         var3 = var4.equals(var8);
      } catch (Exception var5) {
         boolean var10 = false;
         return var2;
      }

      var1 = var2;
      if (var3) {
         var1 = true;
      }

      return var1;
   }

   public static boolean isSdCardWrittenable() {
      boolean var0;
      try {
         var0 = Environment.getExternalStorageState().equals("mounted");
      } finally {
         ;
      }

      return var0;
   }

   private static String parseId(String var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            Matcher var3 = pattern.matcher(var0);
            if (var3.find()) {
               return var3.group(1);
            }
         } finally {
            return null;
         }

         return null;
      }
   }

   private static String readStreamToString(InputStream var0) throws IOException {
      InputStreamReader var4 = new InputStreamReader(var0);
      char[] var2 = new char[1024];
      StringWriter var3 = new StringWriter();

      while (true) {
         int var1 = var4.read(var2);
         if (-1 == var1) {
            return var3.toString();
         }

         var3.write(var2, 0, var1);
      }
   }

   private static void safeClose(InputStream var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Exception var1) {
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void saveSDKComponent() {
      StringBuffer var0 = new StringBuffer();
      var0.append("a");
      if (UMConfigure.isDebugLog()) {
         UMLog.mutlInfo(2, "统计SDK版本号: 9.4.2");
      }

      VALUE_ANALYTICS_VERSION = "9.4.2";
      String var2 = com.umeng.commonsdk.internal.c.b();
      if (!TextUtils.isEmpty(var2)) {
         VALUE_ASMS_VERSION = var2;
         if (UMConfigure.isDebugLog()) {
            StringBuilder var1 = new StringBuilder();
            var1.append("ZID SDK版本号: ");
            var1.append(var2);
            UMLog.mutlInfo(2, var1.toString());
         }
      }

      Class var186 = getClass("com.umeng.analytics.game.GameSdkVersion");
      if (var186 != null) {
         var0.append("g");

         label1689:
         try {
            var2 = (String)var186.getDeclaredField("SDK_VERSION").get(var186);
            if (!TextUtils.isEmpty(var2)) {
               VALUE_GAME_VERSION = var2;
               if (UMConfigure.isDebugLog()) {
                  StringBuilder var187 = new StringBuilder();
                  var187.append("游戏统计SDK版本号: ");
                  var187.append(var2);
                  UMLog.mutlInfo(2, var187.toString());
               }
            }
         } finally {
            break label1689;
         }
      }

      var186 = getClass("com.umeng.vt.V");
      if (var186 != null) {
         var0.append("v");

         label1684:
         try {
            String var189 = (String)var186.getDeclaredField("VERSION").get(var186);
            if (!TextUtils.isEmpty(var189)) {
               VALUE_VISUAL_VERSION = var189;
               if (UMConfigure.isDebugLog()) {
                  StringBuilder var205 = new StringBuilder();
                  var205.append("可视化埋点SDK版本号: ");
                  var205.append(var189);
                  UMLog.mutlInfo(2, var205.toString());
               }
            }
         } finally {
            break label1684;
         }
      }

      if (getClass("com.umeng.message.PushAgent") != null) {
         var0.append("p");
         var186 = getClass("com.umeng.message.MsgConstant");
         if (var186 != null) {
            label1679:
            try {
               var2 = (String)var186.getDeclaredField("SDK_VERSION").get(var186);
               if (!TextUtils.isEmpty(var2)) {
                  VALUE_PUSH_VERSION = var2;
                  if (UMConfigure.isDebugLog()) {
                     StringBuilder var191 = new StringBuilder();
                     var191.append("推送SDK版本号: ");
                     var191.append(var2);
                     UMLog.mutlInfo(2, var191.toString());
                  }
               }
            } finally {
               break label1679;
            }
         }
      }

      if (getClass("com.umeng.socialize.UMShareAPI") != null) {
         var0.append("s");
         var186 = getClass("com.umeng.a");
         if (var186 != null) {
            label1674:
            try {
               var2 = (String)var186.getDeclaredField("g").get(var186);
               if (!TextUtils.isEmpty(var2) && UMConfigure.isDebugLog()) {
                  StringBuilder var193 = new StringBuilder();
                  var193.append("分享SDK版本号: ");
                  var193.append(var2);
                  UMLog.mutlInfo(2, var193.toString());
               }
            } finally {
               break label1674;
            }
         }
      }

      if (getClass("com.umeng.error.UMError") != null) {
         var0.append("e");
      }

      if (getClass("com.umeng.umzid.ZIDManager") != null) {
         var0.append("z");
      }

      var0.append("i");
      if (SdkVersion.SDK_TYPE != 1 && getClass("com.umeng.commonsdk.internal.UMOplus") != null) {
         var0.append("o");
      }

      if (getClass("com.umeng.airec.RecAgent") != null) {
         var0.append("u");
         var186 = getClass("com.umeng.airec.BuildConfig");
         if (var186 != null) {
            label1665:
            try {
               String var195 = (String)var186.getDeclaredField("VERSION_NAME").get(var186);
               if (!TextUtils.isEmpty(var195)) {
                  VALUE_REC_VERSION_NAME = var195;
                  if (UMConfigure.isDebugLog()) {
                     StringBuilder var208 = new StringBuilder();
                     var208.append("智能推荐SDK版本号: ");
                     var208.append(var195);
                     UMLog.mutlInfo(2, var208.toString());
                  }
               }
            } finally {
               break label1665;
            }
         }
      }

      if (getClass("com.umeng.umverify.UMVerifyHelper") != null) {
         var0.append("n");
      }

      var186 = getClass("com.umeng.sms.UMSMS");
      label1661:
      if (var186 != null) {
         var0.append("m");

         try {
            var209 = var186.getDeclaredMethod("getVersion");
         } catch (Throwable var179) {
            boolean var10001 = false;
            break label1661;
         }

         if (var209 != null) {
            label1654:
            try {
               var2 = (String)var209.invoke(var186);
               if (!TextUtils.isEmpty(var2)) {
                  VALUE_SMS_VERSION = var2;
                  if (UMConfigure.isDebugLog()) {
                     StringBuilder var197 = new StringBuilder();
                     var197.append("短信验证码SDK版本号: ");
                     var197.append(var2);
                     UMLog.mutlInfo(2, var197.toString());
                  }
               }
            } catch (Throwable var178) {
               boolean var217 = false;
               break label1654;
            }
         }
      }

      label1699: {
         try {
            var186 = getClass("com.umeng.umcrash.UMCrash");
         } catch (Throwable var177) {
            boolean var218 = false;
            break label1699;
         }

         if (var186 != null) {
            label1644:
            try {
               var0.append("c");
               Field var211 = var186.getDeclaredField("crashSdkVersion");
               var211.setAccessible(true);
               String var199 = (String)var211.get(var186);
               if (!TextUtils.isEmpty(var199)) {
                  VALUE_APM_VERSION = var199;
                  if (UMConfigure.isDebugLog()) {
                     StringBuilder var212 = new StringBuilder();
                     var212.append("APM SDK版本号: ");
                     var212.append(var199);
                     UMLog.mutlInfo(2, var212.toString());
                  }
               }
            } catch (Throwable var176) {
               boolean var219 = false;
               break label1644;
            }
         }
      }

      var186 = getClass("com.umeng.umlink.MobclickLink");
      label1639:
      if (var186 != null) {
         var0.append("l");

         try {
            var213 = var186.getDeclaredMethod("getVersion");
         } catch (Throwable var175) {
            boolean var220 = false;
            break label1639;
         }

         if (var213 != null) {
            label1632:
            try {
               String var201 = (String)var213.invoke(var186);
               if (!TextUtils.isEmpty(var201)) {
                  VALUE_LINK_VERSION = var201;
                  if (UMConfigure.isDebugLog()) {
                     StringBuilder var214 = new StringBuilder();
                     var214.append("ULink SDK版本号: ");
                     var214.append(var201);
                     UMLog.mutlInfo(2, var214.toString());
                  }
               }
            } catch (Throwable var174) {
               boolean var221 = false;
               break label1632;
            }
         }
      }

      Class var215 = getClass("com.umeng.cconfig.UMRemoteConfig");
      label1627:
      if (var215 != null) {
         try {
            var202 = var215.getDeclaredMethod("getVersion");
         } catch (Throwable var173) {
            boolean var222 = false;
            break label1627;
         }

         if (var202 != null) {
            label1621:
            try {
               var0.append("t");
               var2 = (String)var202.invoke(var215);
               if (!TextUtils.isEmpty(var2)) {
                  VALUE_ABTEST_VERSION = var2;
                  if (UMConfigure.isDebugLog()) {
                     StringBuilder var203 = new StringBuilder();
                     var203.append("UABTEST SDK版本号: ");
                     var203.append(var2);
                     UMLog.mutlInfo(2, var203.toString());
                  }
               }
            } catch (Throwable var172) {
               boolean var223 = false;
               break label1621;
            }
         }
      }

      if (!TextUtils.isEmpty(var0)) {
         com.umeng.commonsdk.statistics.b.a = var0.toString();
         StringBuilder var185 = new StringBuilder();
         var185.append("module init:");
         var185.append(com.umeng.commonsdk.statistics.b.a);
         Log.i("MobclickAgent", var185.toString());
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setAppkey(Context var0, String var1) {
      if (var0 != null && var1 != null) {
         try {
            try {
               setMultiProcessSP(var0, "appkey", var1);
               return;
            } catch (Exception var5) {
               var7 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var2 = new StringBuilder();
               var2.append("set app key e is ");
               var2.append(var6);
               Log.e("UMUtils", var2.toString());
            }

            UMCrashManager.reportCrash(var0, var6);
            return;
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var8 = new StringBuilder();
            var8.append("set app key e is ");
            var8.append(var7);
            Log.e("UMUtils", var8.toString());
         }

         UMCrashManager.reportCrash(var0, var7);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setChannel(Context var0, String var1) {
      if (var0 != null && var1 != null) {
         Exception var8;
         try {
            try {
               setMultiProcessSP(var0, "channel", var1);
               return;
            } catch (Exception var5) {
               var8 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var2 = new StringBuilder();
               var2.append("set channel e is ");
               var2.append(var6);
               Log.e("UMUtils", var2.toString());
            }

            UMCrashManager.reportCrash(var0, var6);
            return;
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var7 = new StringBuilder();
            var7.append("set channel e is ");
            var7.append(var8);
            Log.e("UMUtils", var7.toString());
         }

         UMCrashManager.reportCrash(var0, var8);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setLastAppkey(Context var0, String var1) {
      if (var0 != null && var1 != null) {
         Exception var2;
         try {
            try {
               setMultiProcessSP(var0, "last_appkey", var1);
               return;
            } catch (Exception var5) {
               var2 = var5;
            }
         } catch (Throwable var6) {
            if (AnalyticsConstants.UM_DEBUG) {
               StringBuilder var7 = new StringBuilder();
               var7.append("set last app key e is ");
               var7.append(var6);
               Log.e("UMUtils", var7.toString());
            }

            UMCrashManager.reportCrash(var0, var6);
            return;
         }

         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var8 = new StringBuilder();
            var8.append("set last app key e is ");
            var8.append(var2);
            Log.e("UMUtils", var8.toString());
         }

         UMCrashManager.reportCrash(var0, var2);
      }
   }

   public static void setMultiProcessSP(Context param0, String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/utils/UMUtils.spLock Ljava/lang/Object;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: aload 0
      // 07: ifnull 82
      // 0a: aload 1
      // 0b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0e: ifne 82
      // 11: aload 2
      // 12: ifnonnull 18
      // 15: goto 82
      // 18: aload 0
      // 19: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 1c: ifeq 2d
      // 1f: aload 0
      // 20: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 23: ldc "umeng_common_config"
      // 25: bipush 0
      // 26: invokevirtual android/content/Context.getSharedPreferences (Ljava/lang/String;I)Landroid/content/SharedPreferences;
      // 29: astore 0
      // 2a: goto 66
      // 2d: aload 0
      // 2e: invokestatic com/umeng/commonsdk/framework/UMFrUtils.getSubProcessName (Landroid/content/Context;)Ljava/lang/String;
      // 31: astore 4
      // 33: aload 0
      // 34: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 37: astore 0
      // 38: new java/lang/StringBuilder
      // 3b: astore 5
      // 3d: aload 5
      // 3f: invokespecial java/lang/StringBuilder.<init> ()V
      // 42: aload 5
      // 44: aload 4
      // 46: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 49: pop
      // 4a: aload 5
      // 4c: ldc_w "_"
      // 4f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 52: pop
      // 53: aload 5
      // 55: ldc "umeng_common_config"
      // 57: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5a: pop
      // 5b: aload 0
      // 5c: aload 5
      // 5e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 61: bipush 0
      // 62: invokevirtual android/content/Context.getSharedPreferences (Ljava/lang/String;I)Landroid/content/SharedPreferences;
      // 65: astore 0
      // 66: aload 0
      // 67: ifnull 7d
      // 6a: aload 0
      // 6b: invokeinterface android/content/SharedPreferences.edit ()Landroid/content/SharedPreferences$Editor; 1
      // 70: aload 1
      // 71: aload 2
      // 72: invokeinterface android/content/SharedPreferences$Editor.putString (Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor; 3
      // 77: invokeinterface android/content/SharedPreferences$Editor.commit ()Z 1
      // 7c: pop
      // 7d: aload 3
      // 7e: monitorexit
      // 7f: goto 8a
      // 82: aload 3
      // 83: monitorexit
      // 84: return
      // 85: astore 0
      // 86: aload 3
      // 87: monitorexit
      // 88: aload 0
      // 89: athrow
      // 8a: return
      // 8b: astore 0
      // 8c: goto 8a
   }

   public static void setUUIDForZid(Context var0) {
      SharedPreferences var1 = var0.getApplicationContext().getSharedPreferences("um_session_id", 0);
      UUID var4 = UUID.randomUUID();

      try {
         var5 = var4.toString();
      } finally {
         ;
      }

      if (var1 != null) {
         var1.edit().putString("session_id", var5).commit();
      }
   }
}
