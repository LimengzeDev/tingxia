package com.google.firebase.database.connection;

import com.google.firebase.database.connection.util.StringListReader;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import com.google.firebase.database.tubesock.WebSocket;
import com.google.firebase.database.tubesock.WebSocketEventHandler;
import com.google.firebase.database.tubesock.WebSocketException;
import com.google.firebase.database.tubesock.WebSocketMessage;
import com.google.firebase.database.util.JsonMapper;
import java.io.EOFException;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

class WebsocketConnection {
   private static final long CONNECT_TIMEOUT_MS = 30000L;
   private static final long KEEP_ALIVE_TIMEOUT_MS = 45000L;
   private static final int MAX_FRAME_SIZE = 16384;
   private static long connectionId;
   private WebsocketConnection.WSClient conn;
   private ScheduledFuture<?> connectTimeout;
   private final ConnectionContext connectionContext;
   private WebsocketConnection.Delegate delegate;
   private boolean everConnected = false;
   private final ScheduledExecutorService executorService;
   private StringListReader frameReader;
   private boolean isClosed = false;
   private ScheduledFuture<?> keepAlive;
   private final LogWrapper logger;
   private long totalFrames = 0L;

   public WebsocketConnection(ConnectionContext var1, HostInfo var2, String var3, String var4, WebsocketConnection.Delegate var5, String var6) {
      this.connectionContext = var1;
      this.executorService = var1.getExecutorService();
      this.delegate = var5;
      long var7 = (long)(connectionId++);
      Logger var9 = var1.getLogger();
      StringBuilder var10 = new StringBuilder();
      var10.append("ws_");
      var10.append(var7);
      this.logger = new LogWrapper(var9, "WebSocket", var10.toString());
      this.conn = this.createConnection(var2, var3, var4, var6);
   }

   private void appendFrame(String var1) {
      this.frameReader.addString(var1);
      long var2 = this.totalFrames - 1L;
      this.totalFrames = var2;
      if (var2 == 0L) {
         try {
            this.frameReader.freeze();
            Map var12 = JsonMapper.parseJson(this.frameReader.toString());
            this.frameReader = null;
            if (this.logger.logsDebug()) {
               LogWrapper var9 = this.logger;
               StringBuilder var11 = new StringBuilder();
               var11.append("handleIncomingFrame complete frame: ");
               var11.append(var12);
               var9.debug(var11.toString());
            }

            this.delegate.onMessage(var12);
         } catch (IOException var6) {
            LogWrapper var5 = this.logger;
            StringBuilder var10 = new StringBuilder();
            var10.append("Error parsing frame: ");
            var10.append(this.frameReader.toString());
            var5.error(var10.toString(), var6);
            this.close();
            this.shutdown();
         } catch (ClassCastException var7) {
            LogWrapper var8 = this.logger;
            StringBuilder var4 = new StringBuilder();
            var4.append("Error parsing frame (cast error): ");
            var4.append(this.frameReader.toString());
            var8.error(var4.toString(), var7);
            this.close();
            this.shutdown();
         }
      }
   }

   private void closeIfNeverConnected() {
      if (!this.everConnected && !this.isClosed) {
         if (this.logger.logsDebug()) {
            this.logger.debug("timed out on connect");
         }

         this.conn.close();
      }
   }

