package com.google.android.gms.common.api.internal;

final class zabl implements BackgroundDetector.BackgroundStateChangeListener {
   final GoogleApiManager zaa;

   zabl(GoogleApiManager var1) {
      this.zaa = var1;
   }

   @Override
   public final void onBackgroundStateChanged(boolean var1) {
      GoogleApiManager var2 = this.zaa;
      GoogleApiManager.zaf(var2).sendMessage(GoogleApiManager.zaf(var2).obtainMessage(1, var1));
   }
}
