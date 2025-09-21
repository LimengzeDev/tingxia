package com.google.firebase.inject;

public interface Deferred<T> {
   void whenAvailable(Deferred.DeferredHandler<T> var1);

   public interface DeferredHandler<T> {
      void handle(Provider<T> var1);
   }
}
