package kotlinx.coroutines.scheduling

import java.io.Closeable
import java.util.ArrayList
import java.util.concurrent.Executor
import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.concurrent.atomic.AtomicLongFieldUpdater
import java.util.concurrent.locks.LockSupport
import kotlin.jvm.internal.Ref
import kotlin.jvm.internal.Ref.ObjectRef
import kotlin.random.Random
import kotlinx.atomicfu.AtomicBoolean
import kotlinx.atomicfu.AtomicInt
import kotlinx.atomicfu.AtomicLong
import kotlinx.coroutines.AbstractTimeSource
import kotlinx.coroutines.AbstractTimeSourceKt
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DebugStringsKt
import kotlinx.coroutines.internal.ResizableAtomicArray
import kotlinx.coroutines.internal.Symbol

internal class CoroutineScheduler(corePoolSize: Int, maxPoolSize: Int, idleWorkerKeepAliveNs: Long, schedulerName: String) : Executor, Closeable {
   @JvmStatic
   private long BLOCKING_MASK = 4398044413952L;
   @JvmStatic
   private int BLOCKING_SHIFT = 21;
   @JvmStatic
   private int CLAIMED = 0;
   @JvmStatic
   private long CPU_PERMITS_MASK = 9223367638808264704L;
   @JvmStatic
   private int CPU_PERMITS_SHIFT = 42;
   @JvmStatic
   private long CREATED_MASK = 2097151L;
   @JvmStatic
   public CoroutineScheduler.Companion Companion = new CoroutineScheduler.Companion(null);
   @JvmStatic
   public int MAX_SUPPORTED_POOL_SIZE = 2097150;
   @JvmStatic
   public int MIN_SUPPORTED_POOL_SIZE = 1;
   @JvmStatic
   public Symbol NOT_IN_STACK = new Symbol("NOT_IN_STACK");
   @JvmStatic
   private int PARKED = -1;
   @JvmStatic
   private long PARKED_INDEX_MASK = 2097151L;
   @JvmStatic
   private long PARKED_VERSION_INC = 2097152L;
   @JvmStatic
   private long PARKED_VERSION_MASK = -2097152L;
   @JvmStatic
   private int TERMINATED = 1;
   @JvmStatic
   private AtomicIntegerFieldUpdater _isTerminated$FU = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");
   @JvmStatic
   private AtomicLongFieldUpdater controlState$FU = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
   @JvmStatic
   private AtomicLongFieldUpdater parkedWorkersStack$FU = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
   @Volatile
   @Volatile
   private int _isTerminated;
   @Volatile
   @Volatile
   private long controlState;
   @Volatile
   @Volatile
   private long parkedWorkersStack;

   private final val _isTerminated: AtomicBoolean
   private final val availableCpuPermits: Int
      private final inline get() {
         return (int)((controlState$FU.get(this) and 9223367638808264704L) shr 42);
      }

   private final val controlState: AtomicLong
   public final val corePoolSize: Int
   private final val createdWorkers: Int
      private final inline get() {
         return (int)(access$getControlState$FU$p().get(this) and 2097151L);
      }

