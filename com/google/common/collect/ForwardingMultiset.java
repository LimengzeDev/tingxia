package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingMultiset<E> extends ForwardingCollection<E> implements Multiset<E> {
   protected ForwardingMultiset() {
   }

   @Override
   public int add(@ParametricNullness E var1, int var2) {
      return this.delegate().add((E)var1, var2);
   }

   @Override
   public int count(@CheckForNull Object var1) {
      return this.delegate().count(var1);
   }

   protected abstract Multiset<E> delegate();

   @Override
   public Set<E> elementSet() {
      return this.delegate().elementSet();
   }

   @Override
   public Set<Multiset.Entry<E>> entrySet() {
      return this.delegate().entrySet();
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2;
      if (var1 != this && !this.delegate().equals(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @Override
   public int hashCode() {
      return this.delegate().hashCode();
   }

   @Override
   public int remove(@CheckForNull Object var1, int var2) {
      return this.delegate().remove(var1, var2);
   }

   @Override
   public int setCount(@ParametricNullness E var1, int var2) {
      return this.delegate().setCount((E)var1, var2);
   }

   @Override
   public boolean setCount(@ParametricNullness E var1, int var2, int var3) {
      return this.delegate().setCount((E)var1, var2, var3);
   }

   protected boolean standardAdd(@ParametricNullness E var1) {
      this.add((E)var1, 1);
      return true;
   }

   @Override
   protected boolean standardAddAll(Collection<? extends E> var1) {
      return Multisets.addAllImpl(this, var1);
   }

   @Override
   protected void standardClear() {
      Iterators.clear(this.entrySet().iterator());
   }

   @Override
   protected boolean standardContains(@CheckForNull Object var1) {
      boolean var2;
      if (this.count(var1) > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected int standardCount(@CheckForNull Object var1) {
      for (Multiset.Entry var2 : this.entrySet()) {
         if (Objects.equal(var2.getElement(), var1)) {
            return var2.getCount();
         }
      }

      return 0;
   }

   protected boolean standardEquals(@CheckForNull Object var1) {
      return Multisets.equalsImpl(this, var1);
   }

   protected int standardHashCode() {
      return this.entrySet().hashCode();
   }

   protected Iterator<E> standardIterator() {
      return Multisets.iteratorImpl(this);
   }

   @Override
   protected boolean standardRemove(@CheckForNull Object var1) {
      boolean var2 = true;
      if (this.remove(var1, 1) <= 0) {
         var2 = false;
      }

      return var2;
   }

   @Override
   protected boolean standardRemoveAll(Collection<?> var1) {
      return Multisets.removeAllImpl(this, var1);
   }

   @Override
   protected boolean standardRetainAll(Collection<?> var1) {
      return Multisets.retainAllImpl(this, var1);
   }

   protected int standardSetCount(@ParametricNullness E var1, int var2) {
      return Multisets.setCountImpl(this, (E)var1, var2);
   }

   protected boolean standardSetCount(@ParametricNullness E var1, int var2, int var3) {
      return Multisets.setCountImpl(this, (E)var1, var2, var3);
   }

   protected int standardSize() {
      return Multisets.linearTimeSizeImpl(this);
   }

   @Override
   protected String standardToString() {
      return this.entrySet().toString();
   }

   protected class StandardElementSet extends Multisets.ElementSet<E> {
      final ForwardingMultiset this$0;

      public StandardElementSet(ForwardingMultiset var1) {
         this.this$0 = var1;
      }

      @Override
      public Iterator<E> iterator() {
         return Multisets.elementIterator(this.multiset().entrySet().iterator());
      }

      @Override
      Multiset<E> multiset() {
         return this.this$0;
      }
   }
}
