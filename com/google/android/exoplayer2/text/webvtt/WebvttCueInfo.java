package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;

public final class WebvttCueInfo {
   public final Cue cue;
   public final long endTimeUs;
   public final long startTimeUs;

   public WebvttCueInfo(Cue var1, long var2, long var4) {
      this.cue = var1;
      this.startTimeUs = var2;
      this.endTimeUs = var4;
   }
}
