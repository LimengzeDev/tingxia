package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@ElementTypesAreNonnullByDefault
public abstract class AbstractIdleService implements Service {
   private final Service delegate;
   private final Supplier<String> threadNameSupplier = new AbstractIdleService.ThreadNameSupplier(this);

   protected AbstractIdleService() {
      this.delegate = new AbstractIdleService.DelegateService(this);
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

   protected Executor executor() {
      return new Executor(this) {
         final AbstractIdleService this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void execute(Runnable var1) {
            MoreExecutors.newThread(this.this$0.threadNameSupplier.get(), var1).start();
         }
      };
   }

   @Override
   public final Throwable failureCause() {
      return this.delegate.failureCause();
   }

   @Override
   public final boolean isRunning() {
      return this.delegate.isRunning();
   }

   protected String serviceName() {
      return this.getClass().getSimpleName();
   }

   protected abstract void shutDown() throws Exception;

   @Override
   public final Service startAsync() {
      this.delegate.startAsync();
      return this;
   }

   protected abstract void startUp() throws Exception;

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
      String var1 = this.serviceName();
      String var3 = String.valueOf(this.state());
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 3 + String.valueOf(var3).length());
      var2.append(var1);
      var2.append(" [");
      var2.append(var3);
      var2.append("]");
      return var2.toString();
   }

   private final class DelegateService extends AbstractService {
      final AbstractIdleService this$0;

      private DelegateService(AbstractIdleService var1) {
         this.this$0 = var1;
      }

      @Override
      protected final void doStart() {
         MoreExecutors.renamingDecorator(this.this$0.executor(), this.this$0.threadNameSupplier)
            .execute(
               new Runnable(this) {
                  final AbstractIdleService.DelegateService this$1;

                  {
                     this.this$1 = var1;
                  }

                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  @Override
                  public void run() {
                     try {
                        this.this$1.this$0.startUp();
                        this.this$1.notifyStarted();
                     } catch (Throwable var3) {
                        this.this$1.notifyFailed(var3);
                        return;
                     }
                  }
               }
            );
      }

      @Override
      protected final void doStop() {
         MoreExecutors.renamingDecorator(this.this$0.executor(), this.this$0.threadNameSupplier)
            .execute(
               new Runnable(this) {
                  final AbstractIdleService.DelegateService this$1;

                  {
                     this.this$1 = var1;
                  }

                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  @Override
                  public void run() {
                     try {
                        this.this$1.this$0.shutDown();
                        this.this$1.notifyStopped();
                     } catch (Throwable var3) {
                        this.this$1.notifyFailed(var3);
                        return;
                     }
                  }
               }
            );
      }

      @Override
      public String toString() {
         return this.this$0.toString();
      }
   }

   private final class ThreadNameSupplier implements Supplier<String> {
      final AbstractIdleService this$0;

      private ThreadNameSupplier(AbstractIdleService var1) {
         this.this$0 = var1;
      }

      public String get() {
         String var1 = this.this$0.serviceName();
         String var2 = String.valueOf(this.this$0.state());
         StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 1 + String.valueOf(var2).length());
         var3.append(var1);
         var3.append(" ");
         var3.append(var2);
         return var3.toString();
      }
   }
}
