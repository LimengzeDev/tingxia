package com.google.android.gms.internal.common;

public final class zzah {
   static Object[] zza(Object[] var0, int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         if (var0[var2] == null) {
            StringBuilder var3 = new StringBuilder(20);
            var3.append("at index ");
            var3.append(var2);
            throw new NullPointerException(var3.toString());
         }
      }

      return var0;
   }
}
