package com.luck.picture.lib.utils;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.provider.MediaStore.Files;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.MediaExtraInfo;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.File;
import java.net.URLConnection;

public class MediaUtils {
   public static final String QUERY_ARG_SQL_LIMIT = "android:query-arg-sql-limit";

   public static Bundle createQueryArgsBundle(String var0, String[] var1, int var2, int var3, String var4) {
      Bundle var5 = new Bundle();
      if (VERSION.SDK_INT >= 26) {
         var5.putString("android:query-arg-sql-selection", var0);
         var5.putStringArray("android:query-arg-sql-selection-args", var1);
         var5.putString("android:query-arg-sql-sort-order", var4);
         if (SdkVersionUtils.isR()) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var2);
            var6.append(" offset ");
            var6.append(var3);
            var5.putString("android:query-arg-sql-limit", var6.toString());
         }
      }

      return var5;
   }

   public static void deleteUri(Context var0, String var1) {
      try {
         if (PictureMimeType.isContent(var1)) {
            var0.getContentResolver().delete(Uri.parse(var1), null, null);
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public static long generateCameraBucketId(Context var0, File var1, String var2) {
      long var3;
      if (TextUtils.isEmpty(var2)) {
         var3 = getFirstBucketId(var0, var1.getParent());
      } else if (var1.getParentFile() != null) {
         var3 = (long)var1.getParentFile().getName().hashCode();
      } else {
         var3 = getFirstBucketId(var0, var1.getParent());
      }

      return var3;
   }

   public static String generateCameraFolderName(String var0) {
      File var1 = new File(var0);
      if (var1.getParentFile() != null) {
         var0 = var1.getParentFile().getName();
      } else {
         var0 = "Camera";
      }

      return var0;
   }

   public static long generateSoundsBucketId(Context var0, File var1, String var2) {
      long var3;
      if (TextUtils.isEmpty(var2)) {
         var3 = getFirstBucketId(var0, var1.getParent());
      } else if (var1.getParentFile() != null) {
         var3 = (long)var1.getParentFile().getName().hashCode();
      } else {
         var3 = getFirstBucketId(var0, var1.getParent());
      }

      return var3;
   }

   public static void getAsyncVideoThumbnail(Context var0, String var1, OnCallbackListener<MediaExtraInfo> var2) {
      PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<MediaExtraInfo>(var0, var1, var2) {
         final OnCallbackListener val$call;
         final Context val$context;
         final String val$url;

         {
            this.val$context = var1;
            this.val$url = var2;
            this.val$call = var3;
         }

         public MediaExtraInfo doInBackground() {
            return MediaUtils.getVideoThumbnail(this.val$context, this.val$url);
         }

         public void onSuccess(MediaExtraInfo var1) {
            PictureThreadUtils.cancel(this);
            OnCallbackListener var2 = this.val$call;
            if (var2 != null) {
               var2.onCall(var1);
            }
         }
      });
   }

   public static MediaExtraInfo getAudioSize(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new com/luck/picture/lib/entity/MediaExtraInfo
      // 03: dup
      // 04: invokespecial com/luck/picture/lib/entity/MediaExtraInfo.<init> ()V
      // 07: astore 3
      // 08: new android/media/MediaMetadataRetriever
      // 0b: dup
      // 0c: invokespecial android/media/MediaMetadataRetriever.<init> ()V
      // 0f: astore 2
      // 10: aload 1
      // 11: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 14: ifeq 23
      // 17: aload 2
      // 18: aload 0
      // 19: aload 1
      // 1a: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 1d: invokevirtual android/media/MediaMetadataRetriever.setDataSource (Landroid/content/Context;Landroid/net/Uri;)V
      // 20: goto 28
      // 23: aload 2
      // 24: aload 1
      // 25: invokevirtual android/media/MediaMetadataRetriever.setDataSource (Ljava/lang/String;)V
      // 28: aload 3
      // 29: aload 2
      // 2a: bipush 9
      // 2c: invokevirtual android/media/MediaMetadataRetriever.extractMetadata (I)Ljava/lang/String;
      // 2f: invokestatic com/luck/picture/lib/utils/ValueOf.toLong (Ljava/lang/Object;)J
      // 32: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setDuration (J)V
      // 35: goto 41
      // 38: astore 0
      // 39: goto 47
      // 3c: astore 0
      // 3d: aload 0
      // 3e: invokevirtual java/lang/Exception.printStackTrace ()V
      // 41: aload 2
      // 42: invokevirtual android/media/MediaMetadataRetriever.release ()V
      // 45: aload 3
      // 46: areturn
      // 47: aload 2
      // 48: invokevirtual android/media/MediaMetadataRetriever.release ()V
      // 4b: aload 0
      // 4c: athrow
   }

   public static int getDCIMLastImageId(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush -1
      // 001: istore 2
      // 002: aconst_null
      // 003: astore 7
      // 005: aconst_null
      // 006: astore 8
      // 008: aload 8
      // 00a: astore 5
      // 00c: aload 7
      // 00e: astore 6
      // 010: bipush 1
      // 011: anewarray 119
      // 014: astore 10
      // 016: aload 8
      // 018: astore 5
      // 01a: aload 7
      // 01c: astore 6
      // 01e: new java/lang/StringBuilder
      // 021: astore 9
      // 023: aload 8
      // 025: astore 5
      // 027: aload 7
      // 029: astore 6
      // 02b: aload 9
      // 02d: invokespecial java/lang/StringBuilder.<init> ()V
      // 030: aload 8
      // 032: astore 5
      // 034: aload 7
      // 036: astore 6
      // 038: aload 9
      // 03a: ldc "%"
      // 03c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03f: pop
      // 040: aload 8
      // 042: astore 5
      // 044: aload 7
      // 046: astore 6
      // 048: aload 9
      // 04a: aload 1
      // 04b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04e: pop
      // 04f: aload 8
      // 051: astore 5
      // 053: aload 7
      // 055: astore 6
      // 057: aload 9
      // 059: ldc "%"
      // 05b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05e: pop
      // 05f: aload 8
      // 061: astore 5
      // 063: aload 7
      // 065: astore 6
      // 067: aload 10
      // 069: bipush 0
      // 06a: aload 9
      // 06c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 06f: aastore
      // 070: aload 8
      // 072: astore 5
      // 074: aload 7
      // 076: astore 6
      // 078: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isR ()Z
      // 07b: ifeq 0ae
      // 07e: aload 8
      // 080: astore 5
      // 082: aload 7
      // 084: astore 6
      // 086: ldc "_data like ?"
      // 088: aload 10
      // 08a: bipush 1
      // 08b: bipush 0
      // 08c: ldc "_id DESC"
      // 08e: invokestatic com/luck/picture/lib/utils/MediaUtils.createQueryArgsBundle (Ljava/lang/String;[Ljava/lang/String;IILjava/lang/String;)Landroid/os/Bundle;
      // 091: astore 1
      // 092: aload 8
      // 094: astore 5
      // 096: aload 7
      // 098: astore 6
      // 09a: aload 0
      // 09b: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 09e: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 0a1: getstatic android/provider/MediaStore$Images$Media.EXTERNAL_CONTENT_URI Landroid/net/Uri;
      // 0a4: aconst_null
      // 0a5: aload 1
      // 0a6: aconst_null
      // 0a7: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Landroid/os/Bundle;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
      // 0aa: astore 0
      // 0ab: goto 0cb
      // 0ae: aload 8
      // 0b0: astore 5
      // 0b2: aload 7
      // 0b4: astore 6
      // 0b6: aload 0
      // 0b7: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 0ba: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 0bd: getstatic android/provider/MediaStore$Images$Media.EXTERNAL_CONTENT_URI Landroid/net/Uri;
      // 0c0: aconst_null
      // 0c1: ldc "_data like ?"
      // 0c3: aload 10
      // 0c5: ldc "_id DESC limit 1 offset 0"
      // 0c7: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 0ca: astore 0
      // 0cb: aload 0
      // 0cc: ifnull 12f
      // 0cf: aload 0
      // 0d0: astore 5
      // 0d2: aload 0
      // 0d3: astore 6
      // 0d5: aload 0
      // 0d6: invokeinterface android/database/Cursor.getCount ()I 1
      // 0db: ifle 12f
      // 0de: aload 0
      // 0df: astore 5
      // 0e1: aload 0
      // 0e2: astore 6
      // 0e4: aload 0
      // 0e5: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 0ea: ifeq 12f
      // 0ed: aload 0
      // 0ee: astore 5
      // 0f0: aload 0
      // 0f1: astore 6
      // 0f3: aload 0
      // 0f4: aload 0
      // 0f5: ldc "_id"
      // 0f7: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0fc: invokeinterface android/database/Cursor.getInt (I)I 2
      // 101: istore 3
      // 102: aload 0
      // 103: astore 5
      // 105: aload 0
      // 106: astore 6
      // 108: aload 0
      // 109: aload 0
      // 10a: ldc "date_added"
      // 10c: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 111: invokeinterface android/database/Cursor.getLong (I)J 2
      // 116: invokestatic com/luck/picture/lib/utils/DateUtils.dateDiffer (J)I
      // 119: istore 4
      // 11b: iload 4
      // 11d: bipush 1
      // 11e: if_icmpgt 123
      // 121: iload 3
      // 122: istore 2
      // 123: aload 0
      // 124: ifnull 12d
      // 127: aload 0
      // 128: invokeinterface android/database/Cursor.close ()V 1
      // 12d: iload 2
      // 12e: ireturn
      // 12f: aload 0
      // 130: ifnull 139
      // 133: aload 0
      // 134: invokeinterface android/database/Cursor.close ()V 1
      // 139: bipush -1
      // 13a: ireturn
      // 13b: astore 0
      // 13c: goto 156
      // 13f: astore 0
      // 140: aload 6
      // 142: astore 5
      // 144: aload 0
      // 145: invokevirtual java/lang/Exception.printStackTrace ()V
      // 148: aload 6
      // 14a: ifnull 154
      // 14d: aload 6
      // 14f: invokeinterface android/database/Cursor.close ()V 1
      // 154: bipush -1
      // 155: ireturn
      // 156: aload 5
      // 158: ifnull 162
      // 15b: aload 5
      // 15d: invokeinterface android/database/Cursor.close ()V 1
      // 162: aload 0
      // 163: athrow
   }

   public static long getFirstBucketId(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 8
      // 003: aconst_null
      // 004: astore 7
      // 006: aload 7
      // 008: astore 6
      // 00a: aload 8
      // 00c: astore 5
      // 00e: bipush 1
      // 00f: anewarray 119
      // 012: astore 9
      // 014: aload 7
      // 016: astore 6
      // 018: aload 8
      // 01a: astore 5
      // 01c: new java/lang/StringBuilder
      // 01f: astore 10
      // 021: aload 7
      // 023: astore 6
      // 025: aload 8
      // 027: astore 5
      // 029: aload 10
      // 02b: invokespecial java/lang/StringBuilder.<init> ()V
      // 02e: aload 7
      // 030: astore 6
      // 032: aload 8
      // 034: astore 5
      // 036: aload 10
      // 038: ldc "%"
      // 03a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03d: pop
      // 03e: aload 7
      // 040: astore 6
      // 042: aload 8
      // 044: astore 5
      // 046: aload 10
      // 048: aload 1
      // 049: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04c: pop
      // 04d: aload 7
      // 04f: astore 6
      // 051: aload 8
      // 053: astore 5
      // 055: aload 10
      // 057: ldc "%"
      // 059: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05c: pop
      // 05d: aload 7
      // 05f: astore 6
      // 061: aload 8
      // 063: astore 5
      // 065: aload 9
      // 067: bipush 0
      // 068: aload 10
      // 06a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 06d: aastore
      // 06e: aload 7
      // 070: astore 6
      // 072: aload 8
      // 074: astore 5
      // 076: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isR ()Z
      // 079: istore 2
      // 07a: iload 2
      // 07b: ifeq 0b0
      // 07e: aload 7
      // 080: astore 6
      // 082: aload 8
      // 084: astore 5
      // 086: ldc "_data like ?"
      // 088: aload 9
      // 08a: bipush 1
      // 08b: bipush 0
      // 08c: ldc "_id DESC"
      // 08e: invokestatic com/luck/picture/lib/utils/MediaUtils.createQueryArgsBundle (Ljava/lang/String;[Ljava/lang/String;IILjava/lang/String;)Landroid/os/Bundle;
      // 091: astore 1
      // 092: aload 7
      // 094: astore 6
      // 096: aload 8
      // 098: astore 5
      // 09a: aload 0
      // 09b: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 09e: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 0a1: ldc "external"
      // 0a3: invokestatic android/provider/MediaStore$Files.getContentUri (Ljava/lang/String;)Landroid/net/Uri;
      // 0a6: aconst_null
      // 0a7: aload 1
      // 0a8: aconst_null
      // 0a9: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Landroid/os/Bundle;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
      // 0ac: astore 0
      // 0ad: goto 0cf
      // 0b0: aload 7
      // 0b2: astore 6
      // 0b4: aload 8
      // 0b6: astore 5
      // 0b8: aload 0
      // 0b9: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 0bc: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 0bf: ldc "external"
      // 0c1: invokestatic android/provider/MediaStore$Files.getContentUri (Ljava/lang/String;)Landroid/net/Uri;
      // 0c4: aconst_null
      // 0c5: ldc "_data like ?"
      // 0c7: aload 9
      // 0c9: ldc "_id DESC limit 1 offset 0"
      // 0cb: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 0ce: astore 0
      // 0cf: aload 0
      // 0d0: ifnull 112
      // 0d3: aload 0
      // 0d4: astore 6
      // 0d6: aload 0
      // 0d7: astore 5
      // 0d9: aload 0
      // 0da: invokeinterface android/database/Cursor.getCount ()I 1
      // 0df: ifle 112
      // 0e2: aload 0
      // 0e3: astore 6
      // 0e5: aload 0
      // 0e6: astore 5
      // 0e8: aload 0
      // 0e9: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 0ee: ifeq 112
      // 0f1: aload 0
      // 0f2: astore 6
      // 0f4: aload 0
      // 0f5: astore 5
      // 0f7: aload 0
      // 0f8: aload 0
      // 0f9: ldc "bucket_id"
      // 0fb: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 100: invokeinterface android/database/Cursor.getLong (I)J 2
      // 105: lstore 3
      // 106: aload 0
      // 107: ifnull 110
      // 10a: aload 0
      // 10b: invokeinterface android/database/Cursor.close ()V 1
      // 110: lload 3
      // 111: lreturn
      // 112: aload 0
      // 113: ifnull 134
      // 116: goto 12e
      // 119: astore 0
      // 11a: goto 138
      // 11d: astore 0
      // 11e: aload 5
      // 120: astore 6
      // 122: aload 0
      // 123: invokevirtual java/lang/Exception.printStackTrace ()V
      // 126: aload 5
      // 128: ifnull 134
      // 12b: aload 5
      // 12d: astore 0
      // 12e: aload 0
      // 12f: invokeinterface android/database/Cursor.close ()V 1
      // 134: ldc2_w -1
      // 137: lreturn
      // 138: aload 6
      // 13a: ifnull 144
      // 13d: aload 6
      // 13f: invokeinterface android/database/Cursor.close ()V 1
      // 144: aload 0
      // 145: athrow
   }

   public static MediaExtraInfo getImageSize(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new com/luck/picture/lib/entity/MediaExtraInfo
      // 03: dup
      // 04: invokespecial com/luck/picture/lib/entity/MediaExtraInfo.<init> ()V
      // 07: astore 5
      // 09: aconst_null
      // 0a: astore 3
      // 0b: aconst_null
      // 0c: astore 4
      // 0e: aload 4
      // 10: astore 2
      // 11: new android/graphics/BitmapFactory$Options
      // 14: astore 6
      // 16: aload 4
      // 18: astore 2
      // 19: aload 6
      // 1b: invokespecial android/graphics/BitmapFactory$Options.<init> ()V
      // 1e: aload 4
      // 20: astore 2
      // 21: aload 6
      // 23: bipush 1
      // 24: putfield android/graphics/BitmapFactory$Options.inJustDecodeBounds Z
      // 27: aload 4
      // 29: astore 2
      // 2a: aload 1
      // 2b: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 2e: ifeq 40
      // 31: aload 4
      // 33: astore 2
      // 34: aload 0
      // 35: aload 1
      // 36: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 39: invokestatic com/luck/picture/lib/basic/PictureContentResolver.getContentResolverOpenInputStream (Landroid/content/Context;Landroid/net/Uri;)Ljava/io/InputStream;
      // 3c: astore 0
      // 3d: goto 4c
      // 40: aload 4
      // 42: astore 2
      // 43: new java/io/FileInputStream
      // 46: dup
      // 47: aload 1
      // 48: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
      // 4b: astore 0
      // 4c: aload 0
      // 4d: aconst_null
      // 4e: aload 6
      // 50: invokestatic android/graphics/BitmapFactory.decodeStream (Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
      // 53: pop
      // 54: aload 5
      // 56: aload 6
      // 58: getfield android/graphics/BitmapFactory$Options.outWidth I
      // 5b: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setWidth (I)V
      // 5e: aload 5
      // 60: aload 6
      // 62: getfield android/graphics/BitmapFactory$Options.outHeight I
      // 65: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setHeight (I)V
      // 68: aload 0
      // 69: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 6c: goto 8c
      // 6f: astore 1
      // 70: aload 0
      // 71: astore 2
      // 72: aload 1
      // 73: astore 0
      // 74: goto 8f
      // 77: astore 1
      // 78: goto 82
      // 7b: astore 0
      // 7c: goto 8f
      // 7f: astore 1
      // 80: aload 3
      // 81: astore 0
      // 82: aload 0
      // 83: astore 2
      // 84: aload 1
      // 85: invokevirtual java/lang/Exception.printStackTrace ()V
      // 88: aload 0
      // 89: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 8c: aload 5
      // 8e: areturn
      // 8f: aload 2
      // 90: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 93: aload 0
      // 94: athrow
   }

   @Deprecated
   public static MediaExtraInfo getImageSize(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new com/luck/picture/lib/entity/MediaExtraInfo
      // 03: dup
      // 04: invokespecial com/luck/picture/lib/entity/MediaExtraInfo.<init> ()V
      // 07: astore 4
      // 09: aconst_null
      // 0a: astore 3
      // 0b: aconst_null
      // 0c: astore 2
      // 0d: aload 2
      // 0e: astore 1
      // 0f: new android/graphics/BitmapFactory$Options
      // 12: astore 5
      // 14: aload 2
      // 15: astore 1
      // 16: aload 5
      // 18: invokespecial android/graphics/BitmapFactory$Options.<init> ()V
      // 1b: aload 2
      // 1c: astore 1
      // 1d: aload 5
      // 1f: bipush 1
      // 20: putfield android/graphics/BitmapFactory$Options.inJustDecodeBounds Z
      // 23: aload 2
      // 24: astore 1
      // 25: aload 0
      // 26: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 29: ifeq 3f
      // 2c: aload 2
      // 2d: astore 1
      // 2e: invokestatic com/luck/picture/lib/app/PictureAppMaster.getInstance ()Lcom/luck/picture/lib/app/PictureAppMaster;
      // 31: invokevirtual com/luck/picture/lib/app/PictureAppMaster.getAppContext ()Landroid/content/Context;
      // 34: aload 0
      // 35: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 38: invokestatic com/luck/picture/lib/basic/PictureContentResolver.getContentResolverOpenInputStream (Landroid/content/Context;Landroid/net/Uri;)Ljava/io/InputStream;
      // 3b: astore 0
      // 3c: goto 4a
      // 3f: aload 2
      // 40: astore 1
      // 41: new java/io/FileInputStream
      // 44: dup
      // 45: aload 0
      // 46: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
      // 49: astore 0
      // 4a: aload 0
      // 4b: aconst_null
      // 4c: aload 5
      // 4e: invokestatic android/graphics/BitmapFactory.decodeStream (Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
      // 51: pop
      // 52: aload 4
      // 54: aload 5
      // 56: getfield android/graphics/BitmapFactory$Options.outWidth I
      // 59: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setWidth (I)V
      // 5c: aload 4
      // 5e: aload 5
      // 60: getfield android/graphics/BitmapFactory$Options.outHeight I
      // 63: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setHeight (I)V
      // 66: aload 0
      // 67: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 6a: goto 8a
      // 6d: astore 2
      // 6e: aload 0
      // 6f: astore 1
      // 70: aload 2
      // 71: astore 0
      // 72: goto 8d
      // 75: astore 2
      // 76: goto 80
      // 79: astore 0
      // 7a: goto 8d
      // 7d: astore 2
      // 7e: aload 3
      // 7f: astore 0
      // 80: aload 0
      // 81: astore 1
      // 82: aload 2
      // 83: invokevirtual java/lang/Exception.printStackTrace ()V
      // 86: aload 0
      // 87: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 8a: aload 4
      // 8c: areturn
      // 8d: aload 1
      // 8e: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 91: aload 0
      // 92: athrow
   }

   private static String getMimeType(File var0) {
      return URLConnection.getFileNameMap().getContentTypeFor(var0.getName());
   }

   public static String getMimeTypeFromMediaUrl(String var0) {
      String var1 = MimeTypeMap.getFileExtensionFromUrl(var0);
      String var2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(var1.toLowerCase());
      var1 = var2;
      if (TextUtils.isEmpty(var2)) {
         var1 = getMimeType(new File(var0));
      }

      var0 = var1;
      if (TextUtils.isEmpty(var1)) {
         var0 = "image/jpeg";
      }

      return var0;
   }

   public static String getRealPathUri(long var0, String var2) {
      Uri var3;
      if (PictureMimeType.isHasImage(var2)) {
         var3 = Media.EXTERNAL_CONTENT_URI;
      } else if (PictureMimeType.isHasVideo(var2)) {
         var3 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
      } else if (PictureMimeType.isHasAudio(var2)) {
         var3 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
      } else {
         var3 = Files.getContentUri("external");
      }

      return ContentUris.withAppendedId(var3, var0).toString();
   }

   public static MediaExtraInfo getVideoSize(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new com/luck/picture/lib/entity/MediaExtraInfo
      // 03: dup
      // 04: invokespecial com/luck/picture/lib/entity/MediaExtraInfo.<init> ()V
      // 07: astore 5
      // 09: new android/media/MediaMetadataRetriever
      // 0c: dup
      // 0d: invokespecial android/media/MediaMetadataRetriever.<init> ()V
      // 10: astore 4
      // 12: aload 1
      // 13: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 16: ifeq 26
      // 19: aload 4
      // 1b: aload 0
      // 1c: aload 1
      // 1d: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 20: invokevirtual android/media/MediaMetadataRetriever.setDataSource (Landroid/content/Context;Landroid/net/Uri;)V
      // 23: goto 2c
      // 26: aload 4
      // 28: aload 1
      // 29: invokevirtual android/media/MediaMetadataRetriever.setDataSource (Ljava/lang/String;)V
      // 2c: aload 4
      // 2e: bipush 24
      // 30: invokevirtual android/media/MediaMetadataRetriever.extractMetadata (I)Ljava/lang/String;
      // 33: astore 0
      // 34: ldc_w "90"
      // 37: aload 0
      // 38: invokestatic android/text/TextUtils.equals (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z
      // 3b: ifne 64
      // 3e: ldc_w "270"
      // 41: aload 0
      // 42: invokestatic android/text/TextUtils.equals (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z
      // 45: ifeq 4b
      // 48: goto 64
      // 4b: aload 4
      // 4d: bipush 18
      // 4f: invokevirtual android/media/MediaMetadataRetriever.extractMetadata (I)Ljava/lang/String;
      // 52: invokestatic com/luck/picture/lib/utils/ValueOf.toInt (Ljava/lang/Object;)I
      // 55: istore 3
      // 56: aload 4
      // 58: bipush 19
      // 5a: invokevirtual android/media/MediaMetadataRetriever.extractMetadata (I)Ljava/lang/String;
      // 5d: invokestatic com/luck/picture/lib/utils/ValueOf.toInt (Ljava/lang/Object;)I
      // 60: istore 2
      // 61: goto 7a
      // 64: aload 4
      // 66: bipush 18
      // 68: invokevirtual android/media/MediaMetadataRetriever.extractMetadata (I)Ljava/lang/String;
      // 6b: invokestatic com/luck/picture/lib/utils/ValueOf.toInt (Ljava/lang/Object;)I
      // 6e: istore 2
      // 6f: aload 4
      // 71: bipush 19
      // 73: invokevirtual android/media/MediaMetadataRetriever.extractMetadata (I)Ljava/lang/String;
      // 76: invokestatic com/luck/picture/lib/utils/ValueOf.toInt (Ljava/lang/Object;)I
      // 79: istore 3
      // 7a: aload 5
      // 7c: iload 3
      // 7d: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setWidth (I)V
      // 80: aload 5
      // 82: iload 2
      // 83: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setHeight (I)V
      // 86: aload 5
      // 88: aload 0
      // 89: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setOrientation (Ljava/lang/String;)V
      // 8c: aload 5
      // 8e: aload 4
      // 90: bipush 9
      // 92: invokevirtual android/media/MediaMetadataRetriever.extractMetadata (I)Ljava/lang/String;
      // 95: invokestatic com/luck/picture/lib/utils/ValueOf.toLong (Ljava/lang/Object;)J
      // 98: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setDuration (J)V
      // 9b: goto a7
      // 9e: astore 0
      // 9f: goto af
      // a2: astore 0
      // a3: aload 0
      // a4: invokevirtual java/lang/Exception.printStackTrace ()V
      // a7: aload 4
      // a9: invokevirtual android/media/MediaMetadataRetriever.release ()V
      // ac: aload 5
      // ae: areturn
      // af: aload 4
      // b1: invokevirtual android/media/MediaMetadataRetriever.release ()V
      // b4: aload 0
      // b5: athrow
   }

   public static MediaExtraInfo getVideoThumbnail(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new com/luck/picture/lib/entity/MediaExtraInfo
      // 003: dup
      // 004: invokespecial com/luck/picture/lib/entity/MediaExtraInfo.<init> ()V
      // 007: astore 6
      // 009: aconst_null
      // 00a: astore 3
      // 00b: aconst_null
      // 00c: astore 4
      // 00e: aconst_null
      // 00f: astore 2
      // 010: new android/media/MediaMetadataRetriever
      // 013: astore 5
      // 015: aload 5
      // 017: invokespecial android/media/MediaMetadataRetriever.<init> ()V
      // 01a: aload 1
      // 01b: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
      // 01e: ifeq 02e
      // 021: aload 5
      // 023: aload 0
      // 024: aload 1
      // 025: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
      // 028: invokevirtual android/media/MediaMetadataRetriever.setDataSource (Landroid/content/Context;Landroid/net/Uri;)V
      // 02b: goto 034
      // 02e: aload 5
      // 030: aload 1
      // 031: invokevirtual android/media/MediaMetadataRetriever.setDataSource (Ljava/lang/String;)V
      // 034: aload 5
      // 036: invokevirtual android/media/MediaMetadataRetriever.getFrameAtTime ()Landroid/graphics/Bitmap;
      // 039: astore 1
      // 03a: aload 1
      // 03b: ifnull 113
      // 03e: aload 1
      // 03f: invokevirtual android/graphics/Bitmap.isRecycled ()Z
      // 042: ifne 113
      // 045: new java/io/ByteArrayOutputStream
      // 048: astore 2
      // 049: aload 2
      // 04a: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 04d: aload 1
      // 04e: getstatic android/graphics/Bitmap$CompressFormat.JPEG Landroid/graphics/Bitmap$CompressFormat;
      // 051: bipush 50
      // 053: aload 2
      // 054: invokevirtual android/graphics/Bitmap.compress (Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z
      // 057: pop
      // 058: aload 0
      // 059: invokestatic com/luck/picture/lib/utils/PictureFileUtils.getVideoThumbnailDir (Landroid/content/Context;)Ljava/lang/String;
      // 05c: astore 4
      // 05e: new java/io/File
      // 061: astore 3
      // 062: new java/lang/StringBuilder
      // 065: astore 0
      // 066: aload 0
      // 067: invokespecial java/lang/StringBuilder.<init> ()V
      // 06a: aload 0
      // 06b: ldc_w "vid_"
      // 06e: invokestatic com/luck/picture/lib/utils/DateUtils.getCreateFileName (Ljava/lang/String;)Ljava/lang/String;
      // 071: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 074: pop
      // 075: aload 0
      // 076: ldc_w "_thumb.jpg"
      // 079: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07c: pop
      // 07d: aload 3
      // 07e: aload 4
      // 080: aload 0
      // 081: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 084: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 087: new java/io/FileOutputStream
      // 08a: astore 0
      // 08b: aload 0
      // 08c: aload 3
      // 08d: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 090: aload 0
      // 091: aload 2
      // 092: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 095: invokevirtual java/io/FileOutputStream.write ([B)V
      // 098: aload 0
      // 099: invokevirtual java/io/FileOutputStream.flush ()V
      // 09c: aload 6
      // 09e: aload 3
      // 09f: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 0a2: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setVideoThumbnail (Ljava/lang/String;)V
      // 0a5: aload 6
      // 0a7: aload 1
      // 0a8: invokevirtual android/graphics/Bitmap.getWidth ()I
      // 0ab: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setWidth (I)V
      // 0ae: aload 6
      // 0b0: aload 1
      // 0b1: invokevirtual android/graphics/Bitmap.getHeight ()I
      // 0b4: invokevirtual com/luck/picture/lib/entity/MediaExtraInfo.setHeight (I)V
      // 0b7: goto 115
      // 0ba: astore 4
      // 0bc: aload 2
      // 0bd: astore 3
      // 0be: aload 0
      // 0bf: astore 2
      // 0c0: aload 1
      // 0c1: astore 0
      // 0c2: aload 4
      // 0c4: astore 1
      // 0c5: goto 164
      // 0c8: astore 5
      // 0ca: aload 0
      // 0cb: astore 4
      // 0cd: aload 1
      // 0ce: astore 0
      // 0cf: aload 2
      // 0d0: astore 3
      // 0d1: aload 5
      // 0d3: astore 2
      // 0d4: aload 4
      // 0d6: astore 1
      // 0d7: goto 13f
      // 0da: astore 4
      // 0dc: aload 1
      // 0dd: astore 0
      // 0de: aconst_null
      // 0df: astore 5
      // 0e1: aload 2
      // 0e2: astore 3
      // 0e3: aload 4
      // 0e5: astore 1
      // 0e6: aload 5
      // 0e8: astore 2
      // 0e9: goto 164
      // 0ec: astore 4
      // 0ee: aload 1
      // 0ef: astore 0
      // 0f0: aconst_null
      // 0f1: astore 1
      // 0f2: aload 2
      // 0f3: astore 3
      // 0f4: aload 4
      // 0f6: astore 2
      // 0f7: goto 13f
      // 0fa: astore 2
      // 0fb: aload 1
      // 0fc: astore 0
      // 0fd: aconst_null
      // 0fe: astore 5
      // 100: aload 4
      // 102: astore 3
      // 103: aload 2
      // 104: astore 1
      // 105: aload 5
      // 107: astore 2
      // 108: goto 164
      // 10b: astore 2
      // 10c: aload 1
      // 10d: astore 0
      // 10e: aconst_null
      // 10f: astore 1
      // 110: goto 13f
      // 113: aconst_null
      // 114: astore 0
      // 115: aload 2
      // 116: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 119: aload 0
      // 11a: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 11d: aload 1
      // 11e: ifnull 15a
      // 121: aload 1
      // 122: invokevirtual android/graphics/Bitmap.isRecycled ()Z
      // 125: ifne 15a
      // 128: aload 1
      // 129: invokevirtual android/graphics/Bitmap.recycle ()V
      // 12c: goto 15a
      // 12f: astore 1
      // 130: aconst_null
      // 131: astore 2
      // 132: aconst_null
      // 133: astore 0
      // 134: aload 4
      // 136: astore 3
      // 137: goto 164
      // 13a: astore 2
      // 13b: aconst_null
      // 13c: astore 1
      // 13d: aconst_null
      // 13e: astore 0
      // 13f: aload 2
      // 140: invokevirtual java/io/IOException.printStackTrace ()V
      // 143: aload 3
      // 144: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 147: aload 1
      // 148: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 14b: aload 0
      // 14c: ifnull 15a
      // 14f: aload 0
      // 150: invokevirtual android/graphics/Bitmap.isRecycled ()Z
      // 153: ifne 15a
      // 156: aload 0
      // 157: invokevirtual android/graphics/Bitmap.recycle ()V
      // 15a: aload 6
      // 15c: areturn
      // 15d: astore 4
      // 15f: aload 1
      // 160: astore 2
      // 161: aload 4
      // 163: astore 1
      // 164: aload 3
      // 165: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 168: aload 2
      // 169: invokestatic com/luck/picture/lib/utils/PictureFileUtils.close (Ljava/io/Closeable;)V
      // 16c: aload 0
      // 16d: ifnull 17b
      // 170: aload 0
      // 171: invokevirtual android/graphics/Bitmap.isRecycled ()Z
      // 174: ifne 17b
      // 177: aload 0
      // 178: invokevirtual android/graphics/Bitmap.recycle ()V
      // 17b: aload 1
      // 17c: athrow
   }

   public static boolean isLongImage(int var0, int var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var0 > 0) {
         if (var1 <= 0) {
            var2 = var3;
         } else {
            var2 = var3;
            if (var1 > var0 * 3) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public static void removeMedia(Context var0, int var1) {
      try {
         var0.getApplicationContext().getContentResolver().delete(Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{Long.toString((long)var1)});
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }
}
