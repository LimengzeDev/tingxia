package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;

// $VF: synthetic class
public final class DefaultTrackSelector$$ExternalSyntheticLambda0 implements DefaultTrackSelector.TrackInfo.Factory {
   public final DefaultTrackSelector.Parameters f$0;
   public final String f$1;

   @Override
   public final List create(int var1, TrackGroup var2, int[] var3) {
      return DefaultTrackSelector.lambda$selectTextTrack$4(this.f$0, this.f$1, var1, var2, var3);
   }
}
