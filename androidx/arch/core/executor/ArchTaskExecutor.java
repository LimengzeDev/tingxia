package androidx.arch.core.executor;

import java.util.concurrent.Executor;

public class ArchTaskExecutor extends TaskExecutor {
   private static final Executor sIOThreadExecutor = new Executor() {
      @Override
      public void execute(Runnable var1) {
         ArchTaskExecutor.getInstance().executeOnDiskIO(var1);
      }
   };
   private static volatile ArchTaskExecutor sInstance;
   private static final Executor sMainThreadExecutor = new Executor() {
      @Override
      public void execute(Runnable var1) {
         ArchTaskExecutor.getInstance().postToMainThread(var1);
      }
   };
   private TaskExecutor mDefaultTaskExecutor;
   private TaskExecutor mDelegate;

   private ArchTaskExecutor() {
      DefaultTaskExecutor var1 = new DefaultTaskExecutor();
      this.mDefaultTaskExecutor = var1;
      this.mDelegate = var1;
   }

   public static Executor getIOThreadExecutor() {
      return sIOThreadExecutor;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ArchTaskExecutor getInstance() {
      if (sInstance != null) {
         return sInstance;
      } else {
         Class<ArchTaskExecutor> var0 = ArchTaskExecutor.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label106: {
            try {
               if (sInstance == null) {
                  ArchTaskExecutor var1 = new ArchTaskExecutor();
                  sInstance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label106;
            }

            label103:
            try {
               // $VF: monitorexit
               return sInstance;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      }
   }

   public static Executor getMainThreadExecutor() {
      return sMainThreadExecutor;
   }

   @Override
   public void executeOnDiskIO(Runnable var1) {
      this.mDelegate.executeOnDiskIO(var1);
   }

   @Override
   public boolean isMainThread() {
      return this.mDelegate.isMainThread();
   }

   @Override
   public void postToMainThread(Runnable var1) {
      this.mDelegate.postToMainThread(var1);
   }

   public void setDelegate(TaskExecutor var1) {
      TaskExecutor var2 = var1;
      if (var1 == null) {
         var2 = this.mDefaultTaskExecutor;
      }

      this.mDelegate = var2;
   }
}
