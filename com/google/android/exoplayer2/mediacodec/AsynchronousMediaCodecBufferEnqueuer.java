package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCodec.CryptoInfo.Pattern;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

class AsynchronousMediaCodecBufferEnqueuer {
   private static final ArrayDeque<AsynchronousMediaCodecBufferEnqueuer.MessageParams> MESSAGE_PARAMS_INSTANCE_POOL = new ArrayDeque<>();
   private static final int MSG_OPEN_CV = 2;
   private static final int MSG_QUEUE_INPUT_BUFFER = 0;
   private static final int MSG_QUEUE_SECURE_INPUT_BUFFER = 1;
   private static final Object QUEUE_SECURE_LOCK = new Object();
   private final MediaCodec codec;
   private final ConditionVariable conditionVariable;
   private Handler handler;
   private final HandlerThread handlerThread;
   private final AtomicReference<RuntimeException> pendingRuntimeException;
   private boolean started;

   public AsynchronousMediaCodecBufferEnqueuer(MediaCodec var1, HandlerThread var2) {
      this(var1, var2, new ConditionVariable());
   }

   AsynchronousMediaCodecBufferEnqueuer(MediaCodec var1, HandlerThread var2, ConditionVariable var3) {
      this.codec = var1;
      this.handlerThread = var2;
      this.conditionVariable = var3;
      this.pendingRuntimeException = new AtomicReference<>();
   }

   private void blockUntilHandlerThreadIsIdle() throws InterruptedException {
      this.conditionVariable.close();
      ((Handler)Assertions.checkNotNull(this.handler)).obtainMessage(2).sendToTarget();
      this.conditionVariable.block();
   }

   private static void copy(CryptoInfo var0, android.media.MediaCodec.CryptoInfo var1) {
      var1.numSubSamples = var0.numSubSamples;
      var1.numBytesOfClearData = copy(var0.numBytesOfClearData, var1.numBytesOfClearData);
      var1.numBytesOfEncryptedData = copy(var0.numBytesOfEncryptedData, var1.numBytesOfEncryptedData);
      var1.key = (byte[])Assertions.checkNotNull(copy(var0.key, var1.key));
      var1.iv = (byte[])Assertions.checkNotNull(copy(var0.iv, var1.iv));
      var1.mode = var0.mode;
      if (Util.SDK_INT >= 24) {
         var1.setPattern(new Pattern(var0.encryptedBlocks, var0.clearBlocks));
      }
   }

   private static byte[] copy(byte[] var0, byte[] var1) {
      if (var0 == null) {
         return var1;
      } else if (var1 != null && var1.length >= var0.length) {
         System.arraycopy(var0, 0, var1, 0, var0.length);
         return var1;
      } else {
         return Arrays.copyOf(var0, var0.length);
      }
   }

   private static int[] copy(int[] var0, int[] var1) {
      if (var0 == null) {
         return var1;
      } else if (var1 != null && var1.length >= var0.length) {
         System.arraycopy(var0, 0, var1, 0, var0.length);
         return var1;
      } else {
         return Arrays.copyOf(var0, var0.length);
      }
   }

