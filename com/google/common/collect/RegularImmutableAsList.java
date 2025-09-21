package com.google.common.collect;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class RegularImmutableAsList<E> extends ImmutableAsList<E> {
   private final ImmutableCollection<E> delegate;
   private final ImmutableList<? extends E> delegateList;

   RegularImmutableAsList(ImmutableCollection<E> var1, ImmutableList<? extends E> var2) {
      this.delegate = var1;
      this.delegateList = var2;
   }

   RegularImmutableAsList(ImmutableCollection<E> var1, Object[] var2) {
      this(var1, ImmutableList.asImmutableList(var2));
   }

   RegularImmutableAsList(ImmutableCollection<E> var1, Object[] var2, int var3) {
      this(var1, ImmutableList.asImmutableList(var2, var3));
   }

   @Override
   int copyIntoArray(Object[] var1, int var2) {
      return this.delegateList.copyIntoArray(var1, var2);
   }

   @Override
   ImmutableCollection<E> delegateCollection() {
      return this.delegate;
   }

   ImmutableList<? extends E> delegateList() {
      return this.delegateList;
   }

   @Override
   public E get(int var1) {
      return (E)this.delegateList.get(var1);
   }

   @CheckForNull
   @Override
   Object[] internalArray() {
      return this.delegateList.internalArray();
   }

   @Override
   int internalArrayEnd() {
      return this.delegateList.internalArrayEnd();
   }

   @Override
   int internalArrayStart() {
      return this.delegateList.internalArrayStart();
   }

   @Override
   public UnmodifiableListIterator<E> listIterator(int var1) {
      return (UnmodifiableListIterator<E>)this.delegateList.listIterator(var1);
   }
}
