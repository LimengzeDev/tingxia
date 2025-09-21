package com.hjq.gson.factory.constructor;

import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.ObjectConstructor;

public final class LinkedTreeMapConstructor implements ObjectConstructor<LinkedTreeMap<?, ?>> {
   private static final LinkedTreeMapConstructor INSTANCE = new LinkedTreeMapConstructor();

   public static <T extends ObjectConstructor<?>> T getInstance() {
      return (T)INSTANCE;
   }

   public LinkedTreeMap<?, ?> construct() {
      return new LinkedTreeMap();
   }
}
