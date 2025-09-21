package okhttp3.internal.concurrent

import java.util.ArrayList
import java.util.concurrent.SynchronousQueue
import java.util.concurrent.ThreadFactory
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import java.util.logging.Logger
import okhttp3.internal.Util

class TaskRunner(backend: okhttp3.internal.concurrent.TaskRunner.Backend) {
   @JvmStatic
   public TaskRunner.Companion Companion = new TaskRunner.Companion(null);
   @JvmStatic
   public TaskRunner INSTANCE;
   @JvmStatic
   private Logger logger;

   public final val backend: okhttp3.internal.concurrent.TaskRunner.Backend
   private final val busyQueues: MutableList<TaskQueue>
   private final var coordinatorWaiting: Boolean
   private final var coordinatorWakeUpAt: Long
   private final var nextQueueName: Int
   private final val readyQueues: MutableList<TaskQueue>
   private final val runnable: Runnable

   @JvmStatic
   fun {
      var var0: StringBuilder = new StringBuilder();
      var0.append(Util.okHttpName);
      var0.append(" TaskRunner");
      INSTANCE = new TaskRunner(new TaskRunner.RealBackend(Util.threadFactory(var0.toString(), true)));
      var var1: Logger = Logger.getLogger(TaskRunner.class.getName());
      logger = var1;
   }

