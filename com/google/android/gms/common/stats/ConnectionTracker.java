package com.google.android.gms.common.stats;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager.NameNotFoundException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzs;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

public class ConnectionTracker {
   private static final Object zzb = new Object();
   @Nullable
   private static volatile ConnectionTracker zzc;
   public ConcurrentHashMap<ServiceConnection, ServiceConnection> zza = new ConcurrentHashMap<>();

   private ConnectionTracker() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ConnectionTracker getInstance() {
      label99:
      if (zzc == null) {
         Object var0 = zzb;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (zzc == null) {
                  ConnectionTracker var1 = new ConnectionTracker();
                  zzc = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               break label99;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var16 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var17 = false;
               continue;
            }
         }
      }

      ConnectionTracker var14 = zzc;
      Preconditions.checkNotNull(var14);
      return var14;
   }

   private static void zzb(Context var0, ServiceConnection var1) {
      try {
         var0.unbindService(var1);
      } catch (IllegalStateException | NoSuchElementException | IllegalArgumentException var2) {
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final boolean zzc(Context var1, String var2, Intent var3, ServiceConnection var4, int var5, boolean var6, @Nullable Executor var7) {
      ComponentName var9 = var3.getComponent();
      label60:
      if (var9 != null) {
         String var16 = var9.getPackageName();
         "com.google.android.gms".equals(var16);

         int var8;
         try {
            var8 = Wrappers.packageManager(var1).getApplicationInfo(var16, 0).flags;
         } catch (NameNotFoundException var14) {
            break label60;
         }

         if ((var8 & 2097152) != 0) {
            Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
            return false;
         }
      }

      if (zzd(var4)) {
         ServiceConnection var17 = this.zza.putIfAbsent(var4, var4);
         if (var17 != null && var4 != var17) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", var4, var2, var3.getAction()));
         }

         boolean var12 = false /* VF: Semaphore variable */;

         try {
            var12 = true;
            var6 = zze(var1, var3, var4, var5, var7);
            var12 = false;
         } finally {
            if (var12) {
               this.zza.remove(var4, var4);
            }
         }

         if (!var6) {
            this.zza.remove(var4, var4);
            return false;
         }
      } else {
         var6 = zze(var1, var3, var4, var5, var7);
      }

      return var6;
   }

   private static boolean zzd(ServiceConnection var0) {
      return !(var0 instanceof zzs);
   }

   private static final boolean zze(Context var0, Intent var1, ServiceConnection var2, int var3, @Nullable Executor var4) {
      return PlatformVersion.isAtLeastQ() && var4 != null ? var0.bindService(var1, var3, var4, var2) : var0.bindService(var1, var2, var3);
   }

   public boolean bindService(Context var1, Intent var2, ServiceConnection var3, int var4) {
      return this.zzc(var1, var1.getClass().getName(), var2, var3, var4, true, null);
   }

   public void unbindService(Context var1, ServiceConnection var2) {
      if (zzd(var2) && this.zza.containsKey(var2)) {
         try {
            zzb(var1, this.zza.get(var2));
         } finally {
            this.zza.remove(var2);
         }
      } else {
         zzb(var1, var2);
      }
   }

   public void unbindServiceSafe(Context var1, ServiceConnection var2) {
      try {
         this.unbindService(var1, var2);
      } catch (IllegalArgumentException var3) {
      }
   }

   public final boolean zza(Context var1, String var2, Intent var3, ServiceConnection var4, int var5, @Nullable Executor var6) {
      return this.zzc(var1, var2, var3, var4, var5, true, var6);
   }
}
