package com.google.firebase.emulators;

public final class EmulatedServiceSettings {
   private final String host;
   private final int port;

   public EmulatedServiceSettings(String var1, int var2) {
      this.host = var1;
      this.port = var2;
   }

   public String getHost() {
      return this.host;
   }

   public int getPort() {
      return this.port;
   }
}
