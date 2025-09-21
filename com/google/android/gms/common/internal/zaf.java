package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

final class zaf extends zag {
   final Intent zaa;
   final LifecycleFragment zab;

   zaf(Intent var1, LifecycleFragment var2, int var3) {
      this.zaa = var1;
      this.zab = var2;
   }

   @Override
   public final void zaa() {
      Intent var1 = this.zaa;
      if (var1 != null) {
         this.zab.startActivityForResult(var1, 2);
      }
   }
}
