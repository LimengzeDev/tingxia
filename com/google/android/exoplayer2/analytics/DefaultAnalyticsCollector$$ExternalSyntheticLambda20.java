package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.util.ListenerSet$Event;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda20 implements ListenerSet$Event {
   public final AnalyticsListener.EventTime f$0;
   public final MediaItem f$1;
   public final int f$2;

   @Override
   public final void invoke(Object var1) {
      DefaultAnalyticsCollector.lambda$onMediaItemTransition$30(this.f$0, this.f$1, this.f$2, (AnalyticsListener)var1);
   }
}
