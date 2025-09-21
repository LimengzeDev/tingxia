package com.tencent.bugly.proguard;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.Build.VERSION;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class ab {
   private static final ArrayList<ab.a> a = new ArrayList<ab.a>() {
      {
         this.add(new ab.l((byte)0));
         this.add(new ab.f((byte)0));
         this.add(new ab.g((byte)0));
         this.add(new ab.m((byte)0));
         this.add(new ab.h((byte)0));
         this.add(new ab.i((byte)0));
         this.add(new ab.k((byte)0));
         this.add(new ab.e((byte)0));
         this.add(new ab.j((byte)0));
         this.add(new ab.b((byte)0));
         this.add(new ab.d((byte)0));
         this.add(new ab.c((byte)0));
      }
   };
   private static final Map<Integer, String> b = new HashMap<Integer, String>() {
      {
         this.put(Integer.valueOf(1), "GPRS");
         this.put(Integer.valueOf(2), "EDGE");
         this.put(Integer.valueOf(3), "UMTS");
         this.put(Integer.valueOf(8), "HSDPA");
         this.put(Integer.valueOf(9), "HSUPA");
         this.put(Integer.valueOf(10), "HSPA");
         this.put(Integer.valueOf(4), "CDMA");
         this.put(Integer.valueOf(5), "EVDO_0");
         this.put(Integer.valueOf(6), "EVDO_A");
         this.put(Integer.valueOf(7), "1xRTT");
         this.put(Integer.valueOf(11), "iDen");
         this.put(Integer.valueOf(12), "EVDO_B");
         this.put(Integer.valueOf(13), "LTE");
         this.put(Integer.valueOf(14), "eHRPD");
         this.put(Integer.valueOf(15), "HSPA+");
      }
   };
   private static final String[] c = new String[]{
      "/su",
      "/su/bin/su",
      "/sbin/su",
      "/data/local/xbin/su",
      "/data/local/bin/su",
      "/data/local/su",
      "/system/xbin/su",
      "/system/bin/su",
      "/system/sd/xbin/su",
      "/system/bin/failsafe/su",
      "/system/bin/cufsdosck",
      "/system/xbin/cufsdosck",
      "/system/bin/cufsmgr",
      "/system/xbin/cufsmgr",
      "/system/bin/cufaevdd",
      "/system/xbin/cufaevdd",
      "/system/bin/conbb",
      "/system/xbin/conbb"
   };

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a() {
      try {
         return Build.MODEL;
      } catch (Throwable var2) {
         if (!al.a(var2)) {
            var2.printStackTrace();
         }

         return "fail";
      }
   }

   public static String a(Context var0) {
      if (var0 != null && var0.getApplicationInfo() != null) {
         String var1 = var0.getApplicationInfo().nativeLibraryDir;
         if (TextUtils.isEmpty(var1)) {
            return "fail";
         }

         if (var1.endsWith("arm")) {
            return "armeabi-v7a";
         }

         if (var1.endsWith("arm64")) {
            return "arm64-v8a";
         }

         if (var1.endsWith("x86")) {
            return "x86";
         }

         if (var1.endsWith("x86_64")) {
            return "x86_64";
         }
      }

      return "fail";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long b(Context var0) {
      int var1;
      label72: {
         label66: {
            try {
               var10 = (ActivityManager)var0.getSystemService("activity");
            } catch (Throwable var9) {
               boolean var10001 = false;
               break label66;
            }

            if (var10 == null) {
               return 0L;
            }

            label57:
            try {
               var1 = var10.getProcessMemoryInfo(new int[]{Process.myPid()})[0].getTotalPss();
               break label72;
            } catch (Throwable var8) {
               boolean var11 = false;
               break label57;
            }
         }

         long var2 = Debug.getPss();
         return var2 * 1024L;
      }

      long var12 = (long)var1;
      return var12 * 1024L;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String b() {
      try {
         return VERSION.RELEASE;
      } catch (Throwable var2) {
         if (!al.a(var2)) {
            var2.printStackTrace();
         }

         return "fail";
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int c() {
      try {
         return VERSION.SDK_INT;
      } catch (Throwable var3) {
         if (!al.a(var3)) {
            var3.printStackTrace();
         }

         return -1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String c(Context var0) {
      String var3 = "unknown";

      Exception var13;
      label69: {
         int var1;
         label62: {
            Exception var10000;
            label70: {
               try {
                  var4 = ((ConnectivityManager)var0.getSystemService("connectivity")).getActiveNetworkInfo();
               } catch (Exception var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break label70;
               }

               if (var4 == null) {
                  return null;
               }

               try {
                  if (var4.getType() == 1) {
                     return "WIFI";
                  }
               } catch (Exception var8) {
                  var10000 = var8;
                  boolean var14 = false;
                  break label70;
               }

               String var2 = var3;

               try {
                  if (var4.getType() != 0) {
                     return var2;
                  }

                  var10 = (TelephonyManager)var0.getSystemService("phone");
               } catch (Exception var7) {
                  var10000 = var7;
                  boolean var15 = false;
                  break label70;
               }

               if (var10 == null) {
                  return var3;
               }

               try {
                  var1 = var10.getNetworkType();
                  var11 = b.get(var1);
                  break label62;
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var16 = false;
               }
            }

            var13 = var10000;
            var11 = var3;
            break label69;
         }

         if (var11 != null) {
            return var11;
         }

         try {
            StringBuilder var12 = new StringBuilder("MOBILE(");
            var12.append(var1);
            var12.append(")");
            return var12.toString();
         } catch (Exception var5) {
            var13 = var5;
         }
      }

      String var17 = var11;
      if (!al.a(var13)) {
         var13.printStackTrace();
         var17 = var11;
      }

      return var17;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String d() {
      try {
         return String.valueOf(System.getProperty("os.arch"));
      } catch (Throwable var2) {
         if (!al.a(var2)) {
            var2.printStackTrace();
         }

         return "fail";
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long e() {
      int var0;
      long var7;
      try {
         File var4 = Environment.getDataDirectory();
         StatFs var3 = new StatFs(var4.getPath());
         var7 = (long)var3.getBlockSize();
         var0 = var3.getBlockCount();
      } catch (Throwable var6) {
         if (!al.a(var6)) {
            var6.printStackTrace();
         }

         return -1L;
      }

      return (long)var0 * var7;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long f() {
      int var0;
      long var7;
      try {
         File var4 = Environment.getDataDirectory();
         StatFs var3 = new StatFs(var4.getPath());
         var7 = (long)var3.getBlockSize();
         var0 = var3.getAvailableBlocks();
      } catch (Throwable var6) {
         if (!al.a(var6)) {
            var6.printStackTrace();
         }

         return -1L;
      }

      return (long)var0 * var7;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long g() {
      long var2 = 0L;

      BufferedReader var8;
      try {
         FileReader var6 = new FileReader("/proc/self/status");
         var8 = new BufferedReader(var6);
      } finally {
         ;
      }

      long var4;
      Throwable var87;
      label500: {
         long var0;
         label510: {
            label493: {
               String var82;
               try {
                  var82 = var8.readLine();
               } catch (Throwable var81) {
                  var87 = var81;
                  boolean var10001 = false;
                  break label493;
               }

               while (true) {
                  var0 = var2;
                  if (var82 == null) {
                     break label510;
                  }

                  try {
                     if (var82.startsWith("VmSize")) {
                        var0 = Long.parseLong(var82.replaceAll("[^\\d]", ""));
                        break label510;
                     }
                  } catch (Throwable var80) {
                     var87 = var80;
                     boolean var88 = false;
                     break;
                  }

                  try {
                     var82 = var8.readLine();
                  } catch (Throwable var79) {
                     var87 = var79;
                     boolean var89 = false;
                     break;
                  }
               }
            }

            Throwable var7 = var87;
            BufferedReader var83 = var8;
            boolean var41 = false /* VF: Semaphore variable */;

            try {
               var41 = true;
               al.a(var7);
               var41 = false;
            } finally {
               if (var41) {
                  if (var8 != null) {
                     label460:
                     try {
                        var83.close();
                     } catch (Throwable var75) {
                        var75.printStackTrace();
                        break label460;
                     }
                  }
               }
            }

            if (var8 == null) {
               return var2 * 1024L;
            }

            var4 = var2;

            try {
               var83.close();
            } catch (Throwable var77) {
               var87 = var77;
               boolean var90 = false;
               break label500;
            }

            return var2 * 1024L;
         }

         var4 = var0;

         label476:
         try {
            var8.close();
            return var0 * 1024L;
         } catch (Throwable var78) {
            var87 = var78;
            boolean var91 = false;
            break label476;
         }
      }

      Throwable var84 = var87;
      var84.printStackTrace();
      return var4 * 1024L;
   }

   public static long h() {
      return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long i() {
      boolean var62 = false /* VF: Semaphore variable */;

      BufferedReader var2;
      FileReader var4;
      Throwable var74;
      label451: {
         try {
            var62 = true;
            var4 = new FileReader("/proc/meminfo");
            var62 = false;
         } finally {
            if (var62) {
               var4 = null;
               var2 = null;
               break label451;
            }
         }

         try {
            var2 = new BufferedReader(var4, 2048);
         } finally {
            ;
         }

         Throwable var10000;
         label452: {
            try {
               var3 = var2.readLine();
            } catch (Throwable var72) {
               var10000 = var72;
               boolean var10001 = false;
               break label452;
            }

            if (var3 == null) {
               try {
                  var2.close();
               } catch (IOException var68) {
                  if (!al.a(var68)) {
                     var68.printStackTrace();
                  }
               }

               try {
                  var4.close();
               } catch (IOException var67) {
                  if (!al.a(var67)) {
                     var67.printStackTrace();
                  }
               }

               return -1L;
            }

            long var0;
            try {
               var0 = Long.parseLong(var3.split(":\\s+", 2)[1].toLowerCase().replace("kb", "").trim());
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var77 = false;
               break label452;
            }

            try {
               var2.close();
            } catch (IOException var70) {
               if (!al.a(var70)) {
                  var70.printStackTrace();
               }
            }

            try {
               var4.close();
            } catch (IOException var69) {
               if (!al.a(var69)) {
                  var69.printStackTrace();
               }
            }

            return var0 * 1024L;
         }

         var74 = var10000;
      }

      try {
         if (!al.a(var74)) {
            var74.printStackTrace();
         }
      } finally {
         if (var2 != null) {
            try {
               var2.close();
            } catch (IOException var65) {
               if (!al.a(var65)) {
                  var65.printStackTrace();
               }
            }
         }

         if (var4 != null) {
            try {
               var4.close();
            } catch (IOException var64) {
               if (!al.a(var64)) {
                  var64.printStackTrace();
               }
            }
         }
      }

      return -2L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long j() {
      BufferedReader var8 = null;

      FileReader var7;
      try {
         var7 = new FileReader("/proc/meminfo");
      } finally {
         ;
      }

      Throwable var176;
      label1015: {
         BufferedReader var9;
         try {
            var9 = new BufferedReader(var7, 2048);
         } finally {
            break label1015;
         }

         Throwable var10000;
         label1016: {
            try {
               var9.readLine();
               var6 = var9.readLine();
            } catch (Throwable var173) {
               var10000 = var173;
               boolean var10001 = false;
               break label1016;
            }

            if (var6 == null) {
               try {
                  var9.close();
               } catch (IOException var161) {
                  if (!al.a(var161)) {
                     var161.printStackTrace();
                  }
               }

               try {
                  var7.close();
               } catch (IOException var160) {
                  if (!al.a(var160)) {
                     var160.printStackTrace();
                  }
               }

               return -1L;
            }

            long var0;
            try {
               var0 = Long.parseLong(var6.split(":\\s+", 2)[1].toLowerCase().replace("kb", "").trim());
               var174 = var9.readLine();
            } catch (Throwable var172) {
               var10000 = var172;
               boolean var177 = false;
               break label1016;
            }

            if (var174 == null) {
               try {
                  var9.close();
               } catch (IOException var163) {
                  if (!al.a(var163)) {
                     var163.printStackTrace();
                  }
               }

               try {
                  var7.close();
               } catch (IOException var162) {
                  if (!al.a(var162)) {
                     var162.printStackTrace();
                  }
               }

               return -1L;
            }

            long var2;
            try {
               var2 = Long.parseLong(var174.split(":\\s+", 2)[1].toLowerCase().replace("kb", "").trim());
            } catch (Throwable var171) {
               var10000 = var171;
               boolean var178 = false;
               break label1016;
            }

            Long.signum(var2);

            try {
               var175 = var9.readLine();
            } catch (Throwable var170) {
               var10000 = var170;
               boolean var179 = false;
               break label1016;
            }

            if (var175 == null) {
               try {
                  var9.close();
               } catch (IOException var165) {
                  if (!al.a(var165)) {
                     var165.printStackTrace();
                  }
               }

               try {
                  var7.close();
               } catch (IOException var164) {
                  if (!al.a(var164)) {
                     var164.printStackTrace();
                  }
               }

               return -1L;
            }

            long var4;
            try {
               var4 = Long.parseLong(var175.split(":\\s+", 2)[1].toLowerCase().replace("kb", "").trim());
            } catch (Throwable var168) {
               var10000 = var168;
               boolean var180 = false;
               break label1016;
            }

            try {
               var9.close();
            } catch (IOException var167) {
               if (!al.a(var167)) {
                  var167.printStackTrace();
               }
            }

            try {
               var7.close();
            } catch (IOException var166) {
               if (!al.a(var166)) {
                  var166.printStackTrace();
               }
            }

            return var0 * 1024L + 0L + var2 * 1024L + var4 * 1024L;
         }

         var176 = var10000;
         var8 = var9;
      }

      try {
         if (!al.a(var176)) {
            var176.printStackTrace();
         }
      } finally {
         if (var8 != null) {
            try {
               var8.close();
            } catch (IOException var158) {
               if (!al.a(var158)) {
                  var158.printStackTrace();
               }
            }
         }

         if (var7 != null) {
            try {
               var7.close();
            } catch (IOException var157) {
               if (!al.a(var157)) {
                  var157.printStackTrace();
               }
            }
         }
      }

      return -2L;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long k() {
      if (!s()) {
         return 0L;
      } else {
         int var0;
         int var1;
         try {
            StatFs var2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
            var0 = var2.getBlockSize();
            var1 = var2.getBlockCount();
         } catch (Throwable var4) {
            if (!al.a(var4)) {
               var4.printStackTrace();
            }

            return -2L;
         }

         return (long)var1 * (long)var0;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long l() {
      if (!s()) {
         return 0L;
      } else {
         int var0;
         int var1;
         try {
            StatFs var2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
            var1 = var2.getBlockSize();
            var0 = var2.getAvailableBlocks();
         } catch (Throwable var4) {
            if (!al.a(var4)) {
               var4.printStackTrace();
            }

            return -2L;
         }

         return (long)var0 * (long)var1;
      }
   }

   public static String m() {
      return "";
   }

   public static String n() {
      Iterator var0 = a.iterator();

      while (var0.hasNext()) {
         String var1 = ((ab.a)var0.next()).a();
         if (!TextUtils.isEmpty(var1)) {
            return var1;
         }
      }

      return null;
   }

   public static boolean o() {
      return !TextUtils.isEmpty(new ab.i((byte)0).a());
   }

   public static boolean p() {
      return !TextUtils.isEmpty(new ab.k((byte)0).a());
   }

   public static boolean q() {
      String[] var2 = c;
      int var1 = var2.length;
      int var0 = 0;

      while (true) {
         if (var0 >= var1) {
            var3 = false;
            break;
         }

         if (new File(var2[var0]).exists()) {
            var3 = true;
            break;
         }

         var0++;
      }

      boolean var4;
      if (Build.TAGS != null && Build.TAGS.contains("test-keys")) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4 || var3;
   }

   public static boolean r() {
      float var2 = (float)((double)Runtime.getRuntime().maxMemory() * 1.0 / 1048576.0);
      float var0 = (float)((double)Runtime.getRuntime().totalMemory() * 1.0 / 1048576.0);
      float var1 = var2 - var0;
      al.c("maxMemory : %f", var2);
      al.c("totalMemory : %f", var0);
      al.c("freeMemory : %f", var1);
      return var1 < 10.0F;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean s() {
      boolean var0;
      try {
         var0 = Environment.getExternalStorageState().equals("mounted");
      } catch (Throwable var3) {
         if (!al.a(var3)) {
            var3.printStackTrace();
         }

         return false;
      }

      return var0;
   }

   abstract static class a {
      private a() {
      }

      public abstract String a();
   }

   static final class b extends ab.a {
      private b() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var2 = ap.a("ro.gn.gnromvernumber");
         if (!ap.b(var2) && !var2.equals("fail")) {
            StringBuilder var1 = new StringBuilder("amigo/");
            var1.append(var2);
            var1.append("/");
            var1.append(ap.a("ro.build.display.id"));
            return var1.toString();
         } else {
            return null;
         }
      }
   }

   static final class c extends ab.a {
      private c() {
         super((byte)0);
      }

      @Override
      public final String a() {
         StringBuilder var1 = new StringBuilder();
         var1.append(ap.a("ro.build.fingerprint"));
         var1.append("/");
         var1.append(ap.a("ro.build.rom.id"));
         return var1.toString();
      }
   }

   static final class d extends ab.a {
      private d() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.build.tyd.kbstyle_version");
         return !ap.b(var1) && !var1.equals("fail") ? "dido/".concat(String.valueOf(var1)) : null;
      }
   }

   static final class e extends ab.a {
      private e() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var2 = ap.a("ro.aa.romver");
         if (!ap.b(var2) && !var2.equals("fail")) {
            StringBuilder var1 = new StringBuilder("htc/");
            var1.append(var2);
            var1.append("/");
            var1.append(ap.a("ro.build.description"));
            return var1.toString();
         } else {
            return null;
         }
      }
   }

   static final class f extends ab.a {
      private f() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.build.version.emui");
         return !ap.b(var1) && !var1.equals("fail") ? "HuaWei/EMOTION/".concat(String.valueOf(var1)) : null;
      }
   }

   static final class g extends ab.a {
      private g() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.lenovo.series");
         return !ap.b(var1) && !var1.equals("fail") ? "Lenovo/VIBE/".concat(String.valueOf(ap.a("ro.build.version.incremental"))) : null;
      }
   }

   static final class h extends ab.a {
      private h() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.meizu.product.model");
         if (!ap.b(var1) && !var1.equals("fail")) {
            StringBuilder var2 = new StringBuilder("Meizu/FLYME/");
            var2.append(ap.a("ro.build.display.id"));
            return var2.toString();
         } else {
            return null;
         }
      }
   }

   static final class i extends ab.a {
      private i() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.build.version.opporom");
         return !ap.b(var1) && !var1.equals("fail") ? "Oppo/COLOROS/".concat(String.valueOf(var1)) : null;
      }
   }

   static final class j extends ab.a {
      private j() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.lewa.version");
         if (!ap.b(var1) && !var1.equals("fail")) {
            StringBuilder var2 = new StringBuilder("tcl/");
            var2.append(var1);
            var2.append("/");
            var2.append(ap.a("ro.build.display.id"));
            return var2.toString();
         } else {
            return null;
         }
      }
   }

   static final class k extends ab.a {
      private k() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.vivo.os.build.display.id");
         return !ap.b(var1) && !var1.equals("fail") ? "vivo/FUNTOUCH/".concat(String.valueOf(var1)) : null;
      }
   }

   static final class l extends ab.a {
      private l() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.miui.ui.version.name");
         return !ap.b(var1) && !var1.equals("fail") ? "XiaoMi/MIUI/".concat(String.valueOf(var1)) : null;
      }
   }

   static final class m extends ab.a {
      private m() {
         super((byte)0);
      }

      @Override
      public final String a() {
         String var1 = ap.a("ro.build.nubia.rom.name");
         if (!ap.b(var1) && !var1.equals("fail")) {
            StringBuilder var2 = new StringBuilder("Zte/NUBIA/");
            var2.append(var1);
            var2.append("_");
            var2.append(ap.a("ro.build.nubia.rom.code"));
            return var2.toString();
         } else {
            return null;
         }
      }
   }
}
