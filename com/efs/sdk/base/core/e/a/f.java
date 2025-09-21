package com.efs.sdk.base.core.e.a;

public final class f extends a {
   @Override
   public final void a(com.efs.sdk.base.core.d.b var1) {
      double var2;
      label21: {
         com.efs.sdk.base.core.config.a.c var6 = com.efs.sdk.base.core.config.a.c.a();
         String var5 = var1.a.a;
         com.efs.sdk.base.core.config.a.b var8 = var6.d;
         if (var8.e.containsKey(var5)) {
            Double var7 = var8.e.get(var5);
            if (var7 != null) {
               var2 = var7;
               break label21;
            }
         }

         var2 = 100.0;
      }

      boolean var4;
      if (com.efs.sdk.base.core.config.a.c.a.nextDouble() * 100.0 <= var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.b(var1);
      }
   }
}
