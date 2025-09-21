package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

final class zabd extends zabw {
   private final WeakReference<zabe> zaa;

   zabd(zabe var1) {
      this.zaa = new WeakReference<>(var1);
   }

   @Override
   public final void zaa() {
      zabe var1 = this.zaa.get();
      if (var1 != null) {
         zabe.zai(var1);
      }
   }
}
