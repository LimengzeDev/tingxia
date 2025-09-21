package com.google.common.base;

@ElementTypesAreNonnullByDefault
public final class Utf8 {
   private Utf8() {
   }

   public static int encodedLength(CharSequence var0) {
      int var4 = var0.length();
      int var2 = 0;

      while (var2 < var4 && var0.charAt(var2) < 128) {
         var2++;
      }

      int var1 = var4;

      int var3;
      while (true) {
         var3 = var1;
         if (var2 >= var4) {
            break;
         }

         char var8 = var0.charAt(var2);
         if (var8 >= 2048) {
            var3 = var1 + encodedLengthGeneral(var0, var2);
            break;
         }

         var1 += 127 - var8 >>> 31;
         var2++;
      }

      if (var3 >= var4) {
         return var3;
      } else {
         long var5 = (long)var3;
         StringBuilder var7 = new StringBuilder(54);
         var7.append("UTF-8 length does not fit in int: ");
         var7.append(var5 + 4294967296L);
         throw new IllegalArgumentException(var7.toString());
      }
   }

   private static int encodedLengthGeneral(CharSequence var0, int var1) {
      int var5 = var0.length();
      int var2 = 0;

      while (var1 < var5) {
         char var6 = var0.charAt(var1);
         int var3;
         if (var6 < 2048) {
            var2 += 127 - var6 >>> 31;
            var3 = var1;
         } else {
            int var4 = var2 + 2;
            var2 = var4;
            var3 = var1;
            if ('\ud800' <= var6) {
               var2 = var4;
               var3 = var1;
               if (var6 <= '\udfff') {
                  if (Character.codePointAt(var0, var1) == var6) {
                     throw new IllegalArgumentException(unpairedSurrogateMsg(var1));
                  }

                  var3 = var1 + 1;
                  var2 = var4;
               }
            }
         }

         var1 = var3 + 1;
      }

      return var2;
   }

   public static boolean isWellFormed(byte[] var0) {
      return isWellFormed(var0, 0, var0.length);
   }

   public static boolean isWellFormed(byte[] var0, int var1, int var2) {
      var2 += var1;
      Preconditions.checkPositionIndexes(var1, var2, var0.length);

      while (var1 < var2) {
         if (var0[var1] < 0) {
            return isWellFormedSlowPath(var0, var1, var2);
         }

         var1++;
      }

      return true;
   }

   private static boolean isWellFormedSlowPath(byte[] var0, int var1, int var2) {
      while (var1 < var2) {
         int var3 = var1 + 1;
         byte var4 = var0[var1];
         var1 = var3;
         if (var4 < 0) {
            if (var4 < -32) {
               if (var3 == var2) {
                  return false;
               }

               if (var4 >= -62) {
                  var1 = var3 + 1;
                  if (var0[var3] <= -65) {
                     continue;
                  }
               }

               return false;
            } else if (var4 < -16) {
               int var5 = var3 + 1;
               if (var5 >= var2) {
                  return false;
               }

               byte var7 = var0[var3];
               if (var7 <= -65 && (var4 != -32 || var7 >= -96) && (var4 != -19 || -96 > var7)) {
                  var1 = var5 + 1;
                  if (var0[var5] <= -65) {
                     continue;
                  }
               }

               return false;
            } else {
               if (var3 + 2 >= var2) {
                  return false;
               }

               var1 = var3 + 1;
               int var8 = var0[var3];
               if (var8 <= -65 && (var4 << 28) + var8 + 112 >> 30 == 0) {
                  var8 = var1 + 1;
                  if (var0[var1] <= -65) {
                     var1 = var8 + 1;
                     if (var0[var8] <= -65) {
                        continue;
                     }
                  }
               }

               return false;
            }
         }
      }

      return true;
   }

   private static String unpairedSurrogateMsg(int var0) {
      StringBuilder var1 = new StringBuilder(39);
      var1.append("Unpaired surrogate at index ");
      var1.append(var0);
      return var1.toString();
   }
}
