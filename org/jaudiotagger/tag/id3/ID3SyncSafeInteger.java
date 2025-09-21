package org.jaudiotagger.tag.id3;

import java.nio.ByteBuffer;

public class ID3SyncSafeInteger {
   public static final int INTEGRAL_SIZE = 4;
   public static final int MAX_SAFE_SIZE = 127;

   protected static int bufferToValue(ByteBuffer var0) {
      byte[] var1 = new byte[4];
      var0.get(var1, 0, 4);
      return bufferToValue(var1);
   }

   private static int bufferToValue(byte[] var0) {
      return ((var0[0] & 0xFF) << 21) + ((var0[1] & 0xFF) << 14) + ((var0[2] & 0xFF) << 7) + (var0[3] & 0xFF);
   }

   protected static boolean isBufferEmpty(byte[] var0) {
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         if (var0[var1] != 0) {
            return false;
         }
      }

      return true;
   }

   protected static boolean isBufferNotSyncSafe(ByteBuffer var0) {
      int var2 = var0.position();

      for (int var1 = 0; var1 < 4; var1++) {
         if ((var0.get(var2 + var1) & 128) > 0) {
            return true;
         }
      }

      return false;
   }

   protected static byte[] valueToBuffer(int var0) {
      return new byte[]{(byte)((266338304 & var0) >> 21), (byte)((2080768 & var0) >> 14), (byte)((var0 & 16256) >> 7), (byte)(var0 & 127)};
   }
}
