package okhttp3.internal.platform

import java.lang.reflect.InvocationHandler
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Method
import java.lang.reflect.Proxy
import java.util.Arrays
import java.util.Objects
import javax.net.ssl.SSLSocket
import okhttp3.Protocol

class Jdk8WithJettyBootPlatform(putMethod: Method, getMethod: Method, removeMethod: Method, clientProviderClass: Class<*>, serverProviderClass: Class<*>)
   : Platform {
   @JvmStatic
   public Jdk8WithJettyBootPlatform.Companion Companion = new Jdk8WithJettyBootPlatform.Companion(null);

   private final val clientProviderClass: Class<*>
   private final val getMethod: Method
   private final val putMethod: Method
   private final val removeMethod: Method
   private final val serverProviderClass: Class<*>

   init {
      this.putMethod = var1;
      this.getMethod = var2;
      this.removeMethod = var3;
      this.clientProviderClass = var4;
      this.serverProviderClass = var5;
   }

   public override fun afterHandshake(sslSocket: SSLSocket) {
      try {
         this.removeMethod.invoke(null, var1);
      } catch (IllegalAccessException var2) {
         throw (new AssertionError("failed to remove ALPN", var2)) as java.lang.Throwable;
      } catch (InvocationTargetException var3) {
         throw (new AssertionError("failed to remove ALPN", var3)) as java.lang.Throwable;
      }
   }

   public override fun configureTlsExtensions(sslSocket: SSLSocket, hostname: String?, protocols: List<Protocol>) {
      var var5: java.util.List = Platform.Companion.alpnProtocolNames(var3);

      try {
         this.putMethod
            .invoke(
               null,
               var1,
               Proxy.newProxyInstance(
                  Platform.class.getClassLoader(),
                  new Class[]{this.clientProviderClass, this.serverProviderClass},
                  new Jdk8WithJettyBootPlatform.AlpnProvider(var5)
               )
            );
      } catch (InvocationTargetException var7) {
         throw (new AssertionError("failed to set ALPN", var7)) as java.lang.Throwable;
      } catch (IllegalAccessException var8) {
         throw (new AssertionError("failed to set ALPN", var8)) as java.lang.Throwable;
      }
   }

   public override fun getSelectedProtocol(sslSocket: SSLSocket): String? {
      var var22: InvocationTargetException;
      label68: {
         label74: {
            var var3: Method;
            try {
               var3 = this.getMethod;
            } catch (InvocationTargetException var14) {
               var22 = var14;
               break label68;
            } catch (IllegalAccessException var15) {
               var10000 = var15;
               break label74;
            }

            var var2: Any = null;

            try {
               var16 = Proxy.getInvocationHandler(var3.invoke(null, var1));
            } catch (InvocationTargetException var12) {
               var22 = var12;
               break label68;
            } catch (IllegalAccessException var13) {
               var10000 = var13;
               break label74;
            }

            label61:
            if (var16 != null) {
               try {
                  var18 = var16 as Jdk8WithJettyBootPlatform.AlpnProvider;
                  if (!(var16 as Jdk8WithJettyBootPlatform.AlpnProvider).getUnsupported()
                     && (var16 as Jdk8WithJettyBootPlatform.AlpnProvider).getSelected() == null) {
                     Platform.log$default(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                     return null;
                  }
               } catch (InvocationTargetException var10) {
                  var22 = var10;
                  break label68;
               } catch (IllegalAccessException var11) {
                  var10000 = var11;
                  break label61;
               }

               try {
                  if (var18.getUnsupported()) {
                     return (java.lang.String)var2;
                  }
               } catch (InvocationTargetException var8) {
                  var22 = var8;
                  break label68;
               } catch (IllegalAccessException var9) {
                  var10000 = var9;
                  break label61;
               }

               try {
                  return var18.getSelected();
               } catch (InvocationTargetException var4) {
                  var22 = var4;
                  break label68;
               } catch (IllegalAccessException var5) {
                  var10000 = var5;
               }
            } else {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
               } catch (InvocationTargetException var6) {
                  var22 = var6;
                  break label68;
               } catch (IllegalAccessException var7) {
                  var10000 = var7;
               }
            }
         }

         throw (new AssertionError("failed to get ALPN selected protocol", var10000)) as java.lang.Throwable;
      }

      throw (new AssertionError("failed to get ALPN selected protocol", var22)) as java.lang.Throwable;
   }

   private class AlpnProvider(protocols: List<String>) : InvocationHandler {
      private final val protocols: List<String>
      public final var selected: String?
         internal set
      public final var unsupported: Boolean
         internal set

      init {
         this.protocols = var1;
      }

      @Throws(java/lang/Throwable::class)
      public override operator fun invoke(proxy: Any, method: Method, args: Array<Any>?): Any? {
         if (var3 == null) {
            var3 = new Object[0];
         }

         var var6: java.lang.String = var2.getName();
         var1 = var2.getReturnType();
         if (var6 == "supports" && java.lang.Boolean::class.javaPrimitiveType == var1) {
            return true;
         } else if (var6 == "unsupported" && Void::class.javaPrimitiveType == var1) {
            this.unsupported = true;
            return null;
         } else {
            if (var6 == "protocols") {
               var var4: Boolean;
               if (var3.length == 0) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (var4) {
                  return this.protocols;
               }
            }

            if ((var6 == "selectProtocol" || var6 == "select") && java.lang.String::class.java == var1 && var3.length == 1 && var3[0] is java.util.List) {
               var1 = var3[0];
               Objects.requireNonNull(var3[0], "null cannot be cast to non-null type kotlin.collections.List<*>");
               var var10: java.util.List = var1 as java.util.List;
               var var5: Int = (var1 as java.util.List).size();
               if (var5 >= 0) {
                  var var14: Int = 0;

                  while (true) {
                     var var12: Any = var10.get(var14);
                     Objects.requireNonNull(var12, "null cannot be cast to non-null type kotlin.String");
                     var12 = var12 as java.lang.String;
                     if (this.protocols.contains(var12 as java.lang.String)) {
                        this.selected = (java.lang.String)var12;
                        return var12;
                     }

                     if (var14 == var5) {
                        break;
                     }

                     var14++;
                  }
               }

               var1 = this.protocols.get(0);
               this.selected = var1;
               return var1;
            } else if ((var6 == "protocolSelected" || var6 == "selected") && var3.length == 1) {
               var1 = var3[0];
               Objects.requireNonNull(var3[0], "null cannot be cast to non-null type kotlin.String");
               this.selected = var1 as java.lang.String;
               return null;
            } else {
               return var2.invoke(this, Arrays.copyOf(var3, var3.length));
            }
         }
      }
   }

   companion object Companion private constructor() {
      public fun buildIfSupported(): Platform? {
         var var2: java.lang.String = System.getProperty("java.specification.version", "unknown");

         label19: {
            var var1: Int;
            try {
               var1 = Integer.parseInt(var2);
            } catch (NumberFormatException var9) {
               break label19;
            }

            if (var1 >= 9) {
               return null;
            }
         }

         try {
            var var10: Class = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            var var3: StringBuilder = new StringBuilder();
            var3.append("org.eclipse.jetty.alpn.ALPN");
            var3.append("$Provider");
            var var5: Class = Class.forName(var3.toString(), true, null);
            var3 = new StringBuilder();
            var3.append("org.eclipse.jetty.alpn.ALPN");
            var3.append("$ClientProvider");
            var var13: Class = Class.forName(var3.toString(), true, null);
            var var4: StringBuilder = new StringBuilder();
            var4.append("org.eclipse.jetty.alpn.ALPN");
            var4.append("$ServerProvider");
            var var14: Class = Class.forName(var4.toString(), true, null);
            var var15: Method = var10.getMethod("put", SSLSocket.class, var5);
            var var6: Method = var10.getMethod("get", SSLSocket.class);
            var var7: Method = var10.getMethod("remove", SSLSocket.class);
            return new Jdk8WithJettyBootPlatform(var15, var6, var7, var13, var14);
         } catch (NoSuchMethodException | ClassNotFoundException var8) {
            return null;
         }
      }
   }
}
