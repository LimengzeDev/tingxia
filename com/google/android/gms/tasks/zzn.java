package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;

final class zzn<TResult> implements zzq<TResult> {
   private final Executor zza;
   private final Object zzb = new Object();
   @Nullable
   private OnSuccessListener<? super TResult> zzc;

   public zzn(Executor var1, OnSuccessListener<? super TResult> var2) {
      this.zza = var1;
      this.zzc = var2;
   }

   @Override
   public final void zzc() {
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
      // 01: getfield com/google/android/gms/tasks/zzn.zzb Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aconst_null
      // 09: putfield com/google/android/gms/tasks/zzn.zzc Lcom/google/android/gms/tasks/OnSuccessListener;
      // 0c: aload 2
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 1
      // 10: aload 2
      // 11: monitorexit
      // 12: aload 1
      // 13: athrow
   }

   @Override
   public final void zzd(Task<TResult> param1) {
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
      // 00: aload 1
      // 01: invokevirtual com/google/android/gms/tasks/Task.isSuccessful ()Z
      // 04: ifeq 32
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzn.zzb Ljava/lang/Object;
      // 0b: astore 2
      // 0c: aload 2
      // 0d: monitorenter
      // 0e: aload 0
      // 0f: getfield com/google/android/gms/tasks/zzn.zzc Lcom/google/android/gms/tasks/OnSuccessListener;
      // 12: ifnonnull 18
      // 15: aload 2
      // 16: monitorexit
      // 17: return
      // 18: aload 2
      // 19: monitorexit
      // 1a: aload 0
      // 1b: getfield com/google/android/gms/tasks/zzn.zza Ljava/util/concurrent/Executor;
      // 1e: new com/google/android/gms/tasks/zzm
      // 21: dup
      // 22: aload 0
      // 23: aload 1
      // 24: invokespecial com/google/android/gms/tasks/zzm.<init> (Lcom/google/android/gms/tasks/zzn;Lcom/google/android/gms/tasks/Task;)V
      // 27: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 2c: return
      // 2d: astore 1
      // 2e: aload 2
      // 2f: monitorexit
      // 30: aload 1
      // 31: athrow
      // 32: return
   }
}
