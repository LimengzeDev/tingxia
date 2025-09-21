package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

abstract class zzi extends com.google.android.gms.common.internal.zzy {
   private final int zza;

   protected zzi(byte[] var1) {
      boolean var2;
      if (var1.length == 25) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2);
      this.zza = Arrays.hashCode(var1);
   }

   protected static byte[] zze(String var0) {
      try {
         return var0.getBytes("ISO-8859-1");
      } catch (UnsupportedEncodingException var1) {
         throw new AssertionError(var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final boolean equals(Object var1) {
      if (var1 != null && var1 instanceof com.google.android.gms.common.internal.zzz) {
         RemoteException var10000;
         label45: {
            try {
               var1 = (com.google.android.gms.common.internal.zzz)var1;
               if (var1.zzc() != this.zza) {
                  return false;
               }
            } catch (RemoteException var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label45;
            }

            try {
               var1 = var1.zzd();
            } catch (RemoteException var4) {
               var10000 = var4;
               boolean var10 = false;
               break label45;
            }

            if (var1 == null) {
               return false;
            }

            try {
               byte[] var9 = ObjectWrapper.unwrap(var1);
               return Arrays.equals(this.zzf(), var9);
            } catch (RemoteException var3) {
               var10000 = var3;
               boolean var11 = false;
            }
         }

         RemoteException var8 = var10000;
         Log.e("GoogleCertificates", "Failed to get Google certificates from remote", var8);
      }

      return false;
   }

   @Override
   public final int hashCode() {
      return this.zza;
   }

   @Override
   public final int zzc() {
      return this.zza;
   }

   @Override
   public final IObjectWrapper zzd() {
      return ObjectWrapper.wrap(this.zzf());
   }

   abstract byte[] zzf();
}
