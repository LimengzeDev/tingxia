package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.util.ListenerSet$Event;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda26 implements ListenerSet$Event {
   public final AnalyticsListener.EventTime f$0;
   public final PlaybackParameters f$1;

   @Override
   public final void invoke(Object var1) {
      DefaultAnalyticsCollector.lambda$onPlaybackParametersChanged$45(this.f$0, this.f$1, (AnalyticsListener)var1);
   }
}
