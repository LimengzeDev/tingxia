package kotlinx.coroutines

import java.util.ArrayList
import java.util.Collections
import java.util.IdentityHashMap
import java.util.concurrent.CancellationException
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Key
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Ref
import kotlin.jvm.internal.TypeIntrinsics
import kotlinx.atomicfu.AtomicBoolean
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.internal.LockFreeLinkedListHead
import kotlinx.coroutines.internal.LockFreeLinkedListKt
import kotlinx.coroutines.internal.LockFreeLinkedListNode
import kotlinx.coroutines.internal.OpDescriptor
import kotlinx.coroutines.internal.StackTraceRecoveryKt
import kotlinx.coroutines.selects.SelectClause0
import kotlinx.coroutines.selects.SelectClause0Impl
import kotlinx.coroutines.selects.SelectClause1
import kotlinx.coroutines.selects.SelectClause1Impl
import kotlinx.coroutines.selects.SelectInstance

@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
open class JobSupport(active: Boolean) : Job, ChildJob, ParentJob {
   @JvmStatic
   private AtomicReferenceFieldUpdater _parentHandle$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_parentHandle");
   @JvmStatic
   private AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
   @Volatile
   @Volatile
   private Object _parentHandle;
   @Volatile
   @Volatile
   private Object _state;

