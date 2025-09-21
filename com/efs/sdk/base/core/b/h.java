package com.efs.sdk.base.core.b;

import java.io.File;

public final class h implements f {
   @Override
   public final boolean a(File var1) {
      com.efs.sdk.base.core.d.b var2 = com.efs.sdk.base.core.util.b.b(var1.getName());
      if (var2 == null) {
         a.b.a();
         a.b(var1);
         return true;
      } else {
         return !"wa".equals(var2.a.a) && !com.efs.sdk.base.core.c.b.a().a(var2.a.a, var1.length());
      }
   }
}
