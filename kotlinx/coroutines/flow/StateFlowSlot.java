package kotlinx.coroutines.flow

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.flow.internal.AbstractSharedFlowKt
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot

private class StateFlowSlot : AbstractSharedFlowSlot<StateFlowImpl<?>> {
   @JvmStatic
   private AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(StateFlowSlot.class, Object.class, "_state");
   @Volatile
   @Volatile
   private Object _state;

   private final val _state: AtomicRef<Any?>


   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   public open fun allocateLocked(flow: StateFlowImpl<*>): Boolean {
      var var2: AtomicReferenceFieldUpdater = _state$FU;
      if (_state$FU.get(this) != null) {
         return false;
      } else {
         var2.set(this, StateFlowKt.access$getNONE$p());
         return true;
      }
   }

   public suspend fun awaitPending() {
      var var3: Continuation = IntrinsicsKt.intercepted(var1);
      var var2: Boolean = true;
      var var6: CancellableContinuationImpl = new CancellableContinuationImpl(var3, 1);
      var6.initCancellability();
      var var4: CancellableContinuation = var6;
      if (DebugKt.getASSERTIONS_ENABLED() && !(access$get_state$FU$p().get(this) is CancellableContinuationImpl xor true)) {
         throw new AssertionError();
      } else {
         if (!access$get_state$FU$p().compareAndSet(this, StateFlowKt.access$getNONE$p(), var4)) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               if (access$get_state$FU$p().get(this) != StateFlowKt.access$getPENDING$p()) {
                  var2 = false;
               }

               if (!var2) {
                  throw new AssertionError();
               }
            }

            var var8: Continuation = var4;
            var var5: Result.Companion = Result.Companion;
            var8.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }

         var3 = (Continuation)var6.getResult();
         if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var1);
         }

         return if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var3 else Unit.INSTANCE;
      }
   }

   public open fun freeLocked(flow: StateFlowImpl<*>): Array<Continuation<Unit>?> {
      _state$FU.set(this, null);
      return AbstractSharedFlowKt.EMPTY_RESUMES;
   }

   public fun makePending() {
      var var2: AtomicReferenceFieldUpdater = _state$FU;

      while (true) {
         var var1: Continuation = (Continuation)var2.get(this);
         if (var1 == null) {
            return;
         }

         if (var1 === StateFlowKt.access$getPENDING$p()) {
            return;
         }

         if (var1 === StateFlowKt.access$getNONE$p()) {
            if (_state$FU.compareAndSet(this, var1, StateFlowKt.access$getPENDING$p())) {
               return;
            }
         } else if (_state$FU.compareAndSet(this, var1, StateFlowKt.access$getNONE$p())) {
            var1 = var1 as CancellableContinuationImpl;
            var var4: Result.Companion = Result.Companion;
            var1.resumeWith(Result.constructor-impl(Unit.INSTANCE));
            return;
         }
      }
   }

   public fun takePending(): Boolean {
      var var3: Any = _state$FU.getAndSet(this, StateFlowKt.access$getNONE$p());
      var var2: Boolean = DebugKt.getASSERTIONS_ENABLED();
      var var1: Boolean = true;
      if (var2 && !(var3 is CancellableContinuationImpl xor true)) {
         throw new AssertionError();
      } else {
         if (var3 != StateFlowKt.access$getPENDING$p()) {
            var1 = false;
         }

         return var1;
      }
   }
}
