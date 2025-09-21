package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class CallbackToFutureAdapter {
   private CallbackToFutureAdapter() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static <T> ListenableFuture<T> getFuture(CallbackToFutureAdapter.Resolver<T> var0) {
      CallbackToFutureAdapter.Completer var2 = new CallbackToFutureAdapter.Completer();
      CallbackToFutureAdapter.SafeFuture var1 = new CallbackToFutureAdapter.SafeFuture(var2);
      var2.future = var1;
      var2.tag = var0.getClass();

      Exception var10000;
      label28: {
         try {
            var5 = var0.attachCompleter(var2);
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label28;
         }

         if (var5 == null) {
            return var1;
         }

         try {
            var2.tag = var5;
            return var1;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var7 = false;
         }
      }

      Exception var6 = var10000;
      var1.setException(var6);
      return var1;
   }

   public static final class Completer<T> {
      private boolean attemptedSetting;
      private ResolvableFuture<Void> cancellationFuture = ResolvableFuture.create();
      CallbackToFutureAdapter.SafeFuture<T> future;
      Object tag;

      Completer() {
      }

      private void setCompletedNormally() {
         this.tag = null;
         this.future = null;
         this.cancellationFuture = null;
      }

      public void addCancellationListener(Runnable var1, Executor var2) {
         ResolvableFuture var3 = this.cancellationFuture;
         if (var3 != null) {
            var3.addListener(var1, var2);
         }
      }

      @Override
      protected void finalize() {
         CallbackToFutureAdapter.SafeFuture var2 = this.future;
         if (var2 != null && !var2.isDone()) {
            StringBuilder var1 = new StringBuilder();
            var1.append("The completer object was garbage collected - this future would otherwise never complete. The tag was: ");
            var1.append(this.tag);
            var2.setException(new CallbackToFutureAdapter.FutureGarbageCollectedException(var1.toString()));
         }

         if (!this.attemptedSetting) {
            ResolvableFuture var3 = this.cancellationFuture;
            if (var3 != null) {
               var3.set(null);
            }
         }
      }

      void fireCancellationListeners() {
         this.tag = null;
         this.future = null;
         this.cancellationFuture.set(null);
      }

      public boolean set(T var1) {
         boolean var2 = true;
         this.attemptedSetting = true;
         CallbackToFutureAdapter.SafeFuture var3 = this.future;
         if (var3 == null || !var3.set(var1)) {
            var2 = false;
         }

         if (var2) {
            this.setCompletedNormally();
         }

         return var2;
      }

      public boolean setCancelled() {
         boolean var1 = true;
         this.attemptedSetting = true;
         CallbackToFutureAdapter.SafeFuture var2 = this.future;
         if (var2 == null || !var2.cancelWithoutNotifyingCompleter(true)) {
            var1 = false;
         }

         if (var1) {
            this.setCompletedNormally();
         }

         return var1;
      }

      public boolean setException(Throwable var1) {
         boolean var2 = true;
         this.attemptedSetting = true;
         CallbackToFutureAdapter.SafeFuture var3 = this.future;
         if (var3 == null || !var3.setException(var1)) {
            var2 = false;
         }

         if (var2) {
            this.setCompletedNormally();
         }

         return var2;
      }
   }

   static final class FutureGarbageCollectedException extends Throwable {
      FutureGarbageCollectedException(String var1) {
         super(var1);
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Throwable fillInStackTrace() {
         synchronized (this){} // $VF: monitorenter 
         // $VF: monitorexit
         return this;
      }
   }

   public interface Resolver<T> {
      Object attachCompleter(CallbackToFutureAdapter.Completer<T> var1) throws Exception;
   }

   private static final class SafeFuture<T> implements ListenableFuture<T> {
      final WeakReference<CallbackToFutureAdapter.Completer<T>> completerWeakReference;
      private final AbstractResolvableFuture<T> delegate = new AbstractResolvableFuture<T>(this) {
         final CallbackToFutureAdapter.SafeFuture this$0;

         {
            this.this$0 = var1;
         }

         @Override
         protected String pendingToString() {
            CallbackToFutureAdapter.Completer var2 = this.this$0.completerWeakReference.get();
            if (var2 == null) {
               return "Completer object has been garbage collected, future will fail soon";
            } else {
               StringBuilder var1 = new StringBuilder();
               var1.append("tag=[");
               var1.append(var2.tag);
               var1.append("]");
               return var1.toString();
            }
         }
      };

      SafeFuture(CallbackToFutureAdapter.Completer<T> var1) {
         this.completerWeakReference = new WeakReference<>(var1);
      }

      public void addListener(Runnable var1, Executor var2) {
         this.delegate.addListener(var1, var2);
      }

      public boolean cancel(boolean var1) {
         CallbackToFutureAdapter.Completer var2 = this.completerWeakReference.get();
         var1 = this.delegate.cancel(var1);
         if (var1 && var2 != null) {
            var2.fireCancellationListeners();
         }

         return var1;
      }

      boolean cancelWithoutNotifyingCompleter(boolean var1) {
         return this.delegate.cancel(var1);
      }

      public T get() throws InterruptedException, ExecutionException {
         return this.delegate.get();
      }

      public T get(long var1, TimeUnit var3) throws InterruptedException, ExecutionException, TimeoutException {
         return this.delegate.get(var1, var3);
      }

      public boolean isCancelled() {
         return this.delegate.isCancelled();
      }

      public boolean isDone() {
         return this.delegate.isDone();
      }

      boolean set(T var1) {
         return this.delegate.set((T)var1);
      }

      boolean setException(Throwable var1) {
         return this.delegate.setException(var1);
      }

      @Override
      public String toString() {
         return this.delegate.toString();
      }
   }
}
