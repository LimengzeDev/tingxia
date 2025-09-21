package com.hjq.gson.factory.constructor;

import com.google.gson.internal.ObjectConstructor;
import java.util.SortedMap;
import java.util.TreeMap;

public final class SortedMapConstructor implements ObjectConstructor<SortedMap<?, ?>> {
   private static final SortedMapConstructor INSTANCE = new SortedMapConstructor();

   public static <T extends ObjectConstructor<?>> T getInstance() {
      return (T)INSTANCE;
   }

   public SortedMap<?, ?> construct() {
      return new TreeMap();
   }
}
