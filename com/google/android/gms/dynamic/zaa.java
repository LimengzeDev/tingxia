package com.google.android.gms.dynamic;

import java.util.Iterator;

final class zaa implements OnDelegateCreatedListener {
   final DeferredLifecycleHelper zaa;

   zaa(DeferredLifecycleHelper var1) {
      this.zaa = var1;
   }

   @Override
   public final void onDelegateCreated(LifecycleDelegate var1) {
      DeferredLifecycleHelper.zac(this.zaa, var1);
      Iterator var2 = DeferredLifecycleHelper.zab(this.zaa).iterator();

      while (var2.hasNext()) {
         ((zah)var2.next()).zab(DeferredLifecycleHelper.zaa(this.zaa));
      }

      DeferredLifecycleHelper.zab(this.zaa).clear();
      DeferredLifecycleHelper.zad(this.zaa, null);
   }
}
