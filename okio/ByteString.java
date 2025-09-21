package okio

import java.io.EOFException
import java.io.InputStream
import java.io.ObjectInputStream
import java.io.ObjectOutputStream
import java.io.OutputStream
import java.io.Serializable
import java.lang.reflect.Field
import java.nio.ByteBuffer
import java.nio.charset.Charset
import java.security.InvalidKeyException
import java.security.MessageDigest
import java.util.Arrays
import java.util.Objects
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec
import okio.internal.ByteStringKt

open class ByteString internal constructor(data: ByteArray) : Serializable, java.lang.Comparable<ByteString> {
   @JvmStatic
   public ByteString.Companion Companion = new ByteString.Companion(null);
   @JvmStatic
   public ByteString EMPTY = new ByteString(new byte[0]);
   @JvmStatic
   private long serialVersionUID = 1L;

   internal final val data: ByteArray
   internal final var hashCode: Int
   public final val size: Int
      public final get() {
         return this.getSize$okio();
      }

   internal final var utf8: String?

   init {
      this.data = var1;
   }

   @JvmStatic
   fun decodeBase64(var0: java.lang.String): ByteString {
      return Companion.decodeBase64(var0);
   }

   @JvmStatic
   fun decodeHex(var0: java.lang.String): ByteString {
      return Companion.decodeHex(var0);
   }

   @JvmStatic
   fun encodeString(var0: java.lang.String, var1: Charset): ByteString {
      return Companion.encodeString(var0, var1);
   }

   @JvmStatic
   fun encodeUtf8(var0: java.lang.String): ByteString {
      return Companion.encodeUtf8(var0);
   }

   @JvmStatic
   fun of(var0: ByteBuffer): ByteString {
      return Companion.of(var0);
   }

   @JvmStatic
   fun of(vararg var0: Byte): ByteString {
      return Companion.of(var0);
   }