   init {
      this.backend = var1;
      this.nextQueueName = 10000;
      this.busyQueues = new ArrayList<>();
      this.readyQueues = new ArrayList<>();
      this.runnable = new Runnable(this) {
         final TaskRunner this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield okhttp3/internal/concurrent/TaskRunner$runnable$1.this$0 Lokhttp3/internal/concurrent/TaskRunner;
            // 04: astore 7
            // 06: aload 7
            // 08: monitorenter
            // 09: aload 0
            // 0a: getfield okhttp3/internal/concurrent/TaskRunner$runnable$1.this$0 Lokhttp3/internal/concurrent/TaskRunner;
            // 0d: invokevirtual okhttp3/internal/concurrent/TaskRunner.awaitTaskToRun ()Lokhttp3/internal/concurrent/Task;
            // 10: astore 6
            // 12: aload 7
            // 14: monitorexit
            // 15: aload 6
            // 17: ifnull f7
            // 1a: aload 6
            // 1c: invokevirtual okhttp3/internal/concurrent/Task.getQueue$okhttp ()Lokhttp3/internal/concurrent/TaskQueue;
            // 1f: astore 7
            // 21: aload 7
            // 23: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
            // 26: ldc2_w -1
            // 29: lstore 1
            // 2a: getstatic okhttp3/internal/concurrent/TaskRunner.Companion Lokhttp3/internal/concurrent/TaskRunner$Companion;
            // 2d: invokevirtual okhttp3/internal/concurrent/TaskRunner$Companion.getLogger ()Ljava/util/logging/Logger;
            // 30: getstatic java/util/logging/Level.FINE Ljava/util/logging/Level;
            // 33: invokevirtual java/util/logging/Logger.isLoggable (Ljava/util/logging/Level;)Z
            // 36: istore 5
            // 38: iload 5
            // 3a: ifeq 54
            // 3d: aload 7
            // 3f: invokevirtual okhttp3/internal/concurrent/TaskQueue.getTaskRunner$okhttp ()Lokhttp3/internal/concurrent/TaskRunner;
            // 42: invokevirtual okhttp3/internal/concurrent/TaskRunner.getBackend ()Lokhttp3/internal/concurrent/TaskRunner$Backend;
            // 45: invokeinterface okhttp3/internal/concurrent/TaskRunner$Backend.nanoTime ()J 1
            // 4a: lstore 1
            // 4b: aload 6
            // 4d: aload 7
            // 4f: ldc "starting"
            // 51: invokestatic okhttp3/internal/concurrent/TaskLoggerKt.access$log (Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Ljava/lang/String;)V
            // 54: aload 0
            // 55: getfield okhttp3/internal/concurrent/TaskRunner$runnable$1.this$0 Lokhttp3/internal/concurrent/TaskRunner;
            // 58: aload 6
            // 5a: invokestatic okhttp3/internal/concurrent/TaskRunner.access$runTask (Lokhttp3/internal/concurrent/TaskRunner;Lokhttp3/internal/concurrent/Task;)V
            // 5d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
            // 60: astore 8
            // 62: iload 5
            // 64: ifeq 00
            // 67: aload 7
            // 69: invokevirtual okhttp3/internal/concurrent/TaskQueue.getTaskRunner$okhttp ()Lokhttp3/internal/concurrent/TaskRunner;
            // 6c: invokevirtual okhttp3/internal/concurrent/TaskRunner.getBackend ()Lokhttp3/internal/concurrent/TaskRunner$Backend;
            // 6f: invokeinterface okhttp3/internal/concurrent/TaskRunner$Backend.nanoTime ()J 1
            // 74: lstore 3
            // 75: new java/lang/StringBuilder
            // 78: dup
            // 79: invokespecial java/lang/StringBuilder.<init> ()V
            // 7c: astore 8
            // 7e: aload 8
            // 80: ldc "finished run in "
            // 82: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
            // 85: pop
            // 86: aload 8
            // 88: lload 3
            // 89: lload 1
            // 8a: lsub
            // 8b: invokestatic okhttp3/internal/concurrent/TaskLoggerKt.formatDuration (J)Ljava/lang/String;
            // 8e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
            // 91: pop
            // 92: aload 6
            // 94: aload 7
            // 96: aload 8
            // 98: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
            // 9b: invokestatic okhttp3/internal/concurrent/TaskLoggerKt.access$log (Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Ljava/lang/String;)V
            // 9e: goto 00
            // a1: astore 8
            // a3: aload 0
            // a4: getfield okhttp3/internal/concurrent/TaskRunner$runnable$1.this$0 Lokhttp3/internal/concurrent/TaskRunner;
            // a7: invokevirtual okhttp3/internal/concurrent/TaskRunner.getBackend ()Lokhttp3/internal/concurrent/TaskRunner$Backend;
            // aa: aload 0
            // ab: checkcast java/lang/Runnable
            // ae: invokeinterface okhttp3/internal/concurrent/TaskRunner$Backend.execute (Ljava/lang/Runnable;)V 2
            // b3: aload 8
            // b5: athrow
            // b6: astore 8
            // b8: iload 5
            // ba: ifeq f4
            // bd: aload 7
            // bf: invokevirtual okhttp3/internal/concurrent/TaskQueue.getTaskRunner$okhttp ()Lokhttp3/internal/concurrent/TaskRunner;
            // c2: invokevirtual okhttp3/internal/concurrent/TaskRunner.getBackend ()Lokhttp3/internal/concurrent/TaskRunner$Backend;
            // c5: invokeinterface okhttp3/internal/concurrent/TaskRunner$Backend.nanoTime ()J 1
            // ca: lstore 3
            // cb: new java/lang/StringBuilder
            // ce: dup
            // cf: invokespecial java/lang/StringBuilder.<init> ()V
            // d2: astore 9
            // d4: aload 9
            // d6: ldc "failed a run in "
            // d8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
            // db: pop
            // dc: aload 9
            // de: lload 3
            // df: lload 1
            // e0: lsub
            // e1: invokestatic okhttp3/internal/concurrent/TaskLoggerKt.formatDuration (J)Ljava/lang/String;
            // e4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
            // e7: pop
            // e8: aload 6
            // ea: aload 7
            // ec: aload 9
            // ee: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
            // f1: invokestatic okhttp3/internal/concurrent/TaskLoggerKt.access$log (Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Ljava/lang/String;)V
            // f4: aload 8
            // f6: athrow
            // f7: return
            // f8: astore 6
            // fa: aload 7
            // fc: monitorexit
            // fd: aload 6
            // ff: athrow
         }
      };
   }

   private fun afterRun(task: Task, delayNanos: Long) {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         var var7: StringBuilder = new StringBuilder();
         var7.append("Thread ");
         var var8: Thread = Thread.currentThread();
         var7.append(var8.getName());
         var7.append(" MUST hold lock on ");
         var7.append(this);
         throw (new AssertionError(var7.toString())) as java.lang.Throwable;
      } else {
         var var6: TaskQueue = var1.getQueue$okhttp();
         var var4: Boolean;
         if (var6.getActiveTask$okhttp() === var1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            var var5: Boolean = var6.getCancelActiveTask$okhttp();
            var6.setCancelActiveTask$okhttp(false);
            var6.setActiveTask$okhttp(null as Task);
            this.busyQueues.remove(var6);
            if (var2 != -1L && !var5 && !var6.getShutdown$okhttp()) {
               var6.scheduleAndDecide$okhttp(var1, var2, true);
            }

            if (var6.getFutureTasks$okhttp().isEmpty() xor true) {
               this.readyQueues.add(var6);
            }
         } else {
            throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
         }
      }
   }

   private fun beforeRun(task: Task) {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Thread ");
         var var4: Thread = Thread.currentThread();
         var3.append(var4.getName());
         var3.append(" MUST hold lock on ");
         var3.append(this);
         throw (new AssertionError(var3.toString())) as java.lang.Throwable;
      } else {
         var1.setNextExecuteNanoTime$okhttp(-1L);
         var var2: TaskQueue = var1.getQueue$okhttp();
         var2.getFutureTasks$okhttp().remove(var1);
         this.readyQueues.remove(var2);
         var2.setActiveTask$okhttp(var1);
         this.busyQueues.add(var2);
      }
   }

   private fun runTask(task: Task) {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var22: StringBuilder = new StringBuilder();
         var22.append("Thread ");
         var var23: Thread = Thread.currentThread();
         var22.append(var23.getName());
         var22.append(" MUST NOT hold lock on ");
         var22.append(this);
         throw (new AssertionError(var22.toString())) as java.lang.Throwable;
      } else {
         label87: {
            var var4: Thread = Thread.currentThread();
            var var5: java.lang.String = var4.getName();
            var4.setName(var1.getName());

            try {
               ;
            } catch (java.lang.Throwable var9) {
               synchronized (this){} // $VF: monitorenter 

               try {
                  this.afterRun(var1, -1L);
               } catch (java.lang.Throwable var7) {
                  // $VF: monitorexit
               }

               // $VF: monitorexit
            }

            synchronized (this){} // $VF: monitorenter 

            try {
               var var2: Long;
               this.afterRun(var1, var2);
            } catch (java.lang.Throwable var8) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }
   }

   public fun activeQueues(): List<TaskQueue> {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: java.util.List = CollectionsKt.plus(this.busyQueues, this.readyQueues);
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun awaitTaskToRun(): Task? {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         var var15: StringBuilder = new StringBuilder();
         var15.append("Thread ");
         var var16: Thread = Thread.currentThread();
         var15.append(var16.getName());
         var15.append(" MUST hold lock on ");
         var15.append(this);
         throw (new AssertionError(var15.toString())) as java.lang.Throwable;
      } else {
         label111: {
            for (; !this.readyQueues.isEmpty(); this.coordinatorWaiting = false) {
               var var4: Long = this.backend.nanoTime();
               var var2: Long = java.lang.Long.MAX_VALUE;
               var var8: Task = null as Task;
               var var10: java.util.Iterator = this.readyQueues.iterator();

               var var1: Boolean;
               while (true) {
                  if (!var10.hasNext()) {
                     var1 = false;
                     break;
                  }

                  var var9: Task = (var10.next() as TaskQueue).getFutureTasks$okhttp().get(0);
                  var var6: Long = Math.max(0L, var9.getNextExecuteNanoTime$okhttp() - var4);
                  if (var6 > 0L) {
                     var2 = Math.min(var6, var2);
                  } else {
                     if (var8 != null) {
                        var1 = true;
                        break;
                     }

                     var8 = var9;
                  }
               }

               if (var8 != null) {
                  this.beforeRun(var8);
                  if (var1 || !this.coordinatorWaiting && this.readyQueues.isEmpty() xor true) {
                     this.backend.execute(this.runnable);
                  }

                  return var8;
               }

               if (this.coordinatorWaiting) {
                  if (var2 < this.coordinatorWakeUpAt - var4) {
                     this.backend.coordinatorNotify(this);
                  }

                  return null;
               }

               this.coordinatorWaiting = true;
               this.coordinatorWakeUpAt = var4 + var2;

               try {
                  try {
                     this.backend.coordinatorWait(this, var2);
                  } catch (InterruptedException var11) {
                     this.cancelAll();
                  }
               } catch (java.lang.Throwable var12) {
                  this.coordinatorWaiting = false;
               }
            }

            return null;
         }
      }
   }

   public fun cancelAll() {
      for (int var1 = this.busyQueues.size() - 1; var1 >= 0; var1--) {
         this.busyQueues.get(var1).cancelAllAndDecide$okhttp();
      }

      for (int var3 = this.readyQueues.size() - 1; var3 >= 0; var3--) {
         var var2: TaskQueue = this.readyQueues.get(var3);
         var2.cancelAllAndDecide$okhttp();
         if (var2.getFutureTasks$okhttp().isEmpty()) {
            this.readyQueues.remove(var3);
         }
      }
   }

   internal fun kickCoordinator(taskQueue: TaskQueue) {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         var var2: StringBuilder = new StringBuilder();
         var2.append("Thread ");
         var var3: Thread = Thread.currentThread();
         var2.append(var3.getName());
         var2.append(" MUST hold lock on ");
         var2.append(this);
         throw (new AssertionError(var2.toString())) as java.lang.Throwable;
      } else {
         if (var1.getActiveTask$okhttp() == null) {
            if (var1.getFutureTasks$okhttp().isEmpty() xor true) {
               Util.addIfAbsent(this.readyQueues, var1);
            } else {
               this.readyQueues.remove(var1);
            }
         }

         if (this.coordinatorWaiting) {
            this.backend.coordinatorNotify(this);
         } else {
            this.backend.execute(this.runnable);
         }
      }
   }

   public fun newQueue(): TaskQueue {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.nextQueueName++;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   interface Backend {
      public abstract fun beforeTask(taskRunner: TaskRunner) {
      }

      public abstract fun coordinatorNotify(taskRunner: TaskRunner) {
      }

      public abstract fun coordinatorWait(taskRunner: TaskRunner, nanos: Long) {
      }

      public abstract fun execute(runnable: Runnable) {
      }

      public abstract fun nanoTime(): Long {
      }
   }

   companion object Companion private constructor() {
      public final val INSTANCE: TaskRunner
      public final val logger: Logger

   }

   class RealBackend(threadFactory: ThreadFactory) : TaskRunner.Backend {
      private final val executor: ThreadPoolExecutor

      init {
         this.executor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue<>(), var1);
      }

      public override fun beforeTask(taskRunner: TaskRunner) {
      }

      public override fun coordinatorNotify(taskRunner: TaskRunner) {
         var1.notify();
      }

      @Throws(java/lang/InterruptedException::class)
      public override fun coordinatorWait(taskRunner: TaskRunner, nanos: Long) {
         var var4: Long = var2 / 1000000L;
         if (var2 / 1000000L > 0L || var2 > 0L) {
            var1.wait(var4, (int)(var2 - 1000000L * var4));
         }
      }

      public override fun execute(runnable: Runnable) {
         this.executor.execute(var1);
      }

      public override fun nanoTime(): Long {
         return System.nanoTime();
      }

      public fun shutdown() {
         this.executor.shutdown();
      }
   }
}
