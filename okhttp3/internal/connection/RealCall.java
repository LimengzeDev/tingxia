package okhttp3.internal.connection

import java.io.IOException
import java.io.InterruptedIOException
import java.lang.ref.Reference
import java.lang.ref.WeakReference
import java.net.Socket
import java.util.concurrent.ExecutorService
import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLSocketFactory
import okhttp3.Address
import okhttp3.Call
import okhttp3.Callback
import okhttp3.CertificatePinner
import okhttp3.Dispatcher
import okhttp3.EventListener
import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.internal.Util
import okhttp3.internal.http.RealInterceptorChain
import okhttp3.internal.platform.Platform
import okio.AsyncTimeout

class RealCall(client: OkHttpClient, originalRequest: Request, forWebSocket: Boolean) : Call {
   private final var callStackTrace: Any?
   private final var canceled: Boolean
   public final val client: OkHttpClient
   public final var connection: RealConnection?
      private set
   private final val connectionPool: RealConnectionPool
   public final var connectionToCancel: RealConnection?
      internal set
   internal final val eventListener: EventListener
   private final var exchange: Exchange?
   private final var exchangeFinder: ExchangeFinder?
   private final val executed: AtomicBoolean
   private final var expectMoreExchanges: Boolean
   public final val forWebSocket: Boolean
   internal final var interceptorScopedExchange: Exchange?
      private set
   public final val originalRequest: Request
   private final var requestBodyOpen: Boolean
   private final var responseBodyOpen: Boolean
   private final val timeout: <unrepresentable>
   private final var timeoutEarlyExit: Boolean

   init {
      this.client = var1;
      this.originalRequest = var2;
      this.forWebSocket = var3;
      this.connectionPool = var1.connectionPool().getDelegate$okhttp();
      this.eventListener = var1.eventListenerFactory().create(this);
      var var5: AsyncTimeout = new AsyncTimeout(this) {
         final RealCall this$0;

         {
            this.this$0 = var1;
         }

         @Override
         protected void timedOut() {
            this.this$0.cancel();
         }
      };
      var5.timeout((long)var1.callTimeoutMillis(), TimeUnit.MILLISECONDS);
      this.timeout = var5;
      this.executed = new AtomicBoolean();
      this.expectMoreExchanges = true;
   }

