package com.google.firebase.database.tubesock;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;

class WebSocketReceiver {
   private WebSocketEventHandler eventHandler;
   private DataInputStream input = null;
   private byte[] inputHeader;
   private MessageBuilderFactory.Builder pendingBuilder;
   private volatile boolean stop;
   private WebSocket websocket = null;

   WebSocketReceiver(WebSocket var1) {
      this.eventHandler = null;
      this.inputHeader = new byte[112];
      this.stop = false;
      this.websocket = var1;
   }

   private void appendBytes(boolean var1, byte var2, byte[] var3) {
      if (var2 == 9) {
         if (!var1) {
            throw new WebSocketException("PING must not fragment across frames");
         }

         this.handlePing(var3);
      } else {
         MessageBuilderFactory.Builder var4 = this.pendingBuilder;
         if (var4 != null && var2 != 0) {
            throw new WebSocketException("Failed to continue outstanding frame");
         }

         if (var4 == null && var2 == 0) {
            throw new WebSocketException("Received continuing frame, but there's nothing to continue");
         }

         if (var4 == null) {
            this.pendingBuilder = MessageBuilderFactory.builder(var2);
         }

         if (!this.pendingBuilder.appendBytes(var3)) {
            throw new WebSocketException("Failed to decode frame");
         }

         if (var1) {
            WebSocketMessage var5 = this.pendingBuilder.toMessage();
            this.pendingBuilder = null;
            if (var5 == null) {
               throw new WebSocketException("Failed to decode whole message");
            }

            this.eventHandler.onMessage(var5);
         }
      }
   }

   private void handleError(WebSocketException var1) {
      this.stopit();
      this.websocket.handleReceiverError(var1);
   }

   private void handlePing(byte[] var1) {
      if (var1.length <= 125) {
         this.websocket.pong(var1);
      } else {
         throw new WebSocketException("PING frame too long");
      }
   }

   private long parseLong(byte[] var1, int var2) {
      return ((long)var1[var2 + 0] << 56)
         + ((long)(var1[var2 + 1] & 255) << 48)
         + ((long)(var1[var2 + 2] & 255) << 40)
         + ((long)(var1[var2 + 3] & 255) << 32)
         + ((long)(var1[var2 + 4] & 255) << 24)
         + (long)((var1[var2 + 5] & 255) << 16)
         + (long)((var1[var2 + 6] & 255) << 8)
         + (long)((var1[var2 + 7] & 255) << 0);
   }

   private int read(byte[] var1, int var2, int var3) throws IOException {
      this.input.readFully(var1, var2, var3);
      return var3;
   }

