package kotlinx.coroutines

import kotlin.coroutines.Continuation

private class ResumeAwaitOnCompletion<T>(continuation: CancellableContinuationImpl<Any>) : JobNode {
   private final val continuation: CancellableContinuationImpl<Any>

   init {
      this.continuation = var1;
   }

   public override operator fun invoke(cause: Throwable?) {
      var var4: Any = this.getJob().getState$kotlinx_coroutines_core();
      if (DebugKt.getASSERTIONS_ENABLED() && !(var4 is Incomplete xor true)) {
         throw new AssertionError();
      } else {
         if (var4 is CompletedExceptionally) {
            var var2: Continuation = this.continuation;
            var var3: Result.Companion = Result.Companion;
            var2.resumeWith(Result.constructor-impl(ResultKt.createFailure((var4 as CompletedExceptionally).cause)));
         } else {
            var var5: Continuation = this.continuation;
            var var6: Result.Companion = Result.Companion;
            var5.resumeWith(Result.constructor-impl(JobSupportKt.unboxState(var4)));
         }
      }
   }
}
