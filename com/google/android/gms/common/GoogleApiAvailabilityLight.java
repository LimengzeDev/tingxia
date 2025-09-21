package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;

public class GoogleApiAvailabilityLight {
   public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
   public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
   public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";
   static final String TRACKING_SOURCE_DIALOG = "d";
   static final String TRACKING_SOURCE_NOTIFICATION = "n";
   private static final GoogleApiAvailabilityLight zza = new GoogleApiAvailabilityLight();

   GoogleApiAvailabilityLight() {
   }

   public static GoogleApiAvailabilityLight getInstance() {
      return zza;
   }

   public void cancelAvailabilityErrorNotifications(Context var1) {
      GooglePlayServicesUtilLight.cancelAvailabilityErrorNotifications(var1);
   }

   public int getApkVersion(Context var1) {
      return GooglePlayServicesUtilLight.getApkVersion(var1);
   }

   public int getClientVersion(Context var1) {
      return GooglePlayServicesUtilLight.getClientVersion(var1);
   }

   @Deprecated
   public Intent getErrorResolutionIntent(int var1) {
      return this.getErrorResolutionIntent(null, var1, null);
   }

   public Intent getErrorResolutionIntent(Context var1, int var2, String var3) {
      if (var2 != 1 && var2 != 2) {
         return var2 != 3 ? null : com.google.android.gms.common.internal.zzt.zzc("com.google.android.gms");
      } else if (var1 != null && DeviceProperties.isWearableWithoutPlayStore(var1)) {
         return com.google.android.gms.common.internal.zzt.zza();
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("gcore_");
         var4.append(GOOGLE_PLAY_SERVICES_VERSION_CODE);
         var4.append("-");
         if (!TextUtils.isEmpty(var3)) {
            var4.append(var3);
         }

         var4.append("-");
         if (var1 != null) {
            var4.append(var1.getPackageName());
         }

         var4.append("-");
         if (var1 != null) {
            try {
               var4.append(Wrappers.packageManager(var1).getPackageInfo(var1.getPackageName(), 0).versionCode);
            } catch (NameNotFoundException var5) {
            }
         }

         return com.google.android.gms.common.internal.zzt.zzb("com.google.android.gms", var4.toString());
      }
   }

   public PendingIntent getErrorResolutionPendingIntent(Context var1, int var2, int var3) {
      return this.getErrorResolutionPendingIntent(var1, var2, var3, null);
   }

   public PendingIntent getErrorResolutionPendingIntent(Context var1, int var2, int var3, String var4) {
      Intent var5 = this.getErrorResolutionIntent(var1, var2, var4);
      return var5 == null ? null : com.google.android.gms.internal.common.zzd.zza(var1, var3, var5, com.google.android.gms.internal.common.zzd.zza | 134217728);
   }

   public String getErrorString(int var1) {
      return GooglePlayServicesUtilLight.getErrorString(var1);
   }

   public int isGooglePlayServicesAvailable(Context var1) {
      return this.isGooglePlayServicesAvailable(var1, GOOGLE_PLAY_SERVICES_VERSION_CODE);
   }

   public int isGooglePlayServicesAvailable(Context var1, int var2) {
      var2 = GooglePlayServicesUtilLight.isGooglePlayServicesAvailable(var1, var2);
      return GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(var1, var2) ? 18 : var2;
   }

   public boolean isPlayServicesPossiblyUpdating(Context var1, int var2) {
      return GooglePlayServicesUtilLight.isPlayServicesPossiblyUpdating(var1, var2);
   }

   public boolean isPlayStorePossiblyUpdating(Context var1, int var2) {
      return GooglePlayServicesUtilLight.isPlayStorePossiblyUpdating(var1, var2);
   }

   public boolean isUninstalledAppPossiblyUpdating(Context var1, String var2) {
      return GooglePlayServicesUtilLight.zza(var1, var2);
   }

   public boolean isUserResolvableError(int var1) {
      return GooglePlayServicesUtilLight.isUserRecoverableError(var1);
   }

   public void verifyGooglePlayServicesIsAvailable(Context var1, int var2) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
      GooglePlayServicesUtilLight.ensurePlayServicesAvailable(var1, var2);
   }
}
