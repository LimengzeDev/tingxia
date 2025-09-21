package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.zip.Deflater;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class d {
   public static int a;
   private static final byte[] b = new byte[]{10, 1, 11, 5, 4, 15, 7, 9, 23, 3, 1, 6, 8, 12, 13, 91};
   private static Object c = new Object();

   public static int a(Context param0, String param1, String param2, byte[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 101
      // 002: istore 4
      // 004: iload 4
      // 006: istore 5
      // 008: aload 0
      // 009: ifnull 1d6
      // 00c: aconst_null
      // 00d: astore 12
      // 00f: aconst_null
      // 010: astore 11
      // 012: aconst_null
      // 013: astore 10
      // 015: iload 4
      // 017: istore 6
      // 019: aload 12
      // 01b: astore 8
      // 01d: iload 4
      // 01f: istore 7
      // 021: aload 11
      // 023: astore 9
      // 025: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 028: astore 13
      // 02a: iload 4
      // 02c: istore 6
      // 02e: aload 12
      // 030: astore 8
      // 032: iload 4
      // 034: istore 7
      // 036: aload 11
      // 038: astore 9
      // 03a: aload 13
      // 03c: monitorenter
      // 03d: iload 4
      // 03f: istore 5
      // 041: aload 10
      // 043: astore 8
      // 045: new java/io/File
      // 048: astore 9
      // 04a: iload 4
      // 04c: istore 5
      // 04e: aload 10
      // 050: astore 8
      // 052: new java/lang/StringBuilder
      // 055: astore 11
      // 057: iload 4
      // 059: istore 5
      // 05b: aload 10
      // 05d: astore 8
      // 05f: aload 11
      // 061: invokespecial java/lang/StringBuilder.<init> ()V
      // 064: iload 4
      // 066: istore 5
      // 068: aload 10
      // 06a: astore 8
      // 06c: aload 11
      // 06e: aload 0
      // 06f: invokevirtual android/content/Context.getFilesDir ()Ljava/io/File;
      // 072: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 075: pop
      // 076: iload 4
      // 078: istore 5
      // 07a: aload 10
      // 07c: astore 8
      // 07e: aload 11
      // 080: getstatic java/io/File.separator Ljava/lang/String;
      // 083: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 086: pop
      // 087: iload 4
      // 089: istore 5
      // 08b: aload 10
      // 08d: astore 8
      // 08f: aload 11
      // 091: aload 1
      // 092: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 095: pop
      // 096: iload 4
      // 098: istore 5
      // 09a: aload 10
      // 09c: astore 8
      // 09e: aload 9
      // 0a0: aload 11
      // 0a2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0a5: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 0a8: iload 4
      // 0aa: istore 5
      // 0ac: aload 10
      // 0ae: astore 8
      // 0b0: aload 9
      // 0b2: invokevirtual java/io/File.isDirectory ()Z
      // 0b5: ifne 0c6
      // 0b8: iload 4
      // 0ba: istore 5
      // 0bc: aload 10
      // 0be: astore 8
      // 0c0: aload 9
      // 0c2: invokevirtual java/io/File.mkdir ()Z
      // 0c5: pop
      // 0c6: iload 4
      // 0c8: istore 5
      // 0ca: aload 10
      // 0cc: astore 8
      // 0ce: new java/io/File
      // 0d1: astore 1
      // 0d2: iload 4
      // 0d4: istore 5
      // 0d6: aload 10
      // 0d8: astore 8
      // 0da: new java/lang/StringBuilder
      // 0dd: astore 11
      // 0df: iload 4
      // 0e1: istore 5
      // 0e3: aload 10
      // 0e5: astore 8
      // 0e7: aload 11
      // 0e9: invokespecial java/lang/StringBuilder.<init> ()V
      // 0ec: iload 4
      // 0ee: istore 5
      // 0f0: aload 10
      // 0f2: astore 8
      // 0f4: aload 11
      // 0f6: aload 9
      // 0f8: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 0fb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fe: pop
      // 0ff: iload 4
      // 101: istore 5
      // 103: aload 10
      // 105: astore 8
      // 107: aload 11
      // 109: getstatic java/io/File.separator Ljava/lang/String;
      // 10c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10f: pop
      // 110: iload 4
      // 112: istore 5
      // 114: aload 10
      // 116: astore 8
      // 118: aload 11
      // 11a: aload 2
      // 11b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11e: pop
      // 11f: iload 4
      // 121: istore 5
      // 123: aload 10
      // 125: astore 8
      // 127: aload 1
      // 128: aload 11
      // 12a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 12d: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 130: iload 4
      // 132: istore 5
      // 134: aload 10
      // 136: astore 8
      // 138: new java/io/FileOutputStream
      // 13b: astore 9
      // 13d: iload 4
      // 13f: istore 5
      // 141: aload 10
      // 143: astore 8
      // 145: aload 9
      // 147: aload 1
      // 148: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 14b: aload 9
      // 14d: aload 3
      // 14e: invokevirtual java/io/FileOutputStream.write ([B)V
      // 151: aload 9
      // 153: invokevirtual java/io/FileOutputStream.close ()V
      // 156: bipush 0
      // 157: istore 4
      // 159: bipush 0
      // 15a: istore 5
      // 15c: aload 10
      // 15e: astore 8
      // 160: aload 13
      // 162: monitorexit
      // 163: iload 4
      // 165: istore 5
      // 167: goto 1d6
      // 16a: astore 1
      // 16b: goto 177
      // 16e: astore 1
      // 16f: aload 8
      // 171: astore 9
      // 173: iload 5
      // 175: istore 4
      // 177: iload 4
      // 179: istore 5
      // 17b: aload 9
      // 17d: astore 8
      // 17f: aload 13
      // 181: monitorexit
      // 182: iload 4
      // 184: istore 6
      // 186: aload 9
      // 188: astore 8
      // 18a: iload 4
      // 18c: istore 7
      // 18e: aload 1
      // 18f: athrow
      // 190: astore 2
      // 191: aload 8
      // 193: astore 1
      // 194: aload 0
      // 195: aload 2
      // 196: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 199: iload 6
      // 19b: istore 5
      // 19d: aload 8
      // 19f: ifnull 1d6
      // 1a2: iload 6
      // 1a4: istore 5
      // 1a6: aload 8
      // 1a8: invokevirtual java/io/FileOutputStream.close ()V
      // 1ab: goto 1d6
      // 1ae: astore 2
      // 1af: aload 9
      // 1b1: astore 1
      // 1b2: aload 0
      // 1b3: aload 2
      // 1b4: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 1b7: iload 7
      // 1b9: istore 5
      // 1bb: aload 9
      // 1bd: ifnull 1d6
      // 1c0: iload 7
      // 1c2: istore 5
      // 1c4: aload 9
      // 1c6: astore 8
      // 1c8: goto 1a6
      // 1cb: astore 0
      // 1cc: aload 1
      // 1cd: ifnull 1d4
      // 1d0: aload 1
      // 1d1: invokevirtual java/io/FileOutputStream.close ()V
      // 1d4: aload 0
      // 1d5: athrow
      // 1d6: iload 5
      // 1d8: ireturn
      // 1d9: astore 0
      // 1da: goto 1d6
      // 1dd: astore 1
      // 1de: goto 1d4
   }

   public static File a(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 6
      // 003: aconst_null
      // 004: astore 5
      // 006: aconst_null
      // 007: astore 3
      // 008: aconst_null
      // 009: astore 4
      // 00b: aload 3
      // 00c: astore 2
      // 00d: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 010: astore 7
      // 012: aload 3
      // 013: astore 2
      // 014: aload 7
      // 016: monitorenter
      // 017: aload 5
      // 019: astore 2
      // 01a: new java/lang/StringBuilder
      // 01d: astore 3
      // 01e: aload 5
      // 020: astore 2
      // 021: aload 3
      // 022: invokespecial java/lang/StringBuilder.<init> ()V
      // 025: aload 5
      // 027: astore 2
      // 028: aload 3
      // 029: ldc "get last envelope begin, thread is "
      // 02b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02e: pop
      // 02f: aload 5
      // 031: astore 2
      // 032: aload 3
      // 033: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 036: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 039: pop
      // 03a: aload 5
      // 03c: astore 2
      // 03d: ldc "walle"
      // 03f: bipush 1
      // 040: anewarray 4
      // 043: dup
      // 044: bipush 0
      // 045: aload 3
      // 046: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 049: aastore
      // 04a: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 04d: aload 6
      // 04f: astore 3
      // 050: aload 0
      // 051: ifnull 17b
      // 054: aload 6
      // 056: astore 3
      // 057: aload 5
      // 059: astore 2
      // 05a: aload 0
      // 05b: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 05e: ifnull 17b
      // 061: aload 5
      // 063: astore 2
      // 064: new java/lang/StringBuilder
      // 067: astore 3
      // 068: aload 5
      // 06a: astore 2
      // 06b: aload 3
      // 06c: invokespecial java/lang/StringBuilder.<init> ()V
      // 06f: aload 5
      // 071: astore 2
      // 072: aload 3
      // 073: aload 0
      // 074: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 077: invokevirtual android/content/Context.getFilesDir ()Ljava/io/File;
      // 07a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 07d: pop
      // 07e: aload 5
      // 080: astore 2
      // 081: aload 3
      // 082: getstatic java/io/File.separator Ljava/lang/String;
      // 085: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 088: pop
      // 089: aload 5
      // 08b: astore 2
      // 08c: aload 3
      // 08d: ldc "stateless"
      // 08f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 092: pop
      // 093: aload 5
      // 095: astore 2
      // 096: aload 3
      // 097: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 09a: astore 8
      // 09c: aload 6
      // 09e: astore 3
      // 09f: aload 5
      // 0a1: astore 2
      // 0a2: aload 8
      // 0a4: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0a7: ifne 17b
      // 0aa: aload 5
      // 0ac: astore 2
      // 0ad: new java/io/File
      // 0b0: astore 9
      // 0b2: aload 5
      // 0b4: astore 2
      // 0b5: aload 9
      // 0b7: aload 8
      // 0b9: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 0bc: aload 6
      // 0be: astore 3
      // 0bf: aload 5
      // 0c1: astore 2
      // 0c2: aload 9
      // 0c4: invokevirtual java/io/File.isDirectory ()Z
      // 0c7: ifeq 17b
      // 0ca: aload 5
      // 0cc: astore 2
      // 0cd: aload 9
      // 0cf: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 0d2: astore 8
      // 0d4: aload 6
      // 0d6: astore 3
      // 0d7: aload 8
      // 0d9: ifnull 17b
      // 0dc: aload 6
      // 0de: astore 3
      // 0df: aload 5
      // 0e1: astore 2
      // 0e2: aload 8
      // 0e4: arraylength
      // 0e5: ifle 17b
      // 0e8: bipush 0
      // 0e9: istore 1
      // 0ea: aload 4
      // 0ec: astore 3
      // 0ed: aload 4
      // 0ef: astore 2
      // 0f0: iload 1
      // 0f1: aload 8
      // 0f3: arraylength
      // 0f4: if_icmpge 17b
      // 0f7: aload 8
      // 0f9: iload 1
      // 0fa: aaload
      // 0fb: astore 5
      // 0fd: aload 4
      // 0ff: astore 3
      // 100: aload 5
      // 102: ifnull 172
      // 105: aload 4
      // 107: astore 3
      // 108: aload 4
      // 10a: astore 2
      // 10b: aload 5
      // 10d: invokevirtual java/io/File.isDirectory ()Z
      // 110: ifeq 172
      // 113: aload 4
      // 115: astore 2
      // 116: aload 5
      // 118: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 11b: astore 5
      // 11d: aload 4
      // 11f: astore 3
      // 120: aload 5
      // 122: ifnull 172
      // 125: aload 4
      // 127: astore 3
      // 128: aload 4
      // 12a: astore 2
      // 12b: aload 5
      // 12d: arraylength
      // 12e: ifle 172
      // 131: aload 4
      // 133: astore 2
      // 134: new com/umeng/commonsdk/stateless/d$1
      // 137: astore 3
      // 138: aload 4
      // 13a: astore 2
      // 13b: aload 3
      // 13c: invokespecial com/umeng/commonsdk/stateless/d$1.<init> ()V
      // 13f: aload 4
      // 141: astore 2
      // 142: aload 5
      // 144: aload 3
      // 145: invokestatic java/util/Arrays.sort ([Ljava/lang/Object;Ljava/util/Comparator;)V
      // 148: aload 5
      // 14a: bipush 0
      // 14b: aaload
      // 14c: astore 5
      // 14e: aload 4
      // 150: astore 3
      // 151: aload 5
      // 153: ifnull 172
      // 156: aload 4
      // 158: ifnull 16f
      // 15b: aload 4
      // 15d: astore 3
      // 15e: aload 4
      // 160: astore 2
      // 161: aload 4
      // 163: invokevirtual java/io/File.lastModified ()J
      // 166: aload 5
      // 168: invokevirtual java/io/File.lastModified ()J
      // 16b: lcmp
      // 16c: ifle 172
      // 16f: aload 5
      // 171: astore 3
      // 172: iinc 1 1
      // 175: aload 3
      // 176: astore 4
      // 178: goto 0ea
      // 17b: aload 3
      // 17c: astore 2
      // 17d: new java/lang/StringBuilder
      // 180: astore 4
      // 182: aload 3
      // 183: astore 2
      // 184: aload 4
      // 186: invokespecial java/lang/StringBuilder.<init> ()V
      // 189: aload 3
      // 18a: astore 2
      // 18b: aload 4
      // 18d: ldc "get last envelope end, thread is "
      // 18f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 192: pop
      // 193: aload 3
      // 194: astore 2
      // 195: aload 4
      // 197: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 19a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 19d: pop
      // 19e: aload 3
      // 19f: astore 2
      // 1a0: ldc "walle"
      // 1a2: bipush 1
      // 1a3: anewarray 4
      // 1a6: dup
      // 1a7: bipush 0
      // 1a8: aload 4
      // 1aa: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1ad: aastore
      // 1ae: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 1b1: aload 3
      // 1b2: astore 2
      // 1b3: aload 7
      // 1b5: monitorexit
      // 1b6: aload 3
      // 1b7: astore 2
      // 1b8: goto 1c7
      // 1bb: astore 3
      // 1bc: aload 7
      // 1be: monitorexit
      // 1bf: aload 3
      // 1c0: athrow
      // 1c1: astore 3
      // 1c2: aload 0
      // 1c3: aload 3
      // 1c4: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 1c7: aload 2
      // 1c8: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(Context var0, boolean var1) {
      Object var2 = null;
      if (var0 == null) {
         return null;
      } else if (var1) {
         try {
            StringBuilder var3 = new StringBuilder();
            var3.append(var0.getApplicationContext().getFilesDir());
            var3.append(File.separator);
            var3.append("stateless");
            return var3.toString();
         } catch (Throwable var8) {
            boolean var10001 = false;
            return (String)var2;
         }
      } else {
         try {
            StringBuilder var11 = new StringBuilder();
            var11.append(var0.getApplicationContext().getFilesDir());
            var11.append(File.separator);
            var11.append(".emitter");
            return var11.toString();
         } catch (Throwable var9) {
            boolean var12 = false;
            return (String)var2;
         }
      }
   }

   public static void a(Context param0, String param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ifnonnull 02c
      // 004: new java/lang/StringBuilder
      // 007: astore 1
      // 008: aload 1
      // 009: invokespecial java/lang/StringBuilder.<init> ()V
      // 00c: aload 1
      // 00d: ldc "[lbs-build] fileDir not exist, thread is "
      // 00f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 012: pop
      // 013: aload 1
      // 014: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 017: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 01a: pop
      // 01b: ldc "AmapLBS"
      // 01d: bipush 1
      // 01e: anewarray 4
      // 021: dup
      // 022: bipush 0
      // 023: aload 1
      // 024: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 027: aastore
      // 028: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 02b: return
      // 02c: new java/io/File
      // 02f: astore 5
      // 031: aload 5
      // 033: aload 1
      // 034: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 037: aload 5
      // 039: invokevirtual java/io/File.isDirectory ()Z
      // 03c: ifne 067
      // 03f: new java/lang/StringBuilder
      // 042: astore 1
      // 043: aload 1
      // 044: invokespecial java/lang/StringBuilder.<init> ()V
      // 047: aload 1
      // 048: ldc "[lbs-build] fileDir not exist, thread is "
      // 04a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04d: pop
      // 04e: aload 1
      // 04f: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 052: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 055: pop
      // 056: ldc "AmapLBS"
      // 058: bipush 1
      // 059: anewarray 4
      // 05c: dup
      // 05d: bipush 0
      // 05e: aload 1
      // 05f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 062: aastore
      // 063: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 066: return
      // 067: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 06a: astore 1
      // 06b: aload 1
      // 06c: monitorenter
      // 06d: aload 5
      // 06f: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 072: astore 5
      // 074: new java/lang/StringBuilder
      // 077: astore 6
      // 079: aload 6
      // 07b: invokespecial java/lang/StringBuilder.<init> ()V
      // 07e: aload 6
      // 080: ldc "[lbs-build] delete file begin "
      // 082: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 085: pop
      // 086: aload 6
      // 088: aload 5
      // 08a: arraylength
      // 08b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 08e: pop
      // 08f: aload 6
      // 091: ldc ", thread is "
      // 093: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 096: pop
      // 097: aload 6
      // 099: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 09c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 09f: pop
      // 0a0: ldc "AmapLBS"
      // 0a2: bipush 1
      // 0a3: anewarray 4
      // 0a6: dup
      // 0a7: bipush 0
      // 0a8: aload 6
      // 0aa: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ad: aastore
      // 0ae: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 0b1: aload 5
      // 0b3: ifnull 1c6
      // 0b6: aload 5
      // 0b8: arraylength
      // 0b9: iload 2
      // 0ba: if_icmplt 1c6
      // 0bd: ldc "AmapLBS"
      // 0bf: bipush 1
      // 0c0: anewarray 4
      // 0c3: dup
      // 0c4: bipush 0
      // 0c5: ldc "[lbs-build] file size >= max"
      // 0c7: aastore
      // 0c8: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 0cb: new java/util/ArrayList
      // 0ce: astore 6
      // 0d0: aload 6
      // 0d2: invokespecial java/util/ArrayList.<init> ()V
      // 0d5: aload 5
      // 0d7: arraylength
      // 0d8: istore 4
      // 0da: bipush 0
      // 0db: istore 3
      // 0dc: iload 3
      // 0dd: iload 4
      // 0df: if_icmpge 0fb
      // 0e2: aload 5
      // 0e4: iload 3
      // 0e5: aaload
      // 0e6: astore 7
      // 0e8: aload 7
      // 0ea: ifnull 0f5
      // 0ed: aload 6
      // 0ef: aload 7
      // 0f1: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 0f4: pop
      // 0f5: iinc 3 1
      // 0f8: goto 0dc
      // 0fb: aload 6
      // 0fd: invokevirtual java/util/ArrayList.size ()I
      // 100: iload 2
      // 101: if_icmplt 1d4
      // 104: new com/umeng/commonsdk/stateless/d$4
      // 107: astore 7
      // 109: aload 7
      // 10b: invokespecial com/umeng/commonsdk/stateless/d$4.<init> ()V
      // 10e: aload 6
      // 110: aload 7
      // 112: invokestatic java/util/Collections.sort (Ljava/util/List;Ljava/util/Comparator;)V
      // 115: getstatic com/umeng/commonsdk/statistics/common/ULog.DEBUG Z
      // 118: ifeq 161
      // 11b: bipush 0
      // 11c: istore 3
      // 11d: iload 3
      // 11e: aload 6
      // 120: invokevirtual java/util/ArrayList.size ()I
      // 123: if_icmpge 161
      // 126: new java/lang/StringBuilder
      // 129: astore 7
      // 12b: aload 7
      // 12d: invokespecial java/lang/StringBuilder.<init> ()V
      // 130: aload 7
      // 132: ldc "[lbs-build] overrun native file is "
      // 134: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 137: pop
      // 138: aload 7
      // 13a: aload 6
      // 13c: iload 3
      // 13d: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 140: checkcast java/io/File
      // 143: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 146: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 149: pop
      // 14a: ldc "AmapLBS"
      // 14c: bipush 1
      // 14d: anewarray 4
      // 150: dup
      // 151: bipush 0
      // 152: aload 7
      // 154: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 157: aastore
      // 158: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 15b: iinc 3 1
      // 15e: goto 11d
      // 161: bipush 0
      // 162: istore 3
      // 163: iload 3
      // 164: aload 6
      // 166: invokevirtual java/util/ArrayList.size ()I
      // 169: iload 2
      // 16a: isub
      // 16b: if_icmpgt 1d4
      // 16e: aload 6
      // 170: iload 3
      // 171: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 174: ifnull 1c0
      // 177: new java/lang/StringBuilder
      // 17a: astore 7
      // 17c: aload 7
      // 17e: invokespecial java/lang/StringBuilder.<init> ()V
      // 181: aload 7
      // 183: ldc "[lbs-build] overrun remove file is "
      // 185: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 188: pop
      // 189: aload 7
      // 18b: aload 6
      // 18d: iload 3
      // 18e: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 191: checkcast java/io/File
      // 194: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 197: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 19a: pop
      // 19b: ldc "AmapLBS"
      // 19d: bipush 1
      // 19e: anewarray 4
      // 1a1: dup
      // 1a2: bipush 0
      // 1a3: aload 7
      // 1a5: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1a8: aastore
      // 1a9: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 1ac: aload 6
      // 1ae: iload 3
      // 1af: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 1b2: checkcast java/io/File
      // 1b5: invokevirtual java/io/File.delete ()Z
      // 1b8: pop
      // 1b9: aload 6
      // 1bb: iload 3
      // 1bc: invokevirtual java/util/ArrayList.remove (I)Ljava/lang/Object;
      // 1bf: pop
      // 1c0: iinc 3 1
      // 1c3: goto 163
      // 1c6: ldc "AmapLBS"
      // 1c8: bipush 1
      // 1c9: anewarray 4
      // 1cc: dup
      // 1cd: bipush 0
      // 1ce: ldc "[lbs-build] file size < max"
      // 1d0: aastore
      // 1d1: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 1d4: new java/lang/StringBuilder
      // 1d7: astore 6
      // 1d9: aload 6
      // 1db: invokespecial java/lang/StringBuilder.<init> ()V
      // 1de: aload 6
      // 1e0: ldc "[lbs-build] delete file end "
      // 1e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1e5: pop
      // 1e6: aload 6
      // 1e8: aload 5
      // 1ea: arraylength
      // 1eb: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 1ee: pop
      // 1ef: aload 6
      // 1f1: ldc ", thread is "
      // 1f3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f6: pop
      // 1f7: aload 6
      // 1f9: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 1fc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 1ff: pop
      // 200: ldc "AmapLBS"
      // 202: bipush 1
      // 203: anewarray 4
      // 206: dup
      // 207: bipush 0
      // 208: aload 6
      // 20a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 20d: aastore
      // 20e: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 211: aload 1
      // 212: monitorexit
      // 213: goto 223
      // 216: astore 5
      // 218: aload 1
      // 219: monitorexit
      // 21a: aload 5
      // 21c: athrow
      // 21d: astore 1
      // 21e: aload 0
      // 21f: aload 1
      // 220: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 223: return
      // 224: astore 7
      // 226: goto 1c0
   }

   public static void a(Context param0, String param1, String param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ifnonnull 005
      // 004: return
      // 005: new java/io/File
      // 008: astore 6
      // 00a: aload 6
      // 00c: aload 1
      // 00d: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 010: aload 6
      // 012: invokevirtual java/io/File.isDirectory ()Z
      // 015: ifne 019
      // 018: return
      // 019: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 01c: astore 1
      // 01d: aload 1
      // 01e: monitorenter
      // 01f: new com/umeng/commonsdk/stateless/d$5
      // 022: astore 7
      // 024: aload 7
      // 026: aload 2
      // 027: invokespecial com/umeng/commonsdk/stateless/d$5.<init> (Ljava/lang/String;)V
      // 02a: aload 6
      // 02c: aload 7
      // 02e: invokevirtual java/io/File.listFiles (Ljava/io/FilenameFilter;)[Ljava/io/File;
      // 031: astore 2
      // 032: aload 2
      // 033: ifnull 14f
      // 036: aload 2
      // 037: arraylength
      // 038: iload 3
      // 039: if_icmplt 14f
      // 03c: ldc "AmapLBS"
      // 03e: bipush 1
      // 03f: anewarray 4
      // 042: dup
      // 043: bipush 0
      // 044: ldc "[lbs-build] file size >= max"
      // 046: aastore
      // 047: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 04a: new java/util/ArrayList
      // 04d: astore 6
      // 04f: aload 6
      // 051: invokespecial java/util/ArrayList.<init> ()V
      // 054: aload 2
      // 055: arraylength
      // 056: istore 5
      // 058: bipush 0
      // 059: istore 4
      // 05b: iload 4
      // 05d: iload 5
      // 05f: if_icmpge 07b
      // 062: aload 2
      // 063: iload 4
      // 065: aaload
      // 066: astore 7
      // 068: aload 7
      // 06a: ifnull 075
      // 06d: aload 6
      // 06f: aload 7
      // 071: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 074: pop
      // 075: iinc 4 1
      // 078: goto 05b
      // 07b: aload 6
      // 07d: invokevirtual java/util/ArrayList.size ()I
      // 080: iload 3
      // 081: if_icmplt 15d
      // 084: new com/umeng/commonsdk/stateless/d$6
      // 087: astore 7
      // 089: aload 7
      // 08b: invokespecial com/umeng/commonsdk/stateless/d$6.<init> ()V
      // 08e: aload 6
      // 090: aload 7
      // 092: invokestatic java/util/Collections.sort (Ljava/util/List;Ljava/util/Comparator;)V
      // 095: getstatic com/umeng/commonsdk/statistics/common/ULog.DEBUG Z
      // 098: ifeq 0e4
      // 09b: bipush 0
      // 09c: istore 4
      // 09e: iload 4
      // 0a0: aload 6
      // 0a2: invokevirtual java/util/ArrayList.size ()I
      // 0a5: if_icmpge 0e4
      // 0a8: new java/lang/StringBuilder
      // 0ab: astore 7
      // 0ad: aload 7
      // 0af: invokespecial java/lang/StringBuilder.<init> ()V
      // 0b2: aload 7
      // 0b4: ldc "[lbs-build] overrun native file is "
      // 0b6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b9: pop
      // 0ba: aload 7
      // 0bc: aload 6
      // 0be: iload 4
      // 0c0: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 0c3: checkcast java/io/File
      // 0c6: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 0c9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0cc: pop
      // 0cd: ldc "AmapLBS"
      // 0cf: bipush 1
      // 0d0: anewarray 4
      // 0d3: dup
      // 0d4: bipush 0
      // 0d5: aload 7
      // 0d7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0da: aastore
      // 0db: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 0de: iinc 4 1
      // 0e1: goto 09e
      // 0e4: bipush 0
      // 0e5: istore 4
      // 0e7: iload 4
      // 0e9: aload 6
      // 0eb: invokevirtual java/util/ArrayList.size ()I
      // 0ee: iload 3
      // 0ef: isub
      // 0f0: if_icmpgt 15d
      // 0f3: aload 6
      // 0f5: iload 4
      // 0f7: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 0fa: ifnull 149
      // 0fd: new java/lang/StringBuilder
      // 100: astore 7
      // 102: aload 7
      // 104: invokespecial java/lang/StringBuilder.<init> ()V
      // 107: aload 7
      // 109: ldc "[lbs-build] overrun remove file is "
      // 10b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10e: pop
      // 10f: aload 7
      // 111: aload 6
      // 113: iload 4
      // 115: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 118: checkcast java/io/File
      // 11b: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 11e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 121: pop
      // 122: ldc "AmapLBS"
      // 124: bipush 1
      // 125: anewarray 4
      // 128: dup
      // 129: bipush 0
      // 12a: aload 7
      // 12c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 12f: aastore
      // 130: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 133: aload 6
      // 135: iload 4
      // 137: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 13a: checkcast java/io/File
      // 13d: invokevirtual java/io/File.delete ()Z
      // 140: pop
      // 141: aload 6
      // 143: iload 4
      // 145: invokevirtual java/util/ArrayList.remove (I)Ljava/lang/Object;
      // 148: pop
      // 149: iinc 4 1
      // 14c: goto 0e7
      // 14f: ldc "AmapLBS"
      // 151: bipush 1
      // 152: anewarray 4
      // 155: dup
      // 156: bipush 0
      // 157: ldc "[lbs-build] file size < max"
      // 159: aastore
      // 15a: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 15d: new java/lang/StringBuilder
      // 160: astore 6
      // 162: aload 6
      // 164: invokespecial java/lang/StringBuilder.<init> ()V
      // 167: aload 6
      // 169: ldc "[lbs-build] delete file end "
      // 16b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 16e: pop
      // 16f: aload 6
      // 171: aload 2
      // 172: arraylength
      // 173: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 176: pop
      // 177: aload 6
      // 179: ldc ", thread is "
      // 17b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17e: pop
      // 17f: aload 6
      // 181: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 184: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 187: pop
      // 188: ldc "AmapLBS"
      // 18a: bipush 1
      // 18b: anewarray 4
      // 18e: dup
      // 18f: bipush 0
      // 190: aload 6
      // 192: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 195: aastore
      // 196: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 199: aload 1
      // 19a: monitorexit
      // 19b: goto 1a9
      // 19e: astore 2
      // 19f: aload 1
      // 1a0: monitorexit
      // 1a1: aload 2
      // 1a2: athrow
      // 1a3: astore 1
      // 1a4: aload 0
      // 1a5: aload 1
      // 1a6: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 1a9: return
      // 1aa: astore 7
      // 1ac: goto 149
   }

   public static boolean a(long var0, long var2) {
      return var0 > var2;
   }

   public static boolean a(File var0) {
      if (var0 == null) {
         return false;
      } else {
         if (var0.isDirectory()) {
            String[] var2 = var0.list();

            for (int var1 = 0; var1 < var2.length; var1++) {
               if (!a(new File(var0, var2[var1]))) {
                  return false;
               }
            }
         }

         return var0.delete();
      }
   }

   public static byte[] a(String param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 03: astore 5
      // 05: aload 5
      // 07: monitorenter
      // 08: aconst_null
      // 09: astore 4
      // 0b: aconst_null
      // 0c: astore 3
      // 0d: aload 3
      // 0e: astore 1
      // 0f: aload 4
      // 11: astore 2
      // 12: new java/io/RandomAccessFile
      // 15: astore 6
      // 17: aload 3
      // 18: astore 1
      // 19: aload 4
      // 1b: astore 2
      // 1c: aload 6
      // 1e: aload 0
      // 1f: ldc "r"
      // 21: invokespecial java/io/RandomAccessFile.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 24: aload 3
      // 25: astore 1
      // 26: aload 4
      // 28: astore 2
      // 29: aload 6
      // 2b: invokevirtual java/io/RandomAccessFile.getChannel ()Ljava/nio/channels/FileChannel;
      // 2e: astore 0
      // 2f: aload 0
      // 30: astore 1
      // 31: aload 0
      // 32: astore 2
      // 33: aload 0
      // 34: getstatic java/nio/channels/FileChannel$MapMode.READ_ONLY Ljava/nio/channels/FileChannel$MapMode;
      // 37: lconst_0
      // 38: aload 0
      // 39: invokevirtual java/nio/channels/FileChannel.size ()J
      // 3c: invokevirtual java/nio/channels/FileChannel.map (Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;
      // 3f: invokevirtual java/nio/MappedByteBuffer.load ()Ljava/nio/MappedByteBuffer;
      // 42: astore 4
      // 44: aload 0
      // 45: astore 1
      // 46: aload 0
      // 47: astore 2
      // 48: aload 0
      // 49: invokevirtual java/nio/channels/FileChannel.size ()J
      // 4c: l2i
      // 4d: newarray 8
      // 4f: astore 3
      // 50: aload 0
      // 51: astore 1
      // 52: aload 0
      // 53: astore 2
      // 54: aload 4
      // 56: invokevirtual java/nio/MappedByteBuffer.remaining ()I
      // 59: ifle 6d
      // 5c: aload 0
      // 5d: astore 1
      // 5e: aload 0
      // 5f: astore 2
      // 60: aload 4
      // 62: aload 3
      // 63: bipush 0
      // 64: aload 4
      // 66: invokevirtual java/nio/MappedByteBuffer.remaining ()I
      // 69: invokevirtual java/nio/MappedByteBuffer.get ([BII)Ljava/nio/ByteBuffer;
      // 6c: pop
      // 6d: aload 0
      // 6e: ifnull 75
      // 71: aload 0
      // 72: invokevirtual java/nio/channels/FileChannel.close ()V
      // 75: aload 5
      // 77: monitorexit
      // 78: aload 3
      // 79: areturn
      // 7a: astore 0
      // 7b: goto b6
      // 7e: astore 0
      // 7f: aload 2
      // 80: astore 1
      // 81: new java/lang/StringBuilder
      // 84: astore 3
      // 85: aload 2
      // 86: astore 1
      // 87: aload 3
      // 88: invokespecial java/lang/StringBuilder.<init> ()V
      // 8b: aload 2
      // 8c: astore 1
      // 8d: aload 3
      // 8e: ldc_w "[stateless] write envelope, e is "
      // 91: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 94: pop
      // 95: aload 2
      // 96: astore 1
      // 97: aload 3
      // 98: aload 0
      // 99: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 9c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 9f: pop
      // a0: aload 2
      // a1: astore 1
      // a2: ldc "walle"
      // a4: bipush 1
      // a5: anewarray 4
      // a8: dup
      // a9: bipush 0
      // aa: aload 3
      // ab: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // ae: aastore
      // af: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // b2: aload 2
      // b3: astore 1
      // b4: aload 0
      // b5: athrow
      // b6: aload 1
      // b7: ifnull be
      // ba: aload 1
      // bb: invokevirtual java/nio/channels/FileChannel.close ()V
      // be: aload 0
      // bf: athrow
      // c0: astore 0
      // c1: aload 5
      // c3: monitorexit
      // c4: aload 0
      // c5: athrow
      // c6: astore 0
      // c7: goto 75
      // ca: astore 1
      // cb: goto be
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] a(byte[] var0) throws IOException {
      Object var2 = null;
      if (var0 != null && var0.length > 0) {
         Deflater var4 = new Deflater();
         var4.setInput(var0);
         var4.finish();
         var0 = new byte[8192];
         a = 0;
         boolean var9 = false /* VF: Semaphore variable */;

         ByteArrayOutputStream var3;
         try {
            var9 = true;
            var3 = new ByteArrayOutputStream();
            var9 = false;
         } finally {
            if (var9) {
               if (var2 != null) {
                  var2.close();
               }
            }
         }

         while (true) {
            try {
               if (var4.finished()) {
                  var4.end();
                  break;
               }

               int var1 = var4.deflate(var0);
               a += var1;
               var3.write(var0, 0, var1);
            } finally {
               ;
            }
         }

         var3.close();
         return var3.toByteArray();
      } else {
         return null;
      }
   }

   public static byte[] a(byte[] var0, byte[] var1) throws Exception {
      Cipher var2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
      var2.init(1, new SecretKeySpec(var1, "AES"), new IvParameterSpec(b));
      return var2.doFinal(var0);
   }

   public static File b(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 06
      // 04: aconst_null
      // 05: areturn
      // 06: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 09: astore 1
      // 0a: aload 1
      // 0b: monitorenter
      // 0c: new java/lang/StringBuilder
      // 0f: astore 2
      // 10: aload 2
      // 11: invokespecial java/lang/StringBuilder.<init> ()V
      // 14: aload 2
      // 15: aload 0
      // 16: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 19: invokevirtual android/content/Context.getFilesDir ()Ljava/io/File;
      // 1c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 1f: pop
      // 20: aload 2
      // 21: getstatic java/io/File.separator Ljava/lang/String;
      // 24: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 27: pop
      // 28: aload 2
      // 29: ldc ".emitter"
      // 2b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2e: pop
      // 2f: aload 2
      // 30: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 33: astore 2
      // 34: aload 2
      // 35: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 38: ifeq 3f
      // 3b: aload 1
      // 3c: monitorexit
      // 3d: aconst_null
      // 3e: areturn
      // 3f: new java/io/File
      // 42: astore 3
      // 43: aload 3
      // 44: aload 2
      // 45: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 48: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 4b: astore 2
      // 4c: aload 2
      // 4d: monitorenter
      // 4e: aload 3
      // 4f: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 52: astore 3
      // 53: aload 3
      // 54: ifnull 79
      // 57: aload 3
      // 58: arraylength
      // 59: ifne 5f
      // 5c: goto 79
      // 5f: new com/umeng/commonsdk/stateless/d$2
      // 62: astore 4
      // 64: aload 4
      // 66: invokespecial com/umeng/commonsdk/stateless/d$2.<init> ()V
      // 69: aload 3
      // 6a: aload 4
      // 6c: invokestatic java/util/Arrays.sort ([Ljava/lang/Object;Ljava/util/Comparator;)V
      // 6f: aload 3
      // 70: bipush 0
      // 71: aaload
      // 72: astore 3
      // 73: aload 2
      // 74: monitorexit
      // 75: aload 1
      // 76: monitorexit
      // 77: aload 3
      // 78: areturn
      // 79: aload 2
      // 7a: monitorexit
      // 7b: aload 1
      // 7c: monitorexit
      // 7d: aconst_null
      // 7e: areturn
      // 7f: astore 3
      // 80: aload 2
      // 81: monitorexit
      // 82: aload 3
      // 83: athrow
      // 84: astore 2
      // 85: aload 1
      // 86: monitorexit
      // 87: aload 2
      // 88: athrow
      // 89: astore 1
      // 8a: aload 0
      // 8b: aload 1
      // 8c: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 8f: aconst_null
      // 90: areturn
   }

   public static String b(String var0) {
      try {
         var0 = Base64.encodeToString(var0.getBytes(), 0);
      } finally {
         ;
      }

      return var0;
   }

   public static boolean b(Context param0, String param1, String param2, byte[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 1
      // 001: istore 4
      // 003: aload 0
      // 004: ifnull 200
      // 007: aconst_null
      // 008: astore 7
      // 00a: aconst_null
      // 00b: astore 8
      // 00d: aconst_null
      // 00e: astore 9
      // 010: aconst_null
      // 011: astore 6
      // 013: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 016: astore 10
      // 018: aload 10
      // 01a: monitorenter
      // 01b: new java/lang/StringBuilder
      // 01e: astore 8
      // 020: aload 8
      // 022: invokespecial java/lang/StringBuilder.<init> ()V
      // 025: aload 8
      // 027: ldc_w "[stateless] begin write envelope, thread is "
      // 02a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02d: pop
      // 02e: aload 8
      // 030: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 033: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 036: pop
      // 037: ldc "walle"
      // 039: bipush 1
      // 03a: anewarray 4
      // 03d: dup
      // 03e: bipush 0
      // 03f: aload 8
      // 041: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 044: aastore
      // 045: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 048: new java/io/File
      // 04b: astore 9
      // 04d: new java/lang/StringBuilder
      // 050: astore 8
      // 052: aload 8
      // 054: invokespecial java/lang/StringBuilder.<init> ()V
      // 057: aload 8
      // 059: aload 0
      // 05a: invokevirtual android/content/Context.getFilesDir ()Ljava/io/File;
      // 05d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 060: pop
      // 061: aload 8
      // 063: ldc_w "/"
      // 066: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 069: pop
      // 06a: aload 8
      // 06c: ldc "stateless"
      // 06e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 071: pop
      // 072: aload 9
      // 074: aload 8
      // 076: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 079: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 07c: aload 9
      // 07e: invokevirtual java/io/File.isDirectory ()Z
      // 081: ifne 08a
      // 084: aload 9
      // 086: invokevirtual java/io/File.mkdir ()Z
      // 089: pop
      // 08a: new java/io/File
      // 08d: astore 8
      // 08f: new java/lang/StringBuilder
      // 092: astore 11
      // 094: aload 11
      // 096: invokespecial java/lang/StringBuilder.<init> ()V
      // 099: aload 11
      // 09b: aload 9
      // 09d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 0a0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a3: pop
      // 0a4: aload 11
      // 0a6: ldc_w "/"
      // 0a9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ac: pop
      // 0ad: aload 11
      // 0af: aload 1
      // 0b0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b3: pop
      // 0b4: aload 8
      // 0b6: aload 11
      // 0b8: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0bb: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 0be: aload 8
      // 0c0: invokevirtual java/io/File.isDirectory ()Z
      // 0c3: ifne 0cc
      // 0c6: aload 8
      // 0c8: invokevirtual java/io/File.mkdir ()Z
      // 0cb: pop
      // 0cc: new java/io/File
      // 0cf: astore 9
      // 0d1: new java/lang/StringBuilder
      // 0d4: astore 1
      // 0d5: aload 1
      // 0d6: invokespecial java/lang/StringBuilder.<init> ()V
      // 0d9: aload 1
      // 0da: aload 8
      // 0dc: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 0df: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e2: pop
      // 0e3: aload 1
      // 0e4: ldc_w "/"
      // 0e7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ea: pop
      // 0eb: aload 1
      // 0ec: aload 2
      // 0ed: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f0: pop
      // 0f1: aload 9
      // 0f3: aload 1
      // 0f4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0f7: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 0fa: aload 9
      // 0fc: invokevirtual java/io/File.exists ()Z
      // 0ff: ifne 108
      // 102: aload 9
      // 104: invokevirtual java/io/File.createNewFile ()Z
      // 107: pop
      // 108: new java/io/FileOutputStream
      // 10b: astore 1
      // 10c: aload 1
      // 10d: aload 9
      // 10f: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 112: aload 1
      // 113: aload 3
      // 114: invokevirtual java/io/FileOutputStream.write ([B)V
      // 117: aload 1
      // 118: invokevirtual java/io/FileOutputStream.close ()V
      // 11b: aload 10
      // 11d: monitorexit
      // 11e: goto 203
      // 121: astore 2
      // 122: bipush 1
      // 123: istore 5
      // 125: aload 7
      // 127: astore 1
      // 128: goto 136
      // 12b: astore 2
      // 12c: goto 133
      // 12f: astore 2
      // 130: aload 6
      // 132: astore 1
      // 133: bipush 0
      // 134: istore 5
      // 136: aload 10
      // 138: monitorexit
      // 139: aload 2
      // 13a: athrow
      // 13b: astore 3
      // 13c: goto 14e
      // 13f: astore 3
      // 140: goto 1a3
      // 143: astore 2
      // 144: goto 136
      // 147: astore 3
      // 148: bipush 0
      // 149: istore 5
      // 14b: aload 8
      // 14d: astore 1
      // 14e: aload 1
      // 14f: astore 2
      // 150: new java/lang/StringBuilder
      // 153: astore 6
      // 155: aload 1
      // 156: astore 2
      // 157: aload 6
      // 159: invokespecial java/lang/StringBuilder.<init> ()V
      // 15c: aload 1
      // 15d: astore 2
      // 15e: aload 6
      // 160: ldc_w "[stateless] write envelope, e is "
      // 163: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 166: pop
      // 167: aload 1
      // 168: astore 2
      // 169: aload 6
      // 16b: aload 3
      // 16c: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 16f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 172: pop
      // 173: aload 1
      // 174: astore 2
      // 175: ldc "walle"
      // 177: bipush 1
      // 178: anewarray 4
      // 17b: dup
      // 17c: bipush 0
      // 17d: aload 6
      // 17f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 182: aastore
      // 183: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 186: aload 1
      // 187: astore 2
      // 188: aload 0
      // 189: aload 3
      // 18a: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 18d: iload 5
      // 18f: istore 4
      // 191: aload 1
      // 192: ifnull 1f2
      // 195: iload 5
      // 197: istore 4
      // 199: goto 1ee
      // 19c: astore 3
      // 19d: bipush 0
      // 19e: istore 5
      // 1a0: aload 9
      // 1a2: astore 1
      // 1a3: aload 1
      // 1a4: astore 2
      // 1a5: new java/lang/StringBuilder
      // 1a8: astore 6
      // 1aa: aload 1
      // 1ab: astore 2
      // 1ac: aload 6
      // 1ae: invokespecial java/lang/StringBuilder.<init> ()V
      // 1b1: aload 1
      // 1b2: astore 2
      // 1b3: aload 6
      // 1b5: ldc_w "[stateless] write envelope, e is "
      // 1b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1bb: pop
      // 1bc: aload 1
      // 1bd: astore 2
      // 1be: aload 6
      // 1c0: aload 3
      // 1c1: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 1c4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1c7: pop
      // 1c8: aload 1
      // 1c9: astore 2
      // 1ca: ldc "walle"
      // 1cc: bipush 1
      // 1cd: anewarray 4
      // 1d0: dup
      // 1d1: bipush 0
      // 1d2: aload 6
      // 1d4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1d7: aastore
      // 1d8: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
      // 1db: aload 1
      // 1dc: astore 2
      // 1dd: aload 0
      // 1de: aload 3
      // 1df: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 1e2: iload 5
      // 1e4: istore 4
      // 1e6: aload 1
      // 1e7: ifnull 1f2
      // 1ea: iload 5
      // 1ec: istore 4
      // 1ee: aload 1
      // 1ef: invokevirtual java/io/FileOutputStream.close ()V
      // 1f2: goto 203
      // 1f5: astore 0
      // 1f6: aload 2
      // 1f7: ifnull 1fe
      // 1fa: aload 2
      // 1fb: invokevirtual java/io/FileOutputStream.close ()V
      // 1fe: aload 0
      // 1ff: athrow
      // 200: bipush 0
      // 201: istore 4
      // 203: iload 4
      // 205: ireturn
      // 206: astore 0
      // 207: goto 1f2
      // 20a: astore 1
      // 20b: goto 1fe
   }

   public static byte[] b(byte[] var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance("MD5");
         var1.reset();
         var1.update(var0);
         return var1.digest();
      } catch (Exception var2) {
         return null;
      }
   }

   public static String c(String var0) {
      String var1;
      try {
         var1 = new String(Base64.decode(var0, 0));
      } finally {
         ;
      }

      return var1;
   }

   public static String c(byte[] var0) {
      if (var0 == null) {
         return null;
      } else {
         StringBuffer var2 = new StringBuffer();

         for (int var1 = 0; var1 < var0.length; var1++) {
            var2.append(String.format("%02X", var0[var1]));
         }

         return var2.toString().toLowerCase(Locale.US);
      }
   }

   public static File[] c(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 06
      // 04: aconst_null
      // 05: areturn
      // 06: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 09: astore 1
      // 0a: aload 1
      // 0b: monitorenter
      // 0c: new java/lang/StringBuilder
      // 0f: astore 2
      // 10: aload 2
      // 11: invokespecial java/lang/StringBuilder.<init> ()V
      // 14: aload 2
      // 15: aload 0
      // 16: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 19: invokevirtual android/content/Context.getFilesDir ()Ljava/io/File;
      // 1c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 1f: pop
      // 20: aload 2
      // 21: getstatic java/io/File.separator Ljava/lang/String;
      // 24: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 27: pop
      // 28: aload 2
      // 29: ldc ".emitter"
      // 2b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2e: pop
      // 2f: aload 2
      // 30: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 33: astore 2
      // 34: aload 2
      // 35: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 38: ifeq 3f
      // 3b: aload 1
      // 3c: monitorexit
      // 3d: aconst_null
      // 3e: areturn
      // 3f: new java/io/File
      // 42: astore 3
      // 43: aload 3
      // 44: aload 2
      // 45: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 48: getstatic com/umeng/commonsdk/stateless/d.c Ljava/lang/Object;
      // 4b: astore 2
      // 4c: aload 2
      // 4d: monitorenter
      // 4e: aload 3
      // 4f: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 52: astore 3
      // 53: aload 3
      // 54: ifnull 75
      // 57: aload 3
      // 58: arraylength
      // 59: ifne 5f
      // 5c: goto 75
      // 5f: new com/umeng/commonsdk/stateless/d$3
      // 62: astore 4
      // 64: aload 4
      // 66: invokespecial com/umeng/commonsdk/stateless/d$3.<init> ()V
      // 69: aload 3
      // 6a: aload 4
      // 6c: invokestatic java/util/Arrays.sort ([Ljava/lang/Object;Ljava/util/Comparator;)V
      // 6f: aload 2
      // 70: monitorexit
      // 71: aload 1
      // 72: monitorexit
      // 73: aload 3
      // 74: areturn
      // 75: aload 2
      // 76: monitorexit
      // 77: aload 1
      // 78: monitorexit
      // 79: aconst_null
      // 7a: areturn
      // 7b: astore 3
      // 7c: aload 2
      // 7d: monitorexit
      // 7e: aload 3
      // 7f: athrow
      // 80: astore 2
      // 81: aload 1
      // 82: monitorexit
      // 83: aload 2
      // 84: athrow
      // 85: astore 1
      // 86: aload 0
      // 87: aload 1
      // 88: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 8b: aconst_null
      // 8c: areturn
   }

   public static String d(String var0) {
      boolean var3 = TextUtils.isEmpty(var0);
      String var5 = "";
      if (var3) {
         return "";
      } else if (var0.indexOf("envelope") >= 0) {
         return "";
      } else {
         int var1 = var0.lastIndexOf("_");
         String var4 = var5;
         if (var1 >= 0) {
            int var2 = var0.lastIndexOf(".");
            var4 = var5;
            if (var2 >= 0) {
               var4 = var0.substring(var1 + 1, var2);
            }
         }

         return var4;
      }
   }
}
