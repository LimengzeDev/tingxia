package kotlin

import kotlin.jvm.internal.Intrinsics

internal fun doubleToUInt(v: Double): UInt {
   var var3: Boolean = java.lang.Double.isNaN(var0);
   var var2: Int = -1;
   if (var3 || var0 <= uintToDouble(0)) {
      var2 = 0;
   } else if (!(var0 >= uintToDouble(-1))) {
      if (var0 <= 2.147483647E9) {
         var2 = UInt.constructor-impl((int)var0);
      } else {
         var2 = UInt.constructor-impl(UInt.constructor-impl((int)(var0 - (double)Integer.MAX_VALUE)) + UInt.constructor-impl(Integer.MAX_VALUE));
      }
   }

   return var2;
}

internal fun doubleToULong(v: Double): ULong {
   var var4: Boolean = java.lang.Double.isNaN(var0);
   var var2: Long = -1L;
   if (var4 || var0 <= ulongToDouble(0L)) {
      var2 = 0L;
   } else if (!(var0 >= ulongToDouble(-1L))) {
      if (var0 < 9.223372E18F) {
         var2 = ULong.constructor-impl((long)var0);
      } else {
         var2 = ULong.constructor-impl(ULong.constructor-impl((long)(var0 - 9.223372E18F)) - java.lang.Long.MIN_VALUE);
      }
   }

   return var2;
}

internal fun uintCompare(v1: Int, v2: Int): Int {
   return Intrinsics.compare(var0 xor Integer.MIN_VALUE, var1 xor Integer.MIN_VALUE);
}

internal fun uintDivide(v1: UInt, v2: UInt): UInt {
   return UInt.constructor-impl((int)(((long)var0 and 4294967295L) / ((long)var1 and 4294967295L)));
}

internal fun uintRemainder(v1: UInt, v2: UInt): UInt {
   return UInt.constructor-impl((int)(((long)var0 and 4294967295L) % ((long)var1 and 4294967295L)));
}

internal fun uintToDouble(v: Int): Double {
   return (double)(Integer.MAX_VALUE and var0) + (double)((var0 ushr 31) shl 30) * (double)2;
}

internal fun ulongCompare(v1: Long, v2: Long): Int {
   return Intrinsics.compare(var0 xor java.lang.Long.MIN_VALUE, var2 xor java.lang.Long.MIN_VALUE);
}

internal fun ulongDivide(v1: ULong, v2: ULong): ULong {
   if (var2 < 0L) {
      if (UByte$$ExternalSyntheticBackport3.m(var0, var2) < 0) {
         var0 = ULong.constructor-impl(0L);
      } else {
         var0 = ULong.constructor-impl(1L);
      }

      return var0;
   } else if (var0 >= 0L) {
      return ULong.constructor-impl(var0 / var2);
   } else {
      var var4: Byte = 1;
      var var5: Long = (var0 ushr 1) / var2 shl 1;
      if (UByte$$ExternalSyntheticBackport3.m(ULong.constructor-impl(var0 - ((var0 ushr 1) / var2 shl 1) * var2), ULong.constructor-impl(var2)) < 0) {
         var4 = 0;
      }

      return ULong.constructor-impl(var5 + (long)var4);
   }
}

internal fun ulongRemainder(v1: ULong, v2: ULong): ULong {
   if (var2 < 0L) {
      if (UByte$$ExternalSyntheticBackport3.m(var0, var2) >= 0) {
         var0 = ULong.constructor-impl(var0 - var2);
      }

      return var0;
   } else if (var0 >= 0L) {
      return ULong.constructor-impl(var0 % var2);
   } else {
      var0 = var0 - ((var0 ushr 1) / var2 shl 1) * var2;
      if (UByte$$ExternalSyntheticBackport3.m(ULong.constructor-impl(var0 - ((var0 ushr 1) / var2 shl 1) * var2), ULong.constructor-impl(var2)) < 0) {
         var2 = 0L;
      }

      return ULong.constructor-impl(var0 - var2);
   }
}

internal fun ulongToDouble(v: Long): Double {
   return (double)(var0 ushr 11) * (double)2048 + (double)(var0 and 2047L);
}

internal fun ulongToString(v: Long): String {
   return ulongToString(var0, 10);
}

internal fun ulongToString(v: Long, base: Int): String {
   if (var0 >= 0L) {
      var var14: java.lang.String = java.lang.Long.toString(var0, CharsKt.checkRadix(var2));
      return var14;
   } else {
      var var9: Long = (long)var2;
      var var5: Long = (var0 ushr 1) / (long)var2 shl 1;
      var var7: Long = var0 - ((var0 ushr 1) / (long)var2 shl 1) * (long)var2;
      var var3: Long = (var0 ushr 1) / (long)var2 shl 1;
      var0 = var7;
      if (var7 >= var9) {
         var0 = var7 - var9;
         var3 = var5 + 1L;
      }

      var var11: StringBuilder = new StringBuilder();
      var var12: java.lang.String = java.lang.Long.toString(var3, CharsKt.checkRadix(var2));
      var11.append(var12);
      var12 = java.lang.Long.toString(var0, CharsKt.checkRadix(var2));
      var11.append(var12);
      return var11.toString();
   }
}

