package com.google.android.gms.dynamic;

import android.os.IBinder;
import android.os.IInterface;

public interface IObjectWrapper extends IInterface {
   public abstract static class Stub extends com.google.android.gms.internal.common.zzb implements IObjectWrapper {
      public Stub() {
         super("com.google.android.gms.dynamic.IObjectWrapper");
      }

      public static IObjectWrapper asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return (IObjectWrapper)(var1 instanceof IObjectWrapper ? (IObjectWrapper)var1 : new zzb(var0));
         }
      }
   }
}
