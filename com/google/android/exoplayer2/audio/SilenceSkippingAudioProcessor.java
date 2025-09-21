package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public final class SilenceSkippingAudioProcessor extends BaseAudioProcessor {
   public static final long DEFAULT_MINIMUM_SILENCE_DURATION_US = 150000L;
   public static final long DEFAULT_PADDING_SILENCE_US = 20000L;
   public static final short DEFAULT_SILENCE_THRESHOLD_LEVEL = 1024;
   private static final int STATE_MAYBE_SILENT = 1;
   private static final int STATE_NOISY = 0;
   private static final int STATE_SILENT = 2;
   private int bytesPerFrame;
   private boolean enabled;
   private boolean hasOutputNoise;
   private byte[] maybeSilenceBuffer;
   private int maybeSilenceBufferSize;
   private final long minimumSilenceDurationUs;
   private byte[] paddingBuffer;
   private final long paddingSilenceUs;
   private int paddingSize;
   private final short silenceThresholdLevel;
   private long skippedFrames;
   private int state;

   public SilenceSkippingAudioProcessor() {
      this(150000L, 20000L, (short)1024);
   }

   public SilenceSkippingAudioProcessor(long var1, long var3, short var5) {
      boolean var6;
      if (var3 <= var1) {
         var6 = true;
      } else {
         var6 = false;
      }

      Assertions.checkArgument(var6);
      this.minimumSilenceDurationUs = var1;
      this.paddingSilenceUs = var3;
      this.silenceThresholdLevel = var5;
      this.maybeSilenceBuffer = Util.EMPTY_BYTE_ARRAY;
      this.paddingBuffer = Util.EMPTY_BYTE_ARRAY;
   }

   private int durationUsToFrames(long var1) {
      return (int)(var1 * (long)this.inputAudioFormat.sampleRate / 1000000L);
   }

   private int findNoiseLimit(ByteBuffer var1) {
      for (int var2 = var1.limit() - 2; var2 >= var1.position(); var2 -= 2) {
         if (Math.abs(var1.getShort(var2)) > this.silenceThresholdLevel) {
            int var3 = this.bytesPerFrame;
            return var2 / var3 * var3 + var3;
         }
      }

      return var1.position();
   }

   private int findNoisePosition(ByteBuffer var1) {
      for (int var2 = var1.position(); var2 < var1.limit(); var2 += 2) {
         if (Math.abs(var1.getShort(var2)) > this.silenceThresholdLevel) {
            int var3 = this.bytesPerFrame;
            return var3 * (var2 / var3);
         }
      }

      return var1.limit();
   }

   private void output(ByteBuffer var1) {
      int var2 = var1.remaining();
      ((Buffer)this.replaceOutputBuffer(var2).put(var1)).flip();
      if (var2 > 0) {
         this.hasOutputNoise = true;
      }
   }

   private void output(byte[] var1, int var2) {
      ((Buffer)this.replaceOutputBuffer(var2).put(var1, 0, var2)).flip();
      if (var2 > 0) {
         this.hasOutputNoise = true;
      }
   }

   private void processMaybeSilence(ByteBuffer var1) {
      int var2 = var1.limit();
      int var4 = this.findNoisePosition(var1);
      int var5 = var4 - var1.position();
      byte[] var7 = this.maybeSilenceBuffer;
      int var6 = var7.length;
      int var3 = this.maybeSilenceBufferSize;
      var6 -= var3;
      if (var4 < var2 && var5 < var6) {
         this.output(var7, var3);
         this.maybeSilenceBufferSize = 0;
         this.state = 0;
      } else {
         var3 = Math.min(var5, var6);
         ((Buffer)var1).limit(var1.position() + var3);
         var1.get(this.maybeSilenceBuffer, this.maybeSilenceBufferSize, var3);
         var3 = this.maybeSilenceBufferSize + var3;
         this.maybeSilenceBufferSize = var3;
         var7 = this.maybeSilenceBuffer;
         if (var3 == var7.length) {
            if (this.hasOutputNoise) {
               this.output(var7, this.paddingSize);
               this.skippedFrames = this.skippedFrames + (long)((this.maybeSilenceBufferSize - this.paddingSize * 2) / this.bytesPerFrame);
            } else {
               this.skippedFrames = this.skippedFrames + (long)((var3 - this.paddingSize) / this.bytesPerFrame);
            }

            this.updatePaddingBuffer(var1, this.maybeSilenceBuffer, this.maybeSilenceBufferSize);
            this.maybeSilenceBufferSize = 0;
            this.state = 2;
         }

         ((Buffer)var1).limit(var2);
      }
   }

   private void processNoisy(ByteBuffer var1) {
      int var2 = var1.limit();
      ((Buffer)var1).limit(Math.min(var2, var1.position() + this.maybeSilenceBuffer.length));
      int var3 = this.findNoiseLimit(var1);
      if (var3 == var1.position()) {
         this.state = 1;
      } else {
         ((Buffer)var1).limit(var3);
         this.output(var1);
      }

      ((Buffer)var1).limit(var2);
   }

   private void processSilence(ByteBuffer var1) {
      int var3 = var1.limit();
      int var2 = this.findNoisePosition(var1);
      ((Buffer)var1).limit(var2);
      this.skippedFrames = this.skippedFrames + (long)(var1.remaining() / this.bytesPerFrame);
      this.updatePaddingBuffer(var1, this.paddingBuffer, this.paddingSize);
      if (var2 < var3) {
         this.output(this.paddingBuffer, this.paddingSize);
         this.state = 0;
         ((Buffer)var1).limit(var3);
      }
   }

   private void updatePaddingBuffer(ByteBuffer var1, byte[] var2, int var3) {
      int var4 = Math.min(var1.remaining(), this.paddingSize);
      int var5 = this.paddingSize - var4;
      System.arraycopy(var2, var3 - var5, this.paddingBuffer, 0, var5);
      ((Buffer)var1).position(var1.limit() - var4);
      var1.get(this.paddingBuffer, var5, var4);
   }

   public long getSkippedFrames() {
      return this.skippedFrames;
   }

   @Override
   public boolean isActive() {
      return this.enabled;
   }

   @Override
   public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException {
      if (var1.encoding == 2) {
         if (!this.enabled) {
            var1 = AudioProcessor.AudioFormat.NOT_SET;
         }

         return var1;
      } else {
         throw new AudioProcessor.UnhandledAudioFormatException(var1);
      }
   }

   @Override
   protected void onFlush() {
      if (this.enabled) {
         this.bytesPerFrame = this.inputAudioFormat.bytesPerFrame;
         int var1 = this.durationUsToFrames(this.minimumSilenceDurationUs) * this.bytesPerFrame;
         if (this.maybeSilenceBuffer.length != var1) {
            this.maybeSilenceBuffer = new byte[var1];
         }

         var1 = this.durationUsToFrames(this.paddingSilenceUs) * this.bytesPerFrame;
         this.paddingSize = var1;
         if (this.paddingBuffer.length != var1) {
            this.paddingBuffer = new byte[var1];
         }
      }

      this.state = 0;
      this.skippedFrames = 0L;
      this.maybeSilenceBufferSize = 0;
      this.hasOutputNoise = false;
   }

   @Override
   protected void onQueueEndOfStream() {
      int var1 = this.maybeSilenceBufferSize;
      if (var1 > 0) {
         this.output(this.maybeSilenceBuffer, var1);
      }

      if (!this.hasOutputNoise) {
         this.skippedFrames = this.skippedFrames + (long)(this.paddingSize / this.bytesPerFrame);
      }
   }

   @Override
   protected void onReset() {
      this.enabled = false;
      this.paddingSize = 0;
      this.maybeSilenceBuffer = Util.EMPTY_BYTE_ARRAY;
      this.paddingBuffer = Util.EMPTY_BYTE_ARRAY;
   }

   @Override
   public void queueInput(ByteBuffer var1) {
      while (var1.hasRemaining() && !this.hasPendingOutput()) {
         int var2 = this.state;
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  throw new IllegalStateException();
               }

               this.processSilence(var1);
            } else {
               this.processMaybeSilence(var1);
            }
         } else {
            this.processNoisy(var1);
         }
      }
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }
}