   private fun <E : IOException?> callDone(e: E): E {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic okhttp3/internal/Util.assertionsEnabled Z
      // 003: ifeq 04e
      // 006: aload 0
      // 007: invokestatic java/lang/Thread.holdsLock (Ljava/lang/Object;)Z
      // 00a: ifne 010
      // 00d: goto 04e
      // 010: new java/lang/StringBuilder
      // 013: dup
      // 014: invokespecial java/lang/StringBuilder.<init> ()V
      // 017: astore 1
      // 018: aload 1
      // 019: ldc "Thread "
      // 01b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01e: pop
      // 01f: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 022: astore 3
      // 023: aload 3
      // 024: ldc "Thread.currentThread()"
      // 026: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 029: aload 1
      // 02a: aload 3
      // 02b: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
      // 02e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 031: pop
      // 032: aload 1
      // 033: ldc " MUST NOT hold lock on "
      // 035: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 038: pop
      // 039: aload 1
      // 03a: aload 0
      // 03b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 03e: pop
      // 03f: new java/lang/AssertionError
      // 042: dup
      // 043: aload 1
      // 044: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 047: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 04a: checkcast java/lang/Throwable
      // 04d: athrow
      // 04e: aload 0
      // 04f: getfield okhttp3/internal/connection/RealCall.connection Lokhttp3/internal/connection/RealConnection;
      // 052: astore 3
      // 053: aload 3
      // 054: ifnull 0fe
      // 057: getstatic okhttp3/internal/Util.assertionsEnabled Z
      // 05a: ifeq 0a8
      // 05d: aload 3
      // 05e: invokestatic java/lang/Thread.holdsLock (Ljava/lang/Object;)Z
      // 061: ifne 067
      // 064: goto 0a8
      // 067: new java/lang/StringBuilder
      // 06a: dup
      // 06b: invokespecial java/lang/StringBuilder.<init> ()V
      // 06e: astore 1
      // 06f: aload 1
      // 070: ldc "Thread "
      // 072: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 075: pop
      // 076: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 079: astore 4
      // 07b: aload 4
      // 07d: ldc "Thread.currentThread()"
      // 07f: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 082: aload 1
      // 083: aload 4
      // 085: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
      // 088: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08b: pop
      // 08c: aload 1
      // 08d: ldc " MUST NOT hold lock on "
      // 08f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 092: pop
      // 093: aload 1
      // 094: aload 3
      // 095: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 098: pop
      // 099: new java/lang/AssertionError
      // 09c: dup
      // 09d: aload 1
      // 09e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0a1: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0a4: checkcast java/lang/Throwable
      // 0a7: athrow
      // 0a8: aload 3
      // 0a9: monitorenter
      // 0aa: aload 0
      // 0ab: invokevirtual okhttp3/internal/connection/RealCall.releaseConnectionNoEvents$okhttp ()Ljava/net/Socket;
      // 0ae: astore 4
      // 0b0: aload 3
      // 0b1: monitorexit
      // 0b2: aload 0
      // 0b3: getfield okhttp3/internal/connection/RealCall.connection Lokhttp3/internal/connection/RealConnection;
      // 0b6: ifnonnull 0d5
      // 0b9: aload 4
      // 0bb: ifnull 0c3
      // 0be: aload 4
      // 0c0: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/net/Socket;)V
      // 0c3: aload 0
      // 0c4: getfield okhttp3/internal/connection/RealCall.eventListener Lokhttp3/EventListener;
      // 0c7: aload 0
      // 0c8: checkcast okhttp3/Call
      // 0cb: aload 3
      // 0cc: checkcast okhttp3/Connection
      // 0cf: invokevirtual okhttp3/EventListener.connectionReleased (Lokhttp3/Call;Lokhttp3/Connection;)V
      // 0d2: goto 0fe
      // 0d5: aload 4
      // 0d7: ifnonnull 0df
      // 0da: bipush 1
      // 0db: istore 2
      // 0dc: goto 0e1
      // 0df: bipush 0
      // 0e0: istore 2
      // 0e1: iload 2
      // 0e2: ifeq 0e8
      // 0e5: goto 0fe
      // 0e8: new java/lang/IllegalStateException
      // 0eb: dup
      // 0ec: ldc_w "Check failed."
      // 0ef: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0f2: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0f5: checkcast java/lang/Throwable
      // 0f8: athrow
      // 0f9: astore 1
      // 0fa: aload 3
      // 0fb: monitorexit
      // 0fc: aload 1
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: aload 1
      // 100: invokespecial okhttp3/internal/connection/RealCall.timeoutExit (Ljava/io/IOException;)Ljava/io/IOException;
      // 103: astore 3
      // 104: aload 1
      // 105: ifnull 121
      // 108: aload 0
      // 109: getfield okhttp3/internal/connection/RealCall.eventListener Lokhttp3/EventListener;
      // 10c: astore 1
      // 10d: aload 0
      // 10e: checkcast okhttp3/Call
      // 111: astore 4
      // 113: aload 3
      // 114: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 117: aload 1
      // 118: aload 4
      // 11a: aload 3
      // 11b: invokevirtual okhttp3/EventListener.callFailed (Lokhttp3/Call;Ljava/io/IOException;)V
      // 11e: goto 12c
      // 121: aload 0
      // 122: getfield okhttp3/internal/connection/RealCall.eventListener Lokhttp3/EventListener;
      // 125: aload 0
      // 126: checkcast okhttp3/Call
      // 129: invokevirtual okhttp3/EventListener.callEnd (Lokhttp3/Call;)V
      // 12c: aload 3
      // 12d: areturn
   }

   private fun callStart() {
      this.callStackTrace = Platform.Companion.get().getStackTraceForCloseable("response.body().close()");
      this.eventListener.callStart(this);
   }

   private fun createAddress(url: HttpUrl): Address {
      var var4: SSLSocketFactory = null as SSLSocketFactory;
      var var3: HostnameVerifier = null as HostnameVerifier;
      var var2: CertificatePinner = null as CertificatePinner;
      if (var1.isHttps()) {
         var4 = this.client.sslSocketFactory();
         var3 = this.client.hostnameVerifier();
         var2 = this.client.certificatePinner();
      }

      return new Address(
         var1.host(),
         var1.port(),
         this.client.dns(),
         this.client.socketFactory(),
         var4,
         var3,
         var2,
         this.client.proxyAuthenticator(),
         this.client.proxy(),
         this.client.protocols(),
         this.client.connectionSpecs(),
         this.client.proxySelector()
      );
   }

