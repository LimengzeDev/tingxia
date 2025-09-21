package androidx.core.util;

public final class Pools {
   private Pools() {
   }

   public interface Pool<T> {
      T acquire();

      boolean release(T var1);
   }

   public static class SimplePool<T> implements Pools.Pool<T> {
      private final Object[] mPool;
      private int mPoolSize;

      public SimplePool(int var1) {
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
         int var1 = this.mPoolSize;
         if (var1 > 0) {
            int var2 = var1 - 1;
            Object[] var4 = this.mPool;
            Object var3 = var4[var2];
            var4[var2] = null;
            this.mPoolSize = var1 - 1;
            return (T)var3;
         } else {
            return null;
         }
      }

      @Override
      public boolean release(T var1) {
         if (!this.isInPool((T)var1)) {
            int var2 = this.mPoolSize;
            Object[] var3 = this.mPool;
            if (var2 < var3.length) {
               var3[var2] = var1;
               this.mPoolSize = var2 + 1;
               return true;
            } else {
               return false;
            }
         } else {
            throw new IllegalStateException("Already in the pool!");
         }
      }
   }

   public static class SynchronizedPool<T> extends Pools.SimplePool<T> {
      private final Object mLock = new Object();

      public SynchronizedPool(int var1) {
         super(var1);
      }

      @Override
      public T acquire() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield androidx/core/util/Pools$SynchronizedPool.mLock Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokespecial androidx/core/util/Pools$SimplePool.acquire ()Ljava/lang/Object;
         // 0b: astore 2
         // 0c: aload 1
         // 0d: monitorexit
         // 0e: aload 2
         // 0f: areturn
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: athrow
      }

      @Override
      public boolean release(T param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield androidx/core/util/Pools$SynchronizedPool.mLock Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: aload 1
         // 09: invokespecial androidx/core/util/Pools$SimplePool.release (Ljava/lang/Object;)Z
         // 0c: istore 2
         // 0d: aload 3
         // 0e: monitorexit
         // 0f: iload 2
         // 10: ireturn
         // 11: astore 1
         // 12: aload 3
         // 13: monitorexit
         // 14: aload 1
         // 15: athrow
      }
   }
}
