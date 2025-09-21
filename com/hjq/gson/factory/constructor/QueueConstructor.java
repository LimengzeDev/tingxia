package com.hjq.gson.factory.constructor;

import com.google.gson.internal.ObjectConstructor;
import java.util.ArrayDeque;
import java.util.Queue;

public final class QueueConstructor implements ObjectConstructor<Queue<?>> {
   private static final QueueConstructor INSTANCE = new QueueConstructor();

   public static <T extends ObjectConstructor<?>> T getInstance() {
      return (T)INSTANCE;
   }

   public Queue<?> construct() {
      return new ArrayDeque();
   }
}