   private fun <E : IOException?> timeoutExit(cause: E): E {
      if (this.timeoutEarlyExit) {
         return (E)var1;
      } else if (!this.timeout.exit()) {
         return (E)var1;
      } else {
         var var2: InterruptedIOException = new InterruptedIOException("timeout");
         if (var1 != null) {
            var2.initCause(var1);
         }

         return (E)(var2 as IOException);
      }
   }

   private fun toLoggableString(): String {
      var var2: StringBuilder = new StringBuilder();
      var var1: java.lang.String;
      if (this.isCanceled()) {
         var1 = "canceled ";
      } else {
         var1 = "";
      }

      var2.append(var1);
      if (this.forWebSocket) {
         var1 = "web socket";
      } else {
         var1 = "call";
      }

      var2.append(var1);
      var2.append(" to ");
      var2.append(this.redactedUrl$okhttp());
      return var2.toString();
   }

   public fun acquireConnectionNoEvents(connection: RealConnection) {
      if (Util.assertionsEnabled && !Thread.holdsLock(var1)) {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Thread ");
         var var4: Thread = Thread.currentThread();
         var3.append(var4.getName());
         var3.append(" MUST hold lock on ");
         var3.append(var1);
         throw (new AssertionError(var3.toString())) as java.lang.Throwable;
      } else {
         var var2: Boolean;
         if (this.connection == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            this.connection = var1;
            var1.getCalls().add(new RealCall.CallReference(this, this.callStackTrace));
         } else {
            throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
         }
      }
   }

   public override fun cancel() {
      if (!this.canceled) {
         this.canceled = true;
         if (this.exchange != null) {
            this.exchange.cancel();
         }

         if (this.connectionToCancel != null) {
            this.connectionToCancel.cancel();
         }

         this.eventListener.canceled(this);
      }
   }

   public open fun clone(): RealCall {
      return new RealCall(this.client, this.originalRequest, this.forWebSocket);
   }

   public override fun enqueue(responseCallback: Callback) {
      if (this.executed.compareAndSet(false, true)) {
         this.callStart();
         this.client.dispatcher().enqueue$okhttp(new RealCall.AsyncCall(this, var1));
      } else {
         throw (new IllegalStateException("Already Executed".toString())) as java.lang.Throwable;
      }
   }

