package com.efs.sdk.base.core.util.b;

import com.efs.sdk.base.core.util.a.e;
import com.efs.sdk.base.http.HttpResponse;

public final class c extends e<HttpResponse> {
   public b a;

   c(b var1) {
      super(var1);
      this.a = var1;
   }

   public final HttpResponse b() {
      this.a.e = "post";
      return this.a();
   }
}
