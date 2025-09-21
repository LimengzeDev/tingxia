package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

@ElementTypesAreNonnullByDefault
public final class JdkFutureAdapters {
   private JdkFutureAdapters() {
   }

   public static <V> ListenableFuture<V> listenInPoolThread(Future<V> var0) {
      return (ListenableFuture<V>)(var0 instanceof ListenableFuture ? (ListenableFuture)var0 : new JdkFutureAdapters.ListenableFutureAdapter<>(var0));
   }

   public static <V> ListenableFuture<V> listenInPoolThread(Future<V> var0, Executor var1) {
      Preconditions.checkNotNull(var1);
      return (ListenableFuture<V>)(var0 instanceof ListenableFuture ? (ListenableFuture)var0 : new JdkFutureAdapters.ListenableFutureAdapter<>(var0, var1));
   }

   private static class ListenableFutureAdapter<V> extends ForwardingFuture<V> implements ListenableFuture<V> {
      private static final Executor defaultAdapterExecutor;
      private static final ThreadFactory threadFactory;
      private final Executor adapterExecutor;
      private final Future<V> delegate;
      private final ExecutionList executionList = new ExecutionList();
      private final AtomicBoolean hasListeners = new AtomicBoolean(false);

      static {
         ThreadFactory var0 = new ThreadFactoryBuilder().setDaemon(true).setNameFormat("ListenableFutureAdapter-thread-%d").build();
         threadFactory = var0;
         defaultAdapterExecutor = Executors.newCachedThreadPool(var0);
      }

      ListenableFutureAdapter(Future<V> var1) {
         this(var1, defaultAdapterExecutor);
      }

      ListenableFutureAdapter(Future<V> var1, Executor var2) {
         this.delegate = Preconditions.checkNotNull(var1);
         this.adapterExecutor = Preconditions.checkNotNull(var2);
      }

      @Override
      public void addListener(Runnable var1, Executor var2) {
         this.executionList.add(var1, var2);
         if (this.hasListeners.compareAndSet(false, true)) {
            if (this.delegate.isDone()) {
               this.executionList.execute();
               return;
            }

            this.adapterExecutor.execute(new Runnable(this) {
               final JdkFutureAdapters.ListenableFutureAdapter this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  label16:
                  try {
                     Uninterruptibles.getUninterruptibly(this.this$0.delegate);
                  } finally {
                     break label16;
                  }

                  this.this$0.executionList.execute();
               }
            });
         }
      }

      @Override
      protected Future<V> delegate() {
         return this.delegate;
      }
   }
}