   private void doHandleMessage(Message var1) {
      int var2 = var1.what;
      Object var3 = null;
      AsynchronousMediaCodecBufferEnqueuer.MessageParams var4;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               this.pendingRuntimeException.compareAndSet(null, new IllegalStateException(String.valueOf(var1.what)));
               var4 = (AsynchronousMediaCodecBufferEnqueuer.MessageParams)var3;
            } else {
               this.conditionVariable.open();
               var4 = (AsynchronousMediaCodecBufferEnqueuer.MessageParams)var3;
            }
         } else {
            var4 = (AsynchronousMediaCodecBufferEnqueuer.MessageParams)var1.obj;
            this.doQueueSecureInputBuffer(var4.index, var4.offset, var4.cryptoInfo, var4.presentationTimeUs, var4.flags);
         }
      } else {
         var4 = (AsynchronousMediaCodecBufferEnqueuer.MessageParams)var1.obj;
         this.doQueueInputBuffer(var4.index, var4.offset, var4.size, var4.presentationTimeUs, var4.flags);
      }

      if (var4 != null) {
         recycleMessageParams(var4);
      }
   }

   private void doQueueInputBuffer(int var1, int var2, int var3, long var4, int var6) {
      try {
         this.codec.queueInputBuffer(var1, var2, var3, var4, var6);
      } catch (RuntimeException var8) {
         this.pendingRuntimeException.compareAndSet(null, var8);
      }
   }

   private void doQueueSecureInputBuffer(int param1, int param2, android.media.MediaCodec.CryptoInfo param3, long param4, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecBufferEnqueuer.QUEUE_SECURE_LOCK Ljava/lang/Object;
      // 03: astore 7
      // 05: aload 7
      // 07: monitorenter
      // 08: aload 0
      // 09: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecBufferEnqueuer.codec Landroid/media/MediaCodec;
      // 0c: iload 1
      // 0d: iload 2
      // 0e: aload 3
      // 0f: lload 4
      // 11: iload 6
      // 13: invokevirtual android/media/MediaCodec.queueSecureInputBuffer (IILandroid/media/MediaCodec$CryptoInfo;JI)V
      // 16: aload 7
      // 18: monitorexit
      // 19: goto 2d
      // 1c: astore 3
      // 1d: aload 7
      // 1f: monitorexit
      // 20: aload 3
      // 21: athrow
      // 22: astore 3
      // 23: aload 0
      // 24: getfield com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecBufferEnqueuer.pendingRuntimeException Ljava/util/concurrent/atomic/AtomicReference;
      // 27: aconst_null
      // 28: aload 3
      // 29: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 2c: pop
      // 2d: return
   }

   private void flushHandlerThread() throws InterruptedException {
      ((Handler)Assertions.checkNotNull(this.handler)).removeCallbacksAndMessages(null);
      this.blockUntilHandlerThreadIsIdle();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static AsynchronousMediaCodecBufferEnqueuer.MessageParams getMessageParams() {
      ArrayDeque var0 = MESSAGE_PARAMS_INSTANCE_POOL;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         AsynchronousMediaCodecBufferEnqueuer.MessageParams var1;
         try {
            if (var0.isEmpty()) {
               var1 = new AsynchronousMediaCodecBufferEnqueuer.MessageParams();
               // $VF: monitorexit
               return var1;
            }

            var1 = (AsynchronousMediaCodecBufferEnqueuer.MessageParams)var0.removeFirst();
            // $VF: monitorexit
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label97;
         }

         label90:
         try {
            return var1;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var16 = false;
            break label90;
         }
      }

      while (true) {
         Throwable var14 = var10000;

         try {
            // $VF: monitorexit
            throw var14;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var17 = false;
            continue;
         }
      }
   }

   private void maybeThrowException() {
      RuntimeException var1 = this.pendingRuntimeException.getAndSet(null);
      if (var1 != null) {
         throw var1;
      }
   }

   private static void recycleMessageParams(AsynchronousMediaCodecBufferEnqueuer.MessageParams param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/google/android/exoplayer2/mediacodec/AsynchronousMediaCodecBufferEnqueuer.MESSAGE_PARAMS_INSTANCE_POOL Ljava/util/ArrayDeque;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aload 1
      // 07: aload 0
      // 08: invokevirtual java/util/ArrayDeque.add (Ljava/lang/Object;)Z
      // 0b: pop
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 0
      // 10: aload 1
      // 11: monitorexit
      // 12: aload 0
      // 13: athrow
   }

   public void flush() {
      if (this.started) {
         try {
            this.flushHandlerThread();
         } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(var2);
         }
      }
   }

   public void queueInputBuffer(int var1, int var2, int var3, long var4, int var6) {
      this.maybeThrowException();
      AsynchronousMediaCodecBufferEnqueuer.MessageParams var7 = getMessageParams();
      var7.setQueueParams(var1, var2, var3, var4, var6);
      ((Handler)Util.castNonNull(this.handler)).obtainMessage(0, var7).sendToTarget();
   }

   public void queueSecureInputBuffer(int var1, int var2, CryptoInfo var3, long var4, int var6) {
      this.maybeThrowException();
      AsynchronousMediaCodecBufferEnqueuer.MessageParams var7 = getMessageParams();
      var7.setQueueParams(var1, var2, 0, var4, var6);
      copy(var3, var7.cryptoInfo);
      ((Handler)Util.castNonNull(this.handler)).obtainMessage(1, var7).sendToTarget();
   }

   void setPendingRuntimeException(RuntimeException var1) {
      this.pendingRuntimeException.set(var1);
   }

   public void shutdown() {
      if (this.started) {
         this.flush();
         this.handlerThread.quit();
      }

      this.started = false;
   }

   public void start() {
      if (!this.started) {
         this.handlerThread.start();
         this.handler = new Handler(this, this.handlerThread.getLooper()) {
            final AsynchronousMediaCodecBufferEnqueuer this$0;

            {
               this.this$0 = var1;
            }

            public void handleMessage(Message var1) {
               this.this$0.doHandleMessage(var1);
            }
         };
         this.started = true;
      }
   }

   public void waitUntilQueueingComplete() throws InterruptedException {
      this.blockUntilHandlerThreadIsIdle();
   }

   private static class MessageParams {
      public final android.media.MediaCodec.CryptoInfo cryptoInfo = new android.media.MediaCodec.CryptoInfo();
      public int flags;
      public int index;
      public int offset;
      public long presentationTimeUs;
      public int size;

      MessageParams() {
      }

      public void setQueueParams(int var1, int var2, int var3, long var4, int var6) {
         this.index = var1;
         this.offset = var2;
         this.size = var3;
         this.presentationTimeUs = var4;
         this.flags = var6;
      }
   }
}
