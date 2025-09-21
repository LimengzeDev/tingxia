package com.google.android.gms.internal.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public final class zzx {
   private final zzo zza;
   private final boolean zzb;
   private final zzu zzc;

   private zzx(zzu var1, boolean var2, zzo var3, int var4, byte[] var5) {
      this.zzc = var1;
      this.zzb = var2;
      this.zza = var3;
   }

   public static zzx zzc(zzo var0) {
      return new zzx(new zzu(var0), false, zzn.zza, Integer.MAX_VALUE, null);
   }

   private final Iterator<String> zzh(CharSequence var1) {
      return new zzt(this.zzc, this, var1);
   }

   public final zzx zzb() {
      return new zzx(this.zzc, true, this.zza, Integer.MAX_VALUE, null);
   }

   public final Iterable<String> zzd(CharSequence var1) {
      return new zzv(this, var1);
   }

   public final List<String> zzf(CharSequence var1) {
      Objects.requireNonNull(var1);
      Iterator var3 = this.zzh(var1);
      ArrayList var2 = new ArrayList();

      while (var3.hasNext()) {
         var2.add((String)var3.next());
      }

      return Collections.unmodifiableList(var2);
   }
}
