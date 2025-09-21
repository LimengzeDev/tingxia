package okio

import java.security.MessageDigest
import javax.crypto.Mac

class HashingSink : ForwardingSink {
   @JvmStatic
   public HashingSink.Companion Companion = new HashingSink.Companion(null);

   public final val hash: ByteString
      public final get() {
         var var2: ByteArray;
         if (this.messageDigest != null) {
            var2 = this.messageDigest.digest();
         } else {
            var var3: Mac = this.mac;
            var2 = var3.doFinal();
         }

         return new ByteString(var2);
      }

   private final val mac: Mac?
   private final val messageDigest: MessageDigest?

   internal constructor(sink: Sink, algorithm: String) : super(var1) {
      this.messageDigest = MessageDigest.getInstance(var2);
      this.mac = null as Mac;
   }

   internal constructor(sink: Sink, key: ByteString, algorithm: String) : super(var1)
   @JvmStatic
   fun hmacSha1(var0: Sink, var1: ByteString): HashingSink {
      return Companion.hmacSha1(var0, var1);
   }

   @JvmStatic
   fun hmacSha256(var0: Sink, var1: ByteString): HashingSink {
      return Companion.hmacSha256(var0, var1);
   }

   @JvmStatic
   fun hmacSha512(var0: Sink, var1: ByteString): HashingSink {
      return Companion.hmacSha512(var0, var1);
   }

   @JvmStatic
   fun md5(var0: Sink): HashingSink {
      return Companion.md5(var0);
   }

   @JvmStatic
   fun sha1(var0: Sink): HashingSink {
      return Companion.sha1(var0);
   }

   @JvmStatic
   fun sha256(var0: Sink): HashingSink {
      return Companion.sha256(var0);
   }

   @JvmStatic
   fun sha512(var0: Sink): HashingSink {
      return Companion.sha512(var0);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "hash", imports = []))
   public fun hash(): ByteString {
      return this.hash();
   }

   @Throws(java/io/IOException::class)
   public override fun write(source: Buffer, byteCount: Long) {
      -Util.checkOffsetAndCount(var1.size(), 0L, var2);
      var var7: Segment = var1.head;
      var var5: Long = 0L;

      while (var5 < var2) {
         var var4: Int = (int)Math.min(var2 - var5, (long)(var7.limit - var7.pos));
         if (this.messageDigest != null) {
            this.messageDigest.update(var7.data, var7.pos, var4);
         } else {
            var var9: Mac = this.mac;
            var9.update(var7.data, var7.pos, var4);
         }

         var5 += (long)var4;
         var7 = var7.next;
      }

      super.write(var1, var2);
   }

   companion object Companion private constructor() {
      public fun hmacSha1(sink: Sink, key: ByteString): HashingSink {
         return new HashingSink(var1, var2, "HmacSHA1");
      }

      public fun hmacSha256(sink: Sink, key: ByteString): HashingSink {
         return new HashingSink(var1, var2, "HmacSHA256");
      }

      public fun hmacSha512(sink: Sink, key: ByteString): HashingSink {
         return new HashingSink(var1, var2, "HmacSHA512");
      }

      public fun md5(sink: Sink): HashingSink {
         return new HashingSink(var1, "MD5");
      }

      public fun sha1(sink: Sink): HashingSink {
         return new HashingSink(var1, "SHA-1");
      }

      public fun sha256(sink: Sink): HashingSink {
         return new HashingSink(var1, "SHA-256");
      }

      public fun sha512(sink: Sink): HashingSink {
         return new HashingSink(var1, "SHA-512");
      }
   }
}
