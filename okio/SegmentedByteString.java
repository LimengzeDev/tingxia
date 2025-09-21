package okio

import java.io.OutputStream
import java.nio.ByteBuffer
import java.nio.charset.Charset
import java.security.InvalidKeyException
import java.security.MessageDigest
import java.util.Objects
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec
import okio.internal.SegmentedByteStringKt

internal class SegmentedByteString internal constructor(vararg segments: Any, directory: IntArray) : ByteString(ByteString.EMPTY.getData$okio()) {
   @Transient
   private byte[][] segments;

   internal final val directory: IntArray
   internal final val segments: Array<ByteArray>

   init {
      this.segments = var1;
      this.directory = var2;
   }

   private fun toByteString(): ByteString {
      return new ByteString(this.toByteArray());
   }

   private fun writeReplace(): Object {
      var var1: ByteString = this.toByteString();
      Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.Object");
      return var1;
   }

   public override fun asByteBuffer(): ByteBuffer {
      var var1: ByteBuffer = ByteBuffer.wrap(this.toByteArray()).asReadOnlyBuffer();
      return var1;
   }

   public override fun base64(): String {
      return this.toByteString().base64();
   }

   public override fun base64Url(): String {
      return this.toByteString().base64Url();
   }

   internal override fun digest(algorithm: String): ByteString {
      var var7: MessageDigest = MessageDigest.getInstance(var1);
      var var5: Int = (this.getSegments$okio() as Object[]).length;
      var var2: Int = 0;
      var var3: Int = 0;

      while (var2 < var5) {
         var var6: Int = this.getDirectory$okio()[var5 + var2];
         var var4: Int = this.getDirectory$okio()[var2];
         var7.update(this.getSegments$okio()[var2], var6, var4 - var3);
         var2++;
         var3 = var4;
      }

      var var8: ByteArray = var7.digest();
      return new ByteString(var8);
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean = true;
      if (var1 != this) {
         if (var1 is ByteString && (var1 as ByteString).size() == this.size() && this.rangeEquals(0, var1 as ByteString, 0, this.size())) {
            return true;
         }

         var2 = false;
      }

      return var2;
   }

   internal override fun getSize(): Int {
      return this.getDirectory$okio()[(this.getSegments$okio() as Object[]).length - 1];
   }

   public override fun hashCode(): Int {
      var var1: Int = this.getHashCode$okio();
      if (var1 == 0) {
         var var7: Int = (this.getSegments$okio() as Object[]).length;
         var var4: Int = 0;
         var1 = 1;
         var var3: Int = 0;

         while (var4 < var7) {
            var var6: Int = this.getDirectory$okio()[var7 + var4];
            var var5: Int = this.getDirectory$okio()[var4];
            var var8: ByteArray = this.getSegments$okio()[var4];

            for (int var2 = var6; var2 < var5 - var3 + var6; var2++) {
               var1 = var1 * 31 + var8[var2];
            }

            var4++;
            var3 = var5;
         }

         this.setHashCode$okio(var1);
      }

      return var1;
   }

   public override fun hex(): String {
      return this.toByteString().hex();
   }

   internal override fun hmac(algorithm: String, key: ByteString): ByteString {
      var var10000: InvalidKeyException;
      label38: {
         var var6: Int;
         var var9: Mac;
         try {
            var9 = Mac.getInstance(var1);
            var9.init(new SecretKeySpec(var2.toByteArray(), var1));
            var6 = (this.getSegments$okio() as Object[]).length;
         } catch (InvalidKeyException var12) {
            var10000 = var12;
            break label38;
         }

         var var3: Int = 0;
         var var4: Int = 0;

         while (var3 < var6) {
            var var5: Int;
            try {
               var var7: Int = this.getDirectory$okio()[var6 + var3];
               var5 = this.getDirectory$okio()[var3];
               var9.update(this.getSegments$okio()[var3], var7, var5 - var4);
            } catch (InvalidKeyException var11) {
               var10000 = var11;
               break label38;
            }

            var3++;
            var4 = var5;
         }

         try {
            var var14: ByteArray = var9.doFinal();
            return new ByteString(var14);
         } catch (InvalidKeyException var10) {
            var10000 = var10;
         }
      }

      throw (new IllegalArgumentException(var10000)) as java.lang.Throwable;
   }

