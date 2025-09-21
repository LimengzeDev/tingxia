package kotlinx.coroutines

@JvmSynthetic
// $VF: Class flags could not be determined
internal class ThreadPoolDispatcherKt__MultithreadedDispatchers_commonKt {
   @JvmStatic
   public fun newSingleThreadContext(name: String): ExecutorCoroutineDispatcher {
      return ThreadPoolDispatcherKt.newFixedThreadPoolContext(1, var0);
   }
}
