package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;

final class zab implements zah {
   final Activity zaa;
   final Bundle zab;
   final Bundle zac;
   final DeferredLifecycleHelper zad;

   zab(DeferredLifecycleHelper var1, Activity var2, Bundle var3, Bundle var4) {
      this.zad = var1;
      this.zaa = var2;
      this.zab = var3;
      this.zac = var4;
   }

   @Override
   public final int zaa() {
      return 0;
   }

   @Override
   public final void zab(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zaa(this.zad).onInflate(this.zaa, this.zab, this.zac);
   }
}
