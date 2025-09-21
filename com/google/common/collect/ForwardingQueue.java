package com.google.common.collect;

import java.util.NoSuchElementException;
import java.util.Queue;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingQueue<E> extends ForwardingCollection<E> implements Queue<E> {
   protected ForwardingQueue() {
   }

   protected abstract Queue<E> delegate();

   @ParametricNullness
   @Override
   public E element() {
      return this.delegate().element();
   }

   @Override
   public boolean offer(@ParametricNullness E var1) {
      return this.delegate().offer((E)var1);
   }

   @CheckForNull
   @Override
   public E peek() {
      return this.delegate().peek();
   }

   @CheckForNull
   @Override
   public E poll() {
      return this.delegate().poll();
   }

   @ParametricNullness
   @Override
   public E remove() {
      return this.delegate().remove();
   }

   protected boolean standardOffer(@ParametricNullness E var1) {
      try {
         return this.add((E)var1);
      } catch (IllegalStateException var3) {
         return false;
      }
   }

   @CheckForNull
   protected E standardPeek() {
      try {
         return this.element();
      } catch (NoSuchElementException var2) {
         return null;
      }
   }

   @CheckForNull
   protected E standardPoll() {
      try {
         return this.remove();
      } catch (NoSuchElementException var2) {
         return null;
      }
   }
}
