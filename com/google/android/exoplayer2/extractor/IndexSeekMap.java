package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

public final class IndexSeekMap implements SeekMap {
   private final long durationUs;
   private final boolean isSeekable;
   private final long[] positions;
   private final long[] timesUs;

   public IndexSeekMap(long[] var1, long[] var2, long var3) {
      boolean var7;
      if (var1.length == var2.length) {
         var7 = true;
      } else {
         var7 = false;
      }

      Assertions.checkArgument(var7);
      int var6 = var2.length;
      if (var6 > 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      this.isSeekable = var7;
      if (var7 && var2[0] > 0L) {
         int var5 = var6 + 1;
         long[] var9 = new long[var5];
         this.positions = var9;
         long[] var8 = new long[var5];
         this.timesUs = var8;
         System.arraycopy(var1, 0, var9, 1, var6);
         System.arraycopy(var2, 0, var8, 1, var6);
      } else {
         this.positions = var1;
         this.timesUs = var2;
      }

      this.durationUs = var3;
   }

   @Override
   public long getDurationUs() {
      return this.durationUs;
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      if (!this.isSeekable) {
         return new SeekMap.SeekPoints(SeekPoint.START);
      } else {
         int var3 = Util.binarySearchFloor(this.timesUs, var1, true, true);
         SeekPoint var4 = new SeekPoint(this.timesUs[var3], this.positions[var3]);
         if (var4.timeUs != var1 && var3 != this.timesUs.length - 1) {
            long[] var5 = this.timesUs;
            return new SeekMap.SeekPoints(var4, new SeekPoint(var5[++var3], this.positions[var3]));
         } else {
            return new SeekMap.SeekPoints(var4);
         }
      }
   }

   @Override
   public boolean isSeekable() {
      return this.isSeekable;
   }
}
