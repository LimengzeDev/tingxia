package com.bumptech.glide.load.model;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.InputStream;

public class StreamEncoder implements Encoder<InputStream> {
   private static final String TAG = "StreamEncoder";
   private final ArrayPool byteArrayPool;

   public StreamEncoder(ArrayPool var1) {
      this.byteArrayPool = var1;
   }

   public boolean encode(InputStream param1, File param2, Options param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/bumptech/glide/load/model/StreamEncoder.byteArrayPool Lcom/bumptech/glide/load/engine/bitmap_recycle/ArrayPool;
      // 04: ldc 65536
      // 06: ldc [B
      // 08: invokeinterface com/bumptech/glide/load/engine/bitmap_recycle/ArrayPool.get (ILjava/lang/Class;)Ljava/lang/Object; 3
      // 0d: checkcast [B
      // 10: astore 11
      // 12: bipush 0
      // 13: istore 7
      // 15: bipush 0
      // 16: istore 6
      // 18: aconst_null
      // 19: astore 9
      // 1b: aconst_null
      // 1c: astore 10
      // 1e: aload 10
      // 20: astore 3
      // 21: new java/io/FileOutputStream
      // 24: astore 8
      // 26: aload 10
      // 28: astore 3
      // 29: aload 8
      // 2b: aload 2
      // 2c: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 2f: aload 1
      // 30: aload 11
      // 32: invokevirtual java/io/InputStream.read ([B)I
      // 35: istore 4
      // 37: iload 4
      // 39: bipush -1
      // 3a: if_icmpeq 4a
      // 3d: aload 8
      // 3f: aload 11
      // 41: bipush 0
      // 42: iload 4
      // 44: invokevirtual java/io/OutputStream.write ([BII)V
      // 47: goto 2f
      // 4a: aload 8
      // 4c: invokevirtual java/io/OutputStream.close ()V
      // 4f: bipush 1
      // 50: istore 5
      // 52: bipush 1
      // 53: istore 6
      // 55: aload 8
      // 57: invokevirtual java/io/OutputStream.close ()V
      // 5a: iload 6
      // 5c: istore 5
      // 5e: goto a1
      // 61: astore 1
      // 62: aload 8
      // 64: astore 3
      // 65: goto af
      // 68: astore 2
      // 69: aload 8
      // 6b: astore 1
      // 6c: goto 77
      // 6f: astore 1
      // 70: goto af
      // 73: astore 2
      // 74: aload 9
      // 76: astore 1
      // 77: aload 1
      // 78: astore 3
      // 79: ldc "StreamEncoder"
      // 7b: bipush 3
      // 7c: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // 7f: ifeq 8d
      // 82: aload 1
      // 83: astore 3
      // 84: ldc "StreamEncoder"
      // 86: ldc "Failed to encode data onto the OutputStream"
      // 88: aload 2
      // 89: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 8c: pop
      // 8d: iload 6
      // 8f: istore 5
      // 91: aload 1
      // 92: ifnull a1
      // 95: iload 7
      // 97: istore 5
      // 99: aload 1
      // 9a: invokevirtual java/io/OutputStream.close ()V
      // 9d: iload 6
      // 9f: istore 5
      // a1: aload 0
      // a2: getfield com/bumptech/glide/load/model/StreamEncoder.byteArrayPool Lcom/bumptech/glide/load/engine/bitmap_recycle/ArrayPool;
      // a5: aload 11
      // a7: invokeinterface com/bumptech/glide/load/engine/bitmap_recycle/ArrayPool.put (Ljava/lang/Object;)V 2
      // ac: iload 5
      // ae: ireturn
      // af: aload 3
      // b0: ifnull b7
      // b3: aload 3
      // b4: invokevirtual java/io/OutputStream.close ()V
      // b7: aload 0
      // b8: getfield com/bumptech/glide/load/model/StreamEncoder.byteArrayPool Lcom/bumptech/glide/load/engine/bitmap_recycle/ArrayPool;
      // bb: aload 11
      // bd: invokeinterface com/bumptech/glide/load/engine/bitmap_recycle/ArrayPool.put (Ljava/lang/Object;)V 2
      // c2: aload 1
      // c3: athrow
      // c4: astore 1
      // c5: goto a1
      // c8: astore 2
      // c9: goto b7
   }
}
