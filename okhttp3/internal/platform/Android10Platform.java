package okhttp3.internal.platform

import android.os.Build.VERSION
import android.security.NetworkSecurityPolicy
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner
import okhttp3.internal.platform.android.SocketAdapter
import okhttp3.internal.tls.CertificateChainCleaner

class Android10Platform : Platform {
   @JvmStatic
   public Android10Platform.Companion Companion = new Android10Platform.Companion(null);
   @JvmStatic
   private boolean isSupported;

   private final val socketAdapters: List<SocketAdapter>

   @JvmStatic
   fun {
      var var0: Boolean;
      if (Platform.Companion.isAndroid() && VERSION.SDK_INT >= 29) {
         var0 = true;
      } else {
         var0 = false;
      }

      isSupported = var0;
   }


   public override fun buildCertificateChainCleaner(trustManager: X509TrustManager): CertificateChainCleaner {
      var var2: AndroidCertificateChainCleaner = AndroidCertificateChainCleaner.Companion.buildIfSupported(var1);
      var var3: CertificateChainCleaner;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = super.buildCertificateChainCleaner(var1);
      }

      return var3;
   }

   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      var var5: java.util.Iterator = this.socketAdapters.iterator();

      var var4: Any;
      do {
         if (!var5.hasNext()) {
            var4 = null;
            break;
         }

         var4 = (SocketAdapter)var5.next();
      } while (!var4.matchesSocket(var1));

      var4 = var4;
      if (var4 != null) {
         var4.configureTlsExtensions(var1, var2, var3);
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var5: java.util.Iterator = this.socketAdapters.iterator();

      var var3: Any;
      do {
         if (!var5.hasNext()) {
            var3 = null;
            break;
         }

         var3 = (java.lang.String)var5.next();
      } while (!((SocketAdapter)var3).matchesSocket(var1));

      var var7: SocketAdapter = var3 as SocketAdapter;
      var3 = null;
      if (var7 != null) {
         var3 = var7.getSelectedProtocol(var1);
      }

      return var3;
   }

   public override fun isCleartextTrafficPermitted(hostname: String): Boolean {
      return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(var1);
   }

   public override fun trustManager(sslSocketFactory: SSLSocketFactory): X509TrustManager? {
      var var5: java.util.Iterator = this.socketAdapters.iterator();

      var var3: Any;
      do {
         if (!var5.hasNext()) {
            var3 = null;
            break;
         }

         var3 = (X509TrustManager)var5.next();
      } while (!((SocketAdapter)var3).matchesSocketFactory(var1));

      var var7: SocketAdapter = var3 as SocketAdapter;
      var3 = null;
      if (var7 != null) {
         var3 = var7.trustManager(var1);
      }

      return var3;
   }

   companion object Companion private constructor() {
      public final val isSupported: Boolean


      public fun buildIfSupported(): Platform? {
         var var1: Platform;
         if (this.isSupported()) {
            var1 = new Android10Platform();
         } else {
            var1 = null;
         }

         return var1;
      }
   }
}
