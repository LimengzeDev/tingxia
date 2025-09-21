package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import com.google.android.gms.common.GooglePlayServicesUtilLight;

public final class DeviceProperties {
   private static Boolean zza;
   private static Boolean zzb;
   private static Boolean zzc;
   private static Boolean zzd;
   private static Boolean zze;
   private static Boolean zzf;
   private static Boolean zzg;
   private static Boolean zzh;
   private static Boolean zzi;
   private static Boolean zzj;
   private static Boolean zzk;
   private static Boolean zzl;

   private DeviceProperties() {
   }

   public static boolean isAuto(Context var0) {
      PackageManager var4 = var0.getPackageManager();
      if (zzi == null) {
         boolean var3 = PlatformVersion.isAtLeastO();
         boolean var2 = false;
         boolean var1 = var2;
         if (var3) {
            var1 = var2;
            if (var4.hasSystemFeature("android.hardware.type.automotive")) {
               var1 = true;
            }
         }

         zzi = var1;
      }

      return zzi;
   }

   public static boolean isBstar(Context var0) {
      if (zzl == null) {
         boolean var3 = PlatformVersion.isAtLeastR();
         boolean var2 = false;
         boolean var1 = var2;
         if (var3) {
            var1 = var2;
            if (var0.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")) {
               var1 = true;
            }
         }

         zzl = var1;
      }

      return zzl;
   }

   public static boolean isLatchsky(Context var0) {
      if (zzf == null) {
         PackageManager var4 = var0.getPackageManager();
         boolean var3 = var4.hasSystemFeature("com.google.android.feature.services_updater");
         boolean var2 = false;
         boolean var1 = var2;
         if (var3) {
            var1 = var2;
            if (var4.hasSystemFeature("cn.google.services")) {
               var1 = true;
            }
         }

         zzf = var1;
      }

      return zzf;
   }

   public static boolean isPhone(Context var0) {
      if (zza == null) {
         boolean var3 = isTablet(var0);
         boolean var2 = false;
         boolean var1 = var2;
         if (!var3) {
            var1 = var2;
            if (!isWearable(var0)) {
               var1 = var2;
               if (!zzb(var0)) {
                  if (zzh == null) {
                     zzh = var0.getPackageManager().hasSystemFeature("org.chromium.arc");
                  }

                  var1 = var2;
                  if (!zzh) {
                     var1 = var2;
                     if (!isAuto(var0)) {
                        var1 = var2;
                        if (!isTv(var0)) {
                           if (zzk == null) {
                              zzk = var0.getPackageManager().hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE");
                           }

                           var1 = var2;
                           if (!zzk) {
                              var1 = var2;
                              if (!isBstar(var0)) {
                                 var1 = true;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         zza = var1;
      }

      return zza;
   }

   public static boolean isSevenInchTablet(Context var0) {
      return zzc(var0.getResources());
   }

   public static boolean isSidewinder(Context var0) {
      return zza(var0);
   }

   public static boolean isTablet(Context var0) {
      return isTablet(var0.getResources());
   }

   public static boolean isTablet(Resources var0) {
      boolean var1 = false;
      if (var0 == null) {
         return false;
      } else {
         if (zzb == null) {
            if ((var0.getConfiguration().screenLayout & 15) > 3 || zzc(var0)) {
               var1 = true;
            }

            zzb = var1;
         }

         return zzb;
      }
   }

   public static boolean isTv(Context var0) {
      PackageManager var4 = var0.getPackageManager();
      if (zzj == null) {
         boolean var3 = var4.hasSystemFeature("com.google.android.tv");
         boolean var2 = true;
         boolean var1 = var2;
         if (!var3) {
            var1 = var2;
            if (!var4.hasSystemFeature("android.hardware.type.television")) {
               if (var4.hasSystemFeature("android.software.leanback")) {
                  var1 = var2;
               } else {
                  var1 = false;
               }
            }
         }

         zzj = var1;
      }

      return zzj;
   }

   public static boolean isUserBuild() {
      int var0 = GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
      return "user".equals(Build.TYPE);
   }

   public static boolean isWearable(Context var0) {
      PackageManager var4 = var0.getPackageManager();
      if (zzd == null) {
         boolean var3 = PlatformVersion.isAtLeastKitKatWatch();
         boolean var2 = false;
         boolean var1 = var2;
         if (var3) {
            var1 = var2;
            if (var4.hasSystemFeature("android.hardware.type.watch")) {
               var1 = true;
            }
         }

         zzd = var1;
      }

      return zzd;
   }

   public static boolean isWearableWithoutPlayStore(Context var0) {
      boolean var2 = isWearable(var0);
      boolean var1 = true;
      if (var2) {
         if (!PlatformVersion.isAtLeastN()) {
            return var1;
         }

         if (zza(var0) && !PlatformVersion.isAtLeastO()) {
            return true;
         }
      }

      return false;
   }

   public static boolean zza(Context var0) {
      if (zze == null) {
         boolean var3 = PlatformVersion.isAtLeastLollipop();
         boolean var2 = false;
         boolean var1 = var2;
         if (var3) {
            var1 = var2;
            if (var0.getPackageManager().hasSystemFeature("cn.google")) {
               var1 = true;
            }
         }

         zze = var1;
      }

      return zze;
   }

   public static boolean zzb(Context var0) {
      if (zzg == null) {
         boolean var3 = var0.getPackageManager().hasSystemFeature("android.hardware.type.iot");
         boolean var2 = true;
         boolean var1 = var2;
         if (!var3) {
            if (var0.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
               var1 = var2;
            } else {
               var1 = false;
            }
         }

         zzg = var1;
      }

      return zzg;
   }

   public static boolean zzc(Resources var0) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else {
         if (zzc == null) {
            Configuration var3 = var0.getConfiguration();
            boolean var1 = var2;
            if ((var3.screenLayout & 15) <= 3) {
               var1 = var2;
               if (var3.smallestScreenWidthDp >= 600) {
                  var1 = true;
               }
            }

            zzc = var1;
         }

         return zzc;
      }
   }
}
