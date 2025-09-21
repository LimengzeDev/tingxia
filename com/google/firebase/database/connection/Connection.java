package com.google.firebase.database.connection;

import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import java.util.HashMap;
import java.util.Map;

class Connection implements WebsocketConnection.Delegate {
   private static final String REQUEST_PAYLOAD = "d";
   private static final String REQUEST_TYPE = "t";
   private static final String REQUEST_TYPE_DATA = "d";
   private static final String SERVER_CONTROL_MESSAGE = "c";
   private static final String SERVER_CONTROL_MESSAGE_DATA = "d";
   private static final String SERVER_CONTROL_MESSAGE_HELLO = "h";
   private static final String SERVER_CONTROL_MESSAGE_RESET = "r";
   private static final String SERVER_CONTROL_MESSAGE_SHUTDOWN = "s";
   private static final String SERVER_CONTROL_MESSAGE_TYPE = "t";
   private static final String SERVER_DATA_MESSAGE = "d";
   private static final String SERVER_ENVELOPE_DATA = "d";
   private static final String SERVER_ENVELOPE_TYPE = "t";
   private static final String SERVER_HELLO_HOST = "h";
   private static final String SERVER_HELLO_SESSION_ID = "s";
   private static final String SERVER_HELLO_TIMESTAMP = "ts";
   private static long connectionIds;
   private WebsocketConnection conn;
   private Connection.Delegate delegate;
   private HostInfo hostInfo;
   private final LogWrapper logger;
   private Connection.State state;

   public Connection(ConnectionContext var1, HostInfo var2, String var3, Connection.Delegate var4, String var5, String var6) {
      long var7 = (long)(connectionIds++);
      this.hostInfo = var2;
      this.delegate = var4;
      Logger var10 = var1.getLogger();
      StringBuilder var9 = new StringBuilder();
      var9.append("conn_");
      var9.append(var7);
      this.logger = new LogWrapper(var10, "Connection", var9.toString());
      this.state = Connection.State.REALTIME_CONNECTING;
      this.conn = new WebsocketConnection(var1, var2, var3, var6, this, var5);
   }

   private void onConnectionReady(long var1, String var3) {
      if (this.logger.logsDebug()) {
         this.logger.debug("realtime connection established");
      }

      this.state = Connection.State.REALTIME_CONNECTED;
      this.delegate.onReady(var1, var3);
   }

