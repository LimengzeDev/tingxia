package com.google.android.gms.internal.common;

import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

abstract class zzj<T> implements Iterator<T> {
   @CheckForNull
   private T zza;
   private int zzb = 2;

   protected zzj() {
   }

   @Override
   public final boolean hasNext() {
      int var2 = this.zzb;
      if (var2 != 4) {
         int var1 = var2 - 1;
         if (var2 != 0) {
            if (var1 != 0) {
               if (var1 != 2) {
                  this.zzb = 4;
                  this.zza = this.zza();
                  if (this.zzb != 3) {
                     this.zzb = 1;
                     return true;
                  }
               }

               return false;
            } else {
               return true;
            }
         } else {
            throw null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public final T next() {
      if (this.hasNext()) {
         this.zzb = 2;
         Object var1 = this.zza;
         this.zza = null;
         return (T)var1;
      } else {
         throw new NoSuchElementException();
      }
   }

   @Override
   public final void remove() {
      throw new UnsupportedOperationException();
   }

   @CheckForNull
   protected abstract T zza();

   @CheckForNull
   protected final T zzb() {
      this.zzb = 3;
      return null;
   }
}
