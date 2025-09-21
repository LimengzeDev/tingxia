package com.luck.picture.lib.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.io.FileOutputStream;

public class BitmapUtils {
   private static final int ARGB_8888_MEMORY_BYTE = 4;
   private static final int MAX_BITMAP_SIZE = 104857600;

   public static int computeSize(int var0, int var1) {
      byte var6 = 1;
      int var5 = var0;
      if (var0 % 2 == 1) {
         var5 = var0 + 1;
      }

      var0 = var1;
      if (var1 % 2 == 1) {
         var0 = var1 + 1;
      }

      var1 = Math.max(var5, var0);
      float var4 = (float)Math.min(var5, var0) / (float)var1;
      if (!(var4 <= 1.0F) || !((double)var4 > 0.5625)) {
         double var2 = (double)var4;
         if (var2 <= 0.5625 && var2 > 0.5) {
            var0 = var1 / 1280;
            if (var0 == 0) {
               var0 = var6;
            }

            return var0;
         } else {
            return (int)Math.ceil((double)var1 / (1280.0 / var2));
         }
      } else if (var1 < 1664) {
         return 1;
      } else if (var1 < 4990) {
         return 2;
      } else {
         return var1 > 4990 && var1 < 10240 ? 4 : var1 / 1280;
      }
   }

   public static int[] getMaxImageSize(int var0, int var1) {
      if (var0 == 0 && var1 == 0) {
         return new int[]{-1, -1};
      } else {
         int var4 = computeSize(var0, var1);
         long var6 = getTotalMemory();
         int var3 = -1;
         int var5 = -1;
         boolean var2 = false;

         while (!var2) {
            var3 = var0 / var4;
            var5 = var1 / var4;
            if ((long)(var3 * var5 * 4) > var6) {
               var4 *= 2;
            } else {
               var2 = true;
            }
         }

         return new int[]{var3, var5};
      }
   }

   public static long getTotalMemory() {
      long var2 = Runtime.getRuntime().totalMemory();
      long var0 = var2;
      if (var2 > 104857600L) {
         var0 = 104857600L;
      }

      return var0;
   }

   public static int readPictureDegree(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 6
      // 03: aconst_null
      // 04: astore 7
      // 06: aconst_null
      // 07: astore 5
      // 09: aload 6
      // 0b: astore 3
      // 0c: aload 7
      // 0e: astore 4
      // 10: aload 1
      // 11: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 14: ifeq 3d
      // 17: aload 6
      // 19: astore 3
      // 1a: aload 7
      // 1c: astore 4
      // 1e: aload 0
      // 1f: aload 1
      // 20: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 23: invokestatic com/luck/picture/lib/basic/PictureContentResolver.getContentResolverOpenInputStream (Landroid/content/Context;Landroid/net/Uri;)Ljava/io/InputStream;
      // 26: astore 0
      // 27: aload 0
      // 28: astore 3
      // 29: aload 0
      // 2a: astore 4
      // 2c: new androidx/exifinterface/media/ExifInterface
      // 2f: astore 1
      // 30: aload 0
      // 31: astore 3
      // 32: aload 0
      // 33: astore 4
      // 35: aload 1
      // 36: aload 0
      // 37: invokespecial androidx/exifinterface/media/ExifInterface.<init> (Ljava/io/InputStream;)V
      // 3a: goto 50
      // 3d: aload 6
      // 3f: astore 3
      // 40: aload 7
      // 42: astore 4
      // 44: new androidx/exifinterface/media/ExifInterface
      // 47: dup
      // 48: aload 1
      // 49: invokespecial androidx/exifinterface/media/ExifInterface.<init> (Ljava/lang/String;)V
      // 4c: astore 1
      // 4d: aload 5
      // 4f: astore 0
      // 50: aload 0
      // 51: astore 3
      // 52: aload 0
      // 53: astore 4
      // 55: aload 1
      // 56: ldc "Orientation"
      // 58: bipush 1
      // 59: invokevirtual androidx/exifinterface/media/ExifInterface.getAttributeInt (Ljava/lang/String;I)I
      // 5c: istore 2
      // 5d: iload 2
      // 5e: bipush 3
      // 5f: if_icmpeq 84
      // 62: iload 2
      // 63: bipush 6
      // 65: if_icmpeq 7e
      // 68: iload 2
      // 69: bipush 8
      // 6b: if_icmpeq 74
      // 6e: aload 0
      // 6f: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 72: bipush 0
      // 73: ireturn
      // 74: sipush 270
      // 77: istore 2
      // 78: aload 0
      // 79: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 7c: iload 2
      // 7d: ireturn
      // 7e: bipush 90
      // 80: istore 2
      // 81: goto 78
      // 84: sipush 180
      // 87: istore 2
      // 88: goto 78
      // 8b: astore 0
      // 8c: goto 9e
      // 8f: astore 0
      // 90: aload 4
      // 92: astore 3
      // 93: aload 0
      // 94: invokevirtual java/lang/Exception.printStackTrace ()V
      // 97: aload 4
      // 99: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 9c: bipush 0
      // 9d: ireturn
      // 9e: aload 3
      // 9f: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // a2: aload 0
      // a3: athrow
   }

