package com.google.common.collect;

@ElementTypesAreNonnullByDefault
abstract class IndexedImmutableSet<E> extends ImmutableSet<E> {
   @Override
   int copyIntoArray(Object[] var1, int var2) {
      return this.asList().copyIntoArray(var1, var2);
   }

   @Override
   ImmutableList<E> createAsList() {
      return new ImmutableList<E>(this) {
         final IndexedImmutableSet this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public E get(int var1) {
            return (E)this.this$0.get(var1);
         }

         @Override
         boolean isPartialView() {
            return this.this$0.isPartialView();
         }

         @Override
         public int size() {
            return this.this$0.size();
         }
      };
   }

   abstract E get(int var1);

   @Override
   public UnmodifiableIterator<E> iterator() {
      return this.asList().iterator();
   }
}
