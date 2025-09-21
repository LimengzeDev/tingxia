package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.net.ConnectivityManager;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

public class c {
   private String a = "10.0.0.172";
   private int b = 80;
   private Context c;

   public c(Context var1) {
      this.c = var1;
   }

   private void a() {
      String var1 = UMEnvelopeBuild.imprintProperty(this.c, "sl_domain_p", "");
      if (!TextUtils.isEmpty(var1)) {
         com.umeng.commonsdk.stateless.a.i = DataHelper.assembleStatelessURL(var1);
      }
   }

   private void b() {
      String var2 = UMEnvelopeBuild.imprintProperty(this.c, "sl_domain_p", "");
      String var1 = UMEnvelopeBuild.imprintProperty(this.c, "oversea_sl_domain_p", "");
      if (!TextUtils.isEmpty(var2)) {
         com.umeng.commonsdk.stateless.a.h = DataHelper.assembleStatelessURL(var2);
      }

      if (!TextUtils.isEmpty(var1)) {
         com.umeng.commonsdk.stateless.a.k = DataHelper.assembleStatelessURL(var1);
      }

      com.umeng.commonsdk.stateless.a.i = com.umeng.commonsdk.stateless.a.k;
      if (!TextUtils.isEmpty(com.umeng.commonsdk.statistics.b.b)
         && (com.umeng.commonsdk.statistics.b.b.startsWith("460") || com.umeng.commonsdk.statistics.b.b.startsWith("461"))) {
         com.umeng.commonsdk.stateless.a.i = com.umeng.commonsdk.stateless.a.h;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean c() {
      Context var2 = this.c;
      if (var2 != null) {
         if (var2.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.c.getPackageName()) != 0) {
            return false;
         }

         boolean var1;
         label277: {
            Throwable var10000;
            label262: {
               try {
                  var23 = (ConnectivityManager)this.c.getSystemService("connectivity");
                  if (!DeviceConfig.checkPermission(this.c, "android.permission.ACCESS_NETWORK_STATE")) {
                     return false;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var10001 = false;
                  break label262;
               }

               if (var23 == null) {
                  return false;
               }

               try {
                  var24 = var23.getActiveNetworkInfo();
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var27 = false;
                  break label262;
               }

               if (var24 == null) {
                  return false;
               }

               try {
                  if (var24.getType() == 1) {
                     return false;
                  }

                  var25 = var24.getExtraInfo();
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var28 = false;
                  break label262;
               }

               if (var25 == null) {
                  return false;
               }

               label241:
               try {
                  if (var25.equals("cmwap") || var25.equals("3gwap")) {
                     return true;
                  }

                  var1 = var25.equals("uniwap");
                  break label277;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var29 = false;
                  break label241;
               }
            }

            Throwable var26 = var10000;
            UMCrashManager.reportCrash(this.c, var26);
            return false;
         }

         if (var1) {
            return true;
         }
      }

      return false;
   }

   public boolean a(byte[] param1, String param2, String param3, String param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: istore 7
      // 003: bipush 0
      // 004: istore 6
      // 006: bipush 0
      // 007: istore 5
      // 009: aload 1
      // 00a: ifnull 368
      // 00d: aload 2
      // 00e: ifnonnull 014
      // 011: goto 368
      // 014: getstatic com/umeng/commonsdk/statistics/SdkVersion.SDK_TYPE I
      // 017: ifne 021
      // 01a: aload 0
      // 01b: invokespecial com/umeng/commonsdk/stateless/c.a ()V
      // 01e: goto 02b
      // 021: getstatic com/umeng/commonsdk/stateless/a.k Ljava/lang/String;
      // 024: putstatic com/umeng/commonsdk/stateless/a.h Ljava/lang/String;
      // 027: aload 0
      // 028: invokespecial com/umeng/commonsdk/stateless/c.b ()V
      // 02b: getstatic com/umeng/commonsdk/stateless/a.i Ljava/lang/String;
      // 02e: astore 8
      // 030: aload 3
      // 031: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 034: ifne 03a
      // 037: goto 03d
      // 03a: aload 8
      // 03c: astore 3
      // 03d: aconst_null
      // 03e: astore 11
      // 040: aconst_null
      // 041: astore 9
      // 043: aconst_null
      // 044: astore 8
      // 046: aconst_null
      // 047: astore 10
      // 049: aload 0
      // 04a: invokespecial com/umeng/commonsdk/stateless/c.c ()Z
      // 04d: ifeq 0b3
      // 050: new java/net/Proxy
      // 053: astore 12
      // 055: getstatic java/net/Proxy$Type.HTTP Ljava/net/Proxy$Type;
      // 058: astore 14
      // 05a: new java/net/InetSocketAddress
      // 05d: astore 13
      // 05f: aload 13
      // 061: aload 0
      // 062: getfield com/umeng/commonsdk/stateless/c.a Ljava/lang/String;
      // 065: aload 0
      // 066: getfield com/umeng/commonsdk/stateless/c.b I
      // 069: invokespecial java/net/InetSocketAddress.<init> (Ljava/lang/String;I)V
      // 06c: aload 12
      // 06e: aload 14
      // 070: aload 13
      // 072: invokespecial java/net/Proxy.<init> (Ljava/net/Proxy$Type;Ljava/net/SocketAddress;)V
      // 075: new java/net/URL
      // 078: astore 14
      // 07a: new java/lang/StringBuilder
      // 07d: astore 13
      // 07f: aload 13
      // 081: invokespecial java/lang/StringBuilder.<init> ()V
      // 084: aload 13
      // 086: aload 3
      // 087: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08a: pop
      // 08b: aload 13
      // 08d: getstatic java/io/File.separator Ljava/lang/String;
      // 090: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 093: pop
      // 094: aload 13
      // 096: aload 2
      // 097: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09a: pop
      // 09b: aload 14
      // 09d: aload 13
      // 09f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0a2: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
      // 0a5: aload 14
      // 0a7: aload 12
      // 0a9: invokevirtual java/net/URL.openConnection (Ljava/net/Proxy;)Ljava/net/URLConnection;
      // 0ac: checkcast javax/net/ssl/HttpsURLConnection
      // 0af: astore 3
      // 0b0: goto 0ec
      // 0b3: new java/net/URL
      // 0b6: astore 13
      // 0b8: new java/lang/StringBuilder
      // 0bb: astore 12
      // 0bd: aload 12
      // 0bf: invokespecial java/lang/StringBuilder.<init> ()V
      // 0c2: aload 12
      // 0c4: aload 3
      // 0c5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c8: pop
      // 0c9: aload 12
      // 0cb: getstatic java/io/File.separator Ljava/lang/String;
      // 0ce: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d1: pop
      // 0d2: aload 12
      // 0d4: aload 2
      // 0d5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d8: pop
      // 0d9: aload 13
      // 0db: aload 12
      // 0dd: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0e0: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
      // 0e3: aload 13
      // 0e5: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
      // 0e8: checkcast javax/net/ssl/HttpsURLConnection
      // 0eb: astore 3
      // 0ec: aload 10
      // 0ee: astore 9
      // 0f0: aload 11
      // 0f2: astore 8
      // 0f4: aload 3
      // 0f5: getstatic org/apache/http/conn/ssl/SSLSocketFactory.STRICT_HOSTNAME_VERIFIER Lorg/apache/http/conn/ssl/X509HostnameVerifier;
      // 0f8: invokevirtual javax/net/ssl/HttpsURLConnection.setHostnameVerifier (Ljavax/net/ssl/HostnameVerifier;)V
      // 0fb: aload 10
      // 0fd: astore 9
      // 0ff: aload 11
      // 101: astore 8
      // 103: ldc "TLS"
      // 105: invokestatic javax/net/ssl/SSLContext.getInstance (Ljava/lang/String;)Ljavax/net/ssl/SSLContext;
      // 108: astore 13
      // 10a: aload 10
      // 10c: astore 9
      // 10e: aload 11
      // 110: astore 8
      // 112: new java/security/SecureRandom
      // 115: astore 12
      // 117: aload 10
      // 119: astore 9
      // 11b: aload 11
      // 11d: astore 8
      // 11f: aload 12
      // 121: invokespecial java/security/SecureRandom.<init> ()V
      // 124: aload 10
      // 126: astore 9
      // 128: aload 11
      // 12a: astore 8
      // 12c: aload 13
      // 12e: aconst_null
      // 12f: aconst_null
      // 130: aload 12
      // 132: invokevirtual javax/net/ssl/SSLContext.init ([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V
      // 135: aload 10
      // 137: astore 9
      // 139: aload 11
      // 13b: astore 8
      // 13d: aload 3
      // 13e: aload 13
      // 140: invokevirtual javax/net/ssl/SSLContext.getSocketFactory ()Ljavax/net/ssl/SSLSocketFactory;
      // 143: invokevirtual javax/net/ssl/HttpsURLConnection.setSSLSocketFactory (Ljavax/net/ssl/SSLSocketFactory;)V
      // 146: aload 10
      // 148: astore 9
      // 14a: aload 11
      // 14c: astore 8
      // 14e: aload 3
      // 14f: ldc "X-Umeng-UTC"
      // 151: invokestatic java/lang/System.currentTimeMillis ()J
      // 154: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 157: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 15a: aload 10
      // 15c: astore 9
      // 15e: aload 11
      // 160: astore 8
      // 162: aload 3
      // 163: ldc "Msg-Type"
      // 165: ldc "envelope/json"
      // 167: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 16a: aload 10
      // 16c: astore 9
      // 16e: aload 11
      // 170: astore 8
      // 172: new java/lang/StringBuilder
      // 175: astore 12
      // 177: aload 10
      // 179: astore 9
      // 17b: aload 11
      // 17d: astore 8
      // 17f: aload 12
      // 181: invokespecial java/lang/StringBuilder.<init> ()V
      // 184: aload 10
      // 186: astore 9
      // 188: aload 11
      // 18a: astore 8
      // 18c: aload 12
      // 18e: ldc "ut/"
      // 190: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 193: pop
      // 194: aload 10
      // 196: astore 9
      // 198: aload 11
      // 19a: astore 8
      // 19c: aload 12
      // 19e: aload 4
      // 1a0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a3: pop
      // 1a4: aload 10
      // 1a6: astore 9
      // 1a8: aload 11
      // 1aa: astore 8
      // 1ac: aload 3
      // 1ad: ldc "Content-Type"
      // 1af: aload 12
      // 1b1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1b4: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 1b7: aload 10
      // 1b9: astore 9
      // 1bb: aload 11
      // 1bd: astore 8
      // 1bf: aload 3
      // 1c0: sipush 30000
      // 1c3: invokevirtual javax/net/ssl/HttpsURLConnection.setConnectTimeout (I)V
      // 1c6: aload 10
      // 1c8: astore 9
      // 1ca: aload 11
      // 1cc: astore 8
      // 1ce: aload 3
      // 1cf: sipush 30000
      // 1d2: invokevirtual javax/net/ssl/HttpsURLConnection.setReadTimeout (I)V
      // 1d5: aload 10
      // 1d7: astore 9
      // 1d9: aload 11
      // 1db: astore 8
      // 1dd: aload 3
      // 1de: ldc_w "POST"
      // 1e1: invokevirtual javax/net/ssl/HttpsURLConnection.setRequestMethod (Ljava/lang/String;)V
      // 1e4: aload 10
      // 1e6: astore 9
      // 1e8: aload 11
      // 1ea: astore 8
      // 1ec: aload 3
      // 1ed: bipush 1
      // 1ee: invokevirtual javax/net/ssl/HttpsURLConnection.setDoOutput (Z)V
      // 1f1: aload 10
      // 1f3: astore 9
      // 1f5: aload 11
      // 1f7: astore 8
      // 1f9: aload 3
      // 1fa: bipush 1
      // 1fb: invokevirtual javax/net/ssl/HttpsURLConnection.setDoInput (Z)V
      // 1fe: aload 10
      // 200: astore 9
      // 202: aload 11
      // 204: astore 8
      // 206: aload 3
      // 207: bipush 0
      // 208: invokevirtual javax/net/ssl/HttpsURLConnection.setUseCaches (Z)V
      // 20b: aload 10
      // 20d: astore 9
      // 20f: aload 11
      // 211: astore 8
      // 213: aload 3
      // 214: invokevirtual javax/net/ssl/HttpsURLConnection.getOutputStream ()Ljava/io/OutputStream;
      // 217: astore 4
      // 219: aload 4
      // 21b: astore 9
      // 21d: aload 4
      // 21f: astore 8
      // 221: aload 4
      // 223: aload 1
      // 224: invokevirtual java/io/OutputStream.write ([B)V
      // 227: aload 4
      // 229: astore 9
      // 22b: aload 4
      // 22d: astore 8
      // 22f: aload 4
      // 231: invokevirtual java/io/OutputStream.flush ()V
      // 234: aload 4
      // 236: astore 9
      // 238: aload 4
      // 23a: astore 8
      // 23c: aload 3
      // 23d: invokevirtual javax/net/ssl/HttpsURLConnection.connect ()V
      // 240: aload 4
      // 242: astore 9
      // 244: aload 4
      // 246: astore 8
      // 248: aload 3
      // 249: invokevirtual javax/net/ssl/HttpsURLConnection.getResponseCode ()I
      // 24c: sipush 200
      // 24f: if_icmpne 2bd
      // 252: aload 4
      // 254: astore 9
      // 256: aload 4
      // 258: astore 8
      // 25a: new java/lang/StringBuilder
      // 25d: astore 1
      // 25e: aload 4
      // 260: astore 9
      // 262: aload 4
      // 264: astore 8
      // 266: aload 1
      // 267: invokespecial java/lang/StringBuilder.<init> ()V
      // 26a: aload 4
      // 26c: astore 9
      // 26e: aload 4
      // 270: astore 8
      // 272: aload 1
      // 273: ldc_w "--->>> send stateless message success : "
      // 276: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 279: pop
      // 27a: aload 4
      // 27c: astore 9
      // 27e: aload 4
      // 280: astore 8
      // 282: aload 1
      // 283: getstatic com/umeng/commonsdk/stateless/a.i Ljava/lang/String;
      // 286: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 289: pop
      // 28a: aload 4
      // 28c: astore 9
      // 28e: aload 4
      // 290: astore 8
      // 292: aload 1
      // 293: ldc_w "/"
      // 296: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 299: pop
      // 29a: aload 4
      // 29c: astore 9
      // 29e: aload 4
      // 2a0: astore 8
      // 2a2: aload 1
      // 2a3: aload 2
      // 2a4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2a7: pop
      // 2a8: aload 4
      // 2aa: astore 9
      // 2ac: aload 4
      // 2ae: astore 8
      // 2b0: ldc_w "MobclickRT"
      // 2b3: aload 1
      // 2b4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 2b7: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 2ba: bipush 1
      // 2bb: istore 5
      // 2bd: aload 4
      // 2bf: ifnull 2cb
      // 2c2: aload 4
      // 2c4: invokevirtual java/io/OutputStream.close ()V
      // 2c7: goto 2cb
      // 2ca: astore 1
      // 2cb: iload 5
      // 2cd: istore 6
      // 2cf: aload 3
      // 2d0: ifnull 345
      // 2d3: ldc_w "MobclickRT"
      // 2d6: ldc_w "--->>> stateless: disconnect connection."
      // 2d9: invokestatic com/umeng/commonsdk/debug/UMRTLog.e (Ljava/lang/String;Ljava/lang/String;)V
      // 2dc: aload 3
      // 2dd: invokevirtual javax/net/ssl/HttpsURLConnection.disconnect ()V
      // 2e0: iload 5
      // 2e2: istore 6
      // 2e4: goto 345
      // 2e7: astore 4
      // 2e9: goto 2f5
      // 2ec: astore 4
      // 2ee: goto 31f
      // 2f1: astore 4
      // 2f3: aconst_null
      // 2f4: astore 3
      // 2f5: aload 9
      // 2f7: astore 2
      // 2f8: aload 3
      // 2f9: astore 1
      // 2fa: ldc_w "Exception,Failed to send message."
      // 2fd: aload 4
      // 2ff: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 302: aload 9
      // 304: ifnull 310
      // 307: aload 9
      // 309: invokevirtual java/io/OutputStream.close ()V
      // 30c: goto 310
      // 30f: astore 1
      // 310: aload 3
      // 311: ifnull 345
      // 314: iload 7
      // 316: istore 5
      // 318: goto 2d3
      // 31b: astore 4
      // 31d: aconst_null
      // 31e: astore 3
      // 31f: aload 8
      // 321: astore 2
      // 322: aload 3
      // 323: astore 1
      // 324: ldc_w "SSLHandshakeException, Failed to send message."
      // 327: aload 4
      // 329: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 32c: aload 8
      // 32e: ifnull 33a
      // 331: aload 8
      // 333: invokevirtual java/io/OutputStream.close ()V
      // 336: goto 33a
      // 339: astore 1
      // 33a: aload 3
      // 33b: ifnull 345
      // 33e: iload 7
      // 340: istore 5
      // 342: goto 2d3
      // 345: iload 6
      // 347: ireturn
      // 348: astore 3
      // 349: aload 2
      // 34a: ifnull 355
      // 34d: aload 2
      // 34e: invokevirtual java/io/OutputStream.close ()V
      // 351: goto 355
      // 354: astore 2
      // 355: aload 1
      // 356: ifnull 366
      // 359: ldc_w "MobclickRT"
      // 35c: ldc_w "--->>> stateless: disconnect connection."
      // 35f: invokestatic com/umeng/commonsdk/debug/UMRTLog.e (Ljava/lang/String;Ljava/lang/String;)V
      // 362: aload 1
      // 363: invokevirtual javax/net/ssl/HttpsURLConnection.disconnect ()V
      // 366: aload 3
      // 367: athrow
      // 368: ldc_w "walle"
      // 36b: bipush 1
      // 36c: anewarray 4
      // 36f: dup
      // 370: bipush 0
      // 371: ldc_w "[stateless] sendMessage, envelopeByte == null || path == null "
      // 374: aastore
      // 375: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 378: bipush 0
      // 379: ireturn
      // 37a: astore 1
      // 37b: iload 5
      // 37d: istore 6
      // 37f: goto 345
      // 382: astore 1
      // 383: goto 366
   }
}
