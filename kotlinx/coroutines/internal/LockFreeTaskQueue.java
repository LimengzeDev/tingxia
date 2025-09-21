package kotlinx.coroutines.internal

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlinx.atomicfu.AtomicRef

internal open class LockFreeTaskQueue<E>(singleConsumer: Boolean) {
   @JvmStatic
   private AtomicReferenceFieldUpdater _cur$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue.class, Object.class, "_cur");
   @Volatile
   @Volatile
   private Object _cur;

   private final val _cur: AtomicRef<LockFreeTaskQueueCore<Any>>
   public final val isEmpty: Boolean
      public final get() {
         return (_cur$FU.get(this) as LockFreeTaskQueueCore).isEmpty();
      }

   public final val size: Int
      public final get() {
         return (_cur$FU.get(this) as LockFreeTaskQueueCore).getSize();
      }


   init {
      this._cur = new LockFreeTaskQueueCore(8, var1);
   }

   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   public fun addLast(element: Any): Boolean {
      var var3: AtomicReferenceFieldUpdater = _cur$FU;

      while (true) {
         var var4: LockFreeTaskQueueCore = var3.get(this) as LockFreeTaskQueueCore;
         var var2: Int = var4.addLast(var1);
         if (var2 == 0) {
            return true;
         }

         if (var2 != 1) {
            if (var2 == 2) {
               return false;
            }
         } else {
            _cur$FU.compareAndSet(this, var4, var4.next());
         }
      }
   }

   public fun close() {
      var var2: AtomicReferenceFieldUpdater = _cur$FU;

      while (true) {
         var var1: LockFreeTaskQueueCore = var2.get(this) as LockFreeTaskQueueCore;
         if (var1.close()) {
            return;
         }

         _cur$FU.compareAndSet(this, var1, var1.next());
      }
   }

   public fun isClosed(): Boolean {
      return (_cur$FU.get(this) as LockFreeTaskQueueCore).isClosed();
   }

   public fun <R> map(transform: (Any) -> R): List<R> {
      return (_cur$FU.get(this) as LockFreeTaskQueueCore).map(var1);
   }

   public fun removeFirstOrNull(): Any? {
      var var1: AtomicReferenceFieldUpdater = _cur$FU;

      while (true) {
         var var2: LockFreeTaskQueueCore = var1.get(this) as LockFreeTaskQueueCore;
         var var3: Any = var2.removeFirstOrNull();
         if (var3 != LockFreeTaskQueueCore.REMOVE_FROZEN) {
            return (E)var3;
         }

         _cur$FU.compareAndSet(this, var2, var2.next());
      }
   }
}
