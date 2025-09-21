package okhttp3.internal.connection

import java.io.IOException
import java.lang.ref.Reference
import java.net.ConnectException
import java.net.ProtocolException
import java.net.Proxy
import java.net.Socket
import java.net.UnknownServiceException
import java.net.Proxy.Type
import java.security.Principal
import java.security.cert.Certificate
import java.security.cert.X509Certificate
import java.util.ArrayList
import java.util.Objects
import java.util.concurrent.TimeUnit
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLPeerUnverifiedException
import javax.net.ssl.SSLSession
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import kotlin.jvm.functions.Function0
import okhttp3.Address
import okhttp3.Call
import okhttp3.CertificatePinner
import okhttp3.Connection
import okhttp3.ConnectionSpec
import okhttp3.EventListener
import okhttp3.Handshake
import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import okhttp3.internal.Util
import okhttp3.internal.concurrent.TaskRunner
import okhttp3.internal.http.ExchangeCodec
import okhttp3.internal.http.RealInterceptorChain
import okhttp3.internal.http1.Http1ExchangeCodec
import okhttp3.internal.http2.ConnectionShutdownException
import okhttp3.internal.http2.ErrorCode
import okhttp3.internal.http2.Http2Connection
import okhttp3.internal.http2.Http2ExchangeCodec
import okhttp3.internal.http2.Http2Stream
import okhttp3.internal.http2.Settings
import okhttp3.internal.http2.StreamResetException
import okhttp3.internal.platform.Platform
import okhttp3.internal.tls.CertificateChainCleaner
import okhttp3.internal.tls.OkHostnameVerifier
import okhttp3.internal.ws.RealWebSocket
import okhttp3.internal.ws.RealWebSocket.Streams
import okio.BufferedSink
import okio.BufferedSource
import okio.Okio

class RealConnection(connectionPool: RealConnectionPool, route: Route) : Http2Connection.Listener, Connection {
   @JvmStatic
   public RealConnection.Companion Companion = new RealConnection.Companion(null);
   @JvmStatic
   public long IDLE_CONNECTION_HEALTHY_NS = 10000000000L;
   @JvmStatic
   private int MAX_TUNNEL_ATTEMPTS = 21;
   @JvmStatic
   private java.lang.String NPE_THROW_WITH_NULL = "throw with null exception";

