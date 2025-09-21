package com.efs.sdk.base.core.config.a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class b {
   public int a = -1;
   String b = "https://";
   String c = "errlog.umeng.com";
   long d = 480L;
   public Map<String, Double> e;
   public Map<String, String> f;
   private Boolean g = null;

   private b() {
      this.e = new HashMap<>();
      this.f = new HashMap<>();
   }

   static b a() {
      b var0 = new b();
      if (ControllerCenter.getGlobalEnvStruct().isIntl()) {
         var0.c = "errlogos.umeng.com";
      } else {
         var0.c = "errlog.umeng.com";
      }

      return var0;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void a(Map<String, String> var1) {
      if (var1.containsKey("gate_way")) {
         String var6 = (String)var1.get("gate_way");
         if (!TextUtils.isEmpty(var6)) {
            this.c = var6;
         }
      }

      if (var1.containsKey("gate_way_https")) {
         String var16 = (String)var1.get("gate_way_https");
         if (!TextUtils.isEmpty(var16)) {
            if (Boolean.parseBoolean(var16)) {
               var16 = "https://";
            } else {
               var16 = "http://";
            }

            this.b = var16;
         }
      }

      label112:
      try {
         if (var1.containsKey("updateInteval")) {
            String var18 = (String)var1.get("updateInteval");
            if (!TextUtils.isEmpty(var18)) {
               this.d = Long.parseLong(var18);
            }
         }
      } catch (Throwable var15) {
         var15.printStackTrace();
         break label112;
      }

      HashMap var19 = new HashMap();

      for (Entry var9 : var1.entrySet()) {
         String var8 = (String)var9.getKey();
         if (var8.startsWith("data_sampling_rate_") || var8.startsWith("file_sampling_rate_")) {
            var8 = var8.replace("data_sampling_rate_", "").replace("file_sampling_rate_", "");
            String var21 = (String)var9.getValue();
            double var4 = 100.0;

            double var2;
            try {
               var2 = Double.parseDouble(var21);
            } finally {
               ;
            }

            var19.put(var8, var2);
         }
      }

      this.e = var19;
      this.f = var1;
   }
}
