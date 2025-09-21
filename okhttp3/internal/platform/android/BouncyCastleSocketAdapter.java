package okhttp3.internal.platform.android

import java.util.Objects
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import okhttp3.internal.platform.BouncyCastlePlatform
import okhttp3.internal.platform.Platform
import okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
import org.bouncycastle.jsse.BCSSLParameters
import org.bouncycastle.jsse.BCSSLSocket

class BouncyCastleSocketAdapter : SocketAdapter {
   @JvmStatic
   public BouncyCastleSocketAdapter.Companion Companion = new BouncyCastleSocketAdapter.Companion(null);
   @JvmStatic
   private DeferredSocketAdapter.Factory factory = new DeferredSocketAdapter.Factory() {
      @Override
      public SocketAdapter create(SSLSocket var1) {
         return new BouncyCastleSocketAdapter();
      }

      @Override
      public boolean matchesSocket(SSLSocket var1) {
         var var2: Boolean;
         if (BouncyCastlePlatform.Companion.isSupported() && var1 is BCSSLSocket) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };


   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      if (this.matchesSocket(var1)) {
         var var4: BCSSLSocket = var1 as BCSSLSocket;
         var var5: BCSSLParameters = (var1 as BCSSLSocket).getParameters();
         var var6: Array<Any> = Platform.Companion.alpnProtocolNames(var3).toArray(new java.lang.String[0]);
         Objects.requireNonNull(var6, "null cannot be cast to non-null type kotlin.Array<T>");
         var5.setApplicationProtocols(var6 as java.lang.String[]);
         var4.setParameters(var5);
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var2: java.lang.String = (var1 as BCSSLSocket).getApplicationProtocol();
      if (var2 != null) {
         if (var2.hashCode() != 0) {
            return var2;
         }

         if (!var2.equals("")) {
            return var2;
         }
      }

      return null;
   }

   public override fun isSupported(): Boolean {
      return BouncyCastlePlatform.Companion.isSupported();
   }

   public override fun matchesSocket(sslSocket: SSLSocket): Boolean {
      return var1 is BCSSLSocket;
   }

   override fun matchesSocketFactory(var1: SSLSocketFactory): Boolean {
      return SocketAdapter.DefaultImpls.matchesSocketFactory(this, var1);
   }

   override fun trustManager(var1: SSLSocketFactory): X509TrustManager {
      return SocketAdapter.DefaultImpls.trustManager(this, var1);
   }

   companion object Companion private constructor() {
      public final val factory: Factory

   }
}
