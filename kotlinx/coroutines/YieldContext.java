package kotlinx.coroutines

import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.CoroutineContext

internal class YieldContext : AbstractCoroutineContextElement(Key) {
   @JvmStatic
   public YieldContext.Key Key = new YieldContext.Key(null);

   public final var dispatcherWasUnconfined: Boolean
      private set


   companion object Key private constructor() : CoroutineContext.Key<YieldContext> {
   }
}
