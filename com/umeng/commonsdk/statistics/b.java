package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.d;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.e;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Iterator;
import org.json.JSONObject;

public class b {
   public static String a;
   public static String b;
   private static final String c = "EnvelopeManager";
   private static final String d = "debug.umeng.umTaskId";
   private static final String e = "debug.umeng.umCaseId";
   private static final String f = "empty";
   private static String g;
   private static String h;
   private static String i;
   private static boolean k;
   private int j = 0;

   private int a(Context var1, Envelope var2, String var3, String var4, String var5) {
      if (var1 != null && var2 != null && !TextUtils.isEmpty(var3)) {
         String var6 = var4;
         if (TextUtils.isEmpty(var4)) {
            var6 = DeviceConfig.getAppVersionName(var1);
         }

         var5 = com.umeng.commonsdk.stateless.d.b(var5);
         StringBuilder var8 = new StringBuilder();
         var8.append(var3);
         var8.append("&&");
         var8.append(var6);
         var8.append("_");
         var8.append(System.currentTimeMillis());
         var8.append("_");
         var8.append(var5);
         var8.append(".log");
         byte[] var7 = var2.toBinary();
         return !var3.startsWith("z") && !var3.startsWith("i") && !var3.startsWith("a") && !var3.startsWith("t")
            ? com.umeng.commonsdk.stateless.d.a(var1, ".emitter", var8.toString(), var7)
            : UMFrUtils.saveEnvelopeFile(var1, var8.toString(), var7);
      } else {
         return 101;
      }
   }

   public static long a(Context var0) {
      long var1 = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
      if (ULog.DEBUG) {
         StringBuilder var3 = new StringBuilder();
         var3.append("free size is ");
         var3.append(var1);
         Log.i("EnvelopeManager", var3.toString());
      }

      return var1;
   }

   private Envelope a(Context var1, byte[] var2) {
      String var5 = UMEnvelopeBuild.imprintProperty(var1, "codex", null);
      byte var4 = -1;
      int var3 = var4;

      try {
         if (!TextUtils.isEmpty(var5)) {
            var3 = Integer.valueOf(var5);
         }
      } catch (NumberFormatException var6) {
         UMCrashManager.reportCrash(var1, var6);
         var3 = var4;
      }

      Envelope var7;
      if (var3 == 0) {
         var7 = Envelope.genEnvelope(var1, UMUtils.getAppkey(var1), var2);
      } else if (var3 == 1) {
         var7 = Envelope.genEncryptEnvelope(var1, UMUtils.getAppkey(var1), var2);
      } else if (k) {
         var7 = Envelope.genEncryptEnvelope(var1, UMUtils.getAppkey(var1), var2);
      } else {
         var7 = Envelope.genEnvelope(var1, UMUtils.getAppkey(var1), var2);
      }

      return var7;
   }

   private JSONObject a(int var1, JSONObject var2) {
      if (var2 != null) {
         try {
            var2.put("exception", var1);
         } catch (Exception var4) {
         }

         return var2;
      } else {
         JSONObject var3 = new JSONObject();

         try {
            var3.put("exception", var1);
         } catch (Exception var5) {
         }

         return var3;
      }
   }

   private JSONObject a(JSONObject var1, JSONObject var2) {
      if (var1 != null && var2 != null && var1.opt("header") != null && var1.opt("header") instanceof JSONObject) {
         JSONObject var3 = (JSONObject)var1.opt("header");
         Iterator var4 = var2.keys();

         while (var4.hasNext()) {
            Object var5 = var4.next();
            if (var5 != null && var5 instanceof String) {
               var5 = (String)var5;
               if (var5 != null && var2.opt((String)var5) != null) {
                  try {
                     var3.put((String)var5, var2.opt((String)var5));
                     if (var5.equals("vertical_type") && var2.opt((String)var5) instanceof Integer) {
                        this.j = (Integer)var2.opt((String)var5);
                     }
                  } catch (Exception var6) {
                  }
               }
            }
         }
      }

      return var1;
   }

   public static void a() {
      if (i != null) {
         i = null;
         com.umeng.commonsdk.statistics.idtracking.e.a();
      }
   }

   public static void a(boolean var0) {
      k = var0;
   }

