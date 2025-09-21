package kotlinx.coroutines.internal

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.PropertyReference0Impl
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DebugStringsKt

open class LockFreeLinkedListNode {
   @JvmStatic
   private AtomicReferenceFieldUpdater _next$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");
   @JvmStatic
   private AtomicReferenceFieldUpdater _prev$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");
   @JvmStatic
   private AtomicReferenceFieldUpdater _removedRef$FU = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
   @Volatile
   @Volatile
   private Object _next = this;
   @Volatile
   @Volatile
   private Object _prev = this;
   @Volatile
   @Volatile
   private Object _removedRef;

   private final val _next: AtomicRef<Any>
   private final val _prev: AtomicRef<LockFreeLinkedListNode>
   private final val _removedRef: AtomicRef<Removed?>
   public open val isRemoved: Boolean
      public open get() {
         return this.getNext() is Removed;
      }

   public final val next: Any
      public final get() {
         var var2: AtomicReferenceFieldUpdater = _next$FU;

         while (true) {
            var var1: Any = var2.get(this);
            if (var1 !is OpDescriptor) {
               return var1;
            }

            (var1 as OpDescriptor).perform(this);
         }
      }

   public final val nextNode: LockFreeLinkedListNode
      public final get() {
         return LockFreeLinkedListKt.unwrap(this.getNext());
      }

   public final val prevNode: LockFreeLinkedListNode
      public final get() {
         var var2: LockFreeLinkedListNode = this.correctPrev(null);
         var var1: LockFreeLinkedListNode = var2;
         if (var2 == null) {
            var1 = this.findPrevNonRemoved(_prev$FU.get(this) as LockFreeLinkedListNode);
         }

         return var1;
      }



   private tailrec fun correctPrev(op: OpDescriptor?): LockFreeLinkedListNode? {
      label49:
      while (true) {
         var var4: LockFreeLinkedListNode = _prev$FU.get(this) as LockFreeLinkedListNode;
         var var2: LockFreeLinkedListNode = var4;

         while (true) {
            var var3: LockFreeLinkedListNode = null;

            while (true) {
               var var5: AtomicReferenceFieldUpdater = _next$FU;
               var var6: Any = _next$FU.get(var2);
               if (var6 === this) {
                  if (var4 === var2) {
                     return var2;
                  }

                  if (!_prev$FU.compareAndSet(this, var4, var2)) {
                     continue label49;
                  }

                  return var2;
               }

               if (this.isRemoved()) {
                  return null;
               }

               if (var6 === var1) {
                  return var2;
               }

               if (var6 is OpDescriptor) {
                  (var6 as OpDescriptor).perform(var2);
                  continue label49;
               }

               if (var6 is Removed) {
                  if (var3 != null) {
                     if (!var5.compareAndSet(var3, var2, (var6 as Removed).ref)) {
                        continue label49;
                     }

                     var2 = var3;
                     break;
                  }

                  var2 = _prev$FU.get(var2) as LockFreeLinkedListNode;
               } else {
                  var var7: LockFreeLinkedListNode = var6 as LockFreeLinkedListNode;
                  var3 = var2;
                  var2 = var7;
               }
            }
         }
      }
   }

   private tailrec fun findPrevNonRemoved(current: LockFreeLinkedListNode): LockFreeLinkedListNode {
      while (var1.isRemoved()) {
         var1 = _prev$FU.get(var1) as LockFreeLinkedListNode;
      }

      return var1;
   }

   private fun finishAdd(next: LockFreeLinkedListNode) {
      var var2: AtomicReferenceFieldUpdater = _prev$FU;

      var var3: LockFreeLinkedListNode;
      do {
         var3 = var2.get(var1) as LockFreeLinkedListNode;
         if (this.getNext() != var1) {
            return;
         }
      } while (!_prev$FU.compareAndSet(var1, var3, this));

      if (this.isRemoved()) {
         var1.correctPrev(null);
      }
   }

   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   private fun removed(): Removed {
      var var3: AtomicReferenceFieldUpdater = _removedRef$FU;
      var var2: Removed = _removedRef$FU.get(this) as Removed;
      var var1: Removed = var2;
      if (var2 == null) {
         var1 = new Removed(this);
         var3.lazySet(this, var1);
      }

      return var1;
   }

   public fun addLast(node: LockFreeLinkedListNode) {
      while (!this.getPrevNode().addNext(var1, this)) {
      }
   }

   public inline fun addLastIf(node: LockFreeLinkedListNode, crossinline condition: () -> Boolean): Boolean {
      var var4: LockFreeLinkedListNode.CondAddOp = new LockFreeLinkedListNode.CondAddOp(var1, var2) {
         final Function0<java.lang.Boolean> $condition;

         {
            super(var1);
            this.$condition = var2;
         }

         public Object prepare(LockFreeLinkedListNode var1) {
            var var2: Any;
            if (this.$condition.invoke()) {
               var2 = null;
            } else {
               var2 = LockFreeLinkedListKt.getCONDITION_FALSE();
            }

            return var2;
         }
      };

      var var3: Int;
      do {
         var3 = this.getPrevNode().tryCondAddNext(var1, this, var4);
         if (var3 == 1) {
            return true;
         }
      } while (var3 != 2);

      return false;
   }