   public override fun indexOf(other: ByteArray, fromIndex: Int): Int {
      return this.toByteString().indexOf(var1, var2);
   }

   internal override fun internalArray(): ByteArray {
      return this.toByteArray();
   }

   internal override fun internalGet(pos: Int): Byte {
      -Util.checkOffsetAndCount((long)this.getDirectory$okio()[(this.getSegments$okio() as Object[]).length - 1], (long)var1, 1L);
      var var3: Int = SegmentedByteStringKt.segment(this, var1);
      var var2: Int;
      if (var3 == 0) {
         var2 = 0;
      } else {
         var2 = this.getDirectory$okio()[var3 - 1];
      }

      return this.getSegments$okio()[var3][var1 - var2 + this.getDirectory$okio()[(this.getSegments$okio() as Object[]).length + var3]];
   }

   public override fun lastIndexOf(other: ByteArray, fromIndex: Int): Int {
      return this.toByteString().lastIndexOf(var1, var2);
   }

   public override fun rangeEquals(offset: Int, other: ByteString, otherOffset: Int, byteCount: Int): Boolean {
      var var9: Boolean = false;
      if (var1 >= 0) {
         if (var1 > this.size() - var4) {
            var9 = false;
         } else {
            var var6: Int = var4 + var1;
            var var5: Int = SegmentedByteStringKt.segment(this, var1);
            var4 = var1;

            for (int var11 = var5; var4 < var6; var11++) {
               if (var11 == 0) {
                  var5 = 0;
               } else {
                  var5 = this.getDirectory$okio()[var11 - 1];
               }

               var var7: Int = this.getDirectory$okio()[var11];
               var var8: Int = this.getDirectory$okio()[(this.getSegments$okio() as Object[]).length + var11];
               var7 = Math.min(var6, var7 - var5 + var5) - var4;
               if (!var2.rangeEquals(var3, this.getSegments$okio()[var11], var8 + (var4 - var5), var7)) {
                  return false;
               }

               var3 += var7;
               var4 += var7;
            }

            var9 = true;
         }
      }

      return var9;
   }

   public override fun rangeEquals(offset: Int, other: ByteArray, otherOffset: Int, byteCount: Int): Boolean {
      var var9: Boolean = false;
      if (var1 >= 0) {
         var9 = false;
         if (var1 <= this.size() - var4) {
            var9 = false;
            if (var3 >= 0) {
               if (var3 > var2.length - var4) {
                  var9 = false;
               } else {
                  var var6: Int = var4 + var1;
                  var var5: Int = SegmentedByteStringKt.segment(this, var1);
                  var4 = var3;

                  for (int var11 = var5; var1 < var6; var11++) {
                     if (var11 == 0) {
                        var5 = 0;
                     } else {
                        var5 = this.getDirectory$okio()[var11 - 1];
                     }

                     var var7: Int = this.getDirectory$okio()[var11];
                     var var8: Int = this.getDirectory$okio()[(this.getSegments$okio() as Object[]).length + var11];
                     var7 = Math.min(var6, var7 - var5 + var5) - var1;
                     if (!-Util.arrayRangeEquals(this.getSegments$okio()[var11], var8 + (var1 - var5), var2, var4, var7)) {
                        return false;
                     }

                     var4 += var7;
                     var1 += var7;
                  }

                  var9 = true;
               }
            }
         }
      }

      return var9;
   }

   public override fun string(charset: Charset): String {
      return this.toByteString().string(var1);
   }

