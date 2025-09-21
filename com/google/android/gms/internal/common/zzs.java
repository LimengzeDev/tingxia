package com.google.android.gms.internal.common;

public final class zzs {
   public static int zza(int var0, int var1, String var2) {
      if (var0 >= 0 && var0 < var1) {
         return var0;
      } else {
         if (var0 >= 0) {
            if (var1 < 0) {
               StringBuilder var4 = new StringBuilder(26);
               var4.append("negative size: ");
               var4.append(var1);
               throw new IllegalArgumentException(var4.toString());
            }

            var2 = zzy.zza("%s (%s) must be less than size (%s)", "index", var0, var1);
         } else {
            var2 = zzy.zza("%s (%s) must not be negative", "index", var0);
         }

         throw new IndexOutOfBoundsException(var2);
      }
   }

   public static int zzb(int var0, int var1, String var2) {
      if (var0 >= 0 && var0 <= var1) {
         return var0;
      } else {
         throw new IndexOutOfBoundsException(zzd(var0, var1, "index"));
      }
   }

   public static void zzc(int var0, int var1, int var2) {
      if (var0 < 0 || var1 < var0 || var1 > var2) {
         String var3;
         if (var0 < 0 || var0 > var2) {
            var3 = zzd(var0, var2, "start index");
         } else if (var1 >= 0 && var1 <= var2) {
            var3 = zzy.zza("end index (%s) must not be less than start index (%s)", var1, var0);
         } else {
            var3 = zzd(var1, var2, "end index");
         }

         throw new IndexOutOfBoundsException(var3);
      }
   }

   private static String zzd(int var0, int var1, String var2) {
      if (var0 < 0) {
         return zzy.zza("%s (%s) must not be negative", var2, var0);
      } else if (var1 >= 0) {
         return zzy.zza("%s (%s) must not be greater than size (%s)", var2, var0, var1);
      } else {
         StringBuilder var3 = new StringBuilder(26);
         var3.append("negative size: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }
}
