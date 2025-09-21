package kotlinx.coroutines.scheduling

import java.util.concurrent.Executor
import java.util.concurrent.RejectedExecutionException
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.DefaultExecutor
import kotlinx.coroutines.ExecutorCoroutineDispatcher

internal open class ExperimentalCoroutineDispatcher(corePoolSize: Int, maxPoolSize: Int, idleWorkerKeepAliveNs: Long, schedulerName: String) : ExecutorCoroutineDispatcher() {
   private final val corePoolSize: Int
   private final var coroutineScheduler: CoroutineScheduler
   public open val executor: Executor
      public open get() {
         return this.coroutineScheduler;
      }

   private final val idleWorkerKeepAliveNs: Long
   private final val maxPoolSize: Int
   private final val schedulerName: String

   init {
      this.corePoolSize = var1;
      this.maxPoolSize = var2;
      this.idleWorkerKeepAliveNs = var3;
      this.schedulerName = var5;
      this.coroutineScheduler = this.createScheduler();
   }

   public constructor(corePoolSize: Int, maxPoolSize: Int, schedulerName: String) : this(var1, var2, TasksKt.IDLE_WORKER_KEEP_ALIVE_NS, var3)
   private fun createScheduler(): CoroutineScheduler {
      return new CoroutineScheduler(this.corePoolSize, this.maxPoolSize, this.idleWorkerKeepAliveNs, this.schedulerName);
   }

   public fun blocking(parallelism: Int): CoroutineDispatcher {
      var var2: Boolean;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return new LimitingDispatcher(this, var1, null, 1);
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Expected positive parallelism level, but have ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   public override fun close() {
      this.coroutineScheduler.close();
   }

   public override fun dispatch(context: CoroutineContext, block: Runnable) {
      try {
         CoroutineScheduler.dispatch$default(this.coroutineScheduler, var2, null, false, 6, null);
      } catch (RejectedExecutionException var4) {
         DefaultExecutor.INSTANCE.dispatch(var1, var2);
      }
   }

   internal fun dispatchWithContext(block: Runnable, context: TaskContext, tailDispatch: Boolean) {
      try {
         this.coroutineScheduler.dispatch(var1, var2, var3);
      } catch (RejectedExecutionException var5) {
         DefaultExecutor.INSTANCE.enqueue(this.coroutineScheduler.createTask(var1, var2));
      }
   }

   public override fun dispatchYield(context: CoroutineContext, block: Runnable) {
      try {
         CoroutineScheduler.dispatch$default(this.coroutineScheduler, var2, null, true, 2, null);
      } catch (RejectedExecutionException var4) {
         DefaultExecutor.INSTANCE.dispatchYield(var1, var2);
      }
   }

   public fun limited(parallelism: Int): CoroutineDispatcher {
      var var2: Boolean;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         if (var1 <= this.corePoolSize) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            return new LimitingDispatcher(this, var1, null, 0);
         } else {
            var var6: StringBuilder = new StringBuilder();
            var6.append("Expected parallelism level lesser than core pool size (");
            var6.append(this.corePoolSize);
            var6.append("), but have ");
            var6.append(var1);
            throw new IllegalArgumentException(var6.toString().toString());
         }
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("Expected positive parallelism level, but have ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString().toString());
      }
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append(super.toString());
      var1.append("[scheduler = ");
      var1.append(this.coroutineScheduler);
      var1.append(']');
      return var1.toString();
   }
}
