package com.uc.crashsdk.a;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;

public final class b {
   private static final int[] a = new int[]{126, 147, 115, 241, 101, 198, 215, 134};
   private static final int[] b = new int[]{125, 185, 233, 226, 129, 142, 151, 176};
   private static final int[] c = new int[]{238, 185, 233, 179, 129, 142, 151, 167};

   public static String a(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/io/File
      // 03: dup
      // 04: aload 0
      // 05: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 08: astore 3
      // 09: aload 3
      // 0a: invokevirtual java/io/File.exists ()Z
      // 0d: istore 2
      // 0e: aconst_null
      // 0f: astore 4
      // 11: iload 2
      // 12: ifne 17
      // 15: aconst_null
      // 16: areturn
      // 17: new java/io/FileInputStream
      // 1a: astore 0
      // 1b: aload 0
      // 1c: aload 3
      // 1d: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 20: aload 3
      // 21: invokevirtual java/io/File.length ()J
      // 24: l2i
      // 25: newarray 8
      // 27: astore 3
      // 28: aload 0
      // 29: aload 3
      // 2a: invokevirtual java/io/FileInputStream.read ([B)I
      // 2d: pop
      // 2e: aload 0
      // 2f: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 32: aload 3
      // 33: getstatic com/uc/crashsdk/a/b.a [I
      // 36: invokestatic com/uc/crashsdk/a/b.a ([B[I)[B
      // 39: astore 0
      // 3a: aload 0
      // 3b: ifnull 6d
      // 3e: aload 0
      // 3f: arraylength
      // 40: ifle 6d
      // 43: aload 0
      // 44: arraylength
      // 45: bipush 1
      // 46: isub
      // 47: istore 1
      // 48: aload 0
      // 49: iload 1
      // 4a: baload
      // 4b: bipush 10
      // 4d: if_icmpne 5e
      // 50: new java/lang/String
      // 53: dup
      // 54: aload 0
      // 55: bipush 0
      // 56: iload 1
      // 57: invokespecial java/lang/String.<init> ([BII)V
      // 5a: astore 0
      // 5b: goto 67
      // 5e: new java/lang/String
      // 61: dup
      // 62: aload 0
      // 63: invokespecial java/lang/String.<init> ([B)V
      // 66: astore 0
      // 67: aconst_null
      // 68: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 6b: aload 0
      // 6c: areturn
      // 6d: aconst_null
      // 6e: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 71: aconst_null
      // 72: areturn
      // 73: astore 3
      // 74: goto 90
      // 77: astore 3
      // 78: goto 85
      // 7b: astore 3
      // 7c: aload 4
      // 7e: astore 0
      // 7f: goto 90
      // 82: astore 3
      // 83: aconst_null
      // 84: astore 0
      // 85: aload 3
      // 86: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 89: aload 0
      // 8a: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 8d: aconst_null
      // 8e: areturn
      // 8f: astore 3
      // 90: aload 0
      // 91: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 94: aload 3
      // 95: athrow
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(String var0, String var1, boolean var2) {
      if (!var2) {
         return var0;
      } else if (g.a(var0)) {
         return var0;
      } else {
         File var10 = new File(var0);
         if (var10.exists() && var10.length() <= 3145728L) {
            byte[] var9 = g.e(var10);
            if (var9 != null && var9.length > 0) {
               boolean var5 = true;
               boolean var43;
               byte[] var45;
               if (var2) {
                  ByteArrayOutputStream var7;
                  label408: {
                     label421: {
                        Throwable var8;
                        label422: {
                           try {
                              var7 = new ByteArrayOutputStream();
                           } catch (Throwable var41) {
                              var8 = var41;
                              var6 = null;
                              var7 = null;
                              break label422;
                           }

                           try {
                              var6 = new GZIPOutputStream(var7);
                           } finally {
                              ;
                           }

                           label402:
                           try {
                              var6.write(var9);
                              var7.flush();
                              break label421;
                           } finally {
                              break label402;
                           }
                        }

                        boolean var21 = false /* VF: Semaphore variable */;

                        try {
                           var21 = true;
                           g.a(var8);
                           var21 = false;
                        } finally {
                           if (var21) {
                              g.a(var7);
                              g.a(var6);
                           }
                        }

                        g.a(var7);
                        break label408;
                     }

                     g.a(var7);
                  }

                  g.a(var6);

                  label396: {
                     try {
                        var45 = var7.toByteArray();
                     } catch (Throwable var39) {
                        g.a(var39);
                        var43 = false;
                        var45 = var9;
                        break label396;
                     }

                     var43 = true;
                  }

                  if (!var43 || var45 == null || var45.length <= 0) {
                     return var0;
                  }

                  StringBuilder var46 = new StringBuilder();
                  var46.append(var0);
                  var46.append(var1);
                  var1 = var46.toString();
                  var43 = true;
               } else {
                  var1 = var0;
                  var43 = false;
                  var45 = var9;
               }

               if (var43) {
                  boolean var4;
                  String var48;
                  if (var1.equals(var10.getName())) {
                     StringBuilder var47 = new StringBuilder();
                     var47.append(var1);
                     var47.append(".tmp");
                     var48 = var47.toString();
                     var4 = true;
                  } else {
                     var48 = var1;
                     var4 = false;
                  }

                  File var49 = new File(var48);
                  if (!g.a(var49, var45)) {
                     var43 = false;
                  } else {
                     var43 = var5;
                     if (var4) {
                        var10.delete();
                        var49.renameTo(var10);
                        var43 = var5;
                     }
                  }

                  if (var43) {
                     return var1;
                  }
               }
            }
         }

         return var0;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(String var0, String var1) {
      label96:
      try {
         File var3 = new File(var0);
         if (var3.exists()) {
            var3.delete();
         }

         var16 = new FileOutputStream(var3);
      } catch (Throwable var15) {
         g.a(var15);
         var16 = null;
         break label96;
      }

      boolean var2 = false;
      if (var16 == null) {
         return false;
      } else {
         byte[] var17 = b(var1.getBytes(), a);
         if (var17 == null) {
            g.a(var16);
            return false;
         } else {
            try {
               var16.write(var17);
            } catch (Throwable var14) {
               Throwable var18 = var14;

               try {
                  g.a(var18);
                  return var2;
               } finally {
                  g.a(var16);
               }
            }

            return true;
         }
      }
   }

   private static byte[] a(byte[] var0, int[] var1) {
      if (var0.length - 0 >= 2 && var1 != null && var1.length == 8) {
         int var5 = var0.length - 2 - 0;

         byte[] var6;
         try {
            var6 = new byte[var5];
         } catch (Exception var7) {
            g.a(var7);
            return null;
         }

         int var3 = 0;

         byte var4;
         for (var4 = 0; var3 < var5; var3++) {
            byte var2 = (byte)(var0[var3 + 0] ^ var1[var3 % 8]);
            var6[var3] = var2;
            var4 ^= var2;
         }

         return var0[var5 + 0] == (byte)((var1[0] ^ var4) & 0xFF) && var0[var5 + 1 + 0] == (byte)((var1[1] ^ var4) & 0xFF) ? var6 : null;
      } else {
         return null;
      }
   }

   private static byte[] b(byte[] var0, int[] var1) {
      if (var0 != null && var1 != null && var1.length == 8) {
         int var4 = var0.length;

         byte[] var6;
         try {
            var6 = new byte[var4 + 2];
         } catch (Exception var7) {
            g.a(var7);
            return null;
         }

         int var2 = 0;

         byte var3;
         for (var3 = 0; var2 < var4; var2++) {
            byte var5 = var0[var2];
            var6[var2] = (byte)(var1[var2 % 8] ^ var5);
            var3 ^= var5;
         }

         var6[var4] = (byte)(var1[0] ^ var3);
         var6[var4 + 1] = (byte)(var1[1] ^ var3);
         return var6;
      } else {
         return null;
      }
   }
}
