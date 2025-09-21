package top.zibin.luban;

import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;

public enum Checker {
   SINGLE;

   private static final Checker[] $VALUES;
   private static final String JPG = ".jpg";
   private static final String TAG = "Luban";
   private final byte[] JPEG_SIGNATURE = new byte[]{-1, -40, -1};

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Checker var0 = new Checker();
      SINGLE = var0;
      $VALUES = new Checker[]{var0};
   }

   private int getOrientation(byte[] var1) {
      if (var1 == null) {
         return 0;
      } else {
         int var2 = 0;

         while (true) {
            label132: {
               int var3;
               while (true) {
                  var3 = var2;
                  if (var2 + 3 < var1.length) {
                     int var4 = var2 + 1;
                     var3 = var4;
                     if ((var1[var2] & 255) == 255) {
                        int var5 = var1[var4] & 255;
                        if (var5 == 255) {
                           var2 = var4;
                           continue;
                        }

                        var2 = ++var4;
                        if (var5 == 216) {
                           continue;
                        }

                        if (var5 == 1) {
                           var2 = var4;
                           continue;
                        }

                        var3 = var4;
                        if (var5 != 217) {
                           if (var5 != 218) {
                              int var6 = this.pack(var1, var4, 2, false);
                              if (var6 < 2) {
                                 break label132;
                              }

                              var2 = var4 + var6;
                              if (var2 > var1.length) {
                                 break label132;
                              }

                              if (var5 != 225 || var6 < 8 || this.pack(var1, var4 + 2, 4, false) != 1165519206 || this.pack(var1, var4 + 6, 2, false) != 0) {
                                 continue;
                              }

                              var3 = var4 + 8;
                              var2 = var6 - 8;
                              break;
                           }

                           var3 = var4;
                        }
                     }
                  }

                  var2 = 0;
                  break;
               }

               if (var2 > 8) {
                  int var13 = this.pack(var1, var3, 4, false);
                  if (var13 != 1229531648 && var13 != 1296891946) {
                     Log.e("Luban", "Invalid byte order");
                     return 0;
                  }

                  boolean var7;
                  if (var13 == 1229531648) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  int var15 = this.pack(var1, var3 + 4, 4, var7) + 2;
                  if (var15 < 10 || var15 > var2) {
                     Log.e("Luban", "Invalid offset");
                     return 0;
                  }

                  var13 = var3 + var15;
                  var3 = var2 - var15;

                  for (var2 = this.pack(var1, var13 - 2, 2, var7); var2 > 0 && var3 >= 12; var2--) {
                     if (this.pack(var1, var13, 2, var7) == 274) {
                        var2 = this.pack(var1, var13 + 8, 2, var7);
                        if (var2 != 1) {
                           if (var2 != 3) {
                              if (var2 != 6) {
                                 if (var2 != 8) {
                                    Log.e("Luban", "Unsupported orientation");
                                    return 0;
                                 }

                                 return 270;
                              }

                              return 90;
                           }

                           return 180;
                        }

                        return 0;
                     }

                     var13 += 12;
                     var3 -= 12;
                  }
               }

               Log.e("Luban", "Orientation not found");
               return 0;
            }

            Log.e("Luban", "Invalid length");
            return 0;
         }
      }
   }

   public static boolean isContent(String var0) {
      return TextUtils.isEmpty(var0) ? false : var0.startsWith("content://");
   }

   private boolean isJPG(byte[] var1) {
      if (var1 != null && var1.length >= 3) {
         byte var2 = var1[0];
         byte var3 = var1[1];
         byte var4 = var1[2];
         return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{var2, var3, var4});
      } else {
         return false;
      }
   }

   private int pack(byte[] var1, int var2, int var3, boolean var4) {
      byte var5;
      if (var4) {
         var2 += var3 - 1;
         var5 = -1;
      } else {
         var5 = 1;
      }

      int var6;
      for (var6 = 0; var3 > 0; var3--) {
         var6 = var1[var2] & 255 | var6 << 8;
         var2 += var5;
      }

      return var6;
   }

   private byte[] toByteArray(InputStream param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnonnull 08
      // 04: bipush 0
      // 05: newarray 8
      // 07: areturn
      // 08: new java/io/ByteArrayOutputStream
      // 0b: dup
      // 0c: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 0f: astore 3
      // 10: sipush 4096
      // 13: newarray 8
      // 15: astore 4
      // 17: aload 1
      // 18: aload 4
      // 1a: bipush 0
      // 1b: sipush 4096
      // 1e: invokevirtual java/io/InputStream.read ([BII)I
      // 21: istore 2
      // 22: iload 2
      // 23: bipush -1
      // 24: if_icmpeq 32
      // 27: aload 3
      // 28: aload 4
      // 2a: bipush 0
      // 2b: iload 2
      // 2c: invokevirtual java/io/ByteArrayOutputStream.write ([BII)V
      // 2f: goto 17
      // 32: aload 3
      // 33: invokevirtual java/io/ByteArrayOutputStream.close ()V
      // 36: aload 3
      // 37: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 3a: areturn
      // 3b: astore 1
      // 3c: goto 48
      // 3f: astore 1
      // 40: aload 3
      // 41: invokevirtual java/io/ByteArrayOutputStream.close ()V
      // 44: bipush 0
      // 45: newarray 8
      // 47: areturn
      // 48: aload 3
      // 49: invokevirtual java/io/ByteArrayOutputStream.close ()V
      // 4c: aload 1
      // 4d: athrow
      // 4e: astore 1
      // 4f: goto 36
      // 52: astore 1
      // 53: goto 44
      // 56: astore 3
      // 57: goto 4c
   }

   String extSuffix(InputStreamProvider var1) {
      try {
         Options var2 = new Options();
         var2.inJustDecodeBounds = true;
         BitmapFactory.decodeStream(var1.open(), null, var2);
         return var2.outMimeType.replace("image/", ".");
      } catch (Exception var3) {
         return ".jpg";
      }
   }

   int getOrientation(InputStream var1) {
      return this.getOrientation(this.toByteArray(var1));
   }

   boolean isJPG(InputStream var1) {
      return this.isJPG(this.toByteArray(var1));
   }

   boolean needCompress(int var1, String var2) {
      boolean var4 = true;
      boolean var3 = var4;
      if (var1 > 0) {
         File var5 = new File(var2);
         if (var5.exists() && var5.length() > (long)var1 << 10) {
            var3 = var4;
         } else {
            var3 = false;
         }
      }

      return var3;
   }
}
