package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Util;

final class WavSeekMap implements SeekMap {
   private final long blockCount;
   private final long durationUs;
   private final long firstBlockPosition;
   private final int framesPerBlock;
   private final WavFormat wavFormat;

   public WavSeekMap(WavFormat var1, int var2, long var3, long var5) {
      this.wavFormat = var1;
      this.framesPerBlock = var2;
      this.firstBlockPosition = var3;
      var3 = (var5 - var3) / (long)var1.blockSize;
      this.blockCount = var3;
      this.durationUs = this.blockIndexToTimeUs(var3);
   }

   private long blockIndexToTimeUs(long var1) {
      return Util.scaleLargeTimestamp(var1 * (long)this.framesPerBlock, 1000000L, (long)this.wavFormat.frameRateHz);
   }

   @Override
   public long getDurationUs() {
      return this.durationUs;
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      long var9 = Util.constrainValue((long)this.wavFormat.frameRateHz * var1 / ((long)this.framesPerBlock * 1000000L), 0L, this.blockCount - 1L);
      long var3 = this.firstBlockPosition;
      long var7 = (long)this.wavFormat.blockSize;
      long var5 = this.blockIndexToTimeUs(var9);
      SeekPoint var11 = new SeekPoint(var5, var3 + var7 * var9);
      if (var5 < var1 && var9 != this.blockCount - 1L) {
         var1 = var9 + 1L;
         var3 = this.firstBlockPosition;
         var5 = (long)this.wavFormat.blockSize;
         return new SeekMap.SeekPoints(var11, new SeekPoint(this.blockIndexToTimeUs(var1), var3 + var5 * var1));
      } else {
         return new SeekMap.SeekPoints(var11);
      }
   }

   @Override
   public boolean isSeekable() {
      return true;
   }
}
