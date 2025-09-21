package okhttp3.internal.platform

import java.net.InetSocketAddress
import java.net.Socket
import java.security.GeneralSecurityException
import java.security.KeyStore
import java.security.Provider
import java.security.Security
import java.security.cert.X509Certificate
import java.util.ArrayList
import java.util.Arrays
import java.util.Objects
import java.util.logging.Level
import java.util.logging.Logger
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.internal.Util
import okhttp3.internal.platform.android.AndroidLog
import okhttp3.internal.tls.BasicCertificateChainCleaner
import okhttp3.internal.tls.BasicTrustRootIndex
import okhttp3.internal.tls.CertificateChainCleaner
import okhttp3.internal.tls.TrustRootIndex
import okio.Buffer

open class Platform {
   @JvmStatic
   public Platform.Companion Companion;
   @JvmStatic
   public int INFO = 4;
   @JvmStatic
   public int WARN = 5;
   @JvmStatic
   private Logger logger = Logger.getLogger(OkHttpClient.class.getName());
   @Volatile
   @JvmStatic
   private Platform platform;

   @JvmStatic
   fun {
      var var0: Platform.Companion = new Platform.Companion(null);
      Companion = var0;
      platform = Platform.Companion.access$findPlatform(var0);
   }


   @JvmStatic
   fun get(): Platform {
      return Companion.get();
   }

   public open fun afterHandshake(sslSocket: SSLSocket) {
   }

   public open fun buildCertificateChainCleaner(trustManager: X509TrustManager): CertificateChainCleaner {
      return new BasicCertificateChainCleaner(this.buildTrustRootIndex(var1));
   }

   public open fun buildTrustRootIndex(trustManager: X509TrustManager): TrustRootIndex {
      var var2: Array<X509Certificate> = var1.getAcceptedIssuers();
      return new BasicTrustRootIndex(Arrays.copyOf(var2, var2.length));
   }

