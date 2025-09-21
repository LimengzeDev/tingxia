package com.umeng.commonsdk.stateless;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;
import java.util.LinkedList;

public class b {
   public static final int a = 273;
   private static Context b;
   private static HandlerThread c;
   private static Handler d;
   private static Object e = new Object();
   private static final int f = 274;
   private static final int g = 275;
   private static final int h = 512;
   private static b.a i;
   private static IntentFilter j;
   private static boolean k;
   private static LinkedList<String> l = new LinkedList<>();
   private static BroadcastReceiver m = new BroadcastReceiver() {
      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void onReceive(Context var1, Intent var2) {
         if (var1 != null && var2 != null) {
            Throwable var10000;
            label179: {
               try {
                  if (var2.getAction() == null || !var2.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                     return;
                  }

                  com.umeng.commonsdk.stateless.b.b = var1.getApplicationContext();
                  if (com.umeng.commonsdk.stateless.b.b == null) {
                     return;
                  }

                  var23 = (ConnectivityManager)com.umeng.commonsdk.stateless.b.b.getSystemService("connectivity");
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var10001 = false;
                  break label179;
               }

               if (var23 == null) {
                  return;
               }

               try {
                  var24 = var23.getActiveNetworkInfo();
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break label179;
               }

               if (var24 != null) {
                  try {
                     if (var24.isAvailable()) {
                        com.umeng.commonsdk.stateless.b.k = true;
                        UMRTLog.e("MobclickRT", "--->>>网络可用： 触发2号数据仓信封消费动作。");
                        com.umeng.commonsdk.stateless.b.b(274);
                        return;
                     }
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var27 = false;
                     break label179;
                  }
               }

               label163:
               try {
                  UMRTLog.e("MobclickRT", "--->>>网络断连： 2号数据仓");
                  com.umeng.commonsdk.stateless.b.k = false;
                  return;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var28 = false;
                  break label163;
               }
            }

            Throwable var25 = var10000;
            UMCrashManager.reportCrash(var1, var25);
         }
      }
   };

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public b(Context var1) {
      Object var2;
      Throwable var85;
      label518: {
         super();
         var2 = e;
         synchronized (var2){} // $VF: monitorenter 
         label483:
         if (var1 != null) {
            label515: {
               Context var3;
               try {
                  var3 = var1.getApplicationContext();
                  b = var3;
               } catch (Throwable var76) {
                  var85 = var76;
                  boolean var10001 = false;
                  break label515;
               }

               if (var3 == null) {
                  break label483;
               }

               label503: {
                  try {
                     if (c != null) {
                        break label483;
                     }

                     HandlerThread var78 = new HandlerThread("SL-NetWorkSender");
                     c = var78;
                     var78.start();
                     if (i != null) {
                        break label503;
                     }

                     StringBuilder var79 = new StringBuilder();
                     var79.append(b.getFilesDir());
                     var79.append(File.separator);
                     var79.append(".emitter");
                     var80 = var79.toString();
                     File var4 = new File(var80);
                     if (!var4.exists()) {
                        UMRTLog.e("MobclickRT", "--->>> 2号数据仓目录不存在，创建之。");
                        var4.mkdir();
                     }
                  } catch (Throwable var75) {
                     var85 = var75;
                     boolean var86 = false;
                     break label515;
                  }

                  try {
                     b.a var84 = new b.a(var80);
                     i = var84;
                     var84.startWatching();
                     UMRTLog.e("MobclickRT", "--->>> 2号数据仓File Monitor启动.");
                  } catch (Throwable var74) {
                     var85 = var74;
                     boolean var87 = false;
                     break label515;
                  }
               }

               try {
                  if (d == null) {
                     Handler var81 = new Handler(this, c.getLooper()) {
                        final b a;

                        {
                           this.a = var1;
                        }

                        public void handleMessage(Message var1) {
                           int var2 = var1.what;
                           if (var2 != 512) {
                              switch (var2) {
                                 case 273:
                                    com.umeng.commonsdk.stateless.b.m();
                                    return;
                                 case 274:
                                    com.umeng.commonsdk.stateless.b.o();
                                    return;
                                 case 275:
                                    com.umeng.commonsdk.stateless.b.q();
                                    break;
                                 default:
                                    return;
                              }
                           }

                           com.umeng.commonsdk.stateless.b.r();
                        }
                     };
                     d = var81;
                  }
               } catch (Throwable var73) {
                  var85 = var73;
                  boolean var88 = false;
                  break label515;
               }

               label489:
               try {
                  if (DeviceConfig.checkPermission(b, "android.permission.ACCESS_NETWORK_STATE")) {
                     ULog.i("walle", "[stateless] begin register receiver");
                     if (j == null) {
                        IntentFilter var83 = new IntentFilter();
                        j = var83;
                        var83.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                        if (m != null) {
                           UMRTLog.e("MobclickRT", "--->>> 2号数据仓：注册网络状态监听器。");
                           b.registerReceiver(m, j);
                        }
                     }
                  }
                  break label483;
               } catch (Throwable var72) {
                  var85 = var72;
                  boolean var89 = false;
                  break label489;
               }
            }

            Throwable var82 = var85;

            try {
               UMCrashManager.reportCrash(var1, var82);
            } catch (Throwable var71) {
               var85 = var71;
               boolean var90 = false;
               break label518;
            }
         }

         label476:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var70) {
            var85 = var70;
            boolean var91 = false;
            break label476;
         }
      }

