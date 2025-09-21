package com.hjq.gson.factory.constructor;

import com.google.gson.internal.ObjectConstructor;
import java.util.SortedSet;
import java.util.TreeSet;

public final class SortedSetConstructor implements ObjectConstructor<SortedSet<?>> {
   private static final SortedSetConstructor INSTANCE = new SortedSetConstructor();

   public static <T extends ObjectConstructor<?>> T getInstance() {
      return (T)INSTANCE;
   }

   public SortedSet<?> construct() {
      return new TreeSet();
   }
}
