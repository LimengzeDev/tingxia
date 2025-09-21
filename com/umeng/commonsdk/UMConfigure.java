package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.aa;
import com.umeng.common.b;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.TagHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class UMConfigure {
   public static MobclickAgent.PageMode AUTO_ACTIVITY_PAGE_COLLECTION = MobclickAgent.PageMode.AUTO;
   private static final String[] BUSINESS_TYPE = new String[]{"apm", "push", "share", "ulink", "uverify", "usms", "urec", "abtest", "game", "zid"};
   public static final int DEVICE_TYPE_BOX = 2;
   public static final int DEVICE_TYPE_PHONE = 1;
   private static final String KEY_FILE_NAME_APPKEY = "APPKEY";
   private static final String KEY_FILE_NAME_LOG = "LOG";
   private static final String KEY_METHOD_NAME_PUSH_SETCHANNEL = "setMessageChannel";
   private static final String KEY_METHOD_NAME_PUSH_SET_SECRET = "setSecret";
   private static final String KEY_METHOD_NAME_SETAPPKEY = "setAppkey";
   private static final String KEY_METHOD_NAME_SETCHANNEL = "setChannel";
   private static final String KEY_METHOD_NAME_SETDEBUGMODE = "setDebugMode";
   private static Object PreInitLock = new Object();
   private static final String TAG = "UMConfigure";
   private static final String WRAPER_TYPE_COCOS2DX_X = "Cocos2d-x";
   private static final String WRAPER_TYPE_COCOS2DX_XLUA = "Cocos2d-x_lua";
   private static final String WRAPER_TYPE_FLUTTER = "flutter";
   private static final String WRAPER_TYPE_HYBRID = "hybrid";
   private static final String WRAPER_TYPE_NATIVE = "native";
   private static final String WRAPER_TYPE_PHONEGAP = "phonegap";
   private static final String WRAPER_TYPE_REACTNATIVE = "react-native";
   private static final String WRAPER_TYPE_UNITY = "Unity";
   private static final String WRAPER_TYPE_WEEX = "weex";
   private static boolean debugLog;
   private static boolean isFinish = false;
   public static boolean isInit = false;
   private static Object lockObject = new Object();
   private static OnGetOaidListener mOnGetOaidListener;
   private static boolean preInitComplete = false;
   public static String sAppkey = "";
   public static String sChannel = "";
   public static UMLog umDebugLog = new UMLog();

   private static boolean checkShareSdk(Class<?> var0) {
      boolean var1 = false;

      try {
         var4 = var0.getDeclaredField("isZyb");
      } finally {
         return var1;
      }

      if (var4 != null) {
         var1 = true;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void deleteModuleTag(UMConfigure.BS_TYPE var0, String var1) {
      if (var0 == null) {
         Log.e("UMLog", "传入业务类型枚举值不能为null，deleteModuleTag调用无效，请检查传入参数。");
      } else if (TextUtils.isEmpty(var1)) {
         Log.e("UMLog", "传入key为空，deleteModuleTag调用无效，请检查传入参数。");
      } else {
         try {
            if (var1.trim().getBytes().length > 64) {
               Log.e("UMLog", "传入key长度超限，deleteModuleTag调用无效，请检查传入参数。");
               return;
            }
         } catch (Throwable var43) {
            boolean var10001 = false;
            return;
         }

         int var2;
         try {
            var2 = var0.ordinal();
         } catch (Throwable var42) {
            boolean var48 = false;
            return;
         }

         String var46 = "";

         String[] var3;
         try {
            var3 = BUSINESS_TYPE;
         } catch (Throwable var41) {
            boolean var49 = false;
            return;
         }

         label281: {
            try {
               if (var2 >= var3.length) {
                  break label281;
               }
            } catch (Throwable var45) {
               boolean var50 = false;
               return;
            }

            var46 = var3[var2];
         }

         try {
            if (TextUtils.isEmpty(var46)) {
               Log.e("UMLog", "传入业务类型参数错误，deleteModuleTag调用无效。");
               return;
            }
         } catch (Throwable var44) {
            boolean var51 = false;
            return;
         }

         try {
            StringBuilder var47 = new StringBuilder();
            var47.append(var46);
            var47.append("_");
            var47.append(var1);
            TagHelper.deleteModuleTag(var47.toString());
         } catch (Throwable var40) {
            boolean var52 = false;
            return;
         }
      }
   }

   private static void enterRTDModeIfNeeded(Context var0) {
      if (var0 != null) {
         String var5 = b.a(var0, "um_rtd_conf", "debugkey");
         if (!TextUtils.isEmpty(var5)) {
            long var1;
            String var6;
            label104: {
               String var7 = b.a(var0, "um_rtd_conf", "startTime");
               var6 = b.a(var0, "um_rtd_conf", "period");
               if (!TextUtils.isEmpty(var7)) {
                  label102:
                  try {
                     var1 = Long.valueOf(var7);
                     break label104;
                  } finally {
                     break label102;
                  }
               }

               var1 = 0L;
            }

            long var3;
            label98: {
               if (!TextUtils.isEmpty(var6)) {
                  label96:
                  try {
                     var3 = Long.valueOf(var6);
                     break label98;
                  } finally {
                     break label96;
                  }
               }

               var3 = 0L;
            }

            if (var1 != 0L && var3 != 0L) {
               if (System.currentTimeMillis() - var1 > var3 * 60L * 1000L) {
                  UMRTLog.i("MobclickRT", "--->>> [RTD]本地缓存dk值已经超时，清除缓存数据。");
                  b.a(var0, "um_rtd_conf");
                  if (AnalyticsConfig.isRealTimeDebugMode()) {
                     AnalyticsConfig.turnOffRealTimeDebug();
                  }
               } else {
                  HashMap var14 = new HashMap();
                  var14.put("debugkey", var5);
                  if (!AnalyticsConfig.isRealTimeDebugMode()) {
                     UMRTLog.i("MobclickRT", "--->>> [RTD]本地缓存dk值在有效期内，切换到埋点验证模式。");
                     AnalyticsConfig.turnOnRealTimeDebug(var14);
                  }
               }
            } else {
               UMRTLog.i("MobclickRT", "--->>> [RTD]本地缓存startTime或者duration值无效，清除缓存数据");
               b.a(var0, "um_rtd_conf");
            }
         }
      }
   }

   private static Class<?> getClass(String var0) {
      try {
         var2 = Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         var2 = null;
      }

      return var2;
   }

   private static Object getDecInstanceObject(Class<?> var0) {
      Object var2 = null;
      Object var1 = var2;
      if (var0 != null) {
         try {
            var5 = var0.getDeclaredConstructor();
         } catch (NoSuchMethodException var4) {
            var5 = null;
         }

         var1 = var2;
         if (var5 != null) {
            var5.setAccessible(true);

            try {
               var1 = var5.newInstance();
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException | IllegalArgumentException var3) {
               var1 = var2;
            }
         }
      }

      return var1;
   }

   private static Method getDecMethod(Class<?> var0, String var1, Class<?>[] var2) {
      Method var3 = null;
      Object var4 = null;
      if (var0 != null) {
         try {
            var6 = var0.getDeclaredMethod(var1, var2);
         } catch (NoSuchMethodException var5) {
            var6 = (Method)var4;
         }

         var3 = var6;
         if (var6 != null) {
            var6.setAccessible(true);
            var3 = var6;
         }
      }

      return var3;
   }

   public static boolean getInitStatus() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/UMConfigure.lockObject Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/umeng/commonsdk/UMConfigure.isFinish Z
      // 09: istore 0
      // 0a: aload 1
      // 0b: monitorexit
      // 0c: iload 0
      // 0d: ireturn
      // 0e: astore 2
      // 0f: aload 1
      // 10: monitorexit
      // 11: aload 2
      // 12: athrow
   }

   private static Map<String, String> getModuleTags() {
      Map var0;
      try {
         var0 = TagHelper.getModuleTags();
      } finally {
         ;
      }

      return var0;
   }

   public static void getOaid(Context var0, OnGetOaidListener var1) {
      if (var0 == null) {
         if (debugLog) {
            Log.e("UMConfigure", "context is null !!!");
         }
      } else {
         var0 = var0.getApplicationContext();
         mOnGetOaidListener = var1;
         new Thread(new Runnable(var0) {
            final Context a;

            {
               this.a = var1;
            }

            @Override
            public void run() {
               String var1 = aa.a(this.a);
               if (UMConfigure.mOnGetOaidListener != null) {
                  UMConfigure.mOnGetOaidListener.onGetOaid(var1);
               }
            }
         }).start();
      }
   }

   public static String[] getTestDeviceInfo(Context var0) {
      String[] var1 = new String[2];
      if (var0 != null) {
         try {
            var1[0] = DeviceConfig.getDeviceIdForGeneral(var0);
            var1[1] = DeviceConfig.getMac(var0);
         } catch (Exception var2) {
         }
      }

      return var1;
   }

   public static String getUMIDString(Context var0) {
      return var0 != null ? UMUtils.getUMId(var0.getApplicationContext()) : null;
   }

   public static String getUmengZID(Context var0) {
      return var0 != null ? UMUtils.getZid(var0.getApplicationContext()) : null;
   }

   public static void init(Context var0, int var1, String var2) {
      init(var0, null, null, var1, var2);
   }

   public static void init(Context param0, String param1, String param2, int param3, String param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 003: ifeq 036
      // 006: ldc "UMConfigure"
      // 008: ldc_w "common version is 9.4.2"
      // 00b: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 00e: pop
      // 00f: new java/lang/StringBuilder
      // 012: astore 5
      // 014: aload 5
      // 016: invokespecial java/lang/StringBuilder.<init> ()V
      // 019: aload 5
      // 01b: ldc_w "common type is "
      // 01e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 021: pop
      // 022: aload 5
      // 024: getstatic com/umeng/commonsdk/statistics/SdkVersion.SDK_TYPE I
      // 027: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 02a: pop
      // 02b: ldc "UMConfigure"
      // 02d: aload 5
      // 02f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 032: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 035: pop
      // 036: aload 0
      // 037: ifnonnull 04a
      // 03a: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 03d: ifeq 049
      // 040: ldc "UMConfigure"
      // 042: ldc_w "context is null !!!"
      // 045: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 048: pop
      // 049: return
      // 04a: getstatic com/umeng/commonsdk/UMConfigure.isInit Z
      // 04d: ifeq 060
      // 050: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 053: ifeq 05f
      // 056: ldc "UMConfigure"
      // 058: ldc_w "has inited !!!"
      // 05b: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 05e: pop
      // 05f: return
      // 060: aload 0
      // 061: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 064: astore 5
      // 066: ldc_w "com.umeng.umzid.ZIDManager"
      // 069: invokestatic com/umeng/commonsdk/UMConfigure.getClass (Ljava/lang/String;)Ljava/lang/Class;
      // 06c: ifnonnull 08a
      // 06f: ldc "UMConfigure"
      // 071: ldc_w "--->>> SDK 初始化失败，请检查是否集成umeng-asms-1.2.x.aar库。<<<--- "
      // 074: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 077: pop
      // 078: new com/umeng/commonsdk/UMConfigure$1
      // 07b: astore 6
      // 07d: aload 6
      // 07f: aload 5
      // 081: invokespecial com/umeng/commonsdk/UMConfigure$1.<init> (Landroid/content/Context;)V
      // 084: aload 6
      // 086: invokevirtual com/umeng/commonsdk/UMConfigure$1.start ()V
      // 089: return
      // 08a: ldc_w "com.umeng.message.PushAgent"
      // 08d: invokestatic com/umeng/commonsdk/UMConfigure.getClass (Ljava/lang/String;)Ljava/lang/Class;
      // 090: astore 6
      // 092: aload 6
      // 094: ifnull 0b9
      // 097: aload 6
      // 099: invokestatic com/umeng/commonsdk/UMConfigure.checkShareSdk (Ljava/lang/Class;)Z
      // 09c: ifne 0b9
      // 09f: ldc "UMLog"
      // 0a1: ldc_w "基础组件库9.3.x版本仅支持6.2.0及更高版本推送SDK、7.1.0及更高版本分享SDK。"
      // 0a4: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 0a7: pop
      // 0a8: new com/umeng/commonsdk/UMConfigure$2
      // 0ab: astore 6
      // 0ad: aload 6
      // 0af: aload 5
      // 0b1: invokespecial com/umeng/commonsdk/UMConfigure$2.<init> (Landroid/content/Context;)V
      // 0b4: aload 6
      // 0b6: invokevirtual com/umeng/commonsdk/UMConfigure$2.start ()V
      // 0b9: ldc_w "com.umeng.socialize.UMShareAPI"
      // 0bc: invokestatic com/umeng/commonsdk/UMConfigure.getClass (Ljava/lang/String;)Ljava/lang/Class;
      // 0bf: astore 6
      // 0c1: aload 6
      // 0c3: ifnull 0e8
      // 0c6: aload 6
      // 0c8: invokestatic com/umeng/commonsdk/UMConfigure.checkShareSdk (Ljava/lang/Class;)Z
      // 0cb: ifne 0e8
      // 0ce: ldc "UMLog"
      // 0d0: ldc_w "基础组件库9.3.x版本仅支持6.2.0及更高版本推送SDK、7.1.0及更高版本分享SDK。"
      // 0d3: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 0d6: pop
      // 0d7: new com/umeng/commonsdk/UMConfigure$3
      // 0da: astore 6
      // 0dc: aload 6
      // 0de: aload 5
      // 0e0: invokespecial com/umeng/commonsdk/UMConfigure$3.<init> (Landroid/content/Context;)V
      // 0e3: aload 6
      // 0e5: invokevirtual com/umeng/commonsdk/UMConfigure$3.start ()V
      // 0e8: invokestatic com/umeng/commonsdk/UMConfigure.isPreInit ()Z
      // 0eb: ifne 0fc
      // 0ee: aload 5
      // 0f0: aload 1
      // 0f1: aload 2
      // 0f2: invokestatic com/umeng/commonsdk/UMConfigure.preInit (Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
      // 0f5: invokestatic com/umeng/commonsdk/UMConfigure.isPreInit ()Z
      // 0f8: ifne 0fc
      // 0fb: return
      // 0fc: aload 5
      // 0fe: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 101: invokestatic com/umeng/commonsdk/utils/UMUtils.setAppkey (Landroid/content/Context;Ljava/lang/String;)V
      // 104: aload 5
      // 106: invokestatic com/umeng/commonsdk/utils/UMUtils.getLastAppkey (Landroid/content/Context;)Ljava/lang/String;
      // 109: astore 1
      // 10a: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 10d: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 110: ifne 13b
      // 113: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 116: aload 1
      // 117: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 11a: ifne 13b
      // 11d: aload 1
      // 11e: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 121: ifne 133
      // 124: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 127: ifeq 133
      // 12a: ldc_w "AppKey改变!!!"
      // 12d: bipush 2
      // 12e: ldc ""
      // 130: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;)V
      // 133: aload 5
      // 135: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 138: invokestatic com/umeng/commonsdk/utils/UMUtils.setLastAppkey (Landroid/content/Context;Ljava/lang/String;)V
      // 13b: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 13e: ifeq 171
      // 141: new java/lang/StringBuilder
      // 144: astore 2
      // 145: aload 2
      // 146: invokespecial java/lang/StringBuilder.<init> ()V
      // 149: aload 2
      // 14a: ldc_w "current appkey is "
      // 14d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 150: pop
      // 151: aload 2
      // 152: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 155: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 158: pop
      // 159: aload 2
      // 15a: ldc_w ", last appkey is "
      // 15d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 160: pop
      // 161: aload 2
      // 162: aload 1
      // 163: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 166: pop
      // 167: ldc "UMConfigure"
      // 169: aload 2
      // 16a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 16d: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 170: pop
      // 171: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 174: ifeq 1c0
      // 177: aload 5
      // 179: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppkeyByXML (Landroid/content/Context;)Ljava/lang/String;
      // 17c: astore 2
      // 17d: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 180: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 183: ifne 1c0
      // 186: aload 2
      // 187: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 18a: ifne 1c0
      // 18d: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 190: aload 2
      // 191: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 194: ifne 1c0
      // 197: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 19a: astore 1
      // 19b: ldc_w "请注意：您init接口中设置的AppKey是@，manifest中设置的AppKey是#，init接口设置的AppKey会覆盖manifest中设置的AppKey"
      // 19e: bipush 3
      // 19f: ldc ""
      // 1a1: bipush 2
      // 1a2: anewarray 121
      // 1a5: dup
      // 1a6: bipush 0
      // 1a7: ldc_w "@"
      // 1aa: aastore
      // 1ab: dup
      // 1ac: bipush 1
      // 1ad: ldc_w "#"
      // 1b0: aastore
      // 1b1: bipush 2
      // 1b2: anewarray 121
      // 1b5: dup
      // 1b6: bipush 0
      // 1b7: aload 1
      // 1b8: aastore
      // 1b9: dup
      // 1ba: bipush 1
      // 1bb: aload 2
      // 1bc: aastore
      // 1bd: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V
      // 1c0: aload 5
      // 1c2: getstatic com/umeng/commonsdk/UMConfigure.sChannel Ljava/lang/String;
      // 1c5: invokestatic com/umeng/commonsdk/utils/UMUtils.setChannel (Landroid/content/Context;Ljava/lang/String;)V
      // 1c8: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 1cb: ifeq 1f0
      // 1ce: new java/lang/StringBuilder
      // 1d1: astore 1
      // 1d2: aload 1
      // 1d3: invokespecial java/lang/StringBuilder.<init> ()V
      // 1d6: aload 1
      // 1d7: ldc_w "channel is "
      // 1da: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1dd: pop
      // 1de: aload 1
      // 1df: getstatic com/umeng/commonsdk/UMConfigure.sChannel Ljava/lang/String;
      // 1e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1e5: pop
      // 1e6: ldc "UMConfigure"
      // 1e8: aload 1
      // 1e9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1ec: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 1ef: pop
      // 1f0: ldc_w "com.umeng.analytics.MobclickAgent"
      // 1f3: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 1f6: astore 1
      // 1f7: aload 1
      // 1f8: ifnull 28d
      // 1fb: aload 1
      // 1fc: ldc_w "init"
      // 1ff: bipush 1
      // 200: anewarray 159
      // 203: dup
      // 204: bipush 0
      // 205: ldc_w android/content/Context
      // 208: aastore
      // 209: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 20c: astore 2
      // 20d: aload 2
      // 20e: ifnull 25a
      // 211: aload 2
      // 212: bipush 1
      // 213: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 216: aload 2
      // 217: aload 1
      // 218: bipush 1
      // 219: anewarray 4
      // 21c: dup
      // 21d: bipush 0
      // 21e: aload 5
      // 220: aastore
      // 221: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 224: pop
      // 225: ldc_w "header_first_resume"
      // 228: invokestatic com/umeng/commonsdk/config/FieldManager.allow (Ljava/lang/String;)Z
      // 22b: ifeq 243
      // 22e: ldc "MobclickRT"
      // 230: ldc_w "--->>> FirstResumeTrigger enabled."
      // 233: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 236: aload 5
      // 238: invokestatic com/umeng/analytics/pro/l.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/l;
      // 23b: aload 5
      // 23d: invokevirtual com/umeng/analytics/pro/l.b (Landroid/content/Context;)V
      // 240: goto 24b
      // 243: ldc "MobclickRT"
      // 245: ldc_w "--->>> FirstResumeTrigger disabled."
      // 248: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 24b: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 24e: ifeq 25a
      // 251: ldc_w "统计SDK初始化成功"
      // 254: bipush 2
      // 255: ldc ""
      // 257: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;)V
      // 25a: ldc_w "com.umeng.analytics.game.UMGameAgent"
      // 25d: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 260: ifnull 28d
      // 263: aload 1
      // 264: ldc_w "setGameScenarioType"
      // 267: bipush 1
      // 268: anewarray 159
      // 26b: dup
      // 26c: bipush 0
      // 26d: ldc_w android/content/Context
      // 270: aastore
      // 271: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 274: astore 2
      // 275: aload 2
      // 276: ifnull 28d
      // 279: aload 2
      // 27a: bipush 1
      // 27b: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 27e: aload 2
      // 27f: aload 1
      // 280: bipush 1
      // 281: anewarray 4
      // 284: dup
      // 285: bipush 0
      // 286: aload 5
      // 288: aastore
      // 289: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 28c: pop
      // 28d: getstatic com/umeng/commonsdk/statistics/b.a Ljava/lang/String;
      // 290: ldc_w "e"
      // 293: invokevirtual java/lang/String.indexOf (Ljava/lang/String;)I
      // 296: iflt 2c3
      // 299: ldc_w "com.umeng.analytics.MobclickAgent"
      // 29c: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 29f: astore 2
      // 2a0: aload 2
      // 2a1: ifnull 2c3
      // 2a4: aload 2
      // 2a5: ldc_w "disableExceptionCatch"
      // 2a8: bipush 0
      // 2a9: anewarray 159
      // 2ac: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 2af: astore 1
      // 2b0: aload 1
      // 2b1: ifnull 2c3
      // 2b4: aload 1
      // 2b5: bipush 1
      // 2b6: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 2b9: aload 1
      // 2ba: aload 2
      // 2bb: bipush 0
      // 2bc: anewarray 4
      // 2bf: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 2c2: pop
      // 2c3: ldc_w "com.umeng.message.MessageSharedPrefs"
      // 2c6: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 2c9: astore 1
      // 2ca: aload 1
      // 2cb: ifnull 3df
      // 2ce: aload 1
      // 2cf: ldc_w "getInstance"
      // 2d2: bipush 1
      // 2d3: anewarray 159
      // 2d6: dup
      // 2d7: bipush 0
      // 2d8: ldc_w android/content/Context
      // 2db: aastore
      // 2dc: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 2df: astore 2
      // 2e0: aload 2
      // 2e1: ifnull 3df
      // 2e4: aload 2
      // 2e5: aload 1
      // 2e6: bipush 1
      // 2e7: anewarray 4
      // 2ea: dup
      // 2eb: bipush 0
      // 2ec: aload 5
      // 2ee: aastore
      // 2ef: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 2f2: astore 2
      // 2f3: aload 2
      // 2f4: ifnull 3df
      // 2f7: aload 1
      // 2f8: ldc_w "setMessageAppKey"
      // 2fb: bipush 1
      // 2fc: anewarray 159
      // 2ff: dup
      // 300: bipush 0
      // 301: ldc java/lang/String
      // 303: aastore
      // 304: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 307: astore 6
      // 309: aload 6
      // 30b: ifnull 334
      // 30e: aload 6
      // 310: bipush 1
      // 311: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 314: aload 6
      // 316: aload 2
      // 317: bipush 1
      // 318: anewarray 4
      // 31b: dup
      // 31c: bipush 0
      // 31d: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 320: aastore
      // 321: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 324: pop
      // 325: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 328: ifeq 334
      // 32b: ldc_w "PUSH AppKey设置成功"
      // 32e: bipush 2
      // 32f: ldc ""
      // 331: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;)V
      // 334: aload 1
      // 335: ldc "setMessageChannel"
      // 337: bipush 1
      // 338: anewarray 159
      // 33b: dup
      // 33c: bipush 0
      // 33d: ldc java/lang/String
      // 33f: aastore
      // 340: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 343: astore 6
      // 345: aload 6
      // 347: ifnull 370
      // 34a: aload 6
      // 34c: bipush 1
      // 34d: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 350: aload 6
      // 352: aload 2
      // 353: bipush 1
      // 354: anewarray 4
      // 357: dup
      // 358: bipush 0
      // 359: getstatic com/umeng/commonsdk/UMConfigure.sChannel Ljava/lang/String;
      // 35c: aastore
      // 35d: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 360: pop
      // 361: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 364: ifeq 370
      // 367: ldc_w "PUSH Channel设置成功"
      // 36a: bipush 2
      // 36b: ldc ""
      // 36d: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;)V
      // 370: aload 4
      // 372: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 375: ifeq 37b
      // 378: goto 3df
      // 37b: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 37e: ifeq 3a7
      // 381: new java/lang/StringBuilder
      // 384: astore 6
      // 386: aload 6
      // 388: invokespecial java/lang/StringBuilder.<init> ()V
      // 38b: aload 6
      // 38d: ldc_w "push secret is "
      // 390: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 393: pop
      // 394: aload 6
      // 396: aload 4
      // 398: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 39b: pop
      // 39c: ldc "UMConfigure"
      // 39e: aload 6
      // 3a0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3a3: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 3a6: pop
      // 3a7: aload 1
      // 3a8: ldc_w "setMessageAppSecret"
      // 3ab: bipush 1
      // 3ac: anewarray 159
      // 3af: dup
      // 3b0: bipush 0
      // 3b1: ldc java/lang/String
      // 3b3: aastore
      // 3b4: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 3b7: astore 1
      // 3b8: aload 1
      // 3b9: ifnull 3df
      // 3bc: aload 1
      // 3bd: bipush 1
      // 3be: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 3c1: aload 1
      // 3c2: aload 2
      // 3c3: bipush 1
      // 3c4: anewarray 4
      // 3c7: dup
      // 3c8: bipush 0
      // 3c9: aload 4
      // 3cb: aastore
      // 3cc: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 3cf: pop
      // 3d0: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 3d3: ifeq 3df
      // 3d6: ldc_w "PUSH Secret设置成功"
      // 3d9: bipush 2
      // 3da: ldc ""
      // 3dc: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;)V
      // 3df: ldc_w "com.umeng.socialize.UMShareAPI"
      // 3e2: invokestatic com/umeng/commonsdk/UMConfigure.getClass (Ljava/lang/String;)Ljava/lang/Class;
      // 3e5: astore 1
      // 3e6: aload 1
      // 3e7: ldc "APPKEY"
      // 3e9: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 3ec: invokestatic com/umeng/commonsdk/UMConfigure.setFile (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)V
      // 3ef: aload 1
      // 3f0: ifnull 437
      // 3f3: aload 1
      // 3f4: ldc_w "init"
      // 3f7: bipush 2
      // 3f8: anewarray 159
      // 3fb: dup
      // 3fc: bipush 0
      // 3fd: ldc_w android/content/Context
      // 400: aastore
      // 401: dup
      // 402: bipush 1
      // 403: ldc java/lang/String
      // 405: aastore
      // 406: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 409: astore 2
      // 40a: aload 2
      // 40b: ifnull 437
      // 40e: aload 2
      // 40f: bipush 1
      // 410: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 413: aload 2
      // 414: aload 1
      // 415: bipush 2
      // 416: anewarray 4
      // 419: dup
      // 41a: bipush 0
      // 41b: aload 5
      // 41d: aastore
      // 41e: dup
      // 41f: bipush 1
      // 420: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 423: aastore
      // 424: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 427: pop
      // 428: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 42b: ifeq 437
      // 42e: ldc_w "Share AppKey设置成功"
      // 431: bipush 2
      // 432: ldc ""
      // 434: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;)V
      // 437: iload 3
      // 438: invokestatic com/umeng/commonsdk/statistics/AnalyticsConstants.setDeviceType (I)V
      // 43b: ldc_w "com.umeng.error.UMError"
      // 43e: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 441: astore 2
      // 442: aload 2
      // 443: ifnull 47f
      // 446: aload 2
      // 447: ldc_w "init"
      // 44a: bipush 1
      // 44b: anewarray 159
      // 44e: dup
      // 44f: bipush 0
      // 450: ldc_w android/content/Context
      // 453: aastore
      // 454: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 457: astore 1
      // 458: aload 1
      // 459: ifnull 47f
      // 45c: aload 1
      // 45d: bipush 1
      // 45e: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 461: aload 1
      // 462: aload 2
      // 463: bipush 1
      // 464: anewarray 4
      // 467: dup
      // 468: bipush 0
      // 469: aload 5
      // 46b: aastore
      // 46c: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 46f: pop
      // 470: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 473: ifeq 47f
      // 476: ldc_w "错误分析SDK初始化成功"
      // 479: bipush 2
      // 47a: ldc ""
      // 47c: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;)V
      // 47f: ldc_w "com.umeng.umcrash.UMCrash"
      // 482: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 485: astore 1
      // 486: aload 1
      // 487: ifnull 50c
      // 48a: getstatic com/umeng/commonsdk/statistics/SdkVersion.SDK_TYPE I
      // 48d: bipush 1
      // 48e: if_icmpne 4bd
      // 491: aload 1
      // 492: ldc_w "useIntlServices"
      // 495: bipush 1
      // 496: anewarray 159
      // 499: dup
      // 49a: bipush 0
      // 49b: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 49e: aastore
      // 49f: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 4a2: astore 2
      // 4a3: aload 2
      // 4a4: ifnull 4bd
      // 4a7: aload 2
      // 4a8: bipush 1
      // 4a9: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 4ac: aload 2
      // 4ad: aload 1
      // 4ae: bipush 1
      // 4af: anewarray 4
      // 4b2: dup
      // 4b3: bipush 0
      // 4b4: bipush 1
      // 4b5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4b8: aastore
      // 4b9: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 4bc: pop
      // 4bd: aload 1
      // 4be: ldc_w "init"
      // 4c1: bipush 3
      // 4c2: anewarray 159
      // 4c5: dup
      // 4c6: bipush 0
      // 4c7: ldc_w android/content/Context
      // 4ca: aastore
      // 4cb: dup
      // 4cc: bipush 1
      // 4cd: ldc java/lang/String
      // 4cf: aastore
      // 4d0: dup
      // 4d1: bipush 2
      // 4d2: ldc java/lang/String
      // 4d4: aastore
      // 4d5: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 4d8: astore 2
      // 4d9: aload 2
      // 4da: ifnull 50c
      // 4dd: aload 2
      // 4de: bipush 1
      // 4df: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 4e2: aload 2
      // 4e3: aload 1
      // 4e4: bipush 3
      // 4e5: anewarray 4
      // 4e8: dup
      // 4e9: bipush 0
      // 4ea: aload 5
      // 4ec: aastore
      // 4ed: dup
      // 4ee: bipush 1
      // 4ef: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 4f2: aastore
      // 4f3: dup
      // 4f4: bipush 2
      // 4f5: getstatic com/umeng/commonsdk/UMConfigure.sChannel Ljava/lang/String;
      // 4f8: aastore
      // 4f9: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 4fc: pop
      // 4fd: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 500: ifeq 50c
      // 503: ldc_w "APM SDK初始化成功"
      // 506: bipush 2
      // 507: ldc ""
      // 509: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;)V
      // 50c: ldc_w "com.umeng.vt.facade.EventFacade"
      // 50f: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 512: ldc_w "init"
      // 515: bipush 5
      // 516: anewarray 159
      // 519: dup
      // 51a: bipush 0
      // 51b: ldc_w android/app/Application
      // 51e: aastore
      // 51f: dup
      // 520: bipush 1
      // 521: ldc java/lang/String
      // 523: aastore
      // 524: dup
      // 525: bipush 2
      // 526: ldc java/lang/String
      // 528: aastore
      // 529: dup
      // 52a: bipush 3
      // 52b: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 52e: aastore
      // 52f: dup
      // 530: bipush 4
      // 531: ldc java/lang/String
      // 533: aastore
      // 534: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 537: astore 1
      // 538: aload 1
      // 539: ifnull 56b
      // 53c: aload 1
      // 53d: aconst_null
      // 53e: bipush 5
      // 53f: anewarray 4
      // 542: dup
      // 543: bipush 0
      // 544: aload 5
      // 546: aastore
      // 547: dup
      // 548: bipush 1
      // 549: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 54c: aastore
      // 54d: dup
      // 54e: bipush 2
      // 54f: getstatic com/umeng/commonsdk/UMConfigure.sChannel Ljava/lang/String;
      // 552: aastore
      // 553: dup
      // 554: bipush 3
      // 555: iload 3
      // 556: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 559: aastore
      // 55a: dup
      // 55b: bipush 4
      // 55c: aload 4
      // 55e: aastore
      // 55f: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 562: pop
      // 563: ldc "MobclickRT"
      // 565: ldc_w "--->>>初始化 EventFacade 成功."
      // 568: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 56b: ldc_w "com.umeng.vt.common.VTTracker"
      // 56e: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 571: ldc_w "init"
      // 574: bipush 2
      // 575: anewarray 159
      // 578: dup
      // 579: bipush 0
      // 57a: ldc_w android/app/Application
      // 57d: aastore
      // 57e: dup
      // 57f: bipush 1
      // 580: ldc java/lang/String
      // 582: aastore
      // 583: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 586: astore 1
      // 587: aload 1
      // 588: ifnull 5a8
      // 58b: aload 1
      // 58c: aconst_null
      // 58d: bipush 2
      // 58e: anewarray 4
      // 591: dup
      // 592: bipush 0
      // 593: aload 5
      // 595: aastore
      // 596: dup
      // 597: bipush 1
      // 598: getstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 59b: aastore
      // 59c: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 59f: pop
      // 5a0: ldc "MobclickRT"
      // 5a2: ldc_w "--->>>初始化 VTTracker 成功."
      // 5a5: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 5a8: getstatic com/umeng/commonsdk/UMConfigure.lockObject Ljava/lang/Object;
      // 5ab: astore 1
      // 5ac: aload 1
      // 5ad: monitorenter
      // 5ae: bipush 1
      // 5af: putstatic com/umeng/commonsdk/UMConfigure.isFinish Z
      // 5b2: aload 1
      // 5b3: monitorexit
      // 5b4: aload 5
      // 5b6: invokestatic com/umeng/commonsdk/UMConfigure.needSendZcfgEnv (Landroid/content/Context;)Z
      // 5b9: ifeq 5d8
      // 5bc: ldc "MobclickRT"
      // 5be: ldc_w "--->>> 走零号报文发送逻辑"
      // 5c1: invokestatic com/umeng/commonsdk/debug/UMRTLog.e (Ljava/lang/String;Ljava/lang/String;)V
      // 5c4: aload 5
      // 5c6: ldc_w 32781
      // 5c9: aload 5
      // 5cb: invokestatic com/umeng/commonsdk/internal/b.a (Landroid/content/Context;)Lcom/umeng/commonsdk/internal/b;
      // 5ce: invokevirtual com/umeng/commonsdk/internal/b.a ()Lcom/umeng/commonsdk/internal/c;
      // 5d1: aconst_null
      // 5d2: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 5d5: goto 5f7
      // 5d8: ldc "MobclickRT"
      // 5da: ldc_w "--->>> 走正常逻辑."
      // 5dd: invokestatic com/umeng/commonsdk/debug/UMRTLog.e (Ljava/lang/String;Ljava/lang/String;)V
      // 5e0: invokestatic com/umeng/commonsdk/config/FieldManager.b ()Z
      // 5e3: ifeq 5f7
      // 5e6: aload 5
      // 5e8: ldc_w 32791
      // 5eb: aload 5
      // 5ed: invokestatic com/umeng/commonsdk/internal/b.a (Landroid/content/Context;)Lcom/umeng/commonsdk/internal/b;
      // 5f0: invokevirtual com/umeng/commonsdk/internal/b.a ()Lcom/umeng/commonsdk/internal/c;
      // 5f3: aconst_null
      // 5f4: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 5f7: invokestatic com/umeng/commonsdk/UMConfigure.isDebugLog ()Z
      // 5fa: ifeq 65b
      // 5fd: aload 5
      // 5ff: invokestatic com/umeng/commonsdk/UMConfigureInternation.doSelfCheck (Landroid/content/Context;)V
      // 602: goto 65b
      // 605: astore 2
      // 606: aload 1
      // 607: monitorexit
      // 608: aload 2
      // 609: athrow
      // 60a: astore 2
      // 60b: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 60e: ifeq 65b
      // 611: new java/lang/StringBuilder
      // 614: dup
      // 615: invokespecial java/lang/StringBuilder.<init> ()V
      // 618: astore 1
      // 619: aload 1
      // 61a: ldc_w "init e is "
      // 61d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 620: pop
      // 621: aload 1
      // 622: aload 2
      // 623: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 626: pop
      // 627: ldc "UMConfigure"
      // 629: aload 1
      // 62a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 62d: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 630: pop
      // 631: goto 65b
      // 634: astore 1
      // 635: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 638: ifeq 65b
      // 63b: new java/lang/StringBuilder
      // 63e: dup
      // 63f: invokespecial java/lang/StringBuilder.<init> ()V
      // 642: astore 2
      // 643: aload 2
      // 644: ldc_w "init e is "
      // 647: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 64a: pop
      // 64b: aload 2
      // 64c: aload 1
      // 64d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 650: pop
      // 651: ldc "UMConfigure"
      // 653: aload 2
      // 654: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 657: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 65a: pop
      // 65b: aload 0
      // 65c: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 65f: astore 1
      // 660: ldc_w "com.umeng.cconfig.UMRemoteConfig"
      // 663: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 666: astore 2
      // 667: aload 2
      // 668: ifnull 6bc
      // 66b: aload 2
      // 66c: ldc_w "getInstance"
      // 66f: bipush 0
      // 670: anewarray 159
      // 673: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 676: astore 4
      // 678: aload 4
      // 67a: ifnull 6bc
      // 67d: aload 4
      // 67f: aload 2
      // 680: bipush 0
      // 681: anewarray 4
      // 684: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 687: astore 4
      // 689: aload 4
      // 68b: ifnull 6bc
      // 68e: aload 2
      // 68f: ldc_w "init"
      // 692: bipush 1
      // 693: anewarray 159
      // 696: dup
      // 697: bipush 0
      // 698: ldc_w android/content/Context
      // 69b: aastore
      // 69c: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 69f: astore 2
      // 6a0: aload 2
      // 6a1: ifnull 6bc
      // 6a4: aload 2
      // 6a5: bipush 1
      // 6a6: invokevirtual java/lang/reflect/Method.setAccessible (Z)V
      // 6a9: aload 2
      // 6aa: aload 4
      // 6ac: bipush 1
      // 6ad: anewarray 4
      // 6b0: dup
      // 6b1: bipush 0
      // 6b2: aload 1
      // 6b3: aastore
      // 6b4: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 6b7: pop
      // 6b8: goto 6bc
      // 6bb: astore 1
      // 6bc: aload 0
      // 6bd: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 6c0: invokestatic com/umeng/commonsdk/UMConfigure.enterRTDModeIfNeeded (Landroid/content/Context;)V
      // 6c3: getstatic com/umeng/commonsdk/UMConfigure.isInit Z
      // 6c6: ifne 6cd
      // 6c9: bipush 1
      // 6ca: putstatic com/umeng/commonsdk/UMConfigure.isInit Z
      // 6cd: return
      // 6ce: astore 6
      // 6d0: goto 08a
      // 6d3: astore 6
      // 6d5: goto 0b9
      // 6d8: astore 6
      // 6da: goto 0e8
      // 6dd: astore 1
      // 6de: goto 2c3
      // 6e1: astore 1
      // 6e2: goto 3df
      // 6e5: astore 1
      // 6e6: goto 437
      // 6e9: astore 1
      // 6ea: goto 47f
      // 6ed: astore 1
      // 6ee: goto 50c
      // 6f1: astore 1
      // 6f2: goto 56b
      // 6f5: astore 1
      // 6f6: goto 5a8
   }

   private static void invoke(Method var0, Object var1, Object[] var2) {
      if (var0 != null && var1 != null) {
         try {
            var0.invoke(var1, var2);
         } catch (IllegalAccessException | InvocationTargetException | IllegalArgumentException var3) {
         }
      }
   }

   private static void invoke(Method var0, Object[] var1) {
      if (var0 != null) {
         try {
            var0.invoke(null, var1);
         } catch (IllegalAccessException | InvocationTargetException | IllegalArgumentException var2) {
         }
      }
   }

   public static boolean isDebugLog() {
      return debugLog;
   }

   private static boolean isPreInit() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/UMConfigure.PreInitLock Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: getstatic com/umeng/commonsdk/UMConfigure.preInitComplete Z
      // 09: istore 0
      // 0a: aload 2
      // 0b: monitorexit
      // 0c: iload 0
      // 0d: ireturn
      // 0e: astore 1
      // 0f: aload 2
      // 10: monitorexit
      // 11: aload 1
      // 12: athrow
   }

   public static boolean needSendZcfgEnv(Context var0) {
      File var1 = var0.getFilesDir();
      StringBuilder var2 = new StringBuilder();
      var2.append(var1.getAbsolutePath());
      var2.append(File.separator);
      var2.append("umeng_zcfg_flag");
      return !new File(var2.toString()).exists();
   }

   public static void preInit(Context param0, String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 14
      // 04: getstatic com/umeng/commonsdk/UMConfigure.debugLog Z
      // 07: ifeq 13
      // 0a: ldc "UMConfigure"
      // 0c: ldc_w "preInit: context is null, pls check!"
      // 0f: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 12: pop
      // 13: return
      // 14: aload 0
      // 15: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 18: astore 4
      // 1a: aload 1
      // 1b: astore 3
      // 1c: aload 1
      // 1d: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 20: ifeq 29
      // 23: aload 4
      // 25: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppkeyByXML (Landroid/content/Context;)Ljava/lang/String;
      // 28: astore 3
      // 29: aload 2
      // 2a: astore 0
      // 2b: aload 2
      // 2c: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 2f: ifeq 38
      // 32: aload 4
      // 34: invokestatic com/umeng/commonsdk/utils/UMUtils.getChannelByXML (Landroid/content/Context;)Ljava/lang/String;
      // 37: astore 0
      // 38: aload 0
      // 39: astore 1
      // 3a: aload 0
      // 3b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 3e: ifeq 45
      // 41: ldc_w "Unknown"
      // 44: astore 1
      // 45: aload 3
      // 46: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 49: ifeq 4d
      // 4c: return
      // 4d: aload 3
      // 4e: putstatic com/umeng/commonsdk/UMConfigure.sAppkey Ljava/lang/String;
      // 51: aload 1
      // 52: putstatic com/umeng/commonsdk/UMConfigure.sChannel Ljava/lang/String;
      // 55: aload 4
      // 57: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getInstance (Landroid/content/Context;)Lcom/umeng/commonsdk/service/UMGlobalContext;
      // 5a: pop
      // 5b: aload 4
      // 5d: invokestatic com/umeng/analytics/pro/l.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/l;
      // 60: pop
      // 61: aload 4
      // 63: invokestatic com/umeng/commonsdk/UMConfigure.needSendZcfgEnv (Landroid/content/Context;)Z
      // 66: ifne 71
      // 69: invokestatic com/umeng/commonsdk/config/FieldManager.a ()Lcom/umeng/commonsdk/config/FieldManager;
      // 6c: aload 4
      // 6e: invokevirtual com/umeng/commonsdk/config/FieldManager.a (Landroid/content/Context;)V
      // 71: getstatic com/umeng/commonsdk/UMConfigure.PreInitLock Ljava/lang/Object;
      // 74: astore 0
      // 75: aload 0
      // 76: monitorenter
      // 77: bipush 1
      // 78: putstatic com/umeng/commonsdk/UMConfigure.preInitComplete Z
      // 7b: aload 0
      // 7c: monitorexit
      // 7d: return
      // 7e: astore 1
      // 7f: aload 0
      // 80: monitorexit
      // 81: aload 1
      // 82: athrow
   }

   private static void setCheckDevice(boolean var0) {
      AnalyticsConstants.CHECK_DEVICE = var0;
   }

   public static void setEncryptEnabled(boolean var0) {
      com.umeng.commonsdk.statistics.b.a(var0);
   }

   private static void setFile(Class<?> var0, String var1, String var2) {
      if (var0 != null) {
         try {
            var0.getField(var1).set(var1, var2);
         } catch (Exception var3) {
         }
      }
   }

   private static void setFile(Class<?> var0, String var1, boolean var2) {
      if (var0 != null) {
         try {
            var0.getField(var1).set(var1, var2);
         } catch (Exception var3) {
         }
      }
   }

   private static void setLatencyWindow(long var0) {
      com.umeng.commonsdk.statistics.a.c = (int)var0 * 1000;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setLogEnabled(boolean var0) {
      Exception var8;
      try {
         try {
            debugLog = var0;
            MLog.DEBUG = var0;
            Class var7 = getClass("com.umeng.message.PushAgent");
            var8 = (Exception)getDecInstanceObject(var7);
            invoke(getDecMethod(var7, "setDebugMode", new Class[]{boolean.class}), var8, new Object[]{var0});
            setFile(getClass("com.umeng.socialize.Config"), "DEBUG", var0);
            invoke(getDecMethod(getClass("com.umeng.umcrash.UMCrash"), "setDebug", new Class[]{boolean.class}), new Object[]{var0});
            return;
         } catch (Exception var5) {
            var8 = var5;
         }
      } catch (Throwable var6) {
         if (debugLog) {
            StringBuilder var2 = new StringBuilder();
            var2.append("set log enabled e is ");
            var2.append(var6);
            Log.e("UMConfigure", var2.toString());
         }

         return;
      }

      if (debugLog) {
         StringBuilder var1 = new StringBuilder();
         var1.append("set log enabled e is ");
         var1.append(var8);
         Log.e("UMConfigure", var1.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void setModuleTag(UMConfigure.BS_TYPE var0, String var1, String var2) {
      if (var0 == null) {
         try {
            Log.e("UMLog", "传入业务类型枚举值不能为null，setModuleTag调用无效，请检查传入参数。");
            return;
         } catch (Throwable var105) {
            boolean var125 = false;
            return;
         }
      } else {
         label622: {
            label610:
            try {
               if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
                  break label610;
               }
               break label622;
            } catch (Throwable var114) {
               boolean var10001 = false;
               return;
            }

            try {
               if (var1.trim().getBytes().length > 64) {
                  Log.e("UMLog", "传入key长度超限，setModuleTag调用无效，请检查传入参数。");
                  return;
               }
            } catch (Throwable var110) {
               boolean var118 = false;
               return;
            }

            try {
               if (var2.trim().getBytes().length > 128) {
                  Log.e("UMLog", "传入value长度超限，setModuleTag调用无效，请检查传入参数。");
                  return;
               }
            } catch (Throwable var113) {
               boolean var119 = false;
               return;
            }

            int var3;
            try {
               var3 = var0.ordinal();
            } catch (Throwable var109) {
               boolean var120 = false;
               return;
            }

            String var115 = "";

            String[] var4;
            try {
               var4 = BUSINESS_TYPE;
            } catch (Throwable var108) {
               boolean var121 = false;
               return;
            }

            label594: {
               try {
                  if (var3 >= var4.length) {
                     break label594;
                  }
               } catch (Throwable var112) {
                  boolean var122 = false;
                  return;
               }

               var115 = var4[var3];
            }

            try {
               if (TextUtils.isEmpty(var115)) {
                  Log.e("UMLog", "传入业务类型参数错误，setModuleTag调用无效。");
                  return;
               }
            } catch (Throwable var111) {
               boolean var123 = false;
               return;
            }

            try {
               StringBuilder var116 = new StringBuilder();
               var116.append(var115);
               var116.append("_");
               var116.append(var1);
               TagHelper.setModuleTag(var116.toString(), var2);
               return;
            } catch (Throwable var106) {
               boolean var124 = false;
               return;
            }
         }

         try {
            Log.e("UMLog", "传入key或value为空，setModuleTag调用无效，请检查传入参数。");
         } catch (Throwable var107) {
            boolean var117 = false;
            return;
         }
      }
   }

   public static void setProcessEvent(boolean var0) {
      AnalyticsConstants.SUB_PROCESS_EVENT = var0;
   }

   private static void setWraperType(String var0, String var1) {
      if (!TextUtils.isEmpty(var0)) {
         if (var0.equals("native")) {
            com.umeng.commonsdk.stateless.a.a = "native";
            com.umeng.commonsdk.statistics.a.a = "native";
         } else if (var0.equals("Cocos2d-x")) {
            com.umeng.commonsdk.stateless.a.a = "Cocos2d-x";
            com.umeng.commonsdk.statistics.a.a = "Cocos2d-x";
         } else if (var0.equals("Cocos2d-x_lua")) {
            com.umeng.commonsdk.stateless.a.a = "Cocos2d-x_lua";
            com.umeng.commonsdk.statistics.a.a = "Cocos2d-x_lua";
         } else if (var0.equals("Unity")) {
            com.umeng.commonsdk.stateless.a.a = "Unity";
            com.umeng.commonsdk.statistics.a.a = "Unity";
         } else if (var0.equals("react-native")) {
            com.umeng.commonsdk.stateless.a.a = "react-native";
            com.umeng.commonsdk.statistics.a.a = "react-native";
         } else if (var0.equals("phonegap")) {
            com.umeng.commonsdk.stateless.a.a = "phonegap";
            com.umeng.commonsdk.statistics.a.a = "phonegap";
         } else if (var0.equals("weex")) {
            com.umeng.commonsdk.stateless.a.a = "weex";
            com.umeng.commonsdk.statistics.a.a = "weex";
         } else if (var0.equals("hybrid")) {
            com.umeng.commonsdk.stateless.a.a = "hybrid";
            com.umeng.commonsdk.statistics.a.a = "hybrid";
         } else if (var0.equals("flutter")) {
            com.umeng.commonsdk.stateless.a.a = "flutter";
            com.umeng.commonsdk.statistics.a.a = "flutter";
         }
      }

      if (!TextUtils.isEmpty(var1)) {
         com.umeng.commonsdk.stateless.a.b = var1;
         com.umeng.commonsdk.statistics.a.b = var1;
      }
   }

   public static enum BS_TYPE {
      ABTEST,
      APM,
      GAME,
      PUSH,
      SHARE,
      ULINK,
      UREC,
      USMS,
      UVERIFY,
      ZID;

      private static final UMConfigure.BS_TYPE[] a;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         UMConfigure.BS_TYPE var4 = new UMConfigure.BS_TYPE();
         APM = var4;
         UMConfigure.BS_TYPE var6 = new UMConfigure.BS_TYPE();
         PUSH = var6;
         UMConfigure.BS_TYPE var2 = new UMConfigure.BS_TYPE();
         SHARE = var2;
         UMConfigure.BS_TYPE var1 = new UMConfigure.BS_TYPE();
         ULINK = var1;
         UMConfigure.BS_TYPE var5 = new UMConfigure.BS_TYPE();
         UVERIFY = var5;
         UMConfigure.BS_TYPE var0 = new UMConfigure.BS_TYPE();
         USMS = var0;
         UMConfigure.BS_TYPE var3 = new UMConfigure.BS_TYPE();
         UREC = var3;
         UMConfigure.BS_TYPE var8 = new UMConfigure.BS_TYPE();
         ABTEST = var8;
         UMConfigure.BS_TYPE var9 = new UMConfigure.BS_TYPE();
         GAME = var9;
         UMConfigure.BS_TYPE var7 = new UMConfigure.BS_TYPE();
         ZID = var7;
         a = new UMConfigure.BS_TYPE[]{var4, var6, var2, var1, var5, var0, var3, var8, var9, var7};
      }
   }
}
