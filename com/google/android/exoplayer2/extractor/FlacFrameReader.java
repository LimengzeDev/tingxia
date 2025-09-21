package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public final class FlacFrameReader {
   private FlacFrameReader() {
   }

   private static boolean checkAndReadBlockSizeSamples(ParsableByteArray var0, FlacStreamMetadata var1, int var2) {
      var2 = readFrameBlockSizeSamplesFromKey(var0, var2);
      boolean var3;
      if (var2 != -1 && var2 <= var1.maxBlockSizeSamples) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private static boolean checkAndReadCrc(ParsableByteArray var0, int var1) {
      int var3 = var0.readUnsignedByte();
      int var2 = var0.getPosition();
      byte[] var5 = var0.getData();
      boolean var4 = true;
      if (var3 != Util.crc8(var5, var1, var2 - 1, 0)) {
         var4 = false;
      }

      return var4;
   }

   private static boolean checkAndReadFirstSampleNumber(ParsableByteArray var0, FlacStreamMetadata var1, boolean var2, FlacFrameReader.SampleNumberHolder var3) {
      long var4;
      try {
         var4 = var0.readUtf8EncodedLong();
      } catch (NumberFormatException var6) {
         return false;
      }

      if (!var2) {
         var4 *= (long)var1.maxBlockSizeSamples;
      }

      var3.sampleNumber = var4;
      return true;
   }

   public static boolean checkAndReadFrameHeader(ParsableByteArray var0, FlacStreamMetadata var1, int var2, FlacFrameReader.SampleNumberHolder var3) {
      int var4 = var0.getPosition();
      long var16 = var0.readUnsignedInt();
      long var12 = var16 >>> 16;
      long var14 = (long)var2;
      boolean var11 = false;
      if (var12 != var14) {
         return false;
      } else {
         boolean var9;
         if ((var12 & 1L) == 1L) {
            var9 = true;
         } else {
            var9 = false;
         }

         int var7 = (int)(var16 >> 12 & 15L);
         int var8 = (int)(var16 >> 8 & 15L);
         int var6 = (int)(15L & var16 >> 4);
         int var5 = (int)(var16 >> 1 & 7L);
         boolean var18;
         if ((var16 & 1L) == 1L) {
            var18 = true;
         } else {
            var18 = false;
         }

         boolean var10 = var11;
         if (checkChannelAssignment(var6, var1)) {
            var10 = var11;
            if (checkBitsPerSample(var5, var1)) {
               var10 = var11;
               if (!var18) {
                  var10 = var11;
                  if (checkAndReadFirstSampleNumber(var0, var1, var9, var3)) {
                     var10 = var11;
                     if (checkAndReadBlockSizeSamples(var0, var1, var7)) {
                        var10 = var11;
                        if (checkAndReadSampleRate(var0, var1, var8)) {
                           var10 = var11;
                           if (checkAndReadCrc(var0, var4)) {
                              var10 = true;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var10;
      }
   }

   private static boolean checkAndReadSampleRate(ParsableByteArray var0, FlacStreamMetadata var1, int var2) {
      int var5 = var1.sampleRate;
      boolean var6 = true;
      boolean var7 = true;
      boolean var8 = true;
      if (var2 == 0) {
         return true;
      } else if (var2 <= 11) {
         if (var2 == var1.sampleRateLookupKey) {
            var6 = var8;
         } else {
            var6 = false;
         }

         return var6;
      } else if (var2 == 12) {
         if (var0.readUnsignedByte() * 1000 != var5) {
            var6 = false;
         }

         return var6;
      } else if (var2 <= 14) {
         int var4 = var0.readUnsignedShort();
         int var3 = var4;
         if (var2 == 14) {
            var3 = var4 * 10;
         }

         if (var3 == var5) {
            var6 = var7;
         } else {
            var6 = false;
         }

         return var6;
      } else {
         return false;
      }
   }

   private static boolean checkBitsPerSample(int var0, FlacStreamMetadata var1) {
      boolean var2 = true;
      if (var0 == 0) {
         return true;
      } else {
         if (var0 != var1.bitsPerSampleLookupKey) {
            var2 = false;
         }

         return var2;
      }
   }

   private static boolean checkChannelAssignment(int var0, FlacStreamMetadata var1) {
      boolean var3 = false;
      boolean var2 = false;
      if (var0 <= 7) {
         if (var0 == var1.channels - 1) {
            var2 = true;
         }

         return var2;
      } else {
         var2 = var3;
         if (var0 <= 10) {
            var2 = var3;
            if (var1.channels == 2) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public static boolean checkFrameHeaderFromPeek(ExtractorInput var0, FlacStreamMetadata var1, int var2, FlacFrameReader.SampleNumberHolder var3) throws IOException {
      long var4 = var0.getPeekPosition();
      byte[] var7 = new byte[2];
      var0.peekFully(var7, 0, 2);
      if (((var7[0] & 255) << 8 | var7[1] & 255) != var2) {
         var0.resetPeekPosition();
         var0.advancePeekPosition((int)(var4 - var0.getPosition()));
         return false;
      } else {
         ParsableByteArray var6 = new ParsableByteArray(16);
         System.arraycopy(var7, 0, var6.getData(), 0, 2);
         var6.setLimit(ExtractorUtil.peekToLength(var0, var6.getData(), 2, 14));
         var0.resetPeekPosition();
         var0.advancePeekPosition((int)(var4 - var0.getPosition()));
         return checkAndReadFrameHeader(var6, var1, var2, var3);
      }
   }

   public static long getFirstSampleNumber(ExtractorInput var0, FlacStreamMetadata var1) throws IOException {
      var0.resetPeekPosition();
      boolean var3 = true;
      var0.advancePeekPosition(1);
      byte[] var4 = new byte[1];
      var0.peekFully(var4, 0, 1);
      if ((var4[0] & 1) != 1) {
         var3 = false;
      }

      var0.advancePeekPosition(2);
      byte var2;
      if (var3) {
         var2 = 7;
      } else {
         var2 = 6;
      }

      ParsableByteArray var6 = new ParsableByteArray(var2);
      var6.setLimit(ExtractorUtil.peekToLength(var0, var6.getData(), 0, var2));
      var0.resetPeekPosition();
      FlacFrameReader.SampleNumberHolder var5 = new FlacFrameReader.SampleNumberHolder();
      if (checkAndReadFirstSampleNumber(var6, var1, var3, var5)) {
         return var5.sampleNumber;
      } else {
         throw ParserException.createForMalformedContainer(null, null);
      }
   }

   public static int readFrameBlockSizeSamplesFromKey(ParsableByteArray var0, int var1) {
      switch (var1) {
         case 1:
            return 192;
         case 2:
         case 3:
         case 4:
         case 5:
            return 576 << var1 - 2;
         case 6:
            return var0.readUnsignedByte() + 1;
         case 7:
            return var0.readUnsignedShort() + 1;
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
            return 256 << var1 - 8;
         default:
            return -1;
      }
   }

   public static final class SampleNumberHolder {
      public long sampleNumber;
   }
}
