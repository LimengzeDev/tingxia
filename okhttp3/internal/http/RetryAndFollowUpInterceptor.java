package okhttp3.internal.http

import java.io.FileNotFoundException
import java.io.IOException
import java.io.InterruptedIOException
import java.net.ProtocolException
import java.net.SocketTimeoutException
import java.net.Proxy.Type
import java.security.cert.CertificateException
import javax.net.ssl.SSLHandshakeException
import javax.net.ssl.SSLPeerUnverifiedException
import okhttp3.HttpUrl
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.Route
import okhttp3.Interceptor.Chain
import okhttp3.internal.Util
import okhttp3.internal.connection.Exchange
import okhttp3.internal.connection.RealCall
import okhttp3.internal.connection.RealConnection

class RetryAndFollowUpInterceptor(client: OkHttpClient) : Interceptor {
   @JvmStatic
   public RetryAndFollowUpInterceptor.Companion Companion = new RetryAndFollowUpInterceptor.Companion(null);
   @JvmStatic
   private int MAX_FOLLOW_UPS = 20;

   private final val client: OkHttpClient

   init {
      this.client = var1;
   }

   private fun buildRedirectRequest(userResponse: Response, method: String): Request? {
      var var5: Boolean = this.client.followRedirects();
      var var6: RequestBody = null;
      if (!var5) {
         return null;
      } else {
         var var7: java.lang.String = Response.header$default(var1, "Location", null, 2, null);
         if (var7 != null) {
            var var8: HttpUrl = var1.request().url().resolve(var7);
            if (var8 != null) {
               if (!(var8.scheme() == var1.request().url().scheme()) && !this.client.followSslRedirects()) {
                  return null;
               }

               var var9: Request.Builder = var1.request().newBuilder();
               if (HttpMethod.permitsRequestBody(var2)) {
                  var var4: Int = var1.code();
                  var var3: Boolean;
                  if (!HttpMethod.INSTANCE.redirectsWithBody(var2) && var4 != 308 && var4 != 307) {
                     var3 = false;
                  } else {
                     var3 = true;
                  }

                  if (HttpMethod.INSTANCE.redirectsToGet(var2) && var4 != 308 && var4 != 307) {
                     var9.method("GET", null);
                  } else {
                     if (var3) {
                        var6 = var1.request().body();
                     }

                     var9.method(var2, var6);
                  }

                  if (!var3) {
                     var9.removeHeader("Transfer-Encoding");
                     var9.removeHeader("Content-Length");
                     var9.removeHeader("Content-Type");
                  }
               }

               if (!Util.canReuseConnectionFor(var1.request().url(), var8)) {
                  var9.removeHeader("Authorization");
               }

               return var9.url(var8).build();
            }
         }

         return null;
      }
   }

