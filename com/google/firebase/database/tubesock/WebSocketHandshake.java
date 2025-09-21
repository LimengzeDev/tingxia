package com.google.firebase.database.tubesock;

import android.util.Base64;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

class WebSocketHandshake {
   private static final String WEBSOCKET_VERSION = "13";
   private Map<String, String> extraHeaders;
   private String nonce;
   private String protocol;
   private URI url = null;

   public WebSocketHandshake(URI var1, String var2, Map<String, String> var3) {
      this.protocol = null;
      this.nonce = null;
      this.extraHeaders = null;
      this.url = var1;
      this.protocol = var2;
      this.extraHeaders = var3;
      this.nonce = this.createNonce();
   }

   private String createNonce() {
      byte[] var2 = new byte[16];

      for (int var1 = 0; var1 < 16; var1++) {
         var2[var1] = (byte)this.rand(0, 255);
      }

      return Base64.encodeToString(var2, 2);
   }

   private String generateHeader(LinkedHashMap<String, String> var1) {
      String var2 = new String();

      for (String var4 : var1.keySet()) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append(var4);
         var5.append(": ");
         var5.append((String)var1.get(var4));
         var5.append("\r\n");
         var2 = var5.toString();
      }

      return var2;
   }

   private int rand(int var1, int var2) {
      return (int)(Math.random() * (double)var2 + (double)var1);
   }

   public byte[] getHandshake() {
      String var3 = this.url.getPath();
      String var1 = this.url.getQuery();
      StringBuilder var2 = new StringBuilder();
      var2.append(var3);
      if (var1 == null) {
         var1 = "";
      } else {
         StringBuilder var19 = new StringBuilder();
         var19.append("?");
         var19.append(var1);
         var1 = var19.toString();
      }

      var2.append(var1);
      var3 = var2.toString();
      String var15 = this.url.getHost();
      var1 = var15;
      if (this.url.getPort() != -1) {
         StringBuilder var7 = new StringBuilder();
         var7.append(var15);
         var7.append(":");
         var7.append(this.url.getPort());
         var1 = var7.toString();
      }

      LinkedHashMap var16 = new LinkedHashMap();
      var16.put("Host", var1);
      var16.put("Upgrade", "websocket");
      var16.put("Connection", "Upgrade");
      var16.put("Sec-WebSocket-Version", "13");
      var16.put("Sec-WebSocket-Key", this.nonce);
      var1 = this.protocol;
      if (var1 != null) {
         var16.put("Sec-WebSocket-Protocol", var1);
      }

      Map var9 = this.extraHeaders;
      if (var9 != null) {
         for (String var4 : var9.keySet()) {
            if (!var16.containsKey(var4)) {
               var16.put(var4, this.extraHeaders.get(var4));
            }
         }
      }

      StringBuilder var11 = new StringBuilder();
      var11.append("GET ");
      var11.append(var3);
      var11.append(" HTTP/1.1\r\n");
      var3 = var11.toString();
      StringBuilder var12 = new StringBuilder();
      var12.append(var3);
      var12.append(this.generateHeader(var16));
      String var17 = var12.toString();
      StringBuilder var13 = new StringBuilder();
      var13.append(var17);
      var13.append("\r\n");
      byte[] var18 = var13.toString().getBytes(Charset.defaultCharset());
      byte[] var14 = new byte[var18.length];
      System.arraycopy(var18, 0, var14, 0, var18.length);
      return var14;
   }

   public void verifyServerHandshakeHeaders(HashMap<String, String> var1) {
      if ("websocket".equals(var1.get("upgrade"))) {
         if (!"upgrade".equals(var1.get("connection"))) {
            throw new WebSocketException("connection failed: missing header field in server handshake: Connection");
         }
      } else {
         throw new WebSocketException("connection failed: missing header field in server handshake: Upgrade");
      }
   }

   public void verifyServerStatusLine(String var1) {
      int var2 = Integer.parseInt(var1.substring(9, 12));
      if (var2 != 407) {
         if (var2 != 404) {
            if (var2 != 101) {
               StringBuilder var3 = new StringBuilder();
               var3.append("connection failed: unknown status code ");
               var3.append(var2);
               throw new WebSocketException(var3.toString());
            }
         } else {
            throw new WebSocketException("connection failed: 404 not found");
         }
      } else {
         throw new WebSocketException("connection failed: proxy authentication not supported");
      }
   }
}
