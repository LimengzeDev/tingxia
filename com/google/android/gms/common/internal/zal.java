package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;

public final class zal {
   private final SparseIntArray zaa = new SparseIntArray();
   private GoogleApiAvailabilityLight zab;

   public zal() {
      this(GoogleApiAvailability.getInstance());
   }

   public zal(GoogleApiAvailabilityLight var1) {
      Preconditions.checkNotNull(var1);
      this.zab = var1;
   }

   public final int zaa(Context var1, int var2) {
      return this.zaa.get(var2, -1);
   }

   public final int zab(Context var1, Api.Client var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      boolean var7 = var2.requiresGooglePlayServices();
      byte var4 = 0;
      if (!var7) {
         return 0;
      } else {
         int var5 = var2.getMinApkVersion();
         int var3 = this.zaa(var1, var5);
         if (var3 == -1) {
            var3 = 0;

            while (true) {
               if (var3 >= this.zaa.size()) {
                  var3 = -1;
                  break;
               }

               int var6 = this.zaa.keyAt(var3);
               if (var6 > var5 && this.zaa.get(var6) == 0) {
                  var3 = var4;
                  break;
               }

               var3++;
            }

            if (var3 == -1) {
               var3 = this.zab.isGooglePlayServicesAvailable(var1, var5);
            }

            this.zaa.put(var5, var3);
         }

         return var3;
      }
   }

   public final void zac() {
      this.zaa.clear();
   }
}
