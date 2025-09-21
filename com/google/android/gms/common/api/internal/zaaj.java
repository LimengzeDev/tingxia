package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Set;

public final class zaaj implements zabf {
   private final zabi zaa;
   private boolean zab = false;

   public zaaj(zabi var1) {
      this.zaa = var1;
   }

   @Override
   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T zaa(T var1) {
      this.zab((T)var1);
      return (T)var1;
   }

   @Override
   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zab(T var1) {
      try {
         this.zaa.zag.zai.zaa(var1);
         zabe var2 = this.zaa.zag;
         Api.AnyClientKey var3 = var1.getClientKey();
         Api.Client var5 = var2.zac.get(var3);
         Preconditions.checkNotNull(var5, "Appropriate Api was not requested.");
         if (!var5.isConnected() && this.zaa.zab.containsKey(var1.getClientKey())) {
            Status var6 = new Status(17);
            var1.setFailedResult(var6);
         } else {
            var1.run(var5);
         }
      } catch (DeadObjectException var4) {
         this.zaa.zal(new zaah(this, this));
      }

      return (T)var1;
   }

   @Override
   public final void zad() {
   }

   @Override
   public final void zae() {
      if (this.zab) {
         this.zab = false;
         this.zaa.zal(new zaai(this, this));
      }
   }

   final void zaf() {
      if (this.zab) {
         this.zab = false;
         this.zaa.zag.zai.zab();
         this.zaj();
      }
   }

   @Override
   public final void zag(Bundle var1) {
   }

   @Override
   public final void zah(ConnectionResult var1, Api<?> var2, boolean var3) {
   }

   @Override
   public final void zai(int var1) {
      this.zaa.zak(null);
      this.zaa.zah.zac(var1, this.zab);
   }

   @Override
   public final boolean zaj() {
      if (this.zab) {
         return false;
      } else {
         Set var1 = this.zaa.zag.zah;
         if (var1 != null && !var1.isEmpty()) {
            this.zab = true;
            Iterator var2 = var1.iterator();

            while (var2.hasNext()) {
               ((zada)var2.next()).zah();
            }

            return false;
         } else {
            this.zaa.zak(null);
            return true;
         }
      }
   }
}
