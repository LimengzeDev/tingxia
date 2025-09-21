package kotlin.sequences

import java.util.NoSuchElementException

internal class FlatteningSequence<T, R, E>(sequence: Sequence<Any>, transformer: (Any) -> Any, iterator: (Any) -> Iterator<Any>) : Sequence<E> {
   private final val iterator: (Any) -> Iterator<Any>
   private final val sequence: Sequence<Any>
   private final val transformer: (Any) -> Any

   init {
      this.sequence = var1;
      this.transformer = var2;
      this.iterator = var3;
   }

   public override operator fun iterator(): Iterator<Any> {
      return new java.util.Iterator<E>(this) {
         private java.util.Iterator<? extends E> itemIterator;
         private final java.util.Iterator<T> iterator;
         final FlatteningSequence<T, R, E> this$0;

         {
            this.this$0 = var1;
            this.iterator = FlatteningSequence.access$getSequence$p(var1).iterator();
         }

         private final boolean ensureItemIterator() {
            var var1: Boolean;
            if (this.itemIterator != null && !this.itemIterator.hasNext()) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (var1) {
               this.itemIterator = null;
            }

            while (this.itemIterator == null) {
               if (!this.iterator.hasNext()) {
                  return false;
               }

               var var4: java.util.Iterator = FlatteningSequence.access$getIterator$p(this.this$0)
                  .invoke(FlatteningSequence.access$getTransformer$p(this.this$0).invoke(this.iterator.next())) as java.util.Iterator;
               if (var4.hasNext()) {
                  this.itemIterator = var4;
                  break;
               }
            }

            return true;
         }

         public final java.util.Iterator<E> getItemIterator() {
            return (java.util.Iterator<E>)this.itemIterator;
         }

         public final java.util.Iterator<T> getIterator() {
            return this.iterator;
         }

         @Override
         public boolean hasNext() {
            return this.ensureItemIterator();
         }

         @Override
         public E next() {
            if (this.ensureItemIterator()) {
               var var1: java.util.Iterator = this.itemIterator;
               return (E)var1.next();
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
         }

         public final void setItemIterator(java.util.Iterator<? extends E> var1) {
            this.itemIterator = var1;
         }
      };
   }
}
