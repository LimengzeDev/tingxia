package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IResultReceiver extends IInterface {
   void send(int var1, Bundle var2) throws RemoteException;

   public static class Default implements IResultReceiver {
      public IBinder asBinder() {
         return null;
      }

      @Override
      public void send(int var1, Bundle var2) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements IResultReceiver {
      private static final String DESCRIPTOR = "android.support.v4.os.IResultReceiver";
      static final int TRANSACTION_send = 1;

      public Stub() {
         this.attachInterface(this, "android.support.v4.os.IResultReceiver");
      }

      public static IResultReceiver asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("android.support.v4.os.IResultReceiver");
            return (IResultReceiver)(var1 != null && var1 instanceof IResultReceiver ? (IResultReceiver)var1 : new IResultReceiver.Stub.Proxy(var0));
         }
      }

      public static IResultReceiver getDefaultImpl() {
         return IResultReceiver.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(IResultReceiver var0) {
         if (IResultReceiver.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               IResultReceiver.Stub.Proxy.sDefaultImpl = var0;
               return true;
            } else {
               return false;
            }
         } else {
            throw new IllegalStateException("setDefaultImpl() called twice");
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1) {
            if (var1 != 1598968902) {
               return super.onTransact(var1, var2, var3, var4);
            } else {
               var3.writeString("android.support.v4.os.IResultReceiver");
               return true;
            }
         } else {
            var2.enforceInterface("android.support.v4.os.IResultReceiver");
            var1 = var2.readInt();
            Bundle var6;
            if (var2.readInt() != 0) {
               var6 = (Bundle)Bundle.CREATOR.createFromParcel(var2);
            } else {
               var6 = null;
            }

            this.send(var1, var6);
            return true;
         }
      }

      private static class Proxy implements IResultReceiver {
         public static IResultReceiver sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public String getInterfaceDescriptor() {
            return "android.support.v4.os.IResultReceiver";
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void send(int var1, Bundle var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label151: {
               try {
                  var3.writeInterfaceToken("android.support.v4.os.IResultReceiver");
                  var3.writeInt(var1);
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var10001 = false;
                  break label151;
               }

               if (var2 != null) {
                  try {
                     var3.writeInt(1);
                     var2.writeToParcel(var3, 0);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var25 = false;
                     break label151;
                  }
               } else {
                  try {
                     var3.writeInt(0);
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var26 = false;
                     break label151;
                  }
               }

               label137: {
                  try {
                     if (!this.mRemote.transact(1, var3, null, 1) && IResultReceiver.Stub.getDefaultImpl() != null) {
                        IResultReceiver.Stub.getDefaultImpl().send(var1, var2);
                        break label137;
                     }
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var27 = false;
                     break label151;
                  }

                  var3.recycle();
                  return;
               }

               var3.recycle();
               return;
            }

            Throwable var24 = var10000;
            var3.recycle();
            throw var24;
         }
      }
   }
}
