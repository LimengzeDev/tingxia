package okhttp3.internal.platform

import java.security.KeyStore
import java.security.Provider
import java.security.cert.X509Certificate
import java.util.Arrays
import java.util.Objects
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSession
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import org.conscrypt.Conscrypt
import org.conscrypt.ConscryptHostnameVerifier
import org.conscrypt.Conscrypt.Version

class ConscryptPlatform private constructor() : Platform {
   @JvmStatic
   public ConscryptPlatform.Companion Companion;
   @JvmStatic
   private boolean isSupported;

   private final val provider: Provider

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @JvmStatic
   fun {
      var var3: ConscryptPlatform.Companion = new ConscryptPlatform.Companion(null);
      Companion = var3;

      var var0: Boolean;
      label30: {
         var var2: Boolean;
         label29: {
            label34: {
               try {
                  Class.forName("org.conscrypt.Conscrypt$Version", false, var3.getClass().getClassLoader());
               } catch (ClassNotFoundException | NoClassDefFoundError var5) {
                  break label34;
               }

               var0 = false;

               try {
                  if (!Conscrypt.isAvailable()) {
                     break label30;
                  }

                  var2 = var3.atLeastVersion(2, 1, 0);
                  break label29;
               } catch (ClassNotFoundException | NoClassDefFoundError var4) {
               }
            }

            var0 = false;
            break label30;
         }

         var0 = false;
         if (var2) {
            var0 = true;
         }
      }

      isSupported = var0;
   }

   init {
      var var1: Provider = Conscrypt.newProvider();
      this.provider = var1;
   }

   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      if (Conscrypt.isConscrypt(var1)) {
         Conscrypt.setUseSessionTickets(var1, true);
         var var4: Array<Any> = Platform.Companion.alpnProtocolNames(var3).toArray(new java.lang.String[0]);
         Objects.requireNonNull(var4, "null cannot be cast to non-null type kotlin.Array<T>");
         Conscrypt.setApplicationProtocols(var1, var4 as java.lang.String[]);
      } else {
         super.configureTlsExtensions(var1, var2, var3);
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var2: java.lang.String;
      if (Conscrypt.isConscrypt(var1)) {
         var2 = Conscrypt.getApplicationProtocol(var1);
      } else {
         var2 = super.getSelectedProtocol(var1);
      }

      return var2;
   }

   public override fun newSSLContext(): SSLContext {
      var var1: SSLContext = SSLContext.getInstance("TLS", this.provider);
      return var1;
   }

   public override fun newSslSocketFactory(trustManager: X509TrustManager): SSLSocketFactory {
      var var2: SSLContext = this.newSSLContext();
      var2.init(null, new TrustManager[]{var1}, null);
      var var3: SSLSocketFactory = var2.getSocketFactory();
      return var3;
   }

   public override fun platformTrustManager(): X509TrustManager {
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
         var var7: X509TrustManager = var6 as X509TrustManager;
         Conscrypt.setHostnameVerifier(var6 as X509TrustManager, ConscryptPlatform.DisabledHostnameVerifier.INSTANCE);
         return var7;
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Unexpected default trust managers: ");
         var var8: java.lang.String = Arrays.toString((Object[])var4);
         var5.append(var8);
         throw (new IllegalStateException(var5.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun trustManager(sslSocketFactory: SSLSocketFactory): X509TrustManager? {
      return null;
   }

   companion object Companion private constructor() {
      public final val isSupported: Boolean


      public fun atLeastVersion(major: Int, minor: Int, patch: Int): Boolean {
         var var8: Version = Conscrypt.version();
         var var4: Int = var8.major();
         var var5: Boolean = true;
         if (var4 != var1) {
            if (var8.major() <= var1) {
               var5 = false;
            }

            return var5;
         } else if (var8.minor() != var2) {
            if (var8.minor() > var2) {
               var5 = true;
            } else {
               var5 = false;
            }

            return var5;
         } else {
            if (var8.patch() >= var3) {
               var5 = true;
            } else {
               var5 = false;
            }

            return var5;
         }
      }

      public fun buildIfSupported(): ConscryptPlatform? {
         var var1: Boolean = this.isSupported();
         var var2: ConscryptPlatform = null;
         if (var1) {
            var2 = new ConscryptPlatform(null);
         }

         return var2;
      }
   }

   internal object DisabledHostnameVerifier private constructor() : ConscryptHostnameVerifier {
      @JvmStatic
      public ConscryptPlatform.DisabledHostnameVerifier INSTANCE = new ConscryptPlatform.DisabledHostnameVerifier();


      public fun verify(hostname: String?, session: SSLSession?): Boolean {
         return true;
      }

      public open fun verify(certs: Array<out X509Certificate>?, hostname: String?, session: SSLSession?): Boolean {
         return true;
      }
   }
}
