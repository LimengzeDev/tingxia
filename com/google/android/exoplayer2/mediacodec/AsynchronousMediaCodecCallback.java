package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec.Callback;
import android.media.MediaCodec.CodecException;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayDeque;

final class AsynchronousMediaCodecCallback extends Callback {
   private final IntArrayQueue availableInputBuffers;
   private final IntArrayQueue availableOutputBuffers;
   private final ArrayDeque<BufferInfo> bufferInfos;
   private final HandlerThread callbackThread;
   private MediaFormat currentFormat;
   private final ArrayDeque<MediaFormat> formats;
   private Handler handler;
   private IllegalStateException internalException;
   private final Object lock = new Object();
   private CodecException mediaCodecException;
   private long pendingFlushCount;
   private MediaFormat pendingOutputFormat;
   private boolean shutDown;

   AsynchronousMediaCodecCallback(HandlerThread var1) {
      this.callbackThread = var1;
      this.availableInputBuffers = new IntArrayQueue();
      this.availableOutputBuffers = new IntArrayQueue();
      this.bufferInfos = new ArrayDeque<>();
      this.formats = new ArrayDeque<>();
   }

   private void addOutputFormat(MediaFormat var1) {
      this.availableOutputBuffers.add(-2);
      this.formats.add(var1);
   }

   private void flushInternal() {
      if (!this.formats.isEmpty()) {
         this.pendingOutputFormat = this.formats.getLast();
      }

      this.availableInputBuffers.clear();
      this.availableOutputBuffers.clear();
      this.bufferInfos.clear();
      this.formats.clear();
      this.mediaCodecException = null;
   }

