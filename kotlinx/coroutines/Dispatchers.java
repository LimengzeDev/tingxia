package kotlinx.coroutines

import kotlinx.coroutines.internal.MainDispatcherLoader
import kotlinx.coroutines.scheduling.DefaultIoScheduler
import kotlinx.coroutines.scheduling.DefaultScheduler

object Dispatchers private constructor() {
   @JvmStatic
   public Dispatchers INSTANCE = new Dispatchers();

   public final val Default: CoroutineDispatcher = DefaultScheduler.INSTANCE as CoroutineDispatcher
   public final val IO: CoroutineDispatcher = DefaultIoScheduler.INSTANCE as CoroutineDispatcher
   public final val Main: MainCoroutineDispatcher
      public final get() {
         return MainDispatcherLoader.dispatcher;
      }

   public final val Unconfined: CoroutineDispatcher = kotlinx.coroutines.Unconfined.INSTANCE as CoroutineDispatcher


   public fun shutdown() {
      DefaultExecutor.INSTANCE.shutdown();
      DefaultScheduler.INSTANCE.shutdown$kotlinx_coroutines_core();
   }
}
