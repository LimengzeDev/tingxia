package com.google.common.collect;

import com.google.common.base.Preconditions;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class SingletonImmutableSet<E> extends ImmutableSet<E> {
   final transient E element;

   SingletonImmutableSet(E var1) {
      this.element = Preconditions.checkNotNull((E)var1);
   }

   @Override
   public ImmutableList<E> asList() {
      return ImmutableList.of(this.element);
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      return this.element.equals(var1);
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      var1[var2] = this.element;
      return var2 + 1;
   }

   @Override
   public final int hashCode() {
      return this.element.hashCode();
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public UnmodifiableIterator<E> iterator() {
      return Iterators.singletonIterator(this.element);
   }

   @Override
   public int size() {
      return 1;
   }

   @Override
   public String toString() {
      String var1 = this.element.toString();
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 2);
      var2.append('[');
      var2.append(var1);
      var2.append(']');
      return var2.toString();
   }
}
