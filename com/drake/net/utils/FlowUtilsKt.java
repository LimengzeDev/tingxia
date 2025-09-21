package com.drake.net.utils

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Lifecycle.Event
import com.drake.net.scope.AndroidScope
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.InlineMarker
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.ProduceKt
import kotlinx.coroutines.channels.ProducerScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.FlowKt

public fun EditText.debounce(timeoutMillis: Long): Flow<String> {
   return FlowKt.debounce(FlowKt.callbackFlow((new Function2<ProducerScope<? super java.lang.String>, Continuation<? super Unit>, Object>(var0, null) {
      final EditText $this_debounce;
      private Object L$0;
      int label;

      {
         super(2, var2);
         this.$this_debounce = var1;
      }

      public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
         var var3: Function2 = new <anonymous constructor>(this.$this_debounce, var2);
         var3.L$0 = var1;
         return var3 as Continuation<Unit>;
      }

      public final Object invoke(ProducerScope<? super java.lang.String> var1, Continuation<? super Unit> var2) {
         return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }

      public final Object invokeSuspend(Object var1) {
         var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         if (this.label != 0) {
            if (this.label != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.throwOnFailure(var1);
         } else {
            ResultKt.throwOnFailure(var1);
            var1 = this.L$0 as ProducerScope;
            var var4: TextWatcher = new TextWatcher(this.L$0 as ProducerScope<? super java.lang.String>) {
               final ProducerScope<java.lang.String> $$this$callbackFlow;

               {
                  this.$$this$callbackFlow = var1;
               }

               public void afterTextChanged(Editable var1) {
                  this.$$this$callbackFlow.trySend-JP2dKIU(var1.toString());
               }

               public void beforeTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
               }

               public void onTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
               }
            };
            this.$this_debounce.addTextChangedListener(var4);
            var var7: Function0 = (new Function0<Unit>(this.$this_debounce, var4) {
               final <unrepresentable> $textWatcher;
               final EditText $this_debounce;

               {
                  super(0);
                  this.$this_debounce = var1;
                  this.$textWatcher = var2;
               }

               public final void invoke() {
                  this.$this_debounce.removeTextChangedListener(this.$textWatcher);
               }
            }) as Function0;
            var var5: Continuation = this as Continuation;
            this.label = 1;
            if (ProduceKt.awaitClose(var1, var7, var5) === var3) {
               return var3;
            }
         }

         return Unit.INSTANCE;
      }
   }) as Function2), var1);
}

@JvmSynthetic
fun `debounce$default`(var0: EditText, var1: Long, var3: Int, var4: Any): Flow {
   if ((var3 and 1) != 0) {
      var1 = 800L;
   }

   return debounce(var0, var1);
}

public inline fun <T> Flow<T>.launchIn(
   owner: LifecycleOwner?,
   event: Event,
   dispatcher: CoroutineDispatcher,
   crossinline action: (CoroutineScope, T, Continuation<Unit>) -> Any?
): AndroidScope {
   return new AndroidScope(var1, var2, var3).launch((new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var4, null) {
      final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $action;
      final Flow<T> $this_launchIn;
      private Object L$0;
      int label;

      {
         super(2, var3);
         this.$this_launchIn = var1;
         this.$action = var2;
      }

      public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
         var var3: Function2 = new <anonymous constructor>(this.$this_launchIn, this.$action, var2);
         var3.L$0 = var1;
         return var3 as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
         return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }

      public final Object invokeSuspend(Object var1) {
         var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         if (this.label != 0) {
            if (this.label != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.throwOnFailure(var1);
         } else {
            ResultKt.throwOnFailure(var1);
            var var4: CoroutineScope = this.L$0 as CoroutineScope;
            var1 = this.$this_launchIn;
            var var7: FlowCollector = new FlowCollector<T>(this.$action, var4) {
               final CoroutineScope $$this$launch;
               final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $action;

               {
                  this.$action = var1;
                  this.$$this$launch = var2;
               }

               public Object emit(T var1, Continuation<? super Unit> var2) {
                  var1 = this.$action.invoke(this.$$this$launch, var1, var2);
                  return if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var1 else Unit.INSTANCE;
               }

               public Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  InlineMarker.mark(4);
                  new ContinuationImpl(this, var2) {
                     int label;
                     Object result;
                     final <unrepresentable> this$0;

                     {
                        super(var2);
                        this.this$0 = var1;
                     }

                     public final Object invokeSuspend(Object var1) {
                        this.result = var1;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, this as Continuation<? super Unit>);
                     }
                  };
                  InlineMarker.mark(5);
                  this.$action.invoke(this.$$this$launch, var1, var2);
                  return Unit.INSTANCE;
               }
            };
            var var5: Continuation = this as Continuation;
            this.label = 1;
            if (var1.collect(var7, var5) === var3) {
               return var3;
            }
         }

         return Unit.INSTANCE;
      }

      public final Object invokeSuspend$$forInline(Object var1) {
         var var2: CoroutineScope = this.L$0 as CoroutineScope;
         var1 = this.$this_launchIn;
         var var5: FlowCollector = new FlowCollector<T>(this.$action, var2) {
            final CoroutineScope $$this$launch;
            final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $action;

            {
               this.$action = var1;
               this.$$this$launch = var2;
            }

            public Object emit(T var1, Continuation<? super Unit> var2) {
               var1 = this.$action.invoke(this.$$this$launch, var1, var2);
               return if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var1 else Unit.INSTANCE;
            }

            public Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
               InlineMarker.mark(4);
               new ContinuationImpl(this, var2) {
                  int label;
                  Object result;
                  final <unrepresentable> this$0;

                  {
                     super(var2);
                     this.this$0 = var1;
                  }

                  public final Object invokeSuspend(Object var1) {
                     this.result = var1;
                     this.label |= Integer.MIN_VALUE;
                     return this.this$0.emit(null, this as Continuation<? super Unit>);
                  }
               };
               InlineMarker.mark(5);
               this.$action.invoke(this.$$this$launch, var1, var2);
               return Unit.INSTANCE;
            }
         };
         var var3: Continuation = this as Continuation;
         InlineMarker.mark(0);
         var1.collect(var5, var3);
         InlineMarker.mark(1);
         return Unit.INSTANCE;
      }
   }) as Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>);
}

