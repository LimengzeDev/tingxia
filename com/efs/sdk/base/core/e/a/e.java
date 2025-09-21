package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.http.HttpResponse;

public final class e extends a {
   @Override
   public final void a(com.efs.sdk.base.core.d.b var1) {
      if (!var1.b.a) {
         this.b(var1);
      } else {
         com.efs.sdk.base.core.c.d var2 = com.efs.sdk.base.core.c.d.a();
         HttpResponse var3;
         if (var1.b.b && !com.efs.sdk.base.core.c.b.a().a(var1.a.a, var1.a())) {
            var3 = new HttpResponse();
            var3.data = "flow_limit";
         } else {
            com.efs.sdk.base.core.f.f.a.a().c.b();
            com.efs.sdk.base.core.f.f.a.a().c.c();
            var3 = var2.b.a(var1, false);
         }

         var1.b.c = var3;
         this.b(var1);
      }
   }
}
