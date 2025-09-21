package com.google.android.gms.internal.common;

final class zzl extends zzk {
   private final char zza;

   zzl(char var1) {
      this.zza = var1;
   }

   @Override
   public final String toString() {
      char var2 = this.zza;
      char[] var3 = new char[]{'\\', 'u', '\u0000', '\u0000', '\u0000', '\u0000'};

      for (int var1 = 0; var1 < 4; var1++) {
         var3[5 - var1] = "0123456789ABCDEF".charAt(var2 & 15);
         var2 >>= 4;
      }

      String var5 = String.copyValueOf(var3);
      StringBuilder var4 = new StringBuilder(String.valueOf(var5).length() + 18);
      var4.append("CharMatcher.is('");
      var4.append(var5);
      var4.append("')");
      return var4.toString();
   }

   @Override
   public final boolean zza(char var1) {
      return var1 == this.zza;
   }
}
