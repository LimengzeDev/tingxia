package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Objects;

@ElementTypesAreNonnullByDefault
class RegularImmutableList<E> extends ImmutableList<E> {
   static final ImmutableList<Object> EMPTY = new RegularImmutableList<>(new Object[0], 0);
   final transient Object[] array;
   private final transient int size;

   RegularImmutableList(Object[] var1, int var2) {
      this.array = var1;
      this.size = var2;
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      System.arraycopy(this.array, 0, var1, var2, this.size);
      return var2 + this.size;
   }

   @Override
   public E get(int var1) {
      Preconditions.checkElementIndex(var1, this.size);
      Object var2 = this.array[var1];
      Objects.requireNonNull(var2);
      return (E)var2;
   }

   @Override
   Object[] internalArray() {
      return this.array;
   }

   @Override
   int internalArrayEnd() {
      return this.size;
   }

   @Override
   int internalArrayStart() {
      return 0;
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public int size() {
      return this.size;
   }
}
