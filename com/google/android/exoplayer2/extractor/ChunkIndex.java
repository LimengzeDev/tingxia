package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class ChunkIndex implements SeekMap {
   private final long durationUs;
   public final long[] durationsUs;
   public final int length;
   public final long[] offsets;
   public final int[] sizes;
   public final long[] timesUs;

   public ChunkIndex(int[] var1, long[] var2, long[] var3, long[] var4) {
      this.sizes = var1;
      this.offsets = var2;
      this.durationsUs = var3;
      this.timesUs = var4;
      int var5 = var1.length;
      this.length = var5;
      if (var5 > 0) {
         this.durationUs = var3[var5 - 1] + var4[var5 - 1];
      } else {
         this.durationUs = 0L;
      }
   }

   public int getChunkIndex(long var1) {
      return Util.binarySearchFloor(this.timesUs, var1, true, true);
   }

   @Override
   public long getDurationUs() {
      return this.durationUs;
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      int var3 = this.getChunkIndex(var1);
      SeekPoint var4 = new SeekPoint(this.timesUs[var3], this.offsets[var3]);
      if (var4.timeUs < var1 && var3 != this.length - 1) {
         long[] var5 = this.timesUs;
         return new SeekMap.SeekPoints(var4, new SeekPoint(var5[++var3], this.offsets[var3]));
      } else {
         return new SeekMap.SeekPoints(var4);
      }
   }

   @Override
   public boolean isSeekable() {
      return true;
   }

   @Override
   public String toString() {
      int var1 = this.length;
      String var3 = Arrays.toString(this.sizes);
      String var4 = Arrays.toString(this.offsets);
      String var2 = Arrays.toString(this.timesUs);
      String var5 = Arrays.toString(this.durationsUs);
      StringBuilder var6 = new StringBuilder(
         String.valueOf(var3).length() + 71 + String.valueOf(var4).length() + String.valueOf(var2).length() + String.valueOf(var5).length()
      );
      var6.append("ChunkIndex(length=");
      var6.append(var1);
      var6.append(", sizes=");
      var6.append(var3);
      var6.append(", offsets=");
      var6.append(var4);
      var6.append(", timeUs=");
      var6.append(var2);
      var6.append(", durationsUs=");
      var6.append(var5);
      var6.append(")");
      return var6.toString();
   }
}
