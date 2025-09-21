package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

public class ay {
   public static ax a(Class<? extends ax> var0, int var1) {
      try {
         return (ax)var0.getMethod("findByValue", int.class).invoke(null, var1);
      } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException var2) {
         return null;
      }
   }
}
