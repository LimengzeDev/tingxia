package com.google.firebase.database;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ServerValue {
   public static final Map<String, String> TIMESTAMP = createScalarServerValuePlaceholder("timestamp");

   private static Map<String, Map<String, Object>> createParameterizedServerValuePlaceholder(String var0, Object var1) {
      HashMap var2 = new HashMap();
      var2.put(var0, var1);
      HashMap var3 = new HashMap();
      var3.put(".sv", Collections.unmodifiableMap(var2));
      return Collections.unmodifiableMap(var3);
   }

   private static Map<String, String> createScalarServerValuePlaceholder(String var0) {
      HashMap var1 = new HashMap();
      var1.put(".sv", var0);
      return Collections.unmodifiableMap(var1);
   }

   public static final Object increment(double var0) {
      return createParameterizedServerValuePlaceholder("increment", var0);
   }

   public static final Object increment(long var0) {
      return createParameterizedServerValuePlaceholder("increment", var0);
   }
}
