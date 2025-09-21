package com.google.firebase.events;

import java.util.concurrent.Executor;

public interface Subscriber {
   <T> void subscribe(Class<T> var1, EventHandler<? super T> var2);

   <T> void subscribe(Class<T> var1, Executor var2, EventHandler<? super T> var3);

   <T> void unsubscribe(Class<T> var1, EventHandler<? super T> var2);
}
