package com.google.android.gms.dynamic;

final class zaf implements zah {
   final DeferredLifecycleHelper zaa;

   zaf(DeferredLifecycleHelper var1) {
      this.zaa = var1;
   }

   @Override
   public final int zaa() {
      return 4;
   }

   @Override
   public final void zab(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zaa(this.zaa).onStart();
   }
}