   private static JSONObject b(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 004: astore 6
      // 006: getstatic com/umeng/commonsdk/statistics/b.i Ljava/lang/String;
      // 009: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 00c: istore 2
      // 00d: iload 2
      // 00e: ifne 025
      // 011: new org/json/JSONObject
      // 014: astore 3
      // 015: aload 3
      // 016: getstatic com/umeng/commonsdk/statistics/b.i Ljava/lang/String;
      // 019: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 01c: goto 343
      // 01f: astore 3
      // 020: aconst_null
      // 021: astore 3
      // 022: goto 343
      // 025: invokestatic com/umeng/commonsdk/utils/UMUtils.saveSDKComponent ()V
      // 028: new org/json/JSONObject
      // 02b: astore 4
      // 02d: aload 4
      // 02f: invokespecial org/json/JSONObject.<init> ()V
      // 032: aload 4
      // 034: ldc "app_signature"
      // 036: aload 0
      // 037: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getAppMD5Signature (Landroid/content/Context;)Ljava/lang/String;
      // 03a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 03d: pop
      // 03e: aload 4
      // 040: ldc "app_sig_sha1"
      // 042: aload 0
      // 043: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getAppSHA1Key (Landroid/content/Context;)Ljava/lang/String;
      // 046: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 049: pop
      // 04a: aload 4
      // 04c: ldc "app_sig_sha"
      // 04e: aload 0
      // 04f: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getAppHashKey (Landroid/content/Context;)Ljava/lang/String;
      // 052: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 055: pop
      // 056: aload 4
      // 058: ldc "app_version"
      // 05a: aload 0
      // 05b: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getAppVersionName (Landroid/content/Context;)Ljava/lang/String;
      // 05e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 061: pop
      // 062: aload 4
      // 064: ldc "version_code"
      // 066: aload 0
      // 067: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getAppVersionCode (Landroid/content/Context;)Ljava/lang/String;
      // 06a: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 06d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 070: pop
      // 071: aload 4
      // 073: ldc_w "idmd5"
      // 076: aload 0
      // 077: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getDeviceIdUmengMD5 (Landroid/content/Context;)Ljava/lang/String;
      // 07a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 07d: pop
      // 07e: aload 4
      // 080: ldc_w "cpu"
      // 083: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getCPU ()Ljava/lang/String;
      // 086: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 089: pop
      // 08a: aload 0
      // 08b: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getMCCMNC (Landroid/content/Context;)Ljava/lang/String;
      // 08e: astore 3
      // 08f: aload 3
      // 090: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 093: istore 2
      // 094: iload 2
      // 095: ifne 0a9
      // 098: aload 4
      // 09a: ldc_w "mccmnc"
      // 09d: aload 3
      // 09e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0a1: pop
      // 0a2: aload 3
      // 0a3: putstatic com/umeng/commonsdk/statistics/b.b Ljava/lang/String;
      // 0a6: goto 0b4
      // 0a9: aload 4
      // 0ab: ldc_w "mccmnc"
      // 0ae: ldc ""
      // 0b0: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0b3: pop
      // 0b4: aload 0
      // 0b5: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getSubOSName (Landroid/content/Context;)Ljava/lang/String;
      // 0b8: astore 3
      // 0b9: aload 3
      // 0ba: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0bd: ifne 0ca
      // 0c0: aload 4
      // 0c2: ldc_w "sub_os_name"
      // 0c5: aload 3
      // 0c6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0c9: pop
      // 0ca: aload 0
      // 0cb: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getSubOSVersion (Landroid/content/Context;)Ljava/lang/String;
      // 0ce: astore 3
      // 0cf: aload 3
      // 0d0: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0d3: ifne 0e0
      // 0d6: aload 4
      // 0d8: ldc_w "sub_os_version"
      // 0db: aload 3
      // 0dc: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0df: pop
      // 0e0: aload 0
      // 0e1: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getDeviceType (Landroid/content/Context;)Ljava/lang/String;
      // 0e4: astore 3
      // 0e5: aload 3
      // 0e6: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0e9: ifne 0f6
      // 0ec: aload 4
      // 0ee: ldc_w "device_type"
      // 0f1: aload 3
      // 0f2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0f5: pop
      // 0f6: aload 4
      // 0f8: ldc_w "package_name"
      // 0fb: aload 0
      // 0fc: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getPackageName (Landroid/content/Context;)Ljava/lang/String;
      // 0ff: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 102: pop
      // 103: aload 4
      // 105: ldc_w "sdk_type"
      // 108: ldc_w "Android"
      // 10b: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 10e: pop
      // 10f: aload 4
      // 111: ldc_w "device_id"
      // 114: aload 0
      // 115: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getDeviceId (Landroid/content/Context;)Ljava/lang/String;
      // 118: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 11b: pop
      // 11c: aload 4
      // 11e: ldc_w "device_model"
      // 121: getstatic android/os/Build.MODEL Ljava/lang/String;
      // 124: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 127: pop
      // 128: aload 4
      // 12a: ldc_w "device_board"
      // 12d: getstatic android/os/Build.BOARD Ljava/lang/String;
      // 130: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 133: pop
      // 134: aload 4
      // 136: ldc_w "device_brand"
      // 139: getstatic android/os/Build.BRAND Ljava/lang/String;
      // 13c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 13f: pop
      // 140: aload 4
      // 142: ldc_w "device_manutime"
      // 145: getstatic android/os/Build.TIME J
      // 148: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 14b: pop
      // 14c: aload 4
      // 14e: ldc_w "device_manufacturer"
      // 151: getstatic android/os/Build.MANUFACTURER Ljava/lang/String;
      // 154: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 157: pop
      // 158: aload 4
      // 15a: ldc_w "device_manuid"
      // 15d: getstatic android/os/Build.ID Ljava/lang/String;
      // 160: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 163: pop
      // 164: aload 4
      // 166: ldc_w "device_name"
      // 169: getstatic android/os/Build.DEVICE Ljava/lang/String;
      // 16c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 16f: pop
      // 170: aload 4
      // 172: ldc_w "os_version"
      // 175: getstatic android/os/Build$VERSION.RELEASE Ljava/lang/String;
      // 178: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 17b: pop
      // 17c: aload 4
      // 17e: ldc_w "os"
      // 181: ldc_w "Android"
      // 184: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 187: pop
      // 188: aload 0
      // 189: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getResolutionArray (Landroid/content/Context;)[I
      // 18c: astore 5
      // 18e: aload 5
      // 190: ifnull 1c2
      // 193: new java/lang/StringBuilder
      // 196: astore 3
      // 197: aload 3
      // 198: invokespecial java/lang/StringBuilder.<init> ()V
      // 19b: aload 3
      // 19c: aload 5
      // 19e: bipush 1
      // 19f: iaload
      // 1a0: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 1a3: pop
      // 1a4: aload 3
      // 1a5: ldc_w "*"
      // 1a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1ab: pop
      // 1ac: aload 3
      // 1ad: aload 5
      // 1af: bipush 0
      // 1b0: iaload
      // 1b1: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 1b4: pop
      // 1b5: aload 4
      // 1b7: ldc_w "resolution"
      // 1ba: aload 3
      // 1bb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1be: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1c1: pop
      // 1c2: aload 4
      // 1c4: ldc_w "mc"
      // 1c7: aload 0
      // 1c8: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getMac (Landroid/content/Context;)Ljava/lang/String;
      // 1cb: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1ce: pop
      // 1cf: aload 4
      // 1d1: ldc_w "timezone"
      // 1d4: aload 0
      // 1d5: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getTimeZone (Landroid/content/Context;)I
      // 1d8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 1db: pop
      // 1dc: aload 0
      // 1dd: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getLocaleInfo (Landroid/content/Context;)[Ljava/lang/String;
      // 1e0: astore 3
      // 1e1: aload 4
      // 1e3: ldc_w "country"
      // 1e6: aload 3
      // 1e7: bipush 0
      // 1e8: aaload
      // 1e9: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1ec: pop
      // 1ed: aload 4
      // 1ef: ldc_w "language"
      // 1f2: aload 3
      // 1f3: bipush 1
      // 1f4: aaload
      // 1f5: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1f8: pop
      // 1f9: aload 4
      // 1fb: ldc_w "carrier"
      // 1fe: aload 0
      // 1ff: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getNetworkOperatorName (Landroid/content/Context;)Ljava/lang/String;
      // 202: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 205: pop
      // 206: aload 4
      // 208: ldc_w "display_name"
      // 20b: aload 0
      // 20c: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getAppName (Landroid/content/Context;)Ljava/lang/String;
      // 20f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 212: pop
      // 213: aload 0
      // 214: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getNetworkAccessMode (Landroid/content/Context;)[Ljava/lang/String;
      // 217: astore 3
      // 218: ldc_w "Wi-Fi"
      // 21b: aload 3
      // 21c: bipush 0
      // 21d: aaload
      // 21e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 221: istore 2
      // 222: iload 2
      // 223: ifeq 235
      // 226: aload 4
      // 228: ldc_w "access"
      // 22b: ldc_w "wifi"
      // 22e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 231: pop
      // 232: goto 25c
      // 235: ldc_w "2G/3G"
      // 238: aload 3
      // 239: bipush 0
      // 23a: aaload
      // 23b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 23e: ifeq 250
      // 241: aload 4
      // 243: ldc_w "access"
      // 246: ldc_w "2G/3G"
      // 249: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 24c: pop
      // 24d: goto 25c
      // 250: aload 4
      // 252: ldc_w "access"
      // 255: ldc_w "unknow"
      // 258: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 25b: pop
      // 25c: ldc ""
      // 25e: aload 3
      // 25f: bipush 1
      // 260: aaload
      // 261: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 264: ifne 273
      // 267: aload 4
      // 269: ldc_w "access_subtype"
      // 26c: aload 3
      // 26d: bipush 1
      // 26e: aaload
      // 26f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 272: pop
      // 273: aload 0
      // 274: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.isHarmony (Landroid/content/Context;)Z
      // 277: istore 2
      // 278: iload 2
      // 279: ifeq 28b
      // 27c: aload 4
      // 27e: ldc_w "others_OS"
      // 281: ldc_w "harmony"
      // 284: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 287: pop
      // 288: goto 297
      // 28b: aload 4
      // 28d: ldc_w "others_OS"
      // 290: ldc_w "Android"
      // 293: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 296: pop
      // 297: ldc_w "header_local_ip"
      // 29a: invokestatic com/umeng/commonsdk/config/FieldManager.allow (Ljava/lang/String;)Z
      // 29d: ifeq 2ad
      // 2a0: aload 4
      // 2a2: ldc_w "local_ip"
      // 2a5: aload 0
      // 2a6: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getIPAddress (Landroid/content/Context;)Ljava/lang/String;
      // 2a9: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 2ac: pop
      // 2ad: aload 4
      // 2af: ldc_w "network_type"
      // 2b2: aload 0
      // 2b3: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getNetworkType (Landroid/content/Context;)I
      // 2b6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 2b9: pop
      // 2ba: aload 4
      // 2bc: ldc_w "com_ver"
      // 2bf: ldc_w "9.4.2"
      // 2c2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 2c5: pop
      // 2c6: aload 4
      // 2c8: ldc_w "com_type"
      // 2cb: getstatic com/umeng/commonsdk/statistics/SdkVersion.SDK_TYPE I
      // 2ce: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 2d1: pop
      // 2d2: aload 4
      // 2d4: ldc_w "mini_ver"
      // 2d7: ldc_w "1"
      // 2da: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 2dd: pop
      // 2de: getstatic com/umeng/commonsdk/statistics/b.a Ljava/lang/String;
      // 2e1: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 2e4: ifne 2f3
      // 2e7: aload 4
      // 2e9: ldc_w "module"
      // 2ec: getstatic com/umeng/commonsdk/statistics/b.a Ljava/lang/String;
      // 2ef: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 2f2: pop
      // 2f3: aload 4
      // 2f5: ldc_w "api_level"
      // 2f8: getstatic android/os/Build$VERSION.SDK_INT I
      // 2fb: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 2fe: pop
      // 2ff: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_REC_VERSION_NAME Ljava/lang/String;
      // 302: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 305: ifne 314
      // 308: aload 4
      // 30a: ldc_w "urec_ver"
      // 30d: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_REC_VERSION_NAME Ljava/lang/String;
      // 310: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 313: pop
      // 314: aload 0
      // 315: invokestatic com/umeng/commonsdk/utils/UMUtils.getUUIDForZid (Landroid/content/Context;)Ljava/lang/String;
      // 318: astore 5
      // 31a: aload 5
      // 31c: astore 3
      // 31d: aload 5
      // 31f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 322: ifeq 32e
      // 325: aload 0
      // 326: invokestatic com/umeng/commonsdk/utils/UMUtils.setUUIDForZid (Landroid/content/Context;)V
      // 329: aload 0
      // 32a: invokestatic com/umeng/commonsdk/utils/UMUtils.getUUIDForZid (Landroid/content/Context;)Ljava/lang/String;
      // 32d: astore 3
      // 32e: aload 4
      // 330: ldc_w "session_id"
      // 333: aload 3
      // 334: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 337: pop
      // 338: aload 4
      // 33a: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 33d: putstatic com/umeng/commonsdk/statistics/b.i Ljava/lang/String;
      // 340: aload 4
      // 342: astore 3
      // 343: aload 3
      // 344: ifnonnull 349
      // 347: aconst_null
      // 348: areturn
      // 349: aload 3
      // 34a: ldc_w "oaid_required_time"
      // 34d: aload 0
      // 34e: invokestatic com/umeng/commonsdk/utils/UMUtils.getOaidRequiredTime (Landroid/content/Context;)Ljava/lang/String;
      // 351: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 354: pop
      // 355: aload 3
      // 356: ldc_w "successful_requests"
      // 359: aload 6
      // 35b: ldc_w "successful_request"
      // 35e: bipush 0
      // 35f: invokeinterface android/content/SharedPreferences.getInt (Ljava/lang/String;I)I 3
      // 364: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 367: pop
      // 368: aload 3
      // 369: ldc_w "failed_requests"
      // 36c: aload 6
      // 36e: ldc_w "failed_requests"
      // 371: bipush 0
      // 372: invokeinterface android/content/SharedPreferences.getInt (Ljava/lang/String;I)I 3
      // 377: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 37a: pop
      // 37b: aload 3
      // 37c: ldc_w "req_time"
      // 37f: aload 6
      // 381: ldc_w "last_request_spent_ms"
      // 384: bipush 0
      // 385: invokeinterface android/content/SharedPreferences.getInt (Ljava/lang/String;I)I 3
      // 38a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 38d: pop
      // 38e: aload 0
      // 38f: invokestatic com/umeng/commonsdk/utils/UMUtils.getZid (Landroid/content/Context;)Ljava/lang/String;
      // 392: astore 4
      // 394: aload 4
      // 396: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 399: ifne 3a6
      // 39c: aload 3
      // 39d: ldc_w "zid"
      // 3a0: aload 4
      // 3a2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3a5: pop
      // 3a6: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_ASMS_VERSION Ljava/lang/String;
      // 3a9: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 3ac: ifne 3ba
      // 3af: aload 3
      // 3b0: ldc_w "zid_sdk_version"
      // 3b3: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_ASMS_VERSION Ljava/lang/String;
      // 3b6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3b9: pop
      // 3ba: aload 3
      // 3bb: ldc_w "channel"
      // 3be: aload 0
      // 3bf: invokestatic com/umeng/commonsdk/utils/UMUtils.getChannel (Landroid/content/Context;)Ljava/lang/String;
      // 3c2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3c5: pop
      // 3c6: aload 3
      // 3c7: ldc_w "appkey"
      // 3ca: aload 0
      // 3cb: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppkey (Landroid/content/Context;)Ljava/lang/String;
      // 3ce: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3d1: pop
      // 3d2: aload 0
      // 3d3: invokestatic com/umeng/commonsdk/utils/UMUtils.getDeviceToken (Landroid/content/Context;)Ljava/lang/String;
      // 3d6: astore 4
      // 3d8: aload 4
      // 3da: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 3dd: ifne 3f5
      // 3e0: aload 3
      // 3e1: ldc_w "devicetoken"
      // 3e4: aload 4
      // 3e6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3e9: pop
      // 3ea: goto 3f5
      // 3ed: astore 4
      // 3ef: aload 0
      // 3f0: aload 4
      // 3f2: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 3f5: aload 0
      // 3f6: ldc_w "umid"
      // 3f9: aconst_null
      // 3fa: invokestatic com/umeng/commonsdk/framework/UMEnvelopeBuild.imprintProperty (Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 3fd: astore 4
      // 3ff: aload 4
      // 401: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 404: ifne 41c
      // 407: aload 3
      // 408: ldc_w "umid"
      // 40b: aload 4
      // 40d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 410: pop
      // 411: goto 41c
      // 414: astore 4
      // 416: aload 0
      // 417: aload 4
      // 419: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 41c: aload 3
      // 41d: ldc_w "wrapper_type"
      // 420: getstatic com/umeng/commonsdk/statistics/a.a Ljava/lang/String;
      // 423: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 426: pop
      // 427: aload 3
      // 428: ldc_w "wrapper_version"
      // 42b: getstatic com/umeng/commonsdk/statistics/a.b Ljava/lang/String;
      // 42e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 431: pop
      // 432: aload 0
      // 433: invokestatic com/umeng/commonsdk/utils/UMUtils.getTargetSdkVersion (Landroid/content/Context;)I
      // 436: istore 1
      // 437: aload 0
      // 438: ldc_w "android.permission.READ_PHONE_STATE"
      // 43b: invokestatic com/umeng/commonsdk/utils/UMUtils.checkPermission (Landroid/content/Context;Ljava/lang/String;)Z
      // 43e: istore 2
      // 43f: aload 3
      // 440: ldc_w "targetSdkVer"
      // 443: iload 1
      // 444: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 447: pop
      // 448: iload 2
      // 449: ifeq 45a
      // 44c: aload 3
      // 44d: ldc_w "rps_pr"
      // 450: ldc_w "yes"
      // 453: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 456: pop
      // 457: goto 465
      // 45a: aload 3
      // 45b: ldc_w "rps_pr"
      // 45e: ldc_w "no"
      // 461: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 464: pop
      // 465: invokestatic com/umeng/commonsdk/statistics/b.b ()Z
      // 468: ifeq 481
      // 46b: aload 3
      // 46c: ldc_w "umTaskId"
      // 46f: getstatic com/umeng/commonsdk/statistics/b.g Ljava/lang/String;
      // 472: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 475: pop
      // 476: aload 3
      // 477: ldc_w "umCaseId"
      // 47a: getstatic com/umeng/commonsdk/statistics/b.h Ljava/lang/String;
      // 47d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 480: pop
      // 481: invokestatic com/umeng/commonsdk/statistics/TagHelper.getModuleTags ()Ljava/util/Map;
      // 484: astore 5
      // 486: aload 5
      // 488: ifnull 4ea
      // 48b: aload 5
      // 48d: invokeinterface java/util/Map.size ()I 1
      // 492: ifle 4ea
      // 495: new org/json/JSONObject
      // 498: astore 4
      // 49a: aload 4
      // 49c: invokespecial org/json/JSONObject.<init> ()V
      // 49f: aload 5
      // 4a1: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 4a6: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 4ab: astore 5
      // 4ad: aload 5
      // 4af: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4b4: ifeq 4e0
      // 4b7: aload 5
      // 4b9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4be: checkcast java/util/Map$Entry
      // 4c1: astore 6
      // 4c3: aload 4
      // 4c5: aload 6
      // 4c7: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 4cc: checkcast java/lang/String
      // 4cf: aload 6
      // 4d1: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 4d6: checkcast java/lang/String
      // 4d9: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 4dc: pop
      // 4dd: goto 4ad
      // 4e0: aload 3
      // 4e1: ldc_w "module_tag"
      // 4e4: aload 4
      // 4e6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 4e9: pop
      // 4ea: invokestatic com/umeng/analytics/AnalyticsConfig.getRealTimeDebugKey ()Ljava/lang/String;
      // 4ed: astore 4
      // 4ef: aload 4
      // 4f1: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 4f4: ifne 501
      // 4f7: aload 3
      // 4f8: ldc_w "dk"
      // 4fb: aload 4
      // 4fd: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 500: pop
      // 501: new org/json/JSONObject
      // 504: astore 4
      // 506: aload 4
      // 508: invokespecial org/json/JSONObject.<init> ()V
      // 50b: aload 4
      // 50d: ldc_w "i_ver"
      // 510: ldc_w "1.2.0"
      // 513: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 516: pop
      // 517: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_ANALYTICS_VERSION Ljava/lang/String;
      // 51a: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 51d: ifne 52c
      // 520: aload 4
      // 522: ldc_w "a_ver"
      // 525: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_ANALYTICS_VERSION Ljava/lang/String;
      // 528: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 52b: pop
      // 52c: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_GAME_VERSION Ljava/lang/String;
      // 52f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 532: ifne 541
      // 535: aload 4
      // 537: ldc_w "g_ver"
      // 53a: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_GAME_VERSION Ljava/lang/String;
      // 53d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 540: pop
      // 541: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_PUSH_VERSION Ljava/lang/String;
      // 544: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 547: ifne 556
      // 54a: aload 4
      // 54c: ldc_w "p_ver"
      // 54f: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_PUSH_VERSION Ljava/lang/String;
      // 552: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 555: pop
      // 556: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_SHARE_VERSION Ljava/lang/String;
      // 559: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 55c: ifne 56b
      // 55f: aload 4
      // 561: ldc_w "s_ver"
      // 564: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_SHARE_VERSION Ljava/lang/String;
      // 567: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 56a: pop
      // 56b: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_APM_VERSION Ljava/lang/String;
      // 56e: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 571: ifne 580
      // 574: aload 4
      // 576: ldc_w "c_ver"
      // 579: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_APM_VERSION Ljava/lang/String;
      // 57c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 57f: pop
      // 580: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_VERIFY_VERSION Ljava/lang/String;
      // 583: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 586: ifne 595
      // 589: aload 4
      // 58b: ldc_w "n_ver"
      // 58e: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_VERIFY_VERSION Ljava/lang/String;
      // 591: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 594: pop
      // 595: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_SMS_VERSION Ljava/lang/String;
      // 598: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 59b: ifne 5aa
      // 59e: aload 4
      // 5a0: ldc_w "m_ver"
      // 5a3: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_SMS_VERSION Ljava/lang/String;
      // 5a6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 5a9: pop
      // 5aa: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_REC_VERSION_NAME Ljava/lang/String;
      // 5ad: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 5b0: ifne 5bf
      // 5b3: aload 4
      // 5b5: ldc_w "u_ver"
      // 5b8: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_REC_VERSION_NAME Ljava/lang/String;
      // 5bb: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 5be: pop
      // 5bf: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_VISUAL_VERSION Ljava/lang/String;
      // 5c2: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 5c5: ifne 5d4
      // 5c8: aload 4
      // 5ca: ldc_w "v_ver"
      // 5cd: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_VISUAL_VERSION Ljava/lang/String;
      // 5d0: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 5d3: pop
      // 5d4: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_ASMS_VERSION Ljava/lang/String;
      // 5d7: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 5da: ifne 5e9
      // 5dd: aload 4
      // 5df: ldc_w "z_ver"
      // 5e2: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_ASMS_VERSION Ljava/lang/String;
      // 5e5: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 5e8: pop
      // 5e9: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_LINK_VERSION Ljava/lang/String;
      // 5ec: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 5ef: ifne 5fe
      // 5f2: aload 4
      // 5f4: ldc_w "l_ver"
      // 5f7: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_LINK_VERSION Ljava/lang/String;
      // 5fa: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 5fd: pop
      // 5fe: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_ABTEST_VERSION Ljava/lang/String;
      // 601: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 604: ifne 613
      // 607: aload 4
      // 609: ldc_w "t_ver"
      // 60c: getstatic com/umeng/commonsdk/utils/UMUtils.VALUE_ABTEST_VERSION Ljava/lang/String;
      // 60f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 612: pop
      // 613: aload 3
      // 614: ldc_w "module_ver"
      // 617: aload 4
      // 619: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 61c: pop
      // 61d: invokestatic com/umeng/commonsdk/utils/UMUtils.getApmFlag ()Ljava/lang/String;
      // 620: astore 4
      // 622: aload 4
      // 624: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 627: ifne 634
      // 62a: aload 3
      // 62b: ldc_w "_$apmflag"
      // 62e: aload 4
      // 630: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 633: pop
      // 634: aload 0
      // 635: invokestatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.getImprintService (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/idtracking/ImprintHandler;
      // 638: invokevirtual com/umeng/commonsdk/statistics/idtracking/ImprintHandler.a ()[B
      // 63b: astore 4
      // 63d: aload 4
      // 63f: ifnull 663
      // 642: aload 4
      // 644: arraylength
      // 645: istore 1
      // 646: iload 1
      // 647: ifle 663
      // 64a: aload 3
      // 64b: ldc_w "imprint"
      // 64e: aload 4
      // 650: bipush 0
      // 651: invokestatic android/util/Base64.encodeToString ([BI)Ljava/lang/String;
      // 654: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 657: pop
      // 658: goto 663
      // 65b: astore 4
      // 65d: aload 0
      // 65e: aload 4
      // 660: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 663: aload 3
      // 664: ifnull 689
      // 667: aload 3
      // 668: invokevirtual org/json/JSONObject.length ()I
      // 66b: ifle 689
      // 66e: new org/json/JSONObject
      // 671: astore 4
      // 673: aload 4
      // 675: invokespecial org/json/JSONObject.<init> ()V
      // 678: aload 4
      // 67a: ldc "header"
      // 67c: aload 3
      // 67d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 680: astore 3
      // 681: aload 3
      // 682: areturn
      // 683: astore 3
      // 684: aload 0
      // 685: aload 3
      // 686: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 689: aconst_null
      // 68a: areturn
      // 68b: astore 3
      // 68c: goto 338
      // 68f: astore 4
      // 691: goto 355
      // 694: astore 4
      // 696: goto 3ba
      // 699: astore 4
      // 69b: goto 432
      // 69e: astore 4
      // 6a0: goto 465
      // 6a3: astore 4
      // 6a5: goto 481
      // 6a8: astore 4
      // 6aa: goto 4ea
      // 6ad: astore 4
      // 6af: goto 501
      // 6b2: astore 4
      // 6b4: goto 61d
      // 6b7: astore 4
      // 6b9: goto 634
   }

