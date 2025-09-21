package com.alibaba.fastjson.util;

import java.util.concurrent.Callable;

public class ModuleUtil {
   private static boolean hasJavaSql;

   static {
      try {
         Class.forName("java.sql.Time");
         hasJavaSql = true;
      } finally {
         ;
      }
   }

   public static <T, U, R> R callWhenHasJavaSql(BiFunction<T, U, R> var0, T var1, U var2) {
      return (R)(hasJavaSql ? var0.apply(var1, var2) : null);
   }

   public static <ARG, T> T callWhenHasJavaSql(Function<ARG, T> var0, ARG var1) {
      return (T)(hasJavaSql ? var0.apply(var1) : null);
   }

   public static <T> T callWhenHasJavaSql(Callable<T> var0) {
      if (hasJavaSql) {
         try {
            return (T)var0.call();
         } catch (Exception var1) {
            throw new RuntimeException(var1);
         }
      } else {
         return null;
      }
   }
}
