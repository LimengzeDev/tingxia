package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class bf implements Serializable {
   private static Map<Class<? extends at>, Map<? extends ba, bf>> d = new HashMap<>();
   public final String a;
   public final byte b;
   public final bg c;

   public bf(String var1, byte var2, bg var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public static Map<? extends ba, bf> a(Class<? extends at> var0) {
      if (!d.containsKey(var0)) {
         try {
            var0.newInstance();
         } catch (InstantiationException var3) {
            StringBuilder var2 = new StringBuilder();
            var2.append("InstantiationException for TBase class: ");
            var2.append(var0.getName());
            var2.append(", message: ");
            var2.append(var3.getMessage());
            throw new RuntimeException(var2.toString());
         } catch (IllegalAccessException var4) {
            StringBuilder var1 = new StringBuilder();
            var1.append("IllegalAccessException for TBase class: ");
            var1.append(var0.getName());
            var1.append(", message: ");
            var1.append(var4.getMessage());
            throw new RuntimeException(var1.toString());
         }
      }

      return d.get(var0);
   }

   public static void a(Class<? extends at> var0, Map<? extends ba, bf> var1) {
      d.put(var0, var1);
   }
}
