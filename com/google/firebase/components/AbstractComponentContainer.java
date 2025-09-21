package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Set;

abstract class AbstractComponentContainer implements ComponentContainer {
   @Override
   public <T> T get(Class<T> var1) {
      Provider var2 = this.getProvider(var1);
      return (T)(var2 == null ? null : var2.get());
   }

   @Override
   public <T> Set<T> setOf(Class<T> var1) {
      return this.<T>setOfProvider(var1).get();
   }
}
