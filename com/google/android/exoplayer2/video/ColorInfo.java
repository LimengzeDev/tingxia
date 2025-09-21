package com.google.android.exoplayer2.video;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Bundleable.Creator;
import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

public final class ColorInfo implements Bundleable {
   public static final Creator<ColorInfo> CREATOR = ColorInfo$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_COLOR_RANGE = 1;
   private static final int FIELD_COLOR_SPACE = 0;
   private static final int FIELD_COLOR_TRANSFER = 2;
   private static final int FIELD_HDR_STATIC_INFO = 3;
   public final int colorRange;
   public final int colorSpace;
   public final int colorTransfer;
   private int hashCode;
   public final byte[] hdrStaticInfo;

   public ColorInfo(int var1, int var2, int var3, byte[] var4) {
      this.colorSpace = var1;
      this.colorRange = var2;
      this.colorTransfer = var3;
      this.hdrStaticInfo = var4;
   }

   @Pure
   public static int isoColorPrimariesToColorSpace(int var0) {
      if (var0 != 1) {
         if (var0 != 9) {
            return var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7 ? -1 : 2;
         } else {
            return 6;
         }
      } else {
         return 1;
      }
   }

   @Pure
   public static int isoTransferCharacteristicsToColorTransfer(int var0) {
      if (var0 != 1) {
         if (var0 == 16) {
            return 6;
         }

         if (var0 == 18) {
            return 7;
         }

         if (var0 != 6 && var0 != 7) {
            return -1;
         }
      }

      return 3;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.colorSpace != var1.colorSpace
            || this.colorRange != var1.colorRange
            || this.colorTransfer != var1.colorTransfer
            || !Arrays.equals(this.hdrStaticInfo, var1.hdrStaticInfo)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         this.hashCode = (((527 + this.colorSpace) * 31 + this.colorRange) * 31 + this.colorTransfer) * 31 + Arrays.hashCode(this.hdrStaticInfo);
      }

      return this.hashCode;
   }

   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), this.colorSpace);
      var1.putInt(keyForField(1), this.colorRange);
      var1.putInt(keyForField(2), this.colorTransfer);
      var1.putByteArray(keyForField(3), this.hdrStaticInfo);
      return var1;
   }

   @Override
   public String toString() {
      int var2 = this.colorSpace;
      int var1 = this.colorRange;
      int var3 = this.colorTransfer;
      boolean var4;
      if (this.hdrStaticInfo != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      StringBuilder var5 = new StringBuilder(55);
      var5.append("ColorInfo(");
      var5.append(var2);
      var5.append(", ");
      var5.append(var1);
      var5.append(", ");
      var5.append(var3);
      var5.append(", ");
      var5.append(var4);
      var5.append(")");
      return var5.toString();
   }
}
