package androidx.constraintlayout.core;

final class Pools {
   private static final boolean DEBUG = false;

   private Pools() {
   }

   interface Pool<T> {
      T acquire();

      boolean release(T var1);

      void releaseAll(T[] var1, int var2);
   }

   static class SimplePool<T> implements Pools.Pool<T> {
      private final Object[] mPool;
      private int mPoolSize;

      SimplePool(int var1) {
         if (var1 > 0) {
            this.mPool = new Object[var1];
         } else {
            throw new IllegalArgumentException("The max pool size must be > 0");
         }
      }

      private boolean isInPool(T var1) {
         for (int var2 = 0; var2 < this.mPoolSize; var2++) {
            if (this.mPool[var2] == var1) {
               return true;
            }
         }

         return false;
      }

      @Override
      public T acquire() {
         int var2 = this.mPoolSize;
         if (var2 > 0) {
            int var1 = var2 - 1;
            Object[] var3 = this.mPool;
            Object var4 = var3[var1];
            var3[var1] = null;
            this.mPoolSize = var2 - 1;
            return (T)var4;
         } else {
            return null;
         }
      }

      @Override
      public boolean release(T var1) {
         int var2 = this.mPoolSize;
         Object[] var3 = this.mPool;
         if (var2 < var3.length) {
            var3[var2] = var1;
            this.mPoolSize = var2 + 1;
            return true;
         } else {
            return false;
         }
      }

      @Override
      public void releaseAll(T[] var1, int var2) {
         int var3 = var2;
         if (var2 > var1.length) {
            var3 = var1.length;
         }

         for (int var7 = 0; var7 < var3; var7++) {
            Object var5 = var1[var7];
            int var4 = this.mPoolSize;
            Object[] var6 = this.mPool;
            if (var4 < var6.length) {
               var6[var4] = var5;
               this.mPoolSize = var4 + 1;
            }
         }
      }
   }
}
