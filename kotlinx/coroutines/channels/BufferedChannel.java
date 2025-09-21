package kotlinx.coroutines.channels

import java.util.ArrayList
import java.util.NoSuchElementException
import java.util.concurrent.CancellationException
import java.util.concurrent.atomic.AtomicLongFieldUpdater
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.TypeIntrinsics
import kotlinx.atomicfu.AtomicLong
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.CancellableContinuationKt
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DebugStringsKt
import kotlinx.coroutines.Waiter
import kotlinx.coroutines.internal.ConcurrentLinkedListKt
import kotlinx.coroutines.internal.ConcurrentLinkedListNode
import kotlinx.coroutines.internal.InlineList
import kotlinx.coroutines.internal.OnUndeliveredElementKt
import kotlinx.coroutines.internal.Segment
import kotlinx.coroutines.internal.SegmentOrClosed
import kotlinx.coroutines.internal.StackTraceRecoveryKt
import kotlinx.coroutines.internal.Symbol
import kotlinx.coroutines.internal.UndeliveredElementException
import kotlinx.coroutines.selects.SelectClause1
import kotlinx.coroutines.selects.SelectClause1Impl
import kotlinx.coroutines.selects.SelectClause2
import kotlinx.coroutines.selects.SelectClause2Impl
import kotlinx.coroutines.selects.SelectImplementation
import kotlinx.coroutines.selects.SelectInstance
import kotlinx.coroutines.selects.TrySelectDetailedResult

internal open class BufferedChannel<E>(capacity: Int, onUndeliveredElement: ((Any) -> Unit)?) : Channel<E> {
   @JvmStatic
   private AtomicReferenceFieldUpdater _closeCause$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");
   @JvmStatic
   private AtomicLongFieldUpdater bufferEnd$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");
   @JvmStatic
   private AtomicReferenceFieldUpdater bufferEndSegment$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");
   @JvmStatic
   private AtomicReferenceFieldUpdater closeHandler$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");
   @JvmStatic
   private AtomicLongFieldUpdater completedExpandBuffersAndPauseFlag$FU = AtomicLongFieldUpdater.newUpdater(
      BufferedChannel.class, "completedExpandBuffersAndPauseFlag"
   );
   @JvmStatic
   private AtomicReferenceFieldUpdater receiveSegment$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");
   @JvmStatic
   private AtomicLongFieldUpdater receivers$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");
   @JvmStatic
   private AtomicReferenceFieldUpdater sendSegment$FU = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");
   @JvmStatic
   private AtomicLongFieldUpdater sendersAndCloseStatus$FU = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");
   @Volatile
   @Volatile
   private Object _closeCause;
   @Volatile
   @Volatile
   private long bufferEnd;
   @Volatile
   @Volatile
   private Object bufferEndSegment;
   @Volatile
   @Volatile
   private Object closeHandler;
   @Volatile
   @Volatile
   private long completedExpandBuffersAndPauseFlag;
   @Volatile
   @Volatile
   private Object receiveSegment;
   @Volatile
   @Volatile
   private long receivers;
   @Volatile
   @Volatile
   private Object sendSegment;
   @Volatile
   @Volatile
   private long sendersAndCloseStatus;

   private final val _closeCause: AtomicRef<Any?>
   private final val bufferEnd: AtomicLong
   private final val bufferEndCounter: Long
      private final get() {
         return bufferEnd$FU.get(this);
      }

   private final val bufferEndSegment: AtomicRef<ChannelSegment<Any>>
   private final val capacity: Int
   protected final val closeCause: Throwable?
      protected final get() {
         return _closeCause$FU.get(this) as java.lang.Throwable;
      }

   private final val closeHandler: AtomicRef<Any?>
   private final val completedExpandBuffersAndPauseFlag: AtomicLong
   public open val isClosedForReceive: Boolean
      public open get() {
         return this.isClosedForReceive0(sendersAndCloseStatus$FU.get(this));
      }

   public open val isClosedForSend: Boolean
      public open get() {
         return this.isClosedForSend0(sendersAndCloseStatus$FU.get(this));
      }

   protected open val isConflatedDropOldest: Boolean
      protected open get() {
         return false;
      }

   public open val isEmpty: Boolean
      public open get() {
         if (this.isClosedForReceive()) {
            return false;
         } else {
            return !this.hasElements$kotlinx_coroutines_core() && this.isClosedForReceive() xor true;
         }
      }

   private final val isRendezvousOrUnlimited: Boolean
      private final get() {
         var var1: Long = this.getBufferEndCounter();
         var var3: Boolean;
         if (var1 != 0L && var1 != java.lang.Long.MAX_VALUE) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      }