   private final val _parentHandle: AtomicRef<ChildHandle?>
   private final val _state: AtomicRef<Any?>
   public final val children: Sequence<Job>
      public final get() {
         return SequencesKt.sequence((new Function2<SequenceScope<? super Job>, Continuation<? super Unit>, Object>(this, null) {
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final JobSupport this$0;

            {
               super(2, var2);
               this.this$0 = var1;
            }

            @Override
            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.this$0, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(SequenceScope<? super Job> var1, Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            @Override
            public final Object invokeSuspend(Object var1) {
               var var10: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var5: <unrepresentable>;
               var var7: SequenceScope;
               var var9: LockFreeLinkedListHead;
               if (this.label != 0) {
                  if (this.label == 1) {
                     ResultKt.throwOnFailure(var1);
                     return Unit.INSTANCE;
                  }

                  if (this.label != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var var4: LockFreeLinkedListNode = this.L$2 as LockFreeLinkedListNode;
                  var var3: LockFreeLinkedListHead = this.L$1 as LockFreeLinkedListHead;
                  var var6: SequenceScope = this.L$0 as SequenceScope;
                  ResultKt.throwOnFailure(var1);
                  var1 = var4.getNextNode();
                  var9 = var3;
                  var7 = var6;
                  var5 = this;
               } else {
                  ResultKt.throwOnFailure(var1);
                  var7 = this.L$0 as SequenceScope;
                  var1 = this.this$0.getState$kotlinx_coroutines_core();
                  if (var1 is ChildHandleNode) {
                     var1 = (var1 as ChildHandleNode).childJob;
                     var var18: Continuation = this;
                     this.label = 1;
                     if (var7.yield(var1, var18) === var10) {
                        return var10;
                     }

                     return Unit.INSTANCE;
                  }

                  if (var1 !is Incomplete) {
                     return Unit.INSTANCE;
                  }

                  var1 = (var1 as Incomplete).getList();
                  if (var1 == null) {
                     return Unit.INSTANCE;
                  }

                  var9 = var1;
                  var1 = var1.getNext();
                  var1 = var1 as LockFreeLinkedListNode;
                  var5 = this;
               }

               while (!(var1 == var9)) {
                  var var19: LockFreeLinkedListNode = var1;
                  var var17: LockFreeLinkedListHead = var9;
                  var var20: SequenceScope = var7;
                  var var8: <unrepresentable> = var5;
                  if (var1 is ChildHandleNode) {
                     var var11: ChildJob = (var1 as ChildHandleNode).childJob;
                     var5.L$0 = var7;
                     var5.L$1 = var9;
                     var5.L$2 = var1;
                     var5.label = 2;
                     var19 = var1;
                     var17 = var9;
                     var20 = var7;
                     var8 = var5;
                     if (var7.yield(var11, var5) === var10) {
                        return var10;
                     }
                  }

                  var1 = var19.getNextNode();
                  var9 = var17;
                  var7 = var20;
                  var5 = var8;
               }

               return Unit.INSTANCE;
            }
         }) as Function2<? super SequenceScope<? super Job>, ? super Continuation<? super Unit>, ? extends Object>);
      }

   protected final val completionCause: Throwable?
      protected final get() {
         var var1: java.lang.Throwable = (java.lang.Throwable)this.getState$kotlinx_coroutines_core();
         if (var1 is JobSupport.Finishing) {
            var1 = (var1 as JobSupport.Finishing).getRootCause();
            if (var1 == null) {
               var var3: StringBuilder = new StringBuilder();
               var3.append("Job is still new or active: ");
               var3.append(this);
               throw new IllegalStateException(var3.toString().toString());
            }
         } else {
            if (var1 is Incomplete) {
               var var4: StringBuilder = new StringBuilder();
               var4.append("Job is still new or active: ");
               var4.append(this);
               throw new IllegalStateException(var4.toString().toString());
            }

            if (var1 is CompletedExceptionally) {
               var1 = (var1 as CompletedExceptionally).cause;
            } else {
               var1 = null;
            }
         }

         return var1;
      }

   protected final val completionCauseHandled: Boolean
      protected final get() {
         var var2: Any = this.getState$kotlinx_coroutines_core();
         var var1: Boolean;
         if (var2 is CompletedExceptionally && (var2 as CompletedExceptionally).getHandled()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   internal open val handlesException: Boolean
      internal open get() {
         return true;
      }

   public open val isActive: Boolean
      public open get() {
         var var2: Any = this.getState$kotlinx_coroutines_core();
         var var1: Boolean;
         if (var2 is Incomplete && (var2 as Incomplete).isActive()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public final val isCancelled: Boolean
      public final get() {
         var var2: Any = this.getState$kotlinx_coroutines_core();
         var var1: Boolean;
         if (var2 is CompletedExceptionally || var2 is JobSupport.Finishing && (var2 as JobSupport.Finishing).isCancelling()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public final val isCompleted: Boolean
      public final get() {
         return this.getState$kotlinx_coroutines_core() is Incomplete xor true;
      }

   public final val isCompletedExceptionally: Boolean
      public final get() {
         return this.getState$kotlinx_coroutines_core() is CompletedExceptionally;
      }

   protected open val isScopedCoroutine: Boolean
      protected open get() {
         return false;
      }

   public final val key: Key<*>
      public final get() {
         return Job.Key;
      }

   protected final val onAwaitInternal: SelectClause1<*>
      protected final get() {
         var var1: <unrepresentable> = <unrepresentable>.INSTANCE;
         var var3: Function3 = TypeIntrinsics.beforeCheckcastToFunctionOfArity(var1, 3) as Function3;
         var var2: <unrepresentable> = <unrepresentable>.INSTANCE;
         return new SelectClause1Impl(this, var3, TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 3) as Function3, null, 8, null);
      }

   internal open val onCancelComplete: Boolean
      internal open get() {
         return false;
      }

   public final val onJoin: SelectClause0
      public final get() {
         var var1: <unrepresentable> = <unrepresentable>.INSTANCE;
         return new SelectClause0Impl(this, TypeIntrinsics.beforeCheckcastToFunctionOfArity(var1, 3) as Function3, null, 4, null);
      }

   public open val parent: Job?
      public open get() {
         var var1: ChildHandle = this.getParentHandle$kotlinx_coroutines_core();
         var var2: Job;
         if (var1 != null) {
            var2 = var1.getParent();
         } else {
            var2 = null;
         }

         return var2;
      }

   internal final var parentHandle: ChildHandle?
      internal final get() {
         return _parentHandle$FU.get(this) as ChildHandle;
      }

      internal final set(value) {
         _parentHandle$FU.set(this, var1);
      }

   internal final val state: Any?
      internal final get() {
         var var1: AtomicReferenceFieldUpdater = _state$FU;

         while (true) {
            var var2: Any = var1.get(this);
            if (var2 !is OpDescriptor) {
               return var2;
            }

            (var2 as OpDescriptor).perform(this);
         }
      }

   private final val exceptionOrNull: Throwable?
      private final get() {
         var var2: Boolean = var1 is CompletedExceptionally;
         var var3: java.lang.Throwable = null;
         if (var2) {
            var1 = var1;
         } else {
            var1 = null;
         }

         if (var1 != null) {
            var3 = var1.cause;
         }

         return var3;
      }

   private final val isCancelling: Boolean
      private final get() {
         var var2: Boolean;
         if (var1 is JobSupport.Finishing && (var1 as JobSupport.Finishing).isCancelling()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }


   init {
      var var2: Empty;
      if (var1) {
         var2 = JobSupportKt.access$getEMPTY_ACTIVE$p();
      } else {
         var2 = JobSupportKt.access$getEMPTY_NEW$p();
      }

      this._state = var2;
   }

   private fun addLastAtomic(expect: Any, list: NodeList, node: JobNode): Boolean {
      var var7: LockFreeLinkedListNode = var2;
      var var8: LockFreeLinkedListNode = var3;
      var1 = new LockFreeLinkedListNode.CondAddOp(var3, this, var1) {
         final Object $expect$inlined;
         final JobSupport this$0;

         {
            super(var1);
            this.this$0 = var2;
            this.$expect$inlined = var3;
         }

         public Object prepare(LockFreeLinkedListNode var1) {
            var var2: Boolean;
            if (this.this$0.getState$kotlinx_coroutines_core() === this.$expect$inlined) {
               var2 = true;
            } else {
               var2 = false;
            }

            var var3: Any;
            if (var2) {
               var3 = null;
            } else {
               var3 = LockFreeLinkedListKt.getCONDITION_FALSE();
            }

            return var3;
         }
      };

      var var5: Boolean;
      while (true) {
         var var4: Int = var7.getPrevNode().tryCondAddNext(var8, var7, var1);
         var5 = true;
         if (var4 == 1) {
            break;
         }

         if (var4 == 2) {
            var5 = false;
            break;
         }
      }

      return var5;
   }

   private fun addSuppressedExceptions(rootCause: Throwable, exceptions: List<Throwable>) {
      if (var2.size() > 1) {
         var var4: java.util.Set = Collections.newSetFromMap(new IdentityHashMap(var2.size()));
         var var3: java.lang.Throwable;
         if (!DebugKt.getRECOVER_STACK_TRACES()) {
            var3 = var1;
         } else {
            var3 = StackTraceRecoveryKt.unwrapImpl(var1);
         }

         for (java.lang.Throwable var6 : var2) {
            if (DebugKt.getRECOVER_STACK_TRACES()) {
               var6 = StackTraceRecoveryKt.unwrapImpl(var6);
            }

            if (var6 != var1 && var6 != var3 && var6 !is CancellationException && var4.add(var6)) {
               kotlin.ExceptionsKt.addSuppressed(var1, var6);
            }
         }
      }
   }

   private suspend fun awaitSuspend(): Any? {
      var var2: JobSupport.AwaitContinuation = new JobSupport.AwaitContinuation(IntrinsicsKt.intercepted(var1), this);
      var2.initCancellability();
      CancellableContinuationKt.disposeOnCancellation(var2, this.invokeOnCompletion(new ResumeAwaitOnCompletion(var2)));
      var var3: Any = var2.getResult();
      if (var3 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var3;
   }

   private fun cancelMakeCompleting(cause: Any?): Any? {
      var var3: Any;
      do {
         var3 = this.getState$kotlinx_coroutines_core();
         if (var3 !is Incomplete || var3 is JobSupport.Finishing && (var3 as JobSupport.Finishing).isCompleting()) {
            return JobSupportKt.access$getCOMPLETING_ALREADY$p();
         }

         var3 = this.tryMakeCompleting(var3, new CompletedExceptionally(this.createCauseException(var1), false, 2, null));
      } while (var3 == JobSupportKt.access$getCOMPLETING_RETRY$p());

      return var3;
   }

   private fun cancelParent(cause: Throwable): Boolean {
      if (this.isScopedCoroutine()) {
         return true;
      } else {
         var var4: Boolean = var1 is CancellationException;
         var var5: ChildHandle = this.getParentHandle$kotlinx_coroutines_core();
         if (var5 != null && var5 != NonDisposableHandle.INSTANCE) {
            var var6: Boolean = true;
            if (!var5.childCancelled(var1)) {
               if (var4) {
                  var6 = true;
               } else {
                  var6 = false;
               }
            }

            return var6;
         } else {
            return var4;
         }
      }
   }

   private fun completeStateFinalization(state: Incomplete, update: Any?) {
      var var4: ChildHandle = this.getParentHandle$kotlinx_coroutines_core();
      if (var4 != null) {
         var4.dispose();
         this.setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
      }

      var var11: CompletedExceptionally;
      if (var2 is CompletedExceptionally) {
         var11 = var2 as CompletedExceptionally;
      } else {
         var11 = null;
      }

      var2 = null;
      if (var11 != null) {
         var2 = var11.cause;
      }

      if (var1 is JobNode) {
         try {
            (var1 as JobNode).invoke(var2);
         } catch (java.lang.Throwable var6) {
            var var10: StringBuilder = new StringBuilder();
            var10.append("Exception in completion handler ");
            var10.append(var1);
            var10.append(" for ");
            var10.append(this);
            this.handleOnCompletionException$kotlinx_coroutines_core(new CompletionHandlerException(var10.toString(), var6));
            return;
         }
      } else {
         var var8: NodeList = var1.getList();
         if (var8 != null) {
            this.notifyCompletion(var8, var2);
         }
      }
   }

   private fun continueCompleting(state: kotlinx.coroutines.JobSupport.Finishing, lastChild: ChildHandleNode, proposedUpdate: Any?) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var4: Boolean;
         if (this.getState$kotlinx_coroutines_core() === var1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw new AssertionError();
         }
      }

      var2 = this.nextChild(var2);
      if (var2 == null || !this.tryWaitForChild(var1, var2, var3)) {
         this.afterCompletion(this.finalizeFinishingState(var1, var3));
      }
   }

   private fun createCauseException(cause: Any?): Throwable {
      var var2: Boolean;
      if (var1 == null) {
         var2 = true;
      } else {
         var2 = var1 is java.lang.Throwable;
      }

      if (var2) {
         var var3: java.lang.Throwable = var1;
         var1 = var1;
         if (var3 == null) {
            var1 = new JobCancellationException(access$cancellationExceptionMessage(this), null, this);
         }
      } else {
         var1 = (var1 as ParentJob).getChildJobCancellationCause();
      }

      return var1;
   }

   private fun finalizeFinishingState(state: kotlinx.coroutines.JobSupport.Finishing, proposedUpdate: Any?): Any? {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var3: Boolean;
         if (this.getState$kotlinx_coroutines_core() === var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED() && !(var1.isSealed() xor true)) {
         throw new AssertionError();
      } else if (DebugKt.getASSERTIONS_ENABLED() && !var1.isCompleting()) {
         throw new AssertionError();
      } else {
         var var6: CompletedExceptionally;
         if (var2 is CompletedExceptionally) {
            var6 = var2 as CompletedExceptionally;
         } else {
            var6 = null;
         }

         var var19: java.lang.Throwable;
         if (var6 != null) {
            var19 = var6.cause;
         } else {
            var19 = null;
         }

         synchronized (var1){} // $VF: monitorenter 

         var var7: java.lang.Throwable;
         var var17: Boolean;
         label85: {
            var var10000: java.lang.Throwable;
            label95: {
               var var8: java.util.List;
               try {
                  var17 = var1.isCancelling();
                  var8 = var1.sealLocked(var19);
                  var7 = this.getFinalRootCause(var1, var8);
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label95;
               }

               if (var7 == null) {
                  break label85;
               }

               label80:
               try {
                  this.addSuppressedExceptions(var7, var8);
                  break label85;
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break label80;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         if (var7 != null && var7 != var19) {
            var2 = new CompletedExceptionally(var7, false, 2, null);
         }

         if (var7 != null) {
            var var16: Boolean = true;
            if (!this.cancelParent(var7)) {
               if (this.handleJobException(var7)) {
                  var16 = true;
               } else {
                  var16 = false;
               }
            }

            if (var16) {
               (var2 as CompletedExceptionally).makeHandled();
            }
         }

         if (!var17) {
            this.onCancelling(var7);
         }

         this.onCompletionInternal(var2);
         if (DebugKt.getASSERTIONS_ENABLED() && !_state$FU.compareAndSet(this, var1, (JobSupport.Finishing)JobSupportKt.boxIncomplete(var2))) {
            throw new AssertionError();
         } else {
            this.completeStateFinalization(var1, var2);
            return var2;
         }
      }
   }

   private fun firstChild(state: Incomplete): ChildHandleNode? {
      var var3: ChildHandleNode;
      if (var1 is ChildHandleNode) {
         var3 = var1 as ChildHandleNode;
      } else {
         var3 = null;
      }

      var var5: ChildHandleNode;
      if (var3 == null) {
         var var6: NodeList = var1.getList();
         var5 = null;
         if (var6 != null) {
            var5 = this.nextChild(var6);
         }
      } else {
         var5 = var3;
      }

      return var5;
   }

   private fun getFinalRootCause(state: kotlinx.coroutines.JobSupport.Finishing, exceptions: List<Throwable>): Throwable? {
      var var4: Boolean = var2.isEmpty();
      var var5: Any = null;
      if (var4) {
         return if (var1.isCancelling()) new JobCancellationException(access$cancellationExceptionMessage(this), null, this) else null;
      } else {
         var var6: java.lang.Iterable = var2;
         var var7: java.util.Iterator = var2.iterator();

         do {
            if (!var7.hasNext()) {
               var8 = null;
               break;
            }

            var8 = var7.next();
         } while (!((java.lang.Throwable)var8 instanceof CancellationException ^ true));

         var var9: java.lang.Throwable = var8 as java.lang.Throwable;
         if (var8 as java.lang.Throwable != null) {
            return var9;
         } else {
            var var12: java.lang.Throwable = var2.get(0) as java.lang.Throwable;
            if (var12 is TimeoutCancellationException) {
               var var13: java.util.Iterator = var6.iterator();

               var var3: Boolean;
               do {
                  var10 = var5;
                  if (!var13.hasNext()) {
                     break;
                  }

                  var10 = var13.next();
                  if (var10 as java.lang.Throwable != var12 && var10 as java.lang.Throwable is TimeoutCancellationException) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }
               } while (!var3);

               var var11: java.lang.Throwable = var10 as java.lang.Throwable;
               if (var10 as java.lang.Throwable != null) {
                  return var11;
               }
            }

            return var12;
         }
      }
   }

   private fun getOrPromoteCancellingList(state: Incomplete): NodeList? {
      var var3: NodeList = var1.getList();
      var var2: NodeList = var3;
      if (var3 == null) {
         if (var1 is Empty) {
            var2 = new NodeList();
         } else {
            if (var1 !is JobNode) {
               var var4: StringBuilder = new StringBuilder();
               var4.append("State should have list: ");
               var4.append(var1);
               throw new IllegalStateException(var4.toString().toString());
            }

            this.promoteSingleToNodeList(var1 as JobNode);
            var2 = null;
         }
      }

      return var2;
   }

   private fun joinInternal(): Boolean {
      var var1: Any;
      do {
         var1 = this.getState$kotlinx_coroutines_core();
         if (var1 !is Incomplete) {
            return false;
         }
      } while (this.startInternal(var1) < 0);

      return true;
   }

   private suspend fun joinSuspend() {
      var var2: CancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      var2.initCancellability();
      CancellableContinuationKt.disposeOnCancellation(var2, this.invokeOnCompletion(new ResumeOnCompletion(var2)));
      var var4: Any = var2.getResult();
      if (var4 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return if (var4 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var4 else Unit.INSTANCE;
   }

   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   private inline fun loopOnState(block: (Any?) -> Unit): Nothing {
      while (true) {
         var1.invoke(this.getState$kotlinx_coroutines_core());
      }
   }

   private fun makeCancelling(cause: Any?): Any? {
      var var3: java.lang.Throwable = null;

      while (true) {
         var var6: Any = this.getState$kotlinx_coroutines_core();
         if (var6 is JobSupport.Finishing) {
            synchronized (var6){} // $VF: monitorenter 

            label82: {
               var var10000: java.lang.Throwable;
               label361: {
                  try {
                     if ((var6 as JobSupport.Finishing).isSealed()) {
                        var1 = JobSupportKt.access$getTOO_LATE_TO_CANCEL$p();
                        break label82;
                     }
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label361;
                  }

                  var var2: Boolean;
                  try {
                     var2 = (var6 as JobSupport.Finishing).isCancelling();
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label361;
                  }

                  if (var1 != null || !var2) {
                     var var43: java.lang.Throwable = var3;
                     if (var3 == null) {
                        try {
                           var43 = this.createCauseException(var1);
                        } catch (java.lang.Throwable var10) {
                           var10000 = var10;
                           break label361;
                        }
                     }

                     try {
                        (var6 as JobSupport.Finishing).addExceptionLocked(var43);
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break label361;
                     }
                  }

                  try {
                     var3 = (var6 as JobSupport.Finishing).getRootCause();
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label361;
                  }

                  var var40: java.lang.Throwable = null;
                  if (var2 xor true) {
                     var40 = var3;
                  }

                  // $VF: monitorexit
                  if (var40 != null) {
                     this.notifyCancelling((var6 as JobSupport.Finishing).getList(), var40);
                  }

                  return JobSupportKt.access$getCOMPLETING_ALREADY$p();
               }

               // $VF: monitorexit
               throw var10000;
            }

            // $VF: monitorexit
            return var1;
         }

         if (var6 !is Incomplete) {
            return JobSupportKt.access$getTOO_LATE_TO_CANCEL$p();
         }

         var var4: java.lang.Throwable = var3;
         if (var3 == null) {
            var4 = this.createCauseException(var1);
         }

         var var7: Incomplete = var6 as Incomplete;
         if ((var6 as Incomplete).isActive()) {
            var3 = var4;
            if (this.tryMakeCancelling(var7, var4)) {
               return JobSupportKt.access$getCOMPLETING_ALREADY$p();
            }
         } else {
            var7 = (Incomplete)this.tryMakeCompleting(var6, new CompletedExceptionally(var4, false, 2, null));
            if (var7 === JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
               var var38: StringBuilder = new StringBuilder();
               var38.append("Cannot happen in ");
               var38.append(var6);
               throw new IllegalStateException(var38.toString().toString());
            }

            var3 = var4;
            if (var7 != JobSupportKt.access$getCOMPLETING_RETRY$p()) {
               return var7;
            }
         }
      }
   }

   private fun makeNode(handler: (Throwable?) -> Unit, onCancelling: Boolean): JobNode {
      var var3: JobCancellingNode = null;
      var var5: JobNode;
      if (var2) {
         if (var1 is JobCancellingNode) {
            var3 = var1 as JobCancellingNode;
         }

         var var7: JobCancellingNode = var3;
         if (var3 == null) {
            var7 = new InvokeOnCancelling(var1);
         }

         var5 = var7;
      } else {
         var var6: JobNode = null;
         if (var1 is JobNode) {
            var6 = var1 as JobNode;
         }

         if (var6 != null) {
            var5 = var6;
            if (DebugKt.getASSERTIONS_ENABLED()) {
               if (!(var6 is JobCancellingNode xor true)) {
                  throw new AssertionError();
               }

               var5 = var6;
            }
         } else {
            var5 = new InvokeOnCompletion(var1);
         }
      }

      var5.setJob(this);
      return var5;
   }

   private fun LockFreeLinkedListNode.nextChild(): ChildHandleNode? {
      while (true) {
         var var2: LockFreeLinkedListNode = var1;
         if (!var1.isRemoved()) {
            while (true) {
               var1 = var2.getNextNode();
               var2 = var1;
               if (!var1.isRemoved()) {
                  if (var1 is ChildHandleNode) {
                     return var1 as ChildHandleNode;
                  }

                  var2 = var1;
                  if (var1 is NodeList) {
                     return null;
                  }
               }
            }
         }

         var1 = var1.getPrevNode();
      }
   }

   private fun notifyCancelling(list: NodeList, cause: Throwable) {
      this.onCancelling(var2);
      var var5: LockFreeLinkedListHead = var1;
      var var11: LockFreeLinkedListNode = (LockFreeLinkedListNode)var1.getNext();
      var11 = var11;
      var var3: CompletionHandlerException = null;

      while (!(var11 == var5)) {
         var var4: CompletionHandlerException;
         var4 = var3;
         label24:
         if (var11 is JobCancellingNode) {
            var var6: JobNode = var11 as JobNode;

            try {
               var6.invoke(var2);
            } catch (java.lang.Throwable var9) {
               var var8: java.lang.Throwable = var3;
               if (var3 != null) {
                  kotlin.ExceptionsKt.addSuppressed(var8, var9);
                  var4 = var3;
                  if (var8 != null) {
                     break label24;
                  }
               }

               var var14: StringBuilder = new StringBuilder();
               var14.append("Exception in completion handler ");
               var14.append(var11 as JobNode);
               var14.append(" for ");
               var14.append(this);
               var4 = new CompletionHandlerException(var14.toString(), var9);
               break label24;
            }

            var4 = var3;
         }

         var11 = var11.getNextNode();
         var3 = var4;
      }

      var var13: java.lang.Throwable = var3;
      if (var3 != null) {
         this.handleOnCompletionException$kotlinx_coroutines_core(var13);
      }

      this.cancelParent(var2);
   }

   private fun NodeList.notifyCompletion(cause: Throwable?) {
      var var5: LockFreeLinkedListHead = var1;
      var var11: LockFreeLinkedListNode = (LockFreeLinkedListNode)var1.getNext();
      var11 = var11;
      var var3: CompletionHandlerException = null;

      while (!(var11 == var5)) {
         var var4: CompletionHandlerException;
         var4 = var3;
         label24:
         if (var11 is JobNode) {
            var var7: JobNode = var11 as JobNode;

            try {
               var7.invoke(var2);
            } catch (java.lang.Throwable var9) {
               var var8: java.lang.Throwable = var3;
               if (var3 != null) {
                  kotlin.ExceptionsKt.addSuppressed(var8, var9);
                  var4 = var3;
                  if (var8 != null) {
                     break label24;
                  }
               }

               var var14: StringBuilder = new StringBuilder();
               var14.append("Exception in completion handler ");
               var14.append(var11 as JobNode);
               var14.append(" for ");
               var14.append(this);
               var4 = new CompletionHandlerException(var14.toString(), var9);
               break label24;
            }

            var4 = var3;
         }

         var11 = var11.getNextNode();
         var3 = var4;
      }

      var var13: java.lang.Throwable = var3;
      if (var3 != null) {
         this.handleOnCompletionException$kotlinx_coroutines_core(var13);
      }
   }

   private fun onAwaitInternalProcessResFunc(ignoredParam: Any?, result: Any?): Any? {
      if (var2 !is CompletedExceptionally) {
         return var2;
      } else {
         throw (var2 as CompletedExceptionally).cause;
      }
   }

   private fun onAwaitInternalRegFunc(select: SelectInstance<*>, ignoredParam: Any?) {
      do {
         var2 = this.getState$kotlinx_coroutines_core();
         if (var2 !is Incomplete) {
            if (var2 !is CompletedExceptionally) {
               var2 = JobSupportKt.unboxState(var2);
            }

            var1.selectInRegistrationPhase(var2);
            return;
         }
      } while (this.startInternal(var2) < 0);

      var1.disposeOnCompletion(this.invokeOnCompletion(new JobSupport.SelectOnAwaitCompletionHandler(this, var1)));
   }

   private fun promoteEmptyToNodeList(state: Empty) {
      var var2: NodeList = new NodeList();
      var var3: Incomplete;
      if (var1.isActive()) {
         var3 = var2;
      } else {
         var3 = new InactiveNodeList(var2);
      }

      _state$FU.compareAndSet(this, var1, var3);
   }

   private fun promoteSingleToNodeList(state: JobNode) {
      var1.addOneIfEmpty(new NodeList());
      _state$FU.compareAndSet(this, var1, var1.getNextNode());
   }

   private fun registerSelectForOnJoin(select: SelectInstance<*>, ignoredParam: Any?) {
      if (!this.joinInternal()) {
         var1.selectInRegistrationPhase(Unit.INSTANCE);
      } else {
         var1.disposeOnCompletion(this.invokeOnCompletion(new JobSupport.SelectOnJoinCompletionHandler(this, var1)));
      }
   }

   private fun startInternal(state: Any?): Int {
      if (var1 is Empty) {
         if ((var1 as Empty).isActive()) {
            return 0;
         } else if (!_state$FU.compareAndSet(this, var1, JobSupportKt.access$getEMPTY_ACTIVE$p())) {
            return -1;
         } else {
            this.onStart();
            return 1;
         }
      } else if (var1 is InactiveNodeList) {
         if (!_state$FU.compareAndSet(this, var1, (var1 as InactiveNodeList).getList())) {
            return -1;
         } else {
            this.onStart();
            return 1;
         }
      } else {
         return 0;
      }
   }

   private fun stateString(state: Any?): String {
      if (var1 is JobSupport.Finishing) {
         var var4: JobSupport.Finishing = var1 as JobSupport.Finishing;
         if ((var1 as JobSupport.Finishing).isCancelling()) {
            var1 = "Cancelling";
         } else {
            var1 = "Active";
            if (var4.isCompleting()) {
               var1 = "Completing";
            }
         }
      } else if (var1 is Incomplete) {
         if ((var1 as Incomplete).isActive()) {
            var1 = "Active";
         } else {
            var1 = "New";
         }
      } else if (var1 is CompletedExceptionally) {
         var1 = "Cancelled";
      } else {
         var1 = "Completed";
      }

      return var1;
   }

   private fun tryFinalizeSimpleState(state: Incomplete, update: Any?): Boolean {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var3: Boolean;
         if (var1 !is Empty && var1 !is JobNode) {
            var3 = false;
         } else {
            var3 = true;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED() && !(var2 is CompletedExceptionally xor true)) {
         throw new AssertionError();
      } else if (!_state$FU.compareAndSet(this, var1, (Incomplete)JobSupportKt.boxIncomplete(var2))) {
         return false;
      } else {
         this.onCancelling(null);
         this.onCompletionInternal(var2);
         this.completeStateFinalization(var1, var2);
         return true;
      }
   }

   private fun tryMakeCancelling(state: Incomplete, rootCause: Throwable): Boolean {
      if (DebugKt.getASSERTIONS_ENABLED() && !(var1 is JobSupport.Finishing xor true)) {
         throw new AssertionError();
      } else if (DebugKt.getASSERTIONS_ENABLED() && !var1.isActive()) {
         throw new AssertionError();
      } else {
         var var3: NodeList = this.getOrPromoteCancellingList(var1);
         if (var3 == null) {
            return false;
         } else if (!_state$FU.compareAndSet(this, var1, new JobSupport.Finishing(var3, false, var2))) {
            return false;
         } else {
            this.notifyCancelling(var3, var2);
            return true;
         }
      }
   }

   private fun tryMakeCompleting(state: Any?, proposedUpdate: Any?): Any? {
      if (var1 !is Incomplete) {
         return JobSupportKt.access$getCOMPLETING_ALREADY$p();
      } else if ((var1 is Empty || var1 is JobNode) && var1 !is ChildHandleNode && var2 !is CompletedExceptionally) {
         return if (this.tryFinalizeSimpleState(var1 as Incomplete, var2)) var2 else JobSupportKt.access$getCOMPLETING_RETRY$p();
      } else {
         return this.tryMakeCompletingSlowPath(var1 as Incomplete, var2);
      }
   }

   private fun tryMakeCompletingSlowPath(state: Incomplete, proposedUpdate: Any?): Any? {
      var var9: NodeList = this.getOrPromoteCancellingList(var1);
      if (var9 == null) {
         return JobSupportKt.access$getCOMPLETING_RETRY$p();
      } else {
         var var5: JobSupport.Finishing;
         if (var1 is JobSupport.Finishing) {
            var5 = var1 as JobSupport.Finishing;
         } else {
            var5 = null;
         }

         var var126: Boolean = false;
         var var6: JobSupport.Finishing = var5;
         if (var5 == null) {
            var6 = new JobSupport.Finishing(var9, false, null);
         }

         var var10: Ref.ObjectRef = new Ref.ObjectRef();
         synchronized (var6){} // $VF: monitorenter 

         label128: {
            label127: {
               var var10000: java.lang.Throwable;
               label137: {
                  try {
                     if (var6.isCompleting()) {
                        var125 = JobSupportKt.access$getCOMPLETING_ALREADY$p();
                        break label128;
                     }
                  } catch (java.lang.Throwable var20) {
                     var10000 = var20;
                     break label137;
                  }

                  try {
                     var6.setCompleting(true);
                  } catch (java.lang.Throwable var19) {
                     var10000 = var19;
                     break label137;
                  }

                  if (var6 != var1) {
                     try {
                        if (!_state$FU.compareAndSet(this, var1, var6)) {
                           var124 = JobSupportKt.access$getCOMPLETING_RETRY$p();
                           break label127;
                        }
                     } catch (java.lang.Throwable var18) {
                        var10000 = var18;
                        break label137;
                     }
                  }

                  label911: {
                     try {
                        if (DebugKt.getASSERTIONS_ENABLED() && !(var6.isSealed() xor true)) {
                           break label911;
                        }
                     } catch (java.lang.Throwable var17) {
                        var10000 = var17;
                        break label137;
                     }

                     var var4: Boolean;
                     label101: {
                        try {
                           var4 = var6.isCancelling();
                           if (var2 is CompletedExceptionally) {
                              var127 = var2 as CompletedExceptionally;
                              break label101;
                           }
                        } catch (java.lang.Throwable var16) {
                           var10000 = var16;
                           break label137;
                        }

                        var127 = null;
                     }

                     if (var127 != null) {
                        try {
                           var6.addExceptionLocked(var127.cause);
                        } catch (java.lang.Throwable var15) {
                           var10000 = var15;
                           break label137;
                        }
                     }

                     var var8: java.lang.Throwable;
                     try {
                        var8 = var6.getRootCause();
                     } catch (java.lang.Throwable var14) {
                        var10000 = var14;
                        break label137;
                     }

                     if (!var4) {
                        var126 = true;
                     }

                     var var128: java.lang.Throwable = null;

                     label85: {
                        try {
                           if (!java.lang.Boolean.valueOf(var126)) {
                              break label85;
                           }
                        } catch (java.lang.Throwable var13) {
                           var10000 = var13;
                           break label137;
                        }

                        var128 = var8;
                     }

                     try {
                        var10.element = (T)var128;
                     } catch (java.lang.Throwable var12) {
                        var10000 = var12;
                        break label137;
                     }

                     // $VF: monitorexit
                     var var130: java.lang.Throwable = var10.element as java.lang.Throwable;
                     if (var10.element as java.lang.Throwable != null) {
                        this.notifyCancelling(var9, var130);
                     }

                     var var121: ChildHandleNode = this.firstChild(var1);
                     if (var121 != null && this.tryWaitForChild(var6, var121, var2)) {
                        return JobSupportKt.COMPLETING_WAITING_CHILDREN;
                     }

                     return this.finalizeFinishingState(var6, var2);
                  }

                  label77:
                  try {
                     throw new AssertionError();
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label77;
                  }
               }

               // $VF: monitorexit
               throw var10000;
            }

            // $VF: monitorexit
            return var124;
         }

         // $VF: monitorexit
         return var125;
      }
   }

   private tailrec fun tryWaitForChild(state: kotlinx.coroutines.JobSupport.Finishing, child: ChildHandleNode, proposedUpdate: Any?): Boolean {
      while (
         Job.DefaultImpls.invokeOnCompletion$default(var2.childJob, false, false, new JobSupport.ChildCompletion(this, var1, var2, var3), 1, null)
            == NonDisposableHandle.INSTANCE
      ) {
         var var4: ChildHandleNode = this.nextChild(var2);
         var2 = var4;
         if (var4 == null) {
            return false;
         }
      }

      return true;
   }

   protected open fun afterCompletion(state: Any?) {
   }

   public override fun attachChild(child: ChildJob): ChildHandle {
      var var2: DisposableHandle = Job.DefaultImpls.invokeOnCompletion$default(this, true, false, new ChildHandleNode(var1), 2, null);
      return var2 as ChildHandle;
   }

   protected suspend fun awaitInternal(): Any? {
      var var2: Any;
      do {
         var2 = this.getState$kotlinx_coroutines_core();
         if (var2 !is Incomplete) {
            if (var2 is CompletedExceptionally) {
               var2 = (var2 as CompletedExceptionally).cause;
               if (DebugKt.getRECOVER_STACK_TRACES()) {
                  if (var1 !is CoroutineStackFrame) {
                     throw var2;
                  }

                  throw StackTraceRecoveryKt.access$recoverFromStackFrame((java.lang.Throwable)var2, var1 as CoroutineStackFrame);
               }

               throw var2;
            }

            return JobSupportKt.unboxState(var2);
         }
      } while (this.startInternal(var2) < 0);

      return this.awaitSuspend(var1);
   }

   public override fun cancel(cause: CancellationException?) {
      var var2: CancellationException = var1;
      if (var1 == null) {
         var2 = new JobCancellationException(access$cancellationExceptionMessage(this), null, this);
      }

      this.cancelInternal(var2);
   }

   public fun cancelCoroutine(cause: Throwable?): Boolean {
      return this.cancelImpl$kotlinx_coroutines_core(var1);
   }

   internal fun cancelImpl(cause: Any?): Boolean {
      var var4: Any = JobSupportKt.access$getCOMPLETING_ALREADY$p();
      var var3: Boolean = this.getOnCancelComplete$kotlinx_coroutines_core();
      var var2: Boolean = true;
      if (var3) {
         var var5: Any = this.cancelMakeCompleting(var1);
         var4 = var5;
         if (var5 === JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return true;
         }
      }

      var var6: Any = var4;
      if (var4 === JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
         var6 = this.makeCancelling(var1);
      }

      if (var6 != JobSupportKt.access$getCOMPLETING_ALREADY$p() && var6 != JobSupportKt.COMPLETING_WAITING_CHILDREN) {
         if (var6 === JobSupportKt.access$getTOO_LATE_TO_CANCEL$p()) {
            var2 = false;
         } else {
            this.afterCompletion(var6);
         }
      }

      return var2;
   }

   public open fun cancelInternal(cause: Throwable) {
      this.cancelImpl$kotlinx_coroutines_core(var1);
   }

   protected open fun cancellationExceptionMessage(): String {
      return "Job was cancelled";
   }

   public open fun childCancelled(cause: Throwable): Boolean {
      var var3: Boolean = var1 is CancellationException;
      var var2: Boolean = true;
      if (var3) {
         return true;
      } else {
         if (!this.cancelImpl$kotlinx_coroutines_core(var1) || !this.getHandlesException$kotlinx_coroutines_core()) {
            var2 = false;
         }

         return var2;
      }
   }

   internal inline fun defaultCancellationException(message: String?, cause: Throwable?): JobCancellationException {
      var var3: java.lang.String = var1;
      if (var1 == null) {
         var3 = access$cancellationExceptionMessage(this);
      }

      return new JobCancellationException(var3, var2, this);
   }

   override fun <R> fold(var1: R, var2: (R?, CoroutineContext.Element?) -> R): R {
      return Job.DefaultImpls.fold(this, (R)var1, var2);
   }

   override fun <E extends CoroutineContext.Element> get(var1: CoroutineContextKey<E>): E {
      return Job.DefaultImpls.get(this, var1);
   }

   public override fun getCancellationException(): CancellationException {
      label23: {
         var var1: CancellationException = (CancellationException)this.getState$kotlinx_coroutines_core();
         if (var1 is JobSupport.Finishing) {
            var var2: java.lang.Throwable = (var1 as JobSupport.Finishing).getRootCause();
            if (var2 == null) {
               break label23;
            }

            var var3: StringBuilder = new StringBuilder();
            var3.append(DebugStringsKt.getClassSimpleName(this));
            var3.append(" is cancelling");
            var1 = this.toCancellationException(var2, var3.toString());
            if (var1 == null) {
               break label23;
            }
         } else {
            if (var1 is Incomplete) {
               var var7: StringBuilder = new StringBuilder();
               var7.append("Job is still new or active: ");
               var7.append(this);
               throw new IllegalStateException(var7.toString().toString());
            }

            if (var1 is CompletedExceptionally) {
               var1 = toCancellationException$default(this, (var1 as CompletedExceptionally).cause, null, 1, null);
            } else {
               var var6: StringBuilder = new StringBuilder();
               var6.append(DebugStringsKt.getClassSimpleName(this));
               var6.append(" has completed normally");
               var1 = new JobCancellationException(var6.toString(), null, this);
            }
         }

         return var1;
      }

      var var5: StringBuilder = new StringBuilder();
      var5.append("Job is still new or active: ");
      var5.append(this);
      throw new IllegalStateException(var5.toString().toString());
   }

   public override fun getChildJobCancellationCause(): CancellationException {
      var var5: Any = this.getState$kotlinx_coroutines_core();
      var var1: Boolean = var5 is JobSupport.Finishing;
      var var3: CancellationException = null;
      var var2: java.lang.Throwable;
      if (var1) {
         var2 = (var5 as JobSupport.Finishing).getRootCause();
      } else if (var5 is CompletedExceptionally) {
         var2 = (var5 as CompletedExceptionally).cause;
      } else {
         if (var5 is Incomplete) {
            var var6: StringBuilder = new StringBuilder();
            var6.append("Cannot be cancelling child in this state: ");
            var6.append(var5);
            throw new IllegalStateException(var6.toString().toString());
         }

         var2 = null;
      }

      if (var2 is CancellationException) {
         var3 = var2 as CancellationException;
      }

      var var4: CancellationException = var3;
      if (var3 == null) {
         var var7: StringBuilder = new StringBuilder();
         var7.append("Parent job is ");
         var7.append(this.stateString(var5));
         var4 = new JobCancellationException(var7.toString(), var2, this);
      }

      return var4;
   }

   internal fun getCompletedInternal(): Any? {
      var var1: Any = this.getState$kotlinx_coroutines_core();
      if (var1 is Incomplete xor true) {
         if (var1 !is CompletedExceptionally) {
            return JobSupportKt.unboxState(var1);
         } else {
            throw (var1 as CompletedExceptionally).cause;
         }
      } else {
         throw new IllegalStateException("This job has not completed yet".toString());
      }
   }

   public fun getCompletionExceptionOrNull(): Throwable? {
      var var1: Any = this.getState$kotlinx_coroutines_core();
      if (var1 is Incomplete xor true) {
         return this.getExceptionOrNull(var1);
      } else {
         throw new IllegalStateException("This job has not completed yet".toString());
      }
   }

   protected open fun handleJobException(exception: Throwable): Boolean {
      return false;
   }

   internal open fun handleOnCompletionException(exception: Throwable) {
      throw var1;
   }

   protected fun initParentJob(parent: Job?) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var2: Boolean;
         if (this.getParentHandle$kotlinx_coroutines_core() == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      if (var1 == null) {
         this.setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
      } else {
         var1.start();
         var var3: ChildHandle = var1.attachChild(this);
         this.setParentHandle$kotlinx_coroutines_core(var3);
         if (this.isCompleted()) {
            var3.dispose();
            this.setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
         }
      }
   }

   public override fun invokeOnCompletion(handler: (Throwable?) -> Unit): DisposableHandle {
      return this.invokeOnCompletion(false, true, var1);
   }

   public override fun invokeOnCompletion(onCancelling: Boolean, invokeImmediately: Boolean, handler: (Throwable?) -> Unit): DisposableHandle {
      var var8: JobNode = this.makeNode(var3, var1);

      var var10: Any;
      while (true) {
         var10 = this.getState$kotlinx_coroutines_core();
         if (var10 !is Empty) {
            var var4: Boolean = var10 is Incomplete;
            var var6: java.lang.Throwable = null;
            if (!var4) {
               if (var2) {
                  var var58: CompletedExceptionally;
                  if (var10 is CompletedExceptionally) {
                     var58 = var10 as CompletedExceptionally;
                  } else {
                     var58 = null;
                  }

                  if (var58 != null) {
                     var6 = var58.cause;
                  }

                  var3.invoke(var6);
               }

               return NonDisposableHandle.INSTANCE;
            }

            var var11: NodeList = (var10 as Incomplete).getList();
            if (var11 != null) {
               var var10000: java.lang.Throwable;
               label122: {
                  var var59: NonDisposableHandle = NonDisposableHandle.INSTANCE;
                  var var7: java.lang.Throwable = null;
                  var var57: Any = NonDisposableHandle.INSTANCE;
                  if (var1) {
                     var7 = null;
                     var57 = NonDisposableHandle.INSTANCE;
                     if (var10 is JobSupport.Finishing) {
                        synchronized (var10){} // $VF: monitorenter 

                        try {
                           var7 = (var10 as JobSupport.Finishing).getRootCause();
                        } catch (java.lang.Throwable var15) {
                           var10000 = var15;
                           break label122;
                        }

                        label124: {
                           if (var7 != null) {
                              var57 = var59;

                              try {
                                 if (var3 !is ChildHandleNode) {
                                    break label124;
                                 }
                              } catch (java.lang.Throwable var17) {
                                 var10000 = var17;
                                 break label122;
                              }

                              var57 = var59;

                              try {
                                 if ((var10 as JobSupport.Finishing).isCompleting()) {
                                    break label124;
                                 }
                              } catch (java.lang.Throwable var16) {
                                 var10000 = var16;
                                 break label122;
                              }
                           }

                           try {
                              var4 = this.addLastAtomic(var10, var11, var8);
                           } catch (java.lang.Throwable var14) {
                              var10000 = var14;
                              break label122;
                           }

                           if (!var4) {
                              // $VF: monitorexit
                              continue;
                           }

                           if (var7 == null) {
                              try {
                                 var54 = var8;
                                 break;
                              } catch (java.lang.Throwable var12) {
                                 var10000 = var12;
                                 break label122;
                              }
                           }

                           var57 = var8;
                        }

                        try {
                           ;
                        } catch (java.lang.Throwable var13) {
                           var10000 = var13;
                           break label122;
                        }

                        // $VF: monitorexit
                     }
                  }

                  if (var7 != null) {
                     if (var2) {
                        var3.invoke(var7);
                     }

                     return var57 as DisposableHandle;
                  }

                  if (this.addLastAtomic(var10, var11, var8)) {
                     return var8;
                  }
                  continue;
               }

               // $VF: monitorexit
               throw var10000;
            } else {
               this.promoteSingleToNodeList(var10 as JobNode);
            }
         } else {
            var var5: Empty = var10 as Empty;
            if ((var10 as Empty).isActive()) {
               if (_state$FU.compareAndSet(this, var10, var8)) {
                  return var8;
               }
            } else {
               this.promoteEmptyToNodeList(var5);
            }
         }
      }

      // $VF: monitorexit
      return var54;
   }

   public override suspend fun join() {
      if (!this.joinInternal()) {
         JobKt.ensureActive(var1.getContext());
         return Unit.INSTANCE;
      } else {
         var var2: Any = this.joinSuspend(var1);
         return if (var2 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var2 else Unit.INSTANCE;
      }
   }

   internal fun makeCompleting(proposedUpdate: Any?): Boolean {
      var var2: Any;
      do {
         var2 = this.tryMakeCompleting(this.getState$kotlinx_coroutines_core(), var1);
         if (var2 === JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
            return false;
         }

         if (var2 === JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return true;
         }
      } while (var2 == JobSupportKt.access$getCOMPLETING_RETRY$p());

      this.afterCompletion(var2);
      return true;
   }

   internal fun makeCompletingOnce(proposedUpdate: Any?): Any? {
      while (true) {
         var var2: StringBuilder = (StringBuilder)this.tryMakeCompleting(this.getState$kotlinx_coroutines_core(), var1);
         if (var2 != JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
            if (var2 === JobSupportKt.access$getCOMPLETING_RETRY$p()) {
               continue;
            }

            return var2;
         }

         var2 = new StringBuilder();
         var2.append("Job ");
         var2.append(this);
         var2.append(" is already complete or completing, but is being completed with ");
         var2.append(var1);
         throw new IllegalStateException(var2.toString(), this.getExceptionOrNull(var1));
      }
   }

   override fun minusKey(var1: CoroutineContextKey<?>): CoroutineContext {
      return Job.DefaultImpls.minusKey(this, var1);
   }

   internal open fun nameString(): String {
      return DebugStringsKt.getClassSimpleName(this);
   }

   protected open fun onCancelling(cause: Throwable?) {
   }

   protected open fun onCompletionInternal(state: Any?) {
   }

   protected open fun onStart() {
   }

   public override fun parentCancelled(parentJob: ParentJob) {
      this.cancelImpl$kotlinx_coroutines_core(var1);
   }

   override fun plus(var1: CoroutineContext): CoroutineContext {
      return Job.DefaultImpls.plus(this, var1);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
   override fun plus(var1: Job): Job {
      return Job.DefaultImpls.plus(this, var1);
   }

   internal fun removeNode(node: JobNode) {
      while (true) {
         var var2: Any = this.getState$kotlinx_coroutines_core();
         if (var2 is JobNode) {
            if (var2 != var1) {
               return;
            }

            if (!_state$FU.compareAndSet(this, var2, JobSupportKt.access$getEMPTY_ACTIVE$p())) {
               continue;
            }

            return;
         }

         if (var2 is Incomplete && (var2 as Incomplete).getList() != null) {
            var1.remove();
         }

         return;
      }
   }

   public override fun start(): Boolean {
      while (true) {
         var var1: Int = this.startInternal(this.getState$kotlinx_coroutines_core());
         if (var1 != 0) {
            if (var1 != 1) {
               continue;
            }

            return true;
         }

         return false;
      }
   }

   protected fun Throwable.toCancellationException(message: String?): CancellationException {
      var var3: CancellationException;
      if (var1 is CancellationException) {
         var3 = var1 as CancellationException;
      } else {
         var3 = null;
      }

      var var4: CancellationException = var3;
      if (var3 == null) {
         var var5: java.lang.String = var2;
         if (var2 == null) {
            var5 = access$cancellationExceptionMessage(this);
         }

         var4 = new JobCancellationException(var5, var1, this);
      }

      return var4;
   }

   public fun toDebugString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.nameString$kotlinx_coroutines_core());
      var1.append('{');
      var1.append(this.stateString(this.getState$kotlinx_coroutines_core()));
      var1.append('}');
      return var1.toString();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.toDebugString());
      var1.append('@');
      var1.append(DebugStringsKt.getHexAddress(this));
      return var1.toString();
   }

   private class AwaitContinuation<T>(delegate: Continuation<Any>, job: JobSupport) : CancellableContinuationImpl(var1, 1) {
      private final val job: JobSupport

      init {
         this.job = var2;
      }

      public override fun getContinuationCancellationCause(parent: Job): Throwable {
         var var3: Any = this.job.getState$kotlinx_coroutines_core();
         if (var3 is JobSupport.Finishing) {
            var var2: java.lang.Throwable = (var3 as JobSupport.Finishing).getRootCause();
            if (var2 != null) {
               return var2;
            }
         }

         return if (var3 is CompletedExceptionally) (var3 as CompletedExceptionally).cause else var1.getCancellationException();
      }

      protected override fun nameString(): String {
         return "AwaitContinuation";
      }
   }

   private class ChildCompletion(parent: JobSupport, state: kotlinx.coroutines.JobSupport.Finishing, child: ChildHandleNode, proposedUpdate: Any?) : JobNode {
      private final val child: ChildHandleNode
      private final val parent: JobSupport
      private final val proposedUpdate: Any?
      private final val state: kotlinx.coroutines.JobSupport.Finishing

      init {
         this.parent = var1;
         this.state = var2;
         this.child = var3;
         this.proposedUpdate = var4;
      }

      public override operator fun invoke(cause: Throwable?) {
         JobSupport.access$continueCompleting(this.parent, this.state, this.child, this.proposedUpdate);
      }
   }

   private class Finishing(list: NodeList, isCompleting: Boolean, rootCause: Throwable?) : Incomplete {
      @JvmStatic
      private AtomicReferenceFieldUpdater _exceptionsHolder$FU = AtomicReferenceFieldUpdater.newUpdater(
         JobSupport.Finishing.class, Object.class, "_exceptionsHolder"
      );
      @JvmStatic
      private AtomicIntegerFieldUpdater _isCompleting$FU = AtomicIntegerFieldUpdater.newUpdater(JobSupport.Finishing.class, "_isCompleting");
      @JvmStatic
      private AtomicReferenceFieldUpdater _rootCause$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.Finishing.class, Object.class, "_rootCause");
      @Volatile
      @Volatile
      private Object _exceptionsHolder;
      @Volatile
      @Volatile
      private int _isCompleting;
      @Volatile
      @Volatile
      private Object _rootCause;

      private final val _exceptionsHolder: AtomicRef<Any?>
      private final val _isCompleting: AtomicBoolean
      private final val _rootCause: AtomicRef<Throwable?>
      private final var exceptionsHolder: Any?
         private final get() {
            return _exceptionsHolder$FU.get(this);
         }

         private final set(value) {
            _exceptionsHolder$FU.set(this, var1);
         }

      public open val isActive: Boolean
         public open get() {
            var var1: Boolean;
            if (this.getRootCause() == null) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

      public final val isCancelling: Boolean
         public final get() {
            var var1: Boolean;
            if (this.getRootCause() != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

      public final var isCompleting: Boolean
         public final get() {
            var var1: Boolean;
            if (_isCompleting$FU.get(this) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final set(value) {
            _isCompleting$FU.set(this, var1);
         }

      public final val isSealed: Boolean
         public final get() {
            var var1: Boolean;
            if (this.getExceptionsHolder() === JobSupportKt.access$getSEALED$p()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

      public open val list: NodeList
      public final var rootCause: Throwable?
         public final get() {
            return _rootCause$FU.get(this) as java.lang.Throwable;
         }

         public final set(value) {
            _rootCause$FU.set(this, var1);
         }


      init {
         this.list = var1;
         this._isCompleting = var2;
         this._rootCause = var3;
      }

      private fun allocateList(): ArrayList<Throwable> {
         return new ArrayList<>(4);
      }

      public fun addExceptionLocked(exception: Throwable) {
         var var2: java.lang.Throwable = this.getRootCause();
         if (var2 == null) {
            this.setRootCause(var1);
         } else if (var1 != var2) {
            var2 = (java.lang.Throwable)this.getExceptionsHolder();
            if (var2 == null) {
               this.setExceptionsHolder(var1);
            } else if (var2 is java.lang.Throwable) {
               if (var1 === var2) {
                  return;
               }

               var var3: ArrayList = this.allocateList();
               var3.add(var2);
               var3.add(var1);
               this.setExceptionsHolder(var3);
            } else {
               if (var2 !is ArrayList) {
                  var var4: StringBuilder = new StringBuilder();
                  var4.append("State is ");
                  var4.append(var2);
                  throw new IllegalStateException(var4.toString().toString());
               }

               (var2 as ArrayList).add(var1);
            }
         }
      }

      public fun sealLocked(proposedException: Throwable?): List<Throwable> {
         var var3: Any = this.getExceptionsHolder();
         var var2: ArrayList;
         if (var3 == null) {
            var2 = this.allocateList();
         } else if (var3 is java.lang.Throwable) {
            var2 = this.allocateList();
            var2.add(var3);
         } else {
            if (var3 !is ArrayList) {
               var var4: StringBuilder = new StringBuilder();
               var4.append("State is ");
               var4.append(var3);
               throw new IllegalStateException(var4.toString().toString());
            }

            var2 = var3 as ArrayList;
         }

         var3 = this.getRootCause();
         if (var3 != null) {
            var2.add(0, var3);
         }

         if (var1 != null && !(var1 == var3)) {
            var2.add(var1);
         }

         this.setExceptionsHolder(JobSupportKt.access$getSEALED$p());
         return var2;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("Finishing[cancelling=");
         var1.append(this.isCancelling());
         var1.append(", completing=");
         var1.append(this.isCompleting());
         var1.append(", rootCause=");
         var1.append(this.getRootCause());
         var1.append(", exceptions=");
         var1.append(this.getExceptionsHolder());
         var1.append(", list=");
         var1.append(this.getList());
         var1.append(']');
         return var1.toString();
      }
   }

   private inner class SelectOnAwaitCompletionHandler(select: SelectInstance<*>) : JobNode {
      JobSupport this$0;

      private final val select: SelectInstance<*>

      init {
         this.this$0 = var1;
         this.select = var2;
      }

      public override operator fun invoke(cause: Throwable?) {
         var var2: Any = this.this$0.getState$kotlinx_coroutines_core();
         if (var2 !is CompletedExceptionally) {
            var2 = JobSupportKt.unboxState(var2);
         }

         this.select.trySelect(this.this$0, var2);
      }
   }

   private inner class SelectOnJoinCompletionHandler(select: SelectInstance<*>) : JobNode {
      JobSupport this$0;

      private final val select: SelectInstance<*>

      init {
         this.this$0 = var1;
         this.select = var2;
      }

      public override operator fun invoke(cause: Throwable?) {
         this.select.trySelect(this.this$0, Unit.INSTANCE);
      }
   }
}
