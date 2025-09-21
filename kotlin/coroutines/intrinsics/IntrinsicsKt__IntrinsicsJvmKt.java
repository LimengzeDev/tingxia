package kotlin.coroutines.intrinsics

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.jvm.internal.BaseContinuationImpl
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.TypeIntrinsics

// $VF: Class flags could not be determined
internal class IntrinsicsKt__IntrinsicsJvmKt {
   open fun IntrinsicsKt__IntrinsicsJvmKt() {
   }

   @JvmStatic
   private inline fun <T> createCoroutineFromSuspendFunction(completion: Continuation<T>, crossinline block: (Continuation<T>) -> Any?): Continuation<Unit> {
      var var2: CoroutineContext = var0.getContext();
      if (var2 === EmptyCoroutineContext.INSTANCE) {
         var0 = new RestrictedContinuationImpl(var0, var1) {
            final Function1<Continuation<? super T>, Object> $block;
            private int label;

            {
               super(var1);
               this.$block = var2;
            }

            @Override
            protected Object invokeSuspend(Object var1) {
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("This coroutine had already completed".toString());
                  }

                  this.label = 2;
                  ResultKt.throwOnFailure(var1);
               } else {
                  this.label = 1;
                  ResultKt.throwOnFailure(var1);
                  var1 = this.$block.invoke(this);
               }

               return var1;
            }
         };
      } else {
         var0 = new ContinuationImpl(var0, var2, var1) {
            final Function1<Continuation<? super T>, Object> $block;
            private int label;

            {
               super(var1, var2);
               this.$block = var3;
            }

            @Override
            protected Object invokeSuspend(Object var1) {
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("This coroutine had already completed".toString());
                  }

                  this.label = 2;
                  ResultKt.throwOnFailure(var1);
               } else {
                  this.label = 1;
                  ResultKt.throwOnFailure(var1);
                  var1 = this.$block.invoke(this);
               }

               return var1;
            }
         };
      }

      return var0;
   }

   @JvmStatic
   public fun <T> ((Continuation<T>) -> Any?).createCoroutineUnintercepted(completion: Continuation<T>): Continuation<Unit> {
      var var2: Continuation = DebugProbesKt.probeCoroutineCreated(var1);
      var var3: Continuation;
      if (var0 is BaseContinuationImpl) {
         var3 = (var0 as BaseContinuationImpl).create(var2);
      } else {
         var var4: CoroutineContext = var2.getContext();
         if (var4 === EmptyCoroutineContext.INSTANCE) {
            var3 = new RestrictedContinuationImpl(var2, var0) {
               final Function1 $this_createCoroutineUnintercepted$inlined;
               private int label;

               {
                  super(var1);
                  this.$this_createCoroutineUnintercepted$inlined = var2;
               }

               @Override
               protected Object invokeSuspend(Object var1) {
                  if (this.label != 0) {
                     if (this.label != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                     }

                     this.label = 2;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     this.label = 1;
                     ResultKt.throwOnFailure(var1);
                     var1 = this;
                     var1 = (Continuation)(TypeIntrinsics.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 1) as Function1)
                        .invoke(var1);
                  }

                  return var1;
               }
            };
         } else {
            var3 = new ContinuationImpl(var2, var4, var0) {
               final Function1 $this_createCoroutineUnintercepted$inlined;
               private int label;

               {
                  super(var1, var2);
                  this.$this_createCoroutineUnintercepted$inlined = var3;
               }

               @Override
               protected Object invokeSuspend(Object var1) {
                  if (this.label != 0) {
                     if (this.label != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                     }

                     this.label = 2;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     this.label = 1;
                     ResultKt.throwOnFailure(var1);
                     var1 = this;
                     var1 = (Continuation)(TypeIntrinsics.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 1) as Function1)
                        .invoke(var1);
                  }

                  return var1;
               }
            };
         }
      }

      return var3;
   }

   @JvmStatic
   public fun <R, T> ((R, Continuation<T>) -> Any?).createCoroutineUnintercepted(receiver: R, completion: Continuation<T>): Continuation<Unit> {
      var2 = DebugProbesKt.probeCoroutineCreated(var2);
      var var4: Continuation;
      if (var0 is BaseContinuationImpl) {
         var4 = (var0 as BaseContinuationImpl).create(var1, var2);
      } else {
         var var3: CoroutineContext = var2.getContext();
         if (var3 === EmptyCoroutineContext.INSTANCE) {
            var4 = new RestrictedContinuationImpl(var2, var0, var1) {
               final Object $receiver$inlined;
               final Function2 $this_createCoroutineUnintercepted$inlined;
               private int label;

               {
                  super(var1);
                  this.$this_createCoroutineUnintercepted$inlined = var2;
                  this.$receiver$inlined = var3;
               }

               @Override
               protected Object invokeSuspend(Object var1) {
                  if (this.label != 0) {
                     if (this.label != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                     }

                     this.label = 2;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     this.label = 1;
                     ResultKt.throwOnFailure(var1);
                     var1 = this;
                     var1 = (Continuation)(TypeIntrinsics.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 2) as Function2)
                        .invoke(this.$receiver$inlined, var1);
                  }

                  return var1;
               }
            };
         } else {
            var4 = new ContinuationImpl(var2, var3, var0, var1) {
               final Object $receiver$inlined;
               final Function2 $this_createCoroutineUnintercepted$inlined;
               private int label;

               {
                  super(var1, var2);
                  this.$this_createCoroutineUnintercepted$inlined = var3;
                  this.$receiver$inlined = var4;
               }

               @Override
               protected Object invokeSuspend(Object var1) {
                  if (this.label != 0) {
                     if (this.label != 1) {
                        throw new IllegalStateException("This coroutine had already completed".toString());
                     }

                     this.label = 2;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     this.label = 1;
                     ResultKt.throwOnFailure(var1);
                     var1 = this;
                     var1 = (Continuation)(TypeIntrinsics.beforeCheckcastToFunctionOfArity(this.$this_createCoroutineUnintercepted$inlined, 2) as Function2)
                        .invoke(this.$receiver$inlined, var1);
                  }

                  return var1;
               }
            };
         }
      }

      return var4;
   }

   @JvmStatic
   public fun <T> Continuation<T>.intercepted(): Continuation<T> {
      var var1: ContinuationImpl;
      if (var0 is ContinuationImpl) {
         var1 = var0 as ContinuationImpl;
      } else {
         var1 = null;
      }

      var var2: Continuation = var0;
      if (var1 != null) {
         var2 = var1.intercepted();
         if (var2 == null) {
            var2 = var0;
         }
      }

      return var2;
   }

   @JvmStatic
   public inline fun <T> ((Continuation<T>) -> Any?).startCoroutineUninterceptedOrReturn(completion: Continuation<T>): Any? {
      return (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 1) as Function1).invoke(var1);
   }

   @JvmStatic
   public inline fun <R, T> ((R, Continuation<T>) -> Any?).startCoroutineUninterceptedOrReturn(receiver: R, completion: Continuation<T>): Any? {
      return (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 2) as Function2).invoke(var1, var2);
   }

   @JvmStatic
   internal inline fun <R, P, T> ((R, P, Continuation<T>) -> Any?).startCoroutineUninterceptedOrReturn(receiver: R, param: P, completion: Continuation<T>): Any? {
      return (TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 3) as Function3).invoke(var1, var2, var3);
   }
}
