package kotlinx.coroutines.internal

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import kotlin.coroutines.CoroutineContext
import kotlinx.atomicfu.AtomicInt
import kotlinx.coroutines.NotCompleted

internal abstract class Segment<S extends Segment<S>> : ConcurrentLinkedListNode<S>, NotCompleted {
   @JvmStatic
   private AtomicIntegerFieldUpdater cleanedAndPointers$FU = AtomicIntegerFieldUpdater.newUpdater(Segment.class, "cleanedAndPointers");
   @Volatile
   @Volatile
   private int cleanedAndPointers;

   private final val cleanedAndPointers: AtomicInt
   public final val id: Long
   public open val isRemoved: Boolean
      public open get() {
         var var1: Boolean;
         if (cleanedAndPointers$FU.get(this) == this.getNumberOfSlots() && !this.isTail()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public abstract val numberOfSlots: Int

   open fun Segment(var1: Long, var3: S, var4: Int) {
      super((S)var3);
      this.id = var1;
      this.cleanedAndPointers = var4 shl 16;
   }

   internal fun decPointers(): Boolean {
      var var1: Boolean;
      if (cleanedAndPointers$FU.addAndGet(this, -65536) == this.getNumberOfSlots() && !this.isTail()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public abstract fun onCancellation(index: Int, cause: Throwable?, context: CoroutineContext) {
   }

   public fun onSlotCleaned() {
      if (cleanedAndPointers$FU.incrementAndGet(this) == this.getNumberOfSlots()) {
         this.remove();
      }
   }

   internal fun tryIncPointers(): Boolean {
      var var4: AtomicIntegerFieldUpdater = cleanedAndPointers$FU;

      var var3: Boolean;
      while (true) {
         var var2: Int = var4.get(this);
         var var1: Int = this.getNumberOfSlots();
         var3 = false;
         var var5: Boolean;
         if (var2 == var1 && !this.isTail()) {
            var5 = false;
         } else {
            var5 = true;
         }

         if (!var5) {
            break;
         }

         if (var4.compareAndSet(this, var2, 65536 + var2)) {
            var3 = true;
            break;
         }
      }

      return var3;
   }
}
