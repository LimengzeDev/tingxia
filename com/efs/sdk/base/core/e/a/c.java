package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.core.util.Log;

public final class c extends a {
   private static boolean c(com.efs.sdk.base.core.d.b var0) {
      return var0.b() || 1 == var0.a.b && !var0.b.a || 1 == var0.a.c;
   }

   @Override
   public final void a(com.efs.sdk.base.core.d.b var1) {
      if (c(var1)) {
         this.b(var1);
      } else {
         byte[] var2 = com.efs.sdk.base.core.util.c.a(var1.c);
         if (var2 == null) {
            Log.w("efs.base", "gzip error");
            this.b(var1);
         } else {
            var1.a(var2);
            var1.a("gzip");
            this.b(var1);
         }
      }
   }
}
