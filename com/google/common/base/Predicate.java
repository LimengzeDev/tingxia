package com.google.common.base;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface Predicate<T> {
   boolean apply(@ParametricNullness T var1);

   @Override
   boolean equals(@CheckForNull Object var1);
}
