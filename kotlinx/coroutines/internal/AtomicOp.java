package kotlinx.coroutines.internal

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.DebugKt

abstract class AtomicOp<T> : OpDescriptor {
   @JvmStatic
   private AtomicReferenceFieldUpdater _consensus$FU = AtomicReferenceFieldUpdater.newUpdater(AtomicOp.class, Object.class, "_consensus");
   @Volatile
   @Volatile
   private Object _consensus = AtomicKt.NO_DECISION;

   private final val _consensus: AtomicRef<Any?>
   public open val atomicOp: AtomicOp<*>
      public open get() {
         return this;
      }


   private fun decide(decision: Any?): Any? {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var2: Boolean;
         if (var1 != AtomicKt.NO_DECISION) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      var var4: AtomicReferenceFieldUpdater = _consensus$FU;
      var var3: Any = _consensus$FU.get(this);
      if (var3 != AtomicKt.NO_DECISION) {
         return var3;
      } else {
         return if (var4.compareAndSet(this, AtomicKt.NO_DECISION, var1)) var1 else var4.get(this);
      }
   }

   public abstract fun complete(affected: Any, failure: Any?) {
   }

   public override fun perform(affected: Any?): Any? {
      var var3: Any = _consensus$FU.get(this);
      var var2: Any = var3;
      if (var3 === AtomicKt.NO_DECISION) {
         var2 = this.decide(this.prepare((T)var1));
      }

      this.complete((T)var1, var2);
      return var2;
   }

   public abstract fun prepare(affected: Any): Any? {
   }
}
