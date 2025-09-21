package kotlinx.coroutines.internal

import java.util.ArrayList
import java.util.concurrent.atomic.AtomicLongFieldUpdater
import java.util.concurrent.atomic.AtomicReferenceArray
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlinx.atomicfu.AtomicArray
import kotlinx.atomicfu.AtomicLong
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.DebugKt

internal class LockFreeTaskQueueCore<E>(capacity: Int, singleConsumer: Boolean) {
   @JvmStatic
   public int ADD_CLOSED = 2;
   @JvmStatic
   public int ADD_FROZEN = 1;
   @JvmStatic
   public int ADD_SUCCESS = 0;
   @JvmStatic
   public int CAPACITY_BITS = 30;
   @JvmStatic
   public long CLOSED_MASK = 2305843009213693952L;
   @JvmStatic
   public int CLOSED_SHIFT = 61;
   @JvmStatic
   public LockFreeTaskQueueCore.Companion Companion = new LockFreeTaskQueueCore.Companion(null);
   @JvmStatic
   public long FROZEN_MASK = 1152921504606846976L;
   @JvmStatic
   public int FROZEN_SHIFT = 60;
   @JvmStatic
   public long HEAD_MASK = 1073741823L;
   @JvmStatic
   public int HEAD_SHIFT = 0;
   @JvmStatic
   public int INITIAL_CAPACITY = 8;
   @JvmStatic
   public int MAX_CAPACITY_MASK = 1073741823;
   @JvmStatic
   public int MIN_ADD_SPIN_CAPACITY = 1024;
   @JvmStatic
   public Symbol REMOVE_FROZEN = new Symbol("REMOVE_FROZEN");
   @JvmStatic
   public long TAIL_MASK = 1152921503533105152L;
   @JvmStatic
   public int TAIL_SHIFT = 30;
   @JvmStatic
   private AtomicReferenceFieldUpdater _next$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, Object.class, "_next");
   @JvmStatic
   private AtomicLongFieldUpdater _state$FU = AtomicLongFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, "_state");
   @Volatile
   @Volatile
   private Object _next;
   @Volatile
   @Volatile
   private long _state;
   private AtomicReferenceArray array;

   private final val _next: AtomicRef<LockFreeTaskQueueCore<Any>?>
   private final val _state: AtomicLong
   private final val array: AtomicArray<Any?>
   private final val capacity: Int
   public final val isEmpty: Boolean
      public final get() {
         var var2: Long = _state$FU.get(this);
         var var1: Boolean = false;
         if ((int)((1073741823L and var2) shr 0) == (int)((var2 and 1152921503533105152L) shr 30)) {
            var1 = true;
         }

         return var1;
      }

   private final val mask: Int
   private final val singleConsumer: Boolean
   public final val size: Int
      public final get() {
         var var2: Long = _state$FU.get(this);
         return 1073741823 and (int)((var2 and 1152921503533105152L) shr 30) - (int)((1073741823L and var2) shr 0);
      }


   init {
      this.capacity = var1;
      this.singleConsumer = var2;
      var var5: Int = var1 - 1;
      this.mask = var1 - 1;
      this.array = new AtomicReferenceArray(var1);
      var var3: Boolean;
      if (var5 <= 1073741823) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         var3 = false;
         if ((var1 and var5) == 0) {
            var3 = true;
         }

         if (!var3) {
            throw new IllegalStateException("Check failed.".toString());
         }
      } else {
         throw new IllegalStateException("Check failed.".toString());
      }
   }

   private fun allocateNextCopy(state: Long): LockFreeTaskQueueCore<Any> {
      var var8: LockFreeTaskQueueCore = new LockFreeTaskQueueCore(this.capacity * 2, this.singleConsumer);
      var var3: Int = (int)((1073741823L and var1) shr 0);
      var var4: Int = (int)((1152921503533105152L and var1) shr 30);

      while (true) {
         if ((var3 and this.mask) == (var4 and this.mask)) {
            _state$FU.set(var8, Companion.wo(var1, 1152921504606846976L));
            return var8;
         }

         var var7: Any = this.array.get(this.mask and var3);
         var var6: Any = var7;
         if (var7 == null) {
            var6 = new LockFreeTaskQueueCore.Placeholder(var3);
         }

         var8.array.set(var8.mask and var3, var6);
         var3++;
      }
   }

   private fun allocateOrGetNextCopy(state: Long): LockFreeTaskQueueCore<Any> {
      var var4: AtomicReferenceFieldUpdater = _next$FU;

      while (true) {
         var var3: LockFreeTaskQueueCore = var4.get(this) as LockFreeTaskQueueCore;
         if (var3 != null) {
            return var3;
         }

         _next$FU.compareAndSet(this, null, this.allocateNextCopy(var1));
      }
   }

   private fun fillPlaceholder(index: Int, element: Any): LockFreeTaskQueueCore<Any>? {
      var var3: Any = this.array.get(this.mask and var1);
      if (var3 is LockFreeTaskQueueCore.Placeholder && (var3 as LockFreeTaskQueueCore.Placeholder).index == var1) {
         this.array.set(var1 and this.mask, var2);
         return this;
      } else {
         return null;
      }
   }

   fun `loop$atomicfu`(var1: AtomicLongFieldUpdater, var2: (java.lang.Long?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   private fun markFrozen(): Long {
      var var5: AtomicLongFieldUpdater = _state$FU;

      var var1: Long;
      do {
         var1 = var5.get(this);
         if ((var1 and 1152921504606846976L) != 0L) {
            return var1;
         }
      } while (!var5.compareAndSet(this, var1, var1 | 1152921504606846976L));

      return var1 or 1152921504606846976L;
   }

   private fun removeSlowPath(oldHead: Int, newHead: Int): LockFreeTaskQueueCore<Any>? {
      var var8: AtomicLongFieldUpdater = _state$FU;

      var var4: Int;
      var var5: Long;
      var var7: LockFreeTaskQueueCore.Companion;
      do {
         var5 = var8.get(this);
         var7 = Companion;
         var var3: Boolean = false;
         var4 = (int)((1073741823L and var5) shr 0);
         if (DebugKt.getASSERTIONS_ENABLED()) {
            if (var4 == var1) {
               var3 = true;
            }

            if (!var3) {
               throw new AssertionError();
            }
         }

         if ((1152921504606846976L and var5) != 0L) {
            return this.next();
         }
      } while (!_state$FU.compareAndSet(this, var5, var7.updateHead(var5, var2)));

      this.array.set(this.mask and var4, null);
      return null;
   }

   fun `update$atomicfu`(var1: AtomicLongFieldUpdater, var2: (java.lang.Long?) -> java.lang.Long, var3: Any) {
      var var4: Long;
      do {
         var4 = var1.get(var3);
      } while (!var1.compareAndSet(var3, var4, ((java.lang.Number)var2.invoke(var4)).longValue()));
   }

   fun `updateAndGet$atomicfu`(var1: AtomicLongFieldUpdater, var2: (java.lang.Long?) -> java.lang.Long, var3: Any): Long {
      var var4: Long;
      var var6: java.lang.Number;
      do {
         var4 = var1.get(var3);
         var6 = var2.invoke(var4) as java.lang.Number;
      } while (!var1.compareAndSet(var3, var4, var6.longValue()));

      return var6.longValue();
   }

   public fun addLast(element: Any): Int {
      var var7: AtomicLongFieldUpdater = _state$FU;

      while (true) {
         var var5: Long = var7.get(this);
         if ((3458764513820540928L and var5) != 0L) {
            return Companion.addFailReason(var5);
         }

         var var2: Int = (int)((1073741823L and var5) shr 0);
         var var3: Int = (int)((1152921503533105152L and var5) shr 30);
         var var4: Int = this.mask;
         if ((var3 + 2 and this.mask) == (var2 and this.mask)) {
            return 1;
         }

         if (!this.singleConsumer && this.array.get(var3 and this.mask) != null) {
            if (this.capacity < 1024 || (var3 - var2 and 1073741823) > this.capacity shr 1) {
               return 1;
            }
         } else if (_state$FU.compareAndSet(this, var5, Companion.updateTail(var5, var3 + 1 and 1073741823))) {
            this.array.set(var3 and var4, var1);
            var var10: LockFreeTaskQueueCore = this;

            while ((_state$FU.get(var10) & 1152921504606846976L) != 0L) {
               var var11: LockFreeTaskQueueCore = var10.next().fillPlaceholder(var3, var1);
               var10 = var11;
               if (var11 == null) {
                  break;
               }
            }

            return 0;
         }
      }
   }

   public fun close(): Boolean {
      var var3: AtomicLongFieldUpdater = _state$FU;

      var var1: Long;
      do {
         var1 = var3.get(this);
         if ((var1 and 2305843009213693952L) != 0L) {
            return true;
         }

         if ((1152921504606846976L and var1) != 0L) {
            return false;
         }
      } while (!var3.compareAndSet(this, var1, var1 | 2305843009213693952L));

      return true;
   }

   public fun isClosed(): Boolean {
      var var1: Boolean;
      if ((_state$FU.get(this) and 2305843009213693952L) != 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public fun <R> map(transform: (Any) -> R): List<R> {
      var var8: ArrayList = new ArrayList(this.capacity);
      var var5: Long = _state$FU.get(this);
      var var2: Int = (int)((1073741823L and var5) shr 0);
      var var3: Int = (int)((var5 and 1152921503533105152L) shr 30);

      while (true) {
         if ((var2 and this.mask) == (var3 and this.mask)) {
            return var8;
         }

         var var7: Any = this.array.get(this.mask and var2);
         if (var7 != null && var7 !is LockFreeTaskQueueCore.Placeholder) {
            var8.add(var1.invoke(var7));
         }

         var2++;
      }
   }

   public fun next(): LockFreeTaskQueueCore<Any> {
      return this.allocateOrGetNextCopy(this.markFrozen());
   }

   public fun removeFirstOrNull(): Any? {
      var var7: AtomicLongFieldUpdater = _state$FU;

      while (true) {
         var var4: Long = var7.get(this);
         if ((1152921504606846976L and var4) != 0L) {
            return REMOVE_FROZEN;
         }

         var var6: LockFreeTaskQueueCore.Companion = Companion;
         var var1: Int = (int)((1073741823L and var4) shr 0);
         if (((int)((1152921503533105152L and var4) shr 30) and this.mask) == ((int)((1073741823L and var4) shr 0) and this.mask)) {
            return null;
         }

         var var8: Any = this.array.get(this.mask and var1);
         if (var8 == null) {
            if (this.singleConsumer) {
               return null;
            }
         } else {
            if (var8 is LockFreeTaskQueueCore.Placeholder) {
               return null;
            }

            var var9: Int = var1 + 1 and 1073741823;
            if (_state$FU.compareAndSet(this, var4, var6.updateHead(var4, var1 + 1 and 1073741823))) {
               this.array.set(this.mask and var1, null);
               return var8;
            }

            if (this.singleConsumer) {
               var var10: LockFreeTaskQueueCore = this;

               do {
                  var11 = var10.removeSlowPath(var1, var9);
                  var10 = var11;
               } while (var11 != null);

               return var8;
            }
         }
      }
   }

   internal companion object Companion private constructor() {
      public const val ADD_CLOSED: Int
      public const val ADD_FROZEN: Int
      public const val ADD_SUCCESS: Int
      public const val CAPACITY_BITS: Int
      public const val CLOSED_MASK: Long
      public const val CLOSED_SHIFT: Int
      public const val FROZEN_MASK: Long
      public const val FROZEN_SHIFT: Int
      public const val HEAD_MASK: Long
      public const val HEAD_SHIFT: Int
      public const val INITIAL_CAPACITY: Int
      public const val MAX_CAPACITY_MASK: Int
      public const val MIN_ADD_SPIN_CAPACITY: Int
      public final val REMOVE_FROZEN: Symbol
      public const val TAIL_MASK: Long
      public const val TAIL_SHIFT: Int


      public fun Long.addFailReason(): Int {
         var var3: Byte;
         if ((var1 and 2305843009213693952L) != 0L) {
            var3 = 2;
         } else {
            var3 = 1;
         }

         return var3;
      }

      public fun Long.updateHead(newHead: Int): Long {
         return this.wo(var1, 1073741823L) or (long)var3 shl 0;
      }

      public fun Long.updateTail(newTail: Int): Long {
         return this.wo(var1, 1152921503533105152L) or (long)var3 shl 30;
      }

      public inline fun <T> Long.withState(block: (Int, Int) -> T): T {
         return (T)var3.invoke((int)((1073741823L and var1) shr 0), (int)((var1 and 1152921503533105152L) shr 30));
      }

      public infix fun Long.wo(other: Long): Long {
         return var1 and var3.inv();
      }
   }

   internal class Placeholder(index: Int) {
      public final val index: Int

      init {
         this.index = var1;
      }
   }
}
