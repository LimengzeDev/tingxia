package okhttp3.internal.cache

import java.io.IOException
import java.util.concurrent.TimeUnit
import okhttp3.Cache
import okhttp3.Call
import okhttp3.EventListener
import okhttp3.Headers
import okhttp3.Interceptor
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.Interceptor.Chain
import okhttp3.internal.Util
import okhttp3.internal.connection.RealCall
import okhttp3.internal.http.HttpHeaders
import okhttp3.internal.http.HttpMethod
import okhttp3.internal.http.RealResponseBody
import okio.Buffer
import okio.BufferedSink
import okio.BufferedSource
import okio.Okio
import okio.Sink
import okio.Source
import okio.Timeout

class CacheInterceptor(cache: Cache?) : Interceptor {
   @JvmStatic
   public CacheInterceptor.Companion Companion = new CacheInterceptor.Companion(null);

   internal final val cache: Cache?

   init {
      this.cache = var1;
   }

   @Throws(java/io/IOException::class)
   private fun cacheWritingResponse(cacheRequest: CacheRequest?, response: Response): Response {
      if (var1 == null) {
         return var2;
      } else {
         var var6: Sink = var1.body();
         var var5: ResponseBody = var2.body();
         return var2.newBuilder()
            .body(
               new RealResponseBody(
                  Response.header$default(var2, "Content-Type", null, 2, null),
                  var2.body().contentLength(),
                  Okio.buffer(new Source(var5.source(), var1, Okio.buffer(var6)) {
                     final BufferedSink $cacheBody;
                     final CacheRequest $cacheRequest;
                     final BufferedSource $source;
                     private boolean cacheRequestClosed;

                     {
                        this.$source = var1;
                        this.$cacheRequest = var2;
                        this.$cacheBody = var3;
                     }

                     @Override
                     public void close() throws IOException {
                        if (!this.cacheRequestClosed && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                           this.cacheRequestClosed = true;
                           this.$cacheRequest.abort();
                        }

                        this.$source.close();
                     }

                     @Override
                     public long read(Buffer var1, long var2) throws IOException {
                        try {
                           var2 = this.$source.read(var1, var2);
                        } catch (IOException var4) {
                           if (!this.cacheRequestClosed) {
                              this.cacheRequestClosed = true;
                              this.$cacheRequest.abort();
                           }

                           throw var4 as java.lang.Throwable;
                        }

                        if (var2 == -1L) {
                           if (!this.cacheRequestClosed) {
                              this.cacheRequestClosed = true;
                              this.$cacheBody.close();
                           }

                           return -1L;
                        } else {
                           var1.copyTo(this.$cacheBody.getBuffer(), var1.size() - var2, var2);
                           this.$cacheBody.emitCompleteSegments();
                           return var2;
                        }
                     }

                     @Override
                     public Timeout timeout() {
                        return this.$source.timeout();
                     }
                  })
               )
            )
            .build();
      }
   }

