package com.umeng.umzid;

import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class b {
   public static volatile ScheduledThreadPoolExecutor a;
   public static ThreadFactory b = new ThreadFactory() {
      public AtomicInteger a = new AtomicInteger(0);

      @Override
      public Thread newThread(Runnable var1) {
         Thread var3 = new Thread(var1);
         StringBuilder var2 = new StringBuilder();
         var2.append("ZIDThreadPoolExecutor");
         var2.append(this.a.addAndGet(1));
         var3.setName(var2.toString());
         return var3;
      }
   };

   public static ScheduledThreadPoolExecutor a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/umzid/b.a Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 03: ifnonnull 32
      // 06: ldc com/umeng/umzid/b
      // 08: astore 0
      // 09: aload 0
      // 0a: monitorenter
      // 0b: getstatic com/umeng/umzid/b.a Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 0e: ifnonnull 28
      // 11: new java/util/concurrent/ScheduledThreadPoolExecutor
      // 14: astore 1
      // 15: aload 1
      // 16: invokestatic java/lang/Runtime.getRuntime ()Ljava/lang/Runtime;
      // 19: invokevirtual java/lang/Runtime.availableProcessors ()I
      // 1c: bipush 4
      // 1d: imul
      // 1e: getstatic com/umeng/umzid/b.b Ljava/util/concurrent/ThreadFactory;
      // 21: invokespecial java/util/concurrent/ScheduledThreadPoolExecutor.<init> (ILjava/util/concurrent/ThreadFactory;)V
      // 24: aload 1
      // 25: putstatic com/umeng/umzid/b.a Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 28: aload 0
      // 29: monitorexit
      // 2a: goto 32
      // 2d: astore 1
      // 2e: aload 0
      // 2f: monitorexit
      // 30: aload 1
      // 31: athrow
      // 32: getstatic com/umeng/umzid/b.a Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 35: areturn
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Runnable var0) {
      boolean var2 = false /* VF: Semaphore variable */;

      try {
         var2 = true;
         a().execute(var0);
         var2 = false;
      } finally {
         if (var2) {
            Log.e("com.umeng.umzid.b", "UmengThreadPoolExecutorFactory execute exception");
            return;
         }
      }
   }
}
