package com.uc.crashsdk.export;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.webkit.ValueCallback;
import com.uc.crashsdk.JNIBridge;
import com.uc.crashsdk.b;
import com.uc.crashsdk.e;
import com.uc.crashsdk.g;
import com.uc.crashsdk.a.a;
import com.uc.crashsdk.a.d;
import com.uc.crashsdk.a.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;

public class CrashApi {
   private static CrashApi a;
   private static boolean c;
   private static boolean d;
   private boolean b = false;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private CrashApi(Context var1, CustomInfo var2, VersionInfo var3, ICrashClient var4, boolean var5, boolean var6, boolean var7) {
      var1 = a(var1);
      b(var1);
      com.uc.crashsdk.b.g = var6;
      com.uc.crashsdk.b.h = var7;
      if (com.uc.crashsdk.b.L()) {
         b(var1);
         a(var1, var2, var3, var4);
         if (var5) {
            a();
         }

         if (com.uc.crashsdk.b.g && e.e("libcrashsdk.so")) {
            com.uc.crashsdk.b.f = true;
            b();
         }
      } else if (var2 != null && var3 != null) {
         g.a(var2);

         label552:
         try {
            a(var1, var2, var3, var4);
         } catch (Throwable var97) {
            a(var97);
            break label552;
         }

         if (var5) {
            label548:
            try {
               a();
            } catch (Throwable var96) {
               a(var96);
               break label548;
            }
         }

         label545:
         try {
            com.uc.crashsdk.b.M();
            h.a();
            com.uc.crashsdk.a.d.a();
            com.uc.crashsdk.a.g.j();
         } catch (Throwable var95) {
            com.uc.crashsdk.a.g.a(var95);
            break label545;
         }

         label542:
         try {
            if (!com.uc.crashsdk.b.a(var1)) {
               com.uc.crashsdk.a.a.d("crashsdk", "registerLifecycleCallbacks failed!");
            }
         } catch (Throwable var94) {
            com.uc.crashsdk.a.g.a(var94);
            break label542;
         }

         label539: {
            Throwable var10000;
            label562: {
               try {
                  com.uc.crashsdk.a.n();
               } catch (Throwable var93) {
                  var10000 = var93;
                  boolean var10001 = false;
                  break label562;
               }

               try {
                  e.A();
               } catch (Throwable var92) {
                  Throwable var99 = var92;

                  label531:
                  try {
                     com.uc.crashsdk.a.g.b(var99);
                     break label531;
                  } catch (Throwable var91) {
                     var10000 = var91;
                     boolean var101 = false;
                     break label562;
                  }
               }

               label529:
               try {
                  e.B();
                  break label539;
               } catch (Throwable var90) {
                  var10000 = var90;
                  boolean var102 = false;
                  break label529;
               }
            }

            Throwable var100 = var10000;
            com.uc.crashsdk.a.g.a(var100);
         }

         try {
            if (g.r() && com.uc.crashsdk.b.F() && !this.b) {
               e.G();
               this.b = true;
            }
         } catch (Throwable var89) {
            com.uc.crashsdk.a.g.b(var89);
            return;
         }
      } else {
         com.uc.crashsdk.a.a.d("crashsdk", "VersionInfo and CustomInfo can not be null!");
         throw null;
      }
   }

   private static Context a(Context var0) {
      if (var0 == null) {
         com.uc.crashsdk.a.a.d("crashsdk", "context can not be null!");
         throw null;
      } else {
         Context var1 = var0;
         if (c) {
            var1 = var0;
            if (!(var0 instanceof Application)) {
               var1 = var0.getApplicationContext();
               if (var1 == null || !(var1 instanceof Application)) {
                  com.uc.crashsdk.a.a.d("crashsdk", "Can not get Application context from given context!");
                  throw new IllegalArgumentException("Can not get Application context from given context!");
               }
            }
         }

         return var1;
      }
   }

   private static void a() {
      if (com.uc.crashsdk.b.a) {
         com.uc.crashsdk.a.a.b("Has enabled java log!");
      } else {
         e.s();
         e.o();
         com.uc.crashsdk.b.a = true;
      }
   }

   private static void a(Context var0, CustomInfo var1, VersionInfo var2, ICrashClient var3) {
      com.uc.crashsdk.d.a(var3);
      g.a(var1, var2);
      if (!com.uc.crashsdk.b.L()) {
         e.p();
         e.a(var0);
         e.b(var0);
      }
   }

   private static void a(Throwable var0) {
      new e().a(Thread.currentThread(), var0, true);
   }

