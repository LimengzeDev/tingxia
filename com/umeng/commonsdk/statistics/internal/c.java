package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.l;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import java.io.File;

public class c {
   private static boolean e;
   private static boolean f;
   private static boolean g;
   private String a = "10.0.0.172";
   private int b = 80;
   private Context c;
   private b d;

   public c(Context var1) {
      this.c = var1;
   }

   private void a() {
      String var1 = UMEnvelopeBuild.imprintProperty(this.c, "domain_p", "");
      String var2 = UMEnvelopeBuild.imprintProperty(this.c, "domain_s", "");
      if (!TextUtils.isEmpty(var1)) {
         UMServerURL.DEFAULT_URL = DataHelper.assembleURL(var1);
      }

      if (!TextUtils.isEmpty(var2)) {
         UMServerURL.SECONDARY_URL = DataHelper.assembleURL(var2);
      }

      AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
   }

   private void b() {
      String var1 = UMEnvelopeBuild.imprintProperty(this.c, "domain_p", "");
      String var2 = UMEnvelopeBuild.imprintProperty(this.c, "domain_s", "");
      if (!TextUtils.isEmpty(var1)) {
         UMServerURL.DEFAULT_URL = DataHelper.assembleURL(var1);
      }

      if (!TextUtils.isEmpty(var2)) {
         UMServerURL.SECONDARY_URL = DataHelper.assembleURL(var2);
      }

      var2 = UMEnvelopeBuild.imprintProperty(this.c, "oversea_domain_p", "");
      var1 = UMEnvelopeBuild.imprintProperty(this.c, "oversea_domain_s", "");
      if (!TextUtils.isEmpty(var2)) {
         UMServerURL.OVERSEA_DEFAULT_URL = DataHelper.assembleURL(var2);
      }

      if (!TextUtils.isEmpty(var1)) {
         UMServerURL.OVERSEA_SECONDARY_URL = DataHelper.assembleURL(var1);
      }

      AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.OVERSEA_DEFAULT_URL, UMServerURL.OVERSEA_SECONDARY_URL};
      if (!TextUtils.isEmpty(com.umeng.commonsdk.statistics.b.b)
         && (com.umeng.commonsdk.statistics.b.b.startsWith("460") || com.umeng.commonsdk.statistics.b.b.startsWith("461"))) {
         AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
      }
   }

   private void c() {
      if (!g) {
         ImprintHandler.getImprintService(this.c).registImprintCallback("cfgfd", new UMImprintChangeCallback(this) {
            final c a;

            {
               this.a = var1;
            }

            @Override
            public void onImprintValueChanged(String var1, String var2) {
               if (FieldManager.b()) {
                  FieldManager.a().a(this.a.c, var2);
                  StringBuilder var3 = new StringBuilder();
                  var3.append("--->>> apply imprint change and exit: key=");
                  var3.append(var1);
                  var3.append("; value= ");
                  var3.append(var2);
                  UMRTLog.e("MobclickRT", var3.toString());
                  UMWorkDispatch.sendEvent(this.a.c, 32788, com.umeng.commonsdk.internal.b.a(this.a.c).a(), null);
               }
            }
         });
         g = true;
      }
   }

   private void d() {
      if (!f) {
         UMRTLog.e("MobclickRT", "--->>> 注册零号报文 imprint 应答处理回调。");
         ImprintHandler.getImprintService(this.c).registPreProcessCallback("iscfg", new UMImprintPreProcessCallback(this) {
            final c a;

            {
               this.a = var1;
            }

            @Override
            public boolean onPreProcessImprintKey(String var1, String var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("--->>> onImprintValueChanged: key=");
               var3.append(var1);
               var3.append("; value= ");
               var3.append(var2);
               UMRTLog.e("MobclickRT", var3.toString());
               FieldManager.a().a(this.a.c);
               UMWorkDispatch.sendEvent(this.a.c, 32784, com.umeng.commonsdk.internal.b.a(this.a.c).a(), null);
               ImprintHandler.getImprintService(this.a.c).a("iscfg");
               return true;
            }
         });
         ImprintHandler.getImprintService(this.c).registImprintCallback("cfgfd", new UMImprintChangeCallback(this) {
            final c a;

            {
               this.a = var1;
            }

            @Override
            public void onImprintValueChanged(String var1, String var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("--->>> first onImprintValueChanged: key=");
               var3.append(var1);
               var3.append("; value= ");
               var3.append(var2);
               UMRTLog.e("MobclickRT", var3.toString());
               FieldManager.a().a(this.a.c, var2);
               UMWorkDispatch.sendEvent(this.a.c, 32784, com.umeng.commonsdk.internal.b.a(this.a.c).a(), null);
               if (FieldManager.allow("header_foreground_count")) {
                  UMRTLog.i("MobclickRT", "--->>> recv zcfg response: foregound count timer enabled.");
                  if (!UMWorkDispatch.eventHasExist()) {
                     UMWorkDispatch.sendEventEx(this.a.c, 8213, CoreProtocol.getInstance(this.a.c), null, 0L);
                  }
               }

               if (FieldManager.allow("header_first_resume")) {
                  UMRTLog.i("MobclickRT", "--->>> recv zcfg response: FirstResumeTrigger enabled.");
                  l.a(this.a.c).b(this.a.c);
               }

               ImprintHandler.getImprintService(this.a.c).unregistImprintCallback("cfgfd", this);
            }
         });
         f = true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean e() {
      if (this.c.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.c.getPackageName()) != 0) {
         return false;
      } else {
         Throwable var10000;
         label241: {
            ConnectivityManager var2;
            try {
               var2 = (ConnectivityManager)this.c.getSystemService("connectivity");
               if (!DeviceConfig.checkPermission(this.c, "android.permission.ACCESS_NETWORK_STATE")) {
                  return false;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label241;
            }

            if (var2 == null) {
               return false;
            }

            try {
               var23 = var2.getActiveNetworkInfo();
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label241;
            }

            if (var23 == null) {
               return false;
            }

            try {
               if (var23.getType() == 1) {
                  return false;
               }

               var24 = var23.getExtraInfo();
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label241;
            }

            if (var24 == null) {
               return false;
            }

            label220:
            try {
               if (var24.equals("cmwap") || var24.equals("3gwap")) {
                  return true;
               }

               return var24.equals("uniwap");
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var28 = false;
               break label220;
            }
         }

         Throwable var25 = var10000;
         UMCrashManager.reportCrash(this.c, var25);
         return false;
      }
   }

   public void a(b var1) {
      this.d = var1;
   }

   public byte[] a(byte[] param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/umeng/commonsdk/statistics/internal/c.d Lcom/umeng/commonsdk/statistics/internal/b;
      // 004: astore 6
      // 006: aload 6
      // 008: ifnull 012
      // 00b: aload 6
      // 00d: invokeinterface com/umeng/commonsdk/statistics/internal/b.onRequestStart ()V 1
      // 012: aload 0
      // 013: invokespecial com/umeng/commonsdk/statistics/internal/c.e ()Z
      // 016: ifeq 057
      // 019: new java/net/Proxy
      // 01c: astore 6
      // 01e: getstatic java/net/Proxy$Type.HTTP Ljava/net/Proxy$Type;
      // 021: astore 7
      // 023: new java/net/InetSocketAddress
      // 026: astore 8
      // 028: aload 8
      // 02a: aload 0
      // 02b: getfield com/umeng/commonsdk/statistics/internal/c.a Ljava/lang/String;
      // 02e: aload 0
      // 02f: getfield com/umeng/commonsdk/statistics/internal/c.b I
      // 032: invokespecial java/net/InetSocketAddress.<init> (Ljava/lang/String;I)V
      // 035: aload 6
      // 037: aload 7
      // 039: aload 8
      // 03b: invokespecial java/net/Proxy.<init> (Ljava/net/Proxy$Type;Ljava/net/SocketAddress;)V
      // 03e: new java/net/URL
      // 041: astore 7
      // 043: aload 7
      // 045: aload 2
      // 046: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
      // 049: aload 7
      // 04b: aload 6
      // 04d: invokevirtual java/net/URL.openConnection (Ljava/net/Proxy;)Ljava/net/URLConnection;
      // 050: checkcast javax/net/ssl/HttpsURLConnection
      // 053: astore 2
      // 054: goto 06b
      // 057: new java/net/URL
      // 05a: astore 6
      // 05c: aload 6
      // 05e: aload 2
      // 05f: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
      // 062: aload 6
      // 064: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
      // 067: checkcast javax/net/ssl/HttpsURLConnection
      // 06a: astore 2
      // 06b: getstatic com/umeng/commonsdk/statistics/internal/c.e Z
      // 06e: istore 5
      // 070: bipush 1
      // 071: istore 3
      // 072: iload 5
      // 074: ifne 0a6
      // 077: aload 2
      // 078: getstatic org/apache/http/conn/ssl/SSLSocketFactory.STRICT_HOSTNAME_VERIFIER Lorg/apache/http/conn/ssl/X509HostnameVerifier;
      // 07b: invokevirtual javax/net/ssl/HttpsURLConnection.setHostnameVerifier (Ljavax/net/ssl/HostnameVerifier;)V
      // 07e: ldc_w "TLS"
      // 081: invokestatic javax/net/ssl/SSLContext.getInstance (Ljava/lang/String;)Ljavax/net/ssl/SSLContext;
      // 084: astore 6
      // 086: new java/security/SecureRandom
      // 089: astore 7
      // 08b: aload 7
      // 08d: invokespecial java/security/SecureRandom.<init> ()V
      // 090: aload 6
      // 092: aconst_null
      // 093: aconst_null
      // 094: aload 7
      // 096: invokevirtual javax/net/ssl/SSLContext.init ([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V
      // 099: aload 2
      // 09a: aload 6
      // 09c: invokevirtual javax/net/ssl/SSLContext.getSocketFactory ()Ljavax/net/ssl/SSLSocketFactory;
      // 09f: invokevirtual javax/net/ssl/HttpsURLConnection.setSSLSocketFactory (Ljavax/net/ssl/SSLSocketFactory;)V
      // 0a2: bipush 1
      // 0a3: putstatic com/umeng/commonsdk/statistics/internal/c.e Z
      // 0a6: aload 2
      // 0a7: ldc_w "X-Umeng-UTC"
      // 0aa: invokestatic java/lang/System.currentTimeMillis ()J
      // 0ad: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 0b0: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 0b3: aload 2
      // 0b4: ldc_w "X-Umeng-Sdk"
      // 0b7: aload 0
      // 0b8: getfield com/umeng/commonsdk/statistics/internal/c.c Landroid/content/Context;
      // 0bb: invokestatic com/umeng/commonsdk/statistics/internal/a.a (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/internal/a;
      // 0be: invokevirtual com/umeng/commonsdk/statistics/internal/a.b ()Ljava/lang/String;
      // 0c1: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 0c4: aload 2
      // 0c5: ldc_w "Content-Type"
      // 0c8: aload 0
      // 0c9: getfield com/umeng/commonsdk/statistics/internal/c.c Landroid/content/Context;
      // 0cc: invokestatic com/umeng/commonsdk/statistics/internal/a.a (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/internal/a;
      // 0cf: invokevirtual com/umeng/commonsdk/statistics/internal/a.a ()Ljava/lang/String;
      // 0d2: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 0d5: aload 2
      // 0d6: ldc_w "Msg-Type"
      // 0d9: ldc_w "envelope/json"
      // 0dc: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 0df: aload 2
      // 0e0: ldc_w "X-Umeng-Pro-Ver"
      // 0e3: ldc_w "1.0.0"
      // 0e6: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 0e9: aload 2
      // 0ea: sipush 30000
      // 0ed: invokevirtual javax/net/ssl/HttpsURLConnection.setConnectTimeout (I)V
      // 0f0: aload 2
      // 0f1: sipush 30000
      // 0f4: invokevirtual javax/net/ssl/HttpsURLConnection.setReadTimeout (I)V
      // 0f7: aload 2
      // 0f8: ldc_w "POST"
      // 0fb: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestMethod (Ljava/lang/String;)V
      // 0fe: aload 2
      // 0ff: bipush 1
      // 100: invokevirtual javax/net/ssl/HttpsURLConnection.setDoOutput (Z)V
      // 103: aload 2
      // 104: bipush 1
      // 105: invokevirtual javax/net/ssl/HttpsURLConnection.setDoInput (Z)V
      // 108: aload 2
      // 109: bipush 0
      // 10a: invokevirtual javax/net/ssl/HttpsURLConnection.setUseCaches (Z)V
      // 10d: aload 2
      // 10e: invokevirtual javax/net/ssl/HttpsURLConnection.getOutputStream ()Ljava/io/OutputStream;
      // 111: astore 6
      // 113: aload 6
      // 115: aload 1
      // 116: invokevirtual java/io/OutputStream.write ([B)V
      // 119: aload 6
      // 11b: invokevirtual java/io/OutputStream.flush ()V
      // 11e: aload 2
      // 11f: invokevirtual javax/net/ssl/HttpsURLConnection.connect ()V
      // 122: aload 0
      // 123: getfield com/umeng/commonsdk/statistics/internal/c.d Lcom/umeng/commonsdk/statistics/internal/b;
      // 126: astore 1
      // 127: aload 1
      // 128: ifnull 131
      // 12b: aload 1
      // 12c: invokeinterface com/umeng/commonsdk/statistics/internal/b.onRequestEnd ()V 1
      // 131: aload 2
      // 132: invokevirtual javax/net/ssl/HttpsURLConnection.getResponseCode ()I
      // 135: istore 4
      // 137: aload 2
      // 138: ldc_w "Content-Type"
      // 13b: invokevirtual javax/net/ssl/HttpsURLConnection.getHeaderField (Ljava/lang/String;)Ljava/lang/String;
      // 13e: astore 1
      // 13f: aload 1
      // 140: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 143: ifne 153
      // 146: aload 1
      // 147: ldc_w "application/thrift"
      // 14a: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 14d: ifeq 153
      // 150: goto 155
      // 153: bipush 0
      // 154: istore 3
      // 155: getstatic com/umeng/commonsdk/statistics/AnalyticsConstants.UM_DEBUG Z
      // 158: istore 5
      // 15a: iload 4
      // 15c: sipush 200
      // 15f: if_icmpne 1a8
      // 162: iload 3
      // 163: ifeq 1a8
      // 166: aload 2
      // 167: invokevirtual javax/net/ssl/HttpsURLConnection.getInputStream ()Ljava/io/InputStream;
      // 16a: astore 7
      // 16c: aload 7
      // 16e: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.readStreamToByteArray (Ljava/io/InputStream;)[B
      // 171: astore 1
      // 172: aload 7
      // 174: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/InputStream;)V
      // 177: aload 6
      // 179: ifnull 18f
      // 17c: aload 6
      // 17e: invokevirtual java/io/OutputStream.close ()V
      // 181: goto 18f
      // 184: astore 6
      // 186: aload 0
      // 187: getfield com/umeng/commonsdk/statistics/internal/c.c Landroid/content/Context;
      // 18a: aload 6
      // 18c: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 18f: aload 2
      // 190: ifnull 19e
      // 193: aload 2
      // 194: invokevirtual javax/net/ssl/HttpsURLConnection.getInputStream ()Ljava/io/InputStream;
      // 197: invokevirtual java/io/InputStream.close ()V
      // 19a: aload 2
      // 19b: invokevirtual javax/net/ssl/HttpsURLConnection.disconnect ()V
      // 19e: aload 1
      // 19f: areturn
      // 1a0: astore 1
      // 1a1: aload 7
      // 1a3: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/InputStream;)V
      // 1a6: aload 1
      // 1a7: athrow
      // 1a8: aload 6
      // 1aa: ifnull 1be
      // 1ad: aload 6
      // 1af: invokevirtual java/io/OutputStream.close ()V
      // 1b2: goto 1be
      // 1b5: astore 1
      // 1b6: aload 0
      // 1b7: getfield com/umeng/commonsdk/statistics/internal/c.c Landroid/content/Context;
      // 1ba: aload 1
      // 1bb: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 1be: aload 2
      // 1bf: ifnull 1cd
      // 1c2: aload 2
      // 1c3: invokevirtual javax/net/ssl/HttpsURLConnection.getInputStream ()Ljava/io/InputStream;
      // 1c6: invokevirtual java/io/InputStream.close ()V
      // 1c9: aload 2
      // 1ca: invokevirtual javax/net/ssl/HttpsURLConnection.disconnect ()V
      // 1cd: aconst_null
      // 1ce: areturn
      // 1cf: astore 1
      // 1d0: goto 1ec
      // 1d3: astore 1
      // 1d4: aconst_null
      // 1d5: astore 6
      // 1d7: goto 1ec
      // 1da: astore 1
      // 1db: aconst_null
      // 1dc: astore 1
      // 1dd: goto 218
      // 1e0: astore 1
      // 1e1: aconst_null
      // 1e2: astore 1
      // 1e3: goto 252
      // 1e6: astore 1
      // 1e7: aconst_null
      // 1e8: astore 2
      // 1e9: aconst_null
      // 1ea: astore 6
      // 1ec: aload 6
      // 1ee: ifnull 202
      // 1f1: aload 6
      // 1f3: invokevirtual java/io/OutputStream.close ()V
      // 1f6: goto 202
      // 1f9: astore 1
      // 1fa: aload 0
      // 1fb: getfield com/umeng/commonsdk/statistics/internal/c.c Landroid/content/Context;
      // 1fe: aload 1
      // 1ff: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 202: aload 2
      // 203: ifnull 211
      // 206: aload 2
      // 207: invokevirtual javax/net/ssl/HttpsURLConnection.getInputStream ()Ljava/io/InputStream;
      // 20a: invokevirtual java/io/InputStream.close ()V
      // 20d: aload 2
      // 20e: invokevirtual javax/net/ssl/HttpsURLConnection.disconnect ()V
      // 211: aconst_null
      // 212: areturn
      // 213: astore 1
      // 214: aconst_null
      // 215: astore 2
      // 216: aconst_null
      // 217: astore 1
      // 218: aload 1
      // 219: astore 7
      // 21b: aload 2
      // 21c: astore 6
      // 21e: ldc_w "A_10200"
      // 221: bipush 2
      // 222: ldc_w "\\|"
      // 225: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 228: aload 1
      // 229: ifnull 23c
      // 22c: aload 1
      // 22d: invokevirtual java/io/OutputStream.close ()V
      // 230: goto 23c
      // 233: astore 1
      // 234: aload 0
      // 235: getfield com/umeng/commonsdk/statistics/internal/c.c Landroid/content/Context;
      // 238: aload 1
      // 239: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 23c: aload 2
      // 23d: ifnull 24b
      // 240: aload 2
      // 241: invokevirtual javax/net/ssl/HttpsURLConnection.getInputStream ()Ljava/io/InputStream;
      // 244: invokevirtual java/io/InputStream.close ()V
      // 247: aload 2
      // 248: invokevirtual javax/net/ssl/HttpsURLConnection.disconnect ()V
      // 24b: aconst_null
      // 24c: areturn
      // 24d: astore 1
      // 24e: aconst_null
      // 24f: astore 2
      // 250: aconst_null
      // 251: astore 1
      // 252: aload 1
      // 253: astore 7
      // 255: aload 2
      // 256: astore 6
      // 258: ldc_w "A_10201"
      // 25b: bipush 2
      // 25c: ldc_w "\\|"
      // 25f: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 262: aload 1
      // 263: ifnull 276
      // 266: aload 1
      // 267: invokevirtual java/io/OutputStream.close ()V
      // 26a: goto 276
      // 26d: astore 1
      // 26e: aload 0
      // 26f: getfield com/umeng/commonsdk/statistics/internal/c.c Landroid/content/Context;
      // 272: aload 1
      // 273: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 276: aload 2
      // 277: ifnull 285
      // 27a: aload 2
      // 27b: invokevirtual javax/net/ssl/HttpsURLConnection.getInputStream ()Ljava/io/InputStream;
      // 27e: invokevirtual java/io/InputStream.close ()V
      // 281: aload 2
      // 282: invokevirtual javax/net/ssl/HttpsURLConnection.disconnect ()V
      // 285: aconst_null
      // 286: areturn
      // 287: astore 1
      // 288: aload 7
      // 28a: ifnull 29e
      // 28d: aload 7
      // 28f: invokevirtual java/io/OutputStream.close ()V
      // 292: goto 29e
      // 295: astore 2
      // 296: aload 0
      // 297: getfield com/umeng/commonsdk/statistics/internal/c.c Landroid/content/Context;
      // 29a: aload 2
      // 29b: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 29e: aload 6
      // 2a0: ifnull 2b0
      // 2a3: aload 6
      // 2a5: invokevirtual javax/net/ssl/HttpsURLConnection.getInputStream ()Ljava/io/InputStream;
      // 2a8: invokevirtual java/io/InputStream.close ()V
      // 2ab: aload 6
      // 2ad: invokevirtual javax/net/ssl/HttpsURLConnection.disconnect ()V
      // 2b0: aload 1
      // 2b1: athrow
      // 2b2: astore 1
      // 2b3: aload 6
      // 2b5: astore 1
      // 2b6: goto 252
      // 2b9: astore 1
      // 2ba: aload 6
      // 2bc: astore 1
      // 2bd: goto 218
      // 2c0: astore 6
      // 2c2: goto 19a
      // 2c5: astore 1
      // 2c6: goto 1c9
      // 2c9: astore 1
      // 2ca: goto 20d
      // 2cd: astore 1
      // 2ce: goto 247
      // 2d1: astore 1
      // 2d2: goto 281
      // 2d5: astore 2
      // 2d6: goto 2ab
   }

   public byte[] a(byte[] var1, boolean var2, boolean var3, String var4) {
      if (SdkVersion.SDK_TYPE == 0) {
         this.a();
      } else {
         UMServerURL.DEFAULT_URL = UMServerURL.OVERSEA_DEFAULT_URL;
         UMServerURL.SECONDARY_URL = UMServerURL.OVERSEA_SECONDARY_URL;
         this.b();
      }

      int var5 = 0;
      byte[] var6 = null;

      byte[] var7;
      while (true) {
         var7 = var6;
         if (var5 >= AnalyticsConstants.APPLOG_URL_LIST.length) {
            break;
         }

         String var9 = AnalyticsConstants.APPLOG_URL_LIST[var5];
         if (var3) {
            this.d();
         } else {
            this.c();
         }

         StringBuilder var10 = new StringBuilder();
         var10.append(var9);
         var10.append(File.separator);
         var10.append(var4);
         var6 = this.a(var1, var10.toString());
         if (var6 != null) {
            b var8 = this.d;
            var7 = var6;
            if (var8 != null) {
               var8.onRequestSucceed(var2);
               var7 = var6;
            }
            break;
         }

         b var11 = this.d;
         if (var11 != null) {
            var11.onRequestFailed();
         }

         var5++;
      }

      return var7;
   }
}