   private WebsocketConnection.WSClient createConnection(HostInfo var1, String var2, String var3, String var4) {
      if (var2 == null) {
         var2 = var1.getHost();
      }

      URI var6 = HostInfo.getConnectionUrl(var2, var1.isSecure(), var1.getNamespace(), var4);
      HashMap var5 = new HashMap();
      var5.put("User-Agent", this.connectionContext.getUserAgent());
      var5.put("X-Firebase-GMPID", this.connectionContext.getApplicationId());
      var5.put("X-Firebase-AppCheck", var3);
      return new WebsocketConnection.WSClientTubesock(this, new WebSocket(this.connectionContext, var6, null, var5));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private String extractFrameCount(String var1) {
      label25:
      if (var1.length() <= 6) {
         int var2;
         try {
            var2 = Integer.parseInt(var1);
         } catch (NumberFormatException var5) {
            boolean var10001 = false;
            break label25;
         }

         if (var2 > 0) {
            try {
               this.handleNewFrameCount(var2);
            } catch (NumberFormatException var4) {
               boolean var6 = false;
               break label25;
            }
         }

         return null;
      }

      this.handleNewFrameCount(1);
      return var1;
   }

   private void handleIncomingFrame(String var1) {
      if (!this.isClosed) {
         this.resetKeepAlive();
         if (this.isBuffering()) {
            this.appendFrame(var1);
         } else {
            var1 = this.extractFrameCount(var1);
            if (var1 != null) {
               this.appendFrame(var1);
            }
         }
      }
   }

   private void handleNewFrameCount(int var1) {
      this.totalFrames = (long)var1;
      this.frameReader = new StringListReader();
      if (this.logger.logsDebug()) {
         LogWrapper var2 = this.logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("HandleNewFrameCount: ");
         var3.append(this.totalFrames);
         var2.debug(var3.toString());
      }
   }

   private boolean isBuffering() {
      boolean var1;
      if (this.frameReader != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private Runnable nop() {
      return new Runnable(this) {
         final WebsocketConnection this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            if (this.this$0.conn != null) {
               this.this$0.conn.send("0");
               this.this$0.resetKeepAlive();
            }
         }
      };
   }

   private void onClosed() {
      if (!this.isClosed) {
         if (this.logger.logsDebug()) {
            this.logger.debug("closing itself");
         }

         this.shutdown();
      }

      this.conn = null;
      ScheduledFuture var1 = this.keepAlive;
      if (var1 != null) {
         var1.cancel(false);
      }
   }

   private void resetKeepAlive() {
      if (!this.isClosed) {
         ScheduledFuture var1 = this.keepAlive;
         if (var1 != null) {
            var1.cancel(false);
            if (this.logger.logsDebug()) {
               LogWrapper var3 = this.logger;
               StringBuilder var2 = new StringBuilder();
               var2.append("Reset keepAlive. Remaining: ");
               var2.append(this.keepAlive.getDelay(TimeUnit.MILLISECONDS));
               var3.debug(var2.toString());
            }
         } else if (this.logger.logsDebug()) {
            this.logger.debug("Reset keepAlive");
         }

         this.keepAlive = this.executorService.schedule(this.nop(), 45000L, TimeUnit.MILLISECONDS);
      }
   }

   private void shutdown() {
      this.isClosed = true;
      this.delegate.onDisconnect(this.everConnected);
   }

   private static String[] splitIntoFrames(String var0, int var1) {
      int var3 = var0.length();
      int var2 = 0;
      if (var3 <= var1) {
         return new String[]{var0};
      } else {
         ArrayList var4 = new ArrayList();

         while (var2 < var0.length()) {
            var3 = var2 + var1;
            var4.add(var0.substring(var2, Math.min(var3, var0.length())));
            var2 = var3;
         }

         return var4.toArray(new String[var4.size()]);
      }
   }

   public void close() {
      if (this.logger.logsDebug()) {
         this.logger.debug("websocket is being closed");
      }

      this.isClosed = true;
      this.conn.close();
      ScheduledFuture var1 = this.connectTimeout;
      if (var1 != null) {
         var1.cancel(true);
      }

      var1 = this.keepAlive;
      if (var1 != null) {
         var1.cancel(true);
      }
   }

   public void open() {
      this.conn.connect();
      this.connectTimeout = this.executorService.schedule(new Runnable(this) {
         final WebsocketConnection this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.closeIfNeverConnected();
         }
      }, 30000L, TimeUnit.MILLISECONDS);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void send(Map<String, Object> var1) {
      this.resetKeepAlive();

      IOException var10000;
      label36: {
         String[] var3;
         try {
            var3 = splitIntoFrames(JsonMapper.serializeJson(var1), 16384);
            if (var3.length > 1) {
               WebsocketConnection.WSClient var5 = this.conn;
               StringBuilder var4 = new StringBuilder();
               var4.append("");
               var4.append(var3.length);
               var5.send(var4.toString());
            }
         } catch (IOException var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label36;
         }

         int var2 = 0;

         while (true) {
            try {
               if (var2 >= var3.length) {
                  return;
               }

               this.conn.send(var3[var2]);
            } catch (IOException var6) {
               var10000 = var6;
               boolean var11 = false;
               break;
            }

            var2++;
         }
      }

      IOException var10 = var10000;
      LogWrapper var8 = this.logger;
      StringBuilder var9 = new StringBuilder();
      var9.append("Failed to serialize message: ");
      var9.append(var1.toString());
      var8.error(var9.toString(), var10);
      this.shutdown();
   }

   public void start() {
   }

   public interface Delegate {
      void onDisconnect(boolean var1);

      void onMessage(Map<String, Object> var1);
   }

   private interface WSClient {
      void close();

      void connect();

      void send(String var1);
   }

   private class WSClientTubesock implements WebsocketConnection.WSClient, WebSocketEventHandler {
      final WebsocketConnection this$0;
      private WebSocket ws;

      private WSClientTubesock(WebsocketConnection var1, WebSocket var2) {
         this.this$0 = var1;
         this.ws = var2;
         var2.setEventHandler(this);
      }

      private void shutdown() {
         this.ws.close();

         try {
            this.ws.blockClose();
         } catch (InterruptedException var2) {
            this.this$0.logger.error("Interrupted while shutting down websocket threads", var2);
         }
      }

      @Override
      public void close() {
         this.ws.close();
      }

      @Override
      public void connect() {
         try {
            this.ws.connect();
         } catch (WebSocketException var2) {
            if (this.this$0.logger.logsDebug()) {
               this.this$0.logger.debug("Error connecting", var2);
            }

            this.shutdown();
         }
      }

      @Override
      public void onClose() {
         this.this$0.executorService.execute(new Runnable(this) {
            final WebsocketConnection.WSClientTubesock this$1;

            {
               this.this$1 = var1;
            }

            @Override
            public void run() {
               if (this.this$1.this$0.logger.logsDebug()) {
                  this.this$1.this$0.logger.debug("closed");
               }

               this.this$1.this$0.onClosed();
            }
         });
      }

      @Override
      public void onError(WebSocketException var1) {
         this.this$0.executorService.execute(new Runnable(this, var1) {
            final WebsocketConnection.WSClientTubesock this$1;
            final WebSocketException val$e;

            {
               this.this$1 = var1;
               this.val$e = var2;
            }

            @Override
            public void run() {
               if (this.val$e.getCause() != null && this.val$e.getCause() instanceof EOFException) {
                  this.this$1.this$0.logger.debug("WebSocket reached EOF.");
               } else {
                  this.this$1.this$0.logger.debug("WebSocket error.", this.val$e);
               }

               this.this$1.this$0.onClosed();
            }
         });
      }

      @Override
      public void onLogMessage(String var1) {
         if (this.this$0.logger.logsDebug()) {
            LogWrapper var2 = this.this$0.logger;
            StringBuilder var3 = new StringBuilder();
            var3.append("Tubesock: ");
            var3.append(var1);
            var2.debug(var3.toString());
         }
      }

      @Override
      public void onMessage(WebSocketMessage var1) {
         String var2 = var1.getText();
         if (this.this$0.logger.logsDebug()) {
            LogWrapper var3 = this.this$0.logger;
            StringBuilder var4 = new StringBuilder();
            var4.append("ws message: ");
            var4.append(var2);
            var3.debug(var4.toString());
         }

         this.this$0.executorService.execute(new Runnable(this, var2) {
            final WebsocketConnection.WSClientTubesock this$1;
            final String val$str;

            {
               this.this$1 = var1;
               this.val$str = var2;
            }

            @Override
            public void run() {
               this.this$1.this$0.handleIncomingFrame(this.val$str);
            }
         });
      }

      @Override
      public void onOpen() {
         this.this$0.executorService.execute(new Runnable(this) {
            final WebsocketConnection.WSClientTubesock this$1;

            {
               this.this$1 = var1;
            }

            @Override
            public void run() {
               this.this$1.this$0.connectTimeout.cancel(false);
               this.this$1.this$0.everConnected = true;
               if (this.this$1.this$0.logger.logsDebug()) {
                  this.this$1.this$0.logger.debug("websocket opened");
               }

               this.this$1.this$0.resetKeepAlive();
            }
         });
      }

      @Override
      public void send(String var1) {
         this.ws.send(var1);
      }
   }
}
