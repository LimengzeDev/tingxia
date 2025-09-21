package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class j {
   public static final String a = "UM_PROBE_DATA";
   public static final String b = "_dsk_s";
   public static final String c = "_thm_z";
   public static final String d = "_gdf_r";
   private static Object e = new Object();

   public static int a(String var0, String var1) throws IOException {
      int var2 = VERSION.SDK_INT;
      byte var3 = -1;
      if (var2 > 28) {
         return -1;
      } else {
         Process var5 = Runtime.getRuntime().exec(var0);
         BufferedReader var8 = new BufferedReader(new InputStreamReader(var5.getInputStream()));

         while (true) {
            String var6 = var8.readLine();
            if (var6 != null) {
               if (!var6.contains(var1)) {
                  continue;
               }

               var9 = 1;
               break;
            }

            var9 = -1;
            break;
         }

         int var4;
         try {
            var4 = var5.waitFor();
         } catch (InterruptedException var7) {
            return var3;
         }

         if (var4 != 0) {
            var9 = var3;
         }

         return var9;
      }
   }

   public static String a() {
      String var1 = "thermal_zone";

      int var0;
      try {
         var0 = a("ls /sys/class/thermal", "thermal_zone");
      } finally {
         ;
      }

      if (var0 <= 0) {
         if (var0 < 0) {
            var1 = "noper";
         } else {
            var1 = "unknown";
         }
      }

      return var1;
   }

   public static String a(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 2
      // 02: aload 0
      // 03: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 06: ldc "UM_PROBE_DATA"
      // 08: bipush 0
      // 09: invokevirtual android/content/Context.getSharedPreferences (Ljava/lang/String;I)Landroid/content/SharedPreferences;
      // 0c: astore 3
      // 0d: aload 2
      // 0e: astore 1
      // 0f: aload 3
      // 10: ifnull 71
      // 13: new org/json/JSONObject
      // 16: astore 4
      // 18: aload 4
      // 1a: invokespecial org/json/JSONObject.<init> ()V
      // 1d: getstatic com/umeng/commonsdk/internal/utils/j.e Ljava/lang/Object;
      // 20: astore 1
      // 21: aload 1
      // 22: monitorenter
      // 23: aload 4
      // 25: ldc "_dsk_s"
      // 27: aload 3
      // 28: ldc "_dsk_s"
      // 2a: ldc ""
      // 2c: invokeinterface android/content/SharedPreferences.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 31: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 34: pop
      // 35: aload 4
      // 37: ldc "_thm_z"
      // 39: aload 3
      // 3a: ldc "_thm_z"
      // 3c: ldc ""
      // 3e: invokeinterface android/content/SharedPreferences.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 43: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 46: pop
      // 47: aload 4
      // 49: ldc "_gdf_r"
      // 4b: aload 3
      // 4c: ldc "_gdf_r"
      // 4e: ldc ""
      // 50: invokeinterface android/content/SharedPreferences.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 55: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 58: pop
      // 59: aload 1
      // 5a: monitorexit
      // 5b: aload 4
      // 5d: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 60: astore 1
      // 61: goto 71
      // 64: astore 3
      // 65: aload 1
      // 66: monitorexit
      // 67: aload 3
      // 68: athrow
      // 69: astore 1
      // 6a: aload 0
      // 6b: aload 1
      // 6c: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 6f: aload 2
      // 70: astore 1
      // 71: aload 1
      // 72: areturn
   }

   public static String b() {
      String var1 = "goldfish";

      int var0;
      try {
         var0 = a("ls /", "goldfish");
      } finally {
         ;
      }

      if (var0 <= 0) {
         if (var0 < 0) {
            var1 = "noper";
         } else {
            var1 = "unknown";
         }
      }

      return var1;
   }

   public static void b(Context var0) {
      if (!c(var0)) {
         (new Thread(new String[]{"unknown", "unknown", "unknown"}, var0) {
               final String[] a;
               final Context b;

               {
                  this.a = var1;
                  this.b = var2;
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void run() {
                  super.run();

                  try {
                     this.a[0] = j.c();
                     this.a[1] = j.a();
                     this.a[2] = j.b();
                     StringBuilder var1 = new StringBuilder();
                     var1.append("diskType = ");
                     var1.append(this.a[0]);
                     var1.append("; ThremalZone = ");
                     var1.append(this.a[1]);
                     var1.append("; GoldFishRc = ");
                     var1.append(this.a[2]);
                     ULog.i(var1.toString());
                     j.b(this.b, this.a);
                  } catch (Throwable var3) {
                     UMCrashManager.reportCrash(this.b, var3);
                     return;
                  }
               }
            })
            .start();
      }
   }

   private static void b(Context param0, String[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 05
      // 04: return
      // 05: aload 0
      // 06: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 09: ldc "UM_PROBE_DATA"
      // 0b: bipush 0
      // 0c: invokevirtual android/content/Context.getSharedPreferences (Ljava/lang/String;I)Landroid/content/SharedPreferences;
      // 0f: astore 2
      // 10: aload 2
      // 11: ifnull 4e
      // 14: getstatic com/umeng/commonsdk/internal/utils/j.e Ljava/lang/Object;
      // 17: astore 0
      // 18: aload 0
      // 19: monitorenter
      // 1a: aload 2
      // 1b: invokeinterface android/content/SharedPreferences.edit ()Landroid/content/SharedPreferences$Editor; 1
      // 20: ldc "_dsk_s"
      // 22: aload 1
      // 23: bipush 0
      // 24: aaload
      // 25: invokeinterface android/content/SharedPreferences$Editor.putString (Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor; 3
      // 2a: ldc "_thm_z"
      // 2c: aload 1
      // 2d: bipush 1
      // 2e: aaload
      // 2f: invokeinterface android/content/SharedPreferences$Editor.putString (Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor; 3
      // 34: ldc "_gdf_r"
      // 36: aload 1
      // 37: bipush 2
      // 38: aaload
      // 39: invokeinterface android/content/SharedPreferences$Editor.putString (Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor; 3
      // 3e: invokeinterface android/content/SharedPreferences$Editor.commit ()Z 1
      // 43: pop
      // 44: aload 0
      // 45: monitorexit
      // 46: goto 4e
      // 49: astore 1
      // 4a: aload 0
      // 4b: monitorexit
      // 4c: aload 1
      // 4d: athrow
      // 4e: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String c() {
      BufferedReader var2 = null;

      BufferedReader var1;
      try {
         FileReader var3 = new FileReader("/proc/diskstats");
         var1 = new BufferedReader(var3);
      } finally {
         ;
      }

      label297: {
         label296: {
            label301: {
               while (true) {
                  try {
                     var47 = var1.readLine();
                  } catch (Throwable var45) {
                     boolean var10001 = false;
                     break;
                  }

                  String var49 = "mtd";
                  if (var47 == null) {
                     var49 = "unknown";
                     var2 = var1;
                     var46 = var49;
                     break label297;
                  }

                  try {
                     if (var47.contains("mmcblk")) {
                        break label296;
                     }
                  } catch (Throwable var44) {
                     boolean var54 = false;
                     break;
                  }

                  try {
                     if (var47.contains("sda")) {
                        break label301;
                     }
                  } catch (Throwable var43) {
                     boolean var55 = false;
                     break;
                  }

                  boolean var0;
                  try {
                     var0 = var47.contains("mtd");
                  } catch (Throwable var42) {
                     boolean var56 = false;
                     break;
                  }

                  if (var0) {
                     var2 = var1;
                     var46 = var49;
                     break label297;
                  }
               }

               String var50 = "noper";
               var2 = var1;
               var46 = var50;
               break label297;
            }

            String var51 = "sda";
            var2 = var1;
            var46 = var51;
            break label297;
         }

         String var52 = "mmcblk";
         var2 = var1;
         var46 = var52;
      }

      if (var2 != null) {
         try {
            var2.close();
         } finally {
            return var46;
         }
      }

      return var46;
   }

   public static boolean c(Context var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 != null) {
         SharedPreferences var3 = var0.getApplicationContext().getSharedPreferences("UM_PROBE_DATA", 0);
         var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (!TextUtils.isEmpty(var3.getString("_dsk_s", ""))) {
               var1 = true;
            }
         }
      }

      return var1;
   }
}
