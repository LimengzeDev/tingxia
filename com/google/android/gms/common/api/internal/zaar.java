package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

final class zaar extends com.google.android.gms.signin.internal.zac {
   private final WeakReference<zaaw> zaa;

   zaar(zaaw var1) {
      this.zaa = new WeakReference<>(var1);
   }

   @Override
   public final void zab(com.google.android.gms.signin.internal.zak var1) {
      zaaw var2 = this.zaa.get();
      if (var2 != null) {
         zaaw.zak(var2).zal(new zaaq(this, var2, var2, var1));
      }
   }
}
