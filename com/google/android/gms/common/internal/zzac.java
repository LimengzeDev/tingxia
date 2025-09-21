package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

final class zzac implements IGmsServiceBroker {
   private final IBinder zza;

   zzac(IBinder var1) {
      this.zza = var1;
   }

   public final IBinder asBinder() {
      return this.zza;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void getService(IGmsCallbacks var1, GetServiceRequest var2) throws RemoteException {
      Parcel var4 = Parcel.obtain();
      Parcel var3 = Parcel.obtain();

      label219: {
         Throwable var10000;
         label223: {
            try {
               var4.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var10001 = false;
               break label223;
            }

            IBinder var47;
            if (var1 != null) {
               try {
                  var47 = var1.asBinder();
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var49 = false;
                  break label223;
               }
            } else {
               var47 = null;
            }

            try {
               var4.writeStrongBinder(var47);
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var50 = false;
               break label223;
            }

            if (var2 != null) {
               try {
                  var4.writeInt(1);
                  zzm.zza(var2, var4, 0);
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var51 = false;
                  break label223;
               }
            } else {
               try {
                  var4.writeInt(0);
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var52 = false;
                  break label223;
               }
            }

            label201:
            try {
               this.zza.transact(46, var4, var3, 0);
               var3.readException();
               break label219;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var53 = false;
               break label201;
            }
         }

         Throwable var48 = var10000;
         var3.recycle();
         var4.recycle();
         throw var48;
      }

      var3.recycle();
      var4.recycle();
   }
}
