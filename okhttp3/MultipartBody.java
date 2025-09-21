package okhttp3

import java.util.ArrayList
import okhttp3.internal.Util
import okio.Buffer
import okio.BufferedSink
import okio.ByteString

class MultipartBody internal constructor(boundaryByteString: ByteString, type: MediaType, parts: List<okhttp3.MultipartBody.Part>) : RequestBody {
   @JvmStatic
   public MediaType ALTERNATIVE = MediaType.Companion.get("multipart/alternative");
   @JvmStatic
   private byte[] COLONSPACE = new byte[]{(byte)58, (byte)32};
   @JvmStatic
   private byte[] CRLF = new byte[]{(byte)13, (byte)10};
   @JvmStatic
   public MultipartBody.Companion Companion = new MultipartBody.Companion(null);
   @JvmStatic
   private byte[] DASHDASH = new byte[]{(byte)45, (byte)45};
   @JvmStatic
   public MediaType DIGEST = MediaType.Companion.get("multipart/digest");
   @JvmStatic
   public MediaType FORM = MediaType.Companion.get("multipart/form-data");
   @JvmStatic
   public MediaType MIXED = MediaType.Companion.get("multipart/mixed");
   @JvmStatic
   public MediaType PARALLEL = MediaType.Companion.get("multipart/parallel");

   public final val boundary: String
      public final get() {
         return this.boundaryByteString.utf8();
      }

   private final val boundaryByteString: ByteString
   private final var contentLength: Long
   private final val contentType: MediaType
   public final val parts: List<okhttp3.MultipartBody.Part>
   public final val size: Int
      public final get() {
         return this.parts.size();
      }

   public final val type: MediaType

   init {
      this.boundaryByteString = var1;
      this.type = var2;
      this.parts = var3;
      var var4: MediaType.Companion = MediaType.Companion;
      var var5: StringBuilder = new StringBuilder();
      var5.append(var2);
      var5.append("; boundary=");
      var5.append(this.boundary());
      this.contentType = var4.get(var5.toString());
      this.contentLength = -1L;
   }

