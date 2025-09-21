package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

final class zzb extends com.google.android.gms.internal.common.zzi {
   final BaseGmsClient zza;

   public zzb(BaseGmsClient var1, Looper var2) {
      super(var2);
      this.zza = var1;
   }

   private static final void zza(Message var0) {
      zzc var1 = (zzc)var0.obj;
      var1.zzc();
      var1.zzg();
   }

   private static final boolean zzb(Message var0) {
      return var0.what == 2 || var0.what == 1 || var0.what == 7;
   }

   public final void handleMessage(Message var1) {
      if (this.zza.zzd.get() != var1.arg1) {
         if (zzb(var1)) {
            zza(var1);
         }
      } else if ((var1.what == 1 || var1.what == 7 || var1.what == 4 && !this.zza.enableLocalFallback() || var1.what == 5) && !this.zza.isConnecting()) {
         zza(var1);
      } else {
         int var2 = var1.what;
         PendingIntent var3 = null;
         if (var2 == 4) {
            BaseGmsClient.zzg(this.zza, new ConnectionResult(var1.arg2));
            if (BaseGmsClient.zzo(this.zza)) {
               BaseGmsClient var8 = this.zza;
               if (!BaseGmsClient.zzm(var8)) {
                  BaseGmsClient.zzi(var8, 3, null);
                  return;
               }
            }

            BaseGmsClient var9 = this.zza;
            ConnectionResult var10;
            if (BaseGmsClient.zza(var9) != null) {
               var10 = BaseGmsClient.zza(var9);
            } else {
               var10 = new ConnectionResult(8);
            }

            this.zza.zzc.onReportServiceBinding(var10);
            this.zza.onConnectionFailed(var10);
         } else if (var1.what == 5) {
            BaseGmsClient var6 = this.zza;
            ConnectionResult var7;
            if (BaseGmsClient.zza(var6) != null) {
               var7 = BaseGmsClient.zza(var6);
            } else {
               var7 = new ConnectionResult(8);
            }

            this.zza.zzc.onReportServiceBinding(var7);
            this.zza.onConnectionFailed(var7);
         } else if (var1.what == 3) {
            if (var1.obj instanceof PendingIntent) {
               var3 = (PendingIntent)var1.obj;
            }

            ConnectionResult var5 = new ConnectionResult(var1.arg2, var3);
            this.zza.zzc.onReportServiceBinding(var5);
            this.zza.onConnectionFailed(var5);
         } else if (var1.what == 6) {
            BaseGmsClient.zzi(this.zza, 5, null);
            BaseGmsClient var13 = this.zza;
            if (BaseGmsClient.zzb(var13) != null) {
               BaseGmsClient.zzb(var13).onConnectionSuspended(var1.arg2);
            }

            this.zza.onConnectionSuspended(var1.arg2);
            BaseGmsClient.zzn(this.zza, 5, 1, null);
         } else if (var1.what == 2 && !this.zza.isConnected()) {
            zza(var1);
         } else if (zzb(var1)) {
            ((zzc)var1.obj).zze();
         } else {
            var2 = var1.what;
            StringBuilder var4 = new StringBuilder(45);
            var4.append("Don't know how to handle message: ");
            var4.append(var2);
            Exception var12 = new Exception();
            Log.wtf("GmsClient", var4.toString(), var12);
         }
      }
   }
}
