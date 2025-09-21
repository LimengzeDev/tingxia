package com.google.android.gms.internal.common;

import javax.annotation.CheckForNull;

public final class zzr extends zzp {
   public static boolean zza(@CheckForNull Object var0, @CheckForNull Object var1) {
      boolean var2 = false;
      if (var0 != var1) {
         if (var0 == null) {
            return var2;
         }

         if (!var0.equals(var1)) {
            return false;
         }
      }

      return true;
   }
}
