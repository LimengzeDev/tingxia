package com.google.android.gms.dynamite;

public final class zzb {
   private static volatile ClassLoader zza;
   private static volatile Thread zzb;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ClassLoader zza() {
      Class<zzb> var0 = zzb.class;
      synchronized (var0){} // $VF: monitorenter 

      ClassLoader var1;
      try {
         if (zza == null) {
            zza = zzb();
         }

         var1 = zza;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   private static ClassLoader zzb() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/google/android/gms/dynamite/zzb
      // 02: astore 2
      // 03: aload 2
      // 04: monitorenter
      // 05: getstatic com/google/android/gms/dynamite/zzb.zzb Ljava/lang/Thread;
      // 08: astore 0
      // 09: aconst_null
      // 0a: astore 1
      // 0b: aload 0
      // 0c: ifnonnull 24
      // 0f: invokestatic com/google/android/gms/dynamite/zzb.zzc ()Ljava/lang/Thread;
      // 12: putstatic com/google/android/gms/dynamite/zzb.zzb Ljava/lang/Thread;
      // 15: getstatic com/google/android/gms/dynamite/zzb.zzb Ljava/lang/Thread;
      // 18: astore 0
      // 19: aload 0
      // 1a: ifnull 20
      // 1d: goto 24
      // 20: aload 2
      // 21: monitorexit
      // 22: aconst_null
      // 23: areturn
      // 24: getstatic com/google/android/gms/dynamite/zzb.zzb Ljava/lang/Thread;
      // 27: astore 3
      // 28: aload 3
      // 29: monitorenter
      // 2a: getstatic com/google/android/gms/dynamite/zzb.zzb Ljava/lang/Thread;
      // 2d: invokevirtual java/lang/Thread.getContextClassLoader ()Ljava/lang/ClassLoader;
      // 30: astore 0
      // 31: goto 65
      // 34: astore 0
      // 35: goto 6b
      // 38: astore 0
      // 39: aload 0
      // 3a: invokevirtual java/lang/SecurityException.getMessage ()Ljava/lang/String;
      // 3d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 40: astore 0
      // 41: aload 0
      // 42: invokevirtual java/lang/String.length ()I
      // 45: ifeq 52
      // 48: ldc "Failed to get thread context classloader "
      // 4a: aload 0
      // 4b: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 4e: astore 0
      // 4f: goto 5c
      // 52: new java/lang/String
      // 55: dup
      // 56: ldc "Failed to get thread context classloader "
      // 58: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 5b: astore 0
      // 5c: ldc "DynamiteLoaderV2CL"
      // 5e: aload 0
      // 5f: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 62: pop
      // 63: aload 1
      // 64: astore 0
      // 65: aload 3
      // 66: monitorexit
      // 67: aload 2
      // 68: monitorexit
      // 69: aload 0
      // 6a: areturn
      // 6b: aload 3
      // 6c: monitorexit
      // 6d: aload 0
      // 6e: athrow
      // 6f: astore 0
      // 70: aload 2
      // 71: monitorexit
      // 72: aload 0
      // 73: athrow
   }

   private static Thread zzc() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc com/google/android/gms/dynamite/zzb
      // 002: astore 7
      // 004: aload 7
      // 006: monitorenter
      // 007: invokestatic android/os/Looper.getMainLooper ()Landroid/os/Looper;
      // 00a: invokevirtual android/os/Looper.getThread ()Ljava/lang/Thread;
      // 00d: invokevirtual java/lang/Thread.getThreadGroup ()Ljava/lang/ThreadGroup;
      // 010: astore 6
      // 012: aload 6
      // 014: ifnonnull 01c
      // 017: aload 7
      // 019: monitorexit
      // 01a: aconst_null
      // 01b: areturn
      // 01c: ldc java/lang/Void
      // 01e: astore 8
      // 020: aload 8
      // 022: monitorenter
      // 023: aload 6
      // 025: invokevirtual java/lang/ThreadGroup.activeGroupCount ()I
      // 028: istore 2
      // 029: iload 2
      // 02a: anewarray 78
      // 02d: astore 5
      // 02f: aload 6
      // 031: aload 5
      // 033: invokevirtual java/lang/ThreadGroup.enumerate ([Ljava/lang/ThreadGroup;)I
      // 036: pop
      // 037: bipush 0
      // 038: istore 1
      // 039: bipush 0
      // 03a: istore 0
      // 03b: iload 0
      // 03c: iload 2
      // 03d: if_icmpge 05c
      // 040: aload 5
      // 042: iload 0
      // 043: aaload
      // 044: astore 4
      // 046: ldc "dynamiteLoader"
      // 048: aload 4
      // 04a: invokevirtual java/lang/ThreadGroup.getName ()Ljava/lang/String;
      // 04d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 050: ifeq 056
      // 053: goto 05f
      // 056: iinc 0 1
      // 059: goto 03b
      // 05c: aconst_null
      // 05d: astore 4
      // 05f: aload 4
      // 061: astore 5
      // 063: aload 4
      // 065: ifnonnull 076
      // 068: new java/lang/ThreadGroup
      // 06b: astore 5
      // 06d: aload 5
      // 06f: aload 6
      // 071: ldc "dynamiteLoader"
      // 073: invokespecial java/lang/ThreadGroup.<init> (Ljava/lang/ThreadGroup;Ljava/lang/String;)V
      // 076: aload 5
      // 078: invokevirtual java/lang/ThreadGroup.activeCount ()I
      // 07b: istore 2
      // 07c: iload 2
      // 07d: anewarray 26
      // 080: astore 6
      // 082: aload 5
      // 084: aload 6
      // 086: invokevirtual java/lang/ThreadGroup.enumerate ([Ljava/lang/Thread;)I
      // 089: pop
      // 08a: iload 1
      // 08b: istore 0
      // 08c: iload 0
      // 08d: iload 2
      // 08e: if_icmpge 0af
      // 091: aload 6
      // 093: iload 0
      // 094: aaload
      // 095: astore 4
      // 097: ldc "GmsDynamite"
      // 099: aload 4
      // 09b: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
      // 09e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a1: istore 3
      // 0a2: iload 3
      // 0a3: ifeq 0a9
      // 0a6: goto 0b2
      // 0a9: iinc 0 1
      // 0ac: goto 08c
      // 0af: aconst_null
      // 0b0: astore 4
      // 0b2: aload 4
      // 0b4: astore 6
      // 0b6: aload 4
      // 0b8: ifnonnull 128
      // 0bb: new com/google/android/gms/dynamite/zza
      // 0be: astore 6
      // 0c0: aload 6
      // 0c2: aload 5
      // 0c4: ldc "GmsDynamite"
      // 0c6: invokespecial com/google/android/gms/dynamite/zza.<init> (Ljava/lang/ThreadGroup;Ljava/lang/String;)V
      // 0c9: aload 6
      // 0cb: aconst_null
      // 0cc: invokevirtual java/lang/Thread.setContextClassLoader (Ljava/lang/ClassLoader;)V
      // 0cf: aload 6
      // 0d1: invokevirtual java/lang/Thread.start ()V
      // 0d4: aload 6
      // 0d6: astore 4
      // 0d8: goto 124
      // 0db: astore 5
      // 0dd: aload 6
      // 0df: astore 4
      // 0e1: goto 0f3
      // 0e4: astore 5
      // 0e6: goto 0f3
      // 0e9: astore 4
      // 0eb: goto 131
      // 0ee: astore 5
      // 0f0: aconst_null
      // 0f1: astore 4
      // 0f3: aload 5
      // 0f5: invokevirtual java/lang/SecurityException.getMessage ()Ljava/lang/String;
      // 0f8: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0fb: astore 5
      // 0fd: aload 5
      // 0ff: invokevirtual java/lang/String.length ()I
      // 102: ifeq 111
      // 105: ldc "Failed to enumerate thread/threadgroup "
      // 107: aload 5
      // 109: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 10c: astore 5
      // 10e: goto 11c
      // 111: new java/lang/String
      // 114: dup
      // 115: ldc "Failed to enumerate thread/threadgroup "
      // 117: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 11a: astore 5
      // 11c: ldc "DynamiteLoaderV2CL"
      // 11e: aload 5
      // 120: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 123: pop
      // 124: aload 4
      // 126: astore 6
      // 128: aload 8
      // 12a: monitorexit
      // 12b: aload 7
      // 12d: monitorexit
      // 12e: aload 6
      // 130: areturn
      // 131: aload 8
      // 133: monitorexit
      // 134: aload 4
      // 136: athrow
      // 137: astore 4
      // 139: aload 7
      // 13b: monitorexit
      // 13c: aload 4
      // 13e: athrow
   }
}
