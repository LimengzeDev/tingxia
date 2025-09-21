package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.decoder.DecoderOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.util.List;

public abstract class SubtitleOutputBuffer extends DecoderOutputBuffer implements Subtitle {
   private long subsampleOffsetUs;
   private Subtitle subtitle;

   @Override
   public void clear() {
      super.clear();
      this.subtitle = null;
   }

   @Override
   public List<Cue> getCues(long var1) {
      return ((Subtitle)Assertions.checkNotNull(this.subtitle)).getCues(var1 - this.subsampleOffsetUs);
   }

   @Override
   public long getEventTime(int var1) {
      return ((Subtitle)Assertions.checkNotNull(this.subtitle)).getEventTime(var1) + this.subsampleOffsetUs;
   }

   @Override
   public int getEventTimeCount() {
      return ((Subtitle)Assertions.checkNotNull(this.subtitle)).getEventTimeCount();
   }

   @Override
   public int getNextEventTimeIndex(long var1) {
      return ((Subtitle)Assertions.checkNotNull(this.subtitle)).getNextEventTimeIndex(var1 - this.subsampleOffsetUs);
   }

   public void setContent(long var1, Subtitle var3, long var4) {
      this.timeUs = var1;
      this.subtitle = var3;
      var1 = var4;
      if (var4 == Long.MAX_VALUE) {
         var1 = this.timeUs;
      }

      this.subsampleOffsetUs = var1;
   }
}
