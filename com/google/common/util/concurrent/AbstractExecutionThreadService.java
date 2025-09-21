package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Logger;

@ElementTypesAreNonnullByDefault
public abstract class AbstractExecutionThreadService implements Service {
   private static final Logger logger = Logger.getLogger(AbstractExecutionThreadService.class.getName());
   private final Service delegate = new AbstractService(this) {
      final AbstractExecutionThreadService this$0;

      {
         this.this$0 = var1;
      }

      @Override
      protected final void doStart() {
         MoreExecutors.renamingDecorator(this.this$0.executor(), new Supplier<String>(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               public String get() {
                  return this.this$1.this$0.serviceName();
               }
            })
            .execute(
               new Runnable(this) {
                  final <unrepresentable> this$1;

                  {
                     this.this$1 = var1;
                  }

                  @Override
                  public void run() {
                     // $VF: Couldn't be decompiled
                     // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                     // java.lang.RuntimeException: parsing failure!
                     //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
                     //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
                     //
                     // Bytecode:
                     // 00: aload 0
                     // 01: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 04: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1.this$0 Lcom/google/common/util/concurrent/AbstractExecutionThreadService;
                     // 07: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService.startUp ()V
                     // 0a: aload 0
                     // 0b: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 0e: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService$1.notifyStarted ()V
                     // 11: aload 0
                     // 12: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 15: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService$1.isRunning ()Z
                     // 18: istore 1
                     // 19: iload 1
                     // 1a: ifeq 4e
                     // 1d: aload 0
                     // 1e: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 21: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1.this$0 Lcom/google/common/util/concurrent/AbstractExecutionThreadService;
                     // 24: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService.run ()V
                     // 27: goto 4e
                     // 2a: astore 3
                     // 2b: aload 0
                     // 2c: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 2f: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1.this$0 Lcom/google/common/util/concurrent/AbstractExecutionThreadService;
                     // 32: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService.shutDown ()V
                     // 35: goto 45
                     // 38: astore 2
                     // 39: invokestatic com/google/common/util/concurrent/AbstractExecutionThreadService.access$000 ()Ljava/util/logging/Logger;
                     // 3c: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
                     // 3f: ldc "Error while attempting to shut down the service after failure."
                     // 41: aload 2
                     // 42: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
                     // 45: aload 0
                     // 46: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 49: aload 3
                     // 4a: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService$1.notifyFailed (Ljava/lang/Throwable;)V
                     // 4d: return
                     // 4e: aload 0
                     // 4f: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 52: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1.this$0 Lcom/google/common/util/concurrent/AbstractExecutionThreadService;
                     // 55: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService.shutDown ()V
                     // 58: aload 0
                     // 59: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 5c: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService$1.notifyStopped ()V
                     // 5f: goto 6b
                     // 62: astore 2
                     // 63: aload 0
                     // 64: getfield com/google/common/util/concurrent/AbstractExecutionThreadService$1$2.this$1 Lcom/google/common/util/concurrent/AbstractExecutionThreadService$1;
                     // 67: aload 2
                     // 68: invokevirtual com/google/common/util/concurrent/AbstractExecutionThreadService$1.notifyFailed (Ljava/lang/Throwable;)V
                     // 6b: return
                  }
               }
            );
      }

      @Override
      protected void doStop() {
         this.this$0.triggerShutdown();
      }

      @Override
      public String toString() {
         return this.this$0.toString();
      }
   };

   protected AbstractExecutionThreadService() {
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
         final AbstractExecutionThreadService this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void execute(Runnable var1) {
            MoreExecutors.newThread(this.this$0.serviceName(), var1).start();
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

   protected abstract void run() throws Exception;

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
      String var1 = this.serviceName();
      String var2 = String.valueOf(this.state());
      StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 3 + String.valueOf(var2).length());
      var3.append(var1);
      var3.append(" [");
      var3.append(var2);
      var3.append("]");
      return var3.toString();
   }

   protected void triggerShutdown() {
   }
}
