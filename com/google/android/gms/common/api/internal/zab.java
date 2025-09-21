package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

public final class zab extends ActivityLifecycleObserver {
   private final WeakReference<zaa> zaa;

   zab(zaa var1) {
      this.zaa = new WeakReference<>(var1);
   }

   @Override
   public final ActivityLifecycleObserver onStopCallOnce(Runnable var1) {
      zaa var2 = this.zaa.get();
      if (var2 != null) {
         com.google.android.gms.common.api.internal.zaa.zab(var2, var1);
         return this;
      } else {
         throw new IllegalStateException("The target activity has already been GC'd");
      }
   }
}
