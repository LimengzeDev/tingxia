package okhttp3.internal.connection

import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Proxy
import java.net.SocketAddress
import java.net.SocketException
import java.net.URI
import java.net.UnknownHostException
import java.net.Proxy.Type
import java.util.ArrayList
import java.util.NoSuchElementException
import kotlin.jvm.functions.Function0
import okhttp3.Address
import okhttp3.Call
import okhttp3.EventListener
import okhttp3.HttpUrl
import okhttp3.Route
import okhttp3.internal.Util

class RouteSelector(address: Address, routeDatabase: RouteDatabase, call: Call, eventListener: EventListener) {
   @JvmStatic
   public RouteSelector.Companion Companion = new RouteSelector.Companion(null);

   private final val address: Address
   private final val call: Call
   private final val eventListener: EventListener
   private final var inetSocketAddresses: List<InetSocketAddress>
   private final var nextProxyIndex: Int
   private final val postponedRoutes: MutableList<Route>
   private final var proxies: List<Proxy>
   private final val routeDatabase: RouteDatabase

   init {
      this.address = var1;
      this.routeDatabase = var2;
      this.call = var3;
      this.eventListener = var4;
      this.proxies = CollectionsKt.emptyList();
      this.inetSocketAddresses = CollectionsKt.emptyList();
      this.postponedRoutes = new ArrayList<>();
      this.resetNextProxy(var1.url(), var1.proxy());
   }

   private fun hasNextProxy(): Boolean {
      var var1: Boolean;
      if (this.nextProxyIndex < this.proxies.size()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Throws(java/io/IOException::class)
   private fun nextProxy(): Proxy {
      if (this.hasNextProxy()) {
         var var4: Proxy = this.proxies.get(this.nextProxyIndex++);
         this.resetNextInetSocketAddress(var4);
         return var4;
      } else {
         var var2: StringBuilder = new StringBuilder();
         var2.append("No route to ");
         var2.append(this.address.url().host());
         var2.append("; exhausted proxy configurations: ");
         var2.append(this.proxies);
         throw (new SocketException(var2.toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   private fun resetNextInetSocketAddress(proxy: Proxy) {
      var var4: java.util.List = new ArrayList();
      this.inetSocketAddresses = var4;
      var var2: Int;
      var var3: java.lang.String;
      if (var1.type() != Type.DIRECT && var1.type() != Type.SOCKS) {
         var var12: SocketAddress = var1.address();
         if (var12 !is InetSocketAddress) {
            var var11: StringBuilder = new StringBuilder();
            var11.append("Proxy.address() is not an InetSocketAddress: ");
            var11.append(var12.getClass());
            throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
         }

         var3 = Companion.getSocketHost(var12 as InetSocketAddress);
         var2 = (var12 as InetSocketAddress).getPort();
      } else {
         var3 = this.address.url().host();
         var2 = this.address.url().port();
      }

      if (1 <= var2 && 65535 >= var2) {
         if (var1.type() === Type.SOCKS) {
            var4.add(InetSocketAddress.createUnresolved(var3, var2));
         } else {
            this.eventListener.dnsStart(this.call, var3);
            var var8: java.util.List = this.address.dns().lookup(var3);
            if (var8.isEmpty()) {
               var var10: StringBuilder = new StringBuilder();
               var10.append(this.address.dns());
               var10.append(" returned no addresses for ");
               var10.append(var3);
               throw (new UnknownHostException(var10.toString())) as java.lang.Throwable;
            }

            this.eventListener.dnsEnd(this.call, var3, var8);

            for (InetAddress var13 : var8) {
               var4.add(new InetSocketAddress(var13, var2));
            }
         }
      } else {
         var var7: StringBuilder = new StringBuilder();
         var7.append("No route to ");
         var7.append(var3);
         var7.append(':');
         var7.append(var2);
         var7.append("; port is out of range");
         throw (new SocketException(var7.toString())) as java.lang.Throwable;
      }
   }

   private fun resetNextProxy(url: HttpUrl, proxy: Proxy?) {
      var var3: Function0 = new Function0<java.util.List<? extends Proxy>>(this, var2, var1) {
         final Proxy $proxy;
         final HttpUrl $url;
         final RouteSelector this$0;

         {
            super(0);
            this.this$0 = var1;
            this.$proxy = var2;
            this.$url = var3;
         }

         public final java.util.List<Proxy> invoke() {
            if (this.$proxy != null) {
               return CollectionsKt.listOf(this.$proxy);
            } else {
               var var4: URI = this.$url.uri();
               if (var4.getHost() == null) {
                  return Util.immutableListOf(Proxy.NO_PROXY);
               } else {
                  var var5: java.util.List = RouteSelector.access$getAddress$p(this.this$0).proxySelector().select(var4);
                  var var1: Boolean;
                  if (var5 != null && !var5.isEmpty()) {
                     var1 = false;
                  } else {
                     var1 = true;
                  }

                  return if (var1) Util.immutableListOf(Proxy.NO_PROXY) else Util.toImmutableList(var5);
               }
            }
         }
      };
      this.eventListener.proxySelectStart(this.call, var1);
      var var4: java.util.List = var3.invoke();
      this.proxies = var4;
      this.nextProxyIndex = 0;
      this.eventListener.proxySelectEnd(this.call, var1, var4);
   }

   public operator fun hasNext(): Boolean {
      var var3: Boolean = this.hasNextProxy();
      var var1: Boolean = true;
      if (!var3) {
         if (this.postponedRoutes.isEmpty() xor true) {
            var1 = true;
         } else {
            var1 = false;
         }
      }

      return var1;
   }

   @Throws(java/io/IOException::class)
   public operator fun next(): okhttp3.internal.connection.RouteSelector.Selection {
      if (!this.hasNext()) {
         throw (new NoSuchElementException()) as java.lang.Throwable;
      } else {
         var var2: java.util.List = new ArrayList();

         while (this.hasNextProxy()) {
            var var1: Proxy = this.nextProxy();

            for (InetSocketAddress var4 : this.inetSocketAddresses) {
               var var5: Route = new Route(this.address, var1, var4);
               if (this.routeDatabase.shouldPostpone(var5)) {
                  this.postponedRoutes.add(var5);
               } else {
                  var2.add(var5);
               }
            }

            if (var2.isEmpty() xor true) {
               break;
            }
         }

         if (var2.isEmpty()) {
            CollectionsKt.addAll(var2, this.postponedRoutes);
            this.postponedRoutes.clear();
         }

         return new RouteSelector.Selection(var2);
      }
   }

   companion object Companion private constructor() {
      public final val socketHost: String
         public final get() {
            var var2: InetAddress = var1.getAddress();
            if (var2 != null) {
               var var4: java.lang.String = var2.getHostAddress();
               return var4;
            } else {
               var var3: java.lang.String = var1.getHostName();
               return var3;
            }
         }


   }

   class Selection(routes: List<Route>) {
      private final var nextRouteIndex: Int
      public final val routes: List<Route>

      init {
         this.routes = var1;
      }

      public operator fun hasNext(): Boolean {
         var var1: Boolean;
         if (this.nextRouteIndex < this.routes.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public operator fun next(): Route {
         if (this.hasNext()) {
            return this.routes.get(this.nextRouteIndex++);
         } else {
            throw (new NoSuchElementException()) as java.lang.Throwable;
         }
      }
   }
}
