package okhttp3.internal.http2

import java.io.Closeable
import java.io.IOException
import java.util.logging.Level
import java.util.logging.Logger
import okhttp3.internal.Util
import okhttp3.internal.http2.Hpack.Writer
import okio.Buffer
import okio.BufferedSink

class Http2Writer(sink: BufferedSink, client: Boolean) : Closeable {
   @JvmStatic
   public Http2Writer.Companion Companion = new Http2Writer.Companion(null);
   @JvmStatic
   private Logger logger = Logger.getLogger(Http2.class.getName());

   private final val client: Boolean
   private final var closed: Boolean
   private final val hpackBuffer: Buffer
   public final val hpackWriter: Writer
   private final var maxFrameSize: Int
   private final val sink: BufferedSink

   init {
      this.sink = var1;
      this.client = var2;
      var var3: Buffer = new Buffer();
      this.hpackBuffer = var3;
      this.maxFrameSize = 16384;
      this.hpackWriter = new Hpack.Writer(0, false, var3, 3, null);
   }

   @Throws(java/io/IOException::class)
   private fun writeContinuationFrames(streamId: Int, byteCount: Long) {
      while (var2 > 0L) {
         var var6: Long = Math.min((long)this.maxFrameSize, var2);
         var2 -= var6;
         var var5: Int = (int)var6;
         var var4: Byte;
         if (var2 == 0L) {
            var4 = 4;
         } else {
            var4 = 0;
         }

         this.frameHeader(var1, var5, 9, var4);
         this.sink.write(this.hpackBuffer, var6);
      }
   }

