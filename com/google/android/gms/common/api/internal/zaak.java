package com.google.android.gms.common.api.internal;

final class zaak implements Runnable {
   final zaaw zaa;

   zaak(zaaw var1) {
      this.zaa = var1;
   }

   @Override
   public final void run() {
      zaaw var1 = this.zaa;
      zaaw.zaf(var1).cancelAvailabilityErrorNotifications(zaaw.zac(var1));
   }
}
