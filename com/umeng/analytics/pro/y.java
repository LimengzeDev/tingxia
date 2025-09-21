package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.ArrayList;
import java.util.List;

public class y {
   private static volatile y c;
   private w a = new x();
   private String b;
   private List<y.a> d;
   private String e;

   private y() {
   }

   private long a(Context var1, String var2) {
      long var3;
      try {
         var3 = PreferenceWrapper.getDefault(var1).getLong(var2, 0L);
      } catch (Exception var7) {
         var3 = 0L;
      }

      long var5 = var3;
      if (var3 <= 0L) {
         var5 = System.currentTimeMillis();
      }

      return var5;
   }

   public static y a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/pro/y.c Lcom/umeng/analytics/pro/y;
      // 03: ifnonnull 27
      // 06: ldc com/umeng/analytics/pro/y
      // 08: astore 0
      // 09: aload 0
      // 0a: monitorenter
      // 0b: getstatic com/umeng/analytics/pro/y.c Lcom/umeng/analytics/pro/y;
      // 0e: ifnonnull 1d
      // 11: new com/umeng/analytics/pro/y
      // 14: astore 1
      // 15: aload 1
      // 16: invokespecial com/umeng/analytics/pro/y.<init> ()V
      // 19: aload 1
      // 1a: putstatic com/umeng/analytics/pro/y.c Lcom/umeng/analytics/pro/y;
      // 1d: aload 0
      // 1e: monitorexit
      // 1f: goto 27
      // 22: astore 1
      // 23: aload 0
      // 24: monitorexit
      // 25: aload 1
      // 26: athrow
      // 27: getstatic com/umeng/analytics/pro/y.c Lcom/umeng/analytics/pro/y;
      // 2a: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void a(long var1, long var3, long var5, String var7, boolean var8) {
      List var9 = this.d;
      if (var9 != null) {
         for (y.a var10 : var9) {
            if (var8) {
               try {
                  var10.a(var7, this.b, var1, var3, var5);
               } catch (Exception var11) {
                  boolean var10001 = false;
               }
            } else {
               try {
                  var10.a(this.b, var1, var3, var5);
               } catch (Exception var12) {
                  boolean var14 = false;
               }
            }
         }
      }
   }

   private String f(Context var1) {
      try {
         Editor var10 = PreferenceWrapper.getDefault(var1).edit();
         var10.putString("pre_session_id", this.d(var1));
         var10.commit();
      } catch (Exception var12) {
      }

      long var4 = this.h(var1);
      long var2 = this.i(var1);
      String var13 = this.b;
      long var8 = u.a(var1);
      long var6 = var8 * 5000L;
      StringBuilder var11 = new StringBuilder();
      var11.append("--->>>*** 读取 foreground count 值完成，count次数：");
      var11.append(var8);
      UMRTLog.e("MobclickRT", var11.toString());
      if (FieldManager.allow("header_foreground_count")) {
         if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.e("MobclickRT", "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
         } else {
            UMRTLog.e("MobclickRT", "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。");
         }
      } else {
         UMRTLog.e("MobclickRT", "--->>>*** foreground count druation云控参数关闭。");
      }

      this.a(var2, var4, var6, var13, false);
      this.b = this.a.a(var1);
      this.a(var2, var4, var6, var13, true);
      this.a.a(var1, this.b);
      return this.b;
   }

   private boolean g(Context var1) {
      return TextUtils.isEmpty(this.b) ? false : i.a(var1).a(this.b) > 0L;
   }

   private long h(Context var1) {
      return this.a(var1, "a_end_time");
   }

   private long i(Context var1) {
      return this.a(var1, "session_start_time");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean j(Context var1) {
      var1 = UMGlobalContext.getAppContext(var1);

      long var4;
      long var6;
      boolean var10;
      try {
         SharedPreferences var11 = PreferenceWrapper.getDefault(var1);
         var6 = var11.getLong("a_start_time", 0L);
         var4 = var11.getLong("a_end_time", 0L);
         var10 = FieldManager.allow("header_foreground_count");
      } catch (Exception var15) {
         boolean var10001 = false;
         return false;
      }

      long var2 = var4;
      if (var10) {
         var2 = var4;
         if (var6 > 0L) {
            var2 = var4;
            if (var4 == 0L) {
               long var8;
               try {
                  var8 = u.a(var1);
               } catch (Exception var14) {
                  boolean var18 = false;
                  return false;
               }

               var2 = var4;
               if (var8 > 0L) {
                  try {
                     UMRTLog.e("MobclickRT", "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                  } catch (Exception var13) {
                     boolean var19 = false;
                     return false;
                  }

                  var2 = var6 + var8 * 5000L;
               }
            }
         }
      }

      try {
         StringBuilder var17 = new StringBuilder();
         var17.append("--->>> interval of last session is: ");
         var17.append(var2 - var6);
         UMRTLog.i("MobclickRT", var17.toString());
         return this.a.a(var6, var2);
      } catch (Exception var12) {
         boolean var20 = false;
         return false;
      }
   }

   public String a(Context param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getAppContext (Landroid/content/Context;)Landroid/content/Context;
      // 04: astore 4
      // 06: aload 4
      // 08: ifnonnull 0e
      // 0b: ldc ""
      // 0d: areturn
      // 0e: ldc ""
      // 10: astore 2
      // 11: ldc com/umeng/analytics/pro/y
      // 13: astore 3
      // 14: aload 2
      // 15: astore 1
      // 16: aload 3
      // 17: monitorenter
      // 18: aload 2
      // 19: astore 1
      // 1a: aload 4
      // 1c: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 1f: ldc "pre_session_id"
      // 21: ldc ""
      // 23: invokeinterface android/content/SharedPreferences.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 28: astore 2
      // 29: aload 2
      // 2a: astore 1
      // 2b: aload 3
      // 2c: monitorexit
      // 2d: aload 2
      // 2e: astore 1
      // 2f: goto 37
      // 32: astore 2
      // 33: aload 3
      // 34: monitorexit
      // 35: aload 2
      // 36: athrow
      // 37: aload 1
      // 38: areturn
      // 39: astore 2
      // 3a: goto 37
   }

   public String a(Context var1, long var2) {
      if (TextUtils.isEmpty(this.e)) {
         StringBuilder var6 = new StringBuilder();
         var6.append("SUB");
         var6.append(var2);
         String var5 = var6.toString();
         StringBuilder var4 = new StringBuilder();
         var4.append(var5);
         StringBuilder var7 = new StringBuilder();
         var7.append("%0");
         var7.append(32 - var5.length());
         var7.append("d");
         var4.append(String.format(var7.toString(), 0));
         this.e = var4.toString();
      }

      return this.e;
   }

   public void a(long var1) {
      this.a.a(var1);
   }

   public void a(y.a var1) {
      if (var1 != null) {
         if (this.d == null) {
            this.d = new ArrayList<>();
         }

         if (!this.d.contains(var1)) {
            this.d.add(var1);
         }
      }
   }

   public long b() {
      return this.a.a();
   }

   public String b(Context param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 1
      // 03: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getAppContext (Landroid/content/Context;)Landroid/content/Context;
      // 06: astore 1
      // 07: aload 1
      // 08: ifnonnull 10
      // 0b: aload 0
      // 0c: monitorexit
      // 0d: ldc ""
      // 0f: areturn
      // 10: aload 0
      // 11: aload 0
      // 12: aload 1
      // 13: invokevirtual com/umeng/analytics/pro/y.d (Landroid/content/Context;)Ljava/lang/String;
      // 16: putfield com/umeng/analytics/pro/y.b Ljava/lang/String;
      // 19: aload 0
      // 1a: aload 1
      // 1b: invokevirtual com/umeng/analytics/pro/y.e (Landroid/content/Context;)Z
      // 1e: istore 2
      // 1f: iload 2
      // 20: ifeq 2c
      // 23: aload 0
      // 24: aload 0
      // 25: aload 1
      // 26: invokespecial com/umeng/analytics/pro/y.f (Landroid/content/Context;)Ljava/lang/String;
      // 29: putfield com/umeng/analytics/pro/y.b Ljava/lang/String;
      // 2c: aload 0
      // 2d: getfield com/umeng/analytics/pro/y.b Ljava/lang/String;
      // 30: astore 1
      // 31: aload 0
      // 32: monitorexit
      // 33: aload 1
      // 34: areturn
      // 35: astore 1
      // 36: aload 0
      // 37: monitorexit
      // 38: aload 1
      // 39: athrow
      // 3a: astore 1
      // 3b: goto 2c
   }

   public void b(y.a var1) {
      if (var1 != null) {
         List var2 = this.d;
         if (var2 != null && var2.size() != 0) {
            this.d.remove(var1);
         }
      }
   }

   public String c(Context var1) {
      var1 = UMGlobalContext.getAppContext(var1);
      if (var1 == null) {
         return "";
      } else {
         try {
            this.b = this.f(var1);
         } catch (Exception var2) {
         }

         return this.b;
      }
   }

   public String d(Context var1) {
      if (TextUtils.isEmpty(this.b)) {
         try {
            this.b = PreferenceWrapper.getDefault(var1).getString("session_id", null);
         } catch (Exception var2) {
         }
      }

      return this.b;
   }

   public boolean e(Context var1) {
      if (TextUtils.isEmpty(this.b)) {
         this.b = this.d(var1);
      }

      boolean var2;
      if (!TextUtils.isEmpty(this.b) && !this.j(var1) && !this.g(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public interface a {
      void a(String var1, long var2, long var4, long var6);

      void a(String var1, String var2, long var3, long var5, long var7);
   }
}
