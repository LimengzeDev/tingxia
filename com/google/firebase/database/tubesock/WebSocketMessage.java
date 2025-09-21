package com.google.firebase.database.tubesock;

public class WebSocketMessage {
   private byte[] byteMessage;
   private byte opcode;
   private String stringMessage;

   public WebSocketMessage(String var1) {
      this.stringMessage = var1;
      this.opcode = 1;
   }

   public WebSocketMessage(byte[] var1) {
      this.byteMessage = var1;
      this.opcode = 2;
   }

   public byte[] getBytes() {
      return this.byteMessage;
   }

   public String getText() {
      return this.stringMessage;
   }

   public boolean isBinary() {
      boolean var1;
      if (this.opcode == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isText() {
      byte var1 = this.opcode;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }
}
