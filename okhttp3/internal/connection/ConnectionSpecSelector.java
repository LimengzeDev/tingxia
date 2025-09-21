package okhttp3.internal.connection

import java.io.IOException
import java.io.InterruptedIOException
import java.net.ProtocolException
import java.net.UnknownServiceException
import java.security.cert.CertificateException
import java.util.Arrays
import javax.net.ssl.SSLException
import javax.net.ssl.SSLHandshakeException
import javax.net.ssl.SSLPeerUnverifiedException
import javax.net.ssl.SSLSocket
import okhttp3.ConnectionSpec

internal class ConnectionSpecSelector(connectionSpecs: List<ConnectionSpec>) {
   private final val connectionSpecs: List<ConnectionSpec>
   private final var isFallback: Boolean
   private final var isFallbackPossible: Boolean
   private final var nextModeIndex: Int

   init {
      this.connectionSpecs = var1;
   }

   private fun isFallbackPossible(socket: SSLSocket): Boolean {
      var var2: Int = this.nextModeIndex;

      for (int var3 = this.connectionSpecs.size(); var2 < var3; var2++) {
         if (this.connectionSpecs.get(var2).isCompatible(var1)) {
            return true;
         }
      }

      return false;
   }

   @Throws(java/io/IOException::class)
   public fun configureSecureSocket(sslSocket: SSLSocket): ConnectionSpec {
      var var5: ConnectionSpec = null as ConnectionSpec;
      var var2: Int = this.nextModeIndex;
      var var3: Int = this.connectionSpecs.size();

      var var4: ConnectionSpec;
      while (true) {
         var4 = var5;
         if (var2 >= var3) {
            break;
         }

         var4 = this.connectionSpecs.get(var2);
         if (var4.isCompatible(var1)) {
            this.nextModeIndex = var2 + 1;
            break;
         }

         var2++;
      }

      if (var4 != null) {
         this.isFallbackPossible = this.isFallbackPossible(var1);
         var4.apply$okhttp(var1, this.isFallback);
         return var4;
      } else {
         var var8: StringBuilder = new StringBuilder();
         var8.append("Unable to find acceptable protocols. isFallback=");
         var8.append(this.isFallback);
         var8.append(',');
         var8.append(" modes=");
         var8.append(this.connectionSpecs);
         var8.append(',');
         var8.append(" supported protocols=");
         var var6: Array<java.lang.String> = var1.getEnabledProtocols();
         var var7: java.lang.String = Arrays.toString((Object[])var6);
         var8.append(var7);
         throw (new UnknownServiceException(var8.toString())) as java.lang.Throwable;
      }
   }

   public fun connectionFailed(e: IOException): Boolean {
      var var2: Boolean = true;
      this.isFallback = true;
      if (!this.isFallbackPossible
         || var1 is ProtocolException
         || var1 is InterruptedIOException
         || var1 is SSLHandshakeException && var1.getCause() is CertificateException
         || var1 is SSLPeerUnverifiedException
         || var1 !is SSLException) {
         var2 = false;
      }

      return var2;
   }
}
