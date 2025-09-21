package okhttp3.internal.http2

import okio.ByteString

data class Header(name: ByteString, value: ByteString) {
   @JvmStatic
   public Header.Companion Companion = new Header.Companion(null);
   @JvmStatic
   public ByteString PSEUDO_PREFIX = ByteString.Companion.encodeUtf8(":");
   @JvmStatic
   public ByteString RESPONSE_STATUS = ByteString.Companion.encodeUtf8(":status");
   @JvmStatic
   public java.lang.String RESPONSE_STATUS_UTF8 = ":status";
   @JvmStatic
   public ByteString TARGET_AUTHORITY = ByteString.Companion.encodeUtf8(":authority");
   @JvmStatic
   public java.lang.String TARGET_AUTHORITY_UTF8 = ":authority";
   @JvmStatic
   public ByteString TARGET_METHOD = ByteString.Companion.encodeUtf8(":method");
   @JvmStatic
   public java.lang.String TARGET_METHOD_UTF8 = ":method";
   @JvmStatic
   public ByteString TARGET_PATH = ByteString.Companion.encodeUtf8(":path");
   @JvmStatic
   public java.lang.String TARGET_PATH_UTF8 = ":path";
   @JvmStatic
   public ByteString TARGET_SCHEME = ByteString.Companion.encodeUtf8(":scheme");
   @JvmStatic
   public java.lang.String TARGET_SCHEME_UTF8 = ":scheme";

   public final val hpackSize: Int
   public final val name: ByteString
   public final val value: ByteString

   public constructor(name: String, value: String) : this(ByteString.Companion.encodeUtf8(var1), ByteString.Companion.encodeUtf8(var2))
   public constructor(name: ByteString, value: String) : this(var1, ByteString.Companion.encodeUtf8(var2))
   init {
      this.name = var1;
      this.value = var2;
      this.hpackSize = var1.size() + 32 + var2.size();
   }

   public operator fun component1(): ByteString {
      return this.name;
   }

   public operator fun component2(): ByteString {
      return this.value;
   }

   public fun copy(name: ByteString, value: ByteString): Header {
      return new Header(var1, var2);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this != var1) {
         if (var1 !is Header) {
            return false;
         }

         if (!(this.name == (var1 as Header).name) || !(this.value == (var1 as Header).value)) {
            return false;
         }
      }

      return true;
   }

   public override fun hashCode(): Int {
      var var2: Int = 0;
      var var1: Int;
      if (this.name != null) {
         var1 = this.name.hashCode();
      } else {
         var1 = 0;
      }

      if (this.value != null) {
         var2 = this.value.hashCode();
      }

      return var1 * 31 + var2;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.name.utf8());
      var1.append(": ");
      var1.append(this.value.utf8());
      return var1.toString();
   }

   companion object Companion private constructor() {
      public final val PSEUDO_PREFIX: ByteString
      public final val RESPONSE_STATUS: ByteString
      public const val RESPONSE_STATUS_UTF8: String
      public final val TARGET_AUTHORITY: ByteString
      public const val TARGET_AUTHORITY_UTF8: String
      public final val TARGET_METHOD: ByteString
      public const val TARGET_METHOD_UTF8: String
      public final val TARGET_PATH: ByteString
      public const val TARGET_PATH_UTF8: String
      public final val TARGET_SCHEME: ByteString
      public const val TARGET_SCHEME_UTF8: String

   }
}
