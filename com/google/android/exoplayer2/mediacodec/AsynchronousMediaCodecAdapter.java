package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec.CodecException;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.PersistableBundle;
import android.view.Surface;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.common.base.Supplier;
import java.io.IOException;
import java.nio.ByteBuffer;

final class AsynchronousMediaCodecAdapter implements MediaCodecAdapter {
   private static final int STATE_CREATED = 0;
   private static final int STATE_INITIALIZED = 1;
   private static final int STATE_SHUT_DOWN = 2;
   private final AsynchronousMediaCodecCallback asynchronousMediaCodecCallback;
   private final AsynchronousMediaCodecBufferEnqueuer bufferEnqueuer;
   private final MediaCodec codec;
   private boolean codecReleased;
   private final boolean enableImmediateCodecStartAfterFlush;
   private int state;
   private final boolean synchronizeCodecInteractionsWithQueueing;

   private AsynchronousMediaCodecAdapter(MediaCodec var1, HandlerThread var2, HandlerThread var3, boolean var4, boolean var5) {
      this.codec = var1;
      this.asynchronousMediaCodecCallback = new AsynchronousMediaCodecCallback(var2);
      this.bufferEnqueuer = new AsynchronousMediaCodecBufferEnqueuer(var1, var3);
      this.synchronizeCodecInteractionsWithQueueing = var4;
      this.enableImmediateCodecStartAfterFlush = var5;
      this.state = 0;
   }

   private static String createCallbackThreadLabel(int var0) {
      return createThreadLabel(var0, "ExoPlayer:MediaCodecAsyncAdapter:");
   }

   private static String createQueueingThreadLabel(int var0) {
      return createThreadLabel(var0, "ExoPlayer:MediaCodecQueueingThread:");
   }

   private static String createThreadLabel(int var0, String var1) {
      StringBuilder var2 = new StringBuilder(var1);
      if (var0 == 1) {
         var2.append("Audio");
      } else if (var0 == 2) {
         var2.append("Video");
      } else {
         var2.append("Unknown(");
         var2.append(var0);
         var2.append(")");
      }

      return var2.toString();
   }

   private void initialize(MediaFormat var1, Surface var2, MediaCrypto var3, int var4) {
      this.asynchronousMediaCodecCallback.initialize(this.codec);
      TraceUtil.beginSection("configureCodec");
      this.codec.configure(var1, var2, var3, var4);
      TraceUtil.endSection();
      this.bufferEnqueuer.start();
      TraceUtil.beginSection("startCodec");
      this.codec.start();
      TraceUtil.endSection();
      this.state = 1;
   }

