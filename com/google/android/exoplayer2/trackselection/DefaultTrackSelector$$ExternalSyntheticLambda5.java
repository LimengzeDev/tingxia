package com.google.android.exoplayer2.trackselection;

import java.util.Comparator;
import java.util.List;

// $VF: synthetic class
public final class DefaultTrackSelector$$ExternalSyntheticLambda5 implements Comparator {
   public static final DefaultTrackSelector$$ExternalSyntheticLambda5 INSTANCE = new DefaultTrackSelector$$ExternalSyntheticLambda5();

   @Override
   public final int compare(Object var1, Object var2) {
      return DefaultTrackSelector.AudioTrackInfo.compareSelections(
         (List<DefaultTrackSelector.AudioTrackInfo>)var1, (List<DefaultTrackSelector.AudioTrackInfo>)var2
      );
   }
}