   public final val globalBlockingQueue: GlobalQueue
   public final val globalCpuQueue: GlobalQueue
   public final val idleWorkerKeepAliveNs: Long
   public final val isTerminated: Boolean
      public final get() {
         var var1: Boolean;
         if (_isTerminated$FU.get(this) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public final val maxPoolSize: Int
   private final val parkedWorkersStack: AtomicLong
   public final val schedulerName: String
   public final val workers: ResizableAtomicArray<kotlinx.coroutines.scheduling.CoroutineScheduler.Worker>

   init {
      this.corePoolSize = var1;
      this.maxPoolSize = var2;
      this.idleWorkerKeepAliveNs = var3;
      this.schedulerName = var5;
      var var6: Boolean;
      if (var1 >= 1) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         if (var2 >= var1) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (var6) {
            if (var2 <= 2097150) {
               var6 = true;
            } else {
               var6 = false;
            }

            if (var6) {
               var var8: Boolean;
               if (var3 > 0L) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               if (var8) {
                  this.globalCpuQueue = new GlobalQueue();
                  this.globalBlockingQueue = new GlobalQueue();
                  this.workers = new ResizableAtomicArray<>((var1 + 1) * 2);
                  this.controlState = (long)var1 shl 42;
                  this._isTerminated = 0;
               } else {
                  var var12: StringBuilder = new StringBuilder();
                  var12.append("Idle worker keep alive time ");
                  var12.append(var3);
                  var12.append(" must be positive");
                  throw new IllegalArgumentException(var12.toString().toString());
               }
            } else {
               var var11: StringBuilder = new StringBuilder();
               var11.append("Max pool size ");
               var11.append(var2);
               var11.append(" should not exceed maximal supported number of threads 2097150");
               throw new IllegalArgumentException(var11.toString().toString());
            }
         } else {
            var var10: StringBuilder = new StringBuilder();
            var10.append("Max pool size ");
            var10.append(var2);
            var10.append(" should be greater than or equals to core pool size ");
            var10.append(var1);
            throw new IllegalArgumentException(var10.toString().toString());
         }
      } else {
         var var9: StringBuilder = new StringBuilder();
         var9.append("Core pool size ");
         var9.append(var1);
         var9.append(" should be at least 1");
         throw new IllegalArgumentException(var9.toString().toString());
      }
   }

   private fun addToGlobalQueue(task: Task): Boolean {
      var var3: Int = var1.taskContext.getTaskMode();
      var var2: Boolean = true;
      if (var3 != 1) {
         var2 = false;
      }

      var var4: Boolean;
      if (var2) {
         var4 = this.globalBlockingQueue.addLast(var1);
      } else {
         var4 = this.globalCpuQueue.addLast(var1);
      }

      return var4;
   }

   private inline fun blockingTasks(state: Long): Int {
      return (int)((var1 and 4398044413952L) shr 21);
   }

   private fun createNewWorker(): Int {
      var var8: ResizableAtomicArray = this.workers;
      synchronized (this.workers){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label96: {
         var var7: Boolean;
         try {
            var7 = this.isTerminated();
         } catch (java.lang.Throwable var19) {
            var10000 = var19;
            break label96;
         }

         if (var7) {
            // $VF: monitorexit
            return -1;
         }

         var var5: Long;
         var var10: AtomicLongFieldUpdater;
         try {
            var10 = controlState$FU;
            var5 = controlState$FU.get(this);
         } catch (java.lang.Throwable var18) {
            var10000 = var18;
            break label96;
         }

         var var1: Int = (int)(var5 and 2097151L);
         var var3: Int = (int)((var5 and 4398044413952L) shr 21);

         var var4: Int;
         try {
            var3 = RangesKt.coerceAtLeast(var1 - var3, 0);
            var4 = this.corePoolSize;
         } catch (java.lang.Throwable var17) {
            var10000 = var17;
            break label96;
         }

         if (var3 >= var4) {
            // $VF: monitorexit
            return 0;
         }

         try {
            var4 = this.maxPoolSize;
         } catch (java.lang.Throwable var16) {
            var10000 = var16;
            break label96;
         }

         if (var1 >= var4) {
            // $VF: monitorexit
            return 0;
         }

         try {
            var4 = (int)(access$getControlState$FU$p().get(this) and 2097151L) + 1;
         } catch (java.lang.Throwable var15) {
            var10000 = var15;
            break label96;
         }

         label69: {
            label68: {
               if (var4 > 0) {
                  try {
                     if (this.workers.get(var4) == null) {
                        break label68;
                     }
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label96;
                  }
               }

               var101 = false;
               break label69;
            }

            var101 = true;
         }

         label61:
         if (var101) {
            var var9: CoroutineScheduler.Worker;
            try {
               var9 = new CoroutineScheduler.Worker((int)this, var4);
               this.workers.setSynchronized(var4, var9);
               var5 = var10.incrementAndGet(this);
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label61;
            }

            var var102: Boolean = false;
            if (var4 == (int)(2097151L and var5)) {
               var102 = true;
            }

            if (var102) {
               // $VF: monitorexit
               var9.start();
               return var3 + 1;
            }

            label52:
            try {
               throw new IllegalArgumentException("Failed requirement.".toString());
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label52;
            }
         } else {
            label60:
            try {
               throw new IllegalArgumentException("Failed requirement.".toString());
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label60;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   private inline fun createdWorkers(state: Long): Int {
      return (int)(var1 and 2097151L);
   }

   private fun currentWorker(): kotlinx.coroutines.scheduling.CoroutineScheduler.Worker? {
      var var2: Thread = Thread.currentThread();
      var var5: CoroutineScheduler.Worker;
      if (var2 is CoroutineScheduler.Worker) {
         var5 = var2 as CoroutineScheduler.Worker;
      } else {
         var5 = null;
      }

      var var3: CoroutineScheduler.Worker = null;
      if (var5 != null) {
         var3 = null;
         if (CoroutineScheduler.Worker.access$getThis$0$p(var5) == this) {
            var3 = var5;
         }
      }

      return var3;
   }

   private inline fun decrementBlockingTasks() {
      access$getControlState$FU$p().addAndGet(this, -2097152L);
   }

   private inline fun decrementCreatedWorkers(): Int {
      return (int)(access$getControlState$FU$p().getAndDecrement(this) and 2097151L);
   }

   private inline fun incrementBlockingTasks(): Long {
      return controlState$FU.addAndGet(this, 2097152L);
   }

   private inline fun incrementCreatedWorkers(): Int {
      return (int)(controlState$FU.incrementAndGet(this) and 2097151L);
   }

   fun `loop$atomicfu`(var1: AtomicLongFieldUpdater, var2: (java.lang.Long?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   private fun parkedWorkersStackNextIndex(worker: kotlinx.coroutines.scheduling.CoroutineScheduler.Worker): Int {
      var var3: Any = var1.getNextParkedWorker();

      while (var3 != NOT_IN_STACK) {
         if (var3 == null) {
            return 0;
         }

         var var4: CoroutineScheduler.Worker = var3 as CoroutineScheduler.Worker;
         var var2: Int = (var3 as CoroutineScheduler.Worker).getIndexInArray();
         if (var2 != 0) {
            return var2;
         }

         var3 = var4.getNextParkedWorker();
      }

      return -1;
   }

   private fun parkedWorkersStackPop(): kotlinx.coroutines.scheduling.CoroutineScheduler.Worker? {
      var var5: AtomicLongFieldUpdater = parkedWorkersStack$FU;

      var var2: Long;
      var var4: CoroutineScheduler.Worker;
      var var6: Int;
      do {
         var2 = var5.get(this);
         var4 = this.workers.get((int)(2097151L and var2));
         if (var4 == null) {
            return null;
         }

         var6 = this.parkedWorkersStackNextIndex(var4);
      } while (var6 < 0 || !parkedWorkersStack$FU.compareAndSet(this, var2, (long)var6 | 2097152L + var2 & -2097152L));

      var4.setNextParkedWorker(NOT_IN_STACK);
      return var4;
   }

   private inline fun releaseCpuPermit(): Long {
      return access$getControlState$FU$p().addAndGet(this, 4398046511104L);
   }

   private fun signalBlockingWork(stateSnapshot: Long, skipUnpark: Boolean) {
      if (!var3) {
         if (!this.tryUnpark()) {
            if (!this.tryCreateWorker(var1)) {
               this.tryUnpark();
            }
         }
      }
   }

   private fun kotlinx.coroutines.scheduling.CoroutineScheduler.Worker?.submitToLocalQueue(task: Task, tailDispatch: Boolean): Task? {
      if (var1 == null) {
         return var2;
      } else if (var1.state === CoroutineScheduler.WorkerState.TERMINATED) {
         return var2;
      } else if (var2.taskContext.getTaskMode() == 0 && var1.state === CoroutineScheduler.WorkerState.BLOCKING) {
         return var2;
      } else {
         var1.mayHaveLocalTasks = true;
         return var1.localQueue.add(var2, var3);
      }
   }

   private inline fun tryAcquireCpuPermit(): Boolean {
      var var3: AtomicLongFieldUpdater = access$getControlState$FU$p();

      var var1: Long;
      do {
         var1 = var3.get(this);
         if ((int)((9223367638808264704L and var1) shr 42) == 0) {
            return false;
         }
      } while (!access$getControlState$FU$p().compareAndSet(this, var1, var1 - 4398046511104L));

      return true;
   }

   private fun tryCreateWorker(state: Long): Boolean {
      if (RangesKt.coerceAtLeast((int)(2097151L and var1) - (int)((var1 and 4398044413952L) shr 21), 0) < this.corePoolSize) {
         var var3: Int = this.createNewWorker();
         if (var3 == 1 && this.corePoolSize > 1) {
            this.createNewWorker();
         }

         if (var3 > 0) {
            return true;
         }
      }

      return false;
   }

   private fun tryUnpark(): Boolean {
      var var1: CoroutineScheduler.Worker;
      do {
         var1 = this.parkedWorkersStackPop();
         if (var1 == null) {
            return false;
         }
      } while (!CoroutineScheduler.Worker.getWorkerCtl$FU().compareAndSet(var1, -1, 0));

      LockSupport.unpark(var1);
      return true;
   }

   public inline fun availableCpuPermits(state: Long): Int {
      return (int)((var1 and 9223367638808264704L) shr 42);
   }

   public override fun close() {
      this.shutdown(10000L);
   }

   public fun createTask(block: Runnable, taskContext: TaskContext): Task {
      var var3: Long = TasksKt.schedulerTimeSource.nanoTime();
      if (var1 is Task) {
         var var5: Task = var1 as Task;
         (var1 as Task).submissionTime = var3;
         var5.taskContext = var2;
         return var5;
      } else {
         return new TaskImpl(var1, var3, var2);
      }
   }

   public fun dispatch(block: Runnable, taskContext: TaskContext, tailDispatch: Boolean) {
      var var9: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
      if (var9 != null) {
         var9.trackTask();
      }

      var var12: Task = this.createTask(var1, var2);
      var var14: Boolean;
      if (var12.taskContext.getTaskMode() == 1) {
         var14 = true;
      } else {
         var14 = false;
      }

      var var5: Long;
      if (var14) {
         var5 = controlState$FU.addAndGet(this, 2097152L);
      } else {
         var5 = 0L;
      }

      var var10: CoroutineScheduler.Worker = this.currentWorker();
      var var13: Task = this.submitToLocalQueue(var10, var12, var3);
      if (var13 != null && !this.addToGlobalQueue(var13)) {
         var var11: StringBuilder = new StringBuilder();
         var11.append(this.schedulerName);
         var11.append(" was terminated");
         throw new RejectedExecutionException(var11.toString());
      } else {
         var var7: Boolean = false;
         if (var3) {
            var7 = false;
            if (var10 != null) {
               var7 = true;
            }
         }

         if (var14) {
            this.signalBlockingWork(var5, var7);
         } else {
            if (var7) {
               return;
            }

            this.signalCpuWork();
         }
      }
   }

   public override fun execute(command: Runnable) {
      dispatch$default(this, var1, null, false, 6, null);
   }

   public fun parkedWorkersStackPush(worker: kotlinx.coroutines.scheduling.CoroutineScheduler.Worker): Boolean {
      if (var1.getNextParkedWorker() != NOT_IN_STACK) {
         return false;
      } else {
         var var7: AtomicLongFieldUpdater = parkedWorkersStack$FU;

         var var3: Int;
         var var5: Long;
         do {
            var5 = var7.get(this);
            var var4: Int = (int)(2097151L and var5);
            var3 = var1.getIndexInArray();
            if (DebugKt.getASSERTIONS_ENABLED()) {
               var var2: Boolean;
               if (var3 != 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (!var2) {
                  throw new AssertionError();
               }
            }

            var1.setNextParkedWorker(this.workers.get(var4));
         } while (!parkedWorkersStack$FU.compareAndSet(this, var5, (long)var3 | 2097152L + var5 & -2097152L));

         return true;
      }
   }

   public fun parkedWorkersStackTopUpdate(worker: kotlinx.coroutines.scheduling.CoroutineScheduler.Worker, oldIndex: Int, newIndex: Int) {
      var var8: AtomicLongFieldUpdater = parkedWorkersStack$FU;

      var var4: Int;
      var var6: Long;
      do {
         var6 = var8.get(this);
         var var5: Int = (int)(2097151L and var6);
         var4 = (int)(2097151L and var6);
         if (var5 == var2) {
            if (var3 == 0) {
               var4 = this.parkedWorkersStackNextIndex(var1);
            } else {
               var4 = var3;
            }
         }
      } while (var4 < 0 || !parkedWorkersStack$FU.compareAndSet(this, var6, 2097152L + var6 & -2097152L | (long)var4));
   }

   public fun runSafely(task: Task) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 1
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:64)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:70)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:266)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:359)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:427)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.<init>(IfStatement.java:77)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.isHead(IfStatement.java:190)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.detectStatement(DomHelper.java:775)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findSimpleStatements(DomHelper.java:704)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:439)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual kotlinx/coroutines/scheduling/Task.run ()V
      // 04: invokestatic kotlinx/coroutines/AbstractTimeSourceKt.getTimeSource ()Lkotlinx/coroutines/AbstractTimeSource;
      // 07: astore 1
      // 08: aload 1
      // 09: ifnull 2e
      // 0c: aload 1
      // 0d: invokevirtual kotlinx/coroutines/AbstractTimeSource.unTrackTask ()V
      // 10: goto 2e
      // 13: astore 1
      // 14: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 17: astore 2
      // 18: aload 2
      // 19: invokevirtual java/lang/Thread.getUncaughtExceptionHandler ()Ljava/lang/Thread$UncaughtExceptionHandler;
      // 1c: aload 2
      // 1d: aload 1
      // 1e: invokeinterface java/lang/Thread$UncaughtExceptionHandler.uncaughtException (Ljava/lang/Thread;Ljava/lang/Throwable;)V 3
      // 23: invokestatic kotlinx/coroutines/AbstractTimeSourceKt.getTimeSource ()Lkotlinx/coroutines/AbstractTimeSource;
      // 26: astore 1
      // 27: aload 1
      // 28: ifnull 2e
      // 2b: goto 0c
      // 2e: return
      // 2f: astore 1
      // 30: invokestatic kotlinx/coroutines/AbstractTimeSourceKt.getTimeSource ()Lkotlinx/coroutines/AbstractTimeSource;
      // 33: astore 2
      // 34: aload 2
      // 35: ifnull 3c
      // 38: aload 2
      // 39: invokevirtual kotlinx/coroutines/AbstractTimeSource.unTrackTask ()V
      // 3c: aload 1
      // 3d: athrow
   }

   public fun shutdown(timeout: Long) {
      if (_isTerminated$FU.compareAndSet(this, 0, 1)) {
         label136: {
            var var11: CoroutineScheduler.Worker = this.currentWorker();
            synchronized (this.workers){} // $VF: monitorenter 

            try {
               ;
            } catch (java.lang.Throwable var12) {
               // $VF: monitorexit
            }

            var var7: <unknown>;
            var var6: Int = (int)(var7 and 2097151L);
            // $VF: monitorexit
            if (1 <= var6) {
               var var3: Int = 1;

               while (true) {
                  var var17: CoroutineScheduler.Worker = this.workers.get(var3);
                  var17 = var17;
                  if (var17 != var11) {
                     while (var17.isAlive()) {
                        LockSupport.unpark(var17);
                        var17.join(var1);
                     }

                     var var10: CoroutineScheduler.WorkerState = var17.state;
                     if (DebugKt.getASSERTIONS_ENABLED()) {
                        var var4: Boolean;
                        if (var10 === CoroutineScheduler.WorkerState.TERMINATED) {
                           var4 = true;
                        } else {
                           var4 = false;
                        }

                        if (!var4) {
                           throw new AssertionError();
                        }
                     }

                     var17.localQueue.offloadAllWorkTo(this.globalBlockingQueue);
                  }

                  if (var3 == var6) {
                     break;
                  }

                  var3++;
               }
            }

            this.globalBlockingQueue.close();
            this.globalCpuQueue.close();

            while (true) {
               var var19: Task;
               label60: {
                  if (var11 != null) {
                     var var20: Task = var11.findTask(true);
                     var19 = var20;
                     if (var20 != null) {
                        break label60;
                     }
                  }

                  var var21: Task = this.globalCpuQueue.removeFirstOrNull();
                  var19 = var21;
                  if (var21 == null) {
                     var21 = this.globalBlockingQueue.removeFirstOrNull();
                     var19 = var21;
                     if (var21 == null) {
                        if (var11 != null) {
                           var11.tryReleaseCpu(CoroutineScheduler.WorkerState.TERMINATED);
                        }

                        if (DebugKt.getASSERTIONS_ENABLED()) {
                           var var15: Boolean = false;
                           if ((int)((controlState$FU.get(this) and 9223367638808264704L) shr 42) == this.corePoolSize) {
                              var15 = true;
                           }

                           if (!var15) {
                              throw new AssertionError();
                           }
                        }

                        parkedWorkersStack$FU.set(this, 0L);
                        controlState$FU.set(this, 0L);
                        return;
                     }
                  }
               }

               this.runSafely(var19);
            }
         }
      }
   }

   public fun signalCpuWork() {
      if (!this.tryUnpark()) {
         if (!tryCreateWorker$default(this, 0L, 1, null)) {
            this.tryUnpark();
         }
      }
   }

   public override fun toString(): String {
      var var16: ArrayList = new ArrayList();
      var var12: Int = this.workers.currentLength();
      var var6: Int = 0;
      var var5: Int = 0;
      var var3: Int = 0;
      var var4: Int = 0;
      var var2: Int = 0;
      var var1: Int = 1;

      while (var1 < var12) {
         var var17: CoroutineScheduler.Worker = this.workers.get(var1);
         var var7: Int;
         var var8: Int;
         var var9: Int;
         var var10: Int;
         if (var17 == null) {
            var7 = var6;
            var10 = var5;
            var9 = var3;
            var8 = var2;
         } else {
            var var13: Int = var17.localQueue.getSize$kotlinx_coroutines_core();
            var7 = CoroutineScheduler.WhenMappings.$EnumSwitchMapping$0[var17.state.ordinal()];
            if (var7 != 1) {
               if (var7 != 2) {
                  if (var7 != 3) {
                     if (var7 != 4) {
                        if (var7 != 5) {
                           var7 = var6;
                           var10 = var5;
                           var9 = var3;
                           var8 = var2;
                        } else {
                           var8 = var2 + 1;
                           var7 = var6;
                           var10 = var5;
                           var9 = var3;
                        }
                     } else {
                        var var11: Int = var4 + 1;
                        var7 = var6;
                        var10 = var5;
                        var9 = var3;
                        var4 = var11;
                        var8 = var2;
                        if (var13 > 0) {
                           var var18: java.util.Collection = var16;
                           var var21: StringBuilder = new StringBuilder();
                           var21.append(var13);
                           var21.append('d');
                           var18.add(var21.toString());
                           var7 = var6;
                           var10 = var5;
                           var9 = var3;
                           var4 = var11;
                           var8 = var2;
                        }
                     }
                  } else {
                     var7 = var6 + 1;
                     var var25: java.util.Collection = var16;
                     var var22: StringBuilder = new StringBuilder();
                     var22.append(var13);
                     var22.append('c');
                     var25.add(var22.toString());
                     var10 = var5;
                     var9 = var3;
                     var8 = var2;
                  }
               } else {
                  var10 = var5 + 1;
                  var var23: java.util.Collection = var16;
                  var var26: StringBuilder = new StringBuilder();
                  var26.append(var13);
                  var26.append('b');
                  var23.add(var26.toString());
                  var7 = var6;
                  var9 = var3;
                  var8 = var2;
               }
            } else {
               var9 = var3 + 1;
               var8 = var2;
               var10 = var5;
               var7 = var6;
            }
         }

         var1++;
         var6 = var7;
         var5 = var10;
         var3 = var9;
         var2 = var8;
      }

      var var14: Long = controlState$FU.get(this);
      var var24: StringBuilder = new StringBuilder();
      var24.append(this.schedulerName);
      var24.append('@');
      var24.append(DebugStringsKt.getHexAddress(this));
      var24.append("[Pool Size {core = ");
      var24.append(this.corePoolSize);
      var24.append(", max = ");
      var24.append(this.maxPoolSize);
      var24.append("}, Worker States {CPU = ");
      var24.append(var6);
      var24.append(", blocking = ");
      var24.append(var5);
      var24.append(", parked = ");
      var24.append(var3);
      var24.append(", dormant = ");
      var24.append(var4);
      var24.append(", terminated = ");
      var24.append(var2);
      var24.append("}, running workers queues = ");
      var24.append(var16);
      var24.append(", global CPU queue size = ");
      var24.append(this.globalCpuQueue.getSize());
      var24.append(", global blocking queue size = ");
      var24.append(this.globalBlockingQueue.getSize());
      var24.append(", Control State {created workers= ");
      var24.append((int)(2097151L and var14));
      var24.append(", blocking tasks = ");
      var24.append((int)((4398044413952L and var14) shr 21));
      var24.append(", CPUs acquired = ");
      var24.append(this.corePoolSize - (int)((9223367638808264704L and var14) shr 42));
      var24.append("}]");
      return var24.toString();
   }

   companion object Companion private constructor() {
      private const val BLOCKING_MASK: Long
      private const val BLOCKING_SHIFT: Int
      private const val CLAIMED: Int
      private const val CPU_PERMITS_MASK: Long
      private const val CPU_PERMITS_SHIFT: Int
      private const val CREATED_MASK: Long
      internal const val MAX_SUPPORTED_POOL_SIZE: Int
      internal const val MIN_SUPPORTED_POOL_SIZE: Int
      public final val NOT_IN_STACK: Symbol
      private const val PARKED: Int
      private const val PARKED_INDEX_MASK: Long
      private const val PARKED_VERSION_INC: Long
      private const val PARKED_VERSION_MASK: Long
      private const val TERMINATED: Int

   }

   internal inner class Worker private constructor() : Thread {
      @JvmStatic
      private AtomicIntegerFieldUpdater workerCtl$FU = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.Worker.class, "workerCtl");
      CoroutineScheduler this$0;
      @Volatile
      @Volatile
      private int workerCtl;

      public final var indexInArray: Int
         internal final set(index) {
            var var3: StringBuilder = new StringBuilder();
            var3.append(this.this$0.schedulerName);
            var3.append("-worker-");
            var var2: java.lang.String;
            if (var1 == 0) {
               var2 = "TERMINATED";
            } else {
               var2 = java.lang.String.valueOf(var1);
            }

            var3.append(var2);
            this.setName(var3.toString());
            this.indexInArray = var1;
         }

      public final val localQueue: WorkQueue
      public final var mayHaveLocalTasks: Boolean
         private set
      private final var minDelayUntilStealableTaskNs: Long
      public final var nextParkedWorker: Any?
         internal set
      private final var rngState: Int
      public final val scheduler: CoroutineScheduler
         public final inline get() {
            return access$getThis$0$p(this);
         }

      public final var state: kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState
         private set
      private final val stolenTask: ObjectRef<Task?>
      private final var terminationDeadline: Long
      public final val workerCtl: AtomicInt

      init {
         this.this$0 = var1;
         this.setDaemon(true);
         this.localQueue = new WorkQueue();
         this.stolenTask = new Ref.ObjectRef<>();
         this.state = CoroutineScheduler.WorkerState.DORMANT;
         this.nextParkedWorker = CoroutineScheduler.NOT_IN_STACK;
         this.rngState = Random.Default.nextInt();
      }

      public constructor(index: Int) : this(var1) {
         this.setIndexInArray(var2);
      }

      private fun afterTask(taskMode: Int) {
         if (var1 != 0) {
            var var2: CoroutineScheduler = this.this$0;
            CoroutineScheduler.access$getControlState$FU$p().addAndGet(var2, -2097152L);
            var var4: CoroutineScheduler.WorkerState = this.state;
            if (this.state != CoroutineScheduler.WorkerState.TERMINATED) {
               if (DebugKt.getASSERTIONS_ENABLED()) {
                  var var3: Boolean;
                  if (var4 === CoroutineScheduler.WorkerState.BLOCKING) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (!var3) {
                     throw new AssertionError();
                  }
               }

               this.state = CoroutineScheduler.WorkerState.DORMANT;
            }
         }
      }

      private fun beforeTask(taskMode: Int) {
         if (var1 != 0) {
            if (this.tryReleaseCpu(CoroutineScheduler.WorkerState.BLOCKING)) {
               this.this$0.signalCpuWork();
            }
         }
      }

      private fun executeTask(task: Task) {
         var var2: Int = var1.taskContext.getTaskMode();
         this.idleReset(var2);
         this.beforeTask(var2);
         this.this$0.runSafely(var1);
         this.afterTask(var2);
      }

      private fun findAnyTask(scanLocalQueue: Boolean): Task? {
         if (var1) {
            var var2: Boolean;
            if (this.nextInt(this.this$0.corePoolSize * 2) == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               var var3: Task = this.pollGlobalQueues();
               if (var3 != null) {
                  return var3;
               }
            }

            var var4: Task = this.localQueue.poll();
            if (var4 != null) {
               return var4;
            }

            if (!var2) {
               var4 = this.pollGlobalQueues();
               if (var4 != null) {
                  return var4;
               }
            }
         } else {
            var var6: Task = this.pollGlobalQueues();
            if (var6 != null) {
               return var6;
            }
         }

         return this.trySteal(3);
      }

      private fun findBlockingTask(): Task? {
         var var2: Task = this.localQueue.pollBlocking();
         var var1: Task = var2;
         if (var2 == null) {
            var2 = this.this$0.globalBlockingQueue.removeFirstOrNull();
            var1 = var2;
            if (var2 == null) {
               var1 = this.trySteal(1);
            }
         }

         return var1;
      }

      private fun findCpuTask(): Task? {
         var var2: Task = this.localQueue.pollCpu();
         var var1: Task = var2;
         if (var2 == null) {
            var2 = this.this$0.globalBlockingQueue.removeFirstOrNull();
            var1 = var2;
            if (var2 == null) {
               var1 = this.trySteal(2);
            }
         }

         return var1;
      }

      @JvmStatic
      fun `getWorkerCtl$FU`(): AtomicIntegerFieldUpdater {
         return workerCtl$FU;
      }

      private fun idleReset(mode: Int) {
         this.terminationDeadline = 0L;
         if (this.state === CoroutineScheduler.WorkerState.PARKING) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               var var3: Boolean;
               if (var1 == 1) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (!var3) {
                  throw new AssertionError();
               }
            }

            this.state = CoroutineScheduler.WorkerState.BLOCKING;
         }
      }