   private final var allocationLimit: Int
   public final val calls: MutableList<Reference<RealCall>>
   public final val connectionPool: RealConnectionPool
   private final var handshake: Handshake?
   private final var http2Connection: Http2Connection?
   internal final var idleAtNs: Long
   internal final val isMultiplexed: Boolean
      internal final get() {
         var var1: Boolean;
         if (this.http2Connection != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   private final var noCoalescedConnections: Boolean
   public final var noNewExchanges: Boolean
      internal set
   private final var protocol: Protocol?
   private final var rawSocket: Socket?
   private final var refusedStreamCount: Int
   private final val route: Route
   internal final var routeFailureCount: Int
   private final var sink: BufferedSink?
   private final var socket: Socket?
   private final var source: BufferedSource?
   private final var successCount: Int

   init {
      this.connectionPool = var1;
      this.route = var2;
      this.allocationLimit = 1;
      this.calls = new ArrayList<>();
      this.idleAtNs = java.lang.Long.MAX_VALUE;
   }

   private fun certificateSupportHost(url: HttpUrl, handshake: Handshake): Boolean {
      var var5: java.util.List = var2.peerCertificates();
      if (var5.isEmpty() xor true) {
         var var7: OkHostnameVerifier = OkHostnameVerifier.INSTANCE;
         var var6: java.lang.String = var1.host();
         var var8: Any = var5.get(0);
         Objects.requireNonNull(var8, "null cannot be cast to non-null type java.security.cert.X509Certificate");
         if (var7.verify(var6, var8 as X509Certificate)) {
            return true;
         }
      }

      return false;
   }

   @Throws(java/io/IOException::class)
   private fun connectSocket(connectTimeout: Int, readTimeout: Int, call: Call, eventListener: EventListener) {
      var var7: Proxy;
      var var13: Socket;
      label41: {
         var7 = this.route.proxy();
         var var8: Address = this.route.address();
         var var6: Type = var7.type();
         if (var6 != null) {
            var var5: Int = RealConnection$WhenMappings.$EnumSwitchMapping$0[var6.ordinal()];
            if (var5 == 1 || var5 == 2) {
               var13 = var8.socketFactory().createSocket();
               break label41;
            }
         }

         var13 = new Socket(var7);
      }

      this.rawSocket = var13;
      var4.connectStart(var3, this.route.socketAddress(), var7);
      var13.setSoTimeout(var2);

      try {
         Platform.Companion.get().connectSocket(var13, this.route.socketAddress(), var1);
      } catch (ConnectException var9) {
         var var11: StringBuilder = new StringBuilder();
         var11.append("Failed to connect to ");
         var11.append(this.route.socketAddress());
         var var12: ConnectException = new ConnectException(var11.toString());
         var12.initCause(var9);
         throw var12 as java.lang.Throwable;
      }

      try {
         this.source = Okio.buffer(Okio.source(var13));
         this.sink = Okio.buffer(Okio.sink(var13));
      } catch (NullPointerException var10) {
         if (var10.getMessage() == "throw with null exception") {
            throw (new IOException(var10)) as java.lang.Throwable;
         }
      }
   }

   @Throws(java/io/IOException::class)
   private fun connectTls(connectionSpecSelector: ConnectionSpecSelector) {
      var var5: Address = this.route.address();
      var var2: SSLSocketFactory = var5.sslSocketFactory();

      label127: {
         var var10000: java.lang.Throwable;
         label126: {
            try {
               var234 = var2.createSocket(this.rawSocket, var5.url().host(), var5.url().port(), true);
            } catch (java.lang.Throwable var25) {
               var10000 = var25;
               break label126;
            }

            label123:
            if (var234 != null) {
               try {
                  var235 = var234 as SSLSocket;
               } catch (java.lang.Throwable var24) {
                  var10000 = var24;
                  break label123;
               }

               label132: {
                  var var238: ConnectionSpec;
                  try {
                     var238 = var1.configureSecureSocket(var235);
                     if (var238.supportsTlsExtensions()) {
                        Platform.Companion.get().configureTlsExtensions(var235, var5.url().host(), var5.protocols());
                     }
                  } catch (java.lang.Throwable var21) {
                     var10000 = var21;
                     break label132;
                  }

                  label113: {
                     label133: {
                        try {
                           var235.startHandshake();
                           var var6: SSLSession = var235.getSession();
                           var var222: Handshake.Companion = Handshake.Companion;
                           var223 = var222.get(var6);
                           var var7: HostnameVerifier = var5.hostnameVerifier();
                           if (!var7.verify(var5.url().host(), var6)) {
                              var var227: java.util.List = var223.peerCertificates();
                              if (!(var227.isEmpty() xor true)) {
                                 break label133;
                              }

                              var228 = var227.get(0);
                              break label113;
                           }
                        } catch (java.lang.Throwable var22) {
                           var10000 = var22;
                           break label132;
                        }

                        try {
                           var var242: CertificatePinner = var5.certificatePinner();
                           this.handshake = new Handshake(
                              var223.tlsVersion(),
                              var223.cipherSuite(),
                              var223.localCertificates(),
                              (new Function0<java.util.List<? extends Certificate>>(var242, var223, var5) {
                                 final Address $address;
                                 final CertificatePinner $certificatePinner;
                                 final Handshake $unverifiedHandshake;

                                 {
                                    super(0);
                                    this.$certificatePinner = var1;
                                    this.$unverifiedHandshake = var2;
                                    this.$address = var3;
                                 }

                                 public final java.util.List<Certificate> invoke() {
                                    var var1: CertificateChainCleaner = this.$certificatePinner.getCertificateChainCleaner$okhttp();
                                    return var1.clean(this.$unverifiedHandshake.peerCertificates(), this.$address.url().host());
                                 }
                              }) as Function0<? extends java.util.List<? extends Certificate>>
                           );
                           var242.check$okhttp(var5.url().host(), (new Function0<java.util.List<? extends X509Certificate>>(this) {
                              final RealConnection this$0;

                              {
                                 super(0);
                                 this.this$0 = var1;
                              }

                              public final java.util.List<X509Certificate> invoke() {
                                 var var1: Handshake = RealConnection.access$getHandshake$p(this.this$0);
                                 var var2: java.lang.Iterable = var1.peerCertificates();
                                 var var4: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));

                                 for (Certificate var3 : var2) {
                                    Objects.requireNonNull(var3, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                    var4.add(var3 as X509Certificate);
                                 }

                                 return var4 as java.util.List<X509Certificate>;
                              }
                           }) as Function0<? extends java.util.List<? extends X509Certificate>>);
                        } catch (java.lang.Throwable var20) {
                           var10000 = var20;
                           break label132;
                        }

                        var var225: java.lang.String = null;

                        try {
                           if (var238.supportsTlsExtensions()) {
                              var225 = Platform.Companion.get().getSelectedProtocol(var235);
                           }
                        } catch (java.lang.Throwable var19) {
                           var10000 = var19;
                           break label132;
                        }

                        try {
                           this.socket = var235;
                           this.source = Okio.buffer(Okio.source(var235));
                           this.sink = Okio.buffer(Okio.sink(var235));
                        } catch (java.lang.Throwable var18) {
                           var10000 = var18;
                           break label132;
                        }

                        var var226: Protocol;
                        if (var225 != null) {
                           try {
                              var226 = Protocol.Companion.get(var225);
                           } catch (java.lang.Throwable var17) {
                              var10000 = var17;
                              break label132;
                           }
                        } else {
                           try {
                              var226 = Protocol.HTTP_1_1;
                           } catch (java.lang.Throwable var16) {
                              var10000 = var16;
                              break label132;
                           }
                        }

                        try {
                           this.protocol = var226;
                        } catch (java.lang.Throwable var15) {
                           var10000 = var15;
                           break label132;
                        }

                        if (var235 != null) {
                           Platform.Companion.get().afterHandshake(var235);
                        }

                        return;
                     }

                     try {
                        var var237: StringBuilder = new StringBuilder();
                        var237.append("Hostname ");
                        var237.append(var5.url().host());
                        var237.append(" not verified (no certificates)");
                        throw (new SSLPeerUnverifiedException(var237.toString())) as java.lang.Throwable;
                     } catch (java.lang.Throwable var14) {
                        var10000 = var14;
                        break label132;
                     }
                  }

                  if (var228 == null) {
                     label79:
                     try {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                     } catch (java.lang.Throwable var12) {
                        var10000 = var12;
                        break label79;
                     }
                  } else {
                     label81:
                     try {
                        var var239: X509Certificate = var228 as X509Certificate;
                        var var236: StringBuilder = new StringBuilder();
                        var236.append("\n              |Hostname ");
                        var236.append(var5.url().host());
                        var236.append(" not verified:\n              |    certificate: ");
                        var236.append(CertificatePinner.Companion.pin(var239));
                        var236.append("\n              |    DN: ");
                        var var241: Principal = var239.getSubjectDN();
                        var236.append(var241.getName());
                        var236.append("\n              |    subjectAltNames: ");
                        var236.append(OkHostnameVerifier.INSTANCE.allSubjectAltNames(var239));
                        var236.append("\n              ");
                        throw (new SSLPeerUnverifiedException(StringsKt.trimMargin$default(var236.toString(), null, 1, null))) as java.lang.Throwable;
                     } catch (java.lang.Throwable var13) {
                        var10000 = var13;
                        break label81;
                     }
                  }
               }

               var231 = var10000;
               break label127;
            } else {
               label118:
               try {
                  throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
               } catch (java.lang.Throwable var23) {
                  var10000 = var23;
                  break label118;
               }
            }
         }

         var231 = var10000;
         var235 = null as SSLSocket;
      }

      if (var235 != null) {
         Platform.Companion.get().afterHandshake(var235);
      }

      if (var235 != null) {
         Util.closeQuietly(var235);
      }

      throw var231;
   }

   @Throws(java/io/IOException::class)
   private fun connectTunnel(connectTimeout: Int, readTimeout: Int, writeTimeout: Int, call: Call, eventListener: EventListener) {
      var var7: Request = this.createTunnelRequest();
      var var8: HttpUrl = var7.url();

      for (int var6 = 0; var6 < 21; var6++) {
         this.connectSocket(var1, var2, var4, var5);
         var7 = this.createTunnel(var2, var3, var7, var8);
         if (var7 == null) {
            break;
         }

         if (this.rawSocket != null) {
            Util.closeQuietly(this.rawSocket);
         }

         this.rawSocket = null as Socket;
         this.sink = null as BufferedSink;
         this.source = null as BufferedSource;
         var5.connectEnd(var4, this.route.socketAddress(), this.route.proxy(), null);
      }
   }

   @Throws(java/io/IOException::class)
   private fun createTunnel(readTimeout: Int, writeTimeout: Int, tunnelRequest: Request, url: HttpUrl): Request? {
      var var6: StringBuilder = new StringBuilder();
      var6.append("CONNECT ");
      var6.append(Util.toHostHeader(var4, true));
      var6.append(" HTTP/1.1");
      var var11: java.lang.String = var6.toString();

      var var13: Response;
      do {
         var var12: BufferedSource = this.source;
         var var9: BufferedSink = this.sink;
         var var8: Http1ExchangeCodec = new Http1ExchangeCodec(null, this, var12, var9);
         var12.timeout().timeout((long)var1, TimeUnit.MILLISECONDS);
         var9.timeout().timeout((long)var2, TimeUnit.MILLISECONDS);
         var8.writeRequest(var3.headers(), var11);
         var8.finishRequest();
         var var7: Response.Builder = var8.readResponseHeaders(false);
         var13 = var7.request(var3).build();
         var8.skipConnectBody(var13);
         var var5: Int = var13.code();
         if (var5 == 200) {
            if (var12.getBuffer().exhausted() && var9.getBuffer().exhausted()) {
               return null;
            }

            throw (new IOException("TLS tunnel buffered too many bytes!")) as java.lang.Throwable;
         }

         if (var5 != 407) {
            var var10: StringBuilder = new StringBuilder();
            var10.append("Unexpected response code for CONNECT: ");
            var10.append(var13.code());
            throw (new IOException(var10.toString())) as java.lang.Throwable;
         }

         var3 = this.route.address().proxyAuthenticator().authenticate(this.route, var13);
         if (var3 == null) {
            throw (new IOException("Failed to authenticate with proxy")) as java.lang.Throwable;
         }
      } while (!StringsKt.equals("close", Response.header$default(var13, "Connection", null, 2, null), true));

      return var3;
   }

   @Throws(java/io/IOException::class)
   private fun createTunnelRequest(): Request {
      var var1: Request = new Request.Builder()
         .url(this.route.address().url())
         .method("CONNECT", null)
         .header("Host", Util.toHostHeader(this.route.address().url(), true))
         .header("Proxy-Connection", "Keep-Alive")
         .header("User-Agent", "okhttp/4.9.3")
         .build();
      var var3: Request = this.route
         .address()
         .proxyAuthenticator()
         .authenticate(
            this.route,
            new Response.Builder()
               .request(var1)
               .protocol(Protocol.HTTP_1_1)
               .code(407)
               .message("Preemptive Authenticate")
               .body(Util.EMPTY_RESPONSE)
               .sentRequestAtMillis(-1L)
               .receivedResponseAtMillis(-1L)
               .header("Proxy-Authenticate", "OkHttp-Preemptive")
               .build()
         );
      if (var3 != null) {
         var1 = var3;
      }

      return var1;
   }

   @Throws(java/io/IOException::class)
   private fun establishProtocol(connectionSpecSelector: ConnectionSpecSelector, pingIntervalMillis: Int, call: Call, eventListener: EventListener) {
      if (this.route.address().sslSocketFactory() == null) {
         if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.socket = this.rawSocket;
            this.protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            this.startHttp2(var2);
         } else {
            this.socket = this.rawSocket;
            this.protocol = Protocol.HTTP_1_1;
         }
      } else {
         var4.secureConnectStart(var3);
         this.connectTls(var1);
         var4.secureConnectEnd(var3, this.handshake);
         if (this.protocol === Protocol.HTTP_2) {
            this.startHttp2(var2);
         }
      }
   }

