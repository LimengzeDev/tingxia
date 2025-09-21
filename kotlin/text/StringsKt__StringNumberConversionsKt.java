package kotlin.text

import kotlin.jvm.internal.Intrinsics

// $VF: Class flags could not be determined
internal class StringsKt__StringNumberConversionsKt : StringsKt__StringNumberConversionsJVMKt {
   open fun StringsKt__StringNumberConversionsKt() {
   }

   @JvmStatic
   internal fun numberFormatError(input: String): Nothing {
      var var1: StringBuilder = new StringBuilder();
      var1.append("Invalid number format: '");
      var1.append(var0);
      var1.append('\'');
      throw new NumberFormatException(var1.toString());
   }

   @JvmStatic
   public fun String.toByteOrNull(): Byte? {
      return StringsKt.toByteOrNull(var0, 10);
   }

   @JvmStatic
   public fun String.toByteOrNull(radix: Int): Byte? {
      var var2: Int = StringsKt.toIntOrNull(var0, var1);
      if (var2 != null) {
         var1 = var2;
         if (var1 >= -128 && var1 <= 127) {
            return (byte)var1;
         }
      }

      return null;
   }

   @JvmStatic
   public fun String.toIntOrNull(): Int? {
      return StringsKt.toIntOrNull(var0, 10);
   }

   @JvmStatic
   public fun String.toIntOrNull(radix: Int): Int? {
      CharsKt.checkRadix(var1);
      var var8: Int = var0.length();
      if (var8 == 0) {
         return null;
      } else {
         var var6: Int = 0;
         var var5: Int = var0.charAt(0);
         var var2: Int = Intrinsics.compare(var5, 48);
         var var4: Int = -2147483647;
         var var3: Int = 1;
         var var11: Boolean;
         if (var2 < 0) {
            if (var8 == 1) {
               return null;
            }

            if (var5 == 45) {
               var4 = Integer.MIN_VALUE;
               var11 = true;
            } else {
               if (var5 != 43) {
                  return null;
               }

               var11 = false;
            }
         } else {
            var11 = false;
            var3 = 0;
         }

         var var7: Int = -59652323;

         while (true) {
            if (var3 >= var8) {
               var var10: Int;
               if (var11) {
                  var10 = var6;
               } else {
                  var10 = -var6;
               }

               return var10;
            }

            var var9: Int = CharsKt.digitOf(var0.charAt(var3), var1);
            if (var9 < 0) {
               return null;
            }

            var5 = var7;
            if (var6 < var7) {
               if (var7 != -59652323) {
                  break;
               }

               var7 = var4 / var1;
               var5 = var4 / var1;
               if (var6 < var7) {
                  break;
               }
            }

            var6 = var6 * var1;
            if (var6 * var1 < var4 + var9) {
               return null;
            }

            var6 = var6 - var9;
            var3++;
            var7 = var5;
         }

         return null;
      }
   }

   @JvmStatic
   public fun String.toLongOrNull(): Long? {
      return StringsKt.toLongOrNull(var0, 10);
   }

   @JvmStatic
   public fun String.toLongOrNull(radix: Int): Long? {
      CharsKt.checkRadix(var1);
      var var4: Int = var0.length();
      if (var4 == 0) {
         return null;
      } else {
         var var2: Int;
         var var3: Boolean;
         var var7: Long;
         label56: {
            var2 = 0;
            var var5: Char = var0.charAt(0);
            var var6: Int = Intrinsics.compare(var5, 48);
            var7 = -9223372036854775807L;
            var3 = true;
            if (var6 < 0) {
               if (var4 == 1) {
                  return null;
               }

               if (var5 == '-') {
                  var7 = java.lang.Long.MIN_VALUE;
                  var2 = 1;
                  break label56;
               }

               if (var5 != '+') {
                  return null;
               }

               var2 = 1;
            }

            var3 = false;
         }

         var var11: Long = 0L;
         var var13: Long = -256204778801521550L;

         while (true) {
            if (var2 >= var4) {
               var var15: java.lang.Long;
               if (var3) {
                  var15 = var11;
               } else {
                  var15 = -var11;
               }

               return var15;
            }

            var var16: Int = CharsKt.digitOf(var0.charAt(var2), var1);
            if (var16 < 0) {
               return null;
            }

            var var9: Long = var13;
            if (var11 < var13) {
               if (var13 != -256204778801521550L) {
                  break;
               }

               var13 = var7 / (long)var1;
               var9 = var7 / (long)var1;
               if (var11 < var13) {
                  break;
               }
            }

            var13 = var11 * (long)var1;
            var11 = (long)var16;
            if (var13 < var7 + (long)var16) {
               return null;
            }

            var11 = var13 - var11;
            var2++;
            var13 = var9;
         }

         return null;
      }
   }

   @JvmStatic
   public fun String.toShortOrNull(): Short? {
      return StringsKt.toShortOrNull(var0, 10);
   }

   @JvmStatic
   public fun String.toShortOrNull(radix: Int): Short? {
      var var2: Int = StringsKt.toIntOrNull(var0, var1);
      if (var2 != null) {
         var1 = var2;
         if (var1 >= -32768 && var1 <= 32767) {
            return (short)var1;
         }
      }

      return null;
   }
}
