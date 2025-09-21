package okio.internal

import java.util.Arrays
import java.util.Objects
import okio.-Base64
import okio.-Platform
import okio.-Util
import okio.Buffer
import okio.ByteString

internal final val HEX_DIGIT_CHARS: CharArray = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'}

@JvmSynthetic
fun `access$codePointIndexToCharIndex`(var0: ByteArray, var1: Int): Int {
   return codePointIndexToCharIndex(var0, var1);
}

@JvmSynthetic
fun `access$decodeHexDigit`(var0: Char): Int {
   return decodeHexDigit(var0);
}

private fun codePointIndexToCharIndex(s: ByteArray, codePointCount: Int): Int {
   var var8: Int = var0.length;
   var var2: Int = 0;
   var var3: Int = 0;
   var var4: Int = 0;

   label388:
   while (var2 < var8) {
      var var6: Int = var0[var2];
      if (var0[var2] >= 0) {
         var var35: Int = var4 + 1;
         if (var4 == var1) {
            return var3;
         }

         if (var6 != 10 && var6 != 13) {
            var var23: Boolean;
            if ((var6 < 0 || 31 < var6) && (127 > var6 || 159 < var6)) {
               var23 = false;
            } else {
               var23 = true;
            }

            if (var23) {
               return -1;
            }
         }

         if (var6 != 65533) {
            var var24: Byte;
            if (var6 < 65536) {
               var24 = 1;
            } else {
               var24 = 2;
            }

            var6 = var3 + var24;
            var3 = var2 + 1;
            var2 = var35;
            var35 = var3;

            while (true) {
               var2 = var35;
               var3 = var6;
               var4 = var2;
               if (var35 >= var8) {
                  continue label388;
               }

               var2 = var35;
               var3 = var6;
               var4 = var2;
               if (var0[var35] < 0) {
                  continue label388;
               }

               var24 = var0[var35];
               var3 = var2 + 1;
               if (var2 == var1) {
                  return var6;
               }

               if (var24 != 10 && var24 != 13) {
                  var var13: Boolean;
                  if ((var24 < 0 || 31 < var24) && (127 > var24 || 159 < var24)) {
                     var13 = false;
                  } else {
                     var13 = true;
                  }

                  if (var13) {
                     break;
                  }
               }

               if (var24 == '�') {
                  break;
               }

               var var14: Byte;
               if (var24 < 65536) {
                  var14 = 1;
               } else {
                  var14 = 2;
               }

               var6 += var14;
               var35++;
               var2 = var3;
            }

            return -1;
         }

         return -1;
      } else if (var6 shr 5 == -2) {
         var var32: Int = var2 + 1;
         if (var8 <= var2 + 1) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var var41: Int = var0[var2];
         var var45: Byte = var0[var32];
         var var33: Boolean;
         if ((var0[var32] and 192) == 128) {
            var33 = 1;
         } else {
            var33 = 0;
         }

         if (!var33) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var41 = var45 xor 3968 xor var41 shl 6;
         if ((var45 xor 3968 xor var41 shl 6) < 128) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var33 = var4 + 1;
         if (var4 == var1) {
            return var3;
         }

         if (var41 != 10 && var41 != 13) {
            var var21: Boolean;
            if ((var41 < 0 || 31 < var41) && (127 > var41 || 159 < var41)) {
               var21 = false;
            } else {
               var21 = true;
            }

            if (var21) {
               return -1;
            }
         }

         if (var41 == 65533) {
            return -1;
         }

         var var22: Byte;
         if (var41 < 65536) {
            var22 = 1;
         } else {
            var22 = 2;
         }

         var3 += var22;
         var2 += 2;
         var4 = var33;
      } else if (var6 shr 4 == -2) {
         var var47: Int = var2 + 2;
         if (var8 <= var2 + 2) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var var39: Int = var0[var2];
         var var44: Byte = var0[var2 + 1];
         var var29: Boolean;
         if ((var0[var2 + 1] and 192) == 128) {
            var29 = 1;
         } else {
            var29 = 0;
         }

         if (!var29) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var var48: Byte = var0[var47];
         if ((var0[var47] and 192) == 128) {
            var29 = (boolean)1;
         } else {
            var29 = (boolean)0;
         }

         if (!var29) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var39 = var48 xor -123008 xor var44 shl 6 xor var39 shl 12;
         if ((var48 xor -123008 xor var44 shl 6 xor var39 shl 12) < 2048) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         if (55296 <= var39 && 57343 >= var39) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var29 = var4 + 1;
         if (var4 == var1) {
            return var3;
         }

         if (var39 != 10 && var39 != 13) {
            var var19: Boolean;
            if ((var39 < 0 || 31 < var39) && (127 > var39 || 159 < var39)) {
               var19 = false;
            } else {
               var19 = true;
            }

            if (var19) {
               return -1;
            }
         }

         if (var39 == 65533) {
            return -1;
         }

         var var20: Byte;
         if (var39 < 65536) {
            var20 = 1;
         } else {
            var20 = 2;
         }

         var3 += var20;
         var2 += 3;
         var4 = var29;
      } else {
         if (var6 shr 3 != -2) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var var10: Int = var2 + 3;
         if (var8 <= var2 + 3) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var var37: Int = var0[var2];
         var var7: Byte = var0[var2 + 1];
         var var5: Boolean;
         if ((var0[var2 + 1] and 192) == 128) {
            var5 = 1;
         } else {
            var5 = 0;
         }

         if (!var5) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var var9: Byte = var0[var2 + 2];
         if ((var0[var2 + 2] and 192) == 128) {
            var5 = (boolean)1;
         } else {
            var5 = (boolean)0;
         }

         if (!var5) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var var49: Byte = var0[var10];
         if ((var0[var10] and 192) == 128) {
            var5 = (boolean)1;
         } else {
            var5 = (boolean)0;
         }

         if (!var5) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var37 = var49 xor 3678080 xor var9 shl 6 xor var7 shl 12 xor var37 shl 18;
         if ((var49 xor 3678080 xor var9 shl 6 xor var7 shl 12 xor var37 shl 18) > 1114111) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         if (55296 <= var37 && 57343 >= var37) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         if (var37 < 65536) {
            if (var4 == var1) {
               return var3;
            }

            return -1;
         }

         var5 = var4 + 1;
         if (var4 == var1) {
            return var3;
         }

         if (var37 != 10 && var37 != 13) {
            var var17: Boolean;
            if ((var37 < 0 || 31 < var37) && (127 > var37 || 159 < var37)) {
               var17 = false;
            } else {
               var17 = true;
            }

            if (var17) {
               return -1;
            }
         }

         if (var37 == 65533) {
            return -1;
         }

         var var18: Byte;
         if (var37 < 65536) {
            var18 = 1;
         } else {
            var18 = 2;
         }

         var3 += var18;
         var2 += 4;
         var4 = var5;
      }
   }

   return var3;
}

