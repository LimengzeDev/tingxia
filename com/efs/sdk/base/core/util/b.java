package com.efs.sdk.base.core.util;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public final class b {
   private static final Random a = new Random();

   public static String a(com.efs.sdk.base.core.d.b var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.a.a);
      var1.append("_");
      var1.append(var0.a.d);
      var1.append("_");
      var1.append(var0.a.e);
      var1.append("_");
      var1.append(var0.a.b);
      var1.append("_");
      var1.append(d.a());
      var1.append("_");
      var1.append(a.nextInt(10000));
      var1.append("_");
      com.efs.sdk.base.core.a.a.a();
      var1.append(com.efs.sdk.base.core.a.a.b());
      return var1.toString();
   }

   public static String a(File var0) {
      return e(var0);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Throwable var2) {
            Log.e("efs.util.file", "safe close error", var2);
            return;
         }
      }
   }

   public static void a(File param0, File param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc 524288
      // 02: newarray 8
      // 04: astore 6
      // 06: aload 1
      // 07: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 0a: astore 3
      // 0b: aload 3
      // 0c: invokevirtual java/io/File.exists ()Z
      // 0f: ifne 17
      // 12: aload 3
      // 13: invokevirtual java/io/File.mkdirs ()Z
      // 16: pop
      // 17: aload 1
      // 18: astore 4
      // 1a: aload 1
      // 1b: invokevirtual java/io/File.isDirectory ()Z
      // 1e: ifeq 2f
      // 21: new java/io/File
      // 24: dup
      // 25: aload 1
      // 26: aload 0
      // 27: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 2a: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 2d: astore 4
      // 2f: aconst_null
      // 30: astore 1
      // 31: aconst_null
      // 32: astore 5
      // 34: new java/io/FileInputStream
      // 37: astore 3
      // 38: aload 3
      // 39: aload 0
      // 3a: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 3d: new java/io/FileOutputStream
      // 40: astore 1
      // 41: aload 1
      // 42: aload 4
      // 44: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 47: aload 3
      // 48: aload 6
      // 4a: invokevirtual java/io/InputStream.read ([B)I
      // 4d: istore 2
      // 4e: iload 2
      // 4f: bipush -1
      // 50: if_icmpeq 5e
      // 53: aload 1
      // 54: aload 6
      // 56: bipush 0
      // 57: iload 2
      // 58: invokevirtual java/io/OutputStream.write ([BII)V
      // 5b: goto 47
      // 5e: aload 3
      // 5f: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 62: goto 9b
      // 65: astore 0
      // 66: goto 71
      // 69: astore 4
      // 6b: goto 78
      // 6e: astore 0
      // 6f: aconst_null
      // 70: astore 1
      // 71: goto a5
      // 74: astore 4
      // 76: aconst_null
      // 77: astore 1
      // 78: goto 8e
      // 7b: astore 0
      // 7c: aconst_null
      // 7d: astore 4
      // 7f: aload 1
      // 80: astore 3
      // 81: aload 4
      // 83: astore 1
      // 84: goto a5
      // 87: astore 4
      // 89: aconst_null
      // 8a: astore 1
      // 8b: aload 5
      // 8d: astore 3
      // 8e: ldc "efs.util.file"
      // 90: ldc "error when copy"
      // 92: aload 4
      // 94: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 97: aload 3
      // 98: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 9b: aload 1
      // 9c: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 9f: aload 0
      // a0: invokestatic com/efs/sdk/base/core/util/b.b (Ljava/io/File;)V
      // a3: return
      // a4: astore 0
      // a5: aload 3
      // a6: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // a9: aload 1
      // aa: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // ad: aload 0
      // ae: athrow
   }

   public static boolean a(File var0, String var1) {
      return a(var0, var1.getBytes());
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(File var0, byte[] var1) {
      StringBuilder var4 = null;

      FileOutputStream var5;
      try {
         var5 = new FileOutputStream(var0);
      } catch (Throwable var17) {
         Throwable var3 = var17;

         try {
            var4 = new StringBuilder("write file error, filename is ");
            var4.append(var0.getName());
            Log.e("efs.util.file", var4.toString(), var3);
         } finally {
            a(var4);
         }

         return false;
      }

      try {
         var5.write(var1);
         var5.flush();
      } finally {
         ;
      }

      boolean var2 = true;
      a(var5);
      return var2;
   }

   public static byte[] a(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: newarray 8
      // 03: astore 3
      // 04: aconst_null
      // 05: astore 5
      // 07: aconst_null
      // 08: astore 4
      // 0a: aload 4
      // 0c: astore 1
      // 0d: new java/io/FileInputStream
      // 10: astore 2
      // 11: aload 4
      // 13: astore 1
      // 14: aload 2
      // 15: aload 0
      // 16: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
      // 19: aload 3
      // 1a: astore 0
      // 1b: aload 2
      // 1c: invokevirtual java/io/InputStream.available ()I
      // 1f: newarray 8
      // 21: astore 1
      // 22: aload 1
      // 23: astore 0
      // 24: aload 2
      // 25: aload 1
      // 26: invokevirtual java/io/InputStream.read ([B)I
      // 29: pop
      // 2a: aload 2
      // 2b: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 2e: goto 5e
      // 31: astore 0
      // 32: aload 2
      // 33: astore 1
      // 34: goto 60
      // 37: astore 4
      // 39: aload 2
      // 3a: astore 1
      // 3b: aload 0
      // 3c: astore 2
      // 3d: aload 1
      // 3e: astore 0
      // 3f: goto 4d
      // 42: astore 0
      // 43: goto 60
      // 46: astore 4
      // 48: aload 5
      // 4a: astore 0
      // 4b: aload 3
      // 4c: astore 2
      // 4d: aload 0
      // 4e: astore 1
      // 4f: ldc "efs.util.file"
      // 51: ldc "read data error"
      // 53: aload 4
      // 55: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 58: aload 0
      // 59: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 5c: aload 2
      // 5d: astore 1
      // 5e: aload 1
      // 5f: areturn
      // 60: aload 1
      // 61: invokestatic com/efs/sdk/base/core/util/b.a (Ljava/io/Closeable;)V
      // 64: aload 0
      // 65: athrow
   }

   public static com.efs.sdk.base.core.d.b b(String var0) {
      String[] var2 = var0.split("_");
      if (var2.length != 7) {
         Log.w("efs.util.file", "File name error, name is ".concat(String.valueOf(var0)));
         return null;
      } else {
         String var3 = var2[0];
         var0 = var2[1];
         byte var1 = Byte.valueOf(var2[2]);
         com.efs.sdk.base.core.d.b var5 = new com.efs.sdk.base.core.d.b(var3, Byte.valueOf(var2[3]));
         var5.a(var0);
         var5.a(var1);
         return var5;
      }
   }

   public static void b(File var0) {
      if (var0 != null && var0.exists()) {
         if (var0.isDirectory()) {
            File[] var3 = var0.listFiles();
            if (var3 != null && var3.length > 0) {
               int var2 = var3.length;

               for (int var1 = 0; var1 < var2; var1++) {
                  b(var3[var1]);
               }
            }
         }

         var0.delete();
      }
   }

   public static long c(File var0) {
      boolean var3 = var0.isDirectory();
      long var4 = 0L;
      long var6;
      if (var3) {
         File[] var8 = var0.listFiles();
         if (var8 == null) {
            return 0L;
         }

         int var2 = var8.length;
         int var1 = 0;

         while (true) {
            var6 = var4;
            if (var1 >= var2) {
               break;
            }

            var4 += c(var8[var1]);
            var1++;
         }
      } else {
         var6 = 0L + var0.length();
      }

      return var6;
   }

   public static List<File> d(File var0) {
      if (var0.isFile()) {
         return Collections.emptyList();
      } else {
         File[] var3 = var0.listFiles();
         if (var3 != null && var3.length > 0) {
            ArrayList var5 = new ArrayList();

            for (File var4 : var3) {
               if (var4.isFile()) {
                  var5.add(var4);
               } else {
                  var5.addAll(d(var4));
               }
            }

            return var5;
         } else {
            return Collections.emptyList();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String e(File var0) {
      boolean var2 = var0.exists();
      String var4 = "";
      if (!var2) {
         return "";
      } else {
         StringBuilder var6 = null;

         FileInputStream var5;
         try {
            var5 = new FileInputStream(var0);
         } finally {
            ;
         }

         label256: {
            Throwable var10000;
            label242: {
               byte[] var3;
               try {
                  var3 = new byte[1024];
                  var6 = new StringBuilder();
               } catch (Throwable var48) {
                  var10000 = var48;
                  boolean var10001 = false;
                  break label242;
               }

               while (true) {
                  int var1;
                  try {
                     var1 = var5.read(var3);
                  } catch (Throwable var46) {
                     var10000 = var46;
                     boolean var53 = false;
                     break;
                  }

                  if (var1 <= 0) {
                     try {
                        var50 = var6.toString();
                        break label256;
                     } catch (Throwable var45) {
                        var10000 = var45;
                        boolean var55 = false;
                        break;
                     }
                  }

                  try {
                     String var49 = new String(var3, 0, var1);
                     var6.append(var49);
                  } catch (Throwable var47) {
                     var10000 = var47;
                     boolean var54 = false;
                     break;
                  }
               }
            }

            Throwable var51 = var10000;

            try {
               Log.e("efs.util.file", "read file error", var51);
            } finally {
               a(var5);
            }

            return var4;
         }

         a(var5);
         return var50;
      }
   }
}
