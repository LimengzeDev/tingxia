package com.google.common.collect;

import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractMultiset<E> extends AbstractCollection<E> implements Multiset<E> {
   @LazyInit
   @CheckForNull
   private transient Set<E> elementSet;
   @LazyInit
   @CheckForNull
   private transient Set<Multiset.Entry<E>> entrySet;

   @Override
   public int add(@ParametricNullness E var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public final boolean add(@ParametricNullness E var1) {
      this.add((E)var1, 1);
      return true;
   }

   @Override
   public final boolean addAll(Collection<? extends E> var1) {
      return Multisets.addAllImpl(this, var1);
   }

   @Override
   public abstract void clear();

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

   Set<E> createElementSet() {
      return new AbstractMultiset.ElementSet(this);
   }

   Set<Multiset.Entry<E>> createEntrySet() {
      return new AbstractMultiset.EntrySet(this);
   }

   abstract int distinctElements();

   abstract Iterator<E> elementIterator();

   @Override
   public Set<E> elementSet() {
      Set var2 = this.elementSet;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createElementSet();
         this.elementSet = var1;
      }

      return var1;
   }

   abstract Iterator<Multiset.Entry<E>> entryIterator();

   @Override
   public Set<Multiset.Entry<E>> entrySet() {
      Set var2 = this.entrySet;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createEntrySet();
         this.entrySet = var1;
      }

      return var1;
   }

   @Override
   public final boolean equals(@CheckForNull Object var1) {
      return Multisets.equalsImpl(this, var1);
   }

   @Override
   public final int hashCode() {
      return this.entrySet().hashCode();
   }

   @Override
   public boolean isEmpty() {
      return this.entrySet().isEmpty();
   }

   @Override
   public int remove(@CheckForNull Object var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public final boolean remove(@CheckForNull Object var1) {
      boolean var2 = true;
      if (this.remove(var1, 1) <= 0) {
         var2 = false;
      }

      return var2;
   }

   @Override
   public final boolean removeAll(Collection<?> var1) {
      return Multisets.removeAllImpl(this, var1);
   }

   @Override
   public final boolean retainAll(Collection<?> var1) {
      return Multisets.retainAllImpl(this, var1);
   }

   @Override
   public int setCount(@ParametricNullness E var1, int var2) {
      return Multisets.setCountImpl(this, (E)var1, var2);
   }

   @Override
   public boolean setCount(@ParametricNullness E var1, int var2, int var3) {
      return Multisets.setCountImpl(this, (E)var1, var2, var3);
   }

   @Override
   public final String toString() {
      return this.entrySet().toString();
   }

   class ElementSet extends Multisets.ElementSet<E> {
      final AbstractMultiset this$0;

      ElementSet(AbstractMultiset var1) {
         this.this$0 = var1;
      }

      @Override
      public Iterator<E> iterator() {
         return this.this$0.elementIterator();
      }

      @Override
      Multiset<E> multiset() {
         return this.this$0;
      }
   }

   class EntrySet extends Multisets.EntrySet<E> {
      final AbstractMultiset this$0;

      EntrySet(AbstractMultiset var1) {
         this.this$0 = var1;
      }

      @Override
      public Iterator<Multiset.Entry<E>> iterator() {
         return this.this$0.entryIterator();
      }

      @Override
      Multiset<E> multiset() {
         return this.this$0;
      }

      @Override
      public int size() {
         return this.this$0.distinctElements();
      }
   }
}
