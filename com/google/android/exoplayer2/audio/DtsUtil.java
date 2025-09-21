package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.ParsableBitArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class DtsUtil {
   private static final int[] CHANNELS_BY_AMODE = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
   public static final int DTS_HD_MAX_RATE_BYTES_PER_SECOND = 2250000;
   public static final int DTS_MAX_RATE_BYTES_PER_SECOND = 192000;
   private static final byte FIRST_BYTE_14B_BE = 31;
   private static final byte FIRST_BYTE_14B_LE = -1;
   private static final byte FIRST_BYTE_BE = 127;
   private static final byte FIRST_BYTE_LE = -2;
   private static final int[] SAMPLE_RATE_BY_SFREQ = new int[]{-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
   private static final int SYNC_VALUE_14B_BE = 536864768;
   private static final int SYNC_VALUE_14B_LE = -14745368;
   private static final int SYNC_VALUE_BE = 2147385345;
   private static final int SYNC_VALUE_LE = -25230976;
   private static final int[] TWICE_BITRATE_KBPS_BY_RATE = new int[]{
      64,
      112,
      128,
      192,
      224,
      256,
      384,
      448,
      512,
      640,
      768,
      896,
      1024,
      1152,
      1280,
      1536,
      1920,
      2048,
      2304,
      2560,
      2688,
      2816,
      2823,
      2944,
      3072,
      3840,
      4096,
      6144,
      7680
   };

   private DtsUtil() {
   }

   public static int getDtsFrameSize(byte[] var0) {
      int var6;
      int var8;
      label26: {
         label25: {
            boolean var3 = false;
            byte var1 = var0[0];
            if (var1 != -2) {
               if (var1 == -1) {
                  var8 = (var0[7] & 3) << 12 | (var0[6] & 255) << 4;
                  var5 = var0[9];
                  break label25;
               }

               if (var1 == 31) {
                  var8 = (var0[6] & 3) << 12 | (var0[7] & 255) << 4;
                  var5 = var0[8];
                  break label25;
               }

               var8 = (var0[5] & 3) << 12 | (var0[6] & 255) << 4;
               var1 = var0[7];
            } else {
               var8 = (var0[4] & 3) << 12 | (var0[7] & 255) << 4;
               var1 = var0[6];
            }

            var6 = ((var1 & 240) >> 4 | var8) + 1;
            var8 = var3;
            break label26;
         }

         var6 = ((var5 & 60) >> 2 | var8) + 1;
         var8 = 1;
      }

      int var9 = var6;
      if (var8) {
         var9 = var6 * 16 / 14;
      }

      return var9;
   }

   private static ParsableBitArray getNormalizedFrameHeader(byte[] var0) {
      if (var0[0] == 127) {
         return new ParsableBitArray(var0);
      } else {
         var0 = Arrays.copyOf(var0, var0.length);
         if (isLittleEndianFrameHeader(var0)) {
            for (byte var2 = 0; var2 < var0.length - 1; var2 += 2) {
               byte var1 = var0[var2];
               int var3 = var2 + 1;
               var0[var2] = var0[var3];
               var0[var3] = var1;
            }
         }

         ParsableBitArray var5 = new ParsableBitArray(var0);
         if (var0[0] == 31) {
            ParsableBitArray var4 = new ParsableBitArray(var0);

            while (var4.bitsLeft() >= 16) {
               var4.skipBits(2);
               var5.putInt(var4.readBits(14), 14);
            }
         }

         var5.reset(var0);
         return var5;
      }
   }

   private static boolean isLittleEndianFrameHeader(byte[] var0) {
      boolean var1 = false;
      if (var0[0] == -2 || var0[0] == -1) {
         var1 = true;
      }

      return var1;
   }

   public static boolean isSyncWord(int var0) {
      boolean var1;
      if (var0 != 2147385345 && var0 != -25230976 && var0 != 536864768 && var0 != -14745368) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static int parseDtsAudioSampleCount(ByteBuffer var0) {
      int var5;
      int var7;
      label28: {
         var5 = var0.position();
         int var1 = var0.get(var5);
         byte var4;
         if (var1 != -2) {
            if (var1 == -1) {
               var7 = (var0.get(var5 + 4) & 7) << 4;
               var5 = var0.get(var5 + 7);
               break label28;
            }

            if (var1 == 31) {
               var7 = (var0.get(var5 + 5) & 7) << 4;
               var5 = var0.get(var5 + 6);
               break label28;
            }

            var1 = (var0.get(var5 + 4) & 1) << 6;
            var4 = var0.get(var5 + 5);
         } else {
            var1 = (var0.get(var5 + 5) & 1) << 6;
            var4 = var0.get(var5 + 4);
         }

         var4 &= 252;
         return ((var4 >> 2 | var1) + 1) * 32;
      }

      var5 &= 60;
      return ((var5 >> 2 | var7) + 1) * 32;
   }

   public static int parseDtsAudioSampleCount(byte[] var0) {
      int var4;
      int var6;
      label28: {
         int var1 = var0[0];
         if (var1 != -2) {
            if (var1 == -1) {
               var6 = (var0[4] & 7) << 4;
               var4 = var0[7];
               break label28;
            }

            if (var1 == 31) {
               var6 = (var0[5] & 7) << 4;
               var4 = var0[6];
               break label28;
            }

            var1 = (var0[4] & 1) << 6;
            var4 = var0[5];
         } else {
            var1 = (var0[5] & 1) << 6;
            var4 = var0[4];
         }

         var4 &= 252;
         return ((var4 >> 2 | var1) + 1) * 32;
      }

      var4 &= 60;
      return ((var4 >> 2 | var6) + 1) * 32;
   }

   public static Format parseDtsFormat(byte[] var0, String var1, String var2, DrmInitData var3) {
      ParsableBitArray var9 = getNormalizedFrameHeader(var0);
      var9.skipBits(60);
      int var4 = var9.readBits(6);
      int var6 = CHANNELS_BY_AMODE[var4];
      var4 = var9.readBits(4);
      int var7 = SAMPLE_RATE_BY_SFREQ[var4];
      var4 = var9.readBits(5);
      int[] var8 = TWICE_BITRATE_KBPS_BY_RATE;
      if (var4 >= var8.length) {
         var4 = -1;
      } else {
         var4 = var8[var4] * 1000 / 2;
      }

      var9.skipBits(10);
      byte var5;
      if (var9.readBits(2) > 0) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      return new Format.Builder()
         .setId(var1)
         .setSampleMimeType("audio/vnd.dts")
         .setAverageBitrate(var4)
         .setChannelCount(var6 + var5)
         .setSampleRate(var7)
         .setDrmInitData(var3)
         .setLanguage(var2)
         .build();
   }
}
