package okhttp3.internal.platform.android

import java.util.Objects
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import okhttp3.internal.platform.ConscryptPlatform
import okhttp3.internal.platform.Platform
import okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
import org.conscrypt.Conscrypt

class ConscryptSocketAdapter : SocketAdapter {
   @JvmStatic
   public ConscryptSocketAdapter.Companion Companion = new ConscryptSocketAdapter.Companion(null);
   @JvmStatic
   private DeferredSocketAdapter.Factory factory = new DeferredSocketAdapter.Factory() {
      @Override
      public SocketAdapter create(SSLSocket var1) {
         return new ConscryptSocketAdapter();
      }

      @Override
      public boolean matchesSocket(SSLSocket var1) {
         var var2: Boolean;
         if (ConscryptPlatform.Companion.isSupported() && Conscrypt.isConscrypt(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };


   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      if (this.matchesSocket(var1)) {
         Conscrypt.setUseSessionTickets(var1, true);
         var var4: Array<Any> = Platform.Companion.alpnProtocolNames(var3).toArray(new java.lang.String[0]);
         Objects.requireNonNull(var4, "null cannot be cast to non-null type kotlin.Array<T>");
         Conscrypt.setApplicationProtocols(var1, var4 as java.lang.String[]);
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var2: java.lang.String;
      if (this.matchesSocket(var1)) {
         var2 = Conscrypt.getApplicationProtocol(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public override fun isSupported(): Boolean {
      return ConscryptPlatform.Companion.isSupported();
   }

   public override fun matchesSocket(sslSocket: SSLSocket): Boolean {
      return Conscrypt.isConscrypt(var1);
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
