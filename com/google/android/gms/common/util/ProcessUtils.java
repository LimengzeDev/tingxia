package com.google.android.gms.common.util;

import javax.annotation.Nullable;

public class ProcessUtils {
   @Nullable
   private static String zza;
   private static int zzb;

   private ProcessUtils() {
   }

   public static String getMyProcessName() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/google/android/gms/common/util/ProcessUtils.zza Ljava/lang/String;
      // 03: ifnonnull a6
      // 06: getstatic com/google/android/gms/common/util/ProcessUtils.zzb I
      // 09: istore 1
      // 0a: iload 1
      // 0b: istore 0
      // 0c: iload 1
      // 0d: ifne 18
      // 10: invokestatic android/os/Process.myPid ()I
      // 13: istore 0
      // 14: iload 0
      // 15: putstatic com/google/android/gms/common/util/ProcessUtils.zzb I
      // 18: aconst_null
      // 19: astore 2
      // 1a: aconst_null
      // 1b: astore 3
      // 1c: aconst_null
      // 1d: astore 4
      // 1f: iload 0
      // 20: ifgt 28
      // 23: aload 3
      // 24: astore 2
      // 25: goto a2
      // 28: new java/lang/StringBuilder
      // 2b: astore 3
      // 2c: aload 3
      // 2d: bipush 25
      // 2f: invokespecial java/lang/StringBuilder.<init> (I)V
      // 32: aload 3
      // 33: ldc "/proc/"
      // 35: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38: pop
      // 39: aload 3
      // 3a: iload 0
      // 3b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 3e: pop
      // 3f: aload 3
      // 40: ldc "/cmdline"
      // 42: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 45: pop
      // 46: aload 3
      // 47: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4a: astore 6
      // 4c: invokestatic android/os/StrictMode.allowThreadDiskReads ()Landroid/os/StrictMode$ThreadPolicy;
      // 4f: astore 5
      // 51: new java/io/BufferedReader
      // 54: astore 3
      // 55: new java/io/FileReader
      // 58: astore 7
      // 5a: aload 7
      // 5c: aload 6
      // 5e: invokespecial java/io/FileReader.<init> (Ljava/lang/String;)V
      // 61: aload 3
      // 62: aload 7
      // 64: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 67: aload 5
      // 69: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // 6c: aload 3
      // 6d: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 70: astore 4
      // 72: aload 4
      // 74: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 77: pop
      // 78: aload 4
      // 7a: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 7d: astore 4
      // 7f: aload 4
      // 81: astore 2
      // 82: goto 9e
      // 85: astore 2
      // 86: goto 95
      // 89: astore 3
      // 8a: aload 5
      // 8c: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // 8f: aload 3
      // 90: athrow
      // 91: astore 2
      // 92: aload 4
      // 94: astore 3
      // 95: aload 3
      // 96: invokestatic com/google/android/gms/common/util/IOUtils.closeQuietly (Ljava/io/Closeable;)V
      // 99: aload 2
      // 9a: athrow
      // 9b: astore 3
      // 9c: aconst_null
      // 9d: astore 3
      // 9e: aload 3
      // 9f: invokestatic com/google/android/gms/common/util/IOUtils.closeQuietly (Ljava/io/Closeable;)V
      // a2: aload 2
      // a3: putstatic com/google/android/gms/common/util/ProcessUtils.zza Ljava/lang/String;
      // a6: getstatic com/google/android/gms/common/util/ProcessUtils.zza Ljava/lang/String;
      // a9: areturn
      // aa: astore 4
      // ac: goto 9e
   }
}
