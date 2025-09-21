package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

@ElementTypesAreNonnullByDefault
public final class FakeTimeLimiter implements TimeLimiter {
   @ParametricNullness
   @Override
   public <T> T callUninterruptiblyWithTimeout(Callable<T> var1, long var2, TimeUnit var4) throws ExecutionException {
      return this.callWithTimeout(var1, var2, var4);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @ParametricNullness
   @Override
   public <T> T callWithTimeout(Callable<T> var1, long var2, TimeUnit var4) throws ExecutionException {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var4);

      try {
         try {
            return (T)var1.call();
         } catch (RuntimeException var9) {
            var15 = var9;
         } catch (Exception var10) {
            throw new ExecutionException(var10);
         } catch (Error var11) {
            throw new ExecutionError(var11);
         }
      } catch (Throwable var12) {
         throw new ExecutionException(var12);
      }

      throw new UncheckedExecutionException(var15);
   }

   @Override
   public <T> T newProxy(T var1, Class<T> var2, long var3, TimeUnit var5) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var5);
      return (T)var1;
   }

   @Override
   public void runUninterruptiblyWithTimeout(Runnable var1, long var2, TimeUnit var4) {
      this.runWithTimeout(var1, var2, var4);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void runWithTimeout(Runnable var1, long var2, TimeUnit var4) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var4);

      try {
         try {
            var1.run();
            return;
         } catch (RuntimeException var8) {
            var12 = var8;
         } catch (Error var9) {
            throw new ExecutionError(var9);
         }
      } catch (Throwable var10) {
         throw new UncheckedExecutionException(var10);
      }

      throw new UncheckedExecutionException(var12);
   }
}
