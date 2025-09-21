package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import javax.annotation.Nullable;

public final class zzq extends AbstractSafeParcelable {
   public static final Creator<zzq> CREATOR = new zzr();
   private final boolean zza;
   @Nullable
   private final String zzb;
   private final int zzc;

   zzq(boolean var1, String var2, int var3) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = zzp.zza(var3) - 1;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeBoolean(var1, 1, this.zza);
      SafeParcelWriter.writeString(var1, 2, this.zzb, false);
      SafeParcelWriter.writeInt(var1, 3, this.zzc);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }

   @Nullable
   public final String zza() {
      return this.zzb;
   }

   public final boolean zzb() {
      return this.zza;
   }

   public final int zzc() {
      return zzp.zza(this.zzc);
   }
}
