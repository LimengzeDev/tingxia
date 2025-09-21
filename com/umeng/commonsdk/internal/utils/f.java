package com.umeng.commonsdk.internal.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;

public class f {
   private static final String a = "\n";
   private static final byte[] b = "\nexit\n".getBytes();
   private static byte[] c = new byte[32];

   public static String a(String... param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/lang/ProcessBuilder
      // 003: astore 2
      // 004: aload 2
      // 005: bipush 0
      // 006: anewarray 17
      // 009: invokespecial java/lang/ProcessBuilder.<init> ([Ljava/lang/String;)V
      // 00c: aload 2
      // 00d: aload 0
      // 00e: invokevirtual java/lang/ProcessBuilder.command ([Ljava/lang/String;)Ljava/lang/ProcessBuilder;
      // 011: invokevirtual java/lang/ProcessBuilder.start ()Ljava/lang/Process;
      // 014: astore 0
      // 015: aload 0
      // 016: invokevirtual java/lang/Process.getOutputStream ()Ljava/io/OutputStream;
      // 019: astore 2
      // 01a: aload 0
      // 01b: invokevirtual java/lang/Process.getInputStream ()Ljava/io/InputStream;
      // 01e: astore 3
      // 01f: aload 0
      // 020: invokevirtual java/lang/Process.getErrorStream ()Ljava/io/InputStream;
      // 023: astore 4
      // 025: aload 2
      // 026: getstatic com/umeng/commonsdk/internal/utils/f.b [B
      // 029: invokevirtual java/io/OutputStream.write ([B)V
      // 02c: aload 2
      // 02d: invokevirtual java/io/OutputStream.flush ()V
      // 030: aload 0
      // 031: invokevirtual java/lang/Process.waitFor ()I
      // 034: pop
      // 035: new java/io/InputStreamReader
      // 038: astore 6
      // 03a: aload 6
      // 03c: aload 3
      // 03d: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
      // 040: new java/io/BufferedReader
      // 043: astore 8
      // 045: aload 8
      // 047: aload 6
      // 049: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 04c: aload 8
      // 04e: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 051: astore 5
      // 053: aload 5
      // 055: ifnull 0bf
      // 058: new java/lang/StringBuilder
      // 05b: astore 10
      // 05d: aload 10
      // 05f: invokespecial java/lang/StringBuilder.<init> ()V
      // 062: aload 10
      // 064: astore 9
      // 066: aload 10
      // 068: astore 7
      // 06a: aload 10
      // 06c: aload 5
      // 06e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 071: pop
      // 072: aload 10
      // 074: astore 9
      // 076: aload 10
      // 078: astore 7
      // 07a: aload 10
      // 07c: getstatic com/umeng/commonsdk/internal/utils/f.a Ljava/lang/String;
      // 07f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 082: pop
      // 083: aload 10
      // 085: astore 9
      // 087: aload 10
      // 089: astore 7
      // 08b: aload 8
      // 08d: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 090: astore 11
      // 092: aload 10
      // 094: astore 5
      // 096: aload 11
      // 098: ifnull 0c2
      // 09b: aload 10
      // 09d: astore 9
      // 09f: aload 10
      // 0a1: astore 7
      // 0a3: aload 10
      // 0a5: aload 11
      // 0a7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0aa: pop
      // 0ab: aload 10
      // 0ad: astore 9
      // 0af: aload 10
      // 0b1: astore 7
      // 0b3: aload 10
      // 0b5: getstatic com/umeng/commonsdk/internal/utils/f.a Ljava/lang/String;
      // 0b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bb: pop
      // 0bc: goto 083
      // 0bf: aconst_null
      // 0c0: astore 5
      // 0c2: aload 5
      // 0c4: astore 9
      // 0c6: aload 5
      // 0c8: astore 7
      // 0ca: aload 4
      // 0cc: getstatic com/umeng/commonsdk/internal/utils/f.c [B
      // 0cf: invokevirtual java/io/InputStream.read ([B)I
      // 0d2: istore 1
      // 0d3: iload 1
      // 0d4: ifle 0da
      // 0d7: goto 0c2
      // 0da: aload 2
      // 0db: aload 4
      // 0dd: aload 3
      // 0de: aload 6
      // 0e0: aload 8
      // 0e2: invokestatic com/umeng/commonsdk/internal/utils/f.a (Ljava/io/OutputStream;Ljava/io/InputStream;Ljava/io/InputStream;Ljava/io/InputStreamReader;Ljava/io/BufferedReader;)V
      // 0e5: aload 5
      // 0e7: astore 3
      // 0e8: aload 0
      // 0e9: ifnull 2b8
      // 0ec: aload 5
      // 0ee: astore 2
      // 0ef: aload 0
      // 0f0: invokestatic com/umeng/commonsdk/internal/utils/f.c (Ljava/lang/Process;)V
      // 0f3: aload 2
      // 0f4: astore 3
      // 0f5: goto 2b8
      // 0f8: astore 5
      // 0fa: aload 2
      // 0fb: astore 5
      // 0fd: aload 3
      // 0fe: astore 7
      // 100: aload 8
      // 102: astore 3
      // 103: aload 9
      // 105: astore 2
      // 106: goto 26f
      // 109: astore 5
      // 10b: aload 2
      // 10c: astore 5
      // 10e: aload 7
      // 110: astore 2
      // 111: goto 2a3
      // 114: astore 5
      // 116: aload 2
      // 117: astore 9
      // 119: aload 3
      // 11a: astore 7
      // 11c: aload 6
      // 11e: astore 3
      // 11f: aload 8
      // 121: astore 2
      // 122: goto 240
      // 125: astore 5
      // 127: aconst_null
      // 128: astore 9
      // 12a: aload 2
      // 12b: astore 5
      // 12d: aload 3
      // 12e: astore 7
      // 130: aload 8
      // 132: astore 3
      // 133: aload 9
      // 135: astore 2
      // 136: goto 26f
      // 139: astore 5
      // 13b: aconst_null
      // 13c: astore 7
      // 13e: aload 2
      // 13f: astore 5
      // 141: aload 7
      // 143: astore 2
      // 144: goto 2a3
      // 147: astore 5
      // 149: aconst_null
      // 14a: astore 8
      // 14c: aload 2
      // 14d: astore 9
      // 14f: aload 3
      // 150: astore 7
      // 152: aload 6
      // 154: astore 3
      // 155: aload 8
      // 157: astore 2
      // 158: goto 240
      // 15b: astore 5
      // 15d: aconst_null
      // 15e: astore 8
      // 160: aload 2
      // 161: astore 5
      // 163: aload 3
      // 164: astore 7
      // 166: aload 8
      // 168: astore 3
      // 169: goto 26d
      // 16c: astore 5
      // 16e: aconst_null
      // 16f: astore 8
      // 171: aload 2
      // 172: astore 5
      // 174: aload 3
      // 175: astore 7
      // 177: aload 8
      // 179: astore 3
      // 17a: goto 29b
      // 17d: astore 5
      // 17f: aconst_null
      // 180: astore 6
      // 182: aconst_null
      // 183: astore 8
      // 185: aload 2
      // 186: astore 9
      // 188: aload 3
      // 189: astore 7
      // 18b: aload 8
      // 18d: astore 3
      // 18e: aload 6
      // 190: astore 2
      // 191: goto 240
      // 194: astore 5
      // 196: aconst_null
      // 197: astore 6
      // 199: aload 2
      // 19a: astore 5
      // 19c: aload 3
      // 19d: astore 7
      // 19f: aload 6
      // 1a1: astore 2
      // 1a2: goto 268
      // 1a5: astore 5
      // 1a7: aconst_null
      // 1a8: astore 6
      // 1aa: aload 2
      // 1ab: astore 5
      // 1ad: aload 3
      // 1ae: astore 7
      // 1b0: aload 6
      // 1b2: astore 2
      // 1b3: goto 296
      // 1b6: astore 5
      // 1b8: aconst_null
      // 1b9: astore 8
      // 1bb: aconst_null
      // 1bc: astore 6
      // 1be: aload 6
      // 1c0: astore 4
      // 1c2: aload 2
      // 1c3: astore 9
      // 1c5: aload 3
      // 1c6: astore 7
      // 1c8: aload 8
      // 1ca: astore 3
      // 1cb: aload 6
      // 1cd: astore 2
      // 1ce: goto 240
      // 1d1: astore 4
      // 1d3: aconst_null
      // 1d4: astore 4
      // 1d6: aload 2
      // 1d7: astore 5
      // 1d9: aload 3
      // 1da: astore 7
      // 1dc: aload 4
      // 1de: astore 3
      // 1df: goto 263
      // 1e2: astore 4
      // 1e4: aconst_null
      // 1e5: astore 4
      // 1e7: aload 2
      // 1e8: astore 5
      // 1ea: aload 3
      // 1eb: astore 7
      // 1ed: aload 4
      // 1ef: astore 3
      // 1f0: goto 291
      // 1f3: astore 5
      // 1f5: aconst_null
      // 1f6: astore 4
      // 1f8: aconst_null
      // 1f9: astore 3
      // 1fa: aload 3
      // 1fb: astore 6
      // 1fd: aload 6
      // 1ff: astore 7
      // 201: aload 2
      // 202: astore 9
      // 204: aload 6
      // 206: astore 2
      // 207: goto 240
      // 20a: astore 3
      // 20b: goto 25b
      // 20e: astore 3
      // 20f: goto 289
      // 212: astore 5
      // 214: aconst_null
      // 215: astore 7
      // 217: aconst_null
      // 218: astore 4
      // 21a: aload 4
      // 21c: astore 3
      // 21d: aload 3
      // 21e: astore 2
      // 21f: aload 2
      // 220: astore 9
      // 222: goto 240
      // 225: astore 2
      // 226: goto 259
      // 229: astore 2
      // 22a: goto 287
      // 22d: astore 5
      // 22f: aconst_null
      // 230: astore 9
      // 232: aconst_null
      // 233: astore 7
      // 235: aload 7
      // 237: astore 4
      // 239: aload 4
      // 23b: astore 3
      // 23c: aload 3
      // 23d: astore 2
      // 23e: aload 2
      // 23f: astore 0
      // 240: aload 9
      // 242: aload 4
      // 244: aload 7
      // 246: aload 3
      // 247: aload 2
      // 248: invokestatic com/umeng/commonsdk/internal/utils/f.a (Ljava/io/OutputStream;Ljava/io/InputStream;Ljava/io/InputStream;Ljava/io/InputStreamReader;Ljava/io/BufferedReader;)V
      // 24b: aload 0
      // 24c: ifnull 253
      // 24f: aload 0
      // 250: invokestatic com/umeng/commonsdk/internal/utils/f.c (Ljava/lang/Process;)V
      // 253: aload 5
      // 255: athrow
      // 256: astore 0
      // 257: aconst_null
      // 258: astore 0
      // 259: aconst_null
      // 25a: astore 2
      // 25b: aconst_null
      // 25c: astore 7
      // 25e: aconst_null
      // 25f: astore 3
      // 260: aload 2
      // 261: astore 5
      // 263: aload 3
      // 264: astore 2
      // 265: aload 3
      // 266: astore 4
      // 268: aload 2
      // 269: astore 3
      // 26a: aload 2
      // 26b: astore 6
      // 26d: aload 3
      // 26e: astore 2
      // 26f: aload 5
      // 271: aload 4
      // 273: aload 7
      // 275: aload 6
      // 277: aload 3
      // 278: invokestatic com/umeng/commonsdk/internal/utils/f.a (Ljava/io/OutputStream;Ljava/io/InputStream;Ljava/io/InputStream;Ljava/io/InputStreamReader;Ljava/io/BufferedReader;)V
      // 27b: aload 2
      // 27c: astore 3
      // 27d: aload 0
      // 27e: ifnull 2b8
      // 281: goto 0ef
      // 284: astore 0
      // 285: aconst_null
      // 286: astore 0
      // 287: aconst_null
      // 288: astore 2
      // 289: aconst_null
      // 28a: astore 7
      // 28c: aconst_null
      // 28d: astore 3
      // 28e: aload 2
      // 28f: astore 5
      // 291: aload 3
      // 292: astore 2
      // 293: aload 3
      // 294: astore 4
      // 296: aload 2
      // 297: astore 3
      // 298: aload 2
      // 299: astore 6
      // 29b: aload 3
      // 29c: astore 2
      // 29d: aload 3
      // 29e: astore 8
      // 2a0: aload 7
      // 2a2: astore 3
      // 2a3: aload 5
      // 2a5: aload 4
      // 2a7: aload 3
      // 2a8: aload 6
      // 2aa: aload 8
      // 2ac: invokestatic com/umeng/commonsdk/internal/utils/f.a (Ljava/io/OutputStream;Ljava/io/InputStream;Ljava/io/InputStream;Ljava/io/InputStreamReader;Ljava/io/BufferedReader;)V
      // 2af: aload 2
      // 2b0: astore 3
      // 2b1: aload 0
      // 2b2: ifnull 2b8
      // 2b5: goto 0ef
      // 2b8: aload 3
      // 2b9: ifnonnull 2be
      // 2bc: aconst_null
      // 2bd: areturn
      // 2be: aload 3
      // 2bf: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 2c2: areturn
   }

   private static void a(OutputStream var0, InputStream var1, InputStream var2, InputStreamReader var3, BufferedReader var4) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var9) {
         }
      }

      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var8) {
         }
      }

      if (var2 != null) {
         try {
            var2.close();
         } catch (IOException var7) {
         }
      }

      if (var3 != null) {
         try {
            var3.close();
         } catch (IOException var6) {
         }
      }

      if (var4 != null) {
         try {
            var4.close();
         } catch (IOException var5) {
         }
      }
   }

   private static void a(Process var0) {
      int var1 = b(var0);
      if (var1 != 0) {
         try {
            android.os.Process.killProcess(var1);
         } catch (Exception var4) {
            try {
               var0.destroy();
            } catch (Exception var3) {
            }
         }
      }
   }

   private static int b(Process var0) {
      String var3 = var0.toString();

      try {
         return Integer.parseInt(var3.substring(var3.indexOf("=") + 1, var3.indexOf("]")));
      } catch (Exception var2) {
         return 0;
      }
   }

   private static void c(Process var0) {
      if (var0 != null) {
         try {
            if (var0.exitValue() != 0) {
               a(var0);
            }
         } catch (IllegalThreadStateException var2) {
            a(var0);
         }
      }
   }
}
