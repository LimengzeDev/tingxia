package kotlinx.coroutines.flow.internal

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

private object NoOpContinuation private constructor() : Continuation<Object> {
   @JvmStatic
   public NoOpContinuation INSTANCE = new NoOpContinuation();

   public open val context: CoroutineContext = EmptyCoroutineContext.INSTANCE as CoroutineContext


   public override fun resumeWith(result: Result<Any?>) {
   }
}
