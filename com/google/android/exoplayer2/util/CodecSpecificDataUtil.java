package com.google.android.exoplayer2.util;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CodecSpecificDataUtil {
   private static final String[] HEVC_GENERAL_PROFILE_SPACE_STRINGS = new String[]{"", "A", "B", "C"};
   private static final byte[] NAL_START_CODE = new byte[]{0, 0, 0, 1};

   private CodecSpecificDataUtil() {
   }

   public static String buildAvcCodecString(int var0, int var1, int var2) {
      return String.format("avc1.%02X%02X%02X", var0, var1, var2);
   }

   public static List<byte[]> buildCea708InitializationData(boolean var0) {
      byte[] var1;
      if (var0) {
         var1 = new byte[]{1};
      } else {
         var1 = new byte[]{0};
      }

      return Collections.singletonList(var1);
   }

   public static String buildHevcCodecString(int var0, boolean var1, int var2, int var3, int[] var4, int var5) {
      String var7 = HEVC_GENERAL_PROFILE_SPACE_STRINGS[var0];
      char var6;
      if (var1) {
         var6 = 'H';
      } else {
         var6 = 'L';
      }

      StringBuilder var10 = new StringBuilder(Util.formatInvariant("hvc1.%s%d.%X.%c%d", var7, var2, var3, var6, var5));
      var0 = var4.length;

      while (var0 > 0 && var4[var0 - 1] == 0) {
         var0--;
      }

      for (int var9 = 0; var9 < var0; var9++) {
         var10.append(String.format(".%02X", var4[var9]));
      }

      return var10.toString();
   }

   public static byte[] buildNalUnit(byte[] var0, int var1, int var2) {
      byte[] var4 = NAL_START_CODE;
      byte[] var3 = new byte[var4.length + var2];
      System.arraycopy(var4, 0, var3, 0, var4.length);
      System.arraycopy(var0, var1, var3, var4.length, var2);
      return var3;
   }

   private static int findNalStartCode(byte[] var0, int var1) {
      int var3 = var0.length;
      int var2 = NAL_START_CODE.length;

      while (var1 <= var3 - var2) {
         if (isNalStartCode(var0, var1)) {
            return var1;
         }

         var1++;
      }

      return -1;
   }

   private static boolean isNalStartCode(byte[] var0, int var1) {
      if (var0.length - var1 <= NAL_START_CODE.length) {
         return false;
      } else {
         int var2 = 0;

         while (true) {
            byte[] var3 = NAL_START_CODE;
            if (var2 >= var3.length) {
               return true;
            }

            if (var0[var1 + var2] != var3[var2]) {
               return false;
            }

            var2++;
         }
      }
   }

   public static Pair<Integer, Integer> parseAlacAudioSpecificConfig(byte[] var0) {
      ParsableByteArray var2 = new ParsableByteArray(var0);
      var2.setPosition(9);
      int var1 = var2.readUnsignedByte();
      var2.setPosition(20);
      return Pair.create(var2.readUnsignedIntToInt(), var1);
   }

   public static boolean parseCea708InitializationData(List<byte[]> var0) {
      int var1 = var0.size();
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 == 1) {
         var2 = var3;
         if (((byte[])var0.get(0)).length == 1) {
            var2 = var3;
            if (((byte[])var0.get(0))[0] == 1) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public static byte[][] splitNalUnits(byte[] var0) {
      if (!isNalStartCode(var0, 0)) {
         return null;
      } else {
         ArrayList var5 = new ArrayList();
         int var1 = 0;

         int var2;
         do {
            var5.add(var1);
            var2 = findNalStartCode(var0, var1 + NAL_START_CODE.length);
            var1 = var2;
         } while (var2 != -1);

         byte[][] var4 = new byte[var5.size()][];

         for (int var7 = 0; var7 < var5.size(); var7++) {
            int var3 = (Integer)var5.get(var7);
            if (var7 < var5.size() - 1) {
               var2 = (Integer)var5.get(var7 + 1);
            } else {
               var2 = var0.length;
            }

            var2 -= var3;
            byte[] var6 = new byte[var2];
            System.arraycopy(var0, var3, var6, 0, var2);
            var4[var7] = var6;
         }

         return var4;
      }
   }
}
