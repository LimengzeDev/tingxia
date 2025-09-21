package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;

public final class WavUtil {
   public static final int DATA_FOURCC = 1684108385;
   public static final int DS64_FOURCC = 1685272116;
   public static final int FMT_FOURCC = 1718449184;
   public static final int RF64_FOURCC = 1380333108;
   public static final int RIFF_FOURCC = 1380533830;
   public static final int TYPE_ALAW = 6;
   public static final int TYPE_FLOAT = 3;
   public static final int TYPE_IMA_ADPCM = 17;
   public static final int TYPE_MLAW = 7;
   public static final int TYPE_PCM = 1;
   public static final int TYPE_WAVE_FORMAT_EXTENSIBLE = 65534;
   public static final int WAVE_FOURCC = 1463899717;

   private WavUtil() {
   }

   public static int getPcmEncodingForType(int var0, int var1) {
      if (var0 != 1) {
         byte var2 = 0;
         if (var0 == 3) {
            byte var3 = var2;
            if (var1 == 32) {
               var3 = 4;
            }

            return var3;
         }

         if (var0 != 65534) {
            return 0;
         }
      }

      return Util.getPcmEncoding(var1);
   }

   public static int getTypeForPcmEncoding(int var0) {
      if (var0 != 2 && var0 != 3) {
         if (var0 == 4) {
            return 3;
         }

         if (var0 != 536870912 && var0 != 805306368) {
            throw new IllegalArgumentException();
         }
      }

      return 1;
   }
}
