package okhttp3.internal.platform.android

import android.net.ssl.SSLSockets
import android.os.Build.VERSION
import java.io.IOException
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import okhttp3.internal.platform.Platform

class Android10SocketAdapter : SocketAdapter {
   @JvmStatic
   public Android10SocketAdapter.Companion Companion = new Android10SocketAdapter.Companion(null);


   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      var var10000: IllegalArgumentException;
      label26: {
         try {
            SSLSockets.setUseSessionTickets(var1, true);
            var9 = var1.getSSLParameters();
            var10 = Platform.Companion.alpnProtocolNames(var3).toArray(new java.lang.String[0]);
         } catch (IllegalArgumentException var6) {
            var10000 = var6;
            break label26;
         }

         if (var10 != null) {
            try {
               var9.setApplicationProtocols(var10 as java.lang.String[]);
               var1.setSSLParameters(var9);
               return;
            } catch (IllegalArgumentException var4) {
               var10000 = var4;
            }
         } else {
            try {
               throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            } catch (IllegalArgumentException var5) {
               var10000 = var5;
            }
         }
      }

      throw (new IOException("Android internal error", var10000)) as java.lang.Throwable;
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var2: java.lang.String = var1.getApplicationProtocol();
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
      return Companion.isSupported();
   }

   public override fun matchesSocket(sslSocket: SSLSocket): Boolean {
      return SSLSockets.isSupportedSocket(var1);
   }

   override fun matchesSocketFactory(var1: SSLSocketFactory): Boolean {
      return SocketAdapter.DefaultImpls.matchesSocketFactory(this, var1);
   }

   override fun trustManager(var1: SSLSocketFactory): X509TrustManager {
      return SocketAdapter.DefaultImpls.trustManager(this, var1);
   }

   companion object Companion private constructor() {
      public fun buildIfSupported(): SocketAdapter? {
         var var1: SocketAdapter;
         if (this.isSupported()) {
            var1 = new Android10SocketAdapter();
         } else {
            var1 = null;
         }

         return var1;
      }

      public fun isSupported(): Boolean {
         var var1: Boolean;
         if (Platform.Companion.isAndroid() && VERSION.SDK_INT >= 29) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
