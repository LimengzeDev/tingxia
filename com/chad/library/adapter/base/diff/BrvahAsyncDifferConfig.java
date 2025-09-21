package com.chad.library.adapter.base.diff

import androidx.recyclerview.widget.DiffUtil.ItemCallback
import java.util.concurrent.Executor
import java.util.concurrent.Executors

class BrvahAsyncDifferConfig<T>(mainThreadExecutor: Executor?, backgroundThreadExecutor: Executor, diffCallback: ItemCallback<Any>) {
   public final val backgroundThreadExecutor: Executor
   public final val diffCallback: ItemCallback<Any>
   public final val mainThreadExecutor: Executor?

   init {
      this.mainThreadExecutor = var1;
      this.backgroundThreadExecutor = var2;
      this.diffCallback = var3;
   }

   class Builder<T>(mDiffCallback: ItemCallback<Any>) {
      @JvmStatic
      public BrvahAsyncDifferConfig.Builder.Companion Companion = new BrvahAsyncDifferConfig.Builder.Companion(null);
      @JvmStatic
      private Executor sDiffExecutor;
      @JvmStatic
      private Object sExecutorLock = new Object();

      private final var mBackgroundThreadExecutor: Executor?
      private final val mDiffCallback: ItemCallback<Any>
      private final var mMainThreadExecutor: Executor?

      init {
         this.mDiffCallback = var1;
      }

      public fun build(): BrvahAsyncDifferConfig<Any> {
         label23: {
            if (this.mBackgroundThreadExecutor == null) {
               synchronized (sExecutorLock){} // $VF: monitorenter 

               try {
                  if (sDiffExecutor == null) {
                     sDiffExecutor = Executors.newFixedThreadPool(2);
                  }
               } catch (java.lang.Throwable var3) {
                  // $VF: monitorexit
               }

               // $VF: monitorexit
            }

            var var6: Executor = this.mMainThreadExecutor;
            var var5: Executor = this.mBackgroundThreadExecutor;
            return new BrvahAsyncDifferConfig<>(var6, var5, this.mDiffCallback);
         }
      }

      public fun setBackgroundThreadExecutor(executor: Executor?): com.chad.library.adapter.base.diff.BrvahAsyncDifferConfig.Builder<Any> {
         this.mBackgroundThreadExecutor = var1;
         return this;
      }

      public fun setMainThreadExecutor(executor: Executor?): com.chad.library.adapter.base.diff.BrvahAsyncDifferConfig.Builder<Any> {
         this.mMainThreadExecutor = var1;
         return this;
      }

      companion object Companion private constructor() {
         private final var sDiffExecutor: Executor?
         private final val sExecutorLock: Any

      }
   }
}
