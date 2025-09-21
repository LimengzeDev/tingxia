package com.drake.net.transform

import kotlinx.coroutines.Deferred

public fun <T, R> Deferred<T>.transform(block: (T) -> R): DeferredTransform<T, R> {
   return new DeferredTransform(var0, var1);
}

