package com.uc.crashsdk.a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class c {
   static final boolean a = true;
   private static String b;

   public static void a(byte[] var0, int var1, byte[] var2) {
      if (!a && var2.length != 4) {
         throw new AssertionError();
      } else {
         for (int var3 = 0; var3 < 4; var3++) {
            var0[var3 + var1] = var2[var3];
         }
      }
   }

   public static boolean a(File var0, String var1, String var2) {
      for (int var3 = 0; var3 < 2; var3++) {
         if (b(var0, var1, var2)) {
            return true;
         }

         StringBuilder var4 = new StringBuilder("upload try again: ");
         var4.append(var1);
         com.uc.crashsdk.a.a.a("crashsdk", var4.toString());
      }

      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean a(byte[] var0, String var1, String var2) {
      StringBuilder var5 = new StringBuilder("Uploading to ");
      var5.append(var2);
      com.uc.crashsdk.a.a.a(var5.toString());
      Object var7 = null;
      boolean var223 = false /* VF: Semaphore variable */;

      HttpURLConnection var6;
      label1093: {
         try {
            var223 = true;
            URL var247 = new URL(var2);
            var6 = (HttpURLConnection)var247.openConnection();
            var223 = false;
         } finally {
            if (var223) {
               var242 = null;
               var6 = null;
               var238 = var6;
               var246 = (OutputStream)var7;
               break label1093;
            }
         }

         boolean var208 = false /* VF: Semaphore variable */;

         try {
            var208 = true;
            var6.setConnectTimeout(10000);
            var6.setReadTimeout(60000);
            var6.setDoInput(true);
            var6.setDoOutput(true);
            var6.setRequestMethod("POST");
            var6.setUseCaches(false);
            var243 = new StringBuilder();
            var243.append("------------izQ290kHh6g3Yn2IeyJCoc\r\n");
            var243.append("Content-Disposition: form-data; name=\"file\";");
            var243.append(" filename=\"");
            var243.append(var1);
            var243.append("\"\r\n");
            var243.append("Content-Type: application/octet-stream\r\n");
            var243.append("\r\n");
            int var3 = var243.length();
            int var4 = var0.length;
            var6.setRequestProperty("Content-Type", "multipart/form-data; boundary=----------izQ290kHh6g3Yn2IeyJCoc");
            var5 = new StringBuilder("form-data; name=\"file\"; filename=");
            var5.append(var1);
            var6.setRequestProperty("Content-Disposition", var5.toString());
            var6.setRequestProperty("Content-Length", String.valueOf(var3 + 40 + var4));
            var246 = var6.getOutputStream();
            var208 = false;
         } finally {
            if (var208) {
               var242 = null;
               var238 = null;
               var246 = (OutputStream)var7;
               break label1093;
            }
         }

         Throwable var10000;
         label1094: {
            int var244;
            try {
               var246.write(var243.toString().getBytes());
               var246.write(var0);
               var246.write("\r\n------------izQ290kHh6g3Yn2IeyJCoc--\r\n".getBytes());
               var244 = var6.getResponseCode();
               StringBuilder var239 = new StringBuilder("Response code: ");
               var239.append(var244);
               com.uc.crashsdk.a.a.a("crashsdk", var239.toString());
            } catch (Throwable var237) {
               var10000 = var237;
               boolean var10001 = false;
               break label1094;
            }

            if (var244 != 200) {
               g.a(var246);
               g.a(null);
               g.a(null);
               if (var6 != null) {
                  try {
                     var6.disconnect();
                  } finally {
                     return false;
                  }
               }

               return false;
            }

            try {
               var242 = var6.getInputStream();
            } catch (Throwable var236) {
               var10000 = var236;
               boolean var255 = false;
               break label1094;
            }

            try {
               var240 = new byte[1024];
               var238 = new ByteArrayOutputStream(var242.available());
            } finally {
               ;
            }

            while (true) {
               try {
                  var244 = var242.read(var240);
               } catch (Throwable var232) {
                  var10000 = var232;
                  boolean var256 = false;
                  break;
               }

               if (var244 == -1) {
                  try {
                     var7 = var238.toByteArray();
                  } catch (Throwable var231) {
                     var10000 = var231;
                     boolean var258 = false;
                     break;
                  }

                  if (var7 == null) {
                     g.a(var246);
                     g.a(var242);
                     g.a((Closeable)var238);
                     if (var6 != null) {
                        try {
                           var6.disconnect();
                        } finally {
                           return false;
                        }
                     }

                     return false;
                  }

                  try {
                     StringBuilder var8 = new StringBuilder("Log upload response: ");
                     var1 = new String((byte[])var7);
                     var8.append(var1);
                     com.uc.crashsdk.a.a.a("crashsdk", var8.toString());
                  } catch (Throwable var230) {
                     var10000 = var230;
                     boolean var259 = false;
                     break;
                  }

                  g.a(var246);
                  g.a(var242);
                  g.a((Closeable)var238);
                  if (var6 != null) {
                     try {
                        var6.disconnect();
                     } finally {
                        return true;
                     }
                  }

                  return true;
               }

               try {
                  var238.write(var240, 0, var244);
               } catch (Throwable var233) {
                  var10000 = var233;
                  boolean var257 = false;
                  break;
               }
            }

            var1 = var10000;
            break label1093;
         }

         var1 = var10000;
         var242 = null;
         var238 = null;
      }

      try {
         g.b((Throwable)var1);
      } finally {
         g.a(var246);
         g.a(var242);
         g.a((Closeable)var238);
         if (var6 != null) {
            label1038:
            try {
               var6.disconnect();
            } finally {
               break label1038;
            }
         }
      }

      return false;
   }

   public static byte[] a() {
      return new byte[]{48, 25, 6, 55};
   }

   private static byte[] a(File param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual java/io/File.isFile ()Z
      // 04: istore 4
      // 06: aconst_null
      // 07: astore 9
      // 09: aconst_null
      // 0a: astore 10
      // 0c: aconst_null
      // 0d: astore 6
      // 0f: aconst_null
      // 10: astore 11
      // 12: iload 4
      // 14: ifne 19
      // 17: aconst_null
      // 18: areturn
      // 19: aload 0
      // 1a: invokevirtual java/io/File.length ()J
      // 1d: l2i
      // 1e: istore 2
      // 1f: new java/io/FileInputStream
      // 22: astore 5
      // 24: aload 5
      // 26: aload 0
      // 27: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 2a: aload 10
      // 2c: astore 6
      // 2e: aload 5
      // 30: astore 7
      // 32: new java/io/BufferedInputStream
      // 35: astore 8
      // 37: aload 10
      // 39: astore 6
      // 3b: aload 5
      // 3d: astore 7
      // 3f: aload 8
      // 41: aload 5
      // 43: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
      // 46: aload 11
      // 48: astore 0
      // 49: iload 2
      // 4a: newarray 8
      // 4c: astore 6
      // 4e: bipush 0
      // 4f: istore 1
      // 50: iload 1
      // 51: iload 2
      // 52: if_icmpge 70
      // 55: aload 6
      // 57: astore 0
      // 58: aload 8
      // 5a: aload 6
      // 5c: iload 1
      // 5d: iload 2
      // 5e: iload 1
      // 5f: isub
      // 60: invokevirtual java/io/BufferedInputStream.read ([BII)I
      // 63: istore 3
      // 64: bipush -1
      // 65: iload 3
      // 66: if_icmpeq 70
      // 69: iload 1
      // 6a: iload 3
      // 6b: iadd
      // 6c: istore 1
      // 6d: goto 50
      // 70: aload 8
      // 72: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 75: aload 5
      // 77: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 7a: goto c1
      // 7d: astore 0
      // 7e: aload 8
      // 80: astore 6
      // 82: goto c9
      // 85: astore 6
      // 87: aload 8
      // 89: astore 9
      // 8b: aload 6
      // 8d: astore 8
      // 8f: goto a7
      // 92: astore 8
      // 94: aconst_null
      // 95: astore 0
      // 96: goto a7
      // 99: astore 0
      // 9a: aconst_null
      // 9b: astore 5
      // 9d: goto c9
      // a0: astore 8
      // a2: aconst_null
      // a3: astore 0
      // a4: aconst_null
      // a5: astore 5
      // a7: aload 9
      // a9: astore 6
      // ab: aload 5
      // ad: astore 7
      // af: aload 8
      // b1: invokestatic com/uc/crashsdk/a/g.b (Ljava/lang/Throwable;)V
      // b4: aload 9
      // b6: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // b9: aload 5
      // bb: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // be: aload 0
      // bf: astore 6
      // c1: aload 6
      // c3: areturn
      // c4: astore 0
      // c5: aload 7
      // c7: astore 5
      // c9: aload 6
      // cb: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // ce: aload 5
      // d0: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // d3: aload 0
      // d4: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] a(String var0, byte[] var1, boolean var2) {
      boolean var168 = false /* VF: Semaphore variable */;

      InputStream var4;
      OutputStream var5;
      HttpURLConnection var6;
      label880: {
         try {
            var168 = true;
            URL var185 = new URL((String)var0);
            var186 = (HttpURLConnection)var185.openConnection();
            var168 = false;
         } finally {
            if (var168) {
               Object var182 = null;
               var4 = null;
               var5 = null;
               Object var7 = null;
               var6 = (HttpURLConnection)var182;
               var183 = (ByteArrayOutputStream)var7;
               break label880;
            }
         }

         try {
            var186.setConnectTimeout(5000);
            var186.setReadTimeout(5000);
            var186.setDoInput(true);
            var186.setDoOutput(true);
            var186.setRequestMethod("POST");
            var186.setUseCaches(false);
            var186.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            var186.setRequestProperty("Content-Length", String.valueOf(var1.length));
            var5 = var186.getOutputStream();
         } finally {
            ;
         }

         Throwable var10000;
         label881: {
            int var3;
            try {
               var5.write(var1);
               var3 = var186.getResponseCode();
            } catch (Throwable var180) {
               var10000 = var180;
               boolean var10001 = false;
               break label881;
            }

            if (var3 != 200) {
               g.a(var5);
               g.a(null);
               g.a(null);
               if (var186 != null) {
                  try {
                     var186.disconnect();
                  } finally {
                     return null;
                  }
               }

               return null;
            }

            InputStream var188;
            try {
               var188 = var186.getInputStream();
            } catch (Throwable var179) {
               var10000 = var179;
               boolean var194 = false;
               break label881;
            }

            boolean var107 = false /* VF: Semaphore variable */;

            try {
               var107 = true;
               var0 = new byte[1024];
               var183 = new ByteArrayOutputStream(var188.available());
               var107 = false;
            } finally {
               if (var107) {
                  var183 = null;
                  var6 = var186;
                  var4 = var188;
                  break label880;
               }
            }

            while (true) {
               try {
                  var3 = var188.read((byte[])var0);
               } catch (Throwable var177) {
                  var10000 = var177;
                  boolean var195 = false;
                  break;
               }

               if (var3 == -1) {
                  try {
                     var181 = var183.toByteArray();
                  } catch (Throwable var174) {
                     var10000 = var174;
                     boolean var197 = false;
                     break;
                  }

                  g.a(var5);
                  g.a(var188);
                  g.a(var183);
                  if (var186 != null) {
                     try {
                        var186.disconnect();
                     } finally {
                        return var181;
                     }
                  }

                  return var181;
               }

               try {
                  var183.write((byte[])var0, 0, var3);
               } catch (Throwable var176) {
                  var10000 = var176;
                  boolean var196 = false;
                  break;
               }
            }

            var0 = var10000;
            var6 = var186;
            var4 = var188;
            break label880;
         }

         var0 = var10000;
         Object var187 = null;
         var183 = null;
         var6 = var186;
         var4 = (InputStream)var187;
      }

      if (var2) {
         try {
            g.a((Throwable)var0);
         } finally {
            g.a(var5);
            g.a(var4);
            g.a(var183);
            if (var6 != null) {
               label831:
               try {
                  var6.disconnect();
               } finally {
                  break label831;
               }
            }
         }
      }

      return null;
   }

   private static byte[] a(byte[] var0) {
      byte[] var2 = new byte[var0.length + 16];
      int var1 = var0.length;
      var2[0] = (byte)(var1 >> 0 & 0xFF);
      var2[1] = (byte)(var1 >> 8 & 0xFF);
      var2[2] = (byte)(var1 >> 16 & 0xFF);
      var2[3] = (byte)(var1 >> 24 & 0xFF);

      for (int var3 = 4; var3 < 16; var3++) {
         var2[var3] = 0;
      }

      System.arraycopy(var0, 0, var2, 16, var0.length);
      return var2;
   }

   public static byte[] a(byte[] var0, byte[] var1) {
      return a(var0, var1, true, false);
   }

   public static byte[] a(byte[] var0, byte[] var1, boolean var2) {
      return a(var0, var1, var2, true);
   }

   private static byte[] a(byte[] var0, byte[] var1, boolean var2, boolean var3) {
      IvParameterSpec var5 = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
      SecretKeySpec var6 = new SecretKeySpec(var1, "AES");
      Cipher var7 = Cipher.getInstance("AES/CBC/PKCS5Padding");
      byte var4;
      if (var2) {
         var4 = 1;
      } else {
         var4 = 2;
      }

      var7.init(var4, var6, var5);
      if (var2) {
         if (!var3) {
            var0 = a(var0);
         }

         return var7.doFinal(var0);
      } else {
         return var7.doFinal(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static boolean b(File var0, String var1, String var2) {
      Exception var10000;
      label33: {
         try {
            var7 = a(var0);
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label33;
         }

         if (var7 == null) {
            return false;
         }

         try {
            if (var7.length == 0) {
               return false;
            }
         } catch (Exception var5) {
            var10000 = var5;
            boolean var9 = false;
            break label33;
         }

         try {
            return a(var7, var1, var2);
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10 = false;
         }
      }

      Exception var8 = var10000;
      g.a(var8);
      return false;
   }

   public static byte[] b(byte[] var0, byte[] var1) {
      return a(var0, var1, true, true);
   }
}
