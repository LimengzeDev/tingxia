package com.uc.crashsdk;

import android.app.ActivityManager;
import android.app.ActivityManager.MemoryInfo;
import android.app.ActivityManager.ProcessErrorStateInfo;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Debug;
import android.os.Environment;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import android.os.StrictMode;
import android.os.Build.VERSION;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode.ThreadPolicy.Builder;
import com.uc.crashsdk.a.h;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.Thread.UncaughtExceptionHandler;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class e implements UncaughtExceptionHandler {
   private static Map<String, Integer> A = null;
   private static String B = null;
   private static int C = -1;
   private static int D = -1;
   private static int E = -1;
   private static int F = -1;
   private static int G = -1;
   private static int H = -1;
   private static int I = -1;
   private static String J = "?";
   private static boolean K = false;
   private static boolean L = false;
   private static int M = 0;
   private static int N = 0;
   private static boolean O = false;
   private static com.uc.crashsdk.a.e P = new com.uc.crashsdk.a.e(405);
   private static e.c Q = new e.c((byte)0);
   private static boolean R = false;
   private static final com.uc.crashsdk.a.e S = new com.uc.crashsdk.a.e(412);
   private static UncaughtExceptionHandler T = null;
   private static Throwable U = null;
   private static boolean V = false;
   private static boolean W = false;
   private static Runnable X = null;
   private static final Object Y = new Object();
   private static int Z = 101;
   static final boolean a = true;
   private static Runnable aa = new com.uc.crashsdk.a.e(407);
   private static final Object ab = new Object();
   private static volatile boolean ac = false;
   private static Object ad = new Object();
   private static ParcelFileDescriptor ae = null;
   private static boolean af = false;
   private static boolean ag = false;
   private static long b;
   private static final AtomicBoolean c = new AtomicBoolean(false);
   private static boolean d = false;
   private static long f = 0L;
   private static long g = -1L;
   private static boolean h = true;
   private static String i;
   private static String j = "";
   private static String k = null;
   private static String l = null;
   private static String m = null;
   private static final Object n = new Object();
   private static final ConditionVariable o = new ConditionVariable();
   private static final Object p = new Object();
   private static final Object q = new Object();
   private static final Object r = new Object();
   private static final ArrayList<String> s = new ArrayList<>();
   private static int t = 0;
   private static String u = null;
   private static boolean v = false;
   private static String w = null;
   private static String x = null;
   private static final Object y = new Object();
   private static final Object z = new Object();
   private final List<FileInputStream> e = new ArrayList<>();

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public e() {
      try {
         this.M();
      } catch (Throwable var3) {
         com.uc.crashsdk.a.g.a(var3);
         return;
      }
   }

   public static void A() {
      if (com.uc.crashsdk.g.q()) {
         com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(403), 10000L);
      }
   }

   public static void B() {
      if (!ac) {
         if (!com.uc.crashsdk.b.L()) {
            com.uc.crashsdk.a.f.a(1, new com.uc.crashsdk.a.e(408), 1000L);
         }
      }
   }

   static void C() {
      com.uc.crashsdk.a.f.a(1, new com.uc.crashsdk.a.e(409), 7000L);
   }

   public static void D() {
      boolean var0;
      boolean var1;
      label61: {
         int var3 = com.uc.crashsdk.g.L();
         boolean var2 = true;
         var1 = false;
         if (var3 != 0 && var3 != 3 && var3 != 4) {
            var0 = var2;
            if (var3 != 1) {
               break label61;
            }
         } else {
            var0 = var2;
            if (VERSION.SDK_INT < 21) {
               break label61;
            }

            var0 = var2;
            if (VERSION.SDK_INT > 25) {
               break label61;
            }

            if (var3 == 0) {
               var0 = false;
            } else {
               var0 = true;
            }

            if (var3 == 3) {
               if (System.currentTimeMillis() % 10L == 0L) {
                  var0 = true;
               } else {
                  var0 = false;
               }
            }

            if (var3 != 4) {
               break label61;
            }

            if (System.currentTimeMillis() % 3L == 0L) {
               var0 = var2;
               break label61;
            }
         }

         var0 = false;
      }

      if (!var0) {
         com.uc.crashsdk.a.a.a("crashsdk", "SIG 3 is disabled by settings");
      }

      byte var4 = com.uc.crashsdk.b.L();
      if (Looper.getMainLooper() != Looper.myLooper() && var0) {
         com.uc.crashsdk.a.f.a(2, new com.uc.crashsdk.a.e(413));
         var0 = var1;
      }

      JNIBridge.nativeCmd(7, (long)var4, null, null);
      if (var0) {
         JNIBridge.cmd(8);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ParcelFileDescriptor E() {
      if (!com.uc.crashsdk.b.d) {
         com.uc.crashsdk.a.a.d("crashsdk", "Crash so is not loaded!");
         return null;
      } else {
         Object var1 = ad;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label220: {
            ParcelFileDescriptor var2;
            try {
               var2 = ae;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label220;
            }

            if (var2 != null) {
               label208:
               try {
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var40) {
                  var10000 = var40;
                  boolean var47 = false;
                  break label208;
               }
            } else {
               label216: {
                  int var0;
                  try {
                     var0 = (int)JNIBridge.cmd(14);
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var48 = false;
                     break label216;
                  }

                  if (var0 == -1) {
                     label210:
                     try {
                        // $VF: monitorexit
                        return null;
                     } catch (Throwable var41) {
                        var10000 = var41;
                        boolean var49 = false;
                        break label210;
                     }
                  } else {
                     label212:
                     try {
                        var2 = ParcelFileDescriptor.adoptFd(var0);
                        ae = var2;
                        af = true;
                        // $VF: monitorexit
                        return var2;
                     } catch (Throwable var42) {
                        var10000 = var42;
                        boolean var50 = false;
                        break label212;
                     }
                  }
               }
            }
         }

         while (true) {
            Throwable var45 = var10000;

            try {
               // $VF: monitorexit
               throw var45;
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var51 = false;
               continue;
            }
         }
      }
   }

   public static boolean F() {
      return ag;
   }

   public static void G() {
      String var2 = com.uc.crashsdk.g.V();
      File var3 = new File(var2);
      if (var3.exists() && var3.isDirectory()) {
         File[] var5 = var3.listFiles();
         if (var5 == null) {
            StringBuilder var6 = new StringBuilder("Ucebu can not list folder: ");
            var6.append(var2);
            com.uc.crashsdk.a.a.b(var6.toString());
            return;
         }

         for (File var4 : var5) {
            if (var4.isFile() && var4.getName().contains("ucebu")) {
               a(false, false);
               return;
            }
         }
      }
   }

   private void M() {
      int var2 = com.uc.crashsdk.g.G();

      for (int var1 = 0; var1 < var2; var1++) {
         try {
            FileInputStream var3 = new FileInputStream("/dev/null");
            this.e.add(var3);
         } catch (Exception var4) {
            com.uc.crashsdk.a.g.a(var4);
            break;
         }
      }
   }

   private void N() {
      Iterator var1 = this.e.iterator();

      while (var1.hasNext()) {
         com.uc.crashsdk.a.g.a((FileInputStream)var1.next());
      }

      this.e.clear();
   }

   private static boolean O() {
      return com.uc.crashsdk.g.N() ? true : a();
   }

   private static String P() {
      StringBuilder var0 = new StringBuilder();
      var0.append(com.uc.crashsdk.g.e());
      var0.append("_");
      return var0.toString();
   }

   private static String Q() {
      return com.uc.crashsdk.b.B() ? "fg" : "bg";
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte[] R() {
      byte[] var2 = null;
      int var0 = 1024;

      byte[] var3;
      while (true) {
         var3 = var2;
         if (var2 != null || var0 <= 0) {
            break;
         }

         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var2 = new byte[var0];
            var5 = false;
         } finally {
            if (var5) {
               int var1 = var0 / 2;
               var2 = var3;
               var0 = var1;
               if (var1 < 16) {
                  break;
               }
               continue;
            }
         }
      }

      return var3;
   }

   private static String S() {
      return com.uc.crashsdk.b.F() && !d ? "ucebujava" : "java";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void T() {
      String var5 = "-";

      String var3;
      label463:
      try {
         var3 = Build.HARDWARE;
      } catch (Throwable var83) {
         com.uc.crashsdk.a.g.a(var83);
         var3 = "-";
         break label463;
      }

      boolean var67 = false /* VF: Semaphore variable */;

      BufferedReader var4;
      label459: {
         String var6;
         BufferedReader var7;
         FileReader var8;
         label467: {
            label468: {
               try {
                  var67 = true;
                  File var84 = new File("/proc/cpuinfo");
                  var8 = new FileReader(var84);
                  var67 = false;
               } finally {
                  if (var67) {
                     var4 = null;
                     var8 = null;
                     break label468;
                  }
               }

               try {
                  var7 = new BufferedReader(var8, 512);
               } finally {
                  ;
               }

               int var1 = 0;
               String var85 = var5;

               Throwable var10000;
               while (true) {
                  String var9;
                  try {
                     var9 = var7.readLine();
                  } catch (Throwable var80) {
                     var10000 = var80;
                     boolean var10001 = false;
                     break;
                  }

                  var5 = var85;
                  var6 = var3;
                  if (var9 == null) {
                     break label467;
                  }

                  boolean var2;
                  try {
                     var2 = var9.startsWith("Hardware");
                  } catch (Throwable var79) {
                     var10000 = var79;
                     boolean var93 = false;
                     break;
                  }

                  int var0;
                  label449: {
                     if (var2) {
                        try {
                           var5 = var9.substring(var9.indexOf(":") + 1).trim();
                        } catch (Throwable var78) {
                           var10000 = var78;
                           boolean var94 = false;
                           break;
                        }

                        var3 = var5;
                     } else {
                        var5 = var85;
                        var6 = var3;
                        var0 = var1;

                        try {
                           if (!var9.startsWith("Processor")) {
                              break label449;
                           }

                           var5 = var9.substring(var9.indexOf(":") + 1).trim();
                        } catch (Throwable var81) {
                           var10000 = var81;
                           boolean var95 = false;
                           break;
                        }

                        var85 = var5;
                     }

                     var0 = var1 + 1;
                     var5 = var85;
                     var6 = var3;
                  }

                  var85 = var5;
                  var3 = var6;
                  var1 = var0;
                  if (var0 >= 2) {
                     break label467;
                  }
               }

               var88 = var10000;
               var5 = var85;
               var4 = var7;
            }

            boolean var18 = false /* VF: Semaphore variable */;

            try {
               var18 = true;
               com.uc.crashsdk.a.g.a(var88);
               var18 = false;
            } finally {
               if (var18) {
                  com.uc.crashsdk.a.g.a(var8);
                  com.uc.crashsdk.a.g.a(var4);
               }
            }

            com.uc.crashsdk.a.g.a(var8);
            break label459;
         }

         com.uc.crashsdk.a.g.a(var8);
         var3 = var6;
         var4 = var7;
      }

      com.uc.crashsdk.a.g.a(var4);
      k = var3;
      l = var5;
   }

   private static String U() {
      StringBuilder var0 = new StringBuilder();
      var0.append(com.uc.crashsdk.g.U());
      var0.append("bytes");
      return var0.toString();
   }

   private static boolean V() {
      return VERSION.SDK_INT < 29;
   }

   private static void W() {
      if (!O && !com.uc.crashsdk.b.F() && !com.uc.crashsdk.b.L()) {
         JNIBridge.cmd(18);
      }
   }

   private static void X() {
      com.uc.crashsdk.a.f.a(3, new com.uc.crashsdk.a.e(414), 1000L);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static StringBuilder Y() {
      Throwable var10000;
      label199: {
         int var0;
         StringBuilder var3;
         try {
            var3 = new StringBuilder();
            var3.append("level: ");
            var3.append(C);
            var3.append("\n");
            var3.append("scale: ");
            var3.append(D);
            var3.append("\n");
            var0 = F;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label199;
         }

         String var2 = " (Unknown)";
         String var1;
         switch (var0) {
            case 1:
               var1 = " (Unknown)";
               break;
            case 2:
               var1 = " (Good)";
               break;
            case 3:
               var1 = " (Overheat)";
               break;
            case 4:
               var1 = " (Dead)";
               break;
            case 5:
               var1 = " (Over voltage)";
               break;
            case 6:
               var1 = " (Unspecified failure)";
               break;
            case 7:
               var1 = " (Cold)";
               break;
            default:
               var1 = " (?)";
         }

         try {
            var3.append("health: ");
            var3.append(F);
            var3.append(var1);
            var3.append("\n");
            var0 = G;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var29 = false;
            break label199;
         }

         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  if (var0 != 4) {
                     var1 = " (?)";
                  } else {
                     var1 = " (Wireless)";
                  }
               } else {
                  var1 = " (USB port)";
               }
            } else {
               var1 = " (AC charger)";
            }
         } else {
            var1 = " (None)";
         }

         try {
            var3.append("pluged: ");
            var3.append(G);
            var3.append(var1);
            var3.append("\n");
            var0 = H;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var30 = false;
            break label199;
         }

         var1 = var2;
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     if (var0 != 5) {
                        var1 = " (?)";
                     } else {
                        var1 = " (Full)";
                     }
                  } else {
                     var1 = " (Not charging)";
                  }
               } else {
                  var1 = " (Discharging)";
               }
            } else {
               var1 = " (Charging)";
            }
         }

         label184:
         try {
            var3.append("status: ");
            var3.append(H);
            var3.append(var1);
            var3.append("\n");
            var3.append("voltage: ");
            var3.append(E);
            var3.append("\n");
            var3.append("temperature: ");
            var3.append(I);
            var3.append("\n");
            var3.append("technology: ");
            var3.append(J);
            var3.append("\n");
            var3.append("battery low: ");
            var3.append(K);
            var3.append("\n");
            return var3;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var31 = false;
            break label184;
         }
      }

      Throwable var28 = var10000;
      com.uc.crashsdk.a.g.a(var28);
      return null;
   }

   private static void Z() {
      if (com.uc.crashsdk.b.c && L && com.uc.crashsdk.a.c) {
         L = false;
         if (!com.uc.crashsdk.a.f.b(P)) {
            com.uc.crashsdk.a.f.a(0, P, 2000L);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static int a(OutputStream var0, String var1, int var2) {
      byte var4 = 0;
      if (var1 == null) {
         a(var0);
         return 0;
      } else {
         int var38;
         label263: {
            label262: {
               label268: {
                  String var5;
                  label260: {
                     Throwable var10000;
                     label269: {
                        String var6;
                        try {
                           var6 = com.uc.crashsdk.a.b.a(var1);
                        } catch (Throwable var36) {
                           var10000 = var36;
                           boolean var10001 = false;
                           break label269;
                        }

                        var5 = var6;
                        if (var6 == null) {
                           try {
                              StringBuilder var39 = new StringBuilder("file: '");
                              var39.append(var1);
                              var39.append("' not found or decode failed!");
                              var5 = var39.toString();
                           } catch (Throwable var35) {
                              var10000 = var35;
                              boolean var41 = false;
                              break label269;
                           }
                        }

                        label252:
                        try {
                           var38 = var5.length();
                           break label260;
                        } catch (Throwable var34) {
                           var10000 = var34;
                           boolean var42 = false;
                           break label252;
                        }
                     }

                     var37 = var10000;
                     var2 = var4;
                     break label268;
                  }

                  if (var38 <= var2 + 32) {
                     var2 = var38;
                  }

                  Throwable var40;
                  label270: {
                     if (var2 > 0) {
                        try {
                           var0.write(var5.getBytes("UTF-8"), 0, var2);
                           var0.write("\n".getBytes("UTF-8"));
                        } catch (Throwable var33) {
                           var40 = var33;
                           boolean var43 = false;
                           break label270;
                        }
                     }

                     var38 = var2;

                     label240:
                     try {
                        if (var2 >= var5.length()) {
                           break label263;
                        }

                        var0.write(String.format(Locale.US, "(truncated %d bytes)\n", var5.length() - var2).getBytes("UTF-8"));
                        break label262;
                     } catch (Throwable var32) {
                        var40 = var32;
                        boolean var44 = false;
                        break label240;
                     }
                  }

                  var37 = var40;
               }

               a(var37, var0);
               var38 = var2;
               break label263;
            }

            var38 = var2;
         }

         a(var0);
         return var38;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static long a(StatFs var0, String var1, String var2) {
      label187: {
         try {
            if (VERSION.SDK_INT < 18) {
               break label187;
            }

            Method var28 = StatFs.class.getDeclaredMethod(var1);
            var28.setAccessible(true);
            var29 = var28.invoke(var0);
         } catch (Throwable var25) {
            boolean var10001 = false;
            break label187;
         }

         if (var29 != null) {
            label179:
            try {
               if (var29 instanceof Long) {
                  return (Long)var29;
               }
            } catch (Throwable var24) {
               boolean var31 = false;
               break label179;
            }
         }
      }

      Throwable var10000;
      label188: {
         try {
            Method var30 = StatFs.class.getDeclaredMethod(var2);
            var30.setAccessible(true);
            var26 = var30.invoke(var0);
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var32 = false;
            break label188;
         }

         if (var26 == null) {
            return 0L;
         }

         label166:
         try {
            if (var26 instanceof Integer) {
               int var3 = (Integer)var26;
               return (long)var3;
            }

            return 0L;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var33 = false;
            break label166;
         }
      }

      Throwable var27 = var10000;
      com.uc.crashsdk.a.g.a(var27);
      return 0L;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static BufferedReader a(InputStreamReader var0) {
      BufferedReader var3 = null;
      int var1 = 8192;

      while (var3 == null && var1 > 0) {
         boolean var6 = false /* VF: Semaphore variable */;

         BufferedReader var4;
         try {
            var6 = true;
            var4 = new BufferedReader(var0, var1);
            var6 = false;
         } finally {
            if (var6) {
               int var2 = var1 / 2;
               var1 = var2;
               if (var2 < 512) {
                  break;
               }
               continue;
            }
         }

         var3 = var4;
      }

      return var3;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String a(int var0) {
      try {
         File var1 = new File(String.format(Locale.US, "/proc/%d/cmdline", var0));
         String var4 = com.uc.crashsdk.a.g.a(var1, 128, false);
         if (com.uc.crashsdk.a.g.b(var4)) {
            return l(var4);
         }
      } catch (Throwable var3) {
         com.uc.crashsdk.a.g.a(var3);
         return "unknown";
      }

      return "unknown";
   }

   private static String a(File var0) {
      String var1;
      try {
         var1 = var0.getCanonicalPath();
      } finally {
         ;
      }

      String var2 = var1;
      if (com.uc.crashsdk.a.g.a(var1)) {
         var2 = var0.getPath();
      }

      return var2;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String a(String var0) {
      if (!com.uc.crashsdk.g.x()) {
         return var0;
      } else {
         int var2 = var0.lastIndexOf(47);
         if (var2 <= 0) {
            return var0;
         } else {
            int var1 = var0.indexOf(95, var2);
            if (var1 <= var2) {
               return var0;
            } else {
               int var4 = var1 + 1;
               int var3 = var0.indexOf(95, var4);
               if (var3 <= var1) {
                  return var0;
               } else {
                  StringBuilder var5 = new StringBuilder("CrashSDK");
                  var5.append(var0.substring(var2 + 1, var1));
                  var5.append(var0.substring(var4, var3));
                  String var6 = com.uc.crashsdk.a.g.c(var5.toString());
                  if (var6 == null) {
                     return var0;
                  } else {
                     File var7 = new File(var0);
                     byte[] var8 = com.uc.crashsdk.a.g.e(var7);
                     if (var8 != null && var8.length > 0) {
                        byte[] var11 = null;

                        label71: {
                           try {
                              var12 = com.uc.crashsdk.a.c.b(var8, var6.substring(0, 16).getBytes());
                           } catch (Throwable var10) {
                              com.uc.crashsdk.a.g.a(var10);
                              break label71;
                           }

                           var11 = var12;
                        }

                        if (var11 == null) {
                           return var0;
                        } else {
                           StringBuilder var13 = new StringBuilder();
                           var13.append(var0);
                           var13.append(".ec");
                           var6 = var13.toString();
                           StringBuilder var15 = new StringBuilder();
                           var15.append(var6);
                           var15.append(".tmp");
                           File var16 = new File(var15.toString());
                           if (!com.uc.crashsdk.a.g.a(var16, var11)) {
                              return var0;
                           } else if (!var16.renameTo(new File(var6))) {
                              var16.delete();
                              return var0;
                           } else {
                              var7.delete();
                              return var6;
                           }
                        }
                     } else {
                        return var0;
                     }
                  }
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String a(String var0, String var1) {
      Throwable var10000;
      label703: {
         int var2;
         try {
            var2 = VERSION.SDK_INT;
         } catch (Throwable var140) {
            var10000 = var140;
            boolean var10001 = false;
            break label703;
         }

         String[] var6;
         if (var2 >= 26) {
            try {
               var6 = new String[]{"ps", "-ef"};
            } catch (Throwable var139) {
               var10000 = var139;
               boolean var146 = false;
               break label703;
            }
         } else {
            try {
               var6 = new String[]{"ps"};
            } catch (Throwable var138) {
               var10000 = var138;
               boolean var147 = false;
               break label703;
            }
         }

         boolean var4;
         boolean var5;
         ByteArrayOutputStream var144;
         try {
            Process var8 = Runtime.getRuntime().exec(var6);
            InputStreamReader var7 = new InputStreamReader(var8.getInputStream());
            var143 = new BufferedReader(var7);
            var4 = com.uc.crashsdk.a.g.b(var0);
            var5 = com.uc.crashsdk.a.g.b(var1);
            var144 = new ByteArrayOutputStream();
         } catch (Throwable var133) {
            var10000 = var133;
            boolean var148 = false;
            break label703;
         }

         while (true) {
            String var145;
            try {
               var145 = var143.readLine();
            } catch (Throwable var131) {
               var10000 = var131;
               boolean var149 = false;
               break;
            }

            if (var145 == null) {
               try {
                  return var144.toString("UTF-8");
               } catch (Throwable var130) {
                  var10000 = var130;
                  boolean var155 = false;
                  break;
               }
            }

            label705: {
               boolean var3 = true;
               if (var4) {
                  var142 = var3;

                  try {
                     if (var145.contains(var0)) {
                        break label705;
                     }
                  } catch (Throwable var137) {
                     var10000 = var137;
                     boolean var150 = false;
                     break;
                  }
               }

               label706: {
                  if (var5) {
                     try {
                        if (var145.contains(var1)) {
                           break label706;
                        }
                     } catch (Throwable var136) {
                        var10000 = var136;
                        boolean var151 = false;
                        break;
                     }
                  }

                  label707: {
                     try {
                        if (var145.indexOf(47) >= 0) {
                           break label707;
                        }
                     } catch (Throwable var135) {
                        var10000 = var135;
                        boolean var152 = false;
                        break;
                     }

                     var142 = var3;

                     try {
                        if (var145.indexOf(46) > 0) {
                           break label705;
                        }
                     } catch (Throwable var134) {
                        var10000 = var134;
                        boolean var153 = false;
                        break;
                     }
                  }

                  var142 = false;
                  break label705;
               }

               var142 = var3;
            }

            if (var142) {
               try {
                  var144.write(var145.getBytes("UTF-8"));
                  var144.write("\n".getBytes("UTF-8"));
               } catch (Throwable var132) {
                  var10000 = var132;
                  boolean var154 = false;
                  break;
               }
            }
         }
      }

      Throwable var141 = var10000;
      com.uc.crashsdk.a.g.a(var141);
      return "exception exists.";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String a(Throwable var0, String var1, long var2, boolean var4) {
      StringBuilder var8 = null;

      FileOutputStream var6;
      label26385: {
         int var5;
         e.a var7;
         label26386: {
            label26387: {
               label26378: {
                  Throwable var10000;
                  label26388: {
                     try {
                        if (!com.uc.crashsdk.b.L()) {
                           com.uc.crashsdk.g.a();
                           a(true);
                        }
                     } catch (Throwable var7320) {
                        var10000 = var7320;
                        boolean var10001 = false;
                        break label26388;
                     }

                     long var7422;
                     var5 = (var7422 = var2 - 0L) == 0L ? 0 : (var7422 < 0L ? -1 : 1);
                     if (var5) {
                        var6 = null;
                        break label26378;
                     }

                     label26372:
                     try {
                        var6 = new FileOutputStream(var1);
                        break label26378;
                     } catch (Throwable var7319) {
                        var10000 = var7319;
                        boolean var7364 = false;
                        break label26372;
                     }
                  }

                  var0 = var10000;
                  var6 = null;
                  var7 = var8;
                  break label26387;
               }

               try {
                  var7 = new e.a(var2, var6);
               } finally {
                  ;
               }

               Throwable var7358;
               label26389: {
                  try {
                     if (com.uc.crashsdk.b.d) {
                        JNIBridge.set(126, var1);
                     }
                  } catch (Throwable var7318) {
                     var8 = var7318;

                     label26199:
                     try {
                        com.uc.crashsdk.a.g.a((Throwable)var8);
                        break label26199;
                     } catch (Throwable var7277) {
                        var7358 = var7277;
                        boolean var7365 = false;
                        break label26389;
                     }
                  }

                  try {
                     b(var7, var1, S());
                  } catch (Throwable var7276) {
                     var7358 = var7276;
                     boolean var7366 = false;
                     break label26389;
                  }

                  if (var4) {
                     try {
                        var7.flush();
                     } catch (Throwable var7317) {
                        var8 = var7317;

                        label26196:
                        try {
                           com.uc.crashsdk.a.g.a((Throwable)var8);
                           break label26196;
                        } catch (Throwable var7275) {
                           var7358 = var7275;
                           boolean var7367 = false;
                           break label26389;
                        }
                     }
                  }

                  try {
                     var8 = new StringBuilder("Process Name: '");
                     var8.append(h());
                     var8.append("'\n");
                     var7.write(var8.toString().getBytes("UTF-8"));
                     var8 = new StringBuilder("Thread Name: '");
                     var8.append(Thread.currentThread().getName());
                     var8.append("'\n");
                     var7.write(var8.toString().getBytes("UTF-8"));
                  } catch (Throwable var7316) {
                     Throwable var7345 = var7316;

                     label26194:
                     try {
                        com.uc.crashsdk.a.g.a(var7345);
                        break label26194;
                     } catch (Throwable var7274) {
                        var7358 = var7274;
                        boolean var7368 = false;
                        break label26389;
                     }
                  }

                  label26390: {
                     label26391: {
                        try {
                           var7.write("Back traces starts.\n".getBytes("UTF-8"));
                        } catch (Throwable var7315) {
                           var7358 = var7315;
                           boolean var7369 = false;
                           break label26391;
                        }

                        label26392: {
                           label26393: {
                              Field var9;
                              try {
                                 var9 = Throwable.class.getDeclaredField("detailMessage");
                                 var9.setAccessible(true);
                                 var8 = (StringBuilder)var9.get(var0);
                              } catch (Throwable var7314) {
                                 var7358 = var7314;
                                 boolean var7370 = false;
                                 break label26393;
                              }

                              if (var8 == null) {
                                 break label26392;
                              }

                              label26344:
                              try {
                                 var9.set(var0, ((String)var8).replaceAll("\n\t", "\n->  "));
                                 break label26392;
                              } catch (Throwable var7313) {
                                 var7358 = var7313;
                                 boolean var7371 = false;
                                 break label26344;
                              }
                           }

                           Throwable var7349 = var7358;

                           try {
                              com.uc.crashsdk.a.g.a(var7349);
                           } catch (Throwable var7312) {
                              var7358 = var7312;
                              boolean var7372 = false;
                              break label26391;
                           }
                        }

                        try {
                           var7350 = var0.getMessage();
                        } catch (Throwable var7311) {
                           var7358 = var7311;
                           boolean var7373 = false;
                           break label26391;
                        }

                        if (var7350 == null) {
                           break label26390;
                        }

                        label26333:
                        try {
                           if (!var7350.equals(var0.getLocalizedMessage())) {
                              StringBuilder var7355 = new StringBuilder("Message: ");
                              var7355.append(var7350);
                              var7355.append("\n");
                              var7.write(var7355.toString().getBytes("UTF-8"));
                           }
                           break label26390;
                        } catch (Throwable var7310) {
                           var7358 = var7310;
                           boolean var7374 = false;
                           break label26333;
                        }
                     }

                     Throwable var7351 = var7358;

                     try {
                        com.uc.crashsdk.a.g.a(var7351);
                     } catch (Throwable var7273) {
                        var7358 = var7273;
                        boolean var7375 = false;
                        break label26389;
                     }
                  }

                  try {
                     PrintStream var7352 = new PrintStream(var7);
                     var0.printStackTrace(var7352);
                  } catch (Throwable var7309) {
                     var0 = var7309;

                     label26190:
                     try {
                        com.uc.crashsdk.a.g.a(var0);
                        break label26190;
                     } catch (Throwable var7272) {
                        var7358 = var7272;
                        boolean var7376 = false;
                        break label26389;
                     }
                  }

                  try {
                     var7.write("Back traces ends.\n".getBytes("UTF-8"));
                  } catch (Throwable var7308) {
                     var0 = var7308;

                     label26188:
                     try {
                        com.uc.crashsdk.a.g.a(var0);
                        break label26188;
                     } catch (Throwable var7271) {
                        var7358 = var7271;
                        boolean var7377 = false;
                        break label26389;
                     }
                  }

                  try {
                     a((OutputStream)var7);
                  } catch (Throwable var7270) {
                     var7358 = var7270;
                     boolean var7378 = false;
                     break label26389;
                  }

                  try {
                     var7.flush();
                  } catch (Throwable var7307) {
                     var0 = var7307;

                     label26185:
                     try {
                        com.uc.crashsdk.a.g.a(var0);
                        break label26185;
                     } catch (Throwable var7269) {
                        var7358 = var7269;
                        boolean var7379 = false;
                        break label26389;
                     }
                  }

                  try {
                     com.uc.crashsdk.a.a(var7, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                  } catch (Throwable var7306) {
                     var0 = var7306;

                     label26183:
                     try {
                        com.uc.crashsdk.a.g.a(var0);
                        break label26183;
                     } catch (Throwable var7268) {
                        var7358 = var7268;
                        boolean var7380 = false;
                        break label26389;
                     }
                  }

                  if (var4) {
                     try {
                        var7.flush();
                     } catch (Throwable var7305) {
                        var0 = var7305;

                        label26181:
                        try {
                           com.uc.crashsdk.a.g.a(var0);
                           break label26181;
                        } catch (Throwable var7267) {
                           var7358 = var7267;
                           boolean var7381 = false;
                           break label26389;
                        }
                     }
                  }

                  try {
                     var7.write("meminfo:\n".getBytes("UTF-8"));
                     b(var7, "/proc/meminfo", 10240);
                  } catch (Throwable var7304) {
                     var0 = var7304;

                     label26179:
                     try {
                        a(var0, var7);
                        break label26179;
                     } catch (Throwable var7266) {
                        var7358 = var7266;
                        boolean var7382 = false;
                        break label26389;
                     }
                  }

                  try {
                     String var7329 = String.format(Locale.US, "/proc/%d/status", android.os.Process.myPid());
                     var7.write("status:\n".getBytes("UTF-8"));
                     b(var7, var7329, 10240);
                  } catch (Throwable var7303) {
                     var0 = var7303;

                     label26177:
                     try {
                        a(var0, var7);
                        break label26177;
                     } catch (Throwable var7265) {
                        var7358 = var7265;
                        boolean var7383 = false;
                        break label26389;
                     }
                  }

                  try {
                     var7330 = new StringBuilder();
                     var7330.append("memory info:\n");
                     var7330.append(g());
                     var7.write(var7330.toString().getBytes("UTF-8"));
                  } catch (Throwable var7302) {
                     var7330 = var7302;

                     label26175:
                     try {
                        a((Throwable)var7330, var7);
                        break label26175;
                     } catch (Throwable var7264) {
                        var7358 = var7264;
                        boolean var7384 = false;
                        break label26389;
                     }
                  }

                  try {
                     a((OutputStream)var7);
                     g(var7);
                  } catch (Throwable var7263) {
                     var7358 = var7263;
                     boolean var7385 = false;
                     break label26389;
                  }

                  try {
                     com.uc.crashsdk.a.a(var7, "UTF-8", null);
                  } catch (Throwable var7301) {
                     var7330 = var7301;

                     label26172:
                     try {
                        a((Throwable)var7330, var7);
                        break label26172;
                     } catch (Throwable var7262) {
                        var7358 = var7262;
                        boolean var7386 = false;
                        break label26389;
                     }
                  }

                  label26394: {
                     try {
                        if (!ag) {
                           break label26394;
                        }

                        h = false;
                     } catch (Throwable var7300) {
                        var7358 = var7300;
                        boolean var7387 = false;
                        break label26389;
                     }

                     try {
                        var7.write(s("JAVADUMPFILES").getBytes("UTF-8"));
                     } catch (Throwable var7299) {
                        var7330 = var7299;

                        label26170:
                        try {
                           a((Throwable)var7330, var7);
                           break label26170;
                        } catch (Throwable var7261) {
                           var7358 = var7261;
                           boolean var7388 = false;
                           break label26389;
                        }
                     }

                     try {
                        h = true;
                     } catch (Throwable var7260) {
                        var7358 = var7260;
                        boolean var7389 = false;
                        break label26389;
                     }
                  }

                  try {
                     var7.flush();
                  } catch (Throwable var7298) {
                     var7330 = var7298;

                     label26167:
                     try {
                        com.uc.crashsdk.a.g.a((Throwable)var7330);
                        break label26167;
                     } catch (Throwable var7259) {
                        var7358 = var7259;
                        boolean var7390 = false;
                        break label26389;
                     }
                  }

                  try {
                     b((OutputStream)var7);
                  } catch (Throwable var7258) {
                     var7358 = var7258;
                     boolean var7391 = false;
                     break label26389;
                  }

                  try {
                     var7.flush();
                  } catch (Throwable var7297) {
                     var7330 = var7297;

                     label26164:
                     try {
                        com.uc.crashsdk.a.g.a((Throwable)var7330);
                        break label26164;
                     } catch (Throwable var7257) {
                        var7358 = var7257;
                        boolean var7392 = false;
                        break label26389;
                     }
                  }

                  try {
                     var7.write("battery info:\n".getBytes("UTF-8"));
                  } catch (Throwable var7296) {
                     var7330 = var7296;

                     label26162:
                     try {
                        a((Throwable)var7330, var7);
                        break label26162;
                     } catch (Throwable var7256) {
                        var7358 = var7256;
                        boolean var7393 = false;
                        break label26389;
                     }
                  }

                  label26395: {
                     label26396: {
                        try {
                           if (ag) {
                              h = false;
                              var7.write(s("BATTERYINFO").getBytes("UTF-8"));
                              h = true;
                              break label26395;
                           }
                        } catch (Throwable var7295) {
                           var7358 = var7295;
                           boolean var7394 = false;
                           break label26396;
                        }

                        try {
                           var7330 = Y();
                        } catch (Throwable var7294) {
                           var7358 = var7294;
                           boolean var7395 = false;
                           break label26396;
                        }

                        if (var7330 == null) {
                           break label26395;
                        }

                        label26268:
                        try {
                           var7.write(var7330.toString().getBytes("UTF-8"));
                           break label26395;
                        } catch (Throwable var7293) {
                           var7358 = var7293;
                           boolean var7396 = false;
                           break label26268;
                        }
                     }

                     var7330 = var7358;

                     try {
                        a((Throwable)var7330, var7);
                     } catch (Throwable var7255) {
                        var7358 = var7255;
                        boolean var7397 = false;
                        break label26389;
                     }
                  }

                  try {
                     a((OutputStream)var7);
                     c(var7);
                  } catch (Throwable var7254) {
                     var7358 = var7254;
                     boolean var7398 = false;
                     break label26389;
                  }

                  try {
                     var7.write("device status:\n".getBytes("UTF-8"));
                  } catch (Throwable var7292) {
                     var7330 = var7292;

                     label26157:
                     try {
                        a((Throwable)var7330, var7);
                        break label26157;
                     } catch (Throwable var7253) {
                        var7358 = var7253;
                        boolean var7399 = false;
                        break label26389;
                     }
                  }

                  try {
                     var4 = ag;
                  } catch (Throwable var7252) {
                     var7358 = var7252;
                     boolean var7400 = false;
                     break label26389;
                  }

                  label26258: {
                     if (var4) {
                        label26235:
                        try {
                           h = false;
                           var7.write(s("DEVICESTATUS").getBytes("UTF-8"));
                           h = true;
                           break label26258;
                        } finally {
                           break label26235;
                        }
                     } else {
                        label26397: {
                           try {
                              var7.write(String.format(Locale.US, "has root: %s\n", com.uc.crashsdk.a.g.e()).getBytes("UTF-8"));
                           } catch (Throwable var7290) {
                              var7358 = var7290;
                              boolean var7401 = false;
                              break label26397;
                           }

                           String var7331 = "";

                           try {
                              if (Build.TAGS != null) {
                                 var7331 = Build.TAGS;
                              }
                           } catch (Throwable var7289) {
                              var7358 = var7289;
                              boolean var7402 = false;
                              break label26397;
                           }

                           try {
                              var8 = new StringBuilder();
                              var8.append("build tags: ");
                              var8.append(var7331);
                              if (com.uc.crashsdk.a.g.f()) {
                                 var8.append(" (default root)");
                              }
                           } catch (Throwable var7288) {
                              var7358 = var7288;
                              boolean var7403 = false;
                              break label26397;
                           }

                           label26253: {
                              label26252: {
                                 try {
                                    var8.append("\n");
                                    var7.write(var8.toString().getBytes("UTF-8"));
                                    String var7332 = com.uc.crashsdk.a.g.h();
                                    if (!com.uc.crashsdk.a.g.b(var7332)) {
                                       break label26258;
                                    }

                                    var7.write(String.format(Locale.US, "su binary: %s\n", var7332).getBytes("UTF-8"));
                                    var8 = new StringBuilder();
                                    var8.append("su permission: ");
                                    if (com.uc.crashsdk.a.g.g()) {
                                       break label26252;
                                    }
                                 } catch (Throwable var7291) {
                                    var7358 = var7291;
                                    boolean var7404 = false;
                                    break label26397;
                                 }

                                 var7333 = "invalid (";
                                 break label26253;
                              }

                              var7333 = "valid (";
                           }

                           try {
                              var8.append(var7333);
                           } catch (Throwable var7287) {
                              var7358 = var7287;
                              boolean var7405 = false;
                              break label26397;
                           }

                           label26237:
                           try {
                              var8.append(com.uc.crashsdk.a.g.i());
                              var8.append(")\n");
                              var7.write(var8.toString().getBytes("UTF-8"));
                              break label26258;
                           } catch (Throwable var7286) {
                              var7358 = var7286;
                              boolean var7406 = false;
                              break label26237;
                           }
                        }

                        var7330 = var7358;
                     }

                     try {
                        a((Throwable)var7330, var7);
                     } catch (Throwable var7251) {
                        var7358 = var7251;
                        boolean var7407 = false;
                        break label26389;
                     }
                  }

                  try {
                     a((OutputStream)var7);
                     d(var7);
                     e(var7);
                  } catch (Throwable var7250) {
                     var7358 = var7250;
                     boolean var7408 = false;
                     break label26389;
                  }

                  try {
                     com.uc.crashsdk.a.b(var7, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                  } catch (Throwable var7284) {
                     var0 = var7284;

                     label26152:
                     try {
                        a(var0, var7);
                        break label26152;
                     } catch (Throwable var7249) {
                        var7358 = var7249;
                        boolean var7409 = false;
                        break label26389;
                     }
                  }

                  label26398: {
                     try {
                        if (!ag) {
                           break label26398;
                        }

                        h = false;
                     } catch (Throwable var7283) {
                        var7358 = var7283;
                        boolean var7410 = false;
                        break label26389;
                     }

                     try {
                        var7.write(s("JAVACACHEDINFOS").getBytes("UTF-8"));
                     } catch (Throwable var7282) {
                        var0 = var7282;

                        label26150:
                        try {
                           a(var0, var7);
                           break label26150;
                        } catch (Throwable var7248) {
                           var7358 = var7248;
                           boolean var7411 = false;
                           break label26389;
                        }
                     }

                     try {
                        h = true;
                     } catch (Throwable var7247) {
                        var7358 = var7247;
                        boolean var7412 = false;
                        break label26389;
                     }
                  }

                  try {
                     var7.flush();
                  } catch (Throwable var7281) {
                     var0 = var7281;

                     label26147:
                     try {
                        com.uc.crashsdk.a.g.a(var0);
                        break label26147;
                     } catch (Throwable var7246) {
                        var7358 = var7246;
                        boolean var7413 = false;
                        break label26389;
                     }
                  }

                  try {
                     com.uc.crashsdk.a.a(var7, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                  } catch (Throwable var7280) {
                     var0 = var7280;

                     label26145:
                     try {
                        a(var0, var7);
                        break label26145;
                     } catch (Throwable var7245) {
                        var7358 = var7245;
                        boolean var7414 = false;
                        break label26389;
                     }
                  }

                  label26399: {
                     try {
                        if (!ag) {
                           break label26399;
                        }

                        h = false;
                     } catch (Throwable var7279) {
                        var7358 = var7279;
                        boolean var7415 = false;
                        break label26389;
                     }

                     try {
                        var7.write(s("JAVACALLBACKINFOS").getBytes("UTF-8"));
                     } catch (Throwable var7278) {
                        var0 = var7278;

                        label26143:
                        try {
                           a(var0, var7);
                           break label26143;
                        } catch (Throwable var7244) {
                           var7358 = var7244;
                           boolean var7416 = false;
                           break label26389;
                        }
                     }

                     try {
                        h = true;
                     } catch (Throwable var7243) {
                        var7358 = var7243;
                        boolean var7417 = false;
                        break label26389;
                     }
                  }

                  try {
                     var7.a();
                     a(var7);
                  } catch (Throwable var7242) {
                     var7358 = var7242;
                     boolean var7418 = false;
                     break label26389;
                  }

                  try {
                     var7.flush();
                     break label26386;
                  } catch (Throwable var7241) {
                     var0 = var7241;

                     label26135:
                     try {
                        com.uc.crashsdk.a.g.a(var0);
                        break label26386;
                     } catch (Throwable var7240) {
                        var7358 = var7240;
                        boolean var7419 = false;
                        break label26135;
                     }
                  }
               }

               var0 = var7358;
            }

            boolean var265 = false /* VF: Semaphore variable */;

            try {
               var265 = true;
               a(var0, var7);
               var265 = false;
            } finally {
               if (var265) {
                  if (var2 != 0L) {
                     b(var7);
                  }

                  com.uc.crashsdk.a.g.a(var7);
                  com.uc.crashsdk.a.g.a(var6);
               }
            }

            if (var2 != 0L) {
               b(var7);
            }

            com.uc.crashsdk.a.g.a(var7);
            break label26385;
         }

         if (var5) {
            b(var7);
         }

         com.uc.crashsdk.a.g.a(var7);
      }

      com.uc.crashsdk.a.g.a(var6);
      if (!ag) {
         r(var1);
      }

      Throwable var7363;
      label26128: {
         label26127: {
            try {
               if (!ag) {
                  var7340 = a(m(var1));
                  break label26127;
               }
            } catch (Throwable var7239) {
               var7363 = var7239;
               boolean var7420 = false;
               break label26128;
            }

            var7340 = var1;
         }

         label26120:
         try {
            b(var7340, "java");
            return var1;
         } catch (Throwable var7238) {
            var7363 = var7238;
            boolean var7421 = false;
            break label26120;
         }
      }

      var0 = var7363;
      com.uc.crashsdk.a.g.a(var0);
      return var1;
   }

   private static String a(Date var0) {
      return String.format(
         Locale.US, "%d%02d%02d%02d%02d%02d", var0.getYear() + 1900, var0.getMonth() + 1, var0.getDate(), var0.getHours(), var0.getMinutes(), var0.getSeconds()
      );
   }

   static StringBuilder a(StackTraceElement[] var0, String var1) {
      StringBuilder var8 = new StringBuilder();
      int var3 = 0;
      int var2 = var3;
      if (var0 != null) {
         var2 = var3;
         if (var0.length > 0) {
            boolean var10;
            if (var1 == null) {
               var10 = 1;
            } else {
               var10 = 0;
            }

            int var7 = var0.length;
            int var4 = 0;
            var3 = 0;
            boolean var5 = (boolean)var10;

            while (var4 < var7) {
               StackTraceElement var9 = var0[var4];
               int var6 = var3 + 1;
               var8.append("  at ");
               var8.append(var9.toString());
               var8.append("\n");
               boolean var13 = var5;
               var10 = var6;
               if (!var5) {
                  var13 = var5;
                  var10 = var6;
                  if (var9.getMethodName().contains(var1)) {
                     var8.delete(0, var8.length());
                     var13 = true;
                     var10 = 0;
                  }
               }

               var4++;
               var5 = var13;
               var3 = var10;
            }

            var2 = var3;
         }
      }

      if (var2 == 0) {
         var8.append("  (no java stack)\n");
      }

      return var8;
   }

   public static void a(int param0, Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: iload 0
      // 001: tableswitch 79 401 416 729 511 507 79 472 423 413 338 333 326 295 230 223 170 86 166
      // 050: getstatic com/uc/crashsdk/e.a Z
      // 053: ifeq 310
      // 056: return
      // 057: getstatic com/uc/crashsdk/e.a Z
      // 05a: ifne 06c
      // 05d: aload 1
      // 05e: ifnull 064
      // 061: goto 06c
      // 064: new java/lang/AssertionError
      // 067: dup
      // 068: invokespecial java/lang/AssertionError.<init> ()V
      // 06b: athrow
      // 06c: aload 1
      // 06d: bipush 0
      // 06e: aaload
      // 06f: checkcast java/lang/Long
      // 072: invokevirtual java/lang/Long.longValue ()J
      // 075: lstore 2
      // 076: invokestatic java/util/Calendar.getInstance ()Ljava/util/Calendar;
      // 079: astore 1
      // 07a: aload 1
      // 07b: invokevirtual java/util/Calendar.getTimeInMillis ()J
      // 07e: lload 2
      // 07f: lcmp
      // 080: iflt 09a
      // 083: invokestatic com/uc/crashsdk/a/h.g ()V
      // 086: bipush 100
      // 088: invokestatic com/uc/crashsdk/f.a (I)V
      // 08b: bipush 1
      // 08c: invokestatic com/uc/crashsdk/e.d (Z)V
      // 08f: bipush 1
      // 090: invokestatic com/uc/crashsdk/f.a (Z)I
      // 093: pop
      // 094: invokestatic com/uc/crashsdk/a/h.b ()V
      // 097: goto 0a3
      // 09a: invokestatic com/uc/crashsdk/a/h.h ()V
      // 09d: invokestatic com/uc/crashsdk/a/h.i ()V
      // 0a0: invokestatic com/uc/crashsdk/a/h.c ()V
      // 0a3: aload 1
      // 0a4: invokestatic com/uc/crashsdk/e.a (Ljava/util/Calendar;)V
      // 0a7: invokestatic com/uc/crashsdk/e.W ()V
      // 0aa: return
      // 0ab: invokestatic com/uc/crashsdk/a/g.a ()Landroid/content/Context;
      // 0ae: invokestatic com/uc/crashsdk/e.d (Landroid/content/Context;)Z
      // 0b1: ifeq 0b5
      // 0b4: return
      // 0b5: getstatic com/uc/crashsdk/e.N I
      // 0b8: bipush 1
      // 0b9: iadd
      // 0ba: istore 0
      // 0bb: iload 0
      // 0bc: putstatic com/uc/crashsdk/e.N I
      // 0bf: iload 0
      // 0c0: bipush 10
      // 0c2: if_icmplt 0d6
      // 0c5: getstatic com/uc/crashsdk/b.d Z
      // 0c8: ifeq 0d5
      // 0cb: sipush 130
      // 0ce: ldc_w "(get failed)"
      // 0d1: invokestatic com/uc/crashsdk/JNIBridge.set (ILjava/lang/String;)J
      // 0d4: pop2
      // 0d5: return
      // 0d6: invokestatic com/uc/crashsdk/e.X ()V
      // 0d9: return
      // 0da: astore 1
      // 0db: aload 1
      // 0dc: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 0df: return
      // 0e0: bipush 8
      // 0e2: invokestatic com/uc/crashsdk/JNIBridge.cmd (I)J
      // 0e5: pop2
      // 0e6: return
      // 0e7: getstatic com/uc/crashsdk/e.R Z
      // 0ea: ifne 100
      // 0ed: invokestatic com/uc/crashsdk/b.B ()Z
      // 0f0: ifeq 100
      // 0f3: invokestatic com/uc/crashsdk/g.K ()Z
      // 0f6: ifeq 100
      // 0f9: invokestatic com/uc/crashsdk/a/g.a ()Landroid/content/Context;
      // 0fc: invokestatic com/uc/crashsdk/e.b (Landroid/content/Context;)V
      // 0ff: return
      // 100: getstatic com/uc/crashsdk/e.R Z
      // 103: ifeq 127
      // 106: invokestatic com/uc/crashsdk/b.B ()Z
      // 109: ifeq 112
      // 10c: invokestatic com/uc/crashsdk/g.K ()Z
      // 10f: ifne 127
      // 112: invokestatic com/uc/crashsdk/a/g.a ()Landroid/content/Context;
      // 115: astore 1
      // 116: aload 1
      // 117: getstatic com/uc/crashsdk/e.Q Lcom/uc/crashsdk/e$c;
      // 11a: invokevirtual android/content/Context.unregisterReceiver (Landroid/content/BroadcastReceiver;)V
      // 11d: bipush 0
      // 11e: putstatic com/uc/crashsdk/e.R Z
      // 121: return
      // 122: astore 1
      // 123: aload 1
      // 124: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 127: return
      // 128: getstatic com/uc/crashsdk/b.d Z
      // 12b: ifeq 146
      // 12e: bipush 28
      // 130: ldc_w "jni"
      // 133: invokestatic com/uc/crashsdk/e.d (Ljava/lang/String;)Z
      // 136: invokestatic com/uc/crashsdk/JNIBridge.set (IZ)J
      // 139: pop2
      // 13a: bipush 29
      // 13c: ldc_w "anr"
      // 13f: invokestatic com/uc/crashsdk/e.d (Ljava/lang/String;)Z
      // 142: invokestatic com/uc/crashsdk/JNIBridge.set (IZ)J
      // 145: pop2
      // 146: return
      // 147: bipush 0
      // 148: bipush 1
      // 149: invokestatic com/uc/crashsdk/e.a (ZZ)Z
      // 14c: pop
      // 14d: return
      // 14e: bipush 0
      // 14f: invokestatic com/uc/crashsdk/e.d (Z)V
      // 152: return
      // 153: getstatic com/uc/crashsdk/e.ab Ljava/lang/Object;
      // 156: astore 1
      // 157: aload 1
      // 158: monitorenter
      // 159: getstatic com/uc/crashsdk/e.ac Z
      // 15c: ifne 194
      // 15f: invokestatic com/uc/crashsdk/g.O ()Z
      // 162: ifeq 194
      // 165: invokestatic com/uc/crashsdk/b.z ()Z
      // 168: ifne 16e
      // 16b: goto 194
      // 16e: invokestatic com/uc/crashsdk/b.s ()Z
      // 171: pop
      // 172: invokestatic com/uc/crashsdk/a/h.f ()V
      // 175: invokestatic com/uc/crashsdk/f.c ()V
      // 178: invokestatic com/uc/crashsdk/b.F ()Z
      // 17b: ifeq 181
      // 17e: invokestatic com/uc/crashsdk/e.C ()V
      // 181: invokestatic com/uc/crashsdk/g.O ()Z
      // 184: ifeq 18d
      // 187: invokestatic java/util/Calendar.getInstance ()Ljava/util/Calendar;
      // 18a: invokestatic com/uc/crashsdk/e.a (Ljava/util/Calendar;)V
      // 18d: bipush 1
      // 18e: putstatic com/uc/crashsdk/e.ac Z
      // 191: aload 1
      // 192: monitorexit
      // 193: return
      // 194: aload 1
      // 195: monitorexit
      // 196: return
      // 197: astore 4
      // 199: aload 1
      // 19a: monitorexit
      // 19b: aload 4
      // 19d: athrow
      // 19e: invokestatic com/uc/crashsdk/a.d ()V
      // 1a1: return
      // 1a2: astore 1
      // 1a3: aload 1
      // 1a4: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 1a7: return
      // 1a8: getstatic com/uc/crashsdk/e.a Z
      // 1ab: ifne 1bd
      // 1ae: aload 1
      // 1af: ifnull 1b5
      // 1b2: goto 1bd
      // 1b5: new java/lang/AssertionError
      // 1b8: dup
      // 1b9: invokespecial java/lang/AssertionError.<init> ()V
      // 1bc: athrow
      // 1bd: aload 1
      // 1be: bipush 0
      // 1bf: aaload
      // 1c0: checkcast java/lang/String
      // 1c3: aload 1
      // 1c4: bipush 1
      // 1c5: aaload
      // 1c6: checkcast java/lang/Boolean
      // 1c9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1cc: aload 1
      // 1cd: bipush 2
      // 1ce: aaload
      // 1cf: checkcast java/lang/Boolean
      // 1d2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1d5: invokestatic com/uc/crashsdk/e.a (Ljava/lang/String;ZZ)V
      // 1d8: return
      // 1d9: bipush 0
      // 1da: putstatic com/uc/crashsdk/e.L Z
      // 1dd: invokestatic com/uc/crashsdk/e.Y ()Ljava/lang/StringBuilder;
      // 1e0: astore 1
      // 1e1: invokestatic com/uc/crashsdk/b.g ()Ljava/lang/String;
      // 1e4: astore 4
      // 1e6: aload 1
      // 1e7: ifnull 1fb
      // 1ea: new java/io/File
      // 1ed: dup
      // 1ee: aload 4
      // 1f0: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 1f3: aload 1
      // 1f4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1f7: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/File;Ljava/lang/String;)Z
      // 1fa: pop
      // 1fb: return
      // 1fc: invokestatic com/uc/crashsdk/e.ab ()V
      // 1ff: return
      // 200: getstatic com/uc/crashsdk/e.Y Ljava/lang/Object;
      // 203: astore 1
      // 204: aload 1
      // 205: monitorenter
      // 206: getstatic com/uc/crashsdk/e.X Ljava/lang/Runnable;
      // 209: ifnonnull 20f
      // 20c: aload 1
      // 20d: monitorexit
      // 20e: return
      // 20f: bipush 1
      // 210: putstatic com/uc/crashsdk/e.W Z
      // 213: aload 1
      // 214: monitorexit
      // 215: invokestatic com/uc/crashsdk/b.q ()Z
      // 218: ifne 2d2
      // 21b: invokestatic com/uc/crashsdk/a/d.e ()Z
      // 21e: ifne 22b
      // 221: ldc_w "DEBUG"
      // 224: invokestatic com/uc/crashsdk/a/d.b ()Ljava/lang/String;
      // 227: invokestatic com/uc/crashsdk/a/a.c (Ljava/lang/String;Ljava/lang/String;)V
      // 22a: return
      // 22b: ldc_w "unexp"
      // 22e: invokestatic com/uc/crashsdk/e.d (Ljava/lang/String;)Z
      // 231: ifne 23e
      // 234: ldc_w "DEBUG"
      // 237: ldc_w "unexp sample miss"
      // 23a: invokestatic com/uc/crashsdk/a/a.d (Ljava/lang/String;Ljava/lang/String;)V
      // 23d: return
      // 23e: invokestatic com/uc/crashsdk/g.o ()I
      // 241: i2l
      // 242: invokestatic com/uc/crashsdk/g.p ()I
      // 245: invokestatic com/uc/crashsdk/JNIBridge.nativeGenerateUnexpLog (JI)I
      // 248: istore 0
      // 249: iload 0
      // 24a: ifeq 2c2
      // 24d: bipush 11
      // 24f: invokestatic com/uc/crashsdk/f.a (I)V
      // 252: iload 0
      // 253: sipush 4352
      // 256: iand
      // 257: ifeq 269
      // 25a: bipush 105
      // 25c: putstatic com/uc/crashsdk/e.Z I
      // 25f: bipush 30
      // 261: istore 0
      // 262: iload 0
      // 263: invokestatic com/uc/crashsdk/f.a (I)V
      // 266: goto 2be
      // 269: iload 0
      // 26a: sipush 8448
      // 26d: iand
      // 26e: ifeq 27c
      // 271: bipush 104
      // 273: putstatic com/uc/crashsdk/e.Z I
      // 276: bipush 31
      // 278: istore 0
      // 279: goto 262
      // 27c: iload 0
      // 27d: sipush 16640
      // 280: iand
      // 281: ifeq 28f
      // 284: bipush 106
      // 286: putstatic com/uc/crashsdk/e.Z I
      // 289: bipush 32
      // 28b: istore 0
      // 28c: goto 262
      // 28f: iload 0
      // 290: sipush 1280
      // 293: iand
      // 294: ifeq 2a4
      // 297: bipush 103
      // 299: putstatic com/uc/crashsdk/e.Z I
      // 29c: bipush 10
      // 29e: invokestatic com/uc/crashsdk/f.a (I)V
      // 2a1: goto 2be
      // 2a4: iload 0
      // 2a5: sipush 2304
      // 2a8: iand
      // 2a9: ifeq 2b9
      // 2ac: bipush 107
      // 2ae: putstatic com/uc/crashsdk/e.Z I
      // 2b1: bipush 29
      // 2b3: invokestatic com/uc/crashsdk/f.a (I)V
      // 2b6: goto 2be
      // 2b9: bipush 102
      // 2bb: putstatic com/uc/crashsdk/e.Z I
      // 2be: bipush 1
      // 2bf: invokestatic com/uc/crashsdk/e.a (Z)V
      // 2c2: aload 1
      // 2c3: monitorenter
      // 2c4: aconst_null
      // 2c5: putstatic com/uc/crashsdk/e.X Ljava/lang/Runnable;
      // 2c8: aload 1
      // 2c9: monitorexit
      // 2ca: return
      // 2cb: astore 4
      // 2cd: aload 1
      // 2ce: monitorexit
      // 2cf: aload 4
      // 2d1: athrow
      // 2d2: return
      // 2d3: astore 4
      // 2d5: aload 1
      // 2d6: monitorexit
      // 2d7: aload 4
      // 2d9: athrow
      // 2da: invokestatic com/uc/crashsdk/b.I ()I
      // 2dd: bipush 5
      // 2de: if_icmpne 2e6
      // 2e1: bipush 1
      // 2e2: istore 0
      // 2e3: goto 2e8
      // 2e6: bipush 0
      // 2e7: istore 0
      // 2e8: iload 0
      // 2e9: ifeq 2f1
      // 2ec: lconst_1
      // 2ed: lstore 2
      // 2ee: goto 2f3
      // 2f1: lconst_0
      // 2f2: lstore 2
      // 2f3: bipush 10
      // 2f5: lload 2
      // 2f6: aconst_null
      // 2f7: aconst_null
      // 2f8: invokestatic com/uc/crashsdk/JNIBridge.nativeCmd (IJLjava/lang/String;[Ljava/lang/Object;)J
      // 2fb: pop2
      // 2fc: bipush 1
      // 2fd: putstatic com/uc/crashsdk/a.c Z
      // 300: bipush 0
      // 301: invokestatic com/uc/crashsdk/a.a (Z)Z
      // 304: pop
      // 305: bipush 1
      // 306: putstatic com/uc/crashsdk/e.L Z
      // 309: invokestatic com/uc/crashsdk/e.Z ()V
      // 30c: invokestatic com/uc/crashsdk/e.y ()V
      // 30f: return
      // 310: new java/lang/AssertionError
      // 313: dup
      // 314: invokespecial java/lang/AssertionError.<init> ()V
      // 317: athrow
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Context var0) {
      try {
         if (V()) {
            e.c var1 = new e.c((byte)0);
            IntentFilter var2 = new IntentFilter("android.intent.action.ANR");
            var0.registerReceiver(var1, var2, null, com.uc.crashsdk.a.f.a(3));
         }
      } catch (Throwable var4) {
         com.uc.crashsdk.a.g.a(var4);
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(e.a var0) {
      try {
         var0.a(String.format(Locale.US, "log end: %s\n", n()));
      } catch (Throwable var3) {
         a(var3, var0);
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(e.a var0, String var1, long var2) {
      boolean var4 = com.uc.crashsdk.b.d;
      Object var6 = null;
      String var5 = null;
      if (var4) {
         label137:
         try {
            var0.flush();
         } catch (Throwable var18) {
            com.uc.crashsdk.a.g.a(var18);
            break label137;
         }

         var1 = JNIBridge.nativeDumpThreads(var1, var2);
         if (!ag && var1 != null && var1.length() < 512 && var1.startsWith("/") && var1.indexOf(10) < 0) {
            if (!new File(var1).exists()) {
               StringBuilder var22 = new StringBuilder("Can not found ");
               var22.append(var1);
               var5 = var22.toString();
            }

            var5 = var1;
            var1 = var5;
         } else {
            var5 = var1;
         }
      } else {
         var1 = "Native not initialized, skip dump!";
         var5 = (String)var6;
      }

      if (var1 != null) {
         label125:
         try {
            var0.write(var1.getBytes("UTF-8"));
            var0.write("\n".getBytes("UTF-8"));
         } catch (Throwable var17) {
            com.uc.crashsdk.a.g.a(var17);
            break label125;
         }

         a((OutputStream)var0);
      } else if (var5 != null && !ag) {
         b(var0, var5, 1048576);
         File var20 = new File(var5);
         if (var20.exists()) {
            var20.delete();
         }
      }

      try {
         var0.flush();
      } catch (Throwable var16) {
         com.uc.crashsdk.a.g.a(var16);
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(OutputStream var0) {
      try {
         var0.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
      } catch (Throwable var3) {
         a(var3, var0);
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(OutputStream var0, String var1, String var2) {
      h = false;

      label20:
      try {
         var0.write(String.format(Locale.US, "$^%s`%s^$", var1, var2).getBytes("UTF-8"));
      } catch (Throwable var4) {
         com.uc.crashsdk.a.g.a(var4);
         break label20;
      }

      h = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(OutputStream var0, String var1, String var2, int var3, boolean var4, boolean var5) {
      byte var7 = 0;
      h = false;

      label72: {
         Throwable var10000;
         label77: {
            Locale var8;
            try {
               var8 = Locale.US;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label77;
            }

            byte var6;
            if (var4) {
               var6 = 1;
            } else {
               var6 = 0;
            }

            if (var5) {
               var7 = 1;
            }

            label67:
            try {
               var0.write(String.format(var8, "$^%s`%s`%d`%d,%d^$", var1, var2, var3, Integer.valueOf(var6), Integer.valueOf(var7)).getBytes("UTF-8"));
               break label72;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label67;
            }
         }

         Throwable var15 = var10000;
         com.uc.crashsdk.a.g.a(var15);
      }

      h = true;
      a(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(OutputStream var0, String var1, Set<String> var2) {
      if (!com.uc.crashsdk.a.g.a(var1) && !var2.contains(var1) && !var1.equals("/storage/emulated")) {
         var2.add(var1);

         try {
            var29 = new StatFs(var1);
         } finally {
            return;
         }

         long var11 = a(var29, "getBlockCountLong", "getBlockCount");
         long var7 = a(var29, "getBlockSizeLong", "getBlockSize");
         if (var11 / 1024L * var7 < 10240L) {
            return;
         }

         long var9 = a(var29, "getAvailableBlocksLong", "getAvailableBlocks");
         long var13 = a(var29, "getFreeBlocksLong", "getFreeBlocks");

         Throwable var10000;
         label118: {
            try {
               var0.write(String.format(Locale.US, "%s:\n", var1).getBytes("UTF-8"));
               var27 = Locale.US;
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var10001 = false;
               break label118;
            }

            double var5 = (double)var11;
            double var3 = (double)var7;

            label99:
            try {
               var0.write(String.format(var27, "  total:      %d kB\n", (long)(var5 * 1.0 * var3 / 1024.0)).getBytes("UTF-8"));
               var0.write(String.format(Locale.US, "  available:  %d kB\n", (long)((double)var9 * 1.0 * var3 / 1024.0)).getBytes("UTF-8"));
               var0.write(String.format(Locale.US, "  free:       %d kB\n", (long)((double)var13 * 1.0 * var3 / 1024.0)).getBytes("UTF-8"));
               var0.write(String.format(Locale.US, "  block size: %d B\n\n", var7).getBytes("UTF-8"));
               return;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var30 = false;
               break label99;
            }
         }

         Throwable var28 = var10000;
         a(var28, var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(String var0, boolean var1, boolean var2) {
      com.uc.crashsdk.a.a.a("crashsdk", "crashsdk uploading logs");
      Object var27 = n;
      synchronized (var27){} // $VF: monitorenter 

      Throwable var4106;
      label22293: {
         label22292: {
            label22297: {
               label22298: {
                  label22299: {
                     String var23;
                     File var24;
                     label22288: {
                        try {
                           if (com.uc.crashsdk.a.g.b(var0)) {
                              var23 = com.uc.crashsdk.g.V();
                              var24 = new File(var23);
                              if (var24.exists()) {
                                 break label22288;
                              }

                              StringBuilder var4063 = new StringBuilder("Folder not exist: ");
                              var4063.append(var23);
                              com.uc.crashsdk.a.a.a("crashsdk", var4063.toString());
                              break label22298;
                           }
                        } catch (Throwable var4062) {
                           var4106 = var4062;
                           boolean var10001 = false;
                           break label22299;
                        }

                        try {
                           com.uc.crashsdk.a.a.a("crashsdk", "upload url is empty!");
                           break label22298;
                        } catch (Throwable var4061) {
                           var4106 = var4061;
                           boolean var4107 = false;
                           break label22299;
                        }
                     }

                     try {
                        var24 = var24.listFiles();
                     } catch (Throwable var4060) {
                        var4106 = var4060;
                        boolean var4108 = false;
                        break label22299;
                     }

                     if (var24 == null) {
                        label22013:
                        try {
                           StringBuilder var4064 = new StringBuilder("List folder failed: ");
                           var4064.append(var23);
                           com.uc.crashsdk.a.a.b(var4064.toString());
                        } catch (Throwable var4008) {
                           var4106 = var4008;
                           boolean var4109 = false;
                           break label22013;
                        }
                     } else {
                        label22326: {
                           int var15;
                           try {
                              var15 = var24.length;
                           } catch (Throwable var4059) {
                              var4106 = var4059;
                              boolean var4110 = false;
                              break label22326;
                           }

                           int var16 = 0;
                           int var10 = 0;
                           int var9 = 0;
                           int var6 = 0;
                           int var5 = 0;
                           int var13 = 0;
                           int var7 = 0;
                           int var8 = 0;
                           int var17 = 0;
                           boolean var11 = false;
                           boolean var3 = false;
                           boolean var14 = false;

                           while (var16 < var15) {
                              File var25 = var24[var16];

                              int var4068;
                              label22264: {
                                 label22303: {
                                    try {
                                       if (!var25.isFile()) {
                                          com.uc.crashsdk.a.g.a(var25);
                                          break label22303;
                                       }
                                    } catch (Throwable var4056) {
                                       var4106 = var4056;
                                       boolean var4111 = false;
                                       break label22326;
                                    }

                                    label22325: {
                                       try {
                                          var4077 = var25.getName();
                                          if (var4077.endsWith(".tmp")) {
                                             if ((System.currentTimeMillis() - var25.lastModified()) / 1000L <= 30L) {
                                                break label22303;
                                             }

                                             StringBuilder var4097 = new StringBuilder("delete legacy tmp file: ");
                                             var4097.append((String)var4077);
                                             com.uc.crashsdk.a.a.b(var4097.toString());
                                             break label22325;
                                          }
                                       } catch (Throwable var4058) {
                                          var4106 = var4058;
                                          boolean var4112 = false;
                                          break label22326;
                                       }

                                       long var20;
                                       try {
                                          var20 = var25.length();
                                       } catch (Throwable var4037) {
                                          var4106 = var4037;
                                          boolean var4113 = false;
                                          break label22326;
                                       }

                                       if (var20 == 0L) {
                                          var10++;

                                          try {
                                             com.uc.crashsdk.a.g.a(var25);
                                             break label22303;
                                          } catch (Throwable var4036) {
                                             var4106 = var4036;
                                             boolean var4146 = false;
                                             break label22326;
                                          }
                                       }

                                       if (var1) {
                                          try {
                                             var20 = (System.currentTimeMillis() - var25.lastModified()) / 1000L;
                                          } catch (Throwable var4035) {
                                             var4106 = var4035;
                                             boolean var4114 = false;
                                             break label22326;
                                          }

                                          boolean var22;
                                          label22249: {
                                             label22248: {
                                                if (var20 >= 0L) {
                                                   if (var20 < 2L) {
                                                      break label22248;
                                                   }

                                                   if (var20 < 5L) {
                                                      try {
                                                         if (var25.getName().endsWith(".log")) {
                                                            break label22248;
                                                         }
                                                      } catch (Throwable var4057) {
                                                         var4106 = var4057;
                                                         boolean var4115 = false;
                                                         break label22326;
                                                      }
                                                   }
                                                }

                                                var22 = true;
                                                break label22249;
                                             }

                                             var22 = false;
                                          }

                                          try {
                                             com.uc.crashsdk.a.a.a(
                                                String.format(Locale.US, "file: %s, modify interval: %d s, safe upload: %s", var25.getName(), var20, var22)
                                             );
                                          } catch (Throwable var4034) {
                                             var4106 = var4034;
                                             boolean var4116 = false;
                                             break label22326;
                                          }

                                          if (!var22) {
                                             var6++;
                                             break label22303;
                                          }
                                       }

                                       label22307: {
                                          label22227: {
                                             label22308: {
                                                label22225: {
                                                   String var26;
                                                   String var29;
                                                   Locale var4098;
                                                   try {
                                                      if (!com.uc.crashsdk.g.k()) {
                                                         break label22308;
                                                      }

                                                      var4077 = var25.getName();
                                                      Matcher var28 = Pattern.compile("([^_]+)_([^_]+)_([^_]+)\\.crashsdk").matcher((CharSequence)var4077);
                                                      if (!var28.matches()) {
                                                         break label22308;
                                                      }

                                                      var26 = var28.group(1);
                                                      var4077 = var28.group(2);
                                                      var29 = var28.group(3);
                                                      var4098 = Locale.US;
                                                   } finally {
                                                      break label22225;
                                                   }

                                                   label22217:
                                                   try {
                                                      var26 = String.format(var4098, "%s%s_%s_%s.%s", j((String)var4077), n(), Q(), var26, var29);
                                                      StringBuilder var4099 = new StringBuilder();
                                                      var4099.append(com.uc.crashsdk.g.V());
                                                      var4099.append(var26);
                                                      var4077 = new File(var4099.toString());
                                                      StringBuilder var4093 = new StringBuilder("File ");
                                                      var4093.append(var25.getPath());
                                                      var4093.append(" matches, rename to ");
                                                      var4093.append(var4077.getPath());
                                                      com.uc.crashsdk.a.a.a("crashsdk", var4093.toString());
                                                      var25.renameTo((File)var4077);
                                                      break label22227;
                                                   } finally {
                                                      break label22217;
                                                   }
                                                }

                                                try {
                                                   com.uc.crashsdk.a.g.a((Throwable)var4077);
                                                } catch (Throwable var4033) {
                                                   var4106 = var4033;
                                                   boolean var4117 = false;
                                                   break label22326;
                                                }

                                                var4077 = var25;
                                                break label22307;
                                             }

                                             var4077 = var25;
                                          }

                                          var4068 = var8;
                                          if (var4077 != var25) {
                                             var4068 = var8 + 1;
                                          }

                                          var8 = var4068;
                                       }

                                       boolean[] var4094;
                                       String var4100;
                                       try {
                                          var4100 = var4077.getPath();
                                          var4094 = n(var4100);
                                          var4089 = b(var4100, var4094[0], var4094[1]);
                                       } catch (Throwable var4032) {
                                          var4106 = var4032;
                                          boolean var4118 = false;
                                          break label22326;
                                       }

                                       var4068 = var5;
                                       int var12 = var7;
                                       if (var4100 != var4089) {
                                          var12 = var7;
                                          if (var4094[0]) {
                                             var12 = var7 + 1;
                                          }

                                          var4068 = var5;
                                          if (var4094[1]) {
                                             var4068 = var5 + 1;
                                          }

                                          try {
                                             var4077 = new File(var4089);
                                          } catch (Throwable var4031) {
                                             var4106 = var4031;
                                             boolean var4119 = false;
                                             break label22326;
                                          }
                                       }

                                       try {
                                          var4095 = com.uc.crashsdk.d.a((File)var4077);
                                       } catch (Throwable var4030) {
                                          var4106 = var4030;
                                          boolean var4120 = false;
                                          break label22326;
                                       }

                                       if (var4095 == null) {
                                          var25 = null;
                                       } else {
                                          var25 = var4095;
                                          label22205:
                                          if (var4077 != var4095) {
                                             var25 = var4095;

                                             try {
                                                if (var4077.getName().equals(var4095.getName())) {
                                                   break label22205;
                                                }
                                             } catch (Throwable var4053) {
                                                var4106 = var4053;
                                                boolean var4121 = false;
                                                break label22326;
                                             }

                                             var25 = var4095;

                                             try {
                                                if (!var4077.exists()) {
                                                   break label22205;
                                                }

                                                var4077.delete();
                                             } catch (Throwable var4052) {
                                                var4106 = var4052;
                                                boolean var4122 = false;
                                                break label22326;
                                             }

                                             var25 = var4095;
                                          }
                                       }

                                       if (var25 == null) {
                                          try {
                                             StringBuilder var4091 = new StringBuilder("onBeforeUploadLog return null, skip upload: ");
                                             var4091.append(var4077.getAbsolutePath());
                                             com.uc.crashsdk.a.a.b(var4091.toString());
                                          } catch (Throwable var4029) {
                                             var4106 = var4029;
                                             boolean var4145 = false;
                                             break label22326;
                                          }
                                       } else {
                                          try {
                                             var5 = com.uc.crashsdk.g.z();
                                          } catch (Throwable var4028) {
                                             var4106 = var4028;
                                             boolean var4123 = false;
                                             break label22326;
                                          }

                                          label22313: {
                                             if (var5 > 0) {
                                                try {
                                                   if (var25.length() >= (long)var5) {
                                                      break label22313;
                                                   }
                                                } catch (Throwable var4051) {
                                                   var4106 = var4051;
                                                   boolean var4124 = false;
                                                   break label22326;
                                                }
                                             }

                                             try {
                                                var4096 = new e.d((byte)0);
                                                var4096.b = 0L;
                                                var4096.a = System.currentTimeMillis();
                                                var23 = U();
                                                File var4101 = new File(var23);
                                                if (var4101.exists()) {
                                                   com.uc.crashsdk.a.e var4102 = new com.uc.crashsdk.a.e(451, new Object[]{var23, var4096});
                                                   a(var23, var4102);
                                                }
                                             } catch (Throwable var4050) {
                                                var4106 = var4050;
                                                boolean var4125 = false;
                                                break label22326;
                                             }

                                             try {
                                                var20 = com.uc.crashsdk.g.A();
                                                var7 = com.uc.crashsdk.g.B();
                                                var5 = com.uc.crashsdk.g.C();
                                             } catch (Throwable var4026) {
                                                var4106 = var4026;
                                                boolean var4126 = false;
                                                break label22326;
                                             }

                                             label22174: {
                                                label22314: {
                                                   if (var20 >= 0L) {
                                                      try {
                                                         if (var4096.b + var25.length() > var20) {
                                                            var4096.e = true;
                                                            StringBuilder var4082 = new StringBuilder("Reach max upload bytes: ");
                                                            var4082.append(var20);
                                                            var23 = var4082.toString();
                                                            break label22314;
                                                         }
                                                      } catch (Throwable var4049) {
                                                         var4106 = var4049;
                                                         boolean var4127 = false;
                                                         break label22326;
                                                      }
                                                   }

                                                   label22315: {
                                                      try {
                                                         if (com.uc.crashsdk.g.f()) {
                                                            break label22174;
                                                         }

                                                         if (!b(var25)) {
                                                            break label22315;
                                                         }
                                                      } catch (Throwable var4048) {
                                                         var4106 = var4048;
                                                         boolean var4128 = false;
                                                         break label22326;
                                                      }

                                                      if (var7 < 0) {
                                                         break label22174;
                                                      }

                                                      try {
                                                         if (var4096.c < var7) {
                                                            break label22174;
                                                         }

                                                         var4096.g = true;
                                                         StringBuilder var4079 = new StringBuilder("Reach max upload builtin log count: ");
                                                         var4079.append(var7);
                                                         var23 = var4079.toString();
                                                         break label22314;
                                                      } catch (Throwable var4047) {
                                                         var4106 = var4047;
                                                         boolean var4129 = false;
                                                         break label22326;
                                                      }
                                                   }

                                                   if (var5 < 0) {
                                                      break label22174;
                                                   }

                                                   try {
                                                      if (var4096.d < var5) {
                                                         break label22174;
                                                      }

                                                      var4096.f = true;
                                                      StringBuilder var4081 = new StringBuilder("Reach max upload custom log count: ");
                                                      var4081.append(var5);
                                                      var23 = var4081.toString();
                                                   } catch (Throwable var4046) {
                                                      var4106 = var4046;
                                                      boolean var4130 = false;
                                                      break label22326;
                                                   }
                                                }

                                                try {
                                                   com.uc.crashsdk.a.a.b(var23);
                                                } catch (Throwable var4025) {
                                                   var4106 = var4025;
                                                   boolean var4131 = false;
                                                   break label22326;
                                                }
                                             }

                                             label22316: {
                                                try {
                                                   if (var4096.e) {
                                                      break label22316;
                                                   }
                                                } catch (Throwable var4045) {
                                                   var4106 = var4045;
                                                   boolean var4132 = false;
                                                   break label22326;
                                                }

                                                label22317: {
                                                   try {
                                                      if (var4096.g) {
                                                         break label22317;
                                                      }
                                                   } catch (Throwable var4044) {
                                                      var4106 = var4044;
                                                      boolean var4133 = false;
                                                      break label22326;
                                                   }

                                                   label22318: {
                                                      try {
                                                         if (var4096.f) {
                                                            break label22318;
                                                         }
                                                      } catch (Throwable var4043) {
                                                         var4106 = var4043;
                                                         boolean var4134 = false;
                                                         break label22326;
                                                      }

                                                      label22130: {
                                                         label22129: {
                                                            try {
                                                               var23 = var25.getName();
                                                               if (var23.startsWith(P())) {
                                                                  var23 = var23.split("_", 10);
                                                                  if (((Object[])var23).length == 9) {
                                                                     break label22129;
                                                                  }
                                                               }
                                                            } catch (Throwable var4042) {
                                                               var4106 = var4042;
                                                               boolean var4135 = false;
                                                               break label22326;
                                                            }

                                                            var23 = null;
                                                            break label22130;
                                                         }

                                                         var23 = ((Object[])var23)[1];
                                                      }

                                                      label22120: {
                                                         label22119: {
                                                            if (var23 != null) {
                                                               try {
                                                                  if (var23.equals(com.uc.crashsdk.g.R())) {
                                                                     break label22119;
                                                                  }
                                                               } catch (Throwable var4041) {
                                                                  var4106 = var4041;
                                                                  boolean var4136 = false;
                                                                  break label22326;
                                                               }
                                                            }

                                                            var4071 = false;
                                                            break label22120;
                                                         }

                                                         var4071 = true;
                                                      }

                                                      label22112: {
                                                         label22319: {
                                                            try {
                                                               if (!com.uc.crashsdk.a.c.a(var25, var25.getName(), var0)) {
                                                                  break label22319;
                                                               }

                                                               StringBuilder var4086 = new StringBuilder("Uploaded log: ");
                                                               var4086.append(var25.getName());
                                                               com.uc.crashsdk.a.a.a("crashsdk", var4086.toString(), null);
                                                            } catch (Throwable var4040) {
                                                               var4106 = var4040;
                                                               boolean var4137 = false;
                                                               break label22326;
                                                            }

                                                            if (var4071) {
                                                               try {
                                                                  com.uc.crashsdk.f.a(13);
                                                               } catch (Throwable var4024) {
                                                                  var4106 = var4024;
                                                                  boolean var4138 = false;
                                                                  break label22326;
                                                               }
                                                            }

                                                            label22104: {
                                                               try {
                                                                  var4096.b = var4096.b + var25.length();
                                                                  if (b(var25)) {
                                                                     var4096.c++;
                                                                     break label22104;
                                                                  }
                                                               } catch (Throwable var4039) {
                                                                  var4106 = var4039;
                                                                  boolean var4139 = false;
                                                                  break label22326;
                                                               }

                                                               try {
                                                                  var4096.d++;
                                                               } catch (Throwable var4023) {
                                                                  var4106 = var4023;
                                                                  boolean var4140 = false;
                                                                  break label22326;
                                                               }
                                                            }

                                                            try {
                                                               var4100 = U();
                                                               com.uc.crashsdk.a.e var4087 = new com.uc.crashsdk.a.e(452, new Object[]{var4100, var4096});
                                                               a(var4100, var4087);
                                                               var25.delete();
                                                            } catch (Throwable var4022) {
                                                               var4106 = var4022;
                                                               boolean var4141 = false;
                                                               break label22326;
                                                            }

                                                            var7 = 0;
                                                            break label22112;
                                                         }

                                                         var7 = var17 + 1;
                                                         if (var4071) {
                                                            try {
                                                               com.uc.crashsdk.f.a(14);
                                                            } catch (Throwable var4021) {
                                                               var4106 = var4021;
                                                               boolean var4142 = false;
                                                               break label22326;
                                                            }
                                                         }
                                                      }

                                                      if (var7 >= 3) {
                                                         try {
                                                            com.uc.crashsdk.a.a.a("crashsdk", "Upload failed 3 times continuously, abort upload!", null);
                                                         } catch (Throwable var4020) {
                                                            var4106 = var4020;
                                                            boolean var4143 = false;
                                                            break label22326;
                                                         }

                                                         var5 = var4068;
                                                         var7 = var12;
                                                         break;
                                                      }

                                                      var6 = var6;
                                                      var4072 = var11;
                                                      var17 = var7;
                                                      var7 = var12;
                                                      break label22264;
                                                   }

                                                   var14 = true;
                                                   var7 = var12;
                                                   var4072 = var11;
                                                   var6 = var6;
                                                   break label22264;
                                                }

                                                var3 = true;
                                                var7 = var12;
                                                var4072 = var11;
                                                var6 = var6;
                                                break label22264;
                                             }

                                             var4072 = true;
                                             var7 = var12;
                                             var6 = var6;
                                             break label22264;
                                          }

                                          var13++;

                                          try {
                                             com.uc.crashsdk.a.g.a(var25);
                                          } catch (Throwable var4027) {
                                             var4106 = var4027;
                                             boolean var4144 = false;
                                             break label22326;
                                          }
                                       }

                                       var7 = var12;
                                       var4072 = var11;
                                       var6 = var6;
                                       break label22264;
                                    }

                                    var9++;

                                    try {
                                       com.uc.crashsdk.a.g.a(var25);
                                    } catch (Throwable var4038) {
                                       var4106 = var4038;
                                       boolean var4147 = false;
                                       break label22326;
                                    }
                                 }

                                 var4068 = var5;
                                 var4072 = var11;
                              }

                              var16++;
                              var11 = var4072;
                              var5 = var4068;
                           }

                           if (var9 > 0) {
                              try {
                                 com.uc.crashsdk.f.a(200, var9);
                              } catch (Throwable var4019) {
                                 var4106 = var4019;
                                 boolean var4148 = false;
                                 break label22326;
                              }
                           }

                           if (var10 > 0) {
                              try {
                                 com.uc.crashsdk.f.a(15, var10);
                              } catch (Throwable var4018) {
                                 var4106 = var4018;
                                 boolean var4149 = false;
                                 break label22326;
                              }
                           }

                           if (var13 > 0) {
                              try {
                                 com.uc.crashsdk.f.a(17, var13);
                              } catch (Throwable var4017) {
                                 var4106 = var4017;
                                 boolean var4150 = false;
                                 break label22326;
                              }
                           }

                           if (var11) {
                              try {
                                 com.uc.crashsdk.f.a(19);
                              } catch (Throwable var4016) {
                                 var4106 = var4016;
                                 boolean var4151 = false;
                                 break label22326;
                              }
                           }

                           if (var3) {
                              try {
                                 com.uc.crashsdk.f.a(20);
                              } catch (Throwable var4015) {
                                 var4106 = var4015;
                                 boolean var4152 = false;
                                 break label22326;
                              }
                           }

                           if (var14) {
                              try {
                                 com.uc.crashsdk.f.a(21);
                              } catch (Throwable var4014) {
                                 var4106 = var4014;
                                 boolean var4153 = false;
                                 break label22326;
                              }
                           }

                           if (var11 || var3 || var14) {
                              try {
                                 com.uc.crashsdk.f.a(18);
                              } catch (Throwable var4013) {
                                 var4106 = var4013;
                                 boolean var4154 = false;
                                 break label22326;
                              }
                           }

                           if (var7 > 0) {
                              try {
                                 com.uc.crashsdk.f.a(24, var7);
                              } catch (Throwable var4012) {
                                 var4106 = var4012;
                                 boolean var4155 = false;
                                 break label22326;
                              }
                           }

                           if (var5 > 0) {
                              try {
                                 com.uc.crashsdk.f.a(201, var5);
                              } catch (Throwable var4011) {
                                 var4106 = var4011;
                                 boolean var4156 = false;
                                 break label22326;
                              }
                           }

                           if (var8 > 0) {
                              try {
                                 com.uc.crashsdk.f.a(25, var8);
                              } catch (Throwable var4010) {
                                 var4106 = var4010;
                                 boolean var4157 = false;
                                 break label22326;
                              }
                           }

                           if (var6 <= 0) {
                              break label22298;
                           }

                           label22015:
                           try {
                              com.uc.crashsdk.f.a(26, var6);
                           } catch (Throwable var4009) {
                              var4106 = var4009;
                              boolean var4158 = false;
                              break label22015;
                           }
                        }
                     }
                     break label22298;
                  }

                  Throwable var4065 = var4106;
                  boolean var534 = false /* VF: Semaphore variable */;

                  try {
                     var534 = true;
                     com.uc.crashsdk.a.g.a(var4065);
                     var534 = false;
                  } finally {
                     if (var534) {
                        if (var2) {
                           try {
                              o.open();
                           } catch (Throwable var4002) {
                              var4106 = var4002;
                              boolean var4159 = false;
                              break label22293;
                           }
                        }

                        try {
                           ;
                        } catch (Throwable var4001) {
                           var4106 = var4001;
                           boolean var4160 = false;
                           break label22293;
                        }
                     }
                  }

                  if (!var2) {
                     break label22292;
                  }

                  try {
                     var4066 = o;
                     break label22297;
                  } catch (Throwable var4005) {
                     var4106 = var4005;
                     boolean var4161 = false;
                     break label22293;
                  }
               }

               if (!var2) {
                  break label22292;
               }

               try {
                  var4066 = o;
               } catch (Throwable var4006) {
                  var4106 = var4006;
                  boolean var4162 = false;
                  break label22293;
               }
            }

            try {
               var4066.open();
            } catch (Throwable var4004) {
               var4106 = var4004;
               boolean var4163 = false;
               break label22293;
            }
         }

         label21996:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var4003) {
            var4106 = var4003;
            boolean var4164 = false;
            break label21996;
         }
      }

      while (true) {
         Throwable var4067 = var4106;

         try {
            // $VF: monitorexit
            throw var4067;
         } catch (Throwable var4000) {
            var4106 = var4000;
            boolean var4165 = false;
            continue;
         }
      }
   }

   private static void a(Throwable var0) {
      try {
         com.uc.crashsdk.a.a.d("DEBUG", a(var0.getStackTrace(), null).toString());
      } finally {
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(Throwable var0, OutputStream var1) {
      if (var1 != null) {
         label19:
         try {
            var1.write("[DEBUG] CrashHandler occurred new exception:\n".getBytes("UTF-8"));
            PrintStream var2 = new PrintStream(var1);
            var0.printStackTrace(var2);
            var1.write("\n\n".getBytes("UTF-8"));
         } catch (Throwable var4) {
            com.uc.crashsdk.a.g.a(var4);
            break label19;
         }
      }

      com.uc.crashsdk.a.g.a(var0);
   }

   private static void a(Calendar var0) {
      if (com.uc.crashsdk.g.Q()) {
         long var1 = var0.getTimeInMillis();
         var0.add(5, 1);
         var0.set(11, 0);
         var0.set(12, 0);
         var0.set(13, 0);
         long var3 = var0.getTimeInMillis();
         long var5 = var3 - var1;
         var1 = 3600000L;
         if (var5 <= 3600000L) {
            var1 = 1000L + var5;
         }

         com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(415, new Object[]{var3}), var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(boolean var0) {
      Throwable var10000;
      label1279: {
         try {
            if (!com.uc.crashsdk.b.y()) {
               return;
            }
         } catch (Throwable var166) {
            var10000 = var166;
            boolean var10001 = false;
            break label1279;
         }

         File[] var176;
         try {
            File var9 = new File(com.uc.crashsdk.g.V());
            var176 = var9.listFiles();
         } catch (Throwable var165) {
            var10000 = var165;
            boolean var180 = false;
            break label1279;
         }

         if (var176 == null) {
            return;
         }

         int var4;
         int var7;
         try {
            var7 = com.uc.crashsdk.g.l();
            var4 = com.uc.crashsdk.g.m();
            if (var176.length < Math.min(var7, var4)) {
               return;
            }
         } catch (Throwable var167) {
            var10000 = var167;
            boolean var181 = false;
            break label1279;
         }

         int var5;
         try {
            var5 = var176.length;
         } catch (Throwable var164) {
            var10000 = var164;
            boolean var182 = false;
            break label1279;
         }

         int var6 = 0;
         int var1 = 0;
         int var3 = 0;
         int var2 = 0;

         label1258:
         while (true) {
            if (var1 >= var5) {
               if (var0 && var3 >= var7) {
                  var1 = var3 - var7 + 1;
               } else {
                  var1 = 0;
               }

               if (!var0 && var2 >= var4) {
                  var2 = var2 - var4 + 1;
               } else {
                  var2 = 0;
               }

               if (var1 == 0 && var2 == 0) {
                  return;
               }

               int var8;
               try {
                  e.b var10 = new e.b((byte)0);
                  Arrays.sort(var176, var10);
                  var8 = var176.length;
               } catch (Throwable var162) {
                  var10000 = var162;
                  boolean var184 = false;
                  break;
               }

               var5 = var1;
               var4 = var2;
               var3 = var6;

               while (var3 < var8) {
                  File var178 = var176[var3];

                  try {
                     var0 = b(var178);
                  } catch (Throwable var161) {
                     var10000 = var161;
                     boolean var185 = false;
                     break label1258;
                  }

                  if (var0 && var5 > 0) {
                     try {
                        StringBuilder var179 = new StringBuilder("Delete oldest crash log: ");
                        var179.append(var178.getPath());
                        com.uc.crashsdk.a.a.a("crashsdk", var179.toString());
                        var178.delete();
                     } catch (Throwable var160) {
                        var10000 = var160;
                        boolean var187 = false;
                        break label1258;
                     }

                     var6 = var5 - 1;
                     var7 = var4;
                  } else {
                     var6 = var5;
                     var7 = var4;
                     if (!var0) {
                        var6 = var5;
                        var7 = var4;
                        if (var4 > 0) {
                           try {
                              StringBuilder var11 = new StringBuilder("Delete oldest custom log: ");
                              var11.append(var178.getPath());
                              com.uc.crashsdk.a.a.a("crashsdk", var11.toString());
                              var178.delete();
                           } catch (Throwable var159) {
                              var10000 = var159;
                              boolean var186 = false;
                              break label1258;
                           }

                           var7 = var4 - 1;
                           var6 = var5;
                        }
                     }
                  }

                  if (var6 == 0 && var7 == 0) {
                     break;
                  }

                  var3++;
                  var5 = var6;
                  var4 = var7;
               }

               try {
                  com.uc.crashsdk.f.a(16, var1 + var2);
               } catch (Throwable var158) {
                  var10000 = var158;
                  boolean var188 = false;
                  break;
               }

               if (var1 > 0) {
                  try {
                     com.uc.crashsdk.f.a(22, var1);
                  } catch (Throwable var157) {
                     var10000 = var157;
                     boolean var189 = false;
                     break;
                  }
               }

               if (var2 > 0) {
                  try {
                     com.uc.crashsdk.f.a(23, var2);
                  } catch (Throwable var156) {
                     var10000 = var156;
                     boolean var190 = false;
                     break;
                  }
               }

               return;
            }

            label1255: {
               label1254: {
                  try {
                     if (b(var176[var1])) {
                        break label1254;
                     }
                  } catch (Throwable var163) {
                     var10000 = var163;
                     boolean var183 = false;
                     break;
                  }

                  var2++;
                  break label1255;
               }

               var3++;
            }

            var1++;
         }
      }

      Throwable var177 = var10000;
      com.uc.crashsdk.a.g.a(var177);
   }

   public static boolean a() {
      if (f == 0L) {
         f = 2L;
         if (h(com.uc.crashsdk.b.b("logs")) == 1L) {
            f = 1L;
         }
      }

      return f == 1L;
   }

   public static boolean a(ParcelFileDescriptor var0) {
      if (af) {
         com.uc.crashsdk.a.a.d("crashsdk", "Can not call setHostFd and getHostFd in the same process!");
         return false;
      } else if (!com.uc.crashsdk.b.d) {
         com.uc.crashsdk.a.a.d("crashsdk", "Crash so is not loaded!");
         return false;
      } else {
         if (ae != null) {
            com.uc.crashsdk.a.a.c("crashsdk", "Has already set host fd!");
         }

         ae = var0;
         int var1 = var0.getFd();
         int var2 = (int)JNIBridge.nativeCmd(13, (long)var1, null, null);
         boolean var3;
         if (var2 != -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         ag = var3;
         return var1 == -1 || var2 != -1;
      }
   }

   private static boolean a(
      String param0,
      long param1,
      StringBuffer param3,
      String param4,
      long param5,
      ArrayList<String> param7,
      ArrayList<String> param8,
      ArrayList<String> param9,
      String param10
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: lload 1
      // 001: lconst_0
      // 002: lcmp
      // 003: istore 11
      // 005: iload 11
      // 007: ifne 023
      // 00a: new java/io/FileOutputStream
      // 00d: astore 12
      // 00f: aload 12
      // 011: aload 0
      // 012: invokespecial java/io/FileOutputStream.<init> (Ljava/lang/String;)V
      // 015: goto 026
      // 018: astore 14
      // 01a: aconst_null
      // 01b: astore 12
      // 01d: aconst_null
      // 01e: astore 13
      // 020: goto 066
      // 023: aconst_null
      // 024: astore 12
      // 026: new com/uc/crashsdk/e$a
      // 029: astore 13
      // 02b: aload 13
      // 02d: lload 1
      // 02e: aload 12
      // 030: invokespecial com/uc/crashsdk/e$a.<init> (JLjava/io/OutputStream;)V
      // 033: getstatic com/uc/crashsdk/e.s Ljava/util/ArrayList;
      // 036: astore 14
      // 038: aload 14
      // 03a: monitorenter
      // 03b: aload 0
      // 03c: putstatic com/uc/crashsdk/e.u Ljava/lang/String;
      // 03f: getstatic com/uc/crashsdk/b.d Z
      // 042: ifeq 04e
      // 045: bipush 126
      // 047: getstatic com/uc/crashsdk/e.u Ljava/lang/String;
      // 04a: invokestatic com/uc/crashsdk/JNIBridge.set (ILjava/lang/String;)J
      // 04d: pop2
      // 04e: aload 14
      // 050: monitorexit
      // 051: goto 06b
      // 054: astore 15
      // 056: aload 14
      // 058: monitorexit
      // 059: aload 15
      // 05b: athrow
      // 05c: astore 14
      // 05e: goto 066
      // 061: astore 14
      // 063: aconst_null
      // 064: astore 13
      // 066: aload 14
      // 068: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 06b: aload 13
      // 06d: ifnonnull 07c
      // 070: aload 13
      // 072: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 075: aload 12
      // 077: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 07a: bipush 0
      // 07b: ireturn
      // 07c: lload 5
      // 07e: lconst_1
      // 07f: land
      // 080: lconst_0
      // 081: lcmp
      // 082: ifeq 094
      // 085: aload 13
      // 087: aload 0
      // 088: aload 4
      // 08a: invokestatic com/uc/crashsdk/e.b (Ljava/io/OutputStream;Ljava/lang/String;Ljava/lang/String;)V
      // 08d: goto 094
      // 090: astore 0
      // 091: goto 1fd
      // 094: aload 13
      // 096: aload 3
      // 097: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
      // 09a: invokevirtual java/lang/String.getBytes ()[B
      // 09d: invokevirtual com/uc/crashsdk/e$a.write ([B)V
      // 0a0: aload 13
      // 0a2: ldc_w "\n"
      // 0a5: ldc_w "UTF-8"
      // 0a8: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 0ab: invokevirtual com/uc/crashsdk/e$a.write ([B)V
      // 0ae: aload 13
      // 0b0: invokevirtual com/uc/crashsdk/e$a.flush ()V
      // 0b3: goto 0bd
      // 0b6: astore 0
      // 0b7: aload 0
      // 0b8: aload 13
      // 0ba: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 0bd: aload 13
      // 0bf: invokestatic com/uc/crashsdk/e.a (Ljava/io/OutputStream;)V
      // 0c2: lload 5
      // 0c4: ldc2_w 4
      // 0c7: land
      // 0c8: lconst_0
      // 0c9: lcmp
      // 0ca: ifeq 0df
      // 0cd: aload 13
      // 0cf: invokestatic com/uc/crashsdk/e.b (Ljava/io/OutputStream;)V
      // 0d2: aload 13
      // 0d4: invokevirtual com/uc/crashsdk/e$a.flush ()V
      // 0d7: goto 0df
      // 0da: astore 0
      // 0db: aload 0
      // 0dc: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 0df: aload 7
      // 0e1: ifnull 0f6
      // 0e4: aload 7
      // 0e6: invokevirtual java/util/ArrayList.size ()I
      // 0e9: ifle 0f6
      // 0ec: aload 13
      // 0ee: ldc_w "UTF-8"
      // 0f1: aload 7
      // 0f3: invokestatic com/uc/crashsdk/a.a (Ljava/io/OutputStream;Ljava/lang/String;Ljava/util/ArrayList;)V
      // 0f6: aload 8
      // 0f8: ifnull 110
      // 0fb: aload 8
      // 0fd: invokevirtual java/util/ArrayList.size ()I
      // 100: ifle 110
      // 103: aload 13
      // 105: ldc_w "UTF-8"
      // 108: ldc_w "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n"
      // 10b: aload 8
      // 10d: invokestatic com/uc/crashsdk/a.a (Ljava/io/OutputStream;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V
      // 110: aload 9
      // 112: ifnull 12a
      // 115: aload 9
      // 117: invokevirtual java/util/ArrayList.size ()I
      // 11a: ifle 12a
      // 11d: aload 13
      // 11f: ldc_w "UTF-8"
      // 122: ldc_w "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n"
      // 125: aload 9
      // 127: invokestatic com/uc/crashsdk/a.b (Ljava/io/OutputStream;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V
      // 12a: aload 10
      // 12c: ifnull 179
      // 12f: aload 13
      // 131: invokevirtual com/uc/crashsdk/e$a.flush ()V
      // 134: goto 13e
      // 137: astore 0
      // 138: aload 0
      // 139: aload 13
      // 13b: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 13e: aload 13
      // 140: ldc_w "threads dump:\n"
      // 143: ldc_w "UTF-8"
      // 146: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 149: invokevirtual com/uc/crashsdk/e$a.write ([B)V
      // 14c: goto 156
      // 14f: astore 0
      // 150: aload 0
      // 151: aload 13
      // 153: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 156: bipush 0
      // 157: putstatic com/uc/crashsdk/e.h Z
      // 15a: aload 10
      // 15c: putstatic com/uc/crashsdk/e.w Ljava/lang/String;
      // 15f: aload 13
      // 161: aload 10
      // 163: lload 1
      // 164: invokestatic com/uc/crashsdk/e.a (Lcom/uc/crashsdk/e$a;Ljava/lang/String;J)V
      // 167: goto 171
      // 16a: astore 0
      // 16b: aload 0
      // 16c: aload 13
      // 16e: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 171: aconst_null
      // 172: putstatic com/uc/crashsdk/e.w Ljava/lang/String;
      // 175: bipush 1
      // 176: putstatic com/uc/crashsdk/e.h Z
      // 179: lload 5
      // 17b: ldc2_w 8
      // 17e: land
      // 17f: lconst_0
      // 180: lcmp
      // 181: ifeq 1cb
      // 184: iload 11
      // 186: ifne 1cb
      // 189: aload 13
      // 18b: invokevirtual com/uc/crashsdk/e$a.flush ()V
      // 18e: goto 198
      // 191: astore 0
      // 192: aload 0
      // 193: aload 13
      // 195: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 198: aload 13
      // 19a: ldc_w "all threads dump:\n"
      // 19d: ldc_w "UTF-8"
      // 1a0: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 1a3: invokevirtual com/uc/crashsdk/e$a.write ([B)V
      // 1a6: goto 1b0
      // 1a9: astore 0
      // 1aa: aload 0
      // 1ab: aload 13
      // 1ad: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 1b0: bipush 1
      // 1b1: putstatic com/uc/crashsdk/e.v Z
      // 1b4: aload 13
      // 1b6: ldc_w "all"
      // 1b9: lconst_0
      // 1ba: invokestatic com/uc/crashsdk/e.a (Lcom/uc/crashsdk/e$a;Ljava/lang/String;J)V
      // 1bd: goto 1c7
      // 1c0: astore 0
      // 1c1: aload 0
      // 1c2: aload 13
      // 1c4: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 1c7: bipush 0
      // 1c8: putstatic com/uc/crashsdk/e.v Z
      // 1cb: lload 5
      // 1cd: ldc2_w 16
      // 1d0: land
      // 1d1: lconst_0
      // 1d2: lcmp
      // 1d3: ifeq 1db
      // 1d6: aload 13
      // 1d8: invokestatic com/uc/crashsdk/e.f (Ljava/io/OutputStream;)V
      // 1db: lload 5
      // 1dd: ldc2_w 2
      // 1e0: land
      // 1e1: lconst_0
      // 1e2: lcmp
      // 1e3: ifeq 1f0
      // 1e6: aload 13
      // 1e8: invokevirtual com/uc/crashsdk/e$a.a ()V
      // 1eb: aload 13
      // 1ed: invokestatic com/uc/crashsdk/e.a (Lcom/uc/crashsdk/e$a;)V
      // 1f0: iload 11
      // 1f2: ifeq 203
      // 1f5: aload 13
      // 1f7: invokestatic com/uc/crashsdk/e.b (Lcom/uc/crashsdk/e$a;)V
      // 1fa: goto 203
      // 1fd: aload 0
      // 1fe: aload 13
      // 200: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 203: aload 13
      // 205: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 208: aload 12
      // 20a: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 20d: getstatic com/uc/crashsdk/e.s Ljava/util/ArrayList;
      // 210: astore 0
      // 211: aload 0
      // 212: monitorenter
      // 213: getstatic com/uc/crashsdk/e.t I
      // 216: bipush 1
      // 217: iadd
      // 218: putstatic com/uc/crashsdk/e.t I
      // 21b: getstatic com/uc/crashsdk/e.u Ljava/lang/String;
      // 21e: astore 3
      // 21f: aload 3
      // 220: ifnull 24a
      // 223: aload 0
      // 224: aload 3
      // 225: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 228: pop
      // 229: aload 0
      // 22a: invokevirtual java/util/ArrayList.size ()I
      // 22d: bipush 3
      // 22e: if_icmple 237
      // 231: aload 0
      // 232: bipush 0
      // 233: invokevirtual java/util/ArrayList.remove (I)Ljava/lang/Object;
      // 236: pop
      // 237: getstatic com/uc/crashsdk/b.d Z
      // 23a: ifeq 246
      // 23d: bipush 127
      // 23f: getstatic com/uc/crashsdk/e.u Ljava/lang/String;
      // 242: invokestatic com/uc/crashsdk/JNIBridge.set (ILjava/lang/String;)J
      // 245: pop2
      // 246: aconst_null
      // 247: putstatic com/uc/crashsdk/e.u Ljava/lang/String;
      // 24a: getstatic com/uc/crashsdk/b.d Z
      // 24d: ifeq 25a
      // 250: bipush 25
      // 252: getstatic com/uc/crashsdk/e.t I
      // 255: i2l
      // 256: invokestatic com/uc/crashsdk/JNIBridge.set (IJ)J
      // 259: pop2
      // 25a: aload 0
      // 25b: monitorexit
      // 25c: goto 269
      // 25f: astore 3
      // 260: aload 0
      // 261: monitorexit
      // 262: aload 3
      // 263: athrow
      // 264: astore 0
      // 265: aload 0
      // 266: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 269: bipush 1
      // 26a: ireturn
      // 26b: astore 0
      // 26c: aload 13
      // 26e: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 271: aload 12
      // 273: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 276: aload 0
      // 277: athrow
   }

   private static boolean a(String param0, com.uc.crashsdk.a.e param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/e.p Ljava/lang/Object;
      // 03: astore 8
      // 05: aload 8
      // 07: monitorenter
      // 08: new java/io/File
      // 0b: astore 6
      // 0d: aload 6
      // 0f: aload 0
      // 10: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 13: aload 6
      // 15: invokevirtual java/io/File.exists ()Z
      // 18: istore 2
      // 19: iload 2
      // 1a: ifne 2b
      // 1d: aload 6
      // 1f: invokevirtual java/io/File.createNewFile ()Z
      // 22: pop
      // 23: goto 2b
      // 26: astore 0
      // 27: aload 0
      // 28: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 2b: aconst_null
      // 2c: astore 5
      // 2e: aconst_null
      // 2f: astore 7
      // 31: bipush 0
      // 32: istore 2
      // 33: bipush 0
      // 34: istore 4
      // 36: new java/io/RandomAccessFile
      // 39: astore 0
      // 3a: aload 0
      // 3b: aload 6
      // 3d: ldc_w "rw"
      // 40: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 43: aload 0
      // 44: invokevirtual java/io/RandomAccessFile.getChannel ()Ljava/nio/channels/FileChannel;
      // 47: astore 0
      // 48: goto 56
      // 4b: astore 0
      // 4c: goto ef
      // 4f: astore 0
      // 50: aload 0
      // 51: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 54: aconst_null
      // 55: astore 0
      // 56: aload 7
      // 58: astore 6
      // 5a: aload 0
      // 5b: ifnull 82
      // 5e: aload 0
      // 5f: astore 5
      // 61: aload 0
      // 62: invokevirtual java/nio/channels/FileChannel.lock ()Ljava/nio/channels/FileLock;
      // 65: astore 6
      // 67: goto 82
      // 6a: astore 6
      // 6c: iload 4
      // 6e: istore 2
      // 6f: aload 0
      // 70: astore 5
      // 72: aload 6
      // 74: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 77: aload 7
      // 79: astore 6
      // 7b: goto 82
      // 7e: astore 1
      // 7f: goto dd
      // 82: aload 1
      // 83: invokevirtual com/uc/crashsdk/a/e.a ()Z
      // 86: istore 3
      // 87: aload 0
      // 88: astore 1
      // 89: iload 3
      // 8a: istore 2
      // 8b: aload 6
      // 8d: ifnull ad
      // 90: aload 0
      // 91: astore 5
      // 93: aload 6
      // 95: invokevirtual java/nio/channels/FileLock.release ()V
      // 98: aload 0
      // 99: astore 1
      // 9a: iload 3
      // 9b: istore 2
      // 9c: goto ad
      // 9f: astore 1
      // a0: iload 3
      // a1: istore 2
      // a2: aload 0
      // a3: astore 5
      // a5: aload 1
      // a6: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // a9: iload 3
      // aa: istore 2
      // ab: aload 0
      // ac: astore 1
      // ad: aload 1
      // ae: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // b1: goto e9
      // b4: astore 1
      // b5: aload 6
      // b7: ifnull d2
      // ba: aload 0
      // bb: astore 5
      // bd: aload 6
      // bf: invokevirtual java/nio/channels/FileLock.release ()V
      // c2: goto d2
      // c5: astore 6
      // c7: iload 4
      // c9: istore 2
      // ca: aload 0
      // cb: astore 5
      // cd: aload 6
      // cf: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // d2: iload 4
      // d4: istore 2
      // d5: aload 0
      // d6: astore 5
      // d8: aload 1
      // d9: athrow
      // da: astore 1
      // db: aconst_null
      // dc: astore 0
      // dd: aload 0
      // de: astore 5
      // e0: aload 1
      // e1: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // e4: aload 0
      // e5: astore 1
      // e6: goto ad
      // e9: aload 8
      // eb: monitorexit
      // ec: iload 2
      // ed: ireturn
      // ee: astore 0
      // ef: aload 5
      // f1: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // f4: aload 0
      // f5: athrow
      // f6: astore 0
      // f7: aload 8
      // f9: monitorexit
      // fa: aload 0
      // fb: athrow
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean a(String var0, e.d var1) {
      var0 = com.uc.crashsdk.a.g.a(new File(var0), 64, false);
      if (var0 == null) {
         return false;
      } else {
         try {
            Matcher var7 = Pattern.compile("(\\d+)\\s+(\\d+)\\s+(\\d+)\\s+(\\d+)").matcher(var0);
            if (var7.find()) {
               long var2 = Long.parseLong(var7.group(1));
               if (System.currentTimeMillis() - var2 < 86400000L) {
                  var1.b = Long.parseLong(var7.group(2));
                  var1.c = Integer.parseInt(var7.group(3));
                  var1.d = Integer.parseInt(var7.group(4));
                  var1.a = var2;
               }
            }
         } catch (Throwable var5) {
            com.uc.crashsdk.a.g.a(var5);
            return true;
         }

         return true;
      }
   }

   static boolean a(String var0, String var1, boolean var2) {
      if (o(var1)) {
         com.uc.crashsdk.a.h.a(var0, var1, true, var2);
         com.uc.crashsdk.a.a.b(String.format(Locale.US, "Custom log '%s' has reach max count!", var1));
         return true;
      } else {
         return false;
      }
   }

   public static boolean a(
      StringBuffer param0, String param1, long param2, ArrayList<String> param4, ArrayList<String> param5, ArrayList<String> param6, String param7
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic com/uc/crashsdk/e.c Ljava/util/concurrent/atomic/AtomicBoolean;
      // 003: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 006: ifeq 023
      // 009: new java/lang/StringBuilder
      // 00c: dup
      // 00d: ldc_w "Processing java crash, skip generate custom log: "
      // 010: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 013: astore 0
      // 014: aload 0
      // 015: aload 1
      // 016: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 019: pop
      // 01a: aload 0
      // 01b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 01e: invokestatic com/uc/crashsdk/a/a.b (Ljava/lang/String;)V
      // 021: bipush 0
      // 022: ireturn
      // 023: getstatic com/uc/crashsdk/e.ag Z
      // 026: ifne 038
      // 029: invokestatic com/uc/crashsdk/b.L ()Z
      // 02c: ifeq 032
      // 02f: goto 038
      // 032: bipush 0
      // 033: istore 8
      // 035: goto 03b
      // 038: bipush 1
      // 039: istore 8
      // 03b: iload 8
      // 03d: ifne 051
      // 040: invokestatic com/uc/crashsdk/a/d.e ()Z
      // 043: ifne 051
      // 046: ldc_w "DEBUG"
      // 049: invokestatic com/uc/crashsdk/a/d.b ()Ljava/lang/String;
      // 04c: invokestatic com/uc/crashsdk/a/a.c (Ljava/lang/String;Ljava/lang/String;)V
      // 04f: bipush 0
      // 050: ireturn
      // 051: aload 1
      // 052: invokestatic com/uc/crashsdk/e.d (Ljava/lang/String;)Z
      // 055: ifne 075
      // 058: new java/lang/StringBuilder
      // 05b: dup
      // 05c: ldc_w "custom log sample miss: "
      // 05f: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 062: astore 0
      // 063: aload 0
      // 064: aload 1
      // 065: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 068: pop
      // 069: ldc_w "DEBUG"
      // 06c: aload 0
      // 06d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 070: invokestatic com/uc/crashsdk/a/a.d (Ljava/lang/String;Ljava/lang/String;)V
      // 073: bipush 0
      // 074: ireturn
      // 075: invokestatic com/uc/crashsdk/e.aa ()Z
      // 078: ifeq 095
      // 07b: new java/lang/StringBuilder
      // 07e: dup
      // 07f: ldc_w "Processing native crash, skip generate custom log: "
      // 082: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 085: astore 0
      // 086: aload 0
      // 087: aload 1
      // 088: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08b: pop
      // 08c: aload 0
      // 08d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 090: invokestatic com/uc/crashsdk/a/a.b (Ljava/lang/String;)V
      // 093: bipush 0
      // 094: ireturn
      // 095: aload 0
      // 096: ifnull 1bb
      // 099: aload 1
      // 09a: ifnonnull 0a0
      // 09d: goto 1bb
      // 0a0: new java/lang/StringBuilder
      // 0a3: dup
      // 0a4: invokespecial java/lang/StringBuilder.<init> ()V
      // 0a7: astore 13
      // 0a9: aload 13
      // 0ab: invokestatic com/uc/crashsdk/g.V ()Ljava/lang/String;
      // 0ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b1: pop
      // 0b2: aload 13
      // 0b4: aload 1
      // 0b5: invokestatic com/uc/crashsdk/e.k (Ljava/lang/String;)Ljava/lang/String;
      // 0b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bb: pop
      // 0bc: aload 13
      // 0be: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c1: astore 13
      // 0c3: lload 2
      // 0c4: ldc2_w 32
      // 0c7: land
      // 0c8: lconst_0
      // 0c9: lcmp
      // 0ca: ifeq 0d3
      // 0cd: bipush 1
      // 0ce: istore 9
      // 0d0: goto 0d6
      // 0d3: bipush 0
      // 0d4: istore 9
      // 0d6: iload 8
      // 0d8: ifeq 11b
      // 0db: getstatic com/uc/crashsdk/b.d Z
      // 0de: ifeq 0f1
      // 0e1: aload 13
      // 0e3: ldc_w "custom"
      // 0e6: aload 1
      // 0e7: iload 9
      // 0e9: invokestatic com/uc/crashsdk/JNIBridge.nativeClientCreateConnection (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)J
      // 0ec: lstore 10
      // 0ee: goto 0f4
      // 0f1: lconst_0
      // 0f2: lstore 10
      // 0f4: lload 10
      // 0f6: lconst_0
      // 0f7: lcmp
      // 0f8: ifne 118
      // 0fb: new java/lang/StringBuilder
      // 0fe: dup
      // 0ff: ldc_w "skip custom log: "
      // 102: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 105: astore 0
      // 106: aload 0
      // 107: aload 1
      // 108: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10b: pop
      // 10c: ldc_w "DEBUG"
      // 10f: aload 0
      // 110: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 113: invokestatic com/uc/crashsdk/a/a.d (Ljava/lang/String;Ljava/lang/String;)V
      // 116: bipush 0
      // 117: ireturn
      // 118: goto 133
      // 11b: invokestatic com/uc/crashsdk/e.h ()Ljava/lang/String;
      // 11e: aload 1
      // 11f: iload 9
      // 121: invokestatic com/uc/crashsdk/e.a (Ljava/lang/String;Ljava/lang/String;Z)Z
      // 124: ifeq 129
      // 127: bipush 0
      // 128: ireturn
      // 129: invokestatic com/uc/crashsdk/g.a ()V
      // 12c: bipush 0
      // 12d: invokestatic com/uc/crashsdk/e.a (Z)V
      // 130: lconst_0
      // 131: lstore 10
      // 133: getstatic com/uc/crashsdk/e.q Ljava/lang/Object;
      // 136: astore 14
      // 138: aload 14
      // 13a: monitorenter
      // 13b: aload 13
      // 13d: lload 10
      // 13f: aload 0
      // 140: aload 1
      // 141: lload 2
      // 142: aload 4
      // 144: aload 5
      // 146: aload 6
      // 148: aload 7
      // 14a: invokestatic com/uc/crashsdk/e.a (Ljava/lang/String;JLjava/lang/StringBuffer;Ljava/lang/String;JLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;)Z
      // 14d: istore 12
      // 14f: aload 14
      // 151: monitorexit
      // 152: iload 12
      // 154: ifeq 165
      // 157: iload 8
      // 159: ifne 165
      // 15c: invokestatic com/uc/crashsdk/e.h ()Ljava/lang/String;
      // 15f: aload 1
      // 160: iload 9
      // 162: invokestatic com/uc/crashsdk/e.b (Ljava/lang/String;Ljava/lang/String;Z)V
      // 165: lload 10
      // 167: lconst_0
      // 168: lcmp
      // 169: ifeq 171
      // 16c: lload 10
      // 16e: invokestatic com/uc/crashsdk/JNIBridge.nativeClientCloseConnection (J)V
      // 171: iload 12
      // 173: ifne 178
      // 176: bipush 0
      // 177: ireturn
      // 178: iload 8
      // 17a: ifne 182
      // 17d: aload 13
      // 17f: invokestatic com/uc/crashsdk/e.r (Ljava/lang/String;)V
      // 182: aload 13
      // 184: astore 0
      // 185: iload 8
      // 187: ifne 193
      // 18a: aload 13
      // 18c: invokestatic com/uc/crashsdk/e.m (Ljava/lang/String;)Ljava/lang/String;
      // 18f: invokestatic com/uc/crashsdk/e.a (Ljava/lang/String;)Ljava/lang/String;
      // 192: astore 0
      // 193: aload 0
      // 194: aload 1
      // 195: invokestatic com/uc/crashsdk/e.b (Ljava/lang/String;Ljava/lang/String;)V
      // 198: iload 9
      // 19a: ifeq 1b3
      // 19d: iload 8
      // 19f: ifne 1b3
      // 1a2: bipush 1
      // 1a3: bipush 0
      // 1a4: invokestatic com/uc/crashsdk/e.a (ZZ)Z
      // 1a7: pop
      // 1a8: goto 1b3
      // 1ab: astore 0
      // 1ac: aload 0
      // 1ad: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 1b0: goto 1b3
      // 1b3: bipush 1
      // 1b4: ireturn
      // 1b5: astore 0
      // 1b6: aload 14
      // 1b8: monitorexit
      // 1b9: aload 0
      // 1ba: athrow
      // 1bb: bipush 0
      // 1bc: ireturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(boolean var0, boolean var1) {
      if (!d) {
         if (com.uc.crashsdk.b.d) {
            JNIBridge.set(1, true);
         }

         d = true;
      }

      Throwable var10000;
      label145: {
         boolean var2;
         String var3;
         try {
            var3 = k();
            var2 = com.uc.crashsdk.a.g.a(var3);
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label145;
         }

         if (var2) {
            label133:
            try {
               com.uc.crashsdk.a.a.a("crashsdk", "CrashHandler url is empty!");
               return false;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var27 = false;
               break label133;
            }
         } else {
            label151: {
               try {
                  com.uc.crashsdk.a.e var4 = new com.uc.crashsdk.a.e(406, new Object[]{var3, var1, Boolean.valueOf((boolean)var0)});
                  if (!com.uc.crashsdk.a.f.a(var0, var4)) {
                     return true;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var28 = false;
                  break label151;
               }

               if (var0 != 0) {
                  try {
                     ConditionVariable var26 = o;
                     var26.close();
                     if (var26.block(3000L) ^ true) {
                        com.uc.crashsdk.a.a.a("crashsdk", "timeout to wait for uploading");
                        return false;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var29 = false;
                     break label151;
                  }
               }

               return true;
            }
         }
      }

      Throwable var25 = var10000;
      com.uc.crashsdk.a.g.a(var25);
      return false;
   }

   private static boolean aa() {
      return com.uc.crashsdk.b.d && JNIBridge.nativeIsCrashing();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void ab() {
      String var11 = com.uc.crashsdk.g.W();
      File[] var12 = new File(var11);
      if (var12.isDirectory()) {
         Throwable var10000;
         label641: {
            try {
               var12 = var12.listFiles();
            } catch (Throwable var102) {
               var10000 = var102;
               boolean var10001 = false;
               break label641;
            }

            if (var12 == null) {
               return;
            }

            try {
               if (var12.length <= 150) {
                  return;
               }
            } catch (Throwable var103) {
               var10000 = var103;
               boolean var110 = false;
               break label641;
            }

            int var2;
            try {
               e.b var13 = new e.b((byte)0);
               Arrays.sort(var12, var13);
               var2 = var12.length - 150;
            } catch (Throwable var101) {
               var10000 = var101;
               boolean var111 = false;
               break label641;
            }

            if (var2 < 0) {
               var2 = 0;
            }

            long var9;
            try {
               var9 = System.currentTimeMillis();
            } catch (Throwable var100) {
               var10000 = var100;
               boolean var112 = false;
               break label641;
            }

            int var3 = 0;
            int var0 = 0;
            int var4 = 0;

            int var5;
            while (true) {
               var5 = var0;

               try {
                  if (var3 >= var12.length) {
                     break;
                  }
               } catch (Throwable var98) {
                  var10000 = var98;
                  boolean var113 = false;
                  break label641;
               }

               File var108 = var12[var3];
               boolean var1;
               if (var3 < var2) {
                  var1 = 1;
               } else {
                  var1 = 0;
               }

               boolean var6 = (boolean)var1;
               if (!var1) {
                  long var7;
                  try {
                     var7 = var108.lastModified();
                  } catch (Throwable var97) {
                     var10000 = var97;
                     boolean var114 = false;
                     break label641;
                  }

                  var6 = (boolean)var1;
                  if (var9 - var7 >= 432000000L) {
                     var6 = true;
                  }
               }

               var5 = var0;
               if (!var6) {
                  break;
               }

               label611: {
                  try {
                     var108.delete();
                  } catch (Throwable var99) {
                     Throwable var109 = var99;
                     var1 = var4 + 1;

                     try {
                        com.uc.crashsdk.a.g.a(var109);
                        break label611;
                     } catch (Throwable var96) {
                        var10000 = var96;
                        boolean var115 = false;
                        break label641;
                     }
                  }

                  var0++;
                  var1 = 0;
               }

               var5 = var0;
               if (var1 >= 3) {
                  break;
               }

               var3++;
               var4 = var1;
            }

            label592:
            try {
               StringBuilder var107 = new StringBuilder("Removed ");
               var107.append(var5);
               var107.append(" logs in ");
               var107.append(var11);
               com.uc.crashsdk.a.a.a(var107.toString());
               return;
            } catch (Throwable var95) {
               var10000 = var95;
               boolean var116 = false;
               break label592;
            }
         }

         Throwable var105 = var10000;
         com.uc.crashsdk.a.g.a(var105);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static int b(OutputStream var0, String var1, int var2) {
      Object var14 = null;
      int var3 = 0;

      int var4;
      label825: {
         Throwable var133;
         label820: {
            Throwable var10000;
            label826: {
               boolean var11;
               try {
                  var12 = new File(var1);
                  var11 = var12.exists();
               } catch (Throwable var123) {
                  var10000 = var123;
                  boolean var10001 = false;
                  break label826;
               }

               int var6;
               label827: {
                  int var8;
                  DataInputStream var132;
                  if (var11) {
                     byte[] var15;
                     try {
                        var15 = R();
                     } catch (Throwable var122) {
                        var10000 = var122;
                        boolean var136 = false;
                        break label826;
                     }

                     if (var15 == null) {
                        try {
                           var0.write("(alloc buffer failed!)\n".getBytes("UTF-8"));
                        } catch (Throwable var117) {
                           var10000 = var117;
                           boolean var140 = false;
                           break label826;
                        }

                        com.uc.crashsdk.a.g.a(null);
                        return 0;
                     }

                     DataInputStream var13;
                     try {
                        FileInputStream var126 = new FileInputStream(var12);
                        var13 = new DataInputStream(var126);
                     } catch (Throwable var121) {
                        var10000 = var121;
                        boolean var137 = false;
                        break label826;
                     }

                     int var5 = 0;
                     var3 = 0;

                     label814:
                     while (true) {
                        boolean var7 = false;

                        while (true) {
                           var6 = var3;
                           var127 = var13;

                           int var10;
                           try {
                              var10 = var13.read(var15);
                           } catch (Throwable var124) {
                              var10000 = var124;
                              boolean var138 = false;
                              break label827;
                           }

                           var8 = var5;
                           var4 = var3;
                           var132 = var13;
                           if (var10 == -1) {
                              break label814;
                           }

                           var8 = var5 + var10;
                           int var9 = var2 - var3;
                           if (var10 <= var9 + 32) {
                              var9 = var10;
                           }

                           var4 = var3;
                           if (var9 > 0) {
                              var4 = var3;
                              if (!var7) {
                                 var6 = var3;
                                 var127 = var13;

                                 try {
                                    var0.write(var15, 0, var9);
                                 } catch (Throwable var125) {
                                    var10000 = var125;
                                    boolean var139 = false;
                                    break label827;
                                 }

                                 var4 = var3 + var9;
                              }
                           }

                           var5 = var8;
                           var3 = var4;
                           if (!var7) {
                              if (var9 >= var10) {
                                 var5 = var8;
                                 var3 = var4;
                                 if (var4 < var2) {
                                    break;
                                 }
                              }

                              var7 = true;
                              var5 = var8;
                              var3 = var4;
                           }
                        }
                     }
                  } else {
                     try {
                        StringBuilder var134 = new StringBuilder("file: '");
                        var134.append(var1);
                        var134.append("' not exists!\n");
                        var0.write(var134.toString().getBytes("UTF-8"));
                     } catch (Throwable var120) {
                        var10000 = var120;
                        boolean var141 = false;
                        break label826;
                     }

                     var132 = null;
                     var8 = 0;
                     var4 = 0;
                  }

                  if (var4 > 0) {
                     var6 = var4;
                     var127 = var132;

                     try {
                        var0.write("\n".getBytes("UTF-8"));
                     } catch (Throwable var119) {
                        var10000 = var119;
                        boolean var142 = false;
                        break label827;
                     }
                  }

                  if (var4 < var8) {
                     var6 = var4;
                     var127 = var132;

                     try {
                        var0.write(String.format(Locale.US, "(truncated %d bytes)\n", var8 - var4).getBytes("UTF-8"));
                     } catch (Throwable var118) {
                        var10000 = var118;
                        boolean var143 = false;
                        break label827;
                     }
                  }

                  com.uc.crashsdk.a.g.a(var132);
                  break label825;
               }

               var133 = var10000;
               var2 = var6;
               break label820;
            }

            var133 = var10000;
            var2 = var3;
            var127 = (DataInputStream)var14;
         }

         try {
            a(var133, var0);
         } finally {
            com.uc.crashsdk.a.g.a(var127);
         }

         var4 = var2;
      }

      a(var0);
      return var4;
   }

   static long b() {
      if (g == -1L) {
         g = h(com.uc.crashsdk.b.b("local"));
      }

      return g;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String b(String var0, boolean var1, boolean var2) {
      String var3 = var0;
      if (var1) {
         label45:
         try {
            var3 = m(var0);
         } catch (Throwable var9) {
            com.uc.crashsdk.a.g.a(var9);
            var3 = var0;
            break label45;
         }
      }

      var0 = var3;
      if (var2) {
         try {
            var0 = a(var3);
         } catch (Throwable var8) {
            com.uc.crashsdk.a.g.a(var8);
            return var3;
         }
      }

      return var0;
   }

   public static void b(int var0) {
      com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(410), (long)(var0 * 1000));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void b(Context var0) {
      if (com.uc.crashsdk.g.K()) {
         try {
            IntentFilter var1 = new IntentFilter();
            var1.addAction("android.intent.action.BATTERY_CHANGED");
            var1.addAction("android.intent.action.BATTERY_LOW");
            var1.addAction("android.intent.action.BATTERY_OKAY");
            var0.registerReceiver(Q, var1, null, com.uc.crashsdk.a.f.a(1));
            R = true;
         } catch (Throwable var3) {
            com.uc.crashsdk.a.g.a(var3);
            return;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void b(e.a var0) {
      h = false;

      label20:
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append(s("LOG_END"));
         var1.append("\n");
         var0.write(var1.toString().getBytes("UTF-8"));
      } catch (Throwable var3) {
         com.uc.crashsdk.a.g.a(var3);
         break label20;
      }

      h = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void b(OutputStream var0) {
      BufferedReader var6 = null;
      BufferedReader var5 = var6;

      label2684: {
         Throwable var10000;
         label2685: {
            try {
               var0.write("logcat:\n".getBytes("UTF-8"));
            } catch (Throwable var560) {
               var10000 = var560;
               boolean var10001 = false;
               break label2685;
            }

            var5 = var6;

            int var1;
            try {
               var1 = com.uc.crashsdk.g.n();
            } catch (Throwable var559) {
               var10000 = var559;
               boolean var568 = false;
               break label2685;
            }

            label2672:
            if (var1 <= 0) {
               try {
                  var0.write("[DEBUG] custom java logcat lines count is 0!\n".getBytes("UTF-8"));
               } catch (Throwable var542) {
                  Throwable var7 = var542;
                  var5 = var6;

                  label2601:
                  try {
                     a(var7, var0);
                     break label2601;
                  } catch (Throwable var541) {
                     var10000 = var541;
                     boolean var569 = false;
                     break label2672;
                  }
               }

               var5 = var6;

               try {
                  a(var0);
               } catch (Throwable var539) {
                  var10000 = var539;
                  boolean var570 = false;
                  break label2672;
               }

               com.uc.crashsdk.a.g.a(null);
               return;
            } else {
               label2687: {
                  var5 = var6;

                  int var4;
                  try {
                     var4 = com.uc.crashsdk.g.n();
                  } catch (Throwable var558) {
                     var10000 = var558;
                     boolean var571 = false;
                     break label2687;
                  }

                  var5 = var6;

                  Process var8;
                  try {
                     var8 = Runtime.getRuntime()
                        .exec(new String[]{"logcat", "-d", "-b", "events", "-b", "main", "-v", "threadtime", "-t", String.valueOf(var4)});
                  } catch (Throwable var557) {
                     var10000 = var557;
                     boolean var572 = false;
                     break label2687;
                  }

                  var5 = var6;

                  InputStreamReader var564;
                  try {
                     var564 = new InputStreamReader;
                  } catch (Throwable var556) {
                     var10000 = var556;
                     boolean var573 = false;
                     break label2687;
                  }

                  var5 = var6;

                  try {
                     var564./* $VF: Unable to resugar constructor */<init>(var8.getInputStream());
                  } catch (Throwable var555) {
                     var10000 = var555;
                     boolean var574 = false;
                     break label2687;
                  }

                  var5 = var6;

                  try {
                     var6 = a(var564);
                  } catch (Throwable var554) {
                     var10000 = var554;
                     boolean var575 = false;
                     break label2687;
                  }

                  label2651:
                  if (var6 == null) {
                     try {
                        var0.write("[DEBUG] alloc buffer failed!\n".getBytes("UTF-8"));
                     } catch (Throwable var544) {
                        Throwable var565 = var544;
                        var5 = var6;

                        label2607:
                        try {
                           a(var565, var0);
                           break label2607;
                        } catch (Throwable var543) {
                           var10000 = var543;
                           boolean var576 = false;
                           break label2651;
                        }
                     }

                     var5 = var6;

                     try {
                        a(var0);
                     } catch (Throwable var540) {
                        var10000 = var540;
                        boolean var577 = false;
                        break label2651;
                     }

                     com.uc.crashsdk.a.g.a(var6);
                     return;
                  } else {
                     label2689: {
                        var5 = var6;

                        try {
                           h = false;
                        } catch (Throwable var553) {
                           var10000 = var553;
                           boolean var578 = false;
                           break label2689;
                        }

                        int var2 = 0;
                        var1 = 0;

                        while (true) {
                           var5 = var6;

                           try {
                              var566 = var6.readLine();
                           } catch (Throwable var550) {
                              var10000 = var550;
                              boolean var579 = false;
                              break;
                           }

                           if (var566 == null) {
                              try {
                                 var0.write(String.format(Locale.US, "[DEBUG] Read %d lines, wrote %d lines.\n", var2, var1).getBytes("UTF-8"));
                              } catch (Throwable var547) {
                                 Throwable var567 = var547;
                                 var5 = var6;

                                 label2617:
                                 try {
                                    a(var567, var0);
                                    break label2617;
                                 } catch (Throwable var546) {
                                    var10000 = var546;
                                    boolean var584 = false;
                                    break;
                                 }
                              }

                              var5 = var6;

                              try {
                                 h = true;
                                 break label2684;
                              } catch (Throwable var545) {
                                 var10000 = var545;
                                 boolean var585 = false;
                                 break;
                              }
                           }

                           int var3 = var2 + 1;
                           var2 = var3;
                           if (var1 < var4) {
                              var2 = var3;
                              var5 = var6;

                              try {
                                 if (var566.contains(" I auditd ")) {
                                    continue;
                                 }
                              } catch (Throwable var552) {
                                 var10000 = var552;
                                 boolean var580 = false;
                                 break;
                              }

                              var2 = var3;
                              var5 = var6;

                              try {
                                 if (var566.contains(" I liblog ")) {
                                    continue;
                                 }
                              } catch (Throwable var551) {
                                 var10000 = var551;
                                 boolean var581 = false;
                                 break;
                              }

                              var5 = var6;

                              try {
                                 var0.write(var566.getBytes("UTF-8"));
                              } catch (Throwable var549) {
                                 var10000 = var549;
                                 boolean var582 = false;
                                 break;
                              }

                              var5 = var6;

                              try {
                                 var0.write("\n".getBytes("UTF-8"));
                              } catch (Throwable var548) {
                                 var10000 = var548;
                                 boolean var583 = false;
                                 break;
                              }

                              var1++;
                              var2 = var3;
                           }
                        }
                     }
                  }
               }
            }
         }

         Throwable var563 = var10000;

         try {
            h = true;
            a(var563, var0);
         } finally {
            com.uc.crashsdk.a.g.a(var5);
         }
      }

      a(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void b(OutputStream var0, String var1, String var2) {
      label1750:
      try {
         var0.write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n".getBytes("UTF-8"));
      } catch (Throwable var316) {
         a(var316, var0);
         break label1750;
      }

      label1747: {
         Throwable var10000;
         label1746: {
            Locale var7;
            String var8;
            try {
               var0.write(
                  String.format(Locale.US, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", android.os.Process.myPid(), android.os.Process.myTid(), n())
                     .getBytes("UTF-8")
               );
               var7 = Locale.US;
               var8 = e();
               if (com.uc.crashsdk.a.g.a(l)) {
                  T();
               }
            } catch (Throwable var315) {
               var10000 = var315;
               boolean var10001 = false;
               break label1746;
            }

            label1743:
            try {
               var0.write(String.format(var7, "Cpu Information: 'abi: %s/processor: %s/hardware: %s'\n", var8, l, f()).getBytes("UTF-8"));
               break label1747;
            } catch (Throwable var314) {
               var10000 = var314;
               boolean var339 = false;
               break label1743;
            }
         }

         Throwable var325 = var10000;
         a(var325, var0);
      }

      label1736: {
         Throwable var335;
         label1735: {
            long var5;
            String var9;
            String var10;
            String var328;
            Locale var332;
            label1734: {
               label1733: {
                  try {
                     var0.write(
                        String.format(Locale.US, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, VERSION.RELEASE, VERSION.SDK_INT)
                           .getBytes("UTF-8")
                     );
                     StringBuilder var326 = new StringBuilder("Build fingerprint: '");
                     var326.append(Build.FINGERPRINT);
                     var326.append("'\n");
                     var0.write(var326.toString().getBytes("UTF-8"));
                     var332 = Locale.US;
                     Date var327 = new Date(b);
                     var9 = a(var327);
                     var5 = Runtime.getRuntime().maxMemory();
                     var10 = com.uc.crashsdk.a.g.d();
                     if (com.uc.crashsdk.b.B()) {
                        break label1733;
                     }
                  } catch (Throwable var313) {
                     var335 = var313;
                     boolean var340 = false;
                     break label1735;
                  }

                  var328 = "bg";
                  break label1734;
               }

               var328 = "fg";
            }

            label1727:
            try {
               var0.write(
                  String.format(var332, "Runtime Information: 'start: %s/maxheap: %s/primaryabi: %s/ground: %s'\n", var9, var5, var10, var328)
                     .getBytes("UTF-8")
               );
               break label1736;
            } catch (Throwable var312) {
               var335 = var312;
               boolean var341 = false;
               break label1727;
            }
         }

         Throwable var329 = var335;
         a(var329, var0);
      }

      label1723: {
         Throwable var336;
         label1756: {
            try {
               var0.write(
                  String.format(
                        Locale.US,
                        "Application Information: 'version: %s/subversion: %s/buildseq: %s/versioncode: %d'\n",
                        com.uc.crashsdk.g.R(),
                        com.uc.crashsdk.g.S(),
                        com.uc.crashsdk.g.T(),
                        com.uc.crashsdk.a.c()
                     )
                     .getBytes("UTF-8")
               );
            } catch (Throwable var311) {
               var336 = var311;
               boolean var342 = false;
               break label1756;
            }

            String var330 = "0";

            boolean var4;
            try {
               var4 = com.uc.crashsdk.b.d;
            } catch (Throwable var310) {
               var336 = var310;
               boolean var343 = false;
               break label1756;
            }

            String var334 = "";
            String var333;
            if (var4) {
               try {
                  var330 = JNIBridge.nativeGet(1, 0L, null);
                  var333 = JNIBridge.nativeGet(2, 0L, null);
               } catch (Throwable var309) {
                  var336 = var309;
                  boolean var344 = false;
                  break label1756;
               }
            } else {
               var333 = "";
            }

            try {
               var0.write(
                  String.format(
                        Locale.US,
                        "CrashSDK Information: 'version: %s/nativeseq: %s/javaseq: %s/arch: %s/target: %s'\n",
                        "3.3.1.1",
                        var330,
                        "210916105822",
                        var333,
                        "release"
                     )
                     .getBytes("UTF-8")
               );
            } catch (Throwable var308) {
               var336 = var308;
               boolean var345 = false;
               break label1756;
            }

            if (var1 == null) {
               var1 = var334;
            }

            label1706:
            try {
               int var3 = var1.lastIndexOf(47);
               StringBuilder var331 = new StringBuilder("Report Name: ");
               var331.append(var1.substring(var3 + 1));
               var331.append("\n");
               var0.write(var331.toString().getBytes("UTF-8"));
               break label1723;
            } catch (Throwable var307) {
               var336 = var307;
               boolean var346 = false;
               break label1706;
            }
         }

         Throwable var317 = var336;
         a(var317, var0);
      }

      label1699: {
         Throwable var337;
         label1755: {
            label1696: {
               try {
                  if (ag) {
                     var1 = s("UUID");
                     break label1696;
                  }
               } catch (Throwable var306) {
                  var337 = var306;
                  boolean var347 = false;
                  break label1755;
               }

               try {
                  var1 = B;
               } catch (Throwable var305) {
                  var337 = var305;
                  boolean var348 = false;
                  break label1755;
               }
            }

            label1687:
            try {
               var0.write(String.format("UUID: %s\n", var1).getBytes("UTF-8"));
               StringBuilder var320 = new StringBuilder("Log Type: ");
               var320.append(var2);
               var320.append("\n");
               var0.write(var320.toString().getBytes("UTF-8"));
               break label1699;
            } catch (Throwable var304) {
               var337 = var304;
               boolean var349 = false;
               break label1687;
            }
         }

         Throwable var319 = var337;
         a(var319, var0);
      }

      label1683: {
         Throwable var338;
         label1754: {
            try {
               var2 = com.uc.crashsdk.b.E();
            } catch (Throwable var303) {
               var338 = var303;
               boolean var350 = false;
               break label1754;
            }

            var1 = var2;

            label1677: {
               try {
                  if (!com.uc.crashsdk.a.g.a(var2)) {
                     break label1677;
                  }
               } catch (Throwable var302) {
                  var338 = var302;
                  boolean var351 = false;
                  break label1754;
               }

               var1 = "(none)";
            }

            label1672:
            try {
               StringBuilder var324 = new StringBuilder("Activity: ");
               var324.append(var1);
               var324.append("\n");
               var0.write(var324.toString().getBytes("UTF-8"));
               break label1683;
            } catch (Throwable var301) {
               var338 = var301;
               boolean var352 = false;
               break label1672;
            }
         }

         Throwable var322 = var338;
         a(var322, var0);
      }

      a(var0);

      label1667:
      try {
         com.uc.crashsdk.a.a(var0, "UTF-8");
         if (ag) {
            h = false;
            var0.write(s("HEADER").getBytes("UTF-8"));
            h = true;
         }
      } catch (Throwable var300) {
         a(var300, var0);
         break label1667;
      }

      a(var0);
   }

   public static void b(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/e.y Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aload 0
      // 07: putstatic com/uc/crashsdk/e.x Ljava/lang/String;
      // 0a: new java/lang/StringBuilder
      // 0d: astore 2
      // 0e: aload 2
      // 0f: invokespecial java/lang/StringBuilder.<init> ()V
      // 12: aload 2
      // 13: aload 0
      // 14: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17: pop
      // 18: aload 2
      // 19: ldc_w "\n"
      // 1c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f: pop
      // 20: aload 2
      // 21: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 24: astore 0
      // 25: invokestatic com/uc/crashsdk/b.i ()Ljava/lang/String;
      // 28: aload 0
      // 29: invokestatic com/uc/crashsdk/a/b.a (Ljava/lang/String;Ljava/lang/String;)Z
      // 2c: pop
      // 2d: aload 1
      // 2e: monitorexit
      // 2f: return
      // 30: astore 0
      // 31: aload 1
      // 32: monitorexit
      // 33: aload 0
      // 34: athrow
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void b(String var0, String var1) {
      try {
         com.uc.crashsdk.d.a(var0, h(), var1);
      } catch (Throwable var3) {
         com.uc.crashsdk.a.g.a(var3);
         return;
      }
   }

   static void b(String var0, String var1, boolean var2) {
      com.uc.crashsdk.a.h.a(var0, var1, false, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void b(boolean var0) {
      Throwable var10000;
      label175: {
         boolean var1;
         label172: {
            label171: {
               try {
                  if (com.uc.crashsdk.g.r() && com.uc.crashsdk.b.F() && !d) {
                     break label171;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var10001 = false;
                  break label175;
               }

               var1 = false;
               break label172;
            }

            var1 = true;
         }

         boolean var2 = var1;
         if (!var1) {
            try {
               var2 = com.uc.crashsdk.g.s();
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var25 = false;
               break label175;
            }
         }

         if (!var2) {
            return;
         }

         if (var0) {
            label153:
            try {
               String var3 = k();
               if (!com.uc.crashsdk.a.g.a(var3)) {
                  j();
                  a(var3, false, false);
               }

               return;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var26 = false;
               break label153;
            }
         } else {
            label155:
            try {
               a(true, false);
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var27 = false;
               break label155;
            }
         }
      }

      Throwable var24 = var10000;
      com.uc.crashsdk.a.g.a(var24);
   }

   public static boolean b(int var0, Object[] var1) {
      if (var0 != 451) {
         if (var0 != 452) {
            if (a) {
               return false;
            } else {
               throw new AssertionError();
            }
         } else if (!a && var1 == null) {
            throw new AssertionError();
         } else {
            String var2 = (String)var1[0];
            e.d var3 = (e.d)var1[1];
            String var4 = String.format(Locale.US, "%d %d %d %d", var3.a, var3.b, var3.c, var3.d);
            return com.uc.crashsdk.a.g.a(new File(var2), var4.getBytes());
         }
      } else if (!a && var1 == null) {
         throw new AssertionError();
      } else {
         return a((String)var1[0], (e.d)var1[1]);
      }
   }

   private static boolean b(File var0) {
      String var3 = var0.getName();
      int var2 = var3.lastIndexOf(95);
      if (var2 <= 0) {
         return false;
      } else {
         int var1 = var3.indexOf(46, var2);
         if (var1 <= 0) {
            return false;
         } else {
            String var4 = var3.substring(var2 + 1, var1);
            return "java".equals(var4)
               || "ucebujava".equals(var4)
               || "jni".equals(var4)
               || "ucebujni".equals(var4)
               || "unexp".equals(var4)
               || "anr".equals(var4);
         }
      }
   }

   static void c() {
      i = null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void c(OutputStream var0) {
      label407:
      try {
         var0.write("disk info:\n".getBytes("UTF-8"));
      } catch (Throwable var62) {
         a(var62, var0);
         break label407;
      }

      boolean var3 = ag;
      int var1 = 0;
      if (var3) {
         h = false;

         label401:
         try {
            var0.write(s("FSSTAT").getBytes("UTF-8"));
         } catch (Throwable var61) {
            a(var61, var0);
            break label401;
         }

         h = true;
      } else {
         label411: {
            HashSet var4;
            label398: {
               label397: {
                  try {
                     var4 = new HashSet();
                  } catch (Throwable var60) {
                     var4 = null;
                     break label397;
                  }

                  label394:
                  try {
                     File var5 = new File(com.uc.crashsdk.a.g.b());
                     a(var0, a(var5), var4);
                     break label398;
                  } finally {
                     break label394;
                  }
               }

               a(var60, var0);
            }

            Throwable var10000;
            label412: {
               File[] var65;
               try {
                  a(var0, a(Environment.getExternalStorageDirectory()), var4);
                  File var64 = new File("/storage");
                  if (!var64.exists()) {
                     break label411;
                  }

                  var65 = var64.listFiles();
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var10001 = false;
                  break label412;
               }

               if (var65 == null) {
                  break label411;
               }

               int var2;
               try {
                  var2 = var65.length;
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var66 = false;
                  break label412;
               }

               while (true) {
                  if (var1 >= var2) {
                     break label411;
                  }

                  File var6 = var65[var1];

                  try {
                     if (var6.isDirectory()) {
                        a(var0, a(var6), var4);
                     }
                  } catch (Throwable var56) {
                     var10000 = var56;
                     boolean var67 = false;
                     break;
                  }

                  var1++;
               }
            }

            Throwable var63 = var10000;
            a(var63, var0);
         }
      }

      a(var0);
   }

   public static void c(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/e.z Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: invokestatic com/uc/crashsdk/b.l ()Ljava/lang/String;
      // 09: astore 2
      // 0a: new java/lang/StringBuilder
      // 0d: astore 3
      // 0e: aload 3
      // 0f: invokespecial java/lang/StringBuilder.<init> ()V
      // 12: aload 3
      // 13: aload 0
      // 14: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17: pop
      // 18: aload 3
      // 19: ldc_w "\n"
      // 1c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f: pop
      // 20: aload 2
      // 21: aload 3
      // 22: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 25: invokestatic com/uc/crashsdk/a/b.a (Ljava/lang/String;Ljava/lang/String;)Z
      // 28: pop
      // 29: aload 1
      // 2a: monitorexit
      // 2b: return
      // 2c: astore 0
      // 2d: aload 1
      // 2e: monitorexit
      // 2f: aload 0
      // 30: athrow
   }

   static void c(boolean var0) {
      boolean var1;
      label28: {
         boolean var3 = R;
         boolean var2 = true;
         if (var3) {
            var1 = var2;
            if (!var0) {
               break label28;
            }

            if (!com.uc.crashsdk.g.K()) {
               var1 = var2;
               break label28;
            }
         } else if (var0 && com.uc.crashsdk.g.K()) {
            var1 = var2;
            break label28;
         }

         var1 = false;
      }

      if (var1) {
         com.uc.crashsdk.a.e var4 = S;
         if (com.uc.crashsdk.a.f.b(var4)) {
            com.uc.crashsdk.a.f.a(var4);
         }

         com.uc.crashsdk.a.f.a(0, var4, 3000L);
      }
   }

   static String d() {
      String var0 = i;
      if (var0 != null) {
         return var0;
      } else {
         var0 = j(null);
         i = var0;
         return var0;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void d(OutputStream var0) {
      boolean var4 = com.uc.crashsdk.b.d;
      byte var3 = 0;
      if (var4) {
         String var222 = com.uc.crashsdk.b.o();
         h = false;
         if (1L == JNIBridge.cmd(17, var222)) {
            File var223 = new File(var222);

            label1305: {
               Throwable var232;
               label1370: {
                  byte[] var227;
                  try {
                     var227 = com.uc.crashsdk.a.g.e(var223);
                  } catch (Throwable var206) {
                     var232 = var206;
                     boolean var243 = false;
                     break label1370;
                  }

                  if (var227 == null) {
                     break label1305;
                  }

                  label1300:
                  try {
                     var0.write(var227);
                     break label1305;
                  } catch (Throwable var205) {
                     var232 = var205;
                     boolean var244 = false;
                     break label1300;
                  }
               }

               Throwable var228 = var232;
               a(var228, var0);
            }

            label1295:
            try {
               var223.delete();
            } catch (Throwable var204) {
               a(var204, var0);
               break label1295;
            }

            h = true;
            a(var0);
         }

         h = true;
      } else {
         StringBuilder var6 = null;
         int var1 = 900;
         File[] var5 = var6;

         label1363: {
            Throwable var10000;
            label1371: {
               int var2;
               try {
                  var2 = com.uc.crashsdk.g.H();
               } catch (Throwable var217) {
                  var10000 = var217;
                  boolean var10001 = false;
                  break label1371;
               }

               var5 = var6;
               var1 = var2;

               File var7;
               try {
                  var7 = new File;
               } catch (Throwable var216) {
                  var10000 = var216;
                  boolean var233 = false;
                  break label1371;
               }

               var5 = var6;
               var1 = var2;

               try {
                  var7./* $VF: Unable to resugar constructor */<init>("/proc/self/fd");
               } catch (Throwable var215) {
                  var10000 = var215;
                  boolean var234 = false;
                  break label1371;
               }

               var5 = var6;
               var1 = var2;

               try {
                  var6 = var7.listFiles();
               } catch (Throwable var214) {
                  var10000 = var214;
                  boolean var235 = false;
                  break label1371;
               }

               if (var6 != null) {
                  label1372: {
                     var5 = (File[])var6;
                     var1 = var2;

                     try {
                        var0.write(String.format(Locale.US, "opened file count: %d, write limit: %d.\n", ((Object[])var6).length, var2).getBytes("UTF-8"));
                     } catch (Throwable var212) {
                        var10000 = var212;
                        boolean var236 = false;
                        break label1372;
                     }

                     var5 = (File[])var6;
                     var1 = var2;
                  }
               } else {
                  label1373: {
                     var5 = (File[])var6;
                     var1 = var2;

                     try {
                        var0.write("[DEBUG] listFiles failed!\n".getBytes("UTF-8"));
                     } catch (Throwable var213) {
                        var10000 = var213;
                        boolean var237 = false;
                        break label1373;
                     }

                     var5 = (File[])var6;
                     var1 = var2;
                  }
               }
               break label1363;
            }

            var6 = var10000;
            a((Throwable)var6, var0);
         }

         label1336:
         if (var5 != null) {
            Throwable var230;
            label1374: {
               try {
                  if (var5.length < var1) {
                     break label1336;
                  }

                  var0.write("opened files:\n".getBytes("UTF-8"));
                  var6 = new StringBuilder();
               } catch (Throwable var211) {
                  var230 = var211;
                  boolean var238 = false;
                  break label1374;
               }

               label1375: {
                  label1376: {
                     int var219;
                     try {
                        var219 = var5.length;
                     } catch (Throwable var210) {
                        var230 = var210;
                        boolean var239 = false;
                        break label1376;
                     }

                     var1 = var3;

                     while (true) {
                        if (var1 >= var219) {
                           break label1375;
                        }

                        File var229 = var5[var1];

                        try {
                           var6.append(var229.getName());
                           var6.append(" -> ");
                           var6.append(var229.getCanonicalPath());
                           var6.append("\n");
                        } catch (Throwable var209) {
                           var230 = var209;
                           boolean var240 = false;
                           break;
                        }

                        var1++;
                     }
                  }

                  Throwable var220 = var230;

                  try {
                     a(var220, var0);
                  } catch (Throwable var208) {
                     var230 = var208;
                     boolean var241 = false;
                     break label1374;
                  }
               }

               label1314:
               try {
                  var0.write(var6.toString().getBytes("UTF-8"));
                  break label1336;
               } catch (Throwable var207) {
                  var230 = var207;
                  boolean var242 = false;
                  break label1314;
               }
            }

            Throwable var221 = var230;
            a(var221, var0);
         }

         a(var0);
      }
   }

   public static void d(boolean var0) {
      com.uc.crashsdk.f.d(false);
      if (var0) {
         com.uc.crashsdk.f.a(com.uc.crashsdk.b.c(), false);
         com.uc.crashsdk.a.h.i();
      } else {
         com.uc.crashsdk.f.a();
         com.uc.crashsdk.a.h.i();
      }
   }

   private static boolean d(Context var0) {
      ActivityManager var5 = (ActivityManager)var0.getSystemService("activity");
      boolean var2 = false;
      if (var5 == null) {
         return false;
      } else {
         List var6 = var5.getProcessesInErrorState();
         if (var6 == null) {
            return false;
         } else {
            int var3 = android.os.Process.myPid();
            Iterator var4 = var6.iterator();

            boolean var1;
            while (true) {
               var1 = var2;
               if (!var4.hasNext()) {
                  break;
               }

               ProcessErrorStateInfo var7 = (ProcessErrorStateInfo)var4.next();
               if (var7.pid == var3) {
                  O = true;
                  if (O()) {
                     StringBuilder var8 = new StringBuilder("ANR occurred in process: ");
                     var8.append(var7.processName);
                     com.uc.crashsdk.a.a.d("crashsdk", var8.toString());
                  }

                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(130, var7.longMsg);
                  }

                  var1 = true;
                  break;
               }
            }

            if (!var1 && com.uc.crashsdk.b.d) {
               W();
            }

            return true;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static boolean d(String var0) {
      if (ag) {
         return true;
      } else {
         try {
            return p(var0);
         } catch (Throwable var3) {
            com.uc.crashsdk.a.g.a(var3);
            return true;
         }
      }
   }

   public static int e(boolean var0) {
      return com.uc.crashsdk.f.a(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String e() {
      if (!com.uc.crashsdk.a.g.a(j)) {
         return j;
      } else {
         StringBuilder var5 = null;

         label1106: {
            Field var164;
            try {
               if (VERSION.SDK_INT < 21) {
                  break label1106;
               }

               var164 = Build.class.getDeclaredField("SUPPORTED_ABIS");
               var164.setAccessible(true);
               var164 = (Field)var164.get(null);
            } catch (Throwable var162) {
               boolean var10001 = false;
               break label1106;
            }

            label1078:
            if (var164 != null) {
               int var2;
               String[] var4;
               try {
                  if (!(var164 instanceof String[])) {
                     break label1078;
                  }

                  var4 = (String[])var164;
                  var165 = new StringBuilder();
                  var2 = var4.length;
               } catch (Throwable var161) {
                  boolean var182 = false;
                  break label1078;
               }

               int var1 = 0;
               boolean var0 = true;

               while (true) {
                  if (var1 >= var2) {
                     try {
                        j = var165.toString();
                        break;
                     } catch (Throwable var158) {
                        boolean var185 = false;
                        break;
                     }
                  }

                  String var6 = var4[var1];
                  if (!var0) {
                     try {
                        var165.append(",");
                     } catch (Throwable var159) {
                        boolean var183 = false;
                        break;
                     }
                  }

                  try {
                     var165.append(var6);
                  } catch (Throwable var160) {
                     boolean var184 = false;
                     break;
                  }

                  var1++;
                  var0 = false;
               }
            }
         }

         if (com.uc.crashsdk.a.g.a(j)) {
            String var166;
            try {
               var166 = Build.CPU_ABI;
            } finally {
               ;
            }

            String var173;
            label1070:
            try {
               var173 = Build.CPU_ABI2;
            } finally {
               var173 = null;
               break label1070;
            }

            boolean var163 = com.uc.crashsdk.a.g.a(var166) ^ true;
            if (var163) {
               j = var166;
            }

            if (!com.uc.crashsdk.a.g.a(var173)) {
               if (var163) {
                  StringBuilder var167 = new StringBuilder();
                  var167.append(j);
                  var167.append(",");
                  j = var167.toString();
                  StringBuilder var168 = new StringBuilder();
                  var168.append(j);
                  var168.append(var173);
                  j = var168.toString();
               } else {
                  j = var173;
               }
            }
         }

         String var171;
         String var175;
         label1109: {
            Throwable var10000;
            label1110: {
               try {
                  var169 = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
               } catch (Throwable var156) {
                  var10000 = var156;
                  boolean var186 = false;
                  break label1110;
               }

               if (var169 == null) {
                  var171 = null;
                  var175 = var5;
                  break label1109;
               }

               try {
                  var169.setAccessible(true);
                  var175 = (String)var169.invoke(null, "ro.product.cpu.abi", null);
               } catch (Throwable var155) {
                  var10000 = var155;
                  boolean var187 = false;
                  break label1110;
               }

               try {
                  var171 = (String)var169.invoke(null, "ro.product.cpu.abi2", null);
                  break label1109;
               } finally {
                  ;
               }
            }

            Throwable var174 = var10000;
            var171 = null;
            com.uc.crashsdk.a.g.a(var174);
            var5 = null;
            var175 = var171;
            var171 = (String)var5;
         }

         Throwable var181;
         label1055: {
            try {
               if (!com.uc.crashsdk.a.g.a(var175) && !j.contains(var175)) {
                  var5 = new StringBuilder();
                  var5.append(j);
                  var5.append(",");
                  j = var5.toString();
                  var5 = new StringBuilder();
                  var5.append(j);
                  var5.append(var175);
                  j = var5.toString();
               }
            } catch (Throwable var154) {
               var181 = var154;
               boolean var188 = false;
               break label1055;
            }

            label1052:
            try {
               if (!com.uc.crashsdk.a.g.a(var171) && !j.contains(var171)) {
                  StringBuilder var176 = new StringBuilder();
                  var176.append(j);
                  var176.append(",");
                  j = var176.toString();
                  StringBuilder var177 = new StringBuilder();
                  var177.append(j);
                  var177.append(var171);
                  j = var177.toString();
               }

               return j;
            } catch (Throwable var153) {
               var181 = var153;
               boolean var189 = false;
               break label1052;
            }
         }

         Throwable var172 = var181;
         com.uc.crashsdk.a.g.a(var172);
         return j;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void e(OutputStream var0) {
      Object var5 = null;
      File var6 = null;

      int var1;
      try {
         var1 = com.uc.crashsdk.g.I();
      } finally {
         ;
      }

      var5 = var6;

      int var2;
      int var3;
      label486: {
         int var4;
         label492: {
            Throwable var10000;
            label493: {
               File var7;
               try {
                  var7 = new File;
               } catch (Throwable var63) {
                  var10000 = var63;
                  boolean var10001 = false;
                  break label493;
               }

               var5 = var6;

               try {
                  var7./* $VF: Unable to resugar constructor */<init>("/proc/self/task");
               } catch (Throwable var62) {
                  var10000 = var62;
                  boolean var74 = false;
                  break label493;
               }

               var5 = var6;

               try {
                  var6 = var7.listFiles();
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var75 = false;
                  break label493;
               }

               if (var6 == null) {
                  return;
               }

               var5 = var6;

               label472:
               try {
                  var4 = ((Object[])var6).length;
                  break label492;
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var76 = false;
                  break label472;
               }
            }

            var6 = var10000;
            com.uc.crashsdk.a.g.a((Throwable)var6);
            var2 = 0;
            var3 = var1;
            break label486;
         }

         var5 = var6;
         var3 = var1;
         var2 = var4;
         if (var4 < var1) {
            return;
         }
      }

      if (var5 != null) {
         label461: {
            Throwable var73;
            label494: {
               try {
                  var0.write("threads info:\n".getBytes("UTF-8"));
                  var0.write(String.format(Locale.US, "threads count: %d, dump limit: %d.\n", var2, var3).getBytes("UTF-8"));
                  var0.write(" tid     name\n".getBytes("UTF-8"));
                  var2 = ((Object[])var5).length;
               } catch (Throwable var59) {
                  var73 = var59;
                  boolean var77 = false;
                  break label494;
               }

               var1 = 0;

               while (true) {
                  if (var1 >= var2) {
                     break label461;
                  }

                  var6 = (File)((Object[])var5)[var1];

                  try {
                     File var71 = new File(var6.getPath(), "comm");
                     String var72 = l(com.uc.crashsdk.a.g.a(var71, 128, false));
                     var0.write(String.format(Locale.US, "%5s %s\n", var6.getName(), var72).getBytes("UTF-8"));
                  } catch (Throwable var58) {
                     var73 = var58;
                     boolean var78 = false;
                     break;
                  }

                  var1++;
               }
            }

            var5 = var73;
            a((Throwable)var5, var0);
         }

         a(var0);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean e(String var0) {
      try {
         if (com.uc.crashsdk.a.g.b(var0) && var0.startsWith("lib") && var0.endsWith(".so")) {
            System.loadLibrary(var0.substring(3, var0.length() - 3));
            return true;
         }
      } catch (Throwable var2) {
         com.uc.crashsdk.a.g.a(var2);
         return false;
      }

      return false;
   }

   public static int f(boolean var0) {
      int var1;
      if (var0) {
         if (com.uc.crashsdk.f.a(com.uc.crashsdk.b.c())) {
            var1 = 1;
         } else {
            var1 = 0;
         }
      } else {
         var1 = com.uc.crashsdk.f.b();
      }

      int var2 = com.uc.crashsdk.f.b(var0);
      return var2 > var1 ? var2 : var1;
   }

   public static String f() {
      if (com.uc.crashsdk.a.g.a(k)) {
         T();
      }

      return k;
   }

   static StringBuilder f(String var0) {
      return a(Thread.currentThread().getStackTrace(), var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void f(OutputStream var0) {
      if (com.uc.crashsdk.b.d) {
         label856:
         try {
            var0.write("solib build id:\n".getBytes("UTF-8"));
         } catch (Throwable var140) {
            a(var140, var0);
            break label856;
         }

         String var4 = null;

         ArrayList var5;
         FileReader var6;
         try {
            var5 = new ArrayList();
            File var3 = new File("/proc/self/maps");
            var6 = new FileReader(var3);
         } finally {
            ;
         }

         BufferedReader var142;
         try {
            var142 = new BufferedReader(var6, 512);
         } finally {
            ;
         }

         label861: {
            Throwable var10000;
            while (true) {
               try {
                  var4 = var142.readLine();
               } catch (Throwable var139) {
                  var10000 = var139;
                  boolean var10001 = false;
                  break;
               }

               if (var4 == null) {
                  com.uc.crashsdk.a.g.a(var6);
                  break label861;
               }

               int var1;
               try {
                  if (!var4.endsWith(".so")) {
                     continue;
                  }

                  var1 = var4.indexOf(47);
               } catch (Throwable var138) {
                  var10000 = var138;
                  boolean var151 = false;
                  break;
               }

               if (var1 != -1) {
                  label840: {
                     label839: {
                        try {
                           var4 = var4.substring(var1);
                           if (!var4.contains("/data/") && !var4.contains(com.uc.crashsdk.a.a)) {
                              break label839;
                           }
                        } catch (Throwable var137) {
                           var10000 = var137;
                           boolean var152 = false;
                           break;
                        }

                        var141 = true;
                        break label840;
                     }

                     var141 = false;
                  }

                  if (var141) {
                     boolean var2;
                     try {
                        if (var5.contains(var4)) {
                           continue;
                        }

                        var5.add(var4);
                        var2 = ag;
                     } catch (Throwable var136) {
                        var10000 = var136;
                        boolean var153 = false;
                        break;
                     }

                     if (var2) {
                        try {
                           StringBuilder var7 = new StringBuilder();
                           var7.append(String.format("$^%s`%s^$", "SOBUILDID", var4));
                           var7.append("\n");
                           var0.write(var7.toString().getBytes("UTF-8"));
                        } catch (Throwable var134) {
                           Throwable var145 = var134;

                           try {
                              a(var145, var0);
                              continue;
                           } catch (Throwable var133) {
                              var10000 = var133;
                              boolean var154 = false;
                              break;
                           }
                        }
                     } else {
                        try {
                           String var148 = JNIBridge.nativeGet(3, 0L, var4);
                           var0.write(String.format(Locale.US, "%s: %s\n", var4, var148).getBytes("UTF-8"));
                        } catch (Throwable var135) {
                           var10000 = var135;
                           boolean var155 = false;
                           break;
                        }
                     }
                  }
               }
            }

            Throwable var146 = var10000;
            Throwable var147 = var146;
            boolean var19 = false /* VF: Semaphore variable */;

            try {
               var19 = true;
               a(var147, var0);
               var19 = false;
            } finally {
               if (var19) {
                  com.uc.crashsdk.a.g.a(var6);
                  com.uc.crashsdk.a.g.a(var142);
               }
            }

            com.uc.crashsdk.a.g.a(var6);
         }

         com.uc.crashsdk.a.g.a(var142);
         a(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String g() {
      Throwable var10000;
      label169: {
         StringBuilder var0;
         try {
            var0 = new StringBuilder();
            var0.append("JavaMax:    ");
            var0.append(Runtime.getRuntime().maxMemory() / 1024L);
            var0.append(" kB\n");
            var0.append("JavaTotal:  ");
            var0.append(Runtime.getRuntime().totalMemory() / 1024L);
            var0.append(" kB\n");
            var0.append("JavaFree:   ");
            var0.append(Runtime.getRuntime().freeMemory() / 1024L);
            var0.append(" kB\n");
            var0.append("NativeHeap: ");
            var0.append(Debug.getNativeHeapSize() / 1024L);
            var0.append(" kB\n");
            var0.append("NativeAllocated: ");
            var0.append(Debug.getNativeHeapAllocatedSize() / 1024L);
            var0.append(" kB\n");
            var0.append("NativeFree: ");
            var0.append(Debug.getNativeHeapFreeSize() / 1024L);
            var0.append(" kB\n");
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label169;
         }

         label170: {
            label171: {
               ActivityManager var2;
               try {
                  var2 = (ActivityManager)com.uc.crashsdk.a.g.a().getSystemService("activity");
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var36 = false;
                  break label171;
               }

               if (var2 == null) {
                  break label170;
               }

               label158:
               try {
                  MemoryInfo var34 = new MemoryInfo();
                  var2.getMemoryInfo(var34);
                  var0.append("availMem:   ");
                  var0.append(var34.availMem / 1024L);
                  var0.append(" kB\n");
                  var0.append("threshold:  ");
                  var0.append(var34.threshold / 1024L);
                  var0.append(" kB\n");
                  var0.append("lowMemory:  ");
                  var0.append(var34.lowMemory);
                  var0.append("\n");
                  break label170;
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var37 = false;
                  break label158;
               }
            }

            Throwable var1 = var10000;

            try {
               com.uc.crashsdk.a.g.a(var1);
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var38 = false;
               break label169;
            }
         }

         label151:
         try {
            return var0.toString();
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var39 = false;
            break label151;
         }
      }

      Throwable var33 = var10000;
      com.uc.crashsdk.a.g.a(var33);
      return "";
   }

   private static void g(OutputStream param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ldc_w "recent status:\n"
      // 004: ldc_w "UTF-8"
      // 007: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 00a: invokevirtual java/io/OutputStream.write ([B)V
      // 00d: goto 016
      // 010: astore 1
      // 011: aload 1
      // 012: aload 0
      // 013: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 016: getstatic com/uc/crashsdk/e.ag Z
      // 019: ifeq 026
      // 01c: ldc_w "LASTVER"
      // 01f: invokestatic com/uc/crashsdk/e.s (Ljava/lang/String;)Ljava/lang/String;
      // 022: astore 1
      // 023: goto 02a
      // 026: invokestatic com/uc/crashsdk/a.m ()Ljava/lang/String;
      // 029: astore 1
      // 02a: aload 0
      // 02b: getstatic java/util/Locale.US Ljava/util/Locale;
      // 02e: ldc_w "last version: '%s'\n"
      // 031: bipush 1
      // 032: anewarray 4
      // 035: dup
      // 036: bipush 0
      // 037: aload 1
      // 038: aastore
      // 039: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 03c: ldc_w "UTF-8"
      // 03f: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 042: invokevirtual java/io/OutputStream.write ([B)V
      // 045: goto 04e
      // 048: astore 1
      // 049: aload 1
      // 04a: aload 0
      // 04b: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 04e: getstatic com/uc/crashsdk/e.s Ljava/util/ArrayList;
      // 051: astore 1
      // 052: aload 1
      // 053: monitorenter
      // 054: getstatic com/uc/crashsdk/e.u Ljava/lang/String;
      // 057: ifnull 077
      // 05a: aload 0
      // 05b: getstatic java/util/Locale.US Ljava/util/Locale;
      // 05e: ldc_w "generating log: %s\n"
      // 061: bipush 1
      // 062: anewarray 4
      // 065: dup
      // 066: bipush 0
      // 067: getstatic com/uc/crashsdk/e.u Ljava/lang/String;
      // 06a: aastore
      // 06b: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 06e: ldc_w "UTF-8"
      // 071: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 074: invokevirtual java/io/OutputStream.write ([B)V
      // 077: getstatic com/uc/crashsdk/e.t I
      // 07a: ifgt 084
      // 07d: aload 1
      // 07e: invokevirtual java/util/ArrayList.size ()I
      // 081: ifle 0da
      // 084: aload 0
      // 085: getstatic java/util/Locale.US Ljava/util/Locale;
      // 088: ldc_w "generated %d logs, recent are:\n"
      // 08b: bipush 1
      // 08c: anewarray 4
      // 08f: dup
      // 090: bipush 0
      // 091: getstatic com/uc/crashsdk/e.t I
      // 094: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 097: aastore
      // 098: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 09b: ldc_w "UTF-8"
      // 09e: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 0a1: invokevirtual java/io/OutputStream.write ([B)V
      // 0a4: aload 1
      // 0a5: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 0a8: astore 2
      // 0a9: aload 2
      // 0aa: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0af: ifeq 0da
      // 0b2: aload 2
      // 0b3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b8: checkcast java/lang/String
      // 0bb: astore 3
      // 0bc: aload 0
      // 0bd: getstatic java/util/Locale.US Ljava/util/Locale;
      // 0c0: ldc_w "* %s\n"
      // 0c3: bipush 1
      // 0c4: anewarray 4
      // 0c7: dup
      // 0c8: bipush 0
      // 0c9: aload 3
      // 0ca: aastore
      // 0cb: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 0ce: ldc_w "UTF-8"
      // 0d1: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 0d4: invokevirtual java/io/OutputStream.write ([B)V
      // 0d7: goto 0a9
      // 0da: aload 1
      // 0db: monitorexit
      // 0dc: aload 0
      // 0dd: getstatic java/util/Locale.US Ljava/util/Locale;
      // 0e0: ldc_w "dumping all threads: %s\n"
      // 0e3: bipush 1
      // 0e4: anewarray 4
      // 0e7: dup
      // 0e8: bipush 0
      // 0e9: getstatic com/uc/crashsdk/e.v Z
      // 0ec: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ef: aastore
      // 0f0: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 0f3: ldc_w "UTF-8"
      // 0f6: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 0f9: invokevirtual java/io/OutputStream.write ([B)V
      // 0fc: getstatic com/uc/crashsdk/e.w Ljava/lang/String;
      // 0ff: ifnull 12d
      // 102: aload 0
      // 103: getstatic java/util/Locale.US Ljava/util/Locale;
      // 106: ldc_w "dumping threads: %s\n"
      // 109: bipush 1
      // 10a: anewarray 4
      // 10d: dup
      // 10e: bipush 0
      // 10f: getstatic com/uc/crashsdk/e.w Ljava/lang/String;
      // 112: aastore
      // 113: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 116: ldc_w "UTF-8"
      // 119: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 11c: invokevirtual java/io/OutputStream.write ([B)V
      // 11f: goto 12d
      // 122: astore 2
      // 123: aload 1
      // 124: monitorexit
      // 125: aload 2
      // 126: athrow
      // 127: astore 1
      // 128: aload 1
      // 129: aload 0
      // 12a: invokestatic com/uc/crashsdk/e.a (Ljava/lang/Throwable;Ljava/io/OutputStream;)V
      // 12d: aload 0
      // 12e: invokestatic com/uc/crashsdk/e.a (Ljava/io/OutputStream;)V
      // 131: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static long h(String var0) {
      Throwable var10000;
      label53: {
         Method var3;
         try {
            var3 = Class.forName("android.os.SystemProperties").getDeclaredMethod("getLong", String.class, long.class);
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label53;
         }

         if (var3 == null) {
            return 0L;
         }

         label44:
         try {
            var3.setAccessible(true);
            return (Long)var3.invoke(null, var0, 0L);
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var11 = false;
            break label44;
         }
      }

      Throwable var10 = var10000;
      com.uc.crashsdk.a.g.a(var10);
      return 0L;
   }

   public static String h() {
      String var0 = m;
      if (var0 != null) {
         return var0;
      } else {
         var0 = a(android.os.Process.myPid());
         m = var0;
         return var0;
      }
   }

   private static String i(String var0) {
      try {
         var0 = var0.replaceAll("[^0-9a-zA-Z-.]", "-");
      } finally {
         ;
      }

      return var0;
   }

   static boolean i() {
      return d;
   }

   private static String j(String var0) {
      String var3 = var0;
      if (var0 == null) {
         long var1 = System.currentTimeMillis();
         StringBuilder var4 = new StringBuilder();
         var4.append(String.valueOf(var1));
         var4.append(new Random().nextInt(65536));
         var3 = var4.toString();
      }

      return String.format(Locale.US, "%s%s_%s_%s_%s_%s_", P(), com.uc.crashsdk.g.R(), com.uc.crashsdk.g.T(), i(Build.MODEL), i(VERSION.RELEASE), var3);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void j() {
      try {
         ThreadPolicy var0 = StrictMode.getThreadPolicy();
         Builder var1 = new Builder(var0);
         StrictMode.setThreadPolicy(var1.permitNetwork().build());
      } catch (Throwable var3) {
         com.uc.crashsdk.a.g.a(var3);
         return;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String k() {
      String var1 = x;
      if (com.uc.crashsdk.a.g.a(var1)) {
         Object var17 = y;
         synchronized (var17){} // $VF: monitorenter 

         Throwable var10000;
         label117: {
            String var2;
            String var15;
            label116: {
               label115: {
                  try {
                     var2 = com.uc.crashsdk.b.i();
                     if (com.uc.crashsdk.g.P()) {
                        break label115;
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var10001 = false;
                     break label117;
                  }

                  var15 = "https://errlog.umeng.com/upload";
                  break label116;
               }

               var15 = "https://errlogos.umeng.com/upload";
            }

            label109:
            try {
               var15 = com.uc.crashsdk.a.g.a(var2, var15, true);
               x = var15;
               // $VF: monitorexit
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label109;
            }
         }

         while (true) {
            Throwable var16 = var10000;

            try {
               // $VF: monitorexit
               throw var16;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var19 = false;
               continue;
            }
         }
      } else {
         return var1;
      }
   }

   private static String k(String var0) {
      return String.format(Locale.US, "%s%s_%s_%s.log", d(), n(), Q(), var0);
   }

   private static String l(String var0) {
      if (com.uc.crashsdk.a.g.b(var0)) {
         int var1 = var0.indexOf(0);
         String var2 = var0;
         if (var1 >= 0) {
            var2 = var0.substring(0, var1);
         }

         return var2.trim();
      } else {
         return "";
      }
   }

   public static void l() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/e.y Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: aconst_null
      // 07: putstatic com/uc/crashsdk/e.x Ljava/lang/String;
      // 0a: aload 0
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 1
      // 0e: aload 0
      // 0f: monitorexit
      // 10: aload 1
      // 11: athrow
   }

   private static String m(String var0) {
      String var1 = com.uc.crashsdk.a.b.a(var0, com.uc.crashsdk.g.w(), com.uc.crashsdk.g.v());
      if (!var0.equals(var1)) {
         File var2 = new File(var0);
         if (var2.exists()) {
            var2.delete();
         }
      }

      return var1;
   }

   public static void m() {
      if (!ag) {
         com.uc.crashsdk.a.f.a(1, new com.uc.crashsdk.a.e(411), 1000L);
      }
   }

   static String n() {
      return a(new Date());
   }

   private static boolean[] n(String var0) {
      boolean var8 = com.uc.crashsdk.g.v();
      boolean var7 = com.uc.crashsdk.g.x();
      if (!var8 && !var7) {
         return new boolean[]{var8, var7};
      } else {
         label68: {
            if (!var0.endsWith(".tmp") && !var0.contains(".ec")) {
               int var2 = var0.lastIndexOf(File.separatorChar);
               int var1 = var2;
               if (var2 < 0) {
                  var1 = 0;
               }

               var2 = 0;
               int var4 = var1;

               int var3;
               do {
                  var4 = var0.indexOf(95, var4);
                  var1 = var4;
                  var3 = var2;
                  if (var4 >= 0) {
                     var3 = var2 + 1;
                     var1 = var4 + 1;
                  }

                  var4 = var1;
                  var2 = var3;
               } while (var1 >= 0);

               if (var3 == 8) {
                  String var9 = com.uc.crashsdk.g.w();
                  if (var0.endsWith(".log")) {
                     if (!com.uc.crashsdk.a.g.a(var9) && var0.indexOf(".log", var0.lastIndexOf(95)) == var0.lastIndexOf(".log")) {
                        return new boolean[]{var8, var7};
                     }
                     break label68;
                  }

                  if (!com.uc.crashsdk.a.g.a(var9) && var0.endsWith(var9)) {
                     break label68;
                  }
               }
            }

            boolean var5 = false;
            boolean var6 = false;
            return new boolean[]{var5, var6};
         }

         boolean var13 = false;
         return new boolean[]{var13, var7};
      }
   }

   public static void o() {
      b = System.currentTimeMillis();
   }

   private static boolean o(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic com/uc/crashsdk/e.r Ljava/lang/Object;
      // 003: astore 11
      // 005: aload 11
      // 007: monitorenter
      // 008: new java/lang/StringBuilder
      // 00b: astore 8
      // 00d: aload 8
      // 00f: invokespecial java/lang/StringBuilder.<init> ()V
      // 012: aload 8
      // 014: invokestatic com/uc/crashsdk/g.U ()Ljava/lang/String;
      // 017: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01a: pop
      // 01b: aload 8
      // 01d: ldc_w "customlog"
      // 020: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 023: pop
      // 024: aload 8
      // 026: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 029: astore 8
      // 02b: new java/io/File
      // 02e: astore 12
      // 030: aload 12
      // 032: aload 8
      // 034: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 037: aload 12
      // 039: sipush 1024
      // 03c: bipush 0
      // 03d: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/File;IZ)Ljava/lang/String;
      // 040: astore 8
      // 042: invokestatic java/lang/System.currentTimeMillis ()J
      // 045: lstore 5
      // 047: new java/lang/StringBuffer
      // 04a: astore 13
      // 04c: aload 13
      // 04e: invokespecial java/lang/StringBuffer.<init> ()V
      // 051: aload 8
      // 053: ifnull 10d
      // 056: aload 13
      // 058: aload 8
      // 05a: invokevirtual java/lang/StringBuffer.append (Ljava/lang/String;)Ljava/lang/StringBuffer;
      // 05d: pop
      // 05e: ldc_w "([^\\n\\r\\t\\s]+) (\\d+) (\\d+)"
      // 061: invokestatic java/util/regex/Pattern.compile (Ljava/lang/String;)Ljava/util/regex/Pattern;
      // 064: aload 13
      // 066: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 069: astore 8
      // 06b: bipush 0
      // 06c: istore 1
      // 06d: aload 8
      // 06f: iload 1
      // 070: invokevirtual java/util/regex/Matcher.find (I)Z
      // 073: ifeq 10d
      // 076: aload 0
      // 077: aload 8
      // 079: bipush 1
      // 07a: invokevirtual java/util/regex/Matcher.group (I)Ljava/lang/String;
      // 07d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 080: ifne 08c
      // 083: aload 8
      // 085: invokevirtual java/util/regex/Matcher.end ()I
      // 088: istore 1
      // 089: goto 06d
      // 08c: aload 8
      // 08e: bipush 2
      // 08f: invokevirtual java/util/regex/Matcher.group (I)Ljava/lang/String;
      // 092: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 095: lstore 3
      // 096: lload 5
      // 098: lload 3
      // 099: lsub
      // 09a: ldc2_w 86400000
      // 09d: lcmp
      // 09e: ifge 0b8
      // 0a1: aload 8
      // 0a3: bipush 3
      // 0a4: invokevirtual java/util/regex/Matcher.group (I)Ljava/lang/String;
      // 0a7: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 0aa: istore 1
      // 0ab: goto 0bd
      // 0ae: astore 9
      // 0b0: aload 9
      // 0b2: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 0b5: goto 0bb
      // 0b8: lload 5
      // 0ba: lstore 3
      // 0bb: bipush 0
      // 0bc: istore 1
      // 0bd: invokestatic com/uc/crashsdk/g.D ()I
      // 0c0: istore 2
      // 0c1: iload 2
      // 0c2: iflt 0d0
      // 0c5: iload 1
      // 0c6: iload 2
      // 0c7: if_icmplt 0d0
      // 0ca: bipush 1
      // 0cb: istore 7
      // 0cd: goto 0d3
      // 0d0: bipush 0
      // 0d1: istore 7
      // 0d3: getstatic java/util/Locale.US Ljava/util/Locale;
      // 0d6: ldc_w "%s %d %d"
      // 0d9: bipush 3
      // 0da: anewarray 4
      // 0dd: dup
      // 0de: bipush 0
      // 0df: aload 0
      // 0e0: aastore
      // 0e1: dup
      // 0e2: bipush 1
      // 0e3: lload 3
      // 0e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e7: aastore
      // 0e8: dup
      // 0e9: bipush 2
      // 0ea: iload 1
      // 0eb: bipush 1
      // 0ec: iadd
      // 0ed: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f0: aastore
      // 0f1: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 0f4: astore 9
      // 0f6: aload 13
      // 0f8: aload 8
      // 0fa: invokevirtual java/util/regex/Matcher.start ()I
      // 0fd: aload 8
      // 0ff: invokevirtual java/util/regex/Matcher.end ()I
      // 102: aload 9
      // 104: invokevirtual java/lang/StringBuffer.replace (IILjava/lang/String;)Ljava/lang/StringBuffer;
      // 107: pop
      // 108: bipush 1
      // 109: istore 1
      // 10a: goto 112
      // 10d: bipush 0
      // 10e: istore 1
      // 10f: bipush 0
      // 110: istore 7
      // 112: iload 1
      // 113: ifne 135
      // 116: aload 13
      // 118: getstatic java/util/Locale.US Ljava/util/Locale;
      // 11b: ldc_w "%s %d 1\n"
      // 11e: bipush 2
      // 11f: anewarray 4
      // 122: dup
      // 123: bipush 0
      // 124: aload 0
      // 125: aastore
      // 126: dup
      // 127: bipush 1
      // 128: lload 5
      // 12a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12d: aastore
      // 12e: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 131: invokevirtual java/lang/StringBuffer.append (Ljava/lang/String;)Ljava/lang/StringBuffer;
      // 134: pop
      // 135: aconst_null
      // 136: astore 10
      // 138: aconst_null
      // 139: astore 9
      // 13b: aload 9
      // 13d: astore 0
      // 13e: new java/io/FileWriter
      // 141: astore 8
      // 143: aload 9
      // 145: astore 0
      // 146: aload 8
      // 148: aload 12
      // 14a: invokespecial java/io/FileWriter.<init> (Ljava/io/File;)V
      // 14d: aload 13
      // 14f: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
      // 152: astore 0
      // 153: aload 8
      // 155: aload 0
      // 156: bipush 0
      // 157: aload 0
      // 158: invokevirtual java/lang/String.length ()I
      // 15b: invokevirtual java/io/FileWriter.write (Ljava/lang/String;II)V
      // 15e: aload 8
      // 160: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 163: goto 18f
      // 166: astore 9
      // 168: aload 8
      // 16a: astore 0
      // 16b: aload 9
      // 16d: astore 8
      // 16f: goto 195
      // 172: astore 9
      // 174: goto 182
      // 177: astore 8
      // 179: goto 195
      // 17c: astore 9
      // 17e: aload 10
      // 180: astore 8
      // 182: aload 8
      // 184: astore 0
      // 185: aload 9
      // 187: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 18a: aload 8
      // 18c: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 18f: aload 11
      // 191: monitorexit
      // 192: iload 7
      // 194: ireturn
      // 195: aload 0
      // 196: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 199: aload 8
      // 19b: athrow
      // 19c: astore 0
      // 19d: aload 11
      // 19f: monitorexit
      // 1a0: aload 0
      // 1a1: athrow
   }

   public static void p() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/e.B Ljava/lang/String;
      // 03: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/String;)Z
      // 06: ifne 0a
      // 09: return
      // 0a: aconst_null
      // 0b: astore 3
      // 0c: aconst_null
      // 0d: astore 2
      // 0e: aload 3
      // 0f: astore 1
      // 10: new java/io/File
      // 13: astore 4
      // 15: aload 3
      // 16: astore 1
      // 17: new java/lang/StringBuilder
      // 1a: astore 0
      // 1b: aload 3
      // 1c: astore 1
      // 1d: aload 0
      // 1e: invokespecial java/lang/StringBuilder.<init> ()V
      // 21: aload 3
      // 22: astore 1
      // 23: aload 0
      // 24: invokestatic com/uc/crashsdk/g.U ()Ljava/lang/String;
      // 27: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2a: pop
      // 2b: aload 3
      // 2c: astore 1
      // 2d: aload 0
      // 2e: ldc_w "unique"
      // 31: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 34: pop
      // 35: aload 3
      // 36: astore 1
      // 37: aload 4
      // 39: aload 0
      // 3a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3d: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 40: aload 2
      // 41: astore 0
      // 42: aload 3
      // 43: astore 1
      // 44: aload 4
      // 46: invokevirtual java/io/File.exists ()Z
      // 49: ifeq 82
      // 4c: aload 3
      // 4d: astore 1
      // 4e: aload 4
      // 50: bipush 48
      // 52: bipush 0
      // 53: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/File;IZ)Ljava/lang/String;
      // 56: astore 0
      // 57: aload 0
      // 58: ifnull 82
      // 5b: aload 0
      // 5c: invokevirtual java/lang/String.length ()I
      // 5f: bipush 36
      // 61: if_icmpeq 69
      // 64: aload 2
      // 65: astore 0
      // 66: goto 82
      // 69: aload 0
      // 6a: ldc_w "[^0-9a-zA-Z-]"
      // 6d: ldc_w "-"
      // 70: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 73: astore 1
      // 74: aload 1
      // 75: astore 0
      // 76: goto 82
      // 79: astore 1
      // 7a: goto bc
      // 7d: astore 1
      // 7e: aload 1
      // 7f: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 82: aload 0
      // 83: astore 1
      // 84: aload 0
      // 85: astore 2
      // 86: aload 0
      // 87: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/String;)Z
      // 8a: ifeq c2
      // 8d: aload 0
      // 8e: astore 1
      // 8f: invokestatic com/uc/crashsdk/b.G ()V
      // 92: aload 0
      // 93: astore 1
      // 94: invokestatic java/util/UUID.randomUUID ()Ljava/util/UUID;
      // 97: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 9a: astore 0
      // 9b: aload 0
      // 9c: astore 1
      // 9d: aload 0
      // 9e: astore 2
      // 9f: aload 0
      // a0: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/String;)Z
      // a3: ifne c2
      // a6: aload 0
      // a7: astore 1
      // a8: aload 4
      // aa: aload 0
      // ab: invokevirtual java/lang/String.getBytes ()[B
      // ae: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/File;[B)Z
      // b1: pop
      // b2: aload 0
      // b3: astore 2
      // b4: goto c2
      // b7: astore 2
      // b8: aload 1
      // b9: astore 0
      // ba: aload 2
      // bb: astore 1
      // bc: aload 1
      // bd: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // c0: aload 0
      // c1: astore 2
      // c2: aload 2
      // c3: putstatic com/uc/crashsdk/e.B Ljava/lang/String;
      // c6: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean p(String var0) {
      Object var8 = z;
      synchronized (var8){} // $VF: monitorenter 

      Throwable var10000;
      label1565: {
         Map var9;
         try {
            var9 = A;
         } catch (Throwable var219) {
            var10000 = var219;
            boolean var10001 = false;
            break label1565;
         }

         boolean var7 = false;
         if (var9 == null) {
            try {
               A = q(com.uc.crashsdk.a.g.a(com.uc.crashsdk.b.l(), "all:1", false));
            } catch (Throwable var218) {
               var10000 = var218;
               boolean var226 = false;
               break label1565;
            }
         }

         int var222;
         label1553: {
            label1552: {
               label1572: {
                  try {
                     if (A.containsKey("all")) {
                        var220 = A.get("all");
                        break label1572;
                     }
                  } catch (Throwable var213) {
                     var10000 = var213;
                     boolean var227 = false;
                     break label1565;
                  }

                  try {
                     if (A.containsKey(var0)) {
                        var220 = A.get(var0);
                        break label1572;
                     }
                  } catch (Throwable var217) {
                     var10000 = var217;
                     boolean var228 = false;
                     break label1565;
                  }

                  label1541: {
                     label1540: {
                        try {
                           if (!"java".equals(var0) && !"jni".equals(var0) && !"anr".equals(var0) && !"unexp".equals(var0)) {
                              break label1540;
                           }
                        } catch (Throwable var216) {
                           var10000 = var216;
                           boolean var229 = false;
                           break label1565;
                        }

                        var1 = true;
                        break label1541;
                     }

                     var1 = false;
                  }

                  if (var1) {
                     try {
                        if (A.containsKey("crash")) {
                           var220 = A.get("crash");
                           break label1572;
                        }
                     } catch (Throwable var215) {
                        var10000 = var215;
                        boolean var230 = false;
                        break label1565;
                     }
                  }

                  if (!var1) {
                     try {
                        if (A.containsKey("nocrash")) {
                           var220 = A.get("nocrash");
                           break label1572;
                        }
                     } catch (Throwable var214) {
                        var10000 = var214;
                        boolean var231 = false;
                        break label1565;
                     }
                  }

                  try {
                     if (!A.containsKey("other")) {
                        break label1552;
                     }

                     var220 = A.get("other");
                  } catch (Throwable var212) {
                     var10000 = var212;
                     boolean var232 = false;
                     break label1565;
                  }
               }

               try {
                  var222 = var220;
                  break label1553;
               } catch (Throwable var211) {
                  var10000 = var211;
                  boolean var233 = false;
                  break label1565;
               }
            }

            var222 = 1;
         }

         boolean var6;
         var6 = var7;
         label1504:
         if (var222 != 0) {
            long var4 = (long)var222;
            long var2 = var4;
            if (var4 < 0L) {
               var2 = 30L;
               if (var4 == -2L) {
                  var2 = 7L;
               } else if (var4 == -3L) {
                  var2 = 15L;
               } else if (var4 == -4L) {
                  var2 = 60L;
               }

               try {
                  var4 = com.uc.crashsdk.a.b();
               } catch (Throwable var209) {
                  var10000 = var209;
                  boolean var234 = false;
                  break label1565;
               }

               if (var4 == 0L) {
                  var4 = -1L;
               } else {
                  try {
                     var4 = (System.currentTimeMillis() - var4) / 86400000L;
                  } catch (Throwable var208) {
                     var10000 = var208;
                     boolean var235 = false;
                     break label1565;
                  }
               }

               if (var4 <= var2) {
                  var2 = 1L;
               } else {
                  var2 = var4 - var2;
               }
            }

            if (var2 != 1L && var2 > 0L) {
               var6 = var7;

               try {
                  if (System.currentTimeMillis() % var2 != 0L) {
                     break label1504;
                  }
               } catch (Throwable var210) {
                  var10000 = var210;
                  boolean var236 = false;
                  break label1565;
               }
            }

            var6 = true;
         }

         label1487:
         try {
            // $VF: monitorexit
            return var6;
         } catch (Throwable var207) {
            var10000 = var207;
            boolean var237 = false;
            break label1487;
         }
      }

      while (true) {
         Throwable var221 = var10000;

         try {
            // $VF: monitorexit
            throw var221;
         } catch (Throwable var206) {
            var10000 = var206;
            boolean var238 = false;
            continue;
         }
      }
   }

   public static String q() {
      return B;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Map<String, Integer> q(String var0) {
      HashMap var5 = new HashMap();
      String[] var6 = var0.split("\\|", 30);
      int var4 = var6.length;

      for (int var1 = 0; var1 < var4; var1++) {
         String[] var7 = var6[var1].split(":", 3);
         if (var7.length == 2) {
            var0 = var7[0].trim();
            if (!com.uc.crashsdk.a.g.a(var0)) {
               byte var3 = 1;

               int var2;
               label43:
               try {
                  var2 = Integer.parseInt(var7[1].trim(), 10);
               } catch (Throwable var9) {
                  com.uc.crashsdk.a.g.a(var9);
                  var2 = var3;
                  break label43;
               }

               var5.put(var0, var2);
            }
         }
      }

      return var5;
   }

   static void r() {
      O = false;
      if (!com.uc.crashsdk.b.B()) {
         com.uc.crashsdk.a.f.a(3, new com.uc.crashsdk.a.e(416), 11000L);
      }

      if (!V()) {
         N = 0;
         X();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void r(String var0) {
      if (com.uc.crashsdk.g.q()) {
         label65:
         try {
            ab();
         } catch (Throwable var8) {
            com.uc.crashsdk.a.g.a(var8);
            break label65;
         }

         if (var0 != null && !"".equals(var0)) {
            try {
               String var2 = com.uc.crashsdk.g.W();
               File var1 = new File(var2);
               if (!var1.exists()) {
                  var1.mkdirs();
               }

               StringBuilder var9 = new StringBuilder("copy log to: ");
               var9.append(var1);
               com.uc.crashsdk.a.a.a("crashsdk", var9.toString());
               File var10 = new File(var0);
               com.uc.crashsdk.a.g.a(var10, var1);
            } catch (Throwable var7) {
               com.uc.crashsdk.a.g.a(var7);
               return;
            }
         }
      }
   }

   private static String s(String var0) {
      return String.format("$^%s^$", var0);
   }

   public static void s() {
      T = Thread.getDefaultUncaughtExceptionHandler();
      Thread.setDefaultUncaughtExceptionHandler(new e());
   }

   public static void t() {
      Thread.setDefaultUncaughtExceptionHandler(T);
   }

   static boolean u() {
      return c.get() || aa();
   }

   public static Throwable v() {
      return U;
   }

   public static int w() {
      return com.uc.crashsdk.b.I() == 5 ? Z : 100;
   }

   public static void x() {
      long var1 = (long)com.uc.crashsdk.g.o();
      if (var1 >= 0L) {
         boolean var0;
         if (com.uc.crashsdk.b.I() == 5) {
            var0 = true;
         } else {
            var0 = false;
         }

         com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(401));
         if (var0) {
            com.uc.crashsdk.a.e var3 = new com.uc.crashsdk.a.e(402);
            X = var3;
            com.uc.crashsdk.a.f.a(0, var3, var1);
         }
      }
   }

   static void y() {
      if (com.uc.crashsdk.b.c && com.uc.crashsdk.a.c && !com.uc.crashsdk.a.f.b(aa)) {
         com.uc.crashsdk.a.f.a(0, aa, 1000L);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean z() {
      Object var0 = Y;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label135: {
         Runnable var1;
         try {
            var1 = X;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label135;
         }

         if (var1 != null) {
            try {
               if (!W) {
                  com.uc.crashsdk.a.f.a(var1);
                  X = null;
                  // $VF: monitorexit
                  return true;
               }
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var23 = false;
               break label135;
            }
         }

         label124:
         try {
            // $VF: monitorexit
            return false;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var24 = false;
            break label124;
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

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(Thread var1, Throwable var2, boolean var3) {
      boolean var5;
      if ((!ag || !com.uc.crashsdk.b.d) && !com.uc.crashsdk.b.L()) {
         var5 = false;
      } else {
         var5 = true;
      }

      int var4;
      long var9;
      Throwable var22421;
      label114728: {
         label114729: {
            label114715: {
               label114714: {
                  Throwable var10000;
                  label114730: {
                     label114731: {
                        try {
                           if (c.getAndSet(true) && android.os.Process.myPid() > 0) {
                              com.uc.crashsdk.a.a.d("DEBUG", "another thread is generating java report!");
                              com.uc.crashsdk.a.a.d("DEBUG", "current thread exception is:");
                              a(var2);
                              break label114731;
                           }
                        } catch (Throwable var22366) {
                           var10000 = var22366;
                           boolean var10001 = false;
                           break label114730;
                        }

                        try {
                           U = var2;
                        } catch (Throwable var22365) {
                           var10000 = var22365;
                           boolean var22464 = false;
                           break label114730;
                        }

                        if (!var5) {
                           try {
                              if (!com.uc.crashsdk.a.d.e()) {
                                 com.uc.crashsdk.a.a.c("DEBUG", com.uc.crashsdk.a.d.b());
                                 break label114729;
                              }
                           } catch (Throwable var22364) {
                              var10000 = var22364;
                              boolean var22465 = false;
                              break label114730;
                           }
                        }

                        try {
                           StringBuilder var14 = new StringBuilder("encryptLog: ");
                           var14.append(com.uc.crashsdk.g.x());
                           var14.append(", zipCrashLog: ");
                           var14.append(com.uc.crashsdk.g.x());
                           com.uc.crashsdk.a.a.d("DEBUG", var14.toString());
                           if (com.uc.crashsdk.g.a != null) {
                              com.uc.crashsdk.a.a.d("DEBUG", "the set zip log to false stack is:");
                              com.uc.crashsdk.g.a.printStackTrace();
                           }
                        } catch (Throwable var22363) {
                           var10000 = var22363;
                           boolean var22466 = false;
                           break label114730;
                        }

                        try {
                           if (com.uc.crashsdk.g.b != null) {
                              com.uc.crashsdk.a.a.d("DEBUG", "the set encrypt to true stack is:");
                              com.uc.crashsdk.g.b.printStackTrace();
                           }
                        } catch (Throwable var22362) {
                           var10000 = var22362;
                           boolean var22467 = false;
                           break label114730;
                        }

                        try {
                           com.uc.crashsdk.a.a.d("DEBUG", "begin to generate java report");
                        } catch (Throwable var22361) {
                           var10000 = var22361;
                           boolean var22468 = false;
                           break label114730;
                        }

                        try {
                           this.N();
                        } catch (Throwable var22360) {
                           var22421 = var22360;

                           label114684:
                           try {
                              com.uc.crashsdk.a.g.a(var22421);
                              break label114684;
                           } catch (Throwable var22359) {
                              var10000 = var22359;
                              boolean var22469 = false;
                              break label114730;
                           }
                        }

                        boolean var13;
                        try {
                           var13 = com.uc.crashsdk.g.t();
                        } finally {
                           ;
                        }

                        label114680: {
                           label114732: {
                              label114733: {
                                 String var15;
                                 try {
                                    var15 = com.uc.crashsdk.g.g();
                                 } catch (Throwable var22358) {
                                    var10000 = var22358;
                                    boolean var22470 = false;
                                    break label114733;
                                 }

                                 label114674: {
                                    if (var15 != null) {
                                       var22409 = var15;

                                       try {
                                          if (!var15.equals("")) {
                                             break label114674;
                                          }
                                       } catch (Throwable var22357) {
                                          var10000 = var22357;
                                          boolean var22471 = false;
                                          break label114733;
                                       }
                                    }

                                    try {
                                       var22409 = k(S());
                                    } catch (Throwable var22356) {
                                       var10000 = var22356;
                                       boolean var22472 = false;
                                       break label114733;
                                    }
                                 }

                                 label114666:
                                 try {
                                    StringBuilder var22439 = new StringBuilder();
                                    var22439.append(com.uc.crashsdk.g.V());
                                    var22439.append(var22409);
                                    var22412 = var22439.toString();
                                    break label114732;
                                 } catch (Throwable var22355) {
                                    var10000 = var22355;
                                    boolean var22473 = false;
                                    break label114666;
                                 }
                              }

                              var22421 = var10000;

                              try {
                                 StringBuilder var22438 = new StringBuilder("get java log name failed: ");
                                 var22438.append(var22421);
                                 com.uc.crashsdk.a.a.d("DEBUG", var22438.toString());
                                 a(var22421);
                                 StringBuilder var22411 = new StringBuilder("original exception is: ");
                                 var22411.append(var2);
                                 com.uc.crashsdk.a.a.d("DEBUG", var22411.toString());
                                 a(var2);
                              } catch (Throwable var22354) {
                                 var10000 = var22354;
                                 boolean var22474 = false;
                                 break label114730;
                              }

                              var22412 = null;
                              var4 = 1;
                              break label114680;
                           }

                           var4 = 0;
                        }

                        label114642: {
                           label114757: {
                              long var11;
                              if (!var5) {
                                 label114737: {
                                    label114738: {
                                       try {
                                          com.uc.crashsdk.g.a();
                                       } catch (Throwable var22349) {
                                          var10000 = var22349;
                                          boolean var22493 = false;
                                          break label114738;
                                       }

                                       label114634: {
                                          try {
                                             if (com.uc.crashsdk.b.B()) {
                                                com.uc.crashsdk.f.a(3);
                                                break label114737;
                                             }
                                          } catch (Throwable var22350) {
                                             var10000 = var22350;
                                             boolean var22494 = false;
                                             break label114634;
                                          }

                                          label114625:
                                          try {
                                             com.uc.crashsdk.f.a(4);
                                             break label114737;
                                          } catch (Throwable var22348) {
                                             var10000 = var22348;
                                             boolean var22495 = false;
                                             break label114625;
                                          }
                                       }

                                       Throwable var22440 = var10000;

                                       label114622:
                                       try {
                                          com.uc.crashsdk.a.g.a(var22440);
                                          break label114737;
                                       } catch (Throwable var22347) {
                                          var10000 = var22347;
                                          boolean var22496 = false;
                                          break label114622;
                                       }
                                    }

                                    Throwable var22441 = var10000;

                                    try {
                                       com.uc.crashsdk.a.g.a(var22441);
                                    } catch (Throwable var22342) {
                                       var10000 = var22342;
                                       boolean var22497 = false;
                                       break label114642;
                                    }
                                 }

                                 try {
                                    File var22443 = new File(com.uc.crashsdk.b.b());
                                    var22443.createNewFile();
                                 } catch (Throwable var22346) {
                                    Throwable var22442 = var22346;

                                    label114590:
                                    try {
                                       com.uc.crashsdk.a.g.a(var22442);
                                       break label114590;
                                    } catch (Throwable var22341) {
                                       var10000 = var22341;
                                       boolean var22498 = false;
                                       break label114642;
                                    }
                                 }

                                 if (var13) {
                                    try {
                                       com.uc.crashsdk.a.a.d("DEBUG", "omit java crash");
                                    } catch (Throwable var22312) {
                                       var10000 = var22312;
                                       boolean var22539 = false;
                                       break label114642;
                                    }

                                    label114298: {
                                       if (var3) {
                                          try {
                                             var3 = com.uc.crashsdk.g.r();
                                          } catch (Throwable var22274) {
                                             var4 = (boolean)0;
                                             com.uc.crashsdk.a.g.a(var22274);
                                             break label114298;
                                          }

                                          if (var3 && !var5) {
                                             try {
                                                a(true, false);
                                             } finally {
                                                ;
                                             }

                                             var4 = (boolean)1;
                                             break label114298;
                                          }
                                       }

                                       var4 = (boolean)0;
                                    }

                                    if (!var4 && !var5) {
                                       b(false);
                                    }

                                    label114288:
                                    try {
                                       com.uc.crashsdk.f.c(false);
                                    } catch (Throwable var22273) {
                                       com.uc.crashsdk.a.g.a(var22273);
                                       break label114288;
                                    }

                                    label114285: {
                                       label114740: {
                                          try {
                                             var3 = com.uc.crashsdk.g.i();
                                          } catch (Throwable var22272) {
                                             var10000 = var22272;
                                             boolean var22540 = false;
                                             break label114740;
                                          }

                                          label114280: {
                                             try {
                                                if (com.uc.crashsdk.a.d.e()) {
                                                   break label114280;
                                                }
                                             } catch (Throwable var22271) {
                                                var10000 = var22271;
                                                boolean var22541 = false;
                                                break label114740;
                                             }

                                             var3 = true;
                                          }

                                          try {
                                             StringBuilder var22426 = new StringBuilder("Call java default handler: ");
                                             var22426.append(var3);
                                             com.uc.crashsdk.a.a.a("crashsdk", var22426.toString());
                                          } catch (Throwable var22270) {
                                             var10000 = var22270;
                                             boolean var22542 = false;
                                             break label114740;
                                          }

                                          if (var3) {
                                             try {
                                                var22427 = T;
                                             } catch (Throwable var22269) {
                                                var10000 = var22269;
                                                boolean var22543 = false;
                                                break label114740;
                                             }

                                             if (var22427 != null) {
                                                try {
                                                   var22427.uncaughtException(var1, var2);
                                                } catch (Throwable var22268) {
                                                   var10000 = var22268;
                                                   boolean var22544 = false;
                                                   break label114740;
                                                }
                                             }
                                          }

                                          try {
                                             if (!com.uc.crashsdk.b.B()) {
                                                break label114285;
                                             }
                                          } catch (Throwable var22267) {
                                             var10000 = var22267;
                                             boolean var22545 = false;
                                             break label114740;
                                          }

                                          if (var5) {
                                             break label114285;
                                          }

                                          label114261:
                                          try {
                                             com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
                                             break label114285;
                                          } catch (Throwable var22266) {
                                             var10000 = var22266;
                                             boolean var22546 = false;
                                             break label114261;
                                          }
                                       }

                                       Throwable var22371 = var10000;
                                       com.uc.crashsdk.a.g.a(var22371);
                                    }

                                    V = true;
                                    if (android.os.Process.myPid() > 0) {
                                       android.os.Process.killProcess(android.os.Process.myPid());
                                    }

                                    return;
                                 }

                                 try {
                                    if (!d("java")) {
                                       com.uc.crashsdk.a.a.d("DEBUG", "java log sample miss");
                                       break label114715;
                                    }
                                 } catch (Throwable var22345) {
                                    var10000 = var22345;
                                    boolean var22499 = false;
                                    break label114642;
                                 }

                                 var11 = 0L;
                              } else {
                                 if (var13) {
                                    var22412 = "omit";

                                    try {
                                       com.uc.crashsdk.a.a.d("DEBUG", "omit java crash");
                                    } catch (Throwable var22343) {
                                       var10000 = var22343;
                                       boolean var22475 = false;
                                       break label114642;
                                    }
                                 }

                                 long var7;
                                 label114603: {
                                    try {
                                       if (com.uc.crashsdk.b.d) {
                                          var7 = JNIBridge.nativeClientCreateConnection(var22412, "java", null, 0);
                                          break label114603;
                                       }
                                    } catch (Throwable var22344) {
                                       var10000 = var22344;
                                       boolean var22476 = false;
                                       break label114642;
                                    }

                                    var7 = 0L;
                                 }

                                 long var22580;
                                 int var6 = (var22580 = var7 - 0L) == 0L ? 0 : (var22580 < 0L ? -1 : 1);
                                 if (!var6) {
                                    var9 = var7;

                                    try {
                                       com.uc.crashsdk.a.a.d("DEBUG", "skip java crash:");
                                    } catch (Throwable var22337) {
                                       var10000 = var22337;
                                       boolean var22484 = false;
                                       break label114757;
                                    }

                                    var9 = var7;

                                    try {
                                       a(var2);
                                    } catch (Throwable var22313) {
                                       var10000 = var22313;
                                       boolean var22485 = false;
                                       break label114757;
                                    }

                                    if (var6 && com.uc.crashsdk.b.d) {
                                       JNIBridge.nativeClientCloseConnection(var7);
                                    }

                                    label114384: {
                                       if (var3) {
                                          try {
                                             var3 = com.uc.crashsdk.g.r();
                                          } catch (Throwable var22292) {
                                             var4 = (boolean)0;
                                             com.uc.crashsdk.a.g.a(var22292);
                                             break label114384;
                                          }

                                          if (var3 && !var5) {
                                             try {
                                                a(true, false);
                                             } finally {
                                                ;
                                             }

                                             var4 = (boolean)1;
                                             break label114384;
                                          }
                                       }

                                       var4 = (boolean)0;
                                    }

                                    if (!var4 && !var5) {
                                       b(false);
                                    }

                                    label114374:
                                    try {
                                       com.uc.crashsdk.f.c(false);
                                    } catch (Throwable var22291) {
                                       com.uc.crashsdk.a.g.a(var22291);
                                       break label114374;
                                    }

                                    label114371: {
                                       label114742: {
                                          try {
                                             var3 = com.uc.crashsdk.g.i();
                                          } catch (Throwable var22290) {
                                             var10000 = var22290;
                                             boolean var22486 = false;
                                             break label114742;
                                          }

                                          label114366: {
                                             try {
                                                if (com.uc.crashsdk.a.d.e()) {
                                                   break label114366;
                                                }
                                             } catch (Throwable var22289) {
                                                var10000 = var22289;
                                                boolean var22487 = false;
                                                break label114742;
                                             }

                                             var3 = true;
                                          }

                                          try {
                                             StringBuilder var22415 = new StringBuilder("Call java default handler: ");
                                             var22415.append(var3);
                                             com.uc.crashsdk.a.a.a("crashsdk", var22415.toString());
                                          } catch (Throwable var22288) {
                                             var10000 = var22288;
                                             boolean var22488 = false;
                                             break label114742;
                                          }

                                          if (var3) {
                                             try {
                                                var22416 = T;
                                             } catch (Throwable var22287) {
                                                var10000 = var22287;
                                                boolean var22489 = false;
                                                break label114742;
                                             }

                                             if (var22416 != null) {
                                                try {
                                                   var22416.uncaughtException(var1, var2);
                                                } catch (Throwable var22286) {
                                                   var10000 = var22286;
                                                   boolean var22490 = false;
                                                   break label114742;
                                                }
                                             }
                                          }

                                          try {
                                             if (!com.uc.crashsdk.b.B()) {
                                                break label114371;
                                             }
                                          } catch (Throwable var22285) {
                                             var10000 = var22285;
                                             boolean var22491 = false;
                                             break label114742;
                                          }

                                          if (var5) {
                                             break label114371;
                                          }

                                          label114347:
                                          try {
                                             com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
                                             break label114371;
                                          } catch (Throwable var22284) {
                                             var10000 = var22284;
                                             boolean var22492 = false;
                                             break label114347;
                                          }
                                       }

                                       Throwable var22368 = var10000;
                                       com.uc.crashsdk.a.g.a(var22368);
                                    }

                                    V = true;
                                    if (android.os.Process.myPid() > 0) {
                                       android.os.Process.killProcess(android.os.Process.myPid());
                                    }

                                    return;
                                 }

                                 var11 = var7;
                                 if (var13) {
                                    if (var6 && com.uc.crashsdk.b.d) {
                                       JNIBridge.nativeClientCloseConnection(var7);
                                    }

                                    label114428: {
                                       if (var3) {
                                          try {
                                             var3 = com.uc.crashsdk.g.r();
                                          } catch (Throwable var22301) {
                                             var4 = (boolean)0;
                                             com.uc.crashsdk.a.g.a(var22301);
                                             break label114428;
                                          }

                                          if (var3 && !var5) {
                                             try {
                                                a(true, false);
                                             } finally {
                                                ;
                                             }

                                             var4 = (boolean)1;
                                             break label114428;
                                          }
                                       }

                                       var4 = (boolean)0;
                                    }

                                    if (!var4 && !var5) {
                                       b(false);
                                    }

                                    label114418:
                                    try {
                                       com.uc.crashsdk.f.c(false);
                                    } catch (Throwable var22300) {
                                       com.uc.crashsdk.a.g.a(var22300);
                                       break label114418;
                                    }

                                    label114415: {
                                       label114744: {
                                          try {
                                             var3 = com.uc.crashsdk.g.i();
                                          } catch (Throwable var22299) {
                                             var10000 = var22299;
                                             boolean var22477 = false;
                                             break label114744;
                                          }

                                          label114410: {
                                             try {
                                                if (com.uc.crashsdk.a.d.e()) {
                                                   break label114410;
                                                }
                                             } catch (Throwable var22298) {
                                                var10000 = var22298;
                                                boolean var22478 = false;
                                                break label114744;
                                             }

                                             var3 = true;
                                          }

                                          try {
                                             StringBuilder var22413 = new StringBuilder("Call java default handler: ");
                                             var22413.append(var3);
                                             com.uc.crashsdk.a.a.a("crashsdk", var22413.toString());
                                          } catch (Throwable var22297) {
                                             var10000 = var22297;
                                             boolean var22479 = false;
                                             break label114744;
                                          }

                                          if (var3) {
                                             try {
                                                var22414 = T;
                                             } catch (Throwable var22296) {
                                                var10000 = var22296;
                                                boolean var22480 = false;
                                                break label114744;
                                             }

                                             if (var22414 != null) {
                                                try {
                                                   var22414.uncaughtException(var1, var2);
                                                } catch (Throwable var22295) {
                                                   var10000 = var22295;
                                                   boolean var22481 = false;
                                                   break label114744;
                                                }
                                             }
                                          }

                                          try {
                                             if (!com.uc.crashsdk.b.B()) {
                                                break label114415;
                                             }
                                          } catch (Throwable var22294) {
                                             var10000 = var22294;
                                             boolean var22482 = false;
                                             break label114744;
                                          }

                                          if (var5) {
                                             break label114415;
                                          }

                                          label114391:
                                          try {
                                             com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
                                             break label114415;
                                          } catch (Throwable var22293) {
                                             var10000 = var22293;
                                             boolean var22483 = false;
                                             break label114391;
                                          }
                                       }

                                       Throwable var22367 = var10000;
                                       com.uc.crashsdk.a.g.a(var22367);
                                    }

                                    V = true;
                                    if (android.os.Process.myPid() > 0) {
                                       android.os.Process.killProcess(android.os.Process.myPid());
                                    }

                                    return;
                                 }
                              }

                              var9 = var11;

                              try {
                                 var13 = var2 instanceof OutOfMemoryError;
                              } catch (Throwable var22340) {
                                 var10000 = var22340;
                                 boolean var22500 = false;
                                 break label114757;
                              }

                              var9 = var11;

                              try {
                                 a(var2, var22412, var11, var13);
                              } catch (Throwable var22339) {
                                 var10000 = var22339;
                                 boolean var22501 = false;
                                 break label114757;
                              }

                              var9 = var11;

                              try {
                                 com.uc.crashsdk.a.a.d("DEBUG", "generate java report finished");
                              } catch (Throwable var22338) {
                                 var10000 = var22338;
                                 boolean var22502 = false;
                                 break label114757;
                              }

                              var9 = var11;

                              label114563: {
                                 try {
                                    if (com.uc.crashsdk.b.L()) {
                                       break label114563;
                                    }
                                 } catch (Throwable var22336) {
                                    var10000 = var22336;
                                    boolean var22503 = false;
                                    break label114757;
                                 }

                                 label114559:
                                 if (var13) {
                                    var9 = var11;

                                    try {
                                       if (!com.uc.crashsdk.g.j()) {
                                          break label114559;
                                       }
                                    } catch (Throwable var22335) {
                                       var10000 = var22335;
                                       boolean var22504 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    File var22444;
                                    try {
                                       var22444 = new File;
                                    } catch (Throwable var22332) {
                                       var10000 = var22332;
                                       boolean var22505 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22444./* $VF: Unable to resugar constructor */<init>(var22412);
                                    } catch (Throwable var22331) {
                                       var10000 = var22331;
                                       boolean var22506 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22417 = var22444.getName();
                                    } catch (Throwable var22330) {
                                       var10000 = var22330;
                                       boolean var22507 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    String var16;
                                    try {
                                       var16 = com.uc.crashsdk.g.W();
                                    } catch (Throwable var22329) {
                                       var10000 = var22329;
                                       boolean var22508 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22444 = new File;
                                    } catch (Throwable var22328) {
                                       var10000 = var22328;
                                       boolean var22509 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22444./* $VF: Unable to resugar constructor */<init>(var16);
                                    } catch (Throwable var22327) {
                                       var10000 = var22327;
                                       boolean var22510 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    label114746: {
                                       try {
                                          if (var22444.exists()) {
                                             break label114746;
                                          }
                                       } catch (Throwable var22334) {
                                          var10000 = var22334;
                                          boolean var22511 = false;
                                          break label114757;
                                       }

                                       var9 = var11;

                                       try {
                                          var22444.mkdirs();
                                       } catch (Throwable var22326) {
                                          var10000 = var22326;
                                          boolean var22512 = false;
                                          break label114757;
                                       }
                                    }

                                    var9 = var11;

                                    try {
                                       var22446 = String.format(Locale.US, "%s%s.hprof", var16, var22417);
                                    } catch (Throwable var22325) {
                                       var10000 = var22325;
                                       boolean var22513 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22418 = new StringBuilder;
                                    } catch (Throwable var22324) {
                                       var10000 = var22324;
                                       boolean var22514 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22418./* $VF: Unable to resugar constructor */<init>("begin dump hprof: ");
                                    } catch (Throwable var22323) {
                                       var10000 = var22323;
                                       boolean var22515 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22418.append(var22446);
                                    } catch (Throwable var22322) {
                                       var10000 = var22322;
                                       boolean var22516 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       com.uc.crashsdk.a.a.d("DEBUG", var22418.toString());
                                    } catch (Throwable var22321) {
                                       var10000 = var22321;
                                       boolean var22517 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    long var22405;
                                    try {
                                       var22405 = System.currentTimeMillis();
                                    } catch (Throwable var22320) {
                                       var10000 = var22320;
                                       boolean var22518 = false;
                                       break label114757;
                                    }

                                    try {
                                       Debug.dumpHprofData(var22446);
                                    } catch (Throwable var22333) {
                                       var22421 = var22333;
                                       var9 = var11;

                                       label114505:
                                       try {
                                          com.uc.crashsdk.a.g.a(var22421);
                                          break label114505;
                                       } catch (Throwable var22319) {
                                          var10000 = var22319;
                                          boolean var22519 = false;
                                          break label114757;
                                       }
                                    }

                                    var9 = var11;

                                    try {
                                       var22420 = new StringBuilder;
                                    } catch (Throwable var22318) {
                                       var10000 = var22318;
                                       boolean var22520 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22420./* $VF: Unable to resugar constructor */<init>("end dump hprof, use ");
                                    } catch (Throwable var22317) {
                                       var10000 = var22317;
                                       boolean var22521 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22420.append(System.currentTimeMillis() - var22405);
                                    } catch (Throwable var22316) {
                                       var10000 = var22316;
                                       boolean var22522 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       var22420.append(" ms");
                                    } catch (Throwable var22315) {
                                       var10000 = var22315;
                                       boolean var22523 = false;
                                       break label114757;
                                    }

                                    var9 = var11;

                                    try {
                                       com.uc.crashsdk.a.a.d("DEBUG", var22420.toString());
                                    } catch (Throwable var22314) {
                                       var10000 = var22314;
                                       boolean var22524 = false;
                                       break label114757;
                                    }
                                 }
                              }

                              if (var11 != 0L && com.uc.crashsdk.b.d) {
                                 JNIBridge.nativeClientCloseConnection(var11);
                              }

                              label114473: {
                                 if (var3) {
                                    try {
                                       var3 = com.uc.crashsdk.g.r();
                                    } catch (Throwable var22310) {
                                       var4 = (boolean)0;
                                       com.uc.crashsdk.a.g.a(var22310);
                                       break label114473;
                                    }

                                    if (var3 && !var5) {
                                       try {
                                          a(true, false);
                                       } finally {
                                          ;
                                       }

                                       var4 = (boolean)1;
                                       break label114473;
                                    }
                                 }

                                 var4 = (boolean)0;
                              }

                              if (!var4 && !var5) {
                                 b(false);
                              }

                              label114463:
                              try {
                                 com.uc.crashsdk.f.c(false);
                              } catch (Throwable var22309) {
                                 com.uc.crashsdk.a.g.a(var22309);
                                 break label114463;
                              }

                              label114460: {
                                 label114747: {
                                    try {
                                       var3 = com.uc.crashsdk.g.i();
                                    } catch (Throwable var22308) {
                                       var10000 = var22308;
                                       boolean var22525 = false;
                                       break label114747;
                                    }

                                    label114455: {
                                       try {
                                          if (com.uc.crashsdk.a.d.e()) {
                                             break label114455;
                                          }
                                       } catch (Throwable var22307) {
                                          var10000 = var22307;
                                          boolean var22526 = false;
                                          break label114747;
                                       }

                                       var3 = true;
                                    }

                                    try {
                                       StringBuilder var22422 = new StringBuilder("Call java default handler: ");
                                       var22422.append(var3);
                                       com.uc.crashsdk.a.a.a("crashsdk", var22422.toString());
                                    } catch (Throwable var22306) {
                                       var10000 = var22306;
                                       boolean var22527 = false;
                                       break label114747;
                                    }

                                    if (var3) {
                                       try {
                                          var22423 = T;
                                       } catch (Throwable var22305) {
                                          var10000 = var22305;
                                          boolean var22528 = false;
                                          break label114747;
                                       }

                                       if (var22423 != null) {
                                          try {
                                             var22423.uncaughtException(var1, var2);
                                          } catch (Throwable var22304) {
                                             var10000 = var22304;
                                             boolean var22529 = false;
                                             break label114747;
                                          }
                                       }
                                    }

                                    try {
                                       if (!com.uc.crashsdk.b.B()) {
                                          break label114460;
                                       }
                                    } catch (Throwable var22303) {
                                       var10000 = var22303;
                                       boolean var22530 = false;
                                       break label114747;
                                    }

                                    if (var5) {
                                       break label114460;
                                    }

                                    label114436:
                                    try {
                                       com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
                                       break label114460;
                                    } catch (Throwable var22302) {
                                       var10000 = var22302;
                                       boolean var22531 = false;
                                       break label114436;
                                    }
                                 }

                                 Throwable var22369 = var10000;
                                 com.uc.crashsdk.a.g.a(var22369);
                              }

                              V = true;
                              if (android.os.Process.myPid() > 0) {
                                 android.os.Process.killProcess(android.os.Process.myPid());
                              }

                              return;
                           }

                           var22421 = var10000;
                           break label114728;
                        }

                        var22421 = var10000;
                        break label114714;
                     }

                     var4 = 0;

                     int var22404;
                     do {
                        boolean var22407;
                        try {
                           var22407 = V;
                        } catch (Throwable var22351) {
                           var10000 = var22351;
                           boolean var22554 = false;
                           break label114730;
                        }

                        if (var22407) {
                           break;
                        }

                        try {
                           Thread.sleep(1000L);
                        } catch (Throwable var22353) {
                           var22421 = var22353;

                           label114646:
                           try {
                              com.uc.crashsdk.a.g.a(var22421);
                              break label114646;
                           } catch (Throwable var22352) {
                              var10000 = var22352;
                              boolean var22555 = false;
                              break label114730;
                           }
                        }

                        var22404 = var4 + 1;
                        var4 = var22404;
                     } while (var22404 < 4);

                     try {
                        android.os.Process.killProcess(android.os.Process.myPid());
                     } catch (Throwable var22311) {
                        var10000 = var22311;
                        boolean var22556 = false;
                        break label114730;
                     }

                     label114212: {
                        if (var3) {
                           try {
                              var3 = com.uc.crashsdk.g.r();
                           } catch (Throwable var22256) {
                              var22403 = false;
                              com.uc.crashsdk.a.g.a(var22256);
                              break label114212;
                           }

                           if (var3 && !var5) {
                              try {
                                 a(true, false);
                              } finally {
                                 ;
                              }

                              var22403 = true;
                              break label114212;
                           }
                        }

                        var22403 = false;
                     }

                     if (!var22403 && !var5) {
                        b(false);
                     }

                     label114202:
                     try {
                        com.uc.crashsdk.f.c(false);
                     } catch (Throwable var22255) {
                        com.uc.crashsdk.a.g.a(var22255);
                        break label114202;
                     }

                     label114199: {
                        label114749: {
                           try {
                              var3 = com.uc.crashsdk.g.i();
                           } catch (Throwable var22254) {
                              var10000 = var22254;
                              boolean var22573 = false;
                              break label114749;
                           }

                           label114194: {
                              try {
                                 if (com.uc.crashsdk.a.d.e()) {
                                    break label114194;
                                 }
                              } catch (Throwable var22253) {
                                 var10000 = var22253;
                                 boolean var22574 = false;
                                 break label114749;
                              }

                              var3 = true;
                           }

                           try {
                              StringBuilder var22436 = new StringBuilder("Call java default handler: ");
                              var22436.append(var3);
                              com.uc.crashsdk.a.a.a("crashsdk", var22436.toString());
                           } catch (Throwable var22252) {
                              var10000 = var22252;
                              boolean var22575 = false;
                              break label114749;
                           }

                           if (var3) {
                              try {
                                 var22437 = T;
                              } catch (Throwable var22251) {
                                 var10000 = var22251;
                                 boolean var22576 = false;
                                 break label114749;
                              }

                              if (var22437 != null) {
                                 try {
                                    var22437.uncaughtException(var1, var2);
                                 } catch (Throwable var22250) {
                                    var10000 = var22250;
                                    boolean var22577 = false;
                                    break label114749;
                                 }
                              }
                           }

                           try {
                              if (!com.uc.crashsdk.b.B()) {
                                 break label114199;
                              }
                           } catch (Throwable var22249) {
                              var10000 = var22249;
                              boolean var22578 = false;
                              break label114749;
                           }

                           if (var5) {
                              break label114199;
                           }

                           label114175:
                           try {
                              com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
                              break label114199;
                           } catch (Throwable var22248) {
                              var10000 = var22248;
                              boolean var22579 = false;
                              break label114175;
                           }
                        }

                        Throwable var22375 = var10000;
                        com.uc.crashsdk.a.g.a(var22375);
                     }

                     V = true;
                     if (android.os.Process.myPid() > 0) {
                        android.os.Process.killProcess(android.os.Process.myPid());
                     }

                     return;
                  }

                  var22421 = var10000;
                  var4 = 0;
               }

               var9 = 0L;
               break label114728;
            }

            label114341: {
               if (var3) {
                  try {
                     var3 = com.uc.crashsdk.g.r();
                  } catch (Throwable var22283) {
                     var22397 = false;
                     com.uc.crashsdk.a.g.a(var22283);
                     break label114341;
                  }

                  if (var3 && !var5) {
                     try {
                        a(true, false);
                     } finally {
                        ;
                     }

                     var22397 = true;
                     break label114341;
                  }
               }

               var22397 = false;
            }

            if (!var22397 && !var5) {
               b(false);
            }

            label114331:
            try {
               com.uc.crashsdk.f.c(false);
            } catch (Throwable var22282) {
               com.uc.crashsdk.a.g.a(var22282);
               break label114331;
            }

            label114328: {
               Throwable var22457;
               label114750: {
                  try {
                     var3 = com.uc.crashsdk.g.i();
                  } catch (Throwable var22281) {
                     var22457 = var22281;
                     boolean var22532 = false;
                     break label114750;
                  }

                  label114323: {
                     try {
                        if (com.uc.crashsdk.a.d.e()) {
                           break label114323;
                        }
                     } catch (Throwable var22280) {
                        var22457 = var22280;
                        boolean var22533 = false;
                        break label114750;
                     }

                     var3 = true;
                  }

                  try {
                     StringBuilder var22424 = new StringBuilder("Call java default handler: ");
                     var22424.append(var3);
                     com.uc.crashsdk.a.a.a("crashsdk", var22424.toString());
                  } catch (Throwable var22279) {
                     var22457 = var22279;
                     boolean var22534 = false;
                     break label114750;
                  }

                  if (var3) {
                     try {
                        var22425 = T;
                     } catch (Throwable var22278) {
                        var22457 = var22278;
                        boolean var22535 = false;
                        break label114750;
                     }

                     if (var22425 != null) {
                        try {
                           var22425.uncaughtException(var1, var2);
                        } catch (Throwable var22277) {
                           var22457 = var22277;
                           boolean var22536 = false;
                           break label114750;
                        }
                     }
                  }

                  try {
                     if (!com.uc.crashsdk.b.B()) {
                        break label114328;
                     }
                  } catch (Throwable var22276) {
                     var22457 = var22276;
                     boolean var22537 = false;
                     break label114750;
                  }

                  if (var5) {
                     break label114328;
                  }

                  label114304:
                  try {
                     com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
                     break label114328;
                  } catch (Throwable var22275) {
                     var22457 = var22275;
                     boolean var22538 = false;
                     break label114304;
                  }
               }

               Throwable var22370 = var22457;
               com.uc.crashsdk.a.g.a(var22370);
            }

            V = true;
            if (android.os.Process.myPid() > 0) {
               android.os.Process.killProcess(android.os.Process.myPid());
            }

            return;
         }

         label114255: {
            if (var3) {
               try {
                  var3 = com.uc.crashsdk.g.r();
               } catch (Throwable var22265) {
                  var22399 = false;
                  com.uc.crashsdk.a.g.a(var22265);
                  break label114255;
               }

               if (var3 && !var5) {
                  try {
                     a(true, false);
                  } finally {
                     ;
                  }

                  var22399 = true;
                  break label114255;
               }
            }

            var22399 = false;
         }

         if (!var22399 && !var5) {
            b(false);
         }

         label114245:
         try {
            com.uc.crashsdk.f.c(false);
         } catch (Throwable var22264) {
            com.uc.crashsdk.a.g.a(var22264);
            break label114245;
         }

         label114242: {
            Throwable var22459;
            label114751: {
               try {
                  var3 = com.uc.crashsdk.g.i();
               } catch (Throwable var22263) {
                  var22459 = var22263;
                  boolean var22547 = false;
                  break label114751;
               }

               label114237: {
                  try {
                     if (com.uc.crashsdk.a.d.e()) {
                        break label114237;
                     }
                  } catch (Throwable var22262) {
                     var22459 = var22262;
                     boolean var22548 = false;
                     break label114751;
                  }

                  var3 = true;
               }

               try {
                  StringBuilder var22428 = new StringBuilder("Call java default handler: ");
                  var22428.append(var3);
                  com.uc.crashsdk.a.a.a("crashsdk", var22428.toString());
               } catch (Throwable var22261) {
                  var22459 = var22261;
                  boolean var22549 = false;
                  break label114751;
               }

               if (var3) {
                  try {
                     var22429 = T;
                  } catch (Throwable var22260) {
                     var22459 = var22260;
                     boolean var22550 = false;
                     break label114751;
                  }

                  if (var22429 != null) {
                     try {
                        var22429.uncaughtException(var1, var2);
                     } catch (Throwable var22259) {
                        var22459 = var22259;
                        boolean var22551 = false;
                        break label114751;
                     }
                  }
               }

               try {
                  if (!com.uc.crashsdk.b.B()) {
                     break label114242;
                  }
               } catch (Throwable var22258) {
                  var22459 = var22258;
                  boolean var22552 = false;
                  break label114751;
               }

               if (var5) {
                  break label114242;
               }

               label114218:
               try {
                  com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
                  break label114242;
               } catch (Throwable var22257) {
                  var22459 = var22257;
                  boolean var22553 = false;
                  break label114218;
               }
            }

            Throwable var22372 = var22459;
            com.uc.crashsdk.a.g.a(var22372);
         }

         V = true;
         if (android.os.Process.myPid() > 0) {
            android.os.Process.killProcess(android.os.Process.myPid());
         }

         return;
      }

      label114752: {
         Throwable var22460;
         label114753: {
            try {
               StringBuilder var22447 = new StringBuilder("exception occurs while java log: ");
               var22447.append(var22421);
               com.uc.crashsdk.a.a.d("DEBUG", var22447.toString());
               a(var22421);
            } catch (Throwable var22247) {
               var22460 = var22247;
               boolean var22557 = false;
               break label114753;
            }

            if (var4) {
               break label114752;
            }

            label114164:
            try {
               StringBuilder var22433 = new StringBuilder("original exception is: ");
               var22433.append(var2);
               com.uc.crashsdk.a.a.d("DEBUG", var22433.toString());
               a(var2);
               break label114752;
            } catch (Throwable var22246) {
               var22460 = var22246;
               boolean var22558 = false;
               break label114164;
            }
         }

         Throwable var22448 = var22460;
         if (var9 != 0L && com.uc.crashsdk.b.d) {
            JNIBridge.nativeClientCloseConnection(var9);
         }

         label114114: {
            if (var3) {
               try {
                  var3 = com.uc.crashsdk.g.r();
               } catch (Throwable var22236) {
                  var22401 = false;
                  com.uc.crashsdk.a.g.a(var22236);
                  break label114114;
               }

               if (var3 && !var5) {
                  try {
                     a(true, false);
                  } finally {
                     ;
                  }

                  var22401 = true;
                  break label114114;
               }
            }

            var22401 = false;
         }

         if (!var22401 && !var5) {
            b(false);
         }

         label114104:
         try {
            com.uc.crashsdk.f.c(false);
         } catch (Throwable var22235) {
            com.uc.crashsdk.a.g.a(var22235);
            break label114104;
         }

         label114101: {
            label114754: {
               try {
                  var3 = com.uc.crashsdk.g.i();
               } catch (Throwable var22234) {
                  var22460 = var22234;
                  boolean var22559 = false;
                  break label114754;
               }

               label114096: {
                  try {
                     if (com.uc.crashsdk.a.d.e()) {
                        break label114096;
                     }
                  } catch (Throwable var22233) {
                     var22460 = var22233;
                     boolean var22560 = false;
                     break label114754;
                  }

                  var3 = true;
               }

               try {
                  StringBuilder var22431 = new StringBuilder("Call java default handler: ");
                  var22431.append(var3);
                  com.uc.crashsdk.a.a.a("crashsdk", var22431.toString());
               } catch (Throwable var22232) {
                  var22460 = var22232;
                  boolean var22561 = false;
                  break label114754;
               }

               if (var3) {
                  try {
                     var22432 = T;
                  } catch (Throwable var22231) {
                     var22460 = var22231;
                     boolean var22562 = false;
                     break label114754;
                  }

                  if (var22432 != null) {
                     try {
                        var22432.uncaughtException(var1, var2);
                     } catch (Throwable var22230) {
                        var22460 = var22230;
                        boolean var22563 = false;
                        break label114754;
                     }
                  }
               }

               try {
                  if (!com.uc.crashsdk.b.B()) {
                     break label114101;
                  }
               } catch (Throwable var22229) {
                  var22460 = var22229;
                  boolean var22564 = false;
                  break label114754;
               }

               if (var5) {
                  break label114101;
               }

               label114077:
               try {
                  com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
                  break label114101;
               } catch (Throwable var22228) {
                  var22460 = var22228;
                  boolean var22565 = false;
                  break label114077;
               }
            }

            Throwable var22373 = var22460;
            com.uc.crashsdk.a.g.a(var22373);
         }

         V = true;
         if (android.os.Process.myPid() > 0) {
            android.os.Process.killProcess(android.os.Process.myPid());
         }

         throw var22448;
      }

      if (var9 != 0L && com.uc.crashsdk.b.d) {
         JNIBridge.nativeClientCloseConnection(var9);
      }

      label114158: {
         if (var3) {
            try {
               var3 = com.uc.crashsdk.g.r();
            } catch (Throwable var22245) {
               var22402 = false;
               com.uc.crashsdk.a.g.a(var22245);
               break label114158;
            }

            if (var3 && !var5) {
               try {
                  a(true, false);
               } finally {
                  ;
               }

               var22402 = true;
               break label114158;
            }
         }

         var22402 = false;
      }

      if (!var22402 && !var5) {
         b(false);
      }

      label114148:
      try {
         com.uc.crashsdk.f.c(false);
      } catch (Throwable var22244) {
         com.uc.crashsdk.a.g.a(var22244);
         break label114148;
      }

      label114145: {
         Throwable var22462;
         label114755: {
            try {
               var3 = com.uc.crashsdk.g.i();
            } catch (Throwable var22243) {
               var22462 = var22243;
               boolean var22566 = false;
               break label114755;
            }

            label114140: {
               try {
                  if (com.uc.crashsdk.a.d.e()) {
                     break label114140;
                  }
               } catch (Throwable var22242) {
                  var22462 = var22242;
                  boolean var22567 = false;
                  break label114755;
               }

               var3 = true;
            }

            try {
               StringBuilder var22434 = new StringBuilder("Call java default handler: ");
               var22434.append(var3);
               com.uc.crashsdk.a.a.a("crashsdk", var22434.toString());
            } catch (Throwable var22241) {
               var22462 = var22241;
               boolean var22568 = false;
               break label114755;
            }

            if (var3) {
               try {
                  var22435 = T;
               } catch (Throwable var22240) {
                  var22462 = var22240;
                  boolean var22569 = false;
                  break label114755;
               }

               if (var22435 != null) {
                  try {
                     var22435.uncaughtException(var1, var2);
                  } catch (Throwable var22239) {
                     var22462 = var22239;
                     boolean var22570 = false;
                     break label114755;
                  }
               }
            }

            try {
               if (!com.uc.crashsdk.b.B()) {
                  break label114145;
               }
            } catch (Throwable var22238) {
               var22462 = var22238;
               boolean var22571 = false;
               break label114755;
            }

            if (var5) {
               break label114145;
            }

            label114121:
            try {
               com.uc.crashsdk.b.b(com.uc.crashsdk.a.g.a());
               break label114145;
            } catch (Throwable var22237) {
               var22462 = var22237;
               boolean var22572 = false;
               break label114121;
            }
         }

         Throwable var22374 = var22462;
         com.uc.crashsdk.a.g.a(var22374);
      }

      V = true;
      if (android.os.Process.myPid() > 0) {
         android.os.Process.killProcess(android.os.Process.myPid());
      }
   }

   @Override
   public void uncaughtException(Thread var1, Throwable var2) {
      this.a(var1, var2, false);
   }

   private static final class a extends OutputStream {
      private final long a;
      private final OutputStream b;
      private int c = 0;
      private int d = 0;
      private boolean e = false;

      a(long var1, OutputStream var3) {
         this.a = var1;
         this.b = var3;
      }

      private int a(byte[] var1, int var2, int var3) {
         this.d += var3;
         if (this.e) {
            return 0;
         } else {
            int var6;
            label24: {
               var6 = com.uc.crashsdk.g.y();
               if (var6 > 0) {
                  int var5 = this.c;
                  if (var5 + var3 > var6) {
                     var6 -= var5;
                     break label24;
                  }
               }

               var6 = var3;
            }

            this.c += var6;
            if (this.a != 0L) {
               this.b(new String(var1, var2, var6));
            } else {
               this.b.write(var1, var2, var6);
            }

            if (var6 < var3) {
               this.e = true;
            }

            return var6;
         }
      }

      private void b(String var1) {
         if (com.uc.crashsdk.b.d) {
            JNIBridge.nativeClientWriteData(this.a, var1);
         }
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      final void a() {
         try {
            if (this.d - this.c > 0) {
               this.a("\n");
               this.a("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            }

            int var1 = com.uc.crashsdk.g.y();
            this.a(String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", this.d, this.c, var1, this.d - this.c));
         } catch (Throwable var4) {
            com.uc.crashsdk.a.g.a(var4);
            return;
         }
      }

      final void a(String var1) {
         if (com.uc.crashsdk.e.h && com.uc.crashsdk.e.O()) {
            com.uc.crashsdk.a.a.d("DEBUG", var1);
         }

         if (this.a != 0L) {
            this.b(var1);
         } else {
            this.b.write(var1.getBytes("UTF-8"));
         }
      }

      @Override
      public final void write(int var1) {
         if (com.uc.crashsdk.e.h && com.uc.crashsdk.e.O()) {
            com.uc.crashsdk.a.a.d("DEBUG", String.format(Locale.US, "%c", var1));
         }

         if (this.a != 0L) {
            this.b(String.format(Locale.US, "%c", var1));
         } else {
            this.b.write(var1);
         }

         this.c++;
         this.d++;
      }

      @Override
      public final void write(byte[] var1) {
         if (com.uc.crashsdk.e.h && com.uc.crashsdk.e.O() && (var1.length != 1 || var1[0] != 10)) {
            label26:
            try {
               String var2 = new String(var1);
               com.uc.crashsdk.a.a.d("DEBUG", var2);
            } finally {
               break label26;
            }
         }

         this.a(var1, 0, var1.length);
      }

      @Override
      public final void write(byte[] var1, int var2, int var3) {
         if (com.uc.crashsdk.e.h && com.uc.crashsdk.e.O()) {
            byte[] var4 = new byte[var3];
            System.arraycopy(var1, var2, var4, 0, var3);
            if (var3 != 1 || var4[0] != 10) {
               label26:
               try {
                  String var5 = new String(var4);
                  com.uc.crashsdk.a.a.d("DEBUG", var5);
               } finally {
                  break label26;
               }
            }
         }

         this.a(var1, var2, var3);
      }
   }

   private static final class b implements Comparator<File> {
      private b() {
      }
   }

   private static final class c extends BroadcastReceiver {
      private c() {
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public final void onReceive(Context var1, Intent var2) {
         String var3 = var2.getAction();
         if ("android.intent.action.BATTERY_CHANGED".equals(var3)) {
            com.uc.crashsdk.e.C = var2.getIntExtra("level", -1);
            com.uc.crashsdk.e.D = var2.getIntExtra("scale", -1);
            com.uc.crashsdk.e.E = var2.getIntExtra("voltage", -1);
            com.uc.crashsdk.e.F = var2.getIntExtra("health", -1);
            com.uc.crashsdk.e.G = var2.getIntExtra("plugged", -1);
            com.uc.crashsdk.e.H = var2.getIntExtra("status", -1);
            com.uc.crashsdk.e.I = var2.getIntExtra("temperature", -1);
            com.uc.crashsdk.e.J = var2.getStringExtra("technology");
            if (com.uc.crashsdk.e.J() >= 2) {
               com.uc.crashsdk.e.K();
               com.uc.crashsdk.e.L();
               return;
            }
         } else {
            if ("android.intent.action.BATTERY_LOW".equals(var3) || "android.intent.action.BATTERY_OKAY".equals(var3)) {
               com.uc.crashsdk.e.K = "android.intent.action.BATTERY_LOW".equals(var3);
               com.uc.crashsdk.e.K();
               return;
            }

            if ("android.intent.action.ANR".equals(var3)) {
               try {
                  com.uc.crashsdk.e.d(var1);
                  return;
               } catch (Throwable var5) {
                  com.uc.crashsdk.a.g.a(var5);
                  return;
               }
            }
         }
      }
   }

   private static final class d {
      long a = 0L;
      long b = 0L;
      int c = 0;
      int d = 0;
      boolean e = false;
      boolean f = false;
      boolean g = false;

      private d() {
      }
   }
}
