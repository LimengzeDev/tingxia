package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

public final class d extends a {
   private ILogEncryptAction b;

   public d() {
      if (ControllerCenter.getGlobalEnvStruct().getLogEncryptAction() == null) {
         this.b = new com.efs.sdk.base.core.e.b();
      } else {
         this.b = ControllerCenter.getGlobalEnvStruct().getLogEncryptAction();
      }
   }

   @Override
   public final void a(com.efs.sdk.base.core.d.b var1) {
      int var2 = var1.a.e;
      boolean var3 = false;
      boolean var5;
      if (1 != var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      label33: {
         if (!var5 && !"wa".equals(var1.a.a) && !"startperf".equals(var1.a.a) && (1 != var1.a.b || var1.b.a)) {
            var5 = var3;
            if (1 != var1.a.c) {
               break label33;
            }
         }

         var5 = true;
      }

      if (var5) {
         this.b(var1);
      } else {
         byte[] var4 = this.b.encrypt(ControllerCenter.getGlobalEnvStruct().getSecret(), var1.c);
         if (var4 != null) {
            var1.a(var4);
            var1.a(this.b.getDeVal());
         }

         this.b(var1);
      }
   }
}
