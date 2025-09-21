package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Futures extends GwtFuturesCatchingSpecialization {
   private Futures() {
   }

   public static <V> void addCallback(ListenableFuture<V> var0, FutureCallback<? super V> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      var0.addListener(new Futures.CallbackListener<>(var0, var1), var2);
   }

   public static <V> ListenableFuture<List<V>> allAsList(Iterable<? extends ListenableFuture<? extends V>> var0) {
      return new CollectionFuture.ListFuture<>(ImmutableList.copyOf(var0), true);
   }

   @SafeVarargs
   public static <V> ListenableFuture<List<V>> allAsList(ListenableFuture<? extends V>... var0) {
      return new CollectionFuture.ListFuture<>(ImmutableList.copyOf(var0), true);
   }

   public static <V, X extends Throwable> ListenableFuture<V> catching(
      ListenableFuture<? extends V> var0, Class<X> var1, Function<? super X, ? extends V> var2, Executor var3
   ) {
      return AbstractCatchingFuture.create(var0, var1, var2, var3);
   }

   public static <V, X extends Throwable> ListenableFuture<V> catchingAsync(
      ListenableFuture<? extends V> var0, Class<X> var1, AsyncFunction<? super X, ? extends V> var2, Executor var3
   ) {
      return AbstractCatchingFuture.create(var0, var1, var2, var3);
   }

   @ParametricNullness
   public static <V, X extends Exception> V getChecked(Future<V> var0, Class<X> var1) throws X {
      return FuturesGetChecked.getChecked(var0, var1);
   }

   @ParametricNullness
   public static <V, X extends Exception> V getChecked(Future<V> var0, Class<X> var1, long var2, TimeUnit var4) throws X {
      return FuturesGetChecked.getChecked(var0, var1, var2, var4);
   }

   @ParametricNullness
   public static <V> V getDone(Future<V> var0) throws ExecutionException {
      Preconditions.checkState(var0.isDone(), "Future was expected to be done: %s", var0);
      return Uninterruptibles.getUninterruptibly(var0);
   }

   @ParametricNullness
   public static <V> V getUnchecked(Future<V> var0) {
      Preconditions.checkNotNull(var0);

      try {
         return Uninterruptibles.getUninterruptibly(var0);
      } catch (ExecutionException var1) {
         wrapAndThrowUnchecked(var1.getCause());
         throw new AssertionError();
      }
   }

   private static <T> ListenableFuture<? extends T>[] gwtCompatibleToArray(Iterable<? extends ListenableFuture<? extends T>> var0) {
      Object var1;
      if (var0 instanceof Collection) {
         var1 = (Collection)var0;
      } else {
         var1 = ImmutableList.copyOf(var0);
      }

      return var1.toArray(new ListenableFuture[0]);
   }

   public static <V> ListenableFuture<V> immediateCancelledFuture() {
      return new ImmediateFuture.ImmediateCancelledFuture<>();
   }

   public static <V> ListenableFuture<V> immediateFailedFuture(Throwable var0) {
      Preconditions.checkNotNull(var0);
      return new ImmediateFuture.ImmediateFailedFuture<>(var0);
   }

   public static <V> ListenableFuture<V> immediateFuture(@ParametricNullness V var0) {
      return (ListenableFuture<V>)(var0 == null ? ImmediateFuture.NULL : new ImmediateFuture<>((V)var0));
   }

   public static ListenableFuture<Void> immediateVoidFuture() {
      return (ListenableFuture<Void>)ImmediateFuture.NULL;
   }

   public static <T> ImmutableList<ListenableFuture<T>> inCompletionOrder(Iterable<? extends ListenableFuture<? extends T>> var0) {
      ListenableFuture[] var3 = gwtCompatibleToArray(var0);
      Futures.InCompletionOrderState var5 = new Futures.InCompletionOrderState(var3);
      ImmutableList.Builder var4 = ImmutableList.builderWithExpectedSize(var3.length);
      byte var2 = 0;

      for (int var1 = 0; var1 < var3.length; var1++) {
         var4.add(new Futures.InCompletionOrderFuture(var5));
      }

      ImmutableList var7 = var4.build();

      for (int var6 = var2; var6 < var3.length; var6++) {
         var3[var6].addListener(new Runnable(var5, var7, var6) {
            final ImmutableList val$delegates;
            final int val$localI;
            final Futures.InCompletionOrderState val$state;

            {
               this.val$state = var1;
               this.val$delegates = var2;
               this.val$localI = var3;
            }

            @Override
            public void run() {
               this.val$state.recordInputCompletion(this.val$delegates, this.val$localI);
            }
         }, MoreExecutors.directExecutor());
      }

      return var7;
   }

   public static <I, O> Future<O> lazyTransform(Future<I> var0, Function<? super I, ? extends O> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Future<O>(var0, var1) {
         final Function val$function;
         final Future val$input;

         {
            this.val$input = var1;
            this.val$function = var2;
         }

         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         private O applyTransformation(I var1) throws ExecutionException {
            try {
               return (O)this.val$function.apply(var1);
            } catch (Throwable var3) {
               throw new ExecutionException(var3);
            }
         }

         @Override
         public boolean cancel(boolean var1) {
            return this.val$input.cancel(var1);
         }

         @Override
         public O get() throws InterruptedException, ExecutionException {
            return (O)this.applyTransformation((I)this.val$input.get());
         }

         @Override
         public O get(long var1, TimeUnit var3) throws InterruptedException, ExecutionException, TimeoutException {
            return (O)this.applyTransformation((I)this.val$input.get(var1, var3));
         }

         @Override
         public boolean isCancelled() {
            return this.val$input.isCancelled();
         }

         @Override
         public boolean isDone() {
            return this.val$input.isDone();
         }
      };
   }

   public static <V> ListenableFuture<V> nonCancellationPropagating(ListenableFuture<V> var0) {
      if (var0.isDone()) {
         return var0;
      } else {
         Futures.NonCancellationPropagatingFuture var1 = new Futures.NonCancellationPropagatingFuture(var0);
         var0.addListener(var1, MoreExecutors.directExecutor());
         return var1;
      }
   }

   public static <O> ListenableFuture<O> scheduleAsync(AsyncCallable<O> var0, long var1, TimeUnit var3, ScheduledExecutorService var4) {
      TrustedListenableFutureTask var5 = TrustedListenableFutureTask.create(var0);
      var5.addListener(new Runnable(var4.schedule(var5, var1, var3)) {
         final Future val$scheduled;

         {
            this.val$scheduled = var1;
         }

         @Override
         public void run() {
            this.val$scheduled.cancel(false);
         }
      }, MoreExecutors.directExecutor());
      return var5;
   }

   public static ListenableFuture<Void> submit(Runnable var0, Executor var1) {
      TrustedListenableFutureTask var2 = TrustedListenableFutureTask.create(var0, null);
      var1.execute(var2);
      return var2;
   }

   public static <O> ListenableFuture<O> submit(Callable<O> var0, Executor var1) {
      TrustedListenableFutureTask var2 = TrustedListenableFutureTask.create(var0);
      var1.execute(var2);
      return var2;
   }

   public static <O> ListenableFuture<O> submitAsync(AsyncCallable<O> var0, Executor var1) {
      TrustedListenableFutureTask var2 = TrustedListenableFutureTask.create(var0);
      var1.execute(var2);
      return var2;
   }

   public static <V> ListenableFuture<List<V>> successfulAsList(Iterable<? extends ListenableFuture<? extends V>> var0) {
      return new CollectionFuture.ListFuture<>(ImmutableList.copyOf(var0), false);
   }

   @SafeVarargs
   public static <V> ListenableFuture<List<V>> successfulAsList(ListenableFuture<? extends V>... var0) {
      return new CollectionFuture.ListFuture<>(ImmutableList.copyOf(var0), false);
   }

   public static <I, O> ListenableFuture<O> transform(ListenableFuture<I> var0, Function<? super I, ? extends O> var1, Executor var2) {
      return AbstractTransformFuture.create(var0, var1, var2);
   }

   public static <I, O> ListenableFuture<O> transformAsync(ListenableFuture<I> var0, AsyncFunction<? super I, ? extends O> var1, Executor var2) {
      return AbstractTransformFuture.create(var0, var1, var2);
   }

   public static <V> Futures.FutureCombiner<V> whenAllComplete(Iterable<? extends ListenableFuture<? extends V>> var0) {
      return new Futures.FutureCombiner<>(false, ImmutableList.copyOf(var0));
   }

   @SafeVarargs
   public static <V> Futures.FutureCombiner<V> whenAllComplete(ListenableFuture<? extends V>... var0) {
      return new Futures.FutureCombiner<>(false, ImmutableList.copyOf(var0));
   }

   public static <V> Futures.FutureCombiner<V> whenAllSucceed(Iterable<? extends ListenableFuture<? extends V>> var0) {
      return new Futures.FutureCombiner<>(true, ImmutableList.copyOf(var0));
   }

   @SafeVarargs
   public static <V> Futures.FutureCombiner<V> whenAllSucceed(ListenableFuture<? extends V>... var0) {
      return new Futures.FutureCombiner<>(true, ImmutableList.copyOf(var0));
   }

   public static <V> ListenableFuture<V> withTimeout(ListenableFuture<V> var0, long var1, TimeUnit var3, ScheduledExecutorService var4) {
      return var0.isDone() ? var0 : TimeoutFuture.create(var0, var1, var3, var4);
   }

   private static void wrapAndThrowUnchecked(Throwable var0) {
      if (var0 instanceof Error) {
         throw new ExecutionError((Error)var0);
      } else {
         throw new UncheckedExecutionException(var0);
      }
   }

   private static final class CallbackListener<V> implements Runnable {
      final FutureCallback<? super V> callback;
      final Future<V> future;

      CallbackListener(Future<V> var1, FutureCallback<? super V> var2) {
         this.future = var1;
         this.callback = var2;
      }

      @Override
      public void run() {
         Future var1 = this.future;
         if (var1 instanceof InternalFutureFailureAccess) {
            Throwable var5 = InternalFutures.tryInternalFastPathGetFailure((InternalFutureFailureAccess)var1);
            if (var5 != null) {
               this.callback.onFailure(var5);
               return;
            }
         }

         label20: {
            try {
               var1 = Futures.getDone(this.future);
               break label20;
            } catch (ExecutionException var2) {
               this.callback.onFailure(var2.getCause());
               return;
            } catch (RuntimeException var3) {
               var1 = var3;
            } catch (Error var4) {
               var1 = var4;
            }

            this.callback.onFailure(var1);
            return;
         }

         this.callback.onSuccess((V)var1);
      }

      @Override
      public String toString() {
         return MoreObjects.toStringHelper(this).addValue(this.callback).toString();
      }
   }

   public static final class FutureCombiner<V> {
      private final boolean allMustSucceed;
      private final ImmutableList<ListenableFuture<? extends V>> futures;

      private FutureCombiner(boolean var1, ImmutableList<ListenableFuture<? extends V>> var2) {
         this.allMustSucceed = var1;
         this.futures = var2;
      }

      public <C> ListenableFuture<C> call(Callable<C> var1, Executor var2) {
         return new CombinedFuture(this.futures, this.allMustSucceed, var2, var1);
      }

      public <C> ListenableFuture<C> callAsync(AsyncCallable<C> var1, Executor var2) {
         return new CombinedFuture(this.futures, this.allMustSucceed, var2, var1);
      }

      public ListenableFuture<?> run(Runnable var1, Executor var2) {
         return this.call(new Callable<Void>(this, var1) {
            final Runnable val$combiner;

            {
               this.val$combiner = var2;
            }

            @CheckForNull
            public Void call() throws Exception {
               this.val$combiner.run();
               return null;
            }
         }, var2);
      }
   }

   private static final class InCompletionOrderFuture<T> extends AbstractFuture<T> {
      @CheckForNull
      private Futures.InCompletionOrderState<T> state;

      private InCompletionOrderFuture(Futures.InCompletionOrderState<T> var1) {
         this.state = var1;
      }

      @Override
      protected void afterDone() {
         this.state = null;
      }

      @Override
      public boolean cancel(boolean var1) {
         Futures.InCompletionOrderState var2 = this.state;
         if (super.cancel(var1)) {
            Objects.requireNonNull(var2);
            var2.recordOutputCancellation(var1);
            return true;
         } else {
            return false;
         }
      }

      @CheckForNull
      @Override
      protected String pendingToString() {
         Futures.InCompletionOrderState var3 = this.state;
         if (var3 != null) {
            int var2 = var3.inputFutures.length;
            int var1 = var3.incompleteOutputCount.get();
            StringBuilder var4 = new StringBuilder(49);
            var4.append("inputCount=[");
            var4.append(var2);
            var4.append("], remaining=[");
            var4.append(var1);
            var4.append("]");
            return var4.toString();
         } else {
            return null;
         }
      }
   }

   private static final class InCompletionOrderState<T> {
      private volatile int delegateIndex;
      private final AtomicInteger incompleteOutputCount;
      private final ListenableFuture<? extends T>[] inputFutures;
      private boolean shouldInterrupt;
      private boolean wasCancelled = false;

      private InCompletionOrderState(ListenableFuture<? extends T>[] var1) {
         this.shouldInterrupt = true;
         this.delegateIndex = 0;
         this.inputFutures = var1;
         this.incompleteOutputCount = new AtomicInteger(var1.length);
      }

      private void recordCompletion() {
         if (this.incompleteOutputCount.decrementAndGet() == 0 && this.wasCancelled) {
            for (ListenableFuture var3 : this.inputFutures) {
               if (var3 != null) {
                  var3.cancel(this.shouldInterrupt);
               }
            }
         }
      }

      private void recordInputCompletion(ImmutableList<AbstractFuture<T>> var1, int var2) {
         ListenableFuture var3 = this.inputFutures[var2];
         Objects.requireNonNull(var3);
         var3 = var3;
         this.inputFutures[var2] = null;

         for (int var4 = this.delegateIndex; var4 < var1.size(); var4++) {
            if (((AbstractFuture)var1.get(var4)).setFuture(var3)) {
               this.recordCompletion();
               this.delegateIndex = var4 + 1;
               return;
            }
         }

         this.delegateIndex = var1.size();
      }

      private void recordOutputCancellation(boolean var1) {
         this.wasCancelled = true;
         if (!var1) {
            this.shouldInterrupt = false;
         }

         this.recordCompletion();
      }
   }

   private static final class NonCancellationPropagatingFuture<V> extends AbstractFuture.TrustedFuture<V> implements Runnable {
      @CheckForNull
      private ListenableFuture<V> delegate;

      NonCancellationPropagatingFuture(ListenableFuture<V> var1) {
         this.delegate = var1;
      }

      @Override
      protected void afterDone() {
         this.delegate = null;
      }

      @CheckForNull
      @Override
      protected String pendingToString() {
         ListenableFuture var1 = this.delegate;
         if (var1 != null) {
            String var2 = String.valueOf(var1);
            StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 11);
            var3.append("delegate=[");
            var3.append(var2);
            var3.append("]");
            return var3.toString();
         } else {
            return null;
         }
      }

      @Override
      public void run() {
         ListenableFuture var1 = this.delegate;
         if (var1 != null) {
            this.setFuture(var1);
         }
      }
   }
}
