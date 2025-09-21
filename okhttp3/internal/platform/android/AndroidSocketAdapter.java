package okhttp3.internal.platform.android

import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Method
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import okhttp3.Protocol
import okhttp3.internal.platform.AndroidPlatform
import okhttp3.internal.platform.Platform
import okhttp3.internal.platform.android.DeferredSocketAdapter.Factory

open class AndroidSocketAdapter(sslSocketClass: Class<in SSLSocket>) : SocketAdapter {
   @JvmStatic
   public AndroidSocketAdapter.Companion Companion;
   @JvmStatic
   private DeferredSocketAdapter.Factory playProviderFactory;

   private final val getAlpnSelectedProtocol: Method
   private final val setAlpnProtocols: Method
   private final val setHostname: Method
   private final val setUseSessionTickets: Method
   private final val sslSocketClass: Class<in SSLSocket>

   @JvmStatic
   fun {
      var var0: AndroidSocketAdapter.Companion = new AndroidSocketAdapter.Companion(null);
      Companion = var0;
      playProviderFactory = var0.factory("com.google.android.gms.org.conscrypt");
   }

   init {
      this.sslSocketClass = var1;
      var var2: Method = var1.getDeclaredMethod("setUseSessionTickets", boolean.class);
      this.setUseSessionTickets = var2;
      this.setHostname = var1.getMethod("setHostname", java.lang.String.class);
      this.getAlpnSelectedProtocol = var1.getMethod("getAlpnSelectedProtocol");
      this.setAlpnProtocols = var1.getMethod("setAlpnProtocols", byte[].class);
   }

   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      if (this.matchesSocket(var1)) {
         var var12: IllegalAccessException;
         label39: {
            label44: {
               try {
                  this.setUseSessionTickets.invoke(var1, true);
               } catch (IllegalAccessException var8) {
                  var12 = var8;
                  break label39;
               } catch (InvocationTargetException var9) {
                  var10000 = var9;
                  break label44;
               }

               if (var2 != null) {
                  try {
                     this.setHostname.invoke(var1, var2);
                  } catch (IllegalAccessException var6) {
                     var12 = var6;
                     break label39;
                  } catch (InvocationTargetException var7) {
                     var10000 = var7;
                     break label44;
                  }
               }

               try {
                  this.setAlpnProtocols.invoke(var1, Platform.Companion.concatLengthPrefixed(var3));
                  return;
               } catch (IllegalAccessException var4) {
                  var12 = var4;
                  break label39;
               } catch (InvocationTargetException var5) {
                  var10000 = var5;
               }
            }

            throw (new AssertionError(var10000)) as java.lang.Throwable;
         }

         throw (new AssertionError(var12)) as java.lang.Throwable;
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      if (!this.matchesSocket(var1)) {
         return null;
      } else {
         var var16: IllegalAccessException;
         label42: {
            label57: {
               label49: {
                  var var4: ByteArray;
                  try {
                     var4 = this.getAlpnSelectedProtocol.invoke(var1) as byte[];
                  } catch (NullPointerException var8) {
                     var17 = var8;
                     break label49;
                  } catch (IllegalAccessException var9) {
                     var16 = var9;
                     break label42;
                  } catch (InvocationTargetException var10) {
                     var10000 = var10;
                     break label57;
                  }

                  if (var4 == null) {
                     return null;
                  }

                  try {
                     var var15: Charset = StandardCharsets.UTF_8;
                     return new java.lang.String(var4, var15);
                  } catch (NullPointerException var5) {
                     var17 = var5;
                  } catch (IllegalAccessException var6) {
                     var16 = var6;
                     break label42;
                  } catch (InvocationTargetException var7) {
                     var10000 = var7;
                     break label57;
                  }
               }

               if (!(var17.getMessage() == "ssl == null")) {
                  throw var17 as java.lang.Throwable;
               }

               return null as java.lang.String;
            }

            throw (new AssertionError(var10000)) as java.lang.Throwable;
         }

         throw (new AssertionError(var16)) as java.lang.Throwable;
      }
   }

   public override fun isSupported(): Boolean {
      return AndroidPlatform.Companion.isSupported();
   }

   public override fun matchesSocket(sslSocket: SSLSocket): Boolean {
      return this.sslSocketClass.isInstance(var1);
   }

   override fun matchesSocketFactory(var1: SSLSocketFactory): Boolean {
      return SocketAdapter.DefaultImpls.matchesSocketFactory(this, var1);
   }

   override fun trustManager(var1: SSLSocketFactory): X509TrustManager {
      return SocketAdapter.DefaultImpls.trustManager(this, var1);
   }

   companion object Companion private constructor() {
      public final val playProviderFactory: Factory


      private fun build(actualSSLSocketClass: Class<in SSLSocket>): AndroidSocketAdapter {
         var var2: Class = var1;

         while (var2 != null && var2.getSimpleName() == "OpenSSLSocketImpl" ^ true) {
            var2 = var2.getSuperclass();
            if (var2 == null) {
               var var3: StringBuilder = new StringBuilder();
               var3.append("No OpenSSLSocketImpl superclass of socket of type ");
               var3.append(var1);
               throw (new AssertionError(var3.toString())) as java.lang.Throwable;
            }
         }

         return new AndroidSocketAdapter(var2);
      }

      public fun factory(packageName: String): Factory {
         return new DeferredSocketAdapter.Factory(var1) {
            final java.lang.String $packageName;

            {
               this.$packageName = var1;
            }

            @Override
            public SocketAdapter create(SSLSocket var1) {
               return AndroidSocketAdapter.Companion.access$build(AndroidSocketAdapter.Companion, var1.getClass());
            }

            @Override
            public boolean matchesSocket(SSLSocket var1) {
               var var3: java.lang.String = var1.getClass().getName();
               var var2: StringBuilder = new StringBuilder();
               var2.append(this.$packageName);
               var2.append('.');
               return StringsKt.startsWith$default(var3, var2.toString(), false, 2, null);
            }
         };
      }
   }
}
