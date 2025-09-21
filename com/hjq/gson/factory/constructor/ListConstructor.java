package com.hjq.gson.factory.constructor;

import com.google.gson.internal.ObjectConstructor;
import java.util.ArrayList;
import java.util.List;

public final class ListConstructor implements ObjectConstructor<List<?>> {
   private static final ListConstructor INSTANCE = new ListConstructor();

   public static <T extends ObjectConstructor<?>> T getInstance() {
      return (T)INSTANCE;
   }

   public List<?> construct() {
      return new ArrayList();
   }
}
