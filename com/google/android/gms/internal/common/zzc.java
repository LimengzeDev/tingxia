package com.google.android.gms.internal.common;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public final class zzc {
   private static final ClassLoader zza = zzc.class.getClassLoader();

   private zzc() {
   }

   public static <T extends Parcelable> T zza(Parcel var0, Creator<T> var1) {
      return (T)(var0.readInt() == 0 ? null : var1.createFromParcel(var0));
   }

   public static void zzb(Parcel var0, boolean var1) {
      var0.writeInt(var1);
   }

   public static void zzc(Parcel var0, Parcelable var1) {
      if (var1 == null) {
         var0.writeInt(0);
      } else {
         var0.writeInt(1);
         var1.writeToParcel(var0, 0);
      }
   }

   public static void zzd(Parcel var0, Parcelable var1) {
      if (var1 == null) {
         var0.writeInt(0);
      } else {
         var0.writeInt(1);
         var1.writeToParcel(var0, 1);
      }
   }

   public static void zze(Parcel var0, IInterface var1) {
      if (var1 == null) {
         var0.writeStrongBinder(null);
      } else {
         var0.writeStrongBinder(var1.asBinder());
      }
   }

   public static boolean zzf(Parcel var0) {
      return var0.readInt() != 0;
   }
}
