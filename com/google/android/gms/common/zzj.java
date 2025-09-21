package com.google.android.gms.common;

import java.util.Arrays;

final class zzj extends zzi {
   private final byte[] zza;

   zzj(byte[] var1) {
      super(Arrays.copyOfRange(var1, 0, 25));
      this.zza = var1;
   }

   @Override
   final byte[] zzf() {
      return this.zza;
   }
}
