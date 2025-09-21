package kotlinx.coroutines.flow

import java.util.ArrayList
import java.util.Arrays
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.CancellableContinuationKt
import kotlinx.coroutines.DebugKt
import kotlinx.coroutines.DisposableHandle
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.internal.AbstractSharedFlow
import kotlinx.coroutines.flow.internal.AbstractSharedFlowKt
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot
import kotlinx.coroutines.flow.internal.FusibleFlow
import kotlinx.coroutines.internal.Symbol

internal open class SharedFlowImpl<T>(replay: Int, bufferCapacity: Int, onBufferOverflow: BufferOverflow)
   : AbstractSharedFlow<SharedFlowSlot>,
   MutableSharedFlow<T>,
   CancellableFlow<T>,
   FusibleFlow<T> {
   private Object[] buffer;

   private final var buffer: Array<Any?>?
   private final val bufferCapacity: Int
   private final val bufferEndIndex: Long
      private final get() {
         return this.getHead() + (long)this.bufferSize;
      }

   private final var bufferSize: Int
   private final val head: Long
      private final get() {
         return Math.min(this.minCollectorIndex, this.replayIndex);
      }

   protected final val lastReplayedLocked: Any
      protected final get() {
         var var1: Array<Any> = this.buffer;
         return (T)SharedFlowKt.access$getBufferAt(var1, this.replayIndex + (long)this.getReplaySize() - 1L);
      }

   private final var minCollectorIndex: Long
   private final val onBufferOverflow: BufferOverflow
   private final val queueEndIndex: Long
      private final get() {
         return this.getHead() + (long)this.bufferSize + (long)this.queueSize;
      }

   private final var queueSize: Int
   private final val replay: Int
   public open val replayCache: List<Any>
      public open get() {
         synchronized (this){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label44: {
            var var2: Int;
            try {
               var2 = this.getReplaySize();
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label44;
            }

            label41:
            if (var2 == 0) {
               var var3: java.util.List;
               try {
                  var3 = CollectionsKt.emptyList();
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label41;
               }

               // $VF: monitorexit
               return var3;
            } else {
               label48: {
                  var var4: ArrayList;
                  var var25: Array<Any>;
                  try {
                     var4 = new ArrayList(var2);
                     var25 = this.buffer;
                  } catch (java.lang.Throwable var7) {
                     var10000 = var7;
                     break label48;
                  }

                  var var1: Int = 0;

                  while (true) {
                     if (var1 >= var2) {
                        // $VF: monitorexit
                        return var4;
                     }

                     try {
                        var4.add(SharedFlowKt.access$getBufferAt(var25, this.replayIndex + (long)var1));
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break;
                     }

                     var1++;
                  }
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

   private final var replayIndex: Long
   private final val replaySize: Int
      private final get() {
         return (int)(this.getHead() + (long)this.bufferSize - this.replayIndex);
      }

   private final val totalSize: Int
      private final get() {
         return this.bufferSize + this.queueSize;
      }


   init {
      this.replay = var1;
      this.bufferCapacity = var2;
      this.onBufferOverflow = var3;
   }

   private suspend fun awaitValue(slot: SharedFlowSlot) {
      var var3: CancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var2), 1);
      var3.initCancellability();
      var var4: CancellableContinuation = var3;
      synchronized (this){} // $VF: monitorenter 

      label41: {
         var var10000: java.lang.Throwable;
         label120: {
            label38: {
               try {
                  if (access$tryPeekLocked(this, var1) < 0L) {
                     var1.cont = var4;
                     var1.cont = var4;
                     break label38;
                  }
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label120;
               }

               try {
                  var var21: Continuation = var4;
                  var var17: Result.Companion = Result.Companion;
                  var21.resumeWith(Result.constructor-impl(Unit.INSTANCE));
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label120;
               }
            }

            label29:
            try {
               break label41;
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label29;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      var var20: Any = var3.getResult();
      if (var20 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      return if (var20 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var20 else Unit.INSTANCE;
   }

   private fun cancelEmitter(emitter: kotlinx.coroutines.flow.SharedFlowImpl.Emitter) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label38: {
         var var2: Long;
         var var4: Long;
         try {
            var4 = var1.index;
            var2 = this.getHead();
         } catch (java.lang.Throwable var10) {
            var10000 = var10;
            break label38;
         }

         if (var4 < var2) {
            // $VF: monitorexit
            return;
         }

         var var6: Array<Any>;
         var var7: Any;
         try {
            var6 = this.buffer;
            var7 = SharedFlowKt.access$getBufferAt(var6, var1.index);
         } catch (java.lang.Throwable var9) {
            var10000 = var9;
            break label38;
         }

         if (var7 != var1) {
            // $VF: monitorexit
            return;
         }

         try {
            SharedFlowKt.access$setBufferAt(var6, var1.index, SharedFlowKt.NO_VALUE);
            this.cleanupTailLocked();
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label38;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   private fun cleanupTailLocked() {
      if (this.bufferCapacity != 0 || this.queueSize > 1) {
         var var1: Array<Any> = this.buffer;

         while (this.queueSize > 0 && SharedFlowKt.access$getBufferAt(var1, this.getHead() + (long)this.getTotalSize() - 1L) == SharedFlowKt.NO_VALUE) {
            this.queueSize--;
            SharedFlowKt.access$setBufferAt(var1, this.getHead() + (long)this.getTotalSize(), null);
         }
      }
   }

   private fun correctCollectorIndexesOnDropOldest(newHead: Long) {
      var var5: AbstractSharedFlow = this;
      if (AbstractSharedFlow.access$getNCollectors(this) != 0) {
         var var7: Array<AbstractSharedFlowSlot> = AbstractSharedFlow.access$getSlots(var5);
         if (var7 != null) {
            for (AbstractSharedFlowSlot var6 : var7) {
               if (var6 != null) {
                  var var8: SharedFlowSlot = var6 as SharedFlowSlot;
                  if ((var6 as SharedFlowSlot).index >= 0L && (var6 as SharedFlowSlot).index < var1) {
                     var8.index = var1;
                  }
               }
            }
         }
      }

      this.minCollectorIndex = var1;
   }

   private fun dropOldestLocked() {
      var var4: Array<Any> = this.buffer;
      SharedFlowKt.access$setBufferAt(var4, this.getHead(), null);
      this.bufferSize--;
      var var2: Long = this.getHead() + 1L;
      if (this.replayIndex < var2) {
         this.replayIndex = var2;
      }

      if (this.minCollectorIndex < var2) {
         this.correctCollectorIndexesOnDropOldest(var2);
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var1: Boolean;
         if (this.getHead() == var2) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }
   }

   private suspend fun emitSuspend(value: Any) {
      var var9: CancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var2), 1);
      var9.initCancellability();
      var var10: CancellableContinuation = var9;
      var var8: Array<Continuation> = AbstractSharedFlowKt.EMPTY_RESUMES;
      synchronized (this){} // $VF: monitorenter 

      var var7: SharedFlowImpl.Emitter;
      label60: {
         label59: {
            var var10000: java.lang.Throwable;
            label64: {
               try {
                  if (access$tryEmitLocked(this, var1)) {
                     var1 = var10;
                     var var27: Result.Companion = Result.Companion;
                     var1.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                     var1 = access$findSlotsToResumeLocked(this, var8);
                     break label59;
                  }
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label64;
               }

               try {
                  var7 = new SharedFlowImpl.Emitter(this, (long)access$getTotalSize(this) + access$getHead(this), var1, var10);
                  access$enqueueLocked(this, var7);
                  access$setQueueSize$p(this, access$getQueueSize$p(this) + 1);
               } catch (java.lang.Throwable var12) {
                  var10000 = var12;
                  break label64;
               }

               var1 = var8;

               label47:
               try {
                  if (access$getBufferCapacity$p(this) == 0) {
                     var1 = access$findSlotsToResumeLocked(this, var8);
                  }
                  break label60;
               } catch (java.lang.Throwable var11) {
                  var10000 = var11;
                  break label47;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         var7 = null;
      }

      // $VF: monitorexit
      if (var7 != null) {
         CancellableContinuationKt.disposeOnCancellation(var10, var7);
      }

      for (Continuation var29 : var1) {
         if (var29 != null) {
            var var28: Result.Companion = Result.Companion;
            var29.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }
      }

      var1 = var9.getResult();
      if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      return if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var1 else Unit.INSTANCE;
   }

   private fun enqueueLocked(item: Any?) {
      var var2: Int = this.getTotalSize();
      var var3: Array<Any>;
      if (this.buffer == null) {
         var3 = this.growBuffer(null, 0, 2);
      } else {
         var3 = this.buffer;
         if (var2 >= this.buffer.length) {
            var3 = this.growBuffer(this.buffer, var2, this.buffer.length * 2);
         }
      }

      SharedFlowKt.access$setBufferAt(var3, this.getHead() + (long)var2, var1);
   }

   private fun findSlotsToResumeLocked(resumesIn: Array<Continuation<Unit>?>): Array<Continuation<Unit>?> {
      var var3: Int = ((Object[])var1).length;
      var var7: AbstractSharedFlow = this;
      var var6: Any = var1;
      if (AbstractSharedFlow.access$getNCollectors(var7) != 0) {
         var var11: Array<AbstractSharedFlowSlot> = AbstractSharedFlow.access$getSlots(var7);
         var6 = var1;
         if (var11 != null) {
            var var2: Int = 0;
            var var5: Int = var11.length;

            while (true) {
               var6 = var1;
               if (var2 >= var5) {
                  break;
               }

               var var8: AbstractSharedFlowSlot = var11[var2];
               var var4: Int = var3;
               var6 = var1;
               if (var8 != null) {
                  var var12: SharedFlowSlot = var8 as SharedFlowSlot;
                  var var9: Continuation = (var8 as SharedFlowSlot).cont;
                  if ((var8 as SharedFlowSlot).cont == null) {
                     var4 = var3;
                     var6 = var1;
                  } else {
                     var4 = var3;
                     var6 = var1;
                     if (this.tryPeekLocked(var12) >= 0L) {
                        var6 = var1;
                        if (var3 >= ((Object[])var1).length) {
                           var6 = Arrays.copyOf((T[])var1, Math.max(2, ((Object[])var1).length * 2));
                        }

                        (var6 as Continuation[])[var3] = var9;
                        var12.cont = null;
                        var4 = var3 + 1;
                     }
                  }
               }

               var2++;
               var3 = var4;
               var1 = var6;
            }
         }
      }

      return var6 as Continuation<Unit>[];
   }

   private fun getPeekedValueLockedAt(index: Long): Any? {
      var var3: Array<Any> = this.buffer;
      var var4: Any = SharedFlowKt.access$getBufferAt(var3, var1);
      var3 = (Object[])var4;
      if (var4 is SharedFlowImpl.Emitter) {
         var3 = (Object[])(var4 as SharedFlowImpl.Emitter).value;
      }

      return var3;
   }

   private fun growBuffer(curBuffer: Array<Any?>?, curSize: Int, newSize: Int): Array<Any?> {
      var var4: Boolean;
      if (var3 > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         throw new IllegalStateException("Buffer size overflow".toString());
      } else {
         var var10: Array<Any> = new Object[var3];
         this.buffer = var10;
         if (var1 == null) {
            return var10;
         } else {
            var var8: Long = this.getHead();

            for (int var11 = 0; var11 < var2; var11++) {
               SharedFlowKt.access$setBufferAt(var10, (long)var11 + var8, SharedFlowKt.access$getBufferAt(var1, (long)var11 + var8));
            }

            return var10;
         }
      }
   }

   private fun tryEmitLocked(value: Any): Boolean {
      if (this.getNCollectors() == 0) {
         return this.tryEmitNoCollectorsLocked((T)var1);
      } else {
         if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            var var2: Int = SharedFlowImpl.WhenMappings.$EnumSwitchMapping$0[this.onBufferOverflow.ordinal()];
            if (var2 == 1) {
               return false;
            }

            if (var2 == 2) {
               return true;
            }
         }

         this.enqueueLocked(var1);
         var var4: Int = this.bufferSize + 1;
         this.bufferSize += 1;
         if (var4 > this.bufferCapacity) {
            this.dropOldestLocked();
         }

         if (this.getReplaySize() > this.replay) {
            this.updateBufferLocked(this.replayIndex + 1L, this.minCollectorIndex, this.getBufferEndIndex(), this.getQueueEndIndex());
         }

         return true;
      }
   }

   private fun tryEmitNoCollectorsLocked(value: Any): Boolean {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var2: Boolean;
         if (this.getNCollectors() == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      if (this.replay == 0) {
         return true;
      } else {
         this.enqueueLocked(var1);
         var var3: Int = this.bufferSize + 1;
         this.bufferSize += 1;
         if (var3 > this.replay) {
            this.dropOldestLocked();
         }

         this.minCollectorIndex = this.getHead() + (long)this.bufferSize;
         return true;
      }
   }

   private fun tryPeekLocked(slot: SharedFlowSlot): Long {
      var var2: Long = var1.index;
      if (var1.index < this.getBufferEndIndex()) {
         return var2;
      } else if (this.bufferCapacity > 0) {
         return -1L;
      } else if (var2 > this.getHead()) {
         return -1L;
      } else {
         return if (this.queueSize == 0) -1L else var2;
      }
   }

   private fun tryTakeValue(slot: SharedFlowSlot): Any? {
      var var8: Array<Continuation> = AbstractSharedFlowKt.EMPTY_RESUMES;
      synchronized (this){} // $VF: monitorenter 

      label40: {
         var var10000: java.lang.Throwable;
         label39: {
            var var4: Long;
            try {
               var4 = this.tryPeekLocked(var1);
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label39;
            }

            if (var4 < 0L) {
               label33: {
                  var var9: Symbol;
                  try {
                     var9 = SharedFlowKt.NO_VALUE;
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label33;
                  }

                  var23 = var8;
                  var8 = var9;
               }
            } else {
               label35:
               try {
                  var var6: Long = var1.index;
                  var8 = (Continuation[])this.getPeekedValueLockedAt(var4);
                  var1.index = var4 + 1L;
                  var23 = this.updateCollectorIndexLocked$kotlinx_coroutines_core(var6);
               } catch (java.lang.Throwable var12) {
                  var10000 = var12;
                  break label35;
               }
            }
            break label40;
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit

      for (Continuation var26 : var23) {
         if (var26 != null) {
            var var10: Result.Companion = Result.Companion;
            var26.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }
      }

      return var8;
   }

   private fun updateBufferLocked(newReplayIndex: Long, newMinCollectorIndex: Long, newBufferEndIndex: Long, newQueueEndIndex: Long) {
      var var13: Long = Math.min(var3, var1);
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var9: Boolean;
         if (var13 >= this.getHead()) {
            var9 = true;
         } else {
            var9 = false;
         }

         if (!var9) {
            throw new AssertionError();
         }
      }

      for (long var11 = this.getHead(); var11 < var13; var11++) {
         var var16: Array<Any> = this.buffer;
         SharedFlowKt.access$setBufferAt(var16, var11, null);
      }

      this.replayIndex = var1;
      this.minCollectorIndex = var3;
      this.bufferSize = (int)(var5 - var13);
      this.queueSize = (int)(var7 - var5);
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var17: Boolean;
         if (this.bufferSize >= 0) {
            var17 = true;
         } else {
            var17 = false;
         }

         if (!var17) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var18: Boolean;
         if (this.queueSize >= 0) {
            var18 = true;
         } else {
            var18 = false;
         }

         if (!var18) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var19: Boolean;
         if (this.replayIndex <= this.getHead() + (long)this.bufferSize) {
            var19 = true;
         } else {
            var19 = false;
         }

         if (!var19) {
            throw new AssertionError();
         }
      }
   }

   public override suspend fun collect(collector: FlowCollector<Any>): Nothing {
      return collect$suspendImpl(this, var1, var2);
   }

   protected open fun createSlot(): SharedFlowSlot {
      return new SharedFlowSlot();
   }

   protected open fun createSlotArray(size: Int): Array<SharedFlowSlot?> {
      return new SharedFlowSlot[var1];
   }

   public override suspend fun emit(value: Any) {
      return emit$suspendImpl(this, (T)var1, var2);
   }

   public override fun fuse(context: CoroutineContext, capacity: Int, onBufferOverflow: BufferOverflow): Flow<Any> {
      return SharedFlowKt.fuseSharedFlow(this, var1, var2, var3);
   }

   public override fun resetReplayCache() {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.updateBufferLocked(this.getBufferEndIndex(), this.minCollectorIndex, this.getBufferEndIndex(), this.getQueueEndIndex());
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public override fun tryEmit(value: Any): Boolean {
      var var5: Array<Continuation> = AbstractSharedFlowKt.EMPTY_RESUMES;
      synchronized (this){} // $VF: monitorenter 

      var var2: Int;
      var var15: Boolean;
      label37: {
         var var10000: java.lang.Throwable;
         label41: {
            try {
               var15 = this.tryEmitLocked((T)var1);
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label41;
            }

            var2 = 0;
            if (!var15) {
               var15 = false;
               var1 = var5;
               break label37;
            }

            try {
               var1 = this.findSlotsToResumeLocked(var5);
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label41;
            }

            var15 = true;
            break label37;
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit

      for (int var3 = var1.length; var2 < var3; var2++) {
         var var6: Continuation = var1[var2];
         if (var1[var2] != null) {
            var var16: Result.Companion = Result.Companion;
            var6.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }
      }

      return var15;
   }

   internal fun updateCollectorIndexLocked(oldIndex: Long): Array<Continuation<Unit>?> {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         var var3: Boolean;
         if (var1 >= this.minCollectorIndex) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      if (var1 > this.minCollectorIndex) {
         return AbstractSharedFlowKt.EMPTY_RESUMES;
      } else {
         var var12: Long = this.getHead();
         var1 = (long)this.bufferSize + var12;
         var var6: Long = (long)this.bufferSize + var12;
         if (this.bufferCapacity == 0) {
            var6 = var1;
            if (this.queueSize > 0) {
               var6 = var1 + 1L;
            }
         }

         var var16: AbstractSharedFlow = this;
         var1 = var6;
         if (AbstractSharedFlow.access$getNCollectors(var16) != 0) {
            var var37: Array<AbstractSharedFlowSlot> = AbstractSharedFlow.access$getSlots(var16);
            var1 = var6;
            if (var37 != null) {
               var var4: Int = var37.length;
               var var23: Int = 0;

               while (true) {
                  var1 = var6;
                  if (var23 >= var4) {
                     break;
                  }

                  var var17: AbstractSharedFlowSlot = var37[var23];
                  var1 = var6;
                  if (var17 != null) {
                     var var39: SharedFlowSlot = var17 as SharedFlowSlot;
                     var1 = var6;
                     if (var39.index >= 0L) {
                        var1 = var6;
                        if (var39.index < var6) {
                           var1 = var39.index;
                        }
                     }
                  }

                  var23++;
                  var6 = var1;
               }
            }
         }

         if (DebugKt.getASSERTIONS_ENABLED()) {
            var var24: Boolean;
            if (var1 >= this.minCollectorIndex) {
               var24 = true;
            } else {
               var24 = false;
            }

            if (!var24) {
               throw new AssertionError();
            }
         }

         if (var1 <= this.minCollectorIndex) {
            return AbstractSharedFlowKt.EMPTY_RESUMES;
         } else {
            var6 = this.getBufferEndIndex();
            var var26: Int;
            if (this.getNCollectors() > 0) {
               var26 = Math.min(this.queueSize, this.bufferCapacity - (int)(var6 - var1));
            } else {
               var26 = this.queueSize;
            }

            var var38: Array<Continuation> = AbstractSharedFlowKt.EMPTY_RESUMES;
            var var14: Long = (long)this.queueSize + var6;
            var var33: Long;
            if (var26 > 0) {
               var38 = new Continuation[var26];
               var var40: Array<Any> = this.buffer;
               var33 = var6;

               for (int var29 = 0; var6 < var14; var6++) {
                  var var18: SharedFlowImpl.Emitter = (SharedFlowImpl.Emitter)SharedFlowKt.access$getBufferAt(var40, var6);
                  if (var18 != SharedFlowKt.NO_VALUE) {
                     var18 = var18;
                     var var5: Int = var29 + 1;
                     var38[var29] = var18.cont;
                     SharedFlowKt.access$setBufferAt(var40, var6, SharedFlowKt.NO_VALUE);
                     SharedFlowKt.access$setBufferAt(var40, var33, var18.value);
                     var var10: Long = var33 + 1L;
                     var33 += 1L;
                     if (var5 >= var26) {
                        break;
                     }

                     var29 = var5;
                     var33 = var10;
                  }
               }

               var1 = var33;
               var33 = var1;
            } else {
               var33 = var1;
               var1 = var6;
            }

            var26 = (int)(var1 - var12);
            if (this.getNCollectors() == 0) {
               var6 = var1;
            } else {
               var6 = var33;
            }

            var12 = Math.max(this.replayIndex, var1 - (long)Math.min(this.replay, var26));
            var var35: Long = var12;
            var33 = var1;
            if (this.bufferCapacity == 0) {
               var35 = var12;
               var33 = var1;
               if (var12 < var14) {
                  var var41: Array<Any> = this.buffer;
                  var35 = var12;
                  var33 = var1;
                  if (SharedFlowKt.access$getBufferAt(var41, var12) == SharedFlowKt.NO_VALUE) {
                     var33 = var1 + 1L;
                     var35 = var12 + 1L;
                  }
               }
            }

            this.updateBufferLocked(var35, var6, var33, var14);
            this.cleanupTailLocked();
            var var28: Boolean;
            if (var38.length == 0) {
               var28 = true;
            } else {
               var28 = false;
            }

            var var42: Array<Continuation> = var38;
            if (true xor var28) {
               var42 = this.findSlotsToResumeLocked(var38);
            }

            return var42;
         }
      }
   }

   internal fun updateNewCollectorIndexLocked(): Long {
      var var1: Long = this.replayIndex;
      if (this.replayIndex < this.minCollectorIndex) {
         this.minCollectorIndex = this.replayIndex;
      }

      return this.replayIndex;
   }

   private class Emitter(flow: SharedFlowImpl<*>, index: Long, value: Any?, cont: Continuation<Unit>) : DisposableHandle {
      public final val cont: Continuation<Unit>
      public final val flow: SharedFlowImpl<*>
      public final var index: Long
         private set
      public final val value: Any?

      init {
         this.flow = var1;
         this.index = var2;
         this.value = var4;
         this.cont = var5;
      }

      public override fun dispose() {
         SharedFlowImpl.access$cancelEmitter(this.flow, this);
      }
   }
}
