package com.efs.sdk.base.core.f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import java.util.concurrent.atomic.AtomicInteger;

public final class d extends a {
   public AtomicInteger b;
   private AtomicInteger c = new AtomicInteger(0);
   private AtomicInteger d = new AtomicInteger(0);
   private AtomicInteger e;
   private AtomicInteger f;

   public d() {
      this.b = new AtomicInteger(0);
      this.e = new AtomicInteger(0);
      this.f = new AtomicInteger(0);
   }

   @Override
   public final void a() {
      if (this.c.get() != 0 || this.d.get() != 0 || this.b.get() != 0 || this.f.get() != 0 || this.e.get() != 0) {
         if (this.a != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            ControllerCenter var6 = this.a;
            int var5 = this.c.get();
            int var2 = this.d.get();
            int var4 = this.b.get();
            int var3 = this.f.get();
            int var1 = this.e.get();
            b var7 = new b("efs_core", "lf_st", f.a.a().a.c);
            var7.put("create_cnt", Integer.valueOf(var5));
            var7.put("cache_cnt", Integer.valueOf(var2));
            var7.put("req_cnt", Integer.valueOf(var4));
            var7.put("err_cnt", Integer.valueOf(var3));
            var7.put("expire_cnt", Integer.valueOf(var1));
            this.c.addAndGet(var5 * -1);
            this.d.addAndGet(var2 * -1);
            this.b.addAndGet(var4 * -1);
            this.f.addAndGet(var3 * -1);
            this.e.addAndGet(var1 * -1);
            var6.send(var7);
         }
      }
   }

   public final void b() {
      this.c.incrementAndGet();
   }

   public final void c() {
      this.d.incrementAndGet();
   }

   public final void d() {
      this.e.incrementAndGet();
   }

   public final void e() {
      this.f.incrementAndGet();
   }
}
