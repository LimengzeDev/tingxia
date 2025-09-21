package com.google.common.collect;

import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingSetMultimap<K, V> extends ForwardingMultimap<K, V> implements SetMultimap<K, V> {
   protected abstract SetMultimap<K, V> delegate();

   @Override
   public Set<Entry<K, V>> entries() {
      return this.delegate().entries();
   }

   @Override
   public Set<V> get(@ParametricNullness K var1) {
      return this.delegate().get((K)var1);
   }

   @Override
   public Set<V> removeAll(@CheckForNull Object var1) {
      return this.delegate().removeAll(var1);
   }

   @Override
   public Set<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2) {
      return this.delegate().replaceValues((K)var1, var2);
   }
}
