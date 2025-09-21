package com.google.android.gms.dynamic;

import android.os.Bundle;

final class zac implements zah {
   final Bundle zaa;
   final DeferredLifecycleHelper zab;

   zac(DeferredLifecycleHelper var1, Bundle var2) {
      this.zab = var1;
      this.zaa = var2;
   }

   @Override
   public final int zaa() {
      return 1;
   }

   @Override
   public final void zab(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zaa(this.zab).onCreate(this.zaa);
   }
}
