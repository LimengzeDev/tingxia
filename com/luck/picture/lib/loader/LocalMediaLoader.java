package com.luck.picture.lib.loader;

import android.text.TextUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.interfaces.OnQueryAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryAllAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.util.List;

public final class LocalMediaLoader extends IBridgeMediaLoader {
   private LocalMediaFolder getImageFolder(String var1, String var2, String var3, List<LocalMediaFolder> var4) {
      for (LocalMediaFolder var7 : var4) {
         String var5 = var7.getFolderName();
         if (!TextUtils.isEmpty(var5) && TextUtils.equals(var5, var3)) {
            return var7;
         }
      }

      LocalMediaFolder var8 = new LocalMediaFolder();
      var8.setFolderName(var3);
      var8.setFirstImagePath(var1);
      var8.setFirstMimeType(var2);
      var4.add(var8);
      return var8;
   }

   private static String getSelectionArgsForAllMediaCondition(String var0, String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("(media_type=?");
      var3.append(var2);
      var3.append(" OR ");
      var3.append("media_type");
      var3.append("=? AND ");
      var3.append(var0);
      var3.append(") AND ");
      var3.append(var1);
      return var3.toString();
   }

   private static String getSelectionArgsForAudioMediaCondition(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("media_type=?");
      var2.append(var1);
      var2.append(" AND ");
      var2.append(var0);
      return var2.toString();
   }

   private static String getSelectionArgsForImageMediaCondition(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("media_type=?");
      var2.append(var1);
      var2.append(" AND ");
      var2.append(var0);
      return var2.toString();
   }

   private static String getSelectionArgsForVideoMediaCondition(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("media_type=?");
      var2.append(var1);
      var2.append(" AND ");
      var2.append(var0);
      return var2.toString();
   }

   @Override
   public String getAlbumFirstCover(long var1) {
      return null;
   }

