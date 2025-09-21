package com.luck.picture.lib.utils;

import android.content.ContentUris;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.os.Environment;
import android.os.Build.VERSION;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

public class PictureFileUtils {
   private static final int BYTE_SIZE = 1024;
   public static final String POSTFIX_AMR = ".amr";
   public static final String POSTFIX_JPG = ".jpg";
   public static final String POSTFIX_MP4 = ".mp4";
   static final String TAG = "PictureFileUtils";

   private PictureFileUtils() {
   }

   public static void close(Closeable var0) {
      if (var0 instanceof Closeable) {
         try {
            var0.close();
         } catch (Exception var1) {
         }
      }
   }

   public static void copyFile(String param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 05: ifeq 09
      // 08: return
      // 09: aconst_null
      // 0a: astore 4
      // 0c: aconst_null
      // 0d: astore 2
      // 0e: aconst_null
      // 0f: astore 6
      // 11: aconst_null
      // 12: astore 5
      // 14: new java/io/FileInputStream
      // 17: astore 3
      // 18: aload 3
      // 19: aload 0
      // 1a: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
      // 1d: aload 3
      // 1e: invokevirtual java/io/FileInputStream.getChannel ()Ljava/nio/channels/FileChannel;
      // 21: astore 3
      // 22: aload 5
      // 24: astore 0
      // 25: aload 4
      // 27: astore 2
      // 28: new java/io/FileOutputStream
      // 2b: astore 6
      // 2d: aload 5
      // 2f: astore 0
      // 30: aload 4
      // 32: astore 2
      // 33: aload 6
      // 35: aload 1
      // 36: invokespecial java/io/FileOutputStream.<init> (Ljava/lang/String;)V
      // 39: aload 5
      // 3b: astore 0
      // 3c: aload 4
      // 3e: astore 2
      // 3f: aload 6
      // 41: invokevirtual java/io/FileOutputStream.getChannel ()Ljava/nio/channels/FileChannel;
      // 44: astore 1
      // 45: aload 1
      // 46: astore 0
      // 47: aload 1
      // 48: astore 2
      // 49: aload 3
      // 4a: lconst_0
      // 4b: aload 3
      // 4c: invokevirtual java/nio/channels/FileChannel.size ()J
      // 4f: aload 1
      // 50: invokevirtual java/nio/channels/FileChannel.transferTo (JJLjava/nio/channels/WritableByteChannel;)J
      // 53: pop2
      // 54: aload 3
      // 55: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 58: aload 1
      // 59: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 5c: goto 8c
      // 5f: astore 2
      // 60: aload 0
      // 61: astore 1
      // 62: aload 3
      // 63: astore 0
      // 64: goto 8e
      // 67: astore 4
      // 69: aload 3
      // 6a: astore 0
      // 6b: aload 2
      // 6c: astore 1
      // 6d: goto 7f
      // 70: astore 2
      // 71: aconst_null
      // 72: astore 1
      // 73: aload 6
      // 75: astore 0
      // 76: goto 8e
      // 79: astore 4
      // 7b: aconst_null
      // 7c: astore 1
      // 7d: aload 2
      // 7e: astore 0
      // 7f: aload 4
      // 81: invokevirtual java/lang/Exception.printStackTrace ()V
      // 84: aload 0
      // 85: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 88: aload 1
      // 89: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 8c: return
      // 8d: astore 2
      // 8e: aload 0
      // 8f: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 92: aload 1
      // 93: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 96: aload 2
      // 97: athrow
   }

   public static File createCameraFile(Context var0, int var1, String var2, String var3, String var4) {
      return createMediaFile(var0, var1, var2, var3, var4);
   }

