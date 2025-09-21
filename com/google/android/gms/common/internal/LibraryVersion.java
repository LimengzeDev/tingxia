package com.google.android.gms.common.internal;

import java.util.concurrent.ConcurrentHashMap;

public class LibraryVersion {
   private static final GmsLogger zza = new GmsLogger("LibraryVersion", "");
   private static LibraryVersion zzb = new LibraryVersion();
   private ConcurrentHashMap<String, String> zzc = new ConcurrentHashMap<>();

   protected LibraryVersion() {
   }

   public static LibraryVersion getInstance() {
      return zzb;
   }

   public String getVersion(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc "Please provide a valid libraryName"
      // 003: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotEmpty (Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;
      // 006: pop
      // 007: aload 0
      // 008: getfield com/google/android/gms/common/internal/LibraryVersion.zzc Ljava/util/concurrent/ConcurrentHashMap;
      // 00b: aload 1
      // 00c: invokevirtual java/util/concurrent/ConcurrentHashMap.containsKey (Ljava/lang/Object;)Z
      // 00f: ifeq 01e
      // 012: aload 0
      // 013: getfield com/google/android/gms/common/internal/LibraryVersion.zzc Ljava/util/concurrent/ConcurrentHashMap;
      // 016: aload 1
      // 017: invokevirtual java/util/concurrent/ConcurrentHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 01a: checkcast java/lang/String
      // 01d: areturn
      // 01e: new java/util/Properties
      // 021: dup
      // 022: invokespecial java/util/Properties.<init> ()V
      // 025: astore 9
      // 027: aconst_null
      // 028: astore 8
      // 02a: aconst_null
      // 02b: astore 4
      // 02d: aconst_null
      // 02e: astore 5
      // 030: aconst_null
      // 031: astore 7
      // 033: ldc com/google/android/gms/common/internal/LibraryVersion
      // 035: ldc "/%s.properties"
      // 037: bipush 1
      // 038: anewarray 4
      // 03b: dup
      // 03c: bipush 0
      // 03d: aload 1
      // 03e: aastore
      // 03f: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 042: invokevirtual java/lang/Class.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
      // 045: astore 6
      // 047: aload 6
      // 049: ifnull 0d5
      // 04c: aload 8
      // 04e: astore 4
      // 050: aload 9
      // 052: aload 6
      // 054: invokevirtual java/util/Properties.load (Ljava/io/InputStream;)V
      // 057: aload 8
      // 059: astore 4
      // 05b: aload 9
      // 05d: ldc "version"
      // 05f: aconst_null
      // 060: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 063: astore 5
      // 065: aload 5
      // 067: astore 4
      // 069: getstatic com/google/android/gms/common/internal/LibraryVersion.zza Lcom/google/android/gms/common/internal/GmsLogger;
      // 06c: astore 7
      // 06e: aload 5
      // 070: astore 4
      // 072: aload 1
      // 073: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 076: invokevirtual java/lang/String.length ()I
      // 079: istore 3
      // 07a: aload 5
      // 07c: astore 4
      // 07e: aload 5
      // 080: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 083: invokevirtual java/lang/String.length ()I
      // 086: istore 2
      // 087: aload 5
      // 089: astore 4
      // 08b: new java/lang/StringBuilder
      // 08e: astore 8
      // 090: aload 5
      // 092: astore 4
      // 094: aload 8
      // 096: iload 3
      // 097: bipush 12
      // 099: iadd
      // 09a: iload 2
      // 09b: iadd
      // 09c: invokespecial java/lang/StringBuilder.<init> (I)V
      // 09f: aload 5
      // 0a1: astore 4
      // 0a3: aload 8
      // 0a5: aload 1
      // 0a6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a9: pop
      // 0aa: aload 5
      // 0ac: astore 4
      // 0ae: aload 8
      // 0b0: ldc " version is "
      // 0b2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b5: pop
      // 0b6: aload 5
      // 0b8: astore 4
      // 0ba: aload 8
      // 0bc: aload 5
      // 0be: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c1: pop
      // 0c2: aload 5
      // 0c4: astore 4
      // 0c6: aload 7
      // 0c8: ldc "LibraryVersion"
      // 0ca: aload 8
      // 0cc: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0cf: invokevirtual com/google/android/gms/common/internal/GmsLogger.v (Ljava/lang/String;Ljava/lang/String;)V
      // 0d2: goto 124
      // 0d5: aload 8
      // 0d7: astore 4
      // 0d9: getstatic com/google/android/gms/common/internal/LibraryVersion.zza Lcom/google/android/gms/common/internal/GmsLogger;
      // 0dc: astore 9
      // 0de: aload 8
      // 0e0: astore 4
      // 0e2: aload 1
      // 0e3: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0e6: astore 5
      // 0e8: aload 8
      // 0ea: astore 4
      // 0ec: aload 5
      // 0ee: invokevirtual java/lang/String.length ()I
      // 0f1: ifeq 104
      // 0f4: aload 8
      // 0f6: astore 4
      // 0f8: ldc "Failed to get app version for libraryName: "
      // 0fa: aload 5
      // 0fc: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 0ff: astore 5
      // 101: goto 113
      // 104: aload 8
      // 106: astore 4
      // 108: new java/lang/String
      // 10b: dup
      // 10c: ldc "Failed to get app version for libraryName: "
      // 10e: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 111: astore 5
      // 113: aload 8
      // 115: astore 4
      // 117: aload 9
      // 119: ldc "LibraryVersion"
      // 11b: aload 5
      // 11d: invokevirtual com/google/android/gms/common/internal/GmsLogger.w (Ljava/lang/String;Ljava/lang/String;)V
      // 120: aload 7
      // 122: astore 5
      // 124: aload 5
      // 126: astore 4
      // 128: aload 6
      // 12a: ifnull 1b2
      // 12d: aload 6
      // 12f: invokestatic com/google/android/gms/common/util/IOUtils.closeQuietly (Ljava/io/Closeable;)V
      // 132: aload 5
      // 134: astore 4
      // 136: goto 1b2
      // 139: astore 1
      // 13a: aload 6
      // 13c: astore 4
      // 13e: goto 1d7
      // 141: astore 7
      // 143: aload 6
      // 145: astore 5
      // 147: aload 4
      // 149: astore 6
      // 14b: goto 157
      // 14e: astore 1
      // 14f: goto 1d7
      // 152: astore 7
      // 154: aconst_null
      // 155: astore 6
      // 157: aload 5
      // 159: astore 4
      // 15b: getstatic com/google/android/gms/common/internal/LibraryVersion.zza Lcom/google/android/gms/common/internal/GmsLogger;
      // 15e: astore 9
      // 160: aload 5
      // 162: astore 4
      // 164: aload 1
      // 165: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 168: astore 8
      // 16a: aload 5
      // 16c: astore 4
      // 16e: aload 8
      // 170: invokevirtual java/lang/String.length ()I
      // 173: ifeq 186
      // 176: aload 5
      // 178: astore 4
      // 17a: ldc "Failed to get app version for libraryName: "
      // 17c: aload 8
      // 17e: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 181: astore 8
      // 183: goto 195
      // 186: aload 5
      // 188: astore 4
      // 18a: new java/lang/String
      // 18d: dup
      // 18e: ldc "Failed to get app version for libraryName: "
      // 190: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 193: astore 8
      // 195: aload 5
      // 197: astore 4
      // 199: aload 9
      // 19b: ldc "LibraryVersion"
      // 19d: aload 8
      // 19f: aload 7
      // 1a1: invokevirtual com/google/android/gms/common/internal/GmsLogger.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1a4: aload 5
      // 1a6: ifnull 1ae
      // 1a9: aload 5
      // 1ab: invokestatic com/google/android/gms/common/util/IOUtils.closeQuietly (Ljava/io/Closeable;)V
      // 1ae: aload 6
      // 1b0: astore 4
      // 1b2: aload 4
      // 1b4: astore 5
      // 1b6: aload 4
      // 1b8: ifnonnull 1c9
      // 1bb: getstatic com/google/android/gms/common/internal/LibraryVersion.zza Lcom/google/android/gms/common/internal/GmsLogger;
      // 1be: ldc "LibraryVersion"
      // 1c0: ldc ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used"
      // 1c2: invokevirtual com/google/android/gms/common/internal/GmsLogger.d (Ljava/lang/String;Ljava/lang/String;)V
      // 1c5: ldc "UNKNOWN"
      // 1c7: astore 5
      // 1c9: aload 0
      // 1ca: getfield com/google/android/gms/common/internal/LibraryVersion.zzc Ljava/util/concurrent/ConcurrentHashMap;
      // 1cd: aload 1
      // 1ce: aload 5
      // 1d0: invokevirtual java/util/concurrent/ConcurrentHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1d3: pop
      // 1d4: aload 5
      // 1d6: areturn
      // 1d7: aload 4
      // 1d9: ifnull 1e1
      // 1dc: aload 4
      // 1de: invokestatic com/google/android/gms/common/util/IOUtils.closeQuietly (Ljava/io/Closeable;)V
      // 1e1: aload 1
      // 1e2: athrow
   }
}
