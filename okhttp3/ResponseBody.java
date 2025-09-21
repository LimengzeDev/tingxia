package okhttp3

import java.io.Closeable
import java.io.IOException
import java.io.InputStream
import java.io.InputStreamReader
import java.io.Reader
import java.nio.charset.Charset
import kotlin.jvm.internal.InlineMarker
import okhttp3.internal.Util
import okio.Buffer
import okio.BufferedSource
import okio.ByteString

abstract class ResponseBody : Closeable {
   @JvmStatic
   public ResponseBody.Companion Companion = new ResponseBody.Companion(null);

   private final var reader: Reader?

   private fun charset(): Charset {
      var var1: MediaType = this.contentType();
      if (var1 != null) {
         var var2: Charset = var1.charset(Charsets.UTF_8);
         if (var2 != null) {
            return var2;
         }
      }

      return Charsets.UTF_8;
   }

   private inline fun <T : Any> consumeSource(consumer: (BufferedSource) -> T, sizeMapper: (T) -> Int): T {
      var var4: Long = this.contentLength();
      label27:
      if (var4 <= (long)Integer.MAX_VALUE) {
         var var6: Closeable = this.source();

         try {
            var15 = var1.invoke(var6);
         } catch (java.lang.Throwable var9) {
            var var17: java.lang.Throwable = var9;

            try {
               throw var17;
            } catch (java.lang.Throwable var8) {
               InlineMarker.finallyStart(1);
               CloseableKt.closeFinally(var6, var9);
               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);
         CloseableKt.closeFinally(var6, null as java.lang.Throwable);
         InlineMarker.finallyEnd(1);
         var var3: Int = (var2.invoke(var15) as java.lang.Number).intValue();
         if (var4 != -1L && var4 != (long)var3) {
            var var16: StringBuilder = new StringBuilder();
            var16.append("Content-Length (");
            var16.append(var4);
            var16.append(") and stream length (");
            var16.append(var3);
            var16.append(") disagree");
            throw (new IOException(var16.toString())) as java.lang.Throwable;
         } else {
            return (T)var15;
         }
      } else {
         var var14: StringBuilder = new StringBuilder();
         var14.append("Cannot buffer entire body for content length: ");
         var14.append(var4);
         throw (new IOException(var14.toString())) as java.lang.Throwable;
      }
   }

   @JvmStatic
   fun create(var0: java.lang.String, var1: MediaType): ResponseBody {
      return Companion.create(var0, var1);
   }

   @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = ["okhttp3.ResponseBody.Companion.asResponseBody"]))
   @JvmStatic
   fun create(var0: MediaType, var1: Long, var3: BufferedSource): ResponseBody {
      return Companion.create(var0, var1, var3);
   }

   @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = ["okhttp3.ResponseBody.Companion.toResponseBody"]))
   @JvmStatic
   fun create(var0: MediaType, var1: java.lang.String): ResponseBody {
      return Companion.create(var0, var1);
   }

   @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = ["okhttp3.ResponseBody.Companion.toResponseBody"]))
   @JvmStatic
   fun create(var0: MediaType, var1: ByteString): ResponseBody {
      return Companion.create(var0, var1);
   }

   @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = ["okhttp3.ResponseBody.Companion.toResponseBody"]))
   @JvmStatic
   fun create(var0: MediaType, var1: ByteArray): ResponseBody {
      return Companion.create(var0, var1);
   }

   @JvmStatic
   fun create(var0: BufferedSource, var1: MediaType, var2: Long): ResponseBody {
      return Companion.create(var0, var1, var2);
   }

   @JvmStatic
   fun create(var0: ByteString, var1: MediaType): ResponseBody {
      return Companion.create(var0, var1);
   }

   @JvmStatic
   fun create(var0: ByteArray, var1: MediaType): ResponseBody {
      return Companion.create(var0, var1);
   }

   public fun byteStream(): InputStream {
      return this.source().inputStream();
   }

   @Throws(java/io/IOException::class)
   public fun byteString(): ByteString {
      var var2: Long = this.contentLength();
      label27:
      if (var2 <= (long)Integer.MAX_VALUE) {
         var var13: Closeable = this.source();

         var var5: ByteString;
         try {
            var5 = (var13 as BufferedSource).readByteString();
         } catch (java.lang.Throwable var8) {
            var var15: java.lang.Throwable = var8;

            try {
               throw var15;
            } catch (java.lang.Throwable var7) {
               CloseableKt.closeFinally(var13, var8);
            }
         }

         CloseableKt.closeFinally(var13, null as java.lang.Throwable);
         var var1: Int = var5.size();
         if (var2 != -1L && var2 != (long)var1) {
            var var14: StringBuilder = new StringBuilder();
            var14.append("Content-Length (");
            var14.append(var2);
            var14.append(") and stream length (");
            var14.append(var1);
            var14.append(") disagree");
            throw (new IOException(var14.toString())) as java.lang.Throwable;
         } else {
            return var5;
         }
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("Cannot buffer entire body for content length: ");
         var4.append(var2);
         throw (new IOException(var4.toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public fun bytes(): ByteArray {
      var var2: Long = this.contentLength();
      label27:
      if (var2 <= (long)Integer.MAX_VALUE) {
         var var13: Closeable = this.source();

         var var15: ByteArray;
         try {
            var15 = (var13 as BufferedSource).readByteArray();
         } catch (java.lang.Throwable var8) {
            var var5: java.lang.Throwable = var8;

            try {
               throw var5;
            } catch (java.lang.Throwable var7) {
               CloseableKt.closeFinally(var13, var8);
            }
         }

         CloseableKt.closeFinally(var13, null as java.lang.Throwable);
         var var1: Int = var15.length;
         if (var2 != -1L && var2 != (long)var15.length) {
            var var14: StringBuilder = new StringBuilder();
            var14.append("Content-Length (");
            var14.append(var2);
            var14.append(") and stream length (");
            var14.append(var1);
            var14.append(") disagree");
            throw (new IOException(var14.toString())) as java.lang.Throwable;
         } else {
            return var15;
         }
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("Cannot buffer entire body for content length: ");
         var4.append(var2);
         throw (new IOException(var4.toString())) as java.lang.Throwable;
      }
   }

   public fun charStream(): Reader {
      var var1: Reader = this.reader;
      if (this.reader == null) {
         var1 = new ResponseBody.BomAwareReader(this.source(), this.charset());
         this.reader = var1;
      }

      return var1;
   }

   public override fun close() {
      Util.closeQuietly(this.source());
   }

   public abstract fun contentLength(): Long {
   }

   public abstract fun contentType(): MediaType? {
   }

   public abstract fun source(): BufferedSource {
   }

   @Throws(java/io/IOException::class)
   public fun string(): String {
      label18: {
         var var1: Closeable = this.source();

         var var11: java.lang.String;
         try {
            var11 = (var1 as BufferedSource).readString(Util.readBomAsCharset(var1 as BufferedSource, this.charset()));
         } catch (java.lang.Throwable var5) {
            var var10: java.lang.Throwable = var5;

            try {
               throw var10;
            } catch (java.lang.Throwable var4) {
               CloseableKt.closeFinally(var1, var5);
            }
         }

         CloseableKt.closeFinally(var1, null as java.lang.Throwable);
         return var11;
      }
   }

   internal class BomAwareReader(source: BufferedSource, charset: Charset) : Reader {
      private final val charset: Charset
      private final var closed: Boolean
      private final var delegate: Reader?
      private final val source: BufferedSource

      init {
         this.source = var1;
         this.charset = var2;
      }

      @Throws(java/io/IOException::class)
      public override fun close() {
         this.closed = true;
         if (this.delegate != null) {
            this.delegate.close();
         } else {
            this.source.close();
         }
      }

      @Throws(java/io/IOException::class)
      public override fun read(cbuf: CharArray, off: Int, len: Int): Int {
         if (!this.closed) {
            var var4: Reader = this.delegate;
            if (this.delegate == null) {
               var4 = new InputStreamReader(this.source.inputStream(), Util.readBomAsCharset(this.source, this.charset));
               this.delegate = var4;
            }

            return var4.read(var1, var2, var3);
         } else {
            throw (new IOException("Stream closed")) as java.lang.Throwable;
         }
      }
   }

   companion object Companion private constructor() {
      public fun String.toResponseBody(contentType: MediaType?): ResponseBody {
         var var3: Charset = Charsets.UTF_8;
         var var4: MediaType = var2;
         if (var2 != null) {
            var var5: Charset = MediaType.charset$default(var2, null, 1, null);
            var3 = var5;
            var4 = var2;
            if (var5 == null) {
               var3 = Charsets.UTF_8;
               var var8: MediaType.Companion = MediaType.Companion;
               var var7: StringBuilder = new StringBuilder();
               var7.append(var2);
               var7.append("; charset=utf-8");
               var4 = var8.parse(var7.toString());
            }
         }

         var var6: Buffer = new Buffer().writeString(var1, var3);
         return this.create(var6, var4, var6.size());
      }

      @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = ["okhttp3.ResponseBody.Companion.asResponseBody"]))
      public fun create(contentType: MediaType?, contentLength: Long, content: BufferedSource): ResponseBody {
         return this.create(var4, var1, var2);
      }

      @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = ["okhttp3.ResponseBody.Companion.toResponseBody"]))
      public fun create(contentType: MediaType?, content: String): ResponseBody {
         return this.create(var2, var1);
      }

      @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = ["okhttp3.ResponseBody.Companion.toResponseBody"]))
      public fun create(contentType: MediaType?, content: ByteString): ResponseBody {
         return this.create(var2, var1);
      }

      @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = ["okhttp3.ResponseBody.Companion.toResponseBody"]))
      public fun create(contentType: MediaType?, content: ByteArray): ResponseBody {
         return this.create(var2, var1);
      }

      public fun BufferedSource.asResponseBody(contentType: MediaType?, contentLength: Long): ResponseBody {
         return new ResponseBody(var1, var2, var3) {
            final long $contentLength;
            final MediaType $contentType;
            final BufferedSource $this_asResponseBody;

            {
               this.$this_asResponseBody = var1;
               this.$contentType = var2;
               this.$contentLength = var3;
            }

            @Override
            public long contentLength() {
               return this.$contentLength;
            }

            @Override
            public MediaType contentType() {
               return this.$contentType;
            }

            @Override
            public BufferedSource source() {
               return this.$this_asResponseBody;
            }
         };
      }

      public fun ByteString.toResponseBody(contentType: MediaType?): ResponseBody {
         return this.create(new Buffer().write(var1), var2, (long)var1.size());
      }

      public fun ByteArray.toResponseBody(contentType: MediaType?): ResponseBody {
         return this.create(new Buffer().write(var1), var2, (long)var1.length);
      }
   }
}
