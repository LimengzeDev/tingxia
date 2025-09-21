package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.Util;

final class IndexSeeker implements Seeker {
   static final long MIN_TIME_BETWEEN_POINTS_US = 100000L;
   private final long dataEndPosition;
   private long durationUs;
   private final LongArray positions;
   private final LongArray timesUs;

   public IndexSeeker(long var1, long var3, long var5) {
      this.durationUs = var1;
      this.dataEndPosition = var5;
      LongArray var8 = new LongArray();
      this.timesUs = var8;
      LongArray var7 = new LongArray();
      this.positions = var7;
      var8.add(0L);
      var7.add(var3);
   }

   @Override
   public long getDataEndPosition() {
      return this.dataEndPosition;
   }

   @Override
   public long getDurationUs() {
      return this.durationUs;
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      int var3 = Util.binarySearchFloor(this.timesUs, var1, true, true);
      SeekPoint var4 = new SeekPoint(this.timesUs.get(var3), this.positions.get(var3));
      if (var4.timeUs != var1 && var3 != this.timesUs.size() - 1) {
         LongArray var5 = this.timesUs;
         return new SeekMap.SeekPoints(var4, new SeekPoint(var5.get(++var3), this.positions.get(var3)));
      } else {
         return new SeekMap.SeekPoints(var4);
      }
   }

   @Override
   public long getTimeUs(long var1) {
      int var3 = Util.binarySearchFloor(this.positions, var1, true, true);
      return this.timesUs.get(var3);
   }

   @Override
   public boolean isSeekable() {
      return true;
   }

   public boolean isTimeUsInIndex(long var1) {
      LongArray var5 = this.timesUs;
      int var3 = var5.size();
      boolean var4 = true;
      if (var1 - var5.get(var3 - 1) >= 100000L) {
         var4 = false;
      }

      return var4;
   }

   public void maybeAddSeekPoint(long var1, long var3) {
      if (!this.isTimeUsInIndex(var1)) {
         this.timesUs.add(var1);
         this.positions.add(var3);
      }
   }

   void setDurationUs(long var1) {
      this.durationUs = var1;
   }
}
