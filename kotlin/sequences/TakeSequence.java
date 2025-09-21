package kotlin.sequences

import java.util.NoSuchElementException

internal class TakeSequence<T>(sequence: Sequence<Any>, count: Int) : Sequence<T>, DropTakeSequence<T> {
   private final val count: Int
   private final val sequence: Sequence<Any>

   init {
      this.sequence = var1;
      this.count = var2;
      var var3: Boolean;
      if (var2 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         var var4: StringBuilder = new StringBuilder();
         var4.append("count must be non-negative, but was ");
         var4.append(var2);
         var4.append('.');
         throw new IllegalArgumentException(var4.toString().toString());
      }
   }

   public override fun drop(n: Int): Sequence<Any> {
      var var3: Sequence;
      if (var1 >= this.count) {
         var3 = SequencesKt.emptySequence();
      } else {
         var3 = new SubSequence<>(this.sequence, var1, this.count);
      }

      return var3;
   }

   public override operator fun iterator(): Iterator<Any> {
      return new java.util.Iterator<T>(this) {
         private final java.util.Iterator<T> iterator;
         private int left;

         {
            this.left = TakeSequence.access$getCount$p(var1);
            this.iterator = TakeSequence.access$getSequence$p(var1).iterator();
         }

         public final java.util.Iterator<T> getIterator() {
            return this.iterator;
         }

         public final int getLeft() {
            return this.left;
         }

         @Override
         public boolean hasNext() {
            var var1: Boolean;
            if (this.left > 0 && this.iterator.hasNext()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public T next() {
            if (this.left != 0) {
               this.left--;
               return this.iterator.next();
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
         }

         public final void setLeft(int var1) {
            this.left = var1;
         }
      };
   }

   public override fun take(n: Int): Sequence<Any> {
      var var2: Sequence;
      if (var1 >= this.count) {
         var2 = this;
      } else {
         var2 = new TakeSequence<>(this.sequence, var1);
      }

      return var2;
   }
}
