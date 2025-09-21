package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.core.controller.ControllerCenter;

public final class b extends a {
   @Override
   public final void a(com.efs.sdk.base.core.d.b var1) {
      if (var1.b.a) {
         this.b(var1);
      } else {
         com.efs.sdk.base.core.b.a var3 = com.efs.sdk.base.core.b.a.b.a();
         if (!"wa".equals(var1.a.a) && !com.efs.sdk.base.core.b.c.a().a) {
            if (!var3.a) {
               com.efs.sdk.base.core.f.f var4 = com.efs.sdk.base.core.f.f.a.a();
               int var2 = com.efs.sdk.base.core.config.a.c.a().d.a;
               if (var4.b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                  var4.b.send(var4.a("disk_limit", var2));
               }
            }

            var3.a = true;
         } else if (var1.a.c != 0 || var1.c != null && var1.c.length != 0) {
            com.efs.sdk.base.core.b.e var5 = var3.c.a(var1.a.b);
            if (var5 != null) {
               var5.a(var1);
            }
         }
      }
   }
}
