package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

@ElementTypesAreNonnullByDefault
class ImmediateFuture<V> implements ListenableFuture<V> {
   static final ListenableFuture<?> NULL = new ImmediateFuture(null);
   private static final Logger log = Logger.getLogger(ImmediateFuture.class.getName());
   @ParametricNullness
   private final V value;

   ImmediateFuture(@ParametricNullness V var1) {
      this.value = (V)var1;
   }

   @Override
   public void addListener(Runnable var1, Executor var2) {
      Preconditions.checkNotNull(var1, "Runnable was null.");
      Preconditions.checkNotNull(var2, "Executor was null.");

      try {
         var2.execute(var1);
      } catch (RuntimeException var7) {
         Logger var3 = log;
         Level var5 = Level.SEVERE;
         String var8 = String.valueOf(var1);
         String var9 = String.valueOf(var2);
         StringBuilder var6 = new StringBuilder(String.valueOf(var8).length() + 57 + String.valueOf(var9).length());
         var6.append("RuntimeException while executing runnable ");
         var6.append(var8);
         var6.append(" with executor ");
         var6.append(var9);
         var3.log(var5, var6.toString(), (Throwable)var7);
      }
   }

   @Override
   public boolean cancel(boolean var1) {
      return false;
   }

   @ParametricNullness
   @Override
   public V get() {
      return this.value;
   }

   @ParametricNullness
   @Override
   public V get(long var1, TimeUnit var3) throws ExecutionException {
      Preconditions.checkNotNull(var3);
      return this.get();
   }

   @Override
   public boolean isCancelled() {
      return false;
   }

   @Override
   public boolean isDone() {
      return true;
   }

   @Override
   public String toString() {
      String var1 = super.toString();
      String var3 = String.valueOf(this.value);
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 27 + String.valueOf(var3).length());
      var2.append(var1);
      var2.append("[status=SUCCESS, result=[");
      var2.append(var3);
      var2.append("]]");
      return var2.toString();
   }

   static final class ImmediateCancelledFuture<V> extends AbstractFuture.TrustedFuture<V> {
      ImmediateCancelledFuture() {
         this.cancel(false);
      }
   }

   static final class ImmediateFailedFuture<V> extends AbstractFuture.TrustedFuture<V> {
      ImmediateFailedFuture(Throwable var1) {
         this.setException(var1);
      }
   }
}
