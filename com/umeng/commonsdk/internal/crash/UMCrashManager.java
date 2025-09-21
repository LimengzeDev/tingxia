package com.umeng.commonsdk.internal.crash;

import android.content.Context;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.b;

public class UMCrashManager {
   private static final String CM_VERSION = "2.0";
   private static boolean isReportCrash;
   private static Object mObject = new Object();

   public static void buildEnvelope(Context param0, Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc "MobclickRT"
      // 02: ldc "--->>> UMCrashManager.buildEnvelope enter."
      // 04: invokestatic com/umeng/commonsdk/debug/UMRTLog.e (Ljava/lang/String;Ljava/lang/String;)V
      // 07: getstatic com/umeng/commonsdk/internal/crash/UMCrashManager.mObject Ljava/lang/Object;
      // 0a: astore 2
      // 0b: aload 2
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: ifnull d1
      // 11: aload 1
      // 12: ifnonnull 18
      // 15: goto d1
      // 18: aload 1
      // 19: checkcast java/lang/String
      // 1c: astore 1
      // 1d: aload 1
      // 1e: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 21: ifne cc
      // 24: new java/lang/StringBuilder
      // 27: astore 3
      // 28: aload 3
      // 29: invokespecial java/lang/StringBuilder.<init> ()V
      // 2c: aload 3
      // 2d: aload 0
      // 2e: invokevirtual android/content/Context.getFilesDir ()Ljava/io/File;
      // 31: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 34: pop
      // 35: aload 3
      // 36: getstatic java/io/File.separator Ljava/lang/String;
      // 39: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3c: pop
      // 3d: aload 3
      // 3e: ldc ".emitter"
      // 40: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 43: pop
      // 44: aload 3
      // 45: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 48: astore 4
      // 4a: new java/io/File
      // 4d: astore 3
      // 4e: aload 3
      // 4f: aload 4
      // 51: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 54: aload 3
      // 55: invokevirtual java/io/File.isDirectory ()Z
      // 58: ifne 60
      // 5b: aload 3
      // 5c: invokevirtual java/io/File.mkdir ()Z
      // 5f: pop
      // 60: aload 0
      // 61: aload 4
      // 63: ldc "c"
      // 65: bipush 10
      // 67: invokestatic com/umeng/commonsdk/stateless/d.a (Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V
      // 6a: new org/json/JSONObject
      // 6d: astore 3
      // 6e: aload 3
      // 6f: invokespecial org/json/JSONObject.<init> ()V
      // 72: aload 3
      // 73: ldc "c_sdk_v"
      // 75: ldc "2.0"
      // 77: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 7a: pop
      // 7b: new org/json/JSONObject
      // 7e: astore 4
      // 80: aload 4
      // 82: invokespecial org/json/JSONObject.<init> ()V
      // 85: aload 4
      // 87: ldc "content"
      // 89: aload 1
      // 8a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 8d: pop
      // 8e: aload 4
      // 90: ldc "ts"
      // 92: invokestatic java/lang/System.currentTimeMillis ()J
      // 95: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 98: pop
      // 99: new org/json/JSONObject
      // 9c: astore 1
      // 9d: aload 1
      // 9e: invokespecial org/json/JSONObject.<init> ()V
      // a1: aload 1
      // a2: ldc "crash"
      // a4: aload 4
      // a6: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // a9: pop
      // aa: new org/json/JSONObject
      // ad: astore 4
      // af: aload 4
      // b1: invokespecial org/json/JSONObject.<init> ()V
      // b4: aload 4
      // b6: ldc "tp"
      // b8: aload 1
      // b9: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // bc: pop
      // bd: aload 0
      // be: aload 3
      // bf: aload 4
      // c1: getstatic com/umeng/commonsdk/statistics/UMServerURL.PATH_INNER_CRASH Ljava/lang/String;
      // c4: ldc "c"
      // c6: ldc "2.0"
      // c8: invokestatic com/umeng/commonsdk/framework/UMEnvelopeBuild.buildEnvelopeWithExtHeader (Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;
      // cb: pop
      // cc: aload 2
      // cd: monitorexit
      // ce: goto d9
      // d1: aload 2
      // d2: monitorexit
      // d3: return
      // d4: astore 0
      // d5: aload 2
      // d6: monitorexit
      // d7: aload 0
      // d8: athrow
      // d9: return
      // da: astore 0
      // db: goto d9
      // de: astore 0
      // df: goto cc
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void reportCrash(Context var0, Throwable var1) {
      Object var2 = mObject;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (!isReportCrash) {
               isReportCrash = true;
               String var16 = a.a(var1);
               UMWorkDispatch.sendEvent(var0, 32786, b.a(var0).a(), var16);
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            continue;
         }
      }
   }
}
