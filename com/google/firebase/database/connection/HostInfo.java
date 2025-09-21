package com.google.firebase.database.connection;

import java.net.URI;

public class HostInfo {
   private static final String LAST_SESSION_ID_PARAM = "ls";
   private static final String VERSION_PARAM = "v";
   private final String host;
   private final String namespace;
   private final boolean secure;

   public HostInfo(String var1, String var2, boolean var3) {
      this.host = var1;
      this.namespace = var2;
      this.secure = var3;
   }

   public static URI getConnectionUrl(String var0, boolean var1, String var2, String var3) {
      String var4;
      if (var1) {
         var4 = "wss";
      } else {
         var4 = "ws";
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(var4);
      var5.append("://");
      var5.append(var0);
      var5.append("/.ws?ns=");
      var5.append(var2);
      var5.append("&");
      var5.append("v");
      var5.append("=");
      var5.append("5");
      var2 = var5.toString();
      var0 = var2;
      if (var3 != null) {
         StringBuilder var7 = new StringBuilder();
         var7.append(var2);
         var7.append("&ls=");
         var7.append(var3);
         var0 = var7.toString();
      }

      return URI.create(var0);
   }

   public String getHost() {
      return this.host;
   }

   public String getNamespace() {
      return this.namespace;
   }

   public boolean isSecure() {
      return this.secure;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("http");
      String var1;
      if (this.secure) {
         var1 = "s";
      } else {
         var1 = "";
      }

      var2.append(var1);
      var2.append("://");
      var2.append(this.host);
      return var2.toString();
   }
}
