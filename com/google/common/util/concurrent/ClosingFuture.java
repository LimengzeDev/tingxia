package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Functions;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Closeable;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@DoNotMock("Use ClosingFuture.from(Futures.immediate*Future)")
public final class ClosingFuture<V> {
   private static final Logger logger = Logger.getLogger(ClosingFuture.class.getName());
   private final ClosingFuture.CloseableList closeables;
   private final FluentFuture<V> future;
   private final AtomicReference<ClosingFuture.State> state = new AtomicReference<>(ClosingFuture.State.OPEN);

   private ClosingFuture(ClosingFuture.AsyncClosingCallable<V> var1, Executor var2) {
      this.closeables = new ClosingFuture.CloseableList();
      Preconditions.checkNotNull(var1);
      TrustedListenableFutureTask var3 = TrustedListenableFutureTask.create(new AsyncCallable<V>(this, var1) {
         final ClosingFuture this$0;
         final ClosingFuture.AsyncClosingCallable val$callable;

         {
            this.this$0 = var1;
            this.val$callable = var2;
         }

         @Override
         public ListenableFuture<V> call() throws Exception {
            ClosingFuture.CloseableList var1 = new ClosingFuture.CloseableList();

            FluentFuture var5;
            try {
               ClosingFuture var2 = this.val$callable.call(var1.closer);
               var2.becomeSubsumedInto(this.this$0.closeables);
               var5 = var2.future;
            } finally {
               this.this$0.closeables.add(var1, MoreExecutors.directExecutor());
            }

            return var5;
         }

         @Override
         public String toString() {
            return this.val$callable.toString();
         }
      });
      var2.execute(var3);
      this.future = var3;
   }

   private ClosingFuture(ClosingFuture.ClosingCallable<V> var1, Executor var2) {
      this.closeables = new ClosingFuture.CloseableList();
      Preconditions.checkNotNull(var1);
      TrustedListenableFutureTask var3 = TrustedListenableFutureTask.create(new Callable<V>(this, var1) {
         final ClosingFuture this$0;
         final ClosingFuture.ClosingCallable val$callable;

         {
            this.this$0 = var1;
            this.val$callable = var2;
         }

         @ParametricNullness
         @Override
         public V call() throws Exception {
            return (V)this.val$callable.call(this.this$0.closeables.closer);
         }

         @Override
         public String toString() {
            return this.val$callable.toString();
         }
      });
      var2.execute(var3);
      this.future = var3;
   }

   private ClosingFuture(ListenableFuture<V> var1) {
      this.closeables = new ClosingFuture.CloseableList();
      this.future = FluentFuture.from(var1);
   }

   private void becomeSubsumedInto(ClosingFuture.CloseableList var1) {
      this.checkAndUpdateState(ClosingFuture.State.OPEN, ClosingFuture.State.SUBSUMED);
      var1.add(this.closeables, MoreExecutors.directExecutor());
   }

   private <X extends Throwable, W extends V> ClosingFuture<V> catchingAsyncMoreGeneric(
      Class<X> var1, ClosingFuture.AsyncClosingFunction<? super X, W> var2, Executor var3
   ) {
      Preconditions.checkNotNull(var2);
      AsyncFunction var4 = new AsyncFunction<X, W>(this, var2) {
         final ClosingFuture this$0;
         final ClosingFuture.AsyncClosingFunction val$fallback;

         {
            this.this$0 = var1;
            this.val$fallback = var2;
         }

         public ListenableFuture<W> apply(X var1) throws Exception {
            return this.this$0.closeables.applyAsyncClosingFunction(this.val$fallback, var1);
         }

         @Override
         public String toString() {
            return this.val$fallback.toString();
         }
      };
      return this.derive(this.future.catchingAsync(var1, var4, var3));
   }

   private <X extends Throwable, W extends V> ClosingFuture<V> catchingMoreGeneric(
      Class<X> var1, ClosingFuture.ClosingFunction<? super X, W> var2, Executor var3
   ) {
      Preconditions.checkNotNull(var2);
      AsyncFunction var4 = new AsyncFunction<X, W>(this, var2) {
         final ClosingFuture this$0;
         final ClosingFuture.ClosingFunction val$fallback;

         {
            this.this$0 = var1;
            this.val$fallback = var2;
         }

         public ListenableFuture<W> apply(X var1) throws Exception {
            return this.this$0.closeables.applyClosingFunction(this.val$fallback, var1);
         }

         @Override
         public String toString() {
            return this.val$fallback.toString();
         }
      };
      return this.derive(this.future.catchingAsync(var1, var4, var3));
   }

   private void checkAndUpdateState(ClosingFuture.State var1, ClosingFuture.State var2) {
      Preconditions.checkState(this.compareAndUpdateState(var1, var2), "Expected state to be %s, but it was %s", var1, var2);
   }

   private void close() {
      logger.log(Level.FINER, "closing {0}", this);
      this.closeables.close();
   }

