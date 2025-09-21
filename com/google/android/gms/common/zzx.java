package com.google.android.gms.common;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.common.zzag;
import java.util.List;

final class zzx {
   private String zza = null;
   private long zzb = -1L;
   private zzag<byte[]> zzc = zzag.zzl();
   private zzag<byte[]> zzd = zzag.zzl();

   final zzx zza(long var1) {
      this.zzb = var1;
      return this;
   }

   final zzx zzb(List<byte[]> var1) {
      Preconditions.checkNotNull(var1);
      this.zzd = zzag.zzk(var1);
      return this;
   }

   final zzx zzc(List<byte[]> var1) {
      Preconditions.checkNotNull(var1);
      this.zzc = zzag.zzk(var1);
      return this;
   }

   final zzx zzd(String var1) {
      this.zza = var1;
      return this;
   }

   final zzz zze() {
      if (this.zza != null) {
         if (this.zzb >= 0L) {
            if (this.zzc.isEmpty() && this.zzd.isEmpty()) {
               throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
            } else {
               return new zzz(this.zza, this.zzb, this.zzc, this.zzd, null);
            }
         } else {
            throw new IllegalStateException("minimumStampedVersionNumber must be greater than or equal to 0");
         }
      } else {
         throw new IllegalStateException("packageName must be defined");
      }
   }
}
