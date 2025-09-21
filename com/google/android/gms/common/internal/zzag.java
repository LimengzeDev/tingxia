package com.google.android.gms.common.internal;

import android.content.Context;

public final class zzag {
   private static final Object zza = new Object();
   private static boolean zzb;
   private static String zzc;
   private static int zzd;

   public static int zza(Context var0) {
      zzc(var0);
      return zzd;
   }

   public static String zzb(Context var0) {
      zzc(var0);
      return zzc;
   }

   private static void zzc(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/google/android/gms/common/internal/zzag.zza Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/google/android/gms/common/internal/zzag.zzb Z
      // 09: ifeq 0f
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: return
      // 0f: bipush 1
      // 10: putstatic com/google/android/gms/common/internal/zzag.zzb Z
      // 13: aload 0
      // 14: invokevirtual android/content/Context.getPackageName ()Ljava/lang/String;
      // 17: astore 2
      // 18: aload 0
      // 19: invokestatic com/google/android/gms/common/wrappers/Wrappers.packageManager (Landroid/content/Context;)Lcom/google/android/gms/common/wrappers/PackageManagerWrapper;
      // 1c: astore 0
      // 1d: aload 0
      // 1e: aload 2
      // 1f: sipush 128
      // 22: invokevirtual com/google/android/gms/common/wrappers/PackageManagerWrapper.getApplicationInfo (Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;
      // 25: getfield android/content/pm/ApplicationInfo.metaData Landroid/os/Bundle;
      // 28: astore 0
      // 29: aload 0
      // 2a: ifnonnull 30
      // 2d: aload 1
      // 2e: monitorexit
      // 2f: return
      // 30: aload 0
      // 31: ldc "com.google.app.id"
      // 33: invokevirtual android/os/Bundle.getString (Ljava/lang/String;)Ljava/lang/String;
      // 36: putstatic com/google/android/gms/common/internal/zzag.zzc Ljava/lang/String;
      // 39: aload 0
      // 3a: ldc "com.google.android.gms.version"
      // 3c: invokevirtual android/os/Bundle.getInt (Ljava/lang/String;)I
      // 3f: putstatic com/google/android/gms/common/internal/zzag.zzd I
      // 42: goto 4f
      // 45: astore 0
      // 46: ldc "MetadataValueReader"
      // 48: ldc "This should never happen."
      // 4a: aload 0
      // 4b: invokestatic android/util/Log.wtf (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 4e: pop
      // 4f: aload 1
      // 50: monitorexit
      // 51: return
      // 52: astore 0
      // 53: aload 1
      // 54: monitorexit
      // 55: aload 0
      // 56: athrow
   }
}
