package com.google.android.exoplayer2.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.util.Util;

final class MlltSeeker implements Seeker {
   private final long durationUs;
   private final long[] referencePositions;
   private final long[] referenceTimesMs;

   private MlltSeeker(long[] var1, long[] var2, long var3) {
      this.referencePositions = var1;
      this.referenceTimesMs = var2;
      if (var3 == -9223372036854775807L) {
         var3 = Util.msToUs(var2[var2.length - 1]);
      }

      this.durationUs = var3;
   }

   public static MlltSeeker create(long var0, MlltFrame var2, long var3) {
      int var6 = var2.bytesDeviations.length;
      int var5 = var6 + 1;
      long[] var13 = new long[var5];
      long[] var11 = new long[var5];
      var13[0] = var0;
      long var9 = 0L;
      var11[0] = 0L;

      for (int var14 = 1; var14 <= var6; var14++) {
         int var7 = var2.bytesBetweenReference;
         int[] var12 = var2.bytesDeviations;
         int var8 = var14 - 1;
         var0 += (long)(var7 + var12[var8]);
         var9 += (long)(var2.millisecondsBetweenReference + var2.millisecondsDeviations[var8]);
         var13[var14] = var0;
         var11[var14] = var9;
      }

      return new MlltSeeker(var13, var11, var3);
   }

   private static Pair<Long, Long> linearlyInterpolate(long var0, long[] var2, long[] var3) {
      int var6 = Util.binarySearchFloor(var2, var0, true, true);
      long var7 = var2[var6];
      long var9 = var3[var6];
      if (++var6 == var2.length) {
         return Pair.create(var7, var9);
      } else {
         long var11 = var2[var6];
         long var13 = var3[var6];
         double var4;
         if (var11 == var7) {
            var4 = 0.0;
         } else {
            var4 = ((double)var0 - (double)var7) / (double)(var11 - var7);
         }

         return Pair.create(var0, (long)(var4 * (double)(var13 - var9)) + var9);
      }
   }

   @Override
   public long getDataEndPosition() {
      return -1L;
   }

   @Override
   public long getDurationUs() {
      return this.durationUs;
   }

   @Override
   public SeekMap.SeekPoints getSeekPoints(long var1) {
      Pair var3 = linearlyInterpolate(Util.usToMs(Util.constrainValue(var1, 0L, this.durationUs)), this.referenceTimesMs, this.referencePositions);
      return new SeekMap.SeekPoints(new SeekPoint(Util.msToUs((Long)var3.first), (Long)var3.second));
   }

   @Override
   public long getTimeUs(long var1) {
      return Util.msToUs((Long)linearlyInterpolate(var1, this.referencePositions, this.referenceTimesMs).second);
   }

   @Override
   public boolean isSeekable() {
      return true;
   }
}
