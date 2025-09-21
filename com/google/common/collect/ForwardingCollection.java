package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingCollection<E> extends ForwardingObject implements Collection<E> {
   protected ForwardingCollection() {
   }

   @Override
   public boolean add(@ParametricNullness E var1) {
      return this.delegate().add((E)var1);
   }

   @Override
   public boolean addAll(Collection<? extends E> var1) {
      return this.delegate().addAll(var1);
   }

   @Override
   public void clear() {
      this.delegate().clear();
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      return this.delegate().contains(var1);
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      return this.delegate().containsAll(var1);
   }

   protected abstract Collection<E> delegate();

   @Override
   public boolean isEmpty() {
      return this.delegate().isEmpty();
   }

   @Override
   public Iterator<E> iterator() {
      return this.delegate().iterator();
   }

   @Override
   public boolean remove(@CheckForNull Object var1) {
      return this.delegate().remove(var1);
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      return this.delegate().removeAll(var1);
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      return this.delegate().retainAll(var1);
   }

   @Override
   public int size() {
      return this.delegate().size();
   }

   protected boolean standardAddAll(Collection<? extends E> var1) {
      return Iterators.addAll(this, var1.iterator());
   }

   protected void standardClear() {
      Iterators.clear(this.iterator());
   }

   protected boolean standardContains(@CheckForNull Object var1) {
      return Iterators.contains(this.iterator(), var1);
   }

   protected boolean standardContainsAll(Collection<?> var1) {
      return Collections2.containsAllImpl(this, var1);
   }

   protected boolean standardIsEmpty() {
      return this.iterator().hasNext() ^ true;
   }

   protected boolean standardRemove(@CheckForNull Object var1) {
      Iterator var2 = this.iterator();

      while (var2.hasNext()) {
         if (Objects.equal(var2.next(), var1)) {
            var2.remove();
            return true;
         }
      }

      return false;
   }

   protected boolean standardRemoveAll(Collection<?> var1) {
      return Iterators.removeAll(this.iterator(), var1);
   }

   protected boolean standardRetainAll(Collection<?> var1) {
      return Iterators.retainAll(this.iterator(), var1);
   }

   protected Object[] standardToArray() {
      return this.toArray(new Object[this.size()]);
   }

   protected <T> T[] standardToArray(T[] var1) {
      return (T[])ObjectArrays.toArrayImpl(this, var1);
   }

   protected String standardToString() {
      return Collections2.toStringImpl(this);
   }

   @Override
   public Object[] toArray() {
      return this.delegate().toArray();
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      return (T[])this.delegate().toArray(var1);
   }
}
