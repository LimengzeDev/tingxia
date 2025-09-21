package com.yalantis.ucrop.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public class ImageHeaderParser {
   private static final int[] BYTES_PER_FORMAT = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
   private static final int EXIF_MAGIC_NUMBER = 65496;
   private static final int EXIF_SEGMENT_TYPE = 225;
   private static final int INTEL_TIFF_MAGIC_NUMBER = 18761;
   private static final String JPEG_EXIF_SEGMENT_PREAMBLE = "Exif\u0000\u0000";
   private static final byte[] JPEG_EXIF_SEGMENT_PREAMBLE_BYTES = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
   private static final int MARKER_EOI = 217;
   private static final int MOTOROLA_TIFF_MAGIC_NUMBER = 19789;
   private static final int ORIENTATION_TAG_TYPE = 274;
   private static final int SEGMENT_SOS = 218;
   private static final int SEGMENT_START_ID = 255;
   private static final String TAG = "ImageHeaderParser";
   public static final int UNKNOWN_ORIENTATION = -1;
   private final ImageHeaderParser.Reader reader;

   public ImageHeaderParser(InputStream var1) {
      this.reader = new ImageHeaderParser.StreamReader(var1);
   }

   private static int calcTagOffset(int var0, int var1) {
      return var0 + 2 + var1 * 12;
   }

   public static void copyExif(Context param0, int param1, int param2, Uri param3, Uri param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ifnonnull 00d
      // 004: ldc "ImageHeaderParser"
      // 006: ldc "context is null"
      // 008: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
      // 00b: pop
      // 00c: return
      // 00d: aconst_null
      // 00e: astore 9
      // 010: aconst_null
      // 011: astore 5
      // 013: aconst_null
      // 014: astore 8
      // 016: aconst_null
      // 017: astore 7
      // 019: aload 0
      // 01a: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 01d: aload 3
      // 01e: invokevirtual android/content/ContentResolver.openInputStream (Landroid/net/Uri;)Ljava/io/InputStream;
      // 021: astore 6
      // 023: aload 7
      // 025: astore 3
      // 026: aload 9
      // 028: astore 5
      // 02a: new androidx/exifinterface/media/ExifInterface
      // 02d: astore 8
      // 02f: aload 7
      // 031: astore 3
      // 032: aload 9
      // 034: astore 5
      // 036: aload 8
      // 038: aload 6
      // 03a: invokespecial androidx/exifinterface/media/ExifInterface.<init> (Ljava/io/InputStream;)V
      // 03d: aload 7
      // 03f: astore 3
      // 040: aload 9
      // 042: astore 5
      // 044: aload 0
      // 045: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 048: aload 4
      // 04a: ldc "rw"
      // 04c: invokevirtual android/content/ContentResolver.openFileDescriptor (Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;
      // 04f: astore 0
      // 050: aload 0
      // 051: astore 3
      // 052: aload 0
      // 053: astore 5
      // 055: new androidx/exifinterface/media/ExifInterface
      // 058: astore 4
      // 05a: aload 0
      // 05b: astore 3
      // 05c: aload 0
      // 05d: astore 5
      // 05f: aload 4
      // 061: aload 0
      // 062: invokevirtual android/os/ParcelFileDescriptor.getFileDescriptor ()Ljava/io/FileDescriptor;
      // 065: invokespecial androidx/exifinterface/media/ExifInterface.<init> (Ljava/io/FileDescriptor;)V
      // 068: aload 0
      // 069: astore 3
      // 06a: aload 0
      // 06b: astore 5
      // 06d: aload 8
      // 06f: aload 4
      // 071: iload 1
      // 072: iload 2
      // 073: invokestatic com/yalantis/ucrop/util/ImageHeaderParser.copyExifAttributes (Landroidx/exifinterface/media/ExifInterface;Landroidx/exifinterface/media/ExifInterface;II)V
      // 076: aload 6
      // 078: ifnull 08f
      // 07b: aload 6
      // 07d: invokevirtual java/io/InputStream.close ()V
      // 080: goto 08f
      // 083: astore 3
      // 084: ldc "ImageHeaderParser"
      // 086: aload 3
      // 087: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 08a: aload 3
      // 08b: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 08e: pop
      // 08f: aload 0
      // 090: ifnull 103
      // 093: aload 0
      // 094: invokevirtual android/os/ParcelFileDescriptor.close ()V
      // 097: goto 103
      // 09a: astore 4
      // 09c: aload 3
      // 09d: astore 5
      // 09f: aload 6
      // 0a1: astore 0
      // 0a2: aload 4
      // 0a4: astore 3
      // 0a5: aload 5
      // 0a7: astore 4
      // 0a9: goto 10c
      // 0ac: astore 4
      // 0ae: aload 5
      // 0b0: astore 3
      // 0b1: aload 6
      // 0b3: astore 0
      // 0b4: goto 0c8
      // 0b7: astore 3
      // 0b8: aconst_null
      // 0b9: astore 4
      // 0bb: aload 8
      // 0bd: astore 0
      // 0be: goto 10c
      // 0c1: astore 4
      // 0c3: aconst_null
      // 0c4: astore 3
      // 0c5: aload 5
      // 0c7: astore 0
      // 0c8: ldc "ImageHeaderParser"
      // 0ca: aload 4
      // 0cc: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 0cf: aload 4
      // 0d1: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 0d4: pop
      // 0d5: aload 0
      // 0d6: ifnull 0ec
      // 0d9: aload 0
      // 0da: invokevirtual java/io/InputStream.close ()V
      // 0dd: goto 0ec
      // 0e0: astore 0
      // 0e1: ldc "ImageHeaderParser"
      // 0e3: aload 0
      // 0e4: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 0e7: aload 0
      // 0e8: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 0eb: pop
      // 0ec: aload 3
      // 0ed: ifnull 103
      // 0f0: aload 3
      // 0f1: invokevirtual android/os/ParcelFileDescriptor.close ()V
      // 0f4: goto 103
      // 0f7: astore 0
      // 0f8: ldc "ImageHeaderParser"
      // 0fa: aload 0
      // 0fb: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 0fe: aload 0
      // 0ff: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 102: pop
      // 103: return
      // 104: astore 5
      // 106: aload 3
      // 107: astore 4
      // 109: aload 5
      // 10b: astore 3
      // 10c: aload 0
      // 10d: ifnull 123
      // 110: aload 0
      // 111: invokevirtual java/io/InputStream.close ()V
      // 114: goto 123
      // 117: astore 0
      // 118: ldc "ImageHeaderParser"
      // 11a: aload 0
      // 11b: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 11e: aload 0
      // 11f: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 122: pop
      // 123: aload 4
      // 125: ifnull 13c
      // 128: aload 4
      // 12a: invokevirtual android/os/ParcelFileDescriptor.close ()V
      // 12d: goto 13c
      // 130: astore 0
      // 131: ldc "ImageHeaderParser"
      // 133: aload 0
      // 134: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 137: aload 0
      // 138: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 13b: pop
      // 13c: aload 3
      // 13d: athrow
   }

   public static void copyExif(Context param0, int param1, int param2, Uri param3, String param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 0d
      // 04: ldc "ImageHeaderParser"
      // 06: ldc "context is null"
      // 08: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
      // 0b: pop
      // 0c: return
      // 0d: aconst_null
      // 0e: astore 6
      // 10: aconst_null
      // 11: astore 5
      // 13: aload 0
      // 14: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 17: aload 3
      // 18: invokevirtual android/content/ContentResolver.openInputStream (Landroid/net/Uri;)Ljava/io/InputStream;
      // 1b: astore 0
      // 1c: aload 0
      // 1d: astore 5
      // 1f: aload 0
      // 20: astore 6
      // 22: new androidx/exifinterface/media/ExifInterface
      // 25: astore 3
      // 26: aload 0
      // 27: astore 5
      // 29: aload 0
      // 2a: astore 6
      // 2c: aload 3
      // 2d: aload 0
      // 2e: invokespecial androidx/exifinterface/media/ExifInterface.<init> (Ljava/io/InputStream;)V
      // 31: aload 0
      // 32: astore 5
      // 34: aload 0
      // 35: astore 6
      // 37: new androidx/exifinterface/media/ExifInterface
      // 3a: astore 7
      // 3c: aload 0
      // 3d: astore 5
      // 3f: aload 0
      // 40: astore 6
      // 42: aload 7
      // 44: aload 4
      // 46: invokespecial androidx/exifinterface/media/ExifInterface.<init> (Ljava/lang/String;)V
      // 49: aload 0
      // 4a: astore 5
      // 4c: aload 0
      // 4d: astore 6
      // 4f: aload 3
      // 50: aload 7
      // 52: iload 1
      // 53: iload 2
      // 54: invokestatic com/yalantis/ucrop/util/ImageHeaderParser.copyExifAttributes (Landroidx/exifinterface/media/ExifInterface;Landroidx/exifinterface/media/ExifInterface;II)V
      // 57: aload 0
      // 58: ifnull 8f
      // 5b: aload 0
      // 5c: invokevirtual java/io/InputStream.close ()V
      // 5f: goto 8f
      // 62: astore 0
      // 63: goto 90
      // 66: astore 0
      // 67: aload 6
      // 69: astore 5
      // 6b: ldc "ImageHeaderParser"
      // 6d: aload 0
      // 6e: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 71: aload 0
      // 72: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 75: pop
      // 76: aload 6
      // 78: ifnull 8f
      // 7b: aload 6
      // 7d: invokevirtual java/io/InputStream.close ()V
      // 80: goto 8f
      // 83: astore 0
      // 84: ldc "ImageHeaderParser"
      // 86: aload 0
      // 87: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 8a: aload 0
      // 8b: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 8e: pop
      // 8f: return
      // 90: aload 5
      // 92: ifnull a9
      // 95: aload 5
      // 97: invokevirtual java/io/InputStream.close ()V
      // 9a: goto a9
      // 9d: astore 3
      // 9e: ldc "ImageHeaderParser"
      // a0: aload 3
      // a1: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // a4: aload 3
      // a5: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // a8: pop
      // a9: aload 0
      // aa: athrow
   }

   public static void copyExif(Context param0, ExifInterface param1, int param2, int param3, Uri param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnonnull 0d
      // 04: ldc "ImageHeaderParser"
      // 06: ldc "context is null"
      // 08: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
      // 0b: pop
      // 0c: return
      // 0d: aconst_null
      // 0e: astore 6
      // 10: aconst_null
      // 11: astore 5
      // 13: aload 0
      // 14: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 17: aload 4
      // 19: ldc "rw"
      // 1b: invokevirtual android/content/ContentResolver.openFileDescriptor (Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;
      // 1e: astore 0
      // 1f: aload 0
      // 20: astore 5
      // 22: aload 0
      // 23: astore 6
      // 25: new androidx/exifinterface/media/ExifInterface
      // 28: astore 4
      // 2a: aload 0
      // 2b: astore 5
      // 2d: aload 0
      // 2e: astore 6
      // 30: aload 4
      // 32: aload 0
      // 33: invokevirtual android/os/ParcelFileDescriptor.getFileDescriptor ()Ljava/io/FileDescriptor;
      // 36: invokespecial androidx/exifinterface/media/ExifInterface.<init> (Ljava/io/FileDescriptor;)V
      // 39: aload 0
      // 3a: astore 5
      // 3c: aload 0
      // 3d: astore 6
      // 3f: aload 1
      // 40: aload 4
      // 42: iload 2
      // 43: iload 3
      // 44: invokestatic com/yalantis/ucrop/util/ImageHeaderParser.copyExifAttributes (Landroidx/exifinterface/media/ExifInterface;Landroidx/exifinterface/media/ExifInterface;II)V
      // 47: aload 0
      // 48: ifnull 7e
      // 4b: aload 0
      // 4c: invokevirtual android/os/ParcelFileDescriptor.close ()V
      // 4f: goto 7e
      // 52: astore 0
      // 53: goto 7f
      // 56: astore 0
      // 57: aload 6
      // 59: astore 5
      // 5b: ldc "ImageHeaderParser"
      // 5d: aload 0
      // 5e: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 61: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
      // 64: pop
      // 65: aload 6
      // 67: ifnull 7e
      // 6a: aload 6
      // 6c: invokevirtual android/os/ParcelFileDescriptor.close ()V
      // 6f: goto 7e
      // 72: astore 0
      // 73: ldc "ImageHeaderParser"
      // 75: aload 0
      // 76: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 79: aload 0
      // 7a: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 7d: pop
      // 7e: return
      // 7f: aload 5
      // 81: ifnull 98
      // 84: aload 5
      // 86: invokevirtual android/os/ParcelFileDescriptor.close ()V
      // 89: goto 98
      // 8c: astore 1
      // 8d: ldc "ImageHeaderParser"
      // 8f: aload 1
      // 90: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 93: aload 1
      // 94: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 97: pop
      // 98: aload 0
      // 99: athrow
   }

   public static void copyExif(ExifInterface var0, int var1, int var2, String var3) {
      try {
         ExifInterface var4 = new ExifInterface(var3);
         copyExifAttributes(var0, var4, var1, var2);
      } catch (IOException var5) {
         Log.d("ImageHeaderParser", var5.getMessage());
      }
   }

   private static void copyExifAttributes(ExifInterface var0, ExifInterface var1, int var2, int var3) throws IOException {
      for (int var4 = 0; var4 < 22; var4++) {
         String var6 = new String[]{
            "FNumber",
            "DateTime",
            "DateTimeDigitized",
            "ExposureTime",
            "Flash",
            "FocalLength",
            "GPSAltitude",
            "GPSAltitudeRef",
            "GPSDateStamp",
            "GPSLatitude",
            "GPSLatitudeRef",
            "GPSLongitude",
            "GPSLongitudeRef",
            "GPSProcessingMethod",
            "GPSTimeStamp",
            "PhotographicSensitivity",
            "Make",
            "Model",
            "SubSecTime",
            "SubSecTimeDigitized",
            "SubSecTimeOriginal",
            "WhiteBalance"
         }[var4];
         String var5 = var0.getAttribute(var6);
         if (!TextUtils.isEmpty(var5)) {
            var1.setAttribute(var6, var5);
         }
      }

      var1.setAttribute("ImageWidth", String.valueOf(var2));
      var1.setAttribute("ImageLength", String.valueOf(var3));
      var1.setAttribute("Orientation", "0");
      var1.saveAttributes();
   }

   private static boolean handles(int var0) {
      boolean var1;
      if ((var0 & 65496) != 65496 && var0 != 19789 && var0 != 18761) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean hasJpegExifPreamble(byte[] var1, int var2) {
      boolean var4 = false;
      boolean var3;
      if (var1 != null && var2 > JPEG_EXIF_SEGMENT_PREAMBLE_BYTES.length) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         var2 = 0;

         while (true) {
            byte[] var5 = JPEG_EXIF_SEGMENT_PREAMBLE_BYTES;
            if (var2 >= var5.length) {
               break;
            }

            if (var1[var2] != var5[var2]) {
               var3 = var4;
               break;
            }

            var2++;
         }
      }

      return var3;
   }

   private int moveToExifSegmentAndGetLength() throws IOException {
      while (true) {
         short var1 = this.reader.getUInt8();
         if (var1 != 255) {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
               StringBuilder var10 = new StringBuilder();
               var10.append("Unknown segmentId=");
               var10.append((int)var1);
               Log.d("ImageHeaderParser", var10.toString());
            }

            return -1;
         }

         var1 = this.reader.getUInt8();
         if (var1 == 218) {
            return -1;
         }

         if (var1 == 217) {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
               Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
            }

            return -1;
         }

         int var2 = this.reader.getUInt16() - 2;
         if (var1 != 225) {
            ImageHeaderParser.Reader var7 = this.reader;
            long var3 = (long)var2;
            long var5 = var7.skip(var3);
            if (var5 == var3) {
               continue;
            }

            if (Log.isLoggable("ImageHeaderParser", 3)) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Unable to skip enough data, type: ");
               var9.append((int)var1);
               var9.append(", wanted to skip: ");
               var9.append(var2);
               var9.append(", but actually skipped: ");
               var9.append(var5);
               Log.d("ImageHeaderParser", var9.toString());
            }

            return -1;
         }

         return var2;
      }
   }

   private static int parseExifSegment(ImageHeaderParser.RandomAccessReader var0) {
      short var1 = var0.getInt16(6);
      ByteOrder var8;
      if (var1 == 19789) {
         var8 = ByteOrder.BIG_ENDIAN;
      } else if (var1 == 18761) {
         var8 = ByteOrder.LITTLE_ENDIAN;
      } else {
         if (Log.isLoggable("ImageHeaderParser", 3)) {
            StringBuilder var12 = new StringBuilder();
            var12.append("Unknown endianness = ");
            var12.append((int)var1);
            Log.d("ImageHeaderParser", var12.toString());
         }

         var8 = ByteOrder.BIG_ENDIAN;
      }

      var0.order(var8);
      int var2 = var0.getInt32(10) + 6;
      short var3 = var0.getInt16(var2);

      for (int var9 = 0; var9 < var3; var9++) {
         int var7 = calcTagOffset(var2, var9);
         short var4 = var0.getInt16(var7);
         if (var4 == 274) {
            int var6 = var0.getInt16(var7 + 2);
            if (var6 >= 1 && var6 <= 12) {
               int var5 = var0.getInt32(var7 + 4);
               if (var5 < 0) {
                  if (Log.isLoggable("ImageHeaderParser", 3)) {
                     Log.d("ImageHeaderParser", "Negative tiff component count");
                  }
               } else {
                  if (Log.isLoggable("ImageHeaderParser", 3)) {
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Got tagIndex=");
                     var14.append(var9);
                     var14.append(" tagType=");
                     var14.append((int)var4);
                     var14.append(" formatCode=");
                     var14.append(var6);
                     var14.append(" componentCount=");
                     var14.append(var5);
                     Log.d("ImageHeaderParser", var14.toString());
                  }

                  var5 += BYTES_PER_FORMAT[var6];
                  if (var5 > 4) {
                     if (Log.isLoggable("ImageHeaderParser", 3)) {
                        StringBuilder var15 = new StringBuilder();
                        var15.append("Got byte count > 4, not orientation, continuing, formatCode=");
                        var15.append(var6);
                        Log.d("ImageHeaderParser", var15.toString());
                     }
                  } else {
                     var6 = var7 + 8;
                     if (var6 >= 0 && var6 <= var0.length()) {
                        if (var5 >= 0 && var5 + var6 <= var0.length()) {
                           return var0.getInt16(var6);
                        }

                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                           StringBuilder var17 = new StringBuilder();
                           var17.append("Illegal number of bytes for TI tag data tagType=");
                           var17.append((int)var4);
                           Log.d("ImageHeaderParser", var17.toString());
                        }
                     } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                        StringBuilder var16 = new StringBuilder();
                        var16.append("Illegal tagValueOffset=");
                        var16.append(var6);
                        var16.append(" tagType=");
                        var16.append((int)var4);
                        Log.d("ImageHeaderParser", var16.toString());
                     }
                  }
               }
            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
               StringBuilder var13 = new StringBuilder();
               var13.append("Got invalid format code = ");
               var13.append(var6);
               Log.d("ImageHeaderParser", var13.toString());
            }
         }
      }

      return -1;
   }

   private int parseExifSegment(byte[] var1, int var2) throws IOException {
      int var3 = this.reader.read(var1, var2);
      if (var3 != var2) {
         if (Log.isLoggable("ImageHeaderParser", 3)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Unable to read exif segment data, length: ");
            var4.append(var2);
            var4.append(", actually read: ");
            var4.append(var3);
            Log.d("ImageHeaderParser", var4.toString());
         }

         return -1;
      } else if (this.hasJpegExifPreamble(var1, var2)) {
         return parseExifSegment(new ImageHeaderParser.RandomAccessReader(var1, var2));
      } else {
         if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Missing jpeg exif preamble");
         }

         return -1;
      }
   }

   public int getOrientation() throws IOException {
      int var1 = this.reader.getUInt16();
      if (!handles(var1)) {
         if (Log.isLoggable("ImageHeaderParser", 3)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Parser doesn't handle magic number: ");
            var2.append(var1);
            Log.d("ImageHeaderParser", var2.toString());
         }

         return -1;
      } else {
         var1 = this.moveToExifSegmentAndGetLength();
         if (var1 == -1) {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
               Log.d("ImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
            }

            return -1;
         } else {
            return this.parseExifSegment(new byte[var1], var1);
         }
      }
   }

   private static class RandomAccessReader {
      private final ByteBuffer data;

      public RandomAccessReader(byte[] var1, int var2) {
         this.data = (ByteBuffer)((Buffer)ByteBuffer.wrap(var1).order(ByteOrder.BIG_ENDIAN)).limit(var2);
      }

      public short getInt16(int var1) {
         return this.data.getShort(var1);
      }

      public int getInt32(int var1) {
         return this.data.getInt(var1);
      }

      public int length() {
         return this.data.remaining();
      }

      public void order(ByteOrder var1) {
         this.data.order(var1);
      }
   }

   private interface Reader {
      int getUInt16() throws IOException;

      short getUInt8() throws IOException;

      int read(byte[] var1, int var2) throws IOException;

      long skip(long var1) throws IOException;
   }

   private static class StreamReader implements ImageHeaderParser.Reader {
      private final InputStream is;

      public StreamReader(InputStream var1) {
         this.is = var1;
      }

      @Override
      public int getUInt16() throws IOException {
         return this.is.read() << 8 & 0xFF00 | this.is.read() & 0xFF;
      }

      @Override
      public short getUInt8() throws IOException {
         return (short)(this.is.read() & 0xFF);
      }

      @Override
      public int read(byte[] var1, int var2) throws IOException {
         int var3 = var2;

         while (var3 > 0) {
            int var4 = this.is.read(var1, var2 - var3, var3);
            if (var4 == -1) {
               break;
            }

            var3 -= var4;
         }

         return var2 - var3;
      }

      @Override
      public long skip(long var1) throws IOException {
         if (var1 < 0L) {
            return 0L;
         } else {
            long var3 = var1;

            while (var3 > 0L) {
               long var5 = this.is.skip(var3);
               if (var5 <= 0L) {
                  if (this.is.read() == -1) {
                     break;
                  }

                  var5 = 1L;
               }

               var3 -= var5;
            }

            return var1 - var3;
         }
      }
   }
}
