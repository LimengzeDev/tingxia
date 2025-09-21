package kotlinx.coroutines

import kotlin.coroutines.CoroutineContext

interface CoroutineScope {
   public val coroutineContext: CoroutineContext
}