   private static void closeQuietly(@CheckForNull Closeable var0, Executor var1) {
      if (var0 != null) {
         try {
            Runnable var2 = new Runnable(var0) {
               final Closeable val$closeable;

               {
                  this.val$closeable = var1;
               }

               @Override
               public void run() {
                  Object var1;
                  try {
                     this.val$closeable.close();
                     return;
                  } catch (IOException var2) {
                     var1 = var2;
                  } catch (RuntimeException var3) {
                     var1 = var3;
                  }

                  ClosingFuture.logger.log(Level.WARNING, "thrown by close()", (Throwable)var1);
               }
            };
            var1.execute(var2);
         } catch (RejectedExecutionException var4) {
            Logger var3 = logger;
            if (var3.isLoggable(Level.WARNING)) {
               var3.log(Level.WARNING, String.format("while submitting close to %s; will close inline", var1), (Throwable)var4);
            }

            closeQuietly(var0, MoreExecutors.directExecutor());
         }
      }
   }

   private boolean compareAndUpdateState(ClosingFuture.State var1, ClosingFuture.State var2) {
      return this.state.compareAndSet(var1, var2);
   }

   private <U> ClosingFuture<U> derive(FluentFuture<U> var1) {
      ClosingFuture var2 = new ClosingFuture<>(var1);
      this.becomeSubsumedInto(var2.closeables);
      return var2;
   }

   @Deprecated
   public static <C extends Object & Closeable> ClosingFuture<C> eventuallyClosing(ListenableFuture<C> var0, Executor var1) {
      Preconditions.checkNotNull(var1);
      ClosingFuture var2 = new ClosingFuture(Futures.nonCancellationPropagating(var0));
      Futures.addCallback(var0, new FutureCallback<Closeable>(var2, var1) {
         final Executor val$closingExecutor;
         final ClosingFuture val$closingFuture;

         {
            this.val$closingFuture = var1;
            this.val$closingExecutor = var2;
         }

         @Override
         public void onFailure(Throwable var1) {
         }

         public void onSuccess(@CheckForNull Closeable var1) {
            this.val$closingFuture.closeables.closer.eventuallyClose(var1, this.val$closingExecutor);
         }
      }, MoreExecutors.directExecutor());
      return var2;
   }

   public static <V> ClosingFuture<V> from(ListenableFuture<V> var0) {
      return new ClosingFuture<>(var0);
   }

   private static <C, V extends C> void provideValueAndCloser(ClosingFuture.ValueAndCloserConsumer<C> var0, ClosingFuture<V> var1) {
      var0.accept(new ClosingFuture.ValueAndCloser<>(var1));
   }

   public static <V> ClosingFuture<V> submit(ClosingFuture.ClosingCallable<V> var0, Executor var1) {
      return new ClosingFuture<>(var0, var1);
   }

   public static <V> ClosingFuture<V> submitAsync(ClosingFuture.AsyncClosingCallable<V> var0, Executor var1) {
      return new ClosingFuture<>(var0, var1);
   }

   public static ClosingFuture.Combiner whenAllComplete(ClosingFuture<?> var0, ClosingFuture<?>... var1) {
      return whenAllComplete(Lists.asList(var0, var1));
   }

   public static ClosingFuture.Combiner whenAllComplete(Iterable<? extends ClosingFuture<?>> var0) {
      return new ClosingFuture.Combiner(false, var0);
   }

   public static <V1, V2> ClosingFuture.Combiner2<V1, V2> whenAllSucceed(ClosingFuture<V1> var0, ClosingFuture<V2> var1) {
      return new ClosingFuture.Combiner2<>(var0, var1);
   }

   public static <V1, V2, V3> ClosingFuture.Combiner3<V1, V2, V3> whenAllSucceed(ClosingFuture<V1> var0, ClosingFuture<V2> var1, ClosingFuture<V3> var2) {
      return new ClosingFuture.Combiner3<>(var0, var1, var2);
   }

   public static <V1, V2, V3, V4> ClosingFuture.Combiner4<V1, V2, V3, V4> whenAllSucceed(
      ClosingFuture<V1> var0, ClosingFuture<V2> var1, ClosingFuture<V3> var2, ClosingFuture<V4> var3
   ) {
      return new ClosingFuture.Combiner4<>(var0, var1, var2, var3);
   }

   public static <V1, V2, V3, V4, V5> ClosingFuture.Combiner5<V1, V2, V3, V4, V5> whenAllSucceed(
      ClosingFuture<V1> var0, ClosingFuture<V2> var1, ClosingFuture<V3> var2, ClosingFuture<V4> var3, ClosingFuture<V5> var4
   ) {
      return new ClosingFuture.Combiner5<>(var0, var1, var2, var3, var4);
   }

   public static ClosingFuture.Combiner whenAllSucceed(
      ClosingFuture<?> var0,
      ClosingFuture<?> var1,
      ClosingFuture<?> var2,
      ClosingFuture<?> var3,
      ClosingFuture<?> var4,
      ClosingFuture<?> var5,
      ClosingFuture<?>... var6
   ) {
      return whenAllSucceed(FluentIterable.of(var0, var1, var2, var3, var4, var5).append(var6));
   }

