package okhttp3.internal.platform.android

import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.internal.Util
import okhttp3.internal.platform.Platform

class StandardAndroidSocketAdapter(sslSocketClass: Class<in SSLSocket>, sslSocketFactoryClass: Class<in SSLSocketFactory>, paramClass: Class<*>) : AndroidSocketAdapter(
      var1
   ) {
   @JvmStatic
   public StandardAndroidSocketAdapter.Companion Companion = new StandardAndroidSocketAdapter.Companion(null);

   private final val paramClass: Class<*>
   private final val sslSocketFactoryClass: Class<in SSLSocketFactory>

   init {
      this.sslSocketFactoryClass = var2;
      this.paramClass = var3;
   }

   public override fun matchesSocketFactory(sslSocketFactory: SSLSocketFactory): Boolean {
      return this.sslSocketFactoryClass.isInstance(var1);
   }

   public override fun trustManager(sslSocketFactory: SSLSocketFactory): X509TrustManager? {
      var var2: Any = Util.readFieldOrNull(var1, this.paramClass, "sslParameters");
      var var3: X509TrustManager = Util.readFieldOrNull(var2, X509TrustManager.class, "x509TrustManager");
      if (var3 == null) {
         var3 = Util.readFieldOrNull(var2, X509TrustManager.class, "trustManager");
      }

      return var3;
   }

   companion object Companion private constructor() {
      public fun buildIfSupported(packageName: String): SocketAdapter? {
         var var10000: Exception;
         label41: {
            var var15: Class;
            try {
               var var2: StringBuilder = new StringBuilder();
               var2.append(var1);
               var2.append(".OpenSSLSocketImpl");
               var15 = Class.forName(var2.toString());
            } catch (Exception var9) {
               var10000 = var9;
               break label41;
            }

            label38:
            if (var15 != null) {
               var var16: Class;
               try {
                  var var3: StringBuilder = new StringBuilder();
                  var3.append(var1);
                  var3.append(".OpenSSLSocketFactoryImpl");
                  var16 = Class.forName(var3.toString());
               } catch (Exception var8) {
                  var10000 = var8;
                  break label38;
               }

               if (var16 != null) {
                  try {
                     var var4: StringBuilder = new StringBuilder();
                     var4.append(var1);
                     var4.append(".SSLParametersImpl");
                     var var17: Class = Class.forName(var4.toString());
                     return new StandardAndroidSocketAdapter(var15, var16, var17);
                  } catch (Exception var7) {
                     var10000 = var7;
                  }
               } else {
                  try {
                     throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                  } catch (Exception var5) {
                     var10000 = var5;
                  }
               }
            } else {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
               } catch (Exception var6) {
                  var10000 = var6;
               }
            }
         }

         Platform.Companion.get().log("unable to load android socket classes", 5, var10000);
         return null;
      }
   }
}