   public static String createFilePath(Context var0, String var1, String var2, String var3) {
      String var4 = PictureMimeType.getLastImgSuffix(var2);
      if (PictureMimeType.isHasVideo(var2)) {
         StringBuilder var27 = new StringBuilder();
         var27.append(getVideoDiskCacheDir(var0));
         var27.append(File.separator);
         var2 = var27.toString();
         if (TextUtils.isEmpty(var1)) {
            String var15 = var3;
            if (TextUtils.isEmpty(var3)) {
               StringBuilder var16 = new StringBuilder();
               var16.append(DateUtils.getCreateFileName("VID_"));
               var16.append(var4);
               var15 = var16.toString();
            }

            StringBuilder var22 = new StringBuilder();
            var22.append(var2);
            var22.append(var15);
            return var22.toString();
         } else {
            String var13 = var3;
            if (TextUtils.isEmpty(var3)) {
               StringBuilder var14 = new StringBuilder();
               var14.append("VID_");
               var14.append(var1.toUpperCase());
               var14.append(var4);
               var13 = var14.toString();
            }

            StringBuilder var21 = new StringBuilder();
            var21.append(var2);
            var21.append(var13);
            return var21.toString();
         }
      } else if (PictureMimeType.isHasAudio(var2)) {
         StringBuilder var25 = new StringBuilder();
         var25.append(getAudioDiskCacheDir(var0));
         var25.append(File.separator);
         var2 = var25.toString();
         if (TextUtils.isEmpty(var1)) {
            String var11 = var3;
            if (TextUtils.isEmpty(var3)) {
               StringBuilder var12 = new StringBuilder();
               var12.append(DateUtils.getCreateFileName("AUD_"));
               var12.append(var4);
               var11 = var12.toString();
            }

            StringBuilder var20 = new StringBuilder();
            var20.append(var2);
            var20.append(var11);
            return var20.toString();
         } else {
            String var9 = var3;
            if (TextUtils.isEmpty(var3)) {
               StringBuilder var10 = new StringBuilder();
               var10.append("AUD_");
               var10.append(var1.toUpperCase());
               var10.append(var4);
               var9 = var10.toString();
            }

            StringBuilder var19 = new StringBuilder();
            var19.append(var2);
            var19.append(var9);
            return var19.toString();
         }
      } else {
         StringBuilder var23 = new StringBuilder();
         var23.append(getDiskCacheDir(var0));
         var23.append(File.separator);
         var2 = var23.toString();
         if (TextUtils.isEmpty(var1)) {
            String var7 = var3;
            if (TextUtils.isEmpty(var3)) {
               StringBuilder var8 = new StringBuilder();
               var8.append(DateUtils.getCreateFileName("IMG_"));
               var8.append(var4);
               var7 = var8.toString();
            }

            StringBuilder var18 = new StringBuilder();
            var18.append(var2);
            var18.append(var7);
            return var18.toString();
         } else {
            String var5 = var3;
            if (TextUtils.isEmpty(var3)) {
               StringBuilder var6 = new StringBuilder();
               var6.append("IMG_");
               var6.append(var1.toUpperCase());
               var6.append(var4);
               var5 = var6.toString();
            }

            StringBuilder var17 = new StringBuilder();
            var17.append(var2);
            var17.append(var5);
            return var17.toString();
         }
      }
   }

   private static File createMediaFile(Context var0, int var1, String var2, String var3, String var4) {
      return createOutFile(var0, var1, var2, var3, var4);
   }