   public static ClosingFuture.Combiner whenAllSucceed(Iterable<? extends ClosingFuture<?>> var0) {
      return new ClosingFuture.Combiner(true, var0);
   }

   public static <V, U> ClosingFuture.AsyncClosingFunction<V, U> withoutCloser(AsyncFunction<V, U> var0) {
      Preconditions.checkNotNull(var0);
      return new ClosingFuture.AsyncClosingFunction<V, U>(var0) {
         final AsyncFunction val$function;

         {
            this.val$function = var1;
         }

         @Override
         public ClosingFuture<U> apply(ClosingFuture.DeferredCloser var1, V var2) throws Exception {
            return ClosingFuture.from(this.val$function.apply(var2));
         }
      };
   }

   public boolean cancel(boolean var1) {
      logger.log(Level.FINER, "cancelling {0}", this);
      var1 = this.future.cancel(var1);
      if (var1) {
         this.close();
      }

      return var1;
   }

   public <X extends Throwable> ClosingFuture<V> catching(Class<X> var1, ClosingFuture.ClosingFunction<? super X, ? extends V> var2, Executor var3) {
      return this.catchingMoreGeneric(var1, var2, var3);
   }

   public <X extends Throwable> ClosingFuture<V> catchingAsync(Class<X> var1, ClosingFuture.AsyncClosingFunction<? super X, ? extends V> var2, Executor var3) {
      return this.catchingAsyncMoreGeneric(var1, var2, var3);
   }

   @Override
   protected void finalize() {
      if (this.state.get().equals(ClosingFuture.State.OPEN)) {
         logger.log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
         this.finishToFuture();
      }
   }

   public FluentFuture<V> finishToFuture() {
      if (this.compareAndUpdateState(ClosingFuture.State.OPEN, ClosingFuture.State.WILL_CLOSE)) {
         logger.log(Level.FINER, "will close {0}", this);
         this.future.addListener(new Runnable(this) {
            final ClosingFuture this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.checkAndUpdateState(ClosingFuture.State.WILL_CLOSE, ClosingFuture.State.CLOSING);
               this.this$0.close();
               this.this$0.checkAndUpdateState(ClosingFuture.State.CLOSING, ClosingFuture.State.CLOSED);
            }
         }, MoreExecutors.directExecutor());
      } else {
         switch (<unrepresentable>.$SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[this.state.get().ordinal()]) {
            case 1:
               throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
            case 2:
               throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
            case 3:
            case 4:
            case 5:
               throw new IllegalStateException("Cannot call finishToFuture() twice");
            case 6:
               throw new AssertionError();
         }
      }

