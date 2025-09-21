package okio

import okio.internal.ByteStringKt

internal inline infix fun Byte.and(other: Int): Int {
   return var0 and var1;
}

internal inline infix fun Byte.and(other: Long): Long {
   return (long)var0 and var1;
}

internal inline infix fun Int.and(other: Long): Long {
   return (long)var0 and var1;
}

internal fun arrayRangeEquals(a: ByteArray, aOffset: Int, b: ByteArray, bOffset: Int, byteCount: Int): Boolean {
   for (int var5 = 0; var5 < var4; var5++) {
      if (var0[var5 + var1] != var2[var5 + var3]) {
         return false;
      }
   }

   return true;
}

internal fun checkOffsetAndCount(size: Long, offset: Long, byteCount: Long) {
   if ((var2 or var4) < 0L || var2 > var0 || var0 - var2 < var4) {
      var var6: StringBuilder = new StringBuilder();
      var6.append("size=");
      var6.append(var0);
      var6.append(" offset=");
      var6.append(var2);
      var6.append(" byteCount=");
      var6.append(var4);
      throw (new ArrayIndexOutOfBoundsException(var6.toString())) as java.lang.Throwable;
   }
}

internal inline fun minOf(a: Int, b: Long): Long {
   return Math.min((long)var0, var1);
}

internal inline fun minOf(a: Long, b: Int): Long {
   return Math.min(var0, (long)var2);
}

internal fun Int.reverseBytes(): Int {
   return (var0 and 255) shl 24 or (-16777216 and var0) ushr 24 or (16711680 and var0) ushr 8 or (65280 and var0) shl 8;
}

internal fun Long.reverseBytes(): Long {
   return (var0 and 255L) shl 56 or (-72057594037927936L and var0) ushr 56 or (71776119061217280L and var0) ushr 40 or (280375465082880L and var0) ushr 24 or (
      1095216660480L and var0
   ) ushr 8 or (4278190080L and var0) shl 8 or (16711680L and var0) shl 24 or (65280L and var0) shl 40;
}

internal fun Short.reverseBytes(): Short {
   return (short)((var0 and '\uffff' and 255) shl 8 or ('\uff00' and var0 and '\uffff') ushr 8);
}

internal inline infix fun Byte.shl(other: Int): Int {
   return var0 shl var1;
}

internal inline infix fun Byte.shr(other: Int): Int {
   return var0 shr var1;
}

internal fun Byte.toHexString(): String {
   return new java.lang.String(new char[]{ByteStringKt.getHEX_DIGIT_CHARS()[var0 shr 4 and 15], ByteStringKt.getHEX_DIGIT_CHARS()[var0 and 15]});
}

internal fun Int.toHexString(): String {
   if (var0 == 0) {
      return "0";
   } else {
      var var3: CharArray = new char[]{
         ByteStringKt.getHEX_DIGIT_CHARS()[var0 shr 28 and 15],
         ByteStringKt.getHEX_DIGIT_CHARS()[var0 shr 24 and 15],
         ByteStringKt.getHEX_DIGIT_CHARS()[var0 shr 20 and 15],
         ByteStringKt.getHEX_DIGIT_CHARS()[var0 shr 16 and 15],
         ByteStringKt.getHEX_DIGIT_CHARS()[var0 shr 12 and 15],
         ByteStringKt.getHEX_DIGIT_CHARS()[var0 shr 8 and 15],
         ByteStringKt.getHEX_DIGIT_CHARS()[var0 shr 4 and 15],
         ByteStringKt.getHEX_DIGIT_CHARS()[var0 and 15]
      };
      var0 = 0;

      while (var0 < 8 && var3[var0] == '0') {
         var0++;
      }

      return new java.lang.String(var3, var0, 8 - var0);
   }
}

internal fun Long.toHexString(): String {
   if (var0 == 0L) {
      return "0";
   } else {
      var var4: CharArray = new char[16];
      var var2: Char = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 60 and 15L)];
      var var3: Int = 0;
      var4[0] = var2;
      var4[1] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 56 and 15L)];
      var4[2] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 52 and 15L)];
      var4[3] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 48 and 15L)];
      var4[4] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 44 and 15L)];
      var4[5] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 40 and 15L)];
      var4[6] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 36 and 15L)];
      var4[7] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 32 and 15L)];
      var4[8] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 28 and 15L)];
      var4[9] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 24 and 15L)];
      var4[10] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 20 and 15L)];
      var4[11] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 16 and 15L)];
      var4[12] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 12 and 15L)];
      var4[13] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 8 and 15L)];
      var4[14] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 shr 4 and 15L)];
      var4[15] = ByteStringKt.getHEX_DIGIT_CHARS()[(int)(var0 and 15L)];

      while (var3 < 16 && var4[var3] == '0') {
         var3++;
      }

      return new java.lang.String(var4, var3, 16 - var3);
   }
}