   @JvmStatic
   fun of(var0: ByteArray, var1: Int, var2: Int): ByteString {
      return Companion.of(var0, var1, var2);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   fun read(var0: InputStream, var1: Int): ByteString {
      return Companion.read(var0, var1);
   }

   @Throws(java/io/IOException::class)
   private fun readObject(`in`: ObjectInputStream) {
      var var3: ByteString = Companion.read(var1, var1.readInt());
      var var4: Field = ByteString.class.getDeclaredField("data");
      var4.setAccessible(true);
      var4.set(this, var3.data);
   }

   @Throws(java/io/IOException::class)
   private fun writeObject(out: ObjectOutputStream) {
      var1.writeInt(this.data.length);
      var1.write(this.data);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = []))
   public fun getByte(index: Int): Byte {
      return this.getByte(var1);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = []))
   public fun size(): Int {
      return this.size();
   }

   public open fun asByteBuffer(): ByteBuffer {
      var var1: ByteBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
      return var1;
   }

   public open fun base64(): String {
      return -Base64.encodeBase64$default(this.getData$okio(), null, 1, null);
   }

   public open fun base64Url(): String {
      return -Base64.encodeBase64(this.getData$okio(), -Base64.getBASE64_URL_SAFE());
   }

   public open operator fun compareTo(other: ByteString): Int {
      var var5: Int = this.size();
      var var6: Int = var1.size();
      var var4: Int = Math.min(var5, var6);
      var var2: Int = 0;

      while (true) {
         if (var2 < var4) {
            var var8: Int = this.getByte(var2) and 255;
            var var7: Int = var1.getByte(var2) and 255;
            if (var8 == var7) {
               var2++;
               continue;
            }

            if (var8 < var7) {
               break;
            }
         } else {
            if (var5 == var6) {
               return 0;
            }

            if (var5 < var6) {
               break;
            }
         }

         return 1;
      }

      return -1;
   }

   internal open fun digest(algorithm: String): ByteString {
      var var2: ByteArray = MessageDigest.getInstance(var1).digest(this.data);
      return new ByteString(var2);
   }

   public fun endsWith(suffix: ByteString): Boolean {
      return this.rangeEquals(this.size() - var1.size(), var1, 0, var1.size());
   }

   public fun endsWith(suffix: ByteArray): Boolean {
      return this.rangeEquals(this.size() - var1.length, var1, 0, var1.length);
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean = true;
      if (var1 != this) {
         if (var1 is ByteString
            && (var1 as ByteString).size() == this.getData$okio().length
            && (var1 as ByteString).rangeEquals(0, this.getData$okio(), 0, this.getData$okio().length)) {
            return true;
         }

         var2 = false;
      }

      return var2;
   }

   public operator fun get(index: Int): Byte {
      return this.internalGet$okio(var1);
   }

   internal open fun getSize(): Int {
      return this.getData$okio().length;
   }

   public override fun hashCode(): Int {
      var var1: Int = this.getHashCode$okio();
      if (var1 == 0) {
         var1 = Arrays.hashCode(this.getData$okio());
         this.setHashCode$okio(var1);
      }

      return var1;
   }

   public open fun hex(): String {
      var var7: CharArray = new char[this.getData$okio().length * 2];
      var var6: ByteArray = this.getData$okio();
      var var3: Int = var6.length;
      var var1: Int = 0;

      for (int var2 = 0; var1 < var3; var1++) {
         var var4: Byte = var6[var1];
         var var5: Int = var2 + 1;
         var7[var2] = ByteStringKt.getHEX_DIGIT_CHARS()[var4 shr 4 and 15];
         var2 = var5 + 1;
         var7[var5] = ByteStringKt.getHEX_DIGIT_CHARS()[var4 and 15];
      }

      return new java.lang.String(var7);
   }

   internal open fun hmac(algorithm: String, key: ByteString): ByteString {
      try {
         var var3: Mac = Mac.getInstance(var1);
         var3.init(new SecretKeySpec(var2.toByteArray(), var1));
         var var6: ByteArray = var3.doFinal(this.data);
         return new ByteString(var6);
      } catch (InvalidKeyException var5) {
         throw (new IllegalArgumentException(var5)) as java.lang.Throwable;
      }
   }

   public open fun hmacSha1(key: ByteString): ByteString {
      return this.hmac$okio("HmacSHA1", var1);
   }

   public open fun hmacSha256(key: ByteString): ByteString {
      return this.hmac$okio("HmacSHA256", var1);
   }

   public open fun hmacSha512(key: ByteString): ByteString {
      return this.hmac$okio("HmacSHA512", var1);
   }

   fun indexOf(var1: ByteString): Int {
      return indexOf$default(this, var1, 0, 2, null);
   }

   public fun indexOf(other: ByteString, fromIndex: Int): Int {
      return this.indexOf(var1.internalArray$okio(), var2);
   }

   fun indexOf(var1: ByteArray): Int {
      return indexOf$default(this, var1, 0, 2, null);
   }

   public open fun indexOf(other: ByteArray, fromIndex: Int): Int {
      var var3: Int = this.getData$okio().length - var1.length;
      var2 = Math.max(var2, 0);
      if (var2 <= var3) {
         while (true) {
            if (-Util.arrayRangeEquals(this.getData$okio(), var2, var1, 0, var1.length)) {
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

   internal open fun internalArray(): ByteArray {
      return this.getData$okio();
   }

   internal open fun internalGet(pos: Int): Byte {
      return this.getData$okio()[var1];
   }

   fun lastIndexOf(var1: ByteString): Int {
      return lastIndexOf$default(this, var1, 0, 2, null);
   }

   public fun lastIndexOf(other: ByteString, fromIndex: Int): Int {
      return this.lastIndexOf(var1.internalArray$okio(), var2);
   }

   fun lastIndexOf(var1: ByteArray): Int {
      return lastIndexOf$default(this, var1, 0, 2, null);
   }

   public open fun lastIndexOf(other: ByteArray, fromIndex: Int): Int {
      var2 = Math.min(var2, this.getData$okio().length - var1.length);

      while (true) {
         if (var2 < 0) {
            var2 = -1;
            break;
         }

         if (-Util.arrayRangeEquals(this.getData$okio(), var2, var1, 0, var1.length)) {
            break;
         }

         var2--;
      }

      return var2;
   }

   public open fun md5(): ByteString {
      return this.digest$okio("MD5");
   }

   public open fun rangeEquals(offset: Int, other: ByteString, otherOffset: Int, byteCount: Int): Boolean {
      return var2.rangeEquals(var3, this.getData$okio(), var1, var4);
   }

   public open fun rangeEquals(offset: Int, other: ByteArray, otherOffset: Int, byteCount: Int): Boolean {
      var var5: Boolean;
      if (var1 >= 0
         && var1 <= this.getData$okio().length - var4
         && var3 >= 0
         && var3 <= var2.length - var4
         && -Util.arrayRangeEquals(this.getData$okio(), var1, var2, var3, var4)) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public open fun sha1(): ByteString {
      return this.digest$okio("SHA-1");
   }

   public open fun sha256(): ByteString {
      return this.digest$okio("SHA-256");
   }

   public open fun sha512(): ByteString {
      return this.digest$okio("SHA-512");
   }

   public fun startsWith(prefix: ByteString): Boolean {
      return this.rangeEquals(0, var1, 0, var1.size());
   }

   public fun startsWith(prefix: ByteArray): Boolean {
      return this.rangeEquals(0, var1, 0, var1.length);
   }

   public open fun string(charset: Charset): String {
      return new java.lang.String(this.data, var1);
   }

   fun substring(): ByteString {
      return substring$default(this, 0, 0, 3, null);
   }

   fun substring(var1: Int): ByteString {
      return substring$default(this, var1, 0, 2, null);
   }

   public open fun substring(beginIndex: Int, endIndex: Int): ByteString {
      var var3: Boolean;
      if (var1 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (var2 <= this.getData$okio().length) {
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

            if (!var3) {
               throw (new IllegalArgumentException("endIndex < beginIndex".toString())) as java.lang.Throwable;
            } else {
               var var8: ByteString;
               if (var1 == 0 && var2 == this.getData$okio().length) {
                  var8 = this;
               } else {
                  var8 = new ByteString(ArraysKt.copyOfRange(this.getData$okio(), var1, var2));
               }

               return var8;
            }
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("endIndex > length(");
            var5.append(this.getData$okio().length);
            var5.append(')');
            throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
         }
      } else {
         throw (new IllegalArgumentException("beginIndex < 0".toString())) as java.lang.Throwable;
      }
   }

   public open fun toAsciiLowercase(): ByteString {
      var var1: Int = 0;

      var var10: ByteString;
      while (true) {
         if (var1 >= this.getData$okio().length) {
            var10 = this;
            break;
         }

         var var5: Byte = this.getData$okio()[var1];
         var var3: Byte = (byte)65;
         if (var5 >= (byte)65) {
            var var4: Byte = (byte)90;
            if (var5 <= (byte)90) {
               var var6: ByteArray = this.getData$okio();
               var var9: ByteArray = Arrays.copyOf(var6, var6.length);
               var var2: Int = var1 + 1;
               var9[var1] = (byte)(var5 + 32);

               for (int var7 = var2; var7 < var9.length; var7++) {
                  var var8: Byte = var9[var7];
                  if (var9[var7] >= var3 && var9[var7] <= var4) {
                     var9[var7] = (byte)(var8 + 32);
                  }
               }

               var10 = new ByteString(var9);
               break;
            }
         }

         var1++;
      }

      return var10;
   }

   public open fun toAsciiUppercase(): ByteString {
      var var1: Int = 0;

      var var10: ByteString;
      while (true) {
         if (var1 >= this.getData$okio().length) {
            var10 = this;
            break;
         }

         var var5: Byte = this.getData$okio()[var1];
         var var3: Byte = (byte)97;
         if (var5 >= (byte)97) {
            var var4: Byte = (byte)122;
            if (var5 <= (byte)122) {
               var var6: ByteArray = this.getData$okio();
               var var9: ByteArray = Arrays.copyOf(var6, var6.length);
               var var2: Int = var1 + 1;
               var9[var1] = (byte)(var5 - 32);

               for (int var7 = var2; var7 < var9.length; var7++) {
                  var var8: Byte = var9[var7];
                  if (var9[var7] >= var3 && var9[var7] <= var4) {
                     var9[var7] = (byte)(var8 - 32);
                  }
               }

               var10 = new ByteString(var9);
               break;
            }
         }

         var1++;
      }

      return var10;
   }

   public open fun toByteArray(): ByteArray {
      var var1: ByteArray = this.getData$okio();
      var1 = Arrays.copyOf(var1, var1.length);
      return var1;
   }

   public override fun toString(): String {
      var var5: Boolean;
      if (this.getData$okio().length == 0) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      var var3: java.lang.String;
      if (var5) {
         var3 = "[size=0]";
      } else {
         var5 = ByteStringKt.access$codePointIndexToCharIndex(this.getData$okio(), 64);
         if (var5 == -1) {
            if (this.getData$okio().length <= 64) {
               var var8: StringBuilder = new StringBuilder();
               var8.append("[hex=");
               var8.append(this.hex());
               var8.append(']');
               var3 = var8.toString();
            } else {
               var var4: StringBuilder = new StringBuilder();
               var4.append("[size=");
               var4.append(this.getData$okio().length);
               var4.append(" hex=");
               var var7: Boolean;
               if (64 <= this.getData$okio().length) {
                  var7 = true;
               } else {
                  var7 = false;
               }

               if (!var7) {
                  var var10: StringBuilder = new StringBuilder();
                  var10.append("endIndex > length(");
                  var10.append(this.getData$okio().length);
                  var10.append(')');
                  throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
               }

               var var9: ByteString;
               if (64 == this.getData$okio().length) {
                  var9 = this;
               } else {
                  var9 = new ByteString(ArraysKt.copyOfRange(this.getData$okio(), 0, 64));
               }

               var4.append(var9.hex());
               var4.append("…]");
               var3 = var4.toString();
            }
         } else {
            var var13: java.lang.String = this.utf8();
            Objects.requireNonNull(var13, "null cannot be cast to non-null type java.lang.String");
            var3 = var13.substring(0, var5);
            var3 = StringsKt.replace$default(
               StringsKt.replace$default(StringsKt.replace$default(var3, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null),
               "\r",
               "\\r",
               false,
               4,
               null
            );
            if (var5 < var13.length()) {
               var var14: StringBuilder = new StringBuilder();
               var14.append("[size=");
               var14.append(this.getData$okio().length);
               var14.append(" text=");
               var14.append(var3);
               var14.append("…]");
               var3 = var14.toString();
            } else {
               var var15: StringBuilder = new StringBuilder();
               var15.append("[text=");
               var15.append(var3);
               var15.append(']');
               var3 = var15.toString();
            }
         }
      }

      return var3;
   }

   public open fun utf8(): String {
      var var2: java.lang.String = this.getUtf8$okio();
      var var1: java.lang.String = var2;
      if (var2 == null) {
         var1 = -Platform.toUtf8String(this.internalArray$okio());
         this.setUtf8$okio(var1);
      }

      return var1;
   }

   @Throws(java/io/IOException::class)
   public open fun write(out: OutputStream) {
      var1.write(this.data);
   }

   internal open fun write(buffer: Buffer, offset: Int, byteCount: Int) {
      ByteStringKt.commonWrite(this, var1, var2, var3);
   }

   companion object Companion private constructor() {
      public final val EMPTY: ByteString
      private const val serialVersionUID: Long


      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.decodeBase64()", imports = ["okio.ByteString.Companion.decodeBase64"]))
      public fun decodeBase64(string: String): ByteString? {
         return this.decodeBase64(var1);
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.decodeHex()", imports = ["okio.ByteString.Companion.decodeHex"]))
      public fun decodeHex(string: String): ByteString {
         return this.decodeHex(var1);
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.encode(charset)", imports = ["okio.ByteString.Companion.encode"]))
      public fun encodeString(string: String, charset: Charset): ByteString {
         return this.encodeString(var1, var2);
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.encodeUtf8()", imports = ["okio.ByteString.Companion.encodeUtf8"]))
      public fun encodeUtf8(string: String): ByteString {
         return this.encodeUtf8(var1);
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "buffer.toByteString()", imports = ["okio.ByteString.Companion.toByteString"]))
      public fun of(buffer: ByteBuffer): ByteString {
         return this.of(var1);
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "array.toByteString(offset, byteCount)", imports = ["okio.ByteString.Companion.toByteString"]))
      public fun of(array: ByteArray, offset: Int, byteCount: Int): ByteString {
         return this.of(var1, var2, var3);
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "inputstream.readByteString(byteCount)", imports = ["okio.ByteString.Companion.readByteString"]))
      public fun read(inputstream: InputStream, byteCount: Int): ByteString {
         return this.read(var1, var2);
      }

      public fun String.decodeBase64(): ByteString? {
         var var2: ByteArray = -Base64.decodeBase64ToArray(var1);
         var var3: ByteString;
         if (var2 != null) {
            var3 = new ByteString(var2);
         } else {
            var3 = null;
         }

         return var3;
      }

      public fun String.decodeHex(): ByteString {
         var var6: Boolean;
         if (var1.length() % 2 == 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (!var6) {
            var var9: StringBuilder = new StringBuilder();
            var9.append("Unexpected hex string: ");
            var9.append(var1);
            throw (new IllegalArgumentException(var9.toString().toString())) as java.lang.Throwable;
         } else {
            var var4: Int = var1.length() / 2;
            var var5: ByteArray = new byte[var4];

            for (int var7 = 0; var7 < var4; var7++) {
               var5[var7] = (byte)(
                  (ByteStringKt.access$decodeHexDigit(var1.charAt(var7 * 2)) shl 4) + ByteStringKt.access$decodeHexDigit(var1.charAt(var7 * 2 + 1))
               );
            }

            return new ByteString(var5);
         }
      }

      public fun String.encode(charset: Charset): ByteString {
         var var3: ByteArray = var1.getBytes(var2);
         return new ByteString(var3);
      }

      public fun String.encodeUtf8(): ByteString {
         var var2: ByteString = new ByteString(-Platform.asUtf8ToByteArray(var1));
         var2.setUtf8$okio(var1);
         return var2;
      }

      public fun ByteBuffer.toByteString(): ByteString {
         var var2: ByteArray = new byte[var1.remaining()];
         var1.get(var2);
         return new ByteString(var2);
      }

      public fun of(data: ByteArray): ByteString {
         var1 = Arrays.copyOf(var1, var1.length);
         return new ByteString(var1);
      }

      public fun ByteArray.toByteString(offset: Int, byteCount: Int): ByteString {
         -Util.checkOffsetAndCount((long)var1.length, (long)var2, (long)var3);
         return new ByteString(ArraysKt.copyOfRange(var1, var2, var3 + var2));
      }

      @Throws(java/io/IOException::class)
      public fun InputStream.readByteString(byteCount: Int): ByteString {
         var var3: Boolean;
         if (var2 >= 0) {
            var3 = 1;
         } else {
            var3 = 0;
         }

         if (var3) {
            var var5: ByteArray = new byte[var2];
            var3 = 0;

            while (var3 < var2) {
               var var8: Int = var1.read(var5, var3, var2 - var3);
               if (var8 == -1) {
                  throw (new EOFException()) as java.lang.Throwable;
               }

               var3 += var8;
            }

            return new ByteString(var5);
         } else {
            var var6: StringBuilder = new StringBuilder();
            var6.append("byteCount < 0: ");
            var6.append(var2);
            throw (new IllegalArgumentException(var6.toString().toString())) as java.lang.Throwable;
         }
      }
   }
}
