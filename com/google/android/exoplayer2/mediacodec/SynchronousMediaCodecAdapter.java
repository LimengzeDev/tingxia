package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaCodec.BufferInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;

public final class SynchronousMediaCodecAdapter implements MediaCodecAdapter {
   private final MediaCodec codec;
   private ByteBuffer[] inputByteBuffers;
   private ByteBuffer[] outputByteBuffers;

   private SynchronousMediaCodecAdapter(MediaCodec var1) {
      this.codec = var1;
      if (Util.SDK_INT < 21) {
         this.inputByteBuffers = var1.getInputBuffers();
         this.outputByteBuffers = var1.getOutputBuffers();
      }
   }

   @Override
   public int dequeueInputBufferIndex() {
      return this.codec.dequeueInputBuffer(0L);
   }

   @Override
   public int dequeueOutputBufferIndex(BufferInfo var1) {
      int var2;
      do {
         var2 = this.codec.dequeueOutputBuffer(var1, 0L);
         if (var2 == -3 && Util.SDK_INT < 21) {
            this.outputByteBuffers = this.codec.getOutputBuffers();
         }
      } while (var2 == -3);

      return var2;
   }

   @Override
   public void flush() {
      this.codec.flush();
   }

   @Override
   public ByteBuffer getInputBuffer(int var1) {
      return Util.SDK_INT >= 21 ? this.codec.getInputBuffer(var1) : ((ByteBuffer[])Util.castNonNull(this.inputByteBuffers))[var1];
   }

   @Override
   public PersistableBundle getMetrics() {
      return this.codec.getMetrics();
   }

   @Override
   public ByteBuffer getOutputBuffer(int var1) {
      return Util.SDK_INT >= 21 ? this.codec.getOutputBuffer(var1) : ((ByteBuffer[])Util.castNonNull(this.outputByteBuffers))[var1];
   }

   @Override
   public MediaFormat getOutputFormat() {
      return this.codec.getOutputFormat();
   }

   @Override
   public boolean needsReconfiguration() {
      return false;
   }

   @Override
   public void queueInputBuffer(int var1, int var2, int var3, long var4, int var6) {
      this.codec.queueInputBuffer(var1, var2, var3, var4, var6);
   }

   @Override
   public void queueSecureInputBuffer(int var1, int var2, CryptoInfo var3, long var4, int var6) {
      this.codec.queueSecureInputBuffer(var1, var2, var3.getFrameworkCryptoInfo(), var4, var6);
   }

   @Override
   public void release() {
      this.inputByteBuffers = null;
      this.outputByteBuffers = null;
      this.codec.release();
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
      this.codec.setOnFrameRenderedListener(new SynchronousMediaCodecAdapter$$ExternalSyntheticLambda0(this, var1), var2);
   }

   @Override
   public void setOutputSurface(Surface var1) {
      this.codec.setOutputSurface(var1);
   }

   @Override
   public void setParameters(Bundle var1) {
      this.codec.setParameters(var1);
   }

   @Override
   public void setVideoScalingMode(int var1) {
      this.codec.setVideoScalingMode(var1);
   }

   public static class Factory implements MediaCodecAdapter.Factory {
      @Override
      public MediaCodecAdapter createAdapter(MediaCodecAdapter.Configuration var1) throws IOException {
         Object var3 = null;

         MediaCodec var2;
         label26: {
            try {
               var2 = this.createCodec(var1);
            } catch (IOException var6) {
               var8 = var6;
               var2 = (MediaCodec)var3;
               break label26;
            } catch (RuntimeException var7) {
               var8 = var7;
               var2 = (MediaCodec)var3;
               break label26;
            }

            try {
               TraceUtil.beginSection("configureCodec");
               var2.configure(var1.mediaFormat, var1.surface, var1.crypto, var1.flags);
               TraceUtil.endSection();
               TraceUtil.beginSection("startCodec");
               var2.start();
               TraceUtil.endSection();
               return new SynchronousMediaCodecAdapter(var2);
            } catch (IOException var4) {
               var8 = var4;
            } catch (RuntimeException var5) {
               var8 = var5;
            }
         }

         if (var2 != null) {
            var2.release();
         }

         throw var8;
      }

      protected MediaCodec createCodec(MediaCodecAdapter.Configuration var1) throws IOException {
         Assertions.checkNotNull(var1.codecInfo);
         String var2 = var1.codecInfo.name;
         String var3 = String.valueOf(var2);
         String var4;
         if (var3.length() != 0) {
            var4 = "createCodec:".concat(var3);
         } else {
            var4 = new String("createCodec:");
         }

         TraceUtil.beginSection(var4);
         MediaCodec var5 = MediaCodec.createByCodecName(var2);
         TraceUtil.endSection();
         return var5;
      }
   }
}
