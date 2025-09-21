package com.google.android.gms.common.config;

public abstract class GservicesValue<T> {
   private static final Object zzc = new Object();
   protected final String zza;
   protected final T zzb;
   private T zzd = (T)null;

   protected GservicesValue(String var1, T var2) {
      this.zza = var1;
      this.zzb = (T)var2;
   }

   public static boolean isInitialized() {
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
      // 0: getstatic com/google/android/gms/common/config/GservicesValue.zzc Ljava/lang/Object;
      // 3: astore 0
      // 4: aload 0
      // 5: monitorenter
      // 6: aload 0
      // 7: monitorexit
      // 8: bipush 0
      // 9: ireturn
      // a: astore 1
      // b: aload 0
      // c: monitorexit
      // d: aload 1
      // e: athrow
   }

   public static GservicesValue<Float> value(String var0, Float var1) {
      return new zzd(var0, var1);
   }

   public static GservicesValue<Integer> value(String var0, Integer var1) {
      return new zzc(var0, var1);
   }

   public static GservicesValue<Long> value(String var0, Long var1) {
      return new zzb(var0, var1);
   }

   public static GservicesValue<String> value(String var0, String var1) {
      return new zze(var0, var1);
   }

   public static GservicesValue<Boolean> value(String var0, boolean var1) {
      return new zza(var0, var1);
   }

   public final T get() {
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
      // 01: getfield com/google/android/gms/common/config/GservicesValue.zzd Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: ifnull 0b
      // 09: aload 3
      // 0a: areturn
      // 0b: invokestatic android/os/StrictMode.allowThreadDiskReads ()Landroid/os/StrictMode$ThreadPolicy;
      // 0e: astore 3
      // 0f: getstatic com/google/android/gms/common/config/GservicesValue.zzc Ljava/lang/Object;
      // 12: astore 4
      // 14: aload 4
      // 16: monitorenter
      // 17: aload 4
      // 19: monitorexit
      // 1a: aload 4
      // 1c: monitorenter
      // 1d: aload 4
      // 1f: monitorexit
      // 20: aload 0
      // 21: aload 0
      // 22: getfield com/google/android/gms/common/config/GservicesValue.zza Ljava/lang/String;
      // 25: invokevirtual com/google/android/gms/common/config/GservicesValue.zza (Ljava/lang/String;)Ljava/lang/Object;
      // 28: astore 4
      // 2a: aload 3
      // 2b: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // 2e: aload 4
      // 30: areturn
      // 31: astore 4
      // 33: goto 5a
      // 36: astore 4
      // 38: invokestatic android/os/Binder.clearCallingIdentity ()J
      // 3b: lstore 1
      // 3c: aload 0
      // 3d: aload 0
      // 3e: getfield com/google/android/gms/common/config/GservicesValue.zza Ljava/lang/String;
      // 41: invokevirtual com/google/android/gms/common/config/GservicesValue.zza (Ljava/lang/String;)Ljava/lang/Object;
      // 44: astore 4
      // 46: lload 1
      // 47: invokestatic android/os/Binder.restoreCallingIdentity (J)V
      // 4a: aload 3
      // 4b: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // 4e: aload 4
      // 50: areturn
      // 51: astore 4
      // 53: lload 1
      // 54: invokestatic android/os/Binder.restoreCallingIdentity (J)V
      // 57: aload 4
      // 59: athrow
      // 5a: aload 3
      // 5b: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // 5e: aload 4
      // 60: athrow
      // 61: astore 3
      // 62: aload 4
      // 64: monitorexit
      // 65: aload 3
      // 66: athrow
      // 67: astore 3
      // 68: aload 4
      // 6a: monitorexit
      // 6b: aload 3
      // 6c: athrow
   }

   @Deprecated
   public final T getBinderSafe() {
      return this.get();
   }

   public void override(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc "GservicesValue"
      // 02: ldc "GservicesValue.override(): test should probably call initForTests() first"
      // 04: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 07: pop
      // 08: aload 0
      // 09: aload 1
      // 0a: putfield com/google/android/gms/common/config/GservicesValue.zzd Ljava/lang/Object;
      // 0d: getstatic com/google/android/gms/common/config/GservicesValue.zzc Ljava/lang/Object;
      // 10: astore 1
      // 11: aload 1
      // 12: monitorenter
      // 13: aload 1
      // 14: monitorenter
      // 15: aload 1
      // 16: monitorexit
      // 17: aload 1
      // 18: monitorexit
      // 19: return
      // 1a: astore 2
      // 1b: aload 1
      // 1c: monitorexit
      // 1d: aload 2
      // 1e: athrow
      // 1f: astore 2
      // 20: aload 1
      // 21: monitorexit
      // 22: aload 2
      // 23: athrow
   }

   public void resetOverride() {
      this.zzd = null;
   }

   protected abstract T zza(String var1);
}