   private boolean isFlushingOrShutdown() {
      boolean var1;
      if (this.pendingFlushCount <= 0L && !this.shutDown) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void maybeThrowException() {
      this.maybeThrowInternalException();
      this.maybeThrowMediaCodecException();
   }

   private void maybeThrowInternalException() {
      IllegalStateException var1 = this.internalException;
      if (var1 != null) {
         this.internalException = null;
         throw var1;
      }
   }

   private void maybeThrowMediaCodecException() {
      CodecException var1 = this.mediaCodecException;
      if (var1 != null) {
         this.mediaCodecException = null;
         throw var1;
      }
   }

   private void onFlushCompleted(MediaCodec param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.lock Ljava/lang/Object;
      // 04: astore 4
      // 06: aload 4
      // 08: monitorenter
      // 09: aload 0
      // 0a: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.shutDown Z
      // 0d: ifeq 14
      // 10: aload 4
      // 12: monitorexit
      // 13: return
      // 14: aload 0
      // 15: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.pendingFlushCount J
      // 18: lconst_1
      // 19: lsub
      // 1a: lstore 2
      // 1b: aload 0
      // 1c: lload 2
      // 1d: putfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.pendingFlushCount J
      // 20: lload 2
      // 21: lconst_0
      // 22: lcmp
      // 23: ifle 2a
      // 26: aload 4
      // 28: monitorexit
      // 29: return
      // 2a: lload 2
      // 2b: lconst_0
      // 2c: lcmp
      // 2d: ifge 41
      // 30: new java/lang/IllegalStateException
      // 33: astore 1
      // 34: aload 1
      // 35: invokespecial java/lang/IllegalStateException.<init> ()V
      // 38: aload 0
      // 39: aload 1
      // 3a: invokespecial com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.setInternalException (Ljava/lang/IllegalStateException;)V
      // 3d: aload 4
      // 3f: monitorexit
      // 40: return
      // 41: aload 0
      // 42: invokespecial com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.flushInternal ()V
      // 45: aload 1
      // 46: ifnull 6a
      // 49: aload 1
      // 4a: invokevirtual android/media/MediaCodec.start ()V
      // 4d: goto 6a
      // 50: astore 5
      // 52: new java/lang/IllegalStateException
      // 55: astore 1
      // 56: aload 1
      // 57: aload 5
      // 59: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/Throwable;)V
      // 5c: aload 0
      // 5d: aload 1
      // 5e: invokespecial com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.setInternalException (Ljava/lang/IllegalStateException;)V
      // 61: goto 6a
      // 64: astore 1
      // 65: aload 0
      // 66: aload 1
      // 67: invokespecial com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.setInternalException (Ljava/lang/IllegalStateException;)V
      // 6a: aload 4
      // 6c: monitorexit
      // 6d: return
      // 6e: astore 1
      // 6f: aload 4
      // 71: monitorexit
      // 72: aload 1
      // 73: athrow
   }

   private void setInternalException(IllegalStateException param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.lock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: putfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.internalException Ljava/lang/IllegalStateException;
      // 0c: aload 2
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 1
      // 10: aload 2
      // 11: monitorexit
      // 12: aload 1
      // 13: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int dequeueInputBufferIndex() {
      Object var4 = this.lock;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label226: {
         boolean var2;
         try {
            var2 = this.isFlushingOrShutdown();
         } catch (Throwable var46) {
            var10000 = var46;
            boolean var10001 = false;
            break label226;
         }

         int var1 = -1;
         if (var2) {
            label211:
            try {
               // $VF: monitorexit
               return -1;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var47 = false;
               break label211;
            }
         } else {
            label230: {
               label220: {
                  try {
                     this.maybeThrowException();
                     if (this.availableInputBuffers.isEmpty()) {
                        break label220;
                     }
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var48 = false;
                     break label230;
                  }

                  try {
                     var1 = this.availableInputBuffers.remove();
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var49 = false;
                     break label230;
                  }
               }

               label213:
               try {
                  // $VF: monitorexit
                  return var1;
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var50 = false;
                  break label213;
               }
            }
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var51 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int dequeueOutputBufferIndex(BufferInfo var1) {
      Object var3 = this.lock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label313: {
         try {
            if (this.isFlushingOrShutdown()) {
               // $VF: monitorexit
               return -1;
            }
         } catch (Throwable var59) {
            var10000 = var59;
            boolean var10001 = false;
            break label313;
         }

         try {
            this.maybeThrowException();
            if (this.availableOutputBuffers.isEmpty()) {
               // $VF: monitorexit
               return -1;
            }
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var62 = false;
            break label313;
         }

         int var2;
         try {
            var2 = this.availableOutputBuffers.remove();
         } catch (Throwable var58) {
            var10000 = var58;
            boolean var63 = false;
            break label313;
         }

         if (var2 >= 0) {
            try {
               Assertions.checkStateNotNull(this.currentFormat);
               BufferInfo var4 = this.bufferInfos.remove();
               var1.set(var4.offset, var4.size, var4.presentationTimeUs, var4.flags);
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var64 = false;
               break label313;
            }
         } else if (var2 == -2) {
            try {
               this.currentFormat = this.formats.remove();
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var65 = false;
               break label313;
            }
         }

         label290:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var55) {
            var10000 = var55;
            boolean var66 = false;
            break label290;
         }
      }

      while (true) {
         Throwable var61 = var10000;

         try {
            // $VF: monitorexit
            throw var61;
         } catch (Throwable var54) {
            var10000 = var54;
            boolean var67 = false;
            continue;
         }
      }
   }

   public void flush(MediaCodec param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.lock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.pendingFlushCount J
      // 0c: lconst_1
      // 0d: ladd
      // 0e: putfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.pendingFlushCount J
      // 11: aload 0
      // 12: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.handler Landroid/os/Handler;
      // 15: invokestatic com/google/android/exoplayer2/util/Util.castNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 18: checkcast android/os/Handler
      // 1b: astore 3
      // 1c: new com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback$$ExternalSyntheticLambda0
      // 1f: astore 4
      // 21: aload 4
      // 23: aload 0
      // 24: aload 1
      // 25: invokespecial com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback$$ExternalSyntheticLambda0.<init> (Lcom/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback;Landroid/media/MediaCodec;)V
      // 28: aload 3
      // 29: aload 4
      // 2b: invokevirtual android/os/Handler.post (Ljava/lang/Runnable;)Z
      // 2e: pop
      // 2f: aload 2
      // 30: monitorexit
      // 31: return
      // 32: astore 1
      // 33: aload 2
      // 34: monitorexit
      // 35: aload 1
      // 36: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public MediaFormat getOutputFormat() {
      Object var1 = this.lock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         MediaFormat var2;
         try {
            var2 = this.currentFormat;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label115;
         }

         if (var2 != null) {
            label109:
            try {
               // $VF: monitorexit
               return var2;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var25 = false;
               break label109;
            }
         } else {
            label111:
            try {
               IllegalStateException var24 = new IllegalStateException();
               throw var24;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label111;
            }
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var27 = false;
            continue;
         }
      }
   }

   public void initialize(MediaCodec var1) {
      boolean var2;
      if (this.handler == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      this.callbackThread.start();
      Handler var3 = new Handler(this.callbackThread.getLooper());
      var1.setCallback(this, var3);
      this.handler = var3;
   }

   public void onError(MediaCodec param1, CodecException param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.lock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 2
      // 09: putfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.mediaCodecException Landroid/media/MediaCodec$CodecException;
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 2
      // 10: aload 1
      // 11: monitorexit
      // 12: aload 2
      // 13: athrow
   }

   public void onInputBufferAvailable(MediaCodec param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.lock Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.availableInputBuffers Lcom/google/android/exoplayer2/mediacodec/IntArrayQueue;
      // 0b: iload 2
      // 0c: invokevirtual com/google/android/exoplayer2/mediacodec/IntArrayQueue.add (I)V
      // 0f: aload 3
      // 10: monitorexit
      // 11: return
      // 12: astore 1
      // 13: aload 3
      // 14: monitorexit
      // 15: aload 1
      // 16: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void onOutputBufferAvailable(MediaCodec var1, int var2, BufferInfo var3) {
      Object var25 = this.lock;
      synchronized (var25){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         MediaFormat var4;
         try {
            var4 = this.pendingOutputFormat;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label128;
         }

         if (var4 != null) {
            try {
               this.addOutputFormat(var4);
               this.pendingOutputFormat = null;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var27 = false;
               break label128;
            }
         }

         label117:
         try {
            this.availableOutputBuffers.add(var2);
            this.bufferInfos.add(var3);
            // $VF: monitorexit
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var28 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var29 = false;
            continue;
         }
      }
   }

   public void onOutputFormatChanged(MediaCodec param1, MediaFormat param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.lock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 2
      // 09: invokespecial com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.addOutputFormat (Landroid/media/MediaFormat;)V
      // 0c: aload 0
      // 0d: aconst_null
      // 0e: putfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.pendingOutputFormat Landroid/media/MediaFormat;
      // 11: aload 1
      // 12: monitorexit
      // 13: return
      // 14: astore 2
      // 15: aload 1
      // 16: monitorexit
      // 17: aload 2
      // 18: athrow
   }

   public void shutdown() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.lock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: bipush 1
      // 09: putfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.shutDown Z
      // 0c: aload 0
      // 0d: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.callbackThread Landroid/os/HandlerThread;
      // 10: invokevirtual android/os/HandlerThread.quit ()Z
      // 13: pop
      // 14: aload 0
      // 15: invokespecial com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecCallback.flushInternal ()V
      // 18: aload 1
      // 19: monitorexit
      // 1a: return
      // 1b: astore 2
      // 1c: aload 1
      // 1d: monitorexit
      // 1e: aload 2
      // 1f: athrow
   }
}
