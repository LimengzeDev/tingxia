package com.google.common.reflect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ForwardingMapEntry;
import com.google.common.collect.ForwardingSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class MutableTypeToInstanceMap<B> extends ForwardingMap<TypeToken<? extends B>, B> implements TypeToInstanceMap<B> {
   private final Map<TypeToken<? extends B>, B> backingMap = Maps.newHashMap();

   @NullableDecl
   private <T extends B> T trustedGet(TypeToken<T> var1) {
      return (T)this.backingMap.get(var1);
   }

   @NullableDecl
   private <T extends B> T trustedPut(TypeToken<T> var1, @NullableDecl T var2) {
      return (T)this.backingMap.put(var1, (B)var2);
   }

   @Override
   protected Map<TypeToken<? extends B>, B> delegate() {
      return this.backingMap;
   }

   @Override
   public Set<Entry<TypeToken<? extends B>, B>> entrySet() {
      return MutableTypeToInstanceMap.UnmodifiableEntry.transformEntries(super.entrySet());
   }

   @NullableDecl
   @Override
   public <T extends B> T getInstance(TypeToken<T> var1) {
      return this.trustedGet(var1.rejectTypeVariables());
   }

   @NullableDecl
   @Override
   public <T extends B> T getInstance(Class<T> var1) {
      return this.trustedGet(TypeToken.of(var1));
   }

   @Deprecated
   public B put(TypeToken<? extends B> var1, B var2) {
      throw new UnsupportedOperationException("Please use putInstance() instead.");
   }

   @Deprecated
   @Override
   public void putAll(Map<? extends TypeToken<? extends B>, ? extends B> var1) {
      throw new UnsupportedOperationException("Please use putInstance() instead.");
   }

   @NullableDecl
   @Override
   public <T extends B> T putInstance(TypeToken<T> var1, @NullableDecl T var2) {
      return this.trustedPut(var1.rejectTypeVariables(), (T)var2);
   }

   @NullableDecl
   @Override
   public <T extends B> T putInstance(Class<T> var1, @NullableDecl T var2) {
      return this.trustedPut(TypeToken.of(var1), (T)var2);
   }

   private static final class UnmodifiableEntry<K, V> extends ForwardingMapEntry<K, V> {
      private final Entry<K, V> delegate;

      private UnmodifiableEntry(Entry<K, V> var1) {
         this.delegate = Preconditions.checkNotNull(var1);
      }

      private static <K, V> Iterator<Entry<K, V>> transformEntries(Iterator<Entry<K, V>> var0) {
         return Iterators.transform(var0, new Function<Entry<K, V>, Entry<K, V>>() {
            public Entry<K, V> apply(Entry<K, V> var1) {
               return new MutableTypeToInstanceMap.UnmodifiableEntry<>(var1);
            }
         });
      }

      static <K, V> Set<Entry<K, V>> transformEntries(Set<Entry<K, V>> var0) {
         return new ForwardingSet<Entry<K, V>>(var0) {
            final Set val$entries;

            {
               this.val$entries = var1;
            }

            @Override
            protected Set<Entry<K, V>> delegate() {
               return this.val$entries;
            }

            @Override
            public Iterator<Entry<K, V>> iterator() {
               return MutableTypeToInstanceMap.UnmodifiableEntry.transformEntries(super.iterator());
            }

            @Override
            public Object[] toArray() {
               return this.standardToArray();
            }

            @Override
            public <T> T[] toArray(T[] var1) {
               return (T[])this.standardToArray((T[])var1);
            }
         };
      }

      @Override
      protected Entry<K, V> delegate() {
         return this.delegate;
      }

      @Override
      public V setValue(V var1) {
         throw new UnsupportedOperationException();
      }
   }
}
