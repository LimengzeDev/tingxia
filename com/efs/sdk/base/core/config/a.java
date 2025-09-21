package com.efs.sdk.base.core.config;

import android.text.TextUtils;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class a {
   private Map<String, Object> a = new ConcurrentHashMap<>();

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final List<AbsSection> a(String var1) {
      ArrayList var2 = new ArrayList();
      KVSection var3 = new KVSection("global_head");
      KVSection var6 = var3.put("type", var1)
         .put("appid", this.a.get("appid"))
         .put("wid", this.a.get("wid"))
         .put("pid", this.a.get("pid"))
         .put("pkg", this.a.get("pkg"))
         .put("ver", this.a.get("ver"))
         .put("vcode", this.a.get("vcode"))
         .put("ps", this.a.get("ps"))
         .put("stime", this.a.get("stime"));
      com.efs.sdk.base.core.a.a.a();
      KVSection var7 = var6.put("ctime", com.efs.sdk.base.core.a.a.b() / 1000L);
      com.efs.sdk.base.core.a.a.a();
      var7.put("w_tm", com.efs.sdk.base.core.a.a.b() / 1000L).put("sdk_ver", this.a.get("sdk_ver"));
      var1 = String.valueOf(this.b("uid", ""));
      if (!TextUtils.isEmpty(var1)) {
         var3.put("uid", var1);
      }

      var2.add(var3);
      var3 = new KVSection("device_info");
      var3.put("lang", this.a.get("lang"))
         .put("brand", this.a.get("brand"))
         .put("model", this.a.get("model"))
         .put("build_model", this.a.get("build_model"))
         .put("rom", this.a.get("rom"))
         .put("sdk", this.a.get("sdk"))
         .put("dsp_h", this.a.get("dsp_h"))
         .put("dsp_w", this.a.get("dsp_w"))
         .put("tzone", this.a.get("tzone"))
         .put("net", this.a.get("net"))
         .put("fr", this.a.get("fr"));

      label42:
      try {
         if (this.a.containsKey("um_access")) {
            var3.put("um_access", this.a.get("um_access"));
         }

         if (this.a.containsKey("um_access_subtype")) {
            var3.put("um_access_subtype", this.a.get("um_access_subtype"));
         }

         if (this.a.containsKey("um_network_type")) {
            var3.put("um_network_type", this.a.get("um_network_type"));
         }
      } catch (Throwable var5) {
         var5.printStackTrace();
         break label42;
      }

      var2.add(var3);
      return var2;
   }

   public final Map<String, Object> a() {
      HashMap var1 = new HashMap<>(this.a);
      com.efs.sdk.base.core.a.a.a();
      var1.put("ctime", com.efs.sdk.base.core.a.a.b() / 1000L);
      com.efs.sdk.base.core.a.a.a();
      var1.put("w_tm", com.efs.sdk.base.core.a.a.b() / 1000L);
      return var1;
   }

   public final void a(String var1, Object var2) {
      this.a.put(var1, var2);
   }

   final Object b(String var1, Object var2) {
      Object var3 = this.a.get(var1);
      return var3 == null && !this.a.containsKey(var1) ? var2 : var3;
   }
}
