package com.efs.sdk.base.core.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class b extends Handler {
   private static final Map<String, Long> a = new HashMap<String, Long>() {
      {
         this.put("flow_5min", Long.valueOf(300000L));
         this.put("flow_hour", Long.valueOf(3600000L));
         this.put("flow_day", Long.valueOf(86400000L));
      }
   };
   private static final Map<String, Long> b = new HashMap<String, Long>() {
      {
         Long var1 = 1048576L;
         this.put("flow_5min", var1);
         this.put("flow_hour", var1);
         this.put("flow_day", Long.valueOf(2097152L));
      }
   };
   private Map<String, AtomicInteger> c = new ConcurrentHashMap<>(5);
   private volatile SharedPreferences d;
   private volatile Editor e;
   private Context f = ControllerCenter.getGlobalEnvStruct().mAppContext;
   private String g = ControllerCenter.getGlobalEnvStruct().getAppid();

   private b() {
      super(com.efs.sdk.base.core.util.a.a.a.getLooper());
      this.b();
      File var1 = com.efs.sdk.base.core.util.a.c(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
      if (var1.exists()) {
         com.efs.sdk.base.core.util.b.b(var1);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static long a(Map<String, String> var0, String var1, String var2) {
      long var5 = b.get(var1);
      long var3 = var5;
      if (var0 != null) {
         var3 = var5;
         if (var0.containsKey(var2)) {
            var3 = var5;
            if (!TextUtils.isEmpty((CharSequence)var0.get(var2))) {
               try {
                  var3 = Long.parseLong((String)var0.get(var2));
               } catch (Throwable var8) {
                  Log.w("efs.flow", "get max flow error", var8);
                  return var5;
               }
            }
         }
      }

      return var3;
   }

   public static b a() {
      return b.a.a;
   }

   private static List<String> a(String var0, String var1, String var2) {
      ArrayList var3 = new ArrayList();
      var3.add(var0);
      if (!TextUtils.isEmpty(var1)) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var0);
         var4.append("_");
         var4.append(var1);
         var3.add(var4.toString());
      }

      if (!TextUtils.isEmpty(var2) && !"unknown".equalsIgnoreCase(var2)) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var0);
         var5.append("_");
         var5.append(var2);
         var3.add(var5.toString());
      }

      if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var0);
         var6.append("_");
         var6.append(var1);
         var6.append("_");
         var6.append(var2);
         var3.add(var6.toString());
      }

      return var3;
   }

   private void a(String var1) {
      if (!this.c.containsKey(var1) || this.c.get(var1) == null || this.c.get(var1).get() <= 10) {
         com.efs.sdk.base.core.f.f.a.a().a(com.efs.sdk.base.core.config.a.c.a().d.a, var1);
         if (var1.equals("flow_day")) {
            com.efs.sdk.base.core.f.f.a.a().a(com.efs.sdk.base.core.config.a.c.a().d.a);
         }

         if (!this.c.containsKey(var1)) {
            this.c.put(var1, new AtomicInteger());
         }

         this.c.get(var1).incrementAndGet();
      }
   }

   private boolean a(String var1, long var2, String var4, String var5, long var6) {
      this.b();
      SharedPreferences var13 = this.d;
      boolean var12 = false;
      if (var13 == null) {
         Log.w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
         return false;
      } else {
         List var16 = a(var1, var4, var5);
         Map var18 = com.efs.sdk.base.core.config.a.c.a().c();
         Iterator var14 = var16.iterator();

         while (true) {
            if (var14.hasNext()) {
               var4 = (String)var14.next();
               long var8 = this.d.getLong("curr_time_".concat(String.valueOf(var1)), System.currentTimeMillis());
               if (Math.abs(System.currentTimeMillis() - var8) > var2) {
                  Message var20 = Message.obtain();
                  var20.what = 1;
                  var20.obj = var1;
                  var20.arg1 = Long.valueOf(var2).intValue();
                  this.sendMessage(var20);
               }

               var8 = a(var18, var1, var4);
               long var10 = this.d.getLong(var4, 0L);
               if (var10 + var6 <= var8) {
                  continue;
               }

               StringBuilder var15 = new StringBuilder("flow limit, key: ");
               var15.append(var4);
               var15.append(", max: ");
               var15.append(var8);
               var15.append(", now: ");
               var15.append(var10);
               var15.append(", size: ");
               var15.append(var6);
               Log.i("efs.flow", var15.toString());
               this.a(var4);
               break;
            }

            var12 = true;
            break;
         }

         return var12;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b() {
      try {
         this.c();
      } catch (Throwable var3) {
         Log.e("efs.flow", "init sharedpreferences error", var3);
         return;
      }
   }

   private void c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc com/efs/sdk/base/core/c/b
      // 02: astore 1
      // 03: aload 0
      // 04: getfield com/efs/sdk/base/core/c/b.d Landroid/content/SharedPreferences;
      // 07: ifnonnull 4a
      // 0a: aload 1
      // 0b: monitorenter
      // 0c: aload 0
      // 0d: getfield com/efs/sdk/base/core/c/b.d Landroid/content/SharedPreferences;
      // 10: ifnonnull 40
      // 13: new java/lang/StringBuilder
      // 16: astore 2
      // 17: aload 2
      // 18: invokespecial java/lang/StringBuilder.<init> ()V
      // 1b: aload 2
      // 1c: aload 0
      // 1d: getfield com/efs/sdk/base/core/c/b.g Ljava/lang/String;
      // 20: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 23: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 26: pop
      // 27: aload 2
      // 28: ldc_w "_flow"
      // 2b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2e: pop
      // 2f: aload 2
      // 30: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 33: astore 2
      // 34: aload 0
      // 35: aload 0
      // 36: getfield com/efs/sdk/base/core/c/b.f Landroid/content/Context;
      // 39: aload 2
      // 3a: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils.getSharedPreferences (Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;
      // 3d: putfield com/efs/sdk/base/core/c/b.d Landroid/content/SharedPreferences;
      // 40: aload 1
      // 41: monitorexit
      // 42: goto 4a
      // 45: astore 2
      // 46: aload 1
      // 47: monitorexit
      // 48: aload 2
      // 49: athrow
      // 4a: aload 0
      // 4b: getfield com/efs/sdk/base/core/c/b.e Landroid/content/SharedPreferences$Editor;
      // 4e: ifnonnull 6f
      // 51: aload 1
      // 52: monitorenter
      // 53: aload 0
      // 54: getfield com/efs/sdk/base/core/c/b.e Landroid/content/SharedPreferences$Editor;
      // 57: ifnonnull 67
      // 5a: aload 0
      // 5b: aload 0
      // 5c: getfield com/efs/sdk/base/core/c/b.d Landroid/content/SharedPreferences;
      // 5f: invokeinterface android/content/SharedPreferences.edit ()Landroid/content/SharedPreferences$Editor; 1
      // 64: putfield com/efs/sdk/base/core/c/b.e Landroid/content/SharedPreferences$Editor;
      // 67: aload 1
      // 68: monitorexit
      // 69: return
      // 6a: astore 2
      // 6b: aload 1
      // 6c: monitorexit
      // 6d: aload 2
      // 6e: athrow
      // 6f: return
   }

   public final boolean a(String var1, long var2) {
      String var7 = com.efs.sdk.base.core.config.b.a.a().a();
      Iterator var6 = a.entrySet().iterator();
      boolean var4 = true;

      while (var6.hasNext()) {
         Entry var8 = (Entry)var6.next();
         boolean var5 = this.a((String)var8.getKey(), (Long)var8.getValue(), var1, var7, var2);
         var4 = var5;
         if (!var5) {
            var4 = var5;
            break;
         }
      }

      return var4;
   }

   public void handleMessage(Message var1) {
      super.handleMessage(var1);
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            StringBuilder var16 = new StringBuilder("flow stat listener not support action '");
            var16.append(var1.what);
            var16.append("'");
            Log.w("efs.flow", var16.toString());
         } else {
            String var15 = String.valueOf(var1.obj);
            long var13 = (long)var1.arg1;
            this.b();
            if (this.d == null) {
               Log.w("efs.flow", "sharedpreferences is null, cann't get last refresh timestamp");
            } else if (this.e == null) {
               Log.w("efs.flow", "sharedpreferences editor is null, cann't refresh timestamp");
            } else {
               String var12 = "curr_time_".concat(String.valueOf(var15));
               long var14 = this.d.getLong(var12, System.currentTimeMillis());
               if (Math.abs(System.currentTimeMillis() - var14) >= var13) {
                  for (String var17 : this.d.getAll().keySet()) {
                     if (var17.startsWith(var15)) {
                        this.e.putLong(var17, 0L);
                     }
                  }

                  this.e.putLong(var12, System.currentTimeMillis());
                  this.e.apply();
                  this.c.clear();
               }
            }
         }
      } else {
         this.b();
         if (this.d == null) {
            Log.w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
         } else if (this.e == null) {
            Log.w("efs.flow", "sharedpreferences editor is null, cann't refresh flow stat");
         } else {
            String var7 = String.valueOf(var1.obj);
            long var5 = (long)var1.arg1;
            String var8 = com.efs.sdk.base.core.config.b.a.a().a();

            for (String var9 : a.keySet()) {
               String var10 = "curr_time_".concat(String.valueOf(var9));
               if (!this.d.contains(var10)) {
                  this.e.putLong(var10, System.currentTimeMillis());
               }

               for (String var20 : a(var9, var7, var8)) {
                  long var3 = this.d.getLong(var20, 0L);
                  this.e.putLong(var20, var3 + var5);
               }
            }

            this.e.apply();
         }
      }
   }

   static final class a {
      private static final b a = new b((byte)0);
   }
}