internal inline fun ByteString.commonBase64(): String {
   return -Base64.encodeBase64$default(var0.getData$okio(), null, 1, null);
}

internal inline fun ByteString.commonBase64Url(): String {
   return -Base64.encodeBase64(var0.getData$okio(), -Base64.getBASE64_URL_SAFE());
}

internal inline fun ByteString.commonCompareTo(other: ByteString): Int {
   var var4: Int = var0.size();
   var var5: Int = var1.size();
   var var6: Int = Math.min(var4, var5);
   var var2: Int = 0;

   while (true) {
      var var3: Byte = -1;
      if (var2 >= var6) {
         if (var4 == var5) {
            return 0;
         }

         if (var4 >= var5) {
            var3 = 1;
         }

         return var3;
      }

      var var7: Int = var0.getByte(var2) and 255;
      var var8: Int = var1.getByte(var2) and 255;
      if (var7 != var8) {
         if (var7 >= var8) {
            var3 = 1;
         }

         return var3;
      }

      var2++;
   }
}

internal inline fun String.commonDecodeBase64(): ByteString? {
   var var1: ByteArray = -Base64.decodeBase64ToArray(var0);
   var var2: ByteString;
   if (var1 != null) {
      var2 = new ByteString(var1);
   } else {
      var2 = null;
   }

   return var2;
}

