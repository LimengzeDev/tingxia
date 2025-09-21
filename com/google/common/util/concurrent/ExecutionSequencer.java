package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class ExecutionSequencer {
   private ExecutionSequencer.ThreadConfinedTaskQueue latestTaskQueue;
   private final AtomicReference<ListenableFuture<Void>> ref = new AtomicReference<>(Futures.immediateVoidFuture());

   private ExecutionSequencer() {
      this.latestTaskQueue = new ExecutionSequencer.ThreadConfinedTaskQueue();
   }

   public static ExecutionSequencer create() {
      return new ExecutionSequencer();
   }

   public <T> ListenableFuture<T> submit(Callable<T> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      return this.submitAsync(new AsyncCallable<T>(this, var1) {
         final Callable val$callable;

         {
            this.val$callable = var2;
         }

         @Override
         public ListenableFuture<T> call() throws Exception {
            return Futures.immediateFuture((T)this.val$callable.call());
         }

         @Override
         public String toString() {
            return this.val$callable.toString();
         }
      }, var2);
   }

   public <T> ListenableFuture<T> submitAsync(AsyncCallable<T> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      ExecutionSequencer.TaskNonReentrantExecutor var8 = new ExecutionSequencer.TaskNonReentrantExecutor(var2, this);
      var1 = new AsyncCallable<T>(this, var8, var1) {
         final AsyncCallable val$callable;
         final ExecutionSequencer.TaskNonReentrantExecutor val$taskExecutor;

         {
            this.val$taskExecutor = var2;
            this.val$callable = var3;
         }

         @Override
         public ListenableFuture<T> call() throws Exception {
            return !this.val$taskExecutor.trySetStarted() ? Futures.immediateCancelledFuture() : this.val$callable.call();
         }

         @Override
         public String toString() {
            return this.val$callable.toString();
         }
      };
      SettableFuture var3 = SettableFuture.create();
      ListenableFuture var4 = this.ref.getAndSet(var3);
      TrustedListenableFutureTask var5 = TrustedListenableFutureTask.create(var1);
      var4.addListener(var5, var8);
      ListenableFuture var7 = Futures.nonCancellationPropagating(var5);
      Runnable var9 = new Runnable(this, var5, var3, var4, var7, var8) {
         final SettableFuture val$newFuture;
         final ListenableFuture val$oldFuture;
         final ListenableFuture val$outputFuture;
         final ExecutionSequencer.TaskNonReentrantExecutor val$taskExecutor;
         final TrustedListenableFutureTask val$taskFuture;

         {
            this.val$taskFuture = var2;
            this.val$newFuture = var3;
            this.val$oldFuture = var4;
            this.val$outputFuture = var5;
            this.val$taskExecutor = var6;
         }

         @Override
         public void run() {
            if (this.val$taskFuture.isDone()) {
               this.val$newFuture.setFuture(this.val$oldFuture);
            } else if (this.val$outputFuture.isCancelled() && this.val$taskExecutor.trySetCancelled()) {
               this.val$taskFuture.cancel(false);
            }
         }
      };
      var7.addListener(var9, MoreExecutors.directExecutor());
      var5.addListener(var9, MoreExecutors.directExecutor());
      return var7;
   }

   static enum RunningState {
      CANCELLED,
      NOT_RUN,
      STARTED;
      private static final ExecutionSequencer.RunningState[] $VALUES = $values();
   }

   private static final class TaskNonReentrantExecutor extends AtomicReference<ExecutionSequencer.RunningState> implements Executor, Runnable {
      @CheckForNull
      Executor delegate;
      @CheckForNull
      ExecutionSequencer sequencer;
      @CheckForNull
      Thread submitting;
      @CheckForNull
      Runnable task;

      private TaskNonReentrantExecutor(Executor var1, ExecutionSequencer var2) {
         super(ExecutionSequencer.RunningState.NOT_RUN);
         this.delegate = var1;
         this.sequencer = var2;
      }

      private boolean trySetCancelled() {
         return this.compareAndSet(ExecutionSequencer.RunningState.NOT_RUN, ExecutionSequencer.RunningState.CANCELLED);
      }

      private boolean trySetStarted() {
         return this.compareAndSet(ExecutionSequencer.RunningState.NOT_RUN, ExecutionSequencer.RunningState.STARTED);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void execute(Runnable var1) {
         if (this.get() == ExecutionSequencer.RunningState.CANCELLED) {
            this.delegate = null;
            this.sequencer = null;
         } else {
            this.submitting = Thread.currentThread();

            label118: {
               Throwable var10000;
               label117: {
                  boolean var2;
                  ExecutionSequencer.ThreadConfinedTaskQueue var18;
                  label116: {
                     label115: {
                        label114: {
                           try {
                              ExecutionSequencer var3 = this.sequencer;
                              Objects.requireNonNull(var3);
                              var18 = var3.latestTaskQueue;
                              if (var18.thread != this.submitting) {
                                 break label115;
                              }

                              this.sequencer = null;
                              if (var18.nextTask == null) {
                                 break label114;
                              }
                           } catch (Throwable var15) {
                              var10000 = var15;
                              boolean var10001 = false;
                              break label117;
                           }

                           var2 = false;
                           break label116;
                        }

                        var2 = true;
                        break label116;
                     }

                     try {
                        Executor var19 = this.delegate;
                        Objects.requireNonNull(var19);
                        Executor var20 = var19;
                        this.delegate = null;
                        this.task = var1;
                        var20.execute(this);
                        break label118;
                     } catch (Throwable var14) {
                        var10000 = var14;
                        boolean var22 = false;
                        break label117;
                     }
                  }

                  label103:
                  try {
                     Preconditions.checkState(var2);
                     var18.nextTask = var1;
                     Executor var16 = this.delegate;
                     Objects.requireNonNull(var16);
                     var18.nextExecutor = var16;
                     this.delegate = null;
                     break label118;
                  } catch (Throwable var13) {
                     var10000 = var13;
                     boolean var21 = false;
                     break label103;
                  }
               }

               Throwable var17 = var10000;
               this.submitting = null;
               throw var17;
            }

            this.submitting = null;
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void run() {
         Thread var4 = Thread.currentThread();
         if (var4 != this.submitting) {
            Runnable var26 = this.task;
            Objects.requireNonNull(var26);
            var26 = var26;
            this.task = null;
            var26.run();
         } else {
            ExecutionSequencer.ThreadConfinedTaskQueue var3 = new ExecutionSequencer.ThreadConfinedTaskQueue();
            var3.thread = var4;
            ExecutionSequencer var28 = this.sequencer;
            Objects.requireNonNull(var28);
            var28.latestTaskQueue = var3;
            this.sequencer = null;

            Throwable var10000;
            label159: {
               try {
                  Runnable var29 = this.task;
                  Objects.requireNonNull(var29);
                  Runnable var30 = var29;
                  this.task = null;
                  var30.run();
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var10001 = false;
                  break label159;
               }

               while (true) {
                  Runnable var5;
                  try {
                     var5 = var3.nextTask;
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var33 = false;
                     break;
                  }

                  boolean var2 = true;
                  boolean var1;
                  if (var5 != null) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  try {
                     var31 = var3.nextExecutor;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var34 = false;
                     break;
                  }

                  if (var31 == null) {
                     var2 = false;
                  }

                  if (!(var2 & var1)) {
                     var3.thread = null;
                     return;
                  }

                  try {
                     var3.nextTask = null;
                     var3.nextExecutor = null;
                     var31.execute(var5);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var35 = false;
                     break;
                  }
               }
            }

            Throwable var32 = var10000;
            var3.thread = null;
            throw var32;
         }
      }
   }

   private static final class ThreadConfinedTaskQueue {
      @CheckForNull
      Executor nextExecutor;
      @CheckForNull
      Runnable nextTask;
      @CheckForNull
      Thread thread;

      private ThreadConfinedTaskQueue() {
      }
   }
}