   private static boolean a(String var0) {
      if (com.uc.crashsdk.b.L()) {
         StringBuilder var1 = new StringBuilder("Can not call '");
         var1.append(var0);
         var1.append("' in isolated process!");
         com.uc.crashsdk.a.a.d("crashsdk", var1.toString());
         return true;
      } else {
         return false;
      }
   }

   private static void b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/b.e Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: getstatic com/uc/crashsdk/b.g Z
      // 09: ifeq 39
      // 0c: getstatic com/uc/crashsdk/b.f Z
      // 0f: ifne 15
      // 12: goto 39
      // 15: getstatic com/uc/crashsdk/b.b Z
      // 18: ifeq 23
      // 1b: ldc "Has enabled native log!"
      // 1d: invokestatic com/uc/crashsdk/a/a.b (Ljava/lang/String;)V
      // 20: aload 0
      // 21: monitorexit
      // 22: return
      // 23: invokestatic com/uc/crashsdk/export/CrashApi.c ()V
      // 26: invokestatic com/uc/crashsdk/e.D ()V
      // 29: bipush 1
      // 2a: putstatic com/uc/crashsdk/b.b Z
      // 2d: bipush 6
      // 2f: invokestatic com/uc/crashsdk/JNIBridge.cmd (I)J
      // 32: pop2
      // 33: invokestatic com/uc/crashsdk/g.d ()V
      // 36: aload 0
      // 37: monitorexit
      // 38: return
      // 39: aload 0
      // 3a: monitorexit
      // 3b: return
      // 3c: astore 1
      // 3d: aload 0
      // 3e: monitorexit
      // 3f: aload 1
      // 40: athrow
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void b(Context var0) {
      try {
         if (!d) {
            com.uc.crashsdk.a.g.a(var0);
            com.uc.crashsdk.a.a = var0.getPackageName();
            d = true;
         }
      } catch (Throwable var2) {
         a(var2);
         return;
      }
   }

