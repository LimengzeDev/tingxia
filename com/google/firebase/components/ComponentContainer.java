package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Set;

public interface ComponentContainer {
   <T> T get(Class<T> var1);

   <T> Deferred<T> getDeferred(Class<T> var1);

   <T> Provider<T> getProvider(Class<T> var1);

   <T> Set<T> setOf(Class<T> var1);

   <T> Provider<Set<T>> setOfProvider(Class<T> var1);
}
