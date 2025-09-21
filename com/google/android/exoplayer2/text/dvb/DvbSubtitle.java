package com.google.android.exoplayer2.text.dvb;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import java.util.List;

final class DvbSubtitle implements Subtitle {
   private final List<Cue> cues;

   public DvbSubtitle(List<Cue> var1) {
      this.cues = var1;
   }

   @Override
   public List<Cue> getCues(long var1) {
      return this.cues;
   }

   @Override
   public long getEventTime(int var1) {
      return 0L;
   }

   @Override
   public int getEventTimeCount() {
      return 1;
   }

   @Override
   public int getNextEventTimeIndex(long var1) {
      return -1;
   }
}
