package com.google.firebase.database.tubesock;

public interface WebSocketEventHandler {
   void onClose();

   void onError(WebSocketException var1);

   void onLogMessage(String var1);

   void onMessage(WebSocketMessage var1);

   void onOpen();
}
