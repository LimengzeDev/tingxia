package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class MapIteratorCache<K, V> {
   private final Map<K, V> backingMap;
   @CheckForNull
   private transient volatile Entry<K, V> cacheEntry;

   MapIteratorCache(Map<K, V> var1) {
      this.backingMap = Preconditions.checkNotNull(var1);
   }

   final void clear() {
      this.clearCache();
      this.backingMap.clear();
   }

   void clearCache() {
      this.cacheEntry = null;
   }

   final boolean containsKey(@CheckForNull Object var1) {
      boolean var2;
      if (this.getIfCached(var1) == null && !this.backingMap.containsKey(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @CheckForNull
   V get(Object var1) {
      Preconditions.checkNotNull(var1);
      Object var2 = this.getIfCached(var1);
      return (V)(var2 == null ? this.getWithoutCaching(var1) : var2);
   }

   @CheckForNull
   V getIfCached(@CheckForNull Object var1) {
      Entry var2 = this.cacheEntry;
      return (V)(var2 != null && var2.getKey() == var1 ? var2.getValue() : null);
   }

   @CheckForNull
   final V getWithoutCaching(Object var1) {
      Preconditions.checkNotNull(var1);
      return this.backingMap.get(var1);
   }

   @CheckForNull
   final V put(K var1, V var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      this.clearCache();
      return this.backingMap.put((K)var1, (V)var2);
   }

   @CheckForNull
   final V remove(Object var1) {
      Preconditions.checkNotNull(var1);
      this.clearCache();
      return this.backingMap.remove(var1);
   }

   final Set<K> unmodifiableKeySet() {
      return new AbstractSet<K>(this) {
         final MapIteratorCache this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            return this.this$0.containsKey(var1);
         }

         public UnmodifiableIterator<K> iterator() {
            return new UnmodifiableIterator<K>(this, this.this$0.backingMap.entrySet().iterator()) {
               final <unrepresentable> this$1;
               final Iterator val$entryIterator;

               {
                  this.this$1 = var1;
                  this.val$entryIterator = var2;
               }

               @Override
               public boolean hasNext() {
                  return this.val$entryIterator.hasNext();
               }

               @Override
               public K next() {
                  Entry var1 = (Entry)this.val$entryIterator.next();
                  this.this$1.this$0.cacheEntry = var1;
                  return (K)var1.getKey();
               }
            };
         }

         @Override
         public int size() {
            return this.this$0.backingMap.size();
         }
      };
   }
}
