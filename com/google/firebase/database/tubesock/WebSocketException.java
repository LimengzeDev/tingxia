package com.google.firebase.database.tubesock;

public class WebSocketException extends RuntimeException {
   private static final long serialVersionUID = 1L;

   public WebSocketException(String var1) {
      super(var1);
   }

   public WebSocketException(String var1, Throwable var2) {
      super(var1, var2);
   }
}
