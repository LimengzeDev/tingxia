package okhttp3.internal.platform.android

import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol

class DeferredSocketAdapter(socketAdapterFactory: okhttp3.internal.platform.android.DeferredSocketAdapter.Factory) : SocketAdapter {
   private final var delegate: SocketAdapter?
   private final val socketAdapterFactory: okhttp3.internal.platform.android.DeferredSocketAdapter.Factory

   init {
      this.socketAdapterFactory = var1;
   }

   private fun getDelegate(sslSocket: SSLSocket): SocketAdapter? {
      label22: {
         synchronized (this){} // $VF: monitorenter 

         try {
            if (this.delegate == null && this.socketAdapterFactory.matchesSocket(var1)) {
               this.delegate = this.socketAdapterFactory.create(var1);
            }

            var var4: SocketAdapter = this.delegate;
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      var var4: SocketAdapter = this.getDelegate(var1);
      if (var4 != null) {
         var4.configureTlsExtensions(var1, var2, var3);
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var2: SocketAdapter = this.getDelegate(var1);
      var var3: java.lang.String;
      if (var2 != null) {
         var3 = var2.getSelectedProtocol(var1);
      } else {
         var3 = null;
      }

      return var3;
   }

   public override fun isSupported(): Boolean {
      return true;
   }

   public override fun matchesSocket(sslSocket: SSLSocket): Boolean {
      return this.socketAdapterFactory.matchesSocket(var1);
   }

   override fun matchesSocketFactory(var1: SSLSocketFactory): Boolean {
      return SocketAdapter.DefaultImpls.matchesSocketFactory(this, var1);
   }

   override fun trustManager(var1: SSLSocketFactory): X509TrustManager {
      return SocketAdapter.DefaultImpls.trustManager(this, var1);
   }

   interface Factory {
      public abstract fun create(sslSocket: SSLSocket): SocketAdapter {
      }

      public abstract fun matchesSocket(sslSocket: SSLSocket): Boolean {
      }
   }
}
