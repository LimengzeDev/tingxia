package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;

class ThumbnailStreamOpener {
   private static final FileService DEFAULT_SERVICE = new FileService();
   private static final String TAG = "ThumbStreamOpener";
   private final ArrayPool byteArrayPool;
   private final ContentResolver contentResolver;
   private final List<ImageHeaderParser> parsers;
   private final ThumbnailQuery query;
   private final FileService service;

   ThumbnailStreamOpener(List<ImageHeaderParser> var1, FileService var2, ThumbnailQuery var3, ArrayPool var4, ContentResolver var5) {
      this.service = var2;
      this.query = var3;
      this.byteArrayPool = var4;
      this.contentResolver = var5;
      this.parsers = var1;
   }

   ThumbnailStreamOpener(List<ImageHeaderParser> var1, ThumbnailQuery var2, ArrayPool var3, ContentResolver var4) {
      this(var1, DEFAULT_SERVICE, var2, var3, var4);
   }

   private String getPath(Uri param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 2
      // 02: aload 0
      // 03: getfield com/bumptech/glide/load/data/mediastore/ThumbnailStreamOpener.query Lcom/bumptech/glide/load/data/mediastore/ThumbnailQuery;
      // 06: aload 1
      // 07: invokeinterface com/bumptech/glide/load/data/mediastore/ThumbnailQuery.query (Landroid/net/Uri;)Landroid/database/Cursor; 2
      // 0c: astore 3
      // 0d: aload 3
      // 0e: ifnull 39
      // 11: aload 3
      // 12: astore 2
      // 13: aload 3
      // 14: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 19: ifeq 39
      // 1c: aload 3
      // 1d: astore 2
      // 1e: aload 3
      // 1f: bipush 0
      // 20: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 25: astore 4
      // 27: aload 3
      // 28: ifnull 31
      // 2b: aload 3
      // 2c: invokeinterface android/database/Cursor.close ()V 1
      // 31: aload 4
      // 33: areturn
      // 34: astore 4
      // 36: goto 4d
      // 39: aload 3
      // 3a: ifnull 43
      // 3d: aload 3
      // 3e: invokeinterface android/database/Cursor.close ()V 1
      // 43: aconst_null
      // 44: areturn
      // 45: astore 1
      // 46: goto 95
      // 49: astore 4
      // 4b: aconst_null
      // 4c: astore 3
      // 4d: aload 3
      // 4e: astore 2
      // 4f: ldc "ThumbStreamOpener"
      // 51: bipush 3
      // 52: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // 55: ifeq 88
      // 58: aload 3
      // 59: astore 2
      // 5a: new java/lang/StringBuilder
      // 5d: astore 5
      // 5f: aload 3
      // 60: astore 2
      // 61: aload 5
      // 63: invokespecial java/lang/StringBuilder.<init> ()V
      // 66: aload 3
      // 67: astore 2
      // 68: aload 5
      // 6a: ldc "Failed to query for thumbnail for Uri: "
      // 6c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6f: pop
      // 70: aload 3
      // 71: astore 2
      // 72: aload 5
      // 74: aload 1
      // 75: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 78: pop
      // 79: aload 3
      // 7a: astore 2
      // 7b: ldc "ThumbStreamOpener"
      // 7d: aload 5
      // 7f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 82: aload 4
      // 84: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 87: pop
      // 88: aload 3
      // 89: ifnull 92
      // 8c: aload 3
      // 8d: invokeinterface android/database/Cursor.close ()V 1
      // 92: aconst_null
      // 93: areturn
      // 94: astore 1
      // 95: aload 2
      // 96: ifnull 9f
      // 99: aload 2
      // 9a: invokeinterface android/database/Cursor.close ()V 1
      // 9f: aload 1
      // a0: athrow
   }

