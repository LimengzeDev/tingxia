package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.ListenerSet$Event;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda19 implements ListenerSet$Event {
   public final AnalyticsListener.EventTime f$0;
   public final Format f$1;
   public final DecoderReuseEvaluation f$2;

   @Override
   public final void invoke(Object var1) {
      DefaultAnalyticsCollector.lambda$onVideoInputFormatChanged$15(this.f$0, this.f$1, this.f$2, (AnalyticsListener)var1);
   }
}
