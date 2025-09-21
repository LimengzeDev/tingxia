package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public class GetServiceRequest extends AbstractSafeParcelable {
   public static final Creator<GetServiceRequest> CREATOR = new zzm();
   final int zza;
   final int zzb;
   int zzc;
   String zzd;
   IBinder zze;
   Scope[] zzf;
   Bundle zzg;
   Account zzh;
   Feature[] zzi;
   Feature[] zzj;
   boolean zzk;
   int zzl;
   boolean zzm;
   private String zzn;

   GetServiceRequest(
      int var1,
      int var2,
      int var3,
      String var4,
      IBinder var5,
      Scope[] var6,
      Bundle var7,
      Account var8,
      Feature[] var9,
      Feature[] var10,
      boolean var11,
      int var12,
      boolean var13,
      String var14
   ) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = var3;
      if ("com.google.android.gms".equals(var4)) {
         this.zzd = "com.google.android.gms";
      } else {
         this.zzd = var4;
      }

      if (var1 < 2) {
         Account var15;
         if (var5 != null) {
            var15 = AccountAccessor.getAccountBinderSafe(IAccountAccessor.Stub.asInterface(var5));
         } else {
            var15 = null;
         }

         this.zzh = var15;
      } else {
         this.zze = var5;
         this.zzh = var8;
      }

      this.zzf = var6;
      this.zzg = var7;
      this.zzi = var9;
      this.zzj = var10;
      this.zzk = var11;
      this.zzl = var12;
      this.zzm = var13;
      this.zzn = var14;
   }

   public GetServiceRequest(int var1, String var2) {
      this.zza = 6;
      this.zzc = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
      this.zzb = var1;
      this.zzk = true;
      this.zzn = var2;
   }

   public Bundle getExtraArgs() {
      return this.zzg;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      com.google.android.gms.common.internal.zzm.zza(this, var1, var2);
   }

   public final String zza() {
      return this.zzn;
   }
}
