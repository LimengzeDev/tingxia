package com.google.android.gms.tasks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

final class zzad implements zzae {
   private final CountDownLatch zza = new CountDownLatch(1);

   private zzad() {
   }

   @Override
   public final void onCanceled() {
      this.zza.countDown();
   }

   @Override
   public final void onFailure(Exception var1) {
      this.zza.countDown();
   }

   @Override
   public final void onSuccess(Object var1) {
      this.zza.countDown();
   }

   public final void zza() throws InterruptedException {
      this.zza.await();
   }

   public final boolean zzb(long var1, TimeUnit var3) throws InterruptedException {
      return this.zza.await(var1, var3);
   }
}
