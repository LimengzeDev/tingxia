package com.uc.crashsdk.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

public class f {
   static final boolean a = true;
   private static volatile HandlerThread b;
   private static volatile HandlerThread c;
   private static volatile HandlerThread d;
   private static Handler e;
   private static Handler f;
   private static Handler g;
   private static Handler h;
   private static final HashMap<Object, Object[]> i = new HashMap<>();

   public static Handler a(int var0) {
      Handler var1;
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  StringBuilder var2 = new StringBuilder("unknown thread type: ");
                  var2.append(var0);
                  throw new RuntimeException(var2.toString());
               }

               if (h == null) {
                  c();
               }

               var1 = h;
            } else {
               if (g == null) {
                  g = new Handler(Looper.getMainLooper());
               }

               var1 = g;
            }
         } else {
            if (c == null) {
               b();
            }

            var1 = f;
         }
      } else {
         if (b == null) {
            a();
         }

         var1 = e;
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a() {
      Class<f> var0 = f.class;
      synchronized (var0){} // $VF: monitorenter 

      try {
         if (b == null) {
            HandlerThread var1 = new HandlerThread("CrashSDKBkgdHandler", 10);
            b = var1;
            var1.start();
            Handler var4 = new Handler(b.getLooper());
            e = var4;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   public static void a(int param0, Object[] param1) {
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
      // 00: iload 0
      // 01: bipush 10
      // 03: if_icmpeq 15
      // 06: getstatic com/uc/crashsdk/a/f.a Z
      // 09: ifeq 0d
      // 0c: return
      // 0d: new java/lang/AssertionError
      // 10: dup
      // 11: invokespecial java/lang/AssertionError.<init> ()V
      // 14: athrow
      // 15: getstatic com/uc/crashsdk/a/f.a Z
      // 18: ifne 2a
      // 1b: aload 1
      // 1c: ifnull 22
      // 1f: goto 2a
      // 22: new java/lang/AssertionError
      // 25: dup
      // 26: invokespecial java/lang/AssertionError.<init> ()V
      // 29: athrow
      // 2a: aload 1
      // 2b: bipush 0
      // 2c: aaload
      // 2d: checkcast java/lang/Runnable
      // 30: astore 2
      // 31: getstatic com/uc/crashsdk/a/f.i Ljava/util/HashMap;
      // 34: astore 1
      // 35: aload 1
      // 36: monitorenter
      // 37: aload 1
      // 38: aload 2
      // 39: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 3c: ifnull 45
      // 3f: aload 1
      // 40: aload 2
      // 41: invokevirtual java/util/HashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 44: pop
      // 45: aload 1
      // 46: monitorexit
      // 47: aload 2
      // 48: invokeinterface java/lang/Runnable.run ()V 1
      // 4d: return
      // 4e: astore 2
      // 4f: aload 1
      // 50: monitorexit
      // 51: aload 2
      // 52: athrow
   }

   public static void a(Runnable param0) {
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
      // 00: aload 0
      // 01: ifnonnull 05
      // 04: return
      // 05: getstatic com/uc/crashsdk/a/f.i Ljava/util/HashMap;
      // 08: astore 3
      // 09: aload 3
      // 0a: monitorenter
      // 0b: aload 3
      // 0c: aload 0
      // 0d: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 10: checkcast [Ljava/lang/Object;
      // 13: astore 4
      // 15: aload 3
      // 16: monitorexit
      // 17: aload 4
      // 19: ifnonnull 1d
      // 1c: return
      // 1d: aload 4
      // 1f: bipush 1
      // 20: aaload
      // 21: checkcast java/lang/Integer
      // 24: invokevirtual java/lang/Integer.intValue ()I
      // 27: istore 1
      // 28: aconst_null
      // 29: astore 2
      // 2a: iload 1
      // 2b: ifeq 49
      // 2e: iload 1
      // 2f: bipush 1
      // 30: if_icmpeq 42
      // 33: iload 1
      // 34: bipush 2
      // 35: if_icmpeq 3b
      // 38: goto 4d
      // 3b: getstatic com/uc/crashsdk/a/f.g Landroid/os/Handler;
      // 3e: astore 2
      // 3f: goto 4d
      // 42: getstatic com/uc/crashsdk/a/f.f Landroid/os/Handler;
      // 45: astore 2
      // 46: goto 4d
      // 49: getstatic com/uc/crashsdk/a/f.e Landroid/os/Handler;
      // 4c: astore 2
      // 4d: aload 2
      // 4e: ifnull 5c
      // 51: aload 2
      // 52: aload 4
      // 54: bipush 0
      // 55: aaload
      // 56: checkcast java/lang/Runnable
      // 59: invokevirtual android/os/Handler.removeCallbacks (Ljava/lang/Runnable;)V
      // 5c: aload 3
      // 5d: monitorenter
      // 5e: aload 3
      // 5f: aload 0
      // 60: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 63: ifnull 6c
      // 66: aload 3
      // 67: aload 0
      // 68: invokevirtual java/util/HashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 6b: pop
      // 6c: aload 3
      // 6d: monitorexit
      // 6e: return
      // 6f: astore 0
      // 70: aload 3
      // 71: monitorexit
      // 72: aload 0
      // 73: athrow
      // 74: astore 0
      // 75: aload 3
      // 76: monitorexit
      // 77: aload 0
      // 78: athrow
   }

   public static boolean a(int var0, Runnable var1) {
      return a(var0, var1, 0L);
   }

   public static boolean a(int param0, Runnable param1, long param2) {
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
      // 00: aload 1
      // 01: ifnonnull 06
      // 04: bipush 0
      // 05: ireturn
      // 06: iload 0
      // 07: invokestatic com/uc/crashsdk/a/f.a (I)Landroid/os/Handler;
      // 0a: astore 6
      // 0c: aload 6
      // 0e: ifnonnull 13
      // 11: bipush 0
      // 12: ireturn
      // 13: new com/uc/crashsdk/a/e
      // 16: dup
      // 17: bipush 10
      // 19: bipush 1
      // 1a: anewarray 4
      // 1d: dup
      // 1e: bipush 0
      // 1f: aload 1
      // 20: aastore
      // 21: invokespecial com/uc/crashsdk/a/e.<init> (I[Ljava/lang/Object;)V
      // 24: astore 5
      // 26: getstatic com/uc/crashsdk/a/f.i Ljava/util/HashMap;
      // 29: astore 4
      // 2b: aload 4
      // 2d: monitorenter
      // 2e: aload 4
      // 30: aload 1
      // 31: bipush 2
      // 32: anewarray 4
      // 35: dup
      // 36: bipush 0
      // 37: aload 5
      // 39: aastore
      // 3a: dup
      // 3b: bipush 1
      // 3c: iload 0
      // 3d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 40: aastore
      // 41: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 44: pop
      // 45: aload 4
      // 47: monitorexit
      // 48: aload 6
      // 4a: aload 5
      // 4c: lload 2
      // 4d: invokevirtual android/os/Handler.postDelayed (Ljava/lang/Runnable;J)Z
      // 50: ireturn
      // 51: astore 1
      // 52: aload 4
      // 54: monitorexit
      // 55: aload 1
      // 56: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void b() {
      Class<f> var0 = f.class;
      synchronized (var0){} // $VF: monitorenter 

      try {
         if (c == null) {
            HandlerThread var1 = new HandlerThread("CrashSDKNormalHandler", 0);
            c = var1;
            var1.start();
            Handler var4 = new Handler(c.getLooper());
            f = var4;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   public static boolean b(Runnable param0) {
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
      // 00: aload 0
      // 01: ifnonnull 06
      // 04: bipush 0
      // 05: ireturn
      // 06: getstatic com/uc/crashsdk/a/f.i Ljava/util/HashMap;
      // 09: astore 1
      // 0a: aload 1
      // 0b: monitorenter
      // 0c: aload 1
      // 0d: aload 0
      // 0e: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 11: checkcast [Ljava/lang/Object;
      // 14: astore 0
      // 15: aload 1
      // 16: monitorexit
      // 17: aload 0
      // 18: ifnull 1d
      // 1b: bipush 1
      // 1c: ireturn
      // 1d: bipush 0
      // 1e: ireturn
      // 1f: astore 0
      // 20: aload 1
      // 21: monitorexit
      // 22: aload 0
      // 23: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void c() {
      Class<f> var0 = f.class;
      synchronized (var0){} // $VF: monitorenter 

      try {
         if (d == null) {
            HandlerThread var1 = new HandlerThread("CrashSDKAnrHandler", 0);
            d = var1;
            var1.start();
            Handler var4 = new Handler(d.getLooper());
            h = var4;
         }
      } finally {
         // $VF: monitorexit
      }
   }
}
