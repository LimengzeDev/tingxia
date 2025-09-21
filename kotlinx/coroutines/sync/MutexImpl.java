package kotlinx.coroutines.sync

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.TypeIntrinsics
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.CancellableContinuationKt
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DebugStringsKt
import kotlinx.coroutines.DisposableHandle
import kotlinx.coroutines.Waiter
import kotlinx.coroutines.internal.Segment
import kotlinx.coroutines.internal.Symbol
import kotlinx.coroutines.selects.SelectClause2
import kotlinx.coroutines.selects.SelectClause2Impl
import kotlinx.coroutines.selects.SelectInstance
import kotlinx.coroutines.selects.SelectInstanceInternal

internal open class MutexImpl(locked: Boolean) : SemaphoreImpl(1, var1), Mutex {
   @JvmStatic
   private AtomicReferenceFieldUpdater owner$FU = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "owner");
   @Volatile
   @Volatile
   private Object owner;

   public open val isLocked: Boolean
      public open get() {
         var var1: Boolean;
         if (this.getAvailablePermits() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val onLock: SelectClause2<Any?, Mutex>
      public open get() {
         var var1: <unrepresentable> = <unrepresentable>.INSTANCE;
         var var3: Function3 = TypeIntrinsics.beforeCheckcastToFunctionOfArity(var1, 3) as Function3;
         var var2: <unrepresentable> = <unrepresentable>.INSTANCE;
         return new SelectClause2Impl<>(
            this,
            var3,
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 3) as Function3<Object, Object, Object, ? extends Object>,
            this.onSelectCancellationUnlockConstructor
         );
      }

   private final val onSelectCancellationUnlockConstructor: (SelectInstance<*>, Any?, Any?) -> (Throwable) -> Unit
   private final val owner: AtomicRef<Any?>

   init {
      var var2: Symbol;
      if (var1 != 0) {
         var2 = null;
      } else {
         var2 = MutexKt.access$getNO_OWNER$p();
      }

      this.owner = var2;
      this.onSelectCancellationUnlockConstructor = (
         new Function3<SelectInstance<?>, Object, Object, Function1<? super java.lang.Throwable, ? extends Unit>>(this) {
            final MutexImpl this$0;

            {
               super(3);
               this.this$0 = var1;
            }

            public final Function1<java.lang.Throwable, Unit> invoke(SelectInstance<?> var1, Object var2, Object var3) {
               return (new Function1<java.lang.Throwable, Unit>(this.this$0, var2) {
                  final Object $owner;
                  final MutexImpl this$0;

                  {
                     super(1);
                     this.this$0 = var1;
                     this.$owner = var2;
                  }

                  public final void invoke(java.lang.Throwable var1) {
                     this.this$0.unlock(this.$owner);
                  }
               }) as Function1<java.lang.Throwable, Unit>;
            }
         }
      ) as Function3<SelectInstance<?>, Object, Object, Function1<java.lang.Throwable, Unit>>;
   }

   private fun holdsLockImpl(owner: Any?): Int {
      while (this.isLocked()) {
         var var3: Any = owner$FU.get(this);
         if (var3 != MutexKt.access$getNO_OWNER$p()) {
            var var2: Byte;
            if (var3 === var1) {
               var2 = 1;
            } else {
               var2 = 2;
            }

            return var2;
         }
      }

      return 0;
   }

   private suspend fun lockSuspend(owner: Any?) {
      label21: {
         var var3: CancellableContinuationImpl = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var2));

         try {
            ;
         } catch (java.lang.Throwable var5) {
            var3.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
         }

         var1 = var3.getResult();
         if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var2);
         }

         return if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var1 else Unit.INSTANCE;
      }
   }

   private fun tryLockImpl(owner: Any?): Int {
      while (true) {
         var var3: Boolean = this.tryAcquire();
         var var2: Int = 1;
         if (var3) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               if (owner$FU.get(this) != MutexKt.access$getNO_OWNER$p()) {
                  var2 = 0;
               }

               if (!var2) {
                  throw new AssertionError();
               }
            }

            owner$FU.set(this, var1);
            return 0;
         }

         if (var1 == null) {
            return 1;
         }

         var2 = this.holdsLockImpl(var1);
         if (var2 != 1) {
            if (var2 != 2) {
               continue;
            }

            return 1;
         }

         return 2;
      }
   }

   public override fun holdsLock(owner: Any): Boolean {
      var var2: Int = this.holdsLockImpl(var1);
      var var3: Boolean = true;
      if (var2 != 1) {
         var3 = false;
      }

      return var3;
   }

   public override suspend fun lock(owner: Any?) {
      return lock$suspendImpl(this, var1, var2);
   }

   protected open fun onLockProcessResult(owner: Any?, result: Any?): Any? {
      if (!(var2 == MutexKt.access$getON_LOCK_ALREADY_LOCKED_BY_OWNER$p())) {
         return this;
      } else {
         var2 = new StringBuilder();
         var2.append("This mutex is already locked by the specified owner: ");
         var2.append(var1);
         throw new IllegalStateException(var2.toString().toString());
      }
   }

   protected open fun onLockRegFunction(select: SelectInstance<*>, owner: Any?) {
      if (var2 != null && this.holdsLock(var2)) {
         var1.selectInRegistrationPhase(MutexKt.access$getON_LOCK_ALREADY_LOCKED_BY_OWNER$p());
      } else {
         this.onAcquireRegFunction(new MutexImpl.SelectInstanceWithOwner(this, var1 as SelectInstanceInternal, var2), var2);
      }
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("Mutex@");
      var1.append(DebugStringsKt.getHexAddress(this));
      var1.append("[isLocked=");
      var1.append(this.isLocked());
      var1.append(",owner=");
      var1.append(owner$FU.get(this));
      var1.append(']');
      return var1.toString();
   }

   public override fun tryLock(owner: Any?): Boolean {
      var var2: Int = this.tryLockImpl(var1);
      var var3: Boolean = true;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               throw new IllegalStateException("unexpected".toString());
            }

            var var4: StringBuilder = new StringBuilder();
            var4.append("This mutex is already locked by the specified owner: ");
            var4.append(var1);
            throw new IllegalStateException(var4.toString().toString());
         }

         var3 = false;
      }

      return var3;
   }

   public override fun unlock(owner: Any?) {
      while (this.isLocked()) {
         var var4: AtomicReferenceFieldUpdater = owner$FU;
         var var3: Any = owner$FU.get(this);
         if (var3 != MutexKt.access$getNO_OWNER$p()) {
            var var2: Boolean;
            if (var3 != var1 && var1 != null) {
               var2 = false;
            } else {
               var2 = true;
            }

            if (var2) {
               if (!var4.compareAndSet(this, var3, MutexKt.access$getNO_OWNER$p())) {
                  continue;
               }

               this.release();
               return;
            }

            var var5: StringBuilder = new StringBuilder();
            var5.append("This mutex is locked by ");
            var5.append(var3);
            var5.append(", but ");
            var5.append(var1);
            var5.append(" is expected");
            throw new IllegalStateException(var5.toString().toString());
         }
      }

      throw new IllegalStateException("This mutex is not locked".toString());
   }

   private inner class CancellableContinuationWithOwner(cont: CancellableContinuationImpl<Unit>, owner: Any?) : CancellableContinuation<Unit>, Waiter {
      MutexImpl this$0;

      public final val cont: CancellableContinuationImpl<Unit>
      public open val context: CoroutineContext
      public open val isActive: Boolean
      public open val isCancelled: Boolean
      public open val isCompleted: Boolean
      public final val owner: Any?

      init {
         this.this$0 = var1;
         this.cont = var2;
         this.owner = var3;
      }

      public override fun cancel(cause: Throwable?): Boolean {
         return this.cont.cancel(var1);
      }

      public override fun completeResume(token: Any) {
         this.cont.completeResume(var1);
      }

      public override fun initCancellability() {
         this.cont.initCancellability();
      }

      public override fun invokeOnCancellation(handler: (Throwable?) -> Unit) {
         this.cont.invokeOnCancellation(var1);
      }

      public override fun invokeOnCancellation(segment: Segment<*>, index: Int) {
         this.cont.invokeOnCancellation(var1, var2);
      }

      public open fun resume(value: Unit, onCancellation: ((Throwable) -> Unit)?) {
         var var4: MutexImpl = this.this$0;
         if (DebugKt.getASSERTIONS_ENABLED()) {
            var var3: Boolean;
            if (MutexImpl.access$getOwner$FU$p().get(var4) === MutexKt.access$getNO_OWNER$p()) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               throw new AssertionError();
            }
         }

         MutexImpl.access$getOwner$FU$p().set(this.this$0, this.owner);
         this.cont.resume(var1, (new Function1<java.lang.Throwable, Unit>(this.this$0, this) {
            final MutexImpl this$0;
            final MutexImpl.CancellableContinuationWithOwner this$1;

            {
               super(1);
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final void invoke(java.lang.Throwable var1) {
               this.this$0.unlock(this.this$1.owner);
            }
         }) as Function1<? super java.lang.Throwable, Unit>);
      }

      public open fun CoroutineDispatcher.resumeUndispatched(value: Unit) {
         this.cont.resumeUndispatched(var1, var2);
      }

      public override fun CoroutineDispatcher.resumeUndispatchedWithException(exception: Throwable) {
         this.cont.resumeUndispatchedWithException(var1, var2);
      }

      public override fun resumeWith(result: Result<Unit>) {
         this.cont.resumeWith(var1);
      }

      public open fun tryResume(value: Unit, idempotent: Any?): Any? {
         return this.cont.tryResume(var1, var2);
      }

      public open fun tryResume(value: Unit, idempotent: Any?, onCancellation: ((Throwable) -> Unit)?): Any? {
         var var9: MutexImpl = this.this$0;
         if (DebugKt.getASSERTIONS_ENABLED()) {
            var var4: Boolean;
            if (MutexImpl.access$getOwner$FU$p().get(var9) === MutexKt.access$getNO_OWNER$p()) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (!var4) {
               throw new AssertionError();
            }
         }

         var2 = this.cont.tryResume(var1, var2, (new Function1<java.lang.Throwable, Unit>(this.this$0, this) {
            final MutexImpl this$0;
            final MutexImpl.CancellableContinuationWithOwner this$1;

            {
               super(1);
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final void invoke(java.lang.Throwable var1) {
               var var3: MutexImpl = this.this$0;
               var var4: MutexImpl.CancellableContinuationWithOwner = this.this$1;
               if (DebugKt.getASSERTIONS_ENABLED()) {
                  var3 = (MutexImpl)MutexImpl.access$getOwner$FU$p().get(var3);
                  var var2: Boolean;
                  if (var3 != MutexKt.access$getNO_OWNER$p() && var3 != var4.owner) {
                     var2 = false;
                  } else {
                     var2 = true;
                  }

                  if (!var2) {
                     throw new AssertionError();
                  }
               }

               MutexImpl.access$getOwner$FU$p().set(this.this$0, this.this$1.owner);
               this.this$0.unlock(this.this$1.owner);
            }
         }) as Function1<? super java.lang.Throwable, Unit>);
         if (var2 != null) {
            var var7: MutexImpl = this.this$0;
            if (DebugKt.getASSERTIONS_ENABLED()) {
               var var10: Boolean;
               if (MutexImpl.access$getOwner$FU$p().get(var7) === MutexKt.access$getNO_OWNER$p()) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               if (!var10) {
                  throw new AssertionError();
               }
            }

            MutexImpl.access$getOwner$FU$p().set(this.this$0, this.owner);
         }

         return var2;
      }

      public override fun tryResumeWithException(exception: Throwable): Any? {
         return this.cont.tryResumeWithException(var1);
      }
   }

   private inner class SelectInstanceWithOwner<Q>(select: SelectInstanceInternal<Any>, owner: Any?) : SelectInstanceInternal<Q> {
      MutexImpl this$0;

      public open val context: CoroutineContext
      public final val owner: Any?
      public final val select: SelectInstanceInternal<Any>

      init {
         this.this$0 = var1;
         this.select = var2;
         this.owner = var3;
      }

      public override fun disposeOnCompletion(disposableHandle: DisposableHandle) {
         this.select.disposeOnCompletion(var1);
      }

      public override fun invokeOnCancellation(segment: Segment<*>, index: Int) {
         this.select.invokeOnCancellation(var1, var2);
      }

      public override fun selectInRegistrationPhase(internalResult: Any?) {
         var var3: MutexImpl = this.this$0;
         if (DebugKt.getASSERTIONS_ENABLED()) {
            var var2: Boolean;
            if (MutexImpl.access$getOwner$FU$p().get(var3) === MutexKt.access$getNO_OWNER$p()) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               throw new AssertionError();
            }
         }

         MutexImpl.access$getOwner$FU$p().set(this.this$0, this.owner);
         this.select.selectInRegistrationPhase(var1);
      }

      public override fun trySelect(clauseObject: Any, result: Any?): Boolean {
         var var5: MutexImpl = this.this$0;
         if (DebugKt.getASSERTIONS_ENABLED()) {
            var var3: Boolean;
            if (MutexImpl.access$getOwner$FU$p().get(var5) === MutexKt.access$getNO_OWNER$p()) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               throw new AssertionError();
            }
         }

         var var4: Boolean = this.select.trySelect(var1, var2);
         var1 = this.this$0;
         if (var4) {
            MutexImpl.access$getOwner$FU$p().set(var1, this.owner);
         }

         return var4;
      }
   }
}
