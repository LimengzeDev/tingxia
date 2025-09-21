package com.hjq.gson.factory.constructor;

import com.google.gson.internal.ObjectConstructor;
import java.util.LinkedHashMap;

public final class LinkedHashMapConstructor implements ObjectConstructor<LinkedHashMap<?, ?>> {
   private static final LinkedHashMapConstructor INSTANCE = new LinkedHashMapConstructor();

   public static <T extends ObjectConstructor<?>> T getInstance() {
      return (T)INSTANCE;
   }

   public LinkedHashMap<?, ?> construct() {
      return new LinkedHashMap();
   }
}
