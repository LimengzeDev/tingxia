package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class TreeMultiset<E> extends AbstractSortedMultiset<E> implements Serializable {
   private static final long serialVersionUID = 1L;
   private final transient TreeMultiset.AvlNode<E> header;
   private final transient GeneralRange<E> range;
   private final transient TreeMultiset.Reference<TreeMultiset.AvlNode<E>> rootReference;

   TreeMultiset(TreeMultiset.Reference<TreeMultiset.AvlNode<E>> var1, GeneralRange<E> var2, TreeMultiset.AvlNode<E> var3) {
      super(var2.comparator());
      this.rootReference = var1;
      this.range = var2;
      this.header = var3;
   }

   TreeMultiset(Comparator<? super E> var1) {
      super(var1);
      this.range = GeneralRange.all(var1);
      TreeMultiset.AvlNode var2 = new TreeMultiset.AvlNode();
      this.header = var2;
      successor(var2, var2);
      this.rootReference = new TreeMultiset.Reference<>();
   }

   private long aggregateAboveRange(TreeMultiset.Aggregate var1, @CheckForNull TreeMultiset.AvlNode<E> var2) {
      if (var2 == null) {
         return 0L;
      } else {
         int var3 = this.comparator().compare(NullnessCasts.uncheckedCastNullableTToT(this.range.getUpperEndpoint()), (E)var2.getElement());
         if (var3 > 0) {
            return this.aggregateAboveRange(var1, var2.right);
         } else {
            long var4;
            long var6;
            if (var3 == 0) {
               var3 = <unrepresentable>.$SwitchMap$com$google$common$collect$BoundType[this.range.getUpperBoundType().ordinal()];
               if (var3 != 1) {
                  if (var3 == 2) {
                     return var1.treeAggregate(var2.right);
                  }

                  throw new AssertionError();
               }

               var6 = (long)var1.nodeAggregate(var2);
               var4 = var1.treeAggregate(var2.right);
            } else {
               var6 = var1.treeAggregate(var2.right) + (long)var1.nodeAggregate(var2);
               var4 = this.aggregateAboveRange(var1, var2.left);
            }

            return var6 + var4;
         }
      }
   }

   private long aggregateBelowRange(TreeMultiset.Aggregate var1, @CheckForNull TreeMultiset.AvlNode<E> var2) {
      if (var2 == null) {
         return 0L;
      } else {
         int var3 = this.comparator().compare(NullnessCasts.uncheckedCastNullableTToT(this.range.getLowerEndpoint()), (E)var2.getElement());
         if (var3 < 0) {
            return this.aggregateBelowRange(var1, var2.left);
         } else {
            long var4;
            long var6;
            if (var3 == 0) {
               var3 = <unrepresentable>.$SwitchMap$com$google$common$collect$BoundType[this.range.getLowerBoundType().ordinal()];
               if (var3 != 1) {
                  if (var3 == 2) {
                     return var1.treeAggregate(var2.left);
                  }

                  throw new AssertionError();
               }

               var4 = (long)var1.nodeAggregate(var2);
               var6 = var1.treeAggregate(var2.left);
            } else {
               var4 = var1.treeAggregate(var2.left) + (long)var1.nodeAggregate(var2);
               var6 = this.aggregateBelowRange(var1, var2.right);
            }

            return var4 + var6;
         }
      }
   }

   private long aggregateForEntries(TreeMultiset.Aggregate var1) {
      TreeMultiset.AvlNode var6 = this.rootReference.get();
      long var4 = var1.treeAggregate(var6);
      long var2 = var4;
      if (this.range.hasLowerBound()) {
         var2 = var4 - this.aggregateBelowRange(var1, var6);
      }

      var4 = var2;
      if (this.range.hasUpperBound()) {
         var4 = var2 - this.aggregateAboveRange(var1, var6);
      }

      return var4;
   }

   public static <E extends Comparable> TreeMultiset<E> create() {
      return new TreeMultiset<>(Ordering.natural());
   }

   public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> var0) {
      TreeMultiset var1 = create();
      Iterables.addAll(var1, var0);
      return var1;
   }

   public static <E> TreeMultiset<E> create(@CheckForNull Comparator<? super E> var0) {
      TreeMultiset var1;
      if (var0 == null) {
         var1 = new TreeMultiset(Ordering.natural());
      } else {
         var1 = new TreeMultiset(var0);
      }

      return var1;
   }

   static int distinctElements(@CheckForNull TreeMultiset.AvlNode<?> var0) {
      int var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0.distinctElements;
      }

      return var1;
   }

   @CheckForNull
   private TreeMultiset.AvlNode<E> firstNode() {
      TreeMultiset.AvlNode var1 = this.rootReference.get();
      Object var3 = null;
      if (var1 == null) {
         return null;
      } else {
         if (this.range.hasLowerBound()) {
            Object var4 = NullnessCasts.uncheckedCastNullableTToT(this.range.getLowerEndpoint());
            TreeMultiset.AvlNode var2 = var1.ceiling(this.comparator(), var4);
            if (var2 == null) {
               return null;
            }

            var1 = var2;
            if (this.range.getLowerBoundType() == BoundType.OPEN) {
               var1 = var2;
               if (this.comparator().compare(var4, var2.getElement()) == 0) {
                  var1 = var2.succ();
               }
            }
         } else {
            var1 = this.header.succ();
         }

         TreeMultiset.AvlNode var6 = (TreeMultiset.AvlNode)var3;
         if (var1 != this.header) {
            if (!this.range.contains((E)var1.getElement())) {
               var6 = (TreeMultiset.AvlNode)var3;
            } else {
               var6 = var1;
            }
         }

         return var6;
      }
   }

   @CheckForNull
   private TreeMultiset.AvlNode<E> lastNode() {
      TreeMultiset.AvlNode var1 = this.rootReference.get();
      Object var3 = null;
      if (var1 == null) {
         return null;
      } else {
         if (this.range.hasUpperBound()) {
            Object var4 = NullnessCasts.uncheckedCastNullableTToT(this.range.getUpperEndpoint());
            TreeMultiset.AvlNode var2 = var1.floor(this.comparator(), var4);
            if (var2 == null) {
               return null;
            }

            var1 = var2;
            if (this.range.getUpperBoundType() == BoundType.OPEN) {
               var1 = var2;
               if (this.comparator().compare(var4, var2.getElement()) == 0) {
                  var1 = var2.pred();
               }
            }
         } else {
            var1 = this.header.pred();
         }

         TreeMultiset.AvlNode var6 = (TreeMultiset.AvlNode)var3;
         if (var1 != this.header) {
            if (!this.range.contains((E)var1.getElement())) {
               var6 = (TreeMultiset.AvlNode)var3;
            } else {
               var6 = var1;
            }
         }

         return var6;
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      Class<TreeMultiset> var2 = TreeMultiset.class;
      var1.defaultReadObject();
      Comparator var3 = (Comparator)var1.readObject();
      Serialization.getFieldSetter(AbstractSortedMultiset.class, "comparator").set(this, var3);
      Serialization.getFieldSetter(var2, "range").set(this, GeneralRange.all(var3));
      Serialization.getFieldSetter(var2, "rootReference").set(this, new TreeMultiset.Reference());
      TreeMultiset.AvlNode var4 = new TreeMultiset.AvlNode();
      Serialization.getFieldSetter(var2, "header").set(this, var4);
      successor(var4, var4);
      Serialization.populateMultiset(this, var1);
   }

   private static <T> void successor(TreeMultiset.AvlNode<T> var0, TreeMultiset.AvlNode<T> var1) {
      var0.succ = var1;
      var1.pred = var0;
   }

   private static <T> void successor(TreeMultiset.AvlNode<T> var0, TreeMultiset.AvlNode<T> var1, TreeMultiset.AvlNode<T> var2) {
      successor(var0, var1);
      successor(var1, var2);
   }

   private Multiset.Entry<E> wrapEntry(TreeMultiset.AvlNode<E> var1) {
      return new Multisets.AbstractEntry<E>(this, var1) {
         final TreeMultiset this$0;
         final TreeMultiset.AvlNode val$baseEntry;

         {
            this.this$0 = var1;
            this.val$baseEntry = var2;
         }

         @Override
         public int getCount() {
            int var2 = this.val$baseEntry.getCount();
            int var1 = var2;
            if (var2 == 0) {
               var1 = this.this$0.count(this.getElement());
            }

            return var1;
         }

         @ParametricNullness
         @Override
         public E getElement() {
            return (E)this.val$baseEntry.getElement();
         }
      };
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeObject(this.elementSet().comparator());
      Serialization.writeMultiset(this, var1);
   }

   @Override
   public int add(@ParametricNullness E var1, int var2) {
      CollectPreconditions.checkNonnegative(var2, "occurrences");
      if (var2 == 0) {
         return this.count(var1);
      } else {
         Preconditions.checkArgument(this.range.contains((E)var1));
         TreeMultiset.AvlNode var3 = this.rootReference.get();
         if (var3 == null) {
            this.comparator().compare(var1, var1);
            TreeMultiset.AvlNode var7 = new TreeMultiset.AvlNode<>(var1, var2);
            var1 = this.header;
            successor(var1, var7, var1);
            this.rootReference.checkAndSet(var3, var7);
            return 0;
         } else {
            int[] var4 = new int[1];
            var1 = var3.add(this.comparator(), var1, var2, var4);
            this.rootReference.checkAndSet(var3, var1);
            return var4[0];
         }
      }
   }

   @Override
   public void clear() {
      if (!this.range.hasLowerBound() && !this.range.hasUpperBound()) {
         TreeMultiset.AvlNode var1 = this.header.succ();

         while (true) {
            TreeMultiset.AvlNode var2 = this.header;
            if (var1 == var2) {
               successor(var2, var2);
               this.rootReference.clear();
               break;
            }

            var2 = var1.succ();
            var1.elemCount = 0;
            var1.left = null;
            var1.right = null;
            var1.pred = null;
            var1.succ = null;
            var1 = var2;
         }
      } else {
         Iterators.clear(this.entryIterator());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public int count(@CheckForNull Object var1) {
      TreeMultiset.AvlNode var3;
      try {
         var3 = this.rootReference.get();
         if (!this.range.contains((E)var1)) {
            return 0;
         }
      } catch (NullPointerException | ClassCastException var5) {
         boolean var10001 = false;
         return 0;
      }

      if (var3 != null) {
         try {
            return var3.count(this.comparator(), var1);
         } catch (NullPointerException | ClassCastException var4) {
            boolean var6 = false;
         }
      }

      return 0;
   }

   @Override
   Iterator<Multiset.Entry<E>> descendingEntryIterator() {
      return new Iterator<Multiset.Entry<E>>(this) {
         @CheckForNull
         TreeMultiset.AvlNode<E> current;
         @CheckForNull
         Multiset.Entry<E> prevEntry;
         final TreeMultiset this$0;

         {
            this.this$0 = var1;
            this.current = var1.lastNode();
            this.prevEntry = null;
         }

         @Override
         public boolean hasNext() {
            if (this.current == null) {
               return false;
            } else if (this.this$0.range.tooLow(this.current.getElement())) {
               this.current = null;
               return false;
            } else {
               return true;
            }
         }

         public Multiset.Entry<E> next() {
            if (this.hasNext()) {
               Objects.requireNonNull(this.current);
               Multiset.Entry var1 = this.this$0.wrapEntry(this.current);
               this.prevEntry = var1;
               if (this.current.pred() == this.this$0.header) {
                  this.current = null;
               } else {
                  this.current = this.current.pred();
               }

               return var1;
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            boolean var1;
            if (this.prevEntry != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            Preconditions.checkState(var1, "no calls to next() since the last call to remove()");
            this.this$0.setCount(this.prevEntry.getElement(), 0);
            this.prevEntry = null;
         }
      };
   }

   @Override
   int distinctElements() {
      return Ints.saturatedCast(this.aggregateForEntries(TreeMultiset.Aggregate.DISTINCT));
   }

   @Override
   Iterator<E> elementIterator() {
      return Multisets.elementIterator(this.entryIterator());
   }

   @Override
   Iterator<Multiset.Entry<E>> entryIterator() {
      return new Iterator<Multiset.Entry<E>>(this) {
         @CheckForNull
         TreeMultiset.AvlNode<E> current;
         @CheckForNull
         Multiset.Entry<E> prevEntry;
         final TreeMultiset this$0;

         {
            this.this$0 = var1;
            this.current = var1.firstNode();
         }

         @Override
         public boolean hasNext() {
            if (this.current == null) {
               return false;
            } else if (this.this$0.range.tooHigh(this.current.getElement())) {
               this.current = null;
               return false;
            } else {
               return true;
            }
         }

         public Multiset.Entry<E> next() {
            if (this.hasNext()) {
               TreeMultiset var2 = this.this$0;
               TreeMultiset.AvlNode var1 = this.current;
               Objects.requireNonNull(var1);
               Multiset.Entry var3 = var2.wrapEntry(var1);
               this.prevEntry = var3;
               if (this.current.succ() == this.this$0.header) {
                  this.current = null;
               } else {
                  this.current = this.current.succ();
               }

               return var3;
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            boolean var1;
            if (this.prevEntry != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            Preconditions.checkState(var1, "no calls to next() since the last call to remove()");
            this.this$0.setCount(this.prevEntry.getElement(), 0);
            this.prevEntry = null;
         }
      };
   }

   @Override
   public SortedMultiset<E> headMultiset(@ParametricNullness E var1, BoundType var2) {
      return new TreeMultiset<>(this.rootReference, this.range.intersect(GeneralRange.upTo(this.comparator(), (E)var1, var2)), this.header);
   }

   @Override
   public Iterator<E> iterator() {
      return Multisets.iteratorImpl(this);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public int remove(@CheckForNull Object var1, int var2) {
      CollectPreconditions.checkNonnegative(var2, "occurrences");
      if (var2 == 0) {
         return this.count(var1);
      } else {
         TreeMultiset.AvlNode var3 = this.rootReference.get();
         int[] var4 = new int[1];

         try {
            if (!this.range.contains((E)var1)) {
               return 0;
            }
         } catch (NullPointerException | ClassCastException var6) {
            boolean var10001 = false;
            return 0;
         }

         if (var3 != null) {
            try {
               var1 = var3.remove(this.comparator(), var1, var2, var4);
            } catch (NullPointerException | ClassCastException var5) {
               boolean var8 = false;
               return 0;
            }

            this.rootReference.checkAndSet(var3, var1);
            return var4[0];
         } else {
            return 0;
         }
      }
   }

   @Override
   public int setCount(@ParametricNullness E var1, int var2) {
      CollectPreconditions.checkNonnegative(var2, "count");
      boolean var4 = this.range.contains((E)var1);
      boolean var3 = true;
      if (!var4) {
         if (var2 != 0) {
            var3 = false;
         }

         Preconditions.checkArgument(var3);
         return 0;
      } else {
         TreeMultiset.AvlNode var5 = this.rootReference.get();
         if (var5 == null) {
            if (var2 > 0) {
               this.add((E)var1, var2);
            }

            return 0;
         } else {
            int[] var6 = new int[1];
            var1 = var5.setCount(this.comparator(), var1, var2, var6);
            this.rootReference.checkAndSet(var5, var1);
            return var6[0];
         }
      }
   }

   @Override
   public boolean setCount(@ParametricNullness E var1, int var2, int var3) {
      CollectPreconditions.checkNonnegative(var3, "newCount");
      CollectPreconditions.checkNonnegative(var2, "oldCount");
      Preconditions.checkArgument(this.range.contains((E)var1));
      TreeMultiset.AvlNode var6 = this.rootReference.get();
      boolean var4 = false;
      if (var6 == null) {
         if (var2 == 0) {
            if (var3 > 0) {
               this.add((E)var1, var3);
            }

            return true;
         } else {
            return false;
         }
      } else {
         int[] var5 = new int[1];
         var1 = var6.setCount(this.comparator(), var1, var2, var3, var5);
         this.rootReference.checkAndSet(var6, var1);
         if (var5[0] == var2) {
            var4 = true;
         }

         return var4;
      }
   }

   @Override
   public int size() {
      return Ints.saturatedCast(this.aggregateForEntries(TreeMultiset.Aggregate.SIZE));
   }

   @Override
   public SortedMultiset<E> tailMultiset(@ParametricNullness E var1, BoundType var2) {
      return new TreeMultiset<>(this.rootReference, this.range.intersect(GeneralRange.downTo(this.comparator(), (E)var1, var2)), this.header);
   }

   private static enum Aggregate {
      DISTINCT {
         @Override
         int nodeAggregate(TreeMultiset.AvlNode<?> var1) {
            return 1;
         }

         @Override
         long treeAggregate(@CheckForNull TreeMultiset.AvlNode<?> var1) {
            long var2;
            if (var1 == null) {
               var2 = 0L;
            } else {
               var2 = (long)var1.distinctElements;
            }

            return var2;
         }
      },
      SIZE {
         @Override
         int nodeAggregate(TreeMultiset.AvlNode<?> var1) {
            return var1.elemCount;
         }

         @Override
         long treeAggregate(@CheckForNull TreeMultiset.AvlNode<?> var1) {
            long var2;
            if (var1 == null) {
               var2 = 0L;
            } else {
               var2 = var1.totalCount;
            }

            return var2;
         }
      };
      private static final TreeMultiset.Aggregate[] $VALUES = $values();

      private Aggregate() {
      }

      abstract int nodeAggregate(TreeMultiset.AvlNode<?> var1);

      abstract long treeAggregate(@CheckForNull TreeMultiset.AvlNode<?> var1);
   }

   private static final class AvlNode<E> {
      private int distinctElements;
      @CheckForNull
      private final E elem;
      private int elemCount;
      private int height;
      @CheckForNull
      private TreeMultiset.AvlNode<E> left;
      @CheckForNull
      private TreeMultiset.AvlNode<E> pred;
      @CheckForNull
      private TreeMultiset.AvlNode<E> right;
      @CheckForNull
      private TreeMultiset.AvlNode<E> succ;
      private long totalCount;

      AvlNode() {
         this.elem = null;
         this.elemCount = 1;
      }

      AvlNode(@ParametricNullness E var1, int var2) {
         boolean var3;
         if (var2 > 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3);
         this.elem = (E)var1;
         this.elemCount = var2;
         this.totalCount = (long)var2;
         this.distinctElements = 1;
         this.height = 1;
         this.left = null;
         this.right = null;
      }

      private TreeMultiset.AvlNode<E> addLeftChild(@ParametricNullness E var1, int var2) {
         this.left = new TreeMultiset.AvlNode<>((E)var1, var2);
         TreeMultiset.successor(this.pred(), this.left, this);
         this.height = Math.max(2, this.height);
         this.distinctElements++;
         this.totalCount += (long)var2;
         return this;
      }

      private TreeMultiset.AvlNode<E> addRightChild(@ParametricNullness E var1, int var2) {
         var1 = new TreeMultiset.AvlNode<>(var1, var2);
         this.right = var1;
         TreeMultiset.successor(this, var1, this.succ());
         this.height = Math.max(2, this.height);
         this.distinctElements++;
         this.totalCount += (long)var2;
         return this;
      }

      private int balanceFactor() {
         return height(this.left) - height(this.right);
      }

      @CheckForNull
      private TreeMultiset.AvlNode<E> ceiling(Comparator<? super E> var1, @ParametricNullness E var2) {
         int var3 = var1.compare(var2, this.getElement());
         if (var3 < 0) {
            TreeMultiset.AvlNode var7 = this.left;
            TreeMultiset.AvlNode var6;
            if (var7 == null) {
               var6 = this;
            } else {
               var6 = MoreObjects.firstNonNull(var7.ceiling(var1, var2), this);
            }

            return var6;
         } else if (var3 == 0) {
            return this;
         } else {
            TreeMultiset.AvlNode var4 = this.right;
            TreeMultiset.AvlNode var5;
            if (var4 == null) {
               var5 = null;
            } else {
               var5 = var4.ceiling(var1, var2);
            }

            return var5;
         }
      }

      @CheckForNull
      private TreeMultiset.AvlNode<E> deleteMe() {
         int var1 = this.elemCount;
         this.elemCount = 0;
         TreeMultiset.successor(this.pred(), this.succ());
         TreeMultiset.AvlNode var3 = this.left;
         if (var3 == null) {
            return this.right;
         } else {
            TreeMultiset.AvlNode var2 = this.right;
            if (var2 == null) {
               return var3;
            } else if (var3.height >= var2.height) {
               var2 = this.pred();
               var2.left = this.left.removeMax(var2);
               var2.right = this.right;
               var2.distinctElements = this.distinctElements - 1;
               var2.totalCount = this.totalCount - (long)var1;
               return var2.rebalance();
            } else {
               var2 = this.succ();
               var2.right = this.right.removeMin(var2);
               var2.left = this.left;
               var2.distinctElements = this.distinctElements - 1;
               var2.totalCount = this.totalCount - (long)var1;
               return var2.rebalance();
            }
         }
      }

      @CheckForNull
      private TreeMultiset.AvlNode<E> floor(Comparator<? super E> var1, @ParametricNullness E var2) {
         int var3 = var1.compare(var2, this.getElement());
         if (var3 > 0) {
            TreeMultiset.AvlNode var7 = this.right;
            TreeMultiset.AvlNode var6;
            if (var7 == null) {
               var6 = this;
            } else {
               var6 = MoreObjects.firstNonNull(var7.floor(var1, var2), this);
            }

            return var6;
         } else if (var3 == 0) {
            return this;
         } else {
            TreeMultiset.AvlNode var4 = this.left;
            TreeMultiset.AvlNode var5;
            if (var4 == null) {
               var5 = null;
            } else {
               var5 = var4.floor(var1, var2);
            }

            return var5;
         }
      }

      private static int height(@CheckForNull TreeMultiset.AvlNode<?> var0) {
         int var1;
         if (var0 == null) {
            var1 = 0;
         } else {
            var1 = var0.height;
         }

         return var1;
      }

      private TreeMultiset.AvlNode<E> pred() {
         TreeMultiset.AvlNode var1 = this.pred;
         Objects.requireNonNull(var1);
         return var1;
      }

      private TreeMultiset.AvlNode<E> rebalance() {
         int var1 = this.balanceFactor();
         if (var1 != -2) {
            if (var1 != 2) {
               this.recomputeHeight();
               return this;
            } else {
               Objects.requireNonNull(this.left);
               if (this.left.balanceFactor() < 0) {
                  this.left = this.left.rotateLeft();
               }

               return this.rotateRight();
            }
         } else {
            Objects.requireNonNull(this.right);
            if (this.right.balanceFactor() > 0) {
               this.right = this.right.rotateRight();
            }

            return this.rotateLeft();
         }
      }

      private void recompute() {
         this.recomputeMultiset();
         this.recomputeHeight();
      }

      private void recomputeHeight() {
         this.height = Math.max(height(this.left), height(this.right)) + 1;
      }

      private void recomputeMultiset() {
         this.distinctElements = TreeMultiset.distinctElements(this.left) + 1 + TreeMultiset.distinctElements(this.right);
         this.totalCount = (long)this.elemCount + totalCount(this.left) + totalCount(this.right);
      }

      @CheckForNull
      private TreeMultiset.AvlNode<E> removeMax(TreeMultiset.AvlNode<E> var1) {
         TreeMultiset.AvlNode var2 = this.right;
         if (var2 == null) {
            return this.left;
         } else {
            this.right = var2.removeMax(var1);
            this.distinctElements--;
            this.totalCount = this.totalCount - (long)var1.elemCount;
            return this.rebalance();
         }
      }

      @CheckForNull
      private TreeMultiset.AvlNode<E> removeMin(TreeMultiset.AvlNode<E> var1) {
         TreeMultiset.AvlNode var2 = this.left;
         if (var2 == null) {
            return this.right;
         } else {
            this.left = var2.removeMin(var1);
            this.distinctElements--;
            this.totalCount = this.totalCount - (long)var1.elemCount;
            return this.rebalance();
         }
      }

      private TreeMultiset.AvlNode<E> rotateLeft() {
         boolean var1;
         if (this.right != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkState(var1);
         TreeMultiset.AvlNode var2 = this.right;
         this.right = var2.left;
         var2.left = this;
         var2.totalCount = this.totalCount;
         var2.distinctElements = this.distinctElements;
         this.recompute();
         var2.recomputeHeight();
         return var2;
      }

      private TreeMultiset.AvlNode<E> rotateRight() {
         boolean var1;
         if (this.left != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkState(var1);
         TreeMultiset.AvlNode var2 = this.left;
         this.left = var2.right;
         var2.right = this;
         var2.totalCount = this.totalCount;
         var2.distinctElements = this.distinctElements;
         this.recompute();
         var2.recomputeHeight();
         return var2;
      }

      private TreeMultiset.AvlNode<E> succ() {
         TreeMultiset.AvlNode var1 = this.succ;
         Objects.requireNonNull(var1);
         return var1;
      }

      private static long totalCount(@CheckForNull TreeMultiset.AvlNode<?> var0) {
         long var1;
         if (var0 == null) {
            var1 = 0L;
         } else {
            var1 = var0.totalCount;
         }

         return var1;
      }

      TreeMultiset.AvlNode<E> add(Comparator<? super E> var1, @ParametricNullness E var2, int var3, int[] var4) {
         int var5 = var1.compare(var2, this.getElement());
         boolean var6 = true;
         if (var5 < 0) {
            TreeMultiset.AvlNode var19 = this.left;
            if (var19 == null) {
               var4[0] = 0;
               return this.addLeftChild((E)var2, var3);
            } else {
               var5 = var19.height;
               TreeMultiset.AvlNode var14 = var19.add(var1, var2, var3, var4);
               this.left = var14;
               if (var4[0] == 0) {
                  this.distinctElements++;
               }

               this.totalCount += (long)var3;
               TreeMultiset.AvlNode var15;
               if (var14.height == var5) {
                  var15 = this;
               } else {
                  var15 = this.rebalance();
               }

               return var15;
            }
         } else if (var5 > 0) {
            TreeMultiset.AvlNode var11 = this.right;
            if (var11 == null) {
               var4[0] = 0;
               return this.addRightChild((E)var2, var3);
            } else {
               var5 = var11.height;
               TreeMultiset.AvlNode var12 = var11.add(var1, var2, var3, var4);
               this.right = var12;
               if (var4[0] == 0) {
                  this.distinctElements++;
               }

               this.totalCount += (long)var3;
               TreeMultiset.AvlNode var13;
               if (var12.height == var5) {
                  var13 = this;
               } else {
                  var13 = this.rebalance();
               }

               return var13;
            }
         } else {
            var5 = this.elemCount;
            var4[0] = var5;
            long var7 = (long)var5;
            long var9 = (long)var3;
            if (var7 + var9 > 2147483647L) {
               var6 = false;
            }

            Preconditions.checkArgument(var6);
            this.elemCount += var3;
            this.totalCount += var9;
            return this;
         }
      }

      int count(Comparator<? super E> var1, @ParametricNullness E var2) {
         int var5 = var1.compare(var2, this.getElement());
         int var3 = 0;
         byte var4 = 0;
         if (var5 < 0) {
            TreeMultiset.AvlNode var8 = this.left;
            if (var8 == null) {
               var3 = var4;
            } else {
               var3 = var8.count(var1, var2);
            }

            return var3;
         } else if (var5 > 0) {
            TreeMultiset.AvlNode var6 = this.right;
            if (var6 != null) {
               var3 = var6.count(var1, var2);
            }

            return var3;
         } else {
            return this.elemCount;
         }
      }

      int getCount() {
         return this.elemCount;
      }

      @ParametricNullness
      E getElement() {
         return NullnessCasts.uncheckedCastNullableTToT(this.elem);
      }

      @CheckForNull
      TreeMultiset.AvlNode<E> remove(Comparator<? super E> var1, @ParametricNullness E var2, int var3, int[] var4) {
         int var5 = var1.compare(var2, this.getElement());
         if (var5 < 0) {
            TreeMultiset.AvlNode var9 = this.left;
            if (var9 == null) {
               var4[0] = 0;
               return this;
            } else {
               this.left = (TreeMultiset.AvlNode<E>)var9.remove(var1, var2, var3, var4);
               if (var4[0] > 0) {
                  if (var3 >= var4[0]) {
                     this.distinctElements--;
                     this.totalCount = this.totalCount - (long)var4[0];
                  } else {
                     this.totalCount -= (long)var3;
                  }
               }

               TreeMultiset.AvlNode var7;
               if (var4[0] == 0) {
                  var7 = this;
               } else {
                  var7 = this.rebalance();
               }

               return var7;
            }
         } else if (var5 > 0) {
            TreeMultiset.AvlNode var6 = this.right;
            if (var6 == null) {
               var4[0] = 0;
               return this;
            } else {
               this.right = (TreeMultiset.AvlNode<E>)var6.remove(var1, var2, var3, var4);
               if (var4[0] > 0) {
                  if (var3 >= var4[0]) {
                     this.distinctElements--;
                     this.totalCount = this.totalCount - (long)var4[0];
                  } else {
                     this.totalCount -= (long)var3;
                  }
               }

               return this.rebalance();
            }
         } else {
            var5 = this.elemCount;
            var4[0] = var5;
            if (var3 >= var5) {
               return this.deleteMe();
            } else {
               this.elemCount = var5 - var3;
               this.totalCount -= (long)var3;
               return this;
            }
         }
      }

      @CheckForNull
      TreeMultiset.AvlNode<E> setCount(Comparator<? super E> var1, @ParametricNullness E var2, int var3, int var4, int[] var5) {
         int var6 = var1.compare(var2, this.getElement());
         if (var6 < 0) {
            TreeMultiset.AvlNode var9 = this.left;
            if (var9 == null) {
               var5[0] = 0;
               return var3 == 0 && var4 > 0 ? this.addLeftChild((E)var2, var4) : this;
            } else {
               this.left = (TreeMultiset.AvlNode<E>)var9.setCount(var1, var2, var3, var4, var5);
               if (var5[0] == var3) {
                  if (var4 == 0 && var5[0] != 0) {
                     this.distinctElements--;
                  } else if (var4 > 0 && var5[0] == 0) {
                     this.distinctElements++;
                  }

                  this.totalCount = this.totalCount + (long)(var4 - var5[0]);
               }

               return this.rebalance();
            }
         } else if (var6 > 0) {
            TreeMultiset.AvlNode var7 = this.right;
            if (var7 == null) {
               var5[0] = 0;
               return var3 == 0 && var4 > 0 ? this.addRightChild((E)var2, var4) : this;
            } else {
               this.right = (TreeMultiset.AvlNode<E>)var7.setCount(var1, var2, var3, var4, var5);
               if (var5[0] == var3) {
                  if (var4 == 0 && var5[0] != 0) {
                     this.distinctElements--;
                  } else if (var4 > 0 && var5[0] == 0) {
                     this.distinctElements++;
                  }

                  this.totalCount = this.totalCount + (long)(var4 - var5[0]);
               }

               return this.rebalance();
            }
         } else {
            var6 = this.elemCount;
            var5[0] = var6;
            if (var3 == var6) {
               if (var4 == 0) {
                  return this.deleteMe();
               }

               this.totalCount += (long)(var4 - var6);
               this.elemCount = var4;
            }

            return this;
         }
      }

      @CheckForNull
      TreeMultiset.AvlNode<E> setCount(Comparator<? super E> var1, @ParametricNullness E var2, int var3, int[] var4) {
         int var5 = var1.compare(var2, this.getElement());
         if (var5 < 0) {
            TreeMultiset.AvlNode var10 = this.left;
            if (var10 == null) {
               var4[0] = 0;
               TreeMultiset.AvlNode var8;
               if (var3 > 0) {
                  var8 = this.addLeftChild((E)var2, var3);
               } else {
                  var8 = this;
               }

               return var8;
            } else {
               this.left = (TreeMultiset.AvlNode<E>)var10.setCount(var1, var2, var3, var4);
               if (var3 == 0 && var4[0] != 0) {
                  this.distinctElements--;
               } else if (var3 > 0 && var4[0] == 0) {
                  this.distinctElements++;
               }

               this.totalCount = this.totalCount + (long)(var3 - var4[0]);
               return this.rebalance();
            }
         } else if (var5 > 0) {
            TreeMultiset.AvlNode var6 = this.right;
            if (var6 == null) {
               var4[0] = 0;
               TreeMultiset.AvlNode var7;
               if (var3 > 0) {
                  var7 = this.addRightChild((E)var2, var3);
               } else {
                  var7 = this;
               }

               return var7;
            } else {
               this.right = (TreeMultiset.AvlNode<E>)var6.setCount(var1, var2, var3, var4);
               if (var3 == 0 && var4[0] != 0) {
                  this.distinctElements--;
               } else if (var3 > 0 && var4[0] == 0) {
                  this.distinctElements++;
               }

               this.totalCount = this.totalCount + (long)(var3 - var4[0]);
               return this.rebalance();
            }
         } else {
            var5 = this.elemCount;
            var4[0] = var5;
            if (var3 == 0) {
               return this.deleteMe();
            } else {
               this.totalCount += (long)(var3 - var5);
               this.elemCount = var3;
               return this;
            }
         }
      }

      @Override
      public String toString() {
         return Multisets.immutableEntry(this.getElement(), this.getCount()).toString();
      }
   }

   private static final class Reference<T> {
      @CheckForNull
      private T value;

      private Reference() {
      }

      public void checkAndSet(@CheckForNull T var1, @CheckForNull T var2) {
         if (this.value == var1) {
            this.value = (T)var2;
         } else {
            throw new ConcurrentModificationException();
         }
      }

      void clear() {
         this.value = null;
      }

      @CheckForNull
      public T get() {
         return this.value;
      }
   }
}
