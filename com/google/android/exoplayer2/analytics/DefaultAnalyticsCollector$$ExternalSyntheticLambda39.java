package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet$Event;
import java.io.IOException;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda39 implements ListenerSet$Event {
   public final AnalyticsListener.EventTime f$0;
   public final LoadEventInfo f$1;
   public final MediaLoadData f$2;
   public final IOException f$3;
   public final boolean f$4;

   @Override
   public final void invoke(Object var1) {
      DefaultAnalyticsCollector.lambda$onLoadError$26(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (AnalyticsListener)var1);
   }
}