      return this.future;
   }

   public void finishToValueAndCloser(ClosingFuture.ValueAndCloserConsumer<? super V> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      if (!this.compareAndUpdateState(ClosingFuture.State.OPEN, ClosingFuture.State.WILL_CREATE_VALUE_AND_CLOSER)) {
         int var3 = <unrepresentable>.$SwitchMap$com$google$common$util$concurrent$ClosingFuture$State[this.state.get().ordinal()];
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3 && var3 != 4 && var3 != 5) {
                  throw new AssertionError(this.state);
               } else {
                  throw new IllegalStateException("Cannot call finishToValueAndCloser() after calling finishToFuture()");
               }
            } else {
               throw new IllegalStateException("Cannot call finishToValueAndCloser() twice");
            }
         } else {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() after deriving another step");
         }
      } else {
         this.future.addListener(new Runnable(this, var1) {
            final ClosingFuture this$0;
            final ClosingFuture.ValueAndCloserConsumer val$consumer;

            {
               this.this$0 = var1;
               this.val$consumer = var2;
            }

            @Override
            public void run() {
               ClosingFuture.provideValueAndCloser(this.val$consumer, this.this$0);
            }
         }, var2);
      }
   }

   public ListenableFuture<?> statusFuture() {
      return Futures.nonCancellationPropagating(this.future.transform(Functions.constant(null), MoreExecutors.directExecutor()));
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this).add("state", this.state.get()).addValue(this.future).toString();
   }

   public <U> ClosingFuture<U> transform(ClosingFuture.ClosingFunction<? super V, U> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      AsyncFunction var3 = new AsyncFunction<V, U>(this, var1) {
         final ClosingFuture this$0;
         final ClosingFuture.ClosingFunction val$function;

         {
            this.this$0 = var1;
            this.val$function = var2;
         }

         @Override
         public ListenableFuture<U> apply(V var1) throws Exception {
            return this.this$0.closeables.applyClosingFunction(this.val$function, var1);
         }

         @Override
         public String toString() {
            return this.val$function.toString();
         }
      };
      return this.derive(this.future.transformAsync(var3, var2));
   }

   public <U> ClosingFuture<U> transformAsync(ClosingFuture.AsyncClosingFunction<? super V, U> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      AsyncFunction var3 = new AsyncFunction<V, U>(this, var1) {
         final ClosingFuture this$0;
         final ClosingFuture.AsyncClosingFunction val$function;

         {
            this.this$0 = var1;
            this.val$function = var2;
         }

         @Override
         public ListenableFuture<U> apply(V var1) throws Exception {
            return this.this$0.closeables.applyAsyncClosingFunction(this.val$function, var1);
         }

         @Override
         public String toString() {
            return this.val$function.toString();
         }
      };
      return this.derive(this.future.transformAsync(var3, var2));
   }

   CountDownLatch whenClosedCountDown() {
      return this.closeables.whenClosedCountDown();
   }

   public interface AsyncClosingCallable<V> {
      ClosingFuture<V> call(ClosingFuture.DeferredCloser var1) throws Exception;
   }

   public interface AsyncClosingFunction<T, U> {
      ClosingFuture<U> apply(ClosingFuture.DeferredCloser var1, @ParametricNullness T var2) throws Exception;
   }

   private static final class CloseableList extends IdentityHashMap<Closeable, Executor> implements Closeable {
      private volatile boolean closed;
      private final ClosingFuture.DeferredCloser closer = new ClosingFuture.DeferredCloser(this);
      @CheckForNull
      private volatile CountDownLatch whenClosed;

      private CloseableList() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void add(@CheckForNull Closeable var1, Executor var2) {
         Preconditions.checkNotNull(var2);
         if (var1 != null) {
            synchronized (this){} // $VF: monitorenter 

            Throwable var10000;
            label114: {
               try {
                  if (!this.closed) {
                     this.put(var1, var2);
                     // $VF: monitorexit
                     return;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label114;
               }

               try {
                  // $VF: monitorexit
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var16 = false;
                  break label114;
               }

               ClosingFuture.closeQuietly(var1, var2);
               return;
            }

            while (true) {
               Throwable var15 = var10000;

               try {
                  // $VF: monitorexit
                  throw var15;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var17 = false;
                  continue;
               }
            }
         }
      }

      <V, U> FluentFuture<U> applyAsyncClosingFunction(ClosingFuture.AsyncClosingFunction<V, U> var1, @ParametricNullness V var2) throws Exception {
         ClosingFuture.CloseableList var3 = new ClosingFuture.CloseableList();

         try {
            ClosingFuture var6 = var1.apply(var3.closer, var2);
            var6.becomeSubsumedInto(var3);
            var7 = var6.future;
         } finally {
            this.add(var3, MoreExecutors.directExecutor());
         }

         return var7;
      }

      <V, U> ListenableFuture<U> applyClosingFunction(ClosingFuture.ClosingFunction<? super V, U> var1, @ParametricNullness V var2) throws Exception {
         ClosingFuture.CloseableList var3 = new ClosingFuture.CloseableList();

         try {
            var6 = Futures.immediateFuture(var1.apply(var3.closer, var2));
         } finally {
            this.add(var3, MoreExecutors.directExecutor());
         }

         return var6;
      }

      @Override
      public void close() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/util/concurrent/ClosingFuture$CloseableList.closed Z
         // 04: ifeq 08
         // 07: return
         // 08: aload 0
         // 09: monitorenter
         // 0a: aload 0
         // 0b: getfield com/google/common/util/concurrent/ClosingFuture$CloseableList.closed Z
         // 0e: ifeq 14
         // 11: aload 0
         // 12: monitorexit
         // 13: return
         // 14: aload 0
         // 15: bipush 1
         // 16: putfield com/google/common/util/concurrent/ClosingFuture$CloseableList.closed Z
         // 19: aload 0
         // 1a: monitorexit
         // 1b: aload 0
         // 1c: invokevirtual com/google/common/util/concurrent/ClosingFuture$CloseableList.entrySet ()Ljava/util/Set;
         // 1f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
         // 24: astore 2
         // 25: aload 2
         // 26: invokeinterface java/util/Iterator.hasNext ()Z 1
         // 2b: ifeq 50
         // 2e: aload 2
         // 2f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // 34: checkcast java/util/Map$Entry
         // 37: astore 1
         // 38: aload 1
         // 39: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
         // 3e: checkcast java/io/Closeable
         // 41: aload 1
         // 42: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
         // 47: checkcast java/util/concurrent/Executor
         // 4a: invokestatic com/google/common/util/concurrent/ClosingFuture.access$3300 (Ljava/io/Closeable;Ljava/util/concurrent/Executor;)V
         // 4d: goto 25
         // 50: aload 0
         // 51: invokevirtual com/google/common/util/concurrent/ClosingFuture$CloseableList.clear ()V
         // 54: aload 0
         // 55: getfield com/google/common/util/concurrent/ClosingFuture$CloseableList.whenClosed Ljava/util/concurrent/CountDownLatch;
         // 58: ifnull 62
         // 5b: aload 0
         // 5c: getfield com/google/common/util/concurrent/ClosingFuture$CloseableList.whenClosed Ljava/util/concurrent/CountDownLatch;
         // 5f: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
         // 62: return
         // 63: astore 1
         // 64: aload 0
         // 65: monitorexit
         // 66: aload 1
         // 67: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      CountDownLatch whenClosedCountDown() {
         boolean var2 = this.closed;
         boolean var1 = false;
         if (var2) {
            return new CountDownLatch(0);
         } else {
            synchronized (this){} // $VF: monitorenter 

            Throwable var10000;
            label157: {
               try {
                  if (this.closed) {
                     CountDownLatch var25 = new CountDownLatch(0);
                     // $VF: monitorexit
                     return var25;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var10001 = false;
                  break label157;
               }

               label147: {
                  try {
                     if (this.whenClosed != null) {
                        break label147;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var26 = false;
                     break label157;
                  }

                  var1 = true;
               }

               label142:
               try {
                  Preconditions.checkState(var1);
                  CountDownLatch var24 = new CountDownLatch(1);
                  this.whenClosed = var24;
                  // $VF: monitorexit
                  return var24;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var27 = false;
                  break label142;
               }
            }

            while (true) {
               Throwable var3 = var10000;

               try {
                  // $VF: monitorexit
                  throw var3;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var28 = false;
                  continue;
               }
            }
         }
      }
   }

   public interface ClosingCallable<V> {
      @ParametricNullness
      V call(ClosingFuture.DeferredCloser var1) throws Exception;
   }

   public interface ClosingFunction<T, U> {
      @ParametricNullness
      U apply(ClosingFuture.DeferredCloser var1, @ParametricNullness T var2) throws Exception;
   }

   @DoNotMock("Use ClosingFuture.whenAllSucceed() or .whenAllComplete() instead.")
   public static class Combiner {
      private static final Function<ClosingFuture<?>, FluentFuture<?>> INNER_FUTURE = new Function<ClosingFuture<?>, FluentFuture<?>>() {
         public FluentFuture<?> apply(ClosingFuture<?> var1) {
            return var1.future;
         }
      };
      private final boolean allMustSucceed;
      private final ClosingFuture.CloseableList closeables = new ClosingFuture.CloseableList();
      protected final ImmutableList<ClosingFuture<?>> inputs;

      private Combiner(boolean var1, Iterable<? extends ClosingFuture<?>> var2) {
         this.allMustSucceed = var1;
         this.inputs = ImmutableList.copyOf(var2);
         Iterator var3 = var2.iterator();

         while (var3.hasNext()) {
            ((ClosingFuture)var3.next()).becomeSubsumedInto(this.closeables);
         }
      }

      private Futures.FutureCombiner<Object> futureCombiner() {
         Futures.FutureCombiner var1;
         if (this.allMustSucceed) {
            var1 = Futures.whenAllSucceed(this.inputFutures());
         } else {
            var1 = Futures.whenAllComplete(this.inputFutures());
         }

         return var1;
      }

      private ImmutableList<FluentFuture<?>> inputFutures() {
         return FluentIterable.from(this.inputs).transform(INNER_FUTURE).toList();
      }

      public <V> ClosingFuture<V> call(ClosingFuture.Combiner.CombiningCallable<V> var1, Executor var2) {
         Callable var3 = new Callable<V>(this, var1) {
            final ClosingFuture.Combiner this$0;
            final ClosingFuture.Combiner.CombiningCallable val$combiningCallable;

            {
               this.this$0 = var1;
               this.val$combiningCallable = var2;
            }

            @ParametricNullness
            @Override
            public V call() throws Exception {
               return new ClosingFuture.Peeker(this.this$0.inputs).call(this.val$combiningCallable, this.this$0.closeables);
            }

            @Override
            public String toString() {
               return this.val$combiningCallable.toString();
            }
         };
         ClosingFuture var4 = new ClosingFuture(this.futureCombiner().call(var3, var2));
         var4.closeables.add(this.closeables, MoreExecutors.directExecutor());
         return var4;
      }

      public <V> ClosingFuture<V> callAsync(ClosingFuture.Combiner.AsyncCombiningCallable<V> var1, Executor var2) {
         AsyncCallable var3 = new AsyncCallable<V>(this, var1) {
            final ClosingFuture.Combiner this$0;
            final ClosingFuture.Combiner.AsyncCombiningCallable val$combiningCallable;

            {
               this.this$0 = var1;
               this.val$combiningCallable = var2;
            }

            @Override
            public ListenableFuture<V> call() throws Exception {
               return new ClosingFuture.Peeker(this.this$0.inputs).callAsync(this.val$combiningCallable, this.this$0.closeables);
            }

            @Override
            public String toString() {
               return this.val$combiningCallable.toString();
            }
         };
         ClosingFuture var4 = new ClosingFuture(this.futureCombiner().callAsync(var3, var2));
         var4.closeables.add(this.closeables, MoreExecutors.directExecutor());
         return var4;
      }

      public interface AsyncCombiningCallable<V> {
         ClosingFuture<V> call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception;
      }

      public interface CombiningCallable<V> {
         @ParametricNullness
         V call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception;
      }
   }

   public static final class Combiner2<V1, V2> extends ClosingFuture.Combiner {
      private final ClosingFuture<V1> future1;
      private final ClosingFuture<V2> future2;

      private Combiner2(ClosingFuture<V1> var1, ClosingFuture<V2> var2) {
         super(true, ImmutableList.of(var1, var2));
         this.future1 = var1;
         this.future2 = var2;
      }

      public <U> ClosingFuture<U> call(ClosingFuture.Combiner2.ClosingFunction2<V1, V2, U> var1, Executor var2) {
         return this.call(new ClosingFuture.Combiner.CombiningCallable<U>(this, var1) {
            final ClosingFuture.Combiner2 this$0;
            final ClosingFuture.Combiner2.ClosingFunction2 val$function;

            {
               this.this$0 = var1;
               this.val$function = var2;
            }

            @ParametricNullness
            @Override
            public U call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception {
               return (U)this.val$function.apply(var1, var2.getDone(this.this$0.future1), var2.getDone(this.this$0.future2));
            }

            @Override
            public String toString() {
               return this.val$function.toString();
            }
         }, var2);
      }

      public <U> ClosingFuture<U> callAsync(ClosingFuture.Combiner2.AsyncClosingFunction2<V1, V2, U> var1, Executor var2) {
         return this.callAsync(new ClosingFuture.Combiner.AsyncCombiningCallable<U>(this, var1) {
            final ClosingFuture.Combiner2 this$0;
            final ClosingFuture.Combiner2.AsyncClosingFunction2 val$function;

            {
               this.this$0 = var1;
               this.val$function = var2;
            }

            @Override
            public ClosingFuture<U> call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception {
               return this.val$function.apply(var1, var2.getDone(this.this$0.future1), var2.getDone(this.this$0.future2));
            }

            @Override
            public String toString() {
               return this.val$function.toString();
            }
         }, var2);
      }

      public interface AsyncClosingFunction2<V1, V2, U> {
         ClosingFuture<U> apply(ClosingFuture.DeferredCloser var1, @ParametricNullness V1 var2, @ParametricNullness V2 var3) throws Exception;
      }

      public interface ClosingFunction2<V1, V2, U> {
         @ParametricNullness
         U apply(ClosingFuture.DeferredCloser var1, @ParametricNullness V1 var2, @ParametricNullness V2 var3) throws Exception;
      }
   }

   public static final class Combiner3<V1, V2, V3> extends ClosingFuture.Combiner {
      private final ClosingFuture<V1> future1;
      private final ClosingFuture<V2> future2;
      private final ClosingFuture<V3> future3;

      private Combiner3(ClosingFuture<V1> var1, ClosingFuture<V2> var2, ClosingFuture<V3> var3) {
         super(true, ImmutableList.of(var1, var2, var3));
         this.future1 = var1;
         this.future2 = var2;
         this.future3 = var3;
      }

      public <U> ClosingFuture<U> call(ClosingFuture.Combiner3.ClosingFunction3<V1, V2, V3, U> var1, Executor var2) {
         return this.call(new ClosingFuture.Combiner.CombiningCallable<U>(this, var1) {
            final ClosingFuture.Combiner3 this$0;
            final ClosingFuture.Combiner3.ClosingFunction3 val$function;

            {
               this.this$0 = var1;
               this.val$function = var2;
            }

            @ParametricNullness
            @Override
            public U call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception {
               return (U)this.val$function.apply(var1, var2.getDone(this.this$0.future1), var2.getDone(this.this$0.future2), var2.getDone(this.this$0.future3));
            }

            @Override
            public String toString() {
               return this.val$function.toString();
            }
         }, var2);
      }

      public <U> ClosingFuture<U> callAsync(ClosingFuture.Combiner3.AsyncClosingFunction3<V1, V2, V3, U> var1, Executor var2) {
         return this.callAsync(new ClosingFuture.Combiner.AsyncCombiningCallable<U>(this, var1) {
            final ClosingFuture.Combiner3 this$0;
            final ClosingFuture.Combiner3.AsyncClosingFunction3 val$function;

            {
               this.this$0 = var1;
               this.val$function = var2;
            }

            @Override
            public ClosingFuture<U> call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception {
               return this.val$function.apply(var1, var2.getDone(this.this$0.future1), var2.getDone(this.this$0.future2), var2.getDone(this.this$0.future3));
            }

            @Override
            public String toString() {
               return this.val$function.toString();
            }
         }, var2);
      }

      public interface AsyncClosingFunction3<V1, V2, V3, U> {
         ClosingFuture<U> apply(ClosingFuture.DeferredCloser var1, @ParametricNullness V1 var2, @ParametricNullness V2 var3, @ParametricNullness V3 var4) throws Exception;
      }

      public interface ClosingFunction3<V1, V2, V3, U> {
         @ParametricNullness
         U apply(ClosingFuture.DeferredCloser var1, @ParametricNullness V1 var2, @ParametricNullness V2 var3, @ParametricNullness V3 var4) throws Exception;
      }
   }

   public static final class Combiner4<V1, V2, V3, V4> extends ClosingFuture.Combiner {
      private final ClosingFuture<V1> future1;
      private final ClosingFuture<V2> future2;
      private final ClosingFuture<V3> future3;
      private final ClosingFuture<V4> future4;

      private Combiner4(ClosingFuture<V1> var1, ClosingFuture<V2> var2, ClosingFuture<V3> var3, ClosingFuture<V4> var4) {
         super(true, ImmutableList.of(var1, var2, var3, var4));
         this.future1 = var1;
         this.future2 = var2;
         this.future3 = var3;
         this.future4 = var4;
      }

      public <U> ClosingFuture<U> call(ClosingFuture.Combiner4.ClosingFunction4<V1, V2, V3, V4, U> var1, Executor var2) {
         return this.call(
            new ClosingFuture.Combiner.CombiningCallable<U>(this, var1) {
               final ClosingFuture.Combiner4 this$0;
               final ClosingFuture.Combiner4.ClosingFunction4 val$function;

               {
                  this.this$0 = var1;
                  this.val$function = var2;
               }

               @ParametricNullness
               @Override
               public U call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception {
                  return (U)this.val$function
                     .apply(
                        var1,
                        var2.getDone(this.this$0.future1),
                        var2.getDone(this.this$0.future2),
                        var2.getDone(this.this$0.future3),
                        var2.getDone(this.this$0.future4)
                     );
               }

               @Override
               public String toString() {
                  return this.val$function.toString();
               }
            },
            var2
         );
      }

      public <U> ClosingFuture<U> callAsync(ClosingFuture.Combiner4.AsyncClosingFunction4<V1, V2, V3, V4, U> var1, Executor var2) {
         return this.callAsync(
            new ClosingFuture.Combiner.AsyncCombiningCallable<U>(this, var1) {
               final ClosingFuture.Combiner4 this$0;
               final ClosingFuture.Combiner4.AsyncClosingFunction4 val$function;

               {
                  this.this$0 = var1;
                  this.val$function = var2;
               }

               @Override
               public ClosingFuture<U> call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception {
                  return this.val$function
                     .apply(
                        var1,
                        var2.getDone(this.this$0.future1),
                        var2.getDone(this.this$0.future2),
                        var2.getDone(this.this$0.future3),
                        var2.getDone(this.this$0.future4)
                     );
               }

               @Override
               public String toString() {
                  return this.val$function.toString();
               }
            },
            var2
         );
      }

      public interface AsyncClosingFunction4<V1, V2, V3, V4, U> {
         ClosingFuture<U> apply(
            ClosingFuture.DeferredCloser var1,
            @ParametricNullness V1 var2,
            @ParametricNullness V2 var3,
            @ParametricNullness V3 var4,
            @ParametricNullness V4 var5
         ) throws Exception;
      }

      public interface ClosingFunction4<V1, V2, V3, V4, U> {
         @ParametricNullness
         U apply(
            ClosingFuture.DeferredCloser var1,
            @ParametricNullness V1 var2,
            @ParametricNullness V2 var3,
            @ParametricNullness V3 var4,
            @ParametricNullness V4 var5
         ) throws Exception;
      }
   }

   public static final class Combiner5<V1, V2, V3, V4, V5> extends ClosingFuture.Combiner {
      private final ClosingFuture<V1> future1;
      private final ClosingFuture<V2> future2;
      private final ClosingFuture<V3> future3;
      private final ClosingFuture<V4> future4;
      private final ClosingFuture<V5> future5;

      private Combiner5(ClosingFuture<V1> var1, ClosingFuture<V2> var2, ClosingFuture<V3> var3, ClosingFuture<V4> var4, ClosingFuture<V5> var5) {
         super(true, ImmutableList.of(var1, var2, var3, var4, var5));
         this.future1 = var1;
         this.future2 = var2;
         this.future3 = var3;
         this.future4 = var4;
         this.future5 = var5;
      }

      public <U> ClosingFuture<U> call(ClosingFuture.Combiner5.ClosingFunction5<V1, V2, V3, V4, V5, U> var1, Executor var2) {
         return this.call(
            new ClosingFuture.Combiner.CombiningCallable<U>(this, var1) {
               final ClosingFuture.Combiner5 this$0;
               final ClosingFuture.Combiner5.ClosingFunction5 val$function;

               {
                  this.this$0 = var1;
                  this.val$function = var2;
               }

               @ParametricNullness
               @Override
               public U call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception {
                  return (U)this.val$function
                     .apply(
                        var1,
                        var2.getDone(this.this$0.future1),
                        var2.getDone(this.this$0.future2),
                        var2.getDone(this.this$0.future3),
                        var2.getDone(this.this$0.future4),
                        var2.getDone(this.this$0.future5)
                     );
               }

               @Override
               public String toString() {
                  return this.val$function.toString();
               }
            },
            var2
         );
      }

      public <U> ClosingFuture<U> callAsync(ClosingFuture.Combiner5.AsyncClosingFunction5<V1, V2, V3, V4, V5, U> var1, Executor var2) {
         return this.callAsync(
            new ClosingFuture.Combiner.AsyncCombiningCallable<U>(this, var1) {
               final ClosingFuture.Combiner5 this$0;
               final ClosingFuture.Combiner5.AsyncClosingFunction5 val$function;

               {
                  this.this$0 = var1;
                  this.val$function = var2;
               }

               @Override
               public ClosingFuture<U> call(ClosingFuture.DeferredCloser var1, ClosingFuture.Peeker var2) throws Exception {
                  return this.val$function
                     .apply(
                        var1,
                        var2.getDone(this.this$0.future1),
                        var2.getDone(this.this$0.future2),
                        var2.getDone(this.this$0.future3),
                        var2.getDone(this.this$0.future4),
                        var2.getDone(this.this$0.future5)
                     );
               }

               @Override
               public String toString() {
                  return this.val$function.toString();
               }
            },
            var2
         );
      }

      public interface AsyncClosingFunction5<V1, V2, V3, V4, V5, U> {
         ClosingFuture<U> apply(
            ClosingFuture.DeferredCloser var1,
            @ParametricNullness V1 var2,
            @ParametricNullness V2 var3,
            @ParametricNullness V3 var4,
            @ParametricNullness V4 var5,
            @ParametricNullness V5 var6
         ) throws Exception;
      }

      public interface ClosingFunction5<V1, V2, V3, V4, V5, U> {
         @ParametricNullness
         U apply(
            ClosingFuture.DeferredCloser var1,
            @ParametricNullness V1 var2,
            @ParametricNullness V2 var3,
            @ParametricNullness V3 var4,
            @ParametricNullness V4 var5,
            @ParametricNullness V5 var6
         ) throws Exception;
      }
   }

   public static final class DeferredCloser {
      private final ClosingFuture.CloseableList list;

      DeferredCloser(ClosingFuture.CloseableList var1) {
         this.list = var1;
      }

      @ParametricNullness
      public <C extends Object & Closeable> C eventuallyClose(@ParametricNullness C var1, Executor var2) {
         Preconditions.checkNotNull(var2);
         if (var1 != null) {
            this.list.add((Closeable)var1, var2);
         }

         return (C)var1;
      }
   }

   public static final class Peeker {
      private volatile boolean beingCalled;
      private final ImmutableList<ClosingFuture<?>> futures;

      private Peeker(ImmutableList<ClosingFuture<?>> var1) {
         this.futures = Preconditions.checkNotNull(var1);
      }

      @ParametricNullness
      private <V> V call(ClosingFuture.Combiner.CombiningCallable<V> var1, ClosingFuture.CloseableList var2) throws Exception {
         this.beingCalled = true;
         ClosingFuture.CloseableList var3 = new ClosingFuture.CloseableList();

         try {
            var6 = var1.call(var3.closer, this);
         } finally {
            var2.add(var3, MoreExecutors.directExecutor());
            this.beingCalled = false;
         }

         return (V)var6;
      }

      private <V> FluentFuture<V> callAsync(ClosingFuture.Combiner.AsyncCombiningCallable<V> var1, ClosingFuture.CloseableList var2) throws Exception {
         this.beingCalled = true;
         ClosingFuture.CloseableList var3 = new ClosingFuture.CloseableList();

         try {
            ClosingFuture var6 = var1.call(var3.closer, this);
            var6.becomeSubsumedInto(var2);
            var7 = var6.future;
         } finally {
            var2.add(var3, MoreExecutors.directExecutor());
            this.beingCalled = false;
         }

         return var7;
      }

      @ParametricNullness
      public final <D> D getDone(ClosingFuture<D> var1) throws ExecutionException {
         Preconditions.checkState(this.beingCalled);
         Preconditions.checkArgument(this.futures.contains(var1));
         return Futures.getDone((Future<D>)var1.future);
      }
   }

   static enum State {
      CLOSED,
      CLOSING,
      OPEN,
      SUBSUMED,
      WILL_CLOSE,
      WILL_CREATE_VALUE_AND_CLOSER;
      private static final ClosingFuture.State[] $VALUES = $values();
   }

   public static final class ValueAndCloser<V> {
      private final ClosingFuture<? extends V> closingFuture;

      ValueAndCloser(ClosingFuture<? extends V> var1) {
         this.closingFuture = Preconditions.checkNotNull(var1);
      }

      public void closeAsync() {
         this.closingFuture.close();
      }

      @ParametricNullness
      public V get() throws ExecutionException {
         return Futures.getDone((Future<V>)this.closingFuture.future);
      }
   }

   public interface ValueAndCloserConsumer<V> {
      void accept(ClosingFuture.ValueAndCloser<V> var1);
   }
}
