package com.google.common.collect;

import java.util.Deque;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingDeque<E> extends ForwardingQueue<E> implements Deque<E> {
   protected ForwardingDeque() {
   }

   @Override
   public void addFirst(@ParametricNullness E var1) {
      this.delegate().addFirst((E)var1);
   }

   @Override
   public void addLast(@ParametricNullness E var1) {
      this.delegate().addLast((E)var1);
   }

   protected abstract Deque<E> delegate();

   @Override
   public Iterator<E> descendingIterator() {
      return this.delegate().descendingIterator();
   }

   @ParametricNullness
   @Override
   public E getFirst() {
      return this.delegate().getFirst();
   }

   @ParametricNullness
   @Override
   public E getLast() {
      return this.delegate().getLast();
   }

   @Override
   public boolean offerFirst(@ParametricNullness E var1) {
      return this.delegate().offerFirst((E)var1);
   }

   @Override
   public boolean offerLast(@ParametricNullness E var1) {
      return this.delegate().offerLast((E)var1);
   }

   @CheckForNull
   @Override
   public E peekFirst() {
      return this.delegate().peekFirst();
   }

   @CheckForNull
   @Override
   public E peekLast() {
      return this.delegate().peekLast();
   }

   @CheckForNull
   @Override
   public E pollFirst() {
      return this.delegate().pollFirst();
   }

   @CheckForNull
   @Override
   public E pollLast() {
      return this.delegate().pollLast();
   }

   @ParametricNullness
   @Override
   public E pop() {
      return this.delegate().pop();
   }

   @Override
   public void push(@ParametricNullness E var1) {
      this.delegate().push((E)var1);
   }

   @ParametricNullness
   @Override
   public E removeFirst() {
      return this.delegate().removeFirst();
   }

   @Override
   public boolean removeFirstOccurrence(@CheckForNull Object var1) {
      return this.delegate().removeFirstOccurrence(var1);
   }

   @ParametricNullness
   @Override
   public E removeLast() {
      return this.delegate().removeLast();
   }

   @Override
   public boolean removeLastOccurrence(@CheckForNull Object var1) {
      return this.delegate().removeLastOccurrence(var1);
   }
}
