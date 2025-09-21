package okhttp3.internal.platform

import java.security.KeyStore
import java.security.Provider
import java.util.Arrays
import java.util.Objects
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import org.bouncycastle.jsse.BCSSLParameters
import org.bouncycastle.jsse.BCSSLSocket
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider

class BouncyCastlePlatform private constructor() : Platform {
   @JvmStatic
   public BouncyCastlePlatform.Companion Companion;
   @JvmStatic
   private boolean isSupported;

   private final val provider: Provider = (new BouncyCastleJsseProvider()) as Provider

   @JvmStatic
   fun {
      var var1: BouncyCastlePlatform.Companion = new BouncyCastlePlatform.Companion(null);
      Companion = var1;
      var var0: Boolean = false;

      label13: {
         try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, var1.getClass().getClassLoader());
         } catch (ClassNotFoundException var2) {
            break label13;
         }

         var0 = true;
      }

      isSupported = var0;
   }


   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      if (var1 is BCSSLSocket) {
         var var5: BCSSLSocket = var1 as BCSSLSocket;
         var var4: BCSSLParameters = (var1 as BCSSLSocket).getParameters();
         var3 = Platform.Companion.alpnProtocolNames(var3);
         var var7: Array<Any> = var3.toArray(new java.lang.String[0]);
         Objects.requireNonNull(var7, "null cannot be cast to non-null type kotlin.Array<T>");
         var4.setApplicationProtocols(var7 as java.lang.String[]);
         var5.setParameters(var4);
      } else {
         super.configureTlsExtensions(var1, var2, var3);
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var3: java.lang.String;
      if (var1 is BCSSLSocket) {
         var var2: java.lang.String = (var1 as BCSSLSocket).getApplicationProtocol();
         if (var2 != null) {
            if (var2.hashCode() != 0) {
               return var2;
            }

            if (!var2.equals("")) {
               return var2;
            }
         }

         var3 = null;
      } else {
         var3 = super.getSelectedProtocol(var1);
      }

      return var3;
   }

   public override fun newSSLContext(): SSLContext {
      var var1: SSLContext = SSLContext.getInstance("TLS", this.provider);
      return var1;
   }

   public override fun platformTrustManager(): X509TrustManager {
      var var3: TrustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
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

   public override fun trustManager(sslSocketFactory: SSLSocketFactory): X509TrustManager? {
      throw (new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported with BouncyCastle")) as java.lang.Throwable;
   }

   companion object Companion private constructor() {
      public final val isSupported: Boolean


      public fun buildIfSupported(): BouncyCastlePlatform? {
         var var1: Boolean = this.isSupported();
         var var2: BouncyCastlePlatform = null;
         if (var1) {
            var2 = new BouncyCastlePlatform(null);
         }

         return var2;
      }
   }
}
