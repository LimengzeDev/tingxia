package kotlinx.coroutines.internal

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlinx.atomicfu.AtomicInt
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandlerKt
import kotlinx.coroutines.DefaultExecutorKt
import kotlinx.coroutines.Delay
import kotlinx.coroutines.DisposableHandle

internal class LimitedDispatcher(dispatcher: CoroutineDispatcher, parallelism: Int) : CoroutineDispatcher, Delay {
   @JvmStatic
   private AtomicIntegerFieldUpdater runningWorkers$FU = AtomicIntegerFieldUpdater.newUpdater(LimitedDispatcher.class, "runningWorkers");
   private Delay $$delegate_0;
   @Volatile
   @Volatile
   private int runningWorkers;

   private final val dispatcher: CoroutineDispatcher
   private final val parallelism: Int
   private final val queue: LockFreeTaskQueue<Runnable>
   private final val runningWorkers: AtomicInt
   private final val workerAllocationLock: Any

   init {
      this.dispatcher = var1;
      this.parallelism = var2;
      var var4: Delay;
      if (var1 is Delay) {
         var4 = var1 as Delay;
      } else {
         var4 = null;
      }

      var var3: Delay = var4;
      if (var4 == null) {
         var3 = DefaultExecutorKt.getDefaultDelay();
      }

      this.$$delegate_0 = var3;
      this.queue = new LockFreeTaskQueue<>(false);
      this.workerAllocationLock = new Object();
   }

   private inline fun dispatchInternal(block: Runnable, startWorker: (kotlinx.coroutines.internal.LimitedDispatcher.Worker) -> Unit) {
      this.queue.addLast(var1);
      if (runningWorkers$FU.get(this) < this.parallelism) {
         if (this.tryAllocateWorker()) {
            var1 = this.obtainTaskOrDeallocateWorker();
            if (var1 != null) {
               var2.invoke(new LimitedDispatcher.Worker(this, var1));
            }
         }
      }
   }

   private fun obtainTaskOrDeallocateWorker(): Runnable? {
      while (true) {
         var var2: Runnable = this.queue.removeFirstOrNull();
         if (var2 == null) {
            var var10: Any = this.workerAllocationLock;
            synchronized (this.workerAllocationLock){} // $VF: monitorenter 

            var var10000: java.lang.Throwable;
            label33: {
               var var1: Int;
               var var3: AtomicIntegerFieldUpdater;
               try {
                  var3 = runningWorkers$FU;
                  runningWorkers$FU.decrementAndGet(this);
                  var1 = this.queue.getSize();
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label33;
               }

               if (var1 == 0) {
                  // $VF: monitorexit
                  return null;
               }

               try {
                  var3.incrementAndGet(this);
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break label33;
               }

               // $VF: monitorexit
               continue;
            }

            // $VF: monitorexit
            throw var10000;
         }

         return var2;
      }
   }

   private fun tryAllocateWorker(): Boolean {
      var var3: Any = this.workerAllocationLock;
      synchronized (this.workerAllocationLock){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label28: {
         var var1: Int;
         var var2: Int;
         var var4: AtomicIntegerFieldUpdater;
         try {
            var4 = runningWorkers$FU;
            var1 = runningWorkers$FU.get(this);
            var2 = this.parallelism;
         } catch (java.lang.Throwable var6) {
            var10000 = var6;
            break label28;
         }

         if (var1 >= var2) {
            // $VF: monitorexit
            return false;
         }

         try {
            var4.incrementAndGet(this);
         } catch (java.lang.Throwable var5) {
            var10000 = var5;
            break label28;
         }

         // $VF: monitorexit
         return true;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
   public override suspend fun delay(time: Long) {
      return this.$$delegate_0.delay(var1, var3);
   }

   public override fun dispatch(context: CoroutineContext, block: Runnable) {
      this.queue.addLast(var2);
      if (runningWorkers$FU.get(this) < this.parallelism && this.tryAllocateWorker()) {
         var var3: Runnable = this.obtainTaskOrDeallocateWorker();
         if (var3 != null) {
            this.dispatcher.dispatch(this, new LimitedDispatcher.Worker(this, var3));
         }
      }
   }

   public override fun dispatchYield(context: CoroutineContext, block: Runnable) {
      this.queue.addLast(var2);
      if (runningWorkers$FU.get(this) < this.parallelism && this.tryAllocateWorker()) {
         var var3: Runnable = this.obtainTaskOrDeallocateWorker();
         if (var3 != null) {
            this.dispatcher.dispatchYield(this, new LimitedDispatcher.Worker(this, var3));
         }
      }
   }

   public override fun invokeOnTimeout(timeMillis: Long, block: Runnable, context: CoroutineContext): DisposableHandle {
      return this.$$delegate_0.invokeOnTimeout(var1, var3, var4);
   }

   public override fun limitedParallelism(parallelism: Int): CoroutineDispatcher {
      LimitedDispatcherKt.checkParallelism(var1);
      return if (var1 >= this.parallelism) this else super.limitedParallelism(var1);
   }

   public override fun scheduleResumeAfterDelay(timeMillis: Long, continuation: CancellableContinuation<Unit>) {
      this.$$delegate_0.scheduleResumeAfterDelay(var1, var3);
   }

   private inner class Worker(currentTask: Runnable) : Runnable {
      LimitedDispatcher this$0;

      private final var currentTask: Runnable

      init {
         this.this$0 = var1;
         this.currentTask = var2;
      }

      public override fun run() {
         var var1: Int = 0;

         while (true) {
            label20:
            try {
               this.currentTask.run();
            } catch (java.lang.Throwable var4) {
               CoroutineExceptionHandlerKt.handleCoroutineException(EmptyCoroutineContext.INSTANCE, var4);
               break label20;
            }

            var var3: Runnable = LimitedDispatcher.access$obtainTaskOrDeallocateWorker(this.this$0);
            if (var3 == null) {
               return;
            }

            this.currentTask = var3;
            var var2: Int = var1 + 1;
            var1 += 1;
            if (var2 >= 16) {
               var1 = var2;
               if (LimitedDispatcher.access$getDispatcher$p(this.this$0).isDispatchNeeded(this.this$0)) {
                  LimitedDispatcher.access$getDispatcher$p(this.this$0).dispatch(this.this$0, this);
                  return;
               }
            }
         }
      }
   }
}
