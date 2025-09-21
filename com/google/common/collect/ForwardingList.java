package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingList<E> extends ForwardingCollection<E> implements List<E> {
   protected ForwardingList() {
   }

   @Override
   public void add(int var1, @ParametricNullness E var2) {
      this.delegate().add(var1, (E)var2);
   }

   @Override
   public boolean addAll(int var1, Collection<? extends E> var2) {
      return this.delegate().addAll(var1, var2);
   }

   protected abstract List<E> delegate();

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

   @ParametricNullness
   @Override
   public E get(int var1) {
      return this.delegate().get(var1);
   }

   @Override
   public int hashCode() {
      return this.delegate().hashCode();
   }

   @Override
   public int indexOf(@CheckForNull Object var1) {
      return this.delegate().indexOf(var1);
   }

   @Override
   public int lastIndexOf(@CheckForNull Object var1) {
      return this.delegate().lastIndexOf(var1);
   }

   @Override
   public ListIterator<E> listIterator() {
      return this.delegate().listIterator();
   }

   @Override
   public ListIterator<E> listIterator(int var1) {
      return this.delegate().listIterator(var1);
   }

   @ParametricNullness
   @Override
   public E remove(int var1) {
      return this.delegate().remove(var1);
   }

   @ParametricNullness
   @Override
   public E set(int var1, @ParametricNullness E var2) {
      return this.delegate().set(var1, (E)var2);
   }

   protected boolean standardAdd(@ParametricNullness E var1) {
      this.add(this.size(), (E)var1);
      return true;
   }

   protected boolean standardAddAll(int var1, Iterable<? extends E> var2) {
      return Lists.addAllImpl(this, var1, var2);
   }

   protected boolean standardEquals(@CheckForNull Object var1) {
      return Lists.equalsImpl(this, var1);
   }

   protected int standardHashCode() {
      return Lists.hashCodeImpl(this);
   }

   protected int standardIndexOf(@CheckForNull Object var1) {
      return Lists.indexOfImpl(this, var1);
   }

   protected Iterator<E> standardIterator() {
      return this.listIterator();
   }

   protected int standardLastIndexOf(@CheckForNull Object var1) {
      return Lists.lastIndexOfImpl(this, var1);
   }

   protected ListIterator<E> standardListIterator() {
      return this.listIterator(0);
   }

   protected ListIterator<E> standardListIterator(int var1) {
      return Lists.listIteratorImpl(this, var1);
   }

   protected List<E> standardSubList(int var1, int var2) {
      return Lists.subListImpl(this, var1, var2);
   }

   @Override
   public List<E> subList(int var1, int var2) {
      return this.delegate().subList(var1, var2);
   }
}
