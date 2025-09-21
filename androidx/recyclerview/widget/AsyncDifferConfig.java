package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class AsyncDifferConfig<T> {
   private final Executor mBackgroundThreadExecutor;
   private final DiffUtil.ItemCallback<T> mDiffCallback;
   private final Executor mMainThreadExecutor;

   AsyncDifferConfig(Executor var1, Executor var2, DiffUtil.ItemCallback<T> var3) {
      this.mMainThreadExecutor = var1;
      this.mBackgroundThreadExecutor = var2;
      this.mDiffCallback = var3;
   }

   public Executor getBackgroundThreadExecutor() {
      return this.mBackgroundThreadExecutor;
   }

   public DiffUtil.ItemCallback<T> getDiffCallback() {
      return this.mDiffCallback;
   }

   public Executor getMainThreadExecutor() {
      return this.mMainThreadExecutor;
   }

   public static final class Builder<T> {
      private static Executor sDiffExecutor;
      private static final Object sExecutorLock = new Object();
      private Executor mBackgroundThreadExecutor;
      private final DiffUtil.ItemCallback<T> mDiffCallback;
      private Executor mMainThreadExecutor;

      public Builder(DiffUtil.ItemCallback<T> var1) {
         this.mDiffCallback = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public AsyncDifferConfig<T> build() {
         if (this.mBackgroundThreadExecutor == null) {
            Object var1 = sExecutorLock;
            synchronized (var1){} // $VF: monitorenter 

            label125: {
               Throwable var10000;
               label118: {
                  try {
                     if (sDiffExecutor == null) {
                        sDiffExecutor = Executors.newFixedThreadPool(2);
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var10001 = false;
                     break label118;
                  }

                  label115:
                  try {
                     // $VF: monitorexit
                     break label125;
                  } catch (Throwable var13) {
                     var10000 = var13;
                     boolean var15 = false;
                     break label115;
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

            this.mBackgroundThreadExecutor = sDiffExecutor;
         }

         return new AsyncDifferConfig<>(this.mMainThreadExecutor, this.mBackgroundThreadExecutor, this.mDiffCallback);
      }

      public AsyncDifferConfig.Builder<T> setBackgroundThreadExecutor(Executor var1) {
         this.mBackgroundThreadExecutor = var1;
         return this;
      }

      public AsyncDifferConfig.Builder<T> setMainThreadExecutor(Executor var1) {
         this.mMainThreadExecutor = var1;
         return this;
      }
   }
}
