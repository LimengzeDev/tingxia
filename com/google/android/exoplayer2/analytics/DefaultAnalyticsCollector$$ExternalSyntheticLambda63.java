package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet$IterationFinishedEvent;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda63 implements ListenerSet$IterationFinishedEvent {
   public final DefaultAnalyticsCollector f$0;
   public final Player f$1;

   @Override
   public final void invoke(Object var1, FlagSet var2) {
      this.f$0.lambda$setPlayer$1$DefaultAnalyticsCollector(this.f$1, (AnalyticsListener)var1, var2);
   }
}
