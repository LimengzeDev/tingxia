package com.google.android.exoplayer2.text.subrip;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

final class SubripSubtitle implements Subtitle {
   private final long[] cueTimesUs;
   private final Cue[] cues;

   public SubripSubtitle(Cue[] var1, long[] var2) {
      this.cues = var1;
      this.cueTimesUs = var2;
   }

   @Override
   public List<Cue> getCues(long var1) {
      int var3 = Util.binarySearchFloor(this.cueTimesUs, var1, true, false);
      return var3 != -1 && this.cues[var3] != Cue.EMPTY ? Collections.singletonList(this.cues[var3]) : Collections.emptyList();
   }

   @Override
   public long getEventTime(int var1) {
      boolean var3 = true;
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      if (var1 < this.cueTimesUs.length) {
         var2 = var3;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      return this.cueTimesUs[var1];
   }

   @Override
   public int getEventTimeCount() {
      return this.cueTimesUs.length;
   }

   @Override
   public int getNextEventTimeIndex(long var1) {
      int var3 = Util.binarySearchCeil(this.cueTimesUs, var1, false, false);
      if (var3 >= this.cueTimesUs.length) {
         var3 = -1;
      }

      return var3;
   }
}
