package com.luck.picture.lib.thread;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class PictureThreadUtils {
   private static final int CPU_COUNT = Runtime.getRuntime().availableProcessors();
   private static final Handler HANDLER = new Handler(Looper.getMainLooper());
   private static final Map<PictureThreadUtils.Task, ExecutorService> TASK_POOL_MAP = new ConcurrentHashMap<>();
   private static final Timer TIMER = new Timer();
   private static final byte TYPE_CACHED = -2;
   private static final byte TYPE_CPU = -8;
   private static final byte TYPE_IO = -4;
   private static final Map<Integer, Map<Integer, ExecutorService>> TYPE_PRIORITY_POOLS = new HashMap<>();
   private static final byte TYPE_SINGLE = -1;
   private static Executor sDeliver;

   public static void cancel(PictureThreadUtils.Task var0) {
      if (var0 != null) {
         var0.cancel();
      }
   }

   public static void cancel(List<PictureThreadUtils.Task> var0) {
      if (var0 != null && var0.size() != 0) {
         for (PictureThreadUtils.Task var1 : var0) {
            if (var1 != null) {
               var1.cancel();
            }
         }
      }
   }

   public static void cancel(ExecutorService var0) {
      if (var0 instanceof PictureThreadUtils.ThreadPoolExecutor4Util) {
         for (Entry var1 : TASK_POOL_MAP.entrySet()) {
            if (var1.getValue() == var0) {
               cancel((PictureThreadUtils.Task)var1.getKey());
            }
         }
      } else {
         Log.e("ThreadUtils", "The executorService is not ThreadUtils's pool.");
      }
   }

   public static void cancel(PictureThreadUtils.Task... var0) {
      if (var0 != null && var0.length != 0) {
         for (PictureThreadUtils.Task var3 : var0) {
            if (var3 != null) {
               var3.cancel();
            }
         }
      }
   }

   private static <T> void execute(ExecutorService var0, PictureThreadUtils.Task<T> var1) {
      execute(var0, var1, 0L, 0L, null);
   }

   private static <T> void execute(ExecutorService param0, PictureThreadUtils.Task<T> param1, long param2, long param4, TimeUnit param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/luck/picture/lib/thread/PictureThreadUtils.TASK_POOL_MAP Ljava/util/Map;
      // 03: astore 7
      // 05: aload 7
      // 07: monitorenter
      // 08: aload 7
      // 0a: aload 1
      // 0b: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 10: ifnull 1f
      // 13: ldc "ThreadUtils"
      // 15: ldc "Task can only be executed once."
      // 17: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 1a: pop
      // 1b: aload 7
      // 1d: monitorexit
      // 1e: return
      // 1f: aload 7
      // 21: aload 1
      // 22: aload 0
      // 23: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 28: pop
      // 29: aload 7
      // 2b: monitorexit
      // 2c: lload 4
      // 2e: lconst_0
      // 2f: lcmp
      // 30: ifne 5d
      // 33: lload 2
      // 34: lconst_0
      // 35: lcmp
      // 36: ifne 43
      // 39: aload 0
      // 3a: aload 1
      // 3b: invokeinterface java/util/concurrent/ExecutorService.execute (Ljava/lang/Runnable;)V 2
      // 40: goto 80
      // 43: new com/luck/picture/lib/thread/PictureThreadUtils$1
      // 46: dup
      // 47: aload 0
      // 48: aload 1
      // 49: invokespecial com/luck/picture/lib/thread/PictureThreadUtils$1.<init> (Ljava/util/concurrent/ExecutorService;Lcom/luck/picture/lib/thread/PictureThreadUtils$Task;)V
      // 4c: astore 0
      // 4d: getstatic com/luck/picture/lib/thread/PictureThreadUtils.TIMER Ljava/util/Timer;
      // 50: aload 0
      // 51: aload 6
      // 53: lload 2
      // 54: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 57: invokevirtual java/util/Timer.schedule (Ljava/util/TimerTask;J)V
      // 5a: goto 80
      // 5d: aload 1
      // 5e: bipush 1
      // 5f: invokestatic com/luck/picture/lib/thread/PictureThreadUtils$Task.access$000 (Lcom/luck/picture/lib/thread/PictureThreadUtils$Task;Z)V
      // 62: new com/luck/picture/lib/thread/PictureThreadUtils$2
      // 65: dup
      // 66: aload 0
      // 67: aload 1
      // 68: invokespecial com/luck/picture/lib/thread/PictureThreadUtils$2.<init> (Ljava/util/concurrent/ExecutorService;Lcom/luck/picture/lib/thread/PictureThreadUtils$Task;)V
      // 6b: astore 0
      // 6c: getstatic com/luck/picture/lib/thread/PictureThreadUtils.TIMER Ljava/util/Timer;
      // 6f: aload 0
      // 70: aload 6
      // 72: lload 2
      // 73: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 76: aload 6
      // 78: lload 4
      // 7a: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 7d: invokevirtual java/util/Timer.scheduleAtFixedRate (Ljava/util/TimerTask;JJ)V
      // 80: return
      // 81: astore 0
      // 82: aload 7
      // 84: monitorexit
      // 85: aload 0
      // 86: athrow
   }

   private static <T> void executeAtFixedRate(ExecutorService var0, PictureThreadUtils.Task<T> var1, long var2, long var4, TimeUnit var6) {
      execute(var0, var1, var2, var4, var6);
   }

   public static <T> void executeByCached(PictureThreadUtils.Task<T> var0) {
      execute(getPoolByTypeAndPriority(-2), var0);
   }

   public static <T> void executeByCached(PictureThreadUtils.Task<T> var0, int var1) {
      execute(getPoolByTypeAndPriority(-2, var1), var0);
   }

   public static <T> void executeByCachedAtFixRate(PictureThreadUtils.Task<T> var0, long var1, long var3, TimeUnit var5) {
      executeAtFixedRate(getPoolByTypeAndPriority(-2), var0, var1, var3, var5);
   }

   public static <T> void executeByCachedAtFixRate(PictureThreadUtils.Task<T> var0, long var1, long var3, TimeUnit var5, int var6) {
      executeAtFixedRate(getPoolByTypeAndPriority(-2, var6), var0, var1, var3, var5);
   }

   public static <T> void executeByCachedAtFixRate(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3) {
      executeAtFixedRate(getPoolByTypeAndPriority(-2), var0, 0L, var1, var3);
   }

   public static <T> void executeByCachedAtFixRate(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3, int var4) {
      executeAtFixedRate(getPoolByTypeAndPriority(-2, var4), var0, 0L, var1, var3);
   }

   public static <T> void executeByCachedWithDelay(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3) {
      executeWithDelay(getPoolByTypeAndPriority(-2), var0, var1, var3);
   }

   public static <T> void executeByCachedWithDelay(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3, int var4) {
      executeWithDelay(getPoolByTypeAndPriority(-2, var4), var0, var1, var3);
   }

   public static <T> void executeByCpu(PictureThreadUtils.Task<T> var0) {
      execute(getPoolByTypeAndPriority(-8), var0);
   }

   public static <T> void executeByCpu(PictureThreadUtils.Task<T> var0, int var1) {
      execute(getPoolByTypeAndPriority(-8, var1), var0);
   }

   public static <T> void executeByCpuAtFixRate(PictureThreadUtils.Task<T> var0, long var1, long var3, TimeUnit var5) {
      executeAtFixedRate(getPoolByTypeAndPriority(-8), var0, var1, var3, var5);
   }

   public static <T> void executeByCpuAtFixRate(PictureThreadUtils.Task<T> var0, long var1, long var3, TimeUnit var5, int var6) {
      executeAtFixedRate(getPoolByTypeAndPriority(-8, var6), var0, var1, var3, var5);
   }

   public static <T> void executeByCpuAtFixRate(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3) {
      executeAtFixedRate(getPoolByTypeAndPriority(-8), var0, 0L, var1, var3);
   }

   public static <T> void executeByCpuAtFixRate(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3, int var4) {
      executeAtFixedRate(getPoolByTypeAndPriority(-8, var4), var0, 0L, var1, var3);
   }

   public static <T> void executeByCpuWithDelay(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3) {
      executeWithDelay(getPoolByTypeAndPriority(-8), var0, var1, var3);
   }

   public static <T> void executeByCpuWithDelay(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3, int var4) {
      executeWithDelay(getPoolByTypeAndPriority(-8, var4), var0, var1, var3);
   }

   public static <T> void executeByCustom(ExecutorService var0, PictureThreadUtils.Task<T> var1) {
      execute(var0, var1);
   }

   public static <T> void executeByCustomAtFixRate(ExecutorService var0, PictureThreadUtils.Task<T> var1, long var2, long var4, TimeUnit var6) {
      executeAtFixedRate(var0, var1, var2, var4, var6);
   }

   public static <T> void executeByCustomAtFixRate(ExecutorService var0, PictureThreadUtils.Task<T> var1, long var2, TimeUnit var4) {
      executeAtFixedRate(var0, var1, 0L, var2, var4);
   }

   public static <T> void executeByCustomWithDelay(ExecutorService var0, PictureThreadUtils.Task<T> var1, long var2, TimeUnit var4) {
      executeWithDelay(var0, var1, var2, var4);
   }

   public static <T> void executeByFixed(int var0, PictureThreadUtils.Task<T> var1) {
      execute(getPoolByTypeAndPriority(var0), var1);
   }

   public static <T> void executeByFixed(int var0, PictureThreadUtils.Task<T> var1, int var2) {
      execute(getPoolByTypeAndPriority(var0, var2), var1);
   }

   public static <T> void executeByFixedAtFixRate(int var0, PictureThreadUtils.Task<T> var1, long var2, long var4, TimeUnit var6) {
      executeAtFixedRate(getPoolByTypeAndPriority(var0), var1, var2, var4, var6);
   }

   public static <T> void executeByFixedAtFixRate(int var0, PictureThreadUtils.Task<T> var1, long var2, long var4, TimeUnit var6, int var7) {
      executeAtFixedRate(getPoolByTypeAndPriority(var0, var7), var1, var2, var4, var6);
   }

   public static <T> void executeByFixedAtFixRate(int var0, PictureThreadUtils.Task<T> var1, long var2, TimeUnit var4) {
      executeAtFixedRate(getPoolByTypeAndPriority(var0), var1, 0L, var2, var4);
   }

   public static <T> void executeByFixedAtFixRate(int var0, PictureThreadUtils.Task<T> var1, long var2, TimeUnit var4, int var5) {
      executeAtFixedRate(getPoolByTypeAndPriority(var0, var5), var1, 0L, var2, var4);
   }

   public static <T> void executeByFixedWithDelay(int var0, PictureThreadUtils.Task<T> var1, long var2, TimeUnit var4) {
      executeWithDelay(getPoolByTypeAndPriority(var0), var1, var2, var4);
   }

   public static <T> void executeByFixedWithDelay(int var0, PictureThreadUtils.Task<T> var1, long var2, TimeUnit var4, int var5) {
      executeWithDelay(getPoolByTypeAndPriority(var0, var5), var1, var2, var4);
   }

   public static <T> void executeByIo(PictureThreadUtils.Task<T> var0) {
      execute(getPoolByTypeAndPriority(-4), var0);
   }

   public static <T> void executeByIo(PictureThreadUtils.Task<T> var0, int var1) {
      execute(getPoolByTypeAndPriority(-4, var1), var0);
   }

   public static <T> void executeByIoAtFixRate(PictureThreadUtils.Task<T> var0, long var1, long var3, TimeUnit var5) {
      executeAtFixedRate(getPoolByTypeAndPriority(-4), var0, var1, var3, var5);
   }

   public static <T> void executeByIoAtFixRate(PictureThreadUtils.Task<T> var0, long var1, long var3, TimeUnit var5, int var6) {
      executeAtFixedRate(getPoolByTypeAndPriority(-4, var6), var0, var1, var3, var5);
   }

   public static <T> void executeByIoAtFixRate(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3) {
      executeAtFixedRate(getPoolByTypeAndPriority(-4), var0, 0L, var1, var3);
   }

   public static <T> void executeByIoAtFixRate(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3, int var4) {
      executeAtFixedRate(getPoolByTypeAndPriority(-4, var4), var0, 0L, var1, var3);
   }

   public static <T> void executeByIoWithDelay(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3) {
      executeWithDelay(getPoolByTypeAndPriority(-4), var0, var1, var3);
   }

   public static <T> void executeByIoWithDelay(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3, int var4) {
      executeWithDelay(getPoolByTypeAndPriority(-4, var4), var0, var1, var3);
   }

   public static <T> void executeBySingle(PictureThreadUtils.Task<T> var0) {
      execute(getPoolByTypeAndPriority(-1), var0);
   }

   public static <T> void executeBySingle(PictureThreadUtils.Task<T> var0, int var1) {
      execute(getPoolByTypeAndPriority(-1, var1), var0);
   }

   public static <T> void executeBySingleAtFixRate(PictureThreadUtils.Task<T> var0, long var1, long var3, TimeUnit var5) {
      executeAtFixedRate(getPoolByTypeAndPriority(-1), var0, var1, var3, var5);
   }

   public static <T> void executeBySingleAtFixRate(PictureThreadUtils.Task<T> var0, long var1, long var3, TimeUnit var5, int var6) {
      executeAtFixedRate(getPoolByTypeAndPriority(-1, var6), var0, var1, var3, var5);
   }

   public static <T> void executeBySingleAtFixRate(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3) {
      executeAtFixedRate(getPoolByTypeAndPriority(-1), var0, 0L, var1, var3);
   }

   public static <T> void executeBySingleAtFixRate(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3, int var4) {
      executeAtFixedRate(getPoolByTypeAndPriority(-1, var4), var0, 0L, var1, var3);
   }

   public static <T> void executeBySingleWithDelay(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3) {
      executeWithDelay(getPoolByTypeAndPriority(-1), var0, var1, var3);
   }

   public static <T> void executeBySingleWithDelay(PictureThreadUtils.Task<T> var0, long var1, TimeUnit var3, int var4) {
      executeWithDelay(getPoolByTypeAndPriority(-1, var4), var0, var1, var3);
   }

   private static <T> void executeWithDelay(ExecutorService var0, PictureThreadUtils.Task<T> var1, long var2, TimeUnit var4) {
      execute(var0, var1, var2, 0L, var4);
   }

   public static ExecutorService getCachedPool() {
      return getPoolByTypeAndPriority(-2);
   }

   public static ExecutorService getCachedPool(int var0) {
      return getPoolByTypeAndPriority(-2, var0);
   }

   public static ExecutorService getCpuPool() {
      return getPoolByTypeAndPriority(-8);
   }

   public static ExecutorService getCpuPool(int var0) {
      return getPoolByTypeAndPriority(-8, var0);
   }

   public static ExecutorService getFixedPool(int var0) {
      return getPoolByTypeAndPriority(var0);
   }

   public static ExecutorService getFixedPool(int var0, int var1) {
      return getPoolByTypeAndPriority(var0, var1);
   }

   private static Executor getGlobalDeliver() {
      if (sDeliver == null) {
         sDeliver = new Executor() {
            @Override
            public void execute(Runnable var1) {
               PictureThreadUtils.runOnUiThread(var1);
            }
         };
      }

      return sDeliver;
   }

   public static ExecutorService getIoPool() {
      return getPoolByTypeAndPriority(-4);
   }

   public static ExecutorService getIoPool(int var0) {
      return getPoolByTypeAndPriority(-4, var0);
   }

   public static Handler getMainHandler() {
      return HANDLER;
   }

   private static ExecutorService getPoolByTypeAndPriority(int var0) {
      return getPoolByTypeAndPriority(var0, 5);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ExecutorService getPoolByTypeAndPriority(int var0, int var1) {
      Map var4 = TYPE_PRIORITY_POOLS;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label215: {
         Map var5;
         try {
            var5 = (Map)var4.get(var0);
         } catch (Throwable var47) {
            var10000 = var47;
            boolean var10001 = false;
            break label215;
         }

         ExecutorService var2;
         if (var5 == null) {
            try {
               ConcurrentHashMap var3 = new ConcurrentHashMap();
               var2 = PictureThreadUtils.ThreadPoolExecutor4Util.createPool(var0, var1);
               var3.put(var1, var2);
               var4.put(var0, var3);
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var50 = false;
               break label215;
            }
         } else {
            ExecutorService var49;
            try {
               var49 = (ExecutorService)var5.get(var1);
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var51 = false;
               break label215;
            }

            var2 = var49;
            if (var49 == null) {
               try {
                  var2 = PictureThreadUtils.ThreadPoolExecutor4Util.createPool(var0, var1);
                  var5.put(var1, var2);
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var52 = false;
                  break label215;
               }
            }
         }

         label199:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var53 = false;
            break label199;
         }
      }

      while (true) {
         Throwable var48 = var10000;

         try {
            // $VF: monitorexit
            throw var48;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var54 = false;
            continue;
         }
      }
   }

   public static ExecutorService getSinglePool() {
      return getPoolByTypeAndPriority(-1);
   }

   public static ExecutorService getSinglePool(int var0) {
      return getPoolByTypeAndPriority(-1, var0);
   }

   public static boolean isInUiThread() {
      boolean var0;
      if (Looper.myLooper() == Looper.getMainLooper()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static void runOnUiThread(Runnable var0) {
      if (Looper.myLooper() == Looper.getMainLooper()) {
         var0.run();
      } else {
         HANDLER.post(var0);
      }
   }

   public static void runOnUiThreadDelayed(Runnable var0, long var1) {
      HANDLER.postDelayed(var0, var1);
   }

   public static void setDeliver(Executor var0) {
      sDeliver = var0;
   }

   private static final class LinkedBlockingQueue4Util extends LinkedBlockingQueue<Runnable> {
      private int mCapacity = Integer.MAX_VALUE;
      private volatile PictureThreadUtils.ThreadPoolExecutor4Util mPool;

      LinkedBlockingQueue4Util() {
      }

      LinkedBlockingQueue4Util(int var1) {
         this.mCapacity = var1;
      }

      LinkedBlockingQueue4Util(boolean var1) {
         if (var1) {
            this.mCapacity = 0;
         }
      }

      public boolean offer(Runnable var1) {
         return this.mCapacity <= this.size() && this.mPool != null && this.mPool.getPoolSize() < this.mPool.getMaximumPoolSize() ? false : super.offer(var1);
      }
   }

   public abstract static class SimpleTask<T> extends PictureThreadUtils.Task<T> {
      @Override
      public void onCancel() {
         StringBuilder var1 = new StringBuilder();
         var1.append("onCancel: ");
         var1.append(Thread.currentThread());
         Log.e("ThreadUtils", var1.toString());
      }

      @Override
      public void onFail(Throwable var1) {
         Log.e("ThreadUtils", "onFail: ", var1);
      }
   }

   public static class SyncValue<T> {
      private AtomicBoolean mFlag;
      private CountDownLatch mLatch = new CountDownLatch(1);
      private T mValue;

      public SyncValue() {
         this.mFlag = new AtomicBoolean();
      }

      public T getValue() {
         if (!this.mFlag.get()) {
            try {
               this.mLatch.await();
            } catch (InterruptedException var2) {
               var2.printStackTrace();
            }
         }

         return this.mValue;
      }

      public T getValue(long var1, TimeUnit var3, T var4) {
         if (!this.mFlag.get()) {
            try {
               this.mLatch.await(var1, var3);
            } catch (InterruptedException var5) {
               var5.printStackTrace();
               return (T)var4;
            }
         }

         return this.mValue;
      }

      public void setValue(T var1) {
         if (this.mFlag.compareAndSet(false, true)) {
            this.mValue = (T)var1;
            this.mLatch.countDown();
         }
      }
   }

   public abstract static class Task<T> implements Runnable {
      private static final int CANCELLED = 4;
      private static final int COMPLETING = 3;
      private static final int EXCEPTIONAL = 2;
      private static final int INTERRUPTED = 5;
      private static final int NEW = 0;
      private static final int RUNNING = 1;
      private static final int TIMEOUT = 6;
      private Executor deliver;
      private volatile boolean isSchedule;
      private PictureThreadUtils.Task.OnTimeoutListener mTimeoutListener;
      private long mTimeoutMillis;
      private Timer mTimer;
      private volatile Thread runner;
      private final AtomicInteger state = new AtomicInteger(0);

      private Executor getDeliver() {
         Executor var2 = this.deliver;
         Executor var1 = var2;
         if (var2 == null) {
            var1 = PictureThreadUtils.getGlobalDeliver();
         }

         return var1;
      }

      private void setSchedule(boolean var1) {
         this.isSchedule = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void timeout() {
         AtomicInteger var2 = this.state;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label114: {
            try {
               if (this.state.get() > 1) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label114;
            }

            try {
               this.state.set(6);
               // $VF: monitorexit
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var15 = false;
               break label114;
            }

            if (this.runner != null) {
               this.runner.interrupt();
            }

            return;
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var16 = false;
               continue;
            }
         }
      }

      public void cancel() {
         this.cancel(true);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void cancel(boolean var1) {
         AtomicInteger var2 = this.state;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label119: {
            try {
               if (this.state.get() > 1) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label119;
            }

            try {
               this.state.set(4);
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var16 = false;
               break label119;
            }

            if (var1 && this.runner != null) {
               this.runner.interrupt();
            }

            this.getDeliver().execute(new Runnable(this) {
               final PictureThreadUtils.Task this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  this.this$0.onCancel();
                  this.this$0.onDone();
               }
            });
            return;
         }

         while (true) {
            Throwable var3 = var10000;

            try {
               // $VF: monitorexit
               throw var3;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               continue;
            }
         }
      }

      public abstract T doInBackground() throws Throwable;

      public boolean isCanceled() {
         boolean var1;
         if (this.state.get() >= 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isDone() {
         int var1 = this.state.get();
         boolean var2 = true;
         if (var1 <= 1) {
            var2 = false;
         }

         return var2;
      }

      public abstract void onCancel();

      protected void onDone() {
         PictureThreadUtils.TASK_POOL_MAP.remove(this);
         Timer var1 = this.mTimer;
         if (var1 != null) {
            var1.cancel();
            this.mTimer = null;
            this.mTimeoutListener = null;
         }
      }

      public abstract void onFail(Throwable var1);

      public abstract void onSuccess(T var1);

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void run() {
         if (this.isSchedule) {
            if (this.runner == null) {
               if (!this.state.compareAndSet(0, 1)) {
                  return;
               }

               this.runner = Thread.currentThread();
               if (this.mTimeoutListener != null) {
                  Log.w("ThreadUtils", "Scheduled task doesn't support timeout.");
               }
            } else if (this.state.get() != 1) {
               return;
            }
         } else {
            if (!this.state.compareAndSet(0, 1)) {
               return;
            }

            this.runner = Thread.currentThread();
            if (this.mTimeoutListener != null) {
               Timer var1 = new Timer();
               this.mTimer = var1;
               var1.schedule(new TimerTask(this) {
                  final PictureThreadUtils.Task this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void run() {
                     if (!this.this$0.isDone() && this.this$0.mTimeoutListener != null) {
                        this.this$0.timeout();
                        this.this$0.mTimeoutListener.onTimeout();
                        this.this$0.onDone();
                     }
                  }
               }, this.mTimeoutMillis);
            }
         }

         try {
            try {
               Object var8 = this.doInBackground();
               if (this.isSchedule) {
                  if (this.state.get() != 1) {
                     return;
                  }

                  Executor var3 = this.getDeliver();
                  Runnable var2 = new Runnable(this, var8) {
                     final PictureThreadUtils.Task this$0;
                     final Object val$result;

                     {
                        this.this$0 = var1;
                        this.val$result = var2;
                     }

                     @Override
                     public void run() {
                        this.this$0.onSuccess(this.val$result);
                     }
                  };
                  var3.execute(var2);
               } else {
                  if (!this.state.compareAndSet(1, 3)) {
                     return;
                  }

                  Executor var9 = this.getDeliver();
                  Runnable var10 = new Runnable(this, var8) {
                     final PictureThreadUtils.Task this$0;
                     final Object val$result;

                     {
                        this.this$0 = var1;
                        this.val$result = var2;
                     }

                     @Override
                     public void run() {
                        this.this$0.onSuccess(this.val$result);
                        this.this$0.onDone();
                     }
                  };
                  var9.execute(var10);
               }

               return;
            } catch (InterruptedException var6) {
            }
         } catch (Throwable var7) {
            if (!this.state.compareAndSet(1, 2)) {
               return;
            }

            this.getDeliver().execute(new Runnable(this, var7) {
               final PictureThreadUtils.Task this$0;
               final Throwable val$throwable;

               {
                  this.this$0 = var1;
                  this.val$throwable = var2;
               }

               @Override
               public void run() {
                  this.this$0.onFail(this.val$throwable);
                  this.this$0.onDone();
               }
            });
            return;
         }

         this.state.compareAndSet(4, 5);
      }

      public PictureThreadUtils.Task<T> setDeliver(Executor var1) {
         this.deliver = var1;
         return this;
      }

      public PictureThreadUtils.Task<T> setTimeout(long var1, PictureThreadUtils.Task.OnTimeoutListener var3) {
         this.mTimeoutMillis = var1;
         this.mTimeoutListener = var3;
         return this;
      }

      public interface OnTimeoutListener {
         void onTimeout();
      }
   }

   static final class ThreadPoolExecutor4Util extends ThreadPoolExecutor {
      private final AtomicInteger mSubmittedCount = new AtomicInteger();
      private PictureThreadUtils.LinkedBlockingQueue4Util mWorkQueue;

      ThreadPoolExecutor4Util(int var1, int var2, long var3, TimeUnit var5, PictureThreadUtils.LinkedBlockingQueue4Util var6, ThreadFactory var7) {
         super(var1, var2, var3, var5, var6, var7);
         var6.mPool = this;
         this.mWorkQueue = var6;
      }

      private static ExecutorService createPool(int var0, int var1) {
         if (var0 != -8) {
            if (var0 != -4) {
               if (var0 != -2) {
                  if (var0 != -1) {
                     TimeUnit var2 = TimeUnit.MILLISECONDS;
                     PictureThreadUtils.LinkedBlockingQueue4Util var3 = new PictureThreadUtils.LinkedBlockingQueue4Util();
                     StringBuilder var4 = new StringBuilder();
                     var4.append("fixed(");
                     var4.append(var0);
                     var4.append(")");
                     return new PictureThreadUtils.ThreadPoolExecutor4Util(
                        var0, var0, 0L, var2, var3, new PictureThreadUtils.UtilsThreadFactory(var4.toString(), var1)
                     );
                  } else {
                     return new PictureThreadUtils.ThreadPoolExecutor4Util(
                        1,
                        1,
                        0L,
                        TimeUnit.MILLISECONDS,
                        new PictureThreadUtils.LinkedBlockingQueue4Util(),
                        new PictureThreadUtils.UtilsThreadFactory("single", var1)
                     );
                  }
               } else {
                  return new PictureThreadUtils.ThreadPoolExecutor4Util(
                     0,
                     128,
                     60L,
                     TimeUnit.SECONDS,
                     new PictureThreadUtils.LinkedBlockingQueue4Util(true),
                     new PictureThreadUtils.UtilsThreadFactory("cached", var1)
                  );
               }
            } else {
               return new PictureThreadUtils.ThreadPoolExecutor4Util(
                  PictureThreadUtils.CPU_COUNT * 2 + 1,
                  PictureThreadUtils.CPU_COUNT * 2 + 1,
                  30L,
                  TimeUnit.SECONDS,
                  new PictureThreadUtils.LinkedBlockingQueue4Util(),
                  new PictureThreadUtils.UtilsThreadFactory("io", var1)
               );
            }
         } else {
            return new PictureThreadUtils.ThreadPoolExecutor4Util(
               PictureThreadUtils.CPU_COUNT + 1,
               PictureThreadUtils.CPU_COUNT * 2 + 1,
               30L,
               TimeUnit.SECONDS,
               new PictureThreadUtils.LinkedBlockingQueue4Util(true),
               new PictureThreadUtils.UtilsThreadFactory("cpu", var1)
            );
         }
      }

      private int getSubmittedCount() {
         return this.mSubmittedCount.get();
      }

      @Override
      protected void afterExecute(Runnable var1, Throwable var2) {
         this.mSubmittedCount.decrementAndGet();
         super.afterExecute(var1, var2);
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void execute(Runnable var1) {
         if (!this.isShutdown()) {
            this.mSubmittedCount.incrementAndGet();
            boolean var5 = false /* VF: Semaphore variable */;

            try {
               var5 = true;
               super.execute(var1);
               var5 = false;
               return;
            } catch (RejectedExecutionException var6) {
               var5 = false;
            } finally {
               if (var5) {
                  this.mSubmittedCount.decrementAndGet();
                  return;
               }
            }

            Log.e("ThreadUtils", "This will not happen!");
            this.mWorkQueue.offer(var1);
         }
      }
   }

   static final class UtilsThreadFactory extends AtomicLong implements ThreadFactory {
      private static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);
      private static final long serialVersionUID = -9209200509960368598L;
      private final boolean isDaemon;
      private final String namePrefix;
      private final int priority;

      UtilsThreadFactory(String var1, int var2) {
         this(var1, var2, false);
      }

      UtilsThreadFactory(String var1, int var2, boolean var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("-pool-");
         var4.append(POOL_NUMBER.getAndIncrement());
         var4.append("-thread-");
         this.namePrefix = var4.toString();
         this.priority = var2;
         this.isDaemon = var3;
      }

      @Override
      public Thread newThread(Runnable var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.namePrefix);
         var2.append(this.getAndIncrement());
         Thread var3 = new Thread(this, var1, var2.toString()) {
            final PictureThreadUtils.UtilsThreadFactory this$0;

            {
               this.this$0 = var1;
            }

            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               try {
                  super.run();
               } catch (Throwable var3) {
                  Log.e("ThreadUtils", "Request threw uncaught throwable", var3);
                  return;
               }
            }
         };
         var3.setDaemon(this.isDaemon);
         var3.setUncaughtExceptionHandler(new UncaughtExceptionHandler(this) {
            final PictureThreadUtils.UtilsThreadFactory this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void uncaughtException(Thread var1, Throwable var2) {
               System.out.println(var2);
            }
         });
         var3.setPriority(this.priority);
         return var3;
      }
   }
}
