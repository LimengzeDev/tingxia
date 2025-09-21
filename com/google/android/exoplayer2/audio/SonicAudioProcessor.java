package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

public final class SonicAudioProcessor implements AudioProcessor {
   private static final float CLOSE_THRESHOLD = 1.0E-4F;
   private static final int MIN_BYTES_FOR_DURATION_SCALING_CALCULATION = 1024;
   public static final int SAMPLE_RATE_NO_CHANGE = -1;
   private ByteBuffer buffer;
   private AudioProcessor.AudioFormat inputAudioFormat;
   private long inputBytes;
   private boolean inputEnded;
   private AudioProcessor.AudioFormat outputAudioFormat;
   private ByteBuffer outputBuffer;
   private long outputBytes;
   private AudioProcessor.AudioFormat pendingInputAudioFormat;
   private AudioProcessor.AudioFormat pendingOutputAudioFormat;
   private int pendingOutputSampleRate;
   private boolean pendingSonicRecreation;
   private float pitch;
   private ShortBuffer shortBuffer;
   private Sonic sonic;
   private float speed = 1.0F;

   public SonicAudioProcessor() {
      this.pitch = 1.0F;
      this.pendingInputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.pendingOutputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.inputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.outputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      ByteBuffer var1 = EMPTY_BUFFER;
      this.buffer = var1;
      this.shortBuffer = var1.asShortBuffer();
      this.outputBuffer = EMPTY_BUFFER;
      this.pendingOutputSampleRate = -1;
   }

   @Override
   public AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException {
      if (var1.encoding == 2) {
         int var3 = this.pendingOutputSampleRate;
         int var2 = var3;
         if (var3 == -1) {
            var2 = var1.sampleRate;
         }

         this.pendingInputAudioFormat = var1;
         var1 = new AudioProcessor.AudioFormat(var2, var1.channelCount, 2);
         this.pendingOutputAudioFormat = var1;
         this.pendingSonicRecreation = true;
         return var1;
      } else {
         throw new AudioProcessor.UnhandledAudioFormatException(var1);
      }
   }

   @Override
   public void flush() {
      if (this.isActive()) {
         AudioProcessor.AudioFormat var1 = this.pendingInputAudioFormat;
         this.inputAudioFormat = var1;
         this.outputAudioFormat = this.pendingOutputAudioFormat;
         if (this.pendingSonicRecreation) {
            this.sonic = new Sonic(var1.sampleRate, this.inputAudioFormat.channelCount, this.speed, this.pitch, this.outputAudioFormat.sampleRate);
         } else {
            Sonic var2 = this.sonic;
            if (var2 != null) {
               var2.flush();
            }
         }
      }

      this.outputBuffer = EMPTY_BUFFER;
      this.inputBytes = 0L;
      this.outputBytes = 0L;
      this.inputEnded = false;
   }

   public long getMediaDuration(long var1) {
      if (this.outputBytes >= 1024L) {
         long var3 = this.inputBytes - (long)((Sonic)Assertions.checkNotNull(this.sonic)).getPendingInputBytes();
         if (this.outputAudioFormat.sampleRate == this.inputAudioFormat.sampleRate) {
            var1 = Util.scaleLargeTimestamp(var1, var3, this.outputBytes);
         } else {
            var1 = Util.scaleLargeTimestamp(var1, var3 * (long)this.outputAudioFormat.sampleRate, this.outputBytes * (long)this.inputAudioFormat.sampleRate);
         }

         return var1;
      } else {
         return (long)((double)this.speed * (double)var1);
      }
   }

   @Override
   public ByteBuffer getOutput() {
      Sonic var3 = this.sonic;
      if (var3 != null) {
         int var1 = var3.getOutputSize();
         if (var1 > 0) {
            if (this.buffer.capacity() < var1) {
               ByteBuffer var2 = ByteBuffer.allocateDirect(var1).order(ByteOrder.nativeOrder());
               this.buffer = var2;
               this.shortBuffer = var2.asShortBuffer();
            } else {
               ((Buffer)this.buffer).clear();
               ((Buffer)this.shortBuffer).clear();
            }

            var3.getOutput(this.shortBuffer);
            this.outputBytes += (long)var1;
            ((Buffer)this.buffer).limit(var1);
            this.outputBuffer = this.buffer;
         }
      }

      ByteBuffer var4 = this.outputBuffer;
      this.outputBuffer = EMPTY_BUFFER;
      return var4;
   }

   @Override
   public boolean isActive() {
      boolean var1;
      if (this.pendingOutputAudioFormat.sampleRate == -1
         || !(Math.abs(this.speed - 1.0F) >= 1.0E-4F)
            && !(Math.abs(this.pitch - 1.0F) >= 1.0E-4F)
            && this.pendingOutputAudioFormat.sampleRate == this.pendingInputAudioFormat.sampleRate) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public boolean isEnded() {
      if (this.inputEnded) {
         Sonic var2 = this.sonic;
         if (var2 == null || var2.getOutputSize() == 0) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void queueEndOfStream() {
      Sonic var1 = this.sonic;
      if (var1 != null) {
         var1.queueEndOfStream();
      }

      this.inputEnded = true;
   }

   @Override
   public void queueInput(ByteBuffer var1) {
      if (var1.hasRemaining()) {
         Sonic var4 = (Sonic)Assertions.checkNotNull(this.sonic);
         ShortBuffer var3 = var1.asShortBuffer();
         int var2 = var1.remaining();
         this.inputBytes += (long)var2;
         var4.queueInput(var3);
         ((Buffer)var1).position(var1.position() + var2);
      }
   }

   @Override
   public void reset() {
      this.speed = 1.0F;
      this.pitch = 1.0F;
      this.pendingInputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.pendingOutputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.inputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      this.outputAudioFormat = AudioProcessor.AudioFormat.NOT_SET;
      ByteBuffer var1 = EMPTY_BUFFER;
      this.buffer = var1;
      this.shortBuffer = var1.asShortBuffer();
      this.outputBuffer = EMPTY_BUFFER;
      this.pendingOutputSampleRate = -1;
      this.pendingSonicRecreation = false;
      this.sonic = null;
      this.inputBytes = 0L;
      this.outputBytes = 0L;
      this.inputEnded = false;
   }

   public void setOutputSampleRateHz(int var1) {
      this.pendingOutputSampleRate = var1;
   }

   public void setPitch(float var1) {
      if (this.pitch != var1) {
         this.pitch = var1;
         this.pendingSonicRecreation = true;
      }
   }

   public void setSpeed(float var1) {
      if (this.speed != var1) {
         this.speed = var1;
         this.pendingSonicRecreation = true;
      }
   }
}
