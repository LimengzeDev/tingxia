package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;

public abstract class zzae extends com.google.android.gms.internal.common.zzb implements zzaf {
   public static zzaf zzb(IBinder var0) {
      if (var0 == null) {
         return null;
      } else {
         IInterface var1 = var0.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
         return (zzaf)(var1 instanceof zzaf ? (zzaf)var1 : new zzad(var0));
      }
   }
}
