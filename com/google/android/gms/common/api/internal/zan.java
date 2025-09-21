package com.google.android.gms.common.api.internal;

import android.app.Dialog;

final class zan extends zabw {
   final Dialog zaa;
   final zao zab;

   zan(zao var1, Dialog var2) {
      this.zab = var1;
      this.zaa = var2;
   }

   @Override
   public final void zaa() {
      zap.zag(this.zab.zaa);
      if (this.zaa.isShowing()) {
         this.zaa.dismiss();
      }
   }
}
