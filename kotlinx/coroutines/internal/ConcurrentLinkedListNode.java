package kotlinx.coroutines.internal

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.DebugKt

internal abstract class ConcurrentLinkedListNode<N extends ConcurrentLinkedListNode<N>> {
   @JvmStatic
   private AtomicReferenceFieldUpdater _next$FU = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_next");
   @JvmStatic
   private AtomicReferenceFieldUpdater _prev$FU = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_prev");
   @Volatile
   @Volatile
   private Object _next;
   @Volatile
   @Volatile
   private Object _prev;

   private final val _next: AtomicRef<Any?>
   private final val _prev: AtomicRef<Any?>
   private final val aliveSegmentLeft: Any?
      private final get() {
         var var1: ConcurrentLinkedListNode = this.getPrev();

         while (var1 != null && var1.isRemoved()) {
            var1 = _prev$FU.get(var1) as ConcurrentLinkedListNode;
         }

         return (N)var1;
      }

   private final val aliveSegmentRight: Any
      private final get() {
         if (DebugKt.getASSERTIONS_ENABLED() && !(this.isTail() xor true)) {
            throw new AssertionError();
         } else {
            var var1: ConcurrentLinkedListNode = this.getNext();

            while (var1.isRemoved()) {
               var var2: ConcurrentLinkedListNode = var1.getNext();
               if (var2 == null) {
                  return (N)var1;
               }

               var1 = var2;
            }

            return (N)var1;
         }
      }

   public abstract val isRemoved: Boolean
   public final val isTail: Boolean
      public final get() {
         var var1: Boolean;
         if (this.getNext() == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public final val next: Any?
      public final get() {
         var var1: Any = access$getNextOrClosed(this);
         return (N)(if (var1 === ConcurrentLinkedListKt.access$getCLOSED$p()) null else var1);
      }

   private final val nextOrClosed: Any?
      private final get() {
         return _next$FU.get(this);
      }

   public final val prev: Any?
      public final get() {
         return (N)_prev$FU.get(this);
      }


   open fun ConcurrentLinkedListNode(var1: N) {
      this._prev = var1;
   }

   fun `update$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Any, var3: Any) {
      var var4: Any;
      do {
         var4 = var1.get(var3);
      } while (!var1.compareAndSet(var3, var4, var2.invoke(var4)));
   }

   public fun cleanPrev() {
      _prev$FU.lazySet(this, null);
   }

   public fun markAsClosed(): Boolean {
      return _next$FU.compareAndSet(this, null, ConcurrentLinkedListKt.access$getCLOSED$p());
   }

   public inline fun nextOrIfClosed(onClosedAction: () -> Nothing): Any? {
      var var2: Any = access$getNextOrClosed(this);
      if (var2 != ConcurrentLinkedListKt.access$getCLOSED$p()) {
         return (N)var2;
      } else {
         var1.invoke();
         throw new KotlinNothingValueException();
      }
   }

   public fun remove() {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var1: Boolean;
         if (!this.isRemoved() && !this.isTail()) {
            var1 = false;
         } else {
            var1 = true;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }

      if (!this.isTail()) {
         var var3: ConcurrentLinkedListNode;
         var var4: ConcurrentLinkedListNode;
         do {
            var3 = this.getAliveSegmentLeft();
            var4 = this.getAliveSegmentRight();
            var var6: AtomicReferenceFieldUpdater = _prev$FU;

            var var2: ConcurrentLinkedListNode;
            var var5: Any;
            do {
               var5 = var6.get(var4);
               if (var5 as ConcurrentLinkedListNode == null) {
                  var2 = null;
               } else {
                  var2 = var3;
               }
            } while (!var6.compareAndSet(var4, var5, var2));

            if (var3 != null) {
               _next$FU.set(var3, var4);
            }
         } while (var4.isRemoved() && !var4.isTail() || var3 != null && var3.isRemoved());
      }
   }

   public fun trySetNext(value: Any): Boolean {
      return _next$FU.compareAndSet(this, null, var1);
   }
}
