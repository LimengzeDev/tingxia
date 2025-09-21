package com.efs.sdk.launch;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class a {
   private static final String a = "com.efs.sdk.launch.a";
   private static volatile ScheduledThreadPoolExecutor b;
   private static ThreadFactory c = new ThreadFactory() {
      private AtomicInteger a = new AtomicInteger(0);

      @Override
      public final Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1);
         StringBuilder var3 = new StringBuilder("LaunchThreadPoolExecutor");
         var3.append(this.a.addAndGet(1));
         var2.setName(var3.toString());
         return var2;
      }
   };

   private static ScheduledThreadPoolExecutor a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/efs/sdk/launch/a.b Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 03: ifnonnull 2b
      // 06: ldc com/efs/sdk/launch/a
      // 08: astore 0
      // 09: aload 0
      // 0a: monitorenter
      // 0b: getstatic com/efs/sdk/launch/a.b Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 0e: ifnonnull 21
      // 11: new java/util/concurrent/ScheduledThreadPoolExecutor
      // 14: astore 1
      // 15: aload 1
      // 16: bipush 4
      // 17: getstatic com/efs/sdk/launch/a.c Ljava/util/concurrent/ThreadFactory;
      // 1a: invokespecial java/util/concurrent/ScheduledThreadPoolExecutor.<init> (ILjava/util/concurrent/ThreadFactory;)V
      // 1d: aload 1
      // 1e: putstatic com/efs/sdk/launch/a.b Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 21: aload 0
      // 22: monitorexit
      // 23: goto 2b
      // 26: astore 1
      // 27: aload 0
      // 28: monitorexit
      // 29: aload 1
      // 2a: athrow
      // 2b: getstatic com/efs/sdk/launch/a.b Ljava/util/concurrent/ScheduledThreadPoolExecutor;
      // 2e: areturn
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Runnable var0) {
      try {
         a().execute(var0);
      } catch (Throwable var2) {
         var2.printStackTrace();
         return;
      }
   }
}