   private fun routeMatchesAny(candidates: List<Route>): Boolean {
      var var6: java.lang.Iterable = var1;
      if (var1 !is java.util.Collection || !(var1 as java.util.Collection).isEmpty()) {
         for (Route var5 : var6) {
            var var2: Boolean;
            if (var5.proxy().type() === Type.DIRECT && this.route.proxy().type() === Type.DIRECT && this.route.socketAddress() == var5.socketAddress()) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               return true;
            }
         }
      }

      return false;
   }

   @Throws(java/io/IOException::class)
   private fun startHttp2(pingIntervalMillis: Int) {
      var var3: Socket = this.socket;
      var var4: BufferedSource = this.source;
      var var2: BufferedSink = this.sink;
      var3.setSoTimeout(0);
      var var5: Http2Connection = new Http2Connection.Builder(true, TaskRunner.INSTANCE)
         .socket(var3, this.route.address().url().host(), var4, var2)
         .listener(this)
         .pingIntervalMillis(var1)
         .build();
      this.http2Connection = var5;
      this.allocationLimit = Http2Connection.Companion.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
      Http2Connection.start$default(var5, false, null, 3, null);
   }

   private fun supportsUrl(url: HttpUrl): Boolean {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         var var9: StringBuilder = new StringBuilder();
         var9.append("Thread ");
         var var7: Thread = Thread.currentThread();
         var9.append(var7.getName());
         var9.append(" MUST hold lock on ");
         var9.append(this);
         throw (new AssertionError(var9.toString())) as java.lang.Throwable;
      } else {
         var var6: HttpUrl = this.route.address().url();
         if (var1.port() != var6.port()) {
            return false;
         } else if (var1.host() == var6.host()) {
            return true;
         } else {
            var var4: Boolean = false;
            if (!this.noCoalescedConnections) {
               var var8: Handshake = this.handshake;
               var4 = false;
               if (this.handshake != null) {
                  var4 = false;
                  if (this.certificateSupportHost(var1, var8)) {
                     var4 = true;
                  }
               }
            }

            return var4;
         }
      }
   }

   public fun cancel() {
      if (this.rawSocket != null) {
         Util.closeQuietly(this.rawSocket);
      }
   }

   public fun connect(
      connectTimeout: Int,
      readTimeout: Int,
      writeTimeout: Int,
      pingIntervalMillis: Int,
      connectionRetryEnabled: Boolean,
      call: Call,
      eventListener: EventListener
   ) {
      var var8: Boolean;
      if (this.protocol == null) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (!var8) {
         throw (new IllegalStateException("already connected".toString())) as java.lang.Throwable;
      } else {
         var var10: RouteException = null as RouteException;
         var var9: java.util.List = this.route.address().connectionSpecs();
         var var11: ConnectionSpecSelector = new ConnectionSpecSelector(var9);
         if (this.route.address().sslSocketFactory() == null) {
            if (!var9.contains(ConnectionSpec.CLEARTEXT)) {
               throw (new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"))) as java.lang.Throwable;
            }

            var var17: java.lang.String = this.route.address().url().host();
            if (!Platform.Companion.get().isCleartextTrafficPermitted(var17)) {
               var var16: StringBuilder = new StringBuilder();
               var16.append("CLEARTEXT communication to ");
               var16.append(var17);
               var16.append(" not permitted by network security policy");
               throw (new RouteException(new UnknownServiceException(var16.toString()))) as java.lang.Throwable;
            }
         } else if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw (new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"))) as java.lang.Throwable;
         }

         while (true) {
            label82: {
               label81: {
                  label80: {
                     try {
                        if (this.route.requiresTunnel()) {
                           this.connectTunnel(var1, var2, var3, var6, var7);
                           var19 = this.rawSocket;
                           break label80;
                        }
                     } catch (IOException var15) {
                        var18 = var15;
                        break label82;
                     }

                     try {
                        this.connectSocket(var1, var2, var6, var7);
                        break label81;
                     } catch (IOException var14) {
                        var18 = var14;
                        break label82;
                     }
                  }

                  if (var19 == null) {
                     break;
                  }
               }

               try {
                  this.establishProtocol(var11, var4, var6, var7);
                  var7.connectEnd(var6, this.route.socketAddress(), this.route.proxy(), this.protocol);
                  break;
               } catch (IOException var13) {
                  var18 = var13;
               }
            }

            if (this.socket != null) {
               Util.closeQuietly(this.socket);
            }

            if (this.rawSocket != null) {
               Util.closeQuietly(this.rawSocket);
            }

            this.socket = null as Socket;
            this.rawSocket = null as Socket;
            this.source = null as BufferedSource;
            this.sink = null as BufferedSink;
            this.handshake = null as Handshake;
            this.protocol = null as Protocol;
            this.http2Connection = null as Http2Connection;
            this.allocationLimit = 1;
            var7.connectFailed(var6, this.route.socketAddress(), this.route.proxy(), null, var18);
            if (var10 == null) {
               var10 = new RouteException(var18);
            } else {
               var10.addConnectException(var18);
            }

            if (!var5 || !var11.connectionFailed(var18)) {
               throw var10 as java.lang.Throwable;
            }
         }

         if (this.route.requiresTunnel() && this.rawSocket == null) {
            throw (new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"))) as java.lang.Throwable;
         } else {
            this.idleAtNs = System.nanoTime();
         }
      }
   }

   internal fun connectFailed(client: OkHttpClient, failedRoute: Route, failure: IOException) {
      if (var2.proxy().type() != Type.DIRECT) {
         var var4: Address = var2.address();
         var4.proxySelector().connectFailed(var4.url().uri(), var2.proxy().address(), var3);
      }

      var1.getRouteDatabase().failed(var2);
   }

   public override fun handshake(): Handshake? {
      return this.handshake;
   }

   internal fun incrementSuccessCount() {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.successCount++;
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun isEligible(address: Address, routes: List<Route>?): Boolean {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         var var6: StringBuilder = new StringBuilder();
         var6.append("Thread ");
         var var8: Thread = Thread.currentThread();
         var6.append(var8.getName());
         var6.append(" MUST hold lock on ");
         var6.append(this);
         throw (new AssertionError(var6.toString())) as java.lang.Throwable;
      } else {
         if (this.calls.size() < this.allocationLimit && !this.noNewExchanges) {
            if (!this.route.address().equalsNonHost$okhttp(var1)) {
               return false;
            }

            if (var1.url().host() == this.route().address().url().host()) {
               return true;
            }

            if (this.http2Connection == null) {
               return false;
            }

            if (var2 != null && this.routeMatchesAny(var2)) {
               if (var1.hostnameVerifier() != OkHostnameVerifier.INSTANCE) {
                  return false;
               }

               if (!this.supportsUrl(var1.url())) {
                  return false;
               }

               try {
                  var var7: CertificatePinner = var1.certificatePinner();
                  var var3: java.lang.String = var1.url().host();
                  var var5: Handshake = this.handshake();
                  var7.check(var3, var5.peerCertificates());
                  return true;
               } catch (SSLPeerUnverifiedException var4) {
               }
            }
         }

         return false;
      }
   }

   public fun isHealthy(doExtensiveChecks: Boolean): Boolean {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic okhttp3/internal/Util.assertionsEnabled Z
      // 03: ifeq 5a
      // 06: aload 0
      // 07: invokestatic java/lang/Thread.holdsLock (Ljava/lang/Object;)Z
      // 0a: ifne 10
      // 0d: goto 5a
      // 10: new java/lang/StringBuilder
      // 13: dup
      // 14: invokespecial java/lang/StringBuilder.<init> ()V
      // 17: astore 7
      // 19: aload 7
      // 1b: ldc_w "Thread "
      // 1e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 21: pop
      // 22: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 25: astore 6
      // 27: aload 6
      // 29: ldc_w "Thread.currentThread()"
      // 2c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 2f: aload 7
      // 31: aload 6
      // 33: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
      // 36: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 39: pop
      // 3a: aload 7
      // 3c: ldc_w " MUST NOT hold lock on "
      // 3f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 42: pop
      // 43: aload 7
      // 45: aload 0
      // 46: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 49: pop
      // 4a: new java/lang/AssertionError
      // 4d: dup
      // 4e: aload 7
      // 50: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 53: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 56: checkcast java/lang/Throwable
      // 59: athrow
      // 5a: invokestatic java/lang/System.nanoTime ()J
      // 5d: lstore 2
      // 5e: aload 0
      // 5f: getfield okhttp3/internal/connection/RealConnection.rawSocket Ljava/net/Socket;
      // 62: astore 8
      // 64: aload 8
      // 66: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 69: aload 0
      // 6a: getfield okhttp3/internal/connection/RealConnection.socket Ljava/net/Socket;
      // 6d: astore 7
      // 6f: aload 7
      // 71: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 74: aload 0
      // 75: getfield okhttp3/internal/connection/RealConnection.source Lokio/BufferedSource;
      // 78: astore 6
      // 7a: aload 6
      // 7c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 7f: aload 8
      // 81: invokevirtual java/net/Socket.isClosed ()Z
      // 84: ifne de
      // 87: aload 7
      // 89: invokevirtual java/net/Socket.isClosed ()Z
      // 8c: ifne de
      // 8f: aload 7
      // 91: invokevirtual java/net/Socket.isInputShutdown ()Z
      // 94: ifne de
      // 97: aload 7
      // 99: invokevirtual java/net/Socket.isOutputShutdown ()Z
      // 9c: ifeq a2
      // 9f: goto de
      // a2: aload 0
      // a3: getfield okhttp3/internal/connection/RealConnection.http2Connection Lokhttp3/internal/http2/Http2Connection;
      // a6: astore 8
      // a8: aload 8
      // aa: ifnull b4
      // ad: aload 8
      // af: lload 2
      // b0: invokevirtual okhttp3/internal/http2/Http2Connection.isHealthy (J)Z
      // b3: ireturn
      // b4: aload 0
      // b5: monitorenter
      // b6: aload 0
      // b7: getfield okhttp3/internal/connection/RealConnection.idleAtNs J
      // ba: lstore 4
      // bc: aload 0
      // bd: monitorexit
      // be: lload 2
      // bf: lload 4
      // c1: lsub
      // c2: ldc2_w 10000000000
      // c5: lcmp
      // c6: iflt d5
      // c9: iload 1
      // ca: ifeq d5
      // cd: aload 7
      // cf: aload 6
      // d1: invokestatic okhttp3/internal/Util.isHealthy (Ljava/net/Socket;Lokio/BufferedSource;)Z
      // d4: ireturn
      // d5: bipush 1
      // d6: ireturn
      // d7: astore 6
      // d9: aload 0
      // da: monitorexit
      // db: aload 6
      // dd: athrow
      // de: bipush 0
      // df: ireturn
   }

   @Throws(java/net/SocketException::class)
   internal fun newCodec(client: OkHttpClient, chain: RealInterceptorChain): ExchangeCodec {
      var var6: Socket = this.socket;
      var var3: BufferedSource = this.source;
      var var5: BufferedSink = this.sink;
      var var7: ExchangeCodec;
      if (this.http2Connection != null) {
         var7 = new Http2ExchangeCodec(var1, this, var2, this.http2Connection);
      } else {
         var6.setSoTimeout(var2.readTimeoutMillis());
         var3.timeout().timeout((long)var2.getReadTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
         var5.timeout().timeout((long)var2.getWriteTimeoutMillis$okhttp(), TimeUnit.MILLISECONDS);
         var7 = new Http1ExchangeCodec(var1, this, var3, var5);
      }

      return var7;
   }

   @Throws(java/net/SocketException::class)
   internal fun newWebSocketStreams(exchange: Exchange): Streams {
      var var2: Socket = this.socket;
      var var4: BufferedSource = this.source;
      var var3: BufferedSink = this.sink;
      var2.setSoTimeout(0);
      this.noNewExchanges$okhttp();
      return new RealWebSocket.Streams(var1, var4, var3, true, var4, var3) {
         final Exchange $exchange;
         final BufferedSink $sink;
         final BufferedSource $source;

         {
            super(var4, var5, var6);
            this.$exchange = var1;
            this.$source = var2;
            this.$sink = var3;
         }

         @Override
         public void close() {
            this.$exchange.bodyComplete(-1L, true, true, null);
         }
      };
   }

   internal fun noCoalescedConnections() {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.noCoalescedConnections = true;
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun noNewExchanges() {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.noNewExchanges = true;
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public override fun onSettings(connection: Http2Connection, settings: Settings) {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.allocationLimit = var2.getMaxConcurrentStreams();
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public override fun onStream(stream: Http2Stream) {
      var1.close(ErrorCode.REFUSED_STREAM, null);
   }

   public override fun protocol(): Protocol {
      var var1: Protocol = this.protocol;
      return var1;
   }

   public override fun route(): Route {
      return this.route;
   }

   public override fun socket(): Socket {
      var var1: Socket = this.socket;
      return var1;
   }

   public override fun toString(): String {
      var var2: StringBuilder;
      var var3: Any;
      label12: {
         var2 = new StringBuilder();
         var2.append("Connection{");
         var2.append(this.route.address().url().host());
         var2.append(':');
         var2.append(this.route.address().url().port());
         var2.append(',');
         var2.append(" proxy=");
         var2.append(this.route.proxy());
         var2.append(" hostAddress=");
         var2.append(this.route.socketAddress());
         var2.append(" cipherSuite=");
         if (this.handshake != null) {
            var3 = this.handshake.cipherSuite();
            if (var3 != null) {
               break label12;
            }
         }

         var3 = "none";
      }

      var2.append(var3);
      var2.append(" protocol=");
      var2.append(this.protocol);
      var2.append('}');
      return var2.toString();
   }

   internal fun trackFailure(call: RealCall, e: IOException?) {
      synchronized (this){} // $VF: monitorenter 

      label85: {
         var var10000: java.lang.Throwable;
         label89: {
            var var3: Int;
            label90: {
               label91: {
                  try {
                     if (var2 is StreamResetException) {
                        if ((var2 as StreamResetException).errorCode != ErrorCode.REFUSED_STREAM) {
                           break label91;
                        }

                        var3 = this.refusedStreamCount + 1;
                        this.refusedStreamCount += 1;
                        break label90;
                     }
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label89;
                  }

                  try {
                     if (this.isMultiplexed$okhttp() && var2 !is ConnectionShutdownException) {
                        break label85;
                     }
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break label89;
                  }

                  try {
                     this.noNewExchanges = true;
                     if (this.successCount != 0) {
                        break label85;
                     }
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break label89;
                  }

                  if (var2 != null) {
                     try {
                        this.connectFailed$okhttp(var1.getClient(), this.route, var2);
                     } catch (java.lang.Throwable var8) {
                        var10000 = var8;
                        break label89;
                     }
                  }

                  try {
                     this.routeFailureCount++;
                     break label85;
                  } catch (java.lang.Throwable var7) {
                     var10000 = var7;
                     break label89;
                  }
               }

               try {
                  if ((var2 as StreamResetException).errorCode === ErrorCode.CANCEL && var1.isCanceled()) {
                     break label85;
                  }
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label89;
               }

               try {
                  this.noNewExchanges = true;
                  this.routeFailureCount++;
                  break label85;
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label89;
               }
            }

            if (var3 <= 1) {
               break label85;
            }

            label53:
            try {
               this.noNewExchanges = true;
               this.routeFailureCount++;
               break label85;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label53;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }

   companion object Companion private constructor() {
      internal const val IDLE_CONNECTION_HEALTHY_NS: Long
      private const val MAX_TUNNEL_ATTEMPTS: Int
      private const val NPE_THROW_WITH_NULL: String


      public fun newTestConnection(connectionPool: RealConnectionPool, route: Route, socket: Socket, idleAtNs: Long): RealConnection {
         var var6: RealConnection = new RealConnection(var1, var2);
         RealConnection.access$setSocket$p(var6, var3);
         var6.setIdleAtNs$okhttp(var4);
         return var6;
      }
   }
}
