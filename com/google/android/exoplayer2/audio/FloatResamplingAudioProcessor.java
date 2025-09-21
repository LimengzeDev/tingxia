package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.Buffer;
import java.nio.ByteBuffer;

final class FloatResamplingAudioProcessor extends BaseAudioProcessor {
   private static final int FLOAT_NAN_AS_INT = Float.floatToIntBits(Float.NaN);
   private static final double PCM_32_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR = 4.656612875245797E-10;

   private static void writePcm32BitFloat(int var0, ByteBuffer var1) {
      int var2 = Float.floatToIntBits((float)((double)var0 * 4.656612875245797E-10));
      var0 = var2;
      if (var2 == FLOAT_NAN_AS_INT) {
         var0 = Float.floatToIntBits(0.0F);
      }

      var1.putInt(var0);
   }

   @Override
   public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException {
      int var2 = var1.encoding;
      if (Util.isEncodingHighResolutionPcm(var2)) {
         if (var2 != 4) {
            var1 = new AudioProcessor.AudioFormat(var1.sampleRate, var1.channelCount, 4);
         } else {
            var1 = AudioProcessor.AudioFormat.NOT_SET;
         }

         return var1;
      } else {
         throw new AudioProcessor.UnhandledAudioFormatException(var1);
      }
   }

   @Override
   public void queueInput(ByteBuffer var1) {
      int var2 = var1.position();
      int var3 = var1.limit();
      int var4 = var3 - var2;
      int var5 = this.inputAudioFormat.encoding;
      ByteBuffer var6;
      if (var5 != 536870912) {
         if (var5 != 805306368) {
            throw new IllegalStateException();
         }

         ByteBuffer var7 = this.replaceOutputBuffer(var4);

         while (true) {
            var6 = var7;
            if (var2 >= var3) {
               break;
            }

            writePcm32BitFloat(
               var1.get(var2) & 255 | (var1.get(var2 + 1) & 255) << 8 | (var1.get(var2 + 2) & 255) << 16 | (var1.get(var2 + 3) & 255) << 24, var7
            );
            var2 += 4;
         }
      } else {
         ByteBuffer var8 = this.replaceOutputBuffer(var4 / 3 * 4);

         while (true) {
            var6 = var8;
            if (var2 >= var3) {
               break;
            }

            writePcm32BitFloat((var1.get(var2) & 255) << 8 | (var1.get(var2 + 1) & 255) << 16 | (var1.get(var2 + 2) & 255) << 24, var8);
            var2 += 3;
         }
      }

      ((Buffer)var1).position(var1.limit());
      ((Buffer)var6).flip();
   }
}
