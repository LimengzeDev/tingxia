package com.google.common.util.concurrent;

@ElementTypesAreNonnullByDefault
public interface FutureCallback<V> {
   void onFailure(Throwable var1);

   void onSuccess(@ParametricNullness V var1);
}
