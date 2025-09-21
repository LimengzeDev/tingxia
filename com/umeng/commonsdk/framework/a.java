package com.umeng.commonsdk.framework;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.c;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

class a implements UMImprintChangeCallback {
   private static HandlerThread a;
   private static Handler b;
   private static Handler c;
   private static final int d = 200;
   private static final int e = 273;
   private static final int f = 274;
   private static final int g = 512;
   private static final int h = 769;
   private static com.umeng.commonsdk.framework.a.a i;
   private static ConnectivityManager j;
   private static NetworkInfo k;
   private static IntentFilter l;
   private static boolean m;
   private static ArrayList<UMSenderStateNotify> n;
   private static Object o = new Object();
   private static ReentrantLock p = new ReentrantLock();
   private static final String q = "report_policy";
   private static final String r = "report_interval";
   private static boolean s = false;
   private static final int t = 15;
   private static final int u = 3;
   private static final int v = 90;
   private static int w = 15;
   private static Object x = new Object();
   private static BroadcastReceiver y = new BroadcastReceiver() {
      public void onReceive(Context param1, Intent param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 2
         // 01: invokevirtual android/content/Intent.getAction ()Ljava/lang/String;
         // 04: ldc "android.net.conn.CONNECTIVITY_CHANGE"
         // 06: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // 09: ifeq c4
         // 0c: invokestatic com/umeng/commonsdk/framework/UMModuleRegister.getAppContext ()Landroid/content/Context;
         // 0f: astore 2
         // 10: invokestatic com/umeng/commonsdk/framework/a.f ()Landroid/net/ConnectivityManager;
         // 13: ifnull c4
         // 16: invokestatic com/umeng/commonsdk/framework/a.f ()Landroid/net/ConnectivityManager;
         // 19: invokevirtual android/net/ConnectivityManager.getActiveNetworkInfo ()Landroid/net/NetworkInfo;
         // 1c: invokestatic com/umeng/commonsdk/framework/a.a (Landroid/net/NetworkInfo;)Landroid/net/NetworkInfo;
         // 1f: pop
         // 20: invokestatic com/umeng/commonsdk/framework/a.g ()Landroid/net/NetworkInfo;
         // 23: astore 5
         // 25: bipush 0
         // 26: istore 3
         // 27: aload 5
         // 29: ifnull b1
         // 2c: invokestatic com/umeng/commonsdk/framework/a.g ()Landroid/net/NetworkInfo;
         // 2f: invokevirtual android/net/NetworkInfo.isAvailable ()Z
         // 32: ifeq b1
         // 35: ldc "--->>> network isAvailable, check if there are any files to send."
         // 37: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
         // 3a: bipush 1
         // 3b: invokestatic com/umeng/commonsdk/framework/a.a (Z)Z
         // 3e: pop
         // 3f: invokestatic com/umeng/commonsdk/framework/a.h ()Ljava/lang/Object;
         // 42: astore 5
         // 44: aload 5
         // 46: monitorenter
         // 47: invokestatic com/umeng/commonsdk/framework/a.i ()Ljava/util/ArrayList;
         // 4a: ifnull 75
         // 4d: invokestatic com/umeng/commonsdk/framework/a.i ()Ljava/util/ArrayList;
         // 50: invokevirtual java/util/ArrayList.size ()I
         // 53: istore 4
         // 55: iload 4
         // 57: ifle 75
         // 5a: iload 3
         // 5b: iload 4
         // 5d: if_icmpge 75
         // 60: invokestatic com/umeng/commonsdk/framework/a.i ()Ljava/util/ArrayList;
         // 63: iload 3
         // 64: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
         // 67: checkcast com/umeng/commonsdk/framework/UMSenderStateNotify
         // 6a: invokeinterface com/umeng/commonsdk/framework/UMSenderStateNotify.onConnectionAvailable ()V 1
         // 6f: iinc 3 1
         // 72: goto 5a
         // 75: aload 5
         // 77: monitorexit
         // 78: ldc "MobclickRT"
         // 7a: ldc "网络状态通知：尝试发送 MSG_PROCESS_NEXT"
         // 7c: invokestatic com/umeng/commonsdk/debug/UMRTLog.e (Ljava/lang/String;Ljava/lang/String;)V
         // 7f: invokestatic com/umeng/commonsdk/framework/a.d ()V
         // 82: invokestatic com/umeng/commonsdk/framework/a.g ()Landroid/net/NetworkInfo;
         // 85: invokevirtual android/net/NetworkInfo.getType ()I
         // 88: istore 3
         // 89: iload 3
         // 8a: bipush 1
         // 8b: if_icmpne c4
         // 8e: aload 1
         // 8f: ifnull c4
         // 92: ldc 32774
         // 94: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.eventHasExist (I)Z
         // 97: ifne c4
         // 9a: aload 1
         // 9b: ldc 32774
         // 9d: aload 1
         // 9e: invokestatic com/umeng/commonsdk/internal/b.a (Landroid/content/Context;)Lcom/umeng/commonsdk/internal/b;
         // a1: invokevirtual com/umeng/commonsdk/internal/b.a ()Lcom/umeng/commonsdk/internal/c;
         // a4: aconst_null
         // a5: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
         // a8: goto c4
         // ab: astore 1
         // ac: aload 5
         // ae: monitorexit
         // af: aload 1
         // b0: athrow
         // b1: ldc "--->>> network disconnected."
         // b3: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
         // b6: bipush 0
         // b7: invokestatic com/umeng/commonsdk/framework/a.a (Z)Z
         // ba: pop
         // bb: goto c4
         // be: astore 1
         // bf: aload 2
         // c0: aload 1
         // c1: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
         // c4: return
         // c5: astore 1
         // c6: goto c4
      }
   };

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public a(Context var1, Handler var2) {
      Context var3 = UMModuleRegister.getAppContext();
      j = (ConnectivityManager)var3.getSystemService("connectivity");
      c = var2;

      Throwable var10000;
      label248: {
         try {
            if (a != null) {
               return;
            }

            HandlerThread var34 = new HandlerThread("NetWorkSender");
            a = var34;
            var34.start();
            if (i == null) {
               com.umeng.commonsdk.framework.a.a var35 = new com.umeng.commonsdk.framework.a.a(UMFrUtils.getEnvelopeDirPath(var1));
               i = var35;
               var35.startWatching();
               ULog.d("--->>> FileMonitor has already started!");
            }
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label248;
         }

         label239: {
            try {
               if (!DeviceConfig.checkPermission(var3, "android.permission.ACCESS_NETWORK_STATE") || j == null || l != null) {
                  break label239;
               }

               IntentFilter var36 = new IntentFilter();
               l = var36;
               var36.addAction("android.net.conn.CONNECTIVITY_CHANGE");
               var37 = y;
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var40 = false;
               break label248;
            }

            if (var37 != null) {
               try {
                  var3.registerReceiver(var37, l);
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var41 = false;
                  break label248;
               }
            }
         }

         try {
            this.n();
            if (b == null) {
               var2 = new Handler(this, a.getLooper()) {
                  final com.umeng.commonsdk.framework.a a;

                  {
                     this.a = var1;
                  }

                  // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  public void handleMessage(Message var1) {
                     int var2 = var1.what;
                     if (var2 != 273) {
                        if (var2 != 274) {
                           if (var2 == 512) {
                              com.umeng.commonsdk.framework.a.q();
                           }
                        } else {
                           com.umeng.commonsdk.framework.a.p();
                        }
                     } else {
                        ULog.d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");

                        try {
                           com.umeng.commonsdk.framework.a.p.tryLock(1L, TimeUnit.SECONDS);
                        } catch (Throwable var14) {
                           boolean var10001 = false;
                           return;
                        }

                        label86:
                        try {
                           com.umeng.commonsdk.framework.a.r();
                        } finally {
                           break label86;
                        }

                        try {
                           com.umeng.commonsdk.framework.a.p.unlock();
                        } catch (Throwable var13) {
                           boolean var15 = false;
                           return;
                        }
                     }
                  }
               };
               b = var2;
            }
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var42 = false;
            break label248;
         }

         label224:
         try {
            ImprintHandler.getImprintService(var1).registImprintCallback("report_policy", this);
            ImprintHandler.getImprintService(var1).registImprintCallback("report_interval", this);
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var43 = false;
            break label224;
         }
      }

