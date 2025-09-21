package com.google.android.gms.common.wrappers;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Process;
import androidx.core.util.Pair;
import com.google.android.gms.common.util.PlatformVersion;

public class PackageManagerWrapper {
   protected final Context zza;

   public PackageManagerWrapper(Context var1) {
      this.zza = var1;
   }

   public int checkCallingOrSelfPermission(String var1) {
      return this.zza.checkCallingOrSelfPermission(var1);
   }

   public int checkPermission(String var1, String var2) {
      return this.zza.getPackageManager().checkPermission(var1, var2);
   }

   public ApplicationInfo getApplicationInfo(String var1, int var2) throws NameNotFoundException {
      return this.zza.getPackageManager().getApplicationInfo(var1, var2);
   }

   public CharSequence getApplicationLabel(String var1) throws NameNotFoundException {
      return this.zza.getPackageManager().getApplicationLabel(this.zza.getPackageManager().getApplicationInfo(var1, 0));
   }

   public Pair<CharSequence, Drawable> getApplicationLabelAndIcon(String var1) throws NameNotFoundException {
      ApplicationInfo var2 = this.zza.getPackageManager().getApplicationInfo(var1, 0);
      return Pair.create(this.zza.getPackageManager().getApplicationLabel(var2), this.zza.getPackageManager().getApplicationIcon(var2));
   }

   public PackageInfo getPackageInfo(String var1, int var2) throws NameNotFoundException {
      return this.zza.getPackageManager().getPackageInfo(var1, var2);
   }

   public boolean isCallerInstantApp() {
      if (Binder.getCallingUid() == Process.myUid()) {
         return InstantApps.isInstantApp(this.zza);
      } else {
         if (PlatformVersion.isAtLeastO()) {
            String var1 = this.zza.getPackageManager().getNameForUid(Binder.getCallingUid());
            if (var1 != null) {
               return this.zza.getPackageManager().isInstantApp(var1);
            }
         }

         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public final boolean zza(int var1, String var2) {
      if (PlatformVersion.isAtLeastKitKat()) {
         AppOpsManager var9;
         try {
            var9 = (AppOpsManager)this.zza.getSystemService("appops");
         } catch (SecurityException var6) {
            boolean var10001 = false;
            return false;
         }

         if (var9 != null) {
            try {
               var9.checkPackage(var1, var2);
               return true;
            } catch (SecurityException var4) {
               boolean var10 = false;
            }
         } else {
            try {
               NullPointerException var8 = new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
               throw var8;
            } catch (SecurityException var5) {
               boolean var11 = false;
            }
         }

         return false;
      } else {
         String[] var3 = this.zza.getPackageManager().getPackagesForUid(var1);
         if (var2 != null && var3 != null) {
            for (int var7 = 0; var7 < var3.length; var7++) {
               if (var2.equals(var3[var7])) {
                  return true;
               }
            }
         }

         return false;
      }
   }
}