   public static void rotateImage(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 7
      // 003: aconst_null
      // 004: astore 3
      // 005: aconst_null
      // 006: astore 4
      // 008: aconst_null
      // 009: astore 5
      // 00b: aconst_null
      // 00c: astore 8
      // 00e: aload 0
      // 00f: aload 1
      // 010: invokestatic com/luck/picture/lib/utils/BitmapUtils.readPictureDegree (Landroid/content/Context;Ljava/lang/String;)I
      // 013: istore 2
      // 014: iload 2
      // 015: ifle 16e
      // 018: new android/graphics/BitmapFactory$Options
      // 01b: astore 6
      // 01d: aload 6
      // 01f: invokespecial android/graphics/BitmapFactory$Options.<init> ()V
      // 022: aload 6
      // 024: bipush 1
      // 025: putfield android/graphics/BitmapFactory$Options.inJustDecodeBounds Z
      // 028: aload 1
      // 029: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 02c: ifeq 049
      // 02f: aload 0
      // 030: aload 1
      // 031: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 034: invokestatic com/luck/picture/lib/basic/PictureContentResolver.getContentResolverOpenInputStream (Landroid/content/Context;Landroid/net/Uri;)Ljava/io/InputStream;
      // 037: astore 3
      // 038: aload 3
      // 039: astore 5
      // 03b: aload 3
      // 03c: astore 4
      // 03e: aload 3
      // 03f: aconst_null
      // 040: aload 6
      // 042: invokestatic android/graphics/BitmapFactory.decodeStream (Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
      // 045: pop
      // 046: goto 052
      // 049: aload 1
      // 04a: aload 6
      // 04c: invokestatic android/graphics/BitmapFactory.decodeFile (Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
      // 04f: pop
      // 050: aconst_null
      // 051: astore 3
      // 052: aload 3
      // 053: astore 5
      // 055: aload 3
      // 056: astore 4
      // 058: aload 6
      // 05a: aload 6
      // 05c: getfield android/graphics/BitmapFactory$Options.outWidth I
      // 05f: aload 6
      // 061: getfield android/graphics/BitmapFactory$Options.outHeight I
      // 064: invokestatic com/luck/picture/lib/utils/BitmapUtils.computeSize (II)I
      // 067: putfield android/graphics/BitmapFactory$Options.inSampleSize I
      // 06a: aload 3
      // 06b: astore 5
      // 06d: aload 3
      // 06e: astore 4
      // 070: aload 6
      // 072: bipush 0
      // 073: putfield android/graphics/BitmapFactory$Options.inJustDecodeBounds Z
      // 076: aload 3
      // 077: astore 5
      // 079: aload 3
      // 07a: astore 4
      // 07c: aload 1
      // 07d: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 080: ifeq 0a8
      // 083: aload 3
      // 084: astore 5
      // 086: aload 3
      // 087: astore 4
      // 089: aload 0
      // 08a: aload 1
      // 08b: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 08e: invokestatic com/luck/picture/lib/basic/PictureContentResolver.getContentResolverOpenInputStream (Landroid/content/Context;Landroid/net/Uri;)Ljava/io/InputStream;
      // 091: astore 3
      // 092: aload 3
      // 093: astore 5
      // 095: aload 3
      // 096: astore 4
      // 098: aload 3
      // 099: aconst_null
      // 09a: aload 6
      // 09c: invokestatic android/graphics/BitmapFactory.decodeStream (Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
      // 09f: astore 6
      // 0a1: aload 6
      // 0a3: astore 4
      // 0a5: goto 0ba
      // 0a8: aload 3
      // 0a9: astore 5
      // 0ab: aload 3
      // 0ac: astore 4
      // 0ae: aload 1
      // 0af: aload 6
      // 0b1: invokestatic android/graphics/BitmapFactory.decodeFile (Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
      // 0b4: astore 6
      // 0b6: aload 6
      // 0b8: astore 4
      // 0ba: aload 4
      // 0bc: ifnull 14f
      // 0bf: aload 4
      // 0c1: iload 2
      // 0c2: invokestatic com/luck/picture/lib/utils/BitmapUtils.rotatingImage (Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
      // 0c5: astore 5
      // 0c7: aload 8
      // 0c9: astore 6
      // 0cb: aload 7
      // 0cd: astore 4
      // 0cf: aload 1
      // 0d0: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 0d3: ifeq 0ed
      // 0d6: aload 8
      // 0d8: astore 6
      // 0da: aload 7
      // 0dc: astore 4
      // 0de: aload 0
      // 0df: aload 1
      // 0e0: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 0e3: invokestatic com/luck/picture/lib/basic/PictureContentResolver.getContentResolverOpenOutputStream (Landroid/content/Context;Landroid/net/Uri;)Ljava/io/OutputStream;
      // 0e6: checkcast java/io/FileOutputStream
      // 0e9: astore 0
      // 0ea: goto 0fe
      // 0ed: aload 8
      // 0ef: astore 6
      // 0f1: aload 7
      // 0f3: astore 4
      // 0f5: new java/io/FileOutputStream
      // 0f8: dup
      // 0f9: aload 1
      // 0fa: invokespecial java/io/FileOutputStream.<init> (Ljava/lang/String;)V
      // 0fd: astore 0
      // 0fe: aload 0
      // 0ff: astore 6
      // 101: aload 0
      // 102: astore 4
      // 104: aload 5
      // 106: aload 0
      // 107: invokestatic com/luck/picture/lib/utils/BitmapUtils.saveBitmapFile (Landroid/graphics/Bitmap;Ljava/io/FileOutputStream;)V
      // 10a: goto 155
      // 10d: astore 0
      // 10e: aload 5
      // 110: astore 1
      // 111: aload 3
      // 112: astore 5
      // 114: aload 6
      // 116: astore 3
      // 117: goto 15f
      // 11a: astore 0
      // 11b: aload 4
      // 11d: astore 6
      // 11f: aload 5
      // 121: astore 1
      // 122: aload 3
      // 123: astore 4
      // 125: aload 0
      // 126: astore 3
      // 127: aload 6
      // 129: astore 0
      // 12a: goto 16b
      // 12d: astore 0
      // 12e: aconst_null
      // 12f: astore 6
      // 131: aload 4
      // 133: astore 1
      // 134: aload 3
      // 135: astore 5
      // 137: aload 6
      // 139: astore 3
      // 13a: goto 15f
      // 13d: astore 0
      // 13e: aconst_null
      // 13f: astore 5
      // 141: aload 4
      // 143: astore 1
      // 144: aload 3
      // 145: astore 4
      // 147: aload 0
      // 148: astore 3
      // 149: aload 5
      // 14b: astore 0
      // 14c: goto 16b
      // 14f: aconst_null
      // 150: astore 0
      // 151: aload 4
      // 153: astore 5
      // 155: aload 3
      // 156: astore 1
      // 157: goto 175
      // 15a: astore 0
      // 15b: aconst_null
      // 15c: astore 3
      // 15d: aconst_null
      // 15e: astore 1
      // 15f: aload 5
      // 161: astore 4
      // 163: goto 1c8
      // 166: astore 3
      // 167: aconst_null
      // 168: astore 0
      // 169: aconst_null
      // 16a: astore 1
      // 16b: goto 1a5
      // 16e: aconst_null
      // 16f: astore 0
      // 170: aconst_null
      // 171: astore 5
      // 173: aload 3
      // 174: astore 1
      // 175: aload 1
      // 176: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 179: aload 0
      // 17a: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 17d: aload 5
      // 17f: ifnull 1c0
      // 182: aload 5
      // 184: invokevirtual android/graphics/Bitmap.isRecycled ()Z
      // 187: ifne 1c0
      // 18a: aload 5
      // 18c: astore 1
      // 18d: aload 1
      // 18e: invokevirtual android/graphics/Bitmap.recycle ()V
      // 191: goto 1c0
      // 194: astore 0
      // 195: aconst_null
      // 196: astore 3
      // 197: aconst_null
      // 198: astore 1
      // 199: aload 5
      // 19b: astore 4
      // 19d: goto 1c8
      // 1a0: astore 3
      // 1a1: aconst_null
      // 1a2: astore 0
      // 1a3: aconst_null
      // 1a4: astore 1
      // 1a5: aload 3
      // 1a6: invokevirtual java/lang/Exception.printStackTrace ()V
      // 1a9: aload 4
      // 1ab: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 1ae: aload 0
      // 1af: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 1b2: aload 1
      // 1b3: ifnull 1c0
      // 1b6: aload 1
      // 1b7: invokevirtual android/graphics/Bitmap.isRecycled ()Z
      // 1ba: ifne 1c0
      // 1bd: goto 18d
      // 1c0: return
      // 1c1: astore 5
      // 1c3: aload 0
      // 1c4: astore 3
      // 1c5: aload 5
      // 1c7: astore 0
      // 1c8: aload 4
      // 1ca: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 1cd: aload 3
      // 1ce: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 1d1: aload 1
      // 1d2: ifnull 1e0
      // 1d5: aload 1
      // 1d6: invokevirtual android/graphics/Bitmap.isRecycled ()Z
      // 1d9: ifne 1e0
      // 1dc: aload 1
      // 1dd: invokevirtual android/graphics/Bitmap.recycle ()V
      // 1e0: aload 0
      // 1e1: athrow
   }

