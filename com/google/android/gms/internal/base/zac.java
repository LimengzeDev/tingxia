package com.google.android.gms.internal.base;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public final class zac {
   private static final ClassLoader zaa = zac.class.getClassLoader();

   private zac() {
   }

   public static <T extends Parcelable> T zaa(Parcel var0, Creator<T> var1) {
      return (T)(var0.readInt() == 0 ? null : var1.createFromParcel(var0));
   }

   public static void zab(Parcel var0, boolean var1) {
      var0.writeInt(var1);
   }

   public static void zac(Parcel var0, Parcelable var1) {
      if (var1 == null) {
         var0.writeInt(0);
      } else {
         var0.writeInt(1);
         var1.writeToParcel(var0, 0);
      }
   }

   public static void zad(Parcel var0, IInterface var1) {
      if (var1 == null) {
         var0.writeStrongBinder(null);
      } else {
         var0.writeStrongBinder(var1.asBinder());
      }
   }
}