   public open val onReceive: SelectClause1<Any>
      public open get() {
         var var1: <unrepresentable> = <unrepresentable>.INSTANCE;
         var var3: Function3 = TypeIntrinsics.beforeCheckcastToFunctionOfArity(var1, 3) as Function3;
         var var2: <unrepresentable> = <unrepresentable>.INSTANCE;
         return new SelectClause1Impl<>(
            this,
            var3,
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 3) as Function3<Object, Object, Object, ? extends Object>,
            this.onUndeliveredElementReceiveCancellationConstructor
         );
      }

   public open val onReceiveCatching: SelectClause1<ChannelResult<Any>>
      public open get() {
         var var1: <unrepresentable> = <unrepresentable>.INSTANCE;
         var var3: Function3 = TypeIntrinsics.beforeCheckcastToFunctionOfArity(var1, 3) as Function3;
         var var2: <unrepresentable> = <unrepresentable>.INSTANCE;
         return new SelectClause1Impl<>(
            this,
            var3,
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 3) as Function3<Object, Object, Object, ? extends Object>,
            this.onUndeliveredElementReceiveCancellationConstructor
         );
      }

   public open val onReceiveOrNull: SelectClause1<Any?>
      public open get() {
         var var1: <unrepresentable> = <unrepresentable>.INSTANCE;
         var var3: Function3 = TypeIntrinsics.beforeCheckcastToFunctionOfArity(var1, 3) as Function3;
         var var2: <unrepresentable> = <unrepresentable>.INSTANCE;
         return new SelectClause1Impl<>(
            this,
            var3,
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 3) as Function3<Object, Object, Object, ? extends Object>,
            this.onUndeliveredElementReceiveCancellationConstructor
         );
      }

   public open val onSend: SelectClause2<Any, BufferedChannel<Any>>
      public open get() {
         var var1: <unrepresentable> = <unrepresentable>.INSTANCE;
         var var3: Function3 = TypeIntrinsics.beforeCheckcastToFunctionOfArity(var1, 3) as Function3;
         var var2: <unrepresentable> = <unrepresentable>.INSTANCE;
         return new SelectClause2Impl<>(this, var3, TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 3) as Function3, null, 8, null);
      }

   internal final val onUndeliveredElement: ((Any) -> Unit)?
   private final val onUndeliveredElementReceiveCancellationConstructor: ((SelectInstance<*>, Any?, Any?) -> (Throwable) -> Unit)?
   private final val receiveException: Throwable
      private final get() {
         var var2: java.lang.Throwable = this.getCloseCause();
         var var1: java.lang.Throwable = var2;
         if (var2 == null) {
            var1 = new ClosedReceiveChannelException("Channel was closed");
         }

         return var1;
      }

   private final val receiveSegment: AtomicRef<ChannelSegment<Any>>
   private final val receivers: AtomicLong
   internal final val receiversCounter: Long
      internal final get() {
         return receivers$FU.get(this);
      }

   protected final val sendException: Throwable
      protected final get() {
         var var2: java.lang.Throwable = this.getCloseCause();
         var var1: java.lang.Throwable = var2;
         if (var2 == null) {
            var1 = new ClosedSendChannelException("Channel was closed");
         }

         return var1;
      }

   private final val sendSegment: AtomicRef<ChannelSegment<Any>>
   private final val sendersAndCloseStatus: AtomicLong
   internal final val sendersCounter: Long
      internal final get() {
         return sendersAndCloseStatus$FU.get(this) and 1152921504606846975L;
      }

   private final val isClosedForReceive0: Boolean
      private final get() {
         return this.isClosed(var1, true);
      }

   private final val isClosedForSend0: Boolean
      private final get() {
         return this.isClosed(var1, false);
      }


   init {
      this.capacity = var1;
      this.onUndeliveredElement = var2;
      var var3: Boolean;
      if (var1 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         this.bufferEnd = BufferedChannelKt.access$initialBufferEnd(var1);
         this.completedExpandBuffersAndPauseFlag = this.getBufferEndCounter();
         var var4: ChannelSegment = new ChannelSegment<>(0L, null, this, 3);
         this.sendSegment = var4;
         this.receiveSegment = var4;
         if (this.isRendezvousOrUnlimited()) {
            var4 = BufferedChannelKt.access$getNULL_SEGMENT$p();
         }

         this.bufferEndSegment = var4;
         var var6: Function3;
         if (var2 != null) {
            var6 = (new Function3<SelectInstance<?>, Object, Object, Function1<? super java.lang.Throwable, ? extends Unit>>(this) {
               final BufferedChannel<E> this$0;

               {
                  super(3);
                  this.this$0 = var1;
               }

               public final Function1<java.lang.Throwable, Unit> invoke(SelectInstance<?> var1, Object var2, Object var3) {
                  return (new Function1<java.lang.Throwable, Unit>(var3, this.this$0, var1) {
                     final Object $element;
                     final SelectInstance<?> $select;
                     final BufferedChannel<E> this$0;

                     {
                        super(1);
                        this.$element = var1;
                        this.this$0 = var2;
                        this.$select = var3;
                     }

                     public final void invoke(java.lang.Throwable var1) {
                        if (this.$element != BufferedChannelKt.getCHANNEL_CLOSED()) {
                           OnUndeliveredElementKt.callUndeliveredElement(this.this$0.onUndeliveredElement, (E)this.$element, this.$select.getContext());
                        }
                     }
                  }) as Function1<java.lang.Throwable, Unit>;
               }
            }) as Function3;
         } else {
            var6 = null;
         }

         this.onUndeliveredElementReceiveCancellationConstructor = var6;
         this._closeCause = BufferedChannelKt.access$getNO_CLOSE_CAUSE$p();
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Invalid channel capacity: ");
         var5.append(var1);
         var5.append(", should be >=0");
         throw new IllegalArgumentException(var5.toString().toString());
      }
   }

   private fun bufferOrRendezvousSend(curSenders: Long): Boolean {
      var var3: Boolean;
      if (var1 >= this.getBufferEndCounter() && var1 >= this.getReceiversCounter$kotlinx_coroutines_core() + (long)this.capacity) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   private fun cancelSuspendedReceiveRequests(lastSegment: ChannelSegment<Any>, sendersCounter: Long) {
      var var5: Any = InlineList.constructor-impl$default(null, 1, null);
      var var6: ChannelSegment = var1;
      var var8: Any = var5;

      label61:
      while (true) {
         var5 = var8;
         if (var6 == null) {
            break;
         }

         var var4: Int = BufferedChannelKt.SEGMENT_SIZE - 1;

         while (-1 < var4) {
            var5 = var8;
            if (var6.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)var4 < var2) {
               break label61;
            }

            while (true) {
               var var7: Any = var6.getState$kotlinx_coroutines_core(var4);
               if (var7 != null && var7 != BufferedChannelKt.access$getIN_BUFFER$p()) {
                  if (var7 is WaiterEB) {
                     if (var6.casState$kotlinx_coroutines_core(var4, var7, BufferedChannelKt.getCHANNEL_CLOSED())) {
                        var5 = InlineList.plus-FjFbRPM(var8, (var7 as WaiterEB).waiter);
                        var6.onCancelledRequest(var4, true);
                        break;
                     }
                  } else {
                     var5 = var8;
                     if (var7 !is Waiter) {
                        break;
                     }

                     if (var6.casState$kotlinx_coroutines_core(var4, var7, BufferedChannelKt.getCHANNEL_CLOSED())) {
                        var5 = InlineList.plus-FjFbRPM(var8, var7);
                        var6.onCancelledRequest(var4, true);
                        break;
                     }
                  }
               } else if (var6.casState$kotlinx_coroutines_core(var4, var7, BufferedChannelKt.getCHANNEL_CLOSED())) {
                  var6.onSlotCleaned();
                  var5 = var8;
                  break;
               }
            }

            var4--;
            var8 = var5;
         }

         var6 = var6.getPrev();
      }

      if (var5 != null) {
         if (var5 !is ArrayList) {
            this.resumeReceiverOnClosedChannel(var5 as Waiter);
         } else {
            var8 = var5 as ArrayList;

            for (int var10 = ((ArrayList)var5).size() - 1; -1 < var10; var10--) {
               this.resumeReceiverOnClosedChannel(var8.get(var10) as Waiter);
            }
         }
      }
   }

   private fun closeLinkedList(): ChannelSegment<Any> {
      var var3: Any = bufferEndSegment$FU.get(this);
      var var2: ChannelSegment = sendSegment$FU.get(this) as ChannelSegment;
      var var1: Any = var3;
      if (var2.id > (var3 as ChannelSegment).id) {
         var1 = var2;
      }

      var3 = receiveSegment$FU.get(this) as ChannelSegment;
      var2 = (ChannelSegment)var1;
      if (((ChannelSegment)var3).id > (var1 as ChannelSegment).id) {
         var2 = (ChannelSegment)var3;
      }

      return ConcurrentLinkedListKt.close(var2);
   }

   private fun completeCancel(sendersCur: Long) {
      this.removeUnprocessedElements(this.completeClose(var1));
   }

   private fun completeClose(sendersCur: Long): ChannelSegment<Any> {
      var var5: ChannelSegment = this.closeLinkedList();
      if (this.isConflatedDropOldest()) {
         var var3: Long = this.markAllEmptyCellsAsClosed(var5);
         if (var3 != -1L) {
            this.dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(var3);
         }
      }

      this.cancelSuspendedReceiveRequests(var5, var1);
      return var5;
   }

   private fun completeCloseOrCancel() {
      this.isClosedForSend();
   }

   private fun expandBuffer() {
      if (!this.isRendezvousOrUnlimited()) {
         var var5: ChannelSegment = bufferEndSegment$FU.get(this) as ChannelSegment;

         while (true) {
            var var1: Long = bufferEnd$FU.getAndIncrement(this);
            var var3: Long = var1 / (long)BufferedChannelKt.SEGMENT_SIZE;
            if (this.getSendersCounter$kotlinx_coroutines_core() <= var1) {
               if (var5.id < var3 && var5.getNext() != null) {
                  this.moveSegmentBufferEndToSpecifiedOrLast(var3, var5);
               }

               incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
               return;
            }

            var var6: ChannelSegment = var5;
            if (var5.id != var3) {
               var6 = this.findSegmentBufferEnd(var3, var5, var1);
               if (var6 == null) {
                  continue;
               }
            }

            if (this.updateCellExpandBuffer(var6, (int)(var1 % (long)BufferedChannelKt.SEGMENT_SIZE), var1)) {
               incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
               return;
            }

            incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
            var5 = var6;
         }
      }
   }

   private fun findSegmentBufferEnd(id: Long, startFrom: ChannelSegment<Any>, currentBufferEndCounter: Long): ChannelSegment<Any>? {
      var var12: AtomicReferenceFieldUpdater = bufferEndSegment$FU;
      var var9: Function2 = BufferedChannelKt.createSegmentFunction() as Function2;

      var var6: Boolean;
      var var10: Any;
      do {
         var10 = ConcurrentLinkedListKt.findSegmentInternal(var3, var1, var9);
         if (SegmentOrClosed.isClosed-impl(var10)) {
            break;
         }

         var var13: Segment = SegmentOrClosed.getSegment-impl(var10);

         while (true) {
            var var11: Segment = var12.get(this) as Segment;
            if (var11.id < var13.id) {
               if (!var13.tryIncPointers$kotlinx_coroutines_core()) {
                  var6 = false;
                  break;
               }

               if (!var12.compareAndSet(this, var11, var13)) {
                  if (var13.decPointers$kotlinx_coroutines_core()) {
                     var13.remove();
                  }
                  continue;
               }

               if (var11.decPointers$kotlinx_coroutines_core()) {
                  var11.remove();
               }
            }

            var6 = true;
            break;
         }
      } while (!var6);

      if (SegmentOrClosed.isClosed-impl(var10)) {
         this.completeCloseOrCancel();
         this.moveSegmentBufferEndToSpecifiedOrLast(var1, var3);
         incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
         var3 = null;
      } else {
         var3 = SegmentOrClosed.getSegment-impl(var10) as ChannelSegment;
         if (var3.id > var1) {
            if (bufferEnd$FU.compareAndSet(this, var4 + 1L, var3.id * (long)BufferedChannelKt.SEGMENT_SIZE)) {
               this.incCompletedExpandBufferAttempts(var3.id * (long)BufferedChannelKt.SEGMENT_SIZE - var4);
               var3 = null;
            } else {
               incCompletedExpandBufferAttempts$default(this, 0L, 1, null);
               var3 = null;
            }
         } else if (DebugKt.getASSERTIONS_ENABLED()) {
            var6 = false;
            if (var3.id == var1) {
               var6 = true;
            }

            if (!var6) {
               throw new AssertionError();
            }
         }
      }

      return var3;
   }

   private fun findSegmentReceive(id: Long, startFrom: ChannelSegment<Any>): ChannelSegment<Any>? {
      var var13: AtomicReferenceFieldUpdater = receiveSegment$FU;
      var var10: Function2 = BufferedChannelKt.createSegmentFunction() as Function2;

      var var4: Boolean;
      var var9: Any;
      do {
         var9 = (ChannelSegment)ConcurrentLinkedListKt.findSegmentInternal(var3, var1, var10);
         if (SegmentOrClosed.isClosed-impl(var9)) {
            break;
         }

         var var11: Segment = SegmentOrClosed.getSegment-impl(var9);

         while (true) {
            var var12: Segment = var13.get(this) as Segment;
            if (var12.id < var11.id) {
               if (!var11.tryIncPointers$kotlinx_coroutines_core()) {
                  var4 = false;
                  break;
               }

               if (!var13.compareAndSet(this, var12, var11)) {
                  if (var11.decPointers$kotlinx_coroutines_core()) {
                     var11.remove();
                  }
                  continue;
               }

               if (var12.decPointers$kotlinx_coroutines_core()) {
                  var12.remove();
               }
            }

            var4 = true;
            break;
         }
      } while (!var4);

      if (SegmentOrClosed.isClosed-impl(var9)) {
         this.completeCloseOrCancel();
         var9 = null;
         if (var3.id * (long)BufferedChannelKt.SEGMENT_SIZE < this.getSendersCounter$kotlinx_coroutines_core()) {
            var3.cleanPrev();
            var9 = null;
         }
      } else {
         var3 = SegmentOrClosed.getSegment-impl(var9) as ChannelSegment;
         if (!this.isRendezvousOrUnlimited() && var1 <= this.getBufferEndCounter() / (long)BufferedChannelKt.SEGMENT_SIZE) {
            var var20: AtomicReferenceFieldUpdater = bufferEndSegment$FU;

            while (true) {
               var var21: Segment = var20.get(this) as Segment;
               var var18: Segment = var3;
               if (var21.id >= var3.id || !var3.tryIncPointers$kotlinx_coroutines_core()) {
                  break;
               }

               if (var20.compareAndSet(this, var21, var18)) {
                  if (var21.decPointers$kotlinx_coroutines_core()) {
                     var21.remove();
                  }
                  break;
               }

               if (var18.decPointers$kotlinx_coroutines_core()) {
                  var18.remove();
               }
            }
         }

         if (var3.id > var1) {
            this.updateReceiversCounterIfLower(var3.id * (long)BufferedChannelKt.SEGMENT_SIZE);
            var9 = null;
            if (var3.id * (long)BufferedChannelKt.SEGMENT_SIZE < this.getSendersCounter$kotlinx_coroutines_core()) {
               var3.cleanPrev();
               var9 = null;
            }
         } else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               var4 = false;
               if (var3.id == var1) {
                  var4 = true;
               }

               if (!var4) {
                  throw new AssertionError();
               }
            }

            var9 = var3;
         }
      }

      return var9;
   }

   private fun findSegmentSend(id: Long, startFrom: ChannelSegment<Any>): ChannelSegment<Any>? {
      var var11: AtomicReferenceFieldUpdater = sendSegment$FU;
      var var9: Function2 = BufferedChannelKt.createSegmentFunction() as Function2;

      var var4: Boolean;
      var var7: Any;
      do {
         var7 = (ChannelSegment)ConcurrentLinkedListKt.findSegmentInternal(var3, var1, var9);
         if (SegmentOrClosed.isClosed-impl(var7)) {
            break;
         }

         var var8: Segment = SegmentOrClosed.getSegment-impl(var7);

         while (true) {
            var var10: Segment = var11.get(this) as Segment;
            if (var10.id < var8.id) {
               if (!var8.tryIncPointers$kotlinx_coroutines_core()) {
                  var4 = false;
                  break;
               }

               if (!var11.compareAndSet(this, var10, var8)) {
                  if (var8.decPointers$kotlinx_coroutines_core()) {
                     var8.remove();
                  }
                  continue;
               }

               if (var10.decPointers$kotlinx_coroutines_core()) {
                  var10.remove();
               }
            }

            var4 = true;
            break;
         }
      } while (!var4);

      if (SegmentOrClosed.isClosed-impl(var7)) {
         this.completeCloseOrCancel();
         var7 = null;
         if (var3.id * (long)BufferedChannelKt.SEGMENT_SIZE < this.getReceiversCounter$kotlinx_coroutines_core()) {
            var3.cleanPrev();
            var7 = null;
         }
      } else {
         var3 = SegmentOrClosed.getSegment-impl(var7) as ChannelSegment;
         if (var3.id > var1) {
            this.updateSendersCounterIfLower(var3.id * (long)BufferedChannelKt.SEGMENT_SIZE);
            var7 = null;
            if (var3.id * (long)BufferedChannelKt.SEGMENT_SIZE < this.getReceiversCounter$kotlinx_coroutines_core()) {
               var3.cleanPrev();
               var7 = null;
            }
         } else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               var4 = false;
               if (var3.id == var1) {
                  var4 = true;
               }

               if (!var4) {
                  throw new AssertionError();
               }
            }

            var7 = var3;
         }
      }

      return var7;
   }

   fun `getAndUpdate$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Any, var3: Any): Any {
      var var4: Any;
      do {
         var4 = var1.get(var3);
      } while (!var1.compareAndSet(var3, var4, var2.invoke(var4)));

      return var4;
   }

   private fun incCompletedExpandBufferAttempts(nAttempts: Long) {
      var var3: Boolean;
      if ((completedExpandBuffersAndPauseFlag$FU.addAndGet(this, var1) and 4611686018427387904L) != 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         do {
            if ((completedExpandBuffersAndPauseFlag$FU.get(this) and 4611686018427387904L) != 0L) {
               var3 = true;
            } else {
               var3 = false;
            }
         } while (var3);
      }
   }

   private fun invokeCloseHandler() {
      var var3: AtomicReferenceFieldUpdater = closeHandler$FU;

      var var1: Symbol;
      var var2: Any;
      do {
         var2 = var3.get(this);
         if (var2 == null) {
            var1 = BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p();
         } else {
            var1 = BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p();
         }
      } while (!var3.compareAndSet(this, var2, var1));

      if (var2 != null) {
         var var4: Function1 = TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 1) as Function1;
         (var2 as Function1).invoke(this.getCloseCause());
      }
   }

   private fun isCellNonEmpty(segment: ChannelSegment<Any>, index: Int, globalIndex: Long): Boolean {
      var var6: Any;
      do {
         var6 = var1.getState$kotlinx_coroutines_core(var2);
         var var5: Boolean = false;
         if (var6 != null && var6 != BufferedChannelKt.access$getIN_BUFFER$p()) {
            if (var6 === BufferedChannelKt.BUFFERED) {
               return true;
            }

            if (var6 === BufferedChannelKt.access$getINTERRUPTED_SEND$p()) {
               return false;
            }

            if (var6 === BufferedChannelKt.getCHANNEL_CLOSED()) {
               return false;
            }

            if (var6 === BufferedChannelKt.access$getDONE_RCV$p()) {
               return false;
            }

            if (var6 === BufferedChannelKt.access$getPOISONED$p()) {
               return false;
            }

            if (var6 === BufferedChannelKt.access$getRESUMING_BY_EB$p()) {
               return true;
            }

            if (var6 === BufferedChannelKt.access$getRESUMING_BY_RCV$p()) {
               return false;
            }

            if (var3 == this.getReceiversCounter$kotlinx_coroutines_core()) {
               var5 = true;
            }

            return var5;
         }
      } while (!var1.casState$kotlinx_coroutines_core(var2, var6, BufferedChannelKt.access$getPOISONED$p()));

      this.expandBuffer();
      return false;
   }

   private fun isClosed(sendersAndCloseStatusCur: Long, isClosedForReceive: Boolean): Boolean {
      var var4: Int = (int)(var1 shr 60);
      var var5: Boolean = false;
      if (var4 != 0) {
         var5 = false;
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  var var7: StringBuilder = new StringBuilder();
                  var7.append("unexpected close status: ");
                  var7.append(var4);
                  throw new IllegalStateException(var7.toString().toString());
               }

               this.completeCancel(var1 and 1152921504606846975L);
            } else {
               this.completeClose(var1 and 1152921504606846975L);
               if (var3 && this.hasElements$kotlinx_coroutines_core()) {
                  return false;
               }
            }

            var5 = true;
         }
      }

      return var5;
   }

   fun `loop$atomicfu`(var1: AtomicLongFieldUpdater, var2: (java.lang.Long?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   fun `loop$atomicfu`(var1: AtomicReferenceFieldUpdater, var2: (Any?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   private fun markAllEmptyCellsAsClosed(lastSegment: ChannelSegment<Any>): Long {
      var var6: ChannelSegment;
      do {
         label34:
         for (int var2 = BufferedChannelKt.SEGMENT_SIZE - 1; -1 < var2; var2--) {
            var var3: Long = var1.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)var2;
            if (var1.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)var2 < this.getReceiversCounter$kotlinx_coroutines_core()) {
               return -1L;
            }

            do {
               var6 = (ChannelSegment)var1.getState$kotlinx_coroutines_core(var2);
               if (var6 != null && var6 != BufferedChannelKt.access$getIN_BUFFER$p()) {
                  if (var6 === BufferedChannelKt.BUFFERED) {
                     return var3;
                  }
                  continue label34;
               }
            } while (!var1.casState$kotlinx_coroutines_core(var2, var6, BufferedChannelKt.getCHANNEL_CLOSED()));

            var1.onSlotCleaned();
         }

         var6 = var1.getPrev();
         var1 = var6;
      } while (var6 != null);

      return -1L;
   }

   private fun markCancellationStarted() {
      var var3: AtomicLongFieldUpdater = sendersAndCloseStatus$FU;

      var var1: Long;
      do {
         var1 = var3.get(this);
      } while (
         (int)(var1 >> 60) == 0 && !var3.compareAndSet(this, var1, BufferedChannelKt.access$constructSendersAndCloseStatus(1152921504606846975L & var1, 1))
      );
   }

   private fun markCancelled() {
      var var3: AtomicLongFieldUpdater = sendersAndCloseStatus$FU;

      var var1: Long;
      do {
         var1 = var3.get(this);
      } while (!var3.compareAndSet(this, var1, BufferedChannelKt.access$constructSendersAndCloseStatus(1152921504606846975L & var1, 3)));
   }

   private fun markClosed() {
      var var6: AtomicLongFieldUpdater = sendersAndCloseStatus$FU;

      var var2: Long;
      var var4: Long;
      do {
         var4 = var6.get(this);
         var var1: Int = (int)(var4 shr 60);
         if ((int)(var4 shr 60) != 0) {
            if (var1 != 1) {
               return;
            }

            var2 = BufferedChannelKt.access$constructSendersAndCloseStatus(var4 and 1152921504606846975L, 3);
         } else {
            var2 = BufferedChannelKt.access$constructSendersAndCloseStatus(var4 and 1152921504606846975L, 2);
         }
      } while (!var6.compareAndSet(this, var4, var2));
   }

   private fun moveSegmentBufferEndToSpecifiedOrLast(id: Long, startFrom: ChannelSegment<Any>) {
      while (true) {
         var var8: ChannelSegment = var3;
         if (var3.id < var1) {
            var8 = var3.getNext();
            if (var8 != null) {
               var3 = var8;
               continue;
            }

            var8 = var3;
         }

         while (true) {
            if (var8.isRemoved()) {
               var3 = var8.getNext();
               if (var3 != null) {
                  var8 = var3;
                  continue;
               }
            }

            var var13: AtomicReferenceFieldUpdater = bufferEndSegment$FU;

            while (true) {
               var var9: Segment = var13.get(this) as Segment;
               var var10: Segment = var8;
               var var4: Boolean;
               if (var9.id >= var8.id) {
                  var4 = true;
               } else if (!var10.tryIncPointers$kotlinx_coroutines_core()) {
                  var4 = false;
               } else {
                  if (!var13.compareAndSet(this, var9, var10)) {
                     if (var10.decPointers$kotlinx_coroutines_core()) {
                        var10.remove();
                     }
                     continue;
                  }

                  var4 = true;
                  if (var9.decPointers$kotlinx_coroutines_core()) {
                     var9.remove();
                     var4 = true;
                  }
               }

               if (var4) {
                  return;
               }
               break;
            }
         }
      }
   }

   private fun onClosedReceiveCatchingOnNoWaiterSuspend(cont: CancellableContinuation<ChannelResult<Any>>) {
      var var2: Continuation = var1;
      var var3: Result.Companion = Result.Companion;
      var2.resumeWith(Result.constructor-impl(ChannelResult.box-impl(ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause()))));
   }

   private fun onClosedReceiveOnNoWaiterSuspend(cont: CancellableContinuation<Any>) {
      var var3: Continuation = var1;
      var var2: Result.Companion = Result.Companion;
      var3.resumeWith(Result.constructor-impl(ResultKt.createFailure(this.getReceiveException())));
   }

   private fun onClosedSelectOnReceive(select: SelectInstance<*>) {
      var1.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
   }

   private fun onClosedSelectOnSend(element: Any, select: SelectInstance<*>) {
      if (this.onUndeliveredElement != null) {
         OnUndeliveredElementKt.callUndeliveredElement(this.onUndeliveredElement, (E)var1, var2.getContext());
      }

      var2.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
   }

   private suspend fun onClosedSend(element: Any) {
      var var4: CancellableContinuationImpl;
      label37: {
         var4 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var2), 1);
         var4.initCancellability();
         var var5: CancellableContinuation = var4;
         if (this.onUndeliveredElement != null) {
            var1 = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(this.onUndeliveredElement, var1, null, 2, null);
            if (var1 != null) {
               var var13: java.lang.Throwable = var1;
               ExceptionsKt.addSuppressed(var1, this.getSendException());
               var var15: Continuation = var5;
               var1 = Result.Companion;
               var var10: java.lang.Throwable = var13;
               if (DebugKt.getRECOVER_STACK_TRACES()) {
                  if (var15 !is CoroutineStackFrame) {
                     var10 = var13;
                  } else {
                     var10 = StackTraceRecoveryKt.access$recoverFromStackFrame(var13, var15 as CoroutineStackFrame);
                  }
               }

               var15.resumeWith(Result.constructor-impl(ResultKt.createFailure(var10)));
               break label37;
            }
         }

         var var14: Continuation = var5;
         var var12: java.lang.Throwable = this.getSendException();
         var1 = Result.Companion;
         var var8: java.lang.Throwable = var12;
         if (DebugKt.getRECOVER_STACK_TRACES()) {
            if (var14 !is CoroutineStackFrame) {
               var8 = var12;
            } else {
               var8 = StackTraceRecoveryKt.access$recoverFromStackFrame(var12, var14 as CoroutineStackFrame);
            }
         }

         var14.resumeWith(Result.constructor-impl(ResultKt.createFailure(var8)));
      }

      var1 = var4.getResult();
      if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      return if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var1 else Unit.INSTANCE;
   }

   private fun onClosedSendOnNoWaiterSuspend(element: Any, cont: CancellableContinuation<Unit>) {
      if (this.onUndeliveredElement != null) {
         OnUndeliveredElementKt.callUndeliveredElement(this.onUndeliveredElement, (E)var1, var2.getContext());
      }

      var var7: Continuation = var2;
      var var5: java.lang.Throwable = this.getSendException();
      var1 = var5;
      if (DebugKt.getRECOVER_STACK_TRACES()) {
         if (var7 !is CoroutineStackFrame) {
            var1 = var5;
         } else {
            var1 = StackTraceRecoveryKt.access$recoverFromStackFrame(var5, var7 as CoroutineStackFrame);
         }
      }

      var var6: Result.Companion = Result.Companion;
      var7.resumeWith(Result.constructor-impl(ResultKt.createFailure(var1)));
   }

   private fun Waiter.prepareReceiverForSuspension(segment: ChannelSegment<Any>, index: Int) {
      this.onReceiveEnqueued();
      var1.invokeOnCancellation(var2, var3);
   }

   private fun Waiter.prepareSenderForSuspension(segment: ChannelSegment<Any>, index: Int) {
      var1.invokeOnCancellation(var2, var3 + BufferedChannelKt.SEGMENT_SIZE);
   }

   private fun processResultSelectReceive(ignoredParam: Any?, selectResult: Any?): Any? {
      if (var2 != BufferedChannelKt.getCHANNEL_CLOSED()) {
         return var2;
      } else {
         throw this.getReceiveException();
      }
   }

   private fun processResultSelectReceiveCatching(ignoredParam: Any?, selectResult: Any?): Any? {
      if (var2 === BufferedChannelKt.getCHANNEL_CLOSED()) {
         var1 = ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause());
      } else {
         var1 = ChannelResult.Companion.success-JP2dKIU(var2);
      }

      return ChannelResult.box-impl(var1);
   }

   private fun processResultSelectReceiveOrNull(ignoredParam: Any?, selectResult: Any?): Any? {
      var1 = var2;
      if (var2 === BufferedChannelKt.getCHANNEL_CLOSED()) {
         if (this.getCloseCause() != null) {
            throw this.getReceiveException();
         }

         var1 = null;
      }

      return var1;
   }

   private fun processResultSelectSend(ignoredParam: Any?, selectResult: Any?): Any? {
      if (var2 != BufferedChannelKt.getCHANNEL_CLOSED()) {
         return this;
      } else {
         throw this.getSendException();
      }
   }

   private suspend fun receiveCatchingOnNoWaiterSuspend(segment: ChannelSegment<Any>, index: Int, r: Long): ChannelResult<Any> {
      label193: {
         if (var5 is <unrepresentable>) {
            var var9: <unrepresentable> = var5 as <unrepresentable>;
            if ((var5.label and Integer.MIN_VALUE) != 0) {
               var9.label += Integer.MIN_VALUE;
               var5 = var9;
               break label193;
            }
         }

         var5 = new ContinuationImpl(this, var5) {
            int I$0;
            long J$0;
            Object L$0;
            Object L$1;
            int label;
            Object result;
            final BufferedChannel<E> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               var1 = BufferedChannel.access$receiveCatchingOnNoWaiterSuspend-GKJJFZk(this.this$0, null, 0, 0L, this);
               return if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var1 else ChannelResult.box-impl(var1);
            }
         };
      }

      var var375: Any = var5.result;
      var var11: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      if (var5.label != 0) {
         if (var5.label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         } else {
            var3 = var5.J$0;
            var2 = var5.I$0;
            var1 = var5.L$1 as ChannelSegment;
            var var364: BufferedChannel = var5.L$0 as BufferedChannel;
            ResultKt.throwOnFailure(var375);
            return (var375 as ChannelResult).unbox-impl();
         }
      } else {
         ResultKt.throwOnFailure(var375);
         var5.L$0 = this;
         var5.L$1 = var1;
         var5.I$0 = var2;
         var5.J$0 = var3;
         var5.label = 1;
         var var13: Continuation = var5;
         var var12: CancellableContinuationImpl = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var5));

         var var10000: java.lang.Throwable;
         label2171: {
            label198: {
               var var14: ReceiveCatching;
               var var15: Any;
               try {
                  var14 = new ReceiveCatching(var12);
                  var15 = access$updateCellReceive(this, var1, var2, var3, var14);
                  if (var15 === BufferedChannelKt.access$getSUSPEND$p()) {
                     access$prepareReceiverForSuspension(this, var14, var1, var2);
                     break label198;
                  }
               } catch (java.lang.Throwable var33) {
                  var10000 = var33;
                  break label2171;
               }

               try {
                  var370 = BufferedChannelKt.access$getFAILED$p();
               } catch (java.lang.Throwable var25) {
                  var10000 = var25;
                  break label2171;
               }

               label2168: {
                  var var359: Function1;
                  var var372: ChannelResult;
                  if (var15 != var370) {
                     var var378: ChannelResult;
                     try {
                        var1.cleanPrev();
                        var378 = ChannelResult.box-impl(ChannelResult.Companion.success-JP2dKIU(var15));
                        var380 = this.onUndeliveredElement;
                     } catch (java.lang.Throwable var19) {
                        var10000 = var19;
                        break label2171;
                     }

                     var372 = var378;
                     var359 = null;
                     if (var380 != null) {
                        try {
                           var359 = OnUndeliveredElementKt.bindCancellationFun(var380, var15, var12.getContext());
                        } catch (java.lang.Throwable var18) {
                           var10000 = var18;
                           break label2171;
                        }

                        var372 = var378;
                     }
                  } else {
                     try {
                        if (var3 < this.getSendersCounter$kotlinx_coroutines_core()) {
                           var1.cleanPrev();
                        }
                     } catch (java.lang.Throwable var32) {
                        var10000 = var32;
                        break label2171;
                     }

                     try {
                        var371 = access$getReceiveSegment$FU$p().get(this) as ChannelSegment;
                     } catch (java.lang.Throwable var24) {
                        var10000 = var24;
                        break label2171;
                     }

                     while (true) {
                        try {
                           if (this.isClosedForReceive()) {
                              access$onClosedReceiveCatchingOnNoWaiterSuspend(this, var12);
                              break label198;
                           }
                        } catch (java.lang.Throwable var31) {
                           var10000 = var31;
                           break label2171;
                        }

                        var var7: Long;
                        try {
                           var3 = access$getReceivers$FU$p().getAndIncrement(this);
                           var7 = var3 / (long)BufferedChannelKt.SEGMENT_SIZE;
                           var2 = (int)(var3 % (long)BufferedChannelKt.SEGMENT_SIZE);
                        } catch (java.lang.Throwable var23) {
                           var10000 = var23;
                           break label2171;
                        }

                        var1 = var371;

                        label160: {
                           try {
                              if (var371.id == var7) {
                                 break label160;
                              }

                              var1 = access$findSegmentReceive(this, var7, var371);
                           } catch (java.lang.Throwable var30) {
                              var10000 = var30;
                              break label2171;
                           }

                           if (var1 == null) {
                              continue;
                           }
                        }

                        label201: {
                           try {
                              var15 = access$updateCellReceive(this, var1, var2, var3, var14);
                              if (var15 === BufferedChannelKt.access$getSUSPEND$p()) {
                                 break label201;
                              }
                           } catch (java.lang.Throwable var29) {
                              var10000 = var29;
                              break label2171;
                           }

                           label202: {
                              try {
                                 if (var15 === BufferedChannelKt.access$getFAILED$p()) {
                                    break label202;
                                 }
                              } catch (java.lang.Throwable var28) {
                                 var10000 = var28;
                                 break label2171;
                              }

                              var var377: ChannelResult;
                              try {
                                 if (var15 === BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                                    break label2168;
                                 }

                                 var1.cleanPrev();
                                 var377 = ChannelResult.box-impl(ChannelResult.Companion.success-JP2dKIU(var15));
                                 var379 = this.onUndeliveredElement;
                              } catch (java.lang.Throwable var27) {
                                 var10000 = var27;
                                 break label2171;
                              }

                              var372 = var377;
                              var359 = null;
                              if (var379 != null) {
                                 try {
                                    var359 = OnUndeliveredElementKt.bindCancellationFun(var379, var15, var12.getContext());
                                 } catch (java.lang.Throwable var20) {
                                    var10000 = var20;
                                    break label2171;
                                 }

                                 var372 = var377;
                              }
                              break;
                           }

                           var371 = var1;

                           try {
                              if (var3 >= this.getSendersCounter$kotlinx_coroutines_core()) {
                                 continue;
                              }

                              var1.cleanPrev();
                           } catch (java.lang.Throwable var26) {
                              var10000 = var26;
                              break label2171;
                           }

                           var371 = var1;
                           continue;
                        }

                        var var373: Waiter = null;

                        try {
                           if (var14 is Waiter) {
                              var373 = var14;
                           }
                        } catch (java.lang.Throwable var22) {
                           var10000 = var22;
                           break label2171;
                        }

                        if (var373 != null) {
                           try {
                              access$prepareReceiverForSuspension(this, var373, var1, var2);
                           } catch (java.lang.Throwable var21) {
                              var10000 = var21;
                              break label2171;
                           }
                        }
                        break label198;
                     }
                  }

                  try {
                     var12.resume(var372, var359);
                     break label198;
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break label2171;
                  }
               }

               try {
                  throw new IllegalStateException("unexpected".toString());
               } catch (java.lang.Throwable var16) {
                  var10000 = var16;
                  break label2171;
               }
            }

            var var374: Any = var12.getResult();
            if (var374 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               DebugProbesKt.probeCoroutineSuspended(var13);
            }

            if (var374 === var11) {
               return var11;
            }

            return (var374 as ChannelResult).unbox-impl();
         }

         var12.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
         throw var10000;
      }
   }

   private inline fun <R> receiveImpl(
      waiter: Any?,
      onElementRetrieved: (Any) -> R,
      onSuspend: (ChannelSegment<Any>, Int, Long) -> R,
      onClosed: () -> R,
      onNoWaiterSuspend: (ChannelSegment<Any>, Int, Long) -> R
   ): R {
      var var11: ChannelSegment = access$getReceiveSegment$FU$p().get(this) as ChannelSegment;

      while (true) {
         var var6: Int;
         var var9: Long;
         while (true) {
            if (this.isClosedForReceive()) {
               return (R)var4.invoke();
            }

            var9 = access$getReceivers$FU$p().getAndIncrement(this);
            var var7: Long = var9 / (long)BufferedChannelKt.SEGMENT_SIZE;
            var6 = (int)(var9 % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (var11.id == var7) {
               break;
            }

            var var12: ChannelSegment = access$findSegmentReceive(this, var7, var11);
            if (var12 != null) {
               var11 = var12;
               break;
            }
         }

         var var15: Any = access$updateCellReceive(this, var11, var6, var9, var1);
         if (var15 === BufferedChannelKt.access$getSUSPEND$p()) {
            if (var1 is Waiter) {
               var1 = var1;
            } else {
               var1 = null;
            }

            if (var1 != null) {
               access$prepareReceiverForSuspension(this, var1, var11, var6);
            }

            var1 = var3.invoke(var11, var6, var9);
            break;
         }

         if (var15 != BufferedChannelKt.access$getFAILED$p()) {
            if (var15 === BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
               var1 = var5.invoke(var11, var6, var9);
            } else {
               var11.cleanPrev();
               var1 = var2.invoke(var15);
            }
            break;
         }

         if (var9 < this.getSendersCounter$kotlinx_coroutines_core()) {
            var11.cleanPrev();
         }
      }

      return (R)var1;
   }

   private inline fun receiveImplOnNoWaiter(
      segment: ChannelSegment<Any>,
      index: Int,
      r: Long,
      waiter: Waiter,
      onElementRetrieved: (Any) -> Unit,
      onClosed: () -> Unit
   ) {
      var var10: Any = access$updateCellReceive(this, var1, var2, var3, var5);
      if (var10 === BufferedChannelKt.access$getSUSPEND$p()) {
         access$prepareReceiverForSuspension(this, var5, var1, var2);
      } else if (var10 === BufferedChannelKt.access$getFAILED$p()) {
         if (var3 < this.getSendersCounter$kotlinx_coroutines_core()) {
            var1.cleanPrev();
         }

         var10 = access$getReceiveSegment$FU$p().get(this) as ChannelSegment;

         while (true) {
            if (this.isClosedForReceive()) {
               var7.invoke();
               break;
            }

            var var8: Long = access$getReceivers$FU$p().getAndIncrement(this);
            var3 = var8 / (long)BufferedChannelKt.SEGMENT_SIZE;
            var2 = (int)(var8 % (long)BufferedChannelKt.SEGMENT_SIZE);
            var1 = (ChannelSegment)var10;
            if (((ChannelSegment)var10).id != var3) {
               var1 = access$findSegmentReceive(this, var3, (ChannelSegment)var10);
               if (var1 == null) {
                  continue;
               }
            }

            var10 = access$updateCellReceive(this, var1, var2, var8, var5);
            if (var10 === BufferedChannelKt.access$getSUSPEND$p()) {
               if (var5 !is Waiter) {
                  var5 = null;
               }

               if (var5 != null) {
                  access$prepareReceiverForSuspension(this, var5, var1, var2);
               }
            }

            if (var10 != BufferedChannelKt.access$getFAILED$p()) {
               if (var10 === BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                  throw new IllegalStateException("unexpected".toString());
               }

               var1.cleanPrev();
               var6.invoke(var10);
               break;
            }

            var10 = var1;
            if (var8 < this.getSendersCounter$kotlinx_coroutines_core()) {
               var1.cleanPrev();
               var10 = var1;
            }
         }
      } else {
         var1.cleanPrev();
         var6.invoke(var10);
      }
   }

   private suspend fun receiveOnNoWaiterSuspend(segment: ChannelSegment<Any>, index: Int, r: Long): Any {
      var var12: CancellableContinuationImpl = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var5));

      var var10000: java.lang.Throwable;
      label173: {
         label174: {
            var var11: Any;
            try {
               var11 = access$updateCellReceive(this, var1, var2, var3, var12);
               if (var11 === BufferedChannelKt.access$getSUSPEND$p()) {
                  access$prepareReceiverForSuspension(this, var12, var1, var2);
                  break label174;
               }
            } catch (java.lang.Throwable var30) {
               var10000 = var30;
               break label173;
            }

            var var8: Symbol;
            try {
               var8 = BufferedChannelKt.access$getFAILED$p();
            } catch (java.lang.Throwable var22) {
               var10000 = var22;
               break label173;
            }

            label1890: {
               var var356: Function1;
               if (var11 != var8) {
                  var var366: Function1;
                  try {
                     var1.cleanPrev();
                     var366 = this.onUndeliveredElement;
                  } catch (java.lang.Throwable var16) {
                     var10000 = var16;
                     break label173;
                  }

                  var8 = (Symbol)var11;
                  var356 = null;
                  if (var366 != null) {
                     try {
                        var356 = OnUndeliveredElementKt.bindCancellationFun(var366, var11, var12.getContext());
                     } catch (java.lang.Throwable var15) {
                        var10000 = var15;
                        break label173;
                     }

                     var8 = (Symbol)var11;
                  }
               } else {
                  try {
                     if (var3 < this.getSendersCounter$kotlinx_coroutines_core()) {
                        var1.cleanPrev();
                     }
                  } catch (java.lang.Throwable var29) {
                     var10000 = var29;
                     break label173;
                  }

                  try {
                     var362 = access$getReceiveSegment$FU$p().get(this) as ChannelSegment;
                  } catch (java.lang.Throwable var21) {
                     var10000 = var21;
                     break label173;
                  }

                  while (true) {
                     try {
                        if (this.isClosedForReceive()) {
                           access$onClosedReceiveOnNoWaiterSuspend(this, var12);
                           break label174;
                        }
                     } catch (java.lang.Throwable var28) {
                        var10000 = var28;
                        break label173;
                     }

                     var var6: Long;
                     try {
                        var6 = access$getReceivers$FU$p().getAndIncrement(this);
                        var3 = var6 / (long)BufferedChannelKt.SEGMENT_SIZE;
                        var2 = (int)(var6 % (long)BufferedChannelKt.SEGMENT_SIZE);
                     } catch (java.lang.Throwable var20) {
                        var10000 = var20;
                        break label173;
                     }

                     var1 = var362;

                     label145: {
                        try {
                           if (var362.id == var3) {
                              break label145;
                           }

                           var1 = access$findSegmentReceive(this, var3, var362);
                        } catch (java.lang.Throwable var27) {
                           var10000 = var27;
                           break label173;
                        }

                        if (var1 == null) {
                           continue;
                        }
                     }

                     label177: {
                        try {
                           var11 = access$updateCellReceive(this, var1, var2, var6, var12);
                           if (var11 === BufferedChannelKt.access$getSUSPEND$p()) {
                              break label177;
                           }
                        } catch (java.lang.Throwable var26) {
                           var10000 = var26;
                           break label173;
                        }

                        label178: {
                           try {
                              if (var11 === BufferedChannelKt.access$getFAILED$p()) {
                                 break label178;
                              }
                           } catch (java.lang.Throwable var25) {
                              var10000 = var25;
                              break label173;
                           }

                           var var365: Function1;
                           try {
                              if (var11 === BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                                 break label1890;
                              }

                              var1.cleanPrev();
                              var365 = this.onUndeliveredElement;
                           } catch (java.lang.Throwable var24) {
                              var10000 = var24;
                              break label173;
                           }

                           var8 = (Symbol)var11;
                           var356 = null;
                           if (var365 != null) {
                              try {
                                 var356 = OnUndeliveredElementKt.bindCancellationFun(var365, var11, var12.getContext());
                              } catch (java.lang.Throwable var17) {
                                 var10000 = var17;
                                 break label173;
                              }

                              var8 = (Symbol)var11;
                           }
                           break;
                        }

                        var362 = var1;

                        try {
                           if (var6 >= this.getSendersCounter$kotlinx_coroutines_core()) {
                              continue;
                           }

                           var1.cleanPrev();
                        } catch (java.lang.Throwable var23) {
                           var10000 = var23;
                           break label173;
                        }

                        var362 = var1;
                        continue;
                     }

                     var var364: Waiter = null;

                     try {
                        if (var12 is Waiter) {
                           var364 = var12;
                        }
                     } catch (java.lang.Throwable var19) {
                        var10000 = var19;
                        break label173;
                     }

                     if (var364 != null) {
                        try {
                           access$prepareReceiverForSuspension(this, var364, var1, var2);
                        } catch (java.lang.Throwable var18) {
                           var10000 = var18;
                           break label173;
                        }
                     }
                     break label174;
                  }
               }

               try {
                  var12.resume(var8, var356);
                  break label174;
               } catch (java.lang.Throwable var14) {
                  var10000 = var14;
                  break label173;
               }
            }

            try {
               throw new IllegalStateException("unexpected".toString());
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label173;
            }
         }

         var var359: Any = var12.getResult();
         if (var359 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var5);
         }

         return var359;
      }

      var12.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
      throw var10000;
   }

   private fun registerSelectForReceive(select: SelectInstance<*>, ignoredParam: Any?) {
      var var8: ChannelSegment = access$getReceiveSegment$FU$p().get(this) as ChannelSegment;

      while (true) {
         if (this.isClosedForReceive()) {
            this.onClosedSelectOnReceive(var1);
            break;
         }

         var var4: Long = access$getReceivers$FU$p().getAndIncrement(this);
         var var6: Long = var4 / (long)BufferedChannelKt.SEGMENT_SIZE;
         var var3: Int = (int)(var4 % (long)BufferedChannelKt.SEGMENT_SIZE);
         var2 = var8;
         if (var8.id != var6) {
            var2 = access$findSegmentReceive(this, var6, var8);
            if (var2 == null) {
               continue;
            }
         }

         var8 = (ChannelSegment)access$updateCellReceive(this, var2, var3, var4, var1);
         if (var8 === BufferedChannelKt.access$getSUSPEND$p()) {
            var var9: Waiter;
            if (var1 is Waiter) {
               var9 = var1 as Waiter;
            } else {
               var9 = null;
            }

            if (var9 != null) {
               access$prepareReceiverForSuspension(this, var9, var2, var3);
            }
            break;
         }

         if (var8 != BufferedChannelKt.access$getFAILED$p()) {
            if (var8 === BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
               throw new IllegalStateException("unexpected".toString());
            }

            var2.cleanPrev();
            var1.selectInRegistrationPhase(var8);
            break;
         }

         var8 = var2;
         if (var4 < this.getSendersCounter$kotlinx_coroutines_core()) {
            var2.cleanPrev();
            var8 = var2;
         }
      }
   }

   private fun removeUnprocessedElements(lastSegment: ChannelSegment<Any>) {
      var var10: Function1 = this.onUndeliveredElement;
      var var8: UndeliveredElementException = null;
      var var5: Any = InlineList.constructor-impl$default(null, 1, null);
      var var6: ChannelSegment = var1;

      var var7: Any;
      var var9: ChannelSegment;
      label96:
      do {
         var var2: Int = BufferedChannelKt.SEGMENT_SIZE - 1;
         var7 = var5;

         for (var11 = var8; -1 < var2; var2--) {
            var var3: Long = var6.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)var2;

            while (true) {
               var5 = var6.getState$kotlinx_coroutines_core(var2);
               if (var5 === BufferedChannelKt.access$getDONE_RCV$p()) {
                  break label96;
               }

               if (var5 === BufferedChannelKt.BUFFERED) {
                  if (var3 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                     break label96;
                  }

                  if (var6.casState$kotlinx_coroutines_core(var2, var5, BufferedChannelKt.getCHANNEL_CLOSED())) {
                     var5 = var11;
                     if (var10 != null) {
                        var5 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(var10, var6.getElement$kotlinx_coroutines_core(var2), var11);
                     }

                     var6.cleanElement$kotlinx_coroutines_core(var2);
                     var6.onSlotCleaned();
                     var11 = (UndeliveredElementException)var5;
                     break;
                  }
               } else if (var5 != BufferedChannelKt.access$getIN_BUFFER$p() && var5 != null) {
                  if (var5 !is Waiter && var5 !is WaiterEB) {
                     if (var5 === BufferedChannelKt.access$getRESUMING_BY_EB$p() || var5 === BufferedChannelKt.access$getRESUMING_BY_RCV$p()) {
                        break label96;
                     }

                     if (var5 != BufferedChannelKt.access$getRESUMING_BY_EB$p()) {
                        break;
                     }
                  } else {
                     if (var3 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                        break label96;
                     }

                     var var17: Waiter;
                     if (var5 is WaiterEB) {
                        var17 = (var5 as WaiterEB).waiter;
                     } else {
                        var17 = var5 as Waiter;
                     }

                     if (var6.casState$kotlinx_coroutines_core(var2, var5, BufferedChannelKt.getCHANNEL_CLOSED())) {
                        var5 = var11;
                        if (var10 != null) {
                           var5 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(var10, var6.getElement$kotlinx_coroutines_core(var2), var11);
                        }

                        var7 = InlineList.plus-FjFbRPM(var7, var17);
                        var6.cleanElement$kotlinx_coroutines_core(var2);
                        var6.onSlotCleaned();
                        var11 = (UndeliveredElementException)var5;
                        break;
                     }
                  }
               } else if (var6.casState$kotlinx_coroutines_core(var2, var5, BufferedChannelKt.getCHANNEL_CLOSED())) {
                  var6.onSlotCleaned();
                  break;
               }
            }
         }

         var9 = var6.getPrev();
         var8 = var11;
         var5 = var7;
         var6 = var9;
      } while (var9 != null);

      if (var7 != null) {
         if (var7 !is ArrayList) {
            this.resumeSenderOnCancelledChannel(var7 as Waiter);
         } else {
            var5 = var7 as ArrayList;

            for (int var12 = ((ArrayList)var7).size() - 1; -1 < var12; var12--) {
               this.resumeSenderOnCancelledChannel(var5.get(var12) as Waiter);
            }
         }
      }

      if (var11 != null) {
         throw var11;
      }
   }

   private fun Waiter.resumeReceiverOnClosedChannel() {
      this.resumeWaiterOnClosedChannel(var1, true);
   }

   private fun Waiter.resumeSenderOnCancelledChannel() {
      this.resumeWaiterOnClosedChannel(var1, false);
   }

   private fun Waiter.resumeWaiterOnClosedChannel(receiver: Boolean) {
      if (var1 is BufferedChannel.SendBroadcast) {
         var var3: Continuation = (var1 as BufferedChannel.SendBroadcast).getCont();
         var var4: Result.Companion = Result.Companion;
         var3.resumeWith(Result.constructor-impl(false));
      } else if (var1 is CancellableContinuation) {
         var var8: Continuation = var1 as Continuation;
         var var5: Result.Companion = Result.Companion;
         var var6: java.lang.Throwable;
         if (var2) {
            var6 = this.getReceiveException();
         } else {
            var6 = this.getSendException();
         }

         var8.resumeWith(Result.constructor-impl(ResultKt.createFailure(var6)));
      } else if (var1 is ReceiveCatching) {
         var var9: Continuation = (var1 as ReceiveCatching).cont;
         var var7: Result.Companion = Result.Companion;
         var9.resumeWith(Result.constructor-impl(ChannelResult.box-impl(ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause()))));
      } else if (var1 is BufferedChannel.BufferedChannelIterator) {
         (var1 as BufferedChannel.BufferedChannelIterator).tryResumeHasNextOnClosedChannel();
      } else {
         if (var1 !is SelectInstance) {
            var var10: StringBuilder = new StringBuilder();
            var10.append("Unexpected waiter: ");
            var10.append(var1);
            throw new IllegalStateException(var10.toString().toString());
         }

         (var1 as SelectInstance).trySelect(this, BufferedChannelKt.getCHANNEL_CLOSED());
      }
   }

   private inline fun sendImplOnNoWaiter(
      segment: ChannelSegment<Any>,
      index: Int,
      element: Any,
      s: Long,
      waiter: Waiter,
      onRendezvousOrBuffered: () -> Unit,
      onClosed: () -> Unit
   ) {
      var var13: Waiter = var6;
      var var9: Int = access$updateCellSend(this, var1, var2, var3, var4, var6, false);
      if (var9 != 0) {
         if (var9 != 1) {
            if (var9 != 2) {
               if (var9 != 4) {
                  if (var9 != 5) {
                     throw new IllegalStateException("unexpected".toString());
                  }

                  var1.cleanPrev();
                  var1 = access$getSendSegment$FU$p().get(this) as ChannelSegment;

                  while (true) {
                     var var10: Long = access$getSendersAndCloseStatus$FU$p().getAndIncrement(this);
                     var4 = var10 and 1152921504606846975L;
                     var var12: Boolean = access$isClosedForSend0(this, var10);
                     var10 = var4 / (long)BufferedChannelKt.SEGMENT_SIZE;
                     var2 = (int)(var4 % (long)BufferedChannelKt.SEGMENT_SIZE);
                     if (var1.id != var10) {
                        var var14: ChannelSegment = access$findSegmentSend(this, var10, var1);
                        if (var14 == null) {
                           if (var12) {
                              var8.invoke();
                              break;
                           }
                           continue;
                        }

                        var1 = var14;
                     }

                     var9 = access$updateCellSend(this, var1, var2, var3, var4, var6, var12);
                     if (var9 == 0) {
                        var1.cleanPrev();
                        var7.invoke();
                        break;
                     }

                     if (var9 == 1) {
                        var7.invoke();
                        break;
                     }

                     if (var9 == 2) {
                        if (var12) {
                           var1.onSlotCleaned();
                           var8.invoke();
                        } else {
                           if (var6 !is Waiter) {
                              var13 = null;
                           }

                           if (var13 != null) {
                              access$prepareSenderForSuspension(this, var13, var1, var2);
                           }
                        }
                        break;
                     }

                     if (var9 == 3) {
                        throw new IllegalStateException("unexpected".toString());
                     }

                     if (var9 == 4) {
                        if (var4 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                           var1.cleanPrev();
                        }

                        var8.invoke();
                        break;
                     }

                     if (var9 == 5) {
                        var1.cleanPrev();
                     }
                  }
               } else {
                  if (var4 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                     var1.cleanPrev();
                  }

                  var8.invoke();
               }
            } else {
               access$prepareSenderForSuspension(this, var6, var1, var2);
            }
         } else {
            var7.invoke();
         }
      } else {
         var1.cleanPrev();
         var7.invoke();
      }
   }

   private suspend fun sendOnNoWaiterSuspend(segment: ChannelSegment<Any>, index: Int, element: Any, s: Long) {
      var var12: CancellableContinuationImpl = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var6));

      var var10000: java.lang.Throwable;
      label218: {
         var var7: Int;
         try {
            var7 = access$updateCellSend(this, var1, var2, var3, var4, var12, false);
         } catch (java.lang.Throwable var31) {
            var10000 = var31;
            break label218;
         }

         label2851: {
            var var565: Continuation;
            if (var7 == 0) {
               try {
                  var1.cleanPrev();
                  var565 = var12;
                  var3 = Result.Companion;
                  var3 = Result.constructor-impl(Unit.INSTANCE);
               } catch (java.lang.Throwable var17) {
                  var10000 = var17;
                  break label218;
               }
            } else {
               label209:
               if (var7 != 1) {
                  if (var7 == 2) {
                     try {
                        access$prepareSenderForSuspension(this, var12, var1, var2);
                        break label2851;
                     } catch (java.lang.Throwable var15) {
                        var10000 = var15;
                        break label218;
                     }
                  }

                  var var567: CancellableContinuation;
                  if (var7 == 4) {
                     try {
                        if (var4 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                           var1.cleanPrev();
                        }
                     } catch (java.lang.Throwable var34) {
                        var10000 = var34;
                        break label218;
                     }

                     try {
                        var567 = var12;
                     } catch (java.lang.Throwable var23) {
                        var10000 = var23;
                        break label218;
                     }
                  } else {
                     if (var7 != 5) {
                        try {
                           throw new IllegalStateException("unexpected".toString());
                        } catch (java.lang.Throwable var14) {
                           var10000 = var14;
                           break label218;
                        }
                     }

                     try {
                        var1.cleanPrev();
                        var1 = access$getSendSegment$FU$p().get(this) as ChannelSegment;
                     } catch (java.lang.Throwable var30) {
                        var10000 = var30;
                        break label218;
                     }

                     label204:
                     while (true) {
                        var var10: Boolean;
                        while (true) {
                           var var8: Long;
                           try {
                              var8 = access$getSendersAndCloseStatus$FU$p().getAndIncrement(this);
                           } catch (java.lang.Throwable var28) {
                              var10000 = var28;
                              break label218;
                           }

                           var4 = var8 and 1152921504606846975L;

                           var var11: ChannelSegment;
                           try {
                              var10 = access$isClosedForSend0(this, var8);
                              var8 = var4 / (long)BufferedChannelKt.SEGMENT_SIZE;
                              var7 = (int)(var4 % (long)BufferedChannelKt.SEGMENT_SIZE);
                              if (var1.id == var8) {
                                 break;
                              }

                              var11 = access$findSegmentSend(this, var8, var1);
                           } catch (java.lang.Throwable var35) {
                              var10000 = var35;
                              break label218;
                           }

                           if (var11 != null) {
                              var1 = var11;
                              break;
                           }

                           if (var10) {
                              try {
                                 var567 = var12;
                                 break label204;
                              } catch (java.lang.Throwable var26) {
                                 var10000 = var26;
                                 break label218;
                              }
                           }
                        }

                        try {
                           var2 = access$updateCellSend(this, var1, var7, var3, var4, var12, var10);
                        } catch (java.lang.Throwable var27) {
                           var10000 = var27;
                           break label218;
                        }

                        if (var2 == 0) {
                           try {
                              var1.cleanPrev();
                              var565 = var12;
                              var3 = Result.Companion;
                              var3 = Result.constructor-impl(Unit.INSTANCE);
                              break label209;
                           } catch (java.lang.Throwable var19) {
                              var10000 = var19;
                              break label218;
                           }
                        }

                        if (var2 == 1) {
                           try {
                              var565 = var12;
                              var3 = Result.Companion;
                              var3 = Result.constructor-impl(Unit.INSTANCE);
                              break label209;
                           } catch (java.lang.Throwable var20) {
                              var10000 = var20;
                              break label218;
                           }
                        }

                        if (var2 == 2) {
                           if (!var10) {
                              label162: {
                                 try {
                                    if (var12 is Waiter) {
                                       var3 = var12;
                                       break label162;
                                    }
                                 } catch (java.lang.Throwable var32) {
                                    var10000 = var32;
                                    break label218;
                                 }

                                 var3 = null;
                              }

                              if (var3 != null) {
                                 try {
                                    access$prepareSenderForSuspension(this, var3, var1, var7);
                                 } catch (java.lang.Throwable var21) {
                                    var10000 = var21;
                                    break label218;
                                 }
                              }
                              break label2851;
                           }

                           try {
                              var1.onSlotCleaned();
                              var567 = var12;
                              break;
                           } catch (java.lang.Throwable var24) {
                              var10000 = var24;
                              break label218;
                           }
                        }

                        if (var2 == 3) {
                           try {
                              throw new IllegalStateException("unexpected".toString());
                           } catch (java.lang.Throwable var13) {
                              var10000 = var13;
                              break label218;
                           }
                        }

                        if (var2 == 4) {
                           try {
                              if (var4 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                                 var1.cleanPrev();
                              }
                           } catch (java.lang.Throwable var33) {
                              var10000 = var33;
                              break label218;
                           }

                           try {
                              var567 = var12;
                              break;
                           } catch (java.lang.Throwable var25) {
                              var10000 = var25;
                              break label218;
                           }
                        }

                        if (var2 == 5) {
                           try {
                              var1.cleanPrev();
                           } catch (java.lang.Throwable var29) {
                              var10000 = var29;
                              break label218;
                           }
                        }
                     }
                  }

                  try {
                     access$onClosedSendOnNoWaiterSuspend(this, var3, var567);
                     break label2851;
                  } catch (java.lang.Throwable var22) {
                     var10000 = var22;
                     break label218;
                  }
               } else {
                  try {
                     var565 = var12;
                     var var573: Result.Companion = Result.Companion;
                     var3 = Result.constructor-impl(Unit.INSTANCE);
                  } catch (java.lang.Throwable var18) {
                     var10000 = var18;
                     break label218;
                  }
               }
            }

            try {
               var565.resumeWith(var3);
            } catch (java.lang.Throwable var16) {
               var10000 = var16;
               break label218;
            }
         }

         var var571: Any = var12.getResult();
         if (var571 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var6);
         }

         if (var571 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return var571;
         }

         return Unit.INSTANCE;
      }

      var12.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
      throw var10000;
   }

   private fun shouldSendSuspend(curSendersAndCloseStatus: Long): Boolean {
      return !this.isClosedForSend0(var1) && this.bufferOrRendezvousSend(var1 and 1152921504606846975L) xor true;
   }

   private fun Any.tryResumeReceiver(element: Any): Boolean {
      var var3: Boolean;
      if (var1 is SelectInstance) {
         var3 = (var1 as SelectInstance).trySelect(this, var2);
      } else if (var1 is ReceiveCatching) {
         var var7: ReceiveCatching = var1 as ReceiveCatching;
         var var14: CancellableContinuation = (var1 as ReceiveCatching).cont;
         var var6: ChannelResult = ChannelResult.box-impl(ChannelResult.Companion.success-JP2dKIU(var2));
         var1 = null;
         if (this.onUndeliveredElement != null) {
            var1 = OnUndeliveredElementKt.bindCancellationFun(this.onUndeliveredElement, (E)var2, var7.cont.getContext());
         }

         var3 = BufferedChannelKt.access$tryResume0(var14, var6, var1);
      } else if (var1 is BufferedChannel.BufferedChannelIterator) {
         var3 = (var1 as BufferedChannel.BufferedChannelIterator).tryResumeHasNext((E)var2);
      } else {
         if (var1 !is CancellableContinuation) {
            var2 = new StringBuilder();
            var2.append("Unexpected receiver type: ");
            var2.append(var1);
            throw new IllegalStateException(var2.toString().toString());
         }

         var var13: CancellableContinuation = var1 as CancellableContinuation;
         var1 = null;
         if (this.onUndeliveredElement != null) {
            var1 = OnUndeliveredElementKt.bindCancellationFun(this.onUndeliveredElement, (E)var2, var13.getContext());
         }

         var3 = BufferedChannelKt.access$tryResume0(var13, var2, var1);
      }

      return var3;
   }

   private fun Any.tryResumeSender(segment: ChannelSegment<Any>, index: Int): Boolean {
      var var5: Boolean = var1 is CancellableContinuation;
      var var4: Boolean = true;
      if (var5) {
         var4 = BufferedChannelKt.tryResume0$default(var1 as CancellableContinuation, Unit.INSTANCE, null, 2, null);
      } else if (var1 is SelectInstance) {
         var1 = (var1 as SelectImplementation).trySelectDetailed(this, Unit.INSTANCE);
         if (var1 === TrySelectDetailedResult.REREGISTER) {
            var2.cleanElement$kotlinx_coroutines_core(var3);
         }

         if (var1 != TrySelectDetailedResult.SUCCESSFUL) {
            var4 = false;
         }
      } else {
         if (var1 !is BufferedChannel.SendBroadcast) {
            var var7: StringBuilder = new StringBuilder();
            var7.append("Unexpected waiter: ");
            var7.append(var1);
            throw new IllegalStateException(var7.toString().toString());
         }

         var4 = BufferedChannelKt.tryResume0$default((var1 as BufferedChannel.SendBroadcast).getCont(), true, null, 2, null);
      }

      return var4;
   }

   fun `update$atomicfu`(var1: AtomicLongFieldUpdater, var2: (java.lang.Long?) -> java.lang.Long, var3: Any) {
      var var4: Long;
      do {
         var4 = var1.get(var3);
      } while (!var1.compareAndSet(var3, var4, ((java.lang.Number)var2.invoke(var4)).longValue()));
   }

   private fun updateCellExpandBuffer(segment: ChannelSegment<Any>, index: Int, b: Long): Boolean {
      var var7: Any = var1.getState$kotlinx_coroutines_core(var2);
      if (var7 is Waiter && var3 >= receivers$FU.get(this) && var1.casState$kotlinx_coroutines_core(var2, var7, BufferedChannelKt.access$getRESUMING_BY_EB$p())
         )
       {
         var var6: Boolean = this.tryResumeSender(var7, var1, var2);
         var var5: Boolean = false;
         if (var6) {
            var1.setState$kotlinx_coroutines_core(var2, BufferedChannelKt.BUFFERED);
            var5 = true;
         } else {
            var1.setState$kotlinx_coroutines_core(var2, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
            var1.onCancelledRequest(var2, false);
         }

         return var5;
      } else {
         return this.updateCellExpandBufferSlow(var1, var2, var3);
      }
   }

   private fun updateCellExpandBufferSlow(segment: ChannelSegment<Any>, index: Int, b: Long): Boolean {
      while (true) {
         var var7: Any = var1.getState$kotlinx_coroutines_core(var2);
         var var6: Boolean = var7 is Waiter;
         var var5: Boolean = false;
         if (var6) {
            if (var3 < receivers$FU.get(this)) {
               if (var1.casState$kotlinx_coroutines_core(var2, var7, new WaiterEB(var7 as Waiter))) {
                  return true;
               }
            } else if (var1.casState$kotlinx_coroutines_core(var2, var7, BufferedChannelKt.access$getRESUMING_BY_EB$p())) {
               if (this.tryResumeSender(var7, var1, var2)) {
                  var1.setState$kotlinx_coroutines_core(var2, BufferedChannelKt.BUFFERED);
                  var5 = true;
               } else {
                  var1.setState$kotlinx_coroutines_core(var2, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
                  var1.onCancelledRequest(var2, false);
               }

               return var5;
            }
         } else {
            if (var7 === BufferedChannelKt.access$getINTERRUPTED_SEND$p()) {
               return false;
            }

            if (var7 == null) {
               if (var1.casState$kotlinx_coroutines_core(var2, var7, BufferedChannelKt.access$getIN_BUFFER$p())) {
                  return true;
               }
            } else {
               if (var7 === BufferedChannelKt.BUFFERED) {
                  return true;
               }

               if (var7 != BufferedChannelKt.access$getPOISONED$p()
                  && var7 != BufferedChannelKt.access$getDONE_RCV$p()
                  && var7 != BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                  if (var7 === BufferedChannelKt.getCHANNEL_CLOSED()) {
                     return true;
                  }

                  if (var7 === BufferedChannelKt.access$getRESUMING_BY_RCV$p()) {
                     continue;
                  }

                  var var8: StringBuilder = new StringBuilder();
                  var8.append("Unexpected cell state: ");
                  var8.append(var7);
                  throw new IllegalStateException(var8.toString().toString());
               }

               return true;
            }
         }
      }
   }

   private fun updateCellReceive(segment: ChannelSegment<Any>, index: Int, r: Long, waiter: Any?): Any? {
      var var6: Any = var1.getState$kotlinx_coroutines_core(var2);
      if (var6 == null) {
         if (var3 >= (sendersAndCloseStatus$FU.get(this) and 1152921504606846975L)) {
            if (var5 == null) {
               return BufferedChannelKt.access$getSUSPEND_NO_WAITER$p();
            }

            if (var1.casState$kotlinx_coroutines_core(var2, var6, var5)) {
               this.expandBuffer();
               return BufferedChannelKt.access$getSUSPEND$p();
            }
         }
      } else if (var6 === BufferedChannelKt.BUFFERED && var1.casState$kotlinx_coroutines_core(var2, var6, BufferedChannelKt.access$getDONE_RCV$p())) {
         this.expandBuffer();
         return var1.retrieveElement$kotlinx_coroutines_core(var2);
      }

      return this.updateCellReceiveSlow(var1, var2, var3, var5);
   }

   private fun updateCellReceiveSlow(segment: ChannelSegment<Any>, index: Int, r: Long, waiter: Any?): Any? {
      while (true) {
         var var7: Any = var1.getState$kotlinx_coroutines_core(var2);
         if (var7 != null && var7 != BufferedChannelKt.access$getIN_BUFFER$p()) {
            if (var7 === BufferedChannelKt.BUFFERED) {
               if (var1.casState$kotlinx_coroutines_core(var2, var7, BufferedChannelKt.access$getDONE_RCV$p())) {
                  this.expandBuffer();
                  return var1.retrieveElement$kotlinx_coroutines_core(var2);
               }
            } else {
               if (var7 === BufferedChannelKt.access$getINTERRUPTED_SEND$p()) {
                  return BufferedChannelKt.access$getFAILED$p();
               }

               if (var7 === BufferedChannelKt.access$getPOISONED$p()) {
                  return BufferedChannelKt.access$getFAILED$p();
               }

               if (var7 === BufferedChannelKt.getCHANNEL_CLOSED()) {
                  this.expandBuffer();
                  return BufferedChannelKt.access$getFAILED$p();
               }

               if (var7 != BufferedChannelKt.access$getRESUMING_BY_EB$p()
                  && var1.casState$kotlinx_coroutines_core(var2, var7, BufferedChannelKt.access$getRESUMING_BY_RCV$p())) {
                  var var6: Boolean = var7 is WaiterEB;
                  var5 = var7;
                  if (var6) {
                     var5 = (var7 as WaiterEB).waiter;
                  }

                  var var8: Any;
                  if (this.tryResumeSender(var5, var1, var2)) {
                     var1.setState$kotlinx_coroutines_core(var2, BufferedChannelKt.access$getDONE_RCV$p());
                     this.expandBuffer();
                     var8 = var1.retrieveElement$kotlinx_coroutines_core(var2);
                  } else {
                     var1.setState$kotlinx_coroutines_core(var2, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
                     var1.onCancelledRequest(var2, false);
                     if (var6) {
                        this.expandBuffer();
                     }

                     var8 = BufferedChannelKt.access$getFAILED$p();
                  }

                  return var8;
               }
            }
         } else if (var3 < (sendersAndCloseStatus$FU.get(this) and 1152921504606846975L)) {
            if (var1.casState$kotlinx_coroutines_core(var2, var7, BufferedChannelKt.access$getPOISONED$p())) {
               this.expandBuffer();
               return BufferedChannelKt.access$getFAILED$p();
            }
         } else {
            if (var5 == null) {
               return BufferedChannelKt.access$getSUSPEND_NO_WAITER$p();
            }

            if (var1.casState$kotlinx_coroutines_core(var2, var7, var5)) {
               this.expandBuffer();
               return BufferedChannelKt.access$getSUSPEND$p();
            }
         }
      }
   }

   private fun updateCellSend(segment: ChannelSegment<Any>, index: Int, element: Any, s: Long, waiter: Any?, closed: Boolean): Int {
      var1.storeElement$kotlinx_coroutines_core(var2, var3);
      if (var7) {
         return this.updateCellSendSlow(var1, var2, (E)var3, var4, var6, var7);
      } else {
         var var8: Any = var1.getState$kotlinx_coroutines_core(var2);
         if (var8 == null) {
            if (this.bufferOrRendezvousSend(var4)) {
               if (var1.casState$kotlinx_coroutines_core(var2, null, BufferedChannelKt.BUFFERED)) {
                  return 1;
               }
            } else {
               if (var6 == null) {
                  return 3;
               }

               if (var1.casState$kotlinx_coroutines_core(var2, null, var6)) {
                  return 2;
               }
            }
         } else if (var8 is Waiter) {
            var1.cleanElement$kotlinx_coroutines_core(var2);
            var var9: Byte;
            if (this.tryResumeReceiver(var8, (E)var3)) {
               var1.setState$kotlinx_coroutines_core(var2, BufferedChannelKt.access$getDONE_RCV$p());
               this.onReceiveDequeued();
               var9 = 0;
            } else {
               if (var1.getAndSetState$kotlinx_coroutines_core(var2, BufferedChannelKt.access$getINTERRUPTED_RCV$p())
                  != BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                  var1.onCancelledRequest(var2, true);
               }

               var9 = 5;
            }

            return var9;
         }

         return this.updateCellSendSlow(var1, var2, (E)var3, var4, var6, var7);
      }
   }

   private fun updateCellSendSlow(segment: ChannelSegment<Any>, index: Int, element: Any, s: Long, waiter: Any?, closed: Boolean): Int {
      while (true) {
         var var10: Any = var1.getState$kotlinx_coroutines_core(var2);
         if (var10 == null) {
            if (this.bufferOrRendezvousSend(var4) && !var7) {
               if (var1.casState$kotlinx_coroutines_core(var2, null, BufferedChannelKt.BUFFERED)) {
                  return 1;
               }
            } else if (var7) {
               if (var1.casState$kotlinx_coroutines_core(var2, null, BufferedChannelKt.access$getINTERRUPTED_SEND$p())) {
                  var1.onCancelledRequest(var2, false);
                  return 4;
               }
            } else {
               if (var6 == null) {
                  return 3;
               }

               if (var1.casState$kotlinx_coroutines_core(var2, null, var6)) {
                  return 2;
               }
            }
         } else {
            if (var10 === BufferedChannelKt.access$getIN_BUFFER$p()) {
               if (!var1.casState$kotlinx_coroutines_core(var2, var10, BufferedChannelKt.BUFFERED)) {
                  continue;
               }

               return 1;
            }

            if (var10 === BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
               var1.cleanElement$kotlinx_coroutines_core(var2);
               return 5;
            }

            if (var10 === BufferedChannelKt.access$getPOISONED$p()) {
               var1.cleanElement$kotlinx_coroutines_core(var2);
               return 5;
            }

            if (var10 === BufferedChannelKt.getCHANNEL_CLOSED()) {
               var1.cleanElement$kotlinx_coroutines_core(var2);
               this.completeCloseOrCancel();
               return 4;
            }

            if (DebugKt.getASSERTIONS_ENABLED()) {
               var var8: Boolean;
               if (var10 !is Waiter && var10 !is WaiterEB) {
                  var8 = false;
               } else {
                  var8 = true;
               }

               if (!var8) {
                  throw new AssertionError();
               }
            }

            var1.cleanElement$kotlinx_coroutines_core(var2);
            var6 = var10;
            if (var10 is WaiterEB) {
               var6 = (var10 as WaiterEB).waiter;
            }

            var var11: Byte;
            if (this.tryResumeReceiver(var6, (E)var3)) {
               var1.setState$kotlinx_coroutines_core(var2, BufferedChannelKt.access$getDONE_RCV$p());
               this.onReceiveDequeued();
               var11 = 0;
            } else {
               if (var1.getAndSetState$kotlinx_coroutines_core(var2, BufferedChannelKt.access$getINTERRUPTED_RCV$p())
                  != BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                  var1.onCancelledRequest(var2, true);
               }

               var11 = 5;
            }

            return var11;
         }
      }
   }

   private fun updateReceiversCounterIfLower(value: Long) {
      var var5: AtomicLongFieldUpdater = receivers$FU;

      var var3: Long;
      do {
         var3 = var5.get(this);
         if (var3 >= var1) {
            return;
         }
      } while (!receivers$FU.compareAndSet(this, var3, var1));
   }

   private fun updateSendersCounterIfLower(value: Long) {
      var var7: AtomicLongFieldUpdater = sendersAndCloseStatus$FU;

      var var3: Long;
      var var5: Long;
      do {
         var3 = var7.get(this);
         var5 = 1152921504606846975L and var3;
         if ((1152921504606846975L and var3) >= var1) {
            return;
         }
      } while (!sendersAndCloseStatus$FU.compareAndSet(this, var3, BufferedChannelKt.access$constructSendersAndCloseStatus(var5, (int)(var3 >> 60))));
   }

   public override fun cancel() {
      this.cancelImpl$kotlinx_coroutines_core(null);
   }

   public override fun cancel(cause: CancellationException?) {
      this.cancelImpl$kotlinx_coroutines_core(var1);
   }

   public override fun cancel(cause: Throwable?): Boolean {
      return this.cancelImpl$kotlinx_coroutines_core(var1);
   }

   internal open fun cancelImpl(cause: Throwable?): Boolean {
      var var2: java.lang.Throwable = var1;
      if (var1 == null) {
         var2 = new CancellationException("Channel was cancelled");
      }

      return this.closeOrCancelImpl(var2, true);
   }

   public fun checkSegmentStructureInvariants() {
      if (this.isRendezvousOrUnlimited()) {
         var var1: Boolean;
         if (bufferEndSegment$FU.get(this) === BufferedChannelKt.access$getNULL_SEGMENT$p()) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            var var12: StringBuilder = new StringBuilder();
            var12.append("bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: ");
            var12.append(this);
            throw new IllegalStateException(var12.toString().toString());
         }
      } else {
         var var16: Boolean;
         if ((receiveSegment$FU.get(this) as ChannelSegment).id <= (bufferEndSegment$FU.get(this) as ChannelSegment).id) {
            var16 = true;
         } else {
            var16 = false;
         }

         if (!var16) {
            var var34: StringBuilder = new StringBuilder();
            var34.append("bufferEndSegment should not have lower id than receiveSegment.\nChannel state: ");
            var34.append(this);
            throw new IllegalStateException(var34.toString().toString());
         }
      }

      var var13: java.lang.Iterable = CollectionsKt.listOf(
         new ChannelSegment[]{
            (ChannelSegment)receiveSegment$FU.get(this), (ChannelSegment)sendSegment$FU.get(this), (ChannelSegment)bufferEndSegment$FU.get(this)
         }
      );
      var var26: java.util.Collection = new ArrayList();

      for (Object var14 : var13) {
         var var17: Boolean;
         if (var14 as ChannelSegment != BufferedChannelKt.access$getNULL_SEGMENT$p()) {
            var17 = true;
         } else {
            var17 = false;
         }

         if (var17) {
            var26.add(var14);
         }
      }

      var var15: java.util.Iterator = (var26 as java.util.List).iterator();
      if (!var15.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var13 = (java.lang.Iterable)var15.next();
         var var27: Any;
         if (!var15.hasNext()) {
            var27 = var13;
         } else {
            var var5: Long = (var13 as ChannelSegment).id;

            do {
               var var40: Any = var15.next();
               var27 = var13;
               var var7: Long = var5;
               if (var5 > (var40 as ChannelSegment).id) {
                  var27 = (ChannelSegment)var40;
                  var7 = (var40 as ChannelSegment).id;
               }

               var13 = var27;
               var5 = var7;
            } while (var15.hasNext());
         }

         var27 = var27;
         var var18: Boolean;
         if (var27.getPrev() == null) {
            var18 = 1;
         } else {
            var18 = 0;
         }

         if (!var18) {
            var var33: StringBuilder = new StringBuilder();
            var33.append(
               "All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: "
            );
            var33.append(this);
            throw new IllegalStateException(var33.toString().toString());
         } else {
            while (var27.getNext() != null) {
               label128: {
                  var var37: ConcurrentLinkedListNode = var27.getNext();
                  if ((var37 as ChannelSegment).getPrev() != null) {
                     var var38: ConcurrentLinkedListNode = var27.getNext();
                     if ((var38 as ChannelSegment).getPrev() != var27) {
                        var18 = (boolean)0;
                        break label128;
                     }
                  }

                  var18 = (boolean)1;
               }

               if (!var18) {
                  var var32: StringBuilder = new StringBuilder();
                  var32.append("The `segment.next.prev === segment` invariant is violated.\nChannel state: ");
                  var32.append(this);
                  throw new IllegalStateException(var32.toString().toString());
               }

               var var4: Int = BufferedChannelKt.SEGMENT_SIZE;
               var18 = 0;
               var var2: Int = 0;

               while (var18 < var4) {
                  var13 = (java.lang.Iterable)var27.getState$kotlinx_coroutines_core(var18);
                  var var3: Int = var2;
                  if (!(var13 == BufferedChannelKt.BUFFERED)) {
                     var3 = var2;
                     if (var13 !is Waiter) {
                        var var11: Boolean;
                        if (var13 == BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                           var11 = true;
                        } else {
                           var11 = var13 == BufferedChannelKt.access$getINTERRUPTED_SEND$p();
                        }

                        if (var11) {
                           var11 = true;
                        } else {
                           var11 = var13 == BufferedChannelKt.getCHANNEL_CLOSED();
                        }

                        if (var11) {
                           var var22: Boolean;
                           if (var27.getElement$kotlinx_coroutines_core(var18) == null) {
                              var22 = true;
                           } else {
                              var22 = false;
                           }

                           if (!var22) {
                              throw new IllegalStateException("Check failed.".toString());
                           }

                           var3 = var2 + 1;
                        } else {
                           if (var13 == BufferedChannelKt.access$getPOISONED$p()) {
                              var11 = true;
                           } else {
                              var11 = var13 == BufferedChannelKt.access$getDONE_RCV$p();
                           }

                           if (!var11) {
                              var var29: StringBuilder = new StringBuilder();
                              var29.append("Unexpected segment cell state: ");
                              var29.append(var13);
                              var29.append(".\nChannel state: ");
                              var29.append(this);
                              throw new IllegalStateException(var29.toString().toString());
                           }

                           var var23: Boolean;
                           if (var27.getElement$kotlinx_coroutines_core(var18) == null) {
                              var23 = true;
                           } else {
                              var23 = false;
                           }

                           if (!var23) {
                              throw new IllegalStateException("Check failed.".toString());
                           }

                           var3 = var2;
                        }
                     }
                  }

                  var18++;
                  var2 = var3;
               }

               if (var2 == BufferedChannelKt.SEGMENT_SIZE) {
                  var var21: Boolean;
                  if (var27 != receiveSegment$FU.get(this) && var27 != sendSegment$FU.get(this) && var27 != bufferEndSegment$FU.get(this)) {
                     var21 = false;
                  } else {
                     var21 = true;
                  }

                  if (!var21) {
                     var var31: StringBuilder = new StringBuilder();
                     var31.append("Logically removed segment is reachable.\nChannel state: ");
                     var31.append(this);
                     throw new IllegalStateException(var31.toString().toString());
                  }
               }

               var var30: ConcurrentLinkedListNode = var27.getNext();
               var27 = var30 as ChannelSegment;
            }
         }
      }
   }

   public override fun close(cause: Throwable?): Boolean {
      return this.closeOrCancelImpl(var1, false);
   }

   protected open fun closeOrCancelImpl(cause: Throwable?, cancel: Boolean): Boolean {
      if (var2) {
         this.markCancellationStarted();
      }

      var var3: Boolean = _closeCause$FU.compareAndSet(this, BufferedChannelKt.access$getNO_CLOSE_CAUSE$p(), var1);
      if (var2) {
         this.markCancelled();
      } else {
         this.markClosed();
      }

      this.completeCloseOrCancel();
      this.onClosedIdempotent();
      if (var3) {
         this.invokeCloseHandler();
      }

      return var3;
   }

   protected fun dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(globalCellIndex: Long) {
      if (DebugKt.getASSERTIONS_ENABLED() && !this.isConflatedDropOldest()) {
         throw new AssertionError();
      } else {
         var var8: ChannelSegment = receiveSegment$FU.get(this) as ChannelSegment;

         while (true) {
            var var9: AtomicLongFieldUpdater = receivers$FU;
            var var4: Long = receivers$FU.get(this);
            if (var1 < Math.max((long)this.capacity + var4, this.getBufferEndCounter())) {
               return;
            }

            if (var9.compareAndSet(this, var4, var4 + 1L)) {
               var var6: Long = var4 / (long)BufferedChannelKt.SEGMENT_SIZE;
               var var3: Int = (int)(var4 % (long)BufferedChannelKt.SEGMENT_SIZE);
               var var13: ChannelSegment = var8;
               if (var8.id != var6) {
                  var13 = this.findSegmentReceive(var6, var8);
                  if (var13 == null) {
                     continue;
                  }
               }

               var var10: Any = this.updateCellReceive(var13, var3, var4, null);
               if (var10 === BufferedChannelKt.access$getFAILED$p()) {
                  var8 = var13;
                  if (var4 < this.getSendersCounter$kotlinx_coroutines_core()) {
                     var13.cleanPrev();
                     var8 = var13;
                  }
               } else {
                  var13.cleanPrev();
                  var8 = var13;
                  if (this.onUndeliveredElement != null) {
                     var var12: UndeliveredElementException = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(
                        this.onUndeliveredElement, var10, null, 2, null
                     );
                     if (var12 != null) {
                        throw var12;
                     }

                     var8 = var13;
                  }
               }
            }
         }
      }
   }

   internal fun hasElements(): Boolean {
      while (true) {
         var var7: AtomicReferenceFieldUpdater = receiveSegment$FU;
         var var6: ChannelSegment = receiveSegment$FU.get(this) as ChannelSegment;
         var var1: Long = this.getReceiversCounter$kotlinx_coroutines_core();
         if (this.getSendersCounter$kotlinx_coroutines_core() <= var1) {
            return false;
         }

         var var3: Long = var1 / (long)BufferedChannelKt.SEGMENT_SIZE;
         var var5: ChannelSegment = var6;
         if (var6.id != var3) {
            var6 = this.findSegmentReceive(var3, var6);
            var5 = var6;
            if (var6 == null) {
               if ((var7.get(this) as ChannelSegment).id >= var3) {
                  continue;
               }

               return false;
            }
         }

         var5.cleanPrev();
         if (this.isCellNonEmpty(var5, (int)(var1 % (long)BufferedChannelKt.SEGMENT_SIZE), var1)) {
            return true;
         }

         receivers$FU.compareAndSet(this, var1, var1 + 1L);
      }
   }

   public override fun invokeOnClose(handler: (Throwable?) -> Unit) {
      var var3: AtomicReferenceFieldUpdater = closeHandler$FU;
      if (!closeHandler$FU.compareAndSet(this, null, var1)) {
         do {
            var var2: Any = var3.get(this);
            if (var2 != BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p()) {
               if (var2 === BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p()) {
                  throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
               }

               var var4: StringBuilder = new StringBuilder();
               var4.append("Another handler is already registered: ");
               var4.append(var2);
               throw new IllegalStateException(var4.toString().toString());
            }
         } while (
            !closeHandler$FU.compareAndSet(this, BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p(), BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p())
         );

         var1.invoke(this.getCloseCause());
      }
   }

   public override operator fun iterator(): ChannelIterator<Any> {
      return new BufferedChannel.BufferedChannelIterator(this);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = []))
   override fun offer(var1: E): Boolean {
      return Channel.DefaultImpls.offer(this, (E)var1);
   }

   protected open fun onClosedIdempotent() {
   }

   protected open fun onReceiveDequeued() {
   }

   protected open fun onReceiveEnqueued() {
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = []))
   override fun poll(): E {
      return Channel.DefaultImpls.poll(this);
   }

   public override suspend fun receive(): Any {
      return receive$suspendImpl(this, var1);
   }

   public override suspend fun receiveCatching(): ChannelResult<Any> {
      return receiveCatching-JP2dKIU$suspendImpl(this, var1);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = []))
   override fun receiveOrNull(var1: Continuation<? super E>): Any {
      return Channel.DefaultImpls.receiveOrNull(this, var1);
   }

   protected open fun registerSelectForSend(select: SelectInstance<*>, element: Any?) {
      var var11: ChannelSegment = access$getSendSegment$FU$p().get(this) as ChannelSegment;

      while (true) {
         var var7: Long = access$getSendersAndCloseStatus$FU$p().getAndIncrement(this);
         var var5: Long = 1152921504606846975L and var7;
         var var9: Boolean = access$isClosedForSend0(this, var7);
         var7 = var5 / (long)BufferedChannelKt.SEGMENT_SIZE;
         var var3: Int = (int)(var5 % (long)BufferedChannelKt.SEGMENT_SIZE);
         var var10: ChannelSegment = var11;
         if (var11.id != var7) {
            var10 = access$findSegmentSend(this, var7, var11);
            if (var10 == null) {
               if (!var9) {
                  continue;
               }
               break;
            }
         }

         var var4: Int = access$updateCellSend(this, var10, var3, var2, var5, var1, var9);
         if (var4 != 0) {
            if (var4 != 1) {
               if (var4 != 2) {
                  if (var4 == 3) {
                     throw new IllegalStateException("unexpected".toString());
                  }

                  if (var4 != 4) {
                     if (var4 != 5) {
                        var11 = var10;
                     } else {
                        var10.cleanPrev();
                        var11 = var10;
                     }
                     continue;
                  }

                  if (var5 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                     var10.cleanPrev();
                  }
               } else {
                  if (!var9) {
                     var var12: Waiter;
                     if (var1 is Waiter) {
                        var12 = var1 as Waiter;
                     } else {
                        var12 = null;
                     }

                     if (var12 != null) {
                        access$prepareSenderForSuspension(this, var12, var10, var3);
                     }

                     return;
                  }

                  var10.onSlotCleaned();
               }
               break;
            }
         } else {
            var10.cleanPrev();
         }

         var1.selectInRegistrationPhase(Unit.INSTANCE);
         return;
      }

      this.onClosedSelectOnSend((E)var2, var1);
   }

   public override suspend fun send(element: Any) {
      return send$suspendImpl(this, (E)var1, var2);
   }

   internal open suspend fun sendBroadcast(element: Any): Boolean {
      return sendBroadcast$suspendImpl(this, (E)var1, var2);
   }

   protected inline fun <R> sendImpl(
      element: Any,
      waiter: Any?,
      onRendezvousOrBuffered: () -> R,
      onSuspend: (ChannelSegment<Any>, Int) -> R,
      onClosed: () -> R,
      onNoWaiterSuspend: (ChannelSegment<Any>, Int, Any, Long) -> R
   ): R {
      var var14: ChannelSegment = access$getSendSegment$FU$p().get(this) as ChannelSegment;

      while (true) {
         var var11: Long = access$getSendersAndCloseStatus$FU$p().getAndIncrement(this);
         var var9: Long = var11 and 1152921504606846975L;
         var var13: Boolean = access$isClosedForSend0(this, var11);
         var11 = var9 / (long)BufferedChannelKt.SEGMENT_SIZE;
         var var7: Int = (int)(var9 % (long)BufferedChannelKt.SEGMENT_SIZE);
         if (var14.id != var11) {
            var var15: ChannelSegment = access$findSegmentSend(this, var11, var14);
            if (var15 == null) {
               if (var13) {
                  return (R)var5.invoke();
               }
               continue;
            }

            var14 = var15;
         }

         var var8: Int = access$updateCellSend(this, var14, var7, var1, var9, var2, var13);
         if (var8 == 0) {
            var14.cleanPrev();
            return (R)var3.invoke();
         }

         if (var8 == 1) {
            return (R)var3.invoke();
         }

         if (var8 == 2) {
            if (var13) {
               var14.onSlotCleaned();
               return (R)var5.invoke();
            }

            if (var2 is Waiter) {
               var1 = var2 as Waiter;
            } else {
               var1 = null;
            }

            if (var1 != null) {
               access$prepareSenderForSuspension(this, var1, var14, var7);
            }

            return (R)var4.invoke(var14, var7);
         }

         if (var8 == 3) {
            return (R)var6.invoke(var14, var7, var1, var9);
         }

         if (var8 == 4) {
            if (var9 < this.getReceiversCounter$kotlinx_coroutines_core()) {
               var14.cleanPrev();
            }

            return (R)var5.invoke();
         }

         if (var8 == 5) {
            var14.cleanPrev();
         }
      }
   }

   internal open fun shouldSendSuspend(): Boolean {
      return this.shouldSendSuspend(sendersAndCloseStatus$FU.get(this));
   }

   public override fun toString(): String {
      var var15: StringBuilder = new StringBuilder();
      var var1: Int = (int)(sendersAndCloseStatus$FU.get(this) shr 60);
      if (var1 != 2) {
         if (var1 == 3) {
            var15.append("cancelled,");
         }
      } else {
         var15.append("closed,");
      }

      var var12: StringBuilder = new StringBuilder();
      var12.append("capacity=");
      var12.append(this.capacity);
      var12.append(',');
      var15.append(var12.toString());
      var15.append("data=[");
      var var13: java.lang.Iterable = CollectionsKt.listOf(
         new ChannelSegment[]{
            (ChannelSegment)receiveSegment$FU.get(this), (ChannelSegment)sendSegment$FU.get(this), (ChannelSegment)bufferEndSegment$FU.get(this)
         }
      );
      var var29: java.util.Collection = new ArrayList();

      for (var13 : var13) {
         var var17: Boolean;
         if (var13 as ChannelSegment != BufferedChannelKt.access$getNULL_SEGMENT$p()) {
            var17 = true;
         } else {
            var17 = false;
         }

         if (var17) {
            var29.add(var13);
         }
      }

      var var16: java.util.Iterator = (var29 as java.util.List).iterator();
      if (!var16.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var13 = (java.lang.Iterable)var16.next();
         var var30: Any;
         if (!var16.hasNext()) {
            var30 = var13;
         } else {
            var var7: Long = (var13 as ChannelSegment).id;

            do {
               var var36: Any = var16.next();
               var30 = var13;
               var var5: Long = var7;
               if (var7 > (var36 as ChannelSegment).id) {
                  var30 = var36;
                  var5 = (var36 as ChannelSegment).id;
               }

               var13 = (java.lang.Iterable)var30;
               var7 = var5;
            } while (var16.hasNext());
         }

         var var35: ChannelSegment = var30 as ChannelSegment;
         var var21: Long = this.getReceiversCounter$kotlinx_coroutines_core();
         var var22: Long = this.getSendersCounter$kotlinx_coroutines_core();

         label147:
         do {
            var var2: Int = BufferedChannelKt.SEGMENT_SIZE;

            for (int var18 = 0; var18 < var2; var18++) {
               var var20: Long = var35.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)var18;
               var var41: Long;
               var var3: Byte = (byte)(if ((var41 = var35.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)var18 - var22) == 0L)
                  0
                  else
                  (if (var41 < 0L) -1 else 1));
               if (var35.id * (long)BufferedChannelKt.SEGMENT_SIZE + (long)var18 >= var22 && var20 >= var21) {
                  break label147;
               }

               var30 = var35.getState$kotlinx_coroutines_core(var18);
               var var37: StringBuilder = (StringBuilder)var35.getElement$kotlinx_coroutines_core(var18);
               if (var30 is CancellableContinuation) {
                  var var4: Byte = (byte)(if ((var41 = var20 - var21) == 0L) 0 else (if (var41 < 0L) -1 else 1));
                  if (var20 < var21 && var3 >= 0) {
                     var30 = "receive";
                  } else if (var3 < 0 && var4 >= 0) {
                     var30 = "send";
                  } else {
                     var30 = "cont";
                  }
               } else if (var30 is SelectInstance) {
                  var var19: Byte = (byte)(if ((var41 = var20 - var21) == 0L) 0 else (if (var41 < 0L) -1 else 1));
                  if (var20 < var21 && var3 >= 0) {
                     var30 = "onReceive";
                  } else if (var3 < 0 && var19 >= 0) {
                     var30 = "onSend";
                  } else {
                     var30 = "select";
                  }
               } else if (var30 is ReceiveCatching) {
                  var30 = "receiveCatching";
               } else if (var30 is BufferedChannel.SendBroadcast) {
                  var30 = "sendBroadcast";
               } else if (var30 is WaiterEB) {
                  var var39: StringBuilder = new StringBuilder();
                  var39.append("EB(");
                  var39.append(var30);
                  var39.append(')');
                  var30 = var39.toString();
               } else {
                  var var11: Boolean;
                  if (var30 == BufferedChannelKt.access$getRESUMING_BY_RCV$p()) {
                     var11 = true;
                  } else {
                     var11 = var30 == BufferedChannelKt.access$getRESUMING_BY_EB$p();
                  }

                  if (var11) {
                     var30 = "resuming_sender";
                  } else {
                     if (var30 == null) {
                        var11 = true;
                     } else {
                        var11 = var30 == BufferedChannelKt.access$getIN_BUFFER$p();
                     }

                     if (var11) {
                        var11 = true;
                     } else {
                        var11 = var30 == BufferedChannelKt.access$getDONE_RCV$p();
                     }

                     if (var11) {
                        var11 = true;
                     } else {
                        var11 = var30 == BufferedChannelKt.access$getPOISONED$p();
                     }

                     if (var11) {
                        var11 = true;
                     } else {
                        var11 = var30 == BufferedChannelKt.access$getINTERRUPTED_RCV$p();
                     }

                     if (var11) {
                        var11 = true;
                     } else {
                        var11 = var30 == BufferedChannelKt.access$getINTERRUPTED_SEND$p();
                     }

                     if (var11) {
                        var11 = true;
                     } else {
                        var11 = var30 == BufferedChannelKt.getCHANNEL_CLOSED();
                     }

                     if (var11) {
                        continue;
                     }

                     var30 = var30.toString();
                  }
               }

               if (var37 != null) {
                  var var40: StringBuilder = new StringBuilder();
                  var40.append('(');
                  var40.append((java.lang.String)var30);
                  var40.append(',');
                  var40.append((Object)var37);
                  var40.append("),");
                  var15.append(var40.toString());
               } else {
                  var37 = new StringBuilder();
                  var37.append((java.lang.String)var30);
                  var37.append(',');
                  var15.append(var37.toString());
               }
            }

            var35 = var35.getNext();
         } while (var35 != null);

         if (StringsKt.last(var15) == ',') {
            ;
         }

         var15.append("]");
         return var15.toString();
      }
   }

   internal fun toStringDebug(): String {
      var var12: StringBuilder = new StringBuilder();
      var var10: StringBuilder = new StringBuilder();
      var10.append("S=");
      var10.append(this.getSendersCounter$kotlinx_coroutines_core());
      var10.append(",R=");
      var10.append(this.getReceiversCounter$kotlinx_coroutines_core());
      var10.append(",B=");
      var10.append(this.getBufferEndCounter());
      var10.append(",B'=");
      var10.append(completedExpandBuffersAndPauseFlag$FU.get(this));
      var10.append(",C=");
      var var9: AtomicLongFieldUpdater = sendersAndCloseStatus$FU;
      var10.append((int)(sendersAndCloseStatus$FU.get(this) shr 60));
      var10.append(',');
      var12.append(var10.toString());
      var var1: Int = (int)(var9.get(this) shr 60);
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 == 3) {
               var12.append("CANCELLED,");
            }
         } else {
            var12.append("CLOSED,");
         }
      } else {
         var12.append("CANCELLATION_STARTED,");
      }

      var var11: StringBuilder = new StringBuilder();
      var11.append("SEND_SEGM=");
      var var17: AtomicReferenceFieldUpdater = sendSegment$FU;
      var11.append(DebugStringsKt.getHexAddress(sendSegment$FU.get(this)));
      var11.append(",RCV_SEGM=");
      var var27: AtomicReferenceFieldUpdater = receiveSegment$FU;
      var11.append(DebugStringsKt.getHexAddress(receiveSegment$FU.get(this)));
      var12.append(var11.toString());
      if (!this.isRendezvousOrUnlimited()) {
         var11 = new StringBuilder();
         var11.append(",EB_SEGM=");
         var11.append(DebugStringsKt.getHexAddress(bufferEndSegment$FU.get(this)));
         var12.append(var11.toString());
      }

      var12.append("  ");
      var var28: java.lang.Iterable = CollectionsKt.listOf(
         new ChannelSegment[]{(ChannelSegment)var27.get(this), (ChannelSegment)var17.get(this), (ChannelSegment)bufferEndSegment$FU.get(this)}
      );
      var var18: java.util.Collection = new ArrayList();

      for (Object var29 : var28) {
         var var15: Boolean;
         if (var29 as ChannelSegment != BufferedChannelKt.access$getNULL_SEGMENT$p()) {
            var15 = true;
         } else {
            var15 = false;
         }

         if (var15) {
            var18.add(var29);
         }
      }

      var var13: java.util.Iterator = (var18 as java.util.List).iterator();
      if (!var13.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var var30: ChannelSegment = (ChannelSegment)var13.next();
         var var19: Any;
         if (!var13.hasNext()) {
            var19 = var30;
         } else {
            var var5: Long = var30.id;

            do {
               var var34: Any = var13.next();
               var19 = var30;
               var var3: Long = var5;
               if (var5 > (var34 as ChannelSegment).id) {
                  var19 = var34;
                  var3 = (var34 as ChannelSegment).id;
               }

               var30 = (ChannelSegment)var19;
               var5 = var3;
            } while (var13.hasNext());
         }

         var30 = var19 as ChannelSegment;

         do {
            var var36: StringBuilder = new StringBuilder();
            var36.append(DebugStringsKt.getHexAddress(var30));
            var36.append("=[");
            if (var30.isRemoved()) {
               var19 = "*";
            } else {
               var19 = "";
            }

            var36.append((java.lang.String)var19);
            var36.append(var30.id);
            var36.append(",prev=");
            var19 = var30.getPrev();
            if (var19 != null) {
               var19 = DebugStringsKt.getHexAddress(var19);
            } else {
               var19 = null;
            }

            var36.append((java.lang.String)var19);
            var36.append(',');
            var12.append(var36.toString());
            var var2: Int = BufferedChannelKt.SEGMENT_SIZE;

            for (int var16 = 0; var16 < var2; var16++) {
               var19 = var30.getState$kotlinx_coroutines_core(var16);
               var var37: Any = var30.getElement$kotlinx_coroutines_core(var16);
               if (var19 is CancellableContinuation) {
                  var19 = "cont";
               } else if (var19 is SelectInstance) {
                  var19 = "select";
               } else if (var19 is ReceiveCatching) {
                  var19 = "receiveCatching";
               } else if (var19 is BufferedChannel.SendBroadcast) {
                  var19 = "send(broadcast)";
               } else if (var19 is WaiterEB) {
                  var var14: StringBuilder = new StringBuilder();
                  var14.append("EB(");
                  var14.append(var19);
                  var14.append(')');
                  var19 = var14.toString();
               } else {
                  var19 = java.lang.String.valueOf(var19);
               }

               var var39: StringBuilder = new StringBuilder();
               var39.append('[');
               var39.append(var16);
               var39.append("]=(");
               var39.append((java.lang.String)var19);
               var39.append(',');
               var39.append(var37);
               var39.append("),");
               var12.append(var39.toString());
            }

            var var38: StringBuilder = new StringBuilder();
            var38.append("next=");
            var var40: ChannelSegment = var30.getNext();
            var19 = null;
            if (var40 != null) {
               var19 = DebugStringsKt.getHexAddress(var40);
            }

            var38.append((java.lang.String)var19);
            var38.append("]  ");
            var12.append(var38.toString());
            var19 = var30.getNext();
            var30 = (ChannelSegment)var19;
         } while (var19 != null);

         return var12.toString();
      }
   }

   public override fun tryReceive(): ChannelResult<Any> {
      var var4: Long = receivers$FU.get(this);
      var var2: Long = sendersAndCloseStatus$FU.get(this);
      if (this.isClosedForReceive0(var2)) {
         return ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause());
      } else if (var4 >= (var2 and 1152921504606846975L)) {
         return ChannelResult.Companion.failure-PtdJZtk();
      } else {
         var var8: Symbol = BufferedChannelKt.access$getINTERRUPTED_RCV$p();
         var var6: ChannelSegment = access$getReceiveSegment$FU$p().get(this) as ChannelSegment;

         while (true) {
            if (this.isClosedForReceive()) {
               var11 = ChannelResult.Companion.closed-JP2dKIU(this.getCloseCause());
               break;
            }

            var4 = access$getReceivers$FU$p().getAndIncrement(this);
            var2 = var4 / (long)BufferedChannelKt.SEGMENT_SIZE;
            var var1: Int = (int)(var4 % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (var6.id != var2) {
               var var7: ChannelSegment = access$findSegmentReceive(this, var2, var6);
               if (var7 == null) {
                  continue;
               }

               var6 = var7;
            }

            var var12: Any = access$updateCellReceive(this, var6, var1, var4, var8);
            if (var12 === BufferedChannelKt.access$getSUSPEND$p()) {
               if (var8 is Waiter) {
                  var12 = var8 as Waiter;
               } else {
                  var12 = null;
               }

               if (var12 != null) {
                  access$prepareReceiverForSuspension(this, (Waiter)var12, var6, var1);
               }

               this.waitExpandBufferCompletion$kotlinx_coroutines_core(var4);
               var6.onSlotCleaned();
               var11 = ChannelResult.Companion.failure-PtdJZtk();
               break;
            }

            if (var12 != BufferedChannelKt.access$getFAILED$p()) {
               if (var12 === BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                  throw new IllegalStateException("unexpected".toString());
               }

               var6.cleanPrev();
               var11 = ChannelResult.Companion.success-JP2dKIU(var12);
               break;
            }

            if (var4 < this.getSendersCounter$kotlinx_coroutines_core()) {
               var6.cleanPrev();
            }
         }

         return var11;
      }
   }

   public override fun trySend(element: Any): ChannelResult<Unit> {
      if (this.shouldSendSuspend(sendersAndCloseStatus$FU.get(this))) {
         return ChannelResult.Companion.failure-PtdJZtk();
      } else {
         var var11: Symbol = BufferedChannelKt.access$getINTERRUPTED_SEND$p();
         var var9: ChannelSegment = access$getSendSegment$FU$p().get(this) as ChannelSegment;

         while (true) {
            var var6: Long = access$getSendersAndCloseStatus$FU$p().getAndIncrement(this);
            var var4: Long = var6 and 1152921504606846975L;
            var var8: Boolean = access$isClosedForSend0(this, var6);
            var6 = var4 / (long)BufferedChannelKt.SEGMENT_SIZE;
            var var3: Int = (int)(var4 % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (var9.id != var6) {
               var var10: ChannelSegment = access$findSegmentSend(this, var6, var9);
               if (var10 == null) {
                  if (!var8) {
                     continue;
                  }
                  break;
               }

               var9 = var10;
            }

            var var2: Int = access$updateCellSend(this, var9, var3, var1, var4, var11, var8);
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 == 3) {
                        throw new IllegalStateException("unexpected".toString());
                     }

                     if (var2 != 4) {
                        if (var2 == 5) {
                           var9.cleanPrev();
                        }
                        continue;
                     }

                     if (var4 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                        var9.cleanPrev();
                     }
                  } else {
                     if (!var8) {
                        if (var11 is Waiter) {
                           var1 = var11 as Waiter;
                        } else {
                           var1 = null;
                        }

                        if (var1 != null) {
                           access$prepareSenderForSuspension(this, var1, var9, var3);
                        }

                        var9.onSlotCleaned();
                        return ChannelResult.Companion.failure-PtdJZtk();
                     }

                     var9.onSlotCleaned();
                  }
                  break;
               }
            } else {
               var9.cleanPrev();
            }

            return ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
         }

         return ChannelResult.Companion.closed-JP2dKIU(this.getSendException());
      }
   }

   internal fun waitExpandBufferCompletion(globalIndex: Long) {
      if (!this.isRendezvousOrUnlimited()) {
         while (this.getBufferEndCounter() <= var1) {
         }

         var var4: Int = BufferedChannelKt.access$getEXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS$p();

         for (int var3 = 0; var3 < var4; var3++) {
            var1 = this.getBufferEndCounter();
            if (var1 == (completedExpandBuffersAndPauseFlag$FU.get(this) and 4611686018427387903L) && var1 == this.getBufferEndCounter()) {
               return;
            }
         }

         var var9: AtomicLongFieldUpdater = completedExpandBuffersAndPauseFlag$FU;

         do {
            var1 = var9.get(this);
         } while (!var9.compareAndSet(this, var1, BufferedChannelKt.access$constructEBCompletedAndPauseFlag(var1 & 4611686018427387903L, true)));

         while (true) {
            var var5: Long = this.getBufferEndCounter();
            var9 = completedExpandBuffersAndPauseFlag$FU;
            var1 = completedExpandBuffersAndPauseFlag$FU.get(this);
            var var7: Long = var1 and 4611686018427387903L;
            var var14: Boolean;
            if ((4611686018427387904L and var1) != 0L) {
               var14 = true;
            } else {
               var14 = false;
            }

            if (var5 == var7 && var5 == this.getBufferEndCounter()) {
               do {
                  var1 = var9.get(this);
               } while (!var9.compareAndSet(this, var1, BufferedChannelKt.access$constructEBCompletedAndPauseFlag(var1 & 4611686018427387903L, false)));

               return;
            }

            if (!var14) {
               var9.compareAndSet(this, var1, BufferedChannelKt.access$constructEBCompletedAndPauseFlag(var7, true));
            }
         }
      }
   }

   private inner class BufferedChannelIterator : ChannelIterator<E>, Waiter {
      BufferedChannel<E> this$0;

      private final var continuation: CancellableContinuationImpl<Boolean>?
      private final var receiveResult: Any?

      init {
         this.this$0 = var1;
         this.receiveResult = BufferedChannelKt.access$getNO_RECEIVE_RESULT$p();
      }

      private suspend fun hasNextOnNoWaiterSuspend(segment: ChannelSegment<Any>, index: Int, r: Long): Boolean {
         var var12: BufferedChannel = this.this$0;
         var var11: CancellableContinuationImpl = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var5));

         var var10000: java.lang.Throwable;
         label173: {
            label174: {
               var var13: Any;
               try {
                  access$setContinuation$p(this, var11);
                  var13 = BufferedChannel.access$updateCellReceive(var12, var1, var2, var3, this);
                  if (var13 === BufferedChannelKt.access$getSUSPEND$p()) {
                     BufferedChannel.access$prepareReceiverForSuspension(var12, this, var1, var2);
                     break label174;
                  }
               } catch (java.lang.Throwable var31) {
                  var10000 = var31;
                  break label173;
               }

               var var8: Symbol;
               try {
                  var8 = BufferedChannelKt.access$getFAILED$p();
               } catch (java.lang.Throwable var23) {
                  var10000 = var23;
                  break label173;
               }

               label1890: {
                  var var357: Function1;
                  var var364: java.lang.Boolean;
                  if (var13 != var8) {
                     var var367: java.lang.Boolean;
                     try {
                        var1.cleanPrev();
                        access$setReceiveResult$p(this, var13);
                        access$setContinuation$p(this, null);
                        var367 = Boxing.boxBoolean(true);
                        var369 = var12.onUndeliveredElement;
                     } catch (java.lang.Throwable var17) {
                        var10000 = var17;
                        break label173;
                     }

                     var357 = null;
                     var364 = var367;
                     if (var369 != null) {
                        try {
                           var357 = OnUndeliveredElementKt.bindCancellationFun(var369, var13, var11.getContext());
                        } catch (java.lang.Throwable var16) {
                           var10000 = var16;
                           break label173;
                        }

                        var364 = var367;
                     }
                  } else {
                     try {
                        if (var3 < var12.getSendersCounter$kotlinx_coroutines_core()) {
                           var1.cleanPrev();
                        }
                     } catch (java.lang.Throwable var30) {
                        var10000 = var30;
                        break label173;
                     }

                     try {
                        var363 = BufferedChannel.access$getReceiveSegment$FU$p().get(var12) as ChannelSegment;
                     } catch (java.lang.Throwable var22) {
                        var10000 = var22;
                        break label173;
                     }

                     while (true) {
                        try {
                           if (var12.isClosedForReceive()) {
                              access$onClosedHasNextNoWaiterSuspend(this);
                              break label174;
                           }
                        } catch (java.lang.Throwable var29) {
                           var10000 = var29;
                           break label173;
                        }

                        var var6: Long;
                        try {
                           var6 = BufferedChannel.access$getReceivers$FU$p().getAndIncrement(var12);
                           var3 = var6 / (long)BufferedChannelKt.SEGMENT_SIZE;
                           var2 = (int)(var6 % (long)BufferedChannelKt.SEGMENT_SIZE);
                        } catch (java.lang.Throwable var21) {
                           var10000 = var21;
                           break label173;
                        }

                        var1 = var363;

                        label145: {
                           try {
                              if (var363.id == var3) {
                                 break label145;
                              }

                              var1 = BufferedChannel.access$findSegmentReceive(var12, var3, var363);
                           } catch (java.lang.Throwable var28) {
                              var10000 = var28;
                              break label173;
                           }

                           if (var1 == null) {
                              continue;
                           }
                        }

                        label177: {
                           try {
                              var13 = BufferedChannel.access$updateCellReceive(var12, var1, var2, var6, this);
                              if (var13 === BufferedChannelKt.access$getSUSPEND$p()) {
                                 break label177;
                              }
                           } catch (java.lang.Throwable var27) {
                              var10000 = var27;
                              break label173;
                           }

                           label178: {
                              try {
                                 if (var13 === BufferedChannelKt.access$getFAILED$p()) {
                                    break label178;
                                 }
                              } catch (java.lang.Throwable var26) {
                                 var10000 = var26;
                                 break label173;
                              }

                              var var366: java.lang.Boolean;
                              try {
                                 if (var13 === BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                                    break label1890;
                                 }

                                 var1.cleanPrev();
                                 access$setReceiveResult$p(this, var13);
                                 access$setContinuation$p(this, null);
                                 var366 = Boxing.boxBoolean(true);
                                 var368 = var12.onUndeliveredElement;
                              } catch (java.lang.Throwable var25) {
                                 var10000 = var25;
                                 break label173;
                              }

                              var357 = null;
                              var364 = var366;
                              if (var368 != null) {
                                 try {
                                    var357 = OnUndeliveredElementKt.bindCancellationFun(var368, var13, var11.getContext());
                                 } catch (java.lang.Throwable var18) {
                                    var10000 = var18;
                                    break label173;
                                 }

                                 var364 = var366;
                              }
                              break;
                           }

                           var363 = var1;

                           try {
                              if (var6 >= var12.getSendersCounter$kotlinx_coroutines_core()) {
                                 continue;
                              }

                              var1.cleanPrev();
                           } catch (java.lang.Throwable var24) {
                              var10000 = var24;
                              break label173;
                           }

                           var363 = var1;
                           continue;
                        }

                        var var365: Waiter = null;

                        try {
                           if (this is Waiter) {
                              var365 = this;
                           }
                        } catch (java.lang.Throwable var20) {
                           var10000 = var20;
                           break label173;
                        }

                        if (var365 != null) {
                           try {
                              BufferedChannel.access$prepareReceiverForSuspension(var12, var365, var1, var2);
                           } catch (java.lang.Throwable var19) {
                              var10000 = var19;
                              break label173;
                           }
                        }
                        break label174;
                     }
                  }

                  try {
                     var11.resume(var364, var357);
                     break label174;
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break label173;
                  }
               }

               try {
                  throw new IllegalStateException("unexpected".toString());
               } catch (java.lang.Throwable var14) {
                  var10000 = var14;
                  break label173;
               }
            }

            var var360: Any = var11.getResult();
            if (var360 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               DebugProbesKt.probeCoroutineSuspended(var5);
            }

            return var360;
         }

         var11.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
         throw var10000;
      }

      private fun onClosedHasNext(): Boolean {
         this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
         var var1: java.lang.Throwable = this.this$0.getCloseCause();
         if (var1 == null) {
            return false;
         } else {
            throw StackTraceRecoveryKt.recoverStackTrace(var1);
         }
      }

      private fun onClosedHasNextNoWaiterSuspend() {
         var var1: CancellableContinuationImpl = this.continuation;
         this.continuation = null;
         this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
         var var2: java.lang.Throwable = this.this$0.getCloseCause();
         if (var2 == null) {
            var var4: Continuation = var1;
            var var6: Result.Companion = Result.Companion;
            var4.resumeWith(Result.constructor-impl(false));
         } else {
            var var3: Continuation = var1;
            var var5: java.lang.Throwable = var2;
            if (DebugKt.getRECOVER_STACK_TRACES()) {
               if (var3 !is CoroutineStackFrame) {
                  var5 = var2;
               } else {
                  var5 = StackTraceRecoveryKt.access$recoverFromStackFrame(var2, var3 as CoroutineStackFrame);
               }
            }

            var var7: Result.Companion = Result.Companion;
            var3.resumeWith(Result.constructor-impl(ResultKt.createFailure(var5)));
         }
      }

      public override suspend operator fun hasNext(): Boolean {
         var var9: BufferedChannel = this.this$0;
         var var7: ChannelSegment = BufferedChannel.access$getReceiveSegment$FU$p().get(var9) as ChannelSegment;

         while (true) {
            if (var9.isClosedForReceive()) {
               var10 = Boxing.boxBoolean(this.onClosedHasNext());
               break;
            }

            var var5: Long = BufferedChannel.access$getReceivers$FU$p().getAndIncrement(var9);
            var var3: Long = var5 / (long)BufferedChannelKt.SEGMENT_SIZE;
            var var2: Int = (int)(var5 % (long)BufferedChannelKt.SEGMENT_SIZE);
            if (var7.id != var3) {
               var var8: ChannelSegment = BufferedChannel.access$findSegmentReceive(var9, var3, var7);
               if (var8 == null) {
                  continue;
               }

               var7 = var8;
            }

            var var11: Any = BufferedChannel.access$updateCellReceive(var9, var7, var2, var5, null);
            if (var11 === BufferedChannelKt.access$getSUSPEND$p()) {
               throw new IllegalStateException("unreachable".toString());
            }

            if (var11 != BufferedChannelKt.access$getFAILED$p()) {
               if (var11 === BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                  return this.hasNextOnNoWaiterSuspend(var7, var2, var5, var1);
               }

               var7.cleanPrev();
               this.receiveResult = var11;
               var10 = Boxing.boxBoolean(true);
               break;
            }

            if (var5 < var9.getSendersCounter$kotlinx_coroutines_core()) {
               var7.cleanPrev();
            }
         }

         return var10;
      }

      public override fun invokeOnCancellation(segment: Segment<*>, index: Int) {
         if (this.continuation != null) {
            this.continuation.invokeOnCancellation(var1, var2);
         }
      }

      public override operator fun next(): Any {
         var var2: Any = this.receiveResult;
         var var1: Boolean;
         if (this.receiveResult != BufferedChannelKt.access$getNO_RECEIVE_RESULT$p()) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            this.receiveResult = BufferedChannelKt.access$getNO_RECEIVE_RESULT$p();
            if (var2 != BufferedChannelKt.getCHANNEL_CLOSED()) {
               return (E)var2;
            } else {
               throw StackTraceRecoveryKt.recoverStackTrace(BufferedChannel.access$getReceiveException(this.this$0));
            }
         } else {
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
         }
      }

      public fun tryResumeHasNext(element: Any): Boolean {
         var var4: CancellableContinuationImpl = this.continuation;
         var var2: Function1 = null;
         this.continuation = null;
         this.receiveResult = var1;
         var var3: CancellableContinuation = var4;
         if (this.this$0.onUndeliveredElement != null) {
            var2 = OnUndeliveredElementKt.bindCancellationFun(this.this$0.onUndeliveredElement, (E)var1, var4.getContext());
         }

         return BufferedChannelKt.access$tryResume0(var3, true, var2);
      }

      public fun tryResumeHasNextOnClosedChannel() {
         var var1: CancellableContinuationImpl = this.continuation;
         this.continuation = null;
         this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
         var var2: java.lang.Throwable = this.this$0.getCloseCause();
         if (var2 == null) {
            var var4: Continuation = var1;
            var var6: Result.Companion = Result.Companion;
            var4.resumeWith(Result.constructor-impl(false));
         } else {
            var var3: Continuation = var1;
            var var5: java.lang.Throwable = var2;
            if (DebugKt.getRECOVER_STACK_TRACES()) {
               if (var3 !is CoroutineStackFrame) {
                  var5 = var2;
               } else {
                  var5 = StackTraceRecoveryKt.access$recoverFromStackFrame(var2, var3 as CoroutineStackFrame);
               }
            }

            var var7: Result.Companion = Result.Companion;
            var3.resumeWith(Result.constructor-impl(ResultKt.createFailure(var5)));
         }
      }
   }

   private class SendBroadcast(cont: CancellableContinuation<Boolean>) : Waiter {
      private CancellableContinuationImpl<java.lang.Boolean> $$delegate_0;

      public final val cont: CancellableContinuation<Boolean>

      init {
         this.cont = var1;
         this.$$delegate_0 = var1 as CancellableContinuationImpl<java.lang.Boolean>;
      }

      public override fun invokeOnCancellation(segment: Segment<*>, index: Int) {
         this.$$delegate_0.invokeOnCancellation(var1, var2);
      }
   }
}