   private void maybeBlockOnQueueing() {
      if (this.synchronizeCodecInteractionsWithQueueing) {
         try {
            this.bufferEnqueuer.waitUntilQueueingComplete();
         } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(var2);
         }
      }
   }

   @Override
   public int dequeueInputBufferIndex() {
      return this.asynchronousMediaCodecCallback.dequeueInputBufferIndex();
   }

   @Override
   public int dequeueOutputBufferIndex(BufferInfo var1) {
      return this.asynchronousMediaCodecCallback.dequeueOutputBufferIndex(var1);
   }

   @Override
   public void flush() {
      this.bufferEnqueuer.flush();
      this.codec.flush();
      if (this.enableImmediateCodecStartAfterFlush) {
         this.asynchronousMediaCodecCallback.flush(null);
         this.codec.start();
      } else {
         this.asynchronousMediaCodecCallback.flush(this.codec);
      }
   }

   @Override
   public ByteBuffer getInputBuffer(int var1) {
      return this.codec.getInputBuffer(var1);
   }

   @Override
   public PersistableBundle getMetrics() {
      this.maybeBlockOnQueueing();
      return this.codec.getMetrics();
   }

   @Override
   public ByteBuffer getOutputBuffer(int var1) {
      return this.codec.getOutputBuffer(var1);
   }

   @Override
   public MediaFormat getOutputFormat() {
      return this.asynchronousMediaCodecCallback.getOutputFormat();
   }

   @Override
   public boolean needsReconfiguration() {
      return false;
   }

   void onError(CodecException var1) {
      this.asynchronousMediaCodecCallback.onError(this.codec, var1);
   }

   void onOutputFormatChanged(MediaFormat var1) {
      this.asynchronousMediaCodecCallback.onOutputFormatChanged(this.codec, var1);
   }

   @Override
   public void queueInputBuffer(int var1, int var2, int var3, long var4, int var6) {
      this.bufferEnqueuer.queueInputBuffer(var1, var2, var3, var4, var6);
   }

   @Override
   public void queueSecureInputBuffer(int var1, int var2, CryptoInfo var3, long var4, int var6) {
      this.bufferEnqueuer.queueSecureInputBuffer(var1, var2, var3, var4, var6);
   }

   @Override
   public void release() {
      try {
         if (this.state == 1) {
            this.bufferEnqueuer.shutdown();
            this.asynchronousMediaCodecCallback.shutdown();
         }

         this.state = 2;
      } finally {
         if (!this.codecReleased) {
            this.codec.release();
            this.codecReleased = true;
         }
      }
   }

   @Override
   public void releaseOutputBuffer(int var1, long var2) {
      this.codec.releaseOutputBuffer(var1, var2);
   }

   @Override
   public void releaseOutputBuffer(int var1, boolean var2) {
      this.codec.releaseOutputBuffer(var1, var2);
   }

   @Override
   public void setOnFrameRenderedListener(MediaCodecAdapter.OnFrameRenderedListener var1, Handler var2) {
      this.maybeBlockOnQueueing();
      this.codec.setOnFrameRenderedListener(new AsynchronousMediaCodecAdapter$$ExternalSyntheticLambda0(this, var1), var2);
   }

   @Override
   public void setOutputSurface(Surface var1) {
      this.maybeBlockOnQueueing();
      this.codec.setOutputSurface(var1);
   }

   @Override
   public void setParameters(Bundle var1) {
      this.maybeBlockOnQueueing();
      this.codec.setParameters(var1);
   }

   @Override
   public void setVideoScalingMode(int var1) {
      this.maybeBlockOnQueueing();
      this.codec.setVideoScalingMode(var1);
   }

   public static final class Factory implements MediaCodecAdapter.Factory {
      private final Supplier<HandlerThread> callbackThreadSupplier;
      private final boolean enableImmediateCodecStartAfterFlush;
      private final Supplier<HandlerThread> queueingThreadSupplier;
      private final boolean synchronizeCodecInteractionsWithQueueing;

      public Factory(int var1, boolean var2, boolean var3) {
         this(
            new AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0(var1),
            new AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda1(var1),
            var2,
            var3
         );
      }

      Factory(Supplier<HandlerThread> var1, Supplier<HandlerThread> var2, boolean var3, boolean var4) {
         this.callbackThreadSupplier = var1;
         this.queueingThreadSupplier = var2;
         this.synchronizeCodecInteractionsWithQueueing = var3;
         this.enableImmediateCodecStartAfterFlush = var4;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public AsynchronousMediaCodecAdapter createAdapter(MediaCodecAdapter.Configuration var1) throws IOException {
         String var4 = var1.codecInfo.name;
         AsynchronousMediaCodecAdapter var3 = null;

         MediaCodec var12;
         label59: {
            label54: {
               Exception var10000;
               label60: {
                  label51: {
                     try {
                        String var2 = String.valueOf(var4);
                        if (var2.length() != 0) {
                           var11 = "createCodec:".concat(var2);
                           break label51;
                        }
                     } catch (Exception var9) {
                        var10000 = var9;
                        boolean var10001 = false;
                        break label60;
                     }

                     try {
                        var11 = new String("createCodec:");
                     } catch (Exception var8) {
                        var10000 = var8;
                        boolean var14 = false;
                        break label60;
                     }
                  }

                  try {
                     TraceUtil.beginSection(var11);
                     var12 = MediaCodec.createByCodecName(var4);
                     break label54;
                  } catch (Exception var7) {
                     var10000 = var7;
                     boolean var15 = false;
                  }
               }

               var10 = var10000;
               var12 = null;
               break label59;
            }

            try {
               var13 = new AsynchronousMediaCodecAdapter(
                  var12,
                  (HandlerThread)this.callbackThreadSupplier.get(),
                  (HandlerThread)this.queueingThreadSupplier.get(),
                  this.synchronizeCodecInteractionsWithQueueing,
                  this.enableImmediateCodecStartAfterFlush
               );
            } catch (Exception var6) {
               var10 = var6;
               break label59;
            }

            try {
               TraceUtil.endSection();
               var13.initialize(var1.mediaFormat, var1.surface, var1.crypto, var1.flags);
               return var13;
            } catch (Exception var5) {
               var10 = var5;
               var3 = var13;
            }
         }

         if (var3 == null) {
            if (var12 != null) {
               var12.release();
            }
         } else {
            var3.release();
         }

         throw var10;
      }
   }
}