@JvmSynthetic
fun `launchIn$default`(var0: Flow, var1: LifecycleOwner, var2: Lifecycle.Event, var3: CoroutineDispatcher, var4: Function3, var5: Int, var6: Any): AndroidScope {
   if ((var5 and 1) != 0) {
      var1 = null;
   }

   if ((var5 and 2) != 0) {
      var2 = Lifecycle.Event.ON_DESTROY;
   }

   if ((var5 and 4) != 0) {
      var3 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return new AndroidScope(var1, var2, var3).launch((new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var4, null) {
      final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $action;
      final Flow<T> $this_launchIn;
      private Object L$0;
      int label;

      {
         super(2, var3);
         this.$this_launchIn = var1;
         this.$action = var2;
      }

      public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
         var var3: Function2 = new <anonymous constructor>(this.$this_launchIn, this.$action, var2);
         var3.L$0 = var1;
         return var3 as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
         return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }

      public final Object invokeSuspend(Object var1) {
         var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         if (this.label != 0) {
            if (this.label != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.throwOnFailure(var1);
         } else {
            ResultKt.throwOnFailure(var1);
            var var4: CoroutineScope = this.L$0 as CoroutineScope;
            var1 = this.$this_launchIn;
            var var7: FlowCollector = new FlowCollector<T>(this.$action, var4) {
               final CoroutineScope $$this$launch;
               final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $action;

               {
                  this.$action = var1;
                  this.$$this$launch = var2;
               }

               public Object emit(T var1, Continuation<? super Unit> var2) {
                  var1 = this.$action.invoke(this.$$this$launch, var1, var2);
                  return if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var1 else Unit.INSTANCE;
               }

               public Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  InlineMarker.mark(4);
                  new ContinuationImpl(this, var2) {
                     int label;
                     Object result;
                     final <unrepresentable> this$0;

                     {
                        super(var2);
                        this.this$0 = var1;
                     }

                     public final Object invokeSuspend(Object var1) {
                        this.result = var1;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, this as Continuation<? super Unit>);
                     }
                  };
                  InlineMarker.mark(5);
                  this.$action.invoke(this.$$this$launch, var1, var2);
                  return Unit.INSTANCE;
               }
            };
            var var5: Continuation = this as Continuation;
            this.label = 1;
            if (var1.collect(var7, var5) === var3) {
               return var3;
            }
         }

         return Unit.INSTANCE;
      }

      public final Object invokeSuspend$$forInline(Object var1) {
         var var2: CoroutineScope = this.L$0 as CoroutineScope;
         var1 = this.$this_launchIn;
         var var5: FlowCollector = new FlowCollector<T>(this.$action, var2) {
            final CoroutineScope $$this$launch;
            final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $action;

            {
               this.$action = var1;
               this.$$this$launch = var2;
            }

            public Object emit(T var1, Continuation<? super Unit> var2) {
               var1 = this.$action.invoke(this.$$this$launch, var1, var2);
               return if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var1 else Unit.INSTANCE;
            }

            public Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
               InlineMarker.mark(4);
               new ContinuationImpl(this, var2) {
                  int label;
                  Object result;
                  final <unrepresentable> this$0;

                  {
                     super(var2);
                     this.this$0 = var1;
                  }

                  public final Object invokeSuspend(Object var1) {
                     this.result = var1;
                     this.label |= Integer.MIN_VALUE;
                     return this.this$0.emit(null, this as Continuation<? super Unit>);
                  }
               };
               InlineMarker.mark(5);
               this.$action.invoke(this.$$this$launch, var1, var2);
               return Unit.INSTANCE;
            }
         };
         var var3: Continuation = this as Continuation;
         InlineMarker.mark(0);
         var1.collect(var5, var3);
         InlineMarker.mark(1);
         return Unit.INSTANCE;
      }
   }) as Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>);
}

