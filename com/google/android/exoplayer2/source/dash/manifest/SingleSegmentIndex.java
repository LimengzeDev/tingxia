package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.source.dash.DashSegmentIndex;

final class SingleSegmentIndex implements DashSegmentIndex {
   private final RangedUri uri;

   public SingleSegmentIndex(RangedUri var1) {
      this.uri = var1;
   }

   @Override
   public long getAvailableSegmentCount(long var1, long var3) {
      return 1L;
   }

   @Override
   public long getDurationUs(long var1, long var3) {
      return var3;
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
      return 1L;
   }

   @Override
   public long getSegmentNum(long var1, long var3) {
      return 0L;
   }

   @Override
   public RangedUri getSegmentUrl(long var1) {
      return this.uri;
   }

   @Override
   public long getTimeUs(long var1) {
      return 0L;
   }

   @Override
   public boolean isExplicit() {
      return true;
   }
}
