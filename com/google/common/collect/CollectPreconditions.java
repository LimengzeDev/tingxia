package com.google.common.collect;

import com.google.common.base.Preconditions;

@ElementTypesAreNonnullByDefault
final class CollectPreconditions {
   static void checkEntryNotNull(Object var0, Object var1) {
      if (var0 != null) {
         if (var1 == null) {
            var1 = String.valueOf(var0);
            var0 = new StringBuilder(String.valueOf(var1).length() + 26);
            var0.append("null value in entry: ");
            var0.append(var1);
            var0.append("=null");
            throw new NullPointerException(var0.toString());
         }
      } else {
         var1 = String.valueOf(var1);
         var0 = new StringBuilder(String.valueOf(var1).length() + 24);
         var0.append("null key in entry: null=");
         var0.append(var1);
         throw new NullPointerException(var0.toString());
      }
   }

   static int checkNonnegative(int var0, String var1) {
      if (var0 >= 0) {
         return var0;
      } else {
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 40);
         var2.append(var1);
         var2.append(" cannot be negative but was: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   static long checkNonnegative(long var0, String var2) {
      if (var0 >= 0L) {
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 49);
         var3.append(var2);
         var3.append(" cannot be negative but was: ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   static void checkPositive(int var0, String var1) {
      if (var0 <= 0) {
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 38);
         var2.append(var1);
         var2.append(" must be positive but was: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   static void checkRemove(boolean var0) {
      Preconditions.checkState(var0, "no calls to next() since the last call to remove()");
   }
}
