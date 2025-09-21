package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

public final class FlacSeekTableSeekMap implements SeekMap {
   private final long firstFrameOffset;
   private final FlacStreamMetadata flacStreamMetadata;

   public FlacSeekTableSeekMap(FlacStreamMetadata var1, long var2) {
      this.flacStreamMetadata = var1;
      this.firstFrameOffset = var2;
   }

   private SeekPoint getSeekPoint(long var1, long var3) {
      return new SeekPoint(var1 * 1000000L / (long)this.flacStreamMetadata.sampleRate, this.firstFrameOffset + var3);
   }

   @Override
   public long getDurationUs() {
      return this.flacStreamMetadata.getDurationUs();
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      Assertions.checkStateNotNull(this.flacStreamMetadata.seekTable);
      long[] var8 = this.flacStreamMetadata.seekTable.pointSampleNumbers;
      long[] var9 = this.flacStreamMetadata.seekTable.pointOffsets;
      int var3 = Util.binarySearchFloor(var8, this.flacStreamMetadata.getSampleNumber(var1), true, false);
      long var6 = 0L;
      long var4;
      if (var3 == -1) {
         var4 = 0L;
      } else {
         var4 = var8[var3];
      }

      if (var3 != -1) {
         var6 = var9[var3];
      }

      SeekPoint var10 = this.getSeekPoint(var4, var6);
      return var10.timeUs != var1 && var3 != var8.length - 1
         ? new SeekMap.SeekPoints(var10, this.getSeekPoint(var8[++var3], var9[var3]))
         : new SeekMap.SeekPoints(var10);
   }

   @Override
   public boolean isSeekable() {
      return true;
   }
}
