package top.zibin.luban;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.Build.VERSION;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Images.Media;

public class LubanUtils {
   private static final String TAG = "Luban";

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
      // 0c: anewarray 25
      // 0f: dup
      // 10: bipush 0
      // 11: ldc "_data"
      // 13: aastore
      // 14: aload 2
      // 15: aload 3
      // 16: aconst_null
      // 17: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 1a: astore 0
      // 1b: aload 0
      // 1c: ifnull 4f
      // 1f: aload 0
      // 20: astore 5
      // 22: aload 0
      // 23: astore 4
      // 25: aload 0
      // 26: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 2b: ifeq 4f
      // 2e: aload 0
      // 2f: astore 5
      // 31: aload 0
      // 32: astore 4
      // 34: aload 0
      // 35: aload 0
      // 36: ldc "_data"
      // 38: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 3d: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 42: astore 1
      // 43: aload 0
      // 44: ifnull 4d
      // 47: aload 0
      // 48: invokeinterface android/database/Cursor.close ()V 1
      // 4d: aload 1
      // 4e: areturn
      // 4f: aload 0
      // 50: ifnull 89
      // 53: aload 0
      // 54: invokeinterface android/database/Cursor.close ()V 1
      // 59: goto 89
      // 5c: astore 0
      // 5d: goto 8c
      // 60: astore 0
      // 61: aload 4
      // 63: astore 5
      // 65: ldc "Luban"
      // 67: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 6a: ldc "getDataColumn: _data - [%s]"
      // 6c: bipush 1
      // 6d: anewarray 4
      // 70: dup
      // 71: bipush 0
      // 72: aload 0
      // 73: invokevirtual java/lang/IllegalArgumentException.getMessage ()Ljava/lang/String;
      // 76: aastore
      // 77: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 7a: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 7d: pop
      // 7e: aload 4
      // 80: ifnull 89
      // 83: aload 4
      // 85: astore 0
      // 86: goto 53
      // 89: ldc ""
      // 8b: areturn
      // 8c: aload 5
      // 8e: ifnull 98
      // 91: aload 5
      // 93: invokeinterface android/database/Cursor.close ()V 1
      // 98: aload 0
      // 99: athrow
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
               if (VERSION.SDK_INT >= 29) {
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
               return getDataColumn(var3, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(var7)), null, null);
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

   public static boolean isDownloadsDocument(Uri var0) {
      return "com.android.providers.downloads.documents".equals(var0.getAuthority());
   }

   public static boolean isExternalStorageDocument(Uri var0) {
      return "com.android.externalstorage.documents".equals(var0.getAuthority());
   }

   public static boolean isGooglePhotosUri(Uri var0) {
      return "com.google.android.apps.photos.content".equals(var0.getAuthority());
   }

   public static boolean isMediaDocument(Uri var0) {
      return "com.android.providers.media.documents".equals(var0.getAuthority());
   }
}
