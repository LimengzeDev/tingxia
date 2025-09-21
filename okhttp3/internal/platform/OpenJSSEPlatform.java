package okhttp3.internal.platform

import java.security.KeyStore
import java.security.Provider
import java.util.Arrays
import java.util.Objects
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLParameters
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import org.openjsse.net.ssl.OpenJSSE

class OpenJSSEPlatform private constructor() : Platform {
   @JvmStatic
   public OpenJSSEPlatform.Companion Companion;
   @JvmStatic
   private boolean isSupported;

   private final val provider: Provider = (new OpenJSSE()) as Provider

   @JvmStatic
   fun {
      var var1: OpenJSSEPlatform.Companion = new OpenJSSEPlatform.Companion(null);
      Companion = var1;
      var var0: Boolean = false;

      label13: {
         try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, var1.getClass().getClassLoader());
         } catch (ClassNotFoundException var2) {
            break label13;
         }

         var0 = true;
      }

      isSupported = var0;
   }


   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      if (var1 is org.openjsse.javax.net.ssl.SSLSocket) {
         var var6: org.openjsse.javax.net.ssl.SSLSocket = var1 as org.openjsse.javax.net.ssl.SSLSocket;
         var var5: SSLParameters = (var1 as org.openjsse.javax.net.ssl.SSLSocket).getSSLParameters();
         if (var5 is org.openjsse.javax.net.ssl.SSLParameters) {
            var var4: java.util.List = Platform.Companion.alpnProtocolNames(var3);
            var var7: org.openjsse.javax.net.ssl.SSLParameters = var5 as org.openjsse.javax.net.ssl.SSLParameters;
            var var8: Array<Any> = var4.toArray(new java.lang.String[0]);
            Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Array<T>");
            var7.setApplicationProtocols(var8 as java.lang.String[]);
            var6.setSSLParameters(var5);
         }
      } else {
         super.configureTlsExtensions(var1, var2, var3);
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var3: java.lang.String;
      if (var1 is org.openjsse.javax.net.ssl.SSLSocket) {
         var var2: java.lang.String = (var1 as org.openjsse.javax.net.ssl.SSLSocket).getApplicationProtocol();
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
      var var1: SSLContext = SSLContext.getInstance("TLSv1.3", this.provider);
      return var1;
   }

   public override fun platformTrustManager(): X509TrustManager {
      var var3: TrustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.provider);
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
      throw (new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported with OpenJSSE")) as java.lang.Throwable;
   }

   companion object Companion private constructor() {
      public final val isSupported: Boolean


      public fun buildIfSupported(): OpenJSSEPlatform? {
         var var1: Boolean = this.isSupported();
         var var2: OpenJSSEPlatform = null;
         if (var1) {
            var2 = new OpenJSSEPlatform(null);
         }

         return var2;
      }
   }
}
