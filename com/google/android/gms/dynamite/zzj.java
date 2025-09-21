package com.google.android.gms.dynamite;

import android.content.Context;

final class zzj implements DynamiteModule.VersionPolicy {
   @Override
   public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context var1, String var2, DynamiteModule.VersionPolicy.IVersions var3) throws DynamiteModule.LoadingException {
      DynamiteModule.VersionPolicy.SelectionResult var7 = new DynamiteModule.VersionPolicy.SelectionResult();
      int var4 = var3.zza(var1, var2);
      var7.localVersion = var4;
      int var5 = 0;
      if (var4 != 0) {
         var4 = var3.zzb(var1, var2, false);
         var7.remoteVersion = var4;
      } else {
         var4 = var3.zzb(var1, var2, true);
         var7.remoteVersion = var4;
      }

      int var6 = var7.localVersion;
      if (var6 == 0) {
         if (var4 == 0) {
            var7.selection = 0;
            return var7;
         }
      } else {
         var5 = var6;
      }

      if (var5 >= var4) {
         var7.selection = -1;
      } else {
         var7.selection = 1;
      }

      return var7;
   }
}
