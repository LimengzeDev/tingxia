package okhttp3.internal.concurrent

import java.util.ArrayList
import java.util.concurrent.CountDownLatch
import java.util.concurrent.RejectedExecutionException
import java.util.logging.Level
import kotlin.jvm.functions.Function0
import okhttp3.internal.Util

class TaskQueue internal constructor(taskRunner: TaskRunner, name: String) {
   internal final var activeTask: Task?
   internal final var cancelActiveTask: Boolean
   internal final val futureTasks: MutableList<Task>
   internal final val name: String
   public final val scheduledTasks: List<Task>
      public final get() {
         label13: {
            var var1: TaskRunner = this.taskRunner;
            synchronized (this.taskRunner){} // $VF: monitorenter 

            try {
               var var2: java.util.List = CollectionsKt.toList(this.futureTasks);
            } catch (java.lang.Throwable var3) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

   internal final var shutdown: Boolean
   internal final val taskRunner: TaskRunner

   init {
      this.taskRunner = var1;
      this.name = var2;
      this.futureTasks = new ArrayList<>();
   }

   public fun cancelAll() {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var6: StringBuilder = new StringBuilder();
         var6.append("Thread ");
         var var5: Thread = Thread.currentThread();
         var6.append(var5.getName());
         var6.append(" MUST NOT hold lock on ");
         var6.append(this);
         throw (new AssertionError(var6.toString())) as java.lang.Throwable;
      } else {
         label43: {
            var var1: TaskRunner = this.taskRunner;
            synchronized (this.taskRunner){} // $VF: monitorenter 

            try {
               if (this.cancelAllAndDecide$okhttp()) {
                  this.taskRunner.kickCoordinator$okhttp(this);
               }
            } catch (java.lang.Throwable var3) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }
   }

   internal fun cancelAllAndDecide(): Boolean {
      var var3: Task = this.activeTask;
      if (this.activeTask != null) {
         if (var3.getCancelable()) {
            this.cancelActiveTask = true;
         }
      }

      var var2: Boolean = false;

      for (int var1 = this.futureTasks.size() - 1; var1 >= 0; var1--) {
         if (this.futureTasks.get(var1).getCancelable()) {
            var3 = this.futureTasks.get(var1);
            if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
               TaskLoggerKt.access$log(var3, this, "canceled");
            }

            this.futureTasks.remove(var1);
            var2 = true;
         }
      }

      return var2;
   }

   public inline fun execute(name: String, delayNanos: Long, cancelable: Boolean, crossinline block: () -> Unit) {
      this.schedule(new Task(var5, var1, var4, var1, var4) {
         final Function0 $block;
         final boolean $cancelable;
         final java.lang.String $name;

         {
            super(var4, var5);
            this.$block = var1;
            this.$name = var2;
            this.$cancelable = var3;
         }

         @Override
         public long runOnce() {
            this.$block.invoke();
            return -1L;
         }
      }, var2);
   }

   public fun idleLatch(): CountDownLatch {
      label55: {
         var var1: TaskRunner = this.taskRunner;
         synchronized (this.taskRunner){} // $VF: monitorenter 

         label52: {
            label51: {
               label50: {
                  try {
                     if (this.activeTask == null && this.futureTasks.isEmpty()) {
                        new CountDownLatch(0);
                        break label52;
                     }

                     if (this.activeTask is TaskQueue.AwaitIdleTask) {
                        var var10: CountDownLatch = (this.activeTask as TaskQueue.AwaitIdleTask).getLatch();
                        break label51;
                     }

                     for (Task var3 : this.futureTasks) {
                        if (var3 is TaskQueue.AwaitIdleTask) {
                           var var7: CountDownLatch = (var3 as TaskQueue.AwaitIdleTask).getLatch();
                           break label50;
                        }
                     }

                     var var8: TaskQueue.AwaitIdleTask = new TaskQueue.AwaitIdleTask();
                     if (this.scheduleAndDecide$okhttp(var8, 0L, false)) {
                        this.taskRunner.kickCoordinator$okhttp(this);
                     }

                     var var9: CountDownLatch = var8.getLatch();
                  } catch (java.lang.Throwable var4) {
                     // $VF: monitorexit
                  }

                  // $VF: monitorexit
               }

               // $VF: monitorexit
            }

            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public inline fun schedule(name: String, delayNanos: Long, crossinline block: () -> Long) {
      this.schedule(new Task(var4, var1, var1) {
         final Function0 $block;
         final java.lang.String $name;

         {
            super(var3, false, 2, null);
            this.$block = var1;
            this.$name = var2;
         }

         @Override
         public long runOnce() {
            return (this.$block.invoke() as java.lang.Number).longValue();
         }
      }, var2);
   }

   public fun schedule(task: Task, delayNanos: Long) {
      var var4: TaskRunner;
      label41: {
         var4 = this.taskRunner;
         synchronized (this.taskRunner) {
            if (this.shutdown) {
               if (!var1.getCancelable()) {
                  if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                     TaskLoggerKt.access$log(var1, this, "schedule failed (queue is shutdown)");
                  }

                  throw (new RejectedExecutionException()) as java.lang.Throwable;
               }

               if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                  TaskLoggerKt.access$log(var1, this, "schedule canceled (queue is shutdown)");
               }
               break label41;
            }

            if (this.scheduleAndDecide$okhttp(var1, var2, false)) {
               this.taskRunner.kickCoordinator$okhttp(this);
            }
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   internal fun scheduleAndDecide(task: Task, delayNanos: Long, recurrence: Boolean): Boolean {
      var1.initQueue$okhttp(this);
      var var8: Long = this.taskRunner.getBackend().nanoTime();
      var var10: Long = var8 + var2;
      var var5: Int = this.futureTasks.indexOf(var1);
      if (var5 != -1) {
         if (var1.getNextExecuteNanoTime$okhttp() <= var10) {
            if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
               TaskLoggerKt.access$log(var1, this, "already scheduled");
            }

            return false;
         }

         this.futureTasks.remove(var5);
      }

      var1.setNextExecuteNanoTime$okhttp(var10);
      if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
         var var16: java.lang.String;
         if (var4) {
            var var12: StringBuilder = new StringBuilder();
            var12.append("run again after ");
            var12.append(TaskLoggerKt.formatDuration(var10 - var8));
            var16 = var12.toString();
         } else {
            var var17: StringBuilder = new StringBuilder();
            var17.append("scheduled after ");
            var17.append(TaskLoggerKt.formatDuration(var10 - var8));
            var16 = var17.toString();
         }

         TaskLoggerKt.access$log(var1, this, var16);
      }

      var var18: java.util.Iterator = this.futureTasks.iterator();
      var5 = 0;

      while (true) {
         if (!var18.hasNext()) {
            var5 = -1;
            break;
         }

         var var6: Boolean;
         if ((var18.next() as Task).getNextExecuteNanoTime$okhttp() - var8 > var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (var6) {
            break;
         }

         var5++;
      }

      var var15: Int = var5;
      if (var5 == -1) {
         var15 = this.futureTasks.size();
      }

      this.futureTasks.add(var15, var1);
      var4 = false;
      if (var15 == 0) {
         var4 = true;
      }

      return var4;
   }

   public fun shutdown() {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Thread ");
         var var6: Thread = Thread.currentThread();
         var5.append(var6.getName());
         var5.append(" MUST NOT hold lock on ");
         var5.append(this);
         throw (new AssertionError(var5.toString())) as java.lang.Throwable;
      } else {
         label43: {
            var var1: TaskRunner = this.taskRunner;
            synchronized (this.taskRunner){} // $VF: monitorenter 

            try {
               this.shutdown = true;
               if (this.cancelAllAndDecide$okhttp()) {
                  this.taskRunner.kickCoordinator$okhttp(this);
               }
            } catch (java.lang.Throwable var3) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }
   }

   public override fun toString(): String {
      return this.name;
   }

   private class AwaitIdleTask : Task {
      public final val latch: CountDownLatch

      init {
         var var1: StringBuilder = new StringBuilder();
         var1.append(Util.okHttpName);
         var1.append(" awaitIdle");
         super(var1.toString(), false);
         this.latch = new CountDownLatch(1);
      }

      public override fun runOnce(): Long {
         this.latch.countDown();
         return -1L;
      }
   }
}
