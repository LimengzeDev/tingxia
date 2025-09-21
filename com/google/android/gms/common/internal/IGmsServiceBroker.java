package com.google.android.gms.common.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IGmsServiceBroker extends IInterface {
   void getService(IGmsCallbacks var1, GetServiceRequest var2) throws RemoteException;

   public abstract static class Stub extends Binder implements IGmsServiceBroker {
      public Stub() {
         this.attachInterface(this, "com.google.android.gms.common.internal.IGmsServiceBroker");
      }

      public IBinder asBinder() {
         return this;
      }

      public final boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 > 16777215) {
            return super.onTransact(var1, var2, var3, var4);
         } else {
            var2.enforceInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            IBinder var5 = var2.readStrongBinder();
            GetServiceRequest var6 = null;
            Object var14;
            if (var5 == null) {
               var14 = null;
            } else {
               IInterface var7 = var5.queryLocalInterface("com.google.android.gms.common.internal.IGmsCallbacks");
               if (var7 instanceof IGmsCallbacks) {
                  var14 = (IGmsCallbacks)var7;
               } else {
                  var14 = new zzaa(var5);
               }
            }

            if (var1 == 46) {
               if (var2.readInt() != 0) {
                  var6 = (GetServiceRequest)GetServiceRequest.CREATOR.createFromParcel(var2);
               }

               this.getService((IGmsCallbacks)var14, var6);
               Preconditions.checkNotNull(var3);
               var3.writeNoException();
               return true;
            } else if (var1 == 47) {
               if (var2.readInt() != 0) {
                  zzaj var13 = (zzaj)zzaj.CREATOR.createFromParcel(var2);
               }

               throw new UnsupportedOperationException();
            } else {
               var2.readInt();
               if (var1 != 4) {
                  var2.readString();
                  if (var1 != 1) {
                     label84:
                     if (var1 != 2 && var1 != 23 && var1 != 25 && var1 != 27) {
                        if (var1 != 30) {
                           if (var1 == 34) {
                              var2.readString();
                              throw new UnsupportedOperationException();
                           }

                           if (var1 == 41 || var1 == 43 || var1 == 37 || var1 == 38) {
                              break label84;
                           }

                           switch (var1) {
                              case 5:
                              case 6:
                              case 7:
                              case 8:
                              case 11:
                              case 12:
                              case 13:
                              case 14:
                              case 15:
                              case 16:
                              case 17:
                              case 18:
                                 break label84;
                              case 9:
                                 var2.readString();
                                 var2.createStringArray();
                                 var2.readString();
                                 var2.readStrongBinder();
                                 var2.readString();
                                 if (var2.readInt() != 0) {
                                    Bundle var10 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                                 }

                                 throw new UnsupportedOperationException();
                              case 10:
                                 var2.readString();
                                 var2.createStringArray();
                                 throw new UnsupportedOperationException();
                              case 19:
                                 var2.readStrongBinder();
                                 if (var2.readInt() != 0) {
                                    Bundle var9 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                                 }

                                 throw new UnsupportedOperationException();
                              case 20:
                                 break;
                              default:
                                 throw new UnsupportedOperationException();
                           }
                        }

                        var2.createStringArray();
                        var2.readString();
                        if (var2.readInt() != 0) {
                           Bundle var8 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                        }

                        throw new UnsupportedOperationException();
                     }

                     if (var2.readInt() != 0) {
                        Bundle var11 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                     }
                  } else {
                     var2.readString();
                     var2.createStringArray();
                     var2.readString();
                     if (var2.readInt() != 0) {
                        Bundle var12 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
                     }
                  }
               }

               throw new UnsupportedOperationException();
            }
         }
      }
   }
}
