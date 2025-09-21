package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

public final class SeekParameters {
   public static final SeekParameters CLOSEST_SYNC = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);
   public static final SeekParameters DEFAULT;
   public static final SeekParameters EXACT;
   public static final SeekParameters NEXT_SYNC = new SeekParameters(0L, Long.MAX_VALUE);
   public static final SeekParameters PREVIOUS_SYNC = new SeekParameters(Long.MAX_VALUE, 0L);
   public final long toleranceAfterUs;
   public final long toleranceBeforeUs;

   static {
      SeekParameters var0 = new SeekParameters(0L, 0L);
      EXACT = var0;
      DEFAULT = var0;
   }

   public SeekParameters(long var1, long var3) {
      boolean var6 = true;
      boolean var5;
      if (var1 >= 0L) {
         var5 = true;
      } else {
         var5 = false;
      }

      Assertions.checkArgument(var5);
      if (var3 >= 0L) {
         var5 = var6;
      } else {
         var5 = false;
      }

      Assertions.checkArgument(var5);
      this.toleranceBeforeUs = var1;
      this.toleranceAfterUs = var3;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.toleranceBeforeUs != var1.toleranceBeforeUs || this.toleranceAfterUs != var1.toleranceAfterUs) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (int)this.toleranceBeforeUs * 31 + (int)this.toleranceAfterUs;
   }

   public long resolveSeekPositionUs(long var1, long var3, long var5) {
      long var9 = this.toleranceBeforeUs;
      if (var9 == 0L && this.toleranceAfterUs == 0L) {
         return var1;
      } else {
         long var11 = Util.subtractWithOverflowDefault(var1, var9, Long.MIN_VALUE);
         var9 = Util.addWithOverflowDefault(var1, this.toleranceAfterUs, Long.MAX_VALUE);
         boolean var8 = true;
         boolean var7;
         if (var11 <= var3 && var3 <= var9) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (var11 > var5 || var5 > var9) {
            var8 = false;
         }

         if (var7 && var8) {
            return Math.abs(var3 - var1) <= Math.abs(var5 - var1) ? var3 : var5;
         } else if (var7) {
            return var3;
         } else {
            return var8 ? var5 : var11;
         }
      }
   }
}
