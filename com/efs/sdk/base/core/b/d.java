package com.efs.sdk.base.core.b;

import com.efs.sdk.base.core.controller.ControllerCenter;
import java.io.File;

public final class d implements e {
   @Override
   public final void a(com.efs.sdk.base.core.d.b var1) {
      if (var1.c != null) {
         String var2 = com.efs.sdk.base.core.util.b.a(var1);
         com.efs.sdk.base.core.util.b.a(
            new File(com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), var2),
            var1.c
         );
         com.efs.sdk.base.core.f.f.a.a().c.b();
         com.efs.sdk.base.core.f.f.a.a().c.c();
      }
   }

   @Override
   public final void a(File var1) {
      com.efs.sdk.base.core.util.b.a(
         var1, com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid())
      );
   }

   @Override
   public final void a(String var1) {
   }

   @Override
   public final boolean a(File var1, com.efs.sdk.base.core.d.b var2) {
      if (!var1.exists()) {
         return false;
      } else {
         var2.d = var1;
         var2.c();
         var2.b(1);
         return true;
      }
   }
}