   private static File createOutFile(Context var0, int var1, String var2, String var3, String var4) {
      var0 = var0.getApplicationContext();
      File var16;
      if (TextUtils.isEmpty(var4)) {
         File var6;
         File var9;
         if (TextUtils.equals("mounted", Environment.getExternalStorageState())) {
            var6 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
            StringBuilder var8 = new StringBuilder();
            var8.append(var6.getAbsolutePath());
            var8.append(File.separator);
            var8.append("Camera");
            var8.append(File.separator);
            var9 = new File(var8.toString());
         } else {
            var6 = getRootDirFile(var0, var1);
            StringBuilder var10 = new StringBuilder();
            var10.append(var6.getAbsolutePath());
            var10.append(File.separator);
            var9 = new File(var10.toString());
         }

         var16 = var9;
         if (!var6.exists()) {
            var6.mkdirs();
            var16 = var9;
         }
      } else {
         var16 = new File(var4);
         File var11 = var16.getParentFile();
         Objects.requireNonNull(var11);
         if (!var11.exists()) {
            var16.getParentFile().mkdirs();
         }
      }

      if (!var16.exists()) {
         var16.mkdirs();
      }

      boolean var5 = TextUtils.isEmpty(var2);
      if (var1 != 2) {
         if (var1 != 3) {
            String var14 = var3;
            if (TextUtils.isEmpty(var3)) {
               var14 = ".jpg";
            }

            if (var5) {
               StringBuilder var15 = new StringBuilder();
               var15.append(DateUtils.getCreateFileName("IMG_"));
               var15.append(var14);
               var2 = var15.toString();
            }

            return new File(var16, var2);
         } else {
            if (var5) {
               StringBuilder var13 = new StringBuilder();
               var13.append(DateUtils.getCreateFileName("AUD_"));
               var13.append(".amr");
               var2 = var13.toString();
            }

            return new File(var16, var2);
         }
      } else {
         if (var5) {
            StringBuilder var12 = new StringBuilder();
            var12.append(DateUtils.getCreateFileName("VID_"));
            var12.append(".mp4");
            var2 = var12.toString();
         }

         return new File(var16, var2);
      }
   }

   @Deprecated
   public static void deleteAllCacheDirFile(Context var0) {
      File var4 = var0.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
      byte var2 = 0;
      if (var4 != null) {
         File[] var5 = var4.listFiles();
         if (var5 != null) {
            for (File var12 : var5) {
               if (var12.isFile()) {
                  var12.delete();
               }
            }
         }
      }

      var4 = var0.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
      if (var4 != null) {
         File[] var16 = var4.listFiles();
         if (var16 != null) {
            for (File var14 : var16) {
               if (var14.isFile()) {
                  var14.delete();
               }
            }
         }
      }

      File var6 = var0.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
      if (var6 != null) {
         File[] var7 = var6.listFiles();
         if (var7 != null) {
            int var11 = var7.length;

            for (int var9 = var2; var9 < var11; var9++) {
               var4 = var7[var9];
               if (var4.isFile()) {
                  var4.delete();
               }
            }
         }
      }
   }

   @Deprecated
   public static void deleteCacheDirFile(Context var0, int var1) {
      String var3;
      if (var1 == SelectMimeType.ofImage()) {
         var3 = Environment.DIRECTORY_PICTURES;
      } else {
         var3 = Environment.DIRECTORY_MOVIES;
      }

      File var4 = var0.getExternalFilesDir(var3);
      if (var4 != null) {
         File[] var7 = var4.listFiles();
         if (var7 != null) {
            for (File var5 : var7) {
               if (var5.isFile()) {
                  var5.delete();
               }
            }
         }
      }
   }

   public static String formatAccurateUnitFileSize(long var0) {
      if (var0 >= 0L) {
         if (var0 < 1000L) {
            Object var15 = String.format("%.2f", (double)var0);
            double var12 = ValueOf.toDouble(var15);
            var0 = Math.round(var12);
            StringBuilder var18 = new StringBuilder();
            if ((double)var0 - var12 == 0.0) {
               var15 = var0;
            }

            var18.append(var15);
            var18.append("B");
            return var18.toString();
         } else if (var0 < 1000000L) {
            Object var14 = String.format("%.2f", (double)var0 / 1000.0);
            double var11 = ValueOf.toDouble(var14);
            var0 = Math.round(var11);
            StringBuilder var17 = new StringBuilder();
            if ((double)var0 - var11 == 0.0) {
               var14 = var0;
            }

            var17.append(var14);
            var17.append("KB");
            return var17.toString();
         } else if (var0 < 1000000000L) {
            Object var13 = String.format("%.2f", (double)var0 / 1000000.0);
            double var10 = ValueOf.toDouble(var13);
            var0 = Math.round(var10);
            StringBuilder var16 = new StringBuilder();
            if ((double)var0 - var10 == 0.0) {
               var13 = var0;
            }

            var16.append(var13);
            var16.append("MB");
            return var16.toString();
         } else {
            Object var4 = String.format("%.2f", (double)var0 / 1.0E9);
            double var2 = ValueOf.toDouble(var4);
            var0 = Math.round(var2);
            StringBuilder var5 = new StringBuilder();
            if ((double)var0 - var2 == 0.0) {
               var4 = var0;
            }

            var5.append(var4);
            var5.append("GB");
            return var5.toString();
         }
      } else {
         throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
      }
   }

