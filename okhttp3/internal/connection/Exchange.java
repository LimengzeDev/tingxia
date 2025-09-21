package okhttp3.internal.connection

import java.io.IOException
import java.net.ProtocolException
import okhttp3.EventListener
import okhttp3.Headers
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.Response.Builder
import okhttp3.internal.http.ExchangeCodec
import okhttp3.internal.http.RealResponseBody
import okhttp3.internal.ws.RealWebSocket.Streams
import okio.Buffer
import okio.ForwardingSink
import okio.ForwardingSource
import okio.Okio
import okio.Sink
import okio.Source

class Exchange(call: RealCall, eventListener: EventListener, finder: ExchangeFinder, codec: ExchangeCodec) {
   internal final val call: RealCall
   private final val codec: ExchangeCodec
   internal final val connection: RealConnection
   internal final val eventListener: EventListener
   internal final val finder: ExchangeFinder
   internal final val isCoalescedConnection: Boolean
      internal final get() {
         return this.finder.getAddress$okhttp().url().host() == this.connection.route().address().url().host() xor true;
      }

   internal final var isDuplex: Boolean
      private set

   init {
      this.call = var1;
      this.eventListener = var2;
      this.finder = var3;
      this.codec = var4;
      this.connection = var4.getConnection();
   }

   private fun trackFailure(e: IOException) {
      this.finder.trackFailure(var1);
      this.codec.getConnection().trackFailure$okhttp(this.call, var1);
   }

   public fun <E : IOException?> bodyComplete(bytesRead: Long, responseDone: Boolean, requestDone: Boolean, e: E): E {
      if (var5 != null) {
         this.trackFailure(var5);
      }

      if (var4) {
         if (var5 != null) {
            this.eventListener.requestFailed(this.call, var5);
         } else {
            this.eventListener.requestBodyEnd(this.call, var1);
         }
      }

      if (var3) {
         if (var5 != null) {
            this.eventListener.responseFailed(this.call, var5);
         } else {
            this.eventListener.responseBodyEnd(this.call, var1);
         }
      }

      return (E)this.call.messageDone$okhttp(this, var4, var3, var5);
   }

   public fun cancel() {
      this.codec.cancel();
   }

   @Throws(java/io/IOException::class)
   public fun createRequestBody(request: Request, duplex: Boolean): Sink {
      this.isDuplex = var2;
      var var5: RequestBody = var1.body();
      var var3: Long = var5.contentLength();
      this.eventListener.requestBodyStart(this.call);
      return new Exchange.RequestBodySink(this, (long)this.codec.createRequestBody(var1, var3), var3);
   }

   public fun detachWithViolence() {
      this.codec.cancel();
      this.call.messageDone$okhttp(this, true, true, null);
   }

