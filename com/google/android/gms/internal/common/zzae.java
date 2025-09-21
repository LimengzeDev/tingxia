package com.google.android.gms.internal.common;

final class zzae<E> extends zzz<E> {
   private final zzag<E> zza;

   zzae(zzag<E> var1, int var2) {
      super(var1.size(), var2);
      this.zza = var1;
   }

   @Override
   protected final E zza(int var1) {
      return this.zza.get(var1);
   }
}
