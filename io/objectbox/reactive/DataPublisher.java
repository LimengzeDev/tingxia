package io.objectbox.reactive;

import javax.annotation.Nullable;

public interface DataPublisher<T> {
   void publishSingle(DataObserver<T> var1, @Nullable Object var2);

   void subscribe(DataObserver<T> var1, @Nullable Object var2);

   void unsubscribe(DataObserver<T> var1, @Nullable Object var2);
}
