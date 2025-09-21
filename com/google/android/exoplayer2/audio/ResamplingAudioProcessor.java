package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.Buffer;
import java.nio.ByteBuffer;

final class ResamplingAudioProcessor extends BaseAudioProcessor {
   @Override
   public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat var1) throws AudioProcessor.UnhandledAudioFormatException {
      int var2 = var1.encoding;
      if (var2 != 3 && var2 != 2 && var2 != 268435456 && var2 != 536870912 && var2 != 805306368 && var2 != 4) {
         throw new AudioProcessor.UnhandledAudioFormatException(var1);
      } else {
         if (var2 != 2) {
            var1 = new AudioProcessor.AudioFormat(var1.sampleRate, var1.channelCount, 2);
         } else {
            var1 = AudioProcessor.AudioFormat.NOT_SET;
         }

         return var1;
      }
   }

   @Override
   public void queueInput(ByteBuffer var1) {
      int var2;
      int var5;
      int var9;
      label73: {
         int var4;
         label72: {
            var2 = var1.position();
            var5 = var1.limit();
            var4 = var5 - var2;
            int var6 = this.inputAudioFormat.encoding;
            var9 = var4;
            if (var6 != 3) {
               if (var6 == 4) {
                  break label72;
               }

               var9 = var4;
               if (var6 == 268435456) {
                  break label73;
               }

               if (var6 != 536870912) {
                  if (var6 != 805306368) {
                     throw new IllegalStateException();
                  }
                  break label72;
               }

               var9 = var4 / 3;
            }

            var9 *= 2;
            break label73;
         }

         var9 = var4 / 2;
      }

      ByteBuffer var7 = this.replaceOutputBuffer(var9);
      int var14 = this.inputAudioFormat.encoding;
      var9 = var2;
      if (var14 != 3) {
         var9 = var2;
         if (var14 == 4) {
            while (var9 < var5) {
               short var8 = (short)((int)(Util.constrainValue(var1.getFloat(var9), -1.0F, 1.0F) * 32767.0F));
               var7.put((byte)(var8 & 255));
               var7.put((byte)(var8 >> 8 & 0xFF));
               var9 += 4;
            }
         } else {
            var9 = var2;
            if (var14 == 268435456) {
               while (var9 < var5) {
                  var7.put(var1.get(var9 + 1));
                  var7.put(var1.get(var9));
                  var9 += 2;
               }
            } else {
               var9 = var2;
               if (var14 == 536870912) {
                  while (var9 < var5) {
                     var7.put(var1.get(var9 + 1));
                     var7.put(var1.get(var9 + 2));
                     var9 += 3;
                  }
               } else {
                  if (var14 != 805306368) {
                     throw new IllegalStateException();
                  }

                  while (var2 < var5) {
                     var7.put(var1.get(var2 + 2));
                     var7.put(var1.get(var2 + 3));
                     var2 += 4;
                  }
               }
            }
         }
      } else {
         while (var9 < var5) {
            var7.put((byte)0);
            var7.put((byte)((var1.get(var9) & 255) - 128));
            var9++;
         }
      }

      ((Buffer)var1).position(var1.limit());
      ((Buffer)var7).flip();
   }
}
