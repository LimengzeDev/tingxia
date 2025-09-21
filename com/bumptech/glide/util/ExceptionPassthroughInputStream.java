package com.bumptech.glide.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

public final class ExceptionPassthroughInputStream extends InputStream {
   private static final Queue<ExceptionPassthroughInputStream> POOL = Util.createQueue(0);
   private IOException exception;
   private InputStream wrapped;

   ExceptionPassthroughInputStream() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void clearQueue() {
      Queue var0 = POOL;
      synchronized (var0){} // $VF: monitorenter 

      while (true) {
         Throwable var10000;
         label103: {
            try {
               Queue var1 = POOL;
               if (!var1.isEmpty()) {
                  var1.remove();
                  continue;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label103;
            }

            label96:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label96;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      }
   }

   public static ExceptionPassthroughInputStream obtain(InputStream param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/bumptech/glide/util/ExceptionPassthroughInputStream.POOL Ljava/util/Queue;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aload 1
      // 07: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 0c: checkcast com/bumptech/glide/util/ExceptionPassthroughInputStream
      // 0f: astore 2
      // 10: aload 1
      // 11: monitorexit
      // 12: aload 2
      // 13: astore 1
      // 14: aload 2
      // 15: ifnonnull 20
      // 18: new com/bumptech/glide/util/ExceptionPassthroughInputStream
      // 1b: dup
      // 1c: invokespecial com/bumptech/glide/util/ExceptionPassthroughInputStream.<init> ()V
      // 1f: astore 1
      // 20: aload 1
      // 21: aload 0
      // 22: invokevirtual com/bumptech/glide/util/ExceptionPassthroughInputStream.setInputStream (Ljava/io/InputStream;)V
      // 25: aload 1
      // 26: areturn
      // 27: astore 0
      // 28: aload 1
      // 29: monitorexit
      // 2a: aload 0
      // 2b: athrow
   }

   @Override
   public int available() throws IOException {
      return this.wrapped.available();
   }

   @Override
   public void close() throws IOException {
      this.wrapped.close();
   }

   public IOException getException() {
      return this.exception;
   }

   @Override
   public void mark(int var1) {
      this.wrapped.mark(var1);
   }

   @Override
   public boolean markSupported() {
      return this.wrapped.markSupported();
   }

   @Override
   public int read() throws IOException {
      try {
         return this.wrapped.read();
      } catch (IOException var3) {
         this.exception = var3;
         throw var3;
      }
   }

   @Override
   public int read(byte[] var1) throws IOException {
      try {
         return this.wrapped.read(var1);
      } catch (IOException var3) {
         this.exception = var3;
         throw var3;
      }
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      try {
         return this.wrapped.read(var1, var2, var3);
      } catch (IOException var4) {
         this.exception = var4;
         throw var4;
      }
   }

   public void release() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aconst_null
      // 02: putfield com/bumptech/glide/util/ExceptionPassthroughInputStream.exception Ljava/io/IOException;
      // 05: aload 0
      // 06: aconst_null
      // 07: putfield com/bumptech/glide/util/ExceptionPassthroughInputStream.wrapped Ljava/io/InputStream;
      // 0a: getstatic com/bumptech/glide/util/ExceptionPassthroughInputStream.POOL Ljava/util/Queue;
      // 0d: astore 2
      // 0e: aload 2
      // 0f: monitorenter
      // 10: aload 2
      // 11: aload 0
      // 12: invokeinterface java/util/Queue.offer (Ljava/lang/Object;)Z 2
      // 17: pop
      // 18: aload 2
      // 19: monitorexit
      // 1a: return
      // 1b: astore 1
      // 1c: aload 2
      // 1d: monitorexit
      // 1e: aload 1
      // 1f: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void reset() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.wrapped.reset();
      } finally {
         // $VF: monitorexit
      }
   }

   void setInputStream(InputStream var1) {
      this.wrapped = var1;
   }

   @Override
   public long skip(long var1) throws IOException {
      try {
         return this.wrapped.skip(var1);
      } catch (IOException var4) {
         this.exception = var4;
         throw var4;
      }
   }
}
