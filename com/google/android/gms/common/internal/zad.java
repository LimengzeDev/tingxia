package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

final class zad extends zag {
   final Intent zaa;
   final Activity zab;
   final int zac;

   zad(Intent var1, Activity var2, int var3) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
   }

   @Override
   public final void zaa() {
      Intent var1 = this.zaa;
      if (var1 != null) {
         this.zab.startActivityForResult(var1, this.zac);
      }
   }
}
