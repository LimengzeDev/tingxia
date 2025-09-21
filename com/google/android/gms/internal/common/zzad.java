package com.google.android.gms.internal.common;

import java.util.Iterator;

public final class zzad<E> extends zzaa<E> {
   public zzad() {
      super(4);
   }

   zzad(int var1) {
      super(4);
   }

   public final zzad<E> zzb(E var1) {
      super.zza((E)var1);
      return this;
   }

   public final zzad<E> zzc(Iterator<? extends E> var1) {
      while (var1.hasNext()) {
         super.zza((E)var1.next());
      }

      return this;
   }
}
