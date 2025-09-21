package com.google.android.gms.common.api.internal;

abstract class zaav implements Runnable {
   final zaaw zab;

   @Override
   public final void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/gms/common/api/internal/zaav.zab Lcom/google/android/gms/common/api/internal/zaaw;
      // 04: invokestatic com/google/android/gms/common/api/internal/zaaw.zap (Lcom/google/android/gms/common/api/internal/zaaw;)Ljava/util/concurrent/locks/Lock;
      // 07: invokeinterface java/util/concurrent/locks/Lock.lock ()V 1
      // 0c: invokestatic java/lang/Thread.interrupted ()Z
      // 0f: istore 1
      // 10: iload 1
      // 11: ifeq 23
      // 14: aload 0
      // 15: getfield com/google/android/gms/common/api/internal/zaav.zab Lcom/google/android/gms/common/api/internal/zaaw;
      // 18: invokestatic com/google/android/gms/common/api/internal/zaaw.zap (Lcom/google/android/gms/common/api/internal/zaaw;)Ljava/util/concurrent/locks/Lock;
      // 1b: astore 2
      // 1c: aload 2
      // 1d: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 22: return
      // 23: aload 0
      // 24: invokevirtual com/google/android/gms/common/api/internal/zaav.zaa ()V
      // 27: aload 0
      // 28: getfield com/google/android/gms/common/api/internal/zaav.zab Lcom/google/android/gms/common/api/internal/zaaw;
      // 2b: invokestatic com/google/android/gms/common/api/internal/zaaw.zap (Lcom/google/android/gms/common/api/internal/zaaw;)Ljava/util/concurrent/locks/Lock;
      // 2e: astore 2
      // 2f: goto 1c
      // 32: astore 2
      // 33: goto 4d
      // 36: astore 2
      // 37: aload 0
      // 38: getfield com/google/android/gms/common/api/internal/zaav.zab Lcom/google/android/gms/common/api/internal/zaaw;
      // 3b: invokestatic com/google/android/gms/common/api/internal/zaaw.zak (Lcom/google/android/gms/common/api/internal/zaaw;)Lcom/google/android/gms/common/api/internal/zabi;
      // 3e: aload 2
      // 3f: invokevirtual com/google/android/gms/common/api/internal/zabi.zam (Ljava/lang/RuntimeException;)V
      // 42: aload 0
      // 43: getfield com/google/android/gms/common/api/internal/zaav.zab Lcom/google/android/gms/common/api/internal/zaaw;
      // 46: invokestatic com/google/android/gms/common/api/internal/zaaw.zap (Lcom/google/android/gms/common/api/internal/zaaw;)Ljava/util/concurrent/locks/Lock;
      // 49: astore 2
      // 4a: goto 1c
      // 4d: aload 0
      // 4e: getfield com/google/android/gms/common/api/internal/zaav.zab Lcom/google/android/gms/common/api/internal/zaaw;
      // 51: invokestatic com/google/android/gms/common/api/internal/zaaw.zap (Lcom/google/android/gms/common/api/internal/zaaw;)Ljava/util/concurrent/locks/Lock;
      // 54: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 59: aload 2
      // 5a: athrow
   }

   protected abstract void zaa();
}
