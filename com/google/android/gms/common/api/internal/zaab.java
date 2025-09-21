package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

final class zaab implements PendingResult.StatusListener {
   final BasePendingResult zaa;
   final zaad zab;

   zaab(zaad var1, BasePendingResult var2) {
      this.zab = var1;
      this.zaa = var2;
   }

   @Override
   public final void onComplete(Status var1) {
      zaad.zaa(this.zab).remove(this.zaa);
   }
}
