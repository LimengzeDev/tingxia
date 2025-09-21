package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Throwables;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@ElementTypesAreNonnullByDefault
public final class MoreExecutors {
   private MoreExecutors() {
   }

   public static void addDelayedShutdownHook(ExecutorService var0, long var1, TimeUnit var3) {
      new MoreExecutors.Application().addDelayedShutdownHook(var0, var1, var3);
   }

   public static Executor directExecutor() {
      return DirectExecutor.INSTANCE;
   }

   public static ExecutorService getExitingExecutorService(ThreadPoolExecutor var0) {
      return new MoreExecutors.Application().getExitingExecutorService(var0);
   }

   public static ExecutorService getExitingExecutorService(ThreadPoolExecutor var0, long var1, TimeUnit var3) {
      return new MoreExecutors.Application().getExitingExecutorService(var0, var1, var3);
   }

   public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor var0) {
      return new MoreExecutors.Application().getExitingScheduledExecutorService(var0);
   }

   public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor var0, long var1, TimeUnit var3) {
      return new MoreExecutors.Application().getExitingScheduledExecutorService(var0, var1, var3);
   }

   @ParametricNullness
   static <T> T invokeAnyImpl(ListeningExecutorService param0, Collection<? extends Callable<T>> param1, boolean param2, long param3, TimeUnit param5) throws InterruptedException, ExecutionException, TimeoutException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokestatic com/google/common/base/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 004: pop
      // 005: aload 5
      // 007: invokestatic com/google/common/base/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 00a: pop
      // 00b: aload 1
      // 00c: invokeinterface java/util/Collection.size ()I 1
      // 011: istore 6
      // 013: iload 6
      // 015: ifle 01e
      // 018: bipush 1
      // 019: istore 10
      // 01b: goto 021
      // 01e: bipush 0
      // 01f: istore 10
      // 021: iload 10
      // 023: invokestatic com/google/common/base/Preconditions.checkArgument (Z)V
      // 026: iload 6
      // 028: invokestatic com/google/common/collect/Lists.newArrayListWithCapacity (I)Ljava/util/ArrayList;
      // 02b: astore 16
      // 02d: invokestatic com/google/common/collect/Queues.newLinkedBlockingQueue ()Ljava/util/concurrent/LinkedBlockingQueue;
      // 030: astore 17
      // 032: aload 5
      // 034: lload 3
      // 035: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 038: lstore 3
      // 039: iload 2
      // 03a: ifeq 049
      // 03d: invokestatic java/lang/System.nanoTime ()J
      // 040: lstore 11
      // 042: goto 04c
      // 045: astore 0
      // 046: goto 17b
      // 049: lconst_0
      // 04a: lstore 11
      // 04c: aload 1
      // 04d: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 052: astore 18
      // 054: aload 16
      // 056: aload 0
      // 057: aload 18
      // 059: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05e: checkcast java/util/concurrent/Callable
      // 061: aload 17
      // 063: invokestatic com/google/common/util/concurrent/MoreExecutors.submitAndAddQueueListener (Lcom/google/common/util/concurrent/ListeningExecutorService;Ljava/util/concurrent/Callable;Ljava/util/concurrent/BlockingQueue;)Lcom/google/common/util/concurrent/ListenableFuture;
      // 066: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 06b: pop
      // 06c: iload 6
      // 06e: bipush 1
      // 06f: isub
      // 070: istore 7
      // 072: aconst_null
      // 073: astore 1
      // 074: bipush 1
      // 075: istore 6
      // 077: aload 17
      // 079: invokeinterface java/util/concurrent/BlockingQueue.poll ()Ljava/lang/Object; 1
      // 07e: checkcast java/util/concurrent/Future
      // 081: astore 15
      // 083: iload 7
      // 085: istore 8
      // 087: iload 6
      // 089: istore 9
      // 08b: aload 15
      // 08d: astore 5
      // 08f: aload 15
      // 091: ifnonnull 129
      // 094: iload 7
      // 096: ifle 0c4
      // 099: iload 7
      // 09b: bipush 1
      // 09c: isub
      // 09d: istore 8
      // 09f: aload 16
      // 0a1: aload 0
      // 0a2: aload 18
      // 0a4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a9: checkcast java/util/concurrent/Callable
      // 0ac: aload 17
      // 0ae: invokestatic com/google/common/util/concurrent/MoreExecutors.submitAndAddQueueListener (Lcom/google/common/util/concurrent/ListeningExecutorService;Ljava/util/concurrent/Callable;Ljava/util/concurrent/BlockingQueue;)Lcom/google/common/util/concurrent/ListenableFuture;
      // 0b1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0b6: pop
      // 0b7: iload 6
      // 0b9: bipush 1
      // 0ba: iadd
      // 0bb: istore 9
      // 0bd: aload 15
      // 0bf: astore 5
      // 0c1: goto 129
      // 0c4: iload 6
      // 0c6: ifne 0da
      // 0c9: aload 1
      // 0ca: astore 0
      // 0cb: aload 1
      // 0cc: ifnonnull 0d8
      // 0cf: new java/util/concurrent/ExecutionException
      // 0d2: astore 0
      // 0d3: aload 0
      // 0d4: aconst_null
      // 0d5: invokespecial java/util/concurrent/ExecutionException.<init> (Ljava/lang/Throwable;)V
      // 0d8: aload 0
      // 0d9: athrow
      // 0da: iload 2
      // 0db: ifeq 115
      // 0de: aload 17
      // 0e0: lload 3
      // 0e1: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 0e4: invokeinterface java/util/concurrent/BlockingQueue.poll (JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object; 4
      // 0e9: checkcast java/util/concurrent/Future
      // 0ec: astore 5
      // 0ee: aload 5
      // 0f0: ifnull 10b
      // 0f3: invokestatic java/lang/System.nanoTime ()J
      // 0f6: lstore 13
      // 0f8: lload 3
      // 0f9: lload 13
      // 0fb: lload 11
      // 0fd: lsub
      // 0fe: lsub
      // 0ff: lstore 3
      // 100: iload 6
      // 102: istore 9
      // 104: lload 13
      // 106: lstore 11
      // 108: goto 12d
      // 10b: new java/util/concurrent/TimeoutException
      // 10e: astore 0
      // 10f: aload 0
      // 110: invokespecial java/util/concurrent/TimeoutException.<init> ()V
      // 113: aload 0
      // 114: athrow
      // 115: aload 17
      // 117: invokeinterface java/util/concurrent/BlockingQueue.take ()Ljava/lang/Object; 1
      // 11c: checkcast java/util/concurrent/Future
      // 11f: astore 5
      // 121: iload 6
      // 123: istore 9
      // 125: iload 7
      // 127: istore 8
      // 129: iload 8
      // 12b: istore 7
      // 12d: iload 9
      // 12f: istore 6
      // 131: aload 5
      // 133: ifnull 178
      // 136: iload 9
      // 138: bipush 1
      // 139: isub
      // 13a: istore 6
      // 13c: aload 5
      // 13e: invokeinterface java/util/concurrent/Future.get ()Ljava/lang/Object; 1
      // 143: astore 1
      // 144: aload 16
      // 146: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 14b: astore 0
      // 14c: aload 0
      // 14d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 152: ifeq 168
      // 155: aload 0
      // 156: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 15b: checkcast java/util/concurrent/Future
      // 15e: bipush 1
      // 15f: invokeinterface java/util/concurrent/Future.cancel (Z)Z 2
      // 164: pop
      // 165: goto 14c
      // 168: aload 1
      // 169: areturn
      // 16a: astore 1
      // 16b: new java/util/concurrent/ExecutionException
      // 16e: dup
      // 16f: aload 1
      // 170: invokespecial java/util/concurrent/ExecutionException.<init> (Ljava/lang/Throwable;)V
      // 173: astore 1
      // 174: goto 178
      // 177: astore 1
      // 178: goto 077
      // 17b: aload 16
      // 17d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 182: astore 1
      // 183: aload 1
      // 184: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 189: ifeq 19f
      // 18c: aload 1
      // 18d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 192: checkcast java/util/concurrent/Future
      // 195: bipush 1
      // 196: invokeinterface java/util/concurrent/Future.cancel (Z)Z 2
      // 19b: pop
      // 19c: goto 183
      // 19f: aload 0
      // 1a0: athrow
   }

   private static boolean isAppEngineWithApiClasses() {
      String var1 = System.getProperty("com.google.appengine.runtime.environment");
      boolean var0 = false;
      if (var1 == null) {
         return false;
      } else {
         try {
            Class.forName("com.google.appengine.api.utils.SystemProperty");
            var1 = (String)Class.forName("com.google.apphosting.api.ApiProxy").getMethod("getCurrentEnvironment").invoke(null);
         } catch (ClassNotFoundException var2) {
            return var0;
         }

         if (var1 != null) {
            var0 = true;
         }

         return var0;
      }
   }

   public static ListeningExecutorService listeningDecorator(ExecutorService var0) {
      if (var0 instanceof ListeningExecutorService) {
         var0 = var0;
      } else if (var0 instanceof ScheduledExecutorService) {
         var0 = new MoreExecutors.ScheduledListeningDecorator((ScheduledExecutorService)var0);
      } else {
         var0 = new MoreExecutors.ListeningDecorator(var0);
      }

      return var0;
   }

   public static ListeningScheduledExecutorService listeningDecorator(ScheduledExecutorService var0) {
      if (var0 instanceof ListeningScheduledExecutorService) {
         var0 = var0;
      } else {
         var0 = new MoreExecutors.ScheduledListeningDecorator(var0);
      }

      return var0;
   }

   public static ListeningExecutorService newDirectExecutorService() {
      return new MoreExecutors.DirectExecutorService();
   }

   public static Executor newSequentialExecutor(Executor var0) {
      return new SequentialExecutor(var0);
   }

   static Thread newThread(String var0, Runnable var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Thread var3 = platformThreadFactory().newThread(var1);

      try {
         var3.setName(var0);
      } catch (SecurityException var2) {
      }

      return var3;
   }

   public static ThreadFactory platformThreadFactory() {
      if (!isAppEngineWithApiClasses()) {
         return Executors.defaultThreadFactory();
      } else {
         try {
            return (ThreadFactory)Class.forName("com.google.appengine.api.ThreadManager").getMethod("currentRequestThreadFactory").invoke(null);
         } catch (IllegalAccessException var1) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", var1);
         } catch (ClassNotFoundException var2) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", var2);
         } catch (NoSuchMethodException var3) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", var3);
         } catch (InvocationTargetException var4) {
            throw Throwables.propagate(var4.getCause());
         }
      }
   }

   static Executor rejectionPropagatingExecutor(Executor var0, AbstractFuture<?> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return var0 == directExecutor() ? var0 : new Executor(var0, var1) {
         final Executor val$delegate;
         final AbstractFuture val$future;

         {
            this.val$delegate = var1;
            this.val$future = var2;
         }

         @Override
         public void execute(Runnable var1) {
            try {
               this.val$delegate.execute(var1);
            } catch (RejectedExecutionException var2) {
               this.val$future.setException(var2);
            }
         }
      };
   }

   static Executor renamingDecorator(Executor var0, Supplier<String> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Executor(var0, var1) {
         final Executor val$executor;
         final Supplier val$nameSupplier;

         {
            this.val$executor = var1;
            this.val$nameSupplier = var2;
         }

         @Override
         public void execute(Runnable var1) {
            this.val$executor.execute(Callables.threadRenaming(var1, this.val$nameSupplier));
         }
      };
   }

   static ExecutorService renamingDecorator(ExecutorService var0, Supplier<String> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new WrappingExecutorService(var0, var1) {
         final Supplier val$nameSupplier;

         {
            this.val$nameSupplier = var2;
         }

         @Override
         protected Runnable wrapTask(Runnable var1) {
            return Callables.threadRenaming(var1, this.val$nameSupplier);
         }

         @Override
         protected <T> Callable<T> wrapTask(Callable<T> var1) {
            return Callables.threadRenaming(var1, this.val$nameSupplier);
         }
      };
   }

   static ScheduledExecutorService renamingDecorator(ScheduledExecutorService var0, Supplier<String> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new WrappingScheduledExecutorService(var0, var1) {
         final Supplier val$nameSupplier;

         {
            this.val$nameSupplier = var2;
         }

         @Override
         protected Runnable wrapTask(Runnable var1) {
            return Callables.threadRenaming(var1, this.val$nameSupplier);
         }

         @Override
         protected <T> Callable<T> wrapTask(Callable<T> var1) {
            return Callables.threadRenaming(var1, this.val$nameSupplier);
         }
      };
   }

   public static boolean shutdownAndAwaitTermination(ExecutorService var0, long var1, TimeUnit var3) {
      var1 = var3.toNanos(var1) / 2L;
      var0.shutdown();

      try {
         if (!var0.awaitTermination(var1, TimeUnit.NANOSECONDS)) {
            var0.shutdownNow();
            var0.awaitTermination(var1, TimeUnit.NANOSECONDS);
         }
      } catch (InterruptedException var4) {
         Thread.currentThread().interrupt();
         var0.shutdownNow();
      }

      return var0.isTerminated();
   }

   private static <T> ListenableFuture<T> submitAndAddQueueListener(ListeningExecutorService var0, Callable<T> var1, BlockingQueue<Future<T>> var2) {
      ListenableFuture var3 = var0.submit(var1);
      var3.addListener(new Runnable(var2, var3) {
         final ListenableFuture val$future;
         final BlockingQueue val$queue;

         {
            this.val$queue = var1;
            this.val$future = var2;
         }

         @Override
         public void run() {
            this.val$queue.add(this.val$future);
         }
      }, directExecutor());
      return var3;
   }

   private static void useDaemonThreadFactory(ThreadPoolExecutor var0) {
      var0.setThreadFactory(new ThreadFactoryBuilder().setDaemon(true).setThreadFactory(var0.getThreadFactory()).build());
   }

   static class Application {
      final void addDelayedShutdownHook(ExecutorService var1, long var2, TimeUnit var4) {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var4);
         String var5 = String.valueOf(var1);
         StringBuilder var6 = new StringBuilder(String.valueOf(var5).length() + 24);
         var6.append("DelayedShutdownHook-for-");
         var6.append(var5);
         this.addShutdownHook(MoreExecutors.newThread(var6.toString(), new Runnable(this, var1, var2, var4) {
            final ExecutorService val$service;
            final long val$terminationTimeout;
            final TimeUnit val$timeUnit;

            {
               this.val$service = var2;
               this.val$terminationTimeout = var3;
               this.val$timeUnit = var5;
            }

            @Override
            public void run() {
               try {
                  this.val$service.shutdown();
                  this.val$service.awaitTermination(this.val$terminationTimeout, this.val$timeUnit);
               } catch (InterruptedException var2) {
               }
            }
         }));
      }

      void addShutdownHook(Thread var1) {
         Runtime.getRuntime().addShutdownHook(var1);
      }

      final ExecutorService getExitingExecutorService(ThreadPoolExecutor var1) {
         return this.getExitingExecutorService(var1, 120L, TimeUnit.SECONDS);
      }

      final ExecutorService getExitingExecutorService(ThreadPoolExecutor var1, long var2, TimeUnit var4) {
         MoreExecutors.useDaemonThreadFactory(var1);
         ExecutorService var5 = Executors.unconfigurableExecutorService(var1);
         this.addDelayedShutdownHook(var1, var2, var4);
         return var5;
      }

      final ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor var1) {
         return this.getExitingScheduledExecutorService(var1, 120L, TimeUnit.SECONDS);
      }

      final ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor var1, long var2, TimeUnit var4) {
         MoreExecutors.useDaemonThreadFactory(var1);
         ScheduledExecutorService var5 = Executors.unconfigurableScheduledExecutorService(var1);
         this.addDelayedShutdownHook(var1, var2, var4);
         return var5;
      }
   }

   private static final class DirectExecutorService extends AbstractListeningExecutorService {
      private final Object lock = new Object();
      private int runningTasks = 0;
      private boolean shutdown = false;

      private DirectExecutorService() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void endTask() {
         Object var2 = this.lock;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label128: {
            int var1;
            try {
               var1 = this.runningTasks - 1;
               this.runningTasks = var1;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label128;
            }

            if (var1 == 0) {
               try {
                  this.lock.notifyAll();
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var24 = false;
                  break label128;
               }
            }

            label117:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var25 = false;
               break label117;
            }
         }

         while (true) {
            Throwable var3 = var10000;

            try {
               // $VF: monitorexit
               throw var3;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var26 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void startTask() {
         Object var1 = this.lock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label92: {
            try {
               if (!this.shutdown) {
                  this.runningTasks++;
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label92;
            }

            label86:
            try {
               RejectedExecutionException var15 = new RejectedExecutionException("Executor already shutdown");
               throw var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label86;
            }
         }

         while (true) {
            Throwable var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
         var1 = var3.toNanos(var1);
         Object var28 = this.lock;
         synchronized (var28){} // $VF: monitorenter 

         Throwable var10000;
         while (true) {
            try {
               if (this.shutdown && this.runningTasks == 0) {
                  // $VF: monitorexit
                  return true;
               }
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break;
            }

            if (var1 <= 0L) {
               try {
                  // $VF: monitorexit
                  return false;
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var29 = false;
                  break;
               }
            } else {
               try {
                  long var4 = System.nanoTime();
                  TimeUnit.NANOSECONDS.timedWait(this.lock, var1);
                  var1 -= System.nanoTime() - var4;
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var30 = false;
                  break;
               }
            }
         }

         while (true) {
            Throwable var6 = var10000;

            try {
               // $VF: monitorexit
               throw var6;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var31 = false;
               continue;
            }
         }
      }

      @Override
      public void execute(Runnable var1) {
         this.startTask();

         try {
            var1.run();
         } finally {
            this.endTask();
         }
      }

      @Override
      public boolean isShutdown() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/util/concurrent/MoreExecutors$DirectExecutorService.lock Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield com/google/common/util/concurrent/MoreExecutors$DirectExecutorService.shutdown Z
         // 0b: istore 1
         // 0c: aload 3
         // 0d: monitorexit
         // 0e: iload 1
         // 0f: ireturn
         // 10: astore 2
         // 11: aload 3
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public boolean isTerminated() {
         Object var2 = this.lock;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label114: {
            boolean var1;
            label113: {
               label112: {
                  try {
                     if (this.shutdown && this.runningTasks == 0) {
                        break label112;
                     }
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var10001 = false;
                     break label114;
                  }

                  var1 = false;
                  break label113;
               }

               var1 = true;
            }

            label103:
            try {
               // $VF: monitorexit
               return var1;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var16 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var3 = var10000;

            try {
               // $VF: monitorexit
               throw var3;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void shutdown() {
         Object var1 = this.lock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               this.shutdown = true;
               if (this.runningTasks == 0) {
                  this.lock.notifyAll();
               }

               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var15 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var16 = false;
               continue;
            }
         }
      }

      @Override
      public List<Runnable> shutdownNow() {
         this.shutdown();
         return Collections.emptyList();
      }
   }

   private static class ListeningDecorator extends AbstractListeningExecutorService {
      private final ExecutorService delegate;

      ListeningDecorator(ExecutorService var1) {
         this.delegate = Preconditions.checkNotNull(var1);
      }

      @Override
      public final boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
         return this.delegate.awaitTermination(var1, var3);
      }

      @Override
      public final void execute(Runnable var1) {
         this.delegate.execute(var1);
      }

      @Override
      public final boolean isShutdown() {
         return this.delegate.isShutdown();
      }

      @Override
      public final boolean isTerminated() {
         return this.delegate.isTerminated();
      }

      @Override
      public final void shutdown() {
         this.delegate.shutdown();
      }

      @Override
      public final List<Runnable> shutdownNow() {
         return this.delegate.shutdownNow();
      }

      @Override
      public final String toString() {
         String var1 = super.toString();
         String var3 = String.valueOf(this.delegate);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 2 + String.valueOf(var3).length());
         var2.append(var1);
         var2.append("[");
         var2.append(var3);
         var2.append("]");
         return var2.toString();
      }
   }

   private static final class ScheduledListeningDecorator extends MoreExecutors.ListeningDecorator implements ListeningScheduledExecutorService {
      final ScheduledExecutorService delegate;

      ScheduledListeningDecorator(ScheduledExecutorService var1) {
         super(var1);
         this.delegate = Preconditions.checkNotNull(var1);
      }

      @Override
      public ListenableScheduledFuture<?> schedule(Runnable var1, long var2, TimeUnit var4) {
         TrustedListenableFutureTask var5 = TrustedListenableFutureTask.create(var1, null);
         return new MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask(var5, this.delegate.schedule(var5, var2, var4));
      }

      @Override
      public <V> ListenableScheduledFuture<V> schedule(Callable<V> var1, long var2, TimeUnit var4) {
         TrustedListenableFutureTask var5 = TrustedListenableFutureTask.create(var1);
         return new MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask<>(var5, this.delegate.schedule(var5, var2, var4));
      }

      @Override
      public ListenableScheduledFuture<?> scheduleAtFixedRate(Runnable var1, long var2, long var4, TimeUnit var6) {
         MoreExecutors.ScheduledListeningDecorator.NeverSuccessfulListenableFutureTask var7 = new MoreExecutors.ScheduledListeningDecorator.NeverSuccessfulListenableFutureTask(
            var1
         );
         return new MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask<>(var7, this.delegate.scheduleAtFixedRate(var7, var2, var4, var6));
      }

      @Override
      public ListenableScheduledFuture<?> scheduleWithFixedDelay(Runnable var1, long var2, long var4, TimeUnit var6) {
         MoreExecutors.ScheduledListeningDecorator.NeverSuccessfulListenableFutureTask var7 = new MoreExecutors.ScheduledListeningDecorator.NeverSuccessfulListenableFutureTask(
            var1
         );
         return new MoreExecutors.ScheduledListeningDecorator.ListenableScheduledTask<>(var7, this.delegate.scheduleWithFixedDelay(var7, var2, var4, var6));
      }

      private static final class ListenableScheduledTask<V>
         extends ForwardingListenableFuture.SimpleForwardingListenableFuture<V>
         implements ListenableScheduledFuture<V> {
         private final ScheduledFuture<?> scheduledDelegate;

         public ListenableScheduledTask(ListenableFuture<V> var1, ScheduledFuture<?> var2) {
            super(var1);
            this.scheduledDelegate = var2;
         }

         @Override
         public boolean cancel(boolean var1) {
            boolean var2 = super.cancel(var1);
            if (var2) {
               this.scheduledDelegate.cancel(var1);
            }

            return var2;
         }

         public int compareTo(Delayed var1) {
            return this.scheduledDelegate.compareTo(var1);
         }

         @Override
         public long getDelay(TimeUnit var1) {
            return this.scheduledDelegate.getDelay(var1);
         }
      }

      private static final class NeverSuccessfulListenableFutureTask extends AbstractFuture.TrustedFuture<Void> implements Runnable {
         private final Runnable delegate;

         public NeverSuccessfulListenableFutureTask(Runnable var1) {
            this.delegate = Preconditions.checkNotNull(var1);
         }

         @Override
         protected String pendingToString() {
            String var2 = String.valueOf(this.delegate);
            StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 7);
            var1.append("task=[");
            var1.append(var2);
            var1.append("]");
            return var1.toString();
         }

         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void run() {
            try {
               this.delegate.run();
            } catch (Throwable var3) {
               this.setException(var3);
               throw Throwables.propagate(var3);
            }
         }
      }
   }
}
