package com.google.android.gms.internal.common;

final class zzai<E> extends zzag<E> {
   static final zzag<Object> zza = new zzai<>(new Object[0], 0);
   final transient Object[] zzb;
   private final transient int zzc;

   zzai(Object[] var1, int var2) {
      this.zzb = var1;
      this.zzc = var2;
   }

   @Override
   public final E get(int var1) {
      zzs.zza(var1, this.zzc, "index");
      Object var2 = this.zzb[var1];
      var2.getClass();
      return (E)var2;
   }

   @Override
   public final int size() {
      return this.zzc;
   }

   @Override
   final int zza(Object[] var1, int var2) {
      System.arraycopy(this.zzb, 0, var1, 0, this.zzc);
      return this.zzc;
   }

   @Override
   final int zzb() {
      return this.zzc;
   }

   @Override
   final int zzc() {
      return 0;
   }

   @Override
   final boolean zzf() {
      return false;
   }

   @Override
   final Object[] zzg() {
      return this.zzb;
   }
}
