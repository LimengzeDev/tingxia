package com.danikula.videocache;

public class ProxyCacheException extends Exception {
   private static final String LIBRARY_VERSION = ". Version: 2.7.1";

   public ProxyCacheException(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append(". Version: 2.7.1");
      super(var2.toString());
   }

   public ProxyCacheException(String var1, Throwable var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(". Version: 2.7.1");
      super(var3.toString(), var2);
   }

   public ProxyCacheException(Throwable var1) {
      super("No explanation error. Version: 2.7.1", var1);
   }
}
