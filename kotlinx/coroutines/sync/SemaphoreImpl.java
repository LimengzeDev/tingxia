package kotlinx.coroutines.sync

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.concurrent.atomic.AtomicLongFieldUpdater
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.reflect.KFunction
import kotlinx.atomicfu.AtomicInt
import kotlinx.atomicfu.AtomicLong
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.Waiter
import kotlinx.coroutines.internal.ConcurrentLinkedListKt
import kotlinx.coroutines.internal.Segment
import kotlinx.coroutines.internal.SegmentOrClosed
import kotlinx.coroutines.selects.SelectInstance

internal open class SemaphoreImpl(permits: Int, acquiredPermits: Int) : Semaphore {
   @JvmStatic
   private AtomicIntegerFieldUpdater _availablePermits$FU = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");
   @JvmStatic
   private AtomicLongFieldUpdater deqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
   @JvmStatic
   private AtomicLongFieldUpdater enqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
   @JvmStatic
   private AtomicReferenceFieldUpdater head$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");
   @JvmStatic
   private AtomicReferenceFieldUpdater tail$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");
   @Volatile
   @Volatile
   private int _availablePermits;
   @Volatile
   @Volatile
   private long deqIdx;
   @Volatile
   @Volatile
   private long enqIdx;
   @Volatile
   @Volatile
   private Object head;
   @Volatile
   @Volatile
   private Object tail;

   private final val _availablePermits: AtomicInt
   public open val availablePermits: Int
      public open get() {
         return Math.max(_availablePermits$FU.get(this), 0);
      }

   private final val deqIdx: AtomicLong
   private final val enqIdx: AtomicLong
   private final val head: AtomicRef<SemaphoreSegment>
   private final val onCancellationRelease: (Throwable) -> Unit
   private final val permits: Int
   private final val tail: AtomicRef<SemaphoreSegment>

   init {
      this.permits = var1;
      var var3: Boolean;
      if (var1 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         var var8: StringBuilder = new StringBuilder();
         var8.append("Semaphore should have at least 1 permit, but had ");
         var8.append(var1);
         throw new IllegalArgumentException(var8.toString().toString());
      } else {
         if (var2 >= 0 && var2 <= var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var var7: SemaphoreSegment = new SemaphoreSegment(0L, null, 2);
            this.head = var7;
            this.tail = var7;
            this._availablePermits = var1 - var2;
            this.onCancellationRelease = (new Function1<java.lang.Throwable, Unit>(this) {
               final SemaphoreImpl this$0;

               {
                  super(1);
                  this.this$0 = var1;
               }

               public final void invoke(java.lang.Throwable var1) {
                  this.this$0.release();
               }
            }) as Function1<java.lang.Throwable, Unit>;
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("The number of acquired permits should be in 0..");
            var5.append(var1);
            throw new IllegalArgumentException(var5.toString().toString());
         }
      }
   }

   private inline fun <W> acquire(waiter: W, suspend: (W) -> Boolean, onAcquired: (W) -> Unit) {
      while (this.decPermits() <= 0) {
         if (var2.invoke(var1) as java.lang.Boolean) {
            return;
         }
      }

      var3.invoke(var1);
   }

