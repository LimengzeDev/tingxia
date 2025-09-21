package com.google.ar.core.dependencies;

import android.os.IBinder;
import android.os.IInterface;

public abstract class h extends e implements i {
   public static i b(IBinder var0) {
      if (var0 == null) {
         return null;
      } else {
         IInterface var1 = var0.queryLocalInterface("com.google.android.play.core.install.protocol.IInstallService");
         return (i)(var1 instanceof i ? (i)var1 : new g(var0));
      }
   }
}
