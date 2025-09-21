package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

public final class zzf extends zza {
   public final IBinder zze;
   final BaseGmsClient zzf;

   public zzf(BaseGmsClient var1, int var2, IBinder var3, Bundle var4) {
      super(var1, var2, var4);
      this.zzf = var1;
      this.zze = var3;
   }

   @Override
   protected final void zzb(ConnectionResult var1) {
      if (BaseGmsClient.zzc(this.zzf) != null) {
         BaseGmsClient.zzc(this.zzf).onConnectionFailed(var1);
      }

      this.zzf.onConnectionFailed(var1);
   }

   @Override
   protected final boolean zzd() {
      String var2;
      try {
         IBinder var1 = this.zze;
         Preconditions.checkNotNull(var1);
         var2 = var1.getInterfaceDescriptor();
      } catch (RemoteException var4) {
         Log.w("GmsClient", "service probably died");
         return false;
      }

      if (!this.zzf.getServiceDescriptor().equals(var2)) {
         String var7 = this.zzf.getServiceDescriptor();
         StringBuilder var3 = new StringBuilder(String.valueOf(var7).length() + 34 + String.valueOf(var2).length());
         var3.append("service descriptor mismatch: ");
         var3.append(var7);
         var3.append(" vs. ");
         var3.append(var2);
         Log.w("GmsClient", var3.toString());
         return false;
      } else {
         IInterface var5 = this.zzf.createServiceInterface(this.zze);
         if (var5 != null && (BaseGmsClient.zzn(this.zzf, 2, 4, var5) || BaseGmsClient.zzn(this.zzf, 3, 4, var5))) {
            BaseGmsClient.zzg(this.zzf, null);
            Bundle var8 = this.zzf.getConnectionHint();
            BaseGmsClient var6 = this.zzf;
            if (BaseGmsClient.zzb(var6) != null) {
               BaseGmsClient.zzb(var6).onConnected(var8);
            }

            return true;
         } else {
            return false;
         }
      }
   }
}
