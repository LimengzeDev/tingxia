package com.google.android.gms.common.wrappers;

import android.content.Context;

public class InstantApps {
   private static Context zza;
   private static Boolean zzb;

   public static boolean isInstantApp(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/google/android/gms/common/wrappers/InstantApps
      // 02: astore 2
      // 03: aload 2
      // 04: monitorenter
      // 05: aload 0
      // 06: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 09: astore 3
      // 0a: getstatic com/google/android/gms/common/wrappers/InstantApps.zza Landroid/content/Context;
      // 0d: astore 4
      // 0f: aload 4
      // 11: ifnull 31
      // 14: getstatic com/google/android/gms/common/wrappers/InstantApps.zzb Ljava/lang/Boolean;
      // 17: astore 5
      // 19: aload 5
      // 1b: ifnull 31
      // 1e: aload 4
      // 20: aload 3
      // 21: if_acmpeq 27
      // 24: goto 31
      // 27: aload 5
      // 29: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2c: istore 1
      // 2d: aload 2
      // 2e: monitorexit
      // 2f: iload 1
      // 30: ireturn
      // 31: aconst_null
      // 32: putstatic com/google/android/gms/common/wrappers/InstantApps.zzb Ljava/lang/Boolean;
      // 35: invokestatic com/google/android/gms/common/util/PlatformVersion.isAtLeastO ()Z
      // 38: ifeq 4b
      // 3b: aload 3
      // 3c: invokevirtual android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
      // 3f: invokevirtual android/content/pm/PackageManager.isInstantApp ()Z
      // 42: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 45: putstatic com/google/android/gms/common/wrappers/InstantApps.zzb Ljava/lang/Boolean;
      // 48: goto 67
      // 4b: aload 0
      // 4c: invokevirtual android/content/Context.getClassLoader ()Ljava/lang/ClassLoader;
      // 4f: ldc "com.google.android.instantapps.supervisor.InstantAppsRuntime"
      // 51: invokevirtual java/lang/ClassLoader.loadClass (Ljava/lang/String;)Ljava/lang/Class;
      // 54: pop
      // 55: bipush 1
      // 56: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 59: putstatic com/google/android/gms/common/wrappers/InstantApps.zzb Ljava/lang/Boolean;
      // 5c: goto 67
      // 5f: astore 0
      // 60: bipush 0
      // 61: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 64: putstatic com/google/android/gms/common/wrappers/InstantApps.zzb Ljava/lang/Boolean;
      // 67: aload 3
      // 68: putstatic com/google/android/gms/common/wrappers/InstantApps.zza Landroid/content/Context;
      // 6b: getstatic com/google/android/gms/common/wrappers/InstantApps.zzb Ljava/lang/Boolean;
      // 6e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 71: istore 1
      // 72: aload 2
      // 73: monitorexit
      // 74: iload 1
      // 75: ireturn
      // 76: astore 0
      // 77: aload 2
      // 78: monitorexit
      // 79: aload 0
      // 7a: athrow
   }
}