   boolean isRunning() {
      return this.stop ^ true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   void run() {
      this.eventHandler = this.websocket.getEventHandler();

      while (!this.stop) {
         IOException var47;
         label143: {
            label150: {
               int var3;
               byte[] var7;
               try {
                  var3 = this.read(this.inputHeader, 0, 1) + 0;
                  var7 = this.inputHeader;
               } catch (SocketTimeoutException var33) {
                  boolean var49 = false;
                  continue;
               } catch (IOException var34) {
                  var47 = var34;
                  boolean var48 = false;
                  break label143;
               } catch (WebSocketException var35) {
                  var10000 = var35;
                  boolean var10001 = false;
                  break label150;
               }

               boolean var4;
               if ((var7[0] & 128) != 0) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               boolean var2;
               if ((var7[0] & 112) != 0) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label138:
               if (!var2) {
                  byte var1 = (byte)(var7[0] & 15);

                  try {
                     var2 = var3 + this.read(var7, var3, 1);
                     var7 = this.inputHeader;
                  } catch (SocketTimeoutException var27) {
                     boolean var52 = false;
                     continue;
                  } catch (IOException var28) {
                     var47 = var28;
                     boolean var51 = false;
                     break label143;
                  } catch (WebSocketException var29) {
                     var10000 = var29;
                     boolean var50 = false;
                     break label138;
                  }

                  int var38 = var7[1];
                  long var5 = 0L;
                  if (var38 < 126) {
                     var5 = (long)var38;
                  } else if (var38 == 126) {
                     try {
                        this.read(var7, var2, 2);
                        var7 = this.inputHeader;
                     } catch (SocketTimeoutException var24) {
                        boolean var55 = false;
                        continue;
                     } catch (IOException var25) {
                        var47 = var25;
                        boolean var54 = false;
                        break label143;
                     } catch (WebSocketException var26) {
                        var10000 = var26;
                        boolean var53 = false;
                        break label138;
                     }

                     var5 = (long)(var7[2] & 255) << 8 | (long)(var7[3] & 255);
                  } else if (var38 == 127) {
                     try {
                        var38 = this.read(var7, var2, 8);
                        var5 = this.parseLong(this.inputHeader, var2 + var38 - 8);
                     } catch (SocketTimeoutException var21) {
                        boolean var58 = false;
                        continue;
                     } catch (IOException var22) {
                        var47 = var22;
                        boolean var57 = false;
                        break label143;
                     } catch (WebSocketException var23) {
                        var10000 = var23;
                        boolean var56 = false;
                        break label138;
                     }
                  }

                  var2 = (int)var5;

                  try {
                     var7 = new byte[var2];
                     this.read(var7, 0, var2);
                  } catch (SocketTimeoutException var18) {
                     boolean var61 = false;
                     continue;
                  } catch (IOException var19) {
                     var47 = var19;
                     boolean var60 = false;
                     break label143;
                  } catch (WebSocketException var20) {
                     var10000 = var20;
                     boolean var59 = false;
                     break label138;
                  }

                  if (var1 == 8) {
                     try {
                        this.websocket.onCloseOpReceived();
                        continue;
                     } catch (SocketTimeoutException var9) {
                        boolean var64 = false;
                        continue;
                     } catch (IOException var10) {
                        var47 = var10;
                        boolean var63 = false;
                        break label143;
                     } catch (WebSocketException var11) {
                        var10000 = var11;
                        boolean var62 = false;
                     }
                  } else {
                     if (var1 == 10) {
                        continue;
                     }

                     if (var1 != 1 && var1 != 2 && var1 != 9 && var1 != 0) {
                        try {
                           StringBuilder var8 = new StringBuilder();
                           var8.append("Unsupported opcode: ");
                           var8.append((int)var1);
                           WebSocketException var43 = new WebSocketException(var8.toString());
                           throw var43;
                        } catch (SocketTimeoutException var12) {
                           boolean var70 = false;
                           continue;
                        } catch (IOException var13) {
                           var47 = var13;
                           boolean var69 = false;
                           break label143;
                        } catch (WebSocketException var14) {
                           var10000 = var14;
                           boolean var68 = false;
                        }
                     } else {
                        try {
                           this.appendBytes(var4, var1, var7);
                           continue;
                        } catch (SocketTimeoutException var15) {
                           boolean var67 = false;
                           continue;
                        } catch (IOException var16) {
                           var47 = var16;
                           boolean var66 = false;
                           break label143;
                        } catch (WebSocketException var17) {
                           var10000 = var17;
                           boolean var65 = false;
                        }
                     }
                  }
               } else {
                  try {
                     WebSocketException var46 = new WebSocketException("Invalid frame received");
                     throw var46;
                  } catch (SocketTimeoutException var30) {
                     boolean var73 = false;
                     continue;
                  } catch (IOException var31) {
                     var47 = var31;
                     boolean var72 = false;
                     break label143;
                  } catch (WebSocketException var32) {
                     var10000 = var32;
                     boolean var71 = false;
                  }
               }
            }

            WebSocketException var44 = var10000;
            this.handleError(var44);
            continue;
         }

         IOException var45 = var47;
         this.handleError(new WebSocketException("IO Error", var45));
      }
   }

   void setInput(DataInputStream var1) {
      this.input = var1;
   }

   void stopit() {
      this.stop = true;
   }
}
