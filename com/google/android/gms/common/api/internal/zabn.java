package com.google.android.gms.common.api.internal;

final class zabn implements Runnable {
   final int zaa;
   final zabq zab;

   zabn(zabq var1, int var2) {
      this.zab = var1;
      this.zaa = var2;
   }

   @Override
   public final void run() {
      zabq.zak(this.zab, this.zaa);
   }
}
