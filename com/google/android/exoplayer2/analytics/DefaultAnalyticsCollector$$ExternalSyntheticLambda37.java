package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet$Event;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda37 implements ListenerSet$Event {
   public final AnalyticsListener.EventTime f$0;
   public final LoadEventInfo f$1;
   public final MediaLoadData f$2;

   @Override
   public final void invoke(Object var1) {
      DefaultAnalyticsCollector.lambda$onLoadCompleted$24(this.f$0, this.f$1, this.f$2, (AnalyticsListener)var1);
   }
}
