package com.danikula.videocache;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

class IgnoreHostProxySelector extends ProxySelector {
   private static final List<Proxy> NO_PROXY_LIST = Arrays.asList(Proxy.NO_PROXY);
   private final ProxySelector defaultProxySelector;
   private final String hostToIgnore;
   private final int portToIgnore;

   IgnoreHostProxySelector(ProxySelector var1, String var2, int var3) {
      this.defaultProxySelector = Preconditions.checkNotNull(var1);
      this.hostToIgnore = Preconditions.checkNotNull(var2);
      this.portToIgnore = var3;
   }

   static void install(String var0, int var1) {
      ProxySelector.setDefault(new IgnoreHostProxySelector(ProxySelector.getDefault(), var0, var1));
   }

   @Override
   public void connectFailed(URI var1, SocketAddress var2, IOException var3) {
      this.defaultProxySelector.connectFailed(var1, var2, var3);
   }

   @Override
   public List<Proxy> select(URI var1) {
      boolean var2;
      if (this.hostToIgnore.equals(var1.getHost()) && this.portToIgnore == var1.getPort()) {
         var2 = true;
      } else {
         var2 = false;
      }

      List var3;
      if (var2) {
         var3 = NO_PROXY_LIST;
      } else {
         var3 = this.defaultProxySelector.select(var1);
      }

      return var3;
   }
}
