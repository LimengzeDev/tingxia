package kotlin.text

import kotlin.jvm.internal.Intrinsics

public fun ULong.toString(radix: Int): String {
   return UnsignedKt.ulongToString(var0, CharsKt.checkRadix(var2));
}

public fun UByte.toString(radix: Int): String {
   var var2: java.lang.String = Integer.toString(var0 and 255, CharsKt.checkRadix(var1));
   return var2;
}

public fun UInt.toString(radix: Int): String {
   var var2: java.lang.String = java.lang.Long.toString((long)var0 and 4294967295L, CharsKt.checkRadix(var1));
   return var2;
}

public fun UShort.toString(radix: Int): String {
   var var2: java.lang.String = Integer.toString(var0 and '\uffff', CharsKt.checkRadix(var1));
   return var2;
}

public fun String.toUByte(): UByte {
   var var1: UByte = toUByteOrNull(var0);
   if (var1 != null) {
      return var1.unbox-impl();
   } else {
      StringsKt.numberFormatError(var0);
      throw new KotlinNothingValueException();
   }
}

public fun String.toUByte(radix: Int): UByte {
   var var2: UByte = toUByteOrNull(var0, var1);
   if (var2 != null) {
      return var2.unbox-impl();
   } else {
      StringsKt.numberFormatError(var0);
      throw new KotlinNothingValueException();
   }
}

public fun String.toUByteOrNull(): UByte? {
   return toUByteOrNull(var0, 10);
}

public fun String.toUByteOrNull(radix: Int): UByte? {
   var var2: UInt = toUIntOrNull(var0, var1);
   if (var2 != null) {
      var1 = var2.unbox-impl();
      return if (UByte$$ExternalSyntheticBackport0.m(var1, UInt.constructor-impl(255)) > 0) null else UByte.box-impl(UByte.constructor-impl((byte)var1));
   } else {
      return null;
   }
}

public fun String.toUInt(): UInt {
   var var1: UInt = toUIntOrNull(var0);
   if (var1 != null) {
      return var1.unbox-impl();
   } else {
      StringsKt.numberFormatError(var0);
      throw new KotlinNothingValueException();
   }
}

public fun String.toUInt(radix: Int): UInt {
   var var2: UInt = toUIntOrNull(var0, var1);
   if (var2 != null) {
      return var2.unbox-impl();
   } else {
      StringsKt.numberFormatError(var0);
      throw new KotlinNothingValueException();
   }
}

public fun String.toUIntOrNull(): UInt? {
   return toUIntOrNull(var0, 10);
}

public fun String.toUIntOrNull(radix: Int): UInt? {
   CharsKt.checkRadix(var1);
   var var6: Int = var0.length();
   if (var6 == 0) {
      return null;
   } else {
      var var4: Int = 0;
      var var3: Int = var0.charAt(0);
      var var5: Int = Intrinsics.compare(var3, 48);
      var var2: Int = 1;
      if (var5 < 0) {
         if (var6 == 1 || var3 != 43) {
            return null;
         }
      } else {
         var2 = 0;
      }

      var var7: Int = UInt.constructor-impl(var1);
      var5 = 119304647;
      var3 = var2;

      while (true) {
         if (var3 >= var6) {
            return UInt.box-impl(var4);
         }

         var var8: Int = CharsKt.digitOf(var0.charAt(var3), var1);
         if (var8 < 0) {
            return null;
         }

         var2 = var5;
         if (UByte$$ExternalSyntheticBackport0.m(var4, var5) > 0) {
            if (var5 != 119304647) {
               break;
            }

            var5 = UByte$$ExternalSyntheticBackport1.m(-1, var7);
            var2 = var5;
            if (UByte$$ExternalSyntheticBackport0.m(var4, var5) > 0) {
               break;
            }
         }

         var5 = UInt.constructor-impl(var4 * var7);
         var4 = UInt.constructor-impl(UInt.constructor-impl(var8) + var5);
         if (UByte$$ExternalSyntheticBackport0.m(var4, var5) < 0) {
            return null;
         }

         var3++;
         var5 = var2;
      }

      return null;
   }
}

public fun String.toULong(): ULong {
   var var1: ULong = toULongOrNull(var0);
   if (var1 != null) {
      return var1.unbox-impl();
   } else {
      StringsKt.numberFormatError(var0);
      throw new KotlinNothingValueException();
   }
}

public fun String.toULong(radix: Int): ULong {
   var var2: ULong = toULongOrNull(var0, var1);
   if (var2 != null) {
      return var2.unbox-impl();
   } else {
      StringsKt.numberFormatError(var0);
      throw new KotlinNothingValueException();
   }
}

public fun String.toULongOrNull(): ULong? {
   return toULongOrNull(var0, 10);
}

public fun String.toULongOrNull(radix: Int): ULong? {
   CharsKt.checkRadix(var1);
   var var3: Int = var0.length();
   if (var3 == 0) {
      return null;
   } else {
      var var2: Int = 0;
      var var4: Int = var0.charAt(0);
      if (Intrinsics.compare(var4, 48) < 0) {
         if (var3 == 1 || var4 != 43) {
            return null;
         }

         var2 = 1;
      }

      var var11: Long = ULong.constructor-impl((long)var1);
      var var9: Long = 0L;
      var var7: Long = 512409557603043100L;

      while (true) {
         if (var2 >= var3) {
            return ULong.box-impl(var9);
         }

         var4 = CharsKt.digitOf(var0.charAt(var2), var1);
         if (var4 < 0) {
            return null;
         }

         var var5: Long = var7;
         if (UByte$$ExternalSyntheticBackport3.m(var9, var7) > 0) {
            if (var7 != 512409557603043100L) {
               break;
            }

            var7 = UByte$$ExternalSyntheticBackport5.m(-1L, var11);
            var5 = var7;
            if (UByte$$ExternalSyntheticBackport3.m(var9, var7) > 0) {
               break;
            }
         }

         var7 = ULong.constructor-impl(var9 * var11);
         var9 = ULong.constructor-impl(ULong.constructor-impl((long)UInt.constructor-impl(var4) and 4294967295L) + var7);
         if (UByte$$ExternalSyntheticBackport3.m(var9, var7) < 0) {
            return null;
         }

         var2++;
         var7 = var5;
      }

      return null;
   }
}

public fun String.toUShort(): UShort {
   var var1: UShort = toUShortOrNull(var0);
   if (var1 != null) {
      return var1.unbox-impl();
   } else {
      StringsKt.numberFormatError(var0);
      throw new KotlinNothingValueException();
   }
}

public fun String.toUShort(radix: Int): UShort {
   var var2: UShort = toUShortOrNull(var0, var1);
   if (var2 != null) {
      return var2.unbox-impl();
   } else {
      StringsKt.numberFormatError(var0);
      throw new KotlinNothingValueException();
   }
}

public fun String.toUShortOrNull(): UShort? {
   return toUShortOrNull(var0, 10);
}

public fun String.toUShortOrNull(radix: Int): UShort? {
   var var2: UInt = toUIntOrNull(var0, var1);
   if (var2 != null) {
      var1 = var2.unbox-impl();
      return if (UByte$$ExternalSyntheticBackport0.m(var1, UInt.constructor-impl(65535)) > 0) null else UShort.box-impl(UShort.constructor-impl((short)var1));
   } else {
      return null;
   }
}

