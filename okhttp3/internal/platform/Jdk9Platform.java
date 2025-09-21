package okhttp3.internal.platform

import java.util.Objects
import javax.net.ssl.SSLParameters
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol

open class Jdk9Platform : Platform {
   @JvmStatic
   public Jdk9Platform.Companion Companion = new Jdk9Platform.Companion(null);
   @JvmStatic
   private boolean isAvailable;

   @JvmStatic
   fun {
      var var1: Int = null;
      var var2: java.lang.String = System.getProperty("java.specification.version");
      if (var2 != null) {
         var1 = StringsKt.toIntOrNull(var2);
      }

      var var0: Boolean;
      label21: {
         var0 = true;
         if (var1 != null) {
            if (var1 >= 9) {
               break label21;
            }
         } else {
            try {
               SSLSocket::class.java.getMethod("getApplicationProtocol");
               break label21;
            } catch (NoSuchMethodException var3) {
            }
         }

         var0 = false;
      }

      isAvailable = var0;
   }


   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      var var4: SSLParameters = var1.getSSLParameters();
      var3 = Platform.Companion.alpnProtocolNames(var3);
      var var6: Array<Any> = var3.toArray(new java.lang.String[0]);
      Objects.requireNonNull(var6, "null cannot be cast to non-null type kotlin.Array<T>");
      var4.setApplicationProtocols(var6 as java.lang.String[]);
      var1.setSSLParameters(var4);
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      try {
         var7 = var1.getApplicationProtocol();
      } catch (UnsupportedOperationException var6) {
         return null;
      }

      if (var7 == null) {
         return null;
      } else {
         try {
            if (var7.hashCode() != 0) {
               return var7;
            }
         } catch (UnsupportedOperationException var5) {
            return null;
         }

         var var2: Boolean;
         try {
            var2 = var7.equals("");
         } catch (UnsupportedOperationException var4) {
            return null;
         }

         if (var2) {
            var7 = null;
         }

         return var7;
      }
   }

   public override fun trustManager(sslSocketFactory: SSLSocketFactory): X509TrustManager? {
      throw (new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+")) as java.lang.Throwable;
   }

   companion object Companion private constructor() {
      public final val isAvailable: Boolean


      public fun buildIfSupported(): Jdk9Platform? {
         var var1: Jdk9Platform;
         if (this.isAvailable()) {
            var1 = new Jdk9Platform();
         } else {
            var1 = null;
         }

         return var1;
      }
   }
}
