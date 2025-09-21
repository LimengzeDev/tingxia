package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class ImmutableMapKeySet<K, V> extends IndexedImmutableSet<K> {
   private final ImmutableMap<K, V> map;

   ImmutableMapKeySet(ImmutableMap<K, V> var1) {
      this.map = var1;
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      return this.map.containsKey(var1);
   }

   @Override
   K get(int var1) {
      return this.map.entrySet().asList().get(var1).getKey();
   }

   @Override
   boolean isPartialView() {
      return true;
   }

   @Override
   public UnmodifiableIterator<K> iterator() {
      return this.map.keyIterator();
   }

   @Override
   public int size() {
      return this.map.size();
   }

   @Override
   Object writeReplace() {
      return new ImmutableMapKeySet.KeySetSerializedForm<>(this.map);
   }

   private static class KeySetSerializedForm<K> implements Serializable {
      private static final long serialVersionUID = 0L;
      final ImmutableMap<K, ?> map;

      KeySetSerializedForm(ImmutableMap<K, ?> var1) {
         this.map = var1;
      }

      Object readResolve() {
         return this.map.keySet();
      }
   }
}
