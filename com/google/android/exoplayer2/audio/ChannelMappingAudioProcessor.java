package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.Buffer;
import java.nio.ByteBuffer;

final class ChannelMappingAudioProcessor extends BaseAudioProcessor {
   private int[] outputChannels;
   private int[] pendingOutputChannels;

   @Override
   public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException {
      int[] var5 = this.pendingOutputChannels;
      if (var5 == null) {
         return AudioProcessor.AudioFormat.NOT_SET;
      } else if (var1.encoding == 2) {
         boolean var2;
         if (var1.channelCount != var5.length) {
            var2 = true;
         } else {
            var2 = false;
         }

         for (int var3 = 0; var3 < var5.length; var3++) {
            int var4 = var5[var3];
            if (var4 >= var1.channelCount) {
               throw new AudioProcessor.UnhandledAudioFormatException(var1);
            }

            boolean var7;
            if (var4 != var3) {
               var7 = true;
            } else {
               var7 = false;
            }

            var2 |= var7;
         }

         if (var2) {
            var1 = new AudioProcessor.AudioFormat(var1.sampleRate, var5.length, 2);
         } else {
            var1 = AudioProcessor.AudioFormat.NOT_SET;
         }

         return var1;
      } else {
         throw new AudioProcessor.UnhandledAudioFormatException(var1);
      }
   }

   @Override
   protected void onFlush() {
      this.outputChannels = this.pendingOutputChannels;
   }

   @Override
   protected void onReset() {
      this.outputChannels = null;
      this.pendingOutputChannels = null;
   }

   @Override
   public void queueInput(ByteBuffer var1) {
      int[] var7 = (int[])Assertions.checkNotNull(this.outputChannels);
      int var2 = var1.position();
      int var4 = var1.limit();

      ByteBuffer var6;
      for (var6 = this.replaceOutputBuffer((var4 - var2) / this.inputAudioFormat.bytesPerFrame * this.outputAudioFormat.bytesPerFrame);
         var2 < var4;
         var2 += this.inputAudioFormat.bytesPerFrame
      ) {
         int var5 = var7.length;

         for (int var3 = 0; var3 < var5; var3++) {
            var6.putShort(var1.getShort(var7[var3] * 2 + var2));
         }
      }

      ((Buffer)var1).position(var4);
      ((Buffer)var6).flip();
   }

   public void setChannelMap(int[] var1) {
      this.pendingOutputChannels = var1;
   }
}
