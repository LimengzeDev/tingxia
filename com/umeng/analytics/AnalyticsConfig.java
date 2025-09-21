package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Map;

public class AnalyticsConfig {
   public static boolean CATCH_EXCEPTION;
   public static boolean CHANGE_CATCH_EXCEPTION_NOTALLOW;
   public static boolean CLEAR_EKV_BL;
   public static boolean CLEAR_EKV_WL;
   public static final String DEBUG_KEY = "debugkey";
   public static final String DEBUG_MODE_PERIOD = "sendaging";
   public static String GPU_RENDERER;
   public static String GPU_VENDER;
   public static final String RTD_PERIOD = "period";
   public static final String RTD_SP_FILE = "um_rtd_conf";
   public static final String RTD_START_TIME = "startTime";
   static double[] a;
   private static String b;
   private static String c;
   private static String d;
   private static int e;
   public static boolean enable;
   private static Object f = new Object();
   private static boolean g;
   private static String h;
   public static long kContinueSessionMillis;
   public static String mWrapperType;
   public static String mWrapperVersion;

   static void a(Context var0, int var1) {
      e = var1;
      com.umeng.common.b.a(var0).a(e);
   }

   static void a(Context var0, String var1) {
      if (!TextUtils.isEmpty(var1)) {
         d = var1;
         com.umeng.common.b.a(var0).a(d);
      } else {
         UMLog.aq("MobclickAgent.setSecret方法参数secretkey不能为null，也不能为空字符串。|secretkey参数必须是非空 字符串。", 0, "\\|");
      }
   }

   static void a(String var0) {
      c = var0;
   }

   public static String getAppkey(Context var0) {
      return UMUtils.getAppkey(var0);
   }

   public static String getChannel(Context var0) {
      return UMUtils.getChannel(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getGameSdkVersion(Context var0) {
      Object var1 = null;

      Class var2;
      try {
         var2 = Class.forName("com.umeng.analytics.game.GameSdkVersion");
      } catch (Throwable var8) {
         boolean var10001 = false;
         return (String)var1;
      }

      if (var2 == null) {
         return (String)var1;
      } else {
         try {
            return (String)var2.getDeclaredField("SDK_VERSION").get(var2);
         } catch (Throwable var7) {
            boolean var10 = false;
            return (String)var1;
         }
      }
   }

   public static double[] getLocation() {
      return a;
   }

   public static String getRealTimeDebugKey() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/AnalyticsConfig.f Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: getstatic com/umeng/analytics/AnalyticsConfig.h Ljava/lang/String;
      // 09: astore 1
      // 0a: aload 0
      // 0b: monitorexit
      // 0c: aload 1
      // 0d: areturn
      // 0e: astore 1
      // 0f: aload 0
      // 10: monitorexit
      // 11: aload 1
      // 12: athrow
   }

   public static String getSecretKey(Context var0) {
      if (TextUtils.isEmpty(d)) {
         d = com.umeng.common.b.a(var0).c();
      }

      return d;
   }

   public static int getVerticalType(Context var0) {
      if (e == 0) {
         e = com.umeng.common.b.a(var0).d();
      }

      return e;
   }

   public static boolean isRealTimeDebugMode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/AnalyticsConfig.f Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/umeng/analytics/AnalyticsConfig.g Z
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

   public static void turnOffRealTimeDebug() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/AnalyticsConfig.f Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: bipush 0
      // 07: putstatic com/umeng/analytics/AnalyticsConfig.g Z
      // 0a: ldc ""
      // 0c: putstatic com/umeng/analytics/AnalyticsConfig.h Ljava/lang/String;
      // 0f: aload 0
      // 10: monitorexit
      // 11: return
      // 12: astore 1
      // 13: aload 0
      // 14: monitorexit
      // 15: aload 1
      // 16: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void turnOnRealTimeDebug(Map<String, String> var0) {
      Object var1 = f;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label134: {
         try {
            g = true;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label134;
         }

         if (var0 != null) {
            try {
               if (var0.containsKey("debugkey")) {
                  h = (String)var0.get("debugkey");
               }
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var23 = false;
               break label134;
            }
         }

         label123:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var24 = false;
            break label123;
         }
      }

      while (true) {
         Throwable var22 = var10000;

         try {
            // $VF: monitorexit
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var25 = false;
            continue;
         }
      }
   }
}