   @Override
   protected String getSelection() {
      String var2 = this.getDurationCondition();
      String var3 = this.getFileSizeCondition();
      String var4 = this.getQueryMimeCondition();
      int var1 = this.getConfig().chooseMode;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 3 ? null : getSelectionArgsForAudioMediaCondition(var2, var4);
            } else {
               return getSelectionArgsForVideoMediaCondition(var2, var4);
            }
         } else {
            return getSelectionArgsForImageMediaCondition(var3, var4);
         }
      } else {
         return getSelectionArgsForAllMediaCondition(var2, var3, var4);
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
            final LocalMediaLoader this$0;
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
               // 000: ldc "image/*"
               // 002: astore 29
               // 004: new java/util/ArrayList
               // 007: dup
               // 008: invokespecial java/util/ArrayList.<init> ()V
               // 00b: astore 24
               // 00d: aload 0
               // 00e: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 011: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getContext ()Landroid/content/Context;
               // 014: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
               // 017: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.QUERY_URI Landroid/net/Uri;
               // 01a: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 01d: aload 0
               // 01e: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 021: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getSelection ()Ljava/lang/String;
               // 024: aload 0
               // 025: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 028: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getSelectionArgs ()[Ljava/lang/String;
               // 02b: aload 0
               // 02c: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 02f: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getSortOrder ()Ljava/lang/String;
               // 032: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
               // 035: astore 33
               // 037: aload 33
               // 039: ifnull 59d
               // 03c: aload 24
               // 03e: astore 25
               // 040: new com/luck/picture/lib/entity/LocalMediaFolder
               // 043: astore 27
               // 045: aload 24
               // 047: astore 25
               // 049: aload 27
               // 04b: invokespecial com/luck/picture/lib/entity/LocalMediaFolder.<init> ()V
               // 04e: aload 24
               // 050: astore 25
               // 052: new java/util/ArrayList
               // 055: astore 28
               // 057: aload 24
               // 059: astore 25
               // 05b: aload 28
               // 05d: invokespecial java/util/ArrayList.<init> ()V
               // 060: aload 24
               // 062: astore 25
               // 064: aload 33
               // 066: invokeinterface android/database/Cursor.getCount ()I 1
               // 06b: ifle 59d
               // 06e: aload 24
               // 070: astore 25
               // 072: aload 33
               // 074: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 077: bipush 0
               // 078: aaload
               // 079: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 07e: istore 7
               // 080: aload 24
               // 082: astore 25
               // 084: aload 33
               // 086: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 089: bipush 1
               // 08a: aaload
               // 08b: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 090: istore 6
               // 092: aload 24
               // 094: astore 25
               // 096: aload 33
               // 098: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 09b: bipush 2
               // 09c: aaload
               // 09d: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 0a2: istore 5
               // 0a4: aload 24
               // 0a6: astore 25
               // 0a8: aload 33
               // 0aa: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 0ad: bipush 3
               // 0ae: aaload
               // 0af: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 0b4: istore 4
               // 0b6: aload 24
               // 0b8: astore 25
               // 0ba: aload 33
               // 0bc: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 0bf: bipush 4
               // 0c0: aaload
               // 0c1: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 0c6: istore 3
               // 0c7: aload 24
               // 0c9: astore 25
               // 0cb: aload 33
               // 0cd: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 0d0: bipush 5
               // 0d1: aaload
               // 0d2: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 0d7: istore 11
               // 0d9: aload 24
               // 0db: astore 25
               // 0dd: aload 33
               // 0df: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 0e2: bipush 6
               // 0e4: aaload
               // 0e5: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 0ea: istore 2
               // 0eb: aload 24
               // 0ed: astore 25
               // 0ef: aload 33
               // 0f1: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 0f4: bipush 7
               // 0f6: aaload
               // 0f7: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 0fc: istore 1
               // 0fd: aload 24
               // 0ff: astore 25
               // 101: aload 33
               // 103: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 106: bipush 8
               // 108: aaload
               // 109: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 10e: istore 13
               // 110: aload 24
               // 112: astore 25
               // 114: aload 33
               // 116: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 119: bipush 9
               // 11b: aaload
               // 11c: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 121: istore 10
               // 123: aload 24
               // 125: astore 25
               // 127: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 12a: astore 26
               // 12c: aload 24
               // 12e: astore 25
               // 130: aload 33
               // 132: aload 26
               // 134: bipush 10
               // 136: aaload
               // 137: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 13c: istore 12
               // 13e: aload 24
               // 140: astore 25
               // 142: getstatic com/luck/picture/lib/loader/IBridgeMediaLoader.PROJECTION [Ljava/lang/String;
               // 145: astore 26
               // 147: aload 24
               // 149: astore 25
               // 14b: aload 33
               // 14d: aload 26
               // 14f: bipush 11
               // 151: aaload
               // 152: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
               // 157: istore 14
               // 159: aload 24
               // 15b: astore 25
               // 15d: aload 33
               // 15f: invokeinterface android/database/Cursor.moveToFirst ()Z 1
               // 164: pop
               // 165: aload 24
               // 167: astore 25
               // 169: aload 33
               // 16b: iload 7
               // 16d: invokeinterface android/database/Cursor.getLong (I)J 2
               // 172: lstore 18
               // 174: aload 24
               // 176: astore 25
               // 178: aload 33
               // 17a: iload 5
               // 17c: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 181: astore 30
               // 183: aload 30
               // 185: astore 26
               // 187: aload 24
               // 189: astore 25
               // 18b: aload 30
               // 18d: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
               // 190: ifeq 19c
               // 193: aload 24
               // 195: astore 25
               // 197: invokestatic com/luck/picture/lib/config/PictureMimeType.ofJPEG ()Ljava/lang/String;
               // 19a: astore 26
               // 19c: aload 26
               // 19e: astore 30
               // 1a0: aload 24
               // 1a2: astore 25
               // 1a4: aload 33
               // 1a6: iload 6
               // 1a8: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 1ad: astore 31
               // 1af: aload 24
               // 1b1: astore 25
               // 1b3: getstatic com/luck/picture/lib/config/PictureSelectionConfig.onQueryFilterListener Lcom/luck/picture/lib/interfaces/OnQueryFilterListener;
               // 1b6: ifnull 1d1
               // 1b9: aload 24
               // 1bb: astore 25
               // 1bd: getstatic com/luck/picture/lib/config/PictureSelectionConfig.onQueryFilterListener Lcom/luck/picture/lib/interfaces/OnQueryFilterListener;
               // 1c0: aload 31
               // 1c2: invokeinterface com/luck/picture/lib/interfaces/OnQueryFilterListener.onFilter (Ljava/lang/String;)Z 2
               // 1c7: ifeq 1d1
               // 1ca: aload 24
               // 1cc: astore 25
               // 1ce: goto 417
               // 1d1: aload 24
               // 1d3: astore 25
               // 1d5: invokestatic com/luck/picture/lib/utils/SdkVersionUtils.isQ ()Z
               // 1d8: ifeq 1eb
               // 1db: aload 24
               // 1dd: astore 25
               // 1df: lload 18
               // 1e1: aload 30
               // 1e3: invokestatic com/luck/picture/lib/utils/MediaUtils.getRealPathUri (JLjava/lang/String;)Ljava/lang/String;
               // 1e6: astore 26
               // 1e8: goto 1ef
               // 1eb: aload 31
               // 1ed: astore 26
               // 1ef: aload 24
               // 1f1: astore 25
               // 1f3: aload 30
               // 1f5: aload 29
               // 1f7: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
               // 1fa: ifeq 228
               // 1fd: aload 24
               // 1ff: astore 25
               // 201: aload 31
               // 203: invokestatic com/luck/picture/lib/utils/MediaUtils.getMimeTypeFromMediaUrl (Ljava/lang/String;)Ljava/lang/String;
               // 206: astore 30
               // 208: aload 30
               // 20a: astore 25
               // 20c: aload 0
               // 20d: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 210: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 213: getfield com/luck/picture/lib/config/PictureSelectionConfig.isGif Z
               // 216: ifne 22c
               // 219: aload 30
               // 21b: astore 25
               // 21d: aload 30
               // 21f: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasGif (Ljava/lang/String;)Z
               // 222: ifeq 22c
               // 225: goto 236
               // 228: aload 30
               // 22a: astore 25
               // 22c: aload 25
               // 22e: aload 29
               // 230: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
               // 233: ifeq 23d
               // 236: aload 24
               // 238: astore 25
               // 23a: goto 417
               // 23d: aload 0
               // 23e: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 241: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 244: getfield com/luck/picture/lib/config/PictureSelectionConfig.isWebp Z
               // 247: ifne 258
               // 24a: aload 25
               // 24c: invokestatic com/luck/picture/lib/config/PictureMimeType.ofWEBP ()Ljava/lang/String;
               // 24f: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
               // 252: ifeq 258
               // 255: goto 236
               // 258: aload 0
               // 259: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 25c: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 25f: getfield com/luck/picture/lib/config/PictureSelectionConfig.isBmp Z
               // 262: ifne 270
               // 265: aload 25
               // 267: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasBmp (Ljava/lang/String;)Z
               // 26a: ifeq 270
               // 26d: goto 236
               // 270: aload 33
               // 272: iload 4
               // 274: invokeinterface android/database/Cursor.getInt (I)I 2
               // 279: istore 9
               // 27b: aload 33
               // 27d: iload 3
               // 27e: invokeinterface android/database/Cursor.getInt (I)I 2
               // 283: istore 8
               // 285: aload 33
               // 287: iload 14
               // 289: invokeinterface android/database/Cursor.getInt (I)I 2
               // 28e: istore 15
               // 290: iload 15
               // 292: bipush 90
               // 294: if_icmpeq 2a5
               // 297: iload 15
               // 299: sipush 270
               // 29c: if_icmpne 2a2
               // 29f: goto 2a5
               // 2a2: goto 2ba
               // 2a5: aload 33
               // 2a7: iload 3
               // 2a8: invokeinterface android/database/Cursor.getInt (I)I 2
               // 2ad: istore 9
               // 2af: aload 33
               // 2b1: iload 4
               // 2b3: invokeinterface android/database/Cursor.getInt (I)I 2
               // 2b8: istore 8
               // 2ba: aload 33
               // 2bc: iload 11
               // 2be: invokeinterface android/database/Cursor.getLong (I)J 2
               // 2c3: lstore 20
               // 2c5: aload 33
               // 2c7: iload 2
               // 2c8: invokeinterface android/database/Cursor.getLong (I)J 2
               // 2cd: lstore 22
               // 2cf: aload 33
               // 2d1: iload 1
               // 2d2: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 2d7: astore 34
               // 2d9: aload 33
               // 2db: iload 13
               // 2dd: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
               // 2e2: astore 32
               // 2e4: aload 33
               // 2e6: iload 10
               // 2e8: invokeinterface android/database/Cursor.getLong (I)J 2
               // 2ed: lstore 16
               // 2ef: aload 32
               // 2f1: astore 30
               // 2f3: aload 32
               // 2f5: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
               // 2f8: ifeq 302
               // 2fb: aload 31
               // 2fd: invokestatic com/luck/picture/lib/config/PictureMimeType.getUrlToFileName (Ljava/lang/String;)Ljava/lang/String;
               // 300: astore 30
               // 302: aload 0
               // 303: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 306: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 309: getfield com/luck/picture/lib/config/PictureSelectionConfig.isFilterSizeDuration Z
               // 30c: ifeq 322
               // 30f: lload 22
               // 311: lconst_0
               // 312: lcmp
               // 313: ifle 322
               // 316: lload 22
               // 318: ldc2_w 1024
               // 31b: lcmp
               // 31c: ifge 322
               // 31f: goto 236
               // 322: aload 25
               // 324: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasVideo (Ljava/lang/String;)Z
               // 327: ifne 338
               // 32a: aload 25
               // 32c: invokestatic com/luck/picture/lib/config/PictureMimeType.isHasAudio (Ljava/lang/String;)Z
               // 32f: ifeq 335
               // 332: goto 338
               // 335: goto 391
               // 338: aload 0
               // 339: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 33c: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 33f: getfield com/luck/picture/lib/config/PictureSelectionConfig.filterVideoMinSecond I
               // 342: ifle 359
               // 345: lload 20
               // 347: aload 0
               // 348: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 34b: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 34e: getfield com/luck/picture/lib/config/PictureSelectionConfig.filterVideoMinSecond I
               // 351: i2l
               // 352: lcmp
               // 353: ifge 359
               // 356: goto 236
               // 359: aload 0
               // 35a: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 35d: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 360: getfield com/luck/picture/lib/config/PictureSelectionConfig.filterVideoMaxSecond I
               // 363: ifle 37a
               // 366: lload 20
               // 368: aload 0
               // 369: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 36c: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 36f: getfield com/luck/picture/lib/config/PictureSelectionConfig.filterVideoMaxSecond I
               // 372: i2l
               // 373: lcmp
               // 374: ifle 37a
               // 377: goto 356
               // 37a: aload 0
               // 37b: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 37e: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 381: getfield com/luck/picture/lib/config/PictureSelectionConfig.isFilterSizeDuration Z
               // 384: ifeq 391
               // 387: lload 20
               // 389: lconst_0
               // 38a: lcmp
               // 38b: ifgt 391
               // 38e: goto 356
               // 391: lload 18
               // 393: aload 26
               // 395: aload 31
               // 397: aload 30
               // 399: aload 34
               // 39b: lload 20
               // 39d: aload 0
               // 39e: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 3a1: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 3a4: getfield com/luck/picture/lib/config/PictureSelectionConfig.chooseMode I
               // 3a7: aload 25
               // 3a9: iload 9
               // 3ab: iload 8
               // 3ad: lload 22
               // 3af: lload 16
               // 3b1: aload 33
               // 3b3: iload 12
               // 3b5: invokeinterface android/database/Cursor.getLong (I)J 2
               // 3ba: invokestatic com/luck/picture/lib/entity/LocalMedia.parseLocalMedia (JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;IIJJJ)Lcom/luck/picture/lib/entity/LocalMedia;
               // 3bd: astore 31
               // 3bf: aload 0
               // 3c0: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 3c3: astore 32
               // 3c5: aload 24
               // 3c7: astore 30
               // 3c9: aload 32
               // 3cb: aload 26
               // 3cd: aload 25
               // 3cf: aload 34
               // 3d1: aload 30
               // 3d3: invokestatic com/luck/picture/lib/loader/LocalMediaLoader.access$000 (Lcom/luck/picture/lib/loader/LocalMediaLoader;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/luck/picture/lib/entity/LocalMediaFolder;
               // 3d6: astore 25
               // 3d8: aload 25
               // 3da: aload 31
               // 3dc: invokevirtual com/luck/picture/lib/entity/LocalMedia.getBucketId ()J
               // 3df: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setBucketId (J)V
               // 3e2: aload 25
               // 3e4: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getData ()Ljava/util/ArrayList;
               // 3e7: aload 31
               // 3e9: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
               // 3ec: pop
               // 3ed: aload 25
               // 3ef: aload 25
               // 3f1: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFolderTotalNum ()I
               // 3f4: bipush 1
               // 3f5: iadd
               // 3f6: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderTotalNum (I)V
               // 3f9: aload 25
               // 3fb: aload 31
               // 3fd: invokevirtual com/luck/picture/lib/entity/LocalMedia.getBucketId ()J
               // 400: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setBucketId (J)V
               // 403: aload 28
               // 405: aload 31
               // 407: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
               // 40a: pop
               // 40b: aload 27
               // 40d: aload 27
               // 40f: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFolderTotalNum ()I
               // 412: bipush 1
               // 413: iadd
               // 414: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderTotalNum (I)V
               // 417: aload 24
               // 419: astore 26
               // 41b: aload 33
               // 41d: invokeinterface android/database/Cursor.moveToNext ()Z 1
               // 422: ifne 545
               // 425: aload 0
               // 426: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 429: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getContext ()Landroid/content/Context;
               // 42c: aload 0
               // 42d: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 430: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 433: getfield com/luck/picture/lib/config/PictureSelectionConfig.sandboxDir Ljava/lang/String;
               // 436: invokestatic com/luck/picture/lib/loader/SandboxFileLoader.loadInAppSandboxFolderFile (Landroid/content/Context;Ljava/lang/String;)Lcom/luck/picture/lib/entity/LocalMediaFolder;
               // 439: astore 25
               // 43b: aload 25
               // 43d: ifnull 497
               // 440: aload 26
               // 442: aload 25
               // 444: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
               // 449: pop
               // 44a: aload 27
               // 44c: aload 27
               // 44e: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFolderTotalNum ()I
               // 451: aload 25
               // 453: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFolderTotalNum ()I
               // 456: iadd
               // 457: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderTotalNum (I)V
               // 45a: aload 27
               // 45c: aload 25
               // 45e: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getData ()Ljava/util/ArrayList;
               // 461: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setData (Ljava/util/ArrayList;)V
               // 464: aload 28
               // 466: bipush 0
               // 467: aload 25
               // 469: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getData ()Ljava/util/ArrayList;
               // 46c: invokevirtual java/util/ArrayList.addAll (ILjava/util/Collection;)Z
               // 46f: pop
               // 470: bipush 60
               // 472: aload 25
               // 474: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.getFolderTotalNum ()I
               // 477: if_icmple 497
               // 47a: aload 28
               // 47c: invokevirtual java/util/ArrayList.size ()I
               // 47f: bipush 60
               // 481: if_icmple 492
               // 484: aload 28
               // 486: bipush 0
               // 487: bipush 60
               // 489: invokevirtual java/util/ArrayList.subList (II)Ljava/util/List;
               // 48c: invokestatic com/luck/picture/lib/utils/SortUtils.sortLocalMediaAddedTime (Ljava/util/List;)V
               // 48f: goto 497
               // 492: aload 28
               // 494: invokestatic com/luck/picture/lib/utils/SortUtils.sortLocalMediaAddedTime (Ljava/util/List;)V
               // 497: aload 26
               // 499: astore 25
               // 49b: aload 28
               // 49d: invokevirtual java/util/ArrayList.size ()I
               // 4a0: ifle 5a1
               // 4a3: aload 26
               // 4a5: invokestatic com/luck/picture/lib/utils/SortUtils.sortFolder (Ljava/util/List;)V
               // 4a8: aload 26
               // 4aa: bipush 0
               // 4ab: aload 27
               // 4ad: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
               // 4b2: aload 27
               // 4b4: aload 28
               // 4b6: bipush 0
               // 4b7: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
               // 4ba: checkcast com/luck/picture/lib/entity/LocalMedia
               // 4bd: invokevirtual com/luck/picture/lib/entity/LocalMedia.getPath ()Ljava/lang/String;
               // 4c0: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstImagePath (Ljava/lang/String;)V
               // 4c3: aload 27
               // 4c5: aload 28
               // 4c7: bipush 0
               // 4c8: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
               // 4cb: checkcast com/luck/picture/lib/entity/LocalMedia
               // 4ce: invokevirtual com/luck/picture/lib/entity/LocalMedia.getMimeType ()Ljava/lang/String;
               // 4d1: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFirstMimeType (Ljava/lang/String;)V
               // 4d4: aload 0
               // 4d5: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 4d8: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 4db: getfield com/luck/picture/lib/config/PictureSelectionConfig.defaultAlbumName Ljava/lang/String;
               // 4de: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
               // 4e1: ifeq 51c
               // 4e4: aload 0
               // 4e5: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 4e8: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 4eb: getfield com/luck/picture/lib/config/PictureSelectionConfig.chooseMode I
               // 4ee: invokestatic com/luck/picture/lib/config/SelectMimeType.ofAudio ()I
               // 4f1: if_icmpne 50c
               // 4f4: aload 0
               // 4f5: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 4f8: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getContext ()Landroid/content/Context;
               // 4fb: astore 25
               // 4fd: getstatic com/luck/picture/lib/R$string.ps_all_audio I
               // 500: istore 1
               // 501: aload 25
               // 503: iload 1
               // 504: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
               // 507: astore 25
               // 509: goto 528
               // 50c: aload 0
               // 50d: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 510: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getContext ()Landroid/content/Context;
               // 513: astore 25
               // 515: getstatic com/luck/picture/lib/R$string.ps_camera_roll I
               // 518: istore 1
               // 519: goto 501
               // 51c: aload 0
               // 51d: getfield com/luck/picture/lib/loader/LocalMediaLoader$1.this$0 Lcom/luck/picture/lib/loader/LocalMediaLoader;
               // 520: invokevirtual com/luck/picture/lib/loader/LocalMediaLoader.getConfig ()Lcom/luck/picture/lib/config/PictureSelectionConfig;
               // 523: getfield com/luck/picture/lib/config/PictureSelectionConfig.defaultAlbumName Ljava/lang/String;
               // 526: astore 25
               // 528: aload 27
               // 52a: aload 25
               // 52c: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setFolderName (Ljava/lang/String;)V
               // 52f: aload 27
               // 531: ldc2_w -1
               // 534: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setBucketId (J)V
               // 537: aload 27
               // 539: aload 28
               // 53b: invokevirtual com/luck/picture/lib/entity/LocalMediaFolder.setData (Ljava/util/ArrayList;)V
               // 53e: aload 26
               // 540: astore 25
               // 542: goto 5a1
               // 545: aload 26
               // 547: astore 24
               // 549: goto 165
               // 54c: astore 25
               // 54e: goto 565
               // 551: astore 25
               // 553: goto 565
               // 556: astore 24
               // 558: goto 584
               // 55b: astore 26
               // 55d: aload 25
               // 55f: astore 24
               // 561: aload 26
               // 563: astore 25
               // 565: aload 25
               // 567: invokevirtual java/lang/Exception.printStackTrace ()V
               // 56a: aload 24
               // 56c: astore 26
               // 56e: aload 33
               // 570: ifnull 5c7
               // 573: aload 24
               // 575: astore 26
               // 577: aload 33
               // 579: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 57e: ifne 5c7
               // 581: goto 5bc
               // 584: aload 33
               // 586: ifnull 59a
               // 589: aload 33
               // 58b: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 590: ifne 59a
               // 593: aload 33
               // 595: invokeinterface android/database/Cursor.close ()V 1
               // 59a: aload 24
               // 59c: athrow
               // 59d: aload 24
               // 59f: astore 25
               // 5a1: aload 25
               // 5a3: astore 26
               // 5a5: aload 33
               // 5a7: ifnull 5c7
               // 5aa: aload 25
               // 5ac: astore 26
               // 5ae: aload 33
               // 5b0: invokeinterface android/database/Cursor.isClosed ()Z 1
               // 5b5: ifne 5c7
               // 5b8: aload 25
               // 5ba: astore 24
               // 5bc: aload 33
               // 5be: invokeinterface android/database/Cursor.close ()V 1
               // 5c3: aload 24
               // 5c5: astore 26
               // 5c7: aload 26
               // 5c9: areturn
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
         final LocalMediaLoader this$0;
         final OnQueryAlbumListener val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var2;
         }

         public LocalMediaFolder doInBackground() {
            return SandboxFileLoader.loadInAppSandboxFolderFile(this.this$0.getContext(), this.this$0.getConfig().sandboxDir);
         }

         public void onSuccess(LocalMediaFolder var1) {
            PictureThreadUtils.cancel(this);
            OnQueryAlbumListener var2 = this.val$listener;
            if (var2 != null) {
               var2.onComplete(var1);
            }
         }
      });
   }

   @Override
   public void loadPageMediaData(long var1, int var3, int var4, OnQueryDataResultListener<LocalMedia> var5) {
   }
}
