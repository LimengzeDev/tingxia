package com.google.common.collect;

import java.io.Serializable;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class ImmutableMapValues<K, V> extends ImmutableCollection<V> {
   private final ImmutableMap<K, V> map;

   ImmutableMapValues(ImmutableMap<K, V> var1) {
      this.map = var1;
   }

   @Override
   public ImmutableList<V> asList() {
      return new ImmutableList<V>(this, this.map.entrySet().asList()) {
         final ImmutableList val$entryList;

         {
            this.val$entryList = var2;
         }

         @Override
         public V get(int var1) {
            return (V)((Entry)this.val$entryList.get(var1)).getValue();
         }

         @Override
         boolean isPartialView() {
            return true;
         }

         @Override
         public int size() {
            return this.val$entryList.size();
         }
      };
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      boolean var2;
      if (var1 != null && Iterators.contains(this.iterator(), var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   boolean isPartialView() {
      return true;
   }

   @Override
   public UnmodifiableIterator<V> iterator() {
      return new UnmodifiableIterator<V>(this) {
         final UnmodifiableIterator<Entry<K, V>> entryItr;
         final ImmutableMapValues this$0;

         {
            this.this$0 = var1;
            this.entryItr = var1.map.entrySet().iterator();
         }

         @Override
         public boolean hasNext() {
            return this.entryItr.hasNext();
         }

         @Override
         public V next() {
            return this.entryItr.next().getValue();
         }
      };
   }

   @Override
   public int size() {
      return this.map.size();
   }

   @Override
   Object writeReplace() {
      return new ImmutableMapValues.SerializedForm<>(this.map);
   }

   private static class SerializedForm<V> implements Serializable {
      private static final long serialVersionUID = 0L;
      final ImmutableMap<?, V> map;

      SerializedForm(ImmutableMap<?, V> var1) {
         this.map = var1;
      }

      Object readResolve() {
         return this.map.values();
      }
   }
}
