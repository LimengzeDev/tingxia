package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet$Event;

// $VF: synthetic class
public final class DefaultAnalyticsCollector$$ExternalSyntheticLambda9 implements ListenerSet$Event {
   public final AnalyticsListener.EventTime f$0;
   public final int f$1;
   public final Player.PositionInfo f$2;
   public final Player.PositionInfo f$3;

   @Override
   public final void invoke(Object var1) {
      DefaultAnalyticsCollector.lambda$onPositionDiscontinuity$44(this.f$0, this.f$1, this.f$2, this.f$3, (AnalyticsListener)var1);
   }
}
