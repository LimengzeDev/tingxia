package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.PackageManager.NameNotFoundException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import javax.annotation.Nullable;

public class GoogleSignatureVerifier {
   @Nullable
   private static GoogleSignatureVerifier zza;
   private final Context zzb;
   private volatile String zzc;

   public GoogleSignatureVerifier(Context var1) {
      this.zzb = var1.getApplicationContext();
   }

   public static GoogleSignatureVerifier getInstance(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04: pop
      // 05: ldc com/google/android/gms/common/GoogleSignatureVerifier
      // 07: astore 1
      // 08: aload 1
      // 09: monitorenter
      // 0a: getstatic com/google/android/gms/common/GoogleSignatureVerifier.zza Lcom/google/android/gms/common/GoogleSignatureVerifier;
      // 0d: ifnonnull 21
      // 10: aload 0
      // 11: invokestatic com/google/android/gms/common/zzm.zzd (Landroid/content/Context;)V
      // 14: new com/google/android/gms/common/GoogleSignatureVerifier
      // 17: astore 2
      // 18: aload 2
      // 19: aload 0
      // 1a: invokespecial com/google/android/gms/common/GoogleSignatureVerifier.<init> (Landroid/content/Context;)V
      // 1d: aload 2
      // 1e: putstatic com/google/android/gms/common/GoogleSignatureVerifier.zza Lcom/google/android/gms/common/GoogleSignatureVerifier;
      // 21: aload 1
      // 22: monitorexit
      // 23: getstatic com/google/android/gms/common/GoogleSignatureVerifier.zza Lcom/google/android/gms/common/GoogleSignatureVerifier;
      // 26: areturn
      // 27: astore 0
      // 28: aload 1
      // 29: monitorexit
      // 2a: aload 0
      // 2b: athrow
   }

   @Nullable
   static final zzi zza(PackageInfo var0, zzi... var1) {
      if (var0.signatures == null) {
         return null;
      } else if (var0.signatures.length != 1) {
         Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
         return null;
      } else {
         Signature[] var3 = var0.signatures;
         int var2 = 0;

         for (zzj var4 = new zzj(var3[0].toByteArray()); var2 < var1.length; var2++) {
            if (var1[var2].equals(var4)) {
               return var1[var2];
            }
         }

         return null;
      }
   }

   public static final boolean zzb(PackageInfo var0, boolean var1) {
      if (var0 != null && var0.signatures != null) {
         zzi var2;
         if (var1) {
            var2 = zza(var0, zzl.zza);
         } else {
            var2 = zza(var0, zzl.zza[0]);
         }

         if (var2 != null) {
            return true;
         }
      }

      return false;
   }

   private final zzw zzc(String var1, boolean var2, boolean var3) {
      if (var1 == null) {
         return zzw.zzc("null pkg");
      } else if (var1.equals(this.zzc)) {
         return zzw.zzb();
      } else {
         zzw var4;
         if (zzm.zze()) {
            var4 = zzm.zzb(var1, GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb), false, false);
         } else {
            PackageInfo var7;
            try {
               var7 = this.zzb.getPackageManager().getPackageInfo(var1, 64);
            } catch (NameNotFoundException var8) {
               if (var1.length() != 0) {
                  var1 = "no pkg ".concat(var1);
               } else {
                  var1 = new String("no pkg ");
               }

               return zzw.zzd(var1, var8);
            }

            var2 = GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb);
            if (var7 == null) {
               var4 = zzw.zzc("null pkg");
            } else if (var7.signatures != null && var7.signatures.length == 1) {
               zzj var5 = new zzj(var7.signatures[0].toByteArray());
               String var6 = var7.packageName;
               var4 = zzm.zza(var6, var5, var2, false);
               if (var4.zza && var7.applicationInfo != null && (var7.applicationInfo.flags & 2) != 0 && zzm.zza(var6, var5, false, true).zza) {
                  var4 = zzw.zzc("debuggable release cert app rejected");
               }
            } else {
               var4 = zzw.zzc("single cert required");
            }
         }

         if (var4.zza) {
            this.zzc = var1;
         }

         return var4;
      }
   }

   public boolean isGooglePublicSignedPackage(PackageInfo var1) {
      if (var1 == null) {
         return false;
      } else if (zzb(var1, false)) {
         return true;
      } else {
         if (zzb(var1, true)) {
            if (GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb)) {
               return true;
            }

            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
         }

         return false;
      }
   }

   public boolean isPackageGoogleSigned(String var1) {
      zzw var2 = this.zzc(var1, false, false);
      var2.zze();
      return var2.zza;
   }

   public boolean isUidGoogleSigned(int var1) {
      zzw var3;
      label25: {
         String[] var4 = this.zzb.getPackageManager().getPackagesForUid(var1);
         if (var4 != null) {
            int var2 = var4.length;
            if (var2 != 0) {
               var3 = null;

               for (int var5 = 0; var5 < var2; var5++) {
                  var3 = this.zzc(var4[var5], false, false);
                  if (var3.zza) {
                     break label25;
                  }
               }

               Preconditions.checkNotNull(var3);
               break label25;
            }
         }

         var3 = zzw.zzc("no pkgs");
      }

      var3.zze();
      return var3.zza;
   }
}
