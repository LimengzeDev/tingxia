package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.util.ParsableByteArray;

public final class TsUtil {
   private TsUtil() {
   }

   public static int findSyncBytePosition(byte[] var0, int var1, int var2) {
      while (var1 < var2 && var0[var1] != 71) {
         var1++;
      }

      return var1;
   }

   public static boolean isStartOfTsPacket(byte[] var0, int var1, int var2, int var3) {
      int var5 = -4;

      for (int var4 = 0; var5 <= 4; var5++) {
         int var6 = var5 * 188 + var3;
         if (var6 >= var1 && var6 < var2 && var0[var6] == 71) {
            var6 = var4 + 1;
            var4 = var6;
            if (var6 == 5) {
               return true;
            }
         } else {
            var4 = 0;
         }
      }

      return false;
   }

   public static long readPcrFromPacket(ParsableByteArray var0, int var1, int var2) {
      var0.setPosition(var1);
      if (var0.bytesLeft() < 5) {
         return -9223372036854775807L;
      } else {
         var1 = var0.readInt();
         if ((8388608 & var1) != 0) {
            return -9223372036854775807L;
         } else if ((2096896 & var1) >> 8 != var2) {
            return -9223372036854775807L;
         } else {
            boolean var7 = true;
            boolean var5;
            if ((var1 & 32) != 0) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (!var5) {
               return -9223372036854775807L;
            } else {
               if (var0.readUnsignedByte() >= 7 && var0.bytesLeft() >= 7) {
                  if ((var0.readUnsignedByte() & 16) == 16) {
                     var5 = var7;
                  } else {
                     var5 = false;
                  }

                  if (var5) {
                     byte[] var3 = new byte[6];
                     var0.readBytes(var3, 0, 6);
                     return readPcrValueFromPcrBytes(var3);
                  }
               }

               return -9223372036854775807L;
            }
         }
      }
   }

   private static long readPcrValueFromPcrBytes(byte[] var0) {
      return ((long)var0[0] & 255L) << 25
         | ((long)var0[1] & 255L) << 17
         | ((long)var0[2] & 255L) << 9
         | ((long)var0[3] & 255L) << 1
         | (255L & (long)var0[4]) >> 7;
   }
}
