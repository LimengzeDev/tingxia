package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.Uri.Builder;
import android.os.Bundle;
import android.util.Log;

public final class zzn {
   private static final Uri zza = new Builder().scheme("content").authority("com.google.android.gms.chimera").build();
   private final String zzb;
   private final String zzc;
   private final ComponentName zzd;
   private final int zze;
   private final boolean zzf;

   public zzn(ComponentName var1, int var2) {
      this.zzb = null;
      this.zzc = null;
      Preconditions.checkNotNull(var1);
      this.zzd = var1;
      this.zze = var2;
      this.zzf = false;
   }

   public zzn(String var1, int var2, boolean var3) {
      this(var1, "com.google.android.gms", var2, false);
   }

   public zzn(String var1, String var2, int var3, boolean var4) {
      Preconditions.checkNotEmpty(var1);
      this.zzb = var1;
      Preconditions.checkNotEmpty(var2);
      this.zzc = var2;
      this.zzd = null;
      this.zze = var3;
      this.zzf = var4;
   }

   @Override
   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof zzn)) {
         return false;
      } else {
         var1 = var1;
         return Objects.equal(this.zzb, var1.zzb)
            && Objects.equal(this.zzc, var1.zzc)
            && Objects.equal(this.zzd, var1.zzd)
            && this.zze == var1.zze
            && this.zzf == var1.zzf;
      }
   }

   @Override
   public final int hashCode() {
      return Objects.hashCode(this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
   }

   @Override
   public final String toString() {
      String var2 = this.zzb;
      String var1 = var2;
      if (var2 == null) {
         Preconditions.checkNotNull(this.zzd);
         var1 = this.zzd.flattenToString();
      }

      return var1;
   }

   public final int zza() {
      return this.zze;
   }

   public final ComponentName zzb() {
      return this.zzd;
   }

   public final Intent zzc(Context var1) {
      Intent var3;
      if (this.zzb != null) {
         boolean var2 = this.zzf;
         var3 = null;
         Object var4 = null;
         if (var2) {
            Bundle var8 = new Bundle();
            var8.putString("serviceActionBundleKey", this.zzb);

            try {
               var6 = var1.getContentResolver().call(zza, "serviceIntentCall", null, var8);
            } catch (IllegalArgumentException var5) {
               Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(var5.toString()));
               var6 = null;
            }

            Intent var7;
            if (var6 == null) {
               var7 = (Intent)var4;
            } else {
               var7 = (Intent)var6.getParcelable("serviceResponseIntentKey");
            }

            var3 = var7;
            if (var7 == null) {
               String var9 = String.valueOf(this.zzb);
               String var10;
               if (var9.length() != 0) {
                  var10 = "Dynamic lookup for intent failed for action: ".concat(var9);
               } else {
                  var10 = new String("Dynamic lookup for intent failed for action: ");
               }

               Log.w("ConnectionStatusConfig", var10);
               var3 = var7;
            }
         }

         if (var3 == null) {
            return new Intent(this.zzb).setPackage(this.zzc);
         }
      } else {
         var3 = new Intent().setComponent(this.zzd);
      }

      return var3;
   }

   public final String zzd() {
      return this.zzc;
   }
}