   public static String formatFileSize(long var0) {
      if (var0 >= 0L) {
         if (var0 < 1024L) {
            Object var15 = String.format("%.2f", (double)var0);
            double var12 = ValueOf.toDouble(var15);
            var0 = Math.round(var12);
            StringBuilder var18 = new StringBuilder();
            if ((double)var0 - var12 == 0.0) {
               var15 = var0;
            }

            var18.append(var15);
            var18.append("B");
            return var18.toString();
         } else if (var0 < 1048576L) {
            Object var14 = String.format("%.2f", (double)var0 / 1024.0);
            double var11 = ValueOf.toDouble(var14);
            var0 = Math.round(var11);
            StringBuilder var17 = new StringBuilder();
            if ((double)var0 - var11 == 0.0) {
               var14 = var0;
            }

            var17.append(var14);
            var17.append("KB");
            return var17.toString();
         } else if (var0 < 1073741824L) {
            Object var13 = String.format("%.2f", (double)var0 / 1048576.0);
            double var10 = ValueOf.toDouble(var13);
            var0 = Math.round(var10);
            StringBuilder var16 = new StringBuilder();
            if ((double)var0 - var10 == 0.0) {
               var13 = var0;
            }

            var16.append(var13);
            var16.append("MB");
            return var16.toString();
         } else {
            Object var4 = String.format("%.2f", (double)var0 / 1.0737418E9F);
            double var2 = ValueOf.toDouble(var4);
            var0 = Math.round(var2);
            StringBuilder var5 = new StringBuilder();
            if ((double)var0 - var2 == 0.0) {
               var4 = var0;
            }

            var5.append(var4);
            var5.append("GB");
            return var5.toString();
         }
      } else {
         throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
      }
   }

   public static String getAudioDiskCacheDir(Context var0) {
      File var1 = var0.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
      return var1 == null ? "" : var1.getPath();
   }

   public static String getDataColumn(Context param0, Uri param1, String param2, String[] param3) {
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
      // 06: aload 0
      // 07: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 0a: aload 1
      // 0b: bipush 1
      // 0c: anewarray 37
      // 0f: dup
      // 10: bipush 0
      // 11: ldc_w "_data"
      // 14: aastore
      // 15: aload 2
      // 16: aload 3
      // 17: aconst_null
      // 18: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 1b: astore 0
      // 1c: aload 0
      // 1d: ifnull 51
      // 20: aload 0
      // 21: astore 5
      // 23: aload 0
      // 24: astore 4
      // 26: aload 0
      // 27: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 2c: ifeq 51
      // 2f: aload 0
      // 30: astore 5
      // 32: aload 0
      // 33: astore 4
      // 35: aload 0
      // 36: aload 0
      // 37: ldc_w "_data"
      // 3a: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 3f: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 44: astore 1
      // 45: aload 0
      // 46: ifnull 4f
      // 49: aload 0
      // 4a: invokeinterface android/database/Cursor.close ()V 1
      // 4f: aload 1
      // 50: areturn
      // 51: aload 0
      // 52: ifnull 8c
      // 55: aload 0
      // 56: invokeinterface android/database/Cursor.close ()V 1
      // 5b: goto 8c
      // 5e: astore 0
      // 5f: goto 90
      // 62: astore 0
      // 63: aload 4
      // 65: astore 5
      // 67: ldc "PictureFileUtils"
      // 69: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 6c: ldc_w "getDataColumn: _data - [%s]"
      // 6f: bipush 1
      // 70: anewarray 4
      // 73: dup
      // 74: bipush 0
      // 75: aload 0
      // 76: invokevirtual java/lang/IllegalArgumentException.getMessage ()Ljava/lang/String;
      // 79: aastore
      // 7a: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 7d: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 80: pop
      // 81: aload 4
      // 83: ifnull 8c
      // 86: aload 4
      // 88: astore 0
      // 89: goto 55
      // 8c: ldc_w ""
      // 8f: areturn
      // 90: aload 5
      // 92: ifnull 9c
      // 95: aload 5
      // 97: invokeinterface android/database/Cursor.close ()V 1
      // 9c: aload 0
      // 9d: athrow
   }

