package androidx.core.os;

import android.os.Process;
import android.os.Build.VERSION;
import java.lang.reflect.Method;

public final class ProcessCompat {
   private ProcessCompat() {
   }

   public static boolean isApplicationUid(int var0) {
      if (VERSION.SDK_INT >= 24) {
         return ProcessCompat.Api24Impl.isApplicationUid(var0);
      } else if (VERSION.SDK_INT >= 17) {
         return ProcessCompat.Api17Impl.isApplicationUid(var0);
      } else {
         return VERSION.SDK_INT == 16 ? ProcessCompat.Api16Impl.isApplicationUid(var0) : true;
      }
   }

   static class Api16Impl {
      private static Method sMethodUserIdIsAppMethod;
      private static boolean sResolved;
      private static final Object sResolvedLock = new Object();

      private Api16Impl() {
      }

      static boolean isApplicationUid(int param0) {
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
         // 00: getstatic androidx/core/os/ProcessCompat$Api16Impl.sResolvedLock Ljava/lang/Object;
         // 03: astore 2
         // 04: aload 2
         // 05: monitorenter
         // 06: getstatic androidx/core/os/ProcessCompat$Api16Impl.sResolved Z
         // 09: ifne 27
         // 0c: bipush 1
         // 0d: putstatic androidx/core/os/ProcessCompat$Api16Impl.sResolved Z
         // 10: ldc "android.os.UserId"
         // 12: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
         // 15: ldc "isApp"
         // 17: bipush 1
         // 18: anewarray 31
         // 1b: dup
         // 1c: bipush 0
         // 1d: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
         // 20: aastore
         // 21: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
         // 24: putstatic androidx/core/os/ProcessCompat$Api16Impl.sMethodUserIdIsAppMethod Ljava/lang/reflect/Method;
         // 27: aload 2
         // 28: monitorexit
         // 29: getstatic androidx/core/os/ProcessCompat$Api16Impl.sMethodUserIdIsAppMethod Ljava/lang/reflect/Method;
         // 2c: astore 1
         // 2d: aload 1
         // 2e: ifnull 62
         // 31: aload 1
         // 32: aconst_null
         // 33: bipush 1
         // 34: anewarray 4
         // 37: dup
         // 38: bipush 0
         // 39: iload 0
         // 3a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 3d: aastore
         // 3e: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
         // 41: checkcast java/lang/Boolean
         // 44: astore 1
         // 45: aload 1
         // 46: ifnull 4e
         // 49: aload 1
         // 4a: invokevirtual java/lang/Boolean.booleanValue ()Z
         // 4d: ireturn
         // 4e: new java/lang/NullPointerException
         // 51: astore 1
         // 52: aload 1
         // 53: invokespecial java/lang/NullPointerException.<init> ()V
         // 56: aload 1
         // 57: athrow
         // 58: astore 1
         // 59: aload 2
         // 5a: monitorexit
         // 5b: aload 1
         // 5c: athrow
         // 5d: astore 1
         // 5e: aload 1
         // 5f: invokevirtual java/lang/Exception.printStackTrace ()V
         // 62: bipush 1
         // 63: ireturn
      }
   }

   static class Api17Impl {
      private static Method sMethodUserHandleIsAppMethod;
      private static boolean sResolved;
      private static final Object sResolvedLock = new Object();

      private Api17Impl() {
      }

      static boolean isApplicationUid(int param0) {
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
         // 00: getstatic androidx/core/os/ProcessCompat$Api17Impl.sResolvedLock Ljava/lang/Object;
         // 03: astore 2
         // 04: aload 2
         // 05: monitorenter
         // 06: getstatic androidx/core/os/ProcessCompat$Api17Impl.sResolved Z
         // 09: ifne 24
         // 0c: bipush 1
         // 0d: putstatic androidx/core/os/ProcessCompat$Api17Impl.sResolved Z
         // 10: ldc android/os/UserHandle
         // 12: ldc "isApp"
         // 14: bipush 1
         // 15: anewarray 33
         // 18: dup
         // 19: bipush 0
         // 1a: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
         // 1d: aastore
         // 1e: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
         // 21: putstatic androidx/core/os/ProcessCompat$Api17Impl.sMethodUserHandleIsAppMethod Ljava/lang/reflect/Method;
         // 24: aload 2
         // 25: monitorexit
         // 26: getstatic androidx/core/os/ProcessCompat$Api17Impl.sMethodUserHandleIsAppMethod Ljava/lang/reflect/Method;
         // 29: astore 1
         // 2a: aload 1
         // 2b: ifnull 5b
         // 2e: aload 1
         // 2f: aconst_null
         // 30: bipush 1
         // 31: anewarray 4
         // 34: dup
         // 35: bipush 0
         // 36: iload 0
         // 37: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 3a: aastore
         // 3b: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
         // 3e: checkcast java/lang/Boolean
         // 41: ifnull 47
         // 44: goto 5b
         // 47: new java/lang/NullPointerException
         // 4a: astore 1
         // 4b: aload 1
         // 4c: invokespecial java/lang/NullPointerException.<init> ()V
         // 4f: aload 1
         // 50: athrow
         // 51: astore 1
         // 52: aload 2
         // 53: monitorexit
         // 54: aload 1
         // 55: athrow
         // 56: astore 1
         // 57: aload 1
         // 58: invokevirtual java/lang/Exception.printStackTrace ()V
         // 5b: bipush 1
         // 5c: ireturn
      }
   }

   static class Api24Impl {
      private Api24Impl() {
      }

      static boolean isApplicationUid(int var0) {
         return Process.isApplicationUid(var0);
      }
   }
}
