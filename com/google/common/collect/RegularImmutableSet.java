package com.google.common.collect;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class RegularImmutableSet<E> extends ImmutableSet<E> {
   static final RegularImmutableSet<Object> EMPTY;
   private static final Object[] EMPTY_ARRAY;
   final transient Object[] elements;
   private final transient int hashCode;
   private final transient int mask;
   private final transient int size;
   final transient Object[] table;

   static {
      Object[] var0 = new Object[0];
      EMPTY_ARRAY = var0;
      EMPTY = new RegularImmutableSet<>(var0, 0, var0, 0, 0);
   }

   RegularImmutableSet(Object[] var1, int var2, Object[] var3, int var4, int var5) {
      this.elements = var1;
      this.hashCode = var2;
      this.table = var3;
      this.mask = var4;
      this.size = var5;
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      Object[] var4 = this.table;
      if (var1 != null && var4.length != 0) {
         int var5 = Hashing.smearedHash(var1);

         while (true) {
            var5 &= this.mask;
            Object var3 = var4[var5];
            if (var3 == null) {
               return false;
            }

            if (var3.equals(var1)) {
               return true;
            }

            var5++;
         }
      } else {
         return false;
      }
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      System.arraycopy(this.elements, 0, var1, var2, this.size);
      return var2 + this.size;
   }

   @Override
   ImmutableList<E> createAsList() {
      return ImmutableList.asImmutableList(this.elements, this.size);
   }

   @Override
   public int hashCode() {
      return this.hashCode;
   }

   @Override
   Object[] internalArray() {
      return this.elements;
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
   boolean isHashCodeFast() {
      return true;
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public UnmodifiableIterator<E> iterator() {
      return this.asList().iterator();
   }

   @Override
   public int size() {
      return this.size;
   }
}
