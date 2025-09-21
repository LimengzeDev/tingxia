package io.objectbox.android;

import androidx.lifecycle.LiveData;
import io.objectbox.query.Query;
import io.objectbox.reactive.DataObserver;
import io.objectbox.reactive.DataSubscription;
import java.util.List;

public class ObjectBoxLiveData<T> extends LiveData<List<T>> {
   private final DataObserver<List<T>> listener = new ObjectBoxLiveData$$ExternalSyntheticLambda0(this);
   private final Query<T> query;
   private DataSubscription subscription;

   public ObjectBoxLiveData(Query<T> var1) {
      this.query = var1;
   }

   protected void onActive() {
      if (this.subscription == null) {
         this.subscription = this.query.subscribe().observer(this.listener);
      }
   }

   protected void onInactive() {
      if (!this.hasObservers()) {
         this.subscription.cancel();
         this.subscription = null;
      }
   }
}
