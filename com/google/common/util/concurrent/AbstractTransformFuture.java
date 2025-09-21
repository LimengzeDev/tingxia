package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractTransformFuture<I, O, F, T> extends FluentFuture.TrustedFuture<O> implements Runnable {
   @CheckForNull
   F function;
   @CheckForNull
   ListenableFuture<? extends I> inputFuture;

   AbstractTransformFuture(ListenableFuture<? extends I> var1, F var2) {
      this.inputFuture = Preconditions.checkNotNull(var1);
      this.function = Preconditions.checkNotNull((F)var2);
   }

   static <I, O> ListenableFuture<O> create(ListenableFuture<I> var0, Function<? super I, ? extends O> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      AbstractTransformFuture.TransformFuture var3 = new AbstractTransformFuture.TransformFuture(var0, var1);
      var0.addListener(var3, MoreExecutors.rejectionPropagatingExecutor(var2, var3));
      return var3;
   }

   static <I, O> ListenableFuture<O> create(ListenableFuture<I> var0, AsyncFunction<? super I, ? extends O> var1, Executor var2) {
      Preconditions.checkNotNull(var2);
      AbstractTransformFuture.AsyncTransformFuture var3 = new AbstractTransformFuture.AsyncTransformFuture(var0, var1);
      var0.addListener(var3, MoreExecutors.rejectionPropagatingExecutor(var2, var3));
      return var3;
   }

   @Override
   protected final void afterDone() {
      this.maybePropagateCancellationTo(this.inputFuture);
      this.inputFuture = null;
      this.function = null;
   }

   @ParametricNullness
   abstract T doTransform(F var1, @ParametricNullness I var2) throws Exception;

   @CheckForNull
   @Override
   protected String pendingToString() {
      ListenableFuture var1 = this.inputFuture;
      Object var3 = this.function;
      String var2 = super.pendingToString();
      String var6;
      if (var1 != null) {
         String var4 = String.valueOf(var1);
         StringBuilder var5 = new StringBuilder(String.valueOf(var4).length() + 16);
         var5.append("inputFuture=[");
         var5.append(var4);
         var5.append("], ");
         var6 = var5.toString();
      } else {
         var6 = "";
      }

      if (var3 != null) {
         var3 = String.valueOf(var3);
         StringBuilder var10 = new StringBuilder(String.valueOf(var6).length() + 11 + String.valueOf(var3).length());
         var10.append(var6);
         var10.append("function=[");
         var10.append((String)var3);
         var10.append("]");
         return var10.toString();
      } else if (var2 != null) {
         String var7 = String.valueOf(var6);
         var2 = String.valueOf(var2);
         String var8;
         if (var2.length() != 0) {
            var8 = var7.concat(var2);
         } else {
            var8 = new String(var7);
         }

         return var8;
      } else {
         return null;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      ListenableFuture var5 = this.inputFuture;
      Object var4 = this.function;
      boolean var3 = this.isCancelled();
      boolean var2 = true;
      boolean var1;
      if (var5 == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var4 != null) {
         var2 = false;
      }

      if (!(var3 | var1 | var2)) {
         this.inputFuture = null;
         if (var5.isCancelled()) {
            this.setFuture(var5);
         } else {
            try {
               var5 = Futures.getDone(var5);
            } catch (CancellationException var20) {
               this.cancel(false);
               return;
            } catch (ExecutionException var21) {
               this.setException(var21.getCause());
               return;
            } catch (RuntimeException var22) {
               this.setException(var22);
               return;
            } catch (Error var23) {
               this.setException(var23);
               return;
            }

            try {
               var4 = this.doTransform((F)var4, (I)var5);
            } catch (Throwable var19) {
               var4 = var19;

               try {
                  this.setException((Throwable)var4);
               } finally {
                  this.function = null;
               }

               return;
            }

            this.function = null;
            this.setResult((T)var4);
         }
      }
   }

   abstract void setResult(@ParametricNullness T var1);

   private static final class AsyncTransformFuture<I, O>
      extends AbstractTransformFuture<I, O, AsyncFunction<? super I, ? extends O>, ListenableFuture<? extends O>> {
      AsyncTransformFuture(ListenableFuture<? extends I> var1, AsyncFunction<? super I, ? extends O> var2) {
         super(var1, var2);
      }

      ListenableFuture<? extends O> doTransform(AsyncFunction<? super I, ? extends O> var1, @ParametricNullness I var2) throws Exception {
         var2 = var1.apply(var2);
         Preconditions.checkNotNull(var2, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", var1);
         return var2;
      }

      void setResult(ListenableFuture<? extends O> var1) {
         this.setFuture(var1);
      }
   }

   private static final class TransformFuture<I, O> extends AbstractTransformFuture<I, O, Function<? super I, ? extends O>, O> {
      TransformFuture(ListenableFuture<? extends I> var1, Function<? super I, ? extends O> var2) {
         super(var1, var2);
      }

      @ParametricNullness
      O doTransform(Function<? super I, ? extends O> var1, @ParametricNullness I var2) {
         return (O)var1.apply(var2);
      }

      @Override
      void setResult(@ParametricNullness O var1) {
         this.set((O)var1);
      }
   }
}
