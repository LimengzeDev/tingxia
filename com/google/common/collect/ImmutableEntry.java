package com.google.common.collect;

import java.io.Serializable;

@ElementTypesAreNonnullByDefault
class ImmutableEntry<K, V> extends AbstractMapEntry<K, V> implements Serializable {
   private static final long serialVersionUID = 0L;
   @ParametricNullness
   final K key;
   @ParametricNullness
   final V value;

   ImmutableEntry(@ParametricNullness K var1, @ParametricNullness V var2) {
      this.key = (K)var1;
      this.value = (V)var2;
   }

   @ParametricNullness
   @Override
   public final K getKey() {
      return this.key;
   }

   @ParametricNullness
   @Override
   public final V getValue() {
      return this.value;
   }

   @ParametricNullness
   @Override
   public final V setValue(@ParametricNullness V var1) {
      throw new UnsupportedOperationException();
   }
}
