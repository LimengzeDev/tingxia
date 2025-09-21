package com.efs.sdk.base.core.util.b;

import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class d {
   public b a;
   private List<com.efs.sdk.base.core.util.a.b<HttpResponse>> b;

   public d(String var1) {
      b var2 = new b();
      this.a = var2;
      var2.a = var1;
   }

   public final c a() {
      c var1 = new c(this.a);
      List var2 = this.b;
      if (var2 != null && var2.size() > 0) {
         var1.a(this.b);
      }

      var2 = HttpEnv.getInstance().getHttpListenerList();
      if (var2 != null && var2.size() > 0) {
         var1.a(var2);
      }

      return var1;
   }

   public final d a(AbsHttpListener var1) {
      if (this.b == null) {
         this.b = new ArrayList<>(5);
      }

      this.b.add(var1);
      return this;
   }

   public final d a(String var1, String var2) {
      if (this.a.f == null) {
         this.a.f = new HashMap<>(5);
      }

      this.a.f.put(var1, var2);
      return this;
   }

   public final d a(Map<String, String> var1) {
      this.a.b = var1;
      return this;
   }
}