   public open fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
   }

   @Throws(java/io/IOException::class)
   public open fun connectSocket(socket: Socket, address: InetSocketAddress, connectTimeout: Int) {
      var1.connect(var2, var3);
   }

   public fun getPrefix(): String {
      return "OkHttp";
   }

   public open fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      return null;
   }

   public open fun getStackTraceForCloseable(closer: String): Any? {
      var var2: java.lang.Throwable;
      if (logger.isLoggable(Level.FINE)) {
         var2 = new java.lang.Throwable(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public open fun isCleartextTrafficPermitted(hostname: String): Boolean {
      return true;
   }

   public open fun log(message: String, level: Int, t: Throwable?) {
      var var4: Level;
      if (var2 == 5) {
         var4 = Level.WARNING;
      } else {
         var4 = Level.INFO;
      }

      logger.log(var4, var1, var3);
   }

   public open fun logCloseableLeak(message: String, stackTrace: Any?) {
      var var3: java.lang.String = var1;
      if (var2 == null) {
         var var4: StringBuilder = new StringBuilder();
         var4.append(var1);
         var4.append(
            " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);"
         );
         var3 = var4.toString();
      }

      this.log(var3, 5, var2 as java.lang.Throwable);
   }

   public open fun newSSLContext(): SSLContext {
      var var1: SSLContext = SSLContext.getInstance("TLS");
      return var1;
   }

   public open fun newSslSocketFactory(trustManager: X509TrustManager): SSLSocketFactory {
      try {
         var var2: SSLContext = this.newSSLContext();
         var2.init(null, new TrustManager[]{var1}, null);
         var var5: SSLSocketFactory = var2.getSocketFactory();
         return var5;
      } catch (GeneralSecurityException var3) {
         var var4: StringBuilder = new StringBuilder();
         var4.append("No System TLS: ");
         var4.append(var3);
         throw (new AssertionError(var4.toString(), var3)) as java.lang.Throwable;
      }
   }

   public open fun platformTrustManager(): X509TrustManager {
      var var3: TrustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
      var3.init(null as KeyStore);
      var var4: Array<TrustManager> = var3.getTrustManagers();
      var var2: Int = var4.length;
      var var1: Boolean = true;
      if (var2 != 1 || var4[0] !is X509TrustManager) {
         var1 = false;
      }

      if (var1) {
         var var6: TrustManager = var4[0];
         Objects.requireNonNull(var4[0], "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
         return var6 as X509TrustManager;
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Unexpected default trust managers: ");
         var var7: java.lang.String = Arrays.toString((Object[])var4);
         var5.append(var7);
         throw (new IllegalStateException(var5.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun toString(): String {
      var var1: java.lang.String = this.getClass().getSimpleName();
      return var1;
   }

   public open fun trustManager(sslSocketFactory: SSLSocketFactory): X509TrustManager? {
      var var10000: RuntimeException;
      label44: {
         try {
            var var3: Class = Class.forName("sun.security.ssl.SSLContextImpl");
            var8 = Util.readFieldOrNull(var1, var3, "context");
         } catch (ClassNotFoundException var6) {
            return null;
         } catch (RuntimeException var7) {
            var10000 = var7;
            break label44;
         }

         if (var8 == null) {
            return null;
         }

         try {
            return Util.readFieldOrNull(var8, X509TrustManager.class, "trustManager");
         } catch (ClassNotFoundException var4) {
            return null;
         } catch (RuntimeException var5) {
            var10000 = var5;
         }
      }

      if (var10000.getClass().getName() == "java.lang.reflect.InaccessibleObjectException" xor true) {
         throw var10000 as java.lang.Throwable;
      } else {
         return null;
      }
   }

   companion object Companion private constructor() {
      public const val INFO: Int
      public const val WARN: Int
      public final val isAndroid: Boolean
         public final get() {
            return "Dalvik" == System.getProperty("java.vm.name");
         }

      private final val isBouncyCastlePreferred: Boolean
         private final get() {
            var var1: Provider = Security.getProviders()[0];
            return "BC" == var1.getName();
         }

      private final val isConscryptPreferred: Boolean
         private final get() {
            var var1: Provider = Security.getProviders()[0];
            return "Conscrypt" == var1.getName();
         }

      private final val isOpenJSSEPreferred: Boolean
         private final get() {
            var var1: Provider = Security.getProviders()[0];
            return "OpenJSSE" == var1.getName();
         }

      private final val logger: Logger
      private final var platform: Platform


      private fun findAndroidPlatform(): Platform {
         AndroidLog.INSTANCE.enable();
         var var1: Platform = Android10Platform.Companion.buildIfSupported();
         if (var1 == null) {
            var1 = AndroidPlatform.Companion.buildIfSupported();
         }

         return var1;
      }

      private fun findJvmPlatform(): Platform {
         var var1: Platform.Companion = this;
         if (this.isConscryptPreferred()) {
            var var2: ConscryptPlatform = ConscryptPlatform.Companion.buildIfSupported();
            if (var2 != null) {
               return var2;
            }
         }

         if (var1.isBouncyCastlePreferred()) {
            var var6: BouncyCastlePlatform = BouncyCastlePlatform.Companion.buildIfSupported();
            if (var6 != null) {
               return var6;
            }
         }

         if (var1.isOpenJSSEPreferred()) {
            var var3: OpenJSSEPlatform = OpenJSSEPlatform.Companion.buildIfSupported();
            if (var3 != null) {
               return var3;
            }
         }

         var var4: Jdk9Platform = Jdk9Platform.Companion.buildIfSupported();
         if (var4 != null) {
            return var4;
         } else {
            var var5: Platform = Jdk8WithJettyBootPlatform.Companion.buildIfSupported();
            return var5 ?: new Platform();
         }
      }

      private fun findPlatform(): Platform {
         var var1: Platform.Companion = this;
         var var2: Platform;
         if (this.isAndroid()) {
            var2 = var1.findAndroidPlatform();
         } else {
            var2 = var1.findJvmPlatform();
         }

         return var2;
      }

      public fun alpnProtocolNames(protocols: List<Protocol>): List<String> {
         var var3: java.lang.Iterable = var1;
         var var5: java.util.Collection = new ArrayList();

         for (Object var4 : var3) {
            var var2: Boolean;
            if (var4 as Protocol != Protocol.HTTP_1_0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               var5.add(var4);
            }
         }

         var var6: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5 as java.util.List, 10));
         var var9: java.util.Iterator = (var5 as java.util.List).iterator();

         while (var9.hasNext()) {
            var6.add((var9.next() as Protocol).toString());
         }

         return var6 as java.util.List<java.lang.String>;
      }

      public fun concatLengthPrefixed(protocols: List<Protocol>): ByteArray {
         var var2: Buffer = new Buffer();

         for (java.lang.String var4 : this.alpnProtocolNames(var1)) {
            var2.writeByte(var4.length());
            var2.writeUtf8(var4);
         }

         return var2.readByteArray();
      }

      public fun get(): Platform {
         return Platform.access$getPlatform$cp();
      }

      public fun resetForTests(platform: Platform) {
         Platform.access$setPlatform$cp(var1);
      }
   }
}
