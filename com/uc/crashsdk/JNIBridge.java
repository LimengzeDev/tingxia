package com.uc.crashsdk;

import android.os.Looper;
import android.os.Process;
import java.io.File;
import java.util.Locale;

public class JNIBridge {
   private static int addCachedInfo(String var0, String var1) {
      return a.b(var0, var1);
   }

   private static int addDumpFile(String var0, String var1, boolean var2, boolean var3, int var4, boolean var5) {
      return a.a(var0, var1, var2, var3, var4, var5);
   }

   private static void addHeaderInfo(String var0, String var1) {
      a.a(var0, var1);
   }

   public static long cmd(int var0) {
      return nativeCmd(var0, 0L, null, null);
   }

   public static long cmd(int var0, String var1) {
      return nativeCmd(var0, 0L, var1, null);
   }

   private static int createCachedInfo(String var0, int var1, int var2) {
      return a.a(var0, var1, var2);
   }

   private static boolean generateCustomLog(String var0, String var1, long var2, String var4, String var5, String var6, String var7) {
      StringBuffer var8 = new StringBuffer();
      var8.append(var0);
      return e.a(var8, var1, var2, a.c(var4), a.c(var5), a.c(var6), var7);
   }

   protected static String getCallbackInfo(String var0, boolean var1) {
      return a.a(var0, var1);
   }

   private static String getDatasForClientJavaLog(int var0, String var1) {
      boolean var2 = "$all$".equals(var1);
      if (var0 == 1) {
         return var2 ? a.h() : a.a(var1);
      } else if (var0 == 2) {
         return var2 ? a.j() : a.a(var1, true);
      } else if (var0 == 3) {
         return var2 ? a.l() : a.b(var1);
      } else if (var0 == 4) {
         return e.d(var1) ? "1" : "0";
      } else {
         return null;
      }
   }

   private static String getJavaStackTrace(Thread var0, int var1) {
      Thread var2 = var0;
      if (var1 != 0) {
         var2 = var0;
         if (var1 == Process.myPid()) {
            var2 = Looper.getMainLooper().getThread();
         }
      }

      return var2 != null ? e.a(var2.getStackTrace(), "getJavaStackTrace").toString() : null;
   }

   public static native boolean nativeAddCachedInfo(String var0, String var1);

   public static native int nativeAddCallbackInfo(String var0, int var1, long var2, int var4);

   public static native int nativeAddDumpFile(String var0, String var1, boolean var2, boolean var3, int var4, boolean var5);

   public static native void nativeAddHeaderInfo(String var0, String var1);

   public static native boolean nativeChangeState(String var0, String var1, boolean var2);

   public static native void nativeClientCloseConnection(long var0);

   public static native long nativeClientCreateConnection(String var0, String var1, String var2, int var3);

   public static native int nativeClientWriteData(long var0, String var2);

   public static native void nativeCloseFile(int var0);

   public static native long nativeCmd(int var0, long var1, String var3, Object[] var4);

   public static native void nativeCrash(int var0, int var1);

   public static native int nativeCreateCachedInfo(String var0, int var1, int var2);

   public static native String nativeDumpThreads(String var0, long var1);

   public static native int nativeGenerateUnexpLog(long var0, int var2);

   public static native String nativeGet(int var0, long var1, String var3);

   public static native String nativeGetCallbackInfo(String var0, long var1, int var3, boolean var4);

   public static native boolean nativeIsCrashing();

   public static native boolean nativeLockFile(int var0, boolean var1);

   public static native int nativeLog(int var0, String var1, String var2);

   public static native int nativeOpenFile(String var0);

   public static native long nativeSet(int var0, long var1, String var3, Object[] var4);

   public static native void nativeSetForeground(boolean var0);

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void onCrashLogGenerated(String var0, String var1, String var2, boolean var3) {
      boolean var4 = e.h().equals(var1);
      boolean var5 = "jni".equals(var2);
      String var6 = var0;
      if (!e.F()) {
         if (var4 && var5) {
            label63:
            try {
               f.c(true);
            } catch (Throwable var8) {
               com.uc.crashsdk.a.g.a(var8);
               break label63;
            }
         }

         var6 = e.a(var0);
      }

      d.a(var6, var1, var2);
      if (!e.F()) {
         if (!var3 && (var4 || !g.s())) {
            if (var4) {
               e.b(var5);
            }
         } else {
            e.a(false, false);
         }
      }
   }

   private static void onCrashRestarting() {
      d.a(false);
      b.N();
   }

   private static void onKillProcess(String var0, int var1, int var2) {
      StringBuilder var3 = new StringBuilder("onKillProcess. SIG: ");
      var3.append(var2);
      String var4 = var3.toString();
      if (e.a()) {
         com.uc.crashsdk.a.a.b("crashsdk", var4);
      } else {
         com.uc.crashsdk.a.a.a("crashsdk", var4);
      }

      var3 = e.f("onKillProcess");
      var3.insert(0, String.format(Locale.US, "State in disk: '%s'\n", b.p()));
      var3.insert(0, String.format(Locale.US, "SIG: %d, fg: %s, exiting: %s, main process: %s, time: %s\n", var2, b.B(), b.u(), b.F(), e.n()));
      var3.insert(
         0,
         String.format(
            Locale.US,
            "Kill PID: %d (%s) by pid: %d (%s) tid: %d (%s)\n",
            var1,
            e.a(var1),
            Process.myPid(),
            e.a(Process.myPid()),
            Process.myTid(),
            Thread.currentThread().getName()
         )
      );
      String var6 = var3.toString();
      if (e.a()) {
         com.uc.crashsdk.a.a.b("crashsdk", var6);
      } else {
         com.uc.crashsdk.a.a.a("crashsdk", var6);
      }

      if (!b.L()) {
         com.uc.crashsdk.a.g.a(new File(var0), var6.getBytes());
      }
   }

   private static String onNativeEvent(int var0, long var1, Object[] var3) {
      switch (var0) {
         case 1:
            return String.valueOf(Runtime.getRuntime().maxMemory());
         case 2:
            return e.d();
         case 3:
            if (var3 != null && var3.length == 2 && var3[0] instanceof String && var3[1] instanceof String) {
               return e.a((String)var3[0], (String)var3[1]);
            }

            return null;
         case 4:
            return e.g();
         case 5:
            a.a(true);
            break;
         case 6:
            return com.uc.crashsdk.a.g.d();
         case 7:
            com.uc.crashsdk.a.f.a(2, new com.uc.crashsdk.a.e(102), 8000L);
            e.r();
      }

      return null;
   }

   private static int onPreClientCustomLog(String var0, String var1, boolean var2) {
      g.a();
      e.a(false);
      if (e.a(var0, var1, var2)) {
         return 0;
      } else {
         e.b(var0, var1, var2);
         return 1;
      }
   }

   private static int registerCurrentThread(String var0, int var1) {
      return a.a(var1, var0);
   }

   private static int registerInfoCallback(String var0, int var1, long var2, int var4) {
      return a.a(var0, var1, null, var2, var4);
   }

   public static long set(int var0, long var1) {
      return nativeSet(var0, var1, null, null);
   }

   public static long set(int var0, String var1) {
      return nativeSet(var0, 0L, var1, null);
   }

   public static long set(int var0, boolean var1) {
      long var2;
      if (var1) {
         var2 = 1L;
      } else {
         var2 = 0L;
      }

      return nativeSet(var0, var2, null, null);
   }
}
