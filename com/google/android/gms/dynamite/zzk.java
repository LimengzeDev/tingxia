package com.google.android.gms.dynamite;

import android.content.Context;

final class zzk implements DynamiteModule.VersionPolicy {
   @Override
   public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context var1, String var2, DynamiteModule.VersionPolicy.IVersions var3) throws DynamiteModule.LoadingException {
      DynamiteModule.VersionPolicy.SelectionResult var7 = new DynamiteModule.VersionPolicy.SelectionResult();
      var7.localVersion = var3.zza(var1, var2);
      int var6 = var3.zzb(var1, var2, true);
      var7.remoteVersion = var6;
      int var5 = var7.localVersion;
      int var4 = var5;
      if (var5 == 0) {
         if (var6 == 0) {
            var7.selection = 0;
            return var7;
         }

         var4 = 0;
      }

      if (var6 >= var4) {
         var7.selection = 1;
      } else {
         var7.selection = -1;
      }

      return var7;
   }
}