   private suspend fun acquireSlowPath() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:64)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:70)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:266)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:359)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:504)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:279)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted (Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
      // 04: invokestatic kotlinx/coroutines/CancellableContinuationKt.getOrCreateCancellableContinuation (Lkotlin/coroutines/Continuation;)Lkotlinx/coroutines/CancellableContinuationImpl;
      // 07: astore 2
      // 08: aload 0
      // 09: aload 2
      // 0a: checkcast kotlinx/coroutines/Waiter
      // 0d: invokestatic kotlinx/coroutines/sync/SemaphoreImpl.access$addAcquireToQueue (Lkotlinx/coroutines/sync/SemaphoreImpl;Lkotlinx/coroutines/Waiter;)Z
      // 10: ifne 1b
      // 13: aload 0
      // 14: aload 2
      // 15: checkcast kotlinx/coroutines/CancellableContinuation
      // 18: invokevirtual kotlinx/coroutines/sync/SemaphoreImpl.acquire (Lkotlinx/coroutines/CancellableContinuation;)V
      // 1b: aload 2
      // 1c: invokevirtual kotlinx/coroutines/CancellableContinuationImpl.getResult ()Ljava/lang/Object;
      // 1f: astore 2
      // 20: aload 2
      // 21: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 24: if_acmpne 2b
      // 27: aload 1
      // 28: invokestatic kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended (Lkotlin/coroutines/Continuation;)V
      // 2b: aload 2
      // 2c: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 2f: if_acmpne 34
      // 32: aload 2
      // 33: areturn
      // 34: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 37: areturn
      // 38: astore 1
      // 39: aload 2
      // 3a: invokevirtual kotlinx/coroutines/CancellableContinuationImpl.releaseClaimedReusableContinuation$kotlinx_coroutines_core ()V
      // 3d: aload 1
      // 3e: athrow
   }

   private fun addAcquireToQueue(waiter: Waiter): Boolean {
      var var11: AtomicReferenceFieldUpdater = tail$FU;
      var var7: SemaphoreSegment = tail$FU.get(this) as SemaphoreSegment;
      var var5: Long = enqIdx$FU.getAndIncrement(this);
      var var10: KFunction = <unrepresentable>.INSTANCE;
      var var3: Long = var5 / (long)SemaphoreKt.access$getSEGMENT_SIZE$p();

      var var2: Boolean;
      var var9: Any;
      do {
         var9 = ConcurrentLinkedListKt.findSegmentInternal(
            var7, var3, var10 as Function2<? super java.lang.Long, ? super SemaphoreSegment, ? extends SemaphoreSegment>
         );
         if (SegmentOrClosed.isClosed-impl(var9)) {
            break;
         }

         var var8: Segment = SegmentOrClosed.getSegment-impl(var9);

         while (true) {
            var var12: Segment = var11.get(this) as Segment;
            if (var12.id < var8.id) {
               if (!var8.tryIncPointers$kotlinx_coroutines_core()) {
                  var2 = 0;
                  break;
               }

               if (!var11.compareAndSet(this, var12, var8)) {
                  if (var8.decPointers$kotlinx_coroutines_core()) {
                     var8.remove();
                  }
                  continue;
               }

               if (var12.decPointers$kotlinx_coroutines_core()) {
                  var12.remove();
               }
            }

            var2 = 1;
            break;
         }
      } while (!var2);

      var7 = SegmentOrClosed.getSegment-impl(var9) as SemaphoreSegment;
      var2 = (int)(var5 % (long)SemaphoreKt.access$getSEGMENT_SIZE$p());
      if (var7.getAcquirers().compareAndSet(var2, null, var1)) {
         var1.invokeOnCancellation(var7, var2);
         return true;
      } else if (var7.getAcquirers().compareAndSet(var2, SemaphoreKt.access$getPERMIT$p(), SemaphoreKt.access$getTAKEN$p())) {
         if (var1 is CancellableContinuation) {
            (var1 as CancellableContinuation).resume(Unit.INSTANCE, this.onCancellationRelease);
         } else {
            if (var1 !is SelectInstance) {
               var var16: StringBuilder = new StringBuilder();
               var16.append("unexpected: ");
               var16.append(var1);
               throw new IllegalStateException(var16.toString().toString());
            }

            (var1 as SelectInstance).selectInRegistrationPhase(Unit.INSTANCE);
         }

         return true;
      } else {
         if (DebugKt.getASSERTIONS_ENABLED()) {
            var var14: Boolean;
            if (var7.getAcquirers().get(var2) === SemaphoreKt.access$getBROKEN$p()) {
               var14 = true;
            } else {
               var14 = false;
            }

            if (!var14) {
               throw new AssertionError();
            }
         }

         return false;
      }
   }

   private fun coerceAvailablePermitsAtMaximum() {
      var var2: Int;
      var var3: AtomicIntegerFieldUpdater;
      do {
         var3 = _availablePermits$FU;
         var2 = _availablePermits$FU.get(this);
      } while (var2 > this.permits && !var3.compareAndSet(this, var2, this.permits));
   }

   private fun decPermits(): Int {
      var var1: Int;
      do {
         var1 = _availablePermits$FU.getAndDecrement(this);
      } while (var1 > this.permits);

      return var1;
   }

   private fun Any.tryResumeAcquire(): Boolean {
      var var2: Boolean;
      if (var1 is CancellableContinuation) {
         var var4: CancellableContinuation = var1 as CancellableContinuation;
         var var3: Any = (var1 as CancellableContinuation).tryResume(Unit.INSTANCE, null, this.onCancellationRelease);
         if (var3 != null) {
            var4.completeResume(var3);
            var2 = true;
         } else {
            var2 = false;
         }
      } else {
         if (var1 !is SelectInstance) {
            var var5: StringBuilder = new StringBuilder();
            var5.append("unexpected: ");
            var5.append(var1);
            throw new IllegalStateException(var5.toString().toString());
         }

         var2 = (var1 as SelectInstance).trySelect(this, Unit.INSTANCE);
      }

      return var2;
   }

   private fun tryResumeNextFromQueue(): Boolean {
      var var9: AtomicReferenceFieldUpdater = head$FU;
      var var11: SemaphoreSegment = head$FU.get(this) as SemaphoreSegment;
      var var6: Long = deqIdx$FU.getAndIncrement(this);
      var var4: Long = var6 / (long)SemaphoreKt.access$getSEGMENT_SIZE$p();
      var var12: KFunction = <unrepresentable>.INSTANCE;

      var var1: Boolean;
      var var10: Any;
      do {
         var10 = ConcurrentLinkedListKt.findSegmentInternal(
            var11, var4, var12 as Function2<? super java.lang.Long, ? super SemaphoreSegment, ? extends SemaphoreSegment>
         );
         if (SegmentOrClosed.isClosed-impl(var10)) {
            break;
         }

         var var8: Segment = SegmentOrClosed.getSegment-impl(var10);

         while (true) {
            var var13: Segment = var9.get(this) as Segment;
            if (var13.id < var8.id) {
               if (!var8.tryIncPointers$kotlinx_coroutines_core()) {
                  var1 = false;
                  break;
               }

               if (!var9.compareAndSet(this, var13, var8)) {
                  if (var8.decPointers$kotlinx_coroutines_core()) {
                     var8.remove();
                  }
                  continue;
               }

               if (var13.decPointers$kotlinx_coroutines_core()) {
                  var13.remove();
               }
            }

            var1 = true;
            break;
         }
      } while (!var1);

      var var15: SemaphoreSegment = SegmentOrClosed.getSegment-impl(var10) as SemaphoreSegment;
      var15.cleanPrev();
      if (var15.id > var4) {
         return false;
      } else {
         var var2: Int = (int)(var6 % (long)SemaphoreKt.access$getSEGMENT_SIZE$p());
         var var17: Any = var15.getAcquirers().getAndSet(var2, SemaphoreKt.access$getPERMIT$p());
         if (var17 == null) {
            var var3: Int = SemaphoreKt.access$getMAX_SPIN_CYCLES$p();

            for (int var14 = 0; var14 < var3; var14++) {
               if (var15.getAcquirers().get(var2) === SemaphoreKt.access$getTAKEN$p()) {
                  return true;
               }
            }

            return var15.getAcquirers().compareAndSet(var2, SemaphoreKt.access$getPERMIT$p(), SemaphoreKt.access$getBROKEN$p()) xor true;
         } else {
            return var17 != SemaphoreKt.access$getCANCELLED$p() && this.tryResumeAcquire(var17);
         }
      }
   }

   public override suspend fun acquire() {
      return acquire$suspendImpl(this, var1);
   }

   protected fun acquire(waiter: CancellableContinuation<Unit>) {
      while (true) {
         if (this.decPermits() > 0) {
            var1.resume(Unit.INSTANCE, this.onCancellationRelease);
         } else if (!this.addAcquireToQueue(var1 as Waiter)) {
            continue;
         }

         return;
      }
   }

   protected fun onAcquireRegFunction(select: SelectInstance<*>, ignoredParam: Any?) {
      while (true) {
         if (this.decPermits() > 0) {
            var1.selectInRegistrationPhase(Unit.INSTANCE);
         } else if (!this.addAcquireToQueue(var1 as Waiter)) {
            continue;
         }

         return;
      }
   }

   public override fun release() {
      while (true) {
         var var1: Int = _availablePermits$FU.getAndIncrement(this);
         if (var1 < this.permits) {
            if (var1 >= 0) {
               return;
            }

            if (!this.tryResumeNextFromQueue()) {
               continue;
            }

            return;
         }

         this.coerceAvailablePermitsAtMaximum();
         var var2: StringBuilder = new StringBuilder();
         var2.append("The number of released permits cannot be greater than ");
         var2.append(this.permits);
         throw new IllegalStateException(var2.toString().toString());
      }
   }

   public override fun tryAcquire(): Boolean {
      while (true) {
         var var2: AtomicIntegerFieldUpdater = _availablePermits$FU;
         var var1: Int = _availablePermits$FU.get(this);
         if (var1 > this.permits) {
            this.coerceAvailablePermitsAtMaximum();
         } else {
            if (var1 <= 0) {
               return false;
            }

            if (var2.compareAndSet(this, var1, var1 - 1)) {
               return true;
            }
         }
      }
   }
}
