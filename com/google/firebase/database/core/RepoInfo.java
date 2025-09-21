package com.google.firebase.database.core;

import com.google.firebase.emulators.EmulatedServiceSettings;
import java.net.URI;

public final class RepoInfo {
   private static final String LAST_SESSION_ID_PARAM = "ls";
   private static final String VERSION_PARAM = "v";
   public String host;
   public String internalHost;
   public String namespace;
   public boolean secure;

   public void applyEmulatorSettings(EmulatedServiceSettings var1) {
      if (var1 != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.getHost());
         var2.append(":");
         var2.append(var1.getPort());
         String var3 = var2.toString();
         this.host = var3;
         this.internalHost = var3;
         this.secure = false;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.secure != var1.secure) {
            return false;
         } else {
            return !this.host.equals(var1.host) ? false : this.namespace.equals(var1.namespace);
         }
      } else {
         return false;
      }
   }

   public URI getConnectionURL(String var1) {
      String var2;
      if (this.secure) {
         var2 = "wss";
      } else {
         var2 = "ws";
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("://");
      var3.append(this.internalHost);
      var3.append("/.ws?ns=");
      var3.append(this.namespace);
      var3.append("&");
      var3.append("v");
      var3.append("=");
      var3.append("5");
      String var6 = var3.toString();
      var2 = var6;
      if (var1 != null) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var6);
         var5.append("&ls=");
         var5.append(var1);
         var2 = var5.toString();
      }

      return URI.create(var2);
   }

   @Override
   public int hashCode() {
      return (this.host.hashCode() * 31 + this.secure) * 31 + this.namespace.hashCode();
   }

   public boolean isCacheableHost() {
      return this.internalHost.startsWith("s-");
   }

   public boolean isCustomHost() {
      boolean var1;
      if (!this.host.contains(".firebaseio.com") && !this.host.contains(".firebaseio-demo.com")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isDemoHost() {
      return this.host.contains(".firebaseio-demo.com");
   }

   public boolean isSecure() {
      return this.secure;
   }

   public String toDebugString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("(host=");
      var1.append(this.host);
      var1.append(", secure=");
      var1.append(this.secure);
      var1.append(", ns=");
      var1.append(this.namespace);
      var1.append(" internal=");
      var1.append(this.internalHost);
      var1.append(")");
      return var1.toString();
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
