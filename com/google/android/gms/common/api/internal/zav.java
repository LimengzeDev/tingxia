package com.google.android.gms.common.api.internal;

final class zav implements Runnable {
   final zaaa zaa;

   zav(zaaa var1) {
      this.zaa = var1;
   }

   @Override
   public final void run() {
      zaaa.zaj(this.zaa).lock();

      try {
         zaaa.zap(this.zaa);
      } finally {
         zaaa.zaj(this.zaa).unlock();
      }
   }
}