      Throwable var39 = var10000;
      UMCrashManager.reportCrash(var1, var39);
   }

   private static void a(int var0, int var1) {
      if (m) {
         Handler var2 = b;
         if (var2 != null) {
            var2.removeMessages(var0);
            Message var3 = b.obtainMessage();
            var3.what = var0;
            b.sendMessageDelayed(var3, (long)var1);
         }
      }
   }

   private static void a(int var0, long var1) {
      if (m) {
         Handler var3 = b;
         if (var3 != null) {
            Message var5 = var3.obtainMessage();
            var5.what = var0;
            StringBuilder var4 = new StringBuilder();
            var4.append("--->>> sendMsgDelayed: ");
            var4.append(var1);
            UMRTLog.i("MobclickRT", var4.toString());
            b.sendMessageDelayed(var5, var1);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(UMSenderStateNotify var0) {
      Object var2 = o;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var62;
      label405: {
         label404: {
            label409: {
               label410: {
                  try {
                     if (n == null) {
                        ArrayList var3 = new ArrayList();
                        n = var3;
                     }
                  } catch (Throwable var58) {
                     var62 = var58;
                     boolean var10001 = false;
                     break label410;
                  }

                  if (var0 == null) {
                     break label409;
                  }

                  int var1 = 0;

                  while (true) {
                     label399: {
                        try {
                           if (var1 < n.size()) {
                              if (var0 != n.get(var1)) {
                                 break label399;
                              }

                              UMRTLog.i("MobclickRT", "--->>> addConnStateObserver: input item has exist.");
                              break label404;
                           }
                        } catch (Throwable var59) {
                           var62 = var59;
                           boolean var63 = false;
                           break;
                        }

                        try {
                           n.add(var0);
                           break label409;
                        } catch (Throwable var57) {
                           var62 = var57;
                           boolean var64 = false;
                           break;
                        }
                     }

                     var1++;
                  }
               }

               Throwable var60 = var62;

               try {
                  UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), var60);
               } catch (Throwable var56) {
                  var62 = var56;
                  boolean var65 = false;
                  break label405;
               }
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var55) {
               var62 = var55;
               boolean var67 = false;
               break label405;
            }
         }

         label376:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var54) {
            var62 = var54;
            boolean var66 = false;
            break label376;
         }
      }

      while (true) {
         Throwable var61 = var62;

         try {
            // $VF: monitorexit
            throw var61;
         } catch (Throwable var53) {
            var62 = var53;
            boolean var68 = false;
            continue;
         }
      }
   }

   public static boolean a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/framework/a.x Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: getstatic com/umeng/commonsdk/framework/a.s Z
      // 09: istore 0
      // 0a: aload 2
      // 0b: monitorexit
      // 0c: iload 0
      // 0d: ireturn
      // 0e: astore 1
      // 0f: aload 2
      // 10: monitorexit
      // 11: aload 1
      // 12: athrow
   }

   public static int b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/framework/a.x Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/umeng/commonsdk/framework/a.w I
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

   private static void b(int var0) {
      if (m) {
         Handler var1 = b;
         if (var1 != null && !var1.hasMessages(var0)) {
            Message var2 = b.obtainMessage();
            var2.what = var0;
            b.sendMessage(var2);
         }
      }
   }

   public static void c() {
   }

   private static void c(int var0) {
      if (m) {
         Handler var1 = b;
         if (var1 != null) {
            Message var2 = var1.obtainMessage();
            var2.what = var0;
            b.sendMessage(var2);
         }
      }
   }

   public static void d() {
      if (p.tryLock()) {
         try {
            b(273);
         } finally {
            p.unlock();
         }
      }
   }

   public static void e() {
      a(274, 3000);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void n() {
      Object var2 = x;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label249: {
         label248: {
            label253: {
               int var1;
               try {
                  if (!"11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), "report_policy", ""))) {
                     break label253;
                  }

                  UMRTLog.i("MobclickRT", "--->>> switch to report_policy 11");
                  s = true;
                  w = 15;
                  var1 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), "report_interval", "15"));
                  StringBuilder var3 = new StringBuilder();
                  var3.append("--->>> set report_interval value to: ");
                  var3.append(var1);
                  UMRTLog.i("MobclickRT", var3.toString());
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var10001 = false;
                  break label249;
               }

               if (var1 >= 3 && var1 <= 90) {
                  try {
                     w = var1 * 1000;
                     break label248;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var48 = false;
                     break label249;
                  }
               }

               try {
                  w = 15;
                  break label248;
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var47 = false;
                  break label249;
               }
            }

            try {
               s = false;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var49 = false;
               break label249;
            }
         }

         label232:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var50 = false;
            break label232;
         }
      }

      while (true) {
         Throwable var46 = var10000;

         try {
            // $VF: monitorexit
            throw var46;
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var51 = false;
            continue;
         }
      }
   }

   private static void o() {
      if (a != null) {
         a = null;
      }

      if (b != null) {
         b = null;
      }

      if (c != null) {
         c = null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void p() {
      Object var2 = o;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label216: {
         ArrayList var3;
         try {
            var3 = n;
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label216;
         }

         if (var3 != null) {
            int var1;
            try {
               var1 = var3.size();
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var35 = false;
               break label216;
            }

            if (var1 > 0) {
               for (int var0 = 0; var0 < var1; var0++) {
                  try {
                     n.get(var0).onSenderIdle();
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var36 = false;
                     break label216;
                  }
               }
            }
         }

         label196:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var37 = false;
            break label196;
         }
      }

      while (true) {
         Throwable var34 = var10000;

         try {
            // $VF: monitorexit
            throw var34;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var38 = false;
            continue;
         }
      }
   }

   private static void q() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void r() {
      ULog.d("--->>> handleProcessNext: Enter...");
      if (m) {
         Context var0 = UMModuleRegister.getAppContext();

         Throwable var10000;
         label331: {
            label338: {
               try {
                  if (UMFrUtils.envelopeFileNumber(var0) <= 0) {
                     break label338;
                  }

                  ULog.d("--->>> The envelope file exists.");
                  if (UMFrUtils.envelopeFileNumber(var0) > 200) {
                     ULog.d("--->>> Number of envelope files is greater than 200, remove old files first.");
                     UMFrUtils.removeRedundantEnvelopeFiles(var0, 200);
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var10001 = false;
                  break label331;
               }

               File var1;
               try {
                  var1 = UMFrUtils.getEnvelopeFile(var0);
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var49 = false;
                  break label331;
               }

               if (var1 != null) {
                  label315: {
                     try {
                        String var2 = var1.getPath();
                        StringBuilder var3 = new StringBuilder();
                        var3.append("--->>> Ready to send envelope file [");
                        var3.append(var2);
                        var3.append("].");
                        ULog.d(var3.toString());
                        var3 = new StringBuilder();
                        var3.append("--->>> send envelope file [ ");
                        var3.append(var2);
                        var3.append("].");
                        UMRTLog.i("MobclickRT", var3.toString());
                        c var47 = new c(var0);
                        if (var47.a(var1)) {
                           ULog.d("--->>> Send envelope file success, delete it.");
                           if (!UMFrUtils.removeEnvelopeFile(var1)) {
                              ULog.d("--->>> Failed to delete already processed file. We try again after delete failed.");
                              UMFrUtils.removeEnvelopeFile(var1);
                           }
                           break label315;
                        }
                     } catch (Throwable var42) {
                        var10000 = var42;
                        boolean var50 = false;
                        break label331;
                     }

                     try {
                        ULog.d("--->>> Send envelope file failed, abandon and wait next trigger!");
                        return;
                     } catch (Throwable var41) {
                        var10000 = var41;
                        boolean var51 = false;
                        break label331;
                     }
                  }

                  try {
                     c(273);
                     return;
                  } catch (Throwable var40) {
                     var10000 = var40;
                     boolean var52 = false;
                     break label331;
                  }
               }
            }

            label318:
            try {
               e();
               return;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var53 = false;
               break label318;
            }
         }

         Throwable var46 = var10000;
         UMCrashManager.reportCrash(var0, var46);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onImprintValueChanged(String var1, String var2) {
      Object var4 = x;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label452: {
         label443: {
            try {
               if (!"report_policy".equals(var1)) {
                  break label443;
               }

               if ("11".equals(var2)) {
                  UMRTLog.i("MobclickRT", "--->>> switch to report_policy 11");
                  s = true;
                  break label443;
               }
            } catch (Throwable var76) {
               var10000 = var76;
               boolean var10001 = false;
               break label452;
            }

            try {
               s = false;
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var80 = false;
               break label452;
            }
         }

         label453: {
            int var3;
            try {
               if (!"report_interval".equals(var1)) {
                  break label453;
               }

               var3 = Integer.valueOf(var2);
               StringBuilder var77 = new StringBuilder();
               var77.append("--->>> set report_interval value to: ");
               var77.append(var3);
               UMRTLog.i("MobclickRT", var77.toString());
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var81 = false;
               break label452;
            }

            if (var3 >= 3 && var3 <= 90) {
               try {
                  w = var3 * 1000;
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var83 = false;
                  break label452;
               }
            } else {
               try {
                  w = 15000;
               } catch (Throwable var72) {
                  var10000 = var72;
                  boolean var82 = false;
                  break label452;
               }
            }

            try {
               StringBuilder var78 = new StringBuilder();
               var78.append("--->>> really set report_interval value to: ");
               var78.append(w);
               UMRTLog.i("MobclickRT", var78.toString());
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var84 = false;
               break label452;
            }
         }

         label416:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var70) {
            var10000 = var70;
            boolean var85 = false;
            break label416;
         }
      }

      while (true) {
         Throwable var79 = var10000;

         try {
            // $VF: monitorexit
            throw var79;
         } catch (Throwable var69) {
            var10000 = var69;
            boolean var86 = false;
            continue;
         }
      }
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
            ULog.d(var3.toString());
            var3 = new StringBuilder();
            var3.append("--->>> envelope file created >>> ");
            var3.append(var2);
            UMRTLog.i("MobclickRT", var3.toString());
            com.umeng.commonsdk.framework.a.c(273);
         }
      }
   }
}
