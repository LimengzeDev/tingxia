package kotlinx.coroutines.flow

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.CoroutineContext
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.internal.AbstractSharedFlow
import kotlinx.coroutines.flow.internal.FusibleFlow
import kotlinx.coroutines.flow.internal.NullSurrogateKt
import kotlinx.coroutines.internal.Symbol

private class StateFlowImpl<T>(initialState: Any) : AbstractSharedFlow<StateFlowSlot>, MutableStateFlow<T>, CancellableFlow<T>, FusibleFlow<T> {
   @JvmStatic
   private AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state");
   @Volatile
   @Volatile
   private Object _state;

   private final val _state: AtomicRef<Any>
   public open val replayCache: List<Any>
      public open get() {
         return CollectionsKt.listOf(this.getValue());
      }

   private final var sequence: Int
   public open var value: Any
      public open get() {
         var var3: Symbol = NullSurrogateKt.NULL;
         var var2: Any = _state$FU.get(this);
         var var1: Any = var2;
         if (var2 === var3) {
            var1 = null;
         }

         return (T)var1;
      }

      public open set(value) {
         var var2: Any = var1;
         if (var1 == null) {
            var2 = NullSurrogateKt.NULL;
         }

         this.updateState(null, var2);
      }


   init {
      this._state = var1;
   }

