package com.google.android.gms.dynamite;

import android.content.Context;

final class zzf implements DynamiteModule.VersionPolicy {
   @Override
   public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context var1, String var2, DynamiteModule.VersionPolicy.IVersions var3) throws DynamiteModule.LoadingException {
      DynamiteModule.VersionPolicy.SelectionResult var5 = new DynamiteModule.VersionPolicy.SelectionResult();
      int var4 = var3.zzb(var1, var2, true);
      var5.remoteVersion = var4;
      if (var4 != 0) {
         var5.selection = 1;
      } else {
         var4 = var3.zza(var1, var2);
         var5.localVersion = var4;
         if (var4 != 0) {
            var5.selection = -1;
         }
      }

      return var5;
   }
}