internal inline fun String.commonDecodeHex(): ByteString {
   var var5: Boolean;
   if (var0.length() % 2 == 0) {
      var5 = true;
   } else {
      var5 = false;
   }

   if (!var5) {
      var var8: StringBuilder = new StringBuilder();
      var8.append("Unexpected hex string: ");
      var8.append(var0);
      throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
   } else {
      var var3: Int = var0.length() / 2;
      var var4: ByteArray = new byte[var3];

      for (int var6 = 0; var6 < var3; var6++) {
         var4[var6] = (byte)((access$decodeHexDigit(var0.charAt(var6 * 2)) shl 4) + access$decodeHexDigit(var0.charAt(var6 * 2 + 1)));
      }

      return new ByteString(var4);
   }
}

internal inline fun String.commonEncodeUtf8(): ByteString {
   var var1: ByteString = new ByteString(-Platform.asUtf8ToByteArray(var0));
   var1.setUtf8$okio(var0);
   return var1;
}

internal inline fun ByteString.commonEndsWith(suffix: ByteString): Boolean {
   return var0.rangeEquals(var0.size() - var1.size(), var1, 0, var1.size());
}

internal inline fun ByteString.commonEndsWith(suffix: ByteArray): Boolean {
   return var0.rangeEquals(var0.size() - var1.length, var1, 0, var1.length);
}

internal inline fun ByteString.commonEquals(other: Any?): Boolean {
   var var2: Boolean = true;
   if (var1 != var0) {
      if (var1 is ByteString
         && (var1 as ByteString).size() == var0.getData$okio().length
         && (var1 as ByteString).rangeEquals(0, var0.getData$okio(), 0, var0.getData$okio().length)) {
         return true;
      }

      var2 = false;
   }

   return var2;
}

internal inline fun ByteString.commonGetByte(pos: Int): Byte {
   return var0.getData$okio()[var1];
}

internal inline fun ByteString.commonGetSize(): Int {
   return var0.getData$okio().length;
}

internal inline fun ByteString.commonHashCode(): Int {
   var var1: Int = var0.getHashCode$okio();
   if (var1 != 0) {
      return var1;
   } else {
      var1 = Arrays.hashCode(var0.getData$okio());
      var0.setHashCode$okio(var1);
      return var1;
   }
}

internal inline fun ByteString.commonHex(): String {
   var var6: CharArray = new char[var0.getData$okio().length * 2];
   var var7: ByteArray = var0.getData$okio();
   var var3: Int = var7.length;
   var var1: Int = 0;

   for (int var2 = 0; var1 < var3; var1++) {
      var var4: Byte = var7[var1];
      var var5: Int = var2 + 1;
      var6[var2] = getHEX_DIGIT_CHARS()[var4 shr 4 and 15];
      var2 = var5 + 1;
      var6[var5] = getHEX_DIGIT_CHARS()[var4 and 15];
   }

   return new java.lang.String(var6);
}

internal inline fun ByteString.commonIndexOf(other: ByteArray, fromIndex: Int): Int {
   var var3: Int = var0.getData$okio().length - var1.length;
   var2 = Math.max(var2, 0);
   if (var2 <= var3) {
      while (true) {
         if (-Util.arrayRangeEquals(var0.getData$okio(), var2, var1, 0, var1.length)) {
            return var2;
         }

         if (var2 == var3) {
            break;
         }

         var2++;
      }
   }

   return -1;
}

internal inline fun ByteString.commonInternalArray(): ByteArray {
   return var0.getData$okio();
}

internal inline fun ByteString.commonLastIndexOf(other: ByteString, fromIndex: Int): Int {
   return var0.lastIndexOf(var1.internalArray$okio(), var2);
}

