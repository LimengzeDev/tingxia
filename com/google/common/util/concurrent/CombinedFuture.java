package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class CombinedFuture<V> extends AggregateFuture<Object, V> {
   @CheckForNull
   private CombinedFuture<V>.CombinedFutureInterruptibleTask<?> task;

   CombinedFuture(ImmutableCollection<? extends ListenableFuture<?>> var1, boolean var2, Executor var3, AsyncCallable<V> var4) {
      super(var1, var2, false);
      this.task = new CombinedFuture.AsyncCallableInterruptibleTask(this, var4, var3);
      this.init();
   }

   CombinedFuture(ImmutableCollection<? extends ListenableFuture<?>> var1, boolean var2, Executor var3, Callable<V> var4) {
      super(var1, var2, false);
      this.task = new CombinedFuture.CallableInterruptibleTask(this, var4, var3);
      this.init();
   }

   @Override
   void collectOneValue(int var1, @CheckForNull Object var2) {
   }

   @Override
   void handleAllCompleted() {
      CombinedFuture.CombinedFutureInterruptibleTask var1 = this.task;
      if (var1 != null) {
         var1.execute();
      }
   }

   @Override
   protected void interruptTask() {
      CombinedFuture.CombinedFutureInterruptibleTask var1 = this.task;
      if (var1 != null) {
         var1.interruptTask();
      }
   }

   @Override
   void releaseResources(AggregateFuture.ReleaseResourcesReason var1) {
      super.releaseResources(var1);
      if (var1 == AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE) {
         this.task = null;
      }
   }

   private final class AsyncCallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<ListenableFuture<V>> {
      private final AsyncCallable<V> callable;
      final CombinedFuture this$0;

      AsyncCallableInterruptibleTask(AsyncCallable<V> var1, Executor var2, Executor var3) {
         super(var1, var3);
         this.this$0 = var1;
         this.callable = Preconditions.checkNotNull(var2);
      }

      ListenableFuture<V> runInterruptibly() throws Exception {
         return Preconditions.checkNotNull(
            this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable
         );
      }

      void setValue(ListenableFuture<V> var1) {
         this.this$0.setFuture(var1);
      }

      @Override
      String toPendingString() {
         return this.callable.toString();
      }
   }

   private final class CallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<V> {
      private final Callable<V> callable;
      final CombinedFuture this$0;

      CallableInterruptibleTask(Callable<V> var1, Executor var2, Executor var3) {
         super(var1, var3);
         this.this$0 = var1;
         this.callable = Preconditions.checkNotNull(var2);
      }

      @ParametricNullness
      @Override
      V runInterruptibly() throws Exception {
         return this.callable.call();
      }

      @Override
      void setValue(@ParametricNullness V var1) {
         this.this$0.set(var1);
      }

      @Override
      String toPendingString() {
         return this.callable.toString();
      }
   }

   private abstract class CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {
      private final Executor listenerExecutor;
      final CombinedFuture this$0;

      CombinedFutureInterruptibleTask(CombinedFuture var1, Executor var2) {
         this.this$0 = var1;
         this.listenerExecutor = Preconditions.checkNotNull(var2);
      }

      @Override
      final void afterRanInterruptiblyFailure(Throwable var1) {
         this.this$0.task = null;
         if (var1 instanceof ExecutionException) {
            this.this$0.setException(((ExecutionException)var1).getCause());
         } else if (var1 instanceof CancellationException) {
            this.this$0.cancel(false);
         } else {
            this.this$0.setException(var1);
         }
      }

      @Override
      final void afterRanInterruptiblySuccess(@ParametricNullness T var1) {
         this.this$0.task = null;
         this.setValue((T)var1);
      }

      final void execute() {
         try {
            this.listenerExecutor.execute(this);
         } catch (RejectedExecutionException var2) {
            this.this$0.setException(var2);
         }
      }

      @Override
      final boolean isDone() {
         return this.this$0.isDone();
      }

      abstract void setValue(@ParametricNullness T var1);
   }
}
