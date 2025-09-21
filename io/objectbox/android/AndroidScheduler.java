package io.objectbox.android;

import android.os.Handler;
import android.os.Looper;
import io.objectbox.reactive.RunWithParam;
import io.objectbox.reactive.Scheduler;
import java.util.ArrayDeque;
import java.util.Deque;

public class AndroidScheduler extends Handler implements Scheduler {
   private static AndroidScheduler MAIN_THREAD;
   private final Deque<AndroidScheduler.Runner> freeRunners = new ArrayDeque<>();

   public AndroidScheduler(Looper var1) {
      super(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Scheduler mainThread() {
      Class<AndroidScheduler> var0 = AndroidScheduler.class;
      synchronized (var0){} // $VF: monitorenter 

      AndroidScheduler var4;
      try {
         if (MAIN_THREAD == null) {
            var4 = new AndroidScheduler(Looper.getMainLooper());
            MAIN_THREAD = var4;
         }

         var4 = MAIN_THREAD;
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   @Override
   public <T> void run(RunWithParam<T> param1, T param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield io/objectbox/android/AndroidScheduler.freeRunners Ljava/util/Deque;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield io/objectbox/android/AndroidScheduler.freeRunners Ljava/util/Deque;
      // 0b: invokeinterface java/util/Deque.poll ()Ljava/lang/Object; 1
      // 10: checkcast io/objectbox/android/AndroidScheduler$Runner
      // 13: astore 4
      // 15: aload 3
      // 16: monitorexit
      // 17: aload 4
      // 19: astore 3
      // 1a: aload 4
      // 1c: ifnonnull 28
      // 1f: new io/objectbox/android/AndroidScheduler$Runner
      // 22: dup
      // 23: aload 0
      // 24: invokespecial io/objectbox/android/AndroidScheduler$Runner.<init> (Lio/objectbox/android/AndroidScheduler;)V
      // 27: astore 3
      // 28: aload 3
      // 29: aload 1
      // 2a: putfield io/objectbox/android/AndroidScheduler$Runner.runWithParam Lio/objectbox/reactive/RunWithParam;
      // 2d: aload 3
      // 2e: aload 2
      // 2f: putfield io/objectbox/android/AndroidScheduler$Runner.param Ljava/lang/Object;
      // 32: aload 0
      // 33: aload 3
      // 34: invokevirtual io/objectbox/android/AndroidScheduler.post (Ljava/lang/Runnable;)Z
      // 37: pop
      // 38: return
      // 39: astore 1
      // 3a: aload 3
      // 3b: monitorexit
      // 3c: aload 1
      // 3d: athrow
   }

   class Runner implements Runnable {
      Object param;
      RunWithParam<Object> runWithParam;
      final AndroidScheduler this$0;

      Runner(AndroidScheduler var1) {
         this.this$0 = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void run() {
         this.runWithParam.run(this.param);
         this.runWithParam = null;
         this.param = null;
         Deque var2 = this.this$0.freeRunners;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.this$0.freeRunners.size() < 20) {
                  this.this$0.freeRunners.add(this);
               }

               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var15 = false;
               break label93;
            }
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
   }
}