   private fun updateState(expectedState: Any?, newState: Any): Boolean {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label109: {
         var var7: Any;
         var var8: AtomicReferenceFieldUpdater;
         try {
            var8 = _state$FU;
            var7 = _state$FU.get(this);
         } catch (java.lang.Throwable var17) {
            var10000 = var17;
            break label109;
         }

         if (var1 != null) {
            var var6: Boolean;
            try {
               var6 = var7 == var1;
            } catch (java.lang.Throwable var16) {
               var10000 = var16;
               break label109;
            }

            if (!var6) {
               // $VF: monitorexit
               return false;
            }
         }

         var var108: Boolean;
         try {
            var108 = var7 == var2;
         } catch (java.lang.Throwable var15) {
            var10000 = var15;
            break label109;
         }

         if (var108) {
            // $VF: monitorexit
            return true;
         }

         var var3: Int;
         try {
            var8.set(this, var2);
            var3 = this.sequence;
         } catch (java.lang.Throwable var14) {
            var10000 = var14;
            break label109;
         }

         label89:
         if ((var3 and 1) == 0) {
            var3++;

            try {
               this.sequence = var3;
               var1 = this.getSlots();
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label89;
            }

            // $VF: monitorexit

            while (true) {
               var var100: Array<StateFlowSlot> = var1 as StateFlowSlot[];
               if (var1 as StateFlowSlot[] != null) {
                  var var5: Int = var100.length;

                  for (int var4 = 0; var4 < var5; var4++) {
                     var2 = var100[var4];
                     if (var100[var4] != null) {
                        var2.makePending();
                     }
                  }
               }

               synchronized (this){} // $VF: monitorenter 

               label74: {
                  var var107: Int;
                  try {
                     var107 = this.sequence;
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label74;
                  }

                  if (var107 == var3) {
                     label67:
                     try {
                        this.sequence = var3 + 1;
                        break;
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break label67;
                     }
                  } else {
                     label70: {
                        try {
                           var1 = this.getSlots();
                        } catch (java.lang.Throwable var10) {
                           var10000 = var10;
                           break label70;
                        }

                        // $VF: monitorexit
                        var3 = var107;
                        continue;
                     }
                  }
               }

               // $VF: monitorexit
               throw var10000;
            }

            // $VF: monitorexit
            return true;
         } else {
            label88: {
               try {
                  this.sequence = var3 + 2;
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label88;
               }

               // $VF: monitorexit
               return true;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   public override suspend fun collect(collector: FlowCollector<Any>): Nothing {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof kotlinx/coroutines/flow/StateFlowImpl$collect$1
      // 004: ifeq 028
      // 007: aload 2
      // 008: checkcast kotlinx/coroutines/flow/StateFlowImpl$collect$1
      // 00b: astore 4
      // 00d: aload 4
      // 00f: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.label I
      // 012: ldc -2147483648
      // 014: iand
      // 015: ifeq 028
      // 018: aload 4
      // 01a: aload 4
      // 01c: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.label I
      // 01f: ldc -2147483648
      // 021: iadd
      // 022: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.label I
      // 025: goto 033
      // 028: new kotlinx/coroutines/flow/StateFlowImpl$collect$1
      // 02b: dup
      // 02c: aload 0
      // 02d: aload 2
      // 02e: invokespecial kotlinx/coroutines/flow/StateFlowImpl$collect$1.<init> (Lkotlinx/coroutines/flow/StateFlowImpl;Lkotlin/coroutines/Continuation;)V
      // 031: astore 4
      // 033: aload 4
      // 035: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.result Ljava/lang/Object;
      // 038: astore 12
      // 03a: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03d: astore 17
      // 03f: aload 4
      // 041: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.label I
      // 044: istore 3
      // 045: iload 3
      // 046: ifeq 119
      // 049: iload 3
      // 04a: bipush 1
      // 04b: if_icmpeq 0e8
      // 04e: iload 3
      // 04f: bipush 2
      // 050: if_icmpeq 0a3
      // 053: iload 3
      // 054: bipush 3
      // 055: if_icmpne 099
      // 058: aload 4
      // 05a: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$4 Ljava/lang/Object;
      // 05d: astore 9
      // 05f: aload 4
      // 061: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$3 Ljava/lang/Object;
      // 064: checkcast kotlinx/coroutines/Job
      // 067: astore 8
      // 069: aload 4
      // 06b: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$2 Ljava/lang/Object;
      // 06e: checkcast kotlinx/coroutines/flow/StateFlowSlot
      // 071: astore 5
      // 073: aload 4
      // 075: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$1 Ljava/lang/Object;
      // 078: checkcast kotlinx/coroutines/flow/FlowCollector
      // 07b: astore 7
      // 07d: aload 4
      // 07f: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$0 Ljava/lang/Object;
      // 082: checkcast kotlinx/coroutines/flow/StateFlowImpl
      // 085: astore 6
      // 087: aload 5
      // 089: astore 2
      // 08a: aload 6
      // 08c: astore 1
      // 08d: aload 12
      // 08f: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 092: aload 4
      // 094: astore 12
      // 096: goto 18b
      // 099: new java/lang/IllegalStateException
      // 09c: dup
      // 09d: ldc "call to 'resume' before 'invoke' with coroutine"
      // 09f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0a2: athrow
      // 0a3: aload 4
      // 0a5: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$4 Ljava/lang/Object;
      // 0a8: astore 11
      // 0aa: aload 4
      // 0ac: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$3 Ljava/lang/Object;
      // 0af: checkcast kotlinx/coroutines/Job
      // 0b2: astore 14
      // 0b4: aload 4
      // 0b6: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$2 Ljava/lang/Object;
      // 0b9: checkcast kotlinx/coroutines/flow/StateFlowSlot
      // 0bc: astore 5
      // 0be: aload 4
      // 0c0: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$1 Ljava/lang/Object;
      // 0c3: checkcast kotlinx/coroutines/flow/FlowCollector
      // 0c6: astore 16
      // 0c8: aload 4
      // 0ca: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$0 Ljava/lang/Object;
      // 0cd: checkcast kotlinx/coroutines/flow/StateFlowImpl
      // 0d0: astore 10
      // 0d2: aload 5
      // 0d4: astore 2
      // 0d5: aload 10
      // 0d7: astore 1
      // 0d8: aload 12
      // 0da: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0dd: aload 4
      // 0df: astore 13
      // 0e1: aload 5
      // 0e3: astore 4
      // 0e5: goto 26e
      // 0e8: aload 4
      // 0ea: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$2 Ljava/lang/Object;
      // 0ed: checkcast kotlinx/coroutines/flow/StateFlowSlot
      // 0f0: astore 5
      // 0f2: aload 4
      // 0f4: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$1 Ljava/lang/Object;
      // 0f7: checkcast kotlinx/coroutines/flow/FlowCollector
      // 0fa: astore 7
      // 0fc: aload 4
      // 0fe: getfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$0 Ljava/lang/Object;
      // 101: checkcast kotlinx/coroutines/flow/StateFlowImpl
      // 104: astore 6
      // 106: aload 5
      // 108: astore 2
      // 109: aload 6
      // 10b: astore 1
      // 10c: aload 12
      // 10e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 111: goto 167
      // 114: astore 4
      // 116: goto 316
      // 119: aload 12
      // 11b: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 11e: aload 0
      // 11f: invokevirtual kotlinx/coroutines/flow/StateFlowImpl.allocateSlot ()Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;
      // 122: checkcast kotlinx/coroutines/flow/StateFlowSlot
      // 125: astore 2
      // 126: aload 1
      // 127: instanceof kotlinx/coroutines/flow/SubscribedFlowCollector
      // 12a: ifeq 15e
      // 12d: aload 1
      // 12e: checkcast kotlinx/coroutines/flow/SubscribedFlowCollector
      // 131: astore 5
      // 133: aload 4
      // 135: aload 0
      // 136: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$0 Ljava/lang/Object;
      // 139: aload 4
      // 13b: aload 1
      // 13c: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$1 Ljava/lang/Object;
      // 13f: aload 4
      // 141: aload 2
      // 142: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$2 Ljava/lang/Object;
      // 145: aload 4
      // 147: bipush 1
      // 148: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.label I
      // 14b: aload 5
      // 14d: aload 4
      // 14f: invokevirtual kotlinx/coroutines/flow/SubscribedFlowCollector.onSubscription (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 152: astore 5
      // 154: aload 5
      // 156: aload 17
      // 158: if_acmpne 15e
      // 15b: aload 17
      // 15d: areturn
      // 15e: aload 0
      // 15f: astore 6
      // 161: aload 1
      // 162: astore 7
      // 164: aload 2
      // 165: astore 5
      // 167: aload 5
      // 169: astore 2
      // 16a: aload 6
      // 16c: astore 1
      // 16d: aload 4
      // 16f: invokeinterface kotlin/coroutines/Continuation.getContext ()Lkotlin/coroutines/CoroutineContext; 1
      // 174: getstatic kotlinx/coroutines/Job.Key Lkotlinx/coroutines/Job$Key;
      // 177: checkcast kotlin/coroutines/CoroutineContext$Key
      // 17a: invokeinterface kotlin/coroutines/CoroutineContext.get (Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element; 2
      // 17f: checkcast kotlinx/coroutines/Job
      // 182: astore 8
      // 184: aconst_null
      // 185: astore 9
      // 187: aload 4
      // 189: astore 12
      // 18b: aload 5
      // 18d: astore 2
      // 18e: aload 6
      // 190: astore 1
      // 191: getstatic kotlinx/coroutines/flow/StateFlowImpl._state$FU Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
      // 194: aload 6
      // 196: invokevirtual java/util/concurrent/atomic/AtomicReferenceFieldUpdater.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 199: astore 15
      // 19b: aload 8
      // 19d: ifnull 1ab
      // 1a0: aload 5
      // 1a2: astore 2
      // 1a3: aload 6
      // 1a5: astore 1
      // 1a6: aload 8
      // 1a8: invokestatic kotlinx/coroutines/JobKt.ensureActive (Lkotlinx/coroutines/Job;)V
      // 1ab: aload 9
      // 1ad: ifnull 1d8
      // 1b0: aload 5
      // 1b2: astore 2
      // 1b3: aload 6
      // 1b5: astore 1
      // 1b6: aload 12
      // 1b8: astore 13
      // 1ba: aload 8
      // 1bc: astore 14
      // 1be: aload 5
      // 1c0: astore 4
      // 1c2: aload 7
      // 1c4: astore 16
      // 1c6: aload 6
      // 1c8: astore 10
      // 1ca: aload 9
      // 1cc: astore 11
      // 1ce: aload 9
      // 1d0: aload 15
      // 1d2: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1d5: ifne 26e
      // 1d8: aload 5
      // 1da: astore 2
      // 1db: aload 6
      // 1dd: astore 1
      // 1de: aload 15
      // 1e0: getstatic kotlinx/coroutines/flow/internal/NullSurrogateKt.NULL Lkotlinx/coroutines/internal/Symbol;
      // 1e3: if_acmpne 1ec
      // 1e6: aconst_null
      // 1e7: astore 4
      // 1e9: goto 1f0
      // 1ec: aload 15
      // 1ee: astore 4
      // 1f0: aload 5
      // 1f2: astore 2
      // 1f3: aload 6
      // 1f5: astore 1
      // 1f6: aload 12
      // 1f8: aload 6
      // 1fa: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$0 Ljava/lang/Object;
      // 1fd: aload 5
      // 1ff: astore 2
      // 200: aload 6
      // 202: astore 1
      // 203: aload 12
      // 205: aload 7
      // 207: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$1 Ljava/lang/Object;
      // 20a: aload 5
      // 20c: astore 2
      // 20d: aload 6
      // 20f: astore 1
      // 210: aload 12
      // 212: aload 5
      // 214: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$2 Ljava/lang/Object;
      // 217: aload 5
      // 219: astore 2
      // 21a: aload 6
      // 21c: astore 1
      // 21d: aload 12
      // 21f: aload 8
      // 221: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$3 Ljava/lang/Object;
      // 224: aload 5
      // 226: astore 2
      // 227: aload 6
      // 229: astore 1
      // 22a: aload 12
      // 22c: aload 15
      // 22e: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$4 Ljava/lang/Object;
      // 231: aload 5
      // 233: astore 2
      // 234: aload 6
      // 236: astore 1
      // 237: aload 12
      // 239: bipush 2
      // 23a: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.label I
      // 23d: aload 5
      // 23f: astore 2
      // 240: aload 6
      // 242: astore 1
      // 243: aload 7
      // 245: aload 4
      // 247: aload 12
      // 249: invokeinterface kotlinx/coroutines/flow/FlowCollector.emit (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 24e: aload 17
      // 250: if_acmpne 256
      // 253: aload 17
      // 255: areturn
      // 256: aload 15
      // 258: astore 11
      // 25a: aload 6
      // 25c: astore 10
      // 25e: aload 7
      // 260: astore 16
      // 262: aload 5
      // 264: astore 4
      // 266: aload 8
      // 268: astore 14
      // 26a: aload 12
      // 26c: astore 13
      // 26e: aload 4
      // 270: astore 2
      // 271: aload 10
      // 273: astore 1
      // 274: aload 13
      // 276: astore 12
      // 278: aload 14
      // 27a: astore 8
      // 27c: aload 4
      // 27e: astore 5
      // 280: aload 16
      // 282: astore 7
      // 284: aload 10
      // 286: astore 6
      // 288: aload 11
      // 28a: astore 9
      // 28c: aload 4
      // 28e: invokevirtual kotlinx/coroutines/flow/StateFlowSlot.takePending ()Z
      // 291: ifne 18b
      // 294: aload 4
      // 296: astore 2
      // 297: aload 10
      // 299: astore 1
      // 29a: aload 13
      // 29c: aload 10
      // 29e: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$0 Ljava/lang/Object;
      // 2a1: aload 4
      // 2a3: astore 2
      // 2a4: aload 10
      // 2a6: astore 1
      // 2a7: aload 13
      // 2a9: aload 16
      // 2ab: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$1 Ljava/lang/Object;
      // 2ae: aload 4
      // 2b0: astore 2
      // 2b1: aload 10
      // 2b3: astore 1
      // 2b4: aload 13
      // 2b6: aload 4
      // 2b8: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$2 Ljava/lang/Object;
      // 2bb: aload 4
      // 2bd: astore 2
      // 2be: aload 10
      // 2c0: astore 1
      // 2c1: aload 13
      // 2c3: aload 14
      // 2c5: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$3 Ljava/lang/Object;
      // 2c8: aload 4
      // 2ca: astore 2
      // 2cb: aload 10
      // 2cd: astore 1
      // 2ce: aload 13
      // 2d0: aload 11
      // 2d2: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.L$4 Ljava/lang/Object;
      // 2d5: aload 4
      // 2d7: astore 2
      // 2d8: aload 10
      // 2da: astore 1
      // 2db: aload 13
      // 2dd: bipush 3
      // 2de: putfield kotlinx/coroutines/flow/StateFlowImpl$collect$1.label I
      // 2e1: aload 4
      // 2e3: astore 2
      // 2e4: aload 10
      // 2e6: astore 1
      // 2e7: aload 4
      // 2e9: aload 13
      // 2eb: invokevirtual kotlinx/coroutines/flow/StateFlowSlot.awaitPending (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 2ee: astore 15
      // 2f0: aload 13
      // 2f2: astore 12
      // 2f4: aload 14
      // 2f6: astore 8
      // 2f8: aload 4
      // 2fa: astore 5
      // 2fc: aload 16
      // 2fe: astore 7
      // 300: aload 10
      // 302: astore 6
      // 304: aload 11
      // 306: astore 9
      // 308: aload 15
      // 30a: aload 17
      // 30c: if_acmpne 18b
      // 30f: aload 17
      // 311: areturn
      // 312: astore 4
      // 314: aload 0
      // 315: astore 1
      // 316: aload 1
      // 317: aload 2
      // 318: checkcast kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot
      // 31b: invokevirtual kotlinx/coroutines/flow/StateFlowImpl.freeSlot (Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;)V
      // 31e: aload 4
      // 320: athrow
   }

   public override fun compareAndSet(expect: Any, update: Any): Boolean {
      var var3: Any = var1;
      if (var1 == null) {
         var3 = NullSurrogateKt.NULL;
      }

      var1 = var2;
      if (var2 == null) {
         var1 = NullSurrogateKt.NULL;
      }

      return this.updateState(var3, var1);
   }

   protected open fun createSlot(): StateFlowSlot {
      return new StateFlowSlot();
   }

   protected open fun createSlotArray(size: Int): Array<StateFlowSlot?> {
      return new StateFlowSlot[var1];
   }

   public override suspend fun emit(value: Any) {
      this.setValue((T)var1);
      return Unit.INSTANCE;
   }

   public override fun fuse(context: CoroutineContext, capacity: Int, onBufferOverflow: BufferOverflow): Flow<Any> {
      return StateFlowKt.fuseStateFlow(this, var1, var2, var3);
   }

   public override fun resetReplayCache() {
      throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
   }

   public override fun tryEmit(value: Any): Boolean {
      this.setValue((T)var1);
      return true;
   }
}
