package okhttp3.internal.http2

import java.io.IOException
import java.net.ProtocolException
import java.util.ArrayList
import java.util.Locale
import java.util.Objects
import java.util.concurrent.TimeUnit
import okhttp3.Headers
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.Response.Builder
import okhttp3.internal.Util
import okhttp3.internal.connection.RealConnection
import okhttp3.internal.http.ExchangeCodec
import okhttp3.internal.http.HttpHeaders
import okhttp3.internal.http.RealInterceptorChain
import okhttp3.internal.http.RequestLine
import okhttp3.internal.http.StatusLine
import okio.Sink
import okio.Source

class Http2ExchangeCodec(client: OkHttpClient, connection: RealConnection, chain: RealInterceptorChain, http2Connection: Http2Connection) : ExchangeCodec {
   @JvmStatic
   private java.lang.String CONNECTION = "connection";
   @JvmStatic
   public Http2ExchangeCodec.Companion Companion = new Http2ExchangeCodec.Companion(null);
   @JvmStatic
   private java.lang.String ENCODING = "encoding";
   @JvmStatic
   private java.lang.String HOST = "host";
   @JvmStatic
   private java.util.List<java.lang.String> HTTP_2_SKIPPED_REQUEST_HEADERS = Util.immutableListOf(
      "connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"
   );
   @JvmStatic
   private java.util.List<java.lang.String> HTTP_2_SKIPPED_RESPONSE_HEADERS = Util.immutableListOf(
      "connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"
   );
   @JvmStatic
   private java.lang.String KEEP_ALIVE = "keep-alive";
   @JvmStatic
   private java.lang.String PROXY_CONNECTION = "proxy-connection";
   @JvmStatic
   private java.lang.String TE = "te";
   @JvmStatic
   private java.lang.String TRANSFER_ENCODING = "transfer-encoding";
   @JvmStatic
   private java.lang.String UPGRADE = "upgrade";

   private final var canceled: Boolean
   private final val chain: RealInterceptorChain
   public open val connection: RealConnection
   private final val http2Connection: Http2Connection
   private final val protocol: Protocol
   private final var stream: Http2Stream?

   init {
      this.connection = var2;
      this.chain = var3;
      this.http2Connection = var4;
      var var5: Protocol;
      if (var1.protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
         var5 = Protocol.H2_PRIOR_KNOWLEDGE;
      } else {
         var5 = Protocol.HTTP_2;
      }

      this.protocol = var5;
   }

   public override fun cancel() {
      this.canceled = true;
      if (this.stream != null) {
         this.stream.closeLater(ErrorCode.CANCEL);
      }
   }

   public override fun createRequestBody(request: Request, contentLength: Long): Sink {
      var var4: Http2Stream = this.stream;
      return var4.getSink();
   }

   public override fun finishRequest() {
      var var1: Http2Stream = this.stream;
      var1.getSink().close();
   }

   public override fun flushRequest() {
      this.http2Connection.flush();
   }

   public override fun openResponseBodySource(response: Response): Source {
      var var2: Http2Stream = this.stream;
      return var2.getSource$okhttp();
   }

   public override fun readResponseHeaders(expectContinue: Boolean): Builder? {
      var var2: Http2Stream = this.stream;
      var var3: Response.Builder = Companion.readHttp2HeadersList(var2.takeHeaders(), this.protocol);
      var var5: Response.Builder = var3;
      if (var1) {
         var5 = var3;
         if (var3.getCode$okhttp() == 100) {
            var5 = null;
         }
      }

      return var5;
   }

   public override fun reportedContentLength(response: Response): Long {
      var var2: Long;
      if (!HttpHeaders.promisesBody(var1)) {
         var2 = 0L;
      } else {
         var2 = Util.headersContentLength(var1);
      }

      return var2;
   }

   public override fun trailers(): Headers {
      var var1: Http2Stream = this.stream;
      return var1.trailers();
   }

   public override fun writeRequestHeaders(request: Request) {
      if (this.stream == null) {
         var var2: Boolean;
         if (var1.body() != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.stream = this.http2Connection.newStream(Companion.http2HeadersList(var1), var2);
         if (!this.canceled) {
            var var5: Http2Stream = this.stream;
            var5.readTimeout().timeout((long)this.chain.getReadTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
            var var6: Http2Stream = this.stream;
            var6.writeTimeout().timeout((long)this.chain.getWriteTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
         } else {
            var var4: Http2Stream = this.stream;
            var4.closeLater(ErrorCode.CANCEL);
            throw (new IOException("Canceled")) as java.lang.Throwable;
         }
      }
   }

   companion object Companion private constructor() {
      private const val CONNECTION: String
      private const val ENCODING: String
      private const val HOST: String
      private final val HTTP_2_SKIPPED_REQUEST_HEADERS: List<String>
      private final val HTTP_2_SKIPPED_RESPONSE_HEADERS: List<String>
      private const val KEEP_ALIVE: String
      private const val PROXY_CONNECTION: String
      private const val TE: String
      private const val TRANSFER_ENCODING: String
      private const val UPGRADE: String


      public fun http2HeadersList(request: Request): List<Header> {
         var var4: Headers = var1.headers();
         var var5: ArrayList = new ArrayList(var4.size() + 4);
         var5.add(new Header(Header.TARGET_METHOD, var1.method()));
         var5.add(new Header(Header.TARGET_PATH, RequestLine.INSTANCE.requestPath(var1.url())));
         var var6: java.lang.String = var1.header("Host");
         if (var6 != null) {
            var5.add(new Header(Header.TARGET_AUTHORITY, var6));
         }

         var5.add(new Header(Header.TARGET_SCHEME, var1.url().scheme()));
         var var2: Int = 0;

         for (int var3 = var4.size(); var2 < var3; var2++) {
            var var7: java.lang.String = var4.name(var2);
            var var9: Locale = Locale.US;
            Objects.requireNonNull(var7, "null cannot be cast to non-null type java.lang.String");
            var var8: java.lang.String = var7.toLowerCase(var9);
            if (!Http2ExchangeCodec.access$getHTTP_2_SKIPPED_REQUEST_HEADERS$cp().contains(var8) || var8 == "te" && var4.value(var2) == "trailers") {
               var5.add(new Header(var8, var4.value(var2)));
            }
         }

         return var5;
      }

      public fun readHttp2HeadersList(headerBlock: Headers, protocol: Protocol): Builder {
         var var5: StatusLine = null as StatusLine;
         var var7: Headers.Builder = new Headers.Builder();
         var var4: Int = var1.size();
         var var3: Int = 0;

         while (var3 < var4) {
            var var9: java.lang.String = var1.name(var3);
            var var8: java.lang.String = var1.value(var3);
            var var11: StatusLine;
            if (var9 == ":status") {
               var var10: StatusLine.Companion = StatusLine.Companion;
               var var6: StringBuilder = new StringBuilder();
               var6.append("HTTP/1.1 ");
               var6.append(var8);
               var11 = var10.parse(var6.toString());
            } else {
               var11 = var5;
               if (!Http2ExchangeCodec.access$getHTTP_2_SKIPPED_RESPONSE_HEADERS$cp().contains(var9)) {
                  var7.addLenient$okhttp(var9, var8);
                  var11 = var5;
               }
            }

            var3++;
            var5 = var11;
         }

         if (var5 != null) {
            return new Response.Builder().protocol(var2).code(var5.code).message(var5.message).headers(var7.build());
         } else {
            throw (new ProtocolException("Expected ':status' header not present")) as java.lang.Throwable;
         }
      }
   }
}
