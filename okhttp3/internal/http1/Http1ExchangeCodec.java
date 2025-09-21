package okhttp3.internal.http1

import java.io.EOFException
import java.io.IOException
import java.net.ProtocolException
import java.net.Proxy.Type
import java.util.concurrent.TimeUnit
import okhttp3.CookieJar
import okhttp3.Headers
import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.Response.Builder
import okhttp3.internal.Util
import okhttp3.internal.connection.RealConnection
import okhttp3.internal.http.ExchangeCodec
import okhttp3.internal.http.HttpHeaders
import okhttp3.internal.http.RequestLine
import okhttp3.internal.http.StatusLine
import okio.Buffer
import okio.BufferedSink
import okio.BufferedSource
import okio.ForwardingTimeout
import okio.Sink
import okio.Source
import okio.Timeout

class Http1ExchangeCodec(client: OkHttpClient?, connection: RealConnection, source: BufferedSource, sink: BufferedSink) : ExchangeCodec {
   @JvmStatic
   public Http1ExchangeCodec.Companion Companion = new Http1ExchangeCodec.Companion(null);
   @JvmStatic
   private long NO_CHUNK_YET = -1L;
   @JvmStatic
   private int STATE_CLOSED = 6;
   @JvmStatic
   private int STATE_IDLE = 0;
   @JvmStatic
   private int STATE_OPEN_REQUEST_BODY = 1;
   @JvmStatic
   private int STATE_OPEN_RESPONSE_BODY = 4;
   @JvmStatic
   private int STATE_READING_RESPONSE_BODY = 5;
   @JvmStatic
   private int STATE_READ_RESPONSE_HEADERS = 3;
   @JvmStatic
   private int STATE_WRITING_REQUEST_BODY = 2;

   private final val client: OkHttpClient?
   public open val connection: RealConnection
   private final val headersReader: HeadersReader
   public final val isClosed: Boolean
      public final get() {
         var var1: Boolean;
         if (this.state == 6) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   private final val sink: BufferedSink
   private final val source: BufferedSource
   private final var state: Int
   private final var trailers: Headers?
   private final val isChunked: Boolean
      private final get() {
         return StringsKt.equals("chunked", var1.header("Transfer-Encoding"), true);
      }

   private final val isChunked: Boolean
      private final get() {
         return StringsKt.equals("chunked", Response.header$default(var1, "Transfer-Encoding", null, 2, null), true);
      }


   init {
      this.client = var1;
      this.connection = var2;
      this.source = var3;
      this.sink = var4;
      this.headersReader = new HeadersReader(var3);
   }

   private fun detachTimeout(timeout: ForwardingTimeout) {
      var var2: Timeout = var1.delegate();
      var1.setDelegate(Timeout.NONE);
      var2.clearDeadline();
      var2.clearTimeout();
   }

   private fun newChunkedSink(): Sink {
      var var1: Boolean = true;
      if (this.state != 1) {
         var1 = false;
      }

      if (var1) {
         this.state = 2;
         return new Http1ExchangeCodec.ChunkedSink(this);
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("state: ");
         var3.append(this.state);
         throw (new IllegalStateException(var3.toString().toString())) as java.lang.Throwable;
      }
   }

   private fun newChunkedSource(url: HttpUrl): Source {
      var var2: Boolean;
      if (this.state == 4) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         this.state = 5;
         return new Http1ExchangeCodec.ChunkedSource(this, var1);
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("state: ");
         var3.append(this.state);
         throw (new IllegalStateException(var3.toString().toString())) as java.lang.Throwable;
      }
   }

