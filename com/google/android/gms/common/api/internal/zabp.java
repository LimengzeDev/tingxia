package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.internal.BaseGmsClient;

final class zabp implements BaseGmsClient.SignOutCallbacks {
   final zabq zaa;

   zabp(zabq var1) {
      this.zaa = var1;
   }

   @Override
   public final void onSignOutComplete() {
      GoogleApiManager.zaf(this.zaa.zaa).post(new zabo(this));
   }
}
