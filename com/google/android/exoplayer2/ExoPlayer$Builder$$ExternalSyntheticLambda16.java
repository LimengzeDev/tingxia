package com.google.android.exoplayer2;

import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.util.Clock;
import com.google.common.base.Function;

// $VF: synthetic class
public final class ExoPlayer$Builder$$ExternalSyntheticLambda16 implements Function {
   public static final ExoPlayer$Builder$$ExternalSyntheticLambda16 INSTANCE = new ExoPlayer$Builder$$ExternalSyntheticLambda16();

   public final Object apply(Object var1) {
      return new DefaultAnalyticsCollector((Clock)var1);
   }
}
