package com.google.common.cache;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

@ElementTypesAreNonnullByDefault
public interface LoadingCache<K, V> extends Cache<K, V>, Function<K, V> {
   @Deprecated
   @Override
   V apply(K var1);

   @Override
   ConcurrentMap<K, V> asMap();

   V get(K var1) throws ExecutionException;

   ImmutableMap<K, V> getAll(Iterable<? extends K> var1) throws ExecutionException;

   V getUnchecked(K var1);

   void refresh(K var1);
}
