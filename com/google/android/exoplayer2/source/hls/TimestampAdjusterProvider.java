package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

public final class TimestampAdjusterProvider {
   private final SparseArray<TimestampAdjuster> timestampAdjusters = new SparseArray();

   public TimestampAdjuster getAdjuster(int var1) {
      TimestampAdjuster var3 = (TimestampAdjuster)this.timestampAdjusters.get(var1);
      TimestampAdjuster var2 = var3;
      if (var3 == null) {
         var2 = new TimestampAdjuster(9223372036854775806L);
         this.timestampAdjusters.put(var1, var2);
      }

      return var2;
   }

   public void reset() {
      this.timestampAdjusters.clear();
   }
}
