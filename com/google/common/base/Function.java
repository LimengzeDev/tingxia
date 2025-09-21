package com.google.common.base;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface Function<F, T> {
   @ParametricNullness
   T apply(@ParametricNullness F var1);

   @Override
   boolean equals(@CheckForNull Object var1);
}