   private static void c() {
      if (!com.uc.crashsdk.b.d) {
         g.b();
         JNIBridge.cmd(5);
         g.c();
         com.uc.crashsdk.b.d = true;
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static CrashApi createInstance(Context var0, CustomInfo var1, VersionInfo var2, ICrashClient var3, boolean var4, boolean var5, boolean var6) {
      Class<CrashApi> var7 = CrashApi.class;
      synchronized (var7){} // $VF: monitorenter 

      try {
         if (a == null) {
            CrashApi var8 = new CrashApi(var0, var1, var2, var3, var4, var5, var6);
            a = var8;
         }

         var11 = a;
      } finally {
         // $VF: monitorexit
      }

      return var11;
   }

   public static CrashApi createInstanceEx(Context var0, String var1, boolean var2) {
      return createInstanceEx(var0, var1, var2, null);
   }

   public static CrashApi createInstanceEx(Context var0, String var1, boolean var2, Bundle var3) {
      return createInstanceEx(var0, var1, var2, var3, null);
   }

   public static CrashApi createInstanceEx(Context var0, String var1, boolean var2, Bundle var3, ICrashClient var4) {
      CrashApi var9 = a;
      if (var9 != null) {
         return var9;
      } else {
         Bundle var16 = var3;
         if (var3 == null) {
            var16 = new Bundle();
         }

         c = var16.getBoolean("useApplicationContext", true);
         var0 = a(var0);
         b(var0);
         CustomInfo var12 = new CustomInfo(var1);
         var12.mEnableStatReport = false;
         var12.mZipLog = true;
         var12.mPrintStackInfos = var2;
         var16.putString("crver", "2.0");
         CustomInfo var13 = g.a(var12, var16);
         VersionInfo var15 = g.a(var16);
         var2 = var16.getBoolean("enableJavaLog", true);
         boolean var6 = var16.getBoolean("enableNativeLog", true);
         boolean var7 = var16.getBoolean("enableUnexpLog", com.uc.crashsdk.b.F());
         boolean var8 = var16.getBoolean("enableANRLog", true);
         CrashApi var11 = createInstance(var0, var13, var15, var4, var2, var6, var7);
         com.uc.crashsdk.b.a(var8);
         if (var6 || var7) {
            if (e.e("libcrashsdk.so")) {
               var11.crashSoLoaded();
            } else {
               com.uc.crashsdk.a.a.d("crashsdk", "load libcrashsdk.so failed!");
            }
         }

         int var5 = var16.getInt("uploadLogDelaySeconds", 15);
         if (var5 >= 0 && com.uc.crashsdk.b.F()) {
            e.b(var5);
         }

         var11.disableLog(268435456);
         return var11;
      }
   }

   public static CrashApi getInstance() {
      return a;
   }

   public int addCachedInfo(String var1, String var2) {
      if (var1 != null && var2 != null) {
         return com.uc.crashsdk.a.b(var1, var2);
      } else {
         throw null;
      }
   }

   public int addDumpFile(DumpFileInfo var1) {
      Objects.requireNonNull(var1);
      if (var1.mCategory == null || var1.mFileTobeDump == null) {
         throw null;
      } else {
         return (var1.mLogType & 1048849) == 0
            ? 0
            : com.uc.crashsdk.a.a(var1.mCategory, var1.mFileTobeDump, var1.mIsEncrypted, var1.mWriteCategory, var1.mLogType, var1.mDeleteAfterDump);
      }
   }

   public int addDumpFile(String var1, String var2, int var3, Bundle var4) {
      DumpFileInfo var5 = new DumpFileInfo(var1, var2, var3);
      if (var4 != null) {
         var5.mIsEncrypted = var4.getBoolean("mIsEncrypted", var5.mIsEncrypted);
         var5.mWriteCategory = var4.getBoolean("mWriteCategory", var5.mWriteCategory);
         var5.mDeleteAfterDump = var4.getBoolean("mDeleteAfterDump", var5.mDeleteAfterDump);
      }

      return this.addDumpFile(var5);
   }

   public void addHeaderInfo(String var1, String var2) {
      Objects.requireNonNull(var1);
      com.uc.crashsdk.a.a(var1, var2);
   }

   public boolean addStatInfo(String var1, String var2) {
      if (a("addStatInfo")) {
         return false;
      } else if (!com.uc.crashsdk.a.g.a(var1)) {
         if (var1.length() <= 24) {
            String var3 = var2;
            if (var2 != null) {
               var3 = var2;
               if (var2.length() > 512) {
                  var3 = var2.substring(0, 512);
               }
            }

            return h.a(var1, var3);
         } else {
            throw new IllegalArgumentException("key is too long!");
         }
      } else {
         throw null;
      }
   }

   public void crashSoLoaded() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc_w "crashSoLoaded"
      // 03: invokestatic com/uc/crashsdk/export/CrashApi.a (Ljava/lang/String;)Z
      // 06: ifeq 0a
      // 09: return
      // 0a: bipush 1
      // 0b: putstatic com/uc/crashsdk/b.f Z
      // 0e: invokestatic com/uc/crashsdk/export/CrashApi.b ()V
      // 11: getstatic com/uc/crashsdk/b.e Ljava/lang/Object;
      // 14: astore 2
      // 15: aload 2
      // 16: monitorenter
      // 17: getstatic com/uc/crashsdk/b.h Z
      // 1a: ifeq 3f
      // 1d: getstatic com/uc/crashsdk/b.f Z
      // 20: ifne 26
      // 23: goto 3f
      // 26: getstatic com/uc/crashsdk/b.c Z
      // 29: ifne 3f
      // 2c: getstatic com/uc/crashsdk/b.d Z
      // 2f: ifne 38
      // 32: invokestatic com/uc/crashsdk/export/CrashApi.c ()V
      // 35: invokestatic com/uc/crashsdk/g.d ()V
      // 38: invokestatic com/uc/crashsdk/e.x ()V
      // 3b: bipush 1
      // 3c: putstatic com/uc/crashsdk/b.c Z
      // 3f: aload 2
      // 40: monitorexit
      // 41: invokestatic com/uc/crashsdk/a.n ()V
      // 44: invokestatic com/uc/crashsdk/e.m ()V
      // 47: return
      // 48: astore 1
      // 49: aload 2
      // 4a: monitorexit
      // 4b: aload 1
      // 4c: athrow
   }

   public int createCachedInfo(String var1, int var2, int var3) {
      Objects.requireNonNull(var1);
      if (var2 > 0) {
         return (1048849 & var3) == 0 ? 0 : com.uc.crashsdk.a.a(var1, var2, var3);
      } else {
         throw new IllegalArgumentException("capacity must > 0!");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void disableLog(int var1) {
      Object var2 = com.uc.crashsdk.b.e;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label526: {
         try {
            com.uc.crashsdk.b.b(var1);
            if (LogType.isForJava(var1) && com.uc.crashsdk.b.a) {
               e.t();
               com.uc.crashsdk.b.a = false;
            }
         } catch (Throwable var75) {
            var10000 = var75;
            boolean var10001 = false;
            break label526;
         }

         label514: {
            try {
               if (!LogType.isForNative(var1)) {
                  break label514;
               }

               if (com.uc.crashsdk.b.b) {
                  JNIBridge.cmd(9);
                  com.uc.crashsdk.b.b = false;
                  break label514;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var76 = false;
               break label526;
            }

            try {
               com.uc.crashsdk.b.g = false;
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var77 = false;
               break label526;
            }
         }

         try {
            if (LogType.isForANR(var1)) {
               com.uc.crashsdk.b.a(false);
            }
         } catch (Throwable var72) {
            var10000 = var72;
            boolean var78 = false;
            break label526;
         }

         label498: {
            try {
               if (!LogType.isForUnexp(var1)) {
                  break label498;
               }

               if (com.uc.crashsdk.b.c) {
                  if (e.z()) {
                     com.uc.crashsdk.b.c = false;
                  }
                  break label498;
               }
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var79 = false;
               break label526;
            }

            try {
               com.uc.crashsdk.b.h = false;
            } catch (Throwable var70) {
               var10000 = var70;
               boolean var80 = false;
               break label526;
            }
         }

         label485:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var69) {
            var10000 = var69;
            boolean var81 = false;
            break label485;
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var68) {
            var10000 = var68;
            boolean var82 = false;
            continue;
         }
      }
   }

   public boolean generateCustomLog(CustomLogInfo var1) {
      Objects.requireNonNull(var1);
      if (var1.mData == null || var1.mLogType == null) {
         throw new NullPointerException("mData or mLogType is null!");
      } else if (!var1.mLogType.contains("_") && !var1.mLogType.contains(" ")) {
         ArrayList var6 = var1.mDumpTids;
         Object var7 = null;
         StringBuilder var18;
         if (var6 != null && var1.mDumpTids.size() > 0) {
            StringBuilder var8 = new StringBuilder();
            Iterator var9 = var1.mDumpTids.iterator();

            while (true) {
               var18 = var8;
               if (!var9.hasNext()) {
                  break;
               }

               var8.append(((Integer)var9.next()).intValue());
               var8.append(" ");
            }
         } else {
            var18 = null;
         }

         long var2 = 0L;
         if (var1.mAddHeader) {
            var2 = 1L;
         }

         long var4 = var2;
         if (var1.mAddFooter) {
            var4 = var2 | 2L;
         }

         var2 = var4;
         if (var1.mAddLogcat) {
            var2 = var4 | 4L;
         }

         var4 = var2;
         if (var1.mAddThreadsDump) {
            var4 = var2 | 8L;
         }

         var2 = var4;
         if (var1.mAddBuildId) {
            var2 = var4 | 16L;
         }

         var4 = var2;
         if (var1.mUploadNow) {
            var4 = var2 | 32L;
         }

         StringBuffer var11 = var1.mData;
         String var19 = var1.mLogType;
         ArrayList var20 = var1.mDumpFiles;
         ArrayList var10 = var1.mCallbacks;
         ArrayList var12 = var1.mCachedInfos;
         String var13 = (String)var7;
         if (var18 != null) {
            var13 = var18.toString();
         }

         return e.a(var11, var19, var4, var20, var10, var12, var13);
      } else {
         throw new IllegalArgumentException("mLogType can not contain char '_' and ' '");
      }
   }

   public boolean generateCustomLog(StringBuffer var1, String var2, Bundle var3) {
      CustomLogInfo var4 = new CustomLogInfo(var1, var2);
      if (var3 != null) {
         var4.mAddHeader = var3.getBoolean("mAddHeader", var4.mAddHeader);
         var4.mAddFooter = var3.getBoolean("mAddFooter", var4.mAddFooter);
         var4.mAddLogcat = var3.getBoolean("mAddLogcat", var4.mAddLogcat);
         var4.mUploadNow = var3.getBoolean("mUploadNow", var4.mUploadNow);
         var4.mAddThreadsDump = var3.getBoolean("mAddThreadsDump", var4.mAddThreadsDump);
         var4.mAddBuildId = var3.getBoolean("mAddBuildId", var4.mAddBuildId);
         var4.mDumpFiles = var3.getStringArrayList("mDumpFiles");
         var4.mCallbacks = var3.getStringArrayList("mCallbacks");
         var4.mCachedInfos = var3.getStringArrayList("mCachedInfos");
         var4.mDumpTids = var3.getIntegerArrayList("mDumpTids");
      }

      return this.generateCustomLog(var4);
   }

   public boolean generateTraces(String var1, long var2) {
      if (a("generateTraces")) {
         return false;
      } else if (!com.uc.crashsdk.b.d) {
         com.uc.crashsdk.a.a.d("crashsdk", "Crash so is not loaded!");
         return false;
      } else {
         return JNIBridge.nativeCmd(12, var2, var1, null) == 1L;
      }
   }

   public String getCrashLogUploadUrl() {
      return a("getCrashLogUploadUrl") ? null : e.k();
   }

   public ParcelFileDescriptor getHostFd() {
      return e.E();
   }

   public ParcelFileDescriptor getIsolatedHostFd() {
      return e.E();
   }

   public int getLastExitType() {
      return a("getLastExitType") ? 1 : com.uc.crashsdk.b.I();
   }

   public int getLastExitTypeEx() {
      return a("getLastExitTypeEx") ? 1 : com.uc.crashsdk.b.J();
   }

   public Throwable getUncaughtException() {
      return e.v();
   }

   public int getUnexpReason() {
      return a("getUnexpReason") ? 100 : e.w();
   }

   public void onExit() {
      com.uc.crashsdk.b.w();
   }

   public boolean registerCallback(int var1, ValueCallback<Bundle> var2) {
      Objects.requireNonNull(var2);
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 == 4) {
                  return com.uc.crashsdk.d.b(var2);
               } else {
                  StringBuilder var3 = new StringBuilder("Unknown event type: ");
                  var3.append(var1);
                  throw new IllegalArgumentException(var3.toString());
               }
            } else {
               return com.uc.crashsdk.d.d(var2);
            }
         } else {
            return com.uc.crashsdk.d.c(var2);
         }
      } else {
         return com.uc.crashsdk.d.a(var2);
      }
   }

   public int registerInfoCallback(String var1, int var2) {
      return (1048849 & var2) == 0 ? 0 : com.uc.crashsdk.a.a(var1, var2, null, 0L, 0);
   }

   public int registerInfoCallback(String var1, int var2, Callable<String> var3) {
      if (var1 == null || var3 == null) {
         throw null;
      } else {
         return (1048849 & var2) == 0 ? 0 : com.uc.crashsdk.a.a(var1, var2, var3, 0L, 0);
      }
   }

   public int registerThread(int var1, String var2) {
      return com.uc.crashsdk.a.a(var1, var2);
   }

   public int reportCrashStats(boolean var1) {
      if (a("reportCrashStats")) {
         return 0;
      } else {
         if (g.M()) {
            StringBuilder var2 = new StringBuilder("CrashApi::reportCrashStats. currentProcessOnly: ");
            var2.append(var1);
            com.uc.crashsdk.a.a.a(var2.toString());
         }

         e.d(var1);
         return e.e(var1);
      }
   }

   public int resetCrashStats(boolean var1) {
      if (a("resetCrashStats")) {
         return 0;
      } else {
         if (g.M()) {
            StringBuilder var2 = new StringBuilder("CrashApi::resetCrashStats. currentProcessOnly: ");
            var2.append(var1);
            com.uc.crashsdk.a.a.a(var2.toString());
         }

         return e.f(var1);
      }
   }

   public void setForeground(boolean var1) {
      com.uc.crashsdk.b.b(var1);
   }

   public boolean setHostFd(ParcelFileDescriptor var1) {
      return e.a(var1);
   }

   public boolean setIsolatedHostFd(ParcelFileDescriptor var1) {
      return e.a(var1);
   }

   public void setNewInstall() {
      if (!a("setNewInstall")) {
         com.uc.crashsdk.b.v();
      }
   }

   public int updateCustomInfo(Bundle var1) {
      Objects.requireNonNull(var1);
      return this.updateCustomInfo(g.a(null, var1));
   }

   public int updateCustomInfo(CustomInfo var1) {
      Objects.requireNonNull(var1);
      return g.b(var1);
   }

   public boolean updateUnexpInfo() {
      return a("updateUnexpInfo") ? false : com.uc.crashsdk.a.a(true);
   }

   public void updateVersionInfo(Bundle var1) {
      Objects.requireNonNull(var1);
      this.updateVersionInfo(g.a(var1));
   }

   public void updateVersionInfo(VersionInfo var1) {
      Objects.requireNonNull(var1);
      g.a(var1);
   }

   public void uploadCrashLogs() {
      if (!a("uploadCrashLogs")) {
         e.a(false, true);
      }
   }
}
