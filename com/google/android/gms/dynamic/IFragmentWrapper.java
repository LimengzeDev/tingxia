package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zzc;

public interface IFragmentWrapper extends IInterface {
   boolean zzA() throws RemoteException;

   int zzb() throws RemoteException;

   int zzc() throws RemoteException;

   Bundle zzd() throws RemoteException;

   IFragmentWrapper zze() throws RemoteException;

   IFragmentWrapper zzf() throws RemoteException;

   IObjectWrapper zzg() throws RemoteException;

   IObjectWrapper zzh() throws RemoteException;

   IObjectWrapper zzi() throws RemoteException;

   String zzj() throws RemoteException;

   void zzk(IObjectWrapper var1) throws RemoteException;

   void zzl(boolean var1) throws RemoteException;

   void zzm(boolean var1) throws RemoteException;

   void zzn(boolean var1) throws RemoteException;

   void zzo(boolean var1) throws RemoteException;

   void zzp(Intent var1) throws RemoteException;

   void zzq(Intent var1, int var2) throws RemoteException;

   void zzr(IObjectWrapper var1) throws RemoteException;

   boolean zzs() throws RemoteException;

   boolean zzt() throws RemoteException;

   boolean zzu() throws RemoteException;

   boolean zzv() throws RemoteException;

   boolean zzw() throws RemoteException;

   boolean zzx() throws RemoteException;

   boolean zzy() throws RemoteException;

   boolean zzz() throws RemoteException;

   public abstract static class Stub extends com.google.android.gms.internal.common.zzb implements IFragmentWrapper {
      public Stub() {
         super("com.google.android.gms.dynamic.IFragmentWrapper");
      }

      public static IFragmentWrapper asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            return (IFragmentWrapper)(var1 instanceof IFragmentWrapper ? (IFragmentWrapper)var1 : new zza(var0));
         }
      }

      @Override
      protected final boolean zza(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         switch (var1) {
            case 2:
               IObjectWrapper var14 = this.zzg();
               var3.writeNoException();
               zzc.zze(var3, var14);
               break;
            case 3:
               Bundle var13 = this.zzd();
               var3.writeNoException();
               zzc.zzd(var3, var13);
               break;
            case 4:
               var1 = this.zzb();
               var3.writeNoException();
               var3.writeInt(var1);
               break;
            case 5:
               IFragmentWrapper var12 = this.zze();
               var3.writeNoException();
               zzc.zze(var3, var12);
               break;
            case 6:
               IObjectWrapper var11 = this.zzh();
               var3.writeNoException();
               zzc.zze(var3, var11);
               break;
            case 7:
               boolean var22 = this.zzs();
               var3.writeNoException();
               zzc.zzb(var3, var22);
               break;
            case 8:
               String var10 = this.zzj();
               var3.writeNoException();
               var3.writeString(var10);
               break;
            case 9:
               IFragmentWrapper var9 = this.zzf();
               var3.writeNoException();
               zzc.zze(var3, var9);
               break;
            case 10:
               var1 = this.zzc();
               var3.writeNoException();
               var3.writeInt(var1);
               break;
            case 11:
               boolean var21 = this.zzt();
               var3.writeNoException();
               zzc.zzb(var3, var21);
               break;
            case 12:
               IObjectWrapper var8 = this.zzi();
               var3.writeNoException();
               zzc.zze(var3, var8);
               break;
            case 13:
               boolean var20 = this.zzu();
               var3.writeNoException();
               zzc.zzb(var3, var20);
               break;
            case 14:
               boolean var19 = this.zzv();
               var3.writeNoException();
               zzc.zzb(var3, var19);
               break;
            case 15:
               boolean var18 = this.zzw();
               var3.writeNoException();
               zzc.zzb(var3, var18);
               break;
            case 16:
               boolean var17 = this.zzx();
               var3.writeNoException();
               zzc.zzb(var3, var17);
               break;
            case 17:
               boolean var16 = this.zzy();
               var3.writeNoException();
               zzc.zzb(var3, var16);
               break;
            case 18:
               boolean var15 = this.zzz();
               var3.writeNoException();
               zzc.zzb(var3, var15);
               break;
            case 19:
               boolean var5 = this.zzA();
               var3.writeNoException();
               zzc.zzb(var3, var5);
               break;
            case 20:
               this.zzk(IObjectWrapper.Stub.asInterface(var2.readStrongBinder()));
               var3.writeNoException();
               break;
            case 21:
               this.zzl(zzc.zzf(var2));
               var3.writeNoException();
               break;
            case 22:
               this.zzm(zzc.zzf(var2));
               var3.writeNoException();
               break;
            case 23:
               this.zzn(zzc.zzf(var2));
               var3.writeNoException();
               break;
            case 24:
               this.zzo(zzc.zzf(var2));
               var3.writeNoException();
               break;
            case 25:
               this.zzp(zzc.zza(var2, Intent.CREATOR));
               var3.writeNoException();
               break;
            case 26:
               this.zzq(zzc.zza(var2, Intent.CREATOR), var2.readInt());
               var3.writeNoException();
               break;
            case 27:
               this.zzr(IObjectWrapper.Stub.asInterface(var2.readStrongBinder()));
               var3.writeNoException();
               break;
            default:
               return false;
         }

         return true;
      }
   }
}
