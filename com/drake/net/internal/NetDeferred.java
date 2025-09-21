package com.drake.net.internal

import com.drake.net.exception.NetException
import com.drake.net.exception.URLParseException
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlinx.coroutines.ChildHandle
import kotlinx.coroutines.ChildJob
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.DisposableHandle
import kotlinx.coroutines.Job
import kotlinx.coroutines.selects.SelectClause0
import kotlinx.coroutines.selects.SelectClause1

internal class NetDeferred<M>(deferred: Deferred<Any>) : Deferred<M> {
   public open val children: Sequence<Job>
   private final val deferred: Deferred<Any>
   public open val isActive: Boolean
   public open val isCancelled: Boolean
   public open val isCompleted: Boolean
   public open val key: Key<*>
   public open val onAwait: SelectClause1<Any>
   public open val onJoin: SelectClause0

   init {
      this.deferred = var1;
   }

   public open fun attachChild(child: ChildJob): ChildHandle {
      return this.deferred.attachChild(var1);
   }

   public open suspend fun await(): Any {
      var var3: Any;
      label63: {
         if (var1 is <unrepresentable>) {
            var3 = var1 as <unrepresentable>;
            if (((var1 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               ((<unrepresentable>)var3).label += Integer.MIN_VALUE;
               break label63;
            }
         }

         var3 = new ContinuationImpl(this, var1) {
            Object L$0;
            int label;
            Object result;
            final NetDeferred<M> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.await(this as Continuation<? super M>);
            }
         };
      }

      var var4: Deferred = (Deferred)((<unrepresentable>)var3).result;
      var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      label56:
      if (((<unrepresentable>)var3).label != 0) {
         if (((<unrepresentable>)var3).label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var8 = ((<unrepresentable>)var3).L$0 as java.lang.String;

         try {
            ResultKt.throwOnFailure(var4);
         } catch (Exception var6) {
            var12 = var6;
            break label56;
         }

         return var4;
      } else {
         label78: {
            ResultKt.throwOnFailure(var4);
            var var10: Array<StackTraceElement> = new java.lang.Throwable().getStackTrace();
            var4 = ArraysKt.getOrNull(var10, 1) as StackTraceElement;
            if (var4 != null) {
               var var11: StringBuilder = new StringBuilder();
               var11.append(" ...(");
               var11.append(var4.getFileName());
               var11.append(':');
               var11.append(var4.getLineNumber());
               var11.append(')');
               var8 = var11.toString();
            } else {
               var8 = null;
            }

            try {
               var4 = this.deferred;
               ((<unrepresentable>)var3).L$0 = var8;
               ((<unrepresentable>)var3).label = 1;
               var3 = var4.await((Continuation)var3);
            } catch (Exception var7) {
               var12 = var7;
               break label78;
            }

            if (var3 === var5) {
               return var5;
            }

            return var3;
         }
      }

      if (var8 != null && var12 is NetException) {
         (var12 as NetException).setOccurred(var8);
      } else if (var8 != null && var12 is URLParseException) {
         (var12 as URLParseException).setOccurred(var8);
      }

      throw var12;
   }

   public open fun cancel(cause: CancellationException?) {
      this.deferred.cancel(var1);
   }

   public open fun <R> fold(initial: R, operation: (R, Element) -> R): R {
      return (R)this.deferred.fold(var1, var2);
   }

   public open operator fun <E : Element> get(key: Key<E>): E? {
      return (E)this.deferred.get(var1);
   }

   public open fun getCancellationException(): CancellationException {
      return this.deferred.getCancellationException();
   }

   public open fun getCompleted(): Any {
      return (M)this.deferred.getCompleted();
   }

   public open fun getCompletionExceptionOrNull(): Throwable? {
      return this.deferred.getCompletionExceptionOrNull();
   }

   public open fun invokeOnCompletion(handler: (Throwable?) -> Unit): DisposableHandle {
      return this.deferred.invokeOnCompletion(var1);
   }

   public open fun invokeOnCompletion(onCancelling: Boolean, invokeImmediately: Boolean, handler: (Throwable?) -> Unit): DisposableHandle {
      return this.deferred.invokeOnCompletion(var1, var2, var3);
   }

   public open suspend fun join() {
      return this.deferred.join(var1);
   }

   public open fun minusKey(key: Key<*>): CoroutineContext {
      return this.deferred.minusKey(var1);
   }

   public open operator fun plus(context: CoroutineContext): CoroutineContext {
      return this.deferred.plus(var1);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
   public open operator fun plus(other: Job): Job {
      return this.deferred.plus(var1);
   }

   public open fun start(): Boolean {
      return this.deferred.start();
   }
}
