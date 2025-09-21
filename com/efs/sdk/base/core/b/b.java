package com.efs.sdk.base.core.b;

import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

public final class b {
   private ConcurrentHashMap<Byte, e> a = new ConcurrentHashMap<>();

   public final e a(byte var1) {
      if (!this.a.containsKey(var1)) {
         if (var1 != 1) {
            if (var1 != 2) {
               Log.w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int)var1)));
            } else {
               this.a.putIfAbsent(var1, new d());
            }
         } else {
            this.a.putIfAbsent(var1, new g());
         }
      }

      return this.a.get(var1);
   }
}
