package kotlin.io.encoding

import java.nio.charset.Charset

open class Base64 private constructor(isUrlSafe: Boolean, isMimeScheme: Boolean) {
   @JvmStatic
   public Base64.Default Default = new Base64.Default(null);
   @JvmStatic
   private Base64 Mime = new Base64(false, true);
   @JvmStatic
   private Base64 UrlSafe = new Base64(true, false);
   @JvmStatic
   private int bitsPerByte = 8;
   @JvmStatic
   private int bitsPerSymbol = 6;
   @JvmStatic
   public int bytesPerGroup = 3;
   @JvmStatic
   private int mimeGroupsPerLine = 19;
   @JvmStatic
   public int mimeLineLength = 76;
   @JvmStatic
   private byte[] mimeLineSeparatorSymbols = new byte[]{13, 10};
   @JvmStatic
   public byte padSymbol = 61;
   @JvmStatic
   public int symbolsPerGroup = 4;

   internal final val isMimeScheme: Boolean
   internal final val isUrlSafe: Boolean

   init {
      this.isUrlSafe = var1;
      this.isMimeScheme = var2;
      var var3: Boolean;
      if (var1 && var2) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (!var3) {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   private fun checkDestinationBounds(destinationSize: Int, destinationOffset: Int, capacityNeeded: Int) {
      if (var2 >= 0 && var2 <= var1) {
         if (var2 + var3 < 0 || var2 + var3 > var1) {
            var var6: StringBuilder = new StringBuilder();
            var6.append("The destination array does not have enough capacity, destination offset: ");
            var6.append(var2);
            var6.append(", destination size: ");
            var6.append(var1);
            var6.append(", capacity needed: ");
            var6.append(var3);
            throw new IndexOutOfBoundsException(var6.toString());
         }
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("destination offset: ");
         var5.append(var2);
         var5.append(", destination size: ");
         var5.append(var1);
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   private fun decodeImpl(source: ByteArray, destination: ByteArray, destinationOffset: Int, startIndex: Int, endIndex: Int): Int {
      var var13: IntArray;
      if (this.isUrlSafe) {
         var13 = Base64Kt.access$getBase64UrlDecodeMap$p();
      } else {
         var13 = Base64Kt.access$getBase64DecodeMap$p();
      }

      var var9: Int = var3;
      var var8: Int = 0;
      var var7: Int = -8;

      var var6: Int;
      while (true) {
         var6 = var4;
         if (var4 >= var5) {
            break;
         }

         label47: {
            var6 = var4;
            if (var7 == -8) {
               var6 = var4;
               if (var4 + 3 < var5) {
                  var var10: Int = var4 + 1;
                  var6 = var13[var1[var4] and 255];
                  var4 = var10 + 1;
                  var10 = var13[var1[var10] and 255];
                  var var11: Int = var4 + 1;
                  var var12: Int = var13[var1[var4] and 255];
                  var4 = var11 + 1;
                  var6 = var6 shl 18 or var10 shl 12 or var12 shl 6 or var13[var1[var11] and 255];
                  if ((var6 shl 18 or var10 shl 12 or var12 shl 6 or var13[var1[var11] and 255]) >= 0) {
                     var10 = var9 + 1;
                     var2[var9] = (byte)(var6 shr 16);
                     var9 = var10 + 1;
                     var2[var10] = (byte)(var6 shr 8);
                     var2[var9] = (byte)var6;
                     var6 = var9 + 1;
                     break label47;
                  }

                  var6 = var4 - 4;
               }
            }

            var var28: Int = var1[var6] and 255;
            var4 = var13[var1[var6] and 255];
            if (var13[var1[var6] and 255] < 0) {
               if (var4 == -2) {
                  var6 = this.handlePaddingSymbol(var1, var6, var5, var7);
                  break;
               }

               if (!this.isMimeScheme) {
                  var var14: StringBuilder = new StringBuilder();
                  var14.append("Invalid symbol '");
                  var14.append((char)var28);
                  var14.append("'(");
                  var var16: java.lang.String = Integer.toString(var28, CharsKt.checkRadix(8));
                  var14.append(var16);
                  var14.append(") at index ");
                  var14.append(var6);
                  throw new IllegalArgumentException(var14.toString());
               }

               var4 = var6 + 1;
               var6 = var9;
            } else {
               var28 = var6 + 1;
               var var32: Int = var8 shl 6 or var4;
               var var31: Int = var7 + 6;
               var4 = var28;
               var8 = var32;
               var7 = var31;
               var6 = var9;
               if (var31 >= 0) {
                  var2[var9] = (byte)(var32 ushr var31);
                  var8 = var32 and (1 shl var31) - 1;
                  var7 = var31 - 8;
                  var6 = var9 + 1;
                  var4 = var28;
               }
            }
         }

         var9 = var6;
      }

      if (var7 != -2) {
         var4 = this.skipIllegalSymbolsIfMime(var1, var6, var5);
         if (var4 >= var5) {
            return var9 - var3;
         } else {
            var3 = var1[var4] and 255;
            var var15: StringBuilder = new StringBuilder();
            var15.append("Symbol '");
            var15.append((char)var3);
            var15.append("'(");
            var var17: java.lang.String = Integer.toString(var3, CharsKt.checkRadix(8));
            var15.append(var17);
            var15.append(") at index ");
            var15.append(var4 - 1);
            var15.append(" is prohibited after the pad character");
            throw new IllegalArgumentException(var15.toString());
         }
      } else {
         throw new IllegalArgumentException("The last unit of input does not have enough bits");
      }
   }

   private fun decodeSize(source: ByteArray, startIndex: Int, endIndex: Int): Int {
      var var4: Int = var3 - var2;
      if (var3 - var2 == 0) {
         return 0;
      } else if (var4 == 1) {
         var var7: StringBuilder = new StringBuilder();
         var7.append("Input should have at list 2 symbols for Base64 decoding, startIndex: ");
         var7.append(var2);
         var7.append(", endIndex: ");
         var7.append(var3);
         throw new IllegalArgumentException(var7.toString());
      } else {
         if (this.isMimeScheme) {
            var var5: Int = var2;

            while (true) {
               var2 = var4;
               if (var5 >= var3) {
                  break;
               }

               var var6: Int = Base64Kt.access$getBase64DecodeMap$p()[var1[var5] and 255];
               var2 = var4;
               if (var6 < 0) {
                  if (var6 == -2) {
                     var2 = var4 - (var3 - var5);
                     break;
                  }

                  var2 = var4 - 1;
               }

               var5++;
               var4 = var2;
            }
         } else {
            var2 = var4;
            if (var1[var3 - 1] == 61) {
               var2 = --var4;
               if (var1[var3 - 2] == 61) {
                  var2 = var4 - 1;
               }
            }
         }

         return (int)((long)var2 * (long)6 / (long)8);
      }
   }

   private fun encodeSize(sourceSize: Int): Int {
      var var2: Int = (var1 + 3 - 1) / 3;
      if (this.isMimeScheme) {
         var1 = (var2 - 1) / 19;
      } else {
         var1 = 0;
      }

      var1 = var2 * 4 + var1 * 2;
      if (var2 * 4 + var1 * 2 >= 0) {
         return var1;
      } else {
         throw new IllegalArgumentException("Input is too big");
      }
   }

   private fun handlePaddingSymbol(source: ByteArray, padIndex: Int, endIndex: Int, byteStart: Int): Int {
      if (var4 == -8) {
         var var7: StringBuilder = new StringBuilder();
         var7.append("Redundant pad character at index ");
         var7.append(var2);
         throw new IllegalArgumentException(var7.toString());
      } else {
         var var5: Int = var2;
         if (var4 != -6) {
            if (var4 != -4) {
               if (var4 != -2) {
                  throw new IllegalStateException("Unreachable".toString());
               }

               var5 = var2;
            } else {
               var5 = this.skipIllegalSymbolsIfMime(var1, var2 + 1, var3);
               if (var5 == var3 || var1[var5] != 61) {
                  var var6: StringBuilder = new StringBuilder();
                  var6.append("Missing one pad character at index ");
                  var6.append(var5);
                  throw new IllegalArgumentException(var6.toString());
               }
            }
         }

         return var5 + 1;
      }
   }

   private fun skipIllegalSymbolsIfMime(source: ByteArray, startIndex: Int, endIndex: Int): Int {
      var var4: Int = var2;
      if (!this.isMimeScheme) {
         return var2;
      } else {
         while (var4 < var3) {
            if (Base64Kt.access$getBase64DecodeMap$p()[var1[var4] and 255] != -1) {
               return var4;
            }

            var4++;
         }

         return var4;
      }
   }

   internal fun bytesToStringImpl(source: ByteArray): String {
      var var4: StringBuilder = new StringBuilder(var1.length);
      var var3: Int = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var4.append((char)var1[var2]);
      }

      var var5: java.lang.String = var4.toString();
      return var5;
   }

   internal fun charsToBytesImpl(source: CharSequence, startIndex: Int, endIndex: Int): ByteArray {
      this.checkSourceBounds$kotlin_stdlib(var1.length(), var2, var3);
      var var6: ByteArray = new byte[var3 - var2];
      var var4: Int = var2;

      for (int var7 = 0; var4 < var3; var4++) {
         var var8: Char = var1.charAt(var4);
         if (var8 <= 255) {
            var6[var7] = (byte)var8;
            var7++;
         } else {
            var6[var7] = 63;
            var7++;
         }
      }

      return var6;
   }

   internal fun checkSourceBounds(sourceSize: Int, startIndex: Int, endIndex: Int) {
      AbstractList.Companion.checkBoundsIndexes$kotlin_stdlib(var2, var3, var1);
   }

   public fun decode(source: CharSequence, startIndex: Int, endIndex: Int): ByteArray {
      var var6: ByteArray;
      if (var1 is java.lang.String) {
         this.checkSourceBounds$kotlin_stdlib(var1.length(), var2, var3);
         var var4: java.lang.String = (var1 as java.lang.String).substring(var2, var3);
         var var5: Charset = Charsets.ISO_8859_1;
         var6 = var4.getBytes(var5);
      } else {
         var6 = this.charsToBytesImpl$kotlin_stdlib(var1, var2, var3);
      }

      return decode$default(this, var6, 0, 0, 6, null);
   }

   public fun decode(source: ByteArray, startIndex: Int, endIndex: Int): ByteArray {
      this.checkSourceBounds$kotlin_stdlib(var1.length, var2, var3);
      var var4: Int = this.decodeSize(var1, var2, var3);
      var var5: ByteArray = new byte[var4];
      var var6: Boolean;
      if (this.decodeImpl(var1, var5, 0, var2, var3) == var4) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         return var5;
      } else {
         throw new IllegalStateException("Check failed.".toString());
      }
   }

   public fun decodeIntoByteArray(source: CharSequence, destination: ByteArray, destinationOffset: Int, startIndex: Int, endIndex: Int): Int {
      var var8: ByteArray;
      if (var1 is java.lang.String) {
         this.checkSourceBounds$kotlin_stdlib(var1.length(), var4, var5);
         var var6: java.lang.String = (var1 as java.lang.String).substring(var4, var5);
         var var7: Charset = Charsets.ISO_8859_1;
         var8 = var6.getBytes(var7);
      } else {
         var8 = this.charsToBytesImpl$kotlin_stdlib(var1, var4, var5);
      }

      return decodeIntoByteArray$default(this, var8, var2, var3, 0, 0, 24, null);
   }

   public fun decodeIntoByteArray(source: ByteArray, destination: ByteArray, destinationOffset: Int, startIndex: Int, endIndex: Int): Int {
      this.checkSourceBounds$kotlin_stdlib(var1.length, var4, var5);
      this.checkDestinationBounds(var2.length, var3, this.decodeSize(var1, var4, var5));
      return this.decodeImpl(var1, var2, var3, var4, var5);
   }

   public fun encode(source: ByteArray, startIndex: Int, endIndex: Int): String {
      return new java.lang.String(this.encodeToByteArrayImpl$kotlin_stdlib(var1, var2, var3), Charsets.ISO_8859_1);
   }

   public fun encodeIntoByteArray(source: ByteArray, destination: ByteArray, destinationOffset: Int, startIndex: Int, endIndex: Int): Int {
      return this.encodeIntoByteArrayImpl$kotlin_stdlib(var1, var2, var3, var4, var5);
   }

   internal fun encodeIntoByteArrayImpl(source: ByteArray, destination: ByteArray, destinationOffset: Int, startIndex: Int, endIndex: Int): Int {
      this.checkSourceBounds$kotlin_stdlib(var1.length, var4, var5);
      this.checkDestinationBounds(var2.length, var3, this.encodeSize(var5 - var4));
      var var12: ByteArray;
      if (this.isUrlSafe) {
         var12 = Base64Kt.access$getBase64UrlEncodeMap$p();
      } else {
         var12 = Base64Kt.access$getBase64EncodeMap$p();
      }

      var var7: Int;
      if (this.isMimeScheme) {
         var7 = 19;
      } else {
         var7 = Integer.MAX_VALUE;
      }

      var var6: Int = var4;
      var4 = var3;

      while (true) {
         if (var6 + 2 >= var5) {
            var7 = var5 - var6;
            if (var5 - var6 != 1) {
               if (var7 == 2) {
                  var7 = var6 + 1;
                  var6 = (var1[var6 + 1] and 255) shl 2 or (var1[var6] and 255) shl 10;
                  var var32: Int = var4 + 1;
                  var2[var4] = var12[var6 ushr 12];
                  var4 = var32 + 1;
                  var2[var32] = var12[var6 ushr 6 and 63];
                  var32 = var4 + 1;
                  var2[var4] = var12[var6 and 63];
                  var4 = var32 + 1;
                  var2[var32] = 61;
                  var6 = var7 + 1;
               }
            } else {
               var7 = (var1[var6] and 255) shl 4;
               var var34: Int = var4 + 1;
               var2[var4] = var12[var7 ushr 6];
               var4 = var34 + 1;
               var2[var34] = var12[var7 and 63];
               var7 = var4 + 1;
               var2[var4] = 61;
               var4 = var7 + 1;
               var2[var7] = 61;
               var6++;
            }

            var var26: Boolean = false;
            if (var6 == var5) {
               var26 = true;
            }

            if (var26) {
               return var4 - var3;
            }

            throw new IllegalStateException("Check failed.".toString());
         }

         var var10: Int = Math.min((var5 - var6) / 3, var7);
         var var9: Int = var6;
         var6 = 0;
         var var28: Int = var4;

         while (var6 < var10) {
            var var11: Int = var9 + 1;
            var var30: Int = var1[var9];
            var4 = var11 + 1;
            var30 = (var30 and 255) shl 16 or (var1[var11] and 255) shl 8 or var1[var11 + 1] and 255;
            var11 = var28 + 1;
            var2[var28] = var12[var30 ushr 18];
            var28 = var11 + 1;
            var2[var11] = var12[var30 ushr 12 and 63];
            var11 = var28 + 1;
            var2[var28] = var12[var30 ushr 6 and 63];
            var28 = var11 + 1;
            var2[var11] = var12[var30 and 63];
            var6++;
            var9 = var4 + 1;
         }

         var4 = var28;
         var6 = var9;
         if (var10 == var7) {
            var4 = var28;
            var6 = var9;
            if (var9 != var5) {
               var6 = var28 + 1;
               var2[var28] = mimeLineSeparatorSymbols[0];
               var4 = var6 + 1;
               var2[var6] = mimeLineSeparatorSymbols[1];
               var6 = var9;
            }
         }
      }
   }

   public fun <A : Appendable> encodeToAppendable(source: ByteArray, destination: A, startIndex: Int, endIndex: Int): A {
      var2.append(new java.lang.String(this.encodeToByteArrayImpl$kotlin_stdlib(var1, var3, var4), Charsets.ISO_8859_1));
      return (A)var2;
   }

   public fun encodeToByteArray(source: ByteArray, startIndex: Int, endIndex: Int): ByteArray {
      return this.encodeToByteArrayImpl$kotlin_stdlib(var1, var2, var3);
   }

   internal fun encodeToByteArrayImpl(source: ByteArray, startIndex: Int, endIndex: Int): ByteArray {
      this.checkSourceBounds$kotlin_stdlib(var1.length, var2, var3);
      var var4: ByteArray = new byte[this.encodeSize(var3 - var2)];
      this.encodeIntoByteArrayImpl$kotlin_stdlib(var1, var4, 0, var2, var3);
      return var4;
   }

   companion object Default private constructor() : Base64(false, false) {
      public final val Mime: Base64
      public final val UrlSafe: Base64
      private const val bitsPerByte: Int
      private const val bitsPerSymbol: Int
      internal const val bytesPerGroup: Int
      private const val mimeGroupsPerLine: Int
      internal const val mimeLineLength: Int
      internal final val mimeLineSeparatorSymbols: ByteArray
      internal const val padSymbol: Byte
      internal const val symbolsPerGroup: Int

   }
}