   @Throws(java/io/IOException::class)
   public fun finishRequest() {
      try {
         this.codec.finishRequest();
      } catch (IOException var2) {
         this.eventListener.requestFailed(this.call, var2);
         this.trackFailure(var2);
         throw var2 as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public fun flushRequest() {
      try {
         this.codec.flushRequest();
      } catch (IOException var2) {
         this.eventListener.requestFailed(this.call, var2);
         this.trackFailure(var2);
         throw var2 as java.lang.Throwable;
      }
   }

   @Throws(java/net/SocketException::class)
   public fun newWebSocketStreams(): Streams {
      this.call.timeoutEarlyExit();
      return this.codec.getConnection().newWebSocketStreams$okhttp(this);
   }

   public fun noNewExchangesOnConnection() {
      this.codec.getConnection().noNewExchanges$okhttp();
   }

   public fun noRequestBody() {
      this.call.messageDone$okhttp(this, true, false, null);
   }

   @Throws(java/io/IOException::class)
   public fun openResponseBody(response: Response): ResponseBody {
      try {
         var var4: java.lang.String = Response.header$default(var1, "Content-Type", null, 2, null);
         var var2: Long = this.codec.reportedContentLength(var1);
         return new RealResponseBody(var4, var2, Okio.buffer(new Exchange.ResponseBodySource(this, (long)this.codec.openResponseBodySource(var1), var2)));
      } catch (IOException var6) {
         this.eventListener.responseFailed(this.call, var6);
         this.trackFailure(var6);
         throw var6 as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public fun readResponseHeaders(expectContinue: Boolean): Builder? {
      var var10000: IOException;
      label24: {
         var var2: Response.Builder;
         try {
            var2 = this.codec.readResponseHeaders(var1);
         } catch (IOException var4) {
            var10000 = var4;
            break label24;
         }

         if (var2 == null) {
            return var2;
         }

         try {
            var2.initExchange$okhttp(this);
            return var2;
         } catch (IOException var3) {
            var10000 = var3;
         }
      }

      this.eventListener.responseFailed(this.call, var10000);
      this.trackFailure(var10000);
      throw var10000 as java.lang.Throwable;
   }

   public fun responseHeadersEnd(response: Response) {
      this.eventListener.responseHeadersEnd(this.call, var1);
   }

   public fun responseHeadersStart() {
      this.eventListener.responseHeadersStart(this.call);
   }

   @Throws(java/io/IOException::class)
   public fun trailers(): Headers {
      return this.codec.trailers();
   }

   public fun webSocketUpgradeFailed() {
      this.bodyComplete(-1L, true, true, null);
   }

   @Throws(java/io/IOException::class)
   public fun writeRequestHeaders(request: Request) {
      try {
         this.eventListener.requestHeadersStart(this.call);
         this.codec.writeRequestHeaders(var1);
         this.eventListener.requestHeadersEnd(this.call, var1);
      } catch (IOException var2) {
         this.eventListener.requestFailed(this.call, var2);
         this.trackFailure(var2);
         throw var2 as java.lang.Throwable;
      }
   }

   private inner class RequestBodySink(delegate: Sink, contentLength: Long) : ForwardingSink(var2) {
      Exchange this$0;

      private final var bytesReceived: Long
      private final var closed: Boolean
      private final var completed: Boolean
      private final val contentLength: Long

      init {
         this.this$0 = var1;
         this.contentLength = var3;
      }

      private fun <E : IOException?> complete(e: E): E {
         if (this.completed) {
            return (E)var1;
         } else {
            this.completed = true;
            return (E)this.this$0.bodyComplete(this.bytesReceived, false, true, var1);
         }
      }

      @Throws(java/io/IOException::class)
      public override fun close() {
         if (!this.closed) {
            this.closed = true;
            if (this.contentLength != -1L && this.bytesReceived != this.contentLength) {
               throw (new ProtocolException("unexpected end of stream")) as java.lang.Throwable;
            } else {
               try {
                  super.close();
                  this.complete(null);
               } catch (IOException var4) {
                  throw this.complete(var4) as java.lang.Throwable;
               }
            }
         }
      }

      @Throws(java/io/IOException::class)
      public override fun flush() {
         try {
            super.flush();
         } catch (IOException var2) {
            throw this.complete(var2) as java.lang.Throwable;
         }
      }

      @Throws(java/io/IOException::class)
      public override fun write(source: Buffer, byteCount: Long) {
         if (this.closed xor true) {
            if (this.contentLength != -1L && this.bytesReceived + var2 > this.contentLength) {
               var var7: StringBuilder = new StringBuilder();
               var7.append("expected ");
               var7.append(this.contentLength);
               var7.append(" bytes but received ");
               var7.append(this.bytesReceived + var2);
               throw (new ProtocolException(var7.toString())) as java.lang.Throwable;
            } else {
               try {
                  super.write(var1, var2);
                  this.bytesReceived += var2;
               } catch (IOException var6) {
                  throw this.complete(var6) as java.lang.Throwable;
               }
            }
         } else {
            throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
         }
      }
   }

   internal inner class ResponseBodySource(delegate: Source, contentLength: Long) : ForwardingSource(var2) {
      Exchange this$0;

      private final var bytesReceived: Long
      private final var closed: Boolean
      private final var completed: Boolean
      private final val contentLength: Long
      private final var invokeStartEvent: Boolean

      init {
         this.this$0 = var1;
         this.contentLength = var3;
         this.invokeStartEvent = true;
         if (var3 == 0L) {
            this.complete(null);
         }
      }

      @Throws(java/io/IOException::class)
      public override fun close() {
         if (!this.closed) {
            this.closed = true;

            try {
               super.close();
               this.complete(null);
            } catch (IOException var2) {
               throw this.complete(var2) as java.lang.Throwable;
            }
         }
      }

      public fun <E : IOException?> complete(e: E): E {
         if (this.completed) {
            return (E)var1;
         } else {
            this.completed = true;
            if (var1 == null && this.invokeStartEvent) {
               this.invokeStartEvent = false;
               this.this$0.getEventListener$okhttp().responseBodyStart(this.this$0.getCall$okhttp());
            }

            return (E)this.this$0.bodyComplete(this.bytesReceived, true, false, var1);
         }
      }

      @Throws(java/io/IOException::class)
      public override fun read(sink: Buffer, byteCount: Long): Long {
         if (this.closed xor true) {
            var var10000: IOException;
            label57: {
               var var4: Long;
               try {
                  var4 = this.delegate().read(var1, var2);
                  if (this.invokeStartEvent) {
                     this.invokeStartEvent = false;
                     this.this$0.getEventListener$okhttp().responseBodyStart(this.this$0.getCall$okhttp());
                  }
               } catch (IOException var14) {
                  var10000 = var14;
                  break label57;
               }

               if (var4 == -1L) {
                  try {
                     this.complete(null);
                     return -1L;
                  } catch (IOException var9) {
                     var10000 = var9;
                  }
               } else {
                  label61: {
                     var var6: Long;
                     try {
                        var6 = this.bytesReceived + var4;
                        var2 = this.contentLength;
                     } catch (IOException var13) {
                        var10000 = var13;
                        break label61;
                     }

                     if (var2 != -1L && var6 > var2) {
                        try {
                           var var8: StringBuilder = new StringBuilder();
                           var8.append("expected ");
                           var8.append(this.contentLength);
                           var8.append(" bytes but received ");
                           var8.append(var6);
                           throw (new ProtocolException(var8.toString())) as java.lang.Throwable;
                        } catch (IOException var10) {
                           var10000 = var10;
                        }
                     } else {
                        label62: {
                           try {
                              this.bytesReceived = var6;
                           } catch (IOException var12) {
                              var10000 = var12;
                              break label62;
                           }

                           if (var6 == var2) {
                              try {
                                 this.complete(null);
                              } catch (IOException var11) {
                                 var10000 = var11;
                                 break label62;
                              }
                           }

                           return var4;
                        }
                     }
                  }
               }
            }

            throw this.complete(var10000) as java.lang.Throwable;
         } else {
            throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
         }
      }
   }
}
