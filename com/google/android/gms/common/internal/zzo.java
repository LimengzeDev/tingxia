package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

final class zzo implements ServiceConnection, zzs {
   final zzr zza;
   private final Map<ServiceConnection, ServiceConnection> zzb;
   private int zzc;
   private boolean zzd;
   private IBinder zze;
   private final zzn zzf;
   private ComponentName zzg;

   public zzo(zzr var1, zzn var2) {
      this.zza = var1;
      this.zzf = var2;
      this.zzb = new HashMap<>();
      this.zzc = 2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void onServiceConnected(ComponentName var1, IBinder var2) {
      HashMap var3 = zzr.zzh(this.zza);
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         Iterator var4;
         try {
            zzr.zzf(this.zza).removeMessages(1, this.zzf);
            this.zze = var2;
            this.zzg = var1;
            var4 = this.zzb.values().iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var4.hasNext()) {
                  ((ServiceConnection)var4.next()).onServiceConnected(var1, var2);
                  continue;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var26 = false;
               break;
            }

            try {
               this.zzc = 1;
               // $VF: monitorexit
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var28 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void onServiceDisconnected(ComponentName var1) {
      HashMap var2 = zzr.zzh(this.zza);
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         Iterator var3;
         try {
            zzr.zzf(this.zza).removeMessages(1, this.zzf);
            this.zze = null;
            this.zzg = var1;
            var3 = this.zzb.values().iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var3.hasNext()) {
                  ((ServiceConnection)var3.next()).onServiceDisconnected(var1);
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var25 = false;
               break;
            }

            try {
               this.zzc = 2;
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   public final int zza() {
      return this.zzc;
   }

   public final ComponentName zzb() {
      return this.zzg;
   }

   public final IBinder zzc() {
      return this.zze;
   }

   public final void zzd(ServiceConnection var1, ServiceConnection var2, String var3) {
      this.zzb.put(var1, var2);
   }

   public final void zze(String var1, Executor var2) {
      this.zzc = 3;
      zzr var4 = this.zza;
      boolean var3 = zzr.zzg(var4).zza(zzr.zze(var4), var1, this.zzf.zzc(zzr.zze(var4)), this, this.zzf.zza(), var2);
      this.zzd = var3;
      if (var3) {
         Message var7 = zzr.zzf(this.zza).obtainMessage(1, this.zzf);
         zzr.zzf(this.zza).sendMessageDelayed(var7, zzr.zzd(this.zza));
      } else {
         this.zzc = 2;

         try {
            zzr var6 = this.zza;
            zzr.zzg(var6).unbindService(zzr.zze(var6), this);
         } catch (IllegalArgumentException var5) {
         }
      }
   }

   public final void zzf(ServiceConnection var1, String var2) {
      this.zzb.remove(var1);
   }

   public final void zzg(String var1) {
      zzr.zzf(this.zza).removeMessages(1, this.zzf);
      zzr var2 = this.zza;
      zzr.zzg(var2).unbindService(zzr.zze(var2), this);
      this.zzd = false;
      this.zzc = 2;
   }

   public final boolean zzh(ServiceConnection var1) {
      return this.zzb.containsKey(var1);
   }

   public final boolean zzi() {
      return this.zzb.isEmpty();
   }

   public final boolean zzj() {
      return this.zzd;
   }
}
