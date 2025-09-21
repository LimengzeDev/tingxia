package com.efs.sdk.pa;

import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;

public final class a implements PAANRListener {
   private PAFactory a;
   private PATraceListener b;

   public a(PAFactory var1) {
      this.a = var1;
      this.b = var1.getTraceListener();
      boolean var2 = var1.getConfigManager().enableTracer();
      if (var2 || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
         c.a(this.a, "patracepv", null);
      }

      PATraceListener var3 = this.b;
      if (var3 != null) {
         var3.onCheck(var2);
      }
   }

   @Override
   public final void anrStack(String var1) {
      if (var1 != null && var1.length() > 200) {
         c.a(this.a, "patrace", var1);
         PATraceListener var2 = this.b;
         if (var2 != null) {
            var2.onAnrTrace();
         }
      }
   }

   @Override
   public final void unexcept(Object var1) {
      PATraceListener var2 = this.b;
      if (var2 != null) {
         var2.onUnexcept(var1);
      }
   }
}
