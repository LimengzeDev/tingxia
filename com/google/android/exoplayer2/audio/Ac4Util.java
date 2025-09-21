package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public final class Ac4Util {
   public static final int AC40_SYNCWORD = 44096;
   public static final int AC41_SYNCWORD = 44097;
   private static final int CHANNEL_COUNT_2 = 2;
   public static final int HEADER_SIZE_FOR_PARSER = 16;
   public static final int MAX_RATE_BYTES_PER_SECOND = 336000;
   private static final int[] SAMPLE_COUNT = new int[]{2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
   public static final int SAMPLE_HEADER_SIZE = 7;

   private Ac4Util() {
   }

   public static void getAc4SampleHeader(int var0, ParsableByteArray var1) {
      var1.reset(7);
      byte[] var2 = var1.getData();
      var2[0] = -84;
      var2[1] = 64;
      var2[2] = -1;
      var2[3] = -1;
      var2[4] = (byte)(var0 >> 16 & 0xFF);
      var2[5] = (byte)(var0 >> 8 & 0xFF);
      var2[6] = (byte)(var0 & 0xFF);
   }

   public static Format parseAc4AnnexEFormat(ParsableByteArray var0, String var1, String var2, DrmInitData var3) {
      var0.skipBytes(1);
      char var4;
      if ((var0.readUnsignedByte() & 32) >> 5 == 1) {
         var4 = '뮀';
      } else {
         var4 = '걄';
      }

      return new Format.Builder()
         .setId(var1)
         .setSampleMimeType("audio/ac4")
         .setChannelCount(2)
         .setSampleRate(var4)
         .setDrmInitData(var3)
         .setLanguage(var2)
         .build();
   }

   public static int parseAc4SyncframeAudioSampleCount(ByteBuffer var0) {
      byte[] var2 = new byte[16];
      int var1 = var0.position();
      var0.get(var2);
      ((Buffer)var0).position(var1);
      return parseAc4SyncframeInfo(new ParsableBitArray(var2)).sampleCount;
   }

   public static Ac4Util.SyncFrameInfo parseAc4SyncframeInfo(ParsableBitArray var0) {
      int var3 = var0.readBits(16);
      int var1 = var0.readBits(16);
      byte var2;
      if (var1 == 65535) {
         var1 = var0.readBits(24);
         var2 = 7;
      } else {
         var2 = 4;
      }

      var1 += var2;
      var2 = var1;
      if (var3 == 44097) {
         var2 = var1 + 2;
      }

      var1 = var0.readBits(2);
      var3 = var1;
      if (var1 == 3) {
         var3 = var1 + readVariableBits(var0, 2);
      }

      var1 = var0.readBits(10);
      if (var0.readBit() && var0.readBits(3) > 0) {
         var0.skipBits(2);
      }

      char var4;
      if (var0.readBit()) {
         var4 = '뮀';
      } else {
         var4 = '걄';
      }

      int var6 = var0.readBits(4);
      if (var4 == '걄' && var6 == 13) {
         var1 = SAMPLE_COUNT[var6];
      } else {
         if (var4 == '뮀') {
            int[] var7 = SAMPLE_COUNT;
            if (var6 < var7.length) {
               int var5;
               label60: {
                  var5 = var7[var6];
                  var1 %= 5;
                  if (var1 != 1) {
                     if (var1 == 2) {
                        if (var6 != 8 && var6 != 11) {
                           return new Ac4Util.SyncFrameInfo(var3, 2, var4, var2, var5);
                        }
                        break label60;
                     }

                     if (var1 != 3) {
                        if (var1 != 4) {
                           return new Ac4Util.SyncFrameInfo(var3, 2, var4, var2, var5);
                        }

                        if (var6 != 3 && var6 != 8 && var6 != 11) {
                           return new Ac4Util.SyncFrameInfo(var3, 2, var4, var2, var5);
                        }
                        break label60;
                     }
                  }

                  if (var6 != 3 && var6 != 8) {
                     return new Ac4Util.SyncFrameInfo(var3, 2, var4, var2, var5);
                  }
               }

               var1 = var5 + 1;
               return new Ac4Util.SyncFrameInfo(var3, 2, var4, var2, var1);
            }
         }

         var1 = 0;
      }

      return new Ac4Util.SyncFrameInfo(var3, 2, var4, var2, var1);
   }

   public static int parseAc4SyncframeSize(byte[] var0, int var1) {
      int var3 = var0.length;
      byte var2 = 7;
      if (var3 < 7) {
         return -1;
      } else {
         var3 = (var0[2] & 255) << 8 | var0[3] & 255;
         if (var3 == 65535) {
            var3 = (var0[4] & 255) << 16 | (var0[5] & 255) << 8 | var0[6] & 255;
         } else {
            var2 = 4;
         }

         int var4 = var2;
         if (var1 == 44097) {
            var4 = var2 + 2;
         }

         return var3 + var4;
      }
   }

   private static int readVariableBits(ParsableBitArray var0, int var1) {
      int var2 = 0;

      while (true) {
         var2 += var0.readBits(var1);
         if (!var0.readBit()) {
            return var2;
         }

         var2 = var2 + 1 << var1;
      }
   }

   public static final class SyncFrameInfo {
      public final int bitstreamVersion;
      public final int channelCount;
      public final int frameSize;
      public final int sampleCount;
      public final int sampleRate;

      private SyncFrameInfo(int var1, int var2, int var3, int var4, int var5) {
         this.bitstreamVersion = var1;
         this.channelCount = var2;
         this.sampleRate = var3;
         this.frameSize = var4;
         this.sampleCount = var5;
      }
   }
}
