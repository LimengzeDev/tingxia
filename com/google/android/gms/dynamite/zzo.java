package com.google.android.gms.dynamite;

import android.content.Context;

final class zzo implements DynamiteModule.VersionPolicy.IVersions {
   private final int zza;

   public zzo(int var1, int var2) {
      this.zza = var1;
   }

   @Override
   public final int zza(Context var1, String var2) {
      return this.zza;
   }

   @Override
   public final int zzb(Context var1, String var2, boolean var3) {
      return 0;
   }
}