      private fun inStack(): Boolean {
         var var1: Boolean;
         if (this.nextParkedWorker != CoroutineScheduler.NOT_IN_STACK) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private fun park() {
         if (this.terminationDeadline == 0L) {
            this.terminationDeadline = System.nanoTime() + this.this$0.idleWorkerKeepAliveNs;
         }

         LockSupport.parkNanos(this.this$0.idleWorkerKeepAliveNs);
         if (System.nanoTime() - this.terminationDeadline >= 0L) {
            this.terminationDeadline = 0L;
            this.tryTerminateWorker();
         }
      }

      private fun pollGlobalQueues(): Task? {
         if (this.nextInt(2) == 0) {
            var var2: Task = this.this$0.globalCpuQueue.removeFirstOrNull();
            return var2 ?: this.this$0.globalBlockingQueue.removeFirstOrNull();
         } else {
            var var1: Task = this.this$0.globalBlockingQueue.removeFirstOrNull();
            return var1 ?: this.this$0.globalCpuQueue.removeFirstOrNull();
         }
      }

      private fun runWorker() {
         label28:
         while (true) {
            var var1: Boolean = false;

            while (!this.this$0.isTerminated() && this.state != CoroutineScheduler.WorkerState.TERMINATED) {
               var var2: Task = this.findTask(this.mayHaveLocalTasks);
               if (var2 != null) {
                  this.minDelayUntilStealableTaskNs = 0L;
                  this.executeTask(var2);
                  continue label28;
               }

               this.mayHaveLocalTasks = false;
               if (this.minDelayUntilStealableTaskNs != 0L) {
                  if (var1) {
                     this.tryReleaseCpu(CoroutineScheduler.WorkerState.PARKING);
                     Thread.interrupted();
                     LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                     this.minDelayUntilStealableTaskNs = 0L;
                     continue label28;
                  }

                  var1 = true;
               } else {
                  this.tryPark();
               }
            }

            this.tryReleaseCpu(CoroutineScheduler.WorkerState.TERMINATED);
            return;
         }
      }

      private fun tryAcquireCpuPermit(): Boolean {
         if (this.state != CoroutineScheduler.WorkerState.CPU_ACQUIRED) {
            var var8: CoroutineScheduler = this.this$0;
            var var7: AtomicLongFieldUpdater = CoroutineScheduler.access$getControlState$FU$p();

            var var1: Boolean;
            while (true) {
               var var3: Long = var7.get(var8);
               if ((int)((9223367638808264704L and var3) shr 42) == 0) {
                  var1 = false;
                  break;
               }

               if (CoroutineScheduler.access$getControlState$FU$p().compareAndSet(var8, var3, var3 - 4398046511104L)) {
                  var1 = true;
                  break;
               }
            }

            if (!var1) {
               return false;
            }

            this.state = CoroutineScheduler.WorkerState.CPU_ACQUIRED;
         }

         return true;
      }

      private fun tryPark() {
         if (!this.inStack()) {
            this.this$0.parkedWorkersStackPush(this);
         } else {
            workerCtl$FU.set(this, -1);

            while (this.inStack() && workerCtl$FU.get(this) == -1 && !this.this$0.isTerminated() && this.state != CoroutineScheduler.WorkerState.TERMINATED) {
               this.tryReleaseCpu(CoroutineScheduler.WorkerState.PARKING);
               Thread.interrupted();
               this.park();
            }
         }
      }

      private fun trySteal(stealingMode: Int): Task? {
         var var12: CoroutineScheduler = this.this$0;
         var var5: Int = (int)(CoroutineScheduler.access$getControlState$FU$p().get(var12) and 2097151L);
         if (var5 < 2) {
            return null;
         } else {
            var var2: Int = this.nextInt(var5);
            var var13: CoroutineScheduler = this.this$0;
            var var3: Int = 0;
            var var6: Long = java.lang.Long.MAX_VALUE;

            while (var3 < var5) {
               var var4: Int = var2 + 1;
               var2 += 1;
               if (var4 > var5) {
                  var2 = 1;
               }

               var var14: CoroutineScheduler.Worker = var13.workers.get(var2);
               var var8: Long;
               if (var14 != null && var14 != this) {
                  var var10: Long = var14.localQueue.trySteal(var1, this.stolenTask);
                  if (var10 == -1L) {
                     var var15: Task = this.stolenTask.element;
                     this.stolenTask.element = null;
                     return var15;
                  }

                  var8 = var6;
                  if (var10 > 0L) {
                     var8 = Math.min(var6, var10);
                  }
               } else {
                  var8 = var6;
               }

               var3++;
               var6 = var8;
            }

            if (var6 == java.lang.Long.MAX_VALUE) {
               var6 = 0L;
            }

            this.minDelayUntilStealableTaskNs = var6;
            return null;
         }
      }

      private fun tryTerminateWorker() {
         var var4: ResizableAtomicArray = this.this$0.workers;
         var var5: CoroutineScheduler = this.this$0;
         synchronized (this.this$0.workers){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label62: {
            var var3: Boolean;
            try {
               var3 = var5.isTerminated();
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label62;
            }

            if (var3) {
               // $VF: monitorexit
               return;
            }

            var var1: Int;
            var var2: Int;
            try {
               var2 = (int)(CoroutineScheduler.access$getControlState$FU$p().get(var5) and 2097151L);
               var1 = var5.corePoolSize;
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label62;
            }

            if (var2 <= var1) {
               // $VF: monitorexit
               return;
            }

            try {
               var3 = workerCtl$FU.compareAndSet(this, -1, 1);
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label62;
            }

            if (!var3) {
               // $VF: monitorexit
               return;
            }

            try {
               var2 = this.indexInArray;
               this.setIndexInArray(0);
               var5.parkedWorkersStackTopUpdate(this, var2, 0);
               var1 = (int)(CoroutineScheduler.access$getControlState$FU$p().getAndDecrement(var5) and 2097151L);
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label62;
            }

            if (var1 != var2) {
               try {
                  var var6: Any = var5.workers.get(var1);
                  var var54: CoroutineScheduler.Worker = var6 as CoroutineScheduler.Worker;
                  var5.workers.setSynchronized(var2, var6 as CoroutineScheduler.Worker);
                  var54.setIndexInArray(var2);
                  var5.parkedWorkersStackTopUpdate(var54, var1, var2);
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label62;
               }
            }

            try {
               var5.workers.setSynchronized(var1, null);
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label62;
            }

            // $VF: monitorexit
            this.state = CoroutineScheduler.WorkerState.TERMINATED;
            return;
         }

         // $VF: monitorexit
         throw var10000;
      }

      public fun findTask(mayHaveLocalTasks: Boolean): Task? {
         return if (this.tryAcquireCpuPermit()) this.findAnyTask(var1) else this.findBlockingTask();
      }

      fun getWorkerCtl(): Int {
         return this.workerCtl;
      }

      public fun isIo(): Boolean {
         var var1: Boolean;
         if (this.state === CoroutineScheduler.WorkerState.BLOCKING) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public fun nextInt(upperBound: Int): Int {
         var var6: Int = this.rngState xor this.rngState shl 13 xor (this.rngState xor this.rngState shl 13) shr 17 xor (
            this.rngState xor this.rngState shl 13 xor (this.rngState xor this.rngState shl 13) shr 17
         ) shl 5;
         this.rngState = this.rngState xor this.rngState shl 13 xor (this.rngState xor this.rngState shl 13) shr 17 xor (
            this.rngState xor this.rngState shl 13 xor (this.rngState xor this.rngState shl 13) shr 17
         ) shl 5;
         return if ((var1 - 1 and var1) == 0) var6 and var1 - 1 else (var6 and Integer.MAX_VALUE) % var1;
      }

      public override fun run() {
         this.runWorker();
      }

      public fun runSingleTask(): Long {
         var var8: CoroutineScheduler.WorkerState = this.state;
         var var1: Boolean;
         if (this.state === CoroutineScheduler.WorkerState.CPU_ACQUIRED) {
            var1 = true;
         } else {
            var1 = false;
         }

         var var10: Task;
         if (var1) {
            var10 = this.findCpuTask();
         } else {
            var10 = this.findBlockingTask();
         }

         if (var10 == null) {
            var var3: Long = this.minDelayUntilStealableTaskNs;
            if (this.minDelayUntilStealableTaskNs == 0L) {
               var3 = -1L;
            }

            return var3;
         } else {
            this.this$0.runSafely(var10);
            if (!var1) {
               var var11: CoroutineScheduler = this.this$0;
               CoroutineScheduler.access$getControlState$FU$p().addAndGet(var11, -2097152L);
            }

            if (DebugKt.getASSERTIONS_ENABLED()) {
               if (this.state === var8) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw new AssertionError();
               }
            }

            return 0L;
         }
      }

      public fun tryReleaseCpu(newState: kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState): Boolean {
         var var2: Boolean;
         if (this.state === CoroutineScheduler.WorkerState.CPU_ACQUIRED) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var var3: CoroutineScheduler = this.this$0;
            CoroutineScheduler.access$getControlState$FU$p().addAndGet(var3, 4398046511104L);
         }

         if (this.state != var1) {
            this.state = var1;
         }

         return var2;
      }
   }

   enum class WorkerState {
      @JvmStatic
      BLOCKING,
      @JvmStatic
      CPU_ACQUIRED,
      @JvmStatic
      DORMANT,
      @JvmStatic
      PARKING,
      @JvmStatic
      TERMINATED;
      @JvmStatic
      private CoroutineScheduler.WorkerState[] $VALUES = $values();

   }
}
