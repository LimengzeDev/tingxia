package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.List;
import javax.annotation.Nullable;

@Deprecated
public final class WakeLockEvent extends StatsEvent {
   public static final Creator<WakeLockEvent> CREATOR = new zza();
   final int zza;
   private final long zzb;
   private int zzc;
   private final String zzd;
   private final String zze;
   private final String zzf;
   private final int zzg;
   @Nullable
   private final List<String> zzh;
   private final String zzi;
   private final long zzj;
   private int zzk;
   private final String zzl;
   private final float zzm;
   private final long zzn;
   private final boolean zzo;
   private long zzp;

   WakeLockEvent(
      int var1,
      long var2,
      int var4,
      String var5,
      int var6,
      @Nullable List<String> var7,
      String var8,
      long var9,
      int var11,
      String var12,
      String var13,
      float var14,
      long var15,
      String var17,
      boolean var18
   ) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = var4;
      this.zzd = var5;
      this.zze = var12;
      this.zzf = var17;
      this.zzg = var6;
      this.zzp = -1L;
      this.zzh = var7;
      this.zzi = var8;
      this.zzj = var9;
      this.zzk = var11;
      this.zzl = var13;
      this.zzm = var14;
      this.zzn = var15;
      this.zzo = var18;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zza);
      SafeParcelWriter.writeLong(var1, 2, this.zzb);
      SafeParcelWriter.writeString(var1, 4, this.zzd, false);
      SafeParcelWriter.writeInt(var1, 5, this.zzg);
      SafeParcelWriter.writeStringList(var1, 6, this.zzh, false);
      SafeParcelWriter.writeLong(var1, 8, this.zzj);
      SafeParcelWriter.writeString(var1, 10, this.zze, false);
      SafeParcelWriter.writeInt(var1, 11, this.zzc);
      SafeParcelWriter.writeString(var1, 12, this.zzi, false);
      SafeParcelWriter.writeString(var1, 13, this.zzl, false);
      SafeParcelWriter.writeInt(var1, 14, this.zzk);
      SafeParcelWriter.writeFloat(var1, 15, this.zzm);
      SafeParcelWriter.writeLong(var1, 16, this.zzn);
      SafeParcelWriter.writeString(var1, 17, this.zzf, false);
      SafeParcelWriter.writeBoolean(var1, 18, this.zzo);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }

   @Override
   public final int zza() {
      return this.zzc;
   }

   @Override
   public final long zzb() {
      return this.zzp;
   }

   @Override
   public final long zzc() {
      return this.zzb;
   }

   @Override
   public final String zzd() {
      List var5 = this.zzh;
      String var10 = this.zzd;
      int var2 = this.zzg;
      String var8 = "";
      String var11;
      if (var5 == null) {
         var11 = "";
      } else {
         var11 = TextUtils.join(",", var5);
      }

      int var3 = this.zzk;
      String var7 = this.zze;
      String var6 = var7;
      if (var7 == null) {
         var6 = "";
      }

      String var9 = this.zzl;
      var7 = var9;
      if (var9 == null) {
         var7 = "";
      }

      float var1 = this.zzm;
      var9 = this.zzf;
      if (var9 != null) {
         var8 = var9;
      }

      boolean var4 = this.zzo;
      StringBuilder var14 = new StringBuilder(
         String.valueOf(var10).length() + 51 + String.valueOf(var11).length() + var6.length() + var7.length() + var8.length()
      );
      var14.append("\t");
      var14.append(var10);
      var14.append("\t");
      var14.append(var2);
      var14.append("\t");
      var14.append(var11);
      var14.append("\t");
      var14.append(var3);
      var14.append("\t");
      var14.append(var6);
      var14.append("\t");
      var14.append(var7);
      var14.append("\t");
      var14.append(var1);
      var14.append("\t");
      var14.append(var8);
      var14.append("\t");
      var14.append(var4);
      return var14.toString();
   }
}
