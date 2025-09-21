package com.efs.sdk.net.b;

import java.util.Map;

public final class a {
   public static long a(Map<String, Long> var0, String var1, String var2) {
      if (var0.containsKey(var1) && var0.containsKey(var2)) {
         Long var4 = (Long)var0.get(var2);
         Long var3 = (Long)var0.get(var1);
         return var4 - var3;
      } else {
         return 0L;
      }
   }
}
