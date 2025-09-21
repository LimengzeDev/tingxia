package kotlinx.coroutines

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlinx.atomicfu.AtomicBoolean
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.internal.LockFreeTaskQueueCore
import kotlinx.coroutines.internal.Symbol
import kotlinx.coroutines.internal.ThreadSafeHeap
import kotlinx.coroutines.internal.ThreadSafeHeapNode

internal abstract class EventLoopImplBase : EventLoopImplPlatform, Delay {
   @JvmStatic
   private AtomicReferenceFieldUpdater _delayed$FU = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed");
   @JvmStatic
   private AtomicIntegerFieldUpdater _isCompleted$FU = AtomicIntegerFieldUpdater.newUpdater(EventLoopImplBase.class, "_isCompleted");
   @JvmStatic
   private AtomicReferenceFieldUpdater _queue$FU = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue");
   @Volatile
   @Volatile
   private Object _delayed;
   @Volatile
   @Volatile
   private int _isCompleted = 0;
   @Volatile
   @Volatile
   private Object _queue;

   private final val _delayed: AtomicRef<kotlinx.coroutines.EventLoopImplBase.DelayedTaskQueue?>
   private final val _isCompleted: AtomicBoolean
   private final val _queue: AtomicRef<Any?>
   private final var isCompleted: Boolean
      private final get() {
         var var1: Boolean;
         if (_isCompleted$FU.get(this) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private final set(value) {
         _isCompleted$FU.set(this, var1);
      }

   protected open val isEmpty: Boolean
      protected open get() {
         if (!this.isUnconfinedQueueEmpty()) {
            return false;
         } else {
            var var3: EventLoopImplBase.DelayedTaskQueue = _delayed$FU.get(this) as EventLoopImplBase.DelayedTaskQueue;
            if (var3 != null && !var3.isEmpty()) {
               return false;
            } else {
               var3 = (EventLoopImplBase.DelayedTaskQueue)_queue$FU.get(this);
               if (var3 != null) {
                  if (var3 is LockFreeTaskQueueCore) {
                     return (var3 as LockFreeTaskQueueCore).isEmpty();
                  }

                  if (var3 != EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                     return false;
                  }
               }

               return true;
            }
         }
      }

   protected open val nextTime: Long
      protected open get() {
         if (super.getNextTime() == 0L) {
            return 0L;
         } else {
            var var5: EventLoopImplBase.DelayedTaskQueue = (EventLoopImplBase.DelayedTaskQueue)_queue$FU.get(this);
            if (var5 != null) {
               if (var5 !is LockFreeTaskQueueCore) {
                  if (var5 === EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                     return java.lang.Long.MAX_VALUE;
                  }

                  return 0L;
               }

               if (!(var5 as LockFreeTaskQueueCore).isEmpty()) {
                  return 0L;
               }
            }

            var5 = _delayed$FU.get(this) as EventLoopImplBase.DelayedTaskQueue;
            if (var5 != null) {
               var var7: EventLoopImplBase.DelayedTask = var5.peek();
               if (var7 != null) {
                  var var3: Long = var7.nanoTime;
                  var var8: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
                  var var1: Long;
                  if (var8 != null) {
                     var1 = var8.nanoTime();
                  } else {
                     var1 = System.nanoTime();
                  }

                  return RangesKt.coerceAtLeast(var3 - var1, 0L);
               }
            }

            return java.lang.Long.MAX_VALUE;
         }
      }


   private fun closeQueue() {
      if (DebugKt.getASSERTIONS_ENABLED() && !this.isCompleted()) {
         throw new AssertionError();
      } else {
         var var1: AtomicReferenceFieldUpdater = _queue$FU;

         while (true) {
            var var2: Any = var1.get(this);
            if (var2 == null) {
               if (_queue$FU.compareAndSet(this, null, EventLoop_commonKt.access$getCLOSED_EMPTY$p())) {
                  return;
               }
            } else {
               if (var2 is LockFreeTaskQueueCore) {
                  (var2 as LockFreeTaskQueueCore).close();
                  return;
               }

               if (var2 === EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                  return;
               }

               var var3: LockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
               var3.addLast(var2 as Runnable);
               if (_queue$FU.compareAndSet(this, var2, var3)) {
                  return;
               }
            }
         }
      }
   }

   private fun dequeue(): Runnable? {
      var var3: AtomicReferenceFieldUpdater = _queue$FU;

      while (true) {
         var var4: Any = var3.get(this);
         if (var4 == null) {
            return null;
         }

         if (var4 is LockFreeTaskQueueCore) {
            var var2: LockFreeTaskQueueCore = var4 as LockFreeTaskQueueCore;
            var var1: Any = (var4 as LockFreeTaskQueueCore).removeFirstOrNull();
            if (var1 != LockFreeTaskQueueCore.REMOVE_FROZEN) {
               return var1 as Runnable;
            }

            _queue$FU.compareAndSet(this, var4, var2.next());
         } else {
            if (var4 === EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
               return null;
            }

            if (_queue$FU.compareAndSet(this, var4, null)) {
               return var4 as Runnable;
            }
         }
      }
   }

   private fun enqueueImpl(task: Runnable): Boolean {
      var var4: AtomicReferenceFieldUpdater = _queue$FU;

      while (true) {
         var var3: Any = var4.get(this);
         if (this.isCompleted()) {
            return false;
         }

         if (var3 == null) {
            if (_queue$FU.compareAndSet(this, null, var1)) {
               return true;
            }
         } else if (var3 is LockFreeTaskQueueCore) {
            var var5: LockFreeTaskQueueCore = var3 as LockFreeTaskQueueCore;
            var var2: Int = (var3 as LockFreeTaskQueueCore).addLast(var1);
            if (var2 == 0) {
               return true;
            }

            if (var2 != 1) {
               if (var2 == 2) {
                  return false;
               }
            } else {
               _queue$FU.compareAndSet(this, var3, var5.next());
            }
         } else {
            if (var3 === EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
               return false;
            }

            var var6: LockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
            var6.addLast(var3 as Runnable);
            var6.addLast(var1);
            if (_queue$FU.compareAndSet(this, var3, var6)) {
               return true;
            }
         }
      }
   }

   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   private fun rescheduleAllDelayed() {
      var var3: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
      var var1: Long;
      if (var3 != null) {
         var1 = var3.nanoTime();
      } else {
         var1 = System.nanoTime();
      }

      while (true) {
         var var4: EventLoopImplBase.DelayedTaskQueue = _delayed$FU.get(this) as EventLoopImplBase.DelayedTaskQueue;
         if (var4 == null) {
            break;
         }

         var var5: EventLoopImplBase.DelayedTask = var4.removeFirstOrNull();
         if (var5 == null) {
            break;
         }

         this.reschedule(var1, var5);
      }
   }

   private fun scheduleImpl(now: Long, delayedTask: kotlinx.coroutines.EventLoopImplBase.DelayedTask): Int {
      if (this.isCompleted()) {
         return 1;
      } else {
         var var6: AtomicReferenceFieldUpdater = _delayed$FU;
         var var5: EventLoopImplBase.DelayedTaskQueue = _delayed$FU.get(this) as EventLoopImplBase.DelayedTaskQueue;
         var var4: EventLoopImplBase.DelayedTaskQueue = var5;
         if (var5 == null) {
            var var7: EventLoopImplBase = this;
            var6.compareAndSet(this, null, new EventLoopImplBase.DelayedTaskQueue(var1));
            var4 = (EventLoopImplBase.DelayedTaskQueue)var6.get(var7);
            var4 = var4;
         }

         return var3.scheduleTask(var1, var4, this);
      }
   }

   private fun shouldUnpark(task: kotlinx.coroutines.EventLoopImplBase.DelayedTask): Boolean {
      var var3: EventLoopImplBase.DelayedTaskQueue = _delayed$FU.get(this) as EventLoopImplBase.DelayedTaskQueue;
      var var4: EventLoopImplBase.DelayedTask;
      if (var3 != null) {
         var4 = var3.peek();
      } else {
         var4 = null;
      }

      var var2: Boolean;
      if (var4 === var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
   override fun delay(var1: Long, var3: Continuation<? super Unit>): Any {
      return Delay.DefaultImpls.delay(this, var1, var3);
   }

   public override fun dispatch(context: CoroutineContext, block: Runnable) {
      this.enqueue(var2);
   }

   public open fun enqueue(task: Runnable) {
      if (this.enqueueImpl(var1)) {
         this.unpark();
      } else {
         DefaultExecutor.INSTANCE.enqueue(var1);
      }
   }

   override fun invokeOnTimeout(var1: Long, var3: Runnable, var4: CoroutineContext): DisposableHandle {
      return Delay.DefaultImpls.invokeOnTimeout(this, var1, var3, var4);
   }

   public override fun processNextEvent(): Long {
      if (this.processUnconfinedEvent()) {
         return 0L;
      } else {
         var var6: EventLoopImplBase.DelayedTaskQueue = _delayed$FU.get(this) as EventLoopImplBase.DelayedTaskQueue;
         if (var6 != null && !var6.isEmpty()) {
            var var4: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
            var var2: Long;
            if (var4 != null) {
               var2 = var4.nanoTime();
            } else {
               var2 = System.nanoTime();
            }

            do {
               var var7: ThreadSafeHeap = var6;
               synchronized (var6 as ThreadSafeHeap){} // $VF: monitorenter 

               var var10000: java.lang.Throwable;
               label74: {
                  var var8: ThreadSafeHeapNode;
                  try {
                     var8 = var7.firstImpl();
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label74;
                  }

                  var21 = null;
                  if (var8 == null) {
                     // $VF: monitorexit
                     var21 = null;
                     continue;
                  }

                  var var1: Boolean;
                  label58: {
                     try {
                        var var24: EventLoopImplBase.DelayedTask = var8 as EventLoopImplBase.DelayedTask;
                        if ((var8 as EventLoopImplBase.DelayedTask).timeToExecute(var2)) {
                           var1 = this.enqueueImpl(var24);
                           break label58;
                        }
                     } catch (java.lang.Throwable var10) {
                        var10000 = var10;
                        break label74;
                     }

                     var1 = false;
                  }

                  if (var1) {
                     try {
                        var21 = var7.removeAtImpl(0);
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break label74;
                     }
                  }

                  // $VF: monitorexit
                  continue;
               }

               // $VF: monitorexit
               throw var10000;
            } while ((EventLoopImplBase.DelayedTask)var21 != null);
         }

         var var23: Runnable = this.dequeue();
         if (var23 != null) {
            var23.run();
            return 0L;
         } else {
            return this.getNextTime();
         }
      }
   }

   protected fun resetAll() {
      _queue$FU.set(this, null);
      _delayed$FU.set(this, null);
   }

   public fun schedule(now: Long, delayedTask: kotlinx.coroutines.EventLoopImplBase.DelayedTask) {
      var var4: Int = this.scheduleImpl(var1, var3);
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 != 2) {
               throw new IllegalStateException("unexpected result".toString());
            }
         } else {
            this.reschedule(var1, var3);
         }
      } else if (this.shouldUnpark(var3)) {
         this.unpark();
      }
   }

   protected fun scheduleInvokeOnTimeout(timeMillis: Long, block: Runnable): DisposableHandle {
      var var4: Long = EventLoop_commonKt.delayToNanos(var1);
      var var9: DisposableHandle;
      if (var4 < 4611686018427387903L) {
         var var6: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
         if (var6 != null) {
            var1 = var6.nanoTime();
         } else {
            var1 = System.nanoTime();
         }

         var var8: EventLoopImplBase.DelayedRunnableTask = new EventLoopImplBase.DelayedRunnableTask(var4 + var1, var3);
         this.schedule(var1, var8);
         var9 = var8;
      } else {
         var9 = NonDisposableHandle.INSTANCE;
      }

      return var9;
   }

   public override fun scheduleResumeAfterDelay(timeMillis: Long, continuation: CancellableContinuation<Unit>) {
      var var4: Long = EventLoop_commonKt.delayToNanos(var1);
      if (var4 < 4611686018427387903L) {
         var var6: AbstractTimeSource = AbstractTimeSourceKt.getTimeSource();
         if (var6 != null) {
            var1 = var6.nanoTime();
         } else {
            var1 = System.nanoTime();
         }

         var var8: EventLoopImplBase.DelayedResumeTask = new EventLoopImplBase.DelayedResumeTask((long)this, var4 + var1, var3);
         this.schedule(var1, var8);
         CancellableContinuationKt.disposeOnCancellation(var3, var8);
      }
   }

   public override fun shutdown() {
      ThreadLocalEventLoop.INSTANCE.resetEventLoop$kotlinx_coroutines_core();
      this.setCompleted(true);
      this.closeQueue();

      while (this.processNextEvent() <= 0L) {
      }

      this.rescheduleAllDelayed();
   }

   private inner class DelayedResumeTask(nanoTime: Long, cont: CancellableContinuation<Unit>) : EventLoopImplBase.DelayedTask(var2) {
      EventLoopImplBase this$0;

      private final val cont: CancellableContinuation<Unit>

      init {
         this.this$0 = var1;
         this.cont = var4;
      }

      public override fun run() {
         this.cont.resumeUndispatched(this.this$0, Unit.INSTANCE);
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append(super.toString());
         var1.append(this.cont);
         return var1.toString();
      }
   }

   private class DelayedRunnableTask(nanoTime: Long, block: Runnable) : EventLoopImplBase.DelayedTask(var1) {
      private final val block: Runnable

      init {
         this.block = var3;
      }

      public override fun run() {
         this.block.run();
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append(super.toString());
         var1.append(this.block);
         return var1.toString();
      }
   }

   internal abstract class DelayedTask : Runnable, java.lang.Comparable<EventLoopImplBase.DelayedTask>, DisposableHandle, ThreadSafeHeapNode {
      private final var _heap: Any?
      public open var heap: ThreadSafeHeap<*>?
         public open get() {
            var var2: ThreadSafeHeap;
            if (this._heap is ThreadSafeHeap) {
               var2 = this._heap as ThreadSafeHeap;
            } else {
               var2 = null;
            }

            return var2;
         }

         public open set(value) {
            var var2: Boolean;
            if (this._heap != EventLoop_commonKt.access$getDISPOSED_TASK$p()) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               this._heap = var1;
            } else {
               throw new IllegalArgumentException("Failed requirement.".toString());
            }
         }

      public open var index: Int
         internal final set
      public final var nanoTime: Long
         private set

      open fun DelayedTask(var1: Long) {
         this.nanoTime = var1;
         this.index = -1;
      }

      public open operator fun compareTo(other: kotlinx.coroutines.EventLoopImplBase.DelayedTask): Int {
         var var4: Long;
         var var2: Byte = (byte)(if ((var4 = this.nanoTime - var1.nanoTime - 0L) == 0L) 0 else (if (var4 < 0L) -1 else 1));
         if (this.nanoTime - var1.nanoTime > 0L) {
            var2 = 1;
         } else if (var2 < 0) {
            var2 = -1;
         } else {
            var2 = 0;
         }

         return var2;
      }

      public override fun dispose() {
         synchronized (this){} // $VF: monitorenter 

         label46: {
            var var10000: java.lang.Throwable;
            label50: {
               var var1: Symbol;
               var var2: Any;
               try {
                  var2 = this._heap;
                  var1 = EventLoop_commonKt.access$getDISPOSED_TASK$p();
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label50;
               }

               if (var2 === var1) {
                  // $VF: monitorexit
                  return;
               }

               label40: {
                  try {
                     if (var2 is EventLoopImplBase.DelayedTaskQueue) {
                        var23 = var2 as EventLoopImplBase.DelayedTaskQueue;
                        break label40;
                     }
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label50;
                  }

                  var23 = null;
               }

               if (var23 != null) {
                  try {
                     var23.remove(this);
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break label50;
                  }
               }

               label29:
               try {
                  this._heap = EventLoop_commonKt.access$getDISPOSED_TASK$p();
                  break label46;
               } catch (java.lang.Throwable var3) {
                  var10000 = var3;
                  break label29;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
      }

      public fun scheduleTask(now: Long, delayed: kotlinx.coroutines.EventLoopImplBase.DelayedTaskQueue, eventLoop: EventLoopImplBase): Int {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield kotlinx/coroutines/EventLoopImplBase$DelayedTask._heap Ljava/lang/Object;
         // 06: astore 9
         // 08: invokestatic kotlinx/coroutines/EventLoop_commonKt.access$getDISPOSED_TASK$p ()Lkotlinx/coroutines/internal/Symbol;
         // 0b: astore 8
         // 0d: aload 9
         // 0f: aload 8
         // 11: if_acmpne 18
         // 14: aload 0
         // 15: monitorexit
         // 16: bipush 2
         // 17: ireturn
         // 18: aload 3
         // 19: checkcast kotlinx/coroutines/internal/ThreadSafeHeap
         // 1c: astore 8
         // 1e: aload 8
         // 20: monitorenter
         // 21: aload 8
         // 23: invokevirtual kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl ()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
         // 26: checkcast kotlinx/coroutines/EventLoopImplBase$DelayedTask
         // 29: astore 9
         // 2b: aload 4
         // 2d: invokestatic kotlinx/coroutines/EventLoopImplBase.access$isCompleted (Lkotlinx/coroutines/EventLoopImplBase;)Z
         // 30: istore 7
         // 32: iload 7
         // 34: ifeq 3e
         // 37: aload 8
         // 39: monitorexit
         // 3a: aload 0
         // 3b: monitorexit
         // 3c: bipush 1
         // 3d: ireturn
         // 3e: aload 9
         // 40: ifnonnull 4b
         // 43: aload 3
         // 44: lload 1
         // 45: putfield kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow J
         // 48: goto 71
         // 4b: aload 9
         // 4d: getfield kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime J
         // 50: lstore 5
         // 52: lload 5
         // 54: lload 1
         // 55: lsub
         // 56: lconst_0
         // 57: lcmp
         // 58: iflt 5e
         // 5b: goto 61
         // 5e: lload 5
         // 60: lstore 1
         // 61: lload 1
         // 62: aload 3
         // 63: getfield kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow J
         // 66: lsub
         // 67: lconst_0
         // 68: lcmp
         // 69: ifle 71
         // 6c: aload 3
         // 6d: lload 1
         // 6e: putfield kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow J
         // 71: aload 0
         // 72: getfield kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime J
         // 75: aload 3
         // 76: getfield kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow J
         // 79: lsub
         // 7a: lconst_0
         // 7b: lcmp
         // 7c: ifge 87
         // 7f: aload 0
         // 80: aload 3
         // 81: getfield kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow J
         // 84: putfield kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime J
         // 87: aload 8
         // 89: aload 0
         // 8a: checkcast kotlinx/coroutines/internal/ThreadSafeHeapNode
         // 8d: invokevirtual kotlinx/coroutines/internal/ThreadSafeHeap.addImpl (Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V
         // 90: aload 8
         // 92: monitorexit
         // 93: aload 0
         // 94: monitorexit
         // 95: bipush 0
         // 96: ireturn
         // 97: astore 3
         // 98: aload 8
         // 9a: monitorexit
         // 9b: aload 3
         // 9c: athrow
         // 9d: astore 3
         // 9e: aload 0
         // 9f: monitorexit
         // a0: aload 3
         // a1: athrow
      }

      public fun timeToExecute(now: Long): Boolean {
         var var3: Boolean;
         if (var1 - this.nanoTime >= 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("Delayed[nanos=");
         var1.append(this.nanoTime);
         var1.append(']');
         return var1.toString();
      }
   }

   internal class DelayedTaskQueue(timeNow: Long) : ThreadSafeHeap<EventLoopImplBase.DelayedTask> {
      public final var timeNow: Long
         private set

      init {
         this.timeNow = var1;
      }
   }
}
