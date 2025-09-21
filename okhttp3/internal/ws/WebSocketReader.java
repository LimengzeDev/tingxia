package okhttp3.internal.ws

import java.io.Closeable
import java.io.IOException
import java.net.ProtocolException
import okhttp3.internal.Util
import okio.Buffer
import okio.BufferedSource
import okio.ByteString
import okio.Buffer.UnsafeCursor

class WebSocketReader(isClient: Boolean,
      source: BufferedSource,
      frameCallback: okhttp3.internal.ws.WebSocketReader.FrameCallback,
      perMessageDeflate: Boolean,
      noContextTakeover: Boolean
   ) :
   Closeable {
   private final var closed: Boolean
   private final val controlFrameBuffer: Buffer
   private final val frameCallback: okhttp3.internal.ws.WebSocketReader.FrameCallback
   private final var frameLength: Long
   private final val isClient: Boolean
   private final var isControlFrame: Boolean
   private final var isFinalFrame: Boolean
   private final val maskCursor: UnsafeCursor?
   private final val maskKey: ByteArray?
   private final val messageFrameBuffer: Buffer
   private final var messageInflater: MessageInflater?
   private final val noContextTakeover: Boolean
   private final var opcode: Int
   private final val perMessageDeflate: Boolean
   private final var readingCompressedMessage: Boolean
   public final val source: BufferedSource

   init {
      this.isClient = var1;
      this.source = var2;
      this.frameCallback = var3;
      this.perMessageDeflate = var4;
      this.noContextTakeover = var5;
      this.controlFrameBuffer = new Buffer();
      this.messageFrameBuffer = new Buffer();
      var var6: ByteArray;
      if (var1) {
         var6 = null;
      } else {
         var6 = new byte[4];
      }

      this.maskKey = var6;
      var var7: Buffer.UnsafeCursor;
      if (var1) {
         var7 = null;
      } else {
         var7 = new Buffer.UnsafeCursor();
      }

      this.maskCursor = var7;
   }

   @Throws(java/io/IOException::class)
   private fun readControlFrame() {
      if (this.frameLength > 0L) {
         this.source.readFully(this.controlFrameBuffer, this.frameLength);
         if (!this.isClient) {
            var var5: Buffer = this.controlFrameBuffer;
            var var4: Buffer.UnsafeCursor = this.maskCursor;
            var5.readAndWriteUnsafe(var4);
            this.maskCursor.seek(0L);
            var var11: WebSocketProtocol = WebSocketProtocol.INSTANCE;
            var4 = this.maskCursor;
            var var6: ByteArray = this.maskKey;
            var11.toggleMask(var4, var6);
            this.maskCursor.close();
         }
      }

      switch (this.opcode) {
         case 8:
            var var1: Short = 1005;
            var var7: Long = this.controlFrameBuffer.size();
            if (var7 == 1L) {
               throw (new ProtocolException("Malformed close payload length of 1.")) as java.lang.Throwable;
            }

            var var10: java.lang.String;
            if (var7 != 0L) {
               var1 = this.controlFrameBuffer.readShort();
               var10 = this.controlFrameBuffer.readUtf8();
               var var12: java.lang.String = WebSocketProtocol.INSTANCE.closeCodeExceptionMessage(var1);
               if (var12 != null) {
                  throw (new ProtocolException(var12)) as java.lang.Throwable;
               }
            } else {
               var10 = "";
            }

            this.frameCallback.onReadClose(var1, var10);
            this.closed = true;
            break;
         case 9:
            this.frameCallback.onReadPing(this.controlFrameBuffer.readByteString());
            break;
         case 10:
            this.frameCallback.onReadPong(this.controlFrameBuffer.readByteString());
            break;
         default:
            var var9: StringBuilder = new StringBuilder();
            var9.append("Unknown control opcode: ");
            var9.append(Util.toHexString(this.opcode));
            throw (new ProtocolException(var9.toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class, java/net/ProtocolException::class)
   private fun readHeader() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield okhttp3/internal/ws/WebSocketReader.closed Z
      // 004: ifne 251
      // 007: aload 0
      // 008: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 00b: invokeinterface okio/BufferedSource.timeout ()Lokio/Timeout; 1
      // 010: invokevirtual okio/Timeout.timeoutNanos ()J
      // 013: lstore 7
      // 015: aload 0
      // 016: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 019: invokeinterface okio/BufferedSource.timeout ()Lokio/Timeout; 1
      // 01e: invokevirtual okio/Timeout.clearTimeout ()Lokio/Timeout;
      // 021: pop
      // 022: aload 0
      // 023: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 026: invokeinterface okio/BufferedSource.readByte ()B 1
      // 02b: sipush 255
      // 02e: invokestatic okhttp3/internal/Util.and (BI)I
      // 031: istore 2
      // 032: aload 0
      // 033: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 036: invokeinterface okio/BufferedSource.timeout ()Lokio/Timeout; 1
      // 03b: lload 7
      // 03d: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 040: invokevirtual okio/Timeout.timeout (JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;
      // 043: pop
      // 044: iload 2
      // 045: bipush 15
      // 047: iand
      // 048: istore 3
      // 049: aload 0
      // 04a: iload 3
      // 04b: putfield okhttp3/internal/ws/WebSocketReader.opcode I
      // 04e: bipush 0
      // 04f: istore 6
      // 051: iload 2
      // 052: sipush 128
      // 055: iand
      // 056: ifeq 05f
      // 059: bipush 1
      // 05a: istore 4
      // 05c: goto 062
      // 05f: bipush 0
      // 060: istore 4
      // 062: aload 0
      // 063: iload 4
      // 065: putfield okhttp3/internal/ws/WebSocketReader.isFinalFrame Z
      // 068: iload 2
      // 069: bipush 8
      // 06b: iand
      // 06c: ifeq 075
      // 06f: bipush 1
      // 070: istore 5
      // 072: goto 078
      // 075: bipush 0
      // 076: istore 5
      // 078: aload 0
      // 079: iload 5
      // 07b: putfield okhttp3/internal/ws/WebSocketReader.isControlFrame Z
      // 07e: iload 5
      // 080: ifeq 098
      // 083: iload 4
      // 085: ifeq 08b
      // 088: goto 098
      // 08b: new java/net/ProtocolException
      // 08e: dup
      // 08f: ldc "Control frames must be final."
      // 091: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 094: checkcast java/lang/Throwable
      // 097: athrow
      // 098: iload 2
      // 099: bipush 64
      // 09b: iand
      // 09c: ifeq 0a4
      // 09f: bipush 1
      // 0a0: istore 1
      // 0a1: goto 0a6
      // 0a4: bipush 0
      // 0a5: istore 1
      // 0a6: iload 3
      // 0a7: bipush 1
      // 0a8: if_icmpeq 0c4
      // 0ab: iload 3
      // 0ac: bipush 2
      // 0ad: if_icmpeq 0c4
      // 0b0: iload 1
      // 0b1: ifne 0b7
      // 0b4: goto 0eb
      // 0b7: new java/net/ProtocolException
      // 0ba: dup
      // 0bb: ldc "Unexpected rsv1 flag"
      // 0bd: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 0c0: checkcast java/lang/Throwable
      // 0c3: athrow
      // 0c4: iload 1
      // 0c5: ifeq 0e2
      // 0c8: aload 0
      // 0c9: getfield okhttp3/internal/ws/WebSocketReader.perMessageDeflate Z
      // 0cc: ifeq 0d5
      // 0cf: bipush 1
      // 0d0: istore 4
      // 0d2: goto 0e5
      // 0d5: new java/net/ProtocolException
      // 0d8: dup
      // 0d9: ldc "Unexpected rsv1 flag"
      // 0db: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 0de: checkcast java/lang/Throwable
      // 0e1: athrow
      // 0e2: bipush 0
      // 0e3: istore 4
      // 0e5: aload 0
      // 0e6: iload 4
      // 0e8: putfield okhttp3/internal/ws/WebSocketReader.readingCompressedMessage Z
      // 0eb: iload 2
      // 0ec: bipush 32
      // 0ee: iand
      // 0ef: ifeq 0f7
      // 0f2: bipush 1
      // 0f3: istore 1
      // 0f4: goto 0f9
      // 0f7: bipush 0
      // 0f8: istore 1
      // 0f9: iload 1
      // 0fa: ifne 22c
      // 0fd: iload 2
      // 0fe: bipush 16
      // 100: iand
      // 101: ifeq 109
      // 104: bipush 1
      // 105: istore 1
      // 106: goto 10b
      // 109: bipush 0
      // 10a: istore 1
      // 10b: iload 1
      // 10c: ifne 21e
      // 10f: aload 0
      // 110: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 113: invokeinterface okio/BufferedSource.readByte ()B 1
      // 118: sipush 255
      // 11b: invokestatic okhttp3/internal/Util.and (BI)I
      // 11e: istore 1
      // 11f: iload 6
      // 121: istore 4
      // 123: iload 1
      // 124: sipush 128
      // 127: iand
      // 128: ifeq 12e
      // 12b: bipush 1
      // 12c: istore 4
      // 12e: iload 4
      // 130: aload 0
      // 131: getfield okhttp3/internal/ws/WebSocketReader.isClient Z
      // 134: if_icmpne 156
      // 137: aload 0
      // 138: getfield okhttp3/internal/ws/WebSocketReader.isClient Z
      // 13b: ifeq 145
      // 13e: ldc "Server-sent frames must not be masked."
      // 140: astore 9
      // 142: goto 149
      // 145: ldc "Client-sent frames must be masked."
      // 147: astore 9
      // 149: new java/net/ProtocolException
      // 14c: dup
      // 14d: aload 9
      // 14f: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 152: checkcast java/lang/Throwable
      // 155: athrow
      // 156: iload 1
      // 157: bipush 127
      // 159: iand
      // 15a: i2l
      // 15b: lstore 7
      // 15d: aload 0
      // 15e: lload 7
      // 160: putfield okhttp3/internal/ws/WebSocketReader.frameLength J
      // 163: lload 7
      // 165: bipush 126
      // 167: i2l
      // 168: lcmp
      // 169: ifne 182
      // 16c: aload 0
      // 16d: aload 0
      // 16e: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 171: invokeinterface okio/BufferedSource.readShort ()S 1
      // 176: ldc 65535
      // 178: invokestatic okhttp3/internal/Util.and (SI)I
      // 17b: i2l
      // 17c: putfield okhttp3/internal/ws/WebSocketReader.frameLength J
      // 17f: goto 1dc
      // 182: lload 7
      // 184: bipush 127
      // 186: i2l
      // 187: lcmp
      // 188: ifne 1dc
      // 18b: aload 0
      // 18c: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 18f: invokeinterface okio/BufferedSource.readLong ()J 1
      // 194: lstore 7
      // 196: aload 0
      // 197: lload 7
      // 199: putfield okhttp3/internal/ws/WebSocketReader.frameLength J
      // 19c: lload 7
      // 19e: lconst_0
      // 19f: lcmp
      // 1a0: iflt 1a6
      // 1a3: goto 1dc
      // 1a6: new java/lang/StringBuilder
      // 1a9: dup
      // 1aa: invokespecial java/lang/StringBuilder.<init> ()V
      // 1ad: astore 9
      // 1af: aload 9
      // 1b1: ldc "Frame length 0x"
      // 1b3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1b6: pop
      // 1b7: aload 9
      // 1b9: aload 0
      // 1ba: getfield okhttp3/internal/ws/WebSocketReader.frameLength J
      // 1bd: invokestatic okhttp3/internal/Util.toHexString (J)Ljava/lang/String;
      // 1c0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1c3: pop
      // 1c4: aload 9
      // 1c6: ldc " > 0x7FFFFFFFFFFFFFFF"
      // 1c8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1cb: pop
      // 1cc: new java/net/ProtocolException
      // 1cf: dup
      // 1d0: aload 9
      // 1d2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1d5: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 1d8: checkcast java/lang/Throwable
      // 1db: athrow
      // 1dc: aload 0
      // 1dd: getfield okhttp3/internal/ws/WebSocketReader.isControlFrame Z
      // 1e0: ifeq 1fe
      // 1e3: aload 0
      // 1e4: getfield okhttp3/internal/ws/WebSocketReader.frameLength J
      // 1e7: ldc2_w 125
      // 1ea: lcmp
      // 1eb: ifgt 1f1
      // 1ee: goto 1fe
      // 1f1: new java/net/ProtocolException
      // 1f4: dup
      // 1f5: ldc "Control frame must be less than 125B."
      // 1f7: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 1fa: checkcast java/lang/Throwable
      // 1fd: athrow
      // 1fe: iload 4
      // 200: ifeq 21d
      // 203: aload 0
      // 204: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 207: astore 9
      // 209: aload 0
      // 20a: getfield okhttp3/internal/ws/WebSocketReader.maskKey [B
      // 20d: astore 10
      // 20f: aload 10
      // 211: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 214: aload 9
      // 216: aload 10
      // 218: invokeinterface okio/BufferedSource.readFully ([B)V 2
      // 21d: return
      // 21e: new java/net/ProtocolException
      // 221: dup
      // 222: ldc_w "Unexpected rsv3 flag"
      // 225: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 228: checkcast java/lang/Throwable
      // 22b: athrow
      // 22c: new java/net/ProtocolException
      // 22f: dup
      // 230: ldc_w "Unexpected rsv2 flag"
      // 233: invokespecial java/net/ProtocolException.<init> (Ljava/lang/String;)V
      // 236: checkcast java/lang/Throwable
      // 239: athrow
      // 23a: astore 9
      // 23c: aload 0
      // 23d: getfield okhttp3/internal/ws/WebSocketReader.source Lokio/BufferedSource;
      // 240: invokeinterface okio/BufferedSource.timeout ()Lokio/Timeout; 1
      // 245: lload 7
      // 247: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 24a: invokevirtual okio/Timeout.timeout (JLjava/util/concurrent/TimeUnit;)Lokio/Timeout;
      // 24d: pop
      // 24e: aload 9
      // 250: athrow
      // 251: new java/io/IOException
      // 254: dup
      // 255: ldc_w "closed"
      // 258: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 25b: checkcast java/lang/Throwable
      // 25e: athrow
   }

   @Throws(java/io/IOException::class)
   private fun readMessage() {
      while (!this.closed) {
         if (this.frameLength > 0L) {
            this.source.readFully(this.messageFrameBuffer, this.frameLength);
            if (!this.isClient) {
               var var4: Buffer = this.messageFrameBuffer;
               var var3: Buffer.UnsafeCursor = this.maskCursor;
               var4.readAndWriteUnsafe(var3);
               this.maskCursor.seek(this.messageFrameBuffer.size() - this.frameLength);
               var var6: WebSocketProtocol = WebSocketProtocol.INSTANCE;
               var var5: Buffer.UnsafeCursor = this.maskCursor;
               var var8: ByteArray = this.maskKey;
               var6.toggleMask(var5, var8);
               this.maskCursor.close();
            }
         }

         if (this.isFinalFrame) {
            return;
         }

         this.readUntilNonControlFrame();
         if (this.opcode != 0) {
            var var7: StringBuilder = new StringBuilder();
            var7.append("Expected continuation opcode. Got: ");
            var7.append(Util.toHexString(this.opcode));
            throw (new ProtocolException(var7.toString())) as java.lang.Throwable;
         }
      }

      throw (new IOException("closed")) as java.lang.Throwable;
   }

   @Throws(java/io/IOException::class)
   private fun readMessageFrame() {
      var var1: Int = this.opcode;
      if (this.opcode != 1 && this.opcode != 2) {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Unknown opcode: ");
         var3.append(Util.toHexString(var1));
         throw (new ProtocolException(var3.toString())) as java.lang.Throwable;
      } else {
         this.readMessage();
         if (this.readingCompressedMessage) {
            var var2: MessageInflater = this.messageInflater;
            if (this.messageInflater == null) {
               var2 = new MessageInflater(this.noContextTakeover);
               this.messageInflater = var2;
            }

            var2.inflate(this.messageFrameBuffer);
         }

         if (var1 == 1) {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.readUtf8());
         } else {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.readByteString());
         }
      }
   }

   @Throws(java/io/IOException::class)
   private fun readUntilNonControlFrame() {
      while (!this.closed) {
         this.readHeader();
         if (this.isControlFrame) {
            this.readControlFrame();
            continue;
         }
         break;
      }
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      if (this.messageInflater != null) {
         this.messageInflater.close();
      }
   }

   @Throws(java/io/IOException::class)
   public fun processNextFrame() {
      this.readHeader();
      if (this.isControlFrame) {
         this.readControlFrame();
      } else {
         this.readMessageFrame();
      }
   }

   interface FrameCallback {
      public abstract fun onReadClose(code: Int, reason: String) {
      }

      @Throws(java/io/IOException::class)
      public abstract fun onReadMessage(text: String) {
      }

      @Throws(java/io/IOException::class)
      public abstract fun onReadMessage(bytes: ByteString) {
      }

      public abstract fun onReadPing(payload: ByteString) {
      }

      public abstract fun onReadPong(payload: ByteString) {
      }
   }
}
