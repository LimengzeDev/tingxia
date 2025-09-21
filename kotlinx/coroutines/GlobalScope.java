package kotlinx.coroutines

import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

object GlobalScope private constructor() : CoroutineScope {
   @JvmStatic
   public GlobalScope INSTANCE = new GlobalScope();

   public open val coroutineContext: CoroutineContext
      public open get() {
         return EmptyCoroutineContext.INSTANCE;
      }


}
