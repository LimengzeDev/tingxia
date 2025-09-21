package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zzm implements Creator<GetServiceRequest> {
   static void zza(GetServiceRequest var0, Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, var0.zza);
      SafeParcelWriter.writeInt(var1, 2, var0.zzb);
      SafeParcelWriter.writeInt(var1, 3, var0.zzc);
      SafeParcelWriter.writeString(var1, 4, var0.zzd, false);
      SafeParcelWriter.writeIBinder(var1, 5, var0.zze, false);
      SafeParcelWriter.writeTypedArray(var1, 6, var0.zzf, var2, false);
      SafeParcelWriter.writeBundle(var1, 7, var0.zzg, false);
      SafeParcelWriter.writeParcelable(var1, 8, var0.zzh, var2, false);
      SafeParcelWriter.writeTypedArray(var1, 10, var0.zzi, var2, false);
      SafeParcelWriter.writeTypedArray(var1, 11, var0.zzj, var2, false);
      SafeParcelWriter.writeBoolean(var1, 12, var0.zzk);
      SafeParcelWriter.writeInt(var1, 13, var0.zzl);
      SafeParcelWriter.writeBoolean(var1, 14, var0.zzm);
      SafeParcelWriter.writeString(var1, 15, var0.zza(), false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
