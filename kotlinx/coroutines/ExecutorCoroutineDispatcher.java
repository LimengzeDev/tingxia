package kotlinx.coroutines

import java.io.Closeable
import java.util.concurrent.Executor
import kotlin.coroutines.AbstractCoroutineContextKey

abstract class ExecutorCoroutineDispatcher : CoroutineDispatcher, Closeable {
   @JvmStatic
   public ExecutorCoroutineDispatcher.Key Key = new ExecutorCoroutineDispatcher.Key(null);

   public abstract val executor: Executor

   public abstract override fun close() {
   }

   companion object Key private constructor() : AbstractCoroutineContextKey(CoroutineDispatcher.Key, <unrepresentable>.INSTANCE) {
   }
}