   @Throws(java/io/IOException::class)
   private fun writeOrCountBytes(sink: BufferedSink?, countBytes: Boolean): Long {
      var var11: Buffer = null as Buffer;
      if (var2) {
         var11 = new Buffer();
         var1 = var11;
      }

      var var5: Int = this.parts.size();
      var var7: Long = 0L;

      for (int var3 = 0; var3 < var5; var3++) {
         var var12: MultipartBody.Part = this.parts.get(var3);
         var var13: Headers = var12.headers();
         var var15: RequestBody = var12.body();
         var1.write(DASHDASH);
         var1.write(this.boundaryByteString);
         var1.write(CRLF);
         if (var13 != null) {
            var var6: Int = var13.size();

            for (int var4 = 0; var4 < var6; var4++) {
               var1.writeUtf8(var13.name(var4)).write(COLONSPACE).writeUtf8(var13.value(var4)).write(CRLF);
            }
         }

         var var17: MediaType = var15.contentType();
         if (var17 != null) {
            var1.writeUtf8("Content-Type: ").writeUtf8(var17.toString()).write(CRLF);
         }

         var var9: Long = var15.contentLength();
         if (var9 != -1L) {
            var1.writeUtf8("Content-Length: ").writeDecimalLong(var9).write(CRLF);
         } else if (var2) {
            var11.clear();
            return -1L;
         }

         var var18: ByteArray = CRLF;
         var1.write(CRLF);
         if (var2) {
            var7 += var9;
         } else {
            var15.writeTo(var1);
         }

         var1.write(var18);
      }

      var var16: ByteArray = DASHDASH;
      var1.write(DASHDASH);
      var1.write(this.boundaryByteString);
      var1.write(var16);
      var1.write(CRLF);
      var var14: Long = var7;
      if (var2) {
         var14 = var7 + var11.size();
         var11.clear();
      }

      return var14;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "boundary", imports = []))
   public fun boundary(): String {
      return this.boundary();
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "parts", imports = []))
   public fun parts(): List<okhttp3.MultipartBody.Part> {
      return this.parts;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = []))
   public fun size(): Int {
      return this.size();
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "type", imports = []))
   public fun type(): MediaType {
      return this.type;
   }

   @Throws(java/io/IOException::class)
   public override fun contentLength(): Long {
      var var1: Long = this.contentLength;
      if (this.contentLength == -1L) {
         var1 = this.writeOrCountBytes(null, true);
         this.contentLength = var1;
      }

      return var1;
   }

   public override fun contentType(): MediaType {
      return this.contentType;
   }

   public fun part(index: Int): okhttp3.MultipartBody.Part {
      return this.parts.get(var1);
   }

   @Throws(java/io/IOException::class)
   public override fun writeTo(sink: BufferedSink) {
      this.writeOrCountBytes(var1, false);
   }

   class Builder  public constructor(boundary: String) {
      private final val boundary: ByteString
      private final val parts: MutableList<okhttp3.MultipartBody.Part>
      private final var type: MediaType

      fun Builder() {
         this(null, 1, null);
      }

      init {
         this.boundary = ByteString.Companion.encodeUtf8(var1);
         this.type = MultipartBody.MIXED;
         this.parts = new ArrayList<>();
      }

      public fun addFormDataPart(name: String, value: String): okhttp3.MultipartBody.Builder {
         var var3: MultipartBody.Builder = this;
         this.addPart(MultipartBody.Part.Companion.createFormData(var1, var2));
         return var3;
      }

      public fun addFormDataPart(name: String, filename: String?, body: RequestBody): okhttp3.MultipartBody.Builder {
         var var4: MultipartBody.Builder = this;
         this.addPart(MultipartBody.Part.Companion.createFormData(var1, var2, var3));
         return var4;
      }

      public fun addPart(headers: Headers?, body: RequestBody): okhttp3.MultipartBody.Builder {
         var var3: MultipartBody.Builder = this;
         this.addPart(MultipartBody.Part.Companion.create(var1, var2));
         return var3;
      }

      public fun addPart(part: okhttp3.MultipartBody.Part): okhttp3.MultipartBody.Builder {
         var var2: MultipartBody.Builder = this;
         this.parts.add(var1);
         return var2;
      }

      public fun addPart(body: RequestBody): okhttp3.MultipartBody.Builder {
         var var2: MultipartBody.Builder = this;
         this.addPart(MultipartBody.Part.Companion.create(var1));
         return var2;
      }

      public fun build(): MultipartBody {
         if (this.parts.isEmpty() xor true) {
            return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
         } else {
            throw (new IllegalStateException("Multipart body must have at least one part.".toString())) as java.lang.Throwable;
         }
      }

      public fun setType(type: MediaType): okhttp3.MultipartBody.Builder {
         var var2: MultipartBody.Builder = this;
         if (var1.type() == "multipart") {
            var2.type = var1;
            return var2;
         } else {
            var var3: StringBuilder = new StringBuilder();
            var3.append("multipart != ");
            var3.append(var1);
            throw (new IllegalArgumentException(var3.toString().toString())) as java.lang.Throwable;
         }
      }
   }

   companion object Companion private constructor() {
      public final val ALTERNATIVE: MediaType
      private final val COLONSPACE: ByteArray
      private final val CRLF: ByteArray
      private final val DASHDASH: ByteArray
      public final val DIGEST: MediaType
      public final val FORM: MediaType
      public final val MIXED: MediaType
      public final val PARALLEL: MediaType


      internal fun StringBuilder.appendQuotedString(key: String) {
         var1.append('"');
         var var5: Int = var2.length();

         for (int var4 = 0; var4 < var5; var4++) {
            var var3: Char = var2.charAt(var4);
            if (var3 != '\n') {
               if (var3 != '\r') {
                  if (var3 != '"') {
                     var1.append(var3);
                  } else {
                     var1.append("%22");
                  }
               } else {
                  var1.append("%0D");
               }
            } else {
               var1.append("%0A");
            }
         }

         var1.append('"');
      }
   }

   class Part private constructor(headers: Headers?, body: RequestBody) {
      @JvmStatic
      public MultipartBody.Part.Companion Companion = new MultipartBody.Part.Companion(null);

      public final val body: RequestBody
      public final val headers: Headers?

      init {
         this.headers = var1;
         this.body = var2;
      }

      @JvmStatic
      fun create(var0: Headers, var1: RequestBody): MultipartBody.Part {
         return Companion.create(var0, var1);
      }

      @JvmStatic
      fun create(var0: RequestBody): MultipartBody.Part {
         return Companion.create(var0);
      }

      @JvmStatic
      fun createFormData(var0: java.lang.String, var1: java.lang.String): MultipartBody.Part {
         return Companion.createFormData(var0, var1);
      }

      @JvmStatic
      fun createFormData(var0: java.lang.String, var1: java.lang.String, var2: RequestBody): MultipartBody.Part {
         return Companion.createFormData(var0, var1, var2);
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = []))
      public fun body(): RequestBody {
         return this.body;
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = []))
      public fun headers(): Headers? {
         return this.headers;
      }

      companion object Companion private constructor() {
         public fun create(headers: Headers?, body: RequestBody): okhttp3.MultipartBody.Part {
            var var5: java.lang.String;
            if (var1 != null) {
               var5 = var1.get("Content-Type");
            } else {
               var5 = null;
            }

            var var3: Boolean;
            if (var5 == null) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               if (var1 != null) {
                  var5 = var1.get("Content-Length");
               } else {
                  var5 = null;
               }

               if (var5 == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  return new MultipartBody.Part(var1, var2, null);
               } else {
                  throw (new IllegalArgumentException("Unexpected header: Content-Length".toString())) as java.lang.Throwable;
               }
            } else {
               throw (new IllegalArgumentException("Unexpected header: Content-Type".toString())) as java.lang.Throwable;
            }
         }

         public fun create(body: RequestBody): okhttp3.MultipartBody.Part {
            return this.create(null, var1);
         }

         public fun createFormData(name: String, value: String): okhttp3.MultipartBody.Part {
            return this.createFormData(var1, null, RequestBody.Companion.create$default(RequestBody.Companion, var2, null, 1, null));
         }

         public fun createFormData(name: String, filename: String?, body: RequestBody): okhttp3.MultipartBody.Part {
            var var4: StringBuilder = new StringBuilder();
            var4.append("form-data; name=");
            MultipartBody.Companion.appendQuotedString$okhttp(var4, var1);
            if (var2 != null) {
               var4.append("; filename=");
               MultipartBody.Companion.appendQuotedString$okhttp(var4, var2);
            }

            var1 = var4.toString();
            return this.create(new Headers.Builder().addUnsafeNonAscii("Content-Disposition", var1).build(), var3);
         }
      }
   }
}
