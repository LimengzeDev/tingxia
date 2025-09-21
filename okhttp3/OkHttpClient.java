package okhttp3

import java.net.Proxy
import java.net.ProxySelector
import java.time.Duration
import java.util.ArrayList
import java.util.Collections
import java.util.Objects
import java.util.Random
import java.util.concurrent.TimeUnit
import javax.net.SocketFactory
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import kotlin.jvm.functions.Function1
import okhttp3.EventListener.Factory
import okhttp3.Interceptor.Chain
import okhttp3.internal.Util
import okhttp3.internal.concurrent.TaskRunner
import okhttp3.internal.connection.RealCall
import okhttp3.internal.connection.RouteDatabase
import okhttp3.internal.platform.Platform
import okhttp3.internal.proxy.NullProxySelector
import okhttp3.internal.tls.CertificateChainCleaner
import okhttp3.internal.tls.OkHostnameVerifier
import okhttp3.internal.ws.RealWebSocket

open class OkHttpClient internal constructor(builder: okhttp3.OkHttpClient.Builder) : Cloneable, Call.Factory, WebSocket.Factory {
   @JvmStatic
   public OkHttpClient.Companion Companion = new OkHttpClient.Companion(null);
   @JvmStatic
   private java.util.List<ConnectionSpec> DEFAULT_CONNECTION_SPECS = Util.immutableListOf(ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT);
   @JvmStatic
   private java.util.List<Protocol> DEFAULT_PROTOCOLS = Util.immutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1);

   public final val authenticator: Authenticator
      public final get() {
         return this.authenticator;
      }

   public final val cache: Cache?
      public final get() {
         return this.cache;
      }

   public final val callTimeoutMillis: Int
      public final get() {
         return this.callTimeoutMillis;
      }

   public final val certificateChainCleaner: CertificateChainCleaner?
      public final get() {
         return this.certificateChainCleaner;
      }

   public final val certificatePinner: CertificatePinner
      public final get() {
         return this.certificatePinner;
      }

   public final val connectTimeoutMillis: Int
      public final get() {
         return this.connectTimeoutMillis;
      }

   public final val connectionPool: ConnectionPool
      public final get() {
         return this.connectionPool;
      }

   public final val connectionSpecs: List<ConnectionSpec>
      public final get() {
         return this.connectionSpecs;
      }

   public final val cookieJar: CookieJar
      public final get() {
         return this.cookieJar;
      }

   public final val dispatcher: Dispatcher
      public final get() {
         return this.dispatcher;
      }

   public final val dns: Dns
      public final get() {
         return this.dns;
      }

   public final val eventListenerFactory: Factory
      public final get() {
         return this.eventListenerFactory;
      }

   public final val followRedirects: Boolean
      public final get() {
         return this.followRedirects;
      }

   public final val followSslRedirects: Boolean
      public final get() {
         return this.followSslRedirects;
      }

   public final val hostnameVerifier: HostnameVerifier
      public final get() {
         return this.hostnameVerifier;
      }

   public final val interceptors: List<Interceptor>
      public final get() {
         return this.interceptors;
      }

   public final val minWebSocketMessageToCompress: Long
      public final get() {
         return this.minWebSocketMessageToCompress;
      }

   public final val networkInterceptors: List<Interceptor>
      public final get() {
         return this.networkInterceptors;
      }

   public final val pingIntervalMillis: Int
      public final get() {
         return this.pingIntervalMillis;
      }

   public final val protocols: List<Protocol>
      public final get() {
         return this.protocols;
      }

   public final val proxy: Proxy?
      public final get() {
         return this.proxy;
      }

   public final val proxyAuthenticator: Authenticator
      public final get() {
         return this.proxyAuthenticator;
      }

   public final val proxySelector: ProxySelector
      public final get() {
         return this.proxySelector;
      }

   public final val readTimeoutMillis: Int
      public final get() {
         return this.readTimeoutMillis;
      }

   public final val retryOnConnectionFailure: Boolean
      public final get() {
         return this.retryOnConnectionFailure;
      }

   public final val routeDatabase: RouteDatabase
   public final val socketFactory: SocketFactory
      public final get() {
         return this.socketFactory;
      }

   public final val sslSocketFactory: SSLSocketFactory
      public final get() {
         if (this.sslSocketFactoryOrNull != null) {
            return this.sslSocketFactoryOrNull;
         } else {
            throw (new IllegalStateException("CLEARTEXT-only client")) as java.lang.Throwable;
         }
      }

   private final val sslSocketFactoryOrNull: SSLSocketFactory?
   public final val writeTimeoutMillis: Int
      public final get() {
         return this.writeTimeoutMillis;
      }

   public final val x509TrustManager: X509TrustManager?
      public final get() {
         return this.x509TrustManager;
      }


   public constructor() : this(new OkHttpClient.Builder())
   init {
      this.dispatcher = var1.getDispatcher$okhttp();
      this.connectionPool = var1.getConnectionPool$okhttp();
      this.interceptors = Util.toImmutableList(var1.getInterceptors$okhttp());
      this.networkInterceptors = Util.toImmutableList(var1.getNetworkInterceptors$okhttp());
      this.eventListenerFactory = var1.getEventListenerFactory$okhttp();
      this.retryOnConnectionFailure = var1.getRetryOnConnectionFailure$okhttp();
      this.authenticator = var1.getAuthenticator$okhttp();
      this.followRedirects = var1.getFollowRedirects$okhttp();
      this.followSslRedirects = var1.getFollowSslRedirects$okhttp();
      this.cookieJar = var1.getCookieJar$okhttp();
      this.cache = var1.getCache$okhttp();
      this.dns = var1.getDns$okhttp();
      this.proxy = var1.getProxy$okhttp();
      var var5: ProxySelector;
      if (var1.getProxy$okhttp() != null) {
         var5 = NullProxySelector.INSTANCE;
      } else {
         var5 = var1.getProxySelector$okhttp();
         if (var5 == null) {
            var5 = ProxySelector.getDefault();
         }

         if (var5 == null) {
            var5 = NullProxySelector.INSTANCE;
         }
      }

      this.proxySelector = var5;
      this.proxyAuthenticator = var1.getProxyAuthenticator$okhttp();
      this.socketFactory = var1.getSocketFactory$okhttp();
      var var6: java.util.List = var1.getConnectionSpecs$okhttp();
      this.connectionSpecs = var6;
      this.protocols = var1.getProtocols$okhttp();
      this.hostnameVerifier = var1.getHostnameVerifier$okhttp();
      this.callTimeoutMillis = var1.getCallTimeout$okhttp();
      this.connectTimeoutMillis = var1.getConnectTimeout$okhttp();
      this.readTimeoutMillis = var1.getReadTimeout$okhttp();
      this.writeTimeoutMillis = var1.getWriteTimeout$okhttp();
      this.pingIntervalMillis = var1.getPingInterval$okhttp();
      this.minWebSocketMessageToCompress = var1.getMinWebSocketMessageToCompress$okhttp();
      var var9: RouteDatabase = var1.getRouteDatabase$okhttp();
      if (var9 == null) {
         var9 = new RouteDatabase();
      }

      this.routeDatabase = var9;
      var var10: java.lang.Iterable = var6;
      var var4: Boolean = var6 is java.util.Collection;
      var var3: Boolean = true;
      var var2: Boolean;
      if (var4 && (var10 as java.util.Collection).isEmpty()) {
         var2 = true;
      } else {
         var var11: java.util.Iterator = var10.iterator();

         while (true) {
            var2 = var3;
            if (!var11.hasNext()) {
               break;
            }

            if ((var11.next() as ConnectionSpec).isTls()) {
               var2 = false;
               break;
            }
         }
      }

      if (var2) {
         this.sslSocketFactoryOrNull = null as SSLSocketFactory;
         this.certificateChainCleaner = null as CertificateChainCleaner;
         this.x509TrustManager = null as X509TrustManager;
         this.certificatePinner = CertificatePinner.DEFAULT;
      } else if (var1.getSslSocketFactoryOrNull$okhttp() != null) {
         this.sslSocketFactoryOrNull = var1.getSslSocketFactoryOrNull$okhttp();
         var var12: CertificateChainCleaner = var1.getCertificateChainCleaner$okhttp();
         this.certificateChainCleaner = var12;
         var var15: X509TrustManager = var1.getX509TrustManagerOrNull$okhttp();
         this.x509TrustManager = var15;
         var var7: CertificatePinner = var1.getCertificatePinner$okhttp();
         this.certificatePinner = var7.withCertificateChainCleaner$okhttp(var12);
      } else {
         var var13: X509TrustManager = Platform.Companion.get().platformTrustManager();
         this.x509TrustManager = var13;
         var var16: Platform = Platform.Companion.get();
         this.sslSocketFactoryOrNull = var16.newSslSocketFactory(var13);
         var var17: CertificateChainCleaner.Companion = CertificateChainCleaner.Companion;
         var var14: CertificateChainCleaner = var17.get(var13);
         this.certificateChainCleaner = var14;
         var var8: CertificatePinner = var1.getCertificatePinner$okhttp();
         this.certificatePinner = var8.withCertificateChainCleaner$okhttp(var14);
      }

      this.verifyClientState();
   }

   private fun verifyClientState() {
      var var4: java.util.List = this.interceptors;
      Objects.requireNonNull(this.interceptors, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
      if (var4.contains(null) xor true) {
         var4 = this.networkInterceptors;
         Objects.requireNonNull(this.networkInterceptors, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
         if (!(var4.contains(null) xor true)) {
            var var12: StringBuilder = new StringBuilder();
            var12.append("Null network interceptor: ");
            var12.append(this.networkInterceptors);
            throw (new IllegalStateException(var12.toString().toString())) as java.lang.Throwable;
         } else {
            var var1: Boolean;
            label84: {
               var var10: java.lang.Iterable = this.connectionSpecs;
               if (this.connectionSpecs !is java.util.Collection || !this.connectionSpecs.isEmpty()) {
                  var var11: java.util.Iterator = var10.iterator();

                  while (var11.hasNext()) {
                     if ((var11.next() as ConnectionSpec).isTls()) {
                        var1 = false;
                        break label84;
                     }
                  }
               }

               var1 = true;
            }

            if (var1) {
               if (this.sslSocketFactoryOrNull == null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
               }

               if (this.certificateChainCleaner == null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
               }

               if (this.x509TrustManager == null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
               }

               if (!(this.certificatePinner == CertificatePinner.DEFAULT)) {
                  throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
               }
            } else {
               if (this.sslSocketFactoryOrNull == null) {
                  throw (new IllegalStateException("sslSocketFactory == null".toString())) as java.lang.Throwable;
               }

               if (this.certificateChainCleaner == null) {
                  throw (new IllegalStateException("certificateChainCleaner == null".toString())) as java.lang.Throwable;
               }

               if (this.x509TrustManager == null) {
                  throw (new IllegalStateException("x509TrustManager == null".toString())) as java.lang.Throwable;
               }
            }
         }
      } else {
         var var8: StringBuilder = new StringBuilder();
         var8.append("Null interceptor: ");
         var8.append(this.interceptors);
         throw (new IllegalStateException(var8.toString().toString())) as java.lang.Throwable;
      }
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "authenticator", imports = []))
   public fun authenticator(): Authenticator {
      return this.authenticator;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cache", imports = []))
   public fun cache(): Cache? {
      return this.cache;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "callTimeoutMillis", imports = []))
   public fun callTimeoutMillis(): Int {
      return this.callTimeoutMillis;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "certificatePinner", imports = []))
   public fun certificatePinner(): CertificatePinner {
      return this.certificatePinner;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "connectTimeoutMillis", imports = []))
   public fun connectTimeoutMillis(): Int {
      return this.connectTimeoutMillis;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "connectionPool", imports = []))
   public fun connectionPool(): ConnectionPool {
      return this.connectionPool;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "connectionSpecs", imports = []))
   public fun connectionSpecs(): List<ConnectionSpec> {
      return this.connectionSpecs;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cookieJar", imports = []))
   public fun cookieJar(): CookieJar {
      return this.cookieJar;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "dispatcher", imports = []))
   public fun dispatcher(): Dispatcher {
      return this.dispatcher;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "dns", imports = []))
   public fun dns(): Dns {
      return this.dns;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "eventListenerFactory", imports = []))
   public fun eventListenerFactory(): Factory {
      return this.eventListenerFactory;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "followRedirects", imports = []))
   public fun followRedirects(): Boolean {
      return this.followRedirects;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "followSslRedirects", imports = []))
   public fun followSslRedirects(): Boolean {
      return this.followSslRedirects;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "hostnameVerifier", imports = []))
   public fun hostnameVerifier(): HostnameVerifier {
      return this.hostnameVerifier;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "interceptors", imports = []))
   public fun interceptors(): List<Interceptor> {
      return this.interceptors;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "networkInterceptors", imports = []))
   public fun networkInterceptors(): List<Interceptor> {
      return this.networkInterceptors;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "pingIntervalMillis", imports = []))
   public fun pingIntervalMillis(): Int {
      return this.pingIntervalMillis;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "protocols", imports = []))
   public fun protocols(): List<Protocol> {
      return this.protocols;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxy", imports = []))
   public fun proxy(): Proxy? {
      return this.proxy;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxyAuthenticator", imports = []))
   public fun proxyAuthenticator(): Authenticator {
      return this.proxyAuthenticator;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxySelector", imports = []))
   public fun proxySelector(): ProxySelector {
      return this.proxySelector;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "readTimeoutMillis", imports = []))
   public fun readTimeoutMillis(): Int {
      return this.readTimeoutMillis;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "retryOnConnectionFailure", imports = []))
   public fun retryOnConnectionFailure(): Boolean {
      return this.retryOnConnectionFailure;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "socketFactory", imports = []))
   public fun socketFactory(): SocketFactory {
      return this.socketFactory;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sslSocketFactory", imports = []))
   public fun sslSocketFactory(): SSLSocketFactory {
      return this.sslSocketFactory();
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "writeTimeoutMillis", imports = []))
   public fun writeTimeoutMillis(): Int {
      return this.writeTimeoutMillis;
   }

   override fun clone(): Any {
      return super.clone();
   }

   public open fun newBuilder(): okhttp3.OkHttpClient.Builder {
      return new OkHttpClient.Builder(this);
   }

   public override fun newCall(request: Request): Call {
      return new RealCall(this, var1, false);
   }

   public override fun newWebSocket(request: Request, listener: WebSocketListener): WebSocket {
      var var3: RealWebSocket = new RealWebSocket(
         TaskRunner.INSTANCE, var1, var2, new Random(), (long)this.pingIntervalMillis, null, this.minWebSocketMessageToCompress
      );
      var3.connect(this);
      return var3;
   }

   class Builder {
      internal final var authenticator: Authenticator
      internal final var cache: Cache?
      internal final var callTimeout: Int
      internal final var certificateChainCleaner: CertificateChainCleaner?
      internal final var certificatePinner: CertificatePinner
      internal final var connectTimeout: Int
      internal final var connectionPool: ConnectionPool
      internal final var connectionSpecs: List<ConnectionSpec>
      internal final var cookieJar: CookieJar
      internal final var dispatcher: Dispatcher = new Dispatcher()
      internal final var dns: Dns
      internal final var eventListenerFactory: Factory
      internal final var followRedirects: Boolean
      internal final var followSslRedirects: Boolean
      internal final var hostnameVerifier: HostnameVerifier
      internal final val interceptors: MutableList<Interceptor>
      internal final var minWebSocketMessageToCompress: Long
      internal final val networkInterceptors: MutableList<Interceptor>
      internal final var pingInterval: Int
      internal final var protocols: List<Protocol>
      internal final var proxy: Proxy?
      internal final var proxyAuthenticator: Authenticator
      internal final var proxySelector: ProxySelector?
      internal final var readTimeout: Int
      internal final var retryOnConnectionFailure: Boolean
      internal final var routeDatabase: RouteDatabase?
      internal final var socketFactory: SocketFactory
      internal final var sslSocketFactoryOrNull: SSLSocketFactory?
      internal final var writeTimeout: Int
      internal final var x509TrustManagerOrNull: X509TrustManager?

      init {
         this.connectionPool = new ConnectionPool();
         this.interceptors = new ArrayList<>();
         this.networkInterceptors = new ArrayList<>();
         this.eventListenerFactory = Util.asFactory(EventListener.NONE);
         this.retryOnConnectionFailure = true;
         this.authenticator = Authenticator.NONE;
         this.followRedirects = true;
         this.followSslRedirects = true;
         this.cookieJar = CookieJar.NO_COOKIES;
         this.dns = Dns.SYSTEM;
         this.proxyAuthenticator = Authenticator.NONE;
         var var1: SocketFactory = SocketFactory.getDefault();
         this.socketFactory = var1;
         this.connectionSpecs = OkHttpClient.Companion.getDEFAULT_CONNECTION_SPECS$okhttp();
         this.protocols = OkHttpClient.Companion.getDEFAULT_PROTOCOLS$okhttp();
         this.hostnameVerifier = OkHostnameVerifier.INSTANCE;
         this.certificatePinner = CertificatePinner.DEFAULT;
         this.connectTimeout = 10000;
         this.readTimeout = 10000;
         this.writeTimeout = 10000;
         this.minWebSocketMessageToCompress = 1024L;
      }

      internal constructor(okHttpClient: OkHttpClient) : this() {
         this.dispatcher = var1.dispatcher();
         this.connectionPool = var1.connectionPool();
         CollectionsKt.addAll(this.interceptors, var1.interceptors());
         CollectionsKt.addAll(this.networkInterceptors, var1.networkInterceptors());
         this.eventListenerFactory = var1.eventListenerFactory();
         this.retryOnConnectionFailure = var1.retryOnConnectionFailure();
         this.authenticator = var1.authenticator();
         this.followRedirects = var1.followRedirects();
         this.followSslRedirects = var1.followSslRedirects();
         this.cookieJar = var1.cookieJar();
         this.cache = var1.cache();
         this.dns = var1.dns();
         this.proxy = var1.proxy();
         this.proxySelector = var1.proxySelector();
         this.proxyAuthenticator = var1.proxyAuthenticator();
         this.socketFactory = var1.socketFactory();
         this.sslSocketFactoryOrNull = OkHttpClient.access$getSslSocketFactoryOrNull$p(var1);
         this.x509TrustManagerOrNull = var1.x509TrustManager();
         this.connectionSpecs = var1.connectionSpecs();
         this.protocols = var1.protocols();
         this.hostnameVerifier = var1.hostnameVerifier();
         this.certificatePinner = var1.certificatePinner();
         this.certificateChainCleaner = var1.certificateChainCleaner();
         this.callTimeout = var1.callTimeoutMillis();
         this.connectTimeout = var1.connectTimeoutMillis();
         this.readTimeout = var1.readTimeoutMillis();
         this.writeTimeout = var1.writeTimeoutMillis();
         this.pingInterval = var1.pingIntervalMillis();
         this.minWebSocketMessageToCompress = var1.minWebSocketMessageToCompress();
         this.routeDatabase = var1.getRouteDatabase();
      }

      public inline fun addInterceptor(crossinline block: (Chain) -> Response): okhttp3.OkHttpClient.Builder {
         return this.addInterceptor(new Interceptor(var1) {
            final Function1 $block;

            {
               this.$block = var1;
            }

            @Override
            public final Response intercept(Interceptor.Chain var1) {
               return this.$block.invoke(var1) as Response;
            }
         });
      }

      public inline fun addNetworkInterceptor(crossinline block: (Chain) -> Response): okhttp3.OkHttpClient.Builder {
         return this.addNetworkInterceptor(new Interceptor(var1) {
            final Function1 $block;

            {
               this.$block = var1;
            }

            @Override
            public final Response intercept(Interceptor.Chain var1) {
               return this.$block.invoke(var1) as Response;
            }
         });
      }

      public fun addInterceptor(interceptor: Interceptor): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.interceptors.add(var1);
         return var2;
      }

      public fun addNetworkInterceptor(interceptor: Interceptor): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.networkInterceptors.add(var1);
         return var2;
      }

      public fun authenticator(authenticator: Authenticator): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.authenticator = var1;
         return var2;
      }

      public fun build(): OkHttpClient {
         return new OkHttpClient(this);
      }

      public fun cache(cache: Cache?): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.cache = var1;
         return var2;
      }

      public fun callTimeout(timeout: Long, unit: TimeUnit): okhttp3.OkHttpClient.Builder {
         var var4: OkHttpClient.Builder = this;
         this.callTimeout = Util.checkDuration("timeout", var1, var3);
         return var4;
      }

      public fun callTimeout(duration: Duration): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.callTimeout(var1.toMillis(), TimeUnit.MILLISECONDS);
         return var2;
      }

      public fun certificatePinner(certificatePinner: CertificatePinner): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 == this.certificatePinner xor true) {
            var2.routeDatabase = null as RouteDatabase;
         }

         var2.certificatePinner = var1;
         return var2;
      }

      public fun connectTimeout(timeout: Long, unit: TimeUnit): okhttp3.OkHttpClient.Builder {
         var var4: OkHttpClient.Builder = this;
         this.connectTimeout = Util.checkDuration("timeout", var1, var3);
         return var4;
      }

      public fun connectTimeout(duration: Duration): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.connectTimeout(var1.toMillis(), TimeUnit.MILLISECONDS);
         return var2;
      }

      public fun connectionPool(connectionPool: ConnectionPool): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.connectionPool = var1;
         return var2;
      }

      public fun connectionSpecs(connectionSpecs: List<ConnectionSpec>): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 == this.connectionSpecs xor true) {
            var2.routeDatabase = null as RouteDatabase;
         }

         var2.connectionSpecs = Util.toImmutableList(var1);
         return var2;
      }

      public fun cookieJar(cookieJar: CookieJar): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.cookieJar = var1;
         return var2;
      }

      public fun dispatcher(dispatcher: Dispatcher): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.dispatcher = var1;
         return var2;
      }

      public fun dns(dns: Dns): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 == this.dns xor true) {
            var2.routeDatabase = null as RouteDatabase;
         }

         var2.dns = var1;
         return var2;
      }

      public fun eventListener(eventListener: EventListener): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.eventListenerFactory = Util.asFactory(var1);
         return var2;
      }

      public fun eventListenerFactory(eventListenerFactory: Factory): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.eventListenerFactory = var1;
         return var2;
      }

      public fun followRedirects(followRedirects: Boolean): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.followRedirects = var1;
         return var2;
      }

      public fun followSslRedirects(followProtocolRedirects: Boolean): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.followSslRedirects = var1;
         return var2;
      }

      public fun hostnameVerifier(hostnameVerifier: HostnameVerifier): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 == this.hostnameVerifier xor true) {
            var2.routeDatabase = null as RouteDatabase;
         }

         var2.hostnameVerifier = var1;
         return var2;
      }

      public fun interceptors(): MutableList<Interceptor> {
         return this.interceptors;
      }

      public fun minWebSocketMessageToCompress(bytes: Long): okhttp3.OkHttpClient.Builder {
         var var4: OkHttpClient.Builder = this;
         var var3: Boolean;
         if (var1 >= 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var4.minWebSocketMessageToCompress = var1;
            return var4;
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("minWebSocketMessageToCompress must be positive: ");
            var5.append(var1);
            throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
         }
      }

      public fun networkInterceptors(): MutableList<Interceptor> {
         return this.networkInterceptors;
      }

      public fun pingInterval(interval: Long, unit: TimeUnit): okhttp3.OkHttpClient.Builder {
         var var4: OkHttpClient.Builder = this;
         this.pingInterval = Util.checkDuration("interval", var1, var3);
         return var4;
      }

      public fun pingInterval(duration: Duration): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.pingInterval(var1.toMillis(), TimeUnit.MILLISECONDS);
         return var2;
      }

      public fun protocols(protocols: List<Protocol>): okhttp3.OkHttpClient.Builder {
         var var5: OkHttpClient.Builder = this;
         var1 = CollectionsKt.toMutableList(var1);
         var var2: Boolean;
         if (!var1.contains(Protocol.H2_PRIOR_KNOWLEDGE) && !var1.contains(Protocol.HTTP_1_1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         if (!var2) {
            var var11: StringBuilder = new StringBuilder();
            var11.append("protocols must contain h2_prior_knowledge or http/1.1: ");
            var11.append(var1);
            throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
         } else {
            label35: {
               if (var1.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
                  var2 = false;
                  if (var1.size() > 1) {
                     break label35;
                  }
               }

               var2 = true;
            }

            if (var2) {
               if (var1.contains(Protocol.HTTP_1_0) xor true) {
                  Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
                  if (var1.contains(null) xor true) {
                     var1.remove(Protocol.SPDY_3);
                     if (var1 == var5.protocols xor true) {
                        var5.routeDatabase = null as RouteDatabase;
                     }

                     var1 = Collections.unmodifiableList(var1);
                     var5.protocols = var1;
                     return var5;
                  } else {
                     throw (new IllegalArgumentException("protocols must not contain null".toString())) as java.lang.Throwable;
                  }
               } else {
                  var var10: StringBuilder = new StringBuilder();
                  var10.append("protocols must not contain http/1.0: ");
                  var10.append(var1);
                  throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
               }
            } else {
               var var9: StringBuilder = new StringBuilder();
               var9.append("protocols containing h2_prior_knowledge cannot use other protocols: ");
               var9.append(var1);
               throw (new IllegalArgumentException(var9.toString().toString())) as java.lang.Throwable;
            }
         }
      }

      public fun proxy(proxy: Proxy?): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 == this.proxy xor true) {
            var2.routeDatabase = null as RouteDatabase;
         }

         var2.proxy = var1;
         return var2;
      }

      public fun proxyAuthenticator(proxyAuthenticator: Authenticator): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 == this.proxyAuthenticator xor true) {
            var2.routeDatabase = null as RouteDatabase;
         }

         var2.proxyAuthenticator = var1;
         return var2;
      }

      public fun proxySelector(proxySelector: ProxySelector): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 == this.proxySelector xor true) {
            var2.routeDatabase = null as RouteDatabase;
         }

         var2.proxySelector = var1;
         return var2;
      }

      public fun readTimeout(timeout: Long, unit: TimeUnit): okhttp3.OkHttpClient.Builder {
         var var4: OkHttpClient.Builder = this;
         this.readTimeout = Util.checkDuration("timeout", var1, var3);
         return var4;
      }

      public fun readTimeout(duration: Duration): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.readTimeout(var1.toMillis(), TimeUnit.MILLISECONDS);
         return var2;
      }

      public fun retryOnConnectionFailure(retryOnConnectionFailure: Boolean): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.retryOnConnectionFailure = var1;
         return var2;
      }

      public fun socketFactory(socketFactory: SocketFactory): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 is SSLSocketFactory xor true) {
            if (var1 == var2.socketFactory xor true) {
               var2.routeDatabase = null as RouteDatabase;
            }

            var2.socketFactory = var1;
            return var2;
         } else {
            throw (new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString())) as java.lang.Throwable;
         }
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "Use the sslSocketFactory overload that accepts a X509TrustManager.")
      public fun sslSocketFactory(sslSocketFactory: SSLSocketFactory): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         if (var1 == this.sslSocketFactoryOrNull xor true) {
            var2.routeDatabase = null as RouteDatabase;
         }

         var2.sslSocketFactoryOrNull = var1;
         var var3: X509TrustManager = Platform.Companion.get().trustManager(var1);
         if (var3 != null) {
            var2.x509TrustManagerOrNull = var3;
            var var6: Platform = Platform.Companion.get();
            var var4: X509TrustManager = var2.x509TrustManagerOrNull;
            var2.certificateChainCleaner = var6.buildCertificateChainCleaner(var4);
            return var2;
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("Unable to extract the trust manager on ");
            var5.append(Platform.Companion.get());
            var5.append(", ");
            var5.append("sslSocketFactory is ");
            var5.append(var1.getClass());
            throw (new IllegalStateException(var5.toString())) as java.lang.Throwable;
         }
      }

      public fun sslSocketFactory(sslSocketFactory: SSLSocketFactory, trustManager: X509TrustManager): okhttp3.OkHttpClient.Builder {
         var var3: OkHttpClient.Builder = this;
         if (var1 == this.sslSocketFactoryOrNull xor true || var2 == this.x509TrustManagerOrNull xor true) {
            var3.routeDatabase = null as RouteDatabase;
         }

         var3.sslSocketFactoryOrNull = var1;
         var3.certificateChainCleaner = CertificateChainCleaner.Companion.get(var2);
         var3.x509TrustManagerOrNull = var2;
         return var3;
      }

      public fun writeTimeout(timeout: Long, unit: TimeUnit): okhttp3.OkHttpClient.Builder {
         var var4: OkHttpClient.Builder = this;
         this.writeTimeout = Util.checkDuration("timeout", var1, var3);
         return var4;
      }

      public fun writeTimeout(duration: Duration): okhttp3.OkHttpClient.Builder {
         var var2: OkHttpClient.Builder = this;
         this.writeTimeout(var1.toMillis(), TimeUnit.MILLISECONDS);
         return var2;
      }
   }

   companion object Companion private constructor() {
      internal final val DEFAULT_CONNECTION_SPECS: List<ConnectionSpec>
      internal final val DEFAULT_PROTOCOLS: List<Protocol>

   }
}
