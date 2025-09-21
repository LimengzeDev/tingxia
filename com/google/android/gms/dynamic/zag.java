package com.google.android.gms.dynamic;

final class zag implements zah {
   final DeferredLifecycleHelper zaa;

   zag(DeferredLifecycleHelper var1) {
      this.zaa = var1;
   }

   @Override
   public final int zaa() {
      return 5;
   }

   @Override
   public final void zab(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zaa(this.zaa).onResume();
   }
}
