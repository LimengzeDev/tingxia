package com.google.ar.core.dependencies;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public final class f {
   static {
      f.class.getClassLoader();
   }

   private f() {
   }

   public static Parcelable a(Parcel var0, Creator var1) {
      return var0.readInt() == 0 ? null : (Parcelable)var1.createFromParcel(var0);
   }

   public static void b(Parcel var0, Parcelable var1) {
      var0.writeInt(1);
      var1.writeToParcel(var0, 0);
   }

   public static void c(Parcel var0, IInterface var1) {
      if (var1 == null) {
         var0.writeStrongBinder(null);
      } else {
         var0.writeStrongBinder(var1.asBinder());
      }
   }
}
