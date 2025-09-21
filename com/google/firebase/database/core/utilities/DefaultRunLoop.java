package com.google.firebase.database.core.utilities;

import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.core.RunLoop;
import com.google.firebase.database.core.ThreadInitializer;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public abstract class DefaultRunLoop implements RunLoop {
   private ScheduledThreadPoolExecutor executor;

   public DefaultRunLoop() {
      ScheduledThreadPoolExecutor var1 = new ScheduledThreadPoolExecutor(this, 1, new DefaultRunLoop.FirebaseThreadFactory(this)) {
         final DefaultRunLoop this$0;

         {
            this.this$0 = var1;
         }

         @Override
         protected void afterExecute(Runnable var1, Throwable var2) {
            super.afterExecute(var1, var2);
            Throwable var3 = var2;
            if (var2 == null) {
               var3 = var2;
               label28:
               if (var1 instanceof Future) {
                  Future var7 = (Future)var1;
                  var3 = var2;

                  try {
                     if (!var7.isDone()) {
                        break label28;
                     }

                     var7.get();
                  } catch (CancellationException var4) {
                     var3 = var2;
                     break label28;
                  } catch (ExecutionException var5) {
                     var3 = var5.getCause();
                     break label28;
                  } catch (InterruptedException var6) {
                     Thread.currentThread().interrupt();
                     var3 = var2;
                     break label28;
                  }

                  var3 = var2;
               }
            }

            if (var3 != null) {
               this.this$0.handleException(var3);
            }
         }
      };
      this.executor = var1;
      var1.setKeepAliveTime(3L, TimeUnit.SECONDS);
   }

   public static String messageForException(Throwable var0) {
      if (var0 instanceof OutOfMemoryError) {
         return "Firebase Database encountered an OutOfMemoryError. You may need to reduce the amount of data you are syncing to the client (e.g. by using queries or syncing a deeper path). See https://firebase.google.com/docs/database/ios/structure-data#best_practices_for_data_structure and https://firebase.google.com/docs/database/android/retrieve-data#filtering_data";
      } else if (var0 instanceof NoClassDefFoundError) {
         return "A symbol that the Firebase Database SDK depends on failed to load. This usually indicates that your project includes an incompatible version of another Firebase dependency. If updating your dependencies to the latest version does not resolve this issue, please file a report at https://github.com/firebase/firebase-android-sdk";
      } else if (var0 instanceof DatabaseException) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Uncaught exception in Firebase Database runloop (");
         var1.append(FirebaseDatabase.getSdkVersion());
         var1.append(
            "). If you are not already on the latest version of the Firebase SDKs, try updating your dependencies. Should this problem persist, please file a report at https://github.com/firebase/firebase-android-sdk"
         );
         return var1.toString();
      }
   }

   public ScheduledExecutorService getExecutorService() {
      return this.executor;
   }

   protected ThreadFactory getThreadFactory() {
      return Executors.defaultThreadFactory();
   }

   protected ThreadInitializer getThreadInitializer() {
      return ThreadInitializer.defaultInstance;
   }

   public abstract void handleException(Throwable var1);

   @Override
   public void restart() {
      this.executor.setCorePoolSize(1);
   }

   @Override
   public ScheduledFuture schedule(Runnable var1, long var2) {
      return this.executor.schedule(var1, var2, TimeUnit.MILLISECONDS);
   }

   @Override
   public void scheduleNow(Runnable var1) {
      this.executor.execute(var1);
   }

   @Override
   public void shutdown() {
      this.executor.setCorePoolSize(0);
   }

   private class FirebaseThreadFactory implements ThreadFactory {
      final DefaultRunLoop this$0;

      private FirebaseThreadFactory(DefaultRunLoop var1) {
         this.this$0 = var1;
      }

      @Override
      public Thread newThread(Runnable var1) {
         Thread var2 = this.this$0.getThreadFactory().newThread(var1);
         ThreadInitializer var3 = this.this$0.getThreadInitializer();
         var3.setName(var2, "FirebaseDatabaseWorker");
         var3.setDaemon(var2, true);
         var3.setUncaughtExceptionHandler(var2, new UncaughtExceptionHandler(this) {
            final DefaultRunLoop.FirebaseThreadFactory this$1;

            {
               this.this$1 = var1;
            }

            @Override
            public void uncaughtException(Thread var1, Throwable var2) {
               this.this$1.this$0.handleException(var2);
            }
         });
         return var2;
      }
   }
}
