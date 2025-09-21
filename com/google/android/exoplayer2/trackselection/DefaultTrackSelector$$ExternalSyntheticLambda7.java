package com.google.android.exoplayer2.trackselection;

import java.util.Comparator;
import java.util.List;

// $VF: synthetic class
public final class DefaultTrackSelector$$ExternalSyntheticLambda7 implements Comparator {
   public static final DefaultTrackSelector$$ExternalSyntheticLambda7 INSTANCE = new DefaultTrackSelector$$ExternalSyntheticLambda7();

   @Override
   public final int compare(Object var1, Object var2) {
      return DefaultTrackSelector.VideoTrackInfo.compareSelections(
         (List<DefaultTrackSelector.VideoTrackInfo>)var1, (List<DefaultTrackSelector.VideoTrackInfo>)var2
      );
   }
}
