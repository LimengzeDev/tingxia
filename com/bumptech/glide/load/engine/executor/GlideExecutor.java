package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class GlideExecutor implements ExecutorService {
   private static final String DEFAULT_ANIMATION_EXECUTOR_NAME = "animation";
   private static final String DEFAULT_DISK_CACHE_EXECUTOR_NAME = "disk-cache";
   private static final int DEFAULT_DISK_CACHE_EXECUTOR_THREADS = 1;
   private static final String DEFAULT_SOURCE_EXECUTOR_NAME = "source";
   private static final String DEFAULT_SOURCE_UNLIMITED_EXECUTOR_NAME = "source-unlimited";
   private static final long KEEP_ALIVE_TIME_MS = TimeUnit.SECONDS.toMillis(10L);
   private static final int MAXIMUM_AUTOMATIC_THREAD_COUNT = 4;
   private static final String TAG = "GlideExecutor";
   private static volatile int bestThreadCount;
   private final ExecutorService delegate;

   GlideExecutor(ExecutorService var1) {
      this.delegate = var1;
   }

   public static int calculateBestThreadCount() {
      if (bestThreadCount == 0) {
         bestThreadCount = Math.min(4, RuntimeCompat.availableProcessors());
      }

      return bestThreadCount;
   }

   public static GlideExecutor.Builder newAnimationBuilder() {
      byte var0;
      if (calculateBestThreadCount() >= 4) {
         var0 = 2;
      } else {
         var0 = 1;
      }

      return new GlideExecutor.Builder(true).setThreadCount(var0).setName("animation");
   }

   public static GlideExecutor newAnimationExecutor() {
      return newAnimationBuilder().build();
   }

   @Deprecated
   public static GlideExecutor newAnimationExecutor(int var0, GlideExecutor.UncaughtThrowableStrategy var1) {
      return newAnimationBuilder().setThreadCount(var0).setUncaughtThrowableStrategy(var1).build();
   }

   public static GlideExecutor.Builder newDiskCacheBuilder() {
      return new GlideExecutor.Builder(true).setThreadCount(1).setName("disk-cache");
   }

   public static GlideExecutor newDiskCacheExecutor() {
      return newDiskCacheBuilder().build();
   }

   @Deprecated
   public static GlideExecutor newDiskCacheExecutor(int var0, String var1, GlideExecutor.UncaughtThrowableStrategy var2) {
      return newDiskCacheBuilder().setThreadCount(var0).setName(var1).setUncaughtThrowableStrategy(var2).build();
   }

   @Deprecated
   public static GlideExecutor newDiskCacheExecutor(GlideExecutor.UncaughtThrowableStrategy var0) {
      return newDiskCacheBuilder().setUncaughtThrowableStrategy(var0).build();
   }

   public static GlideExecutor.Builder newSourceBuilder() {
      return new GlideExecutor.Builder(false).setThreadCount(calculateBestThreadCount()).setName("source");
   }

   public static GlideExecutor newSourceExecutor() {
      return newSourceBuilder().build();
   }

   @Deprecated
   public static GlideExecutor newSourceExecutor(int var0, String var1, GlideExecutor.UncaughtThrowableStrategy var2) {
      return newSourceBuilder().setThreadCount(var0).setName(var1).setUncaughtThrowableStrategy(var2).build();
   }

   @Deprecated
   public static GlideExecutor newSourceExecutor(GlideExecutor.UncaughtThrowableStrategy var0) {
      return newSourceBuilder().setUncaughtThrowableStrategy(var0).build();
   }

   public static GlideExecutor newUnlimitedSourceExecutor() {
      return new GlideExecutor(
         new ThreadPoolExecutor(
            0,
            Integer.MAX_VALUE,
            KEEP_ALIVE_TIME_MS,
            TimeUnit.MILLISECONDS,
            new SynchronousQueue<>(),
            new GlideExecutor.DefaultThreadFactory("source-unlimited", GlideExecutor.UncaughtThrowableStrategy.DEFAULT, false)
         )
      );
   }

   @Override
   public boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
      return this.delegate.awaitTermination(var1, var3);
   }

   @Override
   public void execute(Runnable var1) {
      this.delegate.execute(var1);
   }

   @Override
   public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1) throws InterruptedException {
      return this.delegate.invokeAll(var1);
   }

   @Override
   public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) throws InterruptedException {
      return this.delegate.invokeAll(var1, var2, var4);
   }

   @Override
   public <T> T invokeAny(Collection<? extends Callable<T>> var1) throws InterruptedException, ExecutionException {
      return this.delegate.invokeAny(var1);
   }

   @Override
   public <T> T invokeAny(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) throws InterruptedException, ExecutionException, TimeoutException {
      return this.delegate.invokeAny(var1, var2, var4);
   }

   @Override
   public boolean isShutdown() {
      return this.delegate.isShutdown();
   }

   @Override
   public boolean isTerminated() {
      return this.delegate.isTerminated();
   }

   @Override
   public void shutdown() {
      this.delegate.shutdown();
   }

   @Override
   public List<Runnable> shutdownNow() {
      return this.delegate.shutdownNow();
   }

   @Override
   public Future<?> submit(Runnable var1) {
      return this.delegate.submit(var1);
   }

   @Override
   public <T> Future<T> submit(Runnable var1, T var2) {
      return this.delegate.submit(var1, (T)var2);
   }

   @Override
   public <T> Future<T> submit(Callable<T> var1) {
      return this.delegate.submit(var1);
   }

   @Override
   public String toString() {
      return this.delegate.toString();
   }

   public static final class Builder {
      public static final long NO_THREAD_TIMEOUT = 0L;
      private int corePoolSize;
      private int maximumPoolSize;
      private String name;
      private final boolean preventNetworkOperations;
      private long threadTimeoutMillis;
      private GlideExecutor.UncaughtThrowableStrategy uncaughtThrowableStrategy = GlideExecutor.UncaughtThrowableStrategy.DEFAULT;

      Builder(boolean var1) {
         this.preventNetworkOperations = var1;
      }

      public GlideExecutor build() {
         if (!TextUtils.isEmpty(this.name)) {
            ThreadPoolExecutor var2 = new ThreadPoolExecutor(
               this.corePoolSize,
               this.maximumPoolSize,
               this.threadTimeoutMillis,
               TimeUnit.MILLISECONDS,
               new PriorityBlockingQueue<>(),
               new GlideExecutor.DefaultThreadFactory(this.name, this.uncaughtThrowableStrategy, this.preventNetworkOperations)
            );
            if (this.threadTimeoutMillis != 0L) {
               var2.allowCoreThreadTimeOut(true);
            }

            return new GlideExecutor(var2);
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Name must be non-null and non-empty, but given: ");
            var1.append(this.name);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public GlideExecutor.Builder setName(String var1) {
         this.name = var1;
         return this;
      }

      public GlideExecutor.Builder setThreadCount(int var1) {
         this.corePoolSize = var1;
         this.maximumPoolSize = var1;
         return this;
      }

      public GlideExecutor.Builder setThreadTimeoutMillis(long var1) {
         this.threadTimeoutMillis = var1;
         return this;
      }

      public GlideExecutor.Builder setUncaughtThrowableStrategy(GlideExecutor.UncaughtThrowableStrategy var1) {
         this.uncaughtThrowableStrategy = var1;
         return this;
      }
   }

   private static final class DefaultThreadFactory implements ThreadFactory {
      private static final int DEFAULT_PRIORITY = 9;
      private final String name;
      final boolean preventNetworkOperations;
      private int threadNum;
      final GlideExecutor.UncaughtThrowableStrategy uncaughtThrowableStrategy;

      DefaultThreadFactory(String var1, GlideExecutor.UncaughtThrowableStrategy var2, boolean var3) {
         this.name = var1;
         this.uncaughtThrowableStrategy = var2;
         this.preventNetworkOperations = var3;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Thread newThread(Runnable var1) {
         synchronized (this){} // $VF: monitorenter 

         Thread var3;
         try {
            StringBuilder var2 = new StringBuilder();
            var2.append("glide-");
            var2.append(this.name);
            var2.append("-thread-");
            var2.append(this.threadNum);
            var3 = new Thread(this, var1, var2.toString()) {
               final GlideExecutor.DefaultThreadFactory this$0;

               {
                  this.this$0 = var1;
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void run() {
                  Process.setThreadPriority(9);
                  if (this.this$0.preventNetworkOperations) {
                     StrictMode.setThreadPolicy(new android.os.StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                  }

                  try {
                     super.run();
                  } catch (Throwable var3) {
                     this.this$0.uncaughtThrowableStrategy.handle(var3);
                     return;
                  }
               }
            };
            this.threadNum++;
         } finally {
            // $VF: monitorexit
         }

         return var3;
      }
   }

   public interface UncaughtThrowableStrategy {
      GlideExecutor.UncaughtThrowableStrategy DEFAULT;
      GlideExecutor.UncaughtThrowableStrategy IGNORE = new GlideExecutor.UncaughtThrowableStrategy() {
         @Override
         public void handle(Throwable var1) {
         }
      };
      GlideExecutor.UncaughtThrowableStrategy LOG;
      GlideExecutor.UncaughtThrowableStrategy THROW = new GlideExecutor.UncaughtThrowableStrategy() {
         @Override
         public void handle(Throwable var1) {
            if (var1 != null) {
               throw new RuntimeException("Request threw uncaught throwable", var1);
            }
         }
      };

      static {
         GlideExecutor.UncaughtThrowableStrategy var0 = new GlideExecutor.UncaughtThrowableStrategy() {
            @Override
            public void handle(Throwable var1) {
               if (var1 != null && Log.isLoggable("GlideExecutor", 6)) {
                  Log.e("GlideExecutor", "Request threw uncaught throwable", var1);
               }
            }
         };
         LOG = var0;
         DEFAULT = var0;
      }

      void handle(Throwable var1);
   }
}
