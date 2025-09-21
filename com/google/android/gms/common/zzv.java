package com.google.android.gms.common;

import java.util.concurrent.Callable;

final class zzv extends zzw {
   private final Callable<String> zzd;

   @Override
   final String zza() {
      try {
         return this.zzd.call();
      } catch (Exception var2) {
         throw new RuntimeException(var2);
      }
   }
}
