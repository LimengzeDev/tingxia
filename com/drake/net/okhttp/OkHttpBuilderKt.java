package com.drake.net.okhttp

import com.drake.net.NetConfig
import com.drake.net.convert.NetConverter
import com.drake.net.interceptor.NetOkHttpInterceptor
import com.drake.net.interceptor.RequestInterceptor
import com.drake.net.interfaces.NetDialogFactory
import com.drake.net.interfaces.NetErrorHandler
import com.drake.net.utils.Https
import com.drake.net.utils.HttpsKt
import java.io.InputStream
import java.security.KeyManagementException
import java.security.NoSuchAlgorithmException
import java.util.Arrays
import javax.net.ssl.KeyManager
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager
import okhttp3.OkHttpClient.Builder

public fun Builder.setConverter(converter: NetConverter): Builder {
   NetConfig.INSTANCE.setConverter(var1);
   return var0;
}

public fun Builder.setDebug(enabled: Boolean, tag: String): Builder {
   NetConfig.INSTANCE.setDebug(var1);
   NetConfig.INSTANCE.setTAG(var2);
   return var0;
}

@JvmSynthetic
fun `setDebug$default`(var0: Builder, var1: Boolean, var2: java.lang.String, var3: Int, var4: Any): Builder {
   if ((var3 and 2) != 0) {
      var2 = NetConfig.INSTANCE.getTAG();
   }

   return setDebug(var0, var1, var2);
}

public fun Builder.setDialogFactory(dialogFactory: NetDialogFactory): Builder {
   NetConfig.INSTANCE.setDialogFactory(var1);
   return var0;
}

public fun Builder.setErrorHandler(handler: NetErrorHandler): Builder {
   NetConfig.INSTANCE.setErrorHandler(var1);
   return var0;
}

public fun Builder.setRequestInterceptor(interceptor: RequestInterceptor): Builder {
   NetConfig.INSTANCE.setRequestInterceptor(var1);
   return var0;
}

public fun Builder.setSSLCertificate(trustManager: X509TrustManager?, bksFile: InputStream?, password: String?): Builder {
   var var14: NoSuchAlgorithmException;
   label26: {
      label25: {
         var var4: X509TrustManager = var1;
         if (var1 == null) {
            try {
               var4 = Https.INSTANCE.getUnSafeTrustManager();
            } catch (NoSuchAlgorithmException var7) {
               var14 = var7;
               break label26;
            } catch (KeyManagementException var8) {
               var10000 = var8;
               break label25;
            }
         }

         try {
            var var13: Array<KeyManager> = HttpsKt.prepareKeyManager(var2, var3);
            var var11: SSLContext = SSLContext.getInstance("TLS");
            var11.init(var13, new TrustManager[]{var4}, null);
            var var12: SSLSocketFactory = var11.getSocketFactory();
            var0.sslSocketFactory(var12, var4);
            return var0;
         } catch (NoSuchAlgorithmException var5) {
            var14 = var5;
            break label26;
         } catch (KeyManagementException var6) {
            var10000 = var6;
         }
      }

      throw new AssertionError(var10000);
   }

   throw new AssertionError(var14);
}

public fun Builder.setSSLCertificate(vararg certificates: InputStream, bksFile: InputStream?, password: String?): Builder {
   var var4: Array<TrustManager> = HttpsKt.prepareTrustManager(Arrays.copyOf(var1, var1.length));
   var var5: X509TrustManager;
   if (var4 != null) {
      var5 = HttpsKt.chooseTrustManager(var4);
   } else {
      var5 = null;
   }

   setSSLCertificate(var0, var5, var2, var3);
   return var0;
}

@JvmSynthetic
fun `setSSLCertificate$default`(var0: Builder, var1: X509TrustManager, var2: InputStream, var3: java.lang.String, var4: Int, var5: Any): Builder {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   return setSSLCertificate(var0, var1, var2, var3);
}

@JvmSynthetic
fun `setSSLCertificate$default`(var0: Builder, var1: Array<InputStream>, var2: InputStream, var3: java.lang.String, var4: Int, var5: Any): Builder {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   return setSSLCertificate(var0, var1, var2, var3);
}

public fun Builder.toNetOkhttp(): Builder {
   if (!var0.interceptors().contains(NetOkHttpInterceptor.INSTANCE)) {
      var0.addInterceptor(NetOkHttpInterceptor.INSTANCE);
   }

   return var0;
}

public fun Builder.trustSSLCertificate(): Builder {
   var0.hostnameVerifier(Https.INSTANCE.getUnSafeHostnameVerifier());
   setSSLCertificate$default(var0, null, null, null, 6, null);
   return var0;
}