      while (true) {
         Throwable var77 = var85;

         try {
            // $VF: monitorexit
            throw var77;
         } catch (Throwable var69) {
            var85 = var69;
            boolean var92 = false;
            continue;
         }
      }
   }

   public static void a(int var0) {
      if (k) {
         Handler var1 = d;
         if (var1 != null) {
            Message var2 = var1.obtainMessage();
            var2.what = var0;
            d.sendMessage(var2);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a() {
      Object var1 = e;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (i != null) {
               // $VF: monitorexit
               return true;
            }

            // $VF: monitorexit
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label97;
         }

         label90:
         try {
            return false;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label90;
         }
      }

      while (true) {
         Throwable var0 = var10000;

         try {
            // $VF: monitorexit
            throw var0;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var15 = false;
            continue;
         }
      }
   }

   public static void b() {
      UMRTLog.e("MobclickRT", "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
      b(274);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void b(int var0) {
      Throwable var10000;
      label64: {
         Handler var1;
         try {
            if (!k) {
               return;
            }

            var1 = d;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label64;
         }

         if (var1 == null) {
            return;
         }

         label57:
         try {
            if (!var1.hasMessages(var0)) {
               Message var9 = d.obtainMessage();
               var9.what = var0;
               d.sendMessage(var9);
            }

            return;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var10 = false;
            break label57;
         }
      }

      Throwable var8 = var10000;
      UMCrashManager.reportCrash(b, var8);
   }

   public static void c() {
      b(275);
   }

   public static void d() {
      b(512);
   }

   private static void j() {
      File[] var3 = com.umeng.commonsdk.stateless.d.c(b);
      if (var3 != null) {
         if (l.size() > 0) {
            l.clear();
         }

         for (File var2 : var3) {
            l.add(var2.getAbsolutePath());
         }
      }
   }

   private static String k() {
      String var1 = null;

      String var0;
      try {
         var0 = l.peek();
      } finally {
         ;
      }

      var1 = var0;
      if (var0 != null) {
         try {
            l.removeFirst();
         } finally {
            return var0;
         }

         var1 = var0;
      }

      return var1;
   }

   private static void l() {
      if (l.size() <= 0) {
         UMRTLog.e("MobclickRT", "--->>> todoList无内容，无需处理。");
      } else {
         String var0;
         do {
            if (VERSION.SDK_INT >= 9) {
               var0 = l.pollFirst();
            } else {
               var0 = k();
            }

            if (!TextUtils.isEmpty(var0)) {
               File var4 = new File(var0);
               if (!var4.exists()) {
                  UMRTLog.e("MobclickRT", "--->>> 信封文件不存在，处理下一个文件。");
               } else {
                  c var5 = new c(b);
                  byte[] var1 = null;

                  label42: {
                     byte[] var2;
                     try {
                        var2 = com.umeng.commonsdk.stateless.d.a(var0);
                     } catch (Exception var7) {
                        break label42;
                     }

                     var1 = var2;
                  }

                  String var3 = var4.getName();
                  String var8;
                  if (!TextUtils.isEmpty(var3)) {
                     var8 = var3.substring(0, 1);
                  } else {
                     var8 = "u";
                  }

                  String var6 = com.umeng.commonsdk.stateless.d.d(var3);
                  var3 = com.umeng.commonsdk.stateless.a.j;
                  var6 = com.umeng.commonsdk.stateless.d.c(var6);
                  if (com.umeng.commonsdk.vchannel.a.c.equalsIgnoreCase(var6)) {
                     var3 = com.umeng.commonsdk.vchannel.a.a;
                  }

                  if (var5.a(var1, var6, var3, var8) && !var4.delete()) {
                     var4.delete();
                  }
               }
            }
         } while (var0 != null);

         l.clear();
      }
   }

   private static void m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic com/umeng/commonsdk/stateless/b.k Z
      // 003: ifeq 16b
      // 006: getstatic com/umeng/commonsdk/stateless/b.b Landroid/content/Context;
      // 009: ifnonnull 00f
      // 00c: goto 16b
      // 00f: getstatic com/umeng/commonsdk/stateless/b.b Landroid/content/Context;
      // 012: invokestatic com/umeng/commonsdk/stateless/d.a (Landroid/content/Context;)Ljava/io/File;
      // 015: astore 3
      // 016: aload 3
      // 017: ifnull 159
      // 01a: aload 3
      // 01b: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 01e: ifnull 159
      // 021: aload 3
      // 022: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 025: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 028: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 02b: ifne 159
      // 02e: new com/umeng/commonsdk/stateless/c
      // 031: astore 4
      // 033: aload 4
      // 035: getstatic com/umeng/commonsdk/stateless/b.b Landroid/content/Context;
      // 038: invokespecial com/umeng/commonsdk/stateless/c.<init> (Landroid/content/Context;)V
      // 03b: new java/lang/String
      // 03e: astore 5
      // 040: aload 5
      // 042: aload 3
      // 043: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 046: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 049: bipush 0
      // 04a: invokestatic android/util/Base64.decode (Ljava/lang/String;I)[B
      // 04d: invokespecial java/lang/String.<init> ([B)V
      // 050: ldc_w "umpx_internal"
      // 053: aload 5
      // 055: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 058: ifne 148
      // 05b: ldc_w "umpx_crash"
      // 05e: aload 5
      // 060: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 063: ifne 148
      // 066: ldc_w "umpx_oplus_lbs"
      // 069: aload 5
      // 06b: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 06e: ifeq 074
      // 071: goto 148
      // 074: new java/lang/StringBuilder
      // 077: astore 0
      // 078: aload 0
      // 079: invokespecial java/lang/StringBuilder.<init> ()V
      // 07c: aload 0
      // 07d: ldc_w "[stateless] handleProcessNext, pathUrl is "
      // 080: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 083: pop
      // 084: aload 0
      // 085: aload 5
      // 087: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08a: pop
      // 08b: ldc "walle"
      // 08d: bipush 1
      // 08e: anewarray 4
      // 091: dup
      // 092: bipush 0
      // 093: aload 0
      // 094: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 097: aastore
      // 098: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 09b: aconst_null
      // 09c: astore 1
      // 09d: aload 3
      // 09e: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 0a1: invokestatic com/umeng/commonsdk/stateless/d.a (Ljava/lang/String;)[B
      // 0a4: astore 0
      // 0a5: aload 0
      // 0a6: astore 1
      // 0a7: ldc_w ""
      // 0aa: astore 2
      // 0ab: getstatic com/umeng/commonsdk/vchannel/a.c Ljava/lang/String;
      // 0ae: aload 5
      // 0b0: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0b3: ifeq 0ba
      // 0b6: getstatic com/umeng/commonsdk/vchannel/a.a Ljava/lang/String;
      // 0b9: astore 2
      // 0ba: ldc_w "u"
      // 0bd: astore 0
      // 0be: getstatic com/umeng/commonsdk/statistics/UMServerURL.PATH_SHARE Ljava/lang/String;
      // 0c1: aload 5
      // 0c3: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0c6: ifeq 0cd
      // 0c9: ldc_w "s"
      // 0cc: astore 0
      // 0cd: getstatic com/umeng/commonsdk/statistics/UMServerURL.PATH_PUSH_LAUNCH Ljava/lang/String;
      // 0d0: aload 5
      // 0d2: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0d5: ifne 0ee
      // 0d8: getstatic com/umeng/commonsdk/statistics/UMServerURL.PATH_PUSH_REGIST Ljava/lang/String;
      // 0db: aload 5
      // 0dd: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0e0: ifne 0ee
      // 0e3: getstatic com/umeng/commonsdk/statistics/UMServerURL.PATH_PUSH_LOG Ljava/lang/String;
      // 0e6: aload 5
      // 0e8: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0eb: ifeq 0f2
      // 0ee: ldc_w "p"
      // 0f1: astore 0
      // 0f2: aload 4
      // 0f4: aload 1
      // 0f5: aload 5
      // 0f7: aload 2
      // 0f8: aload 0
      // 0f9: invokevirtual com/umeng/commonsdk/stateless/c.a ([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
      // 0fc: ifeq 138
      // 0ff: ldc "walle"
      // 101: bipush 1
      // 102: anewarray 4
      // 105: dup
      // 106: bipush 0
      // 107: ldc_w "[stateless] Send envelope file success, delete it."
      // 10a: aastore
      // 10b: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 10e: new java/io/File
      // 111: astore 0
      // 112: aload 0
      // 113: aload 3
      // 114: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 117: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 11a: aload 0
      // 11b: invokevirtual java/io/File.delete ()Z
      // 11e: ifne 159
      // 121: ldc "walle"
      // 123: bipush 1
      // 124: anewarray 4
      // 127: dup
      // 128: bipush 0
      // 129: ldc_w "[stateless] Failed to delete already processed file. We try again after delete failed."
      // 12c: aastore
      // 12d: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 130: aload 0
      // 131: invokevirtual java/io/File.delete ()Z
      // 134: pop
      // 135: goto 159
      // 138: ldc "walle"
      // 13a: bipush 1
      // 13b: anewarray 4
      // 13e: dup
      // 13f: bipush 0
      // 140: ldc_w "[stateless] Send envelope file failed, abandon and wait next trigger!"
      // 143: aastore
      // 144: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 147: return
      // 148: new java/io/File
      // 14b: astore 0
      // 14c: aload 0
      // 14d: aload 3
      // 14e: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 151: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 154: aload 0
      // 155: invokevirtual java/io/File.delete ()Z
      // 158: pop
      // 159: aload 3
      // 15a: ifnonnull 00f
      // 15d: goto 168
      // 160: astore 0
      // 161: getstatic com/umeng/commonsdk/stateless/b.b Landroid/content/Context;
      // 164: aload 0
      // 165: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 168: invokestatic com/umeng/commonsdk/stateless/b.n ()V
      // 16b: return
      // 16c: astore 0
      // 16d: goto 0a7
   }

   private static void n() {
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append(b.getFilesDir());
         var1.append(File.separator);
         var1.append("stateless");
         File var0 = new File(var1.toString());
         if (var0.exists() && var0.isDirectory()) {
            UMRTLog.e("MobclickRT", "--->>> 2号数据仓：删除stateless目录。");
            com.umeng.commonsdk.stateless.d.a(var0);
         }
      } finally {
         return;
      }
   }

   private static void o() {
      if (k && b != null) {
         j();
         l();
         c();
      }
   }

   private static void p() {
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append(b.getFilesDir());
         var1.append(File.separator);
         var1.append("stateless");
         File var0 = new File(var1.toString());
         if (var0.exists() && var0.isDirectory()) {
            UMRTLog.e("MobclickRT", "--->>>2号数据仓：检测到stateless目录。");
            b(273);
         }
      } finally {
         return;
      }
   }

   private static void q() {
      p();
   }

   private static void r() {
   }

   static class a extends FileObserver {
      public a(String var1) {
         super(var1);
      }

      public void onEvent(int var1, String var2) {
         if ((var1 & 8) == 8) {
            StringBuilder var3 = new StringBuilder();
            var3.append("--->>> envelope file created >>> ");
            var3.append(var2);
            UMRTLog.i("MobclickRT", var3.toString());
            com.umeng.commonsdk.stateless.b.a(274);
         }
      }
   }
}
