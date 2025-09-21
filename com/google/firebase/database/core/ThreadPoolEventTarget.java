package com.google.firebase.database.core;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class ThreadPoolEventTarget implements EventTarget {
   private final ThreadPoolExecutor executor;

   public ThreadPoolEventTarget(ThreadFactory var1, ThreadInitializer var2) {
      LinkedBlockingQueue var3 = new LinkedBlockingQueue();
      this.executor = new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, var3, new ThreadFactory(this, var1, var2) {
         final ThreadPoolEventTarget this$0;
         final ThreadInitializer val$threadInitializer;
         final ThreadFactory val$wrappedFactory;

         {
            this.this$0 = var1;
            this.val$wrappedFactory = var2;
            this.val$threadInitializer = var3;
         }

         @Override
         public Thread newThread(Runnable var1) {
            Thread var2 = this.val$wrappedFactory.newThread(var1);
            this.val$threadInitializer.setName(var2, "FirebaseDatabaseEventTarget");
            this.val$threadInitializer.setDaemon(var2, true);
            return var2;
         }
      });
   }

   @Override
   public void postEvent(Runnable var1) {
      this.executor.execute(var1);
   }

   @Override
   public void restart() {
      this.executor.setCorePoolSize(1);
   }

   @Override
   public void shutdown() {
      this.executor.setCorePoolSize(0);
   }
}
