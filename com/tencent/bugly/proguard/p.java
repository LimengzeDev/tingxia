package com.tencent.bugly.proguard;

import android.content.Context;
import android.util.Log;
import com.tencent.bugly.BuglyStrategy;
import java.util.ArrayList;
import java.util.List;

public final class p {
   public static boolean a;
   public static List<o> b = new ArrayList<>();
   public static boolean c;
   private static w d;
   private static boolean e;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Context var0) {
      Class<p> var1 = p.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         a(var0, null);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Context var0, BuglyStrategy var1) {
      Class<p> var2 = p.class;
      synchronized (var2){} // $VF: monitorenter 

      label285: {
         label284: {
            Throwable var10000;
            label289: {
               try {
                  if (e) {
                     al.d("[init] initial Multi-times, ignore this.");
                     break label285;
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var10001 = false;
                  break label289;
               }

               label274:
               if (var0 == null) {
                  try {
                     Log.w(al.b, "[init] context of init() is null, check it.");
                  } catch (Throwable var41) {
                     var10000 = var41;
                     boolean var52 = false;
                     break label274;
                  }

                  // $VF: monitorexit
                  return;
               } else {
                  label290: {
                     aa var4;
                     try {
                        var4 = aa.a(var0);
                        if (a(var4)) {
                           a = false;
                           break label284;
                        }
                     } catch (Throwable var46) {
                        var10000 = var46;
                        boolean var48 = false;
                        break label290;
                     }

                     String var3;
                     try {
                        var3 = var4.e();
                     } catch (Throwable var44) {
                        var10000 = var44;
                        boolean var49 = false;
                        break label290;
                     }

                     label266:
                     if (var3 == null) {
                        try {
                           Log.e(al.b, "[init] meta data of BUGLY_APPID in AndroidManifest.xml should be set.");
                        } catch (Throwable var42) {
                           var10000 = var42;
                           boolean var50 = false;
                           break label266;
                        }

                        // $VF: monitorexit
                        return;
                     } else {
                        label265: {
                           try {
                              a(var0, var3, var4.D, var1);
                           } catch (Throwable var43) {
                              var10000 = var43;
                              boolean var51 = false;
                              break label265;
                           }

                           // $VF: monitorexit
                           return;
                        }
                     }
                  }
               }
            }

            Throwable var47 = var10000;
            // $VF: monitorexit
            throw var47;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   public static void a(Context param0, String param1, boolean param2, BuglyStrategy param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc com/tencent/bugly/proguard/p
      // 002: astore 8
      // 004: aload 8
      // 006: monitorenter
      // 007: getstatic com/tencent/bugly/proguard/p.e Z
      // 00a: ifeq 01b
      // 00d: ldc "[init] initial Multi-times, ignore this."
      // 00f: bipush 0
      // 010: anewarray 4
      // 013: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 016: pop
      // 017: aload 8
      // 019: monitorexit
      // 01a: return
      // 01b: aload 0
      // 01c: ifnonnull 02c
      // 01f: getstatic com/tencent/bugly/proguard/al.b Ljava/lang/String;
      // 022: ldc "[init] context is null, check it."
      // 024: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 027: pop
      // 028: aload 8
      // 02a: monitorexit
      // 02b: return
      // 02c: aload 1
      // 02d: ifnonnull 03d
      // 030: getstatic com/tencent/bugly/proguard/al.b Ljava/lang/String;
      // 033: ldc "init arg 'crashReportAppID' should not be null!"
      // 035: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 038: pop
      // 039: aload 8
      // 03b: monitorexit
      // 03c: return
      // 03d: bipush 1
      // 03e: putstatic com/tencent/bugly/proguard/p.e Z
      // 041: iload 2
      // 042: ifeq 09d
      // 045: bipush 1
      // 046: putstatic com/tencent/bugly/proguard/p.c Z
      // 049: bipush 1
      // 04a: putstatic com/tencent/bugly/proguard/al.c Z
      // 04d: ldc "Bugly debug模式开启，请在发布时把isDebug关闭。 -- Running in debug model for 'isDebug' is enabled. Please disable it when you release."
      // 04f: bipush 0
      // 050: anewarray 4
      // 053: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 056: pop
      // 057: ldc "--------------------------------------------------------------------------------------------"
      // 059: bipush 0
      // 05a: anewarray 4
      // 05d: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 060: pop
      // 061: ldc "Bugly debug模式将有以下行为特性 -- The following list shows the behaviour of debug model: "
      // 063: bipush 0
      // 064: anewarray 4
      // 067: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 06a: pop
      // 06b: ldc "[1] 输出详细的Bugly SDK的Log -- More detailed log of Bugly SDK will be output to logcat;"
      // 06d: bipush 0
      // 06e: anewarray 4
      // 071: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 074: pop
      // 075: ldc "[2] 每一条Crash都会被立即上报 -- Every crash caught by Bugly will be uploaded immediately."
      // 077: bipush 0
      // 078: anewarray 4
      // 07b: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 07e: pop
      // 07f: ldc "[3] 自定义日志将会在Logcat中输出 -- Custom log will be output to logcat."
      // 081: bipush 0
      // 082: anewarray 4
      // 085: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 088: pop
      // 089: ldc "--------------------------------------------------------------------------------------------"
      // 08b: bipush 0
      // 08c: anewarray 4
      // 08f: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 092: pop
      // 093: ldc "[init] Open debug mode of Bugly."
      // 095: bipush 0
      // 096: anewarray 4
      // 099: invokestatic com/tencent/bugly/proguard/al.b (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 09c: pop
      // 09d: ldc " crash report start initializing..."
      // 09f: bipush 0
      // 0a0: anewarray 4
      // 0a3: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0a6: pop
      // 0a7: ldc "[init] Bugly start initializing..."
      // 0a9: bipush 0
      // 0aa: anewarray 4
      // 0ad: invokestatic com/tencent/bugly/proguard/al.b (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0b0: pop
      // 0b1: ldc "[init] Bugly complete version: v%s"
      // 0b3: bipush 1
      // 0b4: anewarray 4
      // 0b7: dup
      // 0b8: bipush 0
      // 0b9: ldc "4.1.9.3"
      // 0bb: aastore
      // 0bc: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0bf: pop
      // 0c0: aload 0
      // 0c1: invokestatic com/tencent/bugly/proguard/ap.a (Landroid/content/Context;)Landroid/content/Context;
      // 0c4: astore 9
      // 0c6: aload 9
      // 0c8: invokestatic com/tencent/bugly/proguard/aa.a (Landroid/content/Context;)Lcom/tencent/bugly/proguard/aa;
      // 0cb: astore 11
      // 0cd: aload 11
      // 0cf: invokevirtual com/tencent/bugly/proguard/aa.o ()Ljava/lang/String;
      // 0d2: pop
      // 0d3: aload 9
      // 0d5: invokestatic com/tencent/bugly/proguard/ao.a (Landroid/content/Context;)V
      // 0d8: aload 9
      // 0da: getstatic com/tencent/bugly/proguard/p.b Ljava/util/List;
      // 0dd: invokestatic com/tencent/bugly/proguard/w.a (Landroid/content/Context;Ljava/util/List;)Lcom/tencent/bugly/proguard/w;
      // 0e0: putstatic com/tencent/bugly/proguard/p.d Lcom/tencent/bugly/proguard/w;
      // 0e3: aload 9
      // 0e5: invokestatic com/tencent/bugly/proguard/ai.a (Landroid/content/Context;)Lcom/tencent/bugly/proguard/ai;
      // 0e8: pop
      // 0e9: aload 9
      // 0eb: getstatic com/tencent/bugly/proguard/p.b Ljava/util/List;
      // 0ee: invokestatic com/tencent/bugly/proguard/ac.a (Landroid/content/Context;Ljava/util/List;)Lcom/tencent/bugly/proguard/ac;
      // 0f1: pop
      // 0f2: aload 9
      // 0f4: invokestatic com/tencent/bugly/proguard/u.a (Landroid/content/Context;)Lcom/tencent/bugly/proguard/u;
      // 0f7: astore 10
      // 0f9: aload 11
      // 0fb: invokestatic com/tencent/bugly/proguard/p.a (Lcom/tencent/bugly/proguard/aa;)Z
      // 0fe: ifeq 109
      // 101: bipush 0
      // 102: putstatic com/tencent/bugly/proguard/p.a Z
      // 105: aload 8
      // 107: monitorexit
      // 108: return
      // 109: aload 11
      // 10b: aload 1
      // 10c: putfield com/tencent/bugly/proguard/aa.r Ljava/lang/String;
      // 10f: aload 11
      // 111: ldc "APP_ID"
      // 113: aload 1
      // 114: invokevirtual com/tencent/bugly/proguard/aa.b (Ljava/lang/String;Ljava/lang/String;)V
      // 117: ldc "[param] Set APP ID:%s"
      // 119: bipush 1
      // 11a: anewarray 4
      // 11d: dup
      // 11e: bipush 0
      // 11f: aload 1
      // 120: aastore
      // 121: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 124: pop
      // 125: aload 3
      // 126: ifnull 2e8
      // 129: aload 3
      // 12a: invokevirtual com/tencent/bugly/BuglyStrategy.getAppVersion ()Ljava/lang/String;
      // 12d: astore 1
      // 12e: aload 1
      // 12f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 132: ifne 179
      // 135: aload 1
      // 136: astore 0
      // 137: aload 1
      // 138: invokevirtual java/lang/String.length ()I
      // 13b: bipush 100
      // 13d: if_icmple 162
      // 140: aload 1
      // 141: bipush 0
      // 142: bipush 100
      // 144: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 147: astore 0
      // 148: ldc "appVersion %s length is over limit %d substring to %s"
      // 14a: bipush 3
      // 14b: anewarray 4
      // 14e: dup
      // 14f: bipush 0
      // 150: aload 1
      // 151: aastore
      // 152: dup
      // 153: bipush 1
      // 154: bipush 100
      // 156: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 159: aastore
      // 15a: dup
      // 15b: bipush 2
      // 15c: aload 0
      // 15d: aastore
      // 15e: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 161: pop
      // 162: aload 11
      // 164: aload 0
      // 165: putfield com/tencent/bugly/proguard/aa.o Ljava/lang/String;
      // 168: ldc "[param] Set App version: %s"
      // 16a: bipush 1
      // 16b: anewarray 4
      // 16e: dup
      // 16f: bipush 0
      // 170: aload 3
      // 171: invokevirtual com/tencent/bugly/BuglyStrategy.getAppVersion ()Ljava/lang/String;
      // 174: aastore
      // 175: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 178: pop
      // 179: aload 3
      // 17a: invokevirtual com/tencent/bugly/BuglyStrategy.isReplaceOldChannel ()Z
      // 17d: ifeq 1d3
      // 180: aload 3
      // 181: invokevirtual com/tencent/bugly/BuglyStrategy.getAppChannel ()Ljava/lang/String;
      // 184: astore 1
      // 185: aload 1
      // 186: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 189: ifne 201
      // 18c: aload 1
      // 18d: astore 0
      // 18e: aload 1
      // 18f: invokevirtual java/lang/String.length ()I
      // 192: bipush 100
      // 194: if_icmple 1b9
      // 197: aload 1
      // 198: bipush 0
      // 199: bipush 100
      // 19b: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 19e: astore 0
      // 19f: ldc "appChannel %s length is over limit %d substring to %s"
      // 1a1: bipush 3
      // 1a2: anewarray 4
      // 1a5: dup
      // 1a6: bipush 0
      // 1a7: aload 1
      // 1a8: aastore
      // 1a9: dup
      // 1aa: bipush 1
      // 1ab: bipush 100
      // 1ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b0: aastore
      // 1b1: dup
      // 1b2: bipush 2
      // 1b3: aload 0
      // 1b4: aastore
      // 1b5: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 1b8: pop
      // 1b9: getstatic com/tencent/bugly/proguard/p.d Lcom/tencent/bugly/proguard/w;
      // 1bc: sipush 556
      // 1bf: ldc "app_channel"
      // 1c1: aload 0
      // 1c2: invokevirtual java/lang/String.getBytes ()[B
      // 1c5: bipush 0
      // 1c6: invokevirtual com/tencent/bugly/proguard/w.a (ILjava/lang/String;[BZ)Z
      // 1c9: pop
      // 1ca: aload 11
      // 1cc: aload 0
      // 1cd: putfield com/tencent/bugly/proguard/aa.s Ljava/lang/String;
      // 1d0: goto 201
      // 1d3: getstatic com/tencent/bugly/proguard/p.d Lcom/tencent/bugly/proguard/w;
      // 1d6: sipush 556
      // 1d9: aconst_null
      // 1da: invokevirtual com/tencent/bugly/proguard/w.a (ILcom/tencent/bugly/proguard/v;)Ljava/util/Map;
      // 1dd: astore 0
      // 1de: aload 0
      // 1df: ifnull 201
      // 1e2: aload 0
      // 1e3: ldc "app_channel"
      // 1e5: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1ea: checkcast [B
      // 1ed: astore 0
      // 1ee: aload 0
      // 1ef: ifnull 201
      // 1f2: new java/lang/String
      // 1f5: astore 1
      // 1f6: aload 1
      // 1f7: aload 0
      // 1f8: invokespecial java/lang/String.<init> ([B)V
      // 1fb: aload 11
      // 1fd: aload 1
      // 1fe: putfield com/tencent/bugly/proguard/aa.s Ljava/lang/String;
      // 201: ldc "[param] Set App channel: %s"
      // 203: bipush 1
      // 204: anewarray 4
      // 207: dup
      // 208: bipush 0
      // 209: aload 11
      // 20b: getfield com/tencent/bugly/proguard/aa.s Ljava/lang/String;
      // 20e: aastore
      // 20f: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 212: pop
      // 213: goto 221
      // 216: astore 0
      // 217: getstatic com/tencent/bugly/proguard/p.c Z
      // 21a: ifeq 221
      // 21d: aload 0
      // 21e: invokevirtual java/lang/Exception.printStackTrace ()V
      // 221: aload 3
      // 222: invokevirtual com/tencent/bugly/BuglyStrategy.getAppPackageName ()Ljava/lang/String;
      // 225: astore 1
      // 226: aload 1
      // 227: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 22a: ifne 271
      // 22d: aload 1
      // 22e: astore 0
      // 22f: aload 1
      // 230: invokevirtual java/lang/String.length ()I
      // 233: bipush 100
      // 235: if_icmple 25a
      // 238: aload 1
      // 239: bipush 0
      // 23a: bipush 100
      // 23c: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 23f: astore 0
      // 240: ldc "appPackageName %s length is over limit %d substring to %s"
      // 242: bipush 3
      // 243: anewarray 4
      // 246: dup
      // 247: bipush 0
      // 248: aload 1
      // 249: aastore
      // 24a: dup
      // 24b: bipush 1
      // 24c: bipush 100
      // 24e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 251: aastore
      // 252: dup
      // 253: bipush 2
      // 254: aload 0
      // 255: aastore
      // 256: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 259: pop
      // 25a: aload 11
      // 25c: aload 0
      // 25d: putfield com/tencent/bugly/proguard/aa.c Ljava/lang/String;
      // 260: ldc "[param] Set App package: %s"
      // 262: bipush 1
      // 263: anewarray 4
      // 266: dup
      // 267: bipush 0
      // 268: aload 3
      // 269: invokevirtual com/tencent/bugly/BuglyStrategy.getAppPackageName ()Ljava/lang/String;
      // 26c: aastore
      // 26d: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 270: pop
      // 271: aload 3
      // 272: invokevirtual com/tencent/bugly/BuglyStrategy.getDeviceID ()Ljava/lang/String;
      // 275: astore 1
      // 276: aload 1
      // 277: ifnull 2bb
      // 27a: aload 1
      // 27b: astore 0
      // 27c: aload 1
      // 27d: invokevirtual java/lang/String.length ()I
      // 280: bipush 100
      // 282: if_icmple 2a7
      // 285: aload 1
      // 286: bipush 0
      // 287: bipush 100
      // 289: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 28c: astore 0
      // 28d: ldc "deviceId %s length is over limit %d substring to %s"
      // 28f: bipush 3
      // 290: anewarray 4
      // 293: dup
      // 294: bipush 0
      // 295: aload 1
      // 296: aastore
      // 297: dup
      // 298: bipush 1
      // 299: bipush 100
      // 29b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29e: aastore
      // 29f: dup
      // 2a0: bipush 2
      // 2a1: aload 0
      // 2a2: aastore
      // 2a3: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2a6: pop
      // 2a7: aload 11
      // 2a9: aload 0
      // 2aa: invokevirtual com/tencent/bugly/proguard/aa.a (Ljava/lang/String;)V
      // 2ad: ldc "[param] Set device ID: %s"
      // 2af: bipush 1
      // 2b0: anewarray 4
      // 2b3: dup
      // 2b4: bipush 0
      // 2b5: aload 0
      // 2b6: aastore
      // 2b7: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2ba: pop
      // 2bb: aload 3
      // 2bc: invokevirtual com/tencent/bugly/BuglyStrategy.getDeviceModel ()Ljava/lang/String;
      // 2bf: astore 0
      // 2c0: aload 0
      // 2c1: ifnull 2d8
      // 2c4: aload 11
      // 2c6: aload 0
      // 2c7: invokevirtual com/tencent/bugly/proguard/aa.b (Ljava/lang/String;)V
      // 2ca: ldc "[param] Set device model: %s"
      // 2cc: bipush 1
      // 2cd: anewarray 4
      // 2d0: dup
      // 2d1: bipush 0
      // 2d2: aload 0
      // 2d3: aastore
      // 2d4: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2d7: pop
      // 2d8: aload 11
      // 2da: aload 3
      // 2db: invokevirtual com/tencent/bugly/BuglyStrategy.isUploadProcess ()Z
      // 2de: putfield com/tencent/bugly/proguard/aa.f Z
      // 2e1: aload 3
      // 2e2: invokevirtual com/tencent/bugly/BuglyStrategy.isBuglyLogUpload ()Z
      // 2e5: putstatic com/tencent/bugly/proguard/ao.b Z
      // 2e8: bipush 0
      // 2e9: istore 4
      // 2eb: getstatic com/tencent/bugly/proguard/p.b Ljava/util/List;
      // 2ee: invokeinterface java/util/List.size ()I 1
      // 2f3: istore 5
      // 2f5: iload 4
      // 2f7: iload 5
      // 2f9: if_icmpge 33d
      // 2fc: aload 10
      // 2fe: getstatic com/tencent/bugly/proguard/p.b Ljava/util/List;
      // 301: iload 4
      // 303: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 308: checkcast com/tencent/bugly/proguard/o
      // 30b: getfield com/tencent/bugly/proguard/o.id I
      // 30e: invokevirtual com/tencent/bugly/proguard/u.b (I)Z
      // 311: ifeq 337
      // 314: getstatic com/tencent/bugly/proguard/p.b Ljava/util/List;
      // 317: iload 4
      // 319: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 31e: checkcast com/tencent/bugly/proguard/o
      // 321: aload 9
      // 323: iload 2
      // 324: aload 3
      // 325: invokevirtual com/tencent/bugly/proguard/o.init (Landroid/content/Context;ZLcom/tencent/bugly/BuglyStrategy;)V
      // 328: goto 337
      // 32b: astore 0
      // 32c: aload 0
      // 32d: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 330: ifne 337
      // 333: aload 0
      // 334: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 337: iinc 4 1
      // 33a: goto 2eb
      // 33d: aload 9
      // 33f: aload 3
      // 340: invokestatic com/tencent/bugly/proguard/s.a (Landroid/content/Context;Lcom/tencent/bugly/BuglyStrategy;)V
      // 343: aload 3
      // 344: ifnull 350
      // 347: aload 3
      // 348: invokevirtual com/tencent/bugly/BuglyStrategy.getAppReportDelay ()J
      // 34b: lstore 6
      // 34d: goto 353
      // 350: lconst_0
      // 351: lstore 6
      // 353: invokestatic com/tencent/bugly/proguard/ac.a ()Lcom/tencent/bugly/proguard/ac;
      // 356: astore 1
      // 357: aload 1
      // 358: getfield com/tencent/bugly/proguard/ac.c Lcom/tencent/bugly/proguard/ak;
      // 35b: astore 0
      // 35c: new com/tencent/bugly/proguard/ac$1
      // 35f: astore 3
      // 360: aload 3
      // 361: aload 1
      // 362: invokespecial com/tencent/bugly/proguard/ac$1.<init> (Lcom/tencent/bugly/proguard/ac;)V
      // 365: aload 0
      // 366: aload 3
      // 367: lload 6
      // 369: invokevirtual com/tencent/bugly/proguard/ak.a (Ljava/lang/Runnable;J)Z
      // 36c: pop
      // 36d: ldc_w "[init] Bugly initialization finished."
      // 370: bipush 0
      // 371: anewarray 4
      // 374: invokestatic com/tencent/bugly/proguard/al.b (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 377: pop
      // 378: aload 8
      // 37a: monitorexit
      // 37b: return
      // 37c: astore 0
      // 37d: aload 8
      // 37f: monitorexit
      // 380: aload 0
      // 381: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(o var0) {
      Class<p> var1 = p.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (!b.contains(var0)) {
            b.add(var0);
         }
      } finally {
         // $VF: monitorexit
      }
   }

   private static boolean a(aa var0) {
      List var1 = var0.v;
      var0.getClass();
      return var1 != null && var1.contains("bugly");
   }
}