   internal fun addNext(node: LockFreeLinkedListNode, next: LockFreeLinkedListNode): Boolean {
      _prev$FU.lazySet(var1, this);
      var var3: AtomicReferenceFieldUpdater = _next$FU;
      _next$FU.lazySet(var1, var2);
      if (!var3.compareAndSet(this, var2, var1)) {
         return false;
      } else {
         var1.finishAdd(var2);
         return true;
      }
   }

   public fun addOneIfEmpty(node: LockFreeLinkedListNode): Boolean {
      _prev$FU.lazySet(var1, this);
      _next$FU.lazySet(var1, this);

      while (this.getNext() == this) {
         if (_next$FU.compareAndSet(this, this, var1)) {
            var1.finishAdd(this);
            return true;
         }
      }

      return false;
   }

   internal inline fun makeCondAddOp(node: LockFreeLinkedListNode, crossinline condition: () -> Boolean): kotlinx.coroutines.internal.LockFreeLinkedListNode.CondAddOp {
      return new LockFreeLinkedListNode.CondAddOp(var1, var2) {
         final Function0<java.lang.Boolean> $condition;

         {
            super(var1);
            this.$condition = var2;
         }

         public Object prepare(LockFreeLinkedListNode var1) {
            var var2: Any;
            if (this.$condition.invoke()) {
               var2 = null;
            } else {
               var2 = LockFreeLinkedListKt.getCONDITION_FALSE();
            }

            return var2;
         }
      };
   }

   protected open fun nextIfRemoved(): LockFreeLinkedListNode? {
      var var2: Removed = (Removed)this.getNext();
      var var1: Boolean = var2 is Removed;
      var var3: LockFreeLinkedListNode = null;
      if (var1) {
         var2 = var2;
      } else {
         var2 = null;
      }

      if (var2 != null) {
         var3 = var2.ref;
      }

      return var3;
   }

   public open fun remove(): Boolean {
      var var1: Boolean;
      if (this.removeOrNext() == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   internal fun removeOrNext(): LockFreeLinkedListNode? {
      var var2: Any;
      do {
         var2 = this.getNext();
         if (var2 is Removed) {
            return (var2 as Removed).ref;
         }

         if (var2 === this) {
            return var2 as LockFreeLinkedListNode;
         }
      } while (!_next$FU.compareAndSet(this, var2, ((LockFreeLinkedListNode)var2).removed()));

      (var2 as LockFreeLinkedListNode).correctPrev(null);
      return null;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append(new PropertyReference0Impl(this) {
         {
            super(var1, DebugStringsKt::class.java, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
         }

         @Override
         public Object get() {
            return DebugStringsKt.getClassSimpleName(this.receiver);
         }
      });
      var1.append('@');
      var1.append(DebugStringsKt.getHexAddress(this));
      return var1.toString();
   }

   internal fun tryCondAddNext(
      node: LockFreeLinkedListNode,
      next: LockFreeLinkedListNode,
      condAdd: kotlinx.coroutines.internal.LockFreeLinkedListNode.CondAddOp
   ): Int {
      _prev$FU.lazySet(var1, this);
      var var5: AtomicReferenceFieldUpdater = _next$FU;
      _next$FU.lazySet(var1, var2);
      var3.oldNext = var2;
      if (!var5.compareAndSet(this, var2, var3)) {
         return 0;
      } else {
         var var4: Byte;
         if (var3.perform(this) == null) {
            var4 = 1;
         } else {
            var4 = 2;
         }

         return var4;
      }
   }

   internal fun validateNode(prev: LockFreeLinkedListNode, next: LockFreeLinkedListNode) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var3: Boolean;
         if (var1 === _prev$FU.get(this)) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var6: Boolean;
         if (var2 === _next$FU.get(this)) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (!var6) {
            throw new AssertionError();
         }
      }
   }

   internal abstract class CondAddOp : AtomicOp<LockFreeLinkedListNode> {
      public final val newNode: LockFreeLinkedListNode
      public final var oldNext: LockFreeLinkedListNode?
         private set

      open fun CondAddOp(var1: LockFreeLinkedListNode) {
         this.newNode = var1;
      }

      public open fun complete(affected: LockFreeLinkedListNode, failure: Any?) {
         var var3: Boolean;
         if (var2 == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var2 = this.newNode;
         } else {
            var2 = this.oldNext;
         }

         if (var2 != null && LockFreeLinkedListNode.access$get_next$FU$p().compareAndSet(var1, this, var2) && var3) {
            var1 = this.newNode;
            var2 = this.oldNext;
            LockFreeLinkedListNode.access$finishAdd(var1, var2);
         }
      }
   }
}
