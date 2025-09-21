package com.efs.sdk.base.core.f;

import com.efs.sdk.base.core.controller.ControllerCenter;

public final class f {
   public c a = new c();
   public ControllerCenter b;
   public d c = new d();
   public g d = new g();

   private f() {
   }

   public final b a(String var1, int var2) {
      b var3 = new b("efs_core", var1, this.a.c);
      var3.put("cver", Integer.valueOf(var2));
      return var3;
   }

   public final void a(int var1) {
      ControllerCenter var2 = this.b;
      if (var2 != null) {
         var2.send(this.a("flow_limit", var1));
      }
   }

   public final void a(int var1, String var2) {
      if (this.b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
         b var3 = this.a("flow_limit_type", var1);
         var3.put("code", var2);
         this.b.send(var3);
      }
   }

   public final void a(String var1, String var2, String var3) {
      this.d.a(var1, var2, var3);
   }

   public static final class a {
      private static final f a = new f((byte)0);
   }
}