   @Throws(java/io/IOException::class)
   public fun applyAndAckSettings(peerSettings: Settings) {
      synchronized (this) {
         if (this.closed) {
            throw (new IOException("closed")) as java.lang.Throwable;
         }

         this.maxFrameSize = var1.getMaxFrameSize(this.maxFrameSize);
         if (var1.getHeaderTableSize() != -1) {
            this.hpackWriter.resizeHeaderTable(var1.getHeaderTableSize());
         }

         this.frameHeader(0, 0, 4, 1);
         this.sink.flush();
      }

      // $VF: monitorexit
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.closed = true;
            this.sink.close();
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun connectionPreface() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label49: {
         var var1: Boolean;
         label44: {
            try {
               if (!this.closed) {
                  var1 = this.client;
                  break label44;
               }
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label49;
            }

            try {
               throw (new IOException("closed")) as java.lang.Throwable;
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label49;
            }
         }

         if (!var1) {
            // $VF: monitorexit
            return;
         }

         try {
            var var3: Logger = logger;
            if (logger.isLoggable(Level.FINE)) {
               var var24: StringBuilder = new StringBuilder();
               var24.append(">> CONNECTION ");
               var24.append(Http2.CONNECTION_PREFACE.hex());
               var3.fine(Util.format(var24.toString()));
            }
         } catch (java.lang.Throwable var5) {
            var10000 = var5;
            break label49;
         }

         try {
            this.sink.write(Http2.CONNECTION_PREFACE);
            this.sink.flush();
         } catch (java.lang.Throwable var4) {
            var10000 = var4;
            break label49;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun data(outFinished: Boolean, streamId: Int, source: Buffer?, byteCount: Int) {
      synchronized (this) {
         if (this.closed) {
            throw (new IOException("closed")) as java.lang.Throwable;
         }

         this.dataFrame(var2, var1, var3, var4);
      }

      // $VF: monitorexit
   }

   @Throws(java/io/IOException::class)
   public fun dataFrame(streamId: Int, flags: Int, buffer: Buffer?, byteCount: Int) {
      this.frameHeader(var1, var4, 0, var2);
      if (var4 > 0) {
         var var5: BufferedSink = this.sink;
         var5.write(var3, (long)var4);
      }
   }

   @Throws(java/io/IOException::class)
   public fun flush() {
      synchronized (this) {
         if (this.closed) {
            throw (new IOException("closed")) as java.lang.Throwable;
         }

         this.sink.flush();
      }

      // $VF: monitorexit
   }

   @Throws(java/io/IOException::class)
   public fun frameHeader(streamId: Int, length: Int, type: Int, flags: Int) {
      var var7: Logger = logger;
      if (logger.isLoggable(Level.FINE)) {
         var7.fine(Http2.INSTANCE.frameLog(false, var1, var2, var3, var4));
      }

      var var8: Boolean;
      if (var2 <= this.maxFrameSize) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (var8) {
         if (((int)2147483648L and var1) == 0) {
            var8 = true;
         } else {
            var8 = false;
         }

         if (var8) {
            Util.writeMedium(this.sink, var2);
            this.sink.writeByte(var3 and 255);
            this.sink.writeByte(var4 and 255);
            this.sink.writeInt(var1 and Integer.MAX_VALUE);
         } else {
            var var11: StringBuilder = new StringBuilder();
            var11.append("reserved bit set: ");
            var11.append(var1);
            throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
         }
      } else {
         var var10: StringBuilder = new StringBuilder();
         var10.append("FRAME_SIZE_ERROR length > ");
         var10.append(this.maxFrameSize);
         var10.append(": ");
         var10.append(var2);
         throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public fun goAway(lastGoodStreamId: Int, errorCode: ErrorCode, debugData: ByteArray) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label73: {
         var var4: Int;
         label68: {
            try {
               if (!this.closed) {
                  var4 = var2.getHttpCode();
                  break label68;
               }
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label73;
            }

            try {
               throw (new IOException("closed")) as java.lang.Throwable;
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label73;
            }
         }

         var var66: Boolean;
         if (var4 != -1) {
            var66 = true;
         } else {
            var66 = false;
         }

         label58:
         if (var66) {
            try {
               this.frameHeader(0, var3.length + 8, 7, 0);
               this.sink.writeInt(var1);
               this.sink.writeInt(var2.getHttpCode());
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label58;
            }

            var var62: Boolean = false;

            label50: {
               try {
                  if (var3.length != 0) {
                     break label50;
                  }
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label58;
               }

               var62 = true;
            }

            if (var62 xor true) {
               try {
                  this.sink.write(var3);
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label58;
               }
            }

            try {
               this.sink.flush();
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label58;
            }

            // $VF: monitorexit
            return;
         } else {
            label57:
            try {
               throw (new IllegalArgumentException("errorCode.httpCode == -1".toString())) as java.lang.Throwable;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label57;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun headers(outFinished: Boolean, streamId: Int, headerBlock: List<Header>) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label179: {
         var var7: Long;
         var var9: Long;
         label49: {
            try {
               if (!this.closed) {
                  this.hpackWriter.writeHeaders(var3);
                  var9 = this.hpackBuffer.size();
                  var7 = Math.min((long)this.maxFrameSize, var9);
                  break label49;
               }
            } catch (java.lang.Throwable var14) {
               var10000 = var14;
               break label179;
            }

            try {
               throw (new IOException("closed")) as java.lang.Throwable;
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label179;
            }
         }

         var var36: Long;
         var var6: Byte = (byte)(if ((var36 = var9 - var7) == 0L) 0 else (if (var36 < 0L) -1 else 1));
         var var4: Byte;
         if (var9 == var7) {
            var4 = 4;
         } else {
            var4 = 0;
         }

         var var5: Int = var4;
         if (var1) {
            var5 = var4 or 1;
         }

         try {
            this.frameHeader(var2, (int)var7, 1, var5);
            this.sink.write(this.hpackBuffer, var7);
         } catch (java.lang.Throwable var12) {
            var10000 = var12;
            break label179;
         }

         if (var6 > 0) {
            try {
               this.writeContinuationFrames(var2, var9 - var7);
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label179;
            }
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   public fun maxDataLength(): Int {
      return this.maxFrameSize;
   }

   @Throws(java/io/IOException::class)
   public fun ping(ack: Boolean, payload1: Int, payload2: Int) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label37: {
         label32: {
            try {
               if (!this.closed) {
                  break label32;
               }
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label37;
            }

            try {
               throw (new IOException("closed")) as java.lang.Throwable;
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label37;
            }
         }

         var var4: Byte;
         if (var1) {
            var4 = 1;
         } else {
            var4 = 0;
         }

         try {
            this.frameHeader(0, 8, 6, var4);
            this.sink.writeInt(var2);
            this.sink.writeInt(var3);
            this.sink.flush();
         } catch (java.lang.Throwable var6) {
            var10000 = var6;
            break label37;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun pushPromise(streamId: Int, promisedStreamId: Int, requestHeaders: List<Header>) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label48: {
         var var5: Int;
         var var9: Long;
         label43: {
            try {
               if (!this.closed) {
                  this.hpackWriter.writeHeaders(var3);
                  var9 = this.hpackBuffer.size();
                  var5 = (int)Math.min((long)this.maxFrameSize - 4L, var9);
                  break label43;
               }
            } catch (java.lang.Throwable var14) {
               var10000 = var14;
               break label48;
            }

            try {
               throw (new IOException("closed")) as java.lang.Throwable;
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label48;
            }
         }

         var var7: Long = (long)var5;
         var var36: Long;
         var var6: Byte = (byte)(if ((var36 = var9 - (long)var5) == 0L) 0 else (if (var36 < 0L) -1 else 1));
         var var4: Byte;
         if (var9 == (long)var5) {
            var4 = 4;
         } else {
            var4 = 0;
         }

         try {
            this.frameHeader(var1, var5 + 4, 5, var4);
            this.sink.writeInt(var2 and Integer.MAX_VALUE);
            this.sink.write(this.hpackBuffer, var7);
         } catch (java.lang.Throwable var12) {
            var10000 = var12;
            break label48;
         }

         if (var6 > 0) {
            try {
               this.writeContinuationFrames(var1, var9 - var7);
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label48;
            }
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun rstStream(streamId: Int, errorCode: ErrorCode) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label44: {
         var var3: Boolean;
         label43: {
            label42: {
               label41: {
                  try {
                     if (this.closed) {
                        break label42;
                     }

                     if (var2.getHttpCode() != -1) {
                        break label41;
                     }
                  } catch (java.lang.Throwable var7) {
                     var10000 = var7;
                     break label44;
                  }

                  var3 = false;
                  break label43;
               }

               var3 = true;
               break label43;
            }

            try {
               throw (new IOException("closed")) as java.lang.Throwable;
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label44;
            }
         }

         label30:
         if (var3) {
            try {
               this.frameHeader(var1, 4, 3, 0);
               this.sink.writeInt(var2.getHttpCode());
               this.sink.flush();
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label30;
            }

            // $VF: monitorexit
            return;
         } else {
            label29:
            try {
               throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label29;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun settings(settings: Settings) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label70: {
         var var3: Int;
         label65: {
            try {
               if (!this.closed) {
                  var3 = var1.size();
                  break label65;
               }
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label70;
            }

            try {
               throw (new IOException("closed")) as java.lang.Throwable;
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label70;
            }
         }

         var var2: Int = 0;

         try {
            this.frameHeader(0, var3 * 6, 4, 0);
         } catch (java.lang.Throwable var6) {
            var10000 = var6;
            break label70;
         }

         while (true) {
            if (var2 >= 10) {
               try {
                  this.sink.flush();
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break;
               }

               // $VF: monitorexit
               return;
            }

            label72: {
               try {
                  if (!var1.isSet(var2)) {
                     break label72;
                  }
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break;
               }

               if (var2 != 4) {
                  if (var2 != 7) {
                     var3 = var2;
                  } else {
                     var3 = 4;
                  }
               } else {
                  var3 = 3;
               }

               try {
                  this.sink.writeShort(var3);
                  this.sink.writeInt(var1.get(var2));
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break;
               }
            }

            var2++;
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun windowUpdate(streamId: Int, windowSizeIncrement: Long) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label157: {
         label43: {
            try {
               if (!this.closed) {
                  break label43;
               }
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label157;
            }

            try {
               throw (new IOException("closed")) as java.lang.Throwable;
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label157;
            }
         }

         var var4: Boolean;
         if (var2 != 0L && var2 <= 2147483647L) {
            var4 = true;
         } else {
            var4 = false;
         }

         label35:
         if (var4) {
            try {
               this.frameHeader(var1, 4, 8, 0);
               this.sink.writeInt((int)var2);
               this.sink.flush();
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label35;
            }

            // $VF: monitorexit
            return;
         } else {
            label34:
            try {
               var var28: StringBuilder = new StringBuilder();
               var28.append("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ");
               var28.append(var2);
               throw (new IllegalArgumentException(var28.toString().toString())) as java.lang.Throwable;
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label34;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   companion object Companion private constructor() {
      private final val logger: Logger

   }
}
