package top.zibin.luban.io;

import java.util.ArrayDeque;
import java.util.Queue;

abstract class BaseKeyPool<T extends PoolAble> {
   private static final int MAX_SIZE = 20;
   private final Queue<T> keyPool = createQueue(20);

   public static <T> Queue<T> createQueue(int var0) {
      return new ArrayDeque<>(var0);
   }

   abstract T create();

   T get() {
      PoolAble var2 = this.keyPool.poll();
      PoolAble var1 = var2;
      if (var2 == null) {
         var1 = this.create();
      }

      return (T)var1;
   }

   public void offer(T var1) {
      if (this.keyPool.size() < 20) {
         this.keyPool.offer((T)var1);
      }
   }
}
