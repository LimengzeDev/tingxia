package com.google.android.exoplayer2.text.ssa;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

final class SsaSubtitle implements Subtitle {
   private final List<Long> cueTimesUs;
   private final List<List<Cue>> cues;

   public SsaSubtitle(List<List<Cue>> var1, List<Long> var2) {
      this.cues = var1;
      this.cueTimesUs = var2;
   }

   @Override
   public List<Cue> getCues(long var1) {
      int var3 = Util.binarySearchFloor(this.cueTimesUs, var1, true, false);
      return var3 == -1 ? Collections.emptyList() : this.cues.get(var3);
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
      if (var1 < this.cueTimesUs.size()) {
         var2 = var3;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      return this.cueTimesUs.get(var1);
   }

   @Override
   public int getEventTimeCount() {
      return this.cueTimesUs.size();
   }

   @Override
   public int getNextEventTimeIndex(long var1) {
      int var3 = Util.binarySearchCeil(this.cueTimesUs, var1, false, false);
      if (var3 >= this.cueTimesUs.size()) {
         var3 = -1;
      }

      return var3;
   }
}
