package okhttp3.internal.http

import java.net.ProtocolException
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.Interceptor.Chain
import okhttp3.internal.Util
import okhttp3.internal.connection.Exchange
import okio.BufferedSink
import okio.Okio

class CallServerInterceptor(forWebSocket: Boolean) : Interceptor {
   private final val forWebSocket: Boolean

   init {
      this.forWebSocket = var1;
   }

   @Throws(java/io/IOException::class)
   public override fun intercept(chain: Chain): Response {
      var var12: RealInterceptorChain = var1 as RealInterceptorChain;
      var var9: Exchange = (var1 as RealInterceptorChain).getExchange$okhttp();
      var var10: Request = var12.getRequest$okhttp();
      var var11: RequestBody = var10.body();
      var var5: Long = System.currentTimeMillis();
      var9.writeRequestHeaders(var10);
      var var13: Response.Builder = null as Response.Builder;
      var var2: Boolean;
      var var7: Response.Builder;
      if (HttpMethod.permitsRequestBody(var10.method()) && var11 != null) {
         var var3: Boolean;
         if (StringsKt.equals("100-continue", var10.header("Expect"), true)) {
            var9.flushRequest();
            var13 = var9.readResponseHeaders(true);
            var9.responseHeadersStart();
            var3 = false;
         } else {
            var3 = true;
         }

         if (var13 == null) {
            if (var11.isDuplex()) {
               var9.flushRequest();
               var11.writeTo(Okio.buffer(var9.createRequestBody(var10, true)));
               var7 = var13;
               var2 = var3;
            } else {
               var var22: BufferedSink = Okio.buffer(var9.createRequestBody(var10, false));
               var11.writeTo(var22);
               var22.close();
               var7 = var13;
               var2 = var3;
            }
         } else {
            var9.noRequestBody();
            var7 = var13;
            var2 = var3;
            if (!var9.getConnection$okhttp().isMultiplexed$okhttp()) {
               var9.noNewExchangesOnConnection();
               var7 = var13;
               var2 = var3;
            }
         }
      } else {
         var9.noRequestBody();
         var2 = 1;
         var7 = var13;
      }

      if (var11 == null || !var11.isDuplex()) {
         var9.finishRequest();
      }

      var var14: Response.Builder = var7;
      var var20: Boolean = (boolean)var2;
      if (var7 == null) {
         var7 = var9.readResponseHeaders(false);
         var14 = var7;
         var20 = (boolean)var2;
         if (var2) {
            var9.responseHeadersStart();
            var20 = false;
            var14 = var7;
         }
      }

      var var15: Response = var14.request(var10)
         .handshake(var9.getConnection$okhttp().handshake())
         .sentRequestAtMillis(var5)
         .receivedResponseAtMillis(System.currentTimeMillis())
         .build();
      var var4: Int = var15.code();
      var2 = var4;
      if (var4 == 100) {
         var var16: Response.Builder = var9.readResponseHeaders(false);
         if (var20) {
            var9.responseHeadersStart();
         }

         var15 = var16.request(var10)
            .handshake(var9.getConnection$okhttp().handshake())
            .sentRequestAtMillis(var5)
            .receivedResponseAtMillis(System.currentTimeMillis())
            .build();
         var2 = var15.code();
      }

      var9.responseHeadersEnd(var15);
      var var17: Response;
      if (this.forWebSocket && var2 == 101) {
         var17 = var15.newBuilder().body(Util.EMPTY_RESPONSE).build();
      } else {
         var17 = var15.newBuilder().body(var9.openResponseBody(var15)).build();
      }

      if (StringsKt.equals("close", var17.request().header("Connection"), true)
         || StringsKt.equals("close", Response.header$default(var17, "Connection", null, 2, null), true)) {
         var9.noNewExchangesOnConnection();
      }

      if (var2 == 204 || var2 == 205) {
         var var24: ResponseBody = var17.body();
         if (var24 != null) {
            var5 = var24.contentLength();
         } else {
            var5 = -1L;
         }

         if (var5 > 0L) {
            var var25: StringBuilder = new StringBuilder();
            var25.append("HTTP ");
            var25.append(var2);
            var25.append(" had non-zero Content-Length: ");
            var var26: ResponseBody = var17.body();
            var var18: java.lang.Long = null;
            if (var26 != null) {
               var18 = var26.contentLength();
            }

            var25.append(var18);
            throw (new ProtocolException(var25.toString())) as java.lang.Throwable;
         }
      }

      return var17;
   }
}
