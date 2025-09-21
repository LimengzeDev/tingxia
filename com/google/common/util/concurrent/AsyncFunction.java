package com.google.common.util.concurrent;

@ElementTypesAreNonnullByDefault
public interface AsyncFunction<I, O> {
   ListenableFuture<O> apply(@ParametricNullness I var1) throws Exception;
}
