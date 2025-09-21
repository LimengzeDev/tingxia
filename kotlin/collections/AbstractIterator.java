package kotlin.collections

import java.util.NoSuchElementException
import kotlin.jvm.internal.markers.KMappedMarker

abstract class AbstractIterator<T> : java.util.Iterator<T>, KMappedMarker {
   private final var nextValue: Any?
   private final var state: State = State.NotReady

   private fun tryToComputeNext(): Boolean {
      this.state = State.Failed;
      this.computeNext();
      var var1: Boolean;
      if (this.state === State.Ready) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected abstract fun computeNext() {
   }

   protected fun done() {
      this.state = State.Done;
   }

   public override operator fun hasNext(): Boolean {
      var var2: Boolean = false;
      var var1: Boolean;
      if (this.state != State.Failed) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      if (var1) {
         var1 = AbstractIterator.WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               var2 = this.tryToComputeNext();
            } else {
               var2 = true;
            }
         }

         return var2;
      } else {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   public override operator fun next(): Any {
      if (this.hasNext()) {
         this.state = State.NotReady;
         return this.nextValue;
      } else {
         throw new NoSuchElementException();
      }
   }

   override fun remove() {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   protected fun setNext(value: Any) {
      this.nextValue = (T)var1;
      this.state = State.Ready;
   }
}
