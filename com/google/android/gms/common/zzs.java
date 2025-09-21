package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.Parcelable.Creator;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dynamic.ObjectWrapper;
import javax.annotation.Nullable;

public final class zzs extends AbstractSafeParcelable {
   public static final Creator<zzs> CREATOR = new zzt();
   private final String zza;
   @Nullable
   private final zzi zzb;
   private final boolean zzc;
   private final boolean zzd;

   zzs(String var1, @Nullable IBinder var2, boolean var3, boolean var4) {
      this.zza = var1;
      Object var5 = null;
      zzj var7;
      if (var2 == null) {
         var7 = (zzj)var5;
      } else {
         label25: {
            try {
               var8 = com.google.android.gms.common.internal.zzy.zzg(var2).zzd();
            } catch (RemoteException var6) {
               Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", var6);
               var7 = (zzj)var5;
               break label25;
            }

            byte[] var9;
            if (var8 == null) {
               var9 = null;
            } else {
               var9 = ObjectWrapper.unwrap(var8);
            }

            if (var9 != null) {
               var7 = new zzj(var9);
            } else {
               Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
               var7 = (zzj)var5;
            }
         }
      }

      this.zzb = var7;
      this.zzc = var3;
      this.zzd = var4;
   }

   zzs(String var1, @Nullable zzi var2, boolean var3, boolean var4) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = var3;
      this.zzd = var4;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeString(var1, 1, this.zza, false);
      zzi var4 = this.zzb;
      zzi var3 = var4;
      if (var4 == null) {
         Log.w("GoogleCertificatesQuery", "certificate binder is null");
         var3 = null;
      }

      SafeParcelWriter.writeIBinder(var1, 2, var3, false);
      SafeParcelWriter.writeBoolean(var1, 3, this.zzc);
      SafeParcelWriter.writeBoolean(var1, 4, this.zzd);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
