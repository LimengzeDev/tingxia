package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractIterator<T> implements Iterator<T> {
   @CheckForNull
   private T next;
   private AbstractIterator.State state = AbstractIterator.State.NOT_READY;

   protected AbstractIterator() {
   }

   private boolean tryToComputeNext() {
      this.state = AbstractIterator.State.FAILED;
      this.next = this.computeNext();
      if (this.state != AbstractIterator.State.DONE) {
         this.state = AbstractIterator.State.READY;
         return true;
      } else {
         return false;
      }
   }

   @CheckForNull
   protected abstract T computeNext();

   @CheckForNull
   protected final T endOfData() {
      this.state = AbstractIterator.State.DONE;
      return null;
   }

   @Override
   public final boolean hasNext() {
      boolean var2;
      if (this.state != AbstractIterator.State.FAILED) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2);
      int var1 = <unrepresentable>.$SwitchMap$com$google$common$base$AbstractIterator$State[this.state.ordinal()];
      if (var1 != 1) {
         return var1 != 2 ? this.tryToComputeNext() : true;
      } else {
         return false;
      }
   }

   @ParametricNullness
   @Override
   public final T next() {
      if (this.hasNext()) {
         this.state = AbstractIterator.State.NOT_READY;
         Object var1 = NullnessCasts.uncheckedCastNullableTToT(this.next);
         this.next = null;
         return (T)var1;
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public final void remove() {
      throw new UnsupportedOperationException();
   }

   private static enum State {
      DONE,
      FAILED,
      NOT_READY,
      READY;
      private static final AbstractIterator.State[] $VALUES = $values();
   }
}
