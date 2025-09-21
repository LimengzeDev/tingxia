package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class TrustedListenableFutureTask<V> extends FluentFuture.TrustedFuture<V> implements RunnableFuture<V> {
   @CheckForNull
   private volatile InterruptibleTask<?> task;

   TrustedListenableFutureTask(AsyncCallable<V> var1) {
      this.task = new TrustedListenableFutureTask.TrustedFutureInterruptibleAsyncTask(this, var1);
   }

   TrustedListenableFutureTask(Callable<V> var1) {
      this.task = new TrustedListenableFutureTask.TrustedFutureInterruptibleTask(this, var1);
   }

   static <V> TrustedListenableFutureTask<V> create(AsyncCallable<V> var0) {
      return new TrustedListenableFutureTask<>(var0);
   }

   static <V> TrustedListenableFutureTask<V> create(Runnable var0, @ParametricNullness V var1) {
      return new TrustedListenableFutureTask<>(Executors.callable(var0, (V)var1));
   }

   static <V> TrustedListenableFutureTask<V> create(Callable<V> var0) {
      return new TrustedListenableFutureTask<>(var0);
   }

   @Override
   protected void afterDone() {
      super.afterDone();
      if (this.wasInterrupted()) {
         InterruptibleTask var1 = this.task;
         if (var1 != null) {
            var1.interruptTask();
         }
      }

      this.task = null;
   }

   @CheckForNull
   @Override
   protected String pendingToString() {
      InterruptibleTask var1 = this.task;
      if (var1 != null) {
         String var3 = String.valueOf(var1);
         StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 7);
         var2.append("task=[");
         var2.append(var3);
         var2.append("]");
         return var2.toString();
      } else {
         return super.pendingToString();
      }
   }

   @Override
   public void run() {
      InterruptibleTask var1 = this.task;
      if (var1 != null) {
         var1.run();
      }

      this.task = null;
   }

   private final class TrustedFutureInterruptibleAsyncTask extends InterruptibleTask<ListenableFuture<V>> {
      private final AsyncCallable<V> callable;
      final TrustedListenableFutureTask this$0;

      TrustedFutureInterruptibleAsyncTask(AsyncCallable<V> var1, AsyncCallable var2) {
         this.this$0 = var1;
         this.callable = Preconditions.checkNotNull(var2);
      }

      @Override
      void afterRanInterruptiblyFailure(Throwable var1) {
         this.this$0.setException(var1);
      }

      void afterRanInterruptiblySuccess(ListenableFuture<V> var1) {
         this.this$0.setFuture(var1);
      }

      @Override
      final boolean isDone() {
         return this.this$0.isDone();
      }

      ListenableFuture<V> runInterruptibly() throws Exception {
         return Preconditions.checkNotNull(
            this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable
         );
      }

      @Override
      String toPendingString() {
         return this.callable.toString();
      }
   }

   private final class TrustedFutureInterruptibleTask extends InterruptibleTask<V> {
      private final Callable<V> callable;
      final TrustedListenableFutureTask this$0;

      TrustedFutureInterruptibleTask(Callable<V> var1, Callable var2) {
         this.this$0 = var1;
         this.callable = Preconditions.checkNotNull(var2);
      }

      @Override
      void afterRanInterruptiblyFailure(Throwable var1) {
         this.this$0.setException(var1);
      }

      @Override
      void afterRanInterruptiblySuccess(@ParametricNullness V var1) {
         this.this$0.set(var1);
      }

      @Override
      final boolean isDone() {
         return this.this$0.isDone();
      }

      @ParametricNullness
      @Override
      V runInterruptibly() throws Exception {
         return this.callable.call();
      }

      @Override
      String toPendingString() {
         return this.callable.toString();
      }
   }
}