internal inline fun ByteString.commonLastIndexOf(other: ByteArray, fromIndex: Int): Int {
   for (int var3 = Math.min(var2, var0.getData$okio().length - var1.length); var3 >= 0; var3--) {
      if (-Util.arrayRangeEquals(var0.getData$okio(), var3, var1, 0, var1.length)) {
         return var3;
      }
   }

   return -1;
}

internal inline fun commonOf(data: ByteArray): ByteString {
   var0 = Arrays.copyOf(var0, var0.length);
   return new ByteString(var0);
}

internal inline fun ByteString.commonRangeEquals(offset: Int, other: ByteString, otherOffset: Int, byteCount: Int): Boolean {
   return var2.rangeEquals(var3, var0.getData$okio(), var1, var4);
}

internal inline fun ByteString.commonRangeEquals(offset: Int, other: ByteArray, otherOffset: Int, byteCount: Int): Boolean {
   var var5: Boolean;
   if (var1 >= 0
      && var1 <= var0.getData$okio().length - var4
      && var3 >= 0
      && var3 <= var2.length - var4
      && -Util.arrayRangeEquals(var0.getData$okio(), var1, var2, var3, var4)) {
      var5 = true;
   } else {
      var5 = false;
   }

   return var5;
}

internal inline fun ByteString.commonStartsWith(prefix: ByteString): Boolean {
   return var0.rangeEquals(0, var1, 0, var1.size());
}

internal inline fun ByteString.commonStartsWith(prefix: ByteArray): Boolean {
   return var0.rangeEquals(0, var1, 0, var1.length);
}

internal inline fun ByteString.commonSubstring(beginIndex: Int, endIndex: Int): ByteString {
   var var3: Boolean;
   if (var1 >= 0) {
      var3 = true;
   } else {
      var3 = false;
   }

   if (var3) {
      if (var2 <= var0.getData$okio().length) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (var2 - var1 >= 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            return if (var1 == 0 && var2 == var0.getData$okio().length) var0 else new ByteString(ArraysKt.copyOfRange(var0.getData$okio(), var1, var2));
         } else {
            throw (new IllegalArgumentException("endIndex < beginIndex".toString())) as java.lang.Throwable;
         }
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("endIndex > length(");
         var5.append(var0.getData$okio().length);
         var5.append(')');
         throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
      }
   } else {
      throw (new IllegalArgumentException("beginIndex < 0".toString())) as java.lang.Throwable;
   }
}

internal inline fun ByteString.commonToAsciiLowercase(): ByteString {
   for (int var1 = 0; var1 < var0.getData$okio().length; var1++) {
      var var5: Byte = var0.getData$okio()[var1];
      var var3: Byte = (byte)65;
      if (var5 >= (byte)65) {
         var var4: Byte = (byte)90;
         if (var5 <= (byte)90) {
            var var6: ByteArray = var0.getData$okio();
            var var7: ByteArray = Arrays.copyOf(var6, var6.length);
            var var2: Int = var1 + 1;
            var7[var1] = (byte)(var5 + 32);

            for (int var8 = var2; var8 < var7.length; var8++) {
               var var9: Byte = var7[var8];
               if (var7[var8] >= var3 && var7[var8] <= var4) {
                  var7[var8] = (byte)(var9 + 32);
               }
            }

            return new ByteString(var7);
         }
      }
   }

   return var0;
}

internal inline fun ByteString.commonToAsciiUppercase(): ByteString {
   for (int var1 = 0; var1 < var0.getData$okio().length; var1++) {
      var var5: Byte = var0.getData$okio()[var1];
      var var4: Byte = (byte)97;
      if (var5 >= (byte)97) {
         var var3: Byte = (byte)122;
         if (var5 <= (byte)122) {
            var var6: ByteArray = var0.getData$okio();
            var var7: ByteArray = Arrays.copyOf(var6, var6.length);
            var var2: Int = var1 + 1;
            var7[var1] = (byte)(var5 - 32);

            for (int var8 = var2; var8 < var7.length; var8++) {
               var var9: Byte = var7[var8];
               if (var7[var8] >= var4 && var7[var8] <= var3) {
                  var7[var8] = (byte)(var9 - 32);
               }
            }

            return new ByteString(var7);
         }
      }
   }

   return var0;
}