   private boolean isValid(File var1) {
      boolean var2;
      if (this.service.exists(var1) && 0L < this.service.length(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   int getOrientation(Uri param1) {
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
      // 06: aconst_null
      // 07: astore 3
      // 08: aload 0
      // 09: getfield com/bumptech/glide/load/data/mediastore/ThumbnailStreamOpener.contentResolver Landroid/content/ContentResolver;
      // 0c: aload 1
      // 0d: invokevirtual android/content/ContentResolver.openInputStream (Landroid/net/Uri;)Ljava/io/InputStream;
      // 10: astore 6
      // 12: aload 6
      // 14: astore 3
      // 15: aload 6
      // 17: astore 4
      // 19: aload 6
      // 1b: astore 5
      // 1d: aload 0
      // 1e: getfield com/bumptech/glide/load/data/mediastore/ThumbnailStreamOpener.parsers Ljava/util/List;
      // 21: aload 6
      // 23: aload 0
      // 24: getfield com/bumptech/glide/load/data/mediastore/ThumbnailStreamOpener.byteArrayPool Lcom/bumptech/glide/load/engine/bitmap_recycle/ArrayPool;
      // 27: invokestatic com/bumptech/glide/load/ImageHeaderParserUtils.getOrientation (Ljava/util/List;Ljava/io/InputStream;Lcom/bumptech/glide/load/engine/bitmap_recycle/ArrayPool;)I
      // 2a: istore 2
      // 2b: aload 6
      // 2d: ifnull 35
      // 30: aload 6
      // 32: invokevirtual java/io/InputStream.close ()V
      // 35: iload 2
      // 36: ireturn
      // 37: astore 1
      // 38: goto 93
      // 3b: astore 6
      // 3d: goto 46
      // 40: astore 6
      // 42: aload 5
      // 44: astore 4
      // 46: aload 4
      // 48: astore 3
      // 49: ldc "ThumbStreamOpener"
      // 4b: bipush 3
      // 4c: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // 4f: ifeq 87
      // 52: aload 4
      // 54: astore 3
      // 55: new java/lang/StringBuilder
      // 58: astore 5
      // 5a: aload 4
      // 5c: astore 3
      // 5d: aload 5
      // 5f: invokespecial java/lang/StringBuilder.<init> ()V
      // 62: aload 4
      // 64: astore 3
      // 65: aload 5
      // 67: ldc "Failed to open uri: "
      // 69: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6c: pop
      // 6d: aload 4
      // 6f: astore 3
      // 70: aload 5
      // 72: aload 1
      // 73: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 76: pop
      // 77: aload 4
      // 79: astore 3
      // 7a: ldc "ThumbStreamOpener"
      // 7c: aload 5
      // 7e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 81: aload 6
      // 83: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 86: pop
      // 87: aload 4
      // 89: ifnull 91
      // 8c: aload 4
      // 8e: invokevirtual java/io/InputStream.close ()V
      // 91: bipush -1
      // 92: ireturn
      // 93: aload 3
      // 94: ifnull 9b
      // 97: aload 3
      // 98: invokevirtual java/io/InputStream.close ()V
      // 9b: aload 1
      // 9c: athrow
      // 9d: astore 1
      // 9e: goto 35
      // a1: astore 1
      // a2: goto 91
      // a5: astore 3
      // a6: goto 9b
   }

   public InputStream open(Uri var1) throws FileNotFoundException {
      String var2 = this.getPath(var1);
      if (TextUtils.isEmpty(var2)) {
         return null;
      } else {
         File var6 = this.service.get(var2);
         if (!this.isValid(var6)) {
            return null;
         } else {
            Uri var7 = Uri.fromFile(var6);

            try {
               return this.contentResolver.openInputStream(var7);
            } catch (NullPointerException var5) {
               StringBuilder var4 = new StringBuilder();
               var4.append("NPE opening uri: ");
               var4.append(var1);
               var4.append(" -> ");
               var4.append(var7);
               throw (FileNotFoundException)new FileNotFoundException(var4.toString()).initCause(var5);
            }
         }
      }
   }
}
