package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AggregateFuture<InputT, OutputT> extends AggregateFutureState<OutputT> {
   private static final Logger logger = Logger.getLogger(AggregateFuture.class.getName());
   private final boolean allMustSucceed;
   private final boolean collectsValues;
   @CheckForNull
   private ImmutableCollection<? extends ListenableFuture<? extends InputT>> futures;

   AggregateFuture(ImmutableCollection<? extends ListenableFuture<? extends InputT>> var1, boolean var2, boolean var3) {
      super(var1.size());
      this.futures = Preconditions.checkNotNull(var1);
      this.allMustSucceed = var2;
      this.collectsValues = var3;
   }

   private static boolean addCausalChain(Set<Throwable> var0, Throwable var1) {
      while (var1 != null) {
         if (!var0.add(var1)) {
            return false;
         }

         var1 = var1.getCause();
      }

      return true;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void collectValueFromNonCancelledFuture(int var1, Future<? extends InputT> var2) {
      try {
         try {
            this.collectOneValue(var1, Futures.getDone(var2));
            return;
         } catch (ExecutionException var5) {
            var7 = var5;
         }
      } catch (Throwable var6) {
         this.handleException(var6);
         return;
      }

      this.handleException(var7.getCause());
   }

   private void decrementCountAndMaybeComplete(@CheckForNull ImmutableCollection<? extends Future<? extends InputT>> var1) {
      int var2 = this.decrementRemainingAndGet();
      boolean var3;
      if (var2 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3, "Less than 0 remaining futures");
      if (var2 == 0) {
         this.processCompleted(var1);
      }
   }

   private void handleException(Throwable var1) {
      Preconditions.checkNotNull(var1);
      if (this.allMustSucceed && !this.setException(var1) && addCausalChain(this.getOrInitSeenExceptions(), var1)) {
         log(var1);
      } else {
         if (var1 instanceof Error) {
            log(var1);
         }
      }
   }

   private static void log(Throwable var0) {
      String var1;
      if (var0 instanceof Error) {
         var1 = "Input Future failed with Error";
      } else {
         var1 = "Got more than one input Future failure. Logging failures after the first";
      }

      logger.log(Level.SEVERE, var1, var0);
   }

   private void processCompleted(@CheckForNull ImmutableCollection<? extends Future<? extends InputT>> var1) {
      if (var1 != null) {
         int var2 = 0;

         for (Future var3 : var1) {
            if (!var3.isCancelled()) {
               this.collectValueFromNonCancelledFuture(var2, var3);
            }

            var2++;
         }
      }

      this.clearSeenExceptions();
      this.handleAllCompleted();
      this.releaseResources(AggregateFuture.ReleaseResourcesReason.ALL_INPUT_FUTURES_PROCESSED);
   }

   @Override
   final void addInitialException(Set<Throwable> var1) {
      Preconditions.checkNotNull(var1);
      if (!this.isCancelled()) {
         Throwable var2 = this.tryInternalFastPathGetFailure();
         Objects.requireNonNull(var2);
         addCausalChain(var1, var2);
      }
   }

   @Override
   protected final void afterDone() {
      super.afterDone();
      ImmutableCollection var3 = this.futures;
      this.releaseResources(AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
      boolean var2 = this.isCancelled();
      boolean var1;
      if (var3 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var2 & var1) {
         var2 = this.wasInterrupted();
         UnmodifiableIterator var5 = var3.iterator();

         while (var5.hasNext()) {
            ((Future)var5.next()).cancel(var2);
         }
      }
   }

   abstract void collectOneValue(int var1, @ParametricNullness InputT var2);

   abstract void handleAllCompleted();

   final void init() {
      Objects.requireNonNull(this.futures);
      if (this.futures.isEmpty()) {
         this.handleAllCompleted();
      } else {
         if (this.allMustSucceed) {
            int var1 = 0;

            for (ListenableFuture var2 : this.futures) {
               var2.addListener(new Runnable(this, var2, var1) {
                  final AggregateFuture this$0;
                  final ListenableFuture val$future;
                  final int val$index;

                  {
                     this.this$0 = var1;
                     this.val$future = var2;
                     this.val$index = var3;
                  }

                  @Override
                  public void run() {
                     try {
                        if (this.val$future.isCancelled()) {
                           this.this$0.futures = null;
                           this.this$0.cancel(false);
                        } else {
                           this.this$0.collectValueFromNonCancelledFuture(this.val$index, this.val$future);
                        }
                     } finally {
                        this.this$0.decrementCountAndMaybeComplete(null);
                     }
                  }
               }, MoreExecutors.directExecutor());
               var1++;
            }
         } else {
            ImmutableCollection var4;
            if (this.collectsValues) {
               var4 = this.futures;
            } else {
               var4 = null;
            }

            Runnable var5 = new Runnable(this, var4) {
               final AggregateFuture this$0;
               final ImmutableCollection val$localFutures;

               {
                  this.this$0 = var1;
                  this.val$localFutures = var2;
               }

               @Override
               public void run() {
                  this.this$0.decrementCountAndMaybeComplete(this.val$localFutures);
               }
            };
            UnmodifiableIterator var6 = this.futures.iterator();

            while (var6.hasNext()) {
               ((ListenableFuture)var6.next()).addListener(var5, MoreExecutors.directExecutor());
            }
         }
      }
   }

   @CheckForNull
   @Override
   protected final String pendingToString() {
      ImmutableCollection var1 = this.futures;
      if (var1 != null) {
         String var3 = String.valueOf(var1);
         StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 8);
         var2.append("futures=");
         var2.append(var3);
         return var2.toString();
      } else {
         return super.pendingToString();
      }
   }

   void releaseResources(AggregateFuture.ReleaseResourcesReason var1) {
      Preconditions.checkNotNull(var1);
      this.futures = null;
   }

   static enum ReleaseResourcesReason {
      ALL_INPUT_FUTURES_PROCESSED,
      OUTPUT_FUTURE_DONE;
      private static final AggregateFuture.ReleaseResourcesReason[] $VALUES = $values();
   }
}