   public static String getDiskCacheDir(Context var0) {
      File var1 = var0.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
      return var1 == null ? "" : var1.getPath();
   }

   public static String getPath(Context var0, Uri var1) {
      Context var3 = var0.getApplicationContext();
      boolean var2;
      if (VERSION.SDK_INT >= 19) {
         var2 = true;
      } else {
         var2 = false;
      }

      Uri var5 = null;
      if (var2 && DocumentsContract.isDocumentUri(var3, var1)) {
         if (isExternalStorageDocument(var1)) {
            String[] var6 = DocumentsContract.getDocumentId(var1).split(":");
            if ("primary".equalsIgnoreCase(var6[0])) {
               if (SdkVersionUtils.isQ()) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append(var3.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
                  var9.append("/");
                  var9.append(var6[1]);
                  return var9.toString();
               }

               StringBuilder var8 = new StringBuilder();
               var8.append(Environment.getExternalStorageDirectory());
               var8.append("/");
               var8.append(var6[1]);
               return var8.toString();
            }
         } else {
            if (isDownloadsDocument(var1)) {
               String var7 = DocumentsContract.getDocumentId(var1);
               return getDataColumn(var3, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), ValueOf.toLong(var7)), null, null);
            }

            if (isMediaDocument(var1)) {
               String[] var10 = DocumentsContract.getDocumentId(var1).split(":");
               String var4 = var10[0];
               if ("image".equals(var4)) {
                  var5 = Media.EXTERNAL_CONTENT_URI;
               } else if ("video".equals(var4)) {
                  var5 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
               } else if ("audio".equals(var4)) {
                  var5 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
               }

               return getDataColumn(var3, var5, "_id=?", new String[]{var10[1]});
            }
         }
      } else {
         if ("content".equalsIgnoreCase(var1.getScheme())) {
            if (isGooglePhotosUri(var1)) {
               return var1.getLastPathSegment();
            }

            return getDataColumn(var3, var1, null, null);
         }

         if ("file".equalsIgnoreCase(var1.getScheme())) {
            return var1.getPath();
         }
      }

      return "";
   }

   private static File getRootDirFile(Context var0, int var1) {
      if (var1 != 2) {
         return var1 != 3 ? var0.getExternalFilesDir(Environment.DIRECTORY_PICTURES) : var0.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
      } else {
         return var0.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
      }
   }

   public static String getVideoDiskCacheDir(Context var0) {
      File var1 = var0.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
      return var1 == null ? "" : var1.getPath();
   }

   public static String getVideoThumbnailDir(Context var0) {
      File var1 = new File(var0.getExternalFilesDir("").getAbsolutePath(), "VideoThumbnail");
      if (!var1.exists()) {
         var1.mkdirs();
      }

      StringBuilder var2 = new StringBuilder();
      var2.append(var1.getAbsolutePath());
      var2.append(File.separator);
      return var2.toString();
   }

   public static boolean isDownloadsDocument(Uri var0) {
      return "com.android.providers.downloads.documents".equals(var0.getAuthority());
   }

   public static boolean isExternalStorageDocument(Uri var0) {
      return "com.android.externalstorage.documents".equals(var0.getAuthority());
   }

   public static boolean isFileExists(String var0) {
      boolean var1;
      if (!TextUtils.isEmpty(var0) && new File(var0).exists()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isGooglePhotosUri(Uri var0) {
      return "com.google.android.apps.photos.content".equals(var0.getAuthority());
   }

   public static boolean isImageFileExists(String var0) {
      Options var2 = new Options();
      boolean var1 = true;
      var2.inJustDecodeBounds = true;
      var2.inSampleSize = 2;
      BitmapFactory.decodeFile(var0, var2);
      if (var2.outWidth <= 0 || var2.outHeight <= 0) {
         var1 = false;
      }

      return var1;
   }

   public static boolean isMediaDocument(Uri var0) {
      return "com.android.providers.media.documents".equals(var0.getAuthority());
   }

   public static Uri parUri(Context var0, File var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0.getPackageName());
      var2.append(".luckProvider");
      String var4 = var2.toString();
      Uri var3;
      if (VERSION.SDK_INT > 23) {
         var3 = FileProvider.getUriForFile(var0, var4, var1);
      } else {
         var3 = Uri.fromFile(var1);
      }

      return var3;
   }

   public static boolean writeFileFromIS(InputStream param0, OutputStream param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 3
      // 02: aconst_null
      // 03: astore 5
      // 05: new java/io/BufferedInputStream
      // 08: astore 4
      // 0a: aload 4
      // 0c: aload 0
      // 0d: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
      // 10: new java/io/BufferedOutputStream
      // 13: astore 3
      // 14: aload 3
      // 15: aload 1
      // 16: invokespecial java/io/BufferedOutputStream.<init> (Ljava/io/OutputStream;)V
      // 19: sipush 1024
      // 1c: newarray 8
      // 1e: astore 0
      // 1f: aload 4
      // 21: aload 0
      // 22: invokevirtual java/io/BufferedInputStream.read ([B)I
      // 25: istore 2
      // 26: iload 2
      // 27: bipush -1
      // 28: if_icmpeq 35
      // 2b: aload 1
      // 2c: aload 0
      // 2d: bipush 0
      // 2e: iload 2
      // 2f: invokevirtual java/io/OutputStream.write ([BII)V
      // 32: goto 1f
      // 35: aload 1
      // 36: invokevirtual java/io/OutputStream.flush ()V
      // 39: aload 4
      // 3b: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 3e: aload 3
      // 3f: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 42: bipush 1
      // 43: ireturn
      // 44: astore 0
      // 45: goto 53
      // 48: astore 0
      // 49: aload 3
      // 4a: astore 1
      // 4b: aload 0
      // 4c: astore 3
      // 4d: goto 5f
      // 50: astore 0
      // 51: aconst_null
      // 52: astore 3
      // 53: aload 4
      // 55: astore 1
      // 56: aload 0
      // 57: astore 4
      // 59: goto 8a
      // 5c: astore 3
      // 5d: aconst_null
      // 5e: astore 1
      // 5f: aload 4
      // 61: astore 0
      // 62: goto 76
      // 65: astore 4
      // 67: aconst_null
      // 68: astore 0
      // 69: aload 3
      // 6a: astore 1
      // 6b: aload 0
      // 6c: astore 3
      // 6d: goto 8a
      // 70: astore 3
      // 71: aconst_null
      // 72: astore 1
      // 73: aload 5
      // 75: astore 0
      // 76: aload 3
      // 77: invokevirtual java/lang/Exception.printStackTrace ()V
      // 7a: aload 0
      // 7b: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 7e: aload 1
      // 7f: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 82: bipush 0
      // 83: ireturn
      // 84: astore 4
      // 86: aload 1
      // 87: astore 3
      // 88: aload 0
      // 89: astore 1
      // 8a: aload 1
      // 8b: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 8e: aload 3
      // 8f: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 92: aload 4
      // 94: athrow
   }
}
