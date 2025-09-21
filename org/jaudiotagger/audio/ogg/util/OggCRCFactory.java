package org.jaudiotagger.audio.ogg.util;

import java.util.logging.Logger;

public class OggCRCFactory {
   private static long[] crc_lookup = new long[256];
   private static boolean init = false;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg");

   public static byte[] computeCRC(byte[] var0) {
      if (!init) {
         init();
      }

      long var4 = 0L;
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         int var3 = (int)(255L & var4 >>> 24 ^ (long)u(var0[var1]));
         var4 = (var4 << 8 ^ crc_lookup[var3]) & -1L;
      }

      return new byte[]{(byte)((int)(var4 & 255L)), (byte)((int)(var4 >>> 8 & 255L)), (byte)((int)(var4 >>> 16 & 255L)), (byte)((int)(var4 >>> 24 & 255L))};
   }

   public static void init() {
      for (int var0 = 0; var0 < 256; var0++) {
         long var2 = (long)(var0 << 24);

         for (int var1 = 0; var1 < 8; var1++) {
            if ((2147483648L & var2) != 0L) {
               var2 = var2 << 1 ^ 79764919L;
            } else {
               var2 <<= 1;
            }
         }

         crc_lookup[var0] = var2;
      }

      init = true;
   }

   private static int u(int var0) {
      return var0 & 0xFF;
   }

   public boolean checkCRC(byte[] var1, byte[] var2) {
      return new String(var2).equals(new String(computeCRC(var1)));
   }
}