   @Throws(java/io/IOException::class)
   private fun followUpRequest(userResponse: Response, exchange: Exchange?): Request? {
      var var9: Route;
      label88: {
         if (var2 != null) {
            var var4: RealConnection = var2.getConnection$okhttp();
            if (var4 != null) {
               var9 = var4.route();
               break label88;
            }
         }

         var9 = null;
      }

      var var3: Int = var1.code();
      var var5: java.lang.String = var1.request().method();
      if (var3 == 307 || var3 == 308) {
         return this.buildRedirectRequest(var1, var5);
      } else if (var3 == 401) {
         return this.client.authenticator().authenticate(var9, var1);
      } else if (var3 == 421) {
         var var10: RequestBody = var1.request().body();
         if (var10 != null && var10.isOneShot()) {
            return null;
         } else if (var2 != null && var2.isCoalescedConnection$okhttp()) {
            var2.getConnection$okhttp().noCoalescedConnections$okhttp();
            return var1.request();
         } else {
            return null;
         }
      } else if (var3 == 503) {
         var var8: Response = var1.priorResponse();
         if (var8 != null && var8.code() == 503) {
            return null;
         } else {
            return if (this.retryAfter(var1, Integer.MAX_VALUE) == 0) var1.request() else null;
         }
      } else if (var3 == 407) {
         if (var9.proxy().type() === Type.HTTP) {
            return this.client.proxyAuthenticator().authenticate(var9, var1);
         } else {
            throw (new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy")) as java.lang.Throwable;
         }
      } else if (var3 == 408) {
         if (!this.client.retryOnConnectionFailure()) {
            return null;
         } else {
            var var6: RequestBody = var1.request().body();
            if (var6 != null && var6.isOneShot()) {
               return null;
            } else {
               var var7: Response = var1.priorResponse();
               if (var7 != null && var7.code() == 408) {
                  return null;
               } else {
                  return if (this.retryAfter(var1, 0) > 0) null else var1.request();
               }
            }
         }
      } else {
         switch (var3) {
            case 300:
            case 301:
            case 302:
            case 303:
               return this.buildRedirectRequest(var1, var5);
            default:
               return null;
         }
      }
   }

   private fun isRecoverable(e: IOException, requestSendStarted: Boolean): Boolean {
      if (var1 is ProtocolException) {
         return false;
      } else if (var1 is InterruptedIOException) {
         var var5: Boolean = false;
         if (var1 is SocketTimeoutException) {
            var5 = false;
            if (!var2) {
               var5 = true;
            }
         }

         return var5;
      } else if (var1 is SSLHandshakeException && var1.getCause() is CertificateException) {
         return false;
      } else {
         return var1 !is SSLPeerUnverifiedException;
      }
   }

   private fun recover(e: IOException, call: RealCall, userRequest: Request, requestSendStarted: Boolean): Boolean {
      if (!this.client.retryOnConnectionFailure()) {
         return false;
      } else if (var4 && this.requestIsOneShot(var1, var3)) {
         return false;
      } else if (!this.isRecoverable(var1, var4)) {
         return false;
      } else {
         return var2.retryAfterFailure();
      }
   }

   private fun requestIsOneShot(e: IOException, userRequest: Request): Boolean {
      var var4: RequestBody = var2.body();
      var var3: Boolean;
      if ((var4 == null || !var4.isOneShot()) && var1 !is FileNotFoundException) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   private fun retryAfter(userResponse: Response, defaultDelay: Int): Int {
      var var3: java.lang.String = Response.header$default(var1, "Retry-After", null, 2, null);
      if (var3 != null) {
         if (new Regex("\\d+").matches(var3)) {
            var var5: Int = Integer.valueOf(var3);
            return var5;
         } else {
            return Integer.MAX_VALUE;
         }
      } else {
         return var2;
      }
   }

   @Throws(java/io/IOException::class)
   public override fun intercept(chain: Chain): Response {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc_w "chain"
      // 004: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 007: aload 1
      // 008: checkcast okhttp3/internal/http/RealInterceptorChain
      // 00b: astore 9
      // 00d: aload 9
      // 00f: invokevirtual okhttp3/internal/http/RealInterceptorChain.getRequest$okhttp ()Lokhttp3/Request;
      // 012: astore 6
      // 014: aload 9
      // 016: invokevirtual okhttp3/internal/http/RealInterceptorChain.getCall$okhttp ()Lokhttp3/internal/connection/RealCall;
      // 019: astore 8
      // 01b: aconst_null
      // 01c: checkcast okhttp3/Response
      // 01f: astore 5
      // 021: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
      // 024: astore 4
      // 026: bipush 1
      // 027: istore 3
      // 028: bipush 0
      // 029: istore 2
      // 02a: aload 8
      // 02c: aload 6
      // 02e: iload 3
      // 02f: invokevirtual okhttp3/internal/connection/RealCall.enterNetworkInterceptorExchange (Lokhttp3/Request;Z)V
      // 032: aload 8
      // 034: invokevirtual okhttp3/internal/connection/RealCall.isCanceled ()Z
      // 037: istore 3
      // 038: iload 3
      // 039: ifne 172
      // 03c: aload 9
      // 03e: aload 6
      // 040: invokevirtual okhttp3/internal/http/RealInterceptorChain.proceed (Lokhttp3/Request;)Lokhttp3/Response;
      // 043: astore 7
      // 045: aload 7
      // 047: astore 1
      // 048: aload 5
      // 04a: ifnull 065
      // 04d: aload 7
      // 04f: invokevirtual okhttp3/Response.newBuilder ()Lokhttp3/Response$Builder;
      // 052: aload 5
      // 054: invokevirtual okhttp3/Response.newBuilder ()Lokhttp3/Response$Builder;
      // 057: aconst_null
      // 058: invokevirtual okhttp3/Response$Builder.body (Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;
      // 05b: invokevirtual okhttp3/Response$Builder.build ()Lokhttp3/Response;
      // 05e: invokevirtual okhttp3/Response$Builder.priorResponse (Lokhttp3/Response;)Lokhttp3/Response$Builder;
      // 061: invokevirtual okhttp3/Response$Builder.build ()Lokhttp3/Response;
      // 064: astore 1
      // 065: aload 8
      // 067: invokevirtual okhttp3/internal/connection/RealCall.getInterceptorScopedExchange$okhttp ()Lokhttp3/internal/connection/Exchange;
      // 06a: astore 5
      // 06c: aload 0
      // 06d: aload 1
      // 06e: aload 5
      // 070: invokespecial okhttp3/internal/http/RetryAndFollowUpInterceptor.followUpRequest (Lokhttp3/Response;Lokhttp3/internal/connection/Exchange;)Lokhttp3/Request;
      // 073: astore 6
      // 075: aload 6
      // 077: ifnonnull 094
      // 07a: aload 5
      // 07c: ifnull 08c
      // 07f: aload 5
      // 081: invokevirtual okhttp3/internal/connection/Exchange.isDuplex$okhttp ()Z
      // 084: ifeq 08c
      // 087: aload 8
      // 089: invokevirtual okhttp3/internal/connection/RealCall.timeoutEarlyExit ()V
      // 08c: aload 8
      // 08e: bipush 0
      // 08f: invokevirtual okhttp3/internal/connection/RealCall.exitNetworkInterceptorExchange$okhttp (Z)V
      // 092: aload 1
      // 093: areturn
      // 094: aload 6
      // 096: invokevirtual okhttp3/Request.body ()Lokhttp3/RequestBody;
      // 099: astore 5
      // 09b: aload 5
      // 09d: ifnull 0b2
      // 0a0: aload 5
      // 0a2: invokevirtual okhttp3/RequestBody.isOneShot ()Z
      // 0a5: istore 3
      // 0a6: iload 3
      // 0a7: ifeq 0b2
      // 0aa: aload 8
      // 0ac: bipush 0
      // 0ad: invokevirtual okhttp3/internal/connection/RealCall.exitNetworkInterceptorExchange$okhttp (Z)V
      // 0b0: aload 1
      // 0b1: areturn
      // 0b2: aload 1
      // 0b3: invokevirtual okhttp3/Response.body ()Lokhttp3/ResponseBody;
      // 0b6: astore 5
      // 0b8: aload 5
      // 0ba: ifnull 0c5
      // 0bd: aload 5
      // 0bf: checkcast java/io/Closeable
      // 0c2: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 0c5: iinc 2 1
      // 0c8: iload 2
      // 0c9: bipush 20
      // 0cb: if_icmpgt 0dc
      // 0ce: aload 8
      // 0d0: bipush 1
      // 0d1: invokevirtual okhttp3/internal/connection/RealCall.exitNetworkInterceptorExchange$okhttp (Z)V
      // 0d4: bipush 1
      // 0d5: istore 3
      // 0d6: aload 1
      // 0d7: astore 5
      // 0d9: goto 02a
      // 0dc: new java/net/ProtocolException
      // 0df: astore 4
      // 0e1: new java/lang/StringBuilder
      // 0e4: astore 1
      // 0e5: aload 1
      // 0e6: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e9: aload 1
      // 0ea: ldc_w "Too many follow-up requests: "
      // 0ed: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f0: pop
      // 0f1: aload 1
      // 0f2: iload 2
      // 0f3: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0f6: pop
      // 0f7: aload 4
      // 0f9: aload 1
      // 0fa: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0fd: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 100: aload 4
      // 102: checkcast java/lang/Throwable
      // 105: athrow
      // 106: astore 1
      // 107: aload 1
      // 108: instanceof okhttp3/internal/http2/ConnectionShutdownException
      // 10b: ifne 113
      // 10e: bipush 1
      // 10f: istore 3
      // 110: goto 115
      // 113: bipush 0
      // 114: istore 3
      // 115: aload 0
      // 116: aload 1
      // 117: aload 8
      // 119: aload 6
      // 11b: iload 3
      // 11c: invokespecial okhttp3/internal/http/RetryAndFollowUpInterceptor.recover (Ljava/io/IOException;Lokhttp3/internal/connection/RealCall;Lokhttp3/Request;Z)Z
      // 11f: ifeq 12f
      // 122: aload 4
      // 124: checkcast java/util/Collection
      // 127: aload 1
      // 128: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
      // 12b: astore 1
      // 12c: goto 157
      // 12f: aload 1
      // 130: checkcast java/lang/Exception
      // 133: aload 4
      // 135: invokestatic okhttp3/internal/Util.withSuppressed (Ljava/lang/Exception;Ljava/util/List;)Ljava/lang/Throwable;
      // 138: athrow
      // 139: astore 1
      // 13a: aload 0
      // 13b: aload 1
      // 13c: invokevirtual okhttp3/internal/connection/RouteException.getLastConnectException ()Ljava/io/IOException;
      // 13f: aload 8
      // 141: aload 6
      // 143: bipush 0
      // 144: invokespecial okhttp3/internal/http/RetryAndFollowUpInterceptor.recover (Ljava/io/IOException;Lokhttp3/internal/connection/RealCall;Lokhttp3/Request;Z)Z
      // 147: ifeq 165
      // 14a: aload 4
      // 14c: checkcast java/util/Collection
      // 14f: aload 1
      // 150: invokevirtual okhttp3/internal/connection/RouteException.getFirstConnectException ()Ljava/io/IOException;
      // 153: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
      // 156: astore 1
      // 157: aload 8
      // 159: bipush 1
      // 15a: invokevirtual okhttp3/internal/connection/RealCall.exitNetworkInterceptorExchange$okhttp (Z)V
      // 15d: bipush 0
      // 15e: istore 3
      // 15f: aload 1
      // 160: astore 4
      // 162: goto 02a
      // 165: aload 1
      // 166: invokevirtual okhttp3/internal/connection/RouteException.getFirstConnectException ()Ljava/io/IOException;
      // 169: checkcast java/lang/Exception
      // 16c: aload 4
      // 16e: invokestatic okhttp3/internal/Util.withSuppressed (Ljava/lang/Exception;Ljava/util/List;)Ljava/lang/Throwable;
      // 171: athrow
      // 172: new java/io/IOException
      // 175: astore 1
      // 176: aload 1
      // 177: ldc_w "Canceled"
      // 17a: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 17d: aload 1
      // 17e: checkcast java/lang/Throwable
      // 181: athrow
      // 182: astore 1
      // 183: aload 8
      // 185: bipush 1
      // 186: invokevirtual okhttp3/internal/connection/RealCall.exitNetworkInterceptorExchange$okhttp (Z)V
      // 189: aload 1
      // 18a: athrow
   }

   companion object Companion private constructor() {
      private const val MAX_FOLLOW_UPS: Int

   }
}
