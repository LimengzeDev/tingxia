package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.ArrayList;
import java.util.Map;

final class zaao extends zaav {
   final zaaw zaa;
   private final Map<Api.Client, zaal> zac;

   public zaao(Map<Api.Client, zaal> var1, Map var2) {
      super(var1, null);
      this.zaa = var1;
      this.zac = var2;
   }

   @Override
   public final void zaa() {
      com.google.android.gms.common.internal.zal var6 = new com.google.android.gms.common.internal.zal(zaaw.zaf(this.zaa));
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();

      for (Api.Client var10 : this.zac.keySet()) {
         if (var10.requiresGooglePlayServices() && !zaal.zaa(this.zac.get(var10))) {
            var7.add(var10);
         } else {
            var8.add(var10);
         }
      }

      boolean var5 = var7.isEmpty();
      int var1 = -1;
      int var2 = 0;
      int var3 = 0;
      if (var5) {
         int var4 = var8.size();
         var2 = var3;

         while (var2 < var4) {
            Api.Client var16 = (Api.Client)var8.get(var2);
            var3 = var6.zab(zaaw.zac(this.zaa), var16);
            var2++;
            var1 = var3;
            if (var3 == 0) {
               var1 = var3;
               break;
            }
         }
      } else {
         int var14 = var7.size();

         while (var2 < var14) {
            Api.Client var20 = (Api.Client)var7.get(var2);
            var3 = var6.zab(zaaw.zac(this.zaa), var20);
            var2++;
            var1 = var3;
            if (var3 != 0) {
               var1 = var3;
               break;
            }
         }
      }

      if (var1 != 0) {
         ConnectionResult var15 = new ConnectionResult(var1, null);
         zaaw var19 = this.zaa;
         zaaw.zak(var19).zal(new zaam(this, var19, var15));
      } else {
         zaaw var17 = this.zaa;
         if (zaaw.zav(var17) && zaaw.zan(var17) != null) {
            zaaw.zan(var17).zab();
         }

         for (Api.Client var22 : this.zac.keySet()) {
            BaseGmsClient.ConnectionProgressReportCallbacks var18 = this.zac.get(var22);
            if (var22.requiresGooglePlayServices() && var6.zab(zaaw.zac(this.zaa), var22) != 0) {
               zaaw var23 = this.zaa;
               zaaw.zak(var23).zal(new zaan(this, var23, var18));
            } else {
               var22.connect(var18);
            }
         }
      }
   }
}