   @Throws(java/io/IOException::class)
   public override fun intercept(chain: Chain): Response {
      var var4: Call = var1.call();
      var var3: Response;
      if (this.cache != null) {
         var3 = this.cache.get$okhttp(var1.request());
      } else {
         var3 = null;
      }

      var var7: CacheStrategy = new CacheStrategy.Factory(System.currentTimeMillis(), var1.request(), var3).compute();
      var var6: Request = var7.getNetworkRequest();
      var var5: Response = var7.getCacheResponse();
      if (this.cache != null) {
         this.cache.trackResponse$okhttp(var7);
      }

      var var20: Call;
      if (var4 !is RealCall) {
         var20 = null;
      } else {
         var20 = var4;
      }

      label102: {
         var var21: RealCall = var20 as RealCall;
         if (var20 as RealCall != null) {
            var22 = var21.getEventListener$okhttp();
            if (var22 != null) {
               break label102;
            }
         }

         var22 = EventListener.NONE;
      }

      if (var3 != null && var5 == null) {
         var var30: ResponseBody = var3.body();
         if (var30 != null) {
            Util.closeQuietly(var30);
         }
      }

      if (var6 == null && var5 == null) {
         var var18: Response = new Response.Builder()
            .request(var1.request())
            .protocol(Protocol.HTTP_1_1)
            .code(504)
            .message("Unsatisfiable Request (only-if-cached)")
            .body(Util.EMPTY_RESPONSE)
            .sentRequestAtMillis(-1L)
            .receivedResponseAtMillis(System.currentTimeMillis())
            .build();
         var22.satisfactionFailure(var4, var18);
         return var18;
      } else if (var6 == null) {
         var var17: Response = var5.newBuilder().cacheResponse(CacheInterceptor.Companion.access$stripBody(Companion, var5)).build();
         var22.cacheHit(var4, var17);
         return var17;
      } else {
         label163: {
            if (var5 != null) {
               var22.cacheConditionalHit(var4, var5);
            } else if (this.cache != null) {
               var22.cacheMiss(var4);
            }

            var var31: Response = null as Response;

            try {
               ;
            } catch (java.lang.Throwable var9) {
               if (var3 != null) {
                  var var23: ResponseBody = var3.body();
                  if (var23 != null) {
                     Util.closeQuietly(var23);
                  }
               }
            }

            if (var1 == null && var3 != null) {
               var var24: ResponseBody = var3.body();
               if (var24 != null) {
                  Util.closeQuietly(var24);
               }
            }

            if (var5 != null) {
               if (var1 != null && var1.code() == 304) {
                  var var29: Response.Builder = var5.newBuilder();
                  var var27: CacheInterceptor.Companion = Companion;
                  var3 = var29.headers(CacheInterceptor.Companion.access$combine(Companion, var5.headers(), var1.headers()))
                     .sentRequestAtMillis(var1.sentRequestAtMillis())
                     .receivedResponseAtMillis(var1.receivedResponseAtMillis())
                     .cacheResponse(CacheInterceptor.Companion.access$stripBody(var27, var5))
                     .networkResponse(CacheInterceptor.Companion.access$stripBody(var27, var1))
                     .build();
                  var var15: ResponseBody = var1.body();
                  var15.close();
                  var var16: Cache = this.cache;
                  var16.trackConditionalCacheHit$okhttp();
                  this.cache.update$okhttp(var5, var3);
                  var22.cacheHit(var4, var3);
                  return var3;
               }

               var var25: ResponseBody = var5.body();
               if (var25 != null) {
                  Util.closeQuietly(var25);
               }
            }

            var var26: Response.Builder = var1.newBuilder();
            var var32: CacheInterceptor.Companion = Companion;
            var var13: Response = var26.cacheResponse(CacheInterceptor.Companion.access$stripBody(Companion, var5))
               .networkResponse(CacheInterceptor.Companion.access$stripBody(var32, var1))
               .build();
            if (this.cache != null) {
               if (HttpHeaders.promisesBody(var13) && CacheStrategy.Companion.isCacheable(var13, var6)) {
                  var var14: Response = this.cacheWritingResponse(this.cache.put$okhttp(var13), var13);
                  if (var5 != null) {
                     var22.cacheMiss(var4);
                  }

                  return var14;
               }

               if (HttpMethod.INSTANCE.invalidatesCache(var6.method())) {
                  try {
                     this.cache.remove$okhttp(var6);
                  } catch (IOException var8) {
                  }
               }
            }

            return var13;
         }
      }
   }

   companion object Companion private constructor() {
      private fun combine(cachedHeaders: Headers, networkHeaders: Headers): Headers {
         var var6: Headers.Builder = new Headers.Builder();
         var var5: Int = var1.size();

         for (int var3 = 0; var3 < var5; var3++) {
            var var7: java.lang.String = var1.name(var3);
            var var8: java.lang.String = var1.value(var3);
            if ((!StringsKt.equals("Warning", var7, true) || !StringsKt.startsWith$default(var8, "1", false, 2, null))
               && (this.isContentSpecificHeader(var7) || !this.isEndToEnd(var7) || var2.get(var7) == null)) {
               var6.addLenient$okhttp(var7, var8);
            }
         }

         var5 = var2.size();

         for (int var11 = 0; var11 < var5; var11++) {
            var var10: java.lang.String = var2.name(var11);
            if (!this.isContentSpecificHeader(var10) && this.isEndToEnd(var10)) {
               var6.addLenient$okhttp(var10, var2.value(var11));
            }
         }

         return var6.build();
      }

      private fun isContentSpecificHeader(fieldName: String): Boolean {
         var var2: Boolean = true;
         if (!StringsKt.equals("Content-Length", var1, true)) {
            var2 = true;
            if (!StringsKt.equals("Content-Encoding", var1, true)) {
               if (StringsKt.equals("Content-Type", var1, true)) {
                  var2 = true;
               } else {
                  var2 = false;
               }
            }
         }

         return var2;
      }

      private fun isEndToEnd(fieldName: String): Boolean {
         var var2: Boolean = true;
         if (StringsKt.equals("Connection", var1, true)
            || StringsKt.equals("Keep-Alive", var1, true)
            || StringsKt.equals("Proxy-Authenticate", var1, true)
            || StringsKt.equals("Proxy-Authorization", var1, true)
            || StringsKt.equals("TE", var1, true)
            || StringsKt.equals("Trailers", var1, true)
            || StringsKt.equals("Transfer-Encoding", var1, true)
            || StringsKt.equals("Upgrade", var1, true)) {
            var2 = false;
         }

         return var2;
      }

      private fun stripBody(response: Response?): Response? {
         var var3: ResponseBody;
         if (var1 != null) {
            var3 = var1.body();
         } else {
            var3 = null;
         }

         var var2: Response = var1;
         if (var3 != null) {
            var2 = var1.newBuilder().body(null).build();
         }

         return var2;
      }
   }
}
