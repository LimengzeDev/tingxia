package okhttp3.internal.platform.android

import android.net.http.X509TrustManagerExtensions
import java.security.cert.Certificate
import java.security.cert.CertificateException
import java.security.cert.X509Certificate
import java.util.Objects
import javax.net.ssl.SSLPeerUnverifiedException
import javax.net.ssl.X509TrustManager
import okhttp3.internal.tls.CertificateChainCleaner

internal class AndroidCertificateChainCleaner(trustManager: X509TrustManager, x509TrustManagerExtensions: X509TrustManagerExtensions) : CertificateChainCleaner {
   @JvmStatic
   public AndroidCertificateChainCleaner.Companion Companion = new AndroidCertificateChainCleaner.Companion(null);

   private final val trustManager: X509TrustManager
   private final val x509TrustManagerExtensions: X509TrustManagerExtensions

   init {
      this.trustManager = var1;
      this.x509TrustManagerExtensions = var2;
   }

   @Throws(javax/net/ssl/SSLPeerUnverifiedException::class)
   public override fun clean(chain: List<Certificate>, hostname: String): List<Certificate> {
      var var4: Array<Any> = var1.toArray(new X509Certificate[0]);
      Objects.requireNonNull(var4, "null cannot be cast to non-null type kotlin.Array<T>");
      var var5: Array<X509Certificate> = var4 as X509Certificate[];

      try {
         var1 = this.x509TrustManagerExtensions.checkServerTrusted(var5, "RSA", var2);
         return var1;
      } catch (CertificateException var3) {
         var var6: SSLPeerUnverifiedException = new SSLPeerUnverifiedException(var3.getMessage());
         var6.initCause(var3);
         throw var6 as java.lang.Throwable;
      }
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 is AndroidCertificateChainCleaner && (var1 as AndroidCertificateChainCleaner).trustManager === this.trustManager) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public override fun hashCode(): Int {
      return System.identityHashCode(this.trustManager);
   }

   companion object Companion private constructor() {
      public fun buildIfSupported(trustManager: X509TrustManager): AndroidCertificateChainCleaner? {
         var var3: AndroidCertificateChainCleaner = null;

         var var2: X509TrustManagerExtensions;
         try {
            var2 = new X509TrustManagerExtensions(var1);
         } catch (IllegalArgumentException var4) {
            var2 = null;
         }

         if (var2 != null) {
            var3 = new AndroidCertificateChainCleaner(var1, var2);
         }

         return var3;
      }
   }
}
