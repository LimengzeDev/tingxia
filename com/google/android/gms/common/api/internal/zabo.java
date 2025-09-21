package com.google.android.gms.common.api.internal;

final class zabo implements Runnable {
   final zabp zaa;

   zabo(zabp var1) {
      this.zaa = var1;
   }

   @Override
   public final void run() {
      zabq var1 = this.zaa.zaa;
      zabq.zae(var1).disconnect(String.valueOf(zabq.zae(var1).getClass().getName()).concat(" disconnecting because it was signed out."));
   }
}
