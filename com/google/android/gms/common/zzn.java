package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzn extends AbstractSafeParcelable {
   public static final Creator<zzn> CREATOR = new zzo();
   private final String zza;
   private final boolean zzb;
   private final boolean zzc;
   private final Context zzd;
   private final boolean zze;

   zzn(String var1, boolean var2, boolean var3, IBinder var4, boolean var5) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = var3;
      this.zzd = ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(var4));
      this.zze = var5;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeString(var1, 1, this.zza, false);
      SafeParcelWriter.writeBoolean(var1, 2, this.zzb);
      SafeParcelWriter.writeBoolean(var1, 3, this.zzc);
      SafeParcelWriter.writeIBinder(var1, 4, ObjectWrapper.wrap(this.zzd), false);
      SafeParcelWriter.writeBoolean(var1, 5, this.zze);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
