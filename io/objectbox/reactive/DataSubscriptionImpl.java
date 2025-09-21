package io.objectbox.reactive;

import javax.annotation.Nullable;

class DataSubscriptionImpl<T> implements DataSubscription {
   private volatile boolean canceled;
   private DataObserver<T> observer;
   private DataPublisher<T> publisher;
   private Object publisherParam;

   DataSubscriptionImpl(DataPublisher<T> var1, @Nullable Object var2, DataObserver<T> var3) {
      this.publisher = var1;
      this.publisherParam = var2;
      this.observer = var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void cancel() {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            DataPublisher var1;
            try {
               this.canceled = true;
               var1 = this.publisher;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            if (var1 == null) {
               break label55;
            }

            label50:
            try {
               var1.unsubscribe(this.observer, this.publisherParam);
               this.publisher = null;
               this.observer = null;
               this.publisherParam = null;
               break label55;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var9 = false;
               break label50;
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   @Override
   public boolean isCanceled() {
      return this.canceled;
   }
}