   private void onConnectionShutdown(String var1) {
      if (this.logger.logsDebug()) {
         this.logger.debug("Connection shutdown command received. Shutting down...");
      }

      this.delegate.onKill(var1);
      this.close();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void onControlMessage(Map<String, Object> var1) {
      if (this.logger.logsDebug()) {
         LogWrapper var3 = this.logger;
         StringBuilder var4 = new StringBuilder();
         var4.append("Got control message: ");
         var4.append(var1.toString());
         var3.debug(var4.toString());
      }

      ClassCastException var10000;
      label86: {
         String var15;
         try {
            var15 = (String)var1.get("t");
         } catch (ClassCastException var11) {
            var10000 = var11;
            boolean var10001 = false;
            break label86;
         }

         label77:
         if (var15 != null) {
            boolean var2;
            try {
               var2 = var15.equals("s");
            } catch (ClassCastException var10) {
               var10000 = var10;
               boolean var23 = false;
               break label77;
            }

            if (var2) {
               try {
                  this.onConnectionShutdown((String)var1.get("d"));
                  return;
               } catch (ClassCastException var5) {
                  var10000 = var5;
                  boolean var27 = false;
               }
            } else {
               label89: {
                  try {
                     if (var15.equals("r")) {
                        this.onReset((String)var1.get("d"));
                        return;
                     }
                  } catch (ClassCastException var9) {
                     var10000 = var9;
                     boolean var24 = false;
                     break label89;
                  }

                  try {
                     if (var15.equals("h")) {
                        this.onHandshake((Map<String, Object>)var1.get("d"));
                        return;
                     }
                  } catch (ClassCastException var12) {
                     var10000 = var12;
                     boolean var25 = false;
                     break label89;
                  }

                  try {
                     if (this.logger.logsDebug()) {
                        LogWrapper var19 = this.logger;
                        StringBuilder var13 = new StringBuilder();
                        var13.append("Ignoring unknown control message: ");
                        var13.append(var15);
                        var19.debug(var13.toString());
                     }

                     return;
                  } catch (ClassCastException var6) {
                     var10000 = var6;
                     boolean var26 = false;
                  }
               }
            }
         } else {
            label88: {
               try {
                  if (this.logger.logsDebug()) {
                     LogWrapper var18 = this.logger;
                     StringBuilder var16 = new StringBuilder();
                     var16.append("Got invalid control message: ");
                     var16.append(var1.toString());
                     var18.debug(var16.toString());
                  }
               } catch (ClassCastException var8) {
                  var10000 = var8;
                  boolean var21 = false;
                  break label88;
               }

               try {
                  this.close();
                  return;
               } catch (ClassCastException var7) {
                  var10000 = var7;
                  boolean var22 = false;
               }
            }
         }
      }

      ClassCastException var20 = var10000;
      if (this.logger.logsDebug()) {
         LogWrapper var14 = this.logger;
         StringBuilder var17 = new StringBuilder();
         var17.append("Failed to parse control message: ");
         var17.append(var20.toString());
         var14.debug(var17.toString());
      }

      this.close();
   }

   private void onDataMessage(Map<String, Object> var1) {
      if (this.logger.logsDebug()) {
         LogWrapper var3 = this.logger;
         StringBuilder var2 = new StringBuilder();
         var2.append("received data message: ");
         var2.append(var1.toString());
         var3.debug(var2.toString());
      }

      this.delegate.onDataMessage(var1);
   }

   private void onHandshake(Map<String, Object> var1) {
      long var2 = (Long)var1.get("ts");
      String var4 = (String)var1.get("h");
      this.delegate.onCacheHost(var4);
      String var5 = (String)var1.get("s");
      if (this.state == Connection.State.REALTIME_CONNECTING) {
         this.conn.start();
         this.onConnectionReady(var2, var5);
      }
   }

   private void onReset(String var1) {
      if (this.logger.logsDebug()) {
         LogWrapper var3 = this.logger;
         StringBuilder var2 = new StringBuilder();
         var2.append("Got a reset; killing connection to ");
         var2.append(this.hostInfo.getHost());
         var2.append("; Updating internalHost to ");
         var2.append(var1);
         var3.debug(var2.toString());
      }

      this.delegate.onCacheHost(var1);
      this.close(Connection.DisconnectReason.SERVER_RESET);
   }

   private void sendData(Map<String, Object> var1, boolean var2) {
      if (this.state != Connection.State.REALTIME_CONNECTED) {
         this.logger.debug("Tried to send on an unconnected connection");
      } else {
         if (var2) {
            this.logger.debug("Sending data (contents hidden)");
         } else {
            this.logger.debug("Sending data: %s", var1);
         }

         this.conn.send(var1);
      }
   }

   public void close() {
      this.close(Connection.DisconnectReason.OTHER);
   }

   public void close(Connection.DisconnectReason var1) {
      if (this.state != Connection.State.REALTIME_DISCONNECTED) {
         if (this.logger.logsDebug()) {
            this.logger.debug("closing realtime connection");
         }

         this.state = Connection.State.REALTIME_DISCONNECTED;
         WebsocketConnection var2 = this.conn;
         if (var2 != null) {
            var2.close();
            this.conn = null;
         }

         this.delegate.onDisconnect(var1);
      }
   }

   public void injectConnectionFailure() {
      this.close();
   }

   @Override
   public void onDisconnect(boolean var1) {
      this.conn = null;
      if (!var1 && this.state == Connection.State.REALTIME_CONNECTING) {
         if (this.logger.logsDebug()) {
            this.logger.debug("Realtime connection failed");
         }
      } else if (this.logger.logsDebug()) {
         this.logger.debug("Realtime connection lost");
      }

      this.close();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void onMessage(Map<String, Object> var1) {
      ClassCastException var10000;
      label67: {
         String var2;
         try {
            var2 = (String)var1.get("t");
         } catch (ClassCastException var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label67;
         }

         label61:
         if (var2 != null) {
            try {
               if (var2.equals("d")) {
                  this.onDataMessage((Map<String, Object>)var1.get("d"));
                  return;
               }
            } catch (ClassCastException var7) {
               var10000 = var7;
               boolean var18 = false;
               break label61;
            }

            try {
               if (var2.equals("c")) {
                  this.onControlMessage((Map<String, Object>)var1.get("d"));
                  return;
               }
            } catch (ClassCastException var9) {
               var10000 = var9;
               boolean var19 = false;
               break label61;
            }

            try {
               if (this.logger.logsDebug()) {
                  LogWrapper var11 = this.logger;
                  StringBuilder var15 = new StringBuilder();
                  var15.append("Ignoring unknown server message type: ");
                  var15.append(var2);
                  var11.debug(var15.toString());
               }

               return;
            } catch (ClassCastException var4) {
               var10000 = var4;
               boolean var20 = false;
            }
         } else {
            label69: {
               try {
                  if (this.logger.logsDebug()) {
                     LogWrapper var12 = this.logger;
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Failed to parse server message: missing message type:");
                     var3.append(var1.toString());
                     var12.debug(var3.toString());
                  }
               } catch (ClassCastException var6) {
                  var10000 = var6;
                  boolean var16 = false;
                  break label69;
               }

               try {
                  this.close();
                  return;
               } catch (ClassCastException var5) {
                  var10000 = var5;
                  boolean var17 = false;
               }
            }
         }
      }

      ClassCastException var14 = var10000;
      if (this.logger.logsDebug()) {
         LogWrapper var13 = this.logger;
         StringBuilder var10 = new StringBuilder();
         var10.append("Failed to parse server message: ");
         var10.append(var14.toString());
         var13.debug(var10.toString());
      }

      this.close();
   }

   public void open() {
      if (this.logger.logsDebug()) {
         this.logger.debug("Opening a connection");
      }

      this.conn.open();
   }

   public void sendRequest(Map<String, Object> var1, boolean var2) {
      HashMap var3 = new HashMap();
      var3.put("t", "d");
      var3.put("d", var1);
      this.sendData(var3, var2);
   }

   public interface Delegate {
      void onCacheHost(String var1);

      void onDataMessage(Map<String, Object> var1);

      void onDisconnect(Connection.DisconnectReason var1);

      void onKill(String var1);

      void onReady(long var1, String var3);
   }

   public static enum DisconnectReason {
      OTHER,
      SERVER_RESET;
      private static final Connection.DisconnectReason[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Connection.DisconnectReason var0 = new Connection.DisconnectReason();
         SERVER_RESET = var0;
         Connection.DisconnectReason var1 = new Connection.DisconnectReason();
         OTHER = var1;
         $VALUES = new Connection.DisconnectReason[]{var0, var1};
      }
   }

   private static enum State {
      REALTIME_CONNECTED,
      REALTIME_CONNECTING,
      REALTIME_DISCONNECTED;
      private static final Connection.State[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Connection.State var2 = new Connection.State();
         REALTIME_CONNECTING = var2;
         Connection.State var1 = new Connection.State();
         REALTIME_CONNECTED = var1;
         Connection.State var0 = new Connection.State();
         REALTIME_DISCONNECTED = var0;
         $VALUES = new Connection.State[]{var2, var1, var0};
      }
   }
}
