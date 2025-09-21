package androidx.lifecycle;

import androidx.arch.core.executor.ArchTaskExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class ComputableLiveData<T> {
   final AtomicBoolean mComputing;
   final Executor mExecutor;
   final AtomicBoolean mInvalid = new AtomicBoolean(true);
   final Runnable mInvalidationRunnable;
   final LiveData<T> mLiveData;
   final Runnable mRefreshRunnable;

   public ComputableLiveData() {
      this(ArchTaskExecutor.getIOThreadExecutor());
   }

   public ComputableLiveData(Executor var1) {
      this.mComputing = new AtomicBoolean(false);
      this.mRefreshRunnable = new Runnable(this) {
         final ComputableLiveData this$0;

         {
            this.this$0 = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void run() {
            boolean var1;
            do {
               AtomicBoolean var2 = this.this$0.mComputing;
               var1 = false;
               if (var2.compareAndSet(false, true)) {
                  var2 = null;
                  var1 = false;

                  while (true) {
                     label99: {
                        Throwable var10000;
                        label107: {
                           try {
                              if (this.this$0.mInvalid.compareAndSet(true, false)) {
                                 var2 = (AtomicBoolean)this.this$0.compute();
                                 break label99;
                              }
                           } catch (Throwable var8) {
                              var10000 = var8;
                              boolean var10001 = false;
                              break label107;
                           }

                           if (var1) {
                              try {
                                 this.this$0.mLiveData.postValue((T)var2);
                              } catch (Throwable var7) {
                                 var10000 = var7;
                                 boolean var11 = false;
                                 break label107;
                              }
                           }

                           this.this$0.mComputing.set(false);
                           break;
                        }

                        Throwable var10 = var10000;
                        this.this$0.mComputing.set(false);
                        throw var10;
                     }

                     var1 = true;
                  }
               }
            } while (var1 && this.this$0.mInvalid.get());
         }
      };
      this.mInvalidationRunnable = new Runnable(this) {
         final ComputableLiveData this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            boolean var1 = this.this$0.mLiveData.hasActiveObservers();
            if (this.this$0.mInvalid.compareAndSet(false, true) && var1) {
               this.this$0.mExecutor.execute(this.this$0.mRefreshRunnable);
            }
         }
      };
      this.mExecutor = var1;
      this.mLiveData = new LiveData<T>(this) {
         final ComputableLiveData this$0;

         {
            this.this$0 = var1;
         }

         @Override
         protected void onActive() {
            this.this$0.mExecutor.execute(this.this$0.mRefreshRunnable);
         }
      };
   }

   protected abstract T compute();

   public LiveData<T> getLiveData() {
      return this.mLiveData;
   }

   public void invalidate() {
      ArchTaskExecutor.getInstance().executeOnMainThread(this.mInvalidationRunnable);
   }
}
