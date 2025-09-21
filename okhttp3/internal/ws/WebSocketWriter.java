package okhttp3.internal.ws

import java.io.Closeable
import java.io.IOException
import java.util.Random
import okio.Buffer
import okio.BufferedSink
import okio.ByteString
import okio.Buffer.UnsafeCursor

class WebSocketWriter(isClient: Boolean, sink: BufferedSink, random: Random, perMessageDeflate: Boolean, noContextTakeover: Boolean, minimumDeflateSize: Long) :
   Closeable {
   private final val isClient: Boolean
   private final val maskCursor: UnsafeCursor?
   private final val maskKey: ByteArray?
   private final val messageBuffer: Buffer
   private final var messageDeflater: MessageDeflater?
   private final val minimumDeflateSize: Long
   private final val noContextTakeover: Boolean
   private final val perMessageDeflate: Boolean
   public final val random: Random
   public final val sink: BufferedSink
   private final val sinkBuffer: Buffer
   private final var writerClosed: Boolean

   init {
      this.isClient = var1;
      this.sink = var2;
      this.random = var3;
      this.perMessageDeflate = var4;
      this.noContextTakeover = var5;
      this.minimumDeflateSize = var6;
      this.messageBuffer = new Buffer();
      this.sinkBuffer = var2.getBuffer();
      var var8: ByteArray;
      if (var1) {
         var8 = new byte[4];
      } else {
         var8 = null;
      }

      this.maskKey = var8;
      var var9: Buffer.UnsafeCursor = null;
      if (var1) {
         var9 = new Buffer.UnsafeCursor();
      }

      this.maskCursor = var9;
   }

   @Throws(java/io/IOException::class)
   private fun writeControlFrame(opcode: Int, payload: ByteString) {
      if (!this.writerClosed) {
         var var4: Int = var2.size();
         var var3: Boolean;
         if ((long)var4 <= 125L) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.sinkBuffer.writeByte(var1 or 128);
            if (this.isClient) {
               this.sinkBuffer.writeByte(var4 or 128);
               var var7: Random = this.random;
               var var8: ByteArray = this.maskKey;
               var7.nextBytes(var8);
               this.sinkBuffer.write(this.maskKey);
               if (var4 > 0) {
                  var var5: Long = this.sinkBuffer.size();
                  this.sinkBuffer.write(var2);
                  var var9: Buffer = this.sinkBuffer;
                  var var10: Buffer.UnsafeCursor = this.maskCursor;
                  var9.readAndWriteUnsafe(var10);
                  this.maskCursor.seek(var5);
                  WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                  this.maskCursor.close();
               }
            } else {
               this.sinkBuffer.writeByte(var4);
               this.sinkBuffer.write(var2);
            }

            this.sink.flush();
         } else {
            throw (new IllegalArgumentException("Payload size must be less than or equal to 125".toString())) as java.lang.Throwable;
         }
      } else {
         throw (new IOException("closed")) as java.lang.Throwable;
      }
   }

   public override fun close() {
      if (this.messageDeflater != null) {
         this.messageDeflater.close();
      }
   }

   @Throws(java/io/IOException::class)
   public fun writeClose(code: Int, reason: ByteString?) {
      label46: {
         var var3: ByteString = ByteString.EMPTY;
         if (var1 != 0 || var2 != null) {
            if (var1 != 0) {
               WebSocketProtocol.INSTANCE.validateCloseCode(var1);
            }

            var var6: Buffer = new Buffer();
            var6.writeShort(var1);
            if (var2 != null) {
               var6.write(var2);
            }

            var3 = var6.readByteString();
         }

         try {
            this.writeControlFrame(8, var3);
         } catch (java.lang.Throwable var4) {
            this.writerClosed = true;
         }

         this.writerClosed = true;
      }
   }

   @Throws(java/io/IOException::class)
   public fun writeMessageFrame(formatOpcode: Int, data: ByteString) {
      if (!this.writerClosed) {
         this.messageBuffer.write(var2);
         var var4: Int = var1 or 128;
         var1 = var1 or 128;
         if (this.perMessageDeflate) {
            var1 = var4;
            if ((long)var2.size() >= this.minimumDeflateSize) {
               var var10: MessageDeflater = this.messageDeflater;
               if (this.messageDeflater == null) {
                  var10 = new MessageDeflater(this.noContextTakeover);
                  this.messageDeflater = var10;
               }

               var10.deflate(this.messageBuffer);
               var1 = var4 or 64;
            }
         }

         var var5: Long = this.messageBuffer.size();
         this.sinkBuffer.writeByte(var1);
         var var9: Short;
         if (this.isClient) {
            var9 = 128;
         } else {
            var9 = 0;
         }

         if (var5 <= 125L) {
            this.sinkBuffer.writeByte((int)var5 or var9);
         } else if (var5 <= 65535L) {
            this.sinkBuffer.writeByte(var9 or 126);
            this.sinkBuffer.writeShort((int)var5);
         } else {
            this.sinkBuffer.writeByte(var9 or 127);
            this.sinkBuffer.writeLong(var5);
         }

         if (this.isClient) {
            var var7: Random = this.random;
            var var11: ByteArray = this.maskKey;
            var7.nextBytes(var11);
            this.sinkBuffer.write(this.maskKey);
            if (var5 > 0L) {
               var var14: Buffer = this.messageBuffer;
               var var12: Buffer.UnsafeCursor = this.maskCursor;
               var14.readAndWriteUnsafe(var12);
               this.maskCursor.seek(0L);
               WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
               this.maskCursor.close();
            }
         }

         this.sinkBuffer.write(this.messageBuffer, var5);
         this.sink.emit();
      } else {
         throw (new IOException("closed")) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public fun writePing(payload: ByteString) {
      this.writeControlFrame(9, var1);
   }

   @Throws(java/io/IOException::class)
   public fun writePong(payload: ByteString) {
      this.writeControlFrame(10, var1);
   }
}
