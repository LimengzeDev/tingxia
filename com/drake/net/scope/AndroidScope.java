package com.drake.net.scope

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Lifecycle.Event
import com.drake.net.Net
import com.drake.net.utils.SuspendKt
import java.io.Closeable
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.CoroutineContext.Key
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExceptionsKt
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorKt

open class AndroidScope(lifecycleOwner: LifecycleOwner?, lifeEvent: Event, dispatcher: CoroutineDispatcher) : CoroutineScope, Closeable {
   protected final var catch: ((AndroidScope, Throwable) -> Unit)?
      internal set
   public open val coroutineContext: CoroutineContext
   public final val dispatcher: CoroutineDispatcher
   private final val exceptionHandler: CoroutineExceptionHandler
   protected final var finally: ((AndroidScope, Throwable?) -> Unit)?
      internal set
   public final val scopeGroup: CoroutineExceptionHandler

   open fun AndroidScope() {
      this(null, null, null, 7, null);
   }

   init {
      this.dispatcher = var3;
      SuspendKt.runMain((new Function0<Unit>(var1, var2, this) {
         final Lifecycle.Event $lifeEvent;
         final LifecycleOwner $lifecycleOwner;
         final AndroidScope this$0;

         {
            super(0);
            this.$lifecycleOwner = var1;
            this.$lifeEvent = var2;
            this.this$0 = var3;
         }

         public final void invoke() {
            if (this.$lifecycleOwner != null) {
               var var2: Lifecycle = this.$lifecycleOwner.getLifecycle();
               if (var2 != null) {
                  var2.addObserver(new LifecycleEventObserver(this.$lifeEvent, this.this$0) {
                     final Lifecycle.Event $lifeEvent;
                     final AndroidScope this$0;

                     {
                        this.$lifeEvent = var1;
                        this.this$0 = var2;
                     }

                     @Override
                     public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
                        if (this.$lifeEvent === var2) {
                           AndroidScope.cancel$default(this.this$0, null, 1, null);
                        }
                     }
                  });
               }
            }
         }
      }) as Function0<Unit>);
      var var4: CoroutineExceptionHandler = new CoroutineExceptionHandler(CoroutineExceptionHandler.Key, this) {
         final AndroidScope this$0;

         {
            super(var1 as Key);
            this.this$0 = var2;
         }

         public void handleException(CoroutineContext var1, java.lang.Throwable var2) {
            this.this$0.catch(var2);
         }
      };
      this.exceptionHandler = var4;
      this.scopeGroup = var4;
      this.coroutineContext = var3.plus(var4 as CoroutineContext).plus(SupervisorKt.SupervisorJob$default(null, 1, null) as CoroutineContext);
   }

   public open fun cancel(message: String, cause: Throwable?) {
      this.cancel(ExceptionsKt.CancellationException(var1, var2));
   }

   public open fun cancel(cause: CancellationException?) {
      var var2: Job = this.getCoroutineContext().get(Job.Key as Key) as Job;
      if (var2 != null) {
         var2.cancel(var1);
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Scope cannot be cancelled because it does not have a job: ");
         var3.append(this);
         throw new IllegalStateException(var3.toString().toString());
      }
   }

   public open fun catch(block: (AndroidScope, Throwable) -> Unit): AndroidScope {
      this.catch = var1;
      return this;
   }

   protected open fun catch(e: Throwable) {
      var var3: Unit;
      if (this.catch != null) {
         this.catch.invoke(this, var1);
         var3 = Unit.INSTANCE;
      } else {
         var3 = null;
      }

      if (var3 == null) {
         this.handleError(var1);
      }
   }

   public override fun close() {
      cancel$default(this, null, 1, null);
   }

   public open fun finally(block: (AndroidScope, Throwable?) -> Unit): AndroidScope {
      this.finally = var1;
      return this;
   }

   protected open fun finally(e: Throwable?) {
      if (this.finally != null) {
         this.finally.invoke(this, var1);
      }
   }

   public open fun handleError(e: Throwable) {
      Net.debug(var1);
   }

   public open fun launch(block: (CoroutineScope, Continuation<Unit>) -> Any?): AndroidScope {
      BuildersKt.launch$default(
            this, EmptyCoroutineContext.INSTANCE as CoroutineContext, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, null) {
               final Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
               private Object L$0;
               int label;

               {
                  super(2, var2);
                  this.$block = var1;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.$block, var2);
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
                     var1 = this.$block;
                     this.label = 1;
                     if (var1.invoke(var4, this) === var3) {
                        return var3;
                     }
                  }

                  return Unit.INSTANCE;
               }
            }) as Function2, 2, null
         )
         .invokeOnCompletion((new Function1<java.lang.Throwable, Unit>(this) {
            final AndroidScope this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(java.lang.Throwable var1) {
               this.this$0.finally(var1);
            }
         }) as Function1);
      return this;
   }
}
