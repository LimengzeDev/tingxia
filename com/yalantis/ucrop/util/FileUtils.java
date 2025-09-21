package com.yalantis.ucrop.util;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.Build.VERSION;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;

public class FileUtils {
   public static final String GIF = ".gif";
   public static final String JPEG = ".jpeg";
   private static final String TAG = "FileUtils";
   public static final String WEBP = ".webp";
   private static final SimpleDateFormat sf = new SimpleDateFormat("yyyyMMddHHmmssSSS");

   private FileUtils() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void copyFile(Context var0, Uri var1, Uri var2) throws IOException {
      if (!var1.equals(var2)) {
         FileChannel var4 = null;
         Object var5 = null;
         boolean var106 = false /* VF: Semaphore variable */;

         label711: {
            InputStream var3;
            try {
               var106 = true;
               var3 = var0.getContentResolver().openInputStream(var1);
               var106 = false;
            } finally {
               if (var106) {
                  var118 = null;
                  var119 = var4;
                  break label711;
               }
            }

            var118 = (OutputStream)var5;

            Throwable var10000;
            label712: {
               try {
                  var117 = var0.getContentResolver().openOutputStream(var2);
               } catch (Throwable var113) {
                  var10000 = var113;
                  boolean var10001 = false;
                  break label712;
               }

               var118 = var117;

               label713: {
                  label714: {
                     try {
                        if (!(var3 instanceof FileInputStream)) {
                           break label714;
                        }
                     } catch (Throwable var115) {
                        var10000 = var115;
                        boolean var125 = false;
                        break label712;
                     }

                     var118 = var117;

                     try {
                        if (var117 instanceof FileOutputStream) {
                           break label713;
                        }
                     } catch (Throwable var114) {
                        var10000 = var114;
                        boolean var126 = false;
                        break label712;
                     }
                  }

                  var118 = var117;

                  try {
                     var121 = new IllegalArgumentException;
                  } catch (Throwable var112) {
                     var10000 = var112;
                     boolean var130 = false;
                     break label712;
                  }

                  var118 = var117;

                  try {
                     var121./* $VF: Unable to resugar constructor */<init>(
                        "The input or output URI don't represent a file. uCrop requires then to represent files in order to work properly."
                     );
                  } catch (Throwable var111) {
                     var10000 = var111;
                     boolean var131 = false;
                     break label712;
                  }

                  var118 = var117;

                  try {
                     throw var121;
                  } catch (Throwable var108) {
                     var10000 = var108;
                     boolean var132 = false;
                     break label712;
                  }
               }

               var118 = var117;

               try {
                  var4 = ((FileInputStream)var3).getChannel();
               } catch (Throwable var110) {
                  var10000 = var110;
                  boolean var127 = false;
                  break label712;
               }

               var118 = var117;

               try {
                  var120 = ((FileOutputStream)var117).getChannel();
               } catch (Throwable var109) {
                  var10000 = var109;
                  boolean var128 = false;
                  break label712;
               }

               var118 = var117;

               try {
                  var4.transferTo(0L, var4.size(), var120);
               } catch (Throwable var107) {
                  var10000 = var107;
                  boolean var129 = false;
                  break label712;
               }

               if (var3 != null) {
                  var3.close();
               }

               if (var117 != null) {
                  var117.close();
               }

               return;
            }

            var0 = var10000;
            var119 = var3;
         }

         if (var119 != null) {
            var119.close();
         }

         if (var118 != null) {
            var118.close();
         }

         throw var0;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void copyFile(String var0, String var1) throws IOException {
      if (!var0.equalsIgnoreCase((String)var1)) {
         FileOutputStream var3 = null;
         Object var4 = null;
         boolean var55 = false /* VF: Semaphore variable */;

         FileChannel var67;
         label392: {
            label393: {
               try {
                  var55 = true;
                  File var5 = new File(var0);
                  FileInputStream var66 = new FileInputStream(var5);
                  var67 = var66.getChannel();
                  var55 = false;
               } finally {
                  if (var55) {
                     var67 = null;
                     var63 = var3;
                     break label393;
                  }
               }

               FileChannel var64 = (FileChannel)var4;

               Throwable var10000;
               label394: {
                  try {
                     var3 = new FileOutputStream;
                  } catch (Throwable var61) {
                     var10000 = var61;
                     boolean var10001 = false;
                     break label394;
                  }

                  var64 = (FileChannel)var4;

                  File var70;
                  try {
                     var70 = new File;
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var73 = false;
                     break label394;
                  }

                  var64 = (FileChannel)var4;

                  try {
                     var70./* $VF: Unable to resugar constructor */<init>((String)var1);
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var74 = false;
                     break label394;
                  }

                  var64 = (FileChannel)var4;

                  try {
                     var3./* $VF: Unable to resugar constructor */<init>(var70);
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var75 = false;
                     break label394;
                  }

                  var64 = (FileChannel)var4;

                  try {
                     var65 = var3.getChannel();
                  } catch (Throwable var57) {
                     var10000 = var57;
                     boolean var76 = false;
                     break label394;
                  }

                  var64 = var65;

                  label364:
                  try {
                     var67.transferTo(0L, var67.size(), var65);
                     break label392;
                  } catch (Throwable var56) {
                     var10000 = var56;
                     boolean var77 = false;
                     break label364;
                  }
               }

               var1 = var10000;
               var63 = var67;
               var67 = var64;
            }

            if (var63 != null) {
               var63.close();
            }

            if (var67 != null) {
               var67.close();
            }

            throw var1;
         }

         if (var67 != null) {
            var67.close();
         }

         if (var65 != null) {
            var65.close();
         }
      }
   }

   public static String getCreateFileName() {
      long var0 = System.currentTimeMillis();
      return sf.format(Long.valueOf(var0));
   }

   public static String getCreateFileName(String var0) {
      long var1 = System.currentTimeMillis();
      StringBuilder var3 = new StringBuilder();
      var3.append(var0);
      var3.append(sf.format(Long.valueOf(var1)));
      return var3.toString();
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
      // 03: aload 0
      // 04: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 07: aload 1
      // 08: bipush 1
      // 09: anewarray 96
      // 0c: dup
      // 0d: bipush 0
      // 0e: ldc "_data"
      // 10: aastore
      // 11: aload 2
      // 12: aload 3
      // 13: aconst_null
      // 14: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 17: astore 0
      // 18: aload 0
      // 19: ifnull 48
      // 1c: aload 0
      // 1d: astore 1
      // 1e: aload 0
      // 1f: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 24: ifeq 48
      // 27: aload 0
      // 28: astore 1
      // 29: aload 0
      // 2a: aload 0
      // 2b: ldc "_data"
      // 2d: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 32: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 37: astore 2
      // 38: aload 0
      // 39: ifnull 42
      // 3c: aload 0
      // 3d: invokeinterface android/database/Cursor.close ()V 1
      // 42: aload 2
      // 43: areturn
      // 44: astore 2
      // 45: goto 5f
      // 48: aload 0
      // 49: ifnull 81
      // 4c: aload 0
      // 4d: invokeinterface android/database/Cursor.close ()V 1
      // 52: goto 81
      // 55: astore 0
      // 56: aload 4
      // 58: astore 1
      // 59: goto 84
      // 5c: astore 2
      // 5d: aconst_null
      // 5e: astore 0
      // 5f: aload 0
      // 60: astore 1
      // 61: ldc "FileUtils"
      // 63: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 66: ldc "getDataColumn: _data - [%s]"
      // 68: bipush 1
      // 69: anewarray 4
      // 6c: dup
      // 6d: bipush 0
      // 6e: aload 2
      // 6f: invokevirtual java/lang/IllegalArgumentException.getMessage ()Ljava/lang/String;
      // 72: aastore
      // 73: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 76: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 79: pop
      // 7a: aload 0
      // 7b: ifnull 81
      // 7e: goto 4c
      // 81: aconst_null
      // 82: areturn
      // 83: astore 0
      // 84: aload 1
      // 85: ifnull 8e
      // 88: aload 1
      // 89: invokeinterface android/database/Cursor.close ()V 1
      // 8e: aload 0
      // 8f: athrow
   }

   public static String getInputPath(Uri var0) {
      String var1;
      if (!isContent(var0.toString()) && !isHasHttp(var0.toString())) {
         var1 = var0.getPath();
      } else {
         var1 = var0.toString();
      }

      return var1;
   }

   public static String getMimeTypeFromMediaContentUri(Context var0, Uri var1) {
      String var2;
      if (var1.getScheme().equals("content")) {
         var2 = var0.getContentResolver().getType(var1);
      } else {
         String var3 = MimeTypeMap.getFileExtensionFromUrl(var1.toString());
         var2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(var3.toLowerCase());
      }

      return var2;
   }

   public static String getPath(Context var0, Uri var1) {
      boolean var2;
      if (VERSION.SDK_INT >= 19) {
         var2 = true;
      } else {
         var2 = false;
      }

      Object var3 = null;
      if (var2 && DocumentsContract.isDocumentUri(var0, var1)) {
         if (isExternalStorageDocument(var1)) {
            String[] var8 = DocumentsContract.getDocumentId(var1).split(":");
            if ("primary".equalsIgnoreCase(var8[0])) {
               StringBuilder var7 = new StringBuilder();
               var7.append(Environment.getExternalStorageDirectory());
               var7.append("/");
               var7.append(var8[1]);
               return var7.toString();
            }
         } else if (isDownloadsDocument(var1)) {
            String var9 = DocumentsContract.getDocumentId(var1);
            if (!TextUtils.isEmpty(var9)) {
               try {
                  return getDataColumn(var0, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(var9)), null, null);
               } catch (NumberFormatException var6) {
                  Log.i("FileUtils", var6.getMessage());
                  return null;
               }
            }
         } else if (isMediaDocument(var1)) {
            String[] var4 = DocumentsContract.getDocumentId(var1).split(":");
            String var5 = var4[0];
            if ("image".equals(var5)) {
               var1 = Media.EXTERNAL_CONTENT_URI;
            } else if ("video".equals(var5)) {
               var1 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else {
               var1 = (Uri)var3;
               if ("audio".equals(var5)) {
                  var1 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
               }
            }

            return getDataColumn(var0, var1, "_id=?", new String[]{var4[1]});
         }
      } else {
         if ("content".equalsIgnoreCase(var1.getScheme())) {
            if (isGooglePhotosUri(var1)) {
               return var1.getLastPathSegment();
            }

            return getDataColumn(var0, var1, null, null);
         }

         if ("file".equalsIgnoreCase(var1.getScheme())) {
            return var1.getPath();
         }
      }

      return null;
   }

   public static String getPostfixDefaultEmpty(Context var0, boolean var1, Uri var2) {
      if (var1) {
         String var3 = getMimeTypeFromMediaContentUri(var0, var2);
         if (isGif(var3)) {
            return ".gif";
         }

         if (isWebp(var3)) {
            return ".webp";
         }
      }

      return "";
   }

   public static String getPostfixDefaultJPEG(Context var0, boolean var1, Uri var2) {
      if (var1) {
         String var3 = getMimeTypeFromMediaContentUri(var0, var2);
         if (isGif(var3)) {
            return ".gif";
         }

         if (isWebp(var3)) {
            return ".webp";
         }
      }

      return ".jpeg";
   }

   public static boolean isContent(String var0) {
      return TextUtils.isEmpty(var0) ? false : var0.startsWith("content://");
   }

   public static boolean isDownloadsDocument(Uri var0) {
      return "com.android.providers.downloads.documents".equals(var0.getAuthority());
   }

   public static boolean isExternalStorageDocument(Uri var0) {
      return "com.android.externalstorage.documents".equals(var0.getAuthority());
   }

   public static boolean isGif(String var0) {
      boolean var1;
      if (var0 == null || !var0.equals("image/gif") && !var0.equals("image/GIF")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isGooglePhotosUri(Uri var0) {
      return "com.google.android.apps.photos.content".equals(var0.getAuthority());
   }

   public static boolean isHasAudio(String var0) {
      boolean var1;
      if (var0 != null && var0.startsWith("audio")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isHasHttp(String var0) {
      boolean var2 = TextUtils.isEmpty(var0);
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         if (var0.startsWith("http") || var0.startsWith("https") || var0.startsWith("/http") || var0.startsWith("/https")) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isHasVideo(String var0) {
      boolean var1;
      if (var0 != null && var0.startsWith("video")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isMediaDocument(Uri var0) {
      return "com.android.providers.media.documents".equals(var0.getAuthority());
   }

   public static boolean isUrlHasVideo(String var0) {
      boolean var1;
      if (!TextUtils.isEmpty(var0) && var0.toLowerCase().endsWith(".mp4")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isWebp(String var0) {
      boolean var1;
      if (var0 == null || !var0.equals("image/webp") && !var0.equals("image/WEBP")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static Uri replaceOutputUri(Context var0, boolean var1, Uri var2, Uri var3) {
      Exception var10000;
      label56: {
         try {
            var13 = getPostfixDefaultEmpty(var0, var1, var2);
            if (TextUtils.isEmpty(var13)) {
               return var3;
            }
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label56;
         }

         label48: {
            try {
               if (isContent(var3.toString())) {
                  var9 = var3.toString();
                  break label48;
               }
            } catch (Exception var8) {
               var10000 = var8;
               boolean var15 = false;
               break label56;
            }

            try {
               var9 = var3.getPath();
            } catch (Exception var5) {
               var10000 = var5;
               boolean var16 = false;
               break label56;
            }
         }

         try {
            var10 = var9.replace(var9.substring(var9.lastIndexOf(".")), var13);
            if (isContent(var10)) {
               return Uri.parse(var10);
            }
         } catch (Exception var7) {
            var10000 = var7;
            boolean var17 = false;
            break label56;
         }

         try {
            File var14 = new File(var10);
            return Uri.fromFile(var14);
         } catch (Exception var4) {
            var10000 = var4;
            boolean var18 = false;
         }
      }

      Exception var11 = var10000;
      var11.printStackTrace();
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
      // 3b: invokestatic com/yalantis/ucrop/util/BitmapLoadUtils.close (Ljava/io/Closeable;)V
      // 3e: aload 3
      // 3f: invokestatic com/yalantis/ucrop/util/BitmapLoadUtils.close (Ljava/io/Closeable;)V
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
      // 7b: invokestatic com/yalantis/ucrop/util/BitmapLoadUtils.close (Ljava/io/Closeable;)V
      // 7e: aload 1
      // 7f: invokestatic com/yalantis/ucrop/util/BitmapLoadUtils.close (Ljava/io/Closeable;)V
      // 82: bipush 0
      // 83: ireturn
      // 84: astore 4
      // 86: aload 1
      // 87: astore 3
      // 88: aload 0
      // 89: astore 1
      // 8a: aload 1
      // 8b: invokestatic com/yalantis/ucrop/util/BitmapLoadUtils.close (Ljava/io/Closeable;)V
      // 8e: aload 3
      // 8f: invokestatic com/yalantis/ucrop/util/BitmapLoadUtils.close (Ljava/io/Closeable;)V
      // 92: aload 4
      // 94: athrow
   }
}
