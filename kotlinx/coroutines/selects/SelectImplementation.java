package kotlinx.coroutines.selects

import java.util.ArrayList
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.CancelHandler
import kotlinx.coroutines.CancelHandlerBase
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DisposableHandle
import kotlinx.coroutines.internal.Segment
import kotlinx.coroutines.internal.StackTraceRecoveryKt

internal open class SelectImplementation<R>(context: CoroutineContext) : CancelHandler, SelectBuilder<R>, SelectInstanceInternal<R> {
   @JvmStatic
   private AtomicReferenceFieldUpdater state$FU = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state");
   @Volatile
   @Volatile
   private Object state;

   private final var clauses: MutableList<kotlinx.coroutines.selects.SelectImplementation.ClauseData>?
   public open val context: CoroutineContext
   private final var disposableHandleOrSegment: Any?
   private final val inRegistrationPhase: Boolean
      private final get() {
         var var2: Any = state$FU.get(this);
         var var1: Boolean;
         if (var2 != SelectKt.access$getSTATE_REG$p() && var2 !is java.util.List) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

   private final var indexInSegment: Int
   private final var internalResult: Any?
   private final val isCancelled: Boolean
      private final get() {
         var var1: Boolean;
         if (state$FU.get(this) === SelectKt.access$getSTATE_CANCELLED$p()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   private final val isSelected: Boolean
      private final get() {
         return state$FU.get(this) is SelectImplementation.ClauseData;
      }

   private final val state: AtomicRef<Any>

   init {
      this.context = var1;
      this.state = SelectKt.access$getSTATE_REG$p();
      this.clauses = new ArrayList<>(2);
      this.indexInSegment = -1;
      this.internalResult = SelectKt.access$getNO_RESULT$p();
   }

   private fun checkClauseObject(clauseObject: Any) {
      var var6: Boolean;
      label38: {
         var var5: java.util.List = this.clauses;
         var var7: java.lang.Iterable = var5;
         if (var5 !is java.util.Collection || !(var5 as java.util.Collection).isEmpty()) {
            var var8: java.util.Iterator = var7.iterator();

            while (var8.hasNext()) {
               if ((var8.next() as SelectImplementation.ClauseData).clauseObject === var1) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               if (var6) {
                  var6 = false;
                  break label38;
               }
            }
         }

         var6 = true;
      }

      if (!var6) {
         var var9: StringBuilder = new StringBuilder();
         var9.append("Cannot use select clauses on the same object: ");
         var9.append(var1);
         throw new IllegalStateException(var9.toString().toString());
      }
   }

   private fun cleanup(selectedClause: kotlinx.coroutines.selects.SelectImplementation.ClauseData) {
      if (DebugKt.getASSERTIONS_ENABLED() && !(state$FU.get(this) == var1)) {
         throw new AssertionError();
      } else if (this.clauses != null) {
         for (SelectImplementation.ClauseData var4 : this.clauses) {
            if (var4 != var1) {
               var4.dispose();
            }
         }

         state$FU.set(this, SelectKt.access$getSTATE_COMPLETED$p());
         this.internalResult = SelectKt.access$getNO_RESULT$p();
         this.clauses = null;
      }
   }

   private suspend fun complete(): Any {
      if (DebugKt.getASSERTIONS_ENABLED() && !this.isSelected()) {
         throw new AssertionError();
      } else {
         var var2: Any = state$FU.get(this);
         var var3: SelectImplementation.ClauseData = var2 as SelectImplementation.ClauseData;
         var2 = this.internalResult;
         this.cleanup(var3);
         return if (!DebugKt.getRECOVER_STACK_TRACES())
            var3.invokeBlock(var3.processResult(var2), var1)
            else
            this.processResultAndInvokeBlockRecoveringException(var3, var2, var1);
      }
   }

   private suspend fun doSelectSuspend(): Any {
      label34: {
         if (var1 is <unrepresentable>) {
            var var3: <unrepresentable> = var1 as <unrepresentable>;
            if ((var1.label and Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var1 = var3;
               break label34;
            }
         }

         var1 = new ContinuationImpl(this, var1) {
            Object L$0;
            int label;
            Object result;
            final SelectImplementation<R> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return SelectImplementation.access$doSelectSuspend(this.this$0, this);
            }
         };
      }

      var var8: SelectImplementation = (SelectImplementation)var1.result;
      var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      if (var1.label != 0) {
         if (var1.label != 1) {
            if (var1.label != 2) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.throwOnFailure(var8);
            return var8;
         }

         var var4: SelectImplementation = var1.L$0 as SelectImplementation;
         ResultKt.throwOnFailure(var8);
         var8 = var4;
      } else {
         ResultKt.throwOnFailure(var8);
         var1.L$0 = this;
         var1.label = 1;
         if (this.waitUntilSelected(var1) === var5) {
            return var5;
         }

         var8 = this;
      }

      var1.L$0 = null;
      var1.label = 2;
      var8 = (SelectImplementation)var8.complete(var1);
      return if (var8 === var5) var5 else var8;
   }

   private fun findClause(clauseObject: Any): kotlinx.coroutines.selects.SelectImplementation.ClauseData? {
      var var4: Any = null;
      if (this.clauses == null) {
         return null;
      } else {
         var var5: java.util.Iterator = this.clauses.iterator();

         var var2: Boolean;
         var var6: Any;
         do {
            var6 = (SelectImplementation.ClauseData)var4;
            if (!var5.hasNext()) {
               break;
            }

            var6 = (SelectImplementation.ClauseData)var5.next();
            if (var6.clauseObject === var1) {
               var2 = true;
            } else {
               var2 = false;
            }
         } while (!var2);

         var6 = var6;
         if (var6 != null) {
            return var6;
         } else {
            var var8: StringBuilder = new StringBuilder();
            var8.append("Clause with object ");
            var8.append(var1);
            var8.append(" is not found");
            throw new IllegalStateException(var8.toString().toString());
         }
      }
   }

   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   private suspend fun processResultAndInvokeBlockRecoveringException(clause: kotlinx.coroutines.selects.SelectImplementation.ClauseData, internalResult: Any?): Any {
      label53: {
         if (var3 is <unrepresentable>) {
            var var5: <unrepresentable> = var3 as <unrepresentable>;
            if ((var3.label and Integer.MIN_VALUE) != 0) {
               var5.label += Integer.MIN_VALUE;
               var3 = var5;
               break label53;
            }
         }

         var3 = new ContinuationImpl(this, var3) {
            int label;
            Object result;
            final SelectImplementation<R> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return SelectImplementation.access$processResultAndInvokeBlockRecoveringException(this.this$0, null, null, this);
            }
         };
      }

      var var10000: java.lang.Throwable;
      var var18: Any = var3.result;
      var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      label46:
      if (var3.label != 0) {
         if (var3.label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            ResultKt.throwOnFailure(var18);
         } catch (java.lang.Throwable var7) {
            var10000 = var7;
            break label46;
         }

         return var18;
      } else {
         label133: {
            ResultKt.throwOnFailure(var18);

            try {
               var2 = var1.processResult(var2);
               var3.label = 1;
               var2 = var1.invokeBlock(var2, var3);
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label133;
            }

            if (var2 === var6) {
               return var6;
            }

            return var2;
         }
      }

      if (!DebugKt.getRECOVER_STACK_TRACES()) {
         throw var10000;
      } else if (var3 !is CoroutineStackFrame) {
         throw var10000;
      } else {
         throw StackTraceRecoveryKt.access$recoverFromStackFrame(var10000, var3);
      }
   }

   private fun reregisterClause(clauseObject: Any) {
      var1 = this.findClause(var1);
      var1.disposableHandleOrSegment = null;
      var1.indexInSegment = -1;
      this.register(var1, true);
   }

   private fun trySelectInternal(clauseObject: Any, internalResult: Any?): Int {
      while (true) {
         var var6: AtomicReferenceFieldUpdater = state$FU;
         var var5: Any = state$FU.get(this);
         if (var5 is CancellableContinuation) {
            var var7: SelectImplementation.ClauseData = this.findClause(var1);
            if (var7 != null) {
               var var4: Function1 = var7.createOnCancellationAction(this, var2);
               if (var6.compareAndSet(this, var5, var7)) {
                  var1 = var5 as CancellableContinuation;
                  this.internalResult = var2;
                  if (SelectKt.access$tryResume(var1, var4)) {
                     return 0;
                  }

                  this.internalResult = null;
                  return 2;
               }
            }
         } else {
            var var3: Boolean;
            if (var5 == SelectKt.access$getSTATE_COMPLETED$p()) {
               var3 = true;
            } else {
               var3 = var5 is SelectImplementation.ClauseData;
            }

            if (var3) {
               return 3;
            }

            if (var5 == SelectKt.access$getSTATE_CANCELLED$p()) {
               return 2;
            }

            if (var5 == SelectKt.access$getSTATE_REG$p()) {
               if (var6.compareAndSet(this, var5, CollectionsKt.listOf(var1))) {
                  return 1;
               }
            } else {
               if (var5 is java.util.List) {
                  if (!var6.compareAndSet(this, var5, CollectionsKt.plus(var5 as java.util.Collection<? extends CancellableContinuation>, var1))) {
                     continue;
                  }

                  return 1;
               }

               var var8: StringBuilder = new StringBuilder();
               var8.append("Unexpected state: ");
               var8.append(var5);
               throw new IllegalStateException(var8.toString().toString());
            }
         }
      }
   }

   fun `update$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Any, var3: Any) {
      var var4: Any;
      do {
         var4 = var1.get(var3);
      } while (!var1.compareAndSet(var3, var4, var2.invoke(var4)));
   }

   private suspend fun waitUntilSelected() {
      var var4: CancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      var4.initCancellability();
      var var2: CancellableContinuation = var4;
      var var3: AtomicReferenceFieldUpdater = access$getState$FU$p();

      label40:
      while (true) {
         var var5: Any = var3.get(this);
         if (var5 === SelectKt.access$getSTATE_REG$p()) {
            if (access$getState$FU$p().compareAndSet(this, var5, var2)) {
               var2.invokeOnCancellation(this as CancelHandlerBase);
               break;
            }
         } else {
            if (var5 is java.util.List) {
               if (!access$getState$FU$p().compareAndSet(this, var5, SelectKt.access$getSTATE_REG$p())) {
                  continue;
               }

               var var6: java.util.List = var5 as java.util.List;
               var5 = (var5 as java.lang.Iterable).iterator();

               while (true) {
                  if (!var5.hasNext()) {
                     continue label40;
                  }

                  access$reregisterClause(this, var5.next());
               }
            }

            if (var5 !is SelectImplementation.ClauseData) {
               var var7: StringBuilder = new StringBuilder();
               var7.append("unexpected state: ");
               var7.append(var5);
               throw new IllegalStateException(var7.toString().toString());
            }

            var2.resume(Unit.INSTANCE, (var5 as SelectImplementation.ClauseData).createOnCancellationAction(this, access$getInternalResult$p(this)));
            break;
         }
      }

      var var8: Any = var4.getResult();
      if (var8 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return if (var8 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var8 else Unit.INSTANCE;
   }

   public override fun disposeOnCompletion(disposableHandle: DisposableHandle) {
      this.disposableHandleOrSegment = var1;
   }

   internal open suspend fun doSelect(): Any {
      return doSelect$suspendImpl(this, var1);
   }

   public override operator fun invoke(cause: Throwable?) {
      var var2: AtomicReferenceFieldUpdater = state$FU;

      do {
         var3 = var2.get(this);
         if (var3 === SelectKt.access$getSTATE_COMPLETED$p()) {
            return;
         }
      } while (!var2.compareAndSet(this, var3, SelectKt.access$getSTATE_CANCELLED$p()));

      if (this.clauses != null) {
         var var5: java.util.Iterator = this.clauses.iterator();

         while (var5.hasNext()) {
            (var5.next() as SelectImplementation.ClauseData).dispose();
         }

         this.internalResult = SelectKt.access$getNO_RESULT$p();
         this.clauses = null;
      }
   }

   public override operator fun SelectClause0.invoke(block: (Continuation<Any>) -> Any?) {
      register$default(
         this,
         new SelectImplementation.ClauseData(
            this,
            (Function3<Object, ? super SelectInstance<?>, Object, Unit>)var1.getClauseObject(),
            var1.getRegFunc(),
            var1.getProcessResFunc(),
            SelectKt.getPARAM_CLAUSE_0(),
            var2,
            var1.getOnCancellationConstructor()
         ),
         false,
         1,
         null
      );
   }

   public override operator fun <Q> SelectClause1<Q>.invoke(block: (Q, Continuation<Any>) -> Any?) {
      register$default(
         this,
         new SelectImplementation.ClauseData(
            this,
            (Function3<Object, ? super SelectInstance<?>, Object, Unit>)var1.getClauseObject(),
            var1.getRegFunc(),
            var1.getProcessResFunc(),
            null,
            var2,
            var1.getOnCancellationConstructor()
         ),
         false,
         1,
         null
      );
   }

   public override operator fun <P, Q> SelectClause2<P, Q>.invoke(param: P, block: (Q, Continuation<Any>) -> Any?) {
      register$default(
         this,
         new SelectImplementation.ClauseData(
            this,
            (Function3<Object, ? super SelectInstance<?>, Object, Unit>)var1.getClauseObject(),
            var1.getRegFunc(),
            var1.getProcessResFunc(),
            var2,
            var3,
            var1.getOnCancellationConstructor()
         ),
         false,
         1,
         null
      );
   }

   override fun <P, Q> invoke(var1: SelectClause2<? super P, ? extends Q>, var2: (Q?, Continuation<? super R>?) -> Any) {
      SelectBuilder.DefaultImpls.invoke(this, var1, var2);
   }

   public override fun invokeOnCancellation(segment: Segment<*>, index: Int) {
      this.disposableHandleOrSegment = var1;
      this.indexInSegment = var2;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Replaced with the same extension function", replaceWith = @ReplaceWith(expression = "onTimeout", imports = ["kotlinx.coroutines.selects.onTimeout"]))
   override fun onTimeout(var1: Long, var3: (Continuation<? super R>?) -> Any) {
      SelectBuilder.DefaultImpls.onTimeout(this, var1, var3);
   }

   internal fun kotlinx.coroutines.selects.SelectImplementation.ClauseData.register(reregister: Boolean) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var3: Boolean;
         if (state$FU.get(this) != SelectKt.access$getSTATE_CANCELLED$p()) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      var var4: AtomicReferenceFieldUpdater = state$FU;
      if (state$FU.get(this) !is SelectImplementation.ClauseData) {
         if (!var2) {
            this.checkClauseObject(var1.clauseObject);
         }

         if (var1.tryRegisterAsWaiter(this)) {
            if (!var2) {
               var var5: java.util.List = this.clauses;
               var5.add(var1);
            }

            var1.disposableHandleOrSegment = this.disposableHandleOrSegment;
            var1.indexInSegment = this.indexInSegment;
            this.disposableHandleOrSegment = null;
            this.indexInSegment = -1;
         } else {
            var4.set(this, var1);
         }
      }
   }

   public override fun selectInRegistrationPhase(internalResult: Any?) {
      this.internalResult = var1;
   }

   public override fun trySelect(clauseObject: Any, result: Any?): Boolean {
      var var3: Boolean;
      if (this.trySelectInternal(var1, var2) == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public fun trySelectDetailed(clauseObject: Any, result: Any?): TrySelectDetailedResult {
      return SelectKt.access$TrySelectDetailedResult(this.trySelectInternal(var1, var2));
   }

   internal inner class ClauseData(clauseObject: Any,
      regFunc: (Any, SelectInstance<*>, Any?) -> Unit,
      processResFunc: (Any, Any?, Any?) -> Any?,
      param: Any?,
      block: Any,
      onCancellationConstructor: ((SelectInstance<*>, Any?, Any?) -> (Throwable) -> Unit)?
   ) {
      SelectImplementation<R> this$0;

      private final val block: Any
      public final val clauseObject: Any
      public final var disposableHandleOrSegment: Any?
         private set
      public final var indexInSegment: Int
         private set
      public final val onCancellationConstructor: ((SelectInstance<*>, Any?, Any?) -> (Throwable) -> Unit)?
      private final val param: Any?
      private final val processResFunc: (Any, Any?, Any?) -> Any?
      private final val regFunc: (Any, SelectInstance<*>, Any?) -> Unit

      init {
         this.this$0 = var1;
         this.clauseObject = var2;
         this.regFunc = var3;
         this.processResFunc = var4;
         this.param = var5;
         this.block = var6;
         this.onCancellationConstructor = var7;
         this.indexInSegment = -1;
      }

      public fun createOnCancellationAction(select: SelectInstance<*>, internalResult: Any?): ((Throwable) -> Unit)? {
         var var4: Function1;
         if (this.onCancellationConstructor != null) {
            var4 = this.onCancellationConstructor.invoke(var1, this.param, var2);
         } else {
            var4 = null;
         }

         return var4;
      }

      public fun dispose() {
         var var1: Boolean = this.disposableHandleOrSegment is Segment;
         var var2: DisposableHandle = null;
         if (var1) {
            (this.disposableHandleOrSegment as Segment).onCancellation(this.indexInSegment, null, this.this$0.getContext());
         } else {
            if (this.disposableHandleOrSegment is DisposableHandle) {
               var2 = this.disposableHandleOrSegment as DisposableHandle;
            }

            if (var2 != null) {
               var2.dispose();
            }
         }
      }

      public suspend fun invokeBlock(argument: Any?): Any {
         var var3: Any = this.block;
         if (this.param === SelectKt.getPARAM_CLAUSE_0()) {
            return (var3 as Function1).invoke(var2);
         } else {
            return (var3 as Function2).invoke(var1, var2);
         }
      }

      public fun processResult(result: Any?): Any? {
         return this.processResFunc.invoke(this.clauseObject, this.param, var1);
      }

      public fun tryRegisterAsWaiter(select: SelectImplementation<Any>): Boolean {
         var var4: Boolean = DebugKt.getASSERTIONS_ENABLED();
         var var3: Boolean = false;
         if (var4) {
            var var2: Boolean;
            if (!SelectImplementation.access$getInRegistrationPhase(var1) && !SelectImplementation.access$isCancelled(var1)) {
               var2 = false;
            } else {
               var2 = true;
            }

            if (!var2) {
               throw new AssertionError();
            }
         }

         if (DebugKt.getASSERTIONS_ENABLED()) {
            var var5: Boolean;
            if (SelectImplementation.access$getInternalResult$p(var1) === SelectKt.access$getNO_RESULT$p()) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (!var5) {
               throw new AssertionError();
            }
         }

         this.regFunc.invoke(this.clauseObject, var1, this.param);
         if (SelectImplementation.access$getInternalResult$p(var1) === SelectKt.access$getNO_RESULT$p()) {
            var3 = true;
         }

         return var3;
      }
   }
}
