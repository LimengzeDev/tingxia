package com.google.android.gms.common.internal;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public final class Objects {
   private Objects() {
      throw new AssertionError("Uninstantiable");
   }

   public static boolean checkBundlesEquality(Bundle var0, Bundle var1) {
      if (var0 != null && var1 != null) {
         if (var0.size() != var1.size()) {
            return false;
         } else {
            Set var2 = var0.keySet();
            if (!var2.containsAll(var1.keySet())) {
               return false;
            } else {
               for (String var4 : var2) {
                  if (!equal(var0.get(var4), var1.get(var4))) {
                     return false;
                  }
               }

               return true;
            }
         }
      } else {
         return var0 == var1;
      }
   }

   public static boolean equal(Object var0, Object var1) {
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

   public static int hashCode(Object... var0) {
      return Arrays.hashCode(var0);
   }

   public static Objects.ToStringHelper toStringHelper(Object var0) {
      return new Objects.ToStringHelper(var0, null);
   }

   public static final class ToStringHelper {
      private final List<String> zza;
      private final Object zzb;

      public Objects.ToStringHelper add(String var1, Object var2) {
         List var4 = this.zza;
         Preconditions.checkNotNull(var1);
         String var5 = String.valueOf(var2);
         int var3 = String.valueOf(var5).length();
         var2 = new StringBuilder(var1.length() + 1 + var3);
         var2.append(var1);
         var2.append("=");
         var2.append(var5);
         var4.add(var2.toString());
         return this;
      }

      @Override
      public String toString() {
         StringBuilder var3 = new StringBuilder(100);
         var3.append(this.zzb.getClass().getSimpleName());
         var3.append('{');
         int var2 = this.zza.size();

         for (int var1 = 0; var1 < var2; var1++) {
            var3.append(this.zza.get(var1));
            if (var1 < var2 - 1) {
               var3.append(", ");
            }
         }

         var3.append('}');
         return var3.toString();
      }
   }
}
