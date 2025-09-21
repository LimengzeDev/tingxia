package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;

final class zzl<TResult> implements zzq<TResult> {
   private final Executor zza;
   private final Object zzb = new Object();
   @Nullable
   private OnFailureListener zzc;

   public zzl(Executor var1, OnFailureListener var2) {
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
      // 01: getfield com/google/android/gms/tasks/zzl.zzb Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: aconst_null
      // 09: putfield com/google/android/gms/tasks/zzl.zzc Lcom/google/android/gms/tasks/OnFailureListener;
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 2
      // 10: aload 1
      // 11: monitorexit
      // 12: aload 2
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
      // 04: ifne 39
      // 07: aload 1
      // 08: invokevirtual com/google/android/gms/tasks/Task.isCanceled ()Z
      // 0b: ifne 39
      // 0e: aload 0
      // 0f: getfield com/google/android/gms/tasks/zzl.zzb Ljava/lang/Object;
      // 12: astore 2
      // 13: aload 2
      // 14: monitorenter
      // 15: aload 0
      // 16: getfield com/google/android/gms/tasks/zzl.zzc Lcom/google/android/gms/tasks/OnFailureListener;
      // 19: ifnonnull 1f
      // 1c: aload 2
      // 1d: monitorexit
      // 1e: return
      // 1f: aload 2
      // 20: monitorexit
      // 21: aload 0
      // 22: getfield com/google/android/gms/tasks/zzl.zza Ljava/util/concurrent/Executor;
      // 25: new com/google/android/gms/tasks/zzk
      // 28: dup
      // 29: aload 0
      // 2a: aload 1
      // 2b: invokespecial com/google/android/gms/tasks/zzk.<init> (Lcom/google/android/gms/tasks/zzl;Lcom/google/android/gms/tasks/Task;)V
      // 2e: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 33: return
      // 34: astore 1
      // 35: aload 2
      // 36: monitorexit
      // 37: aload 1
      // 38: athrow
      // 39: return
   }
}
