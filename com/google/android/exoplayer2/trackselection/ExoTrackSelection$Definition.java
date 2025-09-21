package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;

public final class ExoTrackSelection$Definition {
   public final TrackGroup group;
   public final int[] tracks;
   public final int type;

   public ExoTrackSelection$Definition(TrackGroup var1, int... var2) {
      this(var1, var2, 0);
   }

   public ExoTrackSelection$Definition(TrackGroup var1, int[] var2, int var3) {
      this.group = var1;
      this.tracks = var2;
      this.type = var3;
   }
}
