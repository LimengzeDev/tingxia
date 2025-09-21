package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import com.airbnb.lottie.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

public class LottieTask<T> {
   public static Executor EXECUTOR = Executors.newCachedThreadPool();
   private final Set<LottieListener<Throwable>> failureListeners;
   private final Handler handler;
   private volatile LottieResult<T> result;
   private final Set<LottieListener<T>> successListeners = new LinkedHashSet<>(1);

   public LottieTask(Callable<LottieResult<T>> var1) {
      this(var1, false);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   LottieTask(Callable<LottieResult<T>> var1, boolean var2) {
      this.failureListeners = new LinkedHashSet<>(1);
      this.handler = new Handler(Looper.getMainLooper());
      this.result = null;
      if (var2) {
         try {
            this.setResult((LottieResult<T>)var1.call());
         } catch (Throwable var4) {
            this.setResult(new LottieResult<>(var4));
            return;
         }
      } else {
         EXECUTOR.execute(new LottieTask.LottieFutureTask(this, var1));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void notifyFailureListeners(Throwable var1) {
      synchronized (this){} // $VF: monitorenter 

      label125: {
         Throwable var10000;
         label129: {
            ArrayList var2;
            try {
               var2 = new ArrayList<>(this.failureListeners);
               if (var2.isEmpty()) {
                  Logger.warning("Lottie encountered an error but no failure listener was added:", var1);
                  break label125;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label129;
            }

            try {
               var16 = var2.iterator();
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label129;
            }

            while (true) {
               try {
                  if (var16.hasNext()) {
                     ((LottieListener)var16.next()).onResult(var1);
                     continue;
                  }
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var18 = false;
                  break;
               }

               // $VF: monitorexit
               return;
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
   }

   private void notifyListeners() {
      this.handler.post(new LottieTask$$ExternalSyntheticLambda0(this));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void notifySuccessListeners(T var1) {
      synchronized (this){} // $VF: monitorenter 

      label60: {
         Throwable var10000;
         label59: {
            Iterator var10;
            try {
               ArrayList var2 = new ArrayList<>(this.successListeners);
               var10 = var2.iterator();
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               try {
                  if (!var10.hasNext()) {
                     break label60;
                  }

                  ((LottieListener)var10.next()).onResult(var1);
               } catch (Throwable var7) {
                  var10000 = var7;
                  boolean var11 = false;
                  break;
               }
            }
         }

         var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
   }

   private void setResult(LottieResult<T> var1) {
      if (this.result == null) {
         this.result = var1;
         this.notifyListeners();
      } else {
         throw new IllegalStateException("A task may only be set once.");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public LottieTask<T> addFailureListener(LottieListener<Throwable> var1) {
      synchronized (this){} // $VF: monitorenter 

      label87: {
         Throwable var10000;
         label91: {
            LottieResult var2;
            try {
               var2 = this.result;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label91;
            }

            if (var2 != null) {
               try {
                  if (var2.getException() != null) {
                     var1.onResult(var2.getException());
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var16 = false;
                  break label91;
               }
            }

            label79:
            try {
               this.failureListeners.add(var1);
               break label87;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               break label79;
            }
         }

         Throwable var15 = var10000;
         // $VF: monitorexit
         throw var15;
      }

      // $VF: monitorexit
      return this;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public LottieTask<T> addListener(LottieListener<T> var1) {
      synchronized (this){} // $VF: monitorenter 

      label87: {
         Throwable var10000;
         label91: {
            LottieResult var2;
            try {
               var2 = this.result;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label91;
            }

            if (var2 != null) {
               try {
                  if (var2.getValue() != null) {
                     var1.onResult(var2.getValue());
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var16 = false;
                  break label91;
               }
            }

            label79:
            try {
               this.successListeners.add(var1);
               break label87;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               break label79;
            }
         }

         Throwable var15 = var10000;
         // $VF: monitorexit
         throw var15;
      }

      // $VF: monitorexit
      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public LottieTask<T> removeFailureListener(LottieListener<Throwable> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.failureListeners.remove(var1);
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public LottieTask<T> removeListener(LottieListener<T> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.successListeners.remove(var1);
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   private class LottieFutureTask extends FutureTask<LottieResult<T>> {
      final LottieTask this$0;

      LottieFutureTask(Callable<LottieResult<T>> var1, Callable var2) {
         super(var2);
         this.this$0 = var1;
      }

      @Override
      protected void done() {
         if (!this.isCancelled()) {
            Object var1;
            try {
               this.this$0.setResult(this.get());
               return;
            } catch (InterruptedException var2) {
               var1 = var2;
            } catch (ExecutionException var3) {
               var1 = var3;
            }

            this.this$0.setResult(new LottieResult<>((Throwable)var1));
         }
      }
   }
}
