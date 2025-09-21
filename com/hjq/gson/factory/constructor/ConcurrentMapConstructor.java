package com.hjq.gson.factory.constructor;

import com.google.gson.internal.ObjectConstructor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class ConcurrentMapConstructor implements ObjectConstructor<ConcurrentMap<?, ?>> {
   private static final ConcurrentMapConstructor INSTANCE = new ConcurrentMapConstructor();

   public static <T extends ObjectConstructor<?>> T getInstance() {
      return (T)INSTANCE;
   }

   public ConcurrentMap<?, ?> construct() {
      return new ConcurrentHashMap();
   }
}