internal inline fun ByteString.commonToByteArray(): ByteArray {
   var var1: ByteArray = var0.getData$okio();
   var var2: ByteArray = Arrays.copyOf(var1, var1.length);
   return var2;
}

internal inline fun ByteArray.commonToByteString(offset: Int, byteCount: Int): ByteString {
   -Util.checkOffsetAndCount((long)var0.length, (long)var1, (long)var2);
   return new ByteString(ArraysKt.copyOfRange(var0, var1, var2 + var1));
}

internal inline fun ByteString.commonToString(): String {
   var var3: ByteString = var0;
   var var8: Boolean;
   if (var0.getData$okio().length == 0) {
      var8 = 1;
   } else {
      var8 = 0;
   }

   if (var8) {
      return "[size=0]";
   } else {
      var8 = access$codePointIndexToCharIndex(var0.getData$okio(), 64);
      if (var8 == -1) {
         var var7: java.lang.String;
         if (var0.getData$okio().length <= 64) {
            var var13: StringBuilder = new StringBuilder();
            var13.append("[hex=");
            var13.append(var0.hex());
            var13.append(']');
            var7 = var13.toString();
         } else {
            var var16: StringBuilder = new StringBuilder();
            var16.append("[size=");
            var16.append(var0.getData$okio().length);
            var16.append(" hex=");
            var var10: Boolean;
            if (64 <= var0.getData$okio().length) {
               var10 = true;
            } else {
               var10 = false;
            }

            if (!var10) {
               var var14: StringBuilder = new StringBuilder();
               var14.append("endIndex > length(");
               var14.append(var0.getData$okio().length);
               var14.append(')');
               throw (new IllegalArgumentException(var14.toString().toString())) as java.lang.Throwable;
            }

            if (64 != var0.getData$okio().length) {
               var3 = new ByteString(ArraysKt.copyOfRange(var0.getData$okio(), 0, 64));
            }

            var16.append(var3.hex());
            var16.append("…]");
            var7 = var16.toString();
         }

         return var7;
      } else {
         var var4: java.lang.String = var0.utf8();
         Objects.requireNonNull(var4, "null cannot be cast to non-null type java.lang.String");
         var var11: java.lang.String = var4.substring(0, var8);
         var var12: java.lang.String = StringsKt.replace$default(
            StringsKt.replace$default(StringsKt.replace$default(var11, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null
         );
         var var5: java.lang.String;
         if (var8 < var4.length()) {
            var var15: StringBuilder = new StringBuilder();
            var15.append("[size=");
            var15.append(var0.getData$okio().length);
            var15.append(" text=");
            var15.append(var12);
            var15.append("…]");
            var5 = var15.toString();
         } else {
            var var6: StringBuilder = new StringBuilder();
            var6.append("[text=");
            var6.append(var12);
            var6.append(']');
            var5 = var6.toString();
         }

         return var5;
      }
   }
}

internal inline fun ByteString.commonUtf8(): String {
   var var2: java.lang.String = var0.getUtf8$okio();
   var var1: java.lang.String = var2;
   if (var2 == null) {
      var1 = -Platform.toUtf8String(var0.internalArray$okio());
      var0.setUtf8$okio(var1);
   }

   return var1;
}

internal fun ByteString.commonWrite(buffer: Buffer, offset: Int, byteCount: Int) {
   var1.write(var0.getData$okio(), var2, var3);
}

private fun decodeHexDigit(c: Char): Int {
   var var3: Int;
   if ('0' <= var0 && '9' >= var0) {
      var3 = var0 - '0';
   } else {
      var var1: Byte = 97;
      if ('a' > var0 || 'f' < var0) {
         var1 = 65;
         if ('A' > var0 || 'F' < var0) {
            var var2: StringBuilder = new StringBuilder();
            var2.append("Unexpected hex digit: ");
            var2.append(var0);
            throw (new IllegalArgumentException(var2.toString())) as java.lang.Throwable;
         }
      }

      var3 = var0 - var1 + 10;
   }

   return var3;
}

