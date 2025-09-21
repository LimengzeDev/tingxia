package com.efs.sdk.base.core.f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public final class g extends com.efs.sdk.base.core.f.a {
   private ConcurrentHashMap<String, g.a> b = new ConcurrentHashMap<>(10);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void a() {
      try {
         if (this.a == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            return;
         }
      } catch (Throwable var29) {
         boolean var10001 = false;
         return;
      }

      Iterator var5;
      try {
         var5 = this.b.entrySet().iterator();
      } catch (Throwable var28) {
         boolean var30 = false;
         return;
      }

      while (true) {
         int var1;
         g.a var6;
         try {
            if (!var5.hasNext()) {
               break;
            }

            var6 = (g.a)((Entry)var5.next()).getValue();
            var1 = var6.d.get();
         } catch (Throwable var27) {
            boolean var31 = false;
            break;
         }

         if (var1 > 0) {
            try {
               ControllerCenter var2 = this.a;
               String var9 = var6.a;
               String var8 = var6.b;
               String var4 = var6.c;
               String var3 = f.a.a().a.c;
               b var7 = new b("efs_core", "req_succ_rate", var3);
               var7.put("rep_code", var9);
               var7.put("px_code", var8);
               var7.put("path", var4);
               var7.put("cnt", Integer.valueOf(var1));
               var2.send(var7);
               var6.d.addAndGet(var1 * -1);
            } catch (Throwable var26) {
               boolean var32 = false;
               break;
            }
         }
      }
   }

   final void a(String var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append("_");
      var4.append(var2);
      var4.append("_");
      var4.append(var3.trim());
      String var5 = var4.toString();
      if (!this.b.containsKey(var5) || this.b.get(var5) == null) {
         this.b.putIfAbsent(var5, new g.a(var1, var2, var3));
      }

      this.b.get(var5).d.incrementAndGet();
   }

   static final class a {
      String a;
      String b;
      String c;
      AtomicInteger d = new AtomicInteger(0);

      a(String var1, String var2, String var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }
   }
}
