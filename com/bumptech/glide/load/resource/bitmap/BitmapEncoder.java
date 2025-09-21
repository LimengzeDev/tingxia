package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;

public class BitmapEncoder implements ResourceEncoder<Bitmap> {
   public static final Option<CompressFormat> COMPRESSION_FORMAT = Option.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
   public static final Option<Integer> COMPRESSION_QUALITY = Option.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
   private static final String TAG = "BitmapEncoder";
   private final ArrayPool arrayPool;

   @Deprecated
   public BitmapEncoder() {
      this.arrayPool = null;
   }

   public BitmapEncoder(ArrayPool var1) {
      this.arrayPool = var1;
   }

   private CompressFormat getFormat(Bitmap var1, Options var2) {
      CompressFormat var3 = var2.get(COMPRESSION_FORMAT);
      if (var3 != null) {
         return var3;
      } else {
         return var1.hasAlpha() ? CompressFormat.PNG : CompressFormat.JPEG;
      }
   }

   public boolean encode(Resource<Bitmap> param1, File param2, Options param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokeinterface com/bumptech/glide/load/engine/Resource.get ()Ljava/lang/Object; 1
      // 006: checkcast android/graphics/Bitmap
      // 009: astore 13
      // 00b: aload 0
      // 00c: aload 13
      // 00e: aload 3
      // 00f: invokespecial com/bumptech/glide/load/resource/bitmap/BitmapEncoder.getFormat (Landroid/graphics/Bitmap;Lcom/bumptech/glide/load/Options;)Landroid/graphics/Bitmap$CompressFormat;
      // 012: astore 14
      // 014: ldc "encode: [%dx%d] %s"
      // 016: aload 13
      // 018: invokevirtual android/graphics/Bitmap.getWidth ()I
      // 01b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 01e: aload 13
      // 020: invokevirtual android/graphics/Bitmap.getHeight ()I
      // 023: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 026: aload 14
      // 028: invokestatic com/bumptech/glide/util/pool/GlideTrace.beginSectionFormat (Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
      // 02b: invokestatic com/bumptech/glide/util/LogTime.getLogTime ()J
      // 02e: lstore 5
      // 030: aload 3
      // 031: getstatic com/bumptech/glide/load/resource/bitmap/BitmapEncoder.COMPRESSION_QUALITY Lcom/bumptech/glide/load/Option;
      // 034: invokevirtual com/bumptech/glide/load/Options.get (Lcom/bumptech/glide/load/Option;)Ljava/lang/Object;
      // 037: checkcast java/lang/Integer
      // 03a: invokevirtual java/lang/Integer.intValue ()I
      // 03d: istore 4
      // 03f: bipush 0
      // 040: istore 7
      // 042: bipush 0
      // 043: istore 8
      // 045: aconst_null
      // 046: astore 11
      // 048: aconst_null
      // 049: astore 12
      // 04b: aload 12
      // 04d: astore 9
      // 04f: aload 11
      // 051: astore 10
      // 053: new java/io/FileOutputStream
      // 056: astore 1
      // 057: aload 12
      // 059: astore 9
      // 05b: aload 11
      // 05d: astore 10
      // 05f: aload 1
      // 060: aload 2
      // 061: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 064: aload 0
      // 065: getfield com/bumptech/glide/load/resource/bitmap/BitmapEncoder.arrayPool Lcom/bumptech/glide/load/engine/bitmap_recycle/ArrayPool;
      // 068: ifnull 07d
      // 06b: new com/bumptech/glide/load/data/BufferedOutputStream
      // 06e: astore 2
      // 06f: aload 2
      // 070: aload 1
      // 071: aload 0
      // 072: getfield com/bumptech/glide/load/resource/bitmap/BitmapEncoder.arrayPool Lcom/bumptech/glide/load/engine/bitmap_recycle/ArrayPool;
      // 075: invokespecial com/bumptech/glide/load/data/BufferedOutputStream.<init> (Ljava/io/OutputStream;Lcom/bumptech/glide/load/engine/bitmap_recycle/ArrayPool;)V
      // 078: aload 2
      // 079: astore 1
      // 07a: goto 07d
      // 07d: aload 1
      // 07e: astore 9
      // 080: aload 1
      // 081: astore 10
      // 083: aload 13
      // 085: aload 14
      // 087: iload 4
      // 089: aload 1
      // 08a: invokevirtual android/graphics/Bitmap.compress (Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z
      // 08d: pop
      // 08e: aload 1
      // 08f: astore 9
      // 091: aload 1
      // 092: astore 10
      // 094: aload 1
      // 095: invokevirtual java/io/OutputStream.close ()V
      // 098: bipush 1
      // 099: istore 7
      // 09b: aload 1
      // 09c: invokevirtual java/io/OutputStream.close ()V
      // 09f: goto 0da
      // 0a2: astore 2
      // 0a3: aload 1
      // 0a4: astore 9
      // 0a6: aload 2
      // 0a7: astore 1
      // 0a8: goto 14f
      // 0ab: astore 2
      // 0ac: goto 0b7
      // 0af: astore 1
      // 0b0: goto 14f
      // 0b3: astore 2
      // 0b4: aload 10
      // 0b6: astore 1
      // 0b7: aload 1
      // 0b8: astore 9
      // 0ba: ldc "BitmapEncoder"
      // 0bc: bipush 3
      // 0bd: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // 0c0: ifeq 0cf
      // 0c3: aload 1
      // 0c4: astore 9
      // 0c6: ldc "BitmapEncoder"
      // 0c8: ldc "Failed to encode Bitmap"
      // 0ca: aload 2
      // 0cb: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 0ce: pop
      // 0cf: aload 1
      // 0d0: ifnull 0da
      // 0d3: iload 8
      // 0d5: istore 7
      // 0d7: goto 09b
      // 0da: ldc "BitmapEncoder"
      // 0dc: bipush 2
      // 0dd: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // 0e0: ifeq 149
      // 0e3: new java/lang/StringBuilder
      // 0e6: astore 1
      // 0e7: aload 1
      // 0e8: invokespecial java/lang/StringBuilder.<init> ()V
      // 0eb: aload 1
      // 0ec: ldc "Compressed with type: "
      // 0ee: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f1: pop
      // 0f2: aload 1
      // 0f3: aload 14
      // 0f5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0f8: pop
      // 0f9: aload 1
      // 0fa: ldc " of size "
      // 0fc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ff: pop
      // 100: aload 1
      // 101: aload 13
      // 103: invokestatic com/bumptech/glide/util/Util.getBitmapByteSize (Landroid/graphics/Bitmap;)I
      // 106: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 109: pop
      // 10a: aload 1
      // 10b: ldc " in "
      // 10d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 110: pop
      // 111: aload 1
      // 112: lload 5
      // 114: invokestatic com/bumptech/glide/util/LogTime.getElapsedMillis (J)D
      // 117: invokevirtual java/lang/StringBuilder.append (D)Ljava/lang/StringBuilder;
      // 11a: pop
      // 11b: aload 1
      // 11c: ldc ", options format: "
      // 11e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 121: pop
      // 122: aload 1
      // 123: aload 3
      // 124: getstatic com/bumptech/glide/load/resource/bitmap/BitmapEncoder.COMPRESSION_FORMAT Lcom/bumptech/glide/load/Option;
      // 127: invokevirtual com/bumptech/glide/load/Options.get (Lcom/bumptech/glide/load/Option;)Ljava/lang/Object;
      // 12a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 12d: pop
      // 12e: aload 1
      // 12f: ldc ", hasAlpha: "
      // 131: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 134: pop
      // 135: aload 1
      // 136: aload 13
      // 138: invokevirtual android/graphics/Bitmap.hasAlpha ()Z
      // 13b: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 13e: pop
      // 13f: ldc "BitmapEncoder"
      // 141: aload 1
      // 142: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 145: invokestatic android/util/Log.v (Ljava/lang/String;Ljava/lang/String;)I
      // 148: pop
      // 149: invokestatic com/bumptech/glide/util/pool/GlideTrace.endSection ()V
      // 14c: iload 7
      // 14e: ireturn
      // 14f: aload 9
      // 151: ifnull 159
      // 154: aload 9
      // 156: invokevirtual java/io/OutputStream.close ()V
      // 159: aload 1
      // 15a: athrow
      // 15b: astore 1
      // 15c: invokestatic com/bumptech/glide/util/pool/GlideTrace.endSection ()V
      // 15f: aload 1
      // 160: athrow
      // 161: astore 1
      // 162: goto 0da
      // 165: astore 2
      // 166: goto 159
   }

   @Override
   public EncodeStrategy getEncodeStrategy(Options var1) {
      return EncodeStrategy.TRANSFORMED;
   }
}
