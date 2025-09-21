package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.util.ParsableByteArray;

public final class DolbyVisionConfig {
   public final String codecs;
   public final int level;
   public final int profile;

   private DolbyVisionConfig(int var1, int var2, String var3) {
      this.profile = var1;
      this.level = var2;
      this.codecs = var3;
   }

   public static DolbyVisionConfig parse(ParsableByteArray var0) {
      var0.skipBytes(2);
      int var2 = var0.readUnsignedByte();
      int var1 = var2 >> 1;
      var2 = var0.readUnsignedByte() >> 3 & 31 | (var2 & 1) << 5;
      String var5;
      if (var1 == 4 || var1 == 5 || var1 == 7) {
         var5 = "dvhe";
      } else if (var1 == 8) {
         var5 = "hev1";
      } else {
         if (var1 != 9) {
            return null;
         }

         var5 = "avc3";
      }

      String var3;
      if (var2 < 10) {
         var3 = ".0";
      } else {
         var3 = ".";
      }

      StringBuilder var4 = new StringBuilder(var5.length() + 24 + var3.length());
      var4.append(var5);
      var4.append(".0");
      var4.append(var1);
      var4.append(var3);
      var4.append(var2);
      return new DolbyVisionConfig(var1, var2, var4.toString());
   }
}