   public override fun substring(beginIndex: Int, endIndex: Int): ByteString {
      var var3: Boolean;
      if (var1 >= 0) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      if (var3) {
         if (var2 <= this.size()) {
            var3 = (boolean)1;
         } else {
            var3 = (boolean)0;
         }

         if (var3) {
            var var6: Int = var2 - var1;
            if (var2 - var1 >= 0) {
               var3 = (boolean)1;
            } else {
               var3 = (boolean)0;
            }

            if (!var3) {
               var var20: StringBuilder = new StringBuilder();
               var20.append("endIndex=");
               var20.append(var2);
               var20.append(" < beginIndex=");
               var20.append(var1);
               throw (new IllegalArgumentException(var20.toString().toString())) as java.lang.Throwable;
            } else {
               var var18: ByteString;
               if (var1 == 0 && var2 == this.size()) {
                  var18 = this;
               } else if (var1 == var2) {
                  var18 = ByteString.EMPTY;
               } else {
                  var var5: Int = SegmentedByteStringKt.segment(this, var1);
                  var var7: Int = SegmentedByteStringKt.segment(this, var2 - 1);
                  var var19: Array<ByteArray> = ArraysKt.copyOfRange((byte[][])(this.getSegments$okio() as Object[]), var5, var7 + 1);
                  var var9: Array<Any> = var19 as Object[];
                  var var10: IntArray = new int[(var19 as Object[]).length * 2];
                  if (var5 <= var7) {
                     var2 = var5;
                     var3 = 0;

                     while (true) {
                        var10[var3] = Math.min(this.getDirectory$okio()[var2] - var1, var6);
                        var10[var3 + var9.length] = this.getDirectory$okio()[(this.getSegments$okio() as Object[]).length + var2];
                        if (var2 == var7) {
                           break;
                        }

                        var2++;
                        var3++;
                     }
                  }

                  if (var5 == 0) {
                     var2 = 0;
                  } else {
                     var2 = this.getDirectory$okio()[var5 - 1];
                  }

                  var10[var9.length] = var10[var9.length] + (var1 - var2);
                  var18 = new SegmentedByteString(var19, var10);
               }

               return var18;
            }
         } else {
            var var17: StringBuilder = new StringBuilder();
            var17.append("endIndex=");
            var17.append(var2);
            var17.append(" > length(");
            var17.append(this.size());
            var17.append(')');
            throw (new IllegalArgumentException(var17.toString().toString())) as java.lang.Throwable;
         }
      } else {
         var var8: StringBuilder = new StringBuilder();
         var8.append("beginIndex=");
         var8.append(var1);
         var8.append(" < 0");
         throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun toAsciiLowercase(): ByteString {
      return this.toByteString().toAsciiLowercase();
   }

   public override fun toAsciiUppercase(): ByteString {
      return this.toByteString().toAsciiUppercase();
   }

   public override fun toByteArray(): ByteArray {
      var var8: ByteArray = new byte[this.size()];
      var var5: Int = (this.getSegments$okio() as Object[]).length;
      var var1: Int = 0;
      var var3: Int = 0;
      var var2: Int = 0;

      while (var1 < var5) {
         var var6: Int = this.getDirectory$okio()[var5 + var1];
         var var4: Int = this.getDirectory$okio()[var1];
         var var7: ByteArray = this.getSegments$okio()[var1];
         var var9: Int = var4 - var3;
         ArraysKt.copyInto(var7, var8, var2, var6, var6 + (var4 - var3));
         var2 += var9;
         var1++;
         var3 = var4;
      }

      return var8;
   }

   public override fun toString(): String {
      return this.toByteString().toString();
   }

   @Throws(java/io/IOException::class)
   public override fun write(out: OutputStream) {
      var var5: Int = (this.getSegments$okio() as Object[]).length;
      var var3: Int = 0;
      var var2: Int = 0;

      while (var3 < var5) {
         var var6: Int = this.getDirectory$okio()[var5 + var3];
         var var4: Int = this.getDirectory$okio()[var3];
         var1.write(this.getSegments$okio()[var3], var6, var4 - var2);
         var3++;
         var2 = var4;
      }
   }

   internal override fun write(buffer: Buffer, offset: Int, byteCount: Int) {
      var var5: Int = var3 + var2;
      var var4: Int = SegmentedByteStringKt.segment(this, var2);
      var3 = var2;

      for (int var10 = var4; var3 < var5; var10++) {
         if (var10 == 0) {
            var4 = 0;
         } else {
            var4 = this.getDirectory$okio()[var10 - 1];
         }

         var var6: Int = this.getDirectory$okio()[var10];
         var var7: Int = this.getDirectory$okio()[(this.getSegments$okio() as Object[]).length + var10];
         var6 = Math.min(var5, var6 - var4 + var4) - var3;
         var var8: Segment = new Segment(this.getSegments$okio()[var10], var7 + (var3 - var4), var7 + (var3 - var4) + var6, true, false);
         if (var1.head == null) {
            var8.prev = var8;
            var8.next = var8.prev;
            var1.head = var8.next;
         } else {
            var var9: Segment = var1.head;
            var var15: Segment = var9.prev;
            var15.push(var8);
         }

         var3 += var6;
      }

      var1.setSize$okio(var1.size() + (long)this.size());
   }
}
