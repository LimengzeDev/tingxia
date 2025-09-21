package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements Multiset<E> {
   @LazyInit
   @CheckForNull
   private transient ImmutableList<E> asList;
   @LazyInit
   @CheckForNull
   private transient ImmutableSet<Multiset.Entry<E>> entrySet;

   ImmutableMultiset() {
   }

   public static <E> ImmutableMultiset.Builder<E> builder() {
      return new ImmutableMultiset.Builder<>();
   }

   private static <E> ImmutableMultiset<E> copyFromElements(E... var0) {
      return new ImmutableMultiset.Builder<E>().add((E[])var0).build();
   }

   static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends Multiset.Entry<? extends E>> var0) {
      ImmutableMultiset.Builder var1 = new ImmutableMultiset.Builder(var0.size());

      for (Multiset.Entry var3 : var0) {
         var1.addCopies(var3.getElement(), var3.getCount());
      }

      return var1.build();
   }

   public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> var0) {
      if (var0 instanceof ImmutableMultiset) {
         ImmutableMultiset var1 = (ImmutableMultiset)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      }

      ImmutableMultiset.Builder var2 = new ImmutableMultiset.Builder(Multisets.inferDistinctElements(var0));
      var2.addAll(var0);
      return var2.build();
   }

   public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> var0) {
      return new ImmutableMultiset.Builder<E>().addAll(var0).build();
   }

   public static <E> ImmutableMultiset<E> copyOf(E[] var0) {
      return copyFromElements((E[])var0);
   }

   private ImmutableSet<Multiset.Entry<E>> createEntrySet() {
      Object var1;
      if (this.isEmpty()) {
         var1 = ImmutableSet.of();
      } else {
         var1 = new ImmutableMultiset.EntrySet(this);
      }

      return (ImmutableSet<Multiset.Entry<E>>)var1;
   }

   public static <E> ImmutableMultiset<E> of() {
      return (ImmutableMultiset<E>)RegularImmutableMultiset.EMPTY;
   }

   public static <E> ImmutableMultiset<E> of(E var0) {
      return copyFromElements((E[])(new Object[]{var0}));
   }

   public static <E> ImmutableMultiset<E> of(E var0, E var1) {
      return copyFromElements((E[])(new Object[]{var0, var1}));
   }

   public static <E> ImmutableMultiset<E> of(E var0, E var1, E var2) {
      return copyFromElements((E[])(new Object[]{var0, var1, var2}));
   }

   public static <E> ImmutableMultiset<E> of(E var0, E var1, E var2, E var3) {
      return copyFromElements((E[])(new Object[]{var0, var1, var2, var3}));
   }

   public static <E> ImmutableMultiset<E> of(E var0, E var1, E var2, E var3, E var4) {
      return copyFromElements((E[])(new Object[]{var0, var1, var2, var3, var4}));
   }

   public static <E> ImmutableMultiset<E> of(E var0, E var1, E var2, E var3, E var4, E var5, E... var6) {
      return new ImmutableMultiset.Builder<E>().add((E)var0).add((E)var1).add((E)var2).add((E)var3).add((E)var4).add((E)var5).add((E[])var6).build();
   }

   @Deprecated
   @Override
   public final int add(E var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public ImmutableList<E> asList() {
      ImmutableList var2 = this.asList;
      ImmutableList var1 = var2;
      if (var2 == null) {
         var1 = super.asList();
         this.asList = var1;
      }

      return var1;
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      boolean var2;
      if (this.count(var1) > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      for (Multiset.Entry var4 : this.entrySet()) {
         Arrays.fill(var1, var2, var4.getCount() + var2, var4.getElement());
         var2 += var4.getCount();
      }

      return var2;
   }

   public abstract ImmutableSet<E> elementSet();

   public ImmutableSet<Multiset.Entry<E>> entrySet() {
      ImmutableSet var2 = this.entrySet;
      ImmutableSet var1 = var2;
      if (var2 == null) {
         var1 = this.createEntrySet();
         this.entrySet = var1;
      }

      return var1;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      return Multisets.equalsImpl(this, var1);
   }

   abstract Multiset.Entry<E> getEntry(int var1);

   @Override
   public int hashCode() {
      return Sets.hashCodeImpl(this.entrySet());
   }

   @Override
   public UnmodifiableIterator<E> iterator() {
      return new UnmodifiableIterator<E>(this, this.entrySet().iterator()) {
         @CheckForNull
         E element;
         int remaining;
         final Iterator val$entryIterator;

         {
            this.val$entryIterator = var2;
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (this.remaining <= 0 && !this.val$entryIterator.hasNext()) {
               var1 = false;
            } else {
               var1 = true;
            }

            return var1;
         }

         @Override
         public E next() {
            if (this.remaining <= 0) {
               Multiset.Entry var1 = (Multiset.Entry)this.val$entryIterator.next();
               this.element = (E)var1.getElement();
               this.remaining = var1.getCount();
            }

            this.remaining--;
            Object var2 = this.element;
            Objects.requireNonNull(var2);
            return (E)var2;
         }
      };
   }

   @Deprecated
   @Override
   public final int remove(@CheckForNull Object var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final int setCount(E var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean setCount(E var1, int var2, int var3) {
      throw new UnsupportedOperationException();
   }

   @Override
   public String toString() {
      return this.entrySet().toString();
   }

   @Override
   abstract Object writeReplace();

   public static class Builder<E> extends ImmutableCollection.Builder<E> {
      boolean buildInvoked = false;
      @CheckForNull
      ObjectCountHashMap<E> contents;
      boolean isLinkedHash = false;

      public Builder() {
         this(4);
      }

      Builder(int var1) {
         this.contents = ObjectCountHashMap.createWithExpectedSize(var1);
      }

      Builder(boolean var1) {
         this.contents = null;
      }

      @CheckForNull
      static <T> ObjectCountHashMap<T> tryGetMap(Iterable<T> var0) {
         if (var0 instanceof RegularImmutableMultiset) {
            return (ObjectCountHashMap<T>)((RegularImmutableMultiset)var0).contents;
         } else {
            return (ObjectCountHashMap<T>)(var0 instanceof AbstractMapBasedMultiset ? ((AbstractMapBasedMultiset)var0).backingMap : null);
         }
      }

      public ImmutableMultiset.Builder<E> add(E var1) {
         return this.addCopies((E)var1, 1);
      }

      public ImmutableMultiset.Builder<E> add(E... var1) {
         super.add((E[])var1);
         return this;
      }

      public ImmutableMultiset.Builder<E> addAll(Iterable<? extends E> var1) {
         Objects.requireNonNull(this.contents);
         if (var1 instanceof Multiset) {
            Multiset var5 = Multisets.cast(var1);
            ObjectCountHashMap var3 = tryGetMap(var5);
            if (var3 != null) {
               ObjectCountHashMap var6 = this.contents;
               var6.ensureCapacity(Math.max(var6.size(), var3.size()));

               for (int var2 = var3.firstIndex(); var2 >= 0; var2 = var3.nextIndex(var2)) {
                  this.addCopies((E)var3.getKey(var2), var3.getValue(var2));
               }
            } else {
               Set var8 = var5.entrySet();
               ObjectCountHashMap var4 = this.contents;
               var4.ensureCapacity(Math.max(var4.size(), var8.size()));

               for (Multiset.Entry var9 : var5.entrySet()) {
                  this.addCopies((E)var9.getElement(), var9.getCount());
               }
            }
         } else {
            super.addAll(var1);
         }

         return this;
      }

      public ImmutableMultiset.Builder<E> addAll(Iterator<? extends E> var1) {
         super.addAll(var1);
         return this;
      }

      public ImmutableMultiset.Builder<E> addCopies(E var1, int var2) {
         Objects.requireNonNull(this.contents);
         if (var2 == 0) {
            return this;
         } else {
            if (this.buildInvoked) {
               this.contents = new ObjectCountHashMap<>(this.contents);
               this.isLinkedHash = false;
            }

            this.buildInvoked = false;
            Preconditions.checkNotNull(var1);
            ObjectCountHashMap var3 = this.contents;
            var3.put(var1, var2 + var3.get(var1));
            return this;
         }
      }

      public ImmutableMultiset<E> build() {
         Objects.requireNonNull(this.contents);
         if (this.contents.size() == 0) {
            return ImmutableMultiset.of();
         } else {
            if (this.isLinkedHash) {
               this.contents = new ObjectCountHashMap<>(this.contents);
               this.isLinkedHash = false;
            }

            this.buildInvoked = true;
            return new RegularImmutableMultiset<>(this.contents);
         }
      }

      public ImmutableMultiset.Builder<E> setCount(E var1, int var2) {
         Objects.requireNonNull(this.contents);
         if (var2 == 0 && !this.isLinkedHash) {
            this.contents = new ObjectCountLinkedHashMap<>(this.contents);
            this.isLinkedHash = true;
         } else if (this.buildInvoked) {
            this.contents = new ObjectCountHashMap<>(this.contents);
            this.isLinkedHash = false;
         }

         this.buildInvoked = false;
         Preconditions.checkNotNull(var1);
         if (var2 == 0) {
            this.contents.remove(var1);
         } else {
            this.contents.put(Preconditions.checkNotNull((E)var1), var2);
         }

         return this;
      }
   }

   private final class EntrySet extends IndexedImmutableSet<Multiset.Entry<E>> {
      private static final long serialVersionUID = 0L;
      final ImmutableMultiset this$0;

      private EntrySet(ImmutableMultiset var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Multiset.Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            if (var1.getCount() <= 0) {
               return false;
            }

            var2 = var3;
            if (this.this$0.count(var1.getElement()) == var1.getCount()) {
               var2 = true;
            }
         }

         return var2;
      }

      Multiset.Entry<E> get(int var1) {
         return this.this$0.getEntry(var1);
      }

      @Override
      public int hashCode() {
         return this.this$0.hashCode();
      }

      @Override
      boolean isPartialView() {
         return this.this$0.isPartialView();
      }

      @Override
      public int size() {
         return this.this$0.elementSet().size();
      }

      @Override
      Object writeReplace() {
         return new ImmutableMultiset.EntrySetSerializedForm(this.this$0);
      }
   }

   static class EntrySetSerializedForm<E> implements Serializable {
      final ImmutableMultiset<E> multiset;

      EntrySetSerializedForm(ImmutableMultiset<E> var1) {
         this.multiset = var1;
      }

      Object readResolve() {
         return this.multiset.entrySet();
      }
   }
}
