package com.google.android.gms.tasks;

import java.util.concurrent.ExecutionException;

final class zzaf implements zzae {
   private final Object zza = new Object();
   private final int zzb;
   private final zzw<Void> zzc;
   private int zzd;
   private int zze;
   private int zzf;
   private Exception zzg;
   private boolean zzh;

   public zzaf(int var1, zzw<Void> var2) {
      this.zzb = var1;
      this.zzc = var2;
   }

   private final void zza() {
      if (this.zzd + this.zze + this.zzf == this.zzb) {
         if (this.zzg != null) {
            zzw var4 = this.zzc;
            int var2 = this.zze;
            int var1 = this.zzb;
            StringBuilder var3 = new StringBuilder(54);
            var3.append(var2);
            var3.append(" out of ");
            var3.append(var1);
            var3.append(" underlying tasks failed");
            var4.zza(new ExecutionException(var3.toString(), this.zzg));
            return;
         }

         if (this.zzh) {
            this.zzc.zzc();
            return;
         }

         this.zzc.zzb(null);
      }
   }

   @Override
   public final void onCanceled() {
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
      // 01: getfield com/google/android/gms/tasks/zzaf.zza Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/google/android/gms/tasks/zzaf.zzf I
      // 0c: bipush 1
      // 0d: iadd
      // 0e: putfield com/google/android/gms/tasks/zzaf.zzf I
      // 11: aload 0
      // 12: bipush 1
      // 13: putfield com/google/android/gms/tasks/zzaf.zzh Z
      // 16: aload 0
      // 17: invokespecial com/google/android/gms/tasks/zzaf.zza ()V
      // 1a: aload 2
      // 1b: monitorexit
      // 1c: return
      // 1d: astore 1
      // 1e: aload 2
      // 1f: monitorexit
      // 20: aload 1
      // 21: athrow
   }

   @Override
   public final void onFailure(Exception param1) {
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
      // 01: getfield com/google/android/gms/tasks/zzaf.zza Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/google/android/gms/tasks/zzaf.zze I
      // 0c: bipush 1
      // 0d: iadd
      // 0e: putfield com/google/android/gms/tasks/zzaf.zze I
      // 11: aload 0
      // 12: aload 1
      // 13: putfield com/google/android/gms/tasks/zzaf.zzg Ljava/lang/Exception;
      // 16: aload 0
      // 17: invokespecial com/google/android/gms/tasks/zzaf.zza ()V
      // 1a: aload 2
      // 1b: monitorexit
      // 1c: return
      // 1d: astore 1
      // 1e: aload 2
      // 1f: monitorexit
      // 20: aload 1
      // 21: athrow
   }

   @Override
   public final void onSuccess(Object param1) {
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
      // 01: getfield com/google/android/gms/tasks/zzaf.zza Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/google/android/gms/tasks/zzaf.zzd I
      // 0c: bipush 1
      // 0d: iadd
      // 0e: putfield com/google/android/gms/tasks/zzaf.zzd I
      // 11: aload 0
      // 12: invokespecial com/google/android/gms/tasks/zzaf.zza ()V
      // 15: aload 1
      // 16: monitorexit
      // 17: return
      // 18: astore 2
      // 19: aload 1
      // 1a: monitorexit
      // 1b: aload 2
      // 1c: athrow
   }
}
