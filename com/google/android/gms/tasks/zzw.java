package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

final class zzw<TResult> extends Task<TResult> {
   private final Object zza = new Object();
   private final zzr<TResult> zzb = new zzr<>();
   private boolean zzc;
   private volatile boolean zzd;
   private TResult zze;
   private Exception zzf;

   private final void zzf() {
      Preconditions.checkState(this.zzc, "Task is not yet complete");
   }

   private final void zzg() {
      if (this.zzd) {
         throw new CancellationException("Task is already canceled.");
      }
   }

   private final void zzh() {
      if (this.zzc) {
         throw DuplicateTaskCompletionException.of(this);
      }
   }

   private final void zzi() {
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
      // 00: aload 0
      // 01: getfield com/google/android/gms/tasks/zzw.zza Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzw.zzc Z
      // 0b: ifne 11
      // 0e: aload 1
      // 0f: monitorexit
      // 10: return
      // 11: aload 1
      // 12: monitorexit
      // 13: aload 0
      // 14: getfield com/google/android/gms/tasks/zzw.zzb Lcom/google/android/gms/tasks/zzr;
      // 17: aload 0
      // 18: invokevirtual com/google/android/gms/tasks/zzr.zzb (Lcom/google/android/gms/tasks/Task;)V
      // 1b: return
      // 1c: astore 2
      // 1d: aload 1
      // 1e: monitorexit
      // 1f: aload 2
      // 20: athrow
   }

   @Override
   public final Task<TResult> addOnCanceledListener(Activity var1, OnCanceledListener var2) {
      zzh var3 = new zzh(TaskExecutors.MAIN_THREAD, var2);
      this.zzb.zza(var3);
      zzv.zza(var1).zzb(var3);
      this.zzi();
      return this;
   }

   @Override
   public final Task<TResult> addOnCanceledListener(OnCanceledListener var1) {
      this.addOnCanceledListener(TaskExecutors.MAIN_THREAD, var1);
      return this;
   }

   @Override
   public final Task<TResult> addOnCanceledListener(Executor var1, OnCanceledListener var2) {
      this.zzb.zza(new zzh<>(var1, var2));
      this.zzi();
      return this;
   }

   @Override
   public final Task<TResult> addOnCompleteListener(Activity var1, OnCompleteListener<TResult> var2) {
      zzj var3 = new zzj(TaskExecutors.MAIN_THREAD, var2);
      this.zzb.zza(var3);
      zzv.zza(var1).zzb(var3);
      this.zzi();
      return this;
   }

