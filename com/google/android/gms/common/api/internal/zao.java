package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.Preconditions;

final class zao implements Runnable {
   final zap zaa;
   private final zam zab;

   zao(zap var1, zam var2) {
      this.zaa = var1;
      this.zab = var2;
   }

   @Override
   public final void run() {
      if (this.zaa.zaa) {
         ConnectionResult var1 = this.zab.zab();
         if (var1.hasResolution()) {
            this.zaa
               .mLifecycleFragment
               .startActivityForResult(
                  GoogleApiActivity.zaa(this.zaa.getActivity(), Preconditions.checkNotNull(var1.getResolution()), this.zab.zaa(), false), 1
               );
         } else {
            zap var2 = this.zaa;
            if (var2.zac.getErrorResolutionIntent(var2.getActivity(), var1.getErrorCode(), null) != null) {
               var2 = this.zaa;
               var2.zac.zag(var2.getActivity(), this.zaa.mLifecycleFragment, var1.getErrorCode(), 2, this.zaa);
            } else if (var1.getErrorCode() == 18) {
               zap var3 = this.zaa;
               Dialog var4 = var3.zac.zab(var3.getActivity(), this.zaa);
               var2 = this.zaa;
               var2.zac.zac(var2.getActivity().getApplicationContext(), new zan(this, var4));
            } else {
               zap.zaf(this.zaa, var1, this.zab.zaa());
            }
         }
      }
   }
}
