package kotlinx.coroutines.scheduling

import java.util.concurrent.Executor
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.ExecutorCoroutineDispatcher

internal open class SchedulerCoroutineDispatcher(corePoolSize: Int, maxPoolSize: Int, idleWorkerKeepAliveNs: Long, schedulerName: String)
   : ExecutorCoroutineDispatcher {
   private final val corePoolSize: Int
   private final var coroutineScheduler: CoroutineScheduler
   public open val executor: Executor
      public open get() {
         return this.coroutineScheduler;
      }

   private final val idleWorkerKeepAliveNs: Long
   private final val maxPoolSize: Int
   private final val schedulerName: String

   open fun SchedulerCoroutineDispatcher() {
      this(0, 0, 0L, null, 15, null);
   }

   init {
      this.corePoolSize = var1;
      this.maxPoolSize = var2;
      this.idleWorkerKeepAliveNs = var3;
      this.schedulerName = var5;
      this.coroutineScheduler = this.createScheduler();
   }

   private fun createScheduler(): CoroutineScheduler {
      return new CoroutineScheduler(this.corePoolSize, this.maxPoolSize, this.idleWorkerKeepAliveNs, this.schedulerName);
   }

   public override fun close() {
      this.coroutineScheduler.close();
   }

   public override fun dispatch(context: CoroutineContext, block: Runnable) {
      CoroutineScheduler.dispatch$default(this.coroutineScheduler, var2, null, false, 6, null);
   }

   internal fun dispatchWithContext(block: Runnable, context: TaskContext, tailDispatch: Boolean) {
      this.coroutineScheduler.dispatch(var1, var2, var3);
   }

   public override fun dispatchYield(context: CoroutineContext, block: Runnable) {
      CoroutineScheduler.dispatch$default(this.coroutineScheduler, var2, null, true, 2, null);
   }

   internal fun restore() {
      this.usePrivateScheduler$kotlinx_coroutines_core();
   }

   internal fun shutdown(timeout: Long) {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.coroutineScheduler.shutdown(var1);
         } catch (java.lang.Throwable var4) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun usePrivateScheduler() {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.coroutineScheduler.shutdown(1000L);
            this.coroutineScheduler = this.createScheduler();
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }
}
