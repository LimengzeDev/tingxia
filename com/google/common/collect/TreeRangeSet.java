package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class TreeRangeSet<C extends Comparable<?>> extends AbstractRangeSet<C> implements Serializable {
   @CheckForNull
   private transient Set<Range<C>> asDescendingSetOfRanges;
   @CheckForNull
   private transient Set<Range<C>> asRanges;
   @CheckForNull
   private transient RangeSet<C> complement;
   final NavigableMap<Cut<C>, Range<C>> rangesByLowerBound;

   private TreeRangeSet(NavigableMap<Cut<C>, Range<C>> var1) {
      this.rangesByLowerBound = var1;
   }

   public static <C extends Comparable<?>> TreeRangeSet<C> create() {
      return new TreeRangeSet<>(new TreeMap<>());
   }

   public static <C extends Comparable<?>> TreeRangeSet<C> create(RangeSet<C> var0) {
      TreeRangeSet var1 = create();
      var1.addAll(var0);
      return var1;
   }

   public static <C extends Comparable<?>> TreeRangeSet<C> create(Iterable<Range<C>> var0) {
      TreeRangeSet var1 = create();
      var1.addAll(var0);
      return var1;
   }

   @CheckForNull
   private Range<C> rangeEnclosing(Range<C> var1) {
      Preconditions.checkNotNull(var1);
      Entry var2 = this.rangesByLowerBound.floorEntry(var1.lowerBound);
      if (var2 != null && ((Range)var2.getValue()).encloses(var1)) {
         var1 = (Range)var2.getValue();
      } else {
         var1 = null;
      }

      return var1;
   }

   private void replaceRangeWithSameLowerBound(Range<C> var1) {
      if (var1.isEmpty()) {
         this.rangesByLowerBound.remove(var1.lowerBound);
      } else {
         this.rangesByLowerBound.put(var1.lowerBound, var1);
      }
   }

   @Override
   public void add(Range<C> var1) {
      Preconditions.checkNotNull(var1);
      if (!var1.isEmpty()) {
         Cut var4 = var1.lowerBound;
         Cut var3 = var1.upperBound;
         Entry var5 = this.rangesByLowerBound.lowerEntry(var4);
         Cut var2 = var4;
         Cut var6 = var3;
         if (var5 != null) {
            Range var10 = (Range)var5.getValue();
            var2 = var4;
            var6 = var3;
            if (var10.upperBound.compareTo(var4) >= 0) {
               var6 = var3;
               if (var10.upperBound.compareTo(var3) >= 0) {
                  var6 = var10.upperBound;
               }

               var2 = var10.lowerBound;
            }
         }

         Entry var8 = this.rangesByLowerBound.floorEntry(var6);
         var3 = var6;
         if (var8 != null) {
            Range var9 = (Range)var8.getValue();
            var3 = var6;
            if (var9.upperBound.compareTo(var6) >= 0) {
               var3 = var9.upperBound;
            }
         }

         this.rangesByLowerBound.subMap(var2, var3).clear();
         this.replaceRangeWithSameLowerBound(Range.create(var2, var3));
      }
   }

   @Override
   public Set<Range<C>> asDescendingSetOfRanges() {
      Set var2 = this.asDescendingSetOfRanges;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new TreeRangeSet.AsRanges(this, this.rangesByLowerBound.descendingMap().values());
         this.asDescendingSetOfRanges = (Set<Range<C>>)var1;
      }

      return (Set<Range<C>>)var1;
   }

   @Override
   public Set<Range<C>> asRanges() {
      Set var2 = this.asRanges;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new TreeRangeSet.AsRanges(this, this.rangesByLowerBound.values());
         this.asRanges = (Set<Range<C>>)var1;
      }

      return (Set<Range<C>>)var1;
   }

   @Override
   public RangeSet<C> complement() {
      RangeSet var2 = this.complement;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new TreeRangeSet.Complement(this);
         this.complement = (RangeSet<C>)var1;
      }

      return (RangeSet<C>)var1;
   }

   @Override
   public boolean encloses(Range<C> var1) {
      Preconditions.checkNotNull(var1);
      Entry var3 = this.rangesByLowerBound.floorEntry(var1.lowerBound);
      boolean var2;
      if (var3 != null && ((Range)var3.getValue()).encloses(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean intersects(Range<C> var1) {
      Preconditions.checkNotNull(var1);
      Entry var3 = this.rangesByLowerBound.ceilingEntry(var1.lowerBound);
      boolean var2 = true;
      if (var3 != null && ((Range)var3.getValue()).isConnected(var1) && !((Range)var3.getValue()).intersection(var1).isEmpty()) {
         return true;
      } else {
         var3 = this.rangesByLowerBound.lowerEntry(var1.lowerBound);
         if (var3 == null || !((Range)var3.getValue()).isConnected(var1) || ((Range)var3.getValue()).intersection(var1).isEmpty()) {
            var2 = false;
         }

         return var2;
      }
   }

   @CheckForNull
   @Override
   public Range<C> rangeContaining(C var1) {
      Preconditions.checkNotNull(var1);
      Entry var2 = this.rangesByLowerBound.floorEntry(Cut.belowValue((C)var1));
      return var2 != null && ((Range)var2.getValue()).contains(var1) ? (Range)var2.getValue() : null;
   }

   @Override
   public void remove(Range<C> var1) {
      Preconditions.checkNotNull(var1);
      if (!var1.isEmpty()) {
         Entry var2 = this.rangesByLowerBound.lowerEntry(var1.lowerBound);
         if (var2 != null) {
            Range var3 = (Range)var2.getValue();
            if (var3.upperBound.compareTo(var1.lowerBound) >= 0) {
               if (var1.hasUpperBound() && var3.upperBound.compareTo(var1.upperBound) >= 0) {
                  this.replaceRangeWithSameLowerBound(Range.create(var1.upperBound, var3.upperBound));
               }

               this.replaceRangeWithSameLowerBound(Range.create(var3.lowerBound, var1.lowerBound));
            }
         }

         var2 = this.rangesByLowerBound.floorEntry(var1.upperBound);
         if (var2 != null) {
            Range var5 = (Range)var2.getValue();
            if (var1.hasUpperBound() && var5.upperBound.compareTo(var1.upperBound) >= 0) {
               this.replaceRangeWithSameLowerBound(Range.create(var1.upperBound, var5.upperBound));
            }
         }

         this.rangesByLowerBound.subMap(var1.lowerBound, var1.upperBound).clear();
      }
   }

   @Override
   public Range<C> span() {
      Entry var1 = this.rangesByLowerBound.firstEntry();
      Entry var2 = this.rangesByLowerBound.lastEntry();
      if (var1 != null && var2 != null) {
         return Range.create(((Range)var1.getValue()).lowerBound, ((Range)var2.getValue()).upperBound);
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public RangeSet<C> subRangeSet(Range<C> var1) {
      Object var2;
      if (var1.equals(Range.all())) {
         var2 = this;
      } else {
         var2 = new TreeRangeSet.SubRangeSet(this, var1);
      }

      return (RangeSet<C>)var2;
   }

   final class AsRanges extends ForwardingCollection<Range<C>> implements Set<Range<C>> {
      final Collection<Range<C>> delegate;

      AsRanges(Collection<Range<C>> var1, Collection var2) {
         this.delegate = var2;
      }

      @Override
      protected Collection<Range<C>> delegate() {
         return this.delegate;
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         return Sets.equalsImpl(this, var1);
      }

      @Override
      public int hashCode() {
         return Sets.hashCodeImpl(this);
      }
   }

   private final class Complement extends TreeRangeSet<C> {
      final TreeRangeSet this$0;

      Complement(TreeRangeSet var1) {
         super(new TreeRangeSet.ComplementRangesByLowerBound<>(var1.rangesByLowerBound));
         this.this$0 = var1;
      }

      @Override
      public void add(Range<C> var1) {
         this.this$0.remove(var1);
      }

      @Override
      public RangeSet<C> complement() {
         return this.this$0;
      }

      @Override
      public boolean contains(C var1) {
         return this.this$0.contains(var1) ^ true;
      }

      @Override
      public void remove(Range<C> var1) {
         this.this$0.add(var1);
      }
   }

   private static final class ComplementRangesByLowerBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {
      private final Range<Cut<C>> complementLowerBoundWindow;
      private final NavigableMap<Cut<C>, Range<C>> positiveRangesByLowerBound;
      private final NavigableMap<Cut<C>, Range<C>> positiveRangesByUpperBound;

      ComplementRangesByLowerBound(NavigableMap<Cut<C>, Range<C>> var1) {
         this(var1, Range.all());
      }

      private ComplementRangesByLowerBound(NavigableMap<Cut<C>, Range<C>> var1, Range<Cut<C>> var2) {
         this.positiveRangesByLowerBound = var1;
         this.positiveRangesByUpperBound = new TreeRangeSet.RangesByUpperBound<>(var1);
         this.complementLowerBoundWindow = var2;
      }

      private NavigableMap<Cut<C>, Range<C>> subMap(Range<Cut<C>> var1) {
         if (!this.complementLowerBoundWindow.isConnected(var1)) {
            return ImmutableSortedMap.of();
         } else {
            var1 = var1.intersection(this.complementLowerBoundWindow);
            return new TreeRangeSet.ComplementRangesByLowerBound<>(this.positiveRangesByLowerBound, var1);
         }
      }

      @Override
      public Comparator<? super Cut<C>> comparator() {
         return Ordering.natural();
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
      Iterator<Entry<Cut<C>, Range<C>>> descendingEntryIterator() {
         Cut var2;
         if (this.complementLowerBoundWindow.hasUpperBound()) {
            var2 = this.complementLowerBoundWindow.upperEndpoint();
         } else {
            var2 = Cut.aboveAll();
         }

         boolean var1;
         if (this.complementLowerBoundWindow.hasUpperBound() && this.complementLowerBoundWindow.upperBoundType() == BoundType.CLOSED) {
            var1 = true;
         } else {
            var1 = false;
         }

         PeekingIterator var3 = Iterators.peekingIterator(this.positiveRangesByUpperBound.headMap(var2, var1).descendingMap().values().iterator());
         if (var3.hasNext()) {
            if (((Range)var3.peek()).upperBound == Cut.aboveAll()) {
               var2 = ((Range)var3.next()).lowerBound;
            } else {
               var2 = this.positiveRangesByLowerBound.higherKey(((Range)var3.peek()).upperBound);
            }
         } else {
            if (!this.complementLowerBoundWindow.contains(Cut.belowAll()) || this.positiveRangesByLowerBound.containsKey(Cut.belowAll())) {
               return Iterators.emptyIterator();
            }

            var2 = this.positiveRangesByLowerBound.higherKey(Cut.belowAll());
         }

         return new AbstractIterator<Entry<Cut<C>, Range<C>>>(this, MoreObjects.firstNonNull(var2, Cut.aboveAll()), var3) {
            Cut<C> nextComplementRangeUpperBound;
            final TreeRangeSet.ComplementRangesByLowerBound this$0;
            final Cut val$firstComplementRangeUpperBound;
            final PeekingIterator val$positiveItr;

            {
               this.this$0 = var1;
               this.val$firstComplementRangeUpperBound = var2;
               this.val$positiveItr = var3;
               this.nextComplementRangeUpperBound = var2;
            }

            @CheckForNull
            protected Entry<Cut<C>, Range<C>> computeNext() {
               if (this.nextComplementRangeUpperBound == Cut.belowAll()) {
                  return this.endOfData();
               } else {
                  if (this.val$positiveItr.hasNext()) {
                     Range var1 = (Range)this.val$positiveItr.next();
                     Range var2 = Range.create(var1.upperBound, this.nextComplementRangeUpperBound);
                     this.nextComplementRangeUpperBound = var1.lowerBound;
                     if (this.this$0.complementLowerBoundWindow.lowerBound.isLessThan(var2.lowerBound)) {
                        return Maps.immutableEntry(var2.lowerBound, var2);
                     }
                  } else if (this.this$0.complementLowerBoundWindow.lowerBound.isLessThan(Cut.belowAll())) {
                     Range var3 = Range.create(Cut.belowAll(), this.nextComplementRangeUpperBound);
                     this.nextComplementRangeUpperBound = Cut.belowAll();
                     return Maps.immutableEntry(Cut.belowAll(), var3);
                  }

                  return this.endOfData();
               }
            }
         };
      }

      @Override
      Iterator<Entry<Cut<C>, Range<C>>> entryIterator() {
         Collection var4;
         if (this.complementLowerBoundWindow.hasLowerBound()) {
            NavigableMap var2 = this.positiveRangesByUpperBound;
            Cut var3 = this.complementLowerBoundWindow.lowerEndpoint();
            boolean var1;
            if (this.complementLowerBoundWindow.lowerBoundType() == BoundType.CLOSED) {
               var1 = true;
            } else {
               var1 = false;
            }

            var4 = var2.tailMap(var3, var1).values();
         } else {
            var4 = this.positiveRangesByUpperBound.values();
         }

         PeekingIterator var6 = Iterators.peekingIterator(var4.iterator());
         Cut var5;
         if (!this.complementLowerBoundWindow.contains(Cut.belowAll()) || var6.hasNext() && ((Range)var6.peek()).lowerBound == Cut.belowAll()) {
            if (!var6.hasNext()) {
               return Iterators.emptyIterator();
            }

            var5 = ((Range)var6.next()).upperBound;
         } else {
            var5 = Cut.belowAll();
         }

         return new AbstractIterator<Entry<Cut<C>, Range<C>>>(this, var5, var6) {
            Cut<C> nextComplementRangeLowerBound;
            final TreeRangeSet.ComplementRangesByLowerBound this$0;
            final Cut val$firstComplementRangeLowerBound;
            final PeekingIterator val$positiveItr;

            {
               this.this$0 = var1;
               this.val$firstComplementRangeLowerBound = var2;
               this.val$positiveItr = var3;
               this.nextComplementRangeLowerBound = var2;
            }

            @CheckForNull
            protected Entry<Cut<C>, Range<C>> computeNext() {
               if (!this.this$0.complementLowerBoundWindow.upperBound.isLessThan(this.nextComplementRangeLowerBound)
                  && this.nextComplementRangeLowerBound != Cut.aboveAll()) {
                  Range var1;
                  if (this.val$positiveItr.hasNext()) {
                     Range var2 = (Range)this.val$positiveItr.next();
                     var1 = Range.create(this.nextComplementRangeLowerBound, var2.lowerBound);
                     this.nextComplementRangeLowerBound = var2.upperBound;
                  } else {
                     var1 = Range.create(this.nextComplementRangeLowerBound, Cut.aboveAll());
                     this.nextComplementRangeLowerBound = Cut.aboveAll();
                  }

                  return Maps.immutableEntry(var1.lowerBound, var1);
               } else {
                  return this.endOfData();
               }
            }
         };
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @CheckForNull
      public Range<C> get(@CheckForNull Object var1) {
         if (var1 instanceof Cut) {
            Cut var2;
            try {
               var2 = (Cut)var1;
               var1 = this.tailMap(var2, true).firstEntry();
            } catch (ClassCastException var4) {
               boolean var10001 = false;
               return null;
            }

            if (var1 != null) {
               try {
                  if (((Cut)var1.getKey()).equals(var2)) {
                     return (Range<C>)var1.getValue();
                  }
               } catch (ClassCastException var3) {
                  boolean var6 = false;
               }
            }
         }

         return null;
      }

      public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> var1, boolean var2) {
         return this.subMap(Range.upTo(var1, BoundType.forBoolean(var2)));
      }

      @Override
      public int size() {
         return Iterators.size(this.entryIterator());
      }

      public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> var1, boolean var2, Cut<C> var3, boolean var4) {
         return this.subMap(Range.range(var1, BoundType.forBoolean(var2), var3, BoundType.forBoolean(var4)));
      }

      public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> var1, boolean var2) {
         return this.subMap(Range.downTo(var1, BoundType.forBoolean(var2)));
      }
   }

   static final class RangesByUpperBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {
      private final NavigableMap<Cut<C>, Range<C>> rangesByLowerBound;
      private final Range<Cut<C>> upperBoundWindow;

      RangesByUpperBound(NavigableMap<Cut<C>, Range<C>> var1) {
         this.rangesByLowerBound = var1;
         this.upperBoundWindow = Range.all();
      }

      private RangesByUpperBound(NavigableMap<Cut<C>, Range<C>> var1, Range<Cut<C>> var2) {
         this.rangesByLowerBound = var1;
         this.upperBoundWindow = var2;
      }

      private NavigableMap<Cut<C>, Range<C>> subMap(Range<Cut<C>> var1) {
         return (NavigableMap<Cut<C>, Range<C>>)(var1.isConnected(this.upperBoundWindow)
            ? new TreeRangeSet.RangesByUpperBound<>(this.rangesByLowerBound, var1.intersection(this.upperBoundWindow))
            : ImmutableSortedMap.of());
      }

      @Override
      public Comparator<? super Cut<C>> comparator() {
         return Ordering.natural();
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
      Iterator<Entry<Cut<C>, Range<C>>> descendingEntryIterator() {
         Collection var1;
         if (this.upperBoundWindow.hasUpperBound()) {
            var1 = this.rangesByLowerBound.headMap(this.upperBoundWindow.upperEndpoint(), false).descendingMap().values();
         } else {
            var1 = this.rangesByLowerBound.descendingMap().values();
         }

         PeekingIterator var2 = Iterators.peekingIterator(var1.iterator());
         if (var2.hasNext() && this.upperBoundWindow.upperBound.isLessThan(((Range)var2.peek()).upperBound)) {
            var2.next();
         }

         return new AbstractIterator<Entry<Cut<C>, Range<C>>>(this, var2) {
            final TreeRangeSet.RangesByUpperBound this$0;
            final PeekingIterator val$backingItr;

            {
               this.this$0 = var1;
               this.val$backingItr = var2;
            }

            @CheckForNull
            protected Entry<Cut<C>, Range<C>> computeNext() {
               if (!this.val$backingItr.hasNext()) {
                  return this.endOfData();
               } else {
                  Range var1 = (Range)this.val$backingItr.next();
                  Entry var2;
                  if (this.this$0.upperBoundWindow.lowerBound.isLessThan(var1.upperBound)) {
                     var2 = Maps.immutableEntry(var1.upperBound, var1);
                  } else {
                     var2 = this.endOfData();
                  }

                  return var2;
               }
            }
         };
      }

      @Override
      Iterator<Entry<Cut<C>, Range<C>>> entryIterator() {
         Iterator var1;
         if (!this.upperBoundWindow.hasLowerBound()) {
            var1 = this.rangesByLowerBound.values().iterator();
         } else {
            Entry var2 = this.rangesByLowerBound.lowerEntry(this.upperBoundWindow.lowerEndpoint());
            if (var2 == null) {
               var1 = this.rangesByLowerBound.values().iterator();
            } else if (this.upperBoundWindow.lowerBound.isLessThan(((Range)var2.getValue()).upperBound)) {
               var1 = this.rangesByLowerBound.tailMap((Cut<C>)var2.getKey(), true).values().iterator();
            } else {
               var1 = this.rangesByLowerBound.tailMap(this.upperBoundWindow.lowerEndpoint(), true).values().iterator();
            }
         }

         return new AbstractIterator<Entry<Cut<C>, Range<C>>>(this, var1) {
            final TreeRangeSet.RangesByUpperBound this$0;
            final Iterator val$backingItr;

            {
               this.this$0 = var1;
               this.val$backingItr = var2;
            }

            @CheckForNull
            protected Entry<Cut<C>, Range<C>> computeNext() {
               if (!this.val$backingItr.hasNext()) {
                  return this.endOfData();
               } else {
                  Range var1 = (Range)this.val$backingItr.next();
                  return this.this$0.upperBoundWindow.upperBound.isLessThan(var1.upperBound) ? this.endOfData() : Maps.immutableEntry(var1.upperBound, var1);
               }
            }
         };
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @CheckForNull
      public Range<C> get(@CheckForNull Object var1) {
         if (var1 instanceof Cut) {
            Cut var2;
            try {
               var2 = (Cut)var1;
               if (!this.upperBoundWindow.contains(var2)) {
                  return null;
               }
            } catch (ClassCastException var5) {
               boolean var10001 = false;
               return null;
            }

            try {
               var1 = this.rangesByLowerBound.lowerEntry(var2);
            } catch (ClassCastException var4) {
               boolean var7 = false;
               return null;
            }

            if (var1 != null) {
               try {
                  if (((Range)var1.getValue()).upperBound.equals(var2)) {
                     return (Range<C>)var1.getValue();
                  }
               } catch (ClassCastException var3) {
                  boolean var8 = false;
               }
            }
         }

         return null;
      }

      public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> var1, boolean var2) {
         return this.subMap(Range.upTo(var1, BoundType.forBoolean(var2)));
      }

      @Override
      public boolean isEmpty() {
         boolean var1;
         if (this.upperBoundWindow.equals(Range.all())) {
            var1 = this.rangesByLowerBound.isEmpty();
         } else if (!this.entryIterator().hasNext()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public int size() {
         return this.upperBoundWindow.equals(Range.all()) ? this.rangesByLowerBound.size() : Iterators.size(this.entryIterator());
      }

      public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> var1, boolean var2, Cut<C> var3, boolean var4) {
         return this.subMap(Range.range(var1, BoundType.forBoolean(var2), var3, BoundType.forBoolean(var4)));
      }

      public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> var1, boolean var2) {
         return this.subMap(Range.downTo(var1, BoundType.forBoolean(var2)));
      }
   }

   private final class SubRangeSet extends TreeRangeSet<C> {
      private final Range<C> restriction;
      final TreeRangeSet this$0;

      SubRangeSet(Range<C> var1, Range var2) {
         super(new TreeRangeSet.SubRangeSetRangesByLowerBound(Range.all(), var2, var1.rangesByLowerBound));
         this.this$0 = var1;
         this.restriction = var2;
      }

      @Override
      public void add(Range<C> var1) {
         Preconditions.checkArgument(this.restriction.encloses(var1), "Cannot add range %s to subRangeSet(%s)", var1, this.restriction);
         this.this$0.add(var1);
      }

      @Override
      public void clear() {
         this.this$0.remove(this.restriction);
      }

      @Override
      public boolean contains(C var1) {
         boolean var2;
         if (this.restriction.contains((C)var1) && this.this$0.contains(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public boolean encloses(Range<C> var1) {
         boolean var4 = this.restriction.isEmpty();
         boolean var3 = false;
         boolean var2 = var3;
         if (!var4) {
            var2 = var3;
            if (this.restriction.encloses(var1)) {
               var1 = this.this$0.rangeEnclosing(var1);
               var2 = var3;
               if (var1 != null) {
                  var2 = var3;
                  if (!var1.intersection(this.restriction).isEmpty()) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }

      @CheckForNull
      @Override
      public Range<C> rangeContaining(C var1) {
         boolean var2 = this.restriction.contains((C)var1);
         Object var3 = null;
         if (!var2) {
            return null;
         } else {
            Range var4 = this.this$0.rangeContaining((C)var1);
            Range var5;
            if (var4 == null) {
               var5 = (Range)var3;
            } else {
               var5 = var4.intersection(this.restriction);
            }

            return var5;
         }
      }

      @Override
      public void remove(Range<C> var1) {
         if (var1.isConnected(this.restriction)) {
            this.this$0.remove(var1.intersection(this.restriction));
         }
      }

      @Override
      public RangeSet<C> subRangeSet(Range<C> var1) {
         if (var1.encloses(this.restriction)) {
            return this;
         } else {
            return (RangeSet<C>)(var1.isConnected(this.restriction)
               ? new TreeRangeSet.SubRangeSet(this, this.restriction.intersection(var1))
               : ImmutableRangeSet.of());
         }
      }
   }

   private static final class SubRangeSetRangesByLowerBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {
      private final Range<Cut<C>> lowerBoundWindow;
      private final NavigableMap<Cut<C>, Range<C>> rangesByLowerBound;
      private final NavigableMap<Cut<C>, Range<C>> rangesByUpperBound;
      private final Range<C> restriction;

      private SubRangeSetRangesByLowerBound(Range<Cut<C>> var1, Range<C> var2, NavigableMap<Cut<C>, Range<C>> var3) {
         this.lowerBoundWindow = Preconditions.checkNotNull(var1);
         this.restriction = Preconditions.checkNotNull(var2);
         this.rangesByLowerBound = Preconditions.checkNotNull(var3);
         this.rangesByUpperBound = new TreeRangeSet.RangesByUpperBound<>(var3);
      }

      private NavigableMap<Cut<C>, Range<C>> subMap(Range<Cut<C>> var1) {
         return (NavigableMap<Cut<C>, Range<C>>)(!var1.isConnected(this.lowerBoundWindow)
            ? ImmutableSortedMap.of()
            : new TreeRangeSet.SubRangeSetRangesByLowerBound<>(this.lowerBoundWindow.intersection(var1), this.restriction, this.rangesByLowerBound));
      }

      @Override
      public Comparator<? super Cut<C>> comparator() {
         return Ordering.natural();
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
      Iterator<Entry<Cut<C>, Range<C>>> descendingEntryIterator() {
         if (this.restriction.isEmpty()) {
            return Iterators.emptyIterator();
         } else {
            Cut var2 = Ordering.natural().min(this.lowerBoundWindow.upperBound, Cut.belowValue(this.restriction.upperBound));
            NavigableMap var4 = this.rangesByLowerBound;
            Cut var3 = (Cut)var2.endpoint();
            boolean var1;
            if (var2.typeAsUpperBound() == BoundType.CLOSED) {
               var1 = true;
            } else {
               var1 = false;
            }

            return new AbstractIterator<Entry<Cut<C>, Range<C>>>(this, var4.headMap(var3, var1).descendingMap().values().iterator()) {
               final TreeRangeSet.SubRangeSetRangesByLowerBound this$0;
               final Iterator val$completeRangeItr;

               {
                  this.this$0 = var1;
                  this.val$completeRangeItr = var2;
               }

               @CheckForNull
               protected Entry<Cut<C>, Range<C>> computeNext() {
                  if (!this.val$completeRangeItr.hasNext()) {
                     return this.endOfData();
                  } else {
                     Range var1 = (Range)this.val$completeRangeItr.next();
                     if (this.this$0.restriction.lowerBound.compareTo(var1.upperBound) >= 0) {
                        return this.endOfData();
                     } else {
                        var1 = var1.intersection(this.this$0.restriction);
                        return this.this$0.lowerBoundWindow.contains(var1.lowerBound) ? Maps.immutableEntry(var1.lowerBound, var1) : this.endOfData();
                     }
                  }
               }
            };
         }
      }

      @Override
      Iterator<Entry<Cut<C>, Range<C>>> entryIterator() {
         if (this.restriction.isEmpty()) {
            return Iterators.emptyIterator();
         } else if (this.lowerBoundWindow.upperBound.isLessThan(this.restriction.lowerBound)) {
            return Iterators.emptyIterator();
         } else {
            boolean var2 = this.lowerBoundWindow.lowerBound.isLessThan(this.restriction.lowerBound);
            boolean var1 = false;
            Iterator var3;
            if (var2) {
               var3 = this.rangesByUpperBound.tailMap(this.restriction.lowerBound, false).values().iterator();
            } else {
               NavigableMap var5 = this.rangesByLowerBound;
               Cut var4 = this.lowerBoundWindow.lowerBound.endpoint();
               if (this.lowerBoundWindow.lowerBoundType() == BoundType.CLOSED) {
                  var1 = true;
               }

               var3 = var5.tailMap(var4, var1).values().iterator();
            }

            return new AbstractIterator<Entry<Cut<C>, Range<C>>>(
               this, var3, Ordering.natural().min(this.lowerBoundWindow.upperBound, Cut.belowValue(this.restriction.upperBound))
            ) {
               final TreeRangeSet.SubRangeSetRangesByLowerBound this$0;
               final Iterator val$completeRangeItr;
               final Cut val$upperBoundOnLowerBounds;

               {
                  this.this$0 = var1;
                  this.val$completeRangeItr = var2;
                  this.val$upperBoundOnLowerBounds = var3;
               }

               @CheckForNull
               protected Entry<Cut<C>, Range<C>> computeNext() {
                  if (!this.val$completeRangeItr.hasNext()) {
                     return this.endOfData();
                  } else {
                     Range var1 = (Range)this.val$completeRangeItr.next();
                     if (this.val$upperBoundOnLowerBounds.isLessThan(var1.lowerBound)) {
                        return this.endOfData();
                     } else {
                        var1 = var1.intersection(this.this$0.restriction);
                        return Maps.immutableEntry(var1.lowerBound, var1);
                     }
                  }
               }
            };
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @CheckForNull
      public Range<C> get(@CheckForNull Object var1) {
         if (var1 instanceof Cut) {
            try {
               var1 = (Cut)var1;
               if (!this.lowerBoundWindow.contains(var1) || var1.compareTo(this.restriction.lowerBound) < 0 || var1.compareTo(this.restriction.upperBound) >= 0
                  )
                {
                  return null;
               }
            } catch (ClassCastException var6) {
               boolean var10001 = false;
               return null;
            }

            label74: {
               try {
                  if (!var1.equals(this.restriction.lowerBound)) {
                     break label74;
                  }

                  var1 = Maps.valueOrNull(this.rangesByLowerBound.floorEntry(var1));
               } catch (ClassCastException var5) {
                  boolean var10 = false;
                  return null;
               }

               if (var1 != null) {
                  try {
                     if (var1.upperBound.compareTo(this.restriction.lowerBound) > 0) {
                        return var1.intersection(this.restriction);
                     }
                  } catch (ClassCastException var4) {
                     boolean var11 = false;
                  }

                  return null;
               }

               return null;
            }

            try {
               var1 = this.rangesByLowerBound.get(var1);
            } catch (ClassCastException var3) {
               boolean var12 = false;
               return null;
            }

            if (var1 != null) {
               try {
                  return var1.intersection(this.restriction);
               } catch (ClassCastException var2) {
                  boolean var13 = false;
               }
            }
         }

         return null;
      }

      public NavigableMap<Cut<C>, Range<C>> headMap(Cut<C> var1, boolean var2) {
         return this.subMap(Range.upTo(var1, BoundType.forBoolean(var2)));
      }

      @Override
      public int size() {
         return Iterators.size(this.entryIterator());
      }

      public NavigableMap<Cut<C>, Range<C>> subMap(Cut<C> var1, boolean var2, Cut<C> var3, boolean var4) {
         return this.subMap(Range.range(var1, BoundType.forBoolean(var2), var3, BoundType.forBoolean(var4)));
      }

      public NavigableMap<Cut<C>, Range<C>> tailMap(Cut<C> var1, boolean var2) {
         return this.subMap(Range.downTo(var1, BoundType.forBoolean(var2)));
      }
   }
}