   public fun enterNetworkInterceptorExchange(request: Request, newExchangeFinder: Boolean) {
      var var3: Boolean;
      if (this.interceptorScopedExchange == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         synchronized (this) {
            if (!(this.responseBodyOpen xor true)) {
               throw (
                  new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString())
               ) as java.lang.Throwable;
            }

            if (!(this.requestBodyOpen xor true)) {
               throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
            }
         }

         // $VF: monitorexit
         if (var2) {
            this.exchangeFinder = new ExchangeFinder(this.connectionPool, this.createAddress(var1.url()), this, this.eventListener);
         }
      } else {
         throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
      }
   }

   public override fun execute(): Response {
      label15:
      if (this.executed.compareAndSet(false, true)) {
         this.timeout.enter();
         this.callStart();

         try {
            this.client.dispatcher().executed$okhttp(this);
            var var1: Response = this.getResponseWithInterceptorChain$okhttp();
         } catch (java.lang.Throwable var2) {
            this.client.dispatcher().finished$okhttp(this);
         }

         this.client.dispatcher().finished$okhttp(this);
      } else {
         throw (new IllegalStateException("Already Executed".toString())) as java.lang.Throwable;
      }
   }

   internal fun exitNetworkInterceptorExchange(closeExchange: Boolean) {
      synchronized (this) {
         if (!this.expectMoreExchanges) {
            throw (new IllegalStateException("released".toString())) as java.lang.Throwable;
         }
      }

      // $VF: monitorexit
      if (var1 && this.exchange != null) {
         this.exchange.detachWithViolence();
      }

      this.interceptorScopedExchange = null as Exchange;
   }

   @Throws(java/io/IOException::class)
   internal fun getResponseWithInterceptorChain(): Response {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: new java/util/ArrayList
      // 003: dup
      // 004: invokespecial java/util/ArrayList.<init> ()V
      // 007: checkcast java/util/List
      // 00a: astore 5
      // 00c: aload 5
      // 00e: checkcast java/util/Collection
      // 011: astore 4
      // 013: aload 4
      // 015: aload 0
      // 016: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 019: invokevirtual okhttp3/OkHttpClient.interceptors ()Ljava/util/List;
      // 01c: checkcast java/lang/Iterable
      // 01f: invokestatic kotlin/collections/CollectionsKt.addAll (Ljava/util/Collection;Ljava/lang/Iterable;)Z
      // 022: pop
      // 023: aload 4
      // 025: new okhttp3/internal/http/RetryAndFollowUpInterceptor
      // 028: dup
      // 029: aload 0
      // 02a: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 02d: invokespecial okhttp3/internal/http/RetryAndFollowUpInterceptor.<init> (Lokhttp3/OkHttpClient;)V
      // 030: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 035: pop
      // 036: aload 4
      // 038: new okhttp3/internal/http/BridgeInterceptor
      // 03b: dup
      // 03c: aload 0
      // 03d: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 040: invokevirtual okhttp3/OkHttpClient.cookieJar ()Lokhttp3/CookieJar;
      // 043: invokespecial okhttp3/internal/http/BridgeInterceptor.<init> (Lokhttp3/CookieJar;)V
      // 046: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 04b: pop
      // 04c: aload 4
      // 04e: new okhttp3/internal/cache/CacheInterceptor
      // 051: dup
      // 052: aload 0
      // 053: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 056: invokevirtual okhttp3/OkHttpClient.cache ()Lokhttp3/Cache;
      // 059: invokespecial okhttp3/internal/cache/CacheInterceptor.<init> (Lokhttp3/Cache;)V
      // 05c: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 061: pop
      // 062: aload 4
      // 064: getstatic okhttp3/internal/connection/ConnectInterceptor.INSTANCE Lokhttp3/internal/connection/ConnectInterceptor;
      // 067: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 06c: pop
      // 06d: aload 0
      // 06e: getfield okhttp3/internal/connection/RealCall.forWebSocket Z
      // 071: ifne 084
      // 074: aload 4
      // 076: aload 0
      // 077: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 07a: invokevirtual okhttp3/OkHttpClient.networkInterceptors ()Ljava/util/List;
      // 07d: checkcast java/lang/Iterable
      // 080: invokestatic kotlin/collections/CollectionsKt.addAll (Ljava/util/Collection;Ljava/lang/Iterable;)Z
      // 083: pop
      // 084: aload 4
      // 086: new okhttp3/internal/http/CallServerInterceptor
      // 089: dup
      // 08a: aload 0
      // 08b: getfield okhttp3/internal/connection/RealCall.forWebSocket Z
      // 08e: invokespecial okhttp3/internal/http/CallServerInterceptor.<init> (Z)V
      // 091: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 096: pop
      // 097: new okhttp3/internal/http/RealInterceptorChain
      // 09a: dup
      // 09b: aload 0
      // 09c: aload 5
      // 09e: bipush 0
      // 09f: aconst_null
      // 0a0: aload 0
      // 0a1: getfield okhttp3/internal/connection/RealCall.originalRequest Lokhttp3/Request;
      // 0a4: aload 0
      // 0a5: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 0a8: invokevirtual okhttp3/OkHttpClient.connectTimeoutMillis ()I
      // 0ab: aload 0
      // 0ac: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 0af: invokevirtual okhttp3/OkHttpClient.readTimeoutMillis ()I
      // 0b2: aload 0
      // 0b3: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 0b6: invokevirtual okhttp3/OkHttpClient.writeTimeoutMillis ()I
      // 0b9: invokespecial okhttp3/internal/http/RealInterceptorChain.<init> (Lokhttp3/internal/connection/RealCall;Ljava/util/List;ILokhttp3/internal/connection/Exchange;Lokhttp3/Request;III)V
      // 0bc: astore 4
      // 0be: bipush 0
      // 0bf: istore 2
      // 0c0: iload 2
      // 0c1: istore 1
      // 0c2: aload 4
      // 0c4: aload 0
      // 0c5: getfield okhttp3/internal/connection/RealCall.originalRequest Lokhttp3/Request;
      // 0c8: invokevirtual okhttp3/internal/http/RealInterceptorChain.proceed (Lokhttp3/Request;)Lokhttp3/Response;
      // 0cb: astore 4
      // 0cd: iload 2
      // 0ce: istore 1
      // 0cf: aload 0
      // 0d0: invokevirtual okhttp3/internal/connection/RealCall.isCanceled ()Z
      // 0d3: istore 3
      // 0d4: iload 3
      // 0d5: ifne 0e1
      // 0d8: aload 0
      // 0d9: aconst_null
      // 0da: invokevirtual okhttp3/internal/connection/RealCall.noMoreExchanges$okhttp (Ljava/io/IOException;)Ljava/io/IOException;
      // 0dd: pop
      // 0de: aload 4
      // 0e0: areturn
      // 0e1: iload 2
      // 0e2: istore 1
      // 0e3: aload 4
      // 0e5: checkcast java/io/Closeable
      // 0e8: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 0eb: iload 2
      // 0ec: istore 1
      // 0ed: new java/io/IOException
      // 0f0: astore 4
      // 0f2: iload 2
      // 0f3: istore 1
      // 0f4: aload 4
      // 0f6: ldc_w "Canceled"
      // 0f9: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0fc: iload 2
      // 0fd: istore 1
      // 0fe: aload 4
      // 100: checkcast java/lang/Throwable
      // 103: athrow
      // 104: astore 4
      // 106: goto 13a
      // 109: astore 4
      // 10b: bipush 1
      // 10c: istore 2
      // 10d: iload 2
      // 10e: istore 1
      // 10f: aload 0
      // 110: aload 4
      // 112: invokevirtual okhttp3/internal/connection/RealCall.noMoreExchanges$okhttp (Ljava/io/IOException;)Ljava/io/IOException;
      // 115: astore 4
      // 117: aload 4
      // 119: ifnonnull 132
      // 11c: iload 2
      // 11d: istore 1
      // 11e: new java/lang/NullPointerException
      // 121: astore 4
      // 123: iload 2
      // 124: istore 1
      // 125: aload 4
      // 127: ldc_w "null cannot be cast to non-null type kotlin.Throwable"
      // 12a: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 12d: iload 2
      // 12e: istore 1
      // 12f: aload 4
      // 131: athrow
      // 132: iload 2
      // 133: istore 1
      // 134: aload 4
      // 136: checkcast java/lang/Throwable
      // 139: athrow
      // 13a: iload 1
      // 13b: ifne 144
      // 13e: aload 0
      // 13f: aconst_null
      // 140: invokevirtual okhttp3/internal/connection/RealCall.noMoreExchanges$okhttp (Ljava/io/IOException;)Ljava/io/IOException;
      // 143: pop
      // 144: aload 4
      // 146: athrow
   }

   internal fun initExchange(chain: RealInterceptorChain): Exchange {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc_w "chain"
      // 04: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 07: aload 0
      // 08: monitorenter
      // 09: aload 0
      // 0a: getfield okhttp3/internal/connection/RealCall.expectMoreExchanges Z
      // 0d: ifeq a8
      // 10: aload 0
      // 11: getfield okhttp3/internal/connection/RealCall.responseBodyOpen Z
      // 14: bipush 1
      // 15: ixor
      // 16: ifeq 95
      // 19: aload 0
      // 1a: getfield okhttp3/internal/connection/RealCall.requestBodyOpen Z
      // 1d: bipush 1
      // 1e: ixor
      // 1f: ifeq 82
      // 22: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 25: astore 2
      // 26: aload 0
      // 27: monitorexit
      // 28: aload 0
      // 29: getfield okhttp3/internal/connection/RealCall.exchangeFinder Lokhttp3/internal/connection/ExchangeFinder;
      // 2c: astore 2
      // 2d: aload 2
      // 2e: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 31: aload 2
      // 32: aload 0
      // 33: getfield okhttp3/internal/connection/RealCall.client Lokhttp3/OkHttpClient;
      // 36: aload 1
      // 37: invokevirtual okhttp3/internal/connection/ExchangeFinder.find (Lokhttp3/OkHttpClient;Lokhttp3/internal/http/RealInterceptorChain;)Lokhttp3/internal/http/ExchangeCodec;
      // 3a: astore 1
      // 3b: new okhttp3/internal/connection/Exchange
      // 3e: dup
      // 3f: aload 0
      // 40: aload 0
      // 41: getfield okhttp3/internal/connection/RealCall.eventListener Lokhttp3/EventListener;
      // 44: aload 2
      // 45: aload 1
      // 46: invokespecial okhttp3/internal/connection/Exchange.<init> (Lokhttp3/internal/connection/RealCall;Lokhttp3/EventListener;Lokhttp3/internal/connection/ExchangeFinder;Lokhttp3/internal/http/ExchangeCodec;)V
      // 49: astore 1
      // 4a: aload 0
      // 4b: aload 1
      // 4c: putfield okhttp3/internal/connection/RealCall.interceptorScopedExchange Lokhttp3/internal/connection/Exchange;
      // 4f: aload 0
      // 50: aload 1
      // 51: putfield okhttp3/internal/connection/RealCall.exchange Lokhttp3/internal/connection/Exchange;
      // 54: aload 0
      // 55: monitorenter
      // 56: aload 0
      // 57: bipush 1
      // 58: putfield okhttp3/internal/connection/RealCall.requestBodyOpen Z
      // 5b: aload 0
      // 5c: bipush 1
      // 5d: putfield okhttp3/internal/connection/RealCall.responseBodyOpen Z
      // 60: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 63: astore 2
      // 64: aload 0
      // 65: monitorexit
      // 66: aload 0
      // 67: getfield okhttp3/internal/connection/RealCall.canceled Z
      // 6a: ifne 6f
      // 6d: aload 1
      // 6e: areturn
      // 6f: new java/io/IOException
      // 72: dup
      // 73: ldc_w "Canceled"
      // 76: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 79: checkcast java/lang/Throwable
      // 7c: athrow
      // 7d: astore 1
      // 7e: aload 0
      // 7f: monitorexit
      // 80: aload 1
      // 81: athrow
      // 82: new java/lang/IllegalStateException
      // 85: astore 1
      // 86: aload 1
      // 87: ldc_w "Check failed."
      // 8a: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 8d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 90: aload 1
      // 91: checkcast java/lang/Throwable
      // 94: athrow
      // 95: new java/lang/IllegalStateException
      // 98: astore 1
      // 99: aload 1
      // 9a: ldc_w "Check failed."
      // 9d: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // a0: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // a3: aload 1
      // a4: checkcast java/lang/Throwable
      // a7: athrow
      // a8: new java/lang/IllegalStateException
      // ab: astore 1
      // ac: aload 1
      // ad: ldc_w "released"
      // b0: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // b3: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // b6: aload 1
      // b7: checkcast java/lang/Throwable
      // ba: athrow
      // bb: astore 1
      // bc: aload 0
      // bd: monitorexit
      // be: aload 1
      // bf: athrow
   }

   public override fun isCanceled(): Boolean {
      return this.canceled;
   }

   public override fun isExecuted(): Boolean {
      return this.executed.get();
   }

   internal fun <E : IOException?> messageDone(exchange: Exchange, requestDone: Boolean, responseDone: Boolean, e: E): E {
      var var7: Boolean = var1 == this.exchange;
      var var6: Boolean = true;
      if (var7 xor true) {
         return (E)var4;
      } else {
         var var5: Boolean;
         label103: {
            var var10000: java.lang.Throwable;
            label102: {
               label101: {
                  label583: {
                     label108: {
                        synchronized (this){} // $VF: monitorenter 
                        var5 = false;
                        if (var2) {
                           try {
                              if (this.requestBodyOpen) {
                                 break label108;
                              }
                           } catch (java.lang.Throwable var15) {
                              var10000 = var15;
                              break label102;
                           }
                        }

                        if (!var3) {
                           break label583;
                        }

                        try {
                           if (!this.responseBodyOpen) {
                              break label583;
                           }
                        } catch (java.lang.Throwable var14) {
                           var10000 = var14;
                           break label102;
                        }
                     }

                     if (var2) {
                        try {
                           this.requestBodyOpen = false;
                        } catch (java.lang.Throwable var11) {
                           var10000 = var11;
                           break label102;
                        }
                     }

                     if (var3) {
                        try {
                           this.responseBodyOpen = false;
                        } catch (java.lang.Throwable var10) {
                           var10000 = var10;
                           break label102;
                        }
                     }

                     try {
                        var2 = this.requestBodyOpen;
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break label102;
                     }

                     label86: {
                        label85: {
                           if (!var2) {
                              try {
                                 if (!this.responseBodyOpen) {
                                    break label85;
                                 }
                              } catch (java.lang.Throwable var13) {
                                 var10000 = var13;
                                 break label102;
                              }
                           }

                           var5 = false;
                           break label86;
                        }

                        var5 = true;
                     }

                     if (!var2) {
                        try {
                           if (!this.responseBodyOpen && !this.expectMoreExchanges) {
                              break label101;
                           }
                        } catch (java.lang.Throwable var12) {
                           var10000 = var12;
                           break label102;
                        }
                     }

                     var6 = false;
                     break label101;
                  }

                  var6 = false;
               }

               label61:
               try {
                  break label103;
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label61;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         if (var5) {
            this.exchange = null as Exchange;
            if (this.connection != null) {
               this.connection.incrementSuccessCount$okhttp();
            }
         }

         return (E)(if (var6) this.callDone(var4) else var4);
      }
   }

   internal fun noMoreExchanges(e: IOException?): IOException? {
      synchronized (this){} // $VF: monitorenter 

      var var2: Boolean;
      label52: {
         var var10000: java.lang.Throwable;
         label56: {
            var var4: Boolean;
            try {
               var4 = this.expectMoreExchanges;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label56;
            }

            var2 = false;
            label47:
            if (var4) {
               try {
                  this.expectMoreExchanges = false;
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label56;
               }

               var2 = false;

               try {
                  if (this.requestBodyOpen) {
                     break label47;
                  }
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break label56;
               }

               var2 = false;

               try {
                  if (this.responseBodyOpen) {
                     break label47;
                  }
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label56;
               }

               var2 = true;
            }

            label33:
            try {
               break label52;
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label33;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      var var37: IOException = var1;
      if (var2) {
         var37 = this.callDone(var1);
      }

      return var37;
   }

   internal fun redactedUrl(): String {
      return this.originalRequest.url().redact();
   }

   internal fun releaseConnectionNoEvents(): Socket? {
      var var3: RealConnection = this.connection;
      if (Util.assertionsEnabled && !Thread.holdsLock(var3)) {
         var var7: StringBuilder = new StringBuilder();
         var7.append("Thread ");
         var var6: Thread = Thread.currentThread();
         var7.append(var6.getName());
         var7.append(" MUST hold lock on ");
         var7.append(var3);
         throw (new AssertionError(var7.toString())) as java.lang.Throwable;
      } else {
         var var4: java.util.List = var3.getCalls();
         var var5: java.util.Iterator = var4.iterator();
         var var2: Boolean = false;
         var var1: Int = 0;

         while (true) {
            if (!var5.hasNext()) {
               var1 = -1;
               break;
            }

            if ((var5.next() as Reference).get() as RealCall == this) {
               break;
            }

            var1++;
         }

         if (var1 != -1) {
            var2 = true;
         }

         if (var2) {
            var4.remove(var1);
            this.connection = null as RealConnection;
            if (var4.isEmpty()) {
               var3.setIdleAtNs$okhttp(System.nanoTime());
               if (this.connectionPool.connectionBecameIdle(var3)) {
                  return var3.socket();
               }
            }

            return null;
         } else {
            throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
         }
      }
   }

   public override fun request(): Request {
      return this.originalRequest;
   }

   public fun retryAfterFailure(): Boolean {
      var var1: ExchangeFinder = this.exchangeFinder;
      return var1.retryAfterFailure();
   }

   public open fun timeout(): AsyncTimeout {
      return this.timeout;
   }

   public fun timeoutEarlyExit() {
      if (this.timeoutEarlyExit xor true) {
         this.timeoutEarlyExit = true;
         this.timeout.exit();
      } else {
         throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
      }
   }

   internal inner class AsyncCall(responseCallback: Callback) : Runnable {
      RealCall this$0;

      public final val call: RealCall
         public final get() {
            return this.this$0;
         }

      public final var callsPerHost: AtomicInteger
         private set
      public final val host: String
         public final get() {
            return this.this$0.getOriginalRequest().url().host();
         }

      public final val request: Request
         public final get() {
            return this.this$0.getOriginalRequest();
         }

      private final val responseCallback: Callback

      init {
         this.this$0 = var1;
         this.responseCallback = var2;
         this.callsPerHost = new AtomicInteger(0);
      }

      public fun executeOn(executorService: ExecutorService) {
         var var2: Dispatcher = this.this$0.getClient().dispatcher();
         if (Util.assertionsEnabled && Thread.holdsLock(var2)) {
            var var3: StringBuilder = new StringBuilder();
            var3.append("Thread ");
            var var9: Thread = Thread.currentThread();
            var3.append(var9.getName());
            var3.append(" MUST NOT hold lock on ");
            var3.append(var2);
            throw (new AssertionError(var3.toString())) as java.lang.Throwable;
         } else {
            label49: {
               try {
                  try {
                     return;
                  } catch (RejectedExecutionException var4) {
                     var var10: InterruptedIOException = new InterruptedIOException("executor rejected");
                     var10.initCause(var1 as java.lang.Throwable);
                     this.this$0.noMoreExchanges$okhttp(var10);
                     this.responseCallback.onFailure(this.this$0, var10);
                  }
               } catch (java.lang.Throwable var5) {
                  this.this$0.getClient().dispatcher().finished$okhttp(this);
               }

               this.this$0.getClient().dispatcher().finished$okhttp(this);
            }
         }
      }

      public fun reuseCallsPerHostFrom(other: okhttp3.internal.connection.RealCall.AsyncCall) {
         this.callsPerHost = var1.callsPerHost;
      }

      public override fun run() {
         var var3: StringBuilder = new StringBuilder();
         var3.append("OkHttp ");
         var3.append(this.this$0.redactedUrl$okhttp());
         var var190: Any = var3.toString();
         var var5: Thread = Thread.currentThread();
         var var4: java.lang.String = var5.getName();
         var5.setName((java.lang.String)var190);

         label106: {
            var var10000: java.lang.Throwable;
            label110: {
               try {
                  RealCall.access$getTimeout$p(this.this$0).enter();
               } catch (java.lang.Throwable var21) {
                  var10000 = var21;
                  break label110;
               }

               label101: {
                  label111: {
                     label840: {
                        var var1: Boolean;
                        label97: {
                           label113: {
                              label114: {
                                 try {
                                    try {
                                       var190 = this.this$0.getResponseWithInterceptorChain$okhttp();
                                    } catch (IOException var19) {
                                       var190 = var19;
                                       break label113;
                                    }
                                 } catch (java.lang.Throwable var20) {
                                    break label114;
                                 }

                                 var1 = true;

                                 label89:
                                 try {
                                    try {
                                       this.responseCallback.onResponse(this.this$0, (Response)var190);
                                       break label111;
                                    } catch (IOException var17) {
                                       var190 = var17;
                                       break label97;
                                    }
                                 } catch (java.lang.Throwable var18) {
                                    break label89;
                                 }
                              }

                              try {
                                 this.this$0.cancel();
                              } catch (java.lang.Throwable var14) {
                                 var10000 = var14;
                                 break label840;
                              }

                              if (!var1) {
                                 try {
                                    var var7: StringBuilder = new StringBuilder();
                                    var7.append("canceled due to ");
                                    var7.append(var190);
                                    var var6: IOException = new IOException(var7.toString());
                                    ExceptionsKt.addSuppressed(var6, (java.lang.Throwable)var190);
                                    this.responseCallback.onFailure(this.this$0, var6);
                                 } catch (java.lang.Throwable var13) {
                                    var10000 = var13;
                                    break label840;
                                 }
                              }

                              try {
                                 throw var190;
                              } catch (java.lang.Throwable var9) {
                                 var10000 = var9;
                                 break label840;
                              }
                           }

                           var1 = false;
                        }

                        if (var1) {
                           try {
                              var var194: Platform = Platform.Companion.get();
                              var var193: StringBuilder = new StringBuilder();
                              var193.append("Callback failure for ");
                              var193.append(RealCall.access$toLoggableString(this.this$0));
                              var194.log(var193.toString(), 4, var190 as java.lang.Throwable);
                           } catch (java.lang.Throwable var16) {
                              var10000 = var16;
                              break label840;
                           }
                        } else {
                           try {
                              this.responseCallback.onFailure(this.this$0, (IOException)var190);
                           } catch (java.lang.Throwable var15) {
                              var10000 = var15;
                              break label840;
                           }
                        }

                        try {
                           var190 = this.this$0.getClient().dispatcher();
                           break label101;
                        } catch (java.lang.Throwable var11) {
                           var10000 = var11;
                           break label110;
                        }
                     }

                     var var191: java.lang.Throwable = var10000;

                     try {
                        this.this$0.getClient().dispatcher().finished$okhttp(this);
                        throw var191;
                     } catch (java.lang.Throwable var8) {
                        var10000 = var8;
                        break label110;
                     }
                  }

                  try {
                     ;
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label110;
                  }
               }

               label64:
               try {
                  ((Dispatcher)var190).finished$okhttp(this);
                  break label106;
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label64;
               }
            }

            var5.setName(var4);
            throw var10000;
         }

         var5.setName(var4);
      }
   }

   internal class CallReference(referent: RealCall, callStackTrace: Any?) : WeakReference(var1) {
      public final val callStackTrace: Any?

      init {
         this.callStackTrace = var2;
      }
   }
}
