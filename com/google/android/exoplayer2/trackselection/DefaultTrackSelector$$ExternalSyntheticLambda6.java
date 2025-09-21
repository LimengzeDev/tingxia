package com.google.android.exoplayer2.trackselection;

import java.util.Comparator;
import java.util.List;

// $VF: synthetic class
public final class DefaultTrackSelector$$ExternalSyntheticLambda6 implements Comparator {
   public static final DefaultTrackSelector$$ExternalSyntheticLambda6 INSTANCE = new DefaultTrackSelector$$ExternalSyntheticLambda6();

   @Override
   public final int compare(Object var1, Object var2) {
      return DefaultTrackSelector.TextTrackInfo.compareSelections(
         (List<DefaultTrackSelector.TextTrackInfo>)var1, (List<DefaultTrackSelector.TextTrackInfo>)var2
      );
   }
}
