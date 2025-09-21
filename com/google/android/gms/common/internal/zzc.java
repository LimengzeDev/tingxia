package com.google.android.gms.common.internal;

public abstract class zzc<TListener> {
   private TListener zza;
   private boolean zzb;
   final BaseGmsClient zzd;

   public zzc(TListener var1, Object var2) {
      this.zzd = var1;
      this.zza = (TListener)var2;
      this.zzb = false;
   }

   protected abstract void zza(TListener var1);

   protected abstract void zzc();

   public final void zze() {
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
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/google/android/gms/common/internal/zzc.zza Ljava/lang/Object;
      // 06: astore 2
      // 07: aload 0
      // 08: getfield com/google/android/gms/common/internal/zzc.zzb Z
      // 0b: ifeq 45
      // 0e: aload 0
      // 0f: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 12: astore 4
      // 14: aload 4
      // 16: invokevirtual java/lang/String.length ()I
      // 19: istore 1
      // 1a: new java/lang/StringBuilder
      // 1d: astore 3
      // 1e: aload 3
      // 1f: iload 1
      // 20: bipush 47
      // 22: iadd
      // 23: invokespecial java/lang/StringBuilder.<init> (I)V
      // 26: aload 3
      // 27: ldc "Callback proxy "
      // 29: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2c: pop
      // 2d: aload 3
      // 2e: aload 4
      // 30: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 33: pop
      // 34: aload 3
      // 35: ldc " being reused. This is not safe."
      // 37: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3a: pop
      // 3b: ldc "GmsClient"
      // 3d: aload 3
      // 3e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 41: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 44: pop
      // 45: aload 0
      // 46: monitorexit
      // 47: aload 2
      // 48: ifnull 56
      // 4b: aload 0
      // 4c: aload 2
      // 4d: invokevirtual com/google/android/gms/common/internal/zzc.zza (Ljava/lang/Object;)V
      // 50: goto 56
      // 53: astore 2
      // 54: aload 2
      // 55: athrow
      // 56: aload 0
      // 57: monitorenter
      // 58: aload 0
      // 59: bipush 1
      // 5a: putfield com/google/android/gms/common/internal/zzc.zzb Z
      // 5d: aload 0
      // 5e: monitorexit
      // 5f: aload 0
      // 60: invokevirtual com/google/android/gms/common/internal/zzc.zzg ()V
      // 63: return
      // 64: astore 2
      // 65: aload 0
      // 66: monitorexit
      // 67: aload 2
      // 68: athrow
      // 69: astore 2
      // 6a: aload 0
      // 6b: monitorexit
      // 6c: aload 2
      // 6d: athrow
   }

   public final void zzf() {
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
      // 0: aload 0
      // 1: monitorenter
      // 2: aload 0
      // 3: aconst_null
      // 4: putfield com/google/android/gms/common/internal/zzc.zza Ljava/lang/Object;
      // 7: aload 0
      // 8: monitorexit
      // 9: return
      // a: astore 1
      // b: aload 0
      // c: monitorexit
      // d: aload 1
      // e: athrow
   }

   public final void zzg() {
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
      // 01: invokevirtual com/google/android/gms/common/internal/zzc.zzf ()V
      // 04: aload 0
      // 05: getfield com/google/android/gms/common/internal/zzc.zzd Lcom/google/android/gms/common/internal/BaseGmsClient;
      // 08: invokestatic com/google/android/gms/common/internal/BaseGmsClient.zzf (Lcom/google/android/gms/common/internal/BaseGmsClient;)Ljava/util/ArrayList;
      // 0b: astore 2
      // 0c: aload 2
      // 0d: monitorenter
      // 0e: aload 0
      // 0f: getfield com/google/android/gms/common/internal/zzc.zzd Lcom/google/android/gms/common/internal/BaseGmsClient;
      // 12: invokestatic com/google/android/gms/common/internal/BaseGmsClient.zzf (Lcom/google/android/gms/common/internal/BaseGmsClient;)Ljava/util/ArrayList;
      // 15: aload 0
      // 16: invokevirtual java/util/ArrayList.remove (Ljava/lang/Object;)Z
      // 19: pop
      // 1a: aload 2
      // 1b: monitorexit
      // 1c: return
      // 1d: astore 1
      // 1e: aload 2
      // 1f: monitorexit
      // 20: aload 1
      // 21: athrow
   }
}
