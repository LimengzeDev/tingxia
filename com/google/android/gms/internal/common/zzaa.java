package com.google.android.gms.internal.common;

import java.util.Arrays;
import java.util.Objects;

class zzaa<E> extends zzab<E> {
   Object[] zza = new Object[4];
   int zzb = 0;
   boolean zzc;

   zzaa(int var1) {
   }

   private final void zzb(int var1) {
      Object[] var4 = this.zza;
      int var2 = var4.length;
      if (var2 < var1) {
         int var3 = var2 + (var2 >> 1) + 1;
         var2 = var3;
         if (var3 < var1) {
            var1 = Integer.highestOneBit(var1 - 1);
            var2 = var1 + var1;
         }

         var1 = var2;
         if (var2 < 0) {
            var1 = Integer.MAX_VALUE;
         }

         this.zza = Arrays.copyOf(var4, var1);
         this.zzc = false;
      } else {
         if (this.zzc) {
            this.zza = (Object[])var4.clone();
            this.zzc = false;
         }
      }
   }

   public final zzaa<E> zza(E var1) {
      Objects.requireNonNull(var1);
      this.zzb(this.zzb + 1);
      Object[] var3 = this.zza;
      int var2 = this.zzb++;
      var3[var2] = var1;
      return this;
   }
}
