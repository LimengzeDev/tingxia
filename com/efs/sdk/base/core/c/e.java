package com.efs.sdk.base.core.c;

import com.efs.sdk.base.http.HttpResponse;

public final class e implements Runnable {
   private com.efs.sdk.base.core.d.b a;
   private c b;
   private String c;

   public e(com.efs.sdk.base.core.d.b var1, c var2, String var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   @Override
   public final void run() {
      HttpResponse var5;
      label17: {
         com.efs.sdk.base.core.d.b var2 = this.a;
         if (var2 != null) {
            c var3 = this.b;
            if (var3 != null) {
               var5 = var3.a(var2, true);
               break label17;
            }
         }

         var5 = new HttpResponse();
      }

      d var6 = d.a();
      String var4 = this.c;
      int var1;
      if (var5.succ) {
         var1 = 0;
      } else {
         var1 = var5.getHttpCode();
      }

      var6.a(var4, var1);
      this.c = null;
      this.b = null;
   }
}
