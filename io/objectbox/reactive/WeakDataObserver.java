package io.objectbox.reactive;

import java.lang.ref.WeakReference;

public class WeakDataObserver<T> implements DataObserver<T>, DelegatingObserver {
   private DataSubscription subscription;
   private final WeakReference<DataObserver<T>> weakDelegate;

   WeakDataObserver(DataObserver<T> var1) {
      this.weakDelegate = new WeakReference<>(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof WeakDataObserver) {
         DataObserver var2 = this.weakDelegate.get();
         return var2 != null && var2 == ((WeakDataObserver)var1).weakDelegate.get() ? true : super.equals(var1);
      } else {
         return false;
      }
   }

   @Override
   public DataObserver<T> getObserverDelegate() {
      return this.weakDelegate.get();
   }

   @Override
   public int hashCode() {
      DataObserver var1 = this.weakDelegate.get();
      return var1 != null ? var1.hashCode() : super.hashCode();
   }

   @Override
   public void onData(T var1) {
      DataObserver var2 = this.weakDelegate.get();
      if (var2 != null) {
         var2.onData(var1);
      } else {
         this.subscription.cancel();
      }
   }

   public void setSubscription(DataSubscription var1) {
      this.subscription = var1;
   }
}
