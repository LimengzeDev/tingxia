package io.objectbox.internal;

import io.objectbox.BoxStore;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ObjectBoxThreadPool extends ThreadPoolExecutor {
   private final BoxStore boxStore;

   public ObjectBoxThreadPool(BoxStore var1) {
      super(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue<>(), new ObjectBoxThreadPool.ObjectBoxThreadFactory());
      this.boxStore = var1;
   }

   @Override
   protected void afterExecute(Runnable var1, Throwable var2) {
      super.afterExecute(var1, var2);
      this.boxStore.closeThreadResources();
   }

   static class ObjectBoxThreadFactory implements ThreadFactory {
      private static final AtomicInteger POOL_COUNT = new AtomicInteger();
      private final ThreadGroup group;
      private final String namePrefix;
      private final AtomicInteger threadCount;

      ObjectBoxThreadFactory() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ObjectBox-");
         var1.append(POOL_COUNT.incrementAndGet());
         var1.append("-Thread-");
         this.namePrefix = var1.toString();
         this.threadCount = new AtomicInteger();
         SecurityManager var2 = System.getSecurityManager();
         ThreadGroup var3;
         if (var2 != null) {
            var3 = var2.getThreadGroup();
         } else {
            var3 = Thread.currentThread().getThreadGroup();
         }

         this.group = var3;
      }

      @Override
      public Thread newThread(Runnable var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.namePrefix);
         var2.append(this.threadCount.incrementAndGet());
         String var4 = var2.toString();
         Thread var3 = new Thread(this.group, var1, var4);
         if (var3.getPriority() != 5) {
            var3.setPriority(5);
         }

         if (var3.isDaemon()) {
            var3.setDaemon(false);
         }

         return var3;
      }
   }
}
