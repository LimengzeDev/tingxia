package com.google.android.gms.internal.common;

import java.util.NoSuchElementException;

abstract class zzz<E> extends zzak<E> {
   private final int zza;
   private int zzb;

   protected zzz(int var1, int var2) {
      zzs.zzb(var2, var1, "index");
      this.zza = var1;
      this.zzb = var2;
   }

   @Override
   public final boolean hasNext() {
      return this.zzb < this.zza;
   }

   @Override
   public final boolean hasPrevious() {
      return this.zzb > 0;
   }

   @Override
   public final E next() {
      if (this.hasNext()) {
         int var1 = this.zzb++;
         return this.zza(var1);
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public final int nextIndex() {
      return this.zzb;
   }

   @Override
   public final E previous() {
      if (this.hasPrevious()) {
         int var1 = this.zzb - 1;
         this.zzb = var1;
         return this.zza(var1);
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public final int previousIndex() {
      return this.zzb - 1;
   }

   protected abstract E zza(int var1);
}
