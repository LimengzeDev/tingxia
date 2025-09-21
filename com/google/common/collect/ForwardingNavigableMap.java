package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedMap;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableMap<K, V> extends ForwardingSortedMap<K, V> implements NavigableMap<K, V> {
   protected ForwardingNavigableMap() {
   }

   @CheckForNull
   @Override
   public Entry<K, V> ceilingEntry(@ParametricNullness K var1) {
      return this.delegate().ceilingEntry((K)var1);
   }

   @CheckForNull
   @Override
   public K ceilingKey(@ParametricNullness K var1) {
      return this.delegate().ceilingKey((K)var1);
   }

   protected abstract NavigableMap<K, V> delegate();

   @Override
   public NavigableSet<K> descendingKeySet() {
      return this.delegate().descendingKeySet();
   }

   @Override
   public NavigableMap<K, V> descendingMap() {
      return this.delegate().descendingMap();
   }

   @CheckForNull
   @Override
   public Entry<K, V> firstEntry() {
      return this.delegate().firstEntry();
   }

   @CheckForNull
   @Override
   public Entry<K, V> floorEntry(@ParametricNullness K var1) {
      return this.delegate().floorEntry((K)var1);
   }

   @CheckForNull
   @Override
   public K floorKey(@ParametricNullness K var1) {
      return this.delegate().floorKey((K)var1);
   }

   @Override
   public NavigableMap<K, V> headMap(@ParametricNullness K var1, boolean var2) {
      return this.delegate().headMap((K)var1, var2);
   }

   @CheckForNull
   @Override
   public Entry<K, V> higherEntry(@ParametricNullness K var1) {
      return this.delegate().higherEntry((K)var1);
   }

   @CheckForNull
   @Override
   public K higherKey(@ParametricNullness K var1) {
      return this.delegate().higherKey((K)var1);
   }

   @CheckForNull
   @Override
   public Entry<K, V> lastEntry() {
      return this.delegate().lastEntry();
   }

   @CheckForNull
   @Override
   public Entry<K, V> lowerEntry(@ParametricNullness K var1) {
      return this.delegate().lowerEntry((K)var1);
   }

   @CheckForNull
   @Override
   public K lowerKey(@ParametricNullness K var1) {
      return this.delegate().lowerKey((K)var1);
   }

   @Override
   public NavigableSet<K> navigableKeySet() {
      return this.delegate().navigableKeySet();
   }

   @CheckForNull
   @Override
   public Entry<K, V> pollFirstEntry() {
      return this.delegate().pollFirstEntry();
   }

   @CheckForNull
   @Override
   public Entry<K, V> pollLastEntry() {
      return this.delegate().pollLastEntry();
   }

   @CheckForNull
   protected Entry<K, V> standardCeilingEntry(@ParametricNullness K var1) {
      return this.tailMap((K)var1, true).firstEntry();
   }

   @CheckForNull
   protected K standardCeilingKey(@ParametricNullness K var1) {
      return Maps.keyOrNull(this.ceilingEntry((K)var1));
   }

   protected NavigableSet<K> standardDescendingKeySet() {
      return this.descendingMap().navigableKeySet();
   }

   @CheckForNull
   protected Entry<K, V> standardFirstEntry() {
      return Iterables.getFirst(this.entrySet(), null);
   }

   protected K standardFirstKey() {
      Entry var1 = this.firstEntry();
      if (var1 != null) {
         return (K)var1.getKey();
      } else {
         throw new NoSuchElementException();
      }
   }

   @CheckForNull
   protected Entry<K, V> standardFloorEntry(@ParametricNullness K var1) {
      return this.headMap((K)var1, true).lastEntry();
   }

   @CheckForNull
   protected K standardFloorKey(@ParametricNullness K var1) {
      return Maps.keyOrNull(this.floorEntry((K)var1));
   }

   protected SortedMap<K, V> standardHeadMap(@ParametricNullness K var1) {
      return this.headMap((K)var1, false);
   }

   @CheckForNull
   protected Entry<K, V> standardHigherEntry(@ParametricNullness K var1) {
      return this.tailMap((K)var1, false).firstEntry();
   }

   @CheckForNull
   protected K standardHigherKey(@ParametricNullness K var1) {
      return Maps.keyOrNull(this.higherEntry((K)var1));
   }

   @CheckForNull
   protected Entry<K, V> standardLastEntry() {
      return Iterables.getFirst(this.descendingMap().entrySet(), null);
   }

   protected K standardLastKey() {
      Entry var1 = this.lastEntry();
      if (var1 != null) {
         return (K)var1.getKey();
      } else {
         throw new NoSuchElementException();
      }
   }

   @CheckForNull
   protected Entry<K, V> standardLowerEntry(@ParametricNullness K var1) {
      return this.headMap((K)var1, false).lastEntry();
   }

   @CheckForNull
   protected K standardLowerKey(@ParametricNullness K var1) {
      return Maps.keyOrNull(this.lowerEntry((K)var1));
   }

   @CheckForNull
   protected Entry<K, V> standardPollFirstEntry() {
      return Iterators.pollNext(this.entrySet().iterator());
   }

   @CheckForNull
   protected Entry<K, V> standardPollLastEntry() {
      return Iterators.pollNext(this.descendingMap().entrySet().iterator());
   }

   @Override
   protected SortedMap<K, V> standardSubMap(@ParametricNullness K var1, @ParametricNullness K var2) {
      return this.subMap((K)var1, true, (K)var2, false);
   }

   protected SortedMap<K, V> standardTailMap(@ParametricNullness K var1) {
      return this.tailMap((K)var1, true);
   }

   @Override
   public NavigableMap<K, V> subMap(@ParametricNullness K var1, boolean var2, @ParametricNullness K var3, boolean var4) {
      return this.delegate().subMap((K)var1, var2, (K)var3, var4);
   }

   @Override
   public NavigableMap<K, V> tailMap(@ParametricNullness K var1, boolean var2) {
      return this.delegate().tailMap((K)var1, var2);
   }

   protected class StandardDescendingMap extends Maps.DescendingMap<K, V> {
      final ForwardingNavigableMap this$0;

      public StandardDescendingMap(ForwardingNavigableMap var1) {
         this.this$0 = var1;
      }

      @Override
      protected Iterator<Entry<K, V>> entryIterator() {
         return new Iterator<Entry<K, V>>(this) {
            @CheckForNull
            private Entry<K, V> nextOrNull;
            final ForwardingNavigableMap.StandardDescendingMap this$1;
            @CheckForNull
            private Entry<K, V> toRemove;

            {
               this.this$1 = var1;
               this.toRemove = null;
               this.nextOrNull = var1.forward().lastEntry();
            }

            @Override
            public boolean hasNext() {
               boolean var1;
               if (this.nextOrNull != null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public Entry<K, V> next() {
               Entry var1 = this.nextOrNull;
               if (var1 != null) {
                  this.toRemove = var1;
                  this.nextOrNull = this.this$1.forward().lowerEntry(this.nextOrNull.getKey());
                  return var1;
               } else {
                  throw new NoSuchElementException();
               }
            }

            @Override
            public void remove() {
               if (this.toRemove != null) {
                  this.this$1.forward().remove(this.toRemove.getKey());
                  this.toRemove = null;
               } else {
                  throw new IllegalStateException("no calls to next() since the last call to remove()");
               }
            }
         };
      }

      @Override
      NavigableMap<K, V> forward() {
         return this.this$0;
      }
   }

   protected class StandardNavigableKeySet extends Maps.NavigableKeySet<K, V> {
      public StandardNavigableKeySet(ForwardingNavigableMap var1) {
         super(var1);
      }
   }
}
