package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class AbstractScheduledService implements Service {
   private static final Logger logger = Logger.getLogger(AbstractScheduledService.class.getName());
   private final AbstractService delegate = new AbstractScheduledService.ServiceDelegate(this);

   protected AbstractScheduledService() {
   }

   @Override
   public final void addListener(Service.Listener var1, Executor var2) {
      this.delegate.addListener(var1, var2);
   }

   @Override
   public final void awaitRunning() {
      this.delegate.awaitRunning();
   }

   @Override
   public final void awaitRunning(long var1, TimeUnit var3) throws TimeoutException {
      this.delegate.awaitRunning(var1, var3);
   }

   @Override
   public final void awaitTerminated() {
      this.delegate.awaitTerminated();
   }

   @Override
   public final void awaitTerminated(long var1, TimeUnit var3) throws TimeoutException {
      this.delegate.awaitTerminated(var1, var3);
   }

   protected ScheduledExecutorService executor() {
      ScheduledExecutorService var1 = Executors.newSingleThreadScheduledExecutor(new AbstractScheduledService$1ThreadFactoryImpl(this));
      this.addListener(new Service.Listener(this, var1) {
         final ScheduledExecutorService val$executor;

         {
            this.val$executor = var2;
         }

         @Override
         public void failed(Service.State var1, Throwable var2) {
            this.val$executor.shutdown();
         }

         @Override
         public void terminated(Service.State var1) {
            this.val$executor.shutdown();
         }
      }, MoreExecutors.directExecutor());
      return var1;
   }

   @Override
   public final Throwable failureCause() {
      return this.delegate.failureCause();
   }

   @Override
   public final boolean isRunning() {
      return this.delegate.isRunning();
   }

   protected abstract void runOneIteration() throws Exception;

   protected abstract AbstractScheduledService.Scheduler scheduler();

   protected String serviceName() {
      return this.getClass().getSimpleName();
   }

   protected void shutDown() throws Exception {
   }

   @Override
   public final Service startAsync() {
      this.delegate.startAsync();
      return this;
   }

   protected void startUp() throws Exception {
   }

   @Override
   public final Service.State state() {
      return this.delegate.state();
   }

   @Override
   public final Service stopAsync() {
      this.delegate.stopAsync();
      return this;
   }

   @Override
   public String toString() {
      String var2 = this.serviceName();
      String var3 = String.valueOf(this.state());
      StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 3 + String.valueOf(var3).length());
      var1.append(var2);
      var1.append(" [");
      var1.append(var3);
      var1.append("]");
      return var1.toString();
   }

   interface Cancellable {
      void cancel(boolean var1);

      boolean isCancelled();
   }

   public abstract static class CustomScheduler extends AbstractScheduledService.Scheduler {
      protected abstract AbstractScheduledService.CustomScheduler.Schedule getNextSchedule() throws Exception;

      @Override
      final AbstractScheduledService.Cancellable schedule(AbstractService var1, ScheduledExecutorService var2, Runnable var3) {
         return new AbstractScheduledService.CustomScheduler.ReschedulableCallable(this, var1, var2, var3).reschedule();
      }

      private final class ReschedulableCallable implements Callable<Void> {
         @CheckForNull
         private AbstractScheduledService.CustomScheduler.SupplantableFuture cancellationDelegate;
         private final ScheduledExecutorService executor;
         private final ReentrantLock lock;
         private final AbstractService service;
         final AbstractScheduledService.CustomScheduler this$0;
         private final Runnable wrappedRunnable;

         ReschedulableCallable(AbstractScheduledService.CustomScheduler var1, AbstractService var2, ScheduledExecutorService var3, Runnable var4) {
            this.this$0 = var1;
            this.lock = new ReentrantLock();
            this.wrappedRunnable = var4;
            this.executor = var3;
            this.service = var2;
         }

         private AbstractScheduledService.Cancellable initializeOrUpdateCancellationDelegate(AbstractScheduledService.CustomScheduler.Schedule var1) {
            AbstractScheduledService.CustomScheduler.SupplantableFuture var2 = this.cancellationDelegate;
            if (var2 == null) {
               AbstractScheduledService.CustomScheduler.SupplantableFuture var3 = new AbstractScheduledService.CustomScheduler.SupplantableFuture(
                  this.lock, this.submitToExecutor(var1)
               );
               this.cancellationDelegate = var3;
               return var3;
            } else {
               if (!var2.currentFuture.isCancelled()) {
                  this.cancellationDelegate.currentFuture = this.submitToExecutor(var1);
               }

               return this.cancellationDelegate;
            }
         }

         private ScheduledFuture<Void> submitToExecutor(AbstractScheduledService.CustomScheduler.Schedule var1) {
            return this.executor.schedule(this, var1.delay, var1.unit);
         }

         @CheckForNull
         public Void call() throws Exception {
            this.wrappedRunnable.run();
            this.reschedule();
            return null;
         }

         // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public AbstractScheduledService.Cancellable reschedule() {
            AbstractScheduledService.CustomScheduler.Schedule var2;
            try {
               var2 = this.this$0.getNextSchedule();
            } catch (Throwable var14) {
               this.service.notifyFailed(var14);
               return new AbstractScheduledService.FutureAsCancellable(Futures.immediateCancelledFuture());
            }

            Object var1 = null;
            this.lock.lock();
            boolean var9 = false /* VF: Semaphore variable */;

            try {
               var9 = true;
               var16 = this.initializeOrUpdateCancellationDelegate(var2);
               var9 = false;
            } finally {
               if (var9) {
                  label64:
                  try {
                     var16 = new AbstractScheduledService.FutureAsCancellable(Futures.immediateCancelledFuture());
                     break label64;
                  } finally {
                     this.lock.unlock();
                  }
               }
            }

            if (var1 != null) {
               this.service.notifyFailed((Throwable)var1);
            }

            return (AbstractScheduledService.Cancellable)var16;
         }
      }

      protected static final class Schedule {
         private final long delay;
         private final TimeUnit unit;

         public Schedule(long var1, TimeUnit var3) {
            this.delay = var1;
            this.unit = Preconditions.checkNotNull(var3);
         }
      }

      private static final class SupplantableFuture implements AbstractScheduledService.Cancellable {
         private Future<Void> currentFuture;
         private final ReentrantLock lock;

         SupplantableFuture(ReentrantLock var1, Future<Void> var2) {
            this.lock = var1;
            this.currentFuture = var2;
         }

         @Override
         public void cancel(boolean var1) {
            this.lock.lock();

            try {
               this.currentFuture.cancel(var1);
            } finally {
               this.lock.unlock();
            }
         }

         @Override
         public boolean isCancelled() {
            this.lock.lock();

            boolean var1;
            try {
               var1 = this.currentFuture.isCancelled();
            } finally {
               this.lock.unlock();
            }

            return var1;
         }
      }
   }

   private static final class FutureAsCancellable implements AbstractScheduledService.Cancellable {
      private final Future<?> delegate;

      FutureAsCancellable(Future<?> var1) {
         this.delegate = var1;
      }

      @Override
      public void cancel(boolean var1) {
         this.delegate.cancel(var1);
      }

      @Override
      public boolean isCancelled() {
         return this.delegate.isCancelled();
      }
   }

   public abstract static class Scheduler {
      private Scheduler() {
      }

      public static AbstractScheduledService.Scheduler newFixedDelaySchedule(long var0, long var2, TimeUnit var4) {
         Preconditions.checkNotNull(var4);
         boolean var5;
         if (var2 > 0L) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "delay must be > 0, found %s", var2);
         return new AbstractScheduledService.Scheduler(var0, var2, var4) {
            final long val$delay;
            final long val$initialDelay;
            final TimeUnit val$unit;

            {
               this.val$initialDelay = var1;
               this.val$delay = var3;
               this.val$unit = var5;
            }

            @Override
            public AbstractScheduledService.Cancellable schedule(AbstractService var1, ScheduledExecutorService var2, Runnable var3) {
               return new AbstractScheduledService.FutureAsCancellable(var2.scheduleWithFixedDelay(var3, this.val$initialDelay, this.val$delay, this.val$unit));
            }
         };
      }

      public static AbstractScheduledService.Scheduler newFixedRateSchedule(long var0, long var2, TimeUnit var4) {
         Preconditions.checkNotNull(var4);
         boolean var5;
         if (var2 > 0L) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "period must be > 0, found %s", var2);
         return new AbstractScheduledService.Scheduler(var0, var2, var4) {
            final long val$initialDelay;
            final long val$period;
            final TimeUnit val$unit;

            {
               this.val$initialDelay = var1;
               this.val$period = var3;
               this.val$unit = var5;
            }

            @Override
            public AbstractScheduledService.Cancellable schedule(AbstractService var1, ScheduledExecutorService var2, Runnable var3) {
               return new AbstractScheduledService.FutureAsCancellable(var2.scheduleAtFixedRate(var3, this.val$initialDelay, this.val$period, this.val$unit));
            }
         };
      }

      abstract AbstractScheduledService.Cancellable schedule(AbstractService var1, ScheduledExecutorService var2, Runnable var3);
   }

   private final class ServiceDelegate extends AbstractService {
      @CheckForNull
      private volatile ScheduledExecutorService executorService;
      private final ReentrantLock lock;
      @CheckForNull
      private volatile AbstractScheduledService.Cancellable runningTask;
      private final Runnable task;
      final AbstractScheduledService this$0;

      private ServiceDelegate(AbstractScheduledService var1) {
         this.this$0 = var1;
         this.lock = new ReentrantLock();
         this.task = new AbstractScheduledService.ServiceDelegate.Task(this);
      }

      @Override
      protected final void doStart() {
         this.executorService = MoreExecutors.renamingDecorator(this.this$0.executor(), new Supplier<String>(this) {
            final AbstractScheduledService.ServiceDelegate this$1;

            {
               this.this$1 = var1;
            }

            public String get() {
               String var1 = this.this$1.this$0.serviceName();
               String var2 = String.valueOf(this.this$1.state());
               StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 1 + String.valueOf(var2).length());
               var3.append(var1);
               var3.append(" ");
               var3.append(var2);
               return var3.toString();
            }
         });
         this.executorService
            .execute(
               new Runnable(this) {
                  final AbstractScheduledService.ServiceDelegate this$1;

                  {
                     this.this$1 = var1;
                  }

                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  @Override
                  public void run() {
                     this.this$1.lock.lock();

                     try {
                        this.this$1.this$0.startUp();
                        AbstractScheduledService.ServiceDelegate var8 = this.this$1;
                        var8.runningTask = var8.this$0.scheduler().schedule(this.this$1.this$0.delegate, this.this$1.executorService, this.this$1.task);
                        this.this$1.notifyStarted();
                     } catch (Throwable var7) {
                        Throwable var1 = var7;

                        label38:
                        try {
                           this.this$1.notifyFailed(var1);
                           if (this.this$1.runningTask != null) {
                              this.this$1.runningTask.cancel(false);
                           }
                           break label38;
                        } finally {
                           this.this$1.lock.unlock();
                        }
                     }
                  }
               }
            );
      }

      @Override
      protected final void doStop() {
         Objects.requireNonNull(this.runningTask);
         Objects.requireNonNull(this.executorService);
         this.runningTask.cancel(false);
         this.executorService
            .execute(
               new Runnable(this) {
                  final AbstractScheduledService.ServiceDelegate this$1;

                  {
                     this.this$1 = var1;
                  }

                  // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  @Override
                  public void run() {
                     Throwable var10000;
                     label220: {
                        try {
                           this.this$1.lock.lock();
                        } catch (Throwable var44) {
                           var10000 = var44;
                           boolean var10001 = false;
                           break label220;
                        }

                        label221: {
                           Service.State var1;
                           Service.State var2;
                           try {
                              var2 = this.this$1.state();
                              var1 = Service.State.STOPPING;
                           } catch (Throwable var43) {
                              var10000 = var43;
                              boolean var48 = false;
                              break label221;
                           }

                           if (var2 != var1) {
                              try {
                                 this.this$1.lock.unlock();
                                 return;
                              } catch (Throwable var40) {
                                 var10000 = var40;
                                 boolean var52 = false;
                                 break label220;
                              }
                           }

                           try {
                              this.this$1.this$0.shutDown();
                           } catch (Throwable var42) {
                              var10000 = var42;
                              boolean var49 = false;
                              break label221;
                           }

                           try {
                              this.this$1.lock.unlock();
                              this.this$1.notifyStopped();
                              return;
                           } catch (Throwable var41) {
                              var10000 = var41;
                              boolean var51 = false;
                              break label220;
                           }
                        }

                        Throwable var45 = var10000;

                        label198:
                        try {
                           this.this$1.lock.unlock();
                           throw var45;
                        } catch (Throwable var39) {
                           var10000 = var39;
                           boolean var50 = false;
                           break label198;
                        }
                     }

                     Throwable var46 = var10000;
                     this.this$1.notifyFailed(var46);
                  }
               }
            );
      }

      @Override
      public String toString() {
         return this.this$0.toString();
      }

      class Task implements Runnable {
         final AbstractScheduledService.ServiceDelegate this$1;

         Task(AbstractScheduledService.ServiceDelegate var1) {
            this.this$1 = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void run() {
            this.this$1.lock.lock();

            label237: {
               Throwable var10000;
               label238: {
                  boolean var1;
                  try {
                     AbstractScheduledService.Cancellable var2 = this.this$1.runningTask;
                     Objects.requireNonNull(var2);
                     var1 = var2.isCancelled();
                  } catch (Throwable var39) {
                     var10000 = var39;
                     boolean var10001 = false;
                     break label238;
                  }

                  if (var1) {
                     this.this$1.lock.unlock();
                     return;
                  }

                  label227:
                  try {
                     this.this$1.this$0.runOneIteration();
                     break label237;
                  } catch (Throwable var38) {
                     var10000 = var38;
                     boolean var44 = false;
                     break label227;
                  }
               }

               Throwable var40 = var10000;

               label239: {
                  label221: {
                     Exception var3;
                     try {
                        try {
                           this.this$1.this$0.shutDown();
                           break label221;
                        } catch (Exception var36) {
                           var3 = var36;
                        }
                     } catch (Throwable var37) {
                        var10000 = var37;
                        boolean var45 = false;
                        break label239;
                     }

                     try {
                        AbstractScheduledService.logger.log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable)var3);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        boolean var46 = false;
                        break label239;
                     }
                  }

                  label213:
                  try {
                     this.this$1.notifyFailed(var40);
                     AbstractScheduledService.Cancellable var42 = this.this$1.runningTask;
                     Objects.requireNonNull(var42);
                     var42.cancel(false);
                     break label237;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var47 = false;
                     break label213;
                  }
               }

               var40 = var10000;
               this.this$1.lock.unlock();
               throw var40;
            }

            this.this$1.lock.unlock();
         }
      }
   }
}