   private fun newFixedLengthSource(length: Long): Source {
      var var3: Boolean;
      if (this.state == 4) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         this.state = 5;
         return new Http1ExchangeCodec.FixedLengthSource((long)this, var1);
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("state: ");
         var4.append(this.state);
         throw (new IllegalStateException(var4.toString().toString())) as java.lang.Throwable;
      }
   }

   private fun newKnownLengthSink(): Sink {
      var var1: Boolean = true;
      if (this.state != 1) {
         var1 = false;
      }

      if (var1) {
         this.state = 2;
         return new Http1ExchangeCodec.KnownLengthSink(this);
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("state: ");
         var3.append(this.state);
         throw (new IllegalStateException(var3.toString().toString())) as java.lang.Throwable;
      }
   }

   private fun newUnknownLengthSource(): Source {
      var var1: Boolean;
      if (this.state == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         this.state = 5;
         this.getConnection().noNewExchanges$okhttp();
         return new Http1ExchangeCodec.UnknownLengthSource(this);
      } else {
         var var2: StringBuilder = new StringBuilder();
         var2.append("state: ");
         var2.append(this.state);
         throw (new IllegalStateException(var2.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun cancel() {
      this.getConnection().cancel();
   }

   public override fun createRequestBody(request: Request, contentLength: Long): Sink {
      if (var1.body() != null && var1.body().isDuplex()) {
         throw (new ProtocolException("Duplex connections are not supported for HTTP/1")) as java.lang.Throwable;
      } else {
         var var4: Sink;
         if (this.isChunked(var1)) {
            var4 = this.newChunkedSink();
         } else {
            if (var2 == -1L) {
               throw (new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!")) as java.lang.Throwable;
            }

            var4 = this.newKnownLengthSink();
         }

         return var4;
      }
   }

   public override fun finishRequest() {
      this.sink.flush();
   }

   public override fun flushRequest() {
      this.sink.flush();
   }

   public override fun openResponseBodySource(response: Response): Source {
      var var4: Source;
      if (!HttpHeaders.promisesBody(var1)) {
         var4 = this.newFixedLengthSource(0L);
      } else if (this.isChunked(var1)) {
         var4 = this.newChunkedSource(var1.request().url());
      } else {
         var var2: Long = Util.headersContentLength(var1);
         if (var2 != -1L) {
            var4 = this.newFixedLengthSource(var2);
         } else {
            var4 = this.newUnknownLengthSource();
         }
      }

      return var4;
   }

   public override fun readResponseHeaders(expectContinue: Boolean): Builder? {
      var var2: Boolean = true;
      if (this.state != 1) {
         if (this.state == 3) {
            var2 = true;
         } else {
            var2 = false;
         }
      }

      if (var2) {
         var var10000: EOFException;
         label55: {
            var var6: StatusLine;
            var var13: Response.Builder;
            try {
               var6 = StatusLine.Companion.parse(this.headersReader.readLine());
               var13 = new Response.Builder().protocol(var6.protocol).code(var6.code).message(var6.message).headers(this.headersReader.readHeaders());
            } catch (EOFException var10) {
               var10000 = var10;
               break label55;
            }

            if (var1) {
               try {
                  if (var6.code == 100) {
                     return null;
                  }
               } catch (EOFException var9) {
                  var10000 = var9;
                  break label55;
               }
            }

            try {
               if (var6.code == 100) {
                  this.state = 3;
                  return var13;
               }
            } catch (EOFException var11) {
               var10000 = var11;
               break label55;
            }

            try {
               this.state = 4;
               return var13;
            } catch (EOFException var8) {
               var10000 = var8;
            }
         }

         var var15: java.lang.String = this.getConnection().route().address().url().redact();
         var var14: StringBuilder = new StringBuilder();
         var14.append("unexpected end of stream on ");
         var14.append(var15);
         throw (new IOException(var14.toString(), var10000)) as java.lang.Throwable;
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("state: ");
         var5.append(this.state);
         throw (new IllegalStateException(var5.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun reportedContentLength(response: Response): Long {
      var var2: Long;
      if (!HttpHeaders.promisesBody(var1)) {
         var2 = 0L;
      } else if (this.isChunked(var1)) {
         var2 = -1L;
      } else {
         var2 = Util.headersContentLength(var1);
      }

      return var2;
   }

   public fun skipConnectBody(response: Response) {
      var var2: Long = Util.headersContentLength(var1);
      if (var2 != -1L) {
         var var4: Source = this.newFixedLengthSource(var2);
         Util.skipAll(var4, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
         var4.close();
      }
   }

   public override fun trailers(): Headers {
      var var1: Boolean;
      if (this.state == 6) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         var var2: Headers = this.trailers;
         if (this.trailers == null) {
            var2 = Util.EMPTY_HEADERS;
         }

         return var2;
      } else {
         throw (new IllegalStateException("too early; can't read the trailers yet".toString())) as java.lang.Throwable;
      }
   }

   public fun writeRequest(headers: Headers, requestLine: String) {
      var var7: Boolean;
      if (this.state == 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (!var7) {
         var var6: StringBuilder = new StringBuilder();
         var6.append("state: ");
         var6.append(this.state);
         throw (new IllegalStateException(var6.toString().toString())) as java.lang.Throwable;
      } else {
         this.sink.writeUtf8(var2).writeUtf8("\r\n");
         var var5: Int = var1.size();

         for (int var8 = 0; var8 < var5; var8++) {
            this.sink.writeUtf8(var1.name(var8)).writeUtf8(": ").writeUtf8(var1.value(var8)).writeUtf8("\r\n");
         }

         this.sink.writeUtf8("\r\n");
         this.state = 1;
      }
   }

   public override fun writeRequestHeaders(request: Request) {
      var var3: RequestLine = RequestLine.INSTANCE;
      var var2: Type = this.getConnection().route().proxy().type();
      this.writeRequest(var1.headers(), var3.get(var1, var2));
   }

   private abstract inner class AbstractSource : Source {
      Http1ExchangeCodec this$0;

      protected final var closed: Boolean
         internal set
      protected final val timeout: ForwardingTimeout

      open fun AbstractSource(var1: Http1ExchangeCodec) {
         this.this$0 = var1;
         this.timeout = new ForwardingTimeout(Http1ExchangeCodec.access$getSource$p(var1).timeout());
      }

      public override fun read(sink: Buffer, byteCount: Long): Long {
         try {
            return Http1ExchangeCodec.access$getSource$p(this.this$0).read(var1, var2);
         } catch (IOException var4) {
            this.this$0.getConnection().noNewExchanges$okhttp();
            this.responseBodyComplete();
            throw var4 as java.lang.Throwable;
         }
      }

      public fun responseBodyComplete() {
         if (Http1ExchangeCodec.access$getState$p(this.this$0) != 6) {
            if (Http1ExchangeCodec.access$getState$p(this.this$0) == 5) {
               Http1ExchangeCodec.access$detachTimeout(this.this$0, this.timeout);
               Http1ExchangeCodec.access$setState$p(this.this$0, 6);
            } else {
               var var1: StringBuilder = new StringBuilder();
               var1.append("state: ");
               var1.append(Http1ExchangeCodec.access$getState$p(this.this$0));
               throw (new IllegalStateException(var1.toString())) as java.lang.Throwable;
            }
         }
      }

      public override fun timeout(): Timeout {
         return this.timeout;
      }
   }

   private inner class ChunkedSink : Sink {
      Http1ExchangeCodec this$0;

      private final var closed: Boolean
      private final val timeout: ForwardingTimeout

      init {
         this.this$0 = var1;
         this.timeout = new ForwardingTimeout(Http1ExchangeCodec.access$getSink$p(var1).timeout());
      }

      public override fun close() {
         synchronized (this){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label28: {
            var var1: Boolean;
            try {
               var1 = this.closed;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label28;
            }

            if (var1) {
               // $VF: monitorexit
               return;
            }

            try {
               this.closed = true;
               Http1ExchangeCodec.access$getSink$p(this.this$0).writeUtf8("0\r\n\r\n");
               Http1ExchangeCodec.access$detachTimeout(this.this$0, this.timeout);
               Http1ExchangeCodec.access$setState$p(this.this$0, 3);
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label28;
            }

            // $VF: monitorexit
            return;
         }

         // $VF: monitorexit
         throw var10000;
      }

      public override fun flush() {
         synchronized (this){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label28: {
            var var1: Boolean;
            try {
               var1 = this.closed;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label28;
            }

            if (var1) {
               // $VF: monitorexit
               return;
            }

            try {
               Http1ExchangeCodec.access$getSink$p(this.this$0).flush();
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label28;
            }

            // $VF: monitorexit
            return;
         }

         // $VF: monitorexit
         throw var10000;
      }

      public override fun timeout(): Timeout {
         return this.timeout;
      }

      public override fun write(source: Buffer, byteCount: Long) {
         if (this.closed xor true) {
            if (var2 != 0L) {
               Http1ExchangeCodec.access$getSink$p(this.this$0).writeHexadecimalUnsignedLong(var2);
               Http1ExchangeCodec.access$getSink$p(this.this$0).writeUtf8("\r\n");
               Http1ExchangeCodec.access$getSink$p(this.this$0).write(var1, var2);
               Http1ExchangeCodec.access$getSink$p(this.this$0).writeUtf8("\r\n");
            }
         } else {
            throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
         }
      }
   }

   private inner class ChunkedSource(url: HttpUrl) : Http1ExchangeCodec.AbstractSource(var1) {
      Http1ExchangeCodec this$0;

      private final var bytesRemainingInChunk: Long
      private final var hasMoreChunks: Boolean
      private final val url: HttpUrl

      init {
         this.this$0 = var1;
         this.url = var2;
         this.bytesRemainingInChunk = -1L;
         this.hasMoreChunks = true;
      }

      private fun readChunkSize() {
         if (this.bytesRemainingInChunk != -1L) {
            Http1ExchangeCodec.access$getSource$p(this.this$0).readUtf8LineStrict();
         }

         var var10000: NumberFormatException;
         label67: {
            var var3: java.lang.String;
            try {
               this.bytesRemainingInChunk = Http1ExchangeCodec.access$getSource$p(this.this$0).readHexadecimalUnsignedLong();
               var3 = Http1ExchangeCodec.access$getSource$p(this.this$0).readUtf8LineStrict();
            } catch (NumberFormatException var9) {
               var10000 = var9;
               break label67;
            }

            if (var3 == null) {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
               } catch (NumberFormatException var7) {
                  var10000 = var7;
               }
            } else {
               label69: {
                  label60: {
                     var var4: java.lang.String;
                     label68: {
                        var var1: Boolean;
                        label58: {
                           label57: {
                              try {
                                 var4 = StringsKt.trim(var3).toString();
                                 if (this.bytesRemainingInChunk < 0L) {
                                    break label68;
                                 }

                                 if (var4.length() > 0) {
                                    break label57;
                                 }
                              } catch (NumberFormatException var10) {
                                 var10000 = var10;
                                 break label69;
                              }

                              var1 = false;
                              break label58;
                           }

                           var1 = true;
                        }

                        if (!var1) {
                           break label60;
                        }

                        var var2: Boolean;
                        try {
                           var2 = StringsKt.startsWith$default(var4, ";", false, 2, null);
                        } catch (NumberFormatException var8) {
                           var10000 = var8;
                           break label69;
                        }

                        if (var2) {
                           break label60;
                        }
                     }

                     try {
                        var var14: StringBuilder = new StringBuilder();
                        var14.append("expected chunk size and optional extensions");
                        var14.append(" but was \"");
                        var14.append(this.bytesRemainingInChunk);
                        var14.append(var4);
                        var14.append('"');
                        throw (new ProtocolException(var14.toString())) as java.lang.Throwable;
                     } catch (NumberFormatException var6) {
                        var10000 = var6;
                        break label69;
                     }
                  }

                  if (this.bytesRemainingInChunk == 0L) {
                     this.hasMoreChunks = false;
                     Http1ExchangeCodec.access$setTrailers$p(this.this$0, Http1ExchangeCodec.access$getHeadersReader$p(this.this$0).readHeaders());
                     var var12: OkHttpClient = Http1ExchangeCodec.access$getClient$p(this.this$0);
                     var var13: CookieJar = var12.cookieJar();
                     var var5: HttpUrl = this.url;
                     var var17: Headers = Http1ExchangeCodec.access$getTrailers$p(this.this$0);
                     HttpHeaders.receiveHeaders(var13, var5, var17);
                     this.responseBodyComplete();
                  }

                  return;
               }
            }
         }

         throw (new ProtocolException(var10000.getMessage())) as java.lang.Throwable;
      }

      public override fun close() {
         if (!this.getClosed()) {
            if (this.hasMoreChunks && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
               this.this$0.getConnection().noNewExchanges$okhttp();
               this.responseBodyComplete();
            }

            this.setClosed(true);
         }
      }

      public override fun read(sink: Buffer, byteCount: Long): Long {
         var var4: Boolean;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var var8: StringBuilder = new StringBuilder();
            var8.append("byteCount < 0: ");
            var8.append(var2);
            throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
         } else if (true xor this.getClosed()) {
            if (!this.hasMoreChunks) {
               return -1L;
            } else {
               if (this.bytesRemainingInChunk == 0L || this.bytesRemainingInChunk == -1L) {
                  this.readChunkSize();
                  if (!this.hasMoreChunks) {
                     return -1L;
                  }
               }

               var2 = super.read(var1, Math.min(var2, this.bytesRemainingInChunk));
               if (var2 != -1L) {
                  this.bytesRemainingInChunk -= var2;
                  return var2;
               } else {
                  this.this$0.getConnection().noNewExchanges$okhttp();
                  var var7: ProtocolException = new ProtocolException("unexpected end of stream");
                  this.responseBodyComplete();
                  throw var7 as java.lang.Throwable;
               }
            }
         } else {
            throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
         }
      }
   }

   companion object Companion private constructor() {
      private const val NO_CHUNK_YET: Long
      private const val STATE_CLOSED: Int
      private const val STATE_IDLE: Int
      private const val STATE_OPEN_REQUEST_BODY: Int
      private const val STATE_OPEN_RESPONSE_BODY: Int
      private const val STATE_READING_RESPONSE_BODY: Int
      private const val STATE_READ_RESPONSE_HEADERS: Int
      private const val STATE_WRITING_REQUEST_BODY: Int

   }

   private inner class FixedLengthSource(bytesRemaining: Long) : Http1ExchangeCodec.AbstractSource(var1) {
      Http1ExchangeCodec this$0;

      private final var bytesRemaining: Long

      init {
         this.this$0 = var1;
         this.bytesRemaining = var2;
         if (var2 == 0L) {
            this.responseBodyComplete();
         }
      }

      public override fun close() {
         if (!this.getClosed()) {
            if (this.bytesRemaining != 0L && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
               this.this$0.getConnection().noNewExchanges$okhttp();
               this.responseBodyComplete();
            }

            this.setClosed(true);
         }
      }

      public override fun read(sink: Buffer, byteCount: Long): Long {
         var var4: Boolean;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            if (true xor this.getClosed()) {
               if (this.bytesRemaining == 0L) {
                  return -1L;
               } else {
                  var var10: Long = super.read(var1, Math.min(this.bytesRemaining, var2));
                  if (var10 != -1L) {
                     var2 = this.bytesRemaining - var10;
                     this.bytesRemaining -= var10;
                     if (var2 == 0L) {
                        this.responseBodyComplete();
                     }

                     return var10;
                  } else {
                     this.this$0.getConnection().noNewExchanges$okhttp();
                     var var8: ProtocolException = new ProtocolException("unexpected end of stream");
                     this.responseBodyComplete();
                     throw var8 as java.lang.Throwable;
                  }
               }
            } else {
               throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
            }
         } else {
            var var7: StringBuilder = new StringBuilder();
            var7.append("byteCount < 0: ");
            var7.append(var2);
            throw (new IllegalArgumentException(var7.toString().toString())) as java.lang.Throwable;
         }
      }
   }

   private inner class KnownLengthSink : Sink {
      Http1ExchangeCodec this$0;

      private final var closed: Boolean
      private final val timeout: ForwardingTimeout

      init {
         this.this$0 = var1;
         this.timeout = new ForwardingTimeout(Http1ExchangeCodec.access$getSink$p(var1).timeout());
      }

      public override fun close() {
         if (!this.closed) {
            this.closed = true;
            Http1ExchangeCodec.access$detachTimeout(this.this$0, this.timeout);
            Http1ExchangeCodec.access$setState$p(this.this$0, 3);
         }
      }

      public override fun flush() {
         if (!this.closed) {
            Http1ExchangeCodec.access$getSink$p(this.this$0).flush();
         }
      }

      public override fun timeout(): Timeout {
         return this.timeout;
      }

      public override fun write(source: Buffer, byteCount: Long) {
         if (this.closed xor true) {
            Util.checkOffsetAndCount(var1.size(), 0L, var2);
            Http1ExchangeCodec.access$getSink$p(this.this$0).write(var1, var2);
         } else {
            throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
         }
      }
   }

   private inner class UnknownLengthSource : Http1ExchangeCodec.AbstractSource(var1) {
      Http1ExchangeCodec this$0;

      private final var inputExhausted: Boolean

      init {
         this.this$0 = var1;
      }

      public override fun close() {
         if (!this.getClosed()) {
            if (!this.inputExhausted) {
               this.responseBodyComplete();
            }

            this.setClosed(true);
         }
      }

      public override fun read(sink: Buffer, byteCount: Long): Long {
         var var4: Boolean;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            if (this.getClosed() xor true) {
               if (this.inputExhausted) {
                  return -1L;
               } else {
                  var2 = super.read(var1, var2);
                  if (var2 == -1L) {
                     this.inputExhausted = true;
                     this.responseBodyComplete();
                     return -1L;
                  } else {
                     return var2;
                  }
               }
            } else {
               throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
            }
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("byteCount < 0: ");
            var5.append(var2);
            throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
         }
      }
   }
}