   public static Bitmap rotatingImage(Bitmap var0, int var1) {
      Matrix var2 = new Matrix();
      var2.postRotate((float)var1);
      return Bitmap.createBitmap(var0, 0, 0, var0.getWidth(), var0.getHeight(), var2, true);
   }

   private static void saveBitmapFile(Bitmap param0, FileOutputStream param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 4
      // 03: aconst_null
      // 04: astore 5
      // 06: aload 5
      // 08: astore 2
      // 09: new java/io/ByteArrayOutputStream
      // 0c: astore 3
      // 0d: aload 5
      // 0f: astore 2
      // 10: aload 3
      // 11: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 14: aload 0
      // 15: getstatic android/graphics/Bitmap$CompressFormat.JPEG Landroid/graphics/Bitmap$CompressFormat;
      // 18: bipush 60
      // 1a: aload 1
      // 1b: invokevirtual android/graphics/Bitmap.compress (Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z
      // 1e: pop
      // 1f: aload 1
      // 20: aload 3
      // 21: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 24: invokevirtual java/io/FileOutputStream.write ([B)V
      // 27: aload 1
      // 28: invokevirtual java/io/FileOutputStream.flush ()V
      // 2b: aload 1
      // 2c: invokevirtual java/io/FileOutputStream.close ()V
      // 2f: aload 1
      // 30: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 33: aload 3
      // 34: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 37: goto 5e
      // 3a: astore 0
      // 3b: aload 3
      // 3c: astore 2
      // 3d: goto 5f
      // 40: astore 2
      // 41: aload 3
      // 42: astore 0
      // 43: aload 2
      // 44: astore 3
      // 45: goto 50
      // 48: astore 0
      // 49: goto 5f
      // 4c: astore 3
      // 4d: aload 4
      // 4f: astore 0
      // 50: aload 0
      // 51: astore 2
      // 52: aload 3
      // 53: invokevirtual java/lang/Exception.printStackTrace ()V
      // 56: aload 1
      // 57: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 5a: aload 0
      // 5b: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 5e: return
      // 5f: aload 1
      // 60: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 63: aload 2
      // 64: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 67: aload 0
      // 68: athrow
   }
}
