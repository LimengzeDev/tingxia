package kotlinx.coroutines

import kotlinx.coroutines.scheduling.CoroutineScheduler

internal fun createEventLoop(): EventLoop {
   return new BlockingEventLoop(Thread.currentThread());
}

internal fun Thread.isIoDispatcherThread(): Boolean {
   return var0 is CoroutineScheduler.Worker && (var0 as CoroutineScheduler.Worker).isIo();
}

internal inline fun platformAutoreleasePool(crossinline block: () -> Unit) {
   var0.invoke();
}

public fun processNextEventInCurrentThread(): Long {
   var var2: EventLoop = ThreadLocalEventLoop.INSTANCE.currentOrNull$kotlinx_coroutines_core();
   var var0: Long;
   if (var2 != null) {
      var0 = var2.processNextEvent();
   } else {
      var0 = java.lang.Long.MAX_VALUE;
   }

   return var0;
}

internal fun runSingleTaskFromCurrentSystemDispatcher(): Long {
   var var0: Thread = Thread.currentThread();
   if (var0 is CoroutineScheduler.Worker) {
      return (var0 as CoroutineScheduler.Worker).runSingleTask();
   } else {
      var var1: StringBuilder = new StringBuilder();
      var1.append("Expected CoroutineScheduler.Worker, but got ");
      var1.append(var0);
      throw new IllegalStateException(var1.toString());
   }
}

