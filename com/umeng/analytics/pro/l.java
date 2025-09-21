package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.os.Build.VERSION;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

public class l {
   public static String a;
   static String d = null;
   static int e = -1;
   private static JSONArray i = new JSONArray();
   private static Object j = new Object();
   private static Application k = null;
   private static boolean o = true;
   private static Object p = new Object();
   private static ap q = new com.umeng.analytics.vshelper.b();
   boolean b;
   boolean c;
   com.umeng.analytics.vshelper.a f;
   ActivityLifecycleCallbacks g;
   private final Map<String, Long> h = new HashMap<>();
   private boolean l = false;
   private int m;
   private int n;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private l() {
      this.b = false;
      this.c = false;
      this.m = 0;
      this.n = 0;
      this.f = PageNameMonitor.getInstance();
      this.g = new ActivityLifecycleCallbacks(this) {
         final l a;

         {
            this.a = var1;
         }

         public void onActivityCreated(Activity var1, Bundle var2) {
            com.umeng.analytics.pro.l.q.a(var1, var2);
         }

         public void onActivityDestroyed(Activity var1) {
         }

         public void onActivityPaused(Activity param1) {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            //
            // Bytecode:
            // 00: ldc "header_first_resume"
            // 02: invokestatic com/umeng/commonsdk/config/FieldManager.allow (Ljava/lang/String;)Z
            // 05: ifeq 28
            // 08: ldc "MobclickRT"
            // 0a: ldc "--->>> onActivityPaused: FirstResumeTrigger enabled."
            // 0c: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
            // 0f: invokestatic com/umeng/analytics/pro/l.d ()Ljava/lang/Object;
            // 12: astore 2
            // 13: aload 2
            // 14: monitorenter
            // 15: invokestatic com/umeng/analytics/pro/l.e ()Z
            // 18: ifeq 1e
            // 1b: aload 2
            // 1c: monitorexit
            // 1d: return
            // 1e: aload 2
            // 1f: monitorexit
            // 20: goto 2f
            // 23: astore 1
            // 24: aload 2
            // 25: monitorexit
            // 26: aload 1
            // 27: athrow
            // 28: ldc "MobclickRT"
            // 2a: ldc "--->>> onActivityPaused: FirstResumeTrigger disabled."
            // 2c: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
            // 2f: getstatic com/umeng/commonsdk/UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION Lcom/umeng/analytics/MobclickAgent$PageMode;
            // 32: getstatic com/umeng/analytics/MobclickAgent$PageMode.AUTO Lcom/umeng/analytics/MobclickAgent$PageMode;
            // 35: if_acmpeq 48
            // 38: getstatic com/umeng/commonsdk/UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION Lcom/umeng/analytics/MobclickAgent$PageMode;
            // 3b: getstatic com/umeng/analytics/MobclickAgent$PageMode.MANUAL Lcom/umeng/analytics/MobclickAgent$PageMode;
            // 3e: if_acmpne 47
            // 41: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
            // 44: invokevirtual com/umeng/analytics/b.i ()V
            // 47: return
            // 48: aload 0
            // 49: getfield com/umeng/analytics/pro/l$1.a Lcom/umeng/analytics/pro/l;
            // 4c: aload 1
            // 4d: invokestatic com/umeng/analytics/pro/l.b (Lcom/umeng/analytics/pro/l;Landroid/app/Activity;)V
            // 50: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
            // 53: invokevirtual com/umeng/analytics/b.i ()V
            // 56: aload 0
            // 57: getfield com/umeng/analytics/pro/l$1.a Lcom/umeng/analytics/pro/l;
            // 5a: bipush 0
            // 5b: putfield com/umeng/analytics/pro/l.b Z
            // 5e: invokestatic com/umeng/analytics/pro/l.f ()Lcom/umeng/analytics/pro/ap;
            // 61: aload 1
            // 62: invokeinterface com/umeng/analytics/pro/ap.d (Landroid/app/Activity;)V 2
            // 67: return
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // $VF: Could not create synchronized statement, marking monitor enters and exits
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public void onActivityResumed(Activity var1) {
            if (FieldManager.allow("header_first_resume")) {
               UMRTLog.i("MobclickRT", "--->>> onActivityResumed: FirstResumeTrigger enabled.");
               Object var2 = com.umeng.analytics.pro.l.p;
               synchronized (var2){} // $VF: monitorenter 

               label126: {
                  Throwable var10000;
                  label118: {
                     try {
                        if (com.umeng.analytics.pro.l.o) {
                           com.umeng.analytics.pro.l.o = false;
                        }
                     } catch (Throwable var14) {
                        var10000 = var14;
                        boolean var10001 = false;
                        break label118;
                     }

                     label115:
                     try {
                        // $VF: monitorexit
                        break label126;
                     } catch (Throwable var13) {
                        var10000 = var13;
                        boolean var16 = false;
                        break label115;
                     }
                  }

                  while (true) {
                     Throwable var15 = var10000;

                     try {
                        // $VF: monitorexit
                        throw var15;
                     } catch (Throwable var12) {
                        var10000 = var12;
                        boolean var17 = false;
                        continue;
                     }
                  }
               }

               this.a.a(var1);
            } else {
               UMRTLog.i("MobclickRT", "--->>> onActivityResumed: FirstResumeTrigger disabled.");
               this.a.a(var1);
            }

            com.umeng.analytics.pro.l.q.c(var1);
         }

         public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
         }

         public void onActivityStarted(Activity var1) {
            if (var1 != null) {
               if (this.a.m <= 0) {
                  if (com.umeng.analytics.pro.l.d == null) {
                     com.umeng.analytics.pro.l.d = UUID.randomUUID().toString();
                  }

                  if (com.umeng.analytics.pro.l.e == -1) {
                     com.umeng.analytics.pro.l.e = var1.isTaskRoot();
                  }

                  if (com.umeng.analytics.pro.l.e == 0 && UMUtils.isMainProgress(var1)) {
                     HashMap var4 = new HashMap();
                     var4.put("activityName", var1.toString());
                     var4.put("pid", Process.myPid());
                     var4.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(var1)));
                     com.umeng.analytics.b var3 = com.umeng.analytics.b.a();
                     if (var3 != null) {
                        var3.a(var1, "$$_onUMengEnterForegroundInitError", var4);
                     }

                     com.umeng.analytics.pro.l.e = -2;
                     if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(2, "请在Application.onCreate函数中使用UMConfigure.preInit函数初始化友盟sdk");
                     }
                  } else if (com.umeng.analytics.pro.l.e == 1 || !UMUtils.isMainProgress(var1)) {
                     HashMap var2 = new HashMap();
                     var2.put("pairUUID", com.umeng.analytics.pro.l.d);
                     var2.put("pid", Process.myPid());
                     var2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(var1)));
                     var2.put("activityName", var1.toString());
                     if (com.umeng.analytics.b.a() != null) {
                        com.umeng.analytics.b.a().a(var1, "$$_onUMengEnterForeground", var2);
                     }
                  }
               }

               if (this.a.n < 0) {
                  this.a.n++;
               } else {
                  this.a.m++;
               }
            }
         }

         public void onActivityStopped(Activity var1) {
            MobclickAgent.PageMode var2 = UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION;
            var2 = MobclickAgent.PageMode.AUTO;
            if (var1 != null) {
               if (var1.isChangingConfigurations()) {
                  this.a.n--;
               } else {
                  this.a.m--;
                  if (this.a.m <= 0
                     && (com.umeng.analytics.pro.l.e != 0 || !UMUtils.isMainProgress(var1))
                     && (com.umeng.analytics.pro.l.e == 1 || com.umeng.analytics.pro.l.e == 0 && !UMUtils.isMainProgress(var1))
                     && var1 != null) {
                     HashMap var3 = new HashMap();
                     var3.put("pairUUID", com.umeng.analytics.pro.l.d);
                     var3.put("reason", "Normal");
                     var3.put("pid", Process.myPid());
                     var3.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(var1)));
                     var3.put("activityName", var1.toString());
                     com.umeng.analytics.b var5 = com.umeng.analytics.b.a();
                     if (var5 != null) {
                        var5.a(var1, "$$_onUMengEnterBackground", var3);
                     }

                     if (com.umeng.analytics.pro.l.d != null) {
                        com.umeng.analytics.pro.l.d = null;
                     }
                  }
               }
            }
         }
      };
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (k != null) {
               this.g();
            }

            // $VF: monitorexit
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var15 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static l a(Context var0) {
      Class<l> var1 = l.class;
      synchronized (var1){} // $VF: monitorenter 

      label161: {
         Throwable var10000;
         label160: {
            label166: {
               try {
                  if (k != null) {
                     break label166;
                  }
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var10001 = false;
                  break label160;
               }

               label147:
               if (var0 != null) {
                  try {
                     if (var0 instanceof Activity) {
                        k = ((Activity)var0).getApplication();
                        break label147;
                     }
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var24 = false;
                     break label160;
                  }

                  try {
                     if (var0 instanceof Application) {
                        k = (Application)var0;
                     }
                  } catch (Throwable var19) {
                     var10000 = var19;
                     boolean var25 = false;
                     break label160;
                  }
               }
            }

            label143:
            try {
               var23 = l.a.a;
               break label161;
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var26 = false;
               break label143;
            }
         }

         Throwable var22 = var10000;
         // $VF: monitorexit
         throw var22;
      }

      // $VF: monitorexit
      return var23;
   }

   private void a(Activity param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION Lcom/umeng/analytics/MobclickAgent$PageMode;
      // 03: getstatic com/umeng/analytics/MobclickAgent$PageMode.AUTO Lcom/umeng/analytics/MobclickAgent$PageMode;
      // 06: if_acmpeq 28
      // 09: getstatic com/umeng/commonsdk/UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION Lcom/umeng/analytics/MobclickAgent$PageMode;
      // 0c: getstatic com/umeng/analytics/MobclickAgent$PageMode.MANUAL Lcom/umeng/analytics/MobclickAgent$PageMode;
      // 0f: if_acmpne b8
      // 12: getstatic com/umeng/analytics/pro/l.p Ljava/lang/Object;
      // 15: astore 2
      // 16: aload 2
      // 17: monitorenter
      // 18: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
      // 1b: invokevirtual com/umeng/analytics/b.h ()V
      // 1e: aload 2
      // 1f: monitorexit
      // 20: goto b8
      // 23: astore 1
      // 24: aload 2
      // 25: monitorexit
      // 26: aload 1
      // 27: athrow
      // 28: aload 1
      // 29: ifnull b8
      // 2c: new java/lang/StringBuilder
      // 2f: dup
      // 30: invokespecial java/lang/StringBuilder.<init> ()V
      // 33: astore 2
      // 34: aload 2
      // 35: aload 1
      // 36: invokevirtual android/app/Activity.getPackageName ()Ljava/lang/String;
      // 39: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3c: pop
      // 3d: aload 2
      // 3e: ldc "."
      // 40: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 43: pop
      // 44: aload 2
      // 45: aload 1
      // 46: invokevirtual android/app/Activity.getLocalClassName ()Ljava/lang/String;
      // 49: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4c: pop
      // 4d: aload 2
      // 4e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 51: astore 2
      // 52: aload 0
      // 53: getfield com/umeng/analytics/pro/l.f Lcom/umeng/analytics/vshelper/a;
      // 56: aload 2
      // 57: invokeinterface com/umeng/analytics/vshelper/a.activityResume (Ljava/lang/String;)V 2
      // 5c: aload 0
      // 5d: getfield com/umeng/analytics/pro/l.b Z
      // 60: ifeq 9d
      // 63: aload 0
      // 64: bipush 0
      // 65: putfield com/umeng/analytics/pro/l.b Z
      // 68: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 6b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 6e: ifne 96
      // 71: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 74: aload 2
      // 75: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 78: ifne b8
      // 7b: aload 0
      // 7c: aload 1
      // 7d: invokespecial com/umeng/analytics/pro/l.b (Landroid/app/Activity;)V
      // 80: getstatic com/umeng/analytics/pro/l.p Ljava/lang/Object;
      // 83: astore 1
      // 84: aload 1
      // 85: monitorenter
      // 86: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
      // 89: invokevirtual com/umeng/analytics/b.h ()V
      // 8c: aload 1
      // 8d: monitorexit
      // 8e: goto b8
      // 91: astore 2
      // 92: aload 1
      // 93: monitorexit
      // 94: aload 2
      // 95: athrow
      // 96: aload 2
      // 97: putstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 9a: goto b8
      // 9d: aload 0
      // 9e: aload 1
      // 9f: invokespecial com/umeng/analytics/pro/l.b (Landroid/app/Activity;)V
      // a2: getstatic com/umeng/analytics/pro/l.p Ljava/lang/Object;
      // a5: astore 2
      // a6: aload 2
      // a7: monitorenter
      // a8: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
      // ab: invokevirtual com/umeng/analytics/b.h ()V
      // ae: aload 2
      // af: monitorexit
      // b0: goto b8
      // b3: astore 1
      // b4: aload 2
      // b5: monitorexit
      // b6: aload 1
      // b7: athrow
      // b8: return
   }

   public static void a(Context var0, String var1) {
      if (e == 1 && UMUtils.isMainProgress(var0)) {
         HashMap var2 = new HashMap();
         var2.put("pairUUID", d);
         var2.put("reason", var1);
         if (d != null) {
            d = null;
         }

         if (var0 != null) {
            var2.put("pid", Process.myPid());
            var2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(var0)));
            var2.put("Context", var0.toString());
            com.umeng.analytics.b.a().a(var0, "$$_onUMengEnterBackground", (Map<String, Object>)var2);
         }
      }
   }

   private void b(Activity param1) {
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
      // 00: new java/lang/StringBuilder
      // 03: dup
      // 04: invokespecial java/lang/StringBuilder.<init> ()V
      // 07: astore 2
      // 08: aload 2
      // 09: aload 1
      // 0a: invokevirtual android/app/Activity.getPackageName ()Ljava/lang/String;
      // 0d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10: pop
      // 11: aload 2
      // 12: ldc "."
      // 14: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17: pop
      // 18: aload 2
      // 19: aload 1
      // 1a: invokevirtual android/app/Activity.getLocalClassName ()Ljava/lang/String;
      // 1d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 20: pop
      // 21: aload 2
      // 22: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 25: putstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 28: aload 0
      // 29: getfield com/umeng/analytics/pro/l.h Ljava/util/Map;
      // 2c: astore 1
      // 2d: aload 1
      // 2e: monitorenter
      // 2f: aload 0
      // 30: getfield com/umeng/analytics/pro/l.h Ljava/util/Map;
      // 33: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 36: invokestatic java/lang/System.currentTimeMillis ()J
      // 39: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 41: pop
      // 42: aload 1
      // 43: monitorexit
      // 44: return
      // 45: astore 2
      // 46: aload 1
      // 47: monitorexit
      // 48: aload 2
      // 49: athrow
   }

   private void c(Activity param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/umeng/analytics/pro/l.h Ljava/util/Map;
      // 04: astore 7
      // 06: aload 7
      // 08: monitorenter
      // 09: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 0c: ifnonnull 41
      // 0f: aload 1
      // 10: ifnull 41
      // 13: new java/lang/StringBuilder
      // 16: astore 8
      // 18: aload 8
      // 1a: invokespecial java/lang/StringBuilder.<init> ()V
      // 1d: aload 8
      // 1f: aload 1
      // 20: invokevirtual android/app/Activity.getPackageName ()Ljava/lang/String;
      // 23: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 26: pop
      // 27: aload 8
      // 29: ldc "."
      // 2b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2e: pop
      // 2f: aload 8
      // 31: aload 1
      // 32: invokevirtual android/app/Activity.getLocalClassName ()Ljava/lang/String;
      // 35: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38: pop
      // 39: aload 8
      // 3b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3e: putstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 41: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 44: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 47: istore 6
      // 49: lconst_0
      // 4a: lstore 4
      // 4c: iload 6
      // 4e: ifne 8e
      // 51: aload 0
      // 52: getfield com/umeng/analytics/pro/l.h Ljava/util/Map;
      // 55: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 58: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 5d: ifeq 8e
      // 60: aload 0
      // 61: getfield com/umeng/analytics/pro/l.h Ljava/util/Map;
      // 64: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 67: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 6c: checkcast java/lang/Long
      // 6f: invokevirtual java/lang/Long.longValue ()J
      // 72: lstore 2
      // 73: invokestatic java/lang/System.currentTimeMillis ()J
      // 76: lstore 4
      // 78: aload 0
      // 79: getfield com/umeng/analytics/pro/l.h Ljava/util/Map;
      // 7c: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // 7f: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 84: pop
      // 85: lload 4
      // 87: lload 2
      // 88: lsub
      // 89: lstore 4
      // 8b: goto 90
      // 8e: lconst_0
      // 8f: lstore 2
      // 90: aload 7
      // 92: monitorexit
      // 93: getstatic com/umeng/analytics/pro/l.j Ljava/lang/Object;
      // 96: astore 1
      // 97: aload 1
      // 98: monitorenter
      // 99: new org/json/JSONObject
      // 9c: astore 7
      // 9e: aload 7
      // a0: invokespecial org/json/JSONObject.<init> ()V
      // a3: aload 7
      // a5: ldc "page_name"
      // a7: getstatic com/umeng/analytics/pro/l.a Ljava/lang/String;
      // aa: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // ad: pop
      // ae: aload 7
      // b0: ldc "duration"
      // b2: lload 4
      // b4: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // b7: pop
      // b8: aload 7
      // ba: ldc_w "page_start"
      // bd: lload 2
      // be: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // c1: pop
      // c2: aload 7
      // c4: ldc_w "type"
      // c7: bipush 0
      // c8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // cb: pop
      // cc: getstatic com/umeng/analytics/pro/l.i Lorg/json/JSONArray;
      // cf: aload 7
      // d1: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // d4: pop
      // d5: aload 1
      // d6: monitorexit
      // d7: goto e7
      // da: astore 7
      // dc: aload 1
      // dd: monitorexit
      // de: aload 7
      // e0: athrow
      // e1: astore 1
      // e2: aload 7
      // e4: monitorexit
      // e5: aload 1
      // e6: athrow
      // e7: return
      // e8: astore 1
      // e9: goto e7
      // ec: astore 7
      // ee: goto d5
   }

   public static void c(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnull 5d
      // 04: new org/json/JSONObject
      // 07: astore 1
      // 08: aload 1
      // 09: invokespecial org/json/JSONObject.<init> ()V
      // 0c: getstatic com/umeng/analytics/pro/l.j Ljava/lang/Object;
      // 0f: astore 3
      // 10: aload 3
      // 11: monitorenter
      // 12: getstatic com/umeng/analytics/pro/l.i Lorg/json/JSONArray;
      // 15: invokevirtual org/json/JSONArray.toString ()Ljava/lang/String;
      // 18: astore 2
      // 19: new org/json/JSONArray
      // 1c: astore 4
      // 1e: aload 4
      // 20: invokespecial org/json/JSONArray.<init> ()V
      // 23: aload 4
      // 25: putstatic com/umeng/analytics/pro/l.i Lorg/json/JSONArray;
      // 28: aload 3
      // 29: monitorexit
      // 2a: aload 2
      // 2b: invokevirtual java/lang/String.length ()I
      // 2e: ifle 5d
      // 31: new org/json/JSONArray
      // 34: astore 3
      // 35: aload 3
      // 36: aload 2
      // 37: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 3a: aload 1
      // 3b: ldc_w "__b"
      // 3e: aload 3
      // 3f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 42: pop
      // 43: aload 0
      // 44: invokestatic com/umeng/analytics/pro/i.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/i;
      // 47: invokestatic com/umeng/analytics/pro/u.a ()Lcom/umeng/analytics/pro/u;
      // 4a: invokevirtual com/umeng/analytics/pro/u.c ()Ljava/lang/String;
      // 4d: aload 1
      // 4e: getstatic com/umeng/analytics/pro/i$a.a Lcom/umeng/analytics/pro/i$a;
      // 51: invokevirtual com/umeng/analytics/pro/i.a (Ljava/lang/String;Lorg/json/JSONObject;Lcom/umeng/analytics/pro/i$a;)Z
      // 54: pop
      // 55: goto 5d
      // 58: astore 0
      // 59: aload 3
      // 5a: monitorexit
      // 5b: aload 0
      // 5c: athrow
      // 5d: return
      // 5e: astore 0
      // 5f: goto 5d
   }

   private void g() {
      if (!this.l) {
         this.l = true;
         if (k != null && VERSION.SDK_INT >= 14) {
            k.registerActivityLifecycleCallbacks(this.g);
         }
      }
   }

   public boolean a() {
      return this.l;
   }

   public void b() {
      this.l = false;
      if (k != null) {
         if (VERSION.SDK_INT >= 14) {
            k.unregisterActivityLifecycleCallbacks(this.g);
         }

         k = null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b(Context var1) {
      Object var2 = p;
      synchronized (var2){} // $VF: monitorenter 

      label122: {
         Throwable var10000;
         label117: {
            try {
               if (o) {
                  o = false;
                  // $VF: monitorexit
                  break label122;
               }

               UMRTLog.e("MobclickRT", "--->>> init触发onResume: firstResumeCall = false，直接返回。");
               // $VF: monitorexit
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label117;
            }

            label109:
            try {
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var19 = false;
               break label109;
            }
         }

         while (true) {
            Throwable var16 = var10000;

            try {
               // $VF: monitorexit
               throw var16;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var20 = false;
               continue;
            }
         }
      }

      Activity var3 = DeviceConfig.getGlobleActivity(var1);
      if (var3 == null) {
         UMRTLog.e("MobclickRT", "--->>> init触发onResume: 无前台Activity，直接退出。");
      } else {
         var2 = var3.getLocalClassName();
         StringBuilder var17 = new StringBuilder();
         var17.append("--->>> init触发onResume: 补救成功，前台Activity名：");
         var17.append((String)var2);
         UMRTLog.e("MobclickRT", var17.toString());
         this.a(var3);
      }
   }

   public void c() {
      this.c(null);
      this.b();
   }

   private static class a {
      private static final l a = new l();
   }
}
