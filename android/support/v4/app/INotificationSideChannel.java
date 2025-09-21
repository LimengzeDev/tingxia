package android.support.v4.app;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface INotificationSideChannel extends IInterface {
   void cancel(String var1, int var2, String var3) throws RemoteException;

   void cancelAll(String var1) throws RemoteException;

   void notify(String var1, int var2, String var3, Notification var4) throws RemoteException;

   public static class Default implements INotificationSideChannel {
      public IBinder asBinder() {
         return null;
      }

      @Override
      public void cancel(String var1, int var2, String var3) throws RemoteException {
      }

      @Override
      public void cancelAll(String var1) throws RemoteException {
      }

      @Override
      public void notify(String var1, int var2, String var3, Notification var4) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements INotificationSideChannel {
      private static final String DESCRIPTOR = "android.support.v4.app.INotificationSideChannel";
      static final int TRANSACTION_cancel = 2;
      static final int TRANSACTION_cancelAll = 3;
      static final int TRANSACTION_notify = 1;

      public Stub() {
         this.attachInterface(this, "android.support.v4.app.INotificationSideChannel");
      }

      public static INotificationSideChannel asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("android.support.v4.app.INotificationSideChannel");
            return (INotificationSideChannel)(var1 != null && var1 instanceof INotificationSideChannel
               ? (INotificationSideChannel)var1
               : new INotificationSideChannel.Stub.Proxy(var0));
         }
      }

      public static INotificationSideChannel getDefaultImpl() {
         return INotificationSideChannel.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(INotificationSideChannel var0) {
         if (INotificationSideChannel.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               INotificationSideChannel.Stub.Proxy.sDefaultImpl = var0;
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
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 1598968902) {
                     return super.onTransact(var1, var2, var3, var4);
                  } else {
                     var3.writeString("android.support.v4.app.INotificationSideChannel");
                     return true;
                  }
               } else {
                  var2.enforceInterface("android.support.v4.app.INotificationSideChannel");
                  this.cancelAll(var2.readString());
                  return true;
               }
            } else {
               var2.enforceInterface("android.support.v4.app.INotificationSideChannel");
               this.cancel(var2.readString(), var2.readInt(), var2.readString());
               return true;
            }
         } else {
            var2.enforceInterface("android.support.v4.app.INotificationSideChannel");
            String var5 = var2.readString();
            var1 = var2.readInt();
            String var8 = var2.readString();
            Notification var7;
            if (var2.readInt() != 0) {
               var7 = (Notification)Notification.CREATOR.createFromParcel(var2);
            } else {
               var7 = null;
            }

            this.notify(var5, var1, var8, var7);
            return true;
         }
      }

      private static class Proxy implements INotificationSideChannel {
         public static INotificationSideChannel sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         @Override
         public void cancel(String var1, int var2, String var3) throws RemoteException {
            Parcel var4 = Parcel.obtain();

            try {
               var4.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
               var4.writeString(var1);
               var4.writeInt(var2);
               var4.writeString(var3);
               if (this.mRemote.transact(2, var4, null, 1) || INotificationSideChannel.Stub.getDefaultImpl() == null) {
                  return;
               }

               INotificationSideChannel.Stub.getDefaultImpl().cancel(var1, var2, var3);
            } finally {
               var4.recycle();
            }
         }

         @Override
         public void cancelAll(String var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
               var2.writeString(var1);
               if (this.mRemote.transact(3, var2, null, 1) || INotificationSideChannel.Stub.getDefaultImpl() == null) {
                  return;
               }

               INotificationSideChannel.Stub.getDefaultImpl().cancelAll(var1);
            } finally {
               var2.recycle();
            }
         }

         public String getInterfaceDescriptor() {
            return "android.support.v4.app.INotificationSideChannel";
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void notify(String var1, int var2, String var3, Notification var4) throws RemoteException {
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label151: {
               try {
                  var5.writeInterfaceToken("android.support.v4.app.INotificationSideChannel");
                  var5.writeString(var1);
                  var5.writeInt(var2);
                  var5.writeString(var3);
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var10001 = false;
                  break label151;
               }

               if (var4 != null) {
                  try {
                     var5.writeInt(1);
                     var4.writeToParcel(var5, 0);
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var27 = false;
                     break label151;
                  }
               } else {
                  try {
                     var5.writeInt(0);
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var28 = false;
                     break label151;
                  }
               }

               label137: {
                  try {
                     if (!this.mRemote.transact(1, var5, null, 1) && INotificationSideChannel.Stub.getDefaultImpl() != null) {
                        INotificationSideChannel.Stub.getDefaultImpl().notify(var1, var2, var3, var4);
                        break label137;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var29 = false;
                     break label151;
                  }

                  var5.recycle();
                  return;
               }

               var5.recycle();
               return;
            }

            Throwable var26 = var10000;
            var5.recycle();
            throw var26;
         }
      }
   }
}
