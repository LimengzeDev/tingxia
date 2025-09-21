package com.efs.sdk.base.http;

import com.efs.sdk.base.core.util.a.b;

public abstract class AbsHttpListener implements b<HttpResponse> {
   public abstract void onError(HttpResponse var1);

   public abstract void onSuccess(HttpResponse var1);

   public void result(HttpResponse var1) {
      if (var1 != null && var1.succ) {
         this.onSuccess(var1);
      } else {
         this.onError(var1);
      }
   }
}
