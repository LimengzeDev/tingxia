package com.google.android.exoplayer2.upstream;

import java.util.Comparator;

// $VF: synthetic class
public final class SlidingPercentile$$ExternalSyntheticLambda1 implements Comparator {
   public static final SlidingPercentile$$ExternalSyntheticLambda1 INSTANCE = new SlidingPercentile$$ExternalSyntheticLambda1();

   @Override
   public final int compare(Object var1, Object var2) {
      return SlidingPercentile.lambda$static$1((SlidingPercentile.Sample)var1, (SlidingPercentile.Sample)var2);
   }
}
