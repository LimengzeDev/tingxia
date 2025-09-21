package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayDeque;

public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends DecoderOutputBuffer, E extends DecoderException> implements Decoder<I, O, E> {
   private int availableInputBufferCount;
   private final I[] availableInputBuffers;
   private int availableOutputBufferCount;
   private final O[] availableOutputBuffers;
   private final Thread decodeThread;
   private I dequeuedInputBuffer;
   private E exception;
   private boolean flushed;
   private final Object lock = new Object();
   private final ArrayDeque<I> queuedInputBuffers = new ArrayDeque();
   private final ArrayDeque<O> queuedOutputBuffers = new ArrayDeque();
   private boolean released;
   private int skippedOutputBufferCount;

   protected SimpleDecoder(I[] var1, O[] var2) {
      this.availableInputBuffers = (I[])var1;
      this.availableInputBufferCount = var1.length;
      byte var4 = 0;

      for (int var3 = 0; var3 < this.availableInputBufferCount; var3++) {
         this.availableInputBuffers[var3] = this.createInputBuffer();
      }

      this.availableOutputBuffers = (O[])var2;
      this.availableOutputBufferCount = var2.length;

      for (int var6 = var4; var6 < this.availableOutputBufferCount; var6++) {
         this.availableOutputBuffers[var6] = this.createOutputBuffer();
      }

      Thread var5 = new Thread(this, "ExoPlayer:SimpleDecoder") {
         final SimpleDecoder this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.run();
         }
      };
      this.decodeThread = var5;
      var5.start();
   }

   private boolean canDecodeBuffer() {
      boolean var1;
      if (!this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean decode() throws InterruptedException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.lock Ljava/lang/Object;
      // 004: astore 3
      // 005: aload 3
      // 006: monitorenter
      // 007: aload 0
      // 008: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.released Z
      // 00b: ifne 01f
      // 00e: aload 0
      // 00f: invokespecial com/google/android/exoplayer2/decoder/SimpleDecoder.canDecodeBuffer ()Z
      // 012: ifne 01f
      // 015: aload 0
      // 016: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.lock Ljava/lang/Object;
      // 019: invokevirtual java/lang/Object.wait ()V
      // 01c: goto 007
      // 01f: aload 0
      // 020: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.released Z
      // 023: ifeq 02a
      // 026: aload 3
      // 027: monitorexit
      // 028: bipush 0
      // 029: ireturn
      // 02a: aload 0
      // 02b: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.queuedInputBuffers Ljava/util/ArrayDeque;
      // 02e: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 031: checkcast com/google/android/exoplayer2/decoder/DecoderInputBuffer
      // 034: astore 4
      // 036: aload 0
      // 037: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.availableOutputBuffers [Lcom/google/android/exoplayer2/decoder/DecoderOutputBuffer;
      // 03a: astore 5
      // 03c: aload 0
      // 03d: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.availableOutputBufferCount I
      // 040: bipush 1
      // 041: isub
      // 042: istore 1
      // 043: aload 0
      // 044: iload 1
      // 045: putfield com/google/android/exoplayer2/decoder/SimpleDecoder.availableOutputBufferCount I
      // 048: aload 5
      // 04a: iload 1
      // 04b: aaload
      // 04c: astore 5
      // 04e: aload 0
      // 04f: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.flushed Z
      // 052: istore 2
      // 053: aload 0
      // 054: bipush 0
      // 055: putfield com/google/android/exoplayer2/decoder/SimpleDecoder.flushed Z
      // 058: aload 3
      // 059: monitorexit
      // 05a: aload 4
      // 05c: invokevirtual com/google/android/exoplayer2/decoder/DecoderInputBuffer.isEndOfStream ()Z
      // 05f: ifeq 06b
      // 062: aload 5
      // 064: bipush 4
      // 065: invokevirtual com/google/android/exoplayer2/decoder/DecoderOutputBuffer.addFlag (I)V
      // 068: goto 0b5
      // 06b: aload 4
      // 06d: invokevirtual com/google/android/exoplayer2/decoder/DecoderInputBuffer.isDecodeOnly ()Z
      // 070: ifeq 07a
      // 073: aload 5
      // 075: ldc -2147483648
      // 077: invokevirtual com/google/android/exoplayer2/decoder/DecoderOutputBuffer.addFlag (I)V
      // 07a: aload 0
      // 07b: aload 4
      // 07d: aload 5
      // 07f: iload 2
      // 080: invokevirtual com/google/android/exoplayer2/decoder/SimpleDecoder.decode (Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;Lcom/google/android/exoplayer2/decoder/DecoderOutputBuffer;Z)Lcom/google/android/exoplayer2/decoder/DecoderException;
      // 083: astore 3
      // 084: goto 098
      // 087: astore 3
      // 088: aload 0
      // 089: aload 3
      // 08a: invokevirtual com/google/android/exoplayer2/decoder/SimpleDecoder.createUnexpectedDecodeException (Ljava/lang/Throwable;)Lcom/google/android/exoplayer2/decoder/DecoderException;
      // 08d: astore 3
      // 08e: goto 098
      // 091: astore 3
      // 092: aload 0
      // 093: aload 3
      // 094: invokevirtual com/google/android/exoplayer2/decoder/SimpleDecoder.createUnexpectedDecodeException (Ljava/lang/Throwable;)Lcom/google/android/exoplayer2/decoder/DecoderException;
      // 097: astore 3
      // 098: aload 3
      // 099: ifnull 0b5
      // 09c: aload 0
      // 09d: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.lock Ljava/lang/Object;
      // 0a0: astore 4
      // 0a2: aload 4
      // 0a4: monitorenter
      // 0a5: aload 0
      // 0a6: aload 3
      // 0a7: putfield com/google/android/exoplayer2/decoder/SimpleDecoder.exception Lcom/google/android/exoplayer2/decoder/DecoderException;
      // 0aa: aload 4
      // 0ac: monitorexit
      // 0ad: bipush 0
      // 0ae: ireturn
      // 0af: astore 3
      // 0b0: aload 4
      // 0b2: monitorexit
      // 0b3: aload 3
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.lock Ljava/lang/Object;
      // 0b9: astore 3
      // 0ba: aload 3
      // 0bb: monitorenter
      // 0bc: aload 0
      // 0bd: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.flushed Z
      // 0c0: ifeq 0cb
      // 0c3: aload 5
      // 0c5: invokevirtual com/google/android/exoplayer2/decoder/DecoderOutputBuffer.release ()V
      // 0c8: goto 0fc
      // 0cb: aload 5
      // 0cd: invokevirtual com/google/android/exoplayer2/decoder/DecoderOutputBuffer.isDecodeOnly ()Z
      // 0d0: ifeq 0e5
      // 0d3: aload 0
      // 0d4: aload 0
      // 0d5: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.skippedOutputBufferCount I
      // 0d8: bipush 1
      // 0d9: iadd
      // 0da: putfield com/google/android/exoplayer2/decoder/SimpleDecoder.skippedOutputBufferCount I
      // 0dd: aload 5
      // 0df: invokevirtual com/google/android/exoplayer2/decoder/DecoderOutputBuffer.release ()V
      // 0e2: goto 0fc
      // 0e5: aload 5
      // 0e7: aload 0
      // 0e8: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.skippedOutputBufferCount I
      // 0eb: putfield com/google/android/exoplayer2/decoder/DecoderOutputBuffer.skippedOutputBufferCount I
      // 0ee: aload 0
      // 0ef: bipush 0
      // 0f0: putfield com/google/android/exoplayer2/decoder/SimpleDecoder.skippedOutputBufferCount I
      // 0f3: aload 0
      // 0f4: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.queuedOutputBuffers Ljava/util/ArrayDeque;
      // 0f7: aload 5
      // 0f9: invokevirtual java/util/ArrayDeque.addLast (Ljava/lang/Object;)V
      // 0fc: aload 0
      // 0fd: aload 4
      // 0ff: invokespecial com/google/android/exoplayer2/decoder/SimpleDecoder.releaseInputBufferInternal (Lcom/google/android/exoplayer2/decoder/DecoderInputBuffer;)V
      // 102: aload 3
      // 103: monitorexit
      // 104: bipush 1
      // 105: ireturn
      // 106: astore 4
      // 108: aload 3
      // 109: monitorexit
      // 10a: aload 4
      // 10c: athrow
      // 10d: astore 4
      // 10f: aload 3
      // 110: monitorexit
      // 111: aload 4
      // 113: athrow
   }

   private void maybeNotifyDecodeLoop() {
      if (this.canDecodeBuffer()) {
         this.lock.notify();
      }
   }

   private void maybeThrowException() throws E {
      DecoderException var1 = this.exception;
      if (var1 != null) {
         throw var1;
      }
   }

   private void releaseInputBufferInternal(I var1) {
      var1.clear();
      DecoderInputBuffer[] var3 = this.availableInputBuffers;
      int var2 = this.availableInputBufferCount++;
      var3[var2] = var1;
   }

   private void releaseOutputBufferInternal(O var1) {
      var1.clear();
      DecoderOutputBuffer[] var3 = this.availableOutputBuffers;
      int var2 = this.availableOutputBufferCount++;
      var3[var2] = var1;
   }

   private void run() {
      boolean var1;
      do {
         try {
            var1 = this.decode();
         } catch (InterruptedException var3) {
            throw new IllegalStateException(var3);
         }
      } while (var1);
   }

   protected abstract I createInputBuffer();

   protected abstract O createOutputBuffer();

   protected abstract E createUnexpectedDecodeException(Throwable var1);

   protected abstract E decode(I var1, O var2, boolean var3);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final I dequeueInputBuffer() throws E {
      Object var4 = this.lock;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label273: {
         boolean var2;
         label268: {
            label267: {
               try {
                  this.maybeThrowException();
                  if (this.dequeuedInputBuffer == null) {
                     break label267;
                  }
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var10001 = false;
                  break label273;
               }

               var2 = false;
               break label268;
            }

            var2 = true;
         }

         int var1;
         try {
            Assertions.checkState(var2);
            var1 = this.availableInputBufferCount;
         } catch (Throwable var45) {
            var10000 = var45;
            boolean var50 = false;
            break label273;
         }

         DecoderInputBuffer var3;
         if (var1 == 0) {
            var3 = null;
         } else {
            try {
               var3 = this.availableInputBuffers;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var51 = false;
               break label273;
            }

            var1--;

            try {
               this.availableInputBufferCount = var1;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var52 = false;
               break label273;
            }

            var3 = var3[var1];
         }

         label250:
         try {
            this.dequeuedInputBuffer = (I)var3;
            // $VF: monitorexit
            return (I)var3;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var53 = false;
            break label250;
         }
      }

      while (true) {
         Throwable var49 = var10000;

         try {
            // $VF: monitorexit
            throw var49;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var54 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final O dequeueOutputBuffer() throws E {
      Object var1 = this.lock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            this.maybeThrowException();
            if (this.queuedOutputBuffers.isEmpty()) {
               // $VF: monitorexit
               return null;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label91:
         try {
            DecoderOutputBuffer var15 = this.queuedOutputBuffers.removeFirst();
            // $VF: monitorexit
            return (O)var15;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label91;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void flush() {
      Object var1 = this.lock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label280: {
         DecoderInputBuffer var2;
         try {
            this.flushed = true;
            this.skippedOutputBufferCount = 0;
            var2 = this.dequeuedInputBuffer;
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var10001 = false;
            break label280;
         }

         if (var2 != null) {
            try {
               this.releaseInputBufferInternal((I)var2);
               this.dequeuedInputBuffer = null;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var46 = false;
               break label280;
            }
         }

         while (true) {
            try {
               if (this.queuedInputBuffers.isEmpty()) {
                  break;
               }

               this.releaseInputBufferInternal(this.queuedInputBuffers.removeFirst());
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var47 = false;
               break label280;
            }
         }

         while (true) {
            try {
               if (this.queuedOutputBuffers.isEmpty()) {
                  break;
               }

               this.queuedOutputBuffers.removeFirst().release();
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var48 = false;
               break label280;
            }
         }

         label255:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var49 = false;
            break label255;
         }
      }

      while (true) {
         Throwable var45 = var10000;

         try {
            // $VF: monitorexit
            throw var45;
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var50 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void queueInputBuffer(I var1) throws E {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var2;
         label100: {
            label99: {
               try {
                  this.maybeThrowException();
                  if (var1 == this.dequeuedInputBuffer) {
                     break label99;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label101;
               }

               var2 = false;
               break label100;
            }

            var2 = true;
         }

         label93:
         try {
            Assertions.checkArgument(var2);
            this.queuedInputBuffers.addLast((I)var1);
            this.maybeNotifyDecodeLoop();
            this.dequeuedInputBuffer = null;
            // $VF: monitorexit
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   @Override
   public void release() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.lock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: bipush 1
      // 09: putfield com/google/android/exoplayer2/decoder/SimpleDecoder.released Z
      // 0c: aload 0
      // 0d: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.lock Ljava/lang/Object;
      // 10: invokevirtual java/lang/Object.notify ()V
      // 13: aload 1
      // 14: monitorexit
      // 15: aload 0
      // 16: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.decodeThread Ljava/lang/Thread;
      // 19: invokevirtual java/lang/Thread.join ()V
      // 1c: goto 26
      // 1f: astore 1
      // 20: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 23: invokevirtual java/lang/Thread.interrupt ()V
      // 26: return
      // 27: astore 2
      // 28: aload 1
      // 29: monitorexit
      // 2a: aload 2
      // 2b: athrow
   }

   protected void releaseOutputBuffer(O param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/decoder/SimpleDecoder.lock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: invokespecial com/google/android/exoplayer2/decoder/SimpleDecoder.releaseOutputBufferInternal (Lcom/google/android/exoplayer2/decoder/DecoderOutputBuffer;)V
      // 0c: aload 0
      // 0d: invokespecial com/google/android/exoplayer2/decoder/SimpleDecoder.maybeNotifyDecodeLoop ()V
      // 10: aload 2
      // 11: monitorexit
      // 12: return
      // 13: astore 1
      // 14: aload 2
      // 15: monitorexit
      // 16: aload 1
      // 17: athrow
   }

   protected final void setInitialInputBufferSize(int var1) {
      int var3 = this.availableInputBufferCount;
      int var4 = this.availableInputBuffers.length;
      int var2 = 0;
      boolean var5;
      if (var3 == var4) {
         var5 = true;
      } else {
         var5 = false;
      }

      Assertions.checkState(var5);
      DecoderInputBuffer[] var6 = this.availableInputBuffers;

      for (int var7 = var6.length; var2 < var7; var2++) {
         var6[var2].ensureSpaceForWrite(var1);
      }
   }
}
