package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.Buffer;
import java.nio.ByteBuffer;

final class TrimmingAudioProcessor extends BaseAudioProcessor {
   private static final int OUTPUT_ENCODING = 2;
   private byte[] endBuffer = Util.EMPTY_BYTE_ARRAY;
   private int endBufferSize;
   private int pendingTrimStartBytes;
   private boolean reconfigurationPending;
   private int trimEndFrames;
   private int trimStartFrames;
   private long trimmedFrameCount;

   public TrimmingAudioProcessor() {
   }

   @Override
   public ByteBuffer getOutput() {
      if (super.isEnded()) {
         int var1 = this.endBufferSize;
         if (var1 > 0) {
            ((Buffer)this.replaceOutputBuffer(var1).put(this.endBuffer, 0, this.endBufferSize)).flip();
            this.endBufferSize = 0;
         }
      }

      return super.getOutput();
   }

   public long getTrimmedFrameCount() {
      return this.trimmedFrameCount;
   }

   @Override
   public boolean isEnded() {
      boolean var1;
      if (super.isEnded() && this.endBufferSize == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException {
      if (var1.encoding == 2) {
         this.reconfigurationPending = true;
         AudioProcessor.AudioFormat var2 = var1;
         if (this.trimStartFrames == 0) {
            if (this.trimEndFrames != 0) {
               var2 = var1;
            } else {
               var2 = AudioProcessor.AudioFormat.NOT_SET;
            }
         }

         return var2;
      } else {
         throw new AudioProcessor.UnhandledAudioFormatException(var1);
      }
   }

   @Override
   protected void onFlush() {
      if (this.reconfigurationPending) {
         this.reconfigurationPending = false;
         this.endBuffer = new byte[this.trimEndFrames * this.inputAudioFormat.bytesPerFrame];
         this.pendingTrimStartBytes = this.trimStartFrames * this.inputAudioFormat.bytesPerFrame;
      }

      this.endBufferSize = 0;
   }

   @Override
   protected void onQueueEndOfStream() {
      if (this.reconfigurationPending) {
         int var1 = this.endBufferSize;
         if (var1 > 0) {
            this.trimmedFrameCount = this.trimmedFrameCount + (long)(var1 / this.inputAudioFormat.bytesPerFrame);
         }

         this.endBufferSize = 0;
      }
   }

   @Override
   protected void onReset() {
      this.endBuffer = Util.EMPTY_BYTE_ARRAY;
   }

   @Override
   public void queueInput(ByteBuffer var1) {
      int var5 = var1.position();
      int var2 = var1.limit();
      int var3 = var2 - var5;
      if (var3 != 0) {
         int var4 = Math.min(var3, this.pendingTrimStartBytes);
         this.trimmedFrameCount = this.trimmedFrameCount + (long)(var4 / this.inputAudioFormat.bytesPerFrame);
         this.pendingTrimStartBytes -= var4;
         ((Buffer)var1).position(var5 + var4);
         if (this.pendingTrimStartBytes <= 0) {
            var4 = var3 - var4;
            var5 = this.endBufferSize + var4 - this.endBuffer.length;
            ByteBuffer var7 = this.replaceOutputBuffer(var5);
            var3 = Util.constrainValue(var5, 0, this.endBufferSize);
            var7.put(this.endBuffer, 0, var3);
            var5 = Util.constrainValue(var5 - var3, 0, var4);
            ((Buffer)var1).limit(var1.position() + var5);
            var7.put(var1);
            ((Buffer)var1).limit(var2);
            var2 = var4 - var5;
            var4 = this.endBufferSize - var3;
            this.endBufferSize = var4;
            byte[] var6 = this.endBuffer;
            System.arraycopy(var6, var3, var6, 0, var4);
            var1.get(this.endBuffer, this.endBufferSize, var2);
            this.endBufferSize += var2;
            ((Buffer)var7).flip();
         }
      }
   }

   public void resetTrimmedFrameCount() {
      this.trimmedFrameCount = 0L;
   }

   public void setTrimFrameCount(int var1, int var2) {
      this.trimStartFrames = var1;
      this.trimEndFrames = var2;
   }
}
