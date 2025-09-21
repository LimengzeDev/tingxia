package okhttp3.internal.platform

import android.os.Build.VERSION
import android.security.NetworkSecurityPolicy
import java.io.IOException
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Method
import java.net.InetSocketAddress
import java.net.Socket
import java.security.cert.TrustAnchor
import java.security.cert.X509Certificate
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner
import okhttp3.internal.platform.android.CloseGuard
import okhttp3.internal.platform.android.SocketAdapter
import okhttp3.internal.tls.CertificateChainCleaner
import okhttp3.internal.tls.TrustRootIndex

class AndroidPlatform : Platform {
   @JvmStatic
   public AndroidPlatform.Companion Companion = new AndroidPlatform.Companion(null);
   @JvmStatic
   private boolean isSupported;

   private final val closeGuard: CloseGuard
   private final val socketAdapters: List<SocketAdapter>

   @JvmStatic
   fun {
      var var2: Boolean = Platform.Companion.isAndroid();
      var var1: Boolean = true;
      var var0: Boolean = false;
      if (var2 && VERSION.SDK_INT < 30) {
         if (VERSION.SDK_INT >= 21) {
            var0 = true;
         }

         if (!var0) {
            var var3: StringBuilder = new StringBuilder();
            var3.append("Expected Android API level 21+ but was ");
            var3.append(VERSION.SDK_INT);
            throw (new IllegalStateException(var3.toString().toString())) as java.lang.Throwable;
         }
      } else {
         var1 = false;
      }

      isSupported = var1;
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

   public override fun buildTrustRootIndex(trustManager: X509TrustManager): TrustRootIndex {
      var var6: TrustRootIndex;
      try {
         var var3: Method = var1.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
         var3.setAccessible(true);
         var6 = new AndroidPlatform.CustomTrustRootIndex(var1, var3);
      } catch (NoSuchMethodException var4) {
         return super.buildTrustRootIndex(var1);
      }

      return var6;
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

   @Throws(java/io/IOException::class)
   public override fun connectSocket(socket: Socket, address: InetSocketAddress, connectTimeout: Int) {
      try {
         var1.connect(var2, var3);
      } catch (ClassCastException var4) {
         if (VERSION.SDK_INT == 26) {
            throw (new IOException("Exception in connect", var4)) as java.lang.Throwable;
         } else {
            throw var4 as java.lang.Throwable;
         }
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

   public override fun getStackTraceForCloseable(closer: String): Any? {
      return this.closeGuard.createAndOpen(var1);
   }

   public override fun isCleartextTrafficPermitted(hostname: String): Boolean {
      var var2: Boolean;
      if (VERSION.SDK_INT >= 24) {
         var2 = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(var1);
      } else if (VERSION.SDK_INT >= 23) {
         var var3: NetworkSecurityPolicy = NetworkSecurityPolicy.getInstance();
         var2 = var3.isCleartextTrafficPermitted();
      } else {
         var2 = true;
      }

      return var2;
   }

   public override fun logCloseableLeak(message: String, stackTrace: Any?) {
      if (!this.closeGuard.warnIfOpen(var2)) {
         Platform.log$default(this, var1, 5, null, 4, null);
      }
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
            var1 = new AndroidPlatform();
         } else {
            var1 = null;
         }

         return var1;
      }
   }

   internal data class CustomTrustRootIndex(trustManager: X509TrustManager, findByIssuerAndSignatureMethod: Method) : TrustRootIndex {
      private final val findByIssuerAndSignatureMethod: Method
      private final val trustManager: X509TrustManager

      init {
         this.trustManager = var1;
         this.findByIssuerAndSignatureMethod = var2;
      }

      private operator fun component1(): X509TrustManager {
         return this.trustManager;
      }

      private operator fun component2(): Method {
         return this.findByIssuerAndSignatureMethod;
      }

      public fun copy(trustManager: X509TrustManager, findByIssuerAndSignatureMethod: Method): okhttp3.internal.platform.AndroidPlatform.CustomTrustRootIndex {
         return new AndroidPlatform.CustomTrustRootIndex(var1, var2);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this != var1) {
            if (var1 !is AndroidPlatform.CustomTrustRootIndex) {
               return false;
            }

            if (!(this.trustManager == (var1 as AndroidPlatform.CustomTrustRootIndex).trustManager)
               || !(this.findByIssuerAndSignatureMethod == (var1 as AndroidPlatform.CustomTrustRootIndex).findByIssuerAndSignatureMethod)) {
               return false;
            }
         }

         return true;
      }

      public override fun findByIssuerAndSignature(cert: X509Certificate): X509Certificate? {
         var var10000: IllegalAccessException;
         label50: {
            try {
               var8 = this.findByIssuerAndSignatureMethod.invoke(this.trustManager, var1);
            } catch (IllegalAccessException var6) {
               var10000 = var6;
               break label50;
            } catch (InvocationTargetException var7) {
               return null;
            }

            if (var8 != null) {
               try {
                  return (var8 as TrustAnchor).getTrustedCert();
               } catch (IllegalAccessException var4) {
                  var10000 = var4;
                  break label50;
               } catch (InvocationTargetException var5) {
               }
            } else {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
               } catch (IllegalAccessException var2) {
                  var10000 = var2;
                  break label50;
               } catch (InvocationTargetException var3) {
               }
            }

            return null;
         }

         throw (new AssertionError("unable to get issues and signature", var10000)) as java.lang.Throwable;
      }

      public override fun hashCode(): Int {
         var var2: Int = 0;
         var var1: Int;
         if (this.trustManager != null) {
            var1 = this.trustManager.hashCode();
         } else {
            var1 = 0;
         }

         if (this.findByIssuerAndSignatureMethod != null) {
            var2 = this.findByIssuerAndSignatureMethod.hashCode();
         }

         return var1 * 31 + var2;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("CustomTrustRootIndex(trustManager=");
         var1.append(this.trustManager);
         var1.append(", findByIssuerAndSignatureMethod=");
         var1.append(this.findByIssuerAndSignatureMethod);
         var1.append(")");
         return var1.toString();
      }
   }
}
