package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class Feature extends AbstractSafeParcelable {
   public static final Creator<Feature> CREATOR = new zzc();
   private final String zza;
   @Deprecated
   private final int zzb;
   private final long zzc;

   public Feature(String var1, int var2, long var3) {
      this.zza = var1;
      this.zzb = var2;
      this.zzc = var3;
   }

   public Feature(String var1, long var2) {
      this.zza = var1;
      this.zzc = var2;
      this.zzb = -1;
   }

   @Override
   public final boolean equals(Object var1) {
      if (var1 instanceof Feature) {
         var1 = var1;
         if ((this.getName() != null && this.getName().equals(var1.getName()) || this.getName() == null && var1.getName() == null)
            && this.getVersion() == var1.getVersion()) {
            return true;
         }
      }

      return false;
   }

   public String getName() {
      return this.zza;
   }

   public long getVersion() {
      long var3 = this.zzc;
      long var1 = var3;
      if (var3 == -1L) {
         var1 = (long)this.zzb;
      }

      return var1;
   }

   @Override
   public final int hashCode() {
      return Objects.hashCode(this.getName(), this.getVersion());
   }

   @Override
   public final String toString() {
      Objects.ToStringHelper var1 = Objects.toStringHelper(this);
      var1.add("name", this.getName());
      var1.add("version", this.getVersion());
      return var1.toString();
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeString(var1, 1, this.getName(), false);
      SafeParcelWriter.writeInt(var1, 2, this.zzb);
      SafeParcelWriter.writeLong(var1, 3, this.getVersion());
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
