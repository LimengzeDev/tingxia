package com.google.android.exoplayer2.upstream;

import com.google.common.base.Predicate;
import java.util.Map.Entry;

// $VF: synthetic class
public final class DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda1 implements Predicate {
   public static final DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda1 INSTANCE = new DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda1();

   @Override
   public final boolean apply(Object var1) {
      return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$entrySet$1((Entry)var1);
   }
}
