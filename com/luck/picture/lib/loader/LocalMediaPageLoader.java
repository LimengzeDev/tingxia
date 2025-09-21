package com.luck.picture.lib.loader;

import android.database.Cursor;
import android.text.TextUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.entity.MediaData;
import com.luck.picture.lib.interfaces.OnQueryAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryAllAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.utils.MediaUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.ValueOf;
import java.util.ArrayList;
import java.util.List;

public final class LocalMediaPageLoader extends IBridgeMediaLoader {
   private static String getFirstCoverMimeType(Cursor var0) {
      return var0.getString(var0.getColumnIndexOrThrow("mime_type"));
   }

   private static String getFirstUri(Cursor var0) {
      return MediaUtils.getRealPathUri(var0.getLong(var0.getColumnIndexOrThrow("_id")), var0.getString(var0.getColumnIndexOrThrow("mime_type")));
   }

   private static String getFirstUrl(Cursor var0) {
      return var0.getString(var0.getColumnIndexOrThrow("_data"));
   }

   private String getPageSelection(long var1) {
      String var6 = this.getDurationCondition();
      String var4 = this.getFileSizeCondition();
      String var5 = this.getQueryMimeCondition();
      int var3 = this.getConfig().chooseMode;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               return var3 != 3 ? null : getPageSelectionArgsForAudioMediaCondition(var1, var5, var6, var4);
            } else {
               return getPageSelectionArgsForVideoMediaCondition(var1, var5, var6, var4);
            }
         } else {
            return getPageSelectionArgsForImageMediaCondition(var1, var5, var4);
         }
      } else {
         return getPageSelectionArgsForAllMediaCondition(var1, var5, var6, var4);
      }
   }

   private String[] getPageSelectionArgs(long var1) {
      int var3 = this.getConfig().chooseMode;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               return var3 != 3 ? null : getSelectionArgsForPageSingleMediaType(2, var1);
            } else {
               return getSelectionArgsForPageSingleMediaType(3, var1);
            }
         } else {
            return getSelectionArgsForPageSingleMediaType(1, var1);
         }
      } else {
         return var1 == -1L ? new String[]{String.valueOf(1), String.valueOf(3)} : new String[]{String.valueOf(1), String.valueOf(3), ValueOf.toString(var1)};
      }
   }

   private static String getPageSelectionArgsForAllMediaCondition(long var0, String var2, String var3, String var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append("(");
      var5.append("media_type");
      var5.append("=?");
      var5.append(var2);
      var5.append(" OR ");
      var5.append("media_type");
      var5.append("=? AND ");
      var5.append(var3);
      var5.append(") AND ");
      if (var0 == -1L) {
         var5.append(var4);
         return var5.toString();
      } else {
         var5.append("bucket_id");
         var5.append("=? AND ");
         var5.append(var4);
         return var5.toString();
      }
   }

   private static String getPageSelectionArgsForAudioMediaCondition(long var0, String var2, String var3, String var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append("(");
      var5.append("media_type");
      var5.append("=?");
      var5.append(var2);
      var5.append(" AND ");
      var5.append(var3);
      var5.append(") AND ");
      if (var0 == -1L) {
         var5.append(var4);
         return var5.toString();
      } else {
         var5.append("bucket_id");
         var5.append("=? AND ");
         var5.append(var4);
         return var5.toString();
      }
   }

   private static String getPageSelectionArgsForImageMediaCondition(long var0, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("(");
      var4.append("media_type");
      var4.append("=?");
      if (var0 == -1L) {
         var4.append(var2);
         var4.append(") AND ");
         var4.append(var3);
         return var4.toString();
      } else {
         var4.append(var2);
         var4.append(") AND ");
         var4.append("bucket_id");
         var4.append("=? AND ");
         var4.append(var3);
         return var4.toString();
      }
   }

   private static String getPageSelectionArgsForVideoMediaCondition(long var0, String var2, String var3, String var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append("(");
      var5.append("media_type");
      var5.append("=?");
      var5.append(var2);
      var5.append(" AND ");
      var5.append(var3);
      var5.append(") AND ");
      if (var0 == -1L) {
         var5.append(var4);
         return var5.toString();
      } else {
         var5.append("bucket_id");
         var5.append("=? AND ");
         var5.append(var4);
         return var5.toString();
      }
   }

   private static String getSelectionArgsForAllMediaCondition(String var0, String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("(");
      var3.append("media_type");
      var3.append("=?");
      var3.append(var2);
      var3.append(" OR ");
      var3.append("media_type");
      var3.append("=? AND ");
      var3.append(var0);
      var3.append(") AND ");
      var3.append(var1);
      if (SdkVersionUtils.isQ()) {
         return var3.toString();
      } else {
         var3.append(")");
         var3.append(" GROUP BY (bucket_id");
         return var3.toString();
      }
   }

   private static String getSelectionArgsForAudioMediaCondition(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      if (SdkVersionUtils.isQ()) {
         var2.append("media_type");
         var2.append("=?");
         var2.append(var1);
         var2.append(" AND ");
         var2.append(var0);
         return var2.toString();
      } else {
         var2.append("(");
         var2.append("media_type");
         var2.append("=?");
         var2.append(var1);
         var2.append(") AND ");
         var2.append(var0);
         var2.append(")");
         var2.append(" GROUP BY (bucket_id");
         return var2.toString();
      }
   }

   private static String getSelectionArgsForImageMediaCondition(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      if (SdkVersionUtils.isQ()) {
         var2.append("media_type");
         var2.append("=?");
         var2.append(var1);
         var2.append(" AND ");
         var2.append(var0);
         return var2.toString();
      } else {
         var2.append("(");
         var2.append("media_type");
         var2.append("=?");
         var2.append(var1);
         var2.append(") AND ");
         var2.append(var0);
         var2.append(")");
         var2.append(" GROUP BY (bucket_id");
         return var2.toString();
      }
   }

   private static String[] getSelectionArgsForPageSingleMediaType(int var0, long var1) {
      String[] var3;
      if (var1 == -1L) {
         var3 = new String[]{String.valueOf(var0)};
      } else {
         var3 = new String[]{String.valueOf(var0), ValueOf.toString(var1)};
      }

      return var3;
   }

   private static String getSelectionArgsForVideoMediaCondition(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      if (SdkVersionUtils.isQ()) {
         var2.append("media_type");
         var2.append("=?");
         var2.append(var1);
         var2.append(" AND ");
         var2.append(var0);
         return var2.toString();
      } else {
         var2.append("(");
         var2.append("media_type");
         var2.append("=?");
         var2.append(var1);
         var2.append(") AND ");
         var2.append(var0);
         var2.append(")");
         var2.append(" GROUP BY (bucket_id");
         return var2.toString();
      }
   }

   private void synchronousFirstCover(List<LocalMediaFolder> var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         LocalMediaFolder var4 = (LocalMediaFolder)var1.get(var2);
         if (var4 != null) {
            String var3 = this.getAlbumFirstCover(var4.getBucketId());
            if (!TextUtils.isEmpty(var3)) {
               var4.setFirstImagePath(var3);
            }
         }
      }
   }

   @Override
   public String getAlbumFirstCover(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 4
      // 003: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isR ()Z
      // 006: istore 3
      // 007: iload 3
      // 008: ifeq 04c
      // 00b: aload 0
      // 00c: lload 1
      // 00d: invokespecial com/luck/picture/lib/loader/LocalMediaPageLoader.getPageSelection (J)Ljava/lang/String;
      // 010: aload 0
      // 011: lload 1
      // 012: invokespecial com/luck/picture/lib/loader/LocalMediaPageLoader.getPageSelectionArgs (J)[Ljava/lang/String;
      // 015: bipush 1
      // 016: bipush 0
      // 017: aload 0
      // 018: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getSortOrder ()Ljava/lang/String;
      // 01b: invokestatic com/luck/picture/lib/utils/MediaUtils.createQueryArgsBundle (Ljava/lang/String;[Ljava/lang/String;IILjava/lang/String;)Landroid/os/Bundle;
      // 01e: astore 5
      // 020: aload 0
      // 021: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
      // 024: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 027: getstatic com/luck/picture/lib/loader/LocalMediaPageLoader.QUERY_URI Landroid/net/Uri;
      // 02a: bipush 3
      // 02b: anewarray 114
      // 02e: dup
      // 02f: bipush 0
      // 030: ldc "_id"
      // 032: aastore
      // 033: dup
      // 034: bipush 1
      // 035: ldc "mime_type"
      // 037: aastore
      // 038: dup
      // 039: bipush 2
      // 03a: ldc "_data"
      // 03c: aastore
      // 03d: aload 5
      // 03f: aconst_null
      // 040: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Landroid/os/Bundle;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
      // 043: astore 5
      // 045: aload 5
      // 047: astore 4
      // 049: goto 0b1
      // 04c: new java/lang/StringBuilder
      // 04f: astore 5
      // 051: aload 5
      // 053: invokespecial java/lang/StringBuilder.<init> ()V
      // 056: aload 5
      // 058: aload 0
      // 059: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getSortOrder ()Ljava/lang/String;
      // 05c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05f: pop
      // 060: aload 5
      // 062: ldc " limit 1 offset 0"
      // 064: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 067: pop
      // 068: aload 5
      // 06a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 06d: astore 8
      // 06f: aload 0
      // 070: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
      // 073: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 076: astore 7
      // 078: getstatic com/luck/picture/lib/loader/LocalMediaPageLoader.QUERY_URI Landroid/net/Uri;
      // 07b: astore 9
      // 07d: aload 0
      // 07e: lload 1
      // 07f: invokespecial com/luck/picture/lib/loader/LocalMediaPageLoader.getPageSelection (J)Ljava/lang/String;
      // 082: astore 5
      // 084: aload 0
      // 085: lload 1
      // 086: invokespecial com/luck/picture/lib/loader/LocalMediaPageLoader.getPageSelectionArgs (J)[Ljava/lang/String;
      // 089: astore 6
      // 08b: aload 7
      // 08d: aload 9
      // 08f: bipush 3
      // 090: anewarray 114
      // 093: dup
      // 094: bipush 0
      // 095: ldc "_id"
      // 097: aastore
      // 098: dup
      // 099: bipush 1
      // 09a: ldc "mime_type"
      // 09c: aastore
      // 09d: dup
      // 09e: bipush 2
      // 09f: ldc "_data"
      // 0a1: aastore
      // 0a2: aload 5
      // 0a4: aload 6
      // 0a6: aload 8
      // 0a8: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 0ab: astore 5
      // 0ad: aload 5
      // 0af: astore 4
      // 0b1: aload 4
      // 0b3: ifnull 14b
      // 0b6: aload 4
      // 0b8: invokeinterface android/database/Cursor.getCount ()I 1
      // 0bd: ifle 14b
      // 0c0: aload 4
      // 0c2: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 0c7: ifeq 129
      // 0ca: aload 4
      // 0cc: aload 4
      // 0ce: ldc "_id"
      // 0d0: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 0d5: invokeinterface android/database/Cursor.getLong (I)J 2
      // 0da: lstore 1
      // 0db: aload 4
      // 0dd: aload 4
      // 0df: ldc "mime_type"
      // 0e1: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 0e6: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0eb: astore 5
      // 0ed: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isQ ()Z
      // 0f0: ifeq 0fe
      // 0f3: lload 1
      // 0f4: aload 5
      // 0f6: invokestatic com/luck/picture/lib/utils/MediaUtils.getRealPathUri (JLjava/lang/String;)Ljava/lang/String;
      // 0f9: astore 5
      // 0fb: goto 110
      // 0fe: aload 4
      // 100: aload 4
      // 102: ldc "_data"
      // 104: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 109: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 10e: astore 5
      // 110: aload 4
      // 112: ifnull 126
      // 115: aload 4
      // 117: invokeinterface android/database/Cursor.isClosed ()Z 1
      // 11c: ifne 126
      // 11f: aload 4
      // 121: invokeinterface android/database/Cursor.close ()V 1
      // 126: aload 5
      // 128: areturn
      // 129: aload 4
      // 12b: ifnull 13f
      // 12e: aload 4
      // 130: invokeinterface android/database/Cursor.isClosed ()Z 1
      // 135: ifne 13f
      // 138: aload 4
      // 13a: invokeinterface android/database/Cursor.close ()V 1
      // 13f: aconst_null
      // 140: areturn
      // 141: astore 5
      // 143: goto 18d
      // 146: astore 5
      // 148: goto 16e
      // 14b: aload 4
      // 14d: ifnull 189
      // 150: aload 4
      // 152: invokeinterface android/database/Cursor.isClosed ()Z 1
      // 157: ifne 189
      // 15a: aload 4
      // 15c: invokeinterface android/database/Cursor.close ()V 1
      // 161: goto 189
      // 164: astore 5
      // 166: goto 18d
      // 169: astore 5
      // 16b: aconst_null
      // 16c: astore 4
      // 16e: aload 5
      // 170: invokevirtual java/lang/Exception.printStackTrace ()V
      // 173: aload 4
      // 175: ifnull 189
      // 178: aload 4
      // 17a: invokeinterface android/database/Cursor.isClosed ()Z 1
      // 17f: ifne 189
      // 182: aload 4
      // 184: invokeinterface android/database/Cursor.close ()V 1
      // 189: aconst_null
      // 18a: areturn
      // 18b: astore 5
      // 18d: aload 4
      // 18f: ifnull 1a3
      // 192: aload 4
      // 194: invokeinterface android/database/Cursor.isClosed ()Z 1
      // 199: ifne 1a3
      // 19c: aload 4
      // 19e: invokeinterface android/database/Cursor.close ()V 1
      // 1a3: aload 5
      // 1a5: athrow
   }

   @Override
   protected String getSelection() {
      String var4 = this.getDurationCondition();
      String var3 = this.getFileSizeCondition();
      String var2 = this.getQueryMimeCondition();
      int var1 = this.getConfig().chooseMode;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 3 ? null : getSelectionArgsForAudioMediaCondition(var4, var2);
            } else {
               return getSelectionArgsForVideoMediaCondition(var4, var2);
            }
         } else {
            return getSelectionArgsForImageMediaCondition(var3, var2);
         }
      } else {
         return getSelectionArgsForAllMediaCondition(var4, var3, var2);
      }
   }

   @Override
   protected String[] getSelectionArgs() {
      int var1 = this.getConfig().chooseMode;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 3 ? null : new String[]{String.valueOf(2)};
            } else {
               return new String[]{String.valueOf(3)};
            }
         } else {
            return new String[]{String.valueOf(1)};
         }
      } else {
         return new String[]{String.valueOf(1), String.valueOf(3)};
      }
   }

   @Override
   protected String getSortOrder() {
      String var1;
      if (TextUtils.isEmpty(this.getConfig().sortOrder)) {
         var1 = "date_modified DESC";
      } else {
         var1 = this.getConfig().sortOrder;
      }

      return var1;
   }

   @Override
   public void loadAllAlbum(OnQueryAllAlbumListener<LocalMediaFolder> var1) {
      PictureThreadUtils.executeByIo(
         new PictureThreadUtils.SimpleTask<List<LocalMediaFolder>>(this, var1) {
            final LocalMediaPageLoader this$0;
            final OnQueryAllAlbumListener val$query;

            {
               this.this$0 = var1;
               this.val$query = var2;
            }

            public List<LocalMediaFolder> doInBackground() {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
               //
               // Bytecode:
               // 000: aload 0
               // 001: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 004: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
               // 007: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
               // 00a: astore 11
               // 00c: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.QUERY_URI Landroid/net/Uri;
               // 00f: astore 12
               // 011: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isQ ()Z
               // 014: ifeq 01f
               // 017: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 01a: astore 10
               // 01c: goto 024
               // 01f: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.ALL_PROJECTION [Ljava/lang/String;
               // 022: astore 10
               // 024: aload 11
               // 026: aload 12
               // 028: aload 10
               // 02a: aload 0
               // 02b: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 02e: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getSelection ()Ljava/lang/String;
               // 031: aload 0
               // 032: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 035: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getSelectionArgs ()[Ljava/lang/String;
               // 038: aload 0
               // 039: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 03c: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getSortOrder ()Ljava/lang/String;
               // 03f: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
               // 042: astore 12
               // 044: aload 12
               // 046: ifnull 52c
               // 049: aload 12
               // 04b: invokeinterface android/database/Cursor.getCount ()I 1
               // 050: istore 1
               // 051: new java/util/ArrayList
               // 054: astore 13
               // 056: aload 13
               // 058: invokespecial java/util/ArrayList.<init> ()V
               // 05b: iload 1
               // 05c: ifle 52c
               // 05f: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isQ ()Z
               // 062: istore 3
               // 063: iload 3
               // 064: ifeq 227
               // 067: new java/util/HashMap
               // 06a: astore 11
               // 06c: aload 11
               // 06e: invokespecial java/util/HashMap.<init> ()V
               // 071: aload 12
               // 073: invokeinterface android/database/Cursor.moveToNext ()Z 1
               // 078: istore 3
               // 079: iload 3
               // 07a: ifeq 0f4
               // 07d: aload 12
               // 07f: aload 12
               // 081: ldc "_data"
               // 083: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 088: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 08d: astore 10
               // 08f: getstatic com/luck/picture/lib/config/PictureSelectionConfig.onQueryFilterListener Lcom/luck/picture/lib/interfaces/OnQueryFilterListener;
               // 092: ifnull 0a5
               // 095: getstatic com/luck/picture/lib/config/PictureSelectionConfig.onQueryFilterListener Lcom/luck/picture/lib/interfaces/OnQueryFilterListener;
               // 098: aload 10
               // 09a: invokeinterface com/luck/picture/lib/interfaces/OnQueryFilterListener.onFilter (Ljava/lang/String;)Z 2
               // 09f: ifeq 0a5
               // 0a2: goto 071
               // 0a5: aload 12
               // 0a7: aload 12
               // 0a9: ldc "bucket_id"
               // 0ab: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 0b0: invokeinterface android/database/Cursor.getLong (I)J 2
               // 0b5: lstore 4
               // 0b7: aload 11
               // 0b9: lload 4
               // 0bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 0be: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
               // 0c3: checkcast java/lang/Long
               // 0c6: astore 10
               // 0c8: aload 10
               // 0ca: ifnonnull 0d6
               // 0cd: lconst_1
               // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 0d1: astore 10
               // 0d3: goto 0e2
               // 0d6: aload 10
               // 0d8: invokevirtual java/lang/Long.longValue ()J
               // 0db: lconst_1
               // 0dc: ladd
               // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 0e0: astore 10
               // 0e2: aload 11
               // 0e4: lload 4
               // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 0e9: aload 10
               // 0eb: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
               // 0f0: pop
               // 0f1: goto 071
               // 0f4: aload 12
               // 0f6: invokeinterface android/database/Cursor.moveToFirst ()Z 1
               // 0fb: ifeq 222
               // 0fe: new java/util/HashSet
               // 101: astore 14
               // 103: aload 14
               // 105: invokespecial java/util/HashSet.<init> ()V
               // 108: bipush 0
               // 109: istore 1
               // 10a: aload 11
               // 10c: astore 10
               // 10e: aload 12
               // 110: aload 12
               // 112: ldc "_data"
               // 114: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 119: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 11e: astore 11
               // 120: getstatic com/luck/picture/lib/config/PictureSelectionConfig.onQueryFilterListener Lcom/luck/picture/lib/interfaces/OnQueryFilterListener;
               // 123: astore 15
               // 125: aload 15
               // 127: ifnull 13c
               // 12a: getstatic com/luck/picture/lib/config/PictureSelectionConfig.onQueryFilterListener Lcom/luck/picture/lib/interfaces/OnQueryFilterListener;
               // 12d: aload 11
               // 12f: invokeinterface com/luck/picture/lib/interfaces/OnQueryFilterListener.onFilter (Ljava/lang/String;)Z 2
               // 134: istore 3
               // 135: iload 3
               // 136: ifeq 13c
               // 139: goto 1a4
               // 13c: aload 12
               // 13e: aload 12
               // 140: ldc "bucket_id"
               // 142: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 147: invokeinterface android/database/Cursor.getLong (I)J 2
               // 14c: lstore 8
               // 14e: aload 14
               // 150: lload 8
               // 152: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 155: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
               // 15a: ifeq 160
               // 15d: goto 1a4
               // 160: new com/luck/picture/lib/entity/LocalMediaFolder
               // 163: astore 16
               // 165: aload 16
               // 167: invokespecial com/luck/picture/lib/entity/LocalMediaFolder.<init> ()V
               // 16a: aload 16
               // 16c: lload 8
               // 16e: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setBucketId (J)V
               // 171: aload 12
               // 173: aload 12
               // 175: ldc "bucket_display_name"
               // 177: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 17c: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 181: astore 11
               // 183: aload 12
               // 185: aload 12
               // 187: ldc "mime_type"
               // 189: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 18e: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 193: astore 15
               // 195: aload 10
               // 197: lload 8
               // 199: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 19c: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
               // 1a1: ifne 1a7
               // 1a4: goto 212
               // 1a7: aload 10
               // 1a9: lload 8
               // 1ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 1ae: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
               // 1b3: checkcast java/lang/Long
               // 1b6: invokevirtual java/lang/Long.longValue ()J
               // 1b9: lstore 6
               // 1bb: aload 12
               // 1bd: aload 12
               // 1bf: ldc "_id"
               // 1c1: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 1c6: invokeinterface android/database/Cursor.getLong (I)J 2
               // 1cb: lstore 4
               // 1cd: aload 16
               // 1cf: aload 11
               // 1d1: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderName (Ljava/lang/String;)V
               // 1d4: aload 16
               // 1d6: lload 6
               // 1d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 1db: invokestatic com/luck/picture/lib/utils/ValueOf.toInt (Ljava/lang/Object;)I
               // 1de: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderTotalNum (I)V
               // 1e1: aload 16
               // 1e3: lload 4
               // 1e5: aload 15
               // 1e7: invokestatic com/luck/picture/lib/utils/MediaUtils.getRealPathUri (JLjava/lang/String;)Ljava/lang/String;
               // 1ea: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstImagePath (Ljava/lang/String;)V
               // 1ed: aload 16
               // 1ef: aload 15
               // 1f1: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstMimeType (Ljava/lang/String;)V
               // 1f4: aload 13
               // 1f6: aload 16
               // 1f8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
               // 1fd: pop
               // 1fe: aload 14
               // 200: lload 8
               // 202: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
               // 205: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
               // 20a: pop
               // 20b: iload 1
               // 20c: i2l
               // 20d: lload 6
               // 20f: ladd
               // 210: l2i
               // 211: istore 1
               // 212: aload 12
               // 214: invokeinterface android/database/Cursor.moveToNext ()Z 1
               // 219: ifne 21f
               // 21c: goto 2ca
               // 21f: goto 10e
               // 222: bipush 0
               // 223: istore 1
               // 224: goto 2ca
               // 227: aload 12
               // 229: invokeinterface android/database/Cursor.moveToFirst ()Z 1
               // 22e: pop
               // 22f: bipush 0
               // 230: istore 1
               // 231: new com/luck/picture/lib/entity/LocalMediaFolder
               // 234: astore 14
               // 236: aload 14
               // 238: invokespecial com/luck/picture/lib/entity/LocalMediaFolder.<init> ()V
               // 23b: aload 12
               // 23d: aload 12
               // 23f: ldc "bucket_id"
               // 241: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 246: invokeinterface android/database/Cursor.getLong (I)J 2
               // 24b: lstore 4
               // 24d: aload 12
               // 24f: aload 12
               // 251: ldc "bucket_display_name"
               // 253: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 258: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 25d: astore 10
               // 25f: aload 12
               // 261: aload 12
               // 263: ldc "mime_type"
               // 265: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 26a: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 26f: astore 11
               // 271: aload 12
               // 273: aload 12
               // 275: ldc "count"
               // 277: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 27c: invokeinterface android/database/Cursor.getInt (I)I 2
               // 281: istore 2
               // 282: aload 14
               // 284: lload 4
               // 286: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setBucketId (J)V
               // 289: aload 14
               // 28b: aload 12
               // 28d: aload 12
               // 28f: ldc "_data"
               // 291: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 296: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 29b: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstImagePath (Ljava/lang/String;)V
               // 29e: aload 14
               // 2a0: aload 10
               // 2a2: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderName (Ljava/lang/String;)V
               // 2a5: aload 14
               // 2a7: aload 11
               // 2a9: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstMimeType (Ljava/lang/String;)V
               // 2ac: aload 14
               // 2ae: iload 2
               // 2af: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderTotalNum (I)V
               // 2b2: aload 13
               // 2b4: aload 14
               // 2b6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
               // 2bb: pop
               // 2bc: iload 1
               // 2bd: iload 2
               // 2be: iadd
               // 2bf: istore 1
               // 2c0: aload 12
               // 2c2: invokeinterface android/database/Cursor.moveToNext ()Z 1
               // 2c7: ifne 4ba
               // 2ca: new com/luck/picture/lib/entity/LocalMediaFolder
               // 2cd: dup
               // 2ce: invokespecial com/luck/picture/lib/entity/LocalMediaFolder.<init> ()V
               // 2d1: astore 11
               // 2d3: aload 0
               // 2d4: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 2d7: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
               // 2da: aload 0
               // 2db: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 2de: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 2e1: getfield com/luck/picture/lib/config/PictureSelectionConfig.sandboxDir Ljava/lang/String;
               // 2e4: invokestatic com/luck/picture/lib/loader/SandboxFileLoader.loadInAppSandboxFolderFile (Landroid/content/Context;Ljava/lang/String;)Lcom/luck/picture/lib/entity/LocalMediaFolder;
               // 2e7: astore 14
               // 2e9: aload 14
               // 2eb: ifnull 3cd
               // 2ee: aload 13
               // 2f0: aload 14
               // 2f2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
               // 2f7: pop
               // 2f8: aload 14
               // 2fa: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFirstImagePath ()Ljava/lang/String;
               // 2fd: astore 10
               // 2ff: new java/io/File
               // 302: astore 15
               // 304: aload 15
               // 306: aload 10
               // 308: invokespecial java/io/File.<init> (Ljava/lang/String;)V
               // 30b: aload 15
               // 30d: invokevirtual java/io/File.lastModified ()J
               // 310: lstore 6
               // 312: iload 1
               // 313: aload 14
               // 315: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFolderTotalNum ()I
               // 318: iadd
               // 319: istore 1
               // 31a: new java/util/ArrayList
               // 31d: astore 10
               // 31f: aload 10
               // 321: invokespecial java/util/ArrayList.<init> ()V
               // 324: aload 11
               // 326: aload 10
               // 328: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setData (Ljava/util/ArrayList;)V
               // 32b: iload 1
               // 32c: istore 2
               // 32d: aload 12
               // 32f: invokeinterface android/database/Cursor.moveToFirst ()Z 1
               // 334: ifeq 403
               // 337: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isQ ()Z
               // 33a: ifeq 347
               // 33d: aload 12
               // 33f: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$200 (Landroid/database/Cursor;)Ljava/lang/String;
               // 342: astore 10
               // 344: goto 34e
               // 347: aload 12
               // 349: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$300 (Landroid/database/Cursor;)Ljava/lang/String;
               // 34c: astore 10
               // 34e: aload 11
               // 350: aload 10
               // 352: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstImagePath (Ljava/lang/String;)V
               // 355: aload 11
               // 357: aload 12
               // 359: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$400 (Landroid/database/Cursor;)Ljava/lang/String;
               // 35c: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstMimeType (Ljava/lang/String;)V
               // 35f: aload 11
               // 361: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFirstImagePath ()Ljava/lang/String;
               // 364: invokestatic com/luck/picture/lib/config/PictureMimeType.isContent (Ljava/lang/String;)Z
               // 367: ifeq 394
               // 36a: aload 0
               // 36b: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 36e: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
               // 371: aload 11
               // 373: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFirstImagePath ()Ljava/lang/String;
               // 376: invokestatic android/net/Uri.parse (Ljava/lang/String;)Landroid/net/Uri;
               // 379: invokestatic com/luck/picture/lib/utils/PictureFileUtils.getPath (Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;
               // 37c: astore 15
               // 37e: new java/io/File
               // 381: astore 10
               // 383: aload 10
               // 385: aload 15
               // 387: invokespecial java/io/File.<init> (Ljava/lang/String;)V
               // 38a: aload 10
               // 38c: invokevirtual java/io/File.lastModified ()J
               // 38f: lstore 4
               // 391: goto 3aa
               // 394: new java/io/File
               // 397: astore 10
               // 399: aload 10
               // 39b: aload 11
               // 39d: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFirstImagePath ()Ljava/lang/String;
               // 3a0: invokespecial java/io/File.<init> (Ljava/lang/String;)V
               // 3a3: aload 10
               // 3a5: invokevirtual java/io/File.lastModified ()J
               // 3a8: lstore 4
               // 3aa: iload 1
               // 3ab: istore 2
               // 3ac: lload 6
               // 3ae: lload 4
               // 3b0: lcmp
               // 3b1: ifle 403
               // 3b4: aload 11
               // 3b6: aload 14
               // 3b8: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFirstImagePath ()Ljava/lang/String;
               // 3bb: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstImagePath (Ljava/lang/String;)V
               // 3be: aload 11
               // 3c0: aload 14
               // 3c2: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFirstMimeType ()Ljava/lang/String;
               // 3c5: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstMimeType (Ljava/lang/String;)V
               // 3c8: iload 1
               // 3c9: istore 2
               // 3ca: goto 403
               // 3cd: iload 1
               // 3ce: istore 2
               // 3cf: aload 12
               // 3d1: invokeinterface android/database/Cursor.moveToFirst ()Z 1
               // 3d6: ifeq 403
               // 3d9: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isQ ()Z
               // 3dc: ifeq 3e9
               // 3df: aload 12
               // 3e1: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$200 (Landroid/database/Cursor;)Ljava/lang/String;
               // 3e4: astore 10
               // 3e6: goto 3f0
               // 3e9: aload 12
               // 3eb: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$300 (Landroid/database/Cursor;)Ljava/lang/String;
               // 3ee: astore 10
               // 3f0: aload 11
               // 3f2: aload 10
               // 3f4: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstImagePath (Ljava/lang/String;)V
               // 3f7: aload 11
               // 3f9: aload 12
               // 3fb: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$400 (Landroid/database/Cursor;)Ljava/lang/String;
               // 3fe: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstMimeType (Ljava/lang/String;)V
               // 401: iload 1
               // 402: istore 2
               // 403: aload 13
               // 405: invokestatic com/luck/picture/lib/utils/SortUtils.sortFolder (Ljava/util/List;)V
               // 408: aload 11
               // 40a: iload 2
               // 40b: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderTotalNum (I)V
               // 40e: aload 11
               // 410: ldc2_w -1
               // 413: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setBucketId (J)V
               // 416: aload 0
               // 417: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 41a: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 41d: getfield com/luck/picture/lib/config/PictureSelectionConfig.defaultAlbumName Ljava/lang/String;
               // 420: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
               // 423: ifeq 45e
               // 426: aload 0
               // 427: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 42a: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 42d: getfield com/luck/picture/lib/config/PictureSelectionConfig.chooseMode I
               // 430: invokestatic com/luck/picture/lib/config/SelectMimeType.ofAudio ()I
               // 433: if_icmpne 44e
               // 436: aload 0
               // 437: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 43a: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
               // 43d: astore 10
               // 43f: getstatic com/luck/picture/lib/R$string.ps_all_audio I
               // 442: istore 1
               // 443: aload 10
               // 445: iload 1
               // 446: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
               // 449: astore 10
               // 44b: goto 46a
               // 44e: aload 0
               // 44f: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 452: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
               // 455: astore 10
               // 457: getstatic com/luck/picture/lib/R$string.ps_camera_roll I
               // 45a: istore 1
               // 45b: goto 443
               // 45e: aload 0
               // 45f: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 462: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 465: getfield com/luck/picture/lib/config/PictureSelectionConfig.defaultAlbumName Ljava/lang/String;
               // 468: astore 10
               // 46a: aload 11
               // 46c: aload 10
               // 46e: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderName (Ljava/lang/String;)V
               // 471: aload 13
               // 473: bipush 0
               // 474: aload 11
               // 476: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
               // 47b: aload 0
               // 47c: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 47f: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 482: getfield com/luck/picture/lib/config/PictureSelectionConfig.isSyncCover Z
               // 485: ifeq 4a1
               // 488: aload 0
               // 489: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 48c: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 48f: getfield com/luck/picture/lib/config/PictureSelectionConfig.chooseMode I
               // 492: invokestatic com/luck/picture/lib/config/SelectMimeType.ofAll ()I
               // 495: if_icmpne 4a1
               // 498: aload 0
               // 499: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$3.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 49c: aload 13
               // 49e: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$500 (Lcom/luck/picture/lib/loader/LocalMediaPageLoader;Ljava/util/List;)V
               // 4a1: aload 12
               // 4a3: ifnull 4b7
               // 4a6: aload 12
               // 4a8: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 4ad: ifne 4b7
               // 4b0: aload 12
               // 4b2: invokeinterface android/database/Cursor.close ()V 1
               // 4b7: aload 13
               // 4b9: areturn
               // 4ba: goto 231
               // 4bd: astore 10
               // 4bf: goto 513
               // 4c2: astore 10
               // 4c4: goto 4ce
               // 4c7: astore 10
               // 4c9: goto 513
               // 4cc: astore 10
               // 4ce: aload 10
               // 4d0: invokevirtual java/lang/Exception.printStackTrace ()V
               // 4d3: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.TAG Ljava/lang/String;
               // 4d6: astore 13
               // 4d8: new java/lang/StringBuilder
               // 4db: astore 11
               // 4dd: aload 11
               // 4df: invokespecial java/lang/StringBuilder.<init> ()V
               // 4e2: aload 11
               // 4e4: ldc_w "loadAllMedia Data Error: "
               // 4e7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 4ea: pop
               // 4eb: aload 11
               // 4ed: aload 10
               // 4ef: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
               // 4f2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 4f5: pop
               // 4f6: aload 13
               // 4f8: aload 11
               // 4fa: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 4fd: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
               // 500: pop
               // 501: aload 12
               // 503: ifnull 542
               // 506: aload 12
               // 508: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 50d: ifne 542
               // 510: goto 53b
               // 513: aload 12
               // 515: ifnull 529
               // 518: aload 12
               // 51a: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 51f: ifne 529
               // 522: aload 12
               // 524: invokeinterface android/database/Cursor.close ()V 1
               // 529: aload 10
               // 52b: athrow
               // 52c: aload 12
               // 52e: ifnull 542
               // 531: aload 12
               // 533: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 538: ifne 542
               // 53b: aload 12
               // 53d: invokeinterface android/database/Cursor.close ()V 1
               // 542: new java/util/ArrayList
               // 545: dup
               // 546: invokespecial java/util/ArrayList.<init> ()V
               // 549: areturn
            }

            public void onSuccess(List<LocalMediaFolder> var1) {
               PictureThreadUtils.cancel(this);
               OnQueryAllAlbumListener var2 = this.val$query;
               if (var2 != null) {
                  var2.onComplete(var1);
               }
            }
         }
      );
   }

   @Override
   public void loadOnlyInAppDirAllMedia(OnQueryAlbumListener<LocalMediaFolder> var1) {
      PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<LocalMediaFolder>(this, var1) {
         final LocalMediaPageLoader this$0;
         final OnQueryAlbumListener val$query;

         {
            this.this$0 = var1;
            this.val$query = var2;
         }

         public LocalMediaFolder doInBackground() {
            return SandboxFileLoader.loadInAppSandboxFolderFile(this.this$0.getContext(), this.this$0.getConfig().sandboxDir);
         }

         public void onSuccess(LocalMediaFolder var1) {
            PictureThreadUtils.cancel(this);
            OnQueryAlbumListener var2 = this.val$query;
            if (var2 != null) {
               var2.onComplete(var1);
            }
         }
      });
   }

   @Override
   public void loadPageMediaData(long var1, int var3, int var4, OnQueryDataResultListener<LocalMedia> var5) {
      PictureThreadUtils.executeByIo(
         new PictureThreadUtils.SimpleTask<MediaData>(this, var1, var4, var3, var5) {
            final LocalMediaPageLoader this$0;
            final long val$bucketId;
            final OnQueryDataResultListener val$listener;
            final int val$page;
            final int val$pageSize;

            {
               this.this$0 = var1;
               this.val$bucketId = var2;
               this.val$pageSize = var4;
               this.val$page = var5;
               this.val$listener = var6;
            }

            public MediaData doInBackground() {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
               //
               // Bytecode:
               // 000: ldc "image/*"
               // 002: astore 29
               // 004: aconst_null
               // 005: astore 28
               // 007: aconst_null
               // 008: astore 30
               // 00a: aload 30
               // 00c: astore 26
               // 00e: aload 28
               // 010: astore 27
               // 012: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isR ()Z
               // 015: ifeq 093
               // 018: aload 30
               // 01a: astore 26
               // 01c: aload 28
               // 01e: astore 27
               // 020: aload 0
               // 021: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 024: aload 0
               // 025: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$bucketId J
               // 028: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$000 (Lcom/luck/picture/lib/loader/LocalMediaPageLoader;J)Ljava/lang/String;
               // 02b: astore 25
               // 02d: aload 30
               // 02f: astore 26
               // 031: aload 28
               // 033: astore 27
               // 035: aload 0
               // 036: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 039: aload 0
               // 03a: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$bucketId J
               // 03d: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$100 (Lcom/luck/picture/lib/loader/LocalMediaPageLoader;J)[Ljava/lang/String;
               // 040: astore 31
               // 042: aload 30
               // 044: astore 26
               // 046: aload 28
               // 048: astore 27
               // 04a: aload 0
               // 04b: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$pageSize I
               // 04e: istore 1
               // 04f: aload 30
               // 051: astore 26
               // 053: aload 28
               // 055: astore 27
               // 057: aload 25
               // 059: aload 31
               // 05b: iload 1
               // 05c: aload 0
               // 05d: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$page I
               // 060: bipush 1
               // 061: isub
               // 062: iload 1
               // 063: imul
               // 064: aload 0
               // 065: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 068: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getSortOrder ()Ljava/lang/String;
               // 06b: invokestatic com/luck/picture/lib/utils/MediaUtils.createQueryArgsBundle (Ljava/lang/String;[Ljava/lang/String;IILjava/lang/String;)Landroid/os/Bundle;
               // 06e: astore 25
               // 070: aload 30
               // 072: astore 26
               // 074: aload 28
               // 076: astore 27
               // 078: aload 0
               // 079: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 07c: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
               // 07f: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
               // 082: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.QUERY_URI Landroid/net/Uri;
               // 085: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 088: aload 25
               // 08a: aconst_null
               // 08b: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Landroid/os/Bundle;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
               // 08e: astore 25
               // 090: goto 178
               // 093: aload 30
               // 095: astore 26
               // 097: aload 28
               // 099: astore 27
               // 09b: aload 0
               // 09c: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$page I
               // 09f: bipush -1
               // 0a0: if_icmpne 0b7
               // 0a3: aload 30
               // 0a5: astore 26
               // 0a7: aload 28
               // 0a9: astore 27
               // 0ab: aload 0
               // 0ac: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 0af: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getSortOrder ()Ljava/lang/String;
               // 0b2: astore 25
               // 0b4: goto 143
               // 0b7: aload 30
               // 0b9: astore 26
               // 0bb: aload 28
               // 0bd: astore 27
               // 0bf: new java/lang/StringBuilder
               // 0c2: astore 25
               // 0c4: aload 30
               // 0c6: astore 26
               // 0c8: aload 28
               // 0ca: astore 27
               // 0cc: aload 25
               // 0ce: invokespecial java/lang/StringBuilder.<init> ()V
               // 0d1: aload 30
               // 0d3: astore 26
               // 0d5: aload 28
               // 0d7: astore 27
               // 0d9: aload 25
               // 0db: aload 0
               // 0dc: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 0df: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getSortOrder ()Ljava/lang/String;
               // 0e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 0e5: pop
               // 0e6: aload 30
               // 0e8: astore 26
               // 0ea: aload 28
               // 0ec: astore 27
               // 0ee: aload 25
               // 0f0: ldc " limit "
               // 0f2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 0f5: pop
               // 0f6: aload 30
               // 0f8: astore 26
               // 0fa: aload 28
               // 0fc: astore 27
               // 0fe: aload 25
               // 100: aload 0
               // 101: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$pageSize I
               // 104: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
               // 107: pop
               // 108: aload 30
               // 10a: astore 26
               // 10c: aload 28
               // 10e: astore 27
               // 110: aload 25
               // 112: ldc " offset "
               // 114: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 117: pop
               // 118: aload 30
               // 11a: astore 26
               // 11c: aload 28
               // 11e: astore 27
               // 120: aload 25
               // 122: aload 0
               // 123: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$page I
               // 126: bipush 1
               // 127: isub
               // 128: aload 0
               // 129: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$pageSize I
               // 12c: imul
               // 12d: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
               // 130: pop
               // 131: aload 30
               // 133: astore 26
               // 135: aload 28
               // 137: astore 27
               // 139: aload 25
               // 13b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 13e: astore 25
               // 140: goto 0b4
               // 143: aload 30
               // 145: astore 26
               // 147: aload 28
               // 149: astore 27
               // 14b: aload 0
               // 14c: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 14f: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
               // 152: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
               // 155: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.QUERY_URI Landroid/net/Uri;
               // 158: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 15b: aload 0
               // 15c: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 15f: aload 0
               // 160: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$bucketId J
               // 163: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$000 (Lcom/luck/picture/lib/loader/LocalMediaPageLoader;J)Ljava/lang/String;
               // 166: aload 0
               // 167: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 16a: aload 0
               // 16b: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$bucketId J
               // 16e: invokestatic com/luck/picture/lib/loader/LocalMediaPageLoader.access$100 (Lcom/luck/picture/lib/loader/LocalMediaPageLoader;J)[Ljava/lang/String;
               // 171: aload 25
               // 173: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
               // 176: astore 25
               // 178: aload 25
               // 17a: ifnull 747
               // 17d: aload 25
               // 17f: astore 26
               // 181: aload 25
               // 183: astore 27
               // 185: new java/util/ArrayList
               // 188: astore 34
               // 18a: aload 25
               // 18c: astore 26
               // 18e: aload 25
               // 190: astore 27
               // 192: aload 34
               // 194: invokespecial java/util/ArrayList.<init> ()V
               // 197: aload 25
               // 199: astore 26
               // 19b: aload 25
               // 19d: astore 27
               // 19f: aload 25
               // 1a1: invokeinterface android/database/Cursor.getCount ()I 1
               // 1a6: ifle 698
               // 1a9: aload 25
               // 1ab: astore 26
               // 1ad: aload 25
               // 1af: astore 27
               // 1b1: aload 25
               // 1b3: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 1b6: bipush 0
               // 1b7: aaload
               // 1b8: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 1bd: istore 7
               // 1bf: aload 25
               // 1c1: astore 26
               // 1c3: aload 25
               // 1c5: astore 27
               // 1c7: aload 25
               // 1c9: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 1cc: bipush 1
               // 1cd: aaload
               // 1ce: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 1d3: istore 4
               // 1d5: aload 25
               // 1d7: astore 26
               // 1d9: aload 25
               // 1db: astore 27
               // 1dd: aload 25
               // 1df: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 1e2: bipush 2
               // 1e3: aaload
               // 1e4: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 1e9: istore 5
               // 1eb: aload 25
               // 1ed: astore 26
               // 1ef: aload 25
               // 1f1: astore 27
               // 1f3: aload 25
               // 1f5: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 1f8: bipush 3
               // 1f9: aaload
               // 1fa: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 1ff: istore 2
               // 200: aload 25
               // 202: astore 26
               // 204: aload 25
               // 206: astore 27
               // 208: aload 25
               // 20a: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 20d: bipush 4
               // 20e: aaload
               // 20f: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 214: istore 1
               // 215: aload 25
               // 217: astore 26
               // 219: aload 25
               // 21b: astore 27
               // 21d: aload 25
               // 21f: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 222: bipush 5
               // 223: aaload
               // 224: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 229: istore 12
               // 22b: aload 25
               // 22d: astore 26
               // 22f: aload 25
               // 231: astore 27
               // 233: aload 25
               // 235: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 238: bipush 6
               // 23a: aaload
               // 23b: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 240: istore 14
               // 242: aload 25
               // 244: astore 26
               // 246: aload 25
               // 248: astore 27
               // 24a: aload 25
               // 24c: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 24f: bipush 7
               // 251: aaload
               // 252: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 257: istore 13
               // 259: aload 25
               // 25b: astore 26
               // 25d: aload 25
               // 25f: astore 27
               // 261: aload 25
               // 263: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 266: bipush 8
               // 268: aaload
               // 269: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 26e: istore 8
               // 270: aload 25
               // 272: astore 26
               // 274: aload 25
               // 276: astore 27
               // 278: aload 25
               // 27a: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 27d: bipush 9
               // 27f: aaload
               // 280: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 285: istore 3
               // 286: aload 25
               // 288: astore 26
               // 28a: aload 25
               // 28c: astore 27
               // 28e: aload 25
               // 290: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 293: bipush 10
               // 295: aaload
               // 296: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 29b: istore 11
               // 29d: aload 25
               // 29f: astore 26
               // 2a1: aload 25
               // 2a3: astore 27
               // 2a5: aload 25
               // 2a7: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 2aa: bipush 11
               // 2ac: aaload
               // 2ad: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 2b2: istore 6
               // 2b4: aload 25
               // 2b6: astore 26
               // 2b8: aload 25
               // 2ba: astore 27
               // 2bc: aload 25
               // 2be: invokeinterface android/database/Cursor.moveToFirst ()Z 1
               // 2c3: pop
               // 2c4: aload 25
               // 2c6: astore 26
               // 2c8: aload 25
               // 2ca: astore 27
               // 2cc: aload 25
               // 2ce: iload 7
               // 2d0: invokeinterface android/database/Cursor.getLong (I)J 2
               // 2d5: lstore 18
               // 2d7: aload 25
               // 2d9: astore 26
               // 2db: aload 25
               // 2dd: astore 27
               // 2df: aload 25
               // 2e1: iload 5
               // 2e3: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 2e8: astore 30
               // 2ea: aload 30
               // 2ec: astore 28
               // 2ee: aload 25
               // 2f0: astore 26
               // 2f2: aload 25
               // 2f4: astore 27
               // 2f6: aload 30
               // 2f8: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
               // 2fb: ifeq 30b
               // 2fe: aload 25
               // 300: astore 26
               // 302: aload 25
               // 304: astore 27
               // 306: invokestatic com/luck/picture/lib/config/PictureMimeType.ofJPEG ()Ljava/lang/String;
               // 309: astore 28
               // 30b: aload 28
               // 30d: astore 31
               // 30f: aload 25
               // 311: astore 26
               // 313: aload 25
               // 315: astore 27
               // 317: aload 25
               // 319: iload 4
               // 31b: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 320: astore 32
               // 322: aload 25
               // 324: astore 26
               // 326: aload 25
               // 328: astore 27
               // 32a: getstatic com/luck/picture/lib/config/PictureSelectionConfig.onQueryFilterListener Lcom/luck/picture/lib/interfaces/OnQueryFilterListener;
               // 32d: ifnull 348
               // 330: aload 25
               // 332: astore 26
               // 334: aload 25
               // 336: astore 27
               // 338: getstatic com/luck/picture/lib/config/PictureSelectionConfig.onQueryFilterListener Lcom/luck/picture/lib/interfaces/OnQueryFilterListener;
               // 33b: aload 32
               // 33d: invokeinterface com/luck/picture/lib/interfaces/OnQueryFilterListener.onFilter (Ljava/lang/String;)Z 2
               // 342: ifeq 348
               // 345: goto 680
               // 348: aload 25
               // 34a: astore 26
               // 34c: aload 25
               // 34e: astore 27
               // 350: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isQ ()Z
               // 353: ifeq 36a
               // 356: aload 25
               // 358: astore 26
               // 35a: aload 25
               // 35c: astore 27
               // 35e: lload 18
               // 360: aload 31
               // 362: invokestatic com/luck/picture/lib/utils/MediaUtils.getRealPathUri (JLjava/lang/String;)Ljava/lang/String;
               // 365: astore 28
               // 367: goto 36e
               // 36a: aload 32
               // 36c: astore 28
               // 36e: aload 25
               // 370: astore 26
               // 372: aload 25
               // 374: astore 27
               // 376: aload 0
               // 377: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 37a: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 37d: getfield com/luck/picture/lib/config/PictureSelectionConfig.isFilterInvalidFile Z
               // 380: ifeq 3c9
               // 383: aload 25
               // 385: astore 26
               // 387: aload 25
               // 389: astore 27
               // 38b: aload 31
               // 38d: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasImage (Ljava/lang/String;)Z
               // 390: ifeq 3b6
               // 393: aload 25
               // 395: astore 26
               // 397: aload 25
               // 399: astore 27
               // 39b: aload 32
               // 39d: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
               // 3a0: ifne 3c9
               // 3a3: aload 25
               // 3a5: astore 26
               // 3a7: aload 25
               // 3a9: astore 27
               // 3ab: aload 32
               // 3ad: invokestatic com/luck/picture/lib/utils/PictureFileUtils.isImageFileExists (Ljava/lang/String;)Z
               // 3b0: ifne 3c9
               // 3b3: goto 345
               // 3b6: aload 25
               // 3b8: astore 26
               // 3ba: aload 25
               // 3bc: astore 27
               // 3be: aload 32
               // 3c0: invokestatic com/luck/picture/lib/utils/PictureFileUtils.isFileExists (Ljava/lang/String;)Z
               // 3c3: ifne 3c9
               // 3c6: goto 345
               // 3c9: aload 31
               // 3cb: astore 30
               // 3cd: aload 25
               // 3cf: astore 26
               // 3d1: aload 25
               // 3d3: astore 27
               // 3d5: aload 31
               // 3d7: aload 29
               // 3d9: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
               // 3dc: ifeq 41e
               // 3df: aload 25
               // 3e1: astore 26
               // 3e3: aload 25
               // 3e5: astore 27
               // 3e7: aload 32
               // 3e9: invokestatic com/luck/picture/lib/utils/MediaUtils.getMimeTypeFromMediaUrl (Ljava/lang/String;)Ljava/lang/String;
               // 3ec: astore 31
               // 3ee: aload 31
               // 3f0: astore 30
               // 3f2: aload 25
               // 3f4: astore 26
               // 3f6: aload 25
               // 3f8: astore 27
               // 3fa: aload 0
               // 3fb: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 3fe: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 401: getfield com/luck/picture/lib/config/PictureSelectionConfig.isGif Z
               // 404: ifne 41e
               // 407: aload 31
               // 409: astore 30
               // 40b: aload 25
               // 40d: astore 26
               // 40f: aload 25
               // 411: astore 27
               // 413: aload 31
               // 415: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasGif (Ljava/lang/String;)Z
               // 418: ifeq 41e
               // 41b: goto 345
               // 41e: aload 25
               // 420: astore 26
               // 422: aload 25
               // 424: astore 27
               // 426: aload 30
               // 428: aload 29
               // 42a: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
               // 42d: ifeq 433
               // 430: goto 345
               // 433: aload 25
               // 435: astore 26
               // 437: aload 25
               // 439: astore 27
               // 43b: aload 0
               // 43c: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 43f: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 442: getfield com/luck/picture/lib/config/PictureSelectionConfig.isWebp Z
               // 445: ifne 45e
               // 448: aload 25
               // 44a: astore 26
               // 44c: aload 25
               // 44e: astore 27
               // 450: aload 30
               // 452: invokestatic com/luck/picture/lib/config/PictureMimeType.ofWEBP ()Ljava/lang/String;
               // 455: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
               // 458: ifeq 45e
               // 45b: goto 345
               // 45e: aload 25
               // 460: astore 26
               // 462: aload 25
               // 464: astore 27
               // 466: aload 0
               // 467: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 46a: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 46d: getfield com/luck/picture/lib/config/PictureSelectionConfig.isBmp Z
               // 470: ifne 486
               // 473: aload 25
               // 475: astore 26
               // 477: aload 25
               // 479: astore 27
               // 47b: aload 30
               // 47d: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasBmp (Ljava/lang/String;)Z
               // 480: ifeq 486
               // 483: goto 345
               // 486: aload 25
               // 488: astore 26
               // 48a: aload 25
               // 48c: astore 27
               // 48e: aload 25
               // 490: iload 2
               // 491: invokeinterface android/database/Cursor.getInt (I)I 2
               // 496: istore 9
               // 498: aload 25
               // 49a: astore 26
               // 49c: aload 25
               // 49e: astore 27
               // 4a0: aload 25
               // 4a2: iload 1
               // 4a3: invokeinterface android/database/Cursor.getInt (I)I 2
               // 4a8: istore 10
               // 4aa: aload 25
               // 4ac: astore 26
               // 4ae: aload 25
               // 4b0: astore 27
               // 4b2: aload 25
               // 4b4: iload 6
               // 4b6: invokeinterface android/database/Cursor.getInt (I)I 2
               // 4bb: istore 15
               // 4bd: iload 15
               // 4bf: bipush 90
               // 4c1: if_icmpeq 4d2
               // 4c4: iload 15
               // 4c6: sipush 270
               // 4c9: if_icmpne 4cf
               // 4cc: goto 4d2
               // 4cf: goto 4f6
               // 4d2: aload 25
               // 4d4: astore 26
               // 4d6: aload 25
               // 4d8: astore 27
               // 4da: aload 25
               // 4dc: iload 1
               // 4dd: invokeinterface android/database/Cursor.getInt (I)I 2
               // 4e2: istore 9
               // 4e4: aload 25
               // 4e6: astore 26
               // 4e8: aload 25
               // 4ea: astore 27
               // 4ec: aload 25
               // 4ee: iload 2
               // 4ef: invokeinterface android/database/Cursor.getInt (I)I 2
               // 4f4: istore 10
               // 4f6: aload 25
               // 4f8: astore 26
               // 4fa: aload 25
               // 4fc: astore 27
               // 4fe: aload 25
               // 500: iload 12
               // 502: invokeinterface android/database/Cursor.getLong (I)J 2
               // 507: lstore 20
               // 509: aload 25
               // 50b: astore 26
               // 50d: aload 25
               // 50f: astore 27
               // 511: aload 25
               // 513: iload 14
               // 515: invokeinterface android/database/Cursor.getLong (I)J 2
               // 51a: lstore 22
               // 51c: aload 25
               // 51e: astore 26
               // 520: aload 25
               // 522: astore 27
               // 524: aload 25
               // 526: iload 13
               // 528: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 52d: astore 35
               // 52f: aload 25
               // 531: astore 26
               // 533: aload 25
               // 535: astore 27
               // 537: aload 25
               // 539: iload 8
               // 53b: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 540: astore 33
               // 542: aload 25
               // 544: astore 26
               // 546: aload 25
               // 548: astore 27
               // 54a: aload 25
               // 54c: iload 3
               // 54d: invokeinterface android/database/Cursor.getLong (I)J 2
               // 552: lstore 16
               // 554: aload 33
               // 556: astore 31
               // 558: aload 25
               // 55a: astore 26
               // 55c: aload 25
               // 55e: astore 27
               // 560: aload 33
               // 562: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
               // 565: ifeq 577
               // 568: aload 25
               // 56a: astore 26
               // 56c: aload 25
               // 56e: astore 27
               // 570: aload 32
               // 572: invokestatic com/luck/picture/lib/config/PictureMimeType.getUrlToFileName (Ljava/lang/String;)Ljava/lang/String;
               // 575: astore 31
               // 577: aload 25
               // 579: astore 26
               // 57b: aload 25
               // 57d: astore 27
               // 57f: aload 0
               // 580: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 583: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 586: getfield com/luck/picture/lib/config/PictureSelectionConfig.isFilterSizeDuration Z
               // 589: ifeq 59f
               // 58c: lload 22
               // 58e: lconst_0
               // 58f: lcmp
               // 590: ifle 59f
               // 593: lload 22
               // 595: ldc2_w 1024
               // 598: lcmp
               // 599: ifge 59f
               // 59c: goto 680
               // 59f: aload 25
               // 5a1: astore 26
               // 5a3: aload 25
               // 5a5: astore 27
               // 5a7: aload 30
               // 5a9: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasVideo (Ljava/lang/String;)Z
               // 5ac: ifne 5c5
               // 5af: aload 25
               // 5b1: astore 26
               // 5b3: aload 25
               // 5b5: astore 27
               // 5b7: aload 30
               // 5b9: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasAudio (Ljava/lang/String;)Z
               // 5bc: ifeq 5c2
               // 5bf: goto 5c5
               // 5c2: goto 646
               // 5c5: aload 25
               // 5c7: astore 26
               // 5c9: aload 25
               // 5cb: astore 27
               // 5cd: aload 0
               // 5ce: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 5d1: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 5d4: getfield com/luck/picture/lib/config/PictureSelectionConfig.filterVideoMinSecond I
               // 5d7: ifle 5f6
               // 5da: aload 25
               // 5dc: astore 26
               // 5de: aload 25
               // 5e0: astore 27
               // 5e2: lload 20
               // 5e4: aload 0
               // 5e5: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 5e8: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 5eb: getfield com/luck/picture/lib/config/PictureSelectionConfig.filterVideoMinSecond I
               // 5ee: i2l
               // 5ef: lcmp
               // 5f0: ifge 5f6
               // 5f3: goto 680
               // 5f6: aload 25
               // 5f8: astore 26
               // 5fa: aload 25
               // 5fc: astore 27
               // 5fe: aload 0
               // 5ff: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 602: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 605: getfield com/luck/picture/lib/config/PictureSelectionConfig.filterVideoMaxSecond I
               // 608: ifle 627
               // 60b: aload 25
               // 60d: astore 26
               // 60f: aload 25
               // 611: astore 27
               // 613: lload 20
               // 615: aload 0
               // 616: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 619: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 61c: getfield com/luck/picture/lib/config/PictureSelectionConfig.filterVideoMaxSecond I
               // 61f: i2l
               // 620: lcmp
               // 621: ifle 627
               // 624: goto 680
               // 627: aload 25
               // 629: astore 26
               // 62b: aload 25
               // 62d: astore 27
               // 62f: aload 0
               // 630: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 633: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 636: getfield com/luck/picture/lib/config/PictureSelectionConfig.isFilterSizeDuration Z
               // 639: ifeq 646
               // 63c: lload 20
               // 63e: lconst_0
               // 63f: lcmp
               // 640: ifgt 646
               // 643: goto 680
               // 646: aload 25
               // 648: astore 26
               // 64a: aload 25
               // 64c: astore 27
               // 64e: aload 34
               // 650: lload 18
               // 652: aload 28
               // 654: aload 32
               // 656: aload 31
               // 658: aload 35
               // 65a: lload 20
               // 65c: aload 0
               // 65d: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 660: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 663: getfield com/luck/picture/lib/config/PictureSelectionConfig.chooseMode I
               // 666: aload 30
               // 668: iload 9
               // 66a: iload 10
               // 66c: lload 22
               // 66e: lload 16
               // 670: aload 25
               // 672: iload 11
               // 674: invokeinterface android/database/Cursor.getLong (I)J 2
               // 679: invokestatic com/luck/picture/lib/entity/LocalMedia.parseLocalMedia (JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;IIJJJ)Lcom/luck/picture/lib/entity/LocalMedia;
               // 67c: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
               // 67f: pop
               // 680: aload 25
               // 682: astore 26
               // 684: aload 25
               // 686: astore 27
               // 688: aload 25
               // 68a: invokeinterface android/database/Cursor.moveToNext ()Z 1
               // 68f: ifne 695
               // 692: goto 698
               // 695: goto 2c4
               // 698: aload 25
               // 69a: astore 26
               // 69c: aload 25
               // 69e: astore 27
               // 6a0: aload 0
               // 6a1: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$bucketId J
               // 6a4: ldc2_w -1
               // 6a7: lcmp
               // 6a8: ifne 6fe
               // 6ab: aload 25
               // 6ad: astore 26
               // 6af: aload 25
               // 6b1: astore 27
               // 6b3: aload 0
               // 6b4: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.val$page I
               // 6b7: bipush 1
               // 6b8: if_icmpne 6fe
               // 6bb: aload 25
               // 6bd: astore 26
               // 6bf: aload 25
               // 6c1: astore 27
               // 6c3: aload 0
               // 6c4: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 6c7: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getContext ()Landroid/content/Context;
               // 6ca: aload 0
               // 6cb: getfield com/luck/picture/lib/loader/LocalMediaPageLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaPageLoader;
               // 6ce: invokevirtual com/luck/picture/lib/loader/LocalMediaPageLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 6d1: getfield com/luck/picture/lib/config/PictureSelectionConfig.sandboxDir Ljava/lang/String;
               // 6d4: invokestatic com/luck/picture/lib/loader/SandboxFileLoader.loadInAppSandboxFile (Landroid/content/Context;Ljava/lang/String;)Ljava/util/ArrayList;
               // 6d7: astore 28
               // 6d9: aload 28
               // 6db: ifnull 6fe
               // 6de: aload 25
               // 6e0: astore 26
               // 6e2: aload 25
               // 6e4: astore 27
               // 6e6: aload 34
               // 6e8: aload 28
               // 6ea: invokevirtual java/util/ArrayList.addAll (Ljava/util/Collection;)Z
               // 6ed: pop
               // 6ee: aload 25
               // 6f0: astore 26
               // 6f2: aload 25
               // 6f4: astore 27
               // 6f6: aload 34
               // 6f8: invokestatic com/luck/picture/lib/utils/SortUtils.sortLocalMediaAddedTime (Ljava/util/List;)V
               // 6fb: goto 6fe
               // 6fe: bipush 1
               // 6ff: istore 24
               // 701: aload 25
               // 703: astore 26
               // 705: aload 25
               // 707: astore 27
               // 709: aload 25
               // 70b: invokeinterface android/database/Cursor.getCount ()I 1
               // 710: ifle 716
               // 713: goto 719
               // 716: bipush 0
               // 717: istore 24
               // 719: aload 25
               // 71b: astore 26
               // 71d: aload 25
               // 71f: astore 27
               // 721: new com/luck/picture/lib/entity/MediaData
               // 724: dup
               // 725: iload 24
               // 727: aload 34
               // 729: invokespecial com/luck/picture/lib/entity/MediaData.<init> (ZLjava/util/ArrayList;)V
               // 72c: astore 28
               // 72e: aload 25
               // 730: ifnull 744
               // 733: aload 25
               // 735: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 73a: ifne 744
               // 73d: aload 25
               // 73f: invokeinterface android/database/Cursor.close ()V 1
               // 744: aload 28
               // 746: areturn
               // 747: aload 25
               // 749: ifnull 75d
               // 74c: aload 25
               // 74e: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 753: ifne 75d
               // 756: aload 25
               // 758: invokeinterface android/database/Cursor.close ()V 1
               // 75d: new com/luck/picture/lib/entity/MediaData
               // 760: dup
               // 761: invokespecial com/luck/picture/lib/entity/MediaData.<init> ()V
               // 764: areturn
               // 765: astore 25
               // 767: goto 7e1
               // 76a: astore 25
               // 76c: aload 27
               // 76e: astore 26
               // 770: aload 25
               // 772: invokevirtual java/lang/Exception.printStackTrace ()V
               // 775: aload 27
               // 777: astore 26
               // 779: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.TAG Ljava/lang/String;
               // 77c: astore 29
               // 77e: aload 27
               // 780: astore 26
               // 782: new java/lang/StringBuilder
               // 785: astore 28
               // 787: aload 27
               // 789: astore 26
               // 78b: aload 28
               // 78d: invokespecial java/lang/StringBuilder.<init> ()V
               // 790: aload 27
               // 792: astore 26
               // 794: aload 28
               // 796: ldc_w "loadMedia Page Data Error: "
               // 799: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 79c: pop
               // 79d: aload 27
               // 79f: astore 26
               // 7a1: aload 28
               // 7a3: aload 25
               // 7a5: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
               // 7a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
               // 7ab: pop
               // 7ac: aload 27
               // 7ae: astore 26
               // 7b0: aload 29
               // 7b2: aload 28
               // 7b4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
               // 7b7: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
               // 7ba: pop
               // 7bb: aload 27
               // 7bd: astore 26
               // 7bf: new com/luck/picture/lib/entity/MediaData
               // 7c2: dup
               // 7c3: invokespecial com/luck/picture/lib/entity/MediaData.<init> ()V
               // 7c6: astore 25
               // 7c8: aload 27
               // 7ca: ifnull 7de
               // 7cd: aload 27
               // 7cf: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 7d4: ifne 7de
               // 7d7: aload 27
               // 7d9: invokeinterface android/database/Cursor.close ()V 1
               // 7de: aload 25
               // 7e0: areturn
               // 7e1: aload 26
               // 7e3: ifnull 7f7
               // 7e6: aload 26
               // 7e8: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 7ed: ifne 7f7
               // 7f0: aload 26
               // 7f2: invokeinterface android/database/Cursor.close ()V 1
               // 7f7: aload 25
               // 7f9: athrow
            }

            public void onSuccess(MediaData var1) {
               PictureThreadUtils.cancel(this);
               OnQueryDataResultListener var3 = this.val$listener;
               if (var3 != null) {
                  ArrayList var2;
                  if (var1.data != null) {
                     var2 = var1.data;
                  } else {
                     var2 = new ArrayList();
                  }

                  var3.onComplete(var2, var1.isHasNextMore);
               }
            }
         }
      );
   }
}