   @Override
   public final Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> var1) {
      Executor var2 = TaskExecutors.MAIN_THREAD;
      this.zzb.zza(new zzj<>(var2, var1));
      this.zzi();
      return this;
   }

   @Override
   public final Task<TResult> addOnCompleteListener(Executor var1, OnCompleteListener<TResult> var2) {
      this.zzb.zza(new zzj<>(var1, var2));
      this.zzi();
      return this;
   }

   @Override
   public final Task<TResult> addOnFailureListener(Activity var1, OnFailureListener var2) {
      zzl var3 = new zzl(TaskExecutors.MAIN_THREAD, var2);
      this.zzb.zza(var3);
      zzv.zza(var1).zzb(var3);
      this.zzi();
      return this;
   }

   @Override
   public final Task<TResult> addOnFailureListener(OnFailureListener var1) {
      this.addOnFailureListener(TaskExecutors.MAIN_THREAD, var1);
      return this;
   }

   @Override
   public final Task<TResult> addOnFailureListener(Executor var1, OnFailureListener var2) {
      this.zzb.zza(new zzl<>(var1, var2));
      this.zzi();
      return this;
   }

   @Override
   public final Task<TResult> addOnSuccessListener(Activity var1, OnSuccessListener<? super TResult> var2) {
      zzn var3 = new zzn(TaskExecutors.MAIN_THREAD, var2);
      this.zzb.zza(var3);
      zzv.zza(var1).zzb(var3);
      this.zzi();
      return this;
   }

   @Override
   public final Task<TResult> addOnSuccessListener(OnSuccessListener<? super TResult> var1) {
      this.addOnSuccessListener(TaskExecutors.MAIN_THREAD, var1);
      return this;
   }

   @Override
   public final Task<TResult> addOnSuccessListener(Executor var1, OnSuccessListener<? super TResult> var2) {
      this.zzb.zza(new zzn<>(var1, var2));
      this.zzi();
      return this;
   }

   @Override
   public final <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> var1) {
      return this.continueWith(TaskExecutors.MAIN_THREAD, var1);
   }

   @Override
   public final <TContinuationResult> Task<TContinuationResult> continueWith(Executor var1, Continuation<TResult, TContinuationResult> var2) {
      zzw var3 = new zzw();
      this.zzb.zza(new zzd<>(var1, var2, var3));
      this.zzi();
      return var3;
   }

   @Override
   public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> var1) {
      return this.continueWithTask(TaskExecutors.MAIN_THREAD, var1);
   }

   @Override
   public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Executor var1, Continuation<TResult, Task<TContinuationResult>> var2) {
      zzw var3 = new zzw();
      this.zzb.zza(new zzf<>(var1, var2, var3));
      this.zzi();
      return var3;
   }

   @Override
   public final Exception getException() {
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
      // 01: getfield com/google/android/gms/tasks/zzw.zza Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzw.zzf Ljava/lang/Exception;
      // 0b: astore 2
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: aload 2
      // 0f: areturn
      // 10: astore 2
      // 11: aload 1
      // 12: monitorexit
      // 13: aload 2
      // 14: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final TResult getResult() {
      Object var1 = this.zza;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         Exception var2;
         try {
            this.zzf();
            this.zzg();
            var2 = this.zzf;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label115;
         }

         if (var2 == null) {
            label109:
            try {
               var2 = this.zze;
               // $VF: monitorexit
               return (TResult)var2;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label109;
            }
         } else {
            label111:
            try {
               RuntimeExecutionException var3 = new RuntimeExecutionException(var2);
               throw var3;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break label111;
            }
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var28 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final <X extends Throwable> TResult getResult(Class<X> var1) throws X {
      Object var2 = this.zza;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label181: {
         label180: {
            try {
               this.zzf();
               this.zzg();
               if (!var1.isInstance(this.zzf)) {
                  var34 = this.zzf;
                  break label180;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label181;
            }

            try {
               throw (Throwable)var1.cast(this.zzf);
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var37 = false;
               break label181;
            }
         }

         if (var34 == null) {
            label168:
            try {
               Object var35 = this.zze;
               // $VF: monitorexit
               return (TResult)var35;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var38 = false;
               break label168;
            }
         } else {
            label170:
            try {
               RuntimeExecutionException var3 = new RuntimeExecutionException(var34);
               throw var3;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var39 = false;
               break label170;
            }
         }
      }

      while (true) {
         Throwable var36 = var10000;

         try {
            // $VF: monitorexit
            throw var36;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var40 = false;
            continue;
         }
      }
   }

   @Override
   public final boolean isCanceled() {
      return this.zzd;
   }

   @Override
   public final boolean isComplete() {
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
      // 01: getfield com/google/android/gms/tasks/zzw.zza Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzw.zzc Z
      // 0b: istore 1
      // 0c: aload 3
      // 0d: monitorexit
      // 0e: iload 1
      // 0f: ireturn
      // 10: astore 2
      // 11: aload 3
      // 12: monitorexit
      // 13: aload 2
      // 14: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final boolean isSuccessful() {
      Object var4 = this.zza;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label215: {
         boolean var3;
         try {
            var3 = this.zzc;
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label215;
         }

         boolean var1;
         boolean var2 = false;
         var1 = var2;
         label207:
         if (var3) {
            var1 = var2;

            try {
               if (this.zzd) {
                  break label207;
               }
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var36 = false;
               break label215;
            }

            var1 = var2;

            try {
               if (this.zzf != null) {
                  break label207;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var37 = false;
               break label215;
            }

            var1 = true;
         }

         label195:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var38 = false;
            break label195;
         }
      }

      while (true) {
         Throwable var5 = var10000;

         try {
            // $VF: monitorexit
            throw var5;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var39 = false;
            continue;
         }
      }
   }

   @Override
   public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(SuccessContinuation<TResult, TContinuationResult> var1) {
      Executor var2 = TaskExecutors.MAIN_THREAD;
      zzw var3 = new zzw();
      this.zzb.zza(new zzp<>(var2, var1, var3));
      this.zzi();
      return var3;
   }

   @Override
   public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor var1, SuccessContinuation<TResult, TContinuationResult> var2) {
      zzw var3 = new zzw();
      this.zzb.zza(new zzp<>(var1, var2, var3));
      this.zzi();
      return var3;
   }

   public final void zza(Exception param1) {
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
      // 01: ldc "Exception must not be null"
      // 03: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 06: pop
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzw.zza Ljava/lang/Object;
      // 0b: astore 2
      // 0c: aload 2
      // 0d: monitorenter
      // 0e: aload 0
      // 0f: invokespecial com/google/android/gms/tasks/zzw.zzh ()V
      // 12: aload 0
      // 13: bipush 1
      // 14: putfield com/google/android/gms/tasks/zzw.zzc Z
      // 17: aload 0
      // 18: aload 1
      // 19: putfield com/google/android/gms/tasks/zzw.zzf Ljava/lang/Exception;
      // 1c: aload 2
      // 1d: monitorexit
      // 1e: aload 0
      // 1f: getfield com/google/android/gms/tasks/zzw.zzb Lcom/google/android/gms/tasks/zzr;
      // 22: aload 0
      // 23: invokevirtual com/google/android/gms/tasks/zzr.zzb (Lcom/google/android/gms/tasks/Task;)V
      // 26: return
      // 27: astore 1
      // 28: aload 2
      // 29: monitorexit
      // 2a: aload 1
      // 2b: athrow
   }

   public final void zzb(TResult param1) {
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
      // 01: getfield com/google/android/gms/tasks/zzw.zza Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: invokespecial com/google/android/gms/tasks/zzw.zzh ()V
      // 0b: aload 0
      // 0c: bipush 1
      // 0d: putfield com/google/android/gms/tasks/zzw.zzc Z
      // 10: aload 0
      // 11: aload 1
      // 12: putfield com/google/android/gms/tasks/zzw.zze Ljava/lang/Object;
      // 15: aload 2
      // 16: monitorexit
      // 17: aload 0
      // 18: getfield com/google/android/gms/tasks/zzw.zzb Lcom/google/android/gms/tasks/zzr;
      // 1b: aload 0
      // 1c: invokevirtual com/google/android/gms/tasks/zzr.zzb (Lcom/google/android/gms/tasks/Task;)V
      // 1f: return
      // 20: astore 1
      // 21: aload 2
      // 22: monitorexit
      // 23: aload 1
      // 24: athrow
   }

   public final boolean zzc() {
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
      // 00: aload 0
      // 01: getfield com/google/android/gms/tasks/zzw.zza Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzw.zzc Z
      // 0b: ifeq 12
      // 0e: aload 1
      // 0f: monitorexit
      // 10: bipush 0
      // 11: ireturn
      // 12: aload 0
      // 13: bipush 1
      // 14: putfield com/google/android/gms/tasks/zzw.zzc Z
      // 17: aload 0
      // 18: bipush 1
      // 19: putfield com/google/android/gms/tasks/zzw.zzd Z
      // 1c: aload 1
      // 1d: monitorexit
      // 1e: aload 0
      // 1f: getfield com/google/android/gms/tasks/zzw.zzb Lcom/google/android/gms/tasks/zzr;
      // 22: aload 0
      // 23: invokevirtual com/google/android/gms/tasks/zzr.zzb (Lcom/google/android/gms/tasks/Task;)V
      // 26: bipush 1
      // 27: ireturn
      // 28: astore 2
      // 29: aload 1
      // 2a: monitorexit
      // 2b: aload 2
      // 2c: athrow
   }

   public final boolean zzd(Exception param1) {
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
      // 01: ldc "Exception must not be null"
      // 03: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 06: pop
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzw.zza Ljava/lang/Object;
      // 0b: astore 2
      // 0c: aload 2
      // 0d: monitorenter
      // 0e: aload 0
      // 0f: getfield com/google/android/gms/tasks/zzw.zzc Z
      // 12: ifeq 19
      // 15: aload 2
      // 16: monitorexit
      // 17: bipush 0
      // 18: ireturn
      // 19: aload 0
      // 1a: bipush 1
      // 1b: putfield com/google/android/gms/tasks/zzw.zzc Z
      // 1e: aload 0
      // 1f: aload 1
      // 20: putfield com/google/android/gms/tasks/zzw.zzf Ljava/lang/Exception;
      // 23: aload 2
      // 24: monitorexit
      // 25: aload 0
      // 26: getfield com/google/android/gms/tasks/zzw.zzb Lcom/google/android/gms/tasks/zzr;
      // 29: aload 0
      // 2a: invokevirtual com/google/android/gms/tasks/zzr.zzb (Lcom/google/android/gms/tasks/Task;)V
      // 2d: bipush 1
      // 2e: ireturn
      // 2f: astore 1
      // 30: aload 2
      // 31: monitorexit
      // 32: aload 1
      // 33: athrow
   }

   public final boolean zze(TResult param1) {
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
      // 00: aload 0
      // 01: getfield com/google/android/gms/tasks/zzw.zza Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzw.zzc Z
      // 0b: ifeq 12
      // 0e: aload 2
      // 0f: monitorexit
      // 10: bipush 0
      // 11: ireturn
      // 12: aload 0
      // 13: bipush 1
      // 14: putfield com/google/android/gms/tasks/zzw.zzc Z
      // 17: aload 0
      // 18: aload 1
      // 19: putfield com/google/android/gms/tasks/zzw.zze Ljava/lang/Object;
      // 1c: aload 2
      // 1d: monitorexit
      // 1e: aload 0
      // 1f: getfield com/google/android/gms/tasks/zzw.zzb Lcom/google/android/gms/tasks/zzr;
      // 22: aload 0
      // 23: invokevirtual com/google/android/gms/tasks/zzr.zzb (Lcom/google/android/gms/tasks/Task;)V
      // 26: bipush 1
      // 27: ireturn
      // 28: astore 1
      // 29: aload 2
      // 2a: monitorexit
      // 2b: aload 1
      // 2c: athrow
   }
}
