package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.ListenerSet$Event;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda42 implements ListenerSet$Event {
   public final AnalyticsListener.EventTime f$0;
   public final TrackGroupArray f$1;
   public final TrackSelectionArray f$2;

   @Override
   public final void invoke(Object var1) {
      DefaultAnalyticsCollector.lambda$onTracksChanged$31(this.f$0, this.f$1, this.f$2, (AnalyticsListener)var1);
   }
}
