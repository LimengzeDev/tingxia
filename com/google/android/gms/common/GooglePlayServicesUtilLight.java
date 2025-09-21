package com.google.android.gms.common;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageInstaller.SessionInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzag;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.UidVerifier;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class GooglePlayServicesUtilLight {
   static final int GMS_AVAILABILITY_NOTIFICATION_ID = 10436;
   static final int GMS_GENERAL_ERROR_NOTIFICATION_ID = 39789;
   public static final String GOOGLE_PLAY_GAMES_PACKAGE = "com.google.android.play.games";
   @Deprecated
   public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
   @Deprecated
   public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 12451000;
   public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";
   static final AtomicBoolean sCanceledAvailabilityNotification = new AtomicBoolean();
   static boolean zza;
   private static boolean zzb;
   private static final AtomicBoolean zzc = new AtomicBoolean();

   GooglePlayServicesUtilLight() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Deprecated
   public static void cancelAvailabilityErrorNotifications(Context var0) {
      if (!sCanceledAvailabilityNotification.getAndSet(true)) {
         try {
            var3 = (NotificationManager)var0.getSystemService("notification");
         } catch (SecurityException var2) {
            boolean var10001 = false;
            return;
         }

         if (var3 != null) {
            try {
               var3.cancel(10436);
            } catch (SecurityException var1) {
               boolean var4 = false;
            }
         }
      }
   }

   public static void enableUsingApkIndependentContext() {
      zzc.set(true);
   }

   @Deprecated
   public static void ensurePlayServicesAvailable(Context var0, int var1) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
      var1 = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(var0, var1);
      if (var1 != 0) {
         Intent var2 = GoogleApiAvailabilityLight.getInstance().getErrorResolutionIntent(var0, var1, "e");
         StringBuilder var3 = new StringBuilder(57);
         var3.append("GooglePlayServices not available due to error ");
         var3.append(var1);
         Log.e("GooglePlayServicesUtil", var3.toString());
         if (var2 == null) {
            throw new GooglePlayServicesNotAvailableException(var1);
         } else {
            throw new GooglePlayServicesRepairableException(var1, "Google Play Services not available", var2);
         }
      }
   }

   @Deprecated
   public static int getApkVersion(Context var0) {
      try {
         var2 = var0.getPackageManager().getPackageInfo("com.google.android.gms", 0);
      } catch (NameNotFoundException var1) {
         Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
         return 0;
      }

      return var2.versionCode;
   }

   @Deprecated
   public static int getClientVersion(Context var0) {
      Preconditions.checkState(true);
      return ClientLibraryUtils.getClientVersion(var0, var0.getPackageName());
   }

   @Deprecated
   public static PendingIntent getErrorPendingIntent(int var0, Context var1, int var2) {
      return GoogleApiAvailabilityLight.getInstance().getErrorResolutionPendingIntent(var1, var0, var2);
   }

   @Deprecated
   public static String getErrorString(int var0) {
      return ConnectionResult.zza(var0);
   }

   @Deprecated
   public static Intent getGooglePlayServicesAvailabilityRecoveryIntent(int var0) {
      return GoogleApiAvailabilityLight.getInstance().getErrorResolutionIntent(null, var0, null);
   }

   public static Context getRemoteContext(Context var0) {
      try {
         return var0.createPackageContext("com.google.android.gms", 3);
      } catch (NameNotFoundException var1) {
         return null;
      }
   }

   public static Resources getRemoteResource(Context var0) {
      try {
         return var0.getPackageManager().getResourcesForApplication("com.google.android.gms");
      } catch (NameNotFoundException var1) {
         return null;
      }
   }

   public static boolean honorsDebugCertificates(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/google/android/gms/common/GooglePlayServicesUtilLight.zza Z
      // 03: ifne 58
      // 06: aload 0
      // 07: invokestatic com/google/android/gms/common/wrappers/Wrappers.packageManager (Landroid/content/Context;)Lcom/google/android/gms/common/wrappers/PackageManagerWrapper;
      // 0a: ldc "com.google.android.gms"
      // 0c: bipush 64
      // 0e: invokevirtual com/google/android/gms/common/wrappers/PackageManagerWrapper.getPackageInfo (Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
      // 11: astore 1
      // 12: aload 0
      // 13: invokestatic com/google/android/gms/common/GoogleSignatureVerifier.getInstance (Landroid/content/Context;)Lcom/google/android/gms/common/GoogleSignatureVerifier;
      // 16: pop
      // 17: aload 1
      // 18: ifnull 32
      // 1b: aload 1
      // 1c: bipush 0
      // 1d: invokestatic com/google/android/gms/common/GoogleSignatureVerifier.zzb (Landroid/content/pm/PackageInfo;Z)Z
      // 20: ifne 32
      // 23: aload 1
      // 24: bipush 1
      // 25: invokestatic com/google/android/gms/common/GoogleSignatureVerifier.zzb (Landroid/content/pm/PackageInfo;Z)Z
      // 28: ifeq 32
      // 2b: bipush 1
      // 2c: putstatic com/google/android/gms/common/GooglePlayServicesUtilLight.zzb Z
      // 2f: goto 36
      // 32: bipush 0
      // 33: putstatic com/google/android/gms/common/GooglePlayServicesUtilLight.zzb Z
      // 36: bipush 1
      // 37: putstatic com/google/android/gms/common/GooglePlayServicesUtilLight.zza Z
      // 3a: goto 58
      // 3d: astore 0
      // 3e: goto 52
      // 41: astore 0
      // 42: ldc "GooglePlayServicesUtil"
      // 44: ldc "Cannot find Google Play services package name."
      // 46: aload 0
      // 47: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 4a: pop
      // 4b: bipush 1
      // 4c: putstatic com/google/android/gms/common/GooglePlayServicesUtilLight.zza Z
      // 4f: goto 58
      // 52: bipush 1
      // 53: putstatic com/google/android/gms/common/GooglePlayServicesUtilLight.zza Z
      // 56: aload 0
      // 57: athrow
      // 58: getstatic com/google/android/gms/common/GooglePlayServicesUtilLight.zzb Z
      // 5b: ifne 69
      // 5e: invokestatic com/google/android/gms/common/util/DeviceProperties.isUserBuild ()Z
      // 61: ifne 67
      // 64: goto 69
      // 67: bipush 0
      // 68: ireturn
      // 69: bipush 1
      // 6a: ireturn
   }

   @Deprecated
   public static int isGooglePlayServicesAvailable(Context var0) {
      return isGooglePlayServicesAvailable(var0, GOOGLE_PLAY_SERVICES_VERSION_CODE);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Deprecated
   public static int isGooglePlayServicesAvailable(Context var0, int var1) {
      boolean var13 = false /* VF: Semaphore variable */;

      label140:
      try {
         var13 = true;
         var0.getResources().getString(R.string.common_google_play_services_unknown_issue);
         var13 = false;
      } finally {
         if (var13) {
            Log.e(
               "GooglePlayServicesUtil",
               "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included."
            );
            break label140;
         }
      }

      if (!"com.google.android.gms".equals(var0.getPackageName()) && !zzc.get()) {
         int var2 = zzag.zza(var0);
         if (var2 == 0) {
            throw new GooglePlayServicesMissingManifestValueException();
         }

         if (var2 != GOOGLE_PLAY_SERVICES_VERSION_CODE) {
            throw new GooglePlayServicesIncorrectManifestValueException(var2);
         }
      }

      boolean var4 = DeviceProperties.isWearableWithoutPlayStore(var0);
      byte var3 = 1;
      boolean var21;
      if (!var4 && !DeviceProperties.zzb(var0)) {
         var21 = 1;
      } else {
         var21 = 0;
      }

      if (var1 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4);
      String var6 = var0.getPackageName();
      PackageManager var7 = var0.getPackageManager();
      PackageInfo var5;
      if (var21) {
         try {
            var5 = var7.getPackageInfo("com.android.vending", 8256);
         } catch (NameNotFoundException var16) {
            Log.w("GooglePlayServicesUtil", String.valueOf(var6).concat(" requires the Google Play Store, but it is missing."));
            return 9;
         }
      } else {
         var5 = null;
      }

      PackageInfo var8;
      try {
         var8 = var7.getPackageInfo("com.google.android.gms", 64);
      } catch (NameNotFoundException var15) {
         Log.w("GooglePlayServicesUtil", String.valueOf(var6).concat(" requires Google Play services, but they are missing."));
         return var3;
      }

      GoogleSignatureVerifier.getInstance(var0);
      if (!GoogleSignatureVerifier.zzb(var8, true)) {
         Log.w("GooglePlayServicesUtil", String.valueOf(var6).concat(" requires Google Play services, but their signature is invalid."));
      } else {
         if (var21) {
            Preconditions.checkNotNull(var5);
            if (!GoogleSignatureVerifier.zzb(var5, true)) {
               Log.w("GooglePlayServicesUtil", String.valueOf(var6).concat(" requires Google Play Store, but its signature is invalid."));
               return 9;
            }
         }

         if (!var21 || var5 == null || var5.signatures[0].equals(var8.signatures[0])) {
            byte var20;
            if (com.google.android.gms.common.util.zza.zza(var8.versionCode) < com.google.android.gms.common.util.zza.zza(var1)) {
               var21 = var8.versionCode;
               StringBuilder var18 = new StringBuilder(String.valueOf(var6).length() + 82);
               var18.append("Google Play services out of date for ");
               var18.append(var6);
               var18.append(".  Requires ");
               var18.append(var1);
               var18.append(" but found ");
               var18.append(var21);
               Log.w("GooglePlayServicesUtil", var18.toString());
               var20 = 2;
            } else {
               ApplicationInfo var24 = var8.applicationInfo;
               ApplicationInfo var19 = var24;
               if (var24 == null) {
                  try {
                     var19 = var7.getApplicationInfo("com.google.android.gms", 0);
                  } catch (NameNotFoundException var14) {
                     Log.wtf(
                        "GooglePlayServicesUtil",
                        String.valueOf(var6).concat(" requires Google Play services, but they're missing when getting application info."),
                        var14
                     );
                     return var3;
                  }
               }

               if (var19.enabled) {
                  return 0;
               }

               var20 = 3;
            }

            return var20;
         }

         Log.w(
            "GooglePlayServicesUtil", String.valueOf(var6).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services.")
         );
      }

      return 9;
   }

   @Deprecated
   public static boolean isGooglePlayServicesUid(Context var0, int var1) {
      return UidVerifier.isGooglePlayServicesUid(var0, var1);
   }

   @Deprecated
   public static boolean isPlayServicesPossiblyUpdating(Context var0, int var1) {
      if (var1 == 18) {
         return true;
      } else {
         return var1 == 1 ? zza(var0, "com.google.android.gms") : false;
      }
   }

   @Deprecated
   public static boolean isPlayStorePossiblyUpdating(Context var0, int var1) {
      return var1 == 9 ? zza(var0, "com.android.vending") : false;
   }

   public static boolean isRestrictedUserProfile(Context var0) {
      if (PlatformVersion.isAtLeastJellyBeanMR2()) {
         Object var1 = var0.getSystemService("user");
         Preconditions.checkNotNull(var1);
         Bundle var2 = ((UserManager)var1).getApplicationRestrictions(var0.getPackageName());
         if (var2 != null && "true".equals(var2.getString("restricted_profile"))) {
            return true;
         }
      }

      return false;
   }

   @Deprecated
   public static boolean isSidewinderDevice(Context var0) {
      return DeviceProperties.isSidewinder(var0);
   }

   @Deprecated
   public static boolean isUserRecoverableError(int var0) {
      return var0 == 1 || var0 == 2 || var0 == 3 || var0 == 9;
   }

   @Deprecated
   public static boolean uidHasPackageName(Context var0, int var1, String var2) {
      return UidVerifier.uidHasPackageName(var0, var1, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static boolean zza(Context var0, String var1) {
      boolean var2 = var1.equals("com.google.android.gms");
      if (PlatformVersion.isAtLeastLollipop()) {
         List var3;
         try {
            var3 = var0.getPackageManager().getPackageInstaller().getAllSessions();
         } catch (Exception var4) {
            return false;
         }

         Iterator var10 = var3.iterator();

         while (var10.hasNext()) {
            if (var1.equals(((SessionInfo)var10.next()).getAppPackageName())) {
               return true;
            }
         }
      }

      PackageManager var11 = var0.getPackageManager();

      try {
         var8 = var11.getApplicationInfo(var1, 8192);
      } catch (NameNotFoundException var7) {
         boolean var10001 = false;
         return false;
      }

      if (var2) {
         try {
            return var8.enabled;
         } catch (NameNotFoundException var5) {
            boolean var12 = false;
         }
      } else {
         try {
            if (!var8.enabled) {
               return false;
            }

            var2 = isRestrictedUserProfile(var0);
         } catch (NameNotFoundException var6) {
            boolean var13 = false;
            return false;
         }

         if (!var2) {
            return true;
         }
      }

      return false;
   }
}
