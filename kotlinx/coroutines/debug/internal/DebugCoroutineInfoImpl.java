package kotlinx.coroutines.debug.internal

import java.lang.ref.WeakReference
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.jvm.functions.Function2

internal class DebugCoroutineInfoImpl internal constructor(context: CoroutineContext?, creationStackBottom: StackTraceFrame?, sequenceNumber: Long) {
   private final val _context: WeakReference<CoroutineContext?>
   public final var _lastObservedFrame: WeakReference<CoroutineStackFrame>?
      private set
   public final var _state: String
      private set
   public final val context: CoroutineContext?
      public final get() {
         return this._context.get();
      }

   internal final val creationStackBottom: StackTraceFrame?
   public final val creationStackTrace: List<StackTraceElement>
      public final get() {
         return this.creationStackTrace();
      }

   internal final var lastObservedFrame: CoroutineStackFrame?
      internal final get() {
         var var2: CoroutineStackFrame;
         if (this._lastObservedFrame != null) {
            var2 = this._lastObservedFrame.get();
         } else {
            var2 = null;
         }

         return var2;
      }

      internal final set(value) {
         var var2: WeakReference;
         if (var1 != null) {
            var2 = new WeakReference<>(var1);
         } else {
            var2 = null;
         }

         this._lastObservedFrame = var2;
      }

   public final var lastObservedThread: Thread?
      private set
   public final val sequenceNumber: Long
   internal final val state: String
      internal final get() {
         return this._state;
      }

   private final var unmatchedResume: Int

   init {
      this.creationStackBottom = var2;
      this.sequenceNumber = var3;
      this._context = new WeakReference<>(var1);
      this._state = "CREATED";
   }

