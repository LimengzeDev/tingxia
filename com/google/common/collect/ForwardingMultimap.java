package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingMultimap<K, V> extends ForwardingObject implements Multimap<K, V> {
   protected ForwardingMultimap() {
   }

   @Override
   public Map<K, Collection<V>> asMap() {
      return this.delegate().asMap();
   }

   @Override
   public void clear() {
      this.delegate().clear();
   }

   @Override
   public boolean containsEntry(@CheckForNull Object var1, @CheckForNull Object var2) {
      return this.delegate().containsEntry(var1, var2);
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      return this.delegate().containsKey(var1);
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      return this.delegate().containsValue(var1);
   }

   protected abstract Multimap<K, V> delegate();

   @Override
   public Collection<Entry<K, V>> entries() {
      return this.delegate().entries();
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2;
      if (var1 != this && !this.delegate().equals(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @Override
   public Collection<V> get(@ParametricNullness K var1) {
      return this.delegate().get((K)var1);
   }

   @Override
   public int hashCode() {
      return this.delegate().hashCode();
   }

   @Override
   public boolean isEmpty() {
      return this.delegate().isEmpty();
   }

   @Override
   public Set<K> keySet() {
      return this.delegate().keySet();
   }

   @Override
   public Multiset<K> keys() {
      return this.delegate().keys();
   }

   @Override
   public boolean put(@ParametricNullness K var1, @ParametricNullness V var2) {
      return this.delegate().put((K)var1, (V)var2);
   }

   @Override
   public boolean putAll(Multimap<? extends K, ? extends V> var1) {
      return this.delegate().putAll(var1);
   }

   @Override
   public boolean putAll(@ParametricNullness K var1, Iterable<? extends V> var2) {
      return this.delegate().putAll((K)var1, var2);
   }

   @Override
   public boolean remove(@CheckForNull Object var1, @CheckForNull Object var2) {
      return this.delegate().remove(var1, var2);
   }

   @Override
   public Collection<V> removeAll(@CheckForNull Object var1) {
      return this.delegate().removeAll(var1);
   }

   @Override
   public Collection<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2) {
      return this.delegate().replaceValues((K)var1, var2);
   }

   @Override
   public int size() {
      return this.delegate().size();
   }

   @Override
   public Collection<V> values() {
      return this.delegate().values();
   }
}
