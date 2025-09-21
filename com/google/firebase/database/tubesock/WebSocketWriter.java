package com.google.firebase.database.tubesock;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

class WebSocketWriter {
   private WritableByteChannel channel;
   private boolean closeSent;
   private final Thread innerThread;
   private BlockingQueue<ByteBuffer> pendingBuffers;
   private final Random random = new Random();
   private volatile boolean stop = false;
   private WebSocket websocket;

   WebSocketWriter(WebSocket var1, String var2, int var3) {
      this.closeSent = false;
      this.innerThread = WebSocket.getThreadFactory().newThread(new Runnable(this) {
         final WebSocketWriter this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.runWriter();
         }
      });
      ThreadInitializer var6 = WebSocket.getIntializer();
      Thread var5 = this.getInnerThread();
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append("Writer-");
      var4.append(var3);
      var6.setName(var5, var4.toString());
      this.websocket = var1;
      this.pendingBuffers = new LinkedBlockingQueue<>();
   }

   private ByteBuffer frameInBuffer(byte var1, boolean var2, byte[] var3) throws IOException {
      byte var4;
      if (var2) {
         var4 = 6;
      } else {
         var4 = 2;
      }

      int var5 = var3.length;
      byte var6 = 126;
      if (var5 >= 126) {
         if (var5 <= 65535) {
            var4 += 2;
         } else {
            var4 += 8;
         }
      }

      ByteBuffer var7 = ByteBuffer.allocate(var3.length + var4);
      var7.put((byte)(var1 | -128));
      var4 = 0;
      if (var5 < 126) {
         var1 = var5;
         if (var2) {
            var1 = var5 | 128;
         }

         var7.put((byte)var1);
      } else if (var5 <= 65535) {
         short var10 = var6;
         if (var2) {
            var10 = 254;
         }

         var7.put((byte)var10);
         var7.putShort((short)var5);
      } else {
         short var11 = 127;
         if (var2) {
            var11 = 255;
         }

         var7.put((byte)var11);
         var7.putInt(0);
         var7.putInt(var5);
      }

      if (var2) {
         byte[] var8 = this.generateMask();
         var7.put(var8);

         for (int var12 = var4; var12 < var3.length; var12++) {
            var7.put((byte)(var3[var12] ^ var8[var12 % 4]));
         }
      }

      ((Buffer)var7).flip();
      return var7;
   }

   private byte[] generateMask() {
      byte[] var1 = new byte[4];
      this.random.nextBytes(var1);
      return var1;
   }

   private void handleError(WebSocketException var1) {
      this.websocket.handleReceiverError(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void runWriter() {
      while (true) {
         IOException var10000;
         label47: {
            try {
               if (!this.stop && !Thread.interrupted()) {
                  this.writeMessage();
                  continue;
               }
            } catch (IOException var5) {
               var10000 = var5;
               boolean var7 = false;
               break label47;
            } catch (InterruptedException var6) {
               boolean var10001 = false;
               return;
            }

            int var1 = 0;

            while (true) {
               try {
                  if (var1 >= this.pendingBuffers.size()) {
                     return;
                  }

                  this.writeMessage();
               } catch (IOException var3) {
                  var10000 = var3;
                  boolean var9 = false;
                  break;
               } catch (InterruptedException var4) {
                  boolean var8 = false;
                  return;
               }

               var1++;
            }
         }

         IOException var2 = var10000;
         this.handleError(new WebSocketException("IO Exception", var2));
         return;
      }
   }

   private void writeMessage() throws InterruptedException, IOException {
      ByteBuffer var1 = this.pendingBuffers.take();
      this.channel.write(var1);
   }

   Thread getInnerThread() {
      return this.innerThread;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void send(byte var1, boolean var2, byte[] var3) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label156: {
         label160: {
            label154: {
               try {
                  var24 = this.frameInBuffer(var1, var2, var3);
                  if (!this.stop) {
                     break label154;
                  }

                  if (this.closeSent) {
                     break label160;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var10001 = false;
                  break label156;
               }

               if (var1 != 8) {
                  break label160;
               }
            }

            if (var1 == 8) {
               try {
                  this.closeSent = true;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var28 = false;
                  break label156;
               }
            }

            try {
               this.pendingBuffers.add(var24);
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var29 = false;
               break label156;
            }

            // $VF: monitorexit
            return;
         }

         label138:
         try {
            WebSocketException var25 = new WebSocketException("Shouldn't be sending");
            throw var25;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            break label138;
         }
      }

      Throwable var26 = var10000;
      // $VF: monitorexit
      throw var26;
   }

   void setOutput(OutputStream var1) {
      this.channel = Channels.newChannel(var1);
   }

   void stopIt() {
      this.stop = true;
   }
}
