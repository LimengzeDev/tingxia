package com.google.common.collect;

import java.util.concurrent.ConcurrentMap;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingConcurrentMap<K, V> extends ForwardingMap<K, V> implements ConcurrentMap<K, V> {
   protected ForwardingConcurrentMap() {
   }

   protected abstract ConcurrentMap<K, V> delegate();

   @CheckForNull
   @Override
   public V putIfAbsent(K var1, V var2) {
      return this.delegate().putIfAbsent((K)var1, (V)var2);
   }

   @Override
   public boolean remove(@CheckForNull Object var1, @CheckForNull Object var2) {
      return this.delegate().remove(var1, var2);
   }

   @CheckForNull
   @Override
   public V replace(K var1, V var2) {
      return this.delegate().replace((K)var1, (V)var2);
   }

   @Override
   public boolean replace(K var1, V var2, V var3) {
      return this.delegate().replace((K)var1, (V)var2, (V)var3);
   }
}
