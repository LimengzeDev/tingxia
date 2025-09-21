package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.EnumMap;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class ImmutableEnumMap<K extends Enum<K>, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {
   private final transient EnumMap<K, V> delegate;

   private ImmutableEnumMap(EnumMap<K, V> var1) {
      this.delegate = var1;
      Preconditions.checkArgument(var1.isEmpty() ^ true);
   }

   static <K extends Enum<K>, V> ImmutableMap<K, V> asImmutable(EnumMap<K, V> var0) {
      int var1 = var0.size();
      if (var1 != 0) {
         if (var1 != 1) {
            return new ImmutableEnumMap<>(var0);
         } else {
            Entry var2 = Iterables.getOnlyElement(var0.entrySet());
            return ImmutableMap.of((K)var2.getKey(), (V)var2.getValue());
         }
      } else {
         return ImmutableMap.of();
      }
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      return this.delegate.containsKey(var1);
   }

   @Override
   UnmodifiableIterator<Entry<K, V>> entryIterator() {
      return Maps.unmodifiableEntryIterator(this.delegate.entrySet().iterator());
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 == this) {
         return true;
      } else {
         Object var2 = var1;
         if (var1 instanceof ImmutableEnumMap) {
            var2 = ((ImmutableEnumMap)var1).delegate;
         }

         return this.delegate.equals(var2);
      }
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1) {
      return this.delegate.get(var1);
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   UnmodifiableIterator<K> keyIterator() {
      return Iterators.unmodifiableIterator(this.delegate.keySet().iterator());
   }

   @Override
   public int size() {
      return this.delegate.size();
   }

   @Override
   Object writeReplace() {
      return new ImmutableEnumMap.EnumSerializedForm<>(this.delegate);
   }

   private static class EnumSerializedForm<K extends Enum<K>, V> implements Serializable {
      private static final long serialVersionUID = 0L;
      final EnumMap<K, V> delegate;

      EnumSerializedForm(EnumMap<K, V> var1) {
         this.delegate = var1;
      }

      Object readResolve() {
         return new ImmutableEnumMap(this.delegate);
      }
   }
}
