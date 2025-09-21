package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.ListenerSet$Event;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda29 implements ListenerSet$Event {
   public final AnalyticsListener.EventTime f$0;
   public final AudioAttributes f$1;

   @Override
   public final void invoke(Object var1) {
      DefaultAnalyticsCollector.lambda$onAudioAttributesChanged$56(this.f$0, this.f$1, (AnalyticsListener)var1);
   }
}
