package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class TreeRangeMap<K extends Comparable, V> implements RangeMap<K, V> {
   private static final RangeMap<Comparable<?>, Object> EMPTY_SUB_RANGE_MAP = new RangeMap<Comparable<?>, Object>() {
      @Override
      public Map<Range<Comparable<?>>, Object> asDescendingMapOfRanges() {
         return Collections.emptyMap();
      }

      @Override
      public Map<Range<Comparable<?>>, Object> asMapOfRanges() {
         return Collections.emptyMap();
      }

      @Override
      public void clear() {
      }

      @CheckForNull
      @Override
      public Object get(Comparable<?> var1) {
         return null;
      }

      @CheckForNull
      @Override
      public Entry<Range<Comparable<?>>, Object> getEntry(Comparable<?> var1) {
         return null;
      }

      @Override
      public void put(Range<Comparable<?>> var1, Object var2) {
         Preconditions.checkNotNull(var1);
         String var3 = String.valueOf(var1);
         var2 = new StringBuilder(String.valueOf(var3).length() + 46);
         var2.append("Cannot insert range ");
         var2.append(var3);
         var2.append(" into an empty subRangeMap");
         throw new IllegalArgumentException(var2.toString());
      }

      @Override
      public void putAll(RangeMap<Comparable<?>, Object> var1) {
         if (!var1.asMapOfRanges().isEmpty()) {
            throw new IllegalArgumentException("Cannot putAll(nonEmptyRangeMap) into an empty subRangeMap");
         }
      }

      @Override
      public void putCoalescing(Range<Comparable<?>> var1, Object var2) {
         Preconditions.checkNotNull(var1);
         var2 = String.valueOf(var1);
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 46);
         var3.append("Cannot insert range ");
         var3.append(var2);
         var3.append(" into an empty subRangeMap");
         throw new IllegalArgumentException(var3.toString());
      }

      @Override
      public void remove(Range<Comparable<?>> var1) {
         Preconditions.checkNotNull(var1);
      }

      @Override
      public Range<Comparable<?>> span() {
         throw new NoSuchElementException();
      }

      @Override
      public RangeMap<Comparable<?>, Object> subRangeMap(Range<Comparable<?>> var1) {
         Preconditions.checkNotNull(var1);
         return this;
      }
   };
   private final NavigableMap<Cut<K>, TreeRangeMap.RangeMapEntry<K, V>> entriesByLowerBound = Maps.newTreeMap();

   private TreeRangeMap() {
   }

   private static <K extends Comparable, V> Range<K> coalesce(Range<K> var0, V var1, @CheckForNull Entry<Cut<K>, TreeRangeMap.RangeMapEntry<K, V>> var2) {
      Range var3 = var0;
      if (var2 != null) {
         var3 = var0;
         if (((TreeRangeMap.RangeMapEntry)var2.getValue()).getKey().isConnected(var0)) {
            var3 = var0;
            if (((TreeRangeMap.RangeMapEntry)var2.getValue()).getValue().equals(var1)) {
               var3 = var0.span(((TreeRangeMap.RangeMapEntry)var2.getValue()).getKey());
            }
         }
      }

      return var3;
   }

   private Range<K> coalescedRange(Range<K> var1, V var2) {
      return coalesce(coalesce(var1, var2, this.entriesByLowerBound.lowerEntry(var1.lowerBound)), var2, this.entriesByLowerBound.floorEntry(var1.upperBound));
   }

   public static <K extends Comparable, V> TreeRangeMap<K, V> create() {
      return new TreeRangeMap<>();
   }

   private RangeMap<K, V> emptySubRangeMap() {
      return (RangeMap<K, V>)EMPTY_SUB_RANGE_MAP;
   }

   private void putRangeMapEntry(Cut<K> var1, Cut<K> var2, V var3) {
      this.entriesByLowerBound.put(var1, new TreeRangeMap.RangeMapEntry<>(var1, var2, (V)var3));
   }

   @Override
   public Map<Range<K>, V> asDescendingMapOfRanges() {
      return new TreeRangeMap.AsMapOfRanges(this, this.entriesByLowerBound.descendingMap().values());
   }

   @Override
   public Map<Range<K>, V> asMapOfRanges() {
      return new TreeRangeMap.AsMapOfRanges(this, this.entriesByLowerBound.values());
   }

   @Override
   public void clear() {
      this.entriesByLowerBound.clear();
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 instanceof RangeMap) {
         var1 = var1;
         return this.asMapOfRanges().equals(var1.asMapOfRanges());
      } else {
         return false;
      }
   }

   @CheckForNull
   @Override
   public V get(K var1) {
      Entry var2 = this.getEntry((K)var1);
      Object var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.getValue();
      }

      return (V)var3;
   }

   @CheckForNull
   @Override
   public Entry<Range<K>, V> getEntry(K var1) {
      Entry var2 = this.entriesByLowerBound.floorEntry(Cut.belowValue((K)var1));
      return var2 != null && ((TreeRangeMap.RangeMapEntry)var2.getValue()).contains(var1) ? (Entry)var2.getValue() : null;
   }

   @Override
   public int hashCode() {
      return this.asMapOfRanges().hashCode();
   }

   @Override
   public void put(Range<K> var1, V var2) {
      if (!var1.isEmpty()) {
         Preconditions.checkNotNull(var2);
         this.remove(var1);
         this.entriesByLowerBound.put(var1.lowerBound, new TreeRangeMap.RangeMapEntry<>(var1, (V)var2));
      }
   }

   @Override
   public void putAll(RangeMap<K, V> var1) {
      for (Entry var3 : var1.asMapOfRanges().entrySet()) {
         this.put((Range<K>)var3.getKey(), (V)var3.getValue());
      }
   }

   @Override
   public void putCoalescing(Range<K> var1, V var2) {
      if (this.entriesByLowerBound.isEmpty()) {
         this.put(var1, (V)var2);
      } else {
         this.put(this.coalescedRange(var1, Preconditions.checkNotNull((V)var2)), (V)var2);
      }
   }

   @Override
   public void remove(Range<K> var1) {
      if (!var1.isEmpty()) {
         Entry var2 = this.entriesByLowerBound.lowerEntry(var1.lowerBound);
         if (var2 != null) {
            TreeRangeMap.RangeMapEntry var3 = (TreeRangeMap.RangeMapEntry)var2.getValue();
            if (var3.getUpperBound().compareTo(var1.lowerBound) > 0) {
               if (var3.getUpperBound().compareTo(var1.upperBound) > 0) {
                  this.putRangeMapEntry(var1.upperBound, var3.getUpperBound(), (V)((TreeRangeMap.RangeMapEntry)var2.getValue()).getValue());
               }

               this.putRangeMapEntry(var3.getLowerBound(), var1.lowerBound, (V)((TreeRangeMap.RangeMapEntry)var2.getValue()).getValue());
            }
         }

         var2 = this.entriesByLowerBound.lowerEntry(var1.upperBound);
         if (var2 != null) {
            TreeRangeMap.RangeMapEntry var5 = (TreeRangeMap.RangeMapEntry)var2.getValue();
            if (var5.getUpperBound().compareTo(var1.upperBound) > 0) {
               this.putRangeMapEntry(var1.upperBound, var5.getUpperBound(), (V)((TreeRangeMap.RangeMapEntry)var2.getValue()).getValue());
            }
         }

         this.entriesByLowerBound.subMap(var1.lowerBound, var1.upperBound).clear();
      }
   }

   @Override
   public Range<K> span() {
      Entry var1 = this.entriesByLowerBound.firstEntry();
      Entry var2 = this.entriesByLowerBound.lastEntry();
      if (var1 != null && var2 != null) {
         return Range.create(
            ((TreeRangeMap.RangeMapEntry)var1.getValue()).getKey().lowerBound, ((TreeRangeMap.RangeMapEntry)var2.getValue()).getKey().upperBound
         );
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public RangeMap<K, V> subRangeMap(Range<K> var1) {
      return (RangeMap<K, V>)(var1.equals(Range.all()) ? this : new TreeRangeMap.SubRangeMap(this, var1));
   }

   @Override
   public String toString() {
      return this.entriesByLowerBound.values().toString();
   }

   private final class AsMapOfRanges extends Maps.IteratorBasedAbstractMap<Range<K>, V> {
      final Iterable<Entry<Range<K>, V>> entryIterable;
      final TreeRangeMap this$0;

      AsMapOfRanges(Iterable<TreeRangeMap.RangeMapEntry<K, V>> var1, Iterable var2) {
         this.this$0 = var1;
         this.entryIterable = var2;
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         boolean var2;
         if (this.get(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      Iterator<Entry<Range<K>, V>> entryIterator() {
         return this.entryIterable.iterator();
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object var1) {
         if (var1 instanceof Range) {
            var1 = var1;
            TreeRangeMap.RangeMapEntry var2 = this.this$0.entriesByLowerBound.get(var1.lowerBound);
            if (var2 != null && var2.getKey().equals(var1)) {
               return (V)var2.getValue();
            }
         }

         return null;
      }

      @Override
      public int size() {
         return this.this$0.entriesByLowerBound.size();
      }
   }

   private static final class RangeMapEntry<K extends Comparable, V> extends AbstractMapEntry<Range<K>, V> {
      private final Range<K> range;
      private final V value;

      RangeMapEntry(Cut<K> var1, Cut<K> var2, V var3) {
         this(Range.create(var1, var2), (V)var3);
      }

      RangeMapEntry(Range<K> var1, V var2) {
         this.range = var1;
         this.value = (V)var2;
      }

      public boolean contains(K var1) {
         return this.range.contains((K)var1);
      }

      public Range<K> getKey() {
         return this.range;
      }

      Cut<K> getLowerBound() {
         return this.range.lowerBound;
      }

      Cut<K> getUpperBound() {
         return this.range.upperBound;
      }

      @Override
      public V getValue() {
         return this.value;
      }
   }

   private class SubRangeMap implements RangeMap<K, V> {
      private final Range<K> subRange;
      final TreeRangeMap this$0;

      SubRangeMap(Range<K> var1, Range var2) {
         this.this$0 = var1;
         this.subRange = var2;
      }

      @Override
      public Map<Range<K>, V> asDescendingMapOfRanges() {
         return new TreeRangeMap<K, V>.SubRangeMap.SubRangeMapAsMap(this) {
            final TreeRangeMap.SubRangeMap this$1;

            {
               this.this$1 = var1;
            }

            @Override
            Iterator<Entry<Range<K>, V>> entryIterator() {
               return (Iterator<Entry<Range<K>, V>>)(this.this$1.subRange.isEmpty()
                  ? Iterators.emptyIterator()
                  : new AbstractIterator<Entry<Range<K>, V>>(
                     this, this.this$1.this$0.entriesByLowerBound.headMap(this.this$1.subRange.upperBound, false).descendingMap().values().iterator()
                  ) {
                     final <unrepresentable> this$2;
                     final Iterator val$backingItr;

                     {
                        this.this$2 = var1;
                        this.val$backingItr = var2;
                     }

                     @CheckForNull
                     protected Entry<Range<K>, V> computeNext() {
                        if (this.val$backingItr.hasNext()) {
                           TreeRangeMap.RangeMapEntry var1 = (TreeRangeMap.RangeMapEntry)this.val$backingItr.next();
                           return var1.getUpperBound().compareTo(this.this$2.this$1.subRange.lowerBound) <= 0
                              ? this.endOfData()
                              : Maps.immutableEntry(var1.getKey().intersection(this.this$2.this$1.subRange), (V)var1.getValue());
                        } else {
                           return this.endOfData();
                        }
                     }
                  });
            }
         };
      }

      @Override
      public Map<Range<K>, V> asMapOfRanges() {
         return new TreeRangeMap.SubRangeMap.SubRangeMapAsMap(this);
      }

      @Override
      public void clear() {
         this.this$0.remove(this.subRange);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof RangeMap) {
            var1 = var1;
            return this.asMapOfRanges().equals(var1.asMapOfRanges());
         } else {
            return false;
         }
      }

      @CheckForNull
      @Override
      public V get(K var1) {
         Object var2;
         if (this.subRange.contains((K)var1)) {
            var2 = this.this$0.get(var1);
         } else {
            var2 = null;
         }

         return (V)var2;
      }

      @CheckForNull
      @Override
      public Entry<Range<K>, V> getEntry(K var1) {
         if (this.subRange.contains((K)var1)) {
            Entry var2 = this.this$0.getEntry(var1);
            if (var2 != null) {
               return Maps.immutableEntry(((Range)var2.getKey()).intersection(this.subRange), (V)var2.getValue());
            }
         }

         return null;
      }

      @Override
      public int hashCode() {
         return this.asMapOfRanges().hashCode();
      }

      @Override
      public void put(Range<K> var1, V var2) {
         Preconditions.checkArgument(this.subRange.encloses(var1), "Cannot put range %s into a subRangeMap(%s)", var1, this.subRange);
         this.this$0.put(var1, var2);
      }

      @Override
      public void putAll(RangeMap<K, V> var1) {
         if (!var1.asMapOfRanges().isEmpty()) {
            Range var2 = var1.span();
            Preconditions.checkArgument(this.subRange.encloses(var2), "Cannot putAll rangeMap with span %s into a subRangeMap(%s)", var2, this.subRange);
            this.this$0.putAll(var1);
         }
      }

      @Override
      public void putCoalescing(Range<K> var1, V var2) {
         if (!this.this$0.entriesByLowerBound.isEmpty() && this.subRange.encloses(var1)) {
            this.put(this.this$0.coalescedRange(var1, Preconditions.checkNotNull(var2)).intersection(this.subRange), (V)var2);
         } else {
            this.put(var1, (V)var2);
         }
      }

      @Override
      public void remove(Range<K> var1) {
         if (var1.isConnected(this.subRange)) {
            this.this$0.remove(var1.intersection(this.subRange));
         }
      }

      @Override
      public Range<K> span() {
         Entry var1 = this.this$0.entriesByLowerBound.floorEntry(this.subRange.lowerBound);
         Cut var3;
         if (var1 != null && ((TreeRangeMap.RangeMapEntry)var1.getValue()).getUpperBound().compareTo(this.subRange.lowerBound) > 0) {
            var3 = this.subRange.lowerBound;
         } else {
            var3 = this.this$0.entriesByLowerBound.ceilingKey(this.subRange.lowerBound);
            if (var3 == null || var3.compareTo(this.subRange.upperBound) >= 0) {
               throw new NoSuchElementException();
            }
         }

         Entry var2 = this.this$0.entriesByLowerBound.lowerEntry(this.subRange.upperBound);
         if (var2 != null) {
            Cut var4;
            if (((TreeRangeMap.RangeMapEntry)var2.getValue()).getUpperBound().compareTo(this.subRange.upperBound) >= 0) {
               var4 = this.subRange.upperBound;
            } else {
               var4 = ((TreeRangeMap.RangeMapEntry)var2.getValue()).getUpperBound();
            }

            return Range.create(var3, var4);
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public RangeMap<K, V> subRangeMap(Range<K> var1) {
         return !var1.isConnected(this.subRange) ? this.this$0.emptySubRangeMap() : this.this$0.subRangeMap(var1.intersection(this.subRange));
      }

      @Override
      public String toString() {
         return this.asMapOfRanges().toString();
      }

      class SubRangeMapAsMap extends AbstractMap<Range<K>, V> {
         final TreeRangeMap.SubRangeMap this$1;

         SubRangeMapAsMap(TreeRangeMap.SubRangeMap var1) {
            this.this$1 = var1;
         }

         private boolean removeEntryIf(Predicate<? super Entry<Range<K>, V>> var1) {
            ArrayList var2 = Lists.newArrayList();

            for (Entry var4 : this.entrySet()) {
               if (var1.apply(var4)) {
                  var2.add((Range)var4.getKey());
               }
            }

            for (Range var5 : var2) {
               this.this$1.this$0.remove(var5);
            }

            return var2.isEmpty() ^ true;
         }

         @Override
         public void clear() {
            this.this$1.clear();
         }

         @Override
         public boolean containsKey(@CheckForNull Object var1) {
            boolean var2;
            if (this.get(var1) != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         Iterator<Entry<Range<K>, V>> entryIterator() {
            if (this.this$1.subRange.isEmpty()) {
               return Iterators.emptyIterator();
            } else {
               Cut var1 = MoreObjects.firstNonNull(
                  this.this$1.this$0.entriesByLowerBound.floorKey(this.this$1.subRange.lowerBound), this.this$1.subRange.lowerBound
               );
               return new AbstractIterator<Entry<Range<K>, V>>(this, this.this$1.this$0.entriesByLowerBound.tailMap(var1, true).values().iterator()) {
                  final TreeRangeMap.SubRangeMap.SubRangeMapAsMap this$2;
                  final Iterator val$backingItr;

                  {
                     this.this$2 = var1;
                     this.val$backingItr = var2;
                  }

                  @CheckForNull
                  protected Entry<Range<K>, V> computeNext() {
                     while (this.val$backingItr.hasNext()) {
                        TreeRangeMap.RangeMapEntry var1 = (TreeRangeMap.RangeMapEntry)this.val$backingItr.next();
                        if (var1.getLowerBound().compareTo(this.this$2.this$1.subRange.upperBound) >= 0) {
                           return this.endOfData();
                        }

                        if (var1.getUpperBound().compareTo(this.this$2.this$1.subRange.lowerBound) > 0) {
                           return Maps.immutableEntry(var1.getKey().intersection(this.this$2.this$1.subRange), (V)var1.getValue());
                        }
                     }

                     return this.endOfData();
                  }
               };
            }
         }

         @Override
         public Set<Entry<Range<K>, V>> entrySet() {
            return new Maps.EntrySet<Range<K>, V>(this) {
               final TreeRangeMap.SubRangeMap.SubRangeMapAsMap this$2;

               {
                  this.this$2 = var1;
               }

               @Override
               public boolean isEmpty() {
                  return this.iterator().hasNext() ^ true;
               }

               @Override
               public Iterator<Entry<Range<K>, V>> iterator() {
                  return this.this$2.entryIterator();
               }

               @Override
               Map<Range<K>, V> map() {
                  return this.this$2;
               }

               @Override
               public boolean retainAll(Collection<?> var1) {
                  return this.this$2.removeEntryIf(Predicates.not(Predicates.in(var1)));
               }

               @Override
               public int size() {
                  return Iterators.size(this.iterator());
               }
            };
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @CheckForNull
         @Override
         public V get(@CheckForNull Object var1) {
            Range var2;
            try {
               if (!(var1 instanceof Range)) {
                  return null;
               }

               var2 = (Range)var1;
               if (!this.this$1.subRange.encloses(var2) || var2.isEmpty()) {
                  return null;
               }
            } catch (ClassCastException var7) {
               boolean var10001 = false;
               return null;
            }

            label55: {
               label54: {
                  try {
                     if (var2.lowerBound.compareTo(this.this$1.subRange.lowerBound) != 0) {
                        break label54;
                     }

                     var1 = this.this$1.this$0.entriesByLowerBound.floorEntry(var2.lowerBound);
                  } catch (ClassCastException var6) {
                     boolean var10 = false;
                     return null;
                  }

                  if (var1 != null) {
                     try {
                        var1 = (TreeRangeMap.RangeMapEntry)var1.getValue();
                        break label55;
                     } catch (ClassCastException var5) {
                        boolean var11 = false;
                        return null;
                     }
                  } else {
                     var1 = null;
                     break label55;
                  }
               }

               try {
                  var1 = this.this$1.this$0.entriesByLowerBound.get(var2.lowerBound);
               } catch (ClassCastException var4) {
                  boolean var12 = false;
                  return null;
               }
            }

            if (var1 != null) {
               try {
                  if (var1.getKey().isConnected(this.this$1.subRange) && var1.getKey().intersection(this.this$1.subRange).equals(var2)) {
                     return (V)var1.getValue();
                  }
               } catch (ClassCastException var3) {
                  boolean var13 = false;
               }
            }

            return null;
         }

         @Override
         public Set<Range<K>> keySet() {
            return new Maps.KeySet<Range<K>, V>(this, this) {
               final TreeRangeMap.SubRangeMap.SubRangeMapAsMap this$2;

               {
                  this.this$2 = var1;
               }

               @Override
               public boolean remove(@CheckForNull Object var1) {
                  boolean var2;
                  if (this.this$2.remove(var1) != null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  return var2;
               }

               @Override
               public boolean retainAll(Collection<?> var1) {
                  return this.this$2.removeEntryIf(Predicates.compose(Predicates.not(Predicates.in(var1)), Maps.keyFunction()));
               }
            };
         }

         @CheckForNull
         @Override
         public V remove(@CheckForNull Object var1) {
            Object var2 = this.get(var1);
            if (var2 != null) {
               Objects.requireNonNull(var1);
               var1 = var1;
               this.this$1.this$0.remove(var1);
               return (V)var2;
            } else {
               return null;
            }
         }

         @Override
         public Collection<V> values() {
            return new Maps.Values<Range<K>, V>(this, this) {
               final TreeRangeMap.SubRangeMap.SubRangeMapAsMap this$2;

               {
                  this.this$2 = var1;
               }

               @Override
               public boolean removeAll(Collection<?> var1) {
                  return this.this$2.removeEntryIf(Predicates.compose(Predicates.in(var1), Maps.valueFunction()));
               }

               @Override
               public boolean retainAll(Collection<?> var1) {
                  return this.this$2.removeEntryIf(Predicates.compose(Predicates.not(Predicates.in(var1)), Maps.valueFunction()));
               }
            };
         }
      }
   }
}