   private fun creationStackTrace(): List<StackTraceElement> {
      return if (this.creationStackBottom == null)
         CollectionsKt.emptyList()
         else
         SequencesKt.toList(
            SequencesKt.sequence(
               (new Function2<SequenceScope<? super StackTraceElement>, Continuation<? super Unit>, Object>(this, this.creationStackBottom, null) {
                  final StackTraceFrame $bottom;
                  private Object L$0;
                  int label;
                  final DebugCoroutineInfoImpl this$0;

                  {
                     super(2, var3);
                     this.this$0 = var1;
                     this.$bottom = var2;
                  }

                  @Override
                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     var var3: Function2 = new <anonymous constructor>(this.this$0, this.$bottom, var2);
                     var3.L$0 = var1;
                     return var3 as Continuation<Unit>;
                  }

                  public final Object invoke(SequenceScope<? super StackTraceElement> var1, Continuation<? super Unit> var2) {
                     return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }

                  @Override
                  public final Object invokeSuspend(Object var1) {
                     var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label != 0) {
                        if (this.label != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var var5: SequenceScope = this.L$0 as SequenceScope;
                        var1 = this.this$0;
                        var var4: CoroutineStackFrame = this.$bottom.getCallerFrame();
                        var var6: Continuation = this;
                        this.label = 1;
                        if (DebugCoroutineInfoImpl.access$yieldFrames(var1, var5, var4, var6) === var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }) as Function2<? super SequenceScope<? super StackTraceElement>, ? super Continuation<? super Unit>, ? extends Object>
            )
         );
   }

   private tailrec suspend fun SequenceScope<StackTraceElement>.yieldFrames(frame: CoroutineStackFrame?) {
      label33: {
         if (var3 is <unrepresentable>) {
            var var5: <unrepresentable> = var3 as <unrepresentable>;
            if ((var3.label and Integer.MIN_VALUE) != 0) {
               var5.label += Integer.MIN_VALUE;
               var3 = var5;
               break label33;
            }
         }

         var3 = new ContinuationImpl(this, var3) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;
            final DebugCoroutineInfoImpl this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return DebugCoroutineInfoImpl.access$yieldFrames(this.this$0, null, null, this);
            }
         };
      }

      var var6: CoroutineStackFrame = (CoroutineStackFrame)var3.result;
      var var10: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var13: DebugCoroutineInfoImpl;
      var var18: SequenceScope;
      if (var3.label != 0) {
         if (var3.label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var var17: CoroutineStackFrame = var3.L$2 as CoroutineStackFrame;
         var var14: SequenceScope = var3.L$1 as SequenceScope;
         var var12: DebugCoroutineInfoImpl = var3.L$0 as DebugCoroutineInfoImpl;
         ResultKt.throwOnFailure(var6);
         var2 = var17.getCallerFrame();
         if (var2 == null) {
            return Unit.INSTANCE;
         }

         var3 = var3;
         var13 = var12;
         var18 = var14;
         if (var2 == null) {
            return Unit.INSTANCE;
         }
      } else {
         ResultKt.throwOnFailure(var6);
         var18 = var1;
         var13 = this;
         if (var2 == null) {
            return Unit.INSTANCE;
         }
      }

      do {
         var var11: StackTraceElement = var2.getStackTraceElement();
         var var9: Any = var3;
         var var8: DebugCoroutineInfoImpl = var13;
         var var22: SequenceScope = var18;
         var6 = var2;
         if (var11 != null) {
            var3.L$0 = var13;
            var3.L$1 = var18;
            var3.L$2 = var2;
            var3.label = 1;
            if (var18.yield(var11, var3) === var10) {
               return var10;
            }

            var6 = var2;
            var22 = var18;
            var8 = var13;
            var9 = var3;
         }

         var2 = var6.getCallerFrame();
         if (var2 == null) {
            return Unit.INSTANCE;
         }

         var3 = var9;
         var13 = var8;
         var18 = var22;
      } while (var2 != null);

      return Unit.INSTANCE;
   }

   internal fun lastObservedStackTrace(): List<StackTraceElement> {
      var var1: CoroutineStackFrame = this.getLastObservedFrame$kotlinx_coroutines_core();
      if (var1 == null) {
         return CollectionsKt.emptyList();
      } else {
         var var2: ArrayList;
         for (var2 = new ArrayList(); var1 != null; var1 = var1.getCallerFrame()) {
            var var3: StackTraceElement = var1.getStackTraceElement();
            if (var3 != null) {
               var2.add(var3);
            }
         }

         return var2;
      }
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DebugCoroutineInfo(state=");
      var1.append(this.getState$kotlinx_coroutines_core());
      var1.append(",context=");
      var1.append(this.getContext());
      var1.append(')');
      return var1.toString();
   }

   internal fun updateState(state: String, frame: Continuation<*>, shouldBeMatched: Boolean) {
      synchronized (this){} // $VF: monitorenter 

      label99: {
         var var10000: java.lang.Throwable;
         label103: {
            label97: {
               label96: {
                  try {
                     if (!(this._state == "RUNNING") || !(var1 == "RUNNING")) {
                        break label96;
                     }
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label103;
                  }

                  if (var3) {
                     try {
                        this.unmatchedResume++;
                        break label97;
                     } catch (java.lang.Throwable var12) {
                        var10000 = var12;
                        break label103;
                     }
                  }
               }

               try {
                  if (this.unmatchedResume > 0 && var1 == "SUSPENDED") {
                     this.unmatchedResume--;
                     break label99;
                  }
               } catch (java.lang.Throwable var11) {
                  var10000 = var11;
                  break label103;
               }
            }

            label80: {
               var var4: CoroutineStackFrame;
               try {
                  if (!(this._state == var1) || !(var1 == "SUSPENDED")) {
                     break label80;
                  }

                  var4 = this.getLastObservedFrame$kotlinx_coroutines_core();
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label103;
               }

               if (var4 != null) {
                  // $VF: monitorexit
                  return;
               }
            }

            try {
               this._state = var1;
               var3 = var2 is CoroutineStackFrame;
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label103;
            }

            var var96: CoroutineStackFrame;
            if (var3) {
               try {
                  var96 = var2 as CoroutineStackFrame;
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label103;
               }
            } else {
               var96 = null;
            }

            try {
               this.setLastObservedFrame$kotlinx_coroutines_core(var96);
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label103;
            }

            var var97: Thread = null;

            try {
               if (var1 == "RUNNING") {
                  var97 = Thread.currentThread();
               }
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label103;
            }

            try {
               this.lastObservedThread = var97;
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label103;
            }

            // $VF: monitorexit
            return;
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }
}
