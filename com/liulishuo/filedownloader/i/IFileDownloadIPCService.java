package com.liulishuo.filedownloader.i;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.liulishuo.filedownloader.model.FileDownloadHeader;

public interface IFileDownloadIPCService extends IInterface {
   boolean checkDownloading(String var1, String var2) throws RemoteException;

   void clearAllTaskData() throws RemoteException;

   boolean clearTaskData(int var1) throws RemoteException;

   long getSofar(int var1) throws RemoteException;

   byte getStatus(int var1) throws RemoteException;

   long getTotal(int var1) throws RemoteException;

   boolean isIdle() throws RemoteException;

   boolean pause(int var1) throws RemoteException;

   void pauseAllTasks() throws RemoteException;

   void registerCallback(IFileDownloadIPCCallback var1) throws RemoteException;

   boolean setMaxNetworkThreadCount(int var1) throws RemoteException;

   void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) throws RemoteException;

   void startForeground(int var1, Notification var2) throws RemoteException;

   void stopForeground(boolean var1) throws RemoteException;

   void unregisterCallback(IFileDownloadIPCCallback var1) throws RemoteException;

   public abstract static class Stub extends Binder implements IFileDownloadIPCService {
      private static final String DESCRIPTOR = "com.liulishuo.filedownloader.i.IFileDownloadIPCService";
      static final int TRANSACTION_checkDownloading = 3;
      static final int TRANSACTION_clearAllTaskData = 15;
      static final int TRANSACTION_clearTaskData = 14;
      static final int TRANSACTION_getSofar = 8;
      static final int TRANSACTION_getStatus = 10;
      static final int TRANSACTION_getTotal = 9;
      static final int TRANSACTION_isIdle = 11;
      static final int TRANSACTION_pause = 5;
      static final int TRANSACTION_pauseAllTasks = 6;
      static final int TRANSACTION_registerCallback = 1;
      static final int TRANSACTION_setMaxNetworkThreadCount = 7;
      static final int TRANSACTION_start = 4;
      static final int TRANSACTION_startForeground = 12;
      static final int TRANSACTION_stopForeground = 13;
      static final int TRANSACTION_unregisterCallback = 2;

      public Stub() {
         this.attachInterface(this, "com.liulishuo.filedownloader.i.IFileDownloadIPCService");
      }

      public static IFileDownloadIPCService asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
            return (IFileDownloadIPCService)(var1 != null && var1 instanceof IFileDownloadIPCService
               ? (IFileDownloadIPCService)var1
               : new IFileDownloadIPCService.Stub.Proxy(var0));
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1598968902) {
            Object var12 = null;
            boolean var7 = false;
            switch (var1) {
               case 1:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  this.registerCallback(IFileDownloadIPCCallback.Stub.asInterface(var2.readStrongBinder()));
                  return true;
               case 2:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  this.unregisterCallback(IFileDownloadIPCCallback.Stub.asInterface(var2.readStrongBinder()));
                  return true;
               case 3:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  byte var21 = this.checkDownloading(var2.readString(), var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var21);
                  return true;
               case 4:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  String var14 = var2.readString();
                  String var13 = var2.readString();
                  if (var2.readInt() != 0) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  var1 = var2.readInt();
                  int var6 = var2.readInt();
                  var4 = var2.readInt();
                  boolean var8;
                  if (var2.readInt() != 0) {
                     var8 = true;
                  } else {
                     var8 = false;
                  }

                  if (var2.readInt() != 0) {
                     var12 = (FileDownloadHeader)FileDownloadHeader.CREATOR.createFromParcel(var2);
                  } else {
                     var12 = null;
                  }

                  boolean var9;
                  if (var2.readInt() != 0) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  this.start(var14, var13, var7, var1, var6, var4, var8, (FileDownloadHeader)var12, var9);
                  var3.writeNoException();
                  return true;
               case 5:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  byte var19 = this.pause(var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var19);
                  return true;
               case 6:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  this.pauseAllTasks();
                  var3.writeNoException();
                  return true;
               case 7:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  byte var18 = this.setMaxNetworkThreadCount(var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var18);
                  return true;
               case 8:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  long var25 = this.getSofar(var2.readInt());
                  var3.writeNoException();
                  var3.writeLong(var25);
                  return true;
               case 9:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  long var10 = this.getTotal(var2.readInt());
                  var3.writeNoException();
                  var3.writeLong(var10);
                  return true;
               case 10:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  byte var5 = this.getStatus(var2.readInt());
                  var3.writeNoException();
                  var3.writeByte(var5);
                  return true;
               case 11:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  byte var17 = this.isIdle();
                  var3.writeNoException();
                  var3.writeInt(var17);
                  return true;
               case 12:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  var1 = var2.readInt();
                  Notification var22 = (Notification)var12;
                  if (var2.readInt() != 0) {
                     var22 = (Notification)Notification.CREATOR.createFromParcel(var2);
                  }

                  this.startForeground(var1, var22);
                  return true;
               case 13:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  if (var2.readInt() != 0) {
                     var7 = true;
                  }

                  this.stopForeground(var7);
                  return true;
               case 14:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  byte var15 = this.clearTaskData(var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var15);
                  return true;
               case 15:
                  var2.enforceInterface("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  this.clearAllTaskData();
                  var3.writeNoException();
                  return true;
               default:
                  return super.onTransact(var1, var2, var3, var4);
            }
         } else {
            var3.writeString("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
            return true;
         }
      }

      private static class Proxy implements IFileDownloadIPCService {
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean checkDownloading(String var1, String var2) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            int var3;
            boolean var4;
            label60: {
               Throwable var10000;
               label64: {
                  try {
                     var5.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                     var5.writeString(var1);
                     var5.writeString(var2);
                     var13 = this.mRemote;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var10001 = false;
                     break label64;
                  }

                  var4 = false;

                  label55:
                  try {
                     var13.transact(3, var5, var6, 0);
                     var6.readException();
                     var3 = var6.readInt();
                     break label60;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     boolean var15 = false;
                     break label55;
                  }
               }

               Throwable var14 = var10000;
               var6.recycle();
               var5.recycle();
               throw var14;
            }

            if (var3 != 0) {
               var4 = true;
            }

            var6.recycle();
            var5.recycle();
            return var4;
         }

         @Override
         public void clearAllTaskData() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               this.mRemote.transact(15, var3, var2, 0);
               var2.readException();
            } finally {
               var2.recycle();
               var3.recycle();
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean clearTaskData(int var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            boolean var2;
            label60: {
               Throwable var10000;
               label64: {
                  IBinder var5;
                  try {
                     var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                     var3.writeInt(var1);
                     var5 = this.mRemote;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     boolean var10001 = false;
                     break label64;
                  }

                  var2 = false;

                  label55:
                  try {
                     var5.transact(14, var3, var4, 0);
                     var4.readException();
                     var1 = var4.readInt();
                     break label60;
                  } catch (Throwable var10) {
                     var10000 = var10;
                     boolean var14 = false;
                     break label55;
                  }
               }

               Throwable var13 = var10000;
               var4.recycle();
               var3.recycle();
               throw var13;
            }

            if (var1 != 0) {
               var2 = true;
            }

            var4.recycle();
            var3.recycle();
            return var2;
         }

         public String getInterfaceDescriptor() {
            return "com.liulishuo.filedownloader.i.IFileDownloadIPCService";
         }

         @Override
         public long getSofar(int var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            long var2;
            try {
               var5.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               var5.writeInt(var1);
               this.mRemote.transact(8, var5, var6, 0);
               var6.readException();
               var2 = var6.readLong();
            } finally {
               var6.recycle();
               var5.recycle();
            }

            return var2;
         }

         @Override
         public byte getStatus(int var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            byte var2;
            try {
               var4.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               var4.writeInt(var1);
               this.mRemote.transact(10, var4, var3, 0);
               var3.readException();
               var2 = var3.readByte();
            } finally {
               var3.recycle();
               var4.recycle();
            }

            return var2;
         }

         @Override
         public long getTotal(int var1) throws RemoteException {
            Parcel var6 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            long var2;
            try {
               var6.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               var6.writeInt(var1);
               this.mRemote.transact(9, var6, var5, 0);
               var5.readException();
               var2 = var5.readLong();
            } finally {
               var5.recycle();
               var6.recycle();
            }

            return var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean isIdle() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            int var1;
            boolean var2;
            label60: {
               Throwable var10000;
               label64: {
                  IBinder var5;
                  try {
                     var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                     var5 = this.mRemote;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     boolean var10001 = false;
                     break label64;
                  }

                  var2 = false;

                  label55:
                  try {
                     var5.transact(11, var3, var4, 0);
                     var4.readException();
                     var1 = var4.readInt();
                     break label60;
                  } catch (Throwable var10) {
                     var10000 = var10;
                     boolean var13 = false;
                     break label55;
                  }
               }

               Throwable var12 = var10000;
               var4.recycle();
               var3.recycle();
               throw var12;
            }

            if (var1 != 0) {
               var2 = true;
            }

            var4.recycle();
            var3.recycle();
            return var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean pause(int var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            boolean var2;
            label60: {
               Throwable var10000;
               label64: {
                  IBinder var5;
                  try {
                     var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                     var3.writeInt(var1);
                     var5 = this.mRemote;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     boolean var10001 = false;
                     break label64;
                  }

                  var2 = false;

                  label55:
                  try {
                     var5.transact(5, var3, var4, 0);
                     var4.readException();
                     var1 = var4.readInt();
                     break label60;
                  } catch (Throwable var10) {
                     var10000 = var10;
                     boolean var14 = false;
                     break label55;
                  }
               }

               Throwable var13 = var10000;
               var4.recycle();
               var3.recycle();
               throw var13;
            }

            if (var1 != 0) {
               var2 = true;
            }

            var4.recycle();
            var3.recycle();
            return var2;
         }

         @Override
         public void pauseAllTasks() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
               this.mRemote.transact(6, var2, var3, 0);
               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void registerCallback(IFileDownloadIPCCallback var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();

            label88: {
               Throwable var10000;
               label92: {
                  try {
                     var2.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var10001 = false;
                     break label92;
                  }

                  IBinder var15;
                  if (var1 != null) {
                     try {
                        var15 = var1.asBinder();
                     } catch (Throwable var13) {
                        var10000 = var13;
                        boolean var17 = false;
                        break label92;
                     }
                  } else {
                     var15 = null;
                  }

                  label79:
                  try {
                     var2.writeStrongBinder(var15);
                     this.mRemote.transact(1, var2, null, 1);
                     break label88;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var18 = false;
                     break label79;
                  }
               }

               Throwable var16 = var10000;
               var2.recycle();
               throw var16;
            }

            var2.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean setMaxNetworkThreadCount(int var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            boolean var2;
            label60: {
               Throwable var10000;
               label64: {
                  IBinder var5;
                  try {
                     var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                     var3.writeInt(var1);
                     var5 = this.mRemote;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     boolean var10001 = false;
                     break label64;
                  }

                  var2 = false;

                  label55:
                  try {
                     var5.transact(7, var3, var4, 0);
                     var4.readException();
                     var1 = var4.readInt();
                     break label60;
                  } catch (Throwable var10) {
                     var10000 = var10;
                     boolean var14 = false;
                     break label55;
                  }
               }

               Throwable var13 = var10000;
               var4.recycle();
               var3.recycle();
               throw var13;
            }

            if (var1 != 0) {
               var2 = true;
            }

            var4.recycle();
            var3.recycle();
            return var2;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) throws RemoteException {
            Parcel var12 = Parcel.obtain();
            Parcel var13 = Parcel.obtain();

            label246: {
               Throwable var10000;
               label250: {
                  try {
                     var12.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                     var12.writeString(var1);
                     var12.writeString(var2);
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var10001 = false;
                     break label250;
                  }

                  byte var11 = 1;
                  byte var10;
                  if (var3) {
                     var10 = 1;
                  } else {
                     var10 = 0;
                  }

                  try {
                     var12.writeInt(var10);
                     var12.writeInt(var4);
                     var12.writeInt(var5);
                     var12.writeInt(var6);
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var59 = false;
                     break label250;
                  }

                  byte var57;
                  if (var7) {
                     var57 = 1;
                  } else {
                     var57 = 0;
                  }

                  try {
                     var12.writeInt(var57);
                  } catch (Throwable var53) {
                     var10000 = var53;
                     boolean var60 = false;
                     break label250;
                  }

                  if (var8 != null) {
                     try {
                        var12.writeInt(1);
                        var8.writeToParcel(var12, 0);
                     } catch (Throwable var52) {
                        var10000 = var52;
                        boolean var61 = false;
                        break label250;
                     }
                  } else {
                     try {
                        var12.writeInt(0);
                     } catch (Throwable var51) {
                        var10000 = var51;
                        boolean var62 = false;
                        break label250;
                     }
                  }

                  if (var9) {
                     var57 = var11;
                  } else {
                     var57 = 0;
                  }

                  label228:
                  try {
                     var12.writeInt(var57);
                     this.mRemote.transact(4, var12, var13, 0);
                     var13.readException();
                     break label246;
                  } catch (Throwable var50) {
                     var10000 = var50;
                     boolean var63 = false;
                     break label228;
                  }
               }

               Throwable var56 = var10000;
               var13.recycle();
               var12.recycle();
               throw var56;
            }

            var13.recycle();
            var12.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void startForeground(int var1, Notification var2) throws RemoteException {
            Parcel var3 = Parcel.obtain();

            label114: {
               Throwable var10000;
               label118: {
                  try {
                     var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                     var3.writeInt(var1);
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label118;
                  }

                  if (var2 != null) {
                     try {
                        var3.writeInt(1);
                        var2.writeToParcel(var3, 0);
                     } catch (Throwable var22) {
                        var10000 = var22;
                        boolean var25 = false;
                        break label118;
                     }
                  } else {
                     try {
                        var3.writeInt(0);
                     } catch (Throwable var21) {
                        var10000 = var21;
                        boolean var26 = false;
                        break label118;
                     }
                  }

                  label104:
                  try {
                     this.mRemote.transact(12, var3, null, 1);
                     break label114;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var27 = false;
                     break label104;
                  }
               }

               Throwable var24 = var10000;
               var3.recycle();
               throw var24;
            }

            var3.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void stopForeground(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();

            label57: {
               Throwable var10000;
               label61: {
                  try {
                     var3.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  } catch (Throwable var10) {
                     var10000 = var10;
                     boolean var10001 = false;
                     break label61;
                  }

                  byte var2;
                  if (var1) {
                     var2 = 1;
                  } else {
                     var2 = 0;
                  }

                  label52:
                  try {
                     var3.writeInt(var2);
                     this.mRemote.transact(13, var3, null, 1);
                     break label57;
                  } catch (Throwable var9) {
                     var10000 = var9;
                     boolean var11 = false;
                     break label52;
                  }
               }

               Throwable var4 = var10000;
               var3.recycle();
               throw var4;
            }

            var3.recycle();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public void unregisterCallback(IFileDownloadIPCCallback var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();

            label88: {
               Throwable var10000;
               label92: {
                  try {
                     var2.writeInterfaceToken("com.liulishuo.filedownloader.i.IFileDownloadIPCService");
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var10001 = false;
                     break label92;
                  }

                  IBinder var15;
                  if (var1 != null) {
                     try {
                        var15 = var1.asBinder();
                     } catch (Throwable var13) {
                        var10000 = var13;
                        boolean var17 = false;
                        break label92;
                     }
                  } else {
                     var15 = null;
                  }

                  label79:
                  try {
                     var2.writeStrongBinder(var15);
                     this.mRemote.transact(2, var2, null, 1);
                     break label88;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var18 = false;
                     break label79;
                  }
               }

               Throwable var16 = var10000;
               var2.recycle();
               throw var16;
            }

            var2.recycle();
         }
      }
   }
}
