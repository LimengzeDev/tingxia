package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;

public final class DashWrappingSegmentIndex implements DashSegmentIndex {
   private final ChunkIndex chunkIndex;
   private final long timeOffsetUs;

   public DashWrappingSegmentIndex(ChunkIndex var1, long var2) {
      this.chunkIndex = var1;
      this.timeOffsetUs = var2;
   }

   @Override
   public long getAvailableSegmentCount(long var1, long var3) {
      return (long)this.chunkIndex.length;
   }

   @Override
   public long getDurationUs(long var1, long var3) {
      return this.chunkIndex.durationsUs[(int)var1];
   }

   @Override
   public long getFirstAvailableSegmentNum(long var1, long var3) {
      return 0L;
   }

   @Override
   public long getFirstSegmentNum() {
      return 0L;
   }

   @Override
   public long getNextSegmentAvailableTimeUs(long var1, long var3) {
      return -9223372036854775807L;
   }

   @Override
   public long getSegmentCount(long var1) {
      return (long)this.chunkIndex.length;
   }

   @Override
   public long getSegmentNum(long var1, long var3) {
      return (long)this.chunkIndex.getChunkIndex(var1 + this.timeOffsetUs);
   }

   @Override
   public RangedUri getSegmentUrl(long var1) {
      long[] var4 = this.chunkIndex.offsets;
      int var3 = (int)var1;
      return new RangedUri(null, var4[var3], (long)this.chunkIndex.sizes[var3]);
   }

   @Override
   public long getTimeUs(long var1) {
      return this.chunkIndex.timesUs[(int)var1] - this.timeOffsetUs;
   }

   @Override
   public boolean isExplicit() {
      return true;
   }
}
