package androidx.arch.core.executor;

import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultTaskExecutor extends TaskExecutor {
   private final ExecutorService mDiskIO;
   private final Object mLock = new Object();
   private volatile Handler mMainHandler;

   public DefaultTaskExecutor() {
      this.mDiskIO = Executors.newFixedThreadPool(4, new ThreadFactory(this) {
         private static final String THREAD_NAME_STEM = "arch_disk_io_%d";
         private final AtomicInteger mThreadId;
         final DefaultTaskExecutor this$0;

         {
            this.this$0 = var1;
            this.mThreadId = new AtomicInteger(0);
         }

         @Override
         public Thread newThread(Runnable var1) {
            Thread var2 = new Thread(var1);
            var2.setName(String.format("arch_disk_io_%d", this.mThreadId.getAndIncrement()));
            return var2;
         }
      });
   }

   private static Handler createAsync(Looper var0) {
      if (VERSION.SDK_INT >= 28) {
         return Handler.createAsync(var0);
      } else {
         if (VERSION.SDK_INT >= 16) {
            try {
               return Handler.class.getDeclaredConstructor(Looper.class, Callback.class, boolean.class).newInstance(var0, null, true);
            } catch (InstantiationException | NoSuchMethodException | IllegalAccessException var2) {
            } catch (InvocationTargetException var3) {
               return new Handler(var0);
            }
         }

         return new Handler(var0);
      }
   }

   @Override
   public void executeOnDiskIO(Runnable var1) {
      this.mDiskIO.execute(var1);
   }

   @Override
   public boolean isMainThread() {
      boolean var1;
      if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void postToMainThread(Runnable var1) {
      label99:
      if (this.mMainHandler == null) {
         Object var2 = this.mLock;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (this.mMainHandler == null) {
                  this.mMainHandler = createAsync(Looper.getMainLooper());
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               break label99;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      this.mMainHandler.post(var1);
   }
}
