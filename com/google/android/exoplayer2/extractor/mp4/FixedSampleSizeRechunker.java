package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Util;

final class FixedSampleSizeRechunker {
   private static final int MAX_SAMPLE_SIZE = 8192;

   private FixedSampleSizeRechunker() {
   }

   public static FixedSampleSizeRechunker.Results rechunk(int var0, long[] var1, int[] var2, long var3) {
      int var10 = 8192 / var0;
      int var7 = var2.length;
      int var8 = 0;
      int var5 = 0;

      int var6;
      for (var6 = 0; var5 < var7; var5++) {
         var6 += Util.ceilDivide(var2[var5], var10);
      }

      long[] var17 = new long[var6];
      int[] var16 = new int[var6];
      long[] var14 = new long[var6];
      int[] var15 = new int[var6];
      int var9 = 0;
      var6 = 0;
      var7 = 0;

      for (int var18 = var8; var18 < var2.length; var18++) {
         var8 = var2[var18];

         for (long var12 = var1[var18]; var8 > 0; var6++) {
            int var11 = Math.min(var10, var8);
            var17[var6] = var12;
            var16[var6] = var0 * var11;
            var7 = Math.max(var7, var16[var6]);
            var14[var6] = (long)var9 * var3;
            var15[var6] = 1;
            var12 += (long)var16[var6];
            var9 += var11;
            var8 -= var11;
         }
      }

      return new FixedSampleSizeRechunker.Results(var17, var16, var7, var14, var15, var3 * (long)var9);
   }

   public static final class Results {
      public final long duration;
      public final int[] flags;
      public final int maximumSize;
      public final long[] offsets;
      public final int[] sizes;
      public final long[] timestamps;

      private Results(long[] var1, int[] var2, int var3, long[] var4, int[] var5, long var6) {
         this.offsets = var1;
         this.sizes = var2;
         this.maximumSize = var3;
         this.timestamps = var4;
         this.flags = var5;
         this.duration = var6;
      }
   }
}