   private static boolean b() {
      g = UMUtils.getSystemProperty("debug.umeng.umTaskId", "");
      h = UMUtils.getSystemProperty("debug.umeng.umCaseId", "");
      boolean var0;
      if (!TextUtils.isEmpty(g) && !"empty".equals(g)) {
         var0 = true;
      } else {
         var0 = false;
      }

      boolean var1;
      if (!TextUtils.isEmpty(h) && !"empty".equals(h)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var0 && var1;
   }

   public JSONObject a(Context param1, JSONObject param2, JSONObject param3, String param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new org/json/JSONObject
      // 003: astore 7
      // 005: aload 7
      // 007: invokespecial org/json/JSONObject.<init> ()V
      // 00a: new org/json/JSONObject
      // 00d: astore 6
      // 00f: aload 6
      // 011: invokespecial org/json/JSONObject.<init> ()V
      // 014: aload 7
      // 016: ldc "header"
      // 018: aload 6
      // 01a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 01d: pop
      // 01e: invokestatic com/umeng/commonsdk/statistics/b.b ()Z
      // 021: ifeq 03a
      // 024: aload 2
      // 025: ldc_w "umTaskId"
      // 028: getstatic com/umeng/commonsdk/statistics/b.g Ljava/lang/String;
      // 02b: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 02e: pop
      // 02f: aload 2
      // 030: ldc_w "umCaseId"
      // 033: getstatic com/umeng/commonsdk/statistics/b.h Ljava/lang/String;
      // 036: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 039: pop
      // 03a: aload 7
      // 03c: astore 6
      // 03e: aload 2
      // 03f: ifnull 04b
      // 042: aload 0
      // 043: aload 7
      // 045: aload 2
      // 046: invokespecial com/umeng/commonsdk/statistics/b.a (Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;
      // 049: astore 6
      // 04b: aload 6
      // 04d: ifnull 0a1
      // 050: aload 3
      // 051: ifnull 0a1
      // 054: aload 3
      // 055: invokevirtual org/json/JSONObject.keys ()Ljava/util/Iterator;
      // 058: astore 2
      // 059: aload 2
      // 05a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 05f: ifeq 0a1
      // 062: aload 2
      // 063: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 068: astore 7
      // 06a: aload 7
      // 06c: ifnull 059
      // 06f: aload 7
      // 071: instanceof java/lang/String
      // 074: ifeq 059
      // 077: aload 7
      // 079: checkcast java/lang/String
      // 07c: astore 8
      // 07e: aload 8
      // 080: ifnull 059
      // 083: aload 3
      // 084: aload 8
      // 086: invokevirtual org/json/JSONObject.opt (Ljava/lang/String;)Ljava/lang/Object;
      // 089: astore 7
      // 08b: aload 7
      // 08d: ifnull 059
      // 090: aload 6
      // 092: aload 8
      // 094: aload 3
      // 095: aload 8
      // 097: invokevirtual org/json/JSONObject.opt (Ljava/lang/String;)Ljava/lang/Object;
      // 09a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 09d: pop
      // 09e: goto 059
      // 0a1: aload 6
      // 0a3: ifnull 0ef
      // 0a6: aload 6
      // 0a8: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 0ab: invokevirtual java/lang/String.getBytes ()[B
      // 0ae: arraylength
      // 0af: i2l
      // 0b0: getstatic com/umeng/commonsdk/statistics/common/DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX J
      // 0b3: invokestatic com/umeng/commonsdk/statistics/common/DataHelper.largeThanMaxSize (JJ)Z
      // 0b6: ifeq 0ef
      // 0b9: aload 1
      // 0ba: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 0bd: astore 2
      // 0be: aload 2
      // 0bf: ifnull 0e6
      // 0c2: aload 2
      // 0c3: ldc_w "serial"
      // 0c6: bipush 1
      // 0c7: invokeinterface android/content/SharedPreferences.getInt (Ljava/lang/String;I)I 3
      // 0cc: istore 5
      // 0ce: aload 2
      // 0cf: invokeinterface android/content/SharedPreferences.edit ()Landroid/content/SharedPreferences$Editor; 1
      // 0d4: ldc_w "serial"
      // 0d7: iload 5
      // 0d9: bipush 1
      // 0da: iadd
      // 0db: invokeinterface android/content/SharedPreferences$Editor.putInt (Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor; 3
      // 0e0: invokeinterface android/content/SharedPreferences$Editor.commit ()Z 1
      // 0e5: pop
      // 0e6: aload 0
      // 0e7: bipush 113
      // 0e9: aload 6
      // 0eb: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 0ee: areturn
      // 0ef: aconst_null
      // 0f0: astore 3
      // 0f1: aload 6
      // 0f3: ifnull 114
      // 0f6: aload 0
      // 0f7: aload 1
      // 0f8: aload 6
      // 0fa: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 0fd: invokevirtual java/lang/String.getBytes ()[B
      // 100: invokespecial com/umeng/commonsdk/statistics/b.a (Landroid/content/Context;[B)Lcom/umeng/commonsdk/statistics/idtracking/Envelope;
      // 103: astore 2
      // 104: aload 2
      // 105: ifnonnull 111
      // 108: aload 0
      // 109: bipush 111
      // 10b: aload 6
      // 10d: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 110: areturn
      // 111: goto 116
      // 114: aconst_null
      // 115: astore 2
      // 116: aload 2
      // 117: ifnull 132
      // 11a: aload 2
      // 11b: invokevirtual com/umeng/commonsdk/statistics/idtracking/Envelope.toBinary ()[B
      // 11e: arraylength
      // 11f: i2l
      // 120: getstatic com/umeng/commonsdk/statistics/common/DataHelper.ENVELOPE_LENGTH_MAX J
      // 123: invokestatic com/umeng/commonsdk/statistics/common/DataHelper.largeThanMaxSize (JJ)Z
      // 126: ifeq 132
      // 129: aload 0
      // 12a: bipush 114
      // 12c: aload 6
      // 12e: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 131: areturn
      // 132: aload 6
      // 134: ifnull 144
      // 137: aload 6
      // 139: ldc "header"
      // 13b: invokevirtual org/json/JSONObject.optJSONObject (Ljava/lang/String;)Lorg/json/JSONObject;
      // 13e: ldc "app_version"
      // 140: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 143: astore 3
      // 144: aload 0
      // 145: aload 1
      // 146: aload 2
      // 147: ldc_w "z==1.2.0"
      // 14a: aload 3
      // 14b: aload 4
      // 14d: invokespecial com/umeng/commonsdk/statistics/b.a (Landroid/content/Context;Lcom/umeng/commonsdk/statistics/idtracking/Envelope;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
      // 150: istore 5
      // 152: iload 5
      // 154: ifeq 160
      // 157: aload 0
      // 158: iload 5
      // 15a: aload 6
      // 15c: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 15f: areturn
      // 160: getstatic com/umeng/commonsdk/statistics/common/ULog.DEBUG Z
      // 163: ifeq 18e
      // 166: new java/lang/StringBuilder
      // 169: astore 2
      // 16a: aload 2
      // 16b: invokespecial java/lang/StringBuilder.<init> ()V
      // 16e: aload 2
      // 16f: ldc_w "constructHeader size is "
      // 172: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 175: pop
      // 176: aload 2
      // 177: aload 6
      // 179: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 17c: invokevirtual java/lang/String.getBytes ()[B
      // 17f: arraylength
      // 180: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 183: pop
      // 184: ldc "EnvelopeManager"
      // 186: aload 2
      // 187: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 18a: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 18d: pop
      // 18e: aload 6
      // 190: areturn
      // 191: astore 2
      // 192: aload 1
      // 193: aload 2
      // 194: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 197: aload 0
      // 198: bipush 110
      // 19a: new org/json/JSONObject
      // 19d: dup
      // 19e: invokespecial org/json/JSONObject.<init> ()V
      // 1a1: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 1a4: areturn
      // 1a5: astore 6
      // 1a7: goto 03a
      // 1aa: astore 7
      // 1ac: goto 059
   }

   public JSONObject a(Context param1, JSONObject param2, JSONObject param3, String param4, String param5, String param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic com/umeng/commonsdk/statistics/common/ULog.DEBUG Z
      // 003: ifeq 064
      // 006: aload 2
      // 007: ifnull 064
      // 00a: aload 3
      // 00b: ifnull 064
      // 00e: new java/lang/StringBuilder
      // 011: dup
      // 012: invokespecial java/lang/StringBuilder.<init> ()V
      // 015: astore 8
      // 017: aload 8
      // 019: ldc_w "headerJSONObject size is "
      // 01c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01f: pop
      // 020: aload 8
      // 022: aload 2
      // 023: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 026: invokevirtual java/lang/String.getBytes ()[B
      // 029: arraylength
      // 02a: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 02d: pop
      // 02e: ldc "EnvelopeManager"
      // 030: aload 8
      // 032: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 035: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 038: pop
      // 039: new java/lang/StringBuilder
      // 03c: dup
      // 03d: invokespecial java/lang/StringBuilder.<init> ()V
      // 040: astore 8
      // 042: aload 8
      // 044: ldc_w "bodyJSONObject size is "
      // 047: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04a: pop
      // 04b: aload 8
      // 04d: aload 3
      // 04e: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 051: invokevirtual java/lang/String.getBytes ()[B
      // 054: arraylength
      // 055: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 058: pop
      // 059: ldc "EnvelopeManager"
      // 05b: aload 8
      // 05d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 060: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 063: pop
      // 064: aconst_null
      // 065: astore 11
      // 067: aconst_null
      // 068: astore 10
      // 06a: aload 1
      // 06b: ifnull 3f8
      // 06e: aload 3
      // 06f: ifnonnull 075
      // 072: goto 3f8
      // 075: aload 1
      // 076: invokestatic com/umeng/commonsdk/statistics/b.b (Landroid/content/Context;)Lorg/json/JSONObject;
      // 079: astore 9
      // 07b: aload 9
      // 07d: astore 8
      // 07f: aload 9
      // 081: ifnull 095
      // 084: aload 9
      // 086: astore 8
      // 088: aload 2
      // 089: ifnull 095
      // 08c: aload 0
      // 08d: aload 9
      // 08f: aload 2
      // 090: invokespecial com/umeng/commonsdk/statistics/b.a (Lorg/json/JSONObject;Lorg/json/JSONObject;)Lorg/json/JSONObject;
      // 093: astore 8
      // 095: aload 8
      // 097: ifnull 0ee
      // 09a: aload 3
      // 09b: ifnull 0ee
      // 09e: aload 3
      // 09f: invokevirtual org/json/JSONObject.keys ()Ljava/util/Iterator;
      // 0a2: astore 9
      // 0a4: aload 9
      // 0a6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ab: ifeq 0ee
      // 0ae: aload 9
      // 0b0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b5: astore 12
      // 0b7: aload 12
      // 0b9: ifnull 0a4
      // 0bc: aload 12
      // 0be: instanceof java/lang/String
      // 0c1: ifeq 0a4
      // 0c4: aload 12
      // 0c6: checkcast java/lang/String
      // 0c9: astore 13
      // 0cb: aload 13
      // 0cd: ifnull 0a4
      // 0d0: aload 3
      // 0d1: aload 13
      // 0d3: invokevirtual org/json/JSONObject.opt (Ljava/lang/String;)Ljava/lang/Object;
      // 0d6: astore 12
      // 0d8: aload 12
      // 0da: ifnull 0a4
      // 0dd: aload 8
      // 0df: aload 13
      // 0e1: aload 3
      // 0e2: aload 13
      // 0e4: invokevirtual org/json/JSONObject.opt (Ljava/lang/String;)Ljava/lang/Object;
      // 0e7: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0ea: pop
      // 0eb: goto 0a4
      // 0ee: ldc_w "u"
      // 0f1: astore 9
      // 0f3: ldc_w "1.0.0"
      // 0f6: astore 12
      // 0f8: aload 5
      // 0fa: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0fd: ifne 104
      // 100: aload 5
      // 102: astore 9
      // 104: aload 12
      // 106: astore 5
      // 108: aload 6
      // 10a: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 10d: ifne 114
      // 110: aload 6
      // 112: astore 5
      // 114: aload 8
      // 116: ifnull 17e
      // 119: new java/lang/StringBuilder
      // 11c: astore 6
      // 11e: aload 6
      // 120: invokespecial java/lang/StringBuilder.<init> ()V
      // 123: aload 6
      // 125: aload 9
      // 127: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12a: pop
      // 12b: aload 6
      // 12d: ldc_w "=="
      // 130: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 133: pop
      // 134: aload 6
      // 136: aload 5
      // 138: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 13b: pop
      // 13c: aload 6
      // 13e: ldc_w "&="
      // 141: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 144: pop
      // 145: aload 6
      // 147: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 14a: astore 6
      // 14c: aload 6
      // 14e: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 151: ifeq 15d
      // 154: aload 0
      // 155: bipush 101
      // 157: aload 8
      // 159: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 15c: areturn
      // 15d: aload 6
      // 15f: astore 5
      // 161: aload 6
      // 163: ldc_w "&="
      // 166: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 169: ifeq 17b
      // 16c: aload 6
      // 16e: bipush 0
      // 16f: aload 6
      // 171: invokevirtual java/lang/String.length ()I
      // 174: bipush 2
      // 175: isub
      // 176: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 179: astore 5
      // 17b: goto 181
      // 17e: aconst_null
      // 17f: astore 5
      // 181: aload 8
      // 183: ifnull 1df
      // 186: aload 1
      // 187: invokestatic com/umeng/commonsdk/statistics/idtracking/e.a (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/idtracking/e;
      // 18a: astore 6
      // 18c: aload 6
      // 18e: ifnull 1df
      // 191: aload 6
      // 193: invokevirtual com/umeng/commonsdk/statistics/idtracking/e.b ()V
      // 196: aload 6
      // 198: invokevirtual com/umeng/commonsdk/statistics/idtracking/e.c ()Lcom/umeng/commonsdk/statistics/proto/c;
      // 19b: astore 6
      // 19d: new com/umeng/analytics/pro/bc
      // 1a0: astore 9
      // 1a2: aload 9
      // 1a4: invokespecial com/umeng/analytics/pro/bc.<init> ()V
      // 1a7: aload 9
      // 1a9: aload 6
      // 1ab: invokevirtual com/umeng/analytics/pro/bc.a (Lcom/umeng/analytics/pro/at;)[B
      // 1ae: bipush 0
      // 1af: invokestatic android/util/Base64.encodeToString ([BI)Ljava/lang/String;
      // 1b2: astore 9
      // 1b4: aload 9
      // 1b6: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 1b9: ifne 1df
      // 1bc: aload 8
      // 1be: ldc "header"
      // 1c0: invokevirtual org/json/JSONObject.getJSONObject (Ljava/lang/String;)Lorg/json/JSONObject;
      // 1c3: astore 6
      // 1c5: aload 6
      // 1c7: ldc_w "id_tracking"
      // 1ca: aload 9
      // 1cc: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1cf: pop
      // 1d0: aload 8
      // 1d2: ldc "header"
      // 1d4: aload 6
      // 1d6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1d9: pop
      // 1da: goto 1df
      // 1dd: astore 6
      // 1df: aload 8
      // 1e1: ifnull 231
      // 1e4: aload 8
      // 1e6: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 1e9: invokevirtual java/lang/String.getBytes ()[B
      // 1ec: arraylength
      // 1ed: i2l
      // 1ee: getstatic com/umeng/commonsdk/statistics/common/DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX J
      // 1f1: invokestatic com/umeng/commonsdk/statistics/common/DataHelper.largeThanMaxSize (JJ)Z
      // 1f4: ifeq 231
      // 1f7: aload 1
      // 1f8: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 1fb: astore 4
      // 1fd: aload 4
      // 1ff: ifnull 228
      // 202: aload 4
      // 204: ldc_w "serial"
      // 207: bipush 1
      // 208: invokeinterface android/content/SharedPreferences.getInt (Ljava/lang/String;I)I 3
      // 20d: istore 7
      // 20f: aload 4
      // 211: invokeinterface android/content/SharedPreferences.edit ()Landroid/content/SharedPreferences$Editor; 1
      // 216: ldc_w "serial"
      // 219: iload 7
      // 21b: bipush 1
      // 21c: iadd
      // 21d: invokeinterface android/content/SharedPreferences$Editor.putInt (Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor; 3
      // 222: invokeinterface android/content/SharedPreferences$Editor.commit ()Z 1
      // 227: pop
      // 228: aload 0
      // 229: bipush 113
      // 22b: aload 8
      // 22d: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 230: areturn
      // 231: aload 8
      // 233: ifnull 256
      // 236: aload 0
      // 237: aload 1
      // 238: aload 8
      // 23a: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 23d: invokevirtual java/lang/String.getBytes ()[B
      // 240: invokespecial com/umeng/commonsdk/statistics/b.a (Landroid/content/Context;[B)Lcom/umeng/commonsdk/statistics/idtracking/Envelope;
      // 243: astore 6
      // 245: aload 6
      // 247: ifnonnull 253
      // 24a: aload 0
      // 24b: bipush 111
      // 24d: aload 8
      // 24f: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 252: areturn
      // 253: goto 259
      // 256: aconst_null
      // 257: astore 6
      // 259: aload 6
      // 25b: ifnull 277
      // 25e: aload 6
      // 260: invokevirtual com/umeng/commonsdk/statistics/idtracking/Envelope.toBinary ()[B
      // 263: arraylength
      // 264: i2l
      // 265: getstatic com/umeng/commonsdk/statistics/common/DataHelper.ENVELOPE_LENGTH_MAX J
      // 268: invokestatic com/umeng/commonsdk/statistics/common/DataHelper.largeThanMaxSize (JJ)Z
      // 26b: ifeq 277
      // 26e: aload 0
      // 26f: bipush 114
      // 271: aload 8
      // 273: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 276: areturn
      // 277: aload 8
      // 279: ifnull 28d
      // 27c: aload 8
      // 27e: ldc "header"
      // 280: invokevirtual org/json/JSONObject.optJSONObject (Ljava/lang/String;)Lorg/json/JSONObject;
      // 283: ldc "app_version"
      // 285: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 288: astore 9
      // 28a: goto 290
      // 28d: aconst_null
      // 28e: astore 9
      // 290: aload 0
      // 291: aload 1
      // 292: aload 6
      // 294: aload 5
      // 296: aload 9
      // 298: aload 4
      // 29a: invokespecial com/umeng/commonsdk/statistics/b.a (Landroid/content/Context;Lcom/umeng/commonsdk/statistics/idtracking/Envelope;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
      // 29d: istore 7
      // 29f: iload 7
      // 2a1: ifeq 2ad
      // 2a4: aload 0
      // 2a5: iload 7
      // 2a7: aload 8
      // 2a9: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 2ac: areturn
      // 2ad: getstatic com/umeng/commonsdk/statistics/common/ULog.DEBUG Z
      // 2b0: ifeq 2e0
      // 2b3: new java/lang/StringBuilder
      // 2b6: astore 4
      // 2b8: aload 4
      // 2ba: invokespecial java/lang/StringBuilder.<init> ()V
      // 2bd: aload 4
      // 2bf: ldc_w "constructHeader size is "
      // 2c2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2c5: pop
      // 2c6: aload 4
      // 2c8: aload 8
      // 2ca: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 2cd: invokevirtual java/lang/String.getBytes ()[B
      // 2d0: arraylength
      // 2d1: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 2d4: pop
      // 2d5: ldc "EnvelopeManager"
      // 2d7: aload 4
      // 2d9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 2dc: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 2df: pop
      // 2e0: aload 5
      // 2e2: ldc "z"
      // 2e4: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 2e7: ifne 31b
      // 2ea: aload 5
      // 2ec: ldc "i"
      // 2ee: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 2f1: ifne 31b
      // 2f4: aload 5
      // 2f6: ldc "t"
      // 2f8: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 2fb: ifne 31b
      // 2fe: aload 5
      // 300: ldc "a"
      // 302: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 305: ifeq 30b
      // 308: goto 31b
      // 30b: invokestatic com/umeng/commonsdk/stateless/b.a ()Z
      // 30e: ifne 31b
      // 311: new com/umeng/commonsdk/stateless/b
      // 314: aload 1
      // 315: invokespecial com/umeng/commonsdk/stateless/b.<init> (Landroid/content/Context;)V
      // 318: invokestatic com/umeng/commonsdk/stateless/b.b ()V
      // 31b: aload 8
      // 31d: areturn
      // 31e: astore 4
      // 320: aload 1
      // 321: aload 4
      // 323: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 326: aload 11
      // 328: astore 4
      // 32a: aload 2
      // 32b: ifnull 35b
      // 32e: aload 10
      // 330: astore 5
      // 332: new org/json/JSONObject
      // 335: astore 4
      // 337: aload 10
      // 339: astore 5
      // 33b: aload 4
      // 33d: invokespecial org/json/JSONObject.<init> ()V
      // 340: aload 4
      // 342: ldc "header"
      // 344: aload 2
      // 345: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 348: pop
      // 349: goto 354
      // 34c: astore 2
      // 34d: aload 4
      // 34f: astore 5
      // 351: goto 3e6
      // 354: goto 35b
      // 357: astore 2
      // 358: goto 3e6
      // 35b: aload 4
      // 35d: astore 6
      // 35f: aload 3
      // 360: ifnull 3ef
      // 363: aload 4
      // 365: astore 2
      // 366: aload 4
      // 368: ifnonnull 37b
      // 36b: aload 4
      // 36d: astore 5
      // 36f: new org/json/JSONObject
      // 372: astore 2
      // 373: aload 4
      // 375: astore 5
      // 377: aload 2
      // 378: invokespecial org/json/JSONObject.<init> ()V
      // 37b: aload 2
      // 37c: astore 6
      // 37e: aload 3
      // 37f: ifnull 3ef
      // 382: aload 2
      // 383: astore 5
      // 385: aload 3
      // 386: invokevirtual org/json/JSONObject.keys ()Ljava/util/Iterator;
      // 389: astore 4
      // 38b: aload 2
      // 38c: astore 5
      // 38e: aload 2
      // 38f: astore 6
      // 391: aload 4
      // 393: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 398: ifeq 3ef
      // 39b: aload 2
      // 39c: astore 5
      // 39e: aload 4
      // 3a0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3a5: astore 6
      // 3a7: aload 6
      // 3a9: ifnull 38b
      // 3ac: aload 2
      // 3ad: astore 5
      // 3af: aload 6
      // 3b1: instanceof java/lang/String
      // 3b4: ifeq 38b
      // 3b7: aload 2
      // 3b8: astore 5
      // 3ba: aload 6
      // 3bc: checkcast java/lang/String
      // 3bf: astore 8
      // 3c1: aload 8
      // 3c3: ifnull 38b
      // 3c6: aload 2
      // 3c7: astore 5
      // 3c9: aload 3
      // 3ca: aload 8
      // 3cc: invokevirtual org/json/JSONObject.opt (Ljava/lang/String;)Ljava/lang/Object;
      // 3cf: astore 6
      // 3d1: aload 6
      // 3d3: ifnull 38b
      // 3d6: aload 2
      // 3d7: aload 8
      // 3d9: aload 3
      // 3da: aload 8
      // 3dc: invokevirtual org/json/JSONObject.opt (Ljava/lang/String;)Ljava/lang/Object;
      // 3df: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3e2: pop
      // 3e3: goto 38b
      // 3e6: aload 1
      // 3e7: aload 2
      // 3e8: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 3eb: aload 5
      // 3ed: astore 6
      // 3ef: aload 0
      // 3f0: bipush 110
      // 3f2: aload 6
      // 3f4: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 3f7: areturn
      // 3f8: aload 0
      // 3f9: bipush 110
      // 3fb: aconst_null
      // 3fc: invokespecial com/umeng/commonsdk/statistics/b.a (ILorg/json/JSONObject;)Lorg/json/JSONObject;
      // 3ff: areturn
      // 400: astore 12
      // 402: goto 0a4
      // 405: astore 2
      // 406: goto 354
      // 409: astore 5
      // 40b: goto 38b
   }
}
