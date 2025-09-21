package okhttp3.internal.ws

import java.io.Closeable
import java.io.IOException
import java.net.ProtocolException
import java.net.SocketTimeoutException
import java.util.ArrayDeque
import java.util.Random
import java.util.concurrent.TimeUnit
import okhttp3.Call
import okhttp3.Callback
import okhttp3.EventListener
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okhttp3.internal.Util
import okhttp3.internal.concurrent.Task
import okhttp3.internal.concurrent.TaskQueue
import okhttp3.internal.concurrent.TaskRunner
import okhttp3.internal.connection.Exchange
import okhttp3.internal.connection.RealCall
import okio.BufferedSink
import okio.BufferedSource
import okio.ByteString

class RealWebSocket(taskRunner: TaskRunner,
      originalRequest: Request,
      listener: WebSocketListener,
      random: Random,
      pingIntervalMillis: Long,
      extensions: WebSocketExtensions?,
      minimumDeflateSize: Long
   ) :
   WebSocket,
   WebSocketReader.FrameCallback {
   @JvmStatic
   private long CANCEL_AFTER_CLOSE_MILLIS = 60000L;
   @JvmStatic
   public RealWebSocket.Companion Companion = new RealWebSocket.Companion(null);
   @JvmStatic
   public long DEFAULT_MINIMUM_DEFLATE_SIZE = 1024L;
   @JvmStatic
   private long MAX_QUEUE_SIZE = 16777216L;
   @JvmStatic
   private java.util.List<Protocol> ONLY_HTTP1 = CollectionsKt.listOf(Protocol.HTTP_1_1);

   private final var awaitingPong: Boolean
   private final var call: Call?
   private final var enqueuedClose: Boolean
   private final var extensions: WebSocketExtensions?
   private final var failed: Boolean
   private final val key: String
   internal final val listener: WebSocketListener
   private final val messageAndCloseQueue: ArrayDeque<Any>
   private final var minimumDeflateSize: Long
   private final var name: String?
   private final val originalRequest: Request
   private final val pingIntervalMillis: Long
   private final val pongQueue: ArrayDeque<ByteString>
   private final var queueSize: Long
   private final val random: Random
   private final var reader: WebSocketReader?
   private final var receivedCloseCode: Int
   private final var receivedCloseReason: String?
   private final var receivedPingCount: Int
   private final var receivedPongCount: Int
   private final var sentPingCount: Int
   private final var streams: okhttp3.internal.ws.RealWebSocket.Streams?
   private final var taskQueue: TaskQueue
   private final var writer: WebSocketWriter?
   private final var writerTask: Task?

   init {
      this.originalRequest = var2;
      this.listener = var3;
      this.random = var4;
      this.pingIntervalMillis = var5;
      this.extensions = var7;
      this.minimumDeflateSize = var8;
      this.taskQueue = var1.newQueue();
      this.pongQueue = new ArrayDeque<>();
      this.messageAndCloseQueue = new ArrayDeque<>();
      this.receivedCloseCode = -1;
      if ("GET" == var2.method()) {
         var var12: ByteString.Companion = ByteString.Companion;
         var var11: ByteArray = new byte[16];
         var4.nextBytes(var11);
         this.key = ByteString.Companion.of$default(var12, var11, 0, 0, 3, null).base64();
      } else {
         var var10: StringBuilder = new StringBuilder();
         var10.append("Request must be GET: ");
         var10.append(var2.method());
         throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
      }
   }

   private fun WebSocketExtensions.isValid(): Boolean {
      if (var1.unknownValues) {
         return false;
      } else if (var1.clientMaxWindowBits != null) {
         return false;
      } else {
         if (var1.serverMaxWindowBits != null) {
            var var2: Int = var1.serverMaxWindowBits;
            if (8 > var2 || 15 < var2) {
               return false;
            }
         }

         return true;
      }
   }

   private fun runWriter() {
      if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
         var var2: StringBuilder = new StringBuilder();
         var2.append("Thread ");
         var var3: Thread = Thread.currentThread();
         var2.append(var3.getName());
         var2.append(" MUST hold lock on ");
         var2.append(this);
         throw (new AssertionError(var2.toString())) as java.lang.Throwable;
      } else {
         if (this.writerTask != null) {
            TaskQueue.schedule$default(this.taskQueue, this.writerTask, 0L, 2, null);
         }
      }
   }

   private fun send(data: ByteString, formatOpcode: Int): Boolean {
      label35: {
         synchronized (this){} // $VF: monitorenter 

         label32: {
            label31: {
               try {
                  if (!this.failed && !this.enqueuedClose) {
                     if (this.queueSize + (long)var1.size() > 16777216L) {
                        this.close(1001, null);
                        break label32;
                     }

                     this.queueSize = this.queueSize + (long)var1.size();
                     this.messageAndCloseQueue.add(new RealWebSocket.Message(var2, var1));
                     this.runWriter();
                     break label31;
                  }
               } catch (java.lang.Throwable var5) {
                  // $VF: monitorexit
               }

               // $VF: monitorexit
            }

            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/lang/InterruptedException::class)
   public fun awaitTermination(timeout: Long, timeUnit: TimeUnit) {
      this.taskQueue.idleLatch().await(var1, var3);
   }

   public override fun cancel() {
      var var1: Call = this.call;
      var1.cancel();
   }

   @Throws(java/io/IOException::class)
   internal fun checkUpgradeSuccess(response: Response, exchange: Exchange?) {
      if (var1.code() == 101) {
         var var3: java.lang.String = Response.header$default(var1, "Connection", null, 2, null);
         if (StringsKt.equals("Upgrade", var3, true)) {
            var3 = Response.header$default(var1, "Upgrade", null, 2, null);
            if (StringsKt.equals("websocket", var3, true)) {
               var var7: java.lang.String = Response.header$default(var1, "Sec-WebSocket-Accept", null, 2, null);
               var var11: ByteString.Companion = ByteString.Companion;
               var var4: StringBuilder = new StringBuilder();
               var4.append(this.key);
               var4.append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
               var3 = var11.encodeUtf8(var4.toString()).sha1().base64();
               if (!(var3 == var7 xor true)) {
                  if (var2 == null) {
                     throw (new ProtocolException("Web Socket exchange missing: bad interceptor?")) as java.lang.Throwable;
                  }
               } else {
                  var var9: StringBuilder = new StringBuilder();
                  var9.append("Expected 'Sec-WebSocket-Accept' header value '");
                  var9.append(var3);
                  var9.append("' but was '");
                  var9.append(var7);
                  var9.append('\'');
                  throw (new ProtocolException(var9.toString())) as java.lang.Throwable;
               }
            } else {
               var var6: StringBuilder = new StringBuilder();
               var6.append("Expected 'Upgrade' header value 'websocket' but was '");
               var6.append(var3);
               var6.append('\'');
               throw (new ProtocolException(var6.toString())) as java.lang.Throwable;
            }
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("Expected 'Connection' header value 'Upgrade' but was '");
            var5.append(var3);
            var5.append('\'');
            throw (new ProtocolException(var5.toString())) as java.lang.Throwable;
         }
      } else {
         var var8: StringBuilder = new StringBuilder();
         var8.append("Expected HTTP 101 response but was '");
         var8.append(var1.code());
         var8.append(' ');
         var8.append(var1.message());
         var8.append('\'');
         throw (new ProtocolException(var8.toString())) as java.lang.Throwable;
      }
   }

   public override fun close(code: Int, reason: String?): Boolean {
      return this.close(var1, var2, 60000L);
   }

   public fun close(code: Int, reason: String?, cancelAfterCloseMillis: Long): Boolean {
      synchronized (this){} // $VF: monitorenter 

      label58: {
         var var10000: java.lang.Throwable;
         label62: {
            var var6: ByteString;
            try {
               WebSocketProtocol.INSTANCE.validateCloseCode(var1);
               var6 = null as ByteString;
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label62;
            }

            if (var2 != null) {
               var var5: Boolean;
               label51: {
                  label50: {
                     try {
                        var6 = ByteString.Companion.encodeUtf8(var2);
                        if ((long)var6.size() <= 123L) {
                           break label50;
                        }
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label62;
                     }

                     var5 = false;
                     break label51;
                  }

                  var5 = true;
               }

               if (!var5) {
                  try {
                     var var41: StringBuilder = new StringBuilder();
                     var41.append("reason.size() > 123: ");
                     var41.append(var2);
                     throw (new IllegalArgumentException(var41.toString().toString())) as java.lang.Throwable;
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label62;
                  }
               }
            }

            try {
               if (this.failed || this.enqueuedClose) {
                  break label58;
               }
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label62;
            }

            try {
               this.enqueuedClose = true;
               this.messageAndCloseQueue.add(new RealWebSocket.Close(var1, var6, var3));
               this.runWriter();
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label62;
            }

            // $VF: monitorexit
            return true;
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return false;
   }

   public fun connect(client: OkHttpClient) {
      if (this.originalRequest.header("Sec-WebSocket-Extensions") != null) {
         this.failWebSocket(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
      } else {
         var var2: OkHttpClient = var1.newBuilder().eventListener(EventListener.NONE).protocols(ONLY_HTTP1).build();
         var var3: Request = this.originalRequest
            .newBuilder()
            .header("Upgrade", "websocket")
            .header("Connection", "Upgrade")
            .header("Sec-WebSocket-Key", this.key)
            .header("Sec-WebSocket-Version", "13")
            .header("Sec-WebSocket-Extensions", "permessage-deflate")
            .build();
         var var4: Call = new RealCall(var2, var3, true);
         this.call = var4;
         var4.enqueue(new Callback(this, var3) {
            final Request $request;
            final RealWebSocket this$0;

            {
               this.this$0 = var1;
               this.$request = var2;
            }

            @Override
            public void onFailure(Call var1, IOException var2) {
               this.this$0.failWebSocket(var2, null);
            }

            @Override
            public void onResponse(Call var1, Response var2) {
               var var3: Exchange = var2.exchange();

               try {
                  this.this$0.checkUpgradeSuccess$okhttp(var2, var3);
                  var7 = var3.newWebSocketStreams();
               } catch (IOException var6) {
                  if (var3 != null) {
                     var3.webSocketUpgradeFailed();
                  }

                  this.this$0.failWebSocket(var6, var2);
                  Util.closeQuietly(var2);
                  return;
               }

               var var8: WebSocketExtensions = WebSocketExtensions.Companion.parse(var2.headers());
               RealWebSocket.access$setExtensions$p(this.this$0, var8);
               if (!RealWebSocket.access$isValid(this.this$0, var8)) {
                  synchronized (this.this$0) {
                     RealWebSocket.access$getMessageAndCloseQueue$p(this.this$0).clear();
                     this.this$0.close(1010, "unexpected Sec-WebSocket-Extensions in response header");
                  }
               }

               try {
                  var var10: StringBuilder = new StringBuilder();
                  var10.append(Util.okHttpName);
                  var10.append(" WebSocket ");
                  var10.append(this.$request.url().redact());
                  this.this$0.initReaderAndWriter(var10.toString(), var7);
                  this.this$0.getListener$okhttp().onOpen(this.this$0, var2);
                  this.this$0.loopReader();
               } catch (Exception var4) {
                  this.this$0.failWebSocket(var4, null);
               }
            }
         });
      }
   }

   public fun failWebSocket(e: Exception, response: Response?) {
      label60: {
         synchronized (this){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label61: {
            var var3: Boolean;
            try {
               var3 = this.failed;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label61;
            }

            if (var3) {
               // $VF: monitorexit
               return;
            }

            var var4: WebSocketWriter;
            var var5: WebSocketReader;
            var var6: RealWebSocket.Streams;
            try {
               this.failed = true;
               var6 = this.streams;
               this.streams = null as RealWebSocket.Streams;
               var5 = this.reader;
               this.reader = null as WebSocketReader;
               var4 = this.writer;
               this.writer = null as WebSocketWriter;
               this.taskQueue.shutdown();
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label61;
            }

            // $VF: monitorexit

            try {
               this.listener.onFailure(this, var1, var2);
            } catch (java.lang.Throwable var8) {
               if (var6 != null) {
                  Util.closeQuietly(var6);
               }

               if (var5 != null) {
                  Util.closeQuietly(var5);
               }

               if (var4 != null) {
                  Util.closeQuietly(var4);
               }
            }

            if (var6 != null) {
               Util.closeQuietly(var6);
            }

            if (var5 != null) {
               Util.closeQuietly(var5);
            }

            if (var4 != null) {
               Util.closeQuietly(var4);
            }
         }

         // $VF: monitorexit
         throw var10000;
      }
   }

   @Throws(java/io/IOException::class)
   public fun initReaderAndWriter(name: String, streams: okhttp3.internal.ws.RealWebSocket.Streams) {
      label25: {
         var var5: WebSocketExtensions = this.extensions;
         synchronized (this){} // $VF: monitorenter 

         try {
            this.name = var1;
            this.streams = var2;
            this.writer = new WebSocketWriter(
               var2.getClient(), var2.getSink(), this.random, var5.perMessageDeflate, var5.noContextTakeover(var2.getClient()), this.minimumDeflateSize
            );
            this.writerTask = new RealWebSocket.WriterTask(this);
            if (this.pingIntervalMillis != 0L) {
               var var3: Long = TimeUnit.MILLISECONDS.toNanos(this.pingIntervalMillis);
               var var13: TaskQueue = this.taskQueue;
               var var7: StringBuilder = new StringBuilder();
               var7.append(var1);
               var7.append(" ping");
               var var8: java.lang.String = var7.toString();
               var13.schedule(new Task(var8, var8, var3, this, var1, var2, var5) {
                  final WebSocketExtensions $extensions$inlined;
                  final java.lang.String $name;
                  final java.lang.String $name$inlined;
                  final long $pingIntervalNanos$inlined;
                  final RealWebSocket.Streams $streams$inlined;
                  final RealWebSocket this$0;

                  {
                     super(var2, false, 2, null);
                     this.$name = var1;
                     this.$pingIntervalNanos$inlined = var3;
                     this.this$0 = var5;
                     this.$name$inlined = var6;
                     this.$streams$inlined = var7;
                     this.$extensions$inlined = var8;
                  }

                  @Override
                  public long runOnce() {
                     this.this$0.writePingFrame$okhttp();
                     return this.$pingIntervalNanos$inlined;
                  }
               }, var3);
            }

            if (this.messageAndCloseQueue.isEmpty() xor true) {
               this.runWriter();
            }
         } catch (java.lang.Throwable var9) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun loopReader() {
      while (this.receivedCloseCode == -1) {
         var var1: WebSocketReader = this.reader;
         var1.processNextFrame();
      }
   }

   public override fun onReadClose(code: Int, reason: String) {
      var var3: Boolean;
      if (var1 != -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         var var8: RealWebSocket.Streams = null as RealWebSocket.Streams;
         var var9: WebSocketReader = null as WebSocketReader;
         var var10: WebSocketWriter = null as WebSocketWriter;
         synchronized (this){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label109: {
            label108: {
               label107: {
                  try {
                     if (this.receivedCloseCode == -1) {
                        break label107;
                     }
                  } catch (java.lang.Throwable var18) {
                     var10000 = var18;
                     break label109;
                  }

                  var3 = false;
                  break label108;
               }

               var3 = true;
            }

            label101:
            if (var3) {
               try {
                  this.receivedCloseCode = var1;
                  this.receivedCloseReason = var2;
               } catch (java.lang.Throwable var16) {
                  var10000 = var16;
                  break label101;
               }

               var var7: RealWebSocket.Streams = var8;
               var var6: WebSocketReader = var9;
               var var5: WebSocketWriter = var10;

               label118: {
                  try {
                     if (!this.enqueuedClose) {
                        break label118;
                     }
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break label101;
                  }

                  var7 = var8;
                  var6 = var9;
                  var5 = var10;

                  try {
                     if (this.messageAndCloseQueue.isEmpty()) {
                        var7 = this.streams;
                        this.streams = null as RealWebSocket.Streams;
                        var6 = this.reader;
                        this.reader = null as WebSocketReader;
                        var5 = this.writer;
                        this.writer = null as WebSocketWriter;
                        this.taskQueue.shutdown();
                     }
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label101;
                  }
               }

               try {
                  ;
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label101;
               }

               // $VF: monitorexit

               label119: {
                  label120: {
                     try {
                        this.listener.onClosing(this, var1, var2);
                     } catch (java.lang.Throwable var12) {
                        var10000 = var12;
                        break label120;
                     }

                     if (var7 == null) {
                        break label119;
                     }

                     label75:
                     try {
                        this.listener.onClosed(this, var1, var2);
                        break label119;
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label75;
                     }
                  }

                  if (var7 != null) {
                     Util.closeQuietly(var7);
                  }

                  if (var6 != null) {
                     Util.closeQuietly(var6);
                  }

                  if (var5 != null) {
                     Util.closeQuietly(var5);
                  }

                  throw var10000;
               }

               if (var7 != null) {
                  Util.closeQuietly(var7);
               }

               if (var6 != null) {
                  Util.closeQuietly(var6);
               }

               if (var5 != null) {
                  Util.closeQuietly(var5);
               }

               return;
            } else {
               label100:
               try {
                  throw (new IllegalStateException("already closed".toString())) as java.lang.Throwable;
               } catch (java.lang.Throwable var17) {
                  var10000 = var17;
                  break label100;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      } else {
         throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public override fun onReadMessage(text: String) {
      this.listener.onMessage(this, var1);
   }

   @Throws(java/io/IOException::class)
   public override fun onReadMessage(bytes: ByteString) {
      this.listener.onMessage(this, var1);
   }

   public override fun onReadPing(payload: ByteString) {
      label28: {
         synchronized (this){} // $VF: monitorenter 

         label25: {
            try {
               if (!this.failed && (!this.enqueuedClose || !this.messageAndCloseQueue.isEmpty())) {
                  this.pongQueue.add(var1);
                  this.runWriter();
                  this.receivedPingCount++;
                  break label25;
               }
            } catch (java.lang.Throwable var2) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public override fun onReadPong(payload: ByteString) {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.receivedPongCount++;
            this.awaitingPong = false;
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun pong(payload: ByteString): Boolean {
      label28: {
         synchronized (this){} // $VF: monitorenter 

         label25: {
            try {
               if (!this.failed && (!this.enqueuedClose || !this.messageAndCloseQueue.isEmpty())) {
                  this.pongQueue.add(var1);
                  this.runWriter();
                  break label25;
               }
            } catch (java.lang.Throwable var2) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun processNextFrame(): Boolean {
      var var2: Boolean = false;

      var var1: Int;
      try {
         var var3: WebSocketReader = this.reader;
         var3.processNextFrame();
         var1 = this.receivedCloseCode;
      } catch (Exception var4) {
         this.failWebSocket(var4, null);
         return false;
      }

      if (var1 == -1) {
         var2 = true;
      }

      return var2;
   }

   public override fun queueSize(): Long {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Long = this.queueSize;
         } catch (java.lang.Throwable var4) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun receivedPingCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.receivedPingCount;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun receivedPongCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.receivedPongCount;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public override fun request(): Request {
      return this.originalRequest;
   }

   public override fun send(text: String): Boolean {
      return this.send(ByteString.Companion.encodeUtf8(var1), 1);
   }

   public override fun send(bytes: ByteString): Boolean {
      return this.send(var1, 2);
   }

   public fun sentPingCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.sentPingCount;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/lang/InterruptedException::class)
   public fun tearDown() {
      this.taskQueue.shutdown();
      this.taskQueue.idleLatch().await(10L, TimeUnit.SECONDS);
   }

   @Throws(java/io/IOException::class)
   internal fun writeOneFrame(): Boolean {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: new kotlin/jvm/internal/Ref$ObjectRef
      // 003: dup
      // 004: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 007: astore 12
      // 009: aload 12
      // 00b: aconst_null
      // 00c: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 00f: new kotlin/jvm/internal/Ref$IntRef
      // 012: dup
      // 013: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
      // 016: astore 5
      // 018: aload 5
      // 01a: bipush -1
      // 01b: putfield kotlin/jvm/internal/Ref$IntRef.element I
      // 01e: new kotlin/jvm/internal/Ref$ObjectRef
      // 021: dup
      // 022: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 025: astore 10
      // 027: aload 10
      // 029: aconst_null
      // 02a: checkcast java/lang/String
      // 02d: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 030: new kotlin/jvm/internal/Ref$ObjectRef
      // 033: dup
      // 034: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 037: astore 8
      // 039: aload 8
      // 03b: aconst_null
      // 03c: checkcast okhttp3/internal/ws/RealWebSocket$Streams
      // 03f: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 042: new kotlin/jvm/internal/Ref$ObjectRef
      // 045: dup
      // 046: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 049: astore 7
      // 04b: aload 7
      // 04d: aconst_null
      // 04e: checkcast okhttp3/internal/ws/WebSocketReader
      // 051: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 054: new kotlin/jvm/internal/Ref$ObjectRef
      // 057: dup
      // 058: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 05b: astore 6
      // 05d: aload 6
      // 05f: aconst_null
      // 060: checkcast okhttp3/internal/ws/WebSocketWriter
      // 063: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 066: aload 0
      // 067: monitorenter
      // 068: aload 0
      // 069: getfield okhttp3/internal/ws/RealWebSocket.failed Z
      // 06c: istore 4
      // 06e: iload 4
      // 070: ifeq 077
      // 073: aload 0
      // 074: monitorexit
      // 075: bipush 0
      // 076: ireturn
      // 077: aload 0
      // 078: getfield okhttp3/internal/ws/RealWebSocket.writer Lokhttp3/internal/ws/WebSocketWriter;
      // 07b: astore 9
      // 07d: aload 0
      // 07e: getfield okhttp3/internal/ws/RealWebSocket.pongQueue Ljava/util/ArrayDeque;
      // 081: invokevirtual java/util/ArrayDeque.poll ()Ljava/lang/Object;
      // 084: checkcast okio/ByteString
      // 087: astore 11
      // 089: aload 11
      // 08b: ifnonnull 193
      // 08e: aload 12
      // 090: aload 0
      // 091: getfield okhttp3/internal/ws/RealWebSocket.messageAndCloseQueue Ljava/util/ArrayDeque;
      // 094: invokevirtual java/util/ArrayDeque.poll ()Ljava/lang/Object;
      // 097: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 09a: aload 12
      // 09c: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 09f: instanceof okhttp3/internal/ws/RealWebSocket$Close
      // 0a2: ifeq 183
      // 0a5: aload 5
      // 0a7: aload 0
      // 0a8: getfield okhttp3/internal/ws/RealWebSocket.receivedCloseCode I
      // 0ab: putfield kotlin/jvm/internal/Ref$IntRef.element I
      // 0ae: aload 10
      // 0b0: aload 0
      // 0b1: getfield okhttp3/internal/ws/RealWebSocket.receivedCloseReason Ljava/lang/String;
      // 0b4: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 0b7: aload 5
      // 0b9: getfield kotlin/jvm/internal/Ref$IntRef.element I
      // 0bc: bipush -1
      // 0bd: if_icmpeq 0fd
      // 0c0: aload 8
      // 0c2: aload 0
      // 0c3: getfield okhttp3/internal/ws/RealWebSocket.streams Lokhttp3/internal/ws/RealWebSocket$Streams;
      // 0c6: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 0c9: aload 0
      // 0ca: aconst_null
      // 0cb: checkcast okhttp3/internal/ws/RealWebSocket$Streams
      // 0ce: putfield okhttp3/internal/ws/RealWebSocket.streams Lokhttp3/internal/ws/RealWebSocket$Streams;
      // 0d1: aload 7
      // 0d3: aload 0
      // 0d4: getfield okhttp3/internal/ws/RealWebSocket.reader Lokhttp3/internal/ws/WebSocketReader;
      // 0d7: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 0da: aload 0
      // 0db: aconst_null
      // 0dc: checkcast okhttp3/internal/ws/WebSocketReader
      // 0df: putfield okhttp3/internal/ws/RealWebSocket.reader Lokhttp3/internal/ws/WebSocketReader;
      // 0e2: aload 6
      // 0e4: aload 0
      // 0e5: getfield okhttp3/internal/ws/RealWebSocket.writer Lokhttp3/internal/ws/WebSocketWriter;
      // 0e8: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 0eb: aload 0
      // 0ec: aconst_null
      // 0ed: checkcast okhttp3/internal/ws/WebSocketWriter
      // 0f0: putfield okhttp3/internal/ws/RealWebSocket.writer Lokhttp3/internal/ws/WebSocketWriter;
      // 0f3: aload 0
      // 0f4: getfield okhttp3/internal/ws/RealWebSocket.taskQueue Lokhttp3/internal/concurrent/TaskQueue;
      // 0f7: invokevirtual okhttp3/internal/concurrent/TaskQueue.shutdown ()V
      // 0fa: goto 193
      // 0fd: aload 12
      // 0ff: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 102: astore 13
      // 104: aload 13
      // 106: ifnull 173
      // 109: aload 13
      // 10b: checkcast okhttp3/internal/ws/RealWebSocket$Close
      // 10e: invokevirtual okhttp3/internal/ws/RealWebSocket$Close.getCancelAfterCloseMillis ()J
      // 111: lstore 2
      // 112: aload 0
      // 113: getfield okhttp3/internal/ws/RealWebSocket.taskQueue Lokhttp3/internal/concurrent/TaskQueue;
      // 116: astore 13
      // 118: new java/lang/StringBuilder
      // 11b: astore 14
      // 11d: aload 14
      // 11f: invokespecial java/lang/StringBuilder.<init> ()V
      // 122: aload 14
      // 124: aload 0
      // 125: getfield okhttp3/internal/ws/RealWebSocket.name Ljava/lang/String;
      // 128: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12b: pop
      // 12c: aload 14
      // 12e: ldc_w " cancel"
      // 131: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 134: pop
      // 135: aload 14
      // 137: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 13a: astore 14
      // 13c: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 13f: lload 2
      // 140: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 143: lstore 2
      // 144: new okhttp3/internal/ws/RealWebSocket$writeOneFrame$$inlined$synchronized$lambda$1
      // 147: astore 15
      // 149: aload 15
      // 14b: aload 14
      // 14d: bipush 1
      // 14e: aload 14
      // 150: bipush 1
      // 151: aload 0
      // 152: aload 9
      // 154: aload 11
      // 156: aload 12
      // 158: aload 5
      // 15a: aload 10
      // 15c: aload 8
      // 15e: aload 7
      // 160: aload 6
      // 162: invokespecial okhttp3/internal/ws/RealWebSocket$writeOneFrame$$inlined$synchronized$lambda$1.<init> (Ljava/lang/String;ZLjava/lang/String;ZLokhttp3/internal/ws/RealWebSocket;Lokhttp3/internal/ws/WebSocketWriter;Lokio/ByteString;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V
      // 165: aload 13
      // 167: aload 15
      // 169: checkcast okhttp3/internal/concurrent/Task
      // 16c: lload 2
      // 16d: invokevirtual okhttp3/internal/concurrent/TaskQueue.schedule (Lokhttp3/internal/concurrent/Task;J)V
      // 170: goto 193
      // 173: new java/lang/NullPointerException
      // 176: astore 5
      // 178: aload 5
      // 17a: ldc_w "null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close"
      // 17d: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 180: aload 5
      // 182: athrow
      // 183: aload 12
      // 185: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 188: astore 13
      // 18a: aload 13
      // 18c: ifnonnull 193
      // 18f: aload 0
      // 190: monitorexit
      // 191: bipush 0
      // 192: ireturn
      // 193: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 196: astore 13
      // 198: aload 0
      // 199: monitorexit
      // 19a: aload 11
      // 19c: ifnull 1ae
      // 19f: aload 9
      // 1a1: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 1a4: aload 9
      // 1a6: aload 11
      // 1a8: invokevirtual okhttp3/internal/ws/WebSocketWriter.writePong (Lokio/ByteString;)V
      // 1ab: goto 27d
      // 1ae: aload 12
      // 1b0: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 1b3: instanceof okhttp3/internal/ws/RealWebSocket$Message
      // 1b6: ifeq 215
      // 1b9: aload 12
      // 1bb: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 1be: astore 5
      // 1c0: aload 5
      // 1c2: ifnull 205
      // 1c5: aload 5
      // 1c7: checkcast okhttp3/internal/ws/RealWebSocket$Message
      // 1ca: astore 5
      // 1cc: aload 9
      // 1ce: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 1d1: aload 9
      // 1d3: aload 5
      // 1d5: invokevirtual okhttp3/internal/ws/RealWebSocket$Message.getFormatOpcode ()I
      // 1d8: aload 5
      // 1da: invokevirtual okhttp3/internal/ws/RealWebSocket$Message.getData ()Lokio/ByteString;
      // 1dd: invokevirtual okhttp3/internal/ws/WebSocketWriter.writeMessageFrame (ILokio/ByteString;)V
      // 1e0: aload 0
      // 1e1: monitorenter
      // 1e2: aload 0
      // 1e3: aload 0
      // 1e4: getfield okhttp3/internal/ws/RealWebSocket.queueSize J
      // 1e7: aload 5
      // 1e9: invokevirtual okhttp3/internal/ws/RealWebSocket$Message.getData ()Lokio/ByteString;
      // 1ec: invokevirtual okio/ByteString.size ()I
      // 1ef: i2l
      // 1f0: lsub
      // 1f1: putfield okhttp3/internal/ws/RealWebSocket.queueSize J
      // 1f4: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 1f7: astore 5
      // 1f9: aload 0
      // 1fa: monitorexit
      // 1fb: goto 1ab
      // 1fe: astore 5
      // 200: aload 0
      // 201: monitorexit
      // 202: aload 5
      // 204: athrow
      // 205: new java/lang/NullPointerException
      // 208: astore 5
      // 20a: aload 5
      // 20c: ldc_w "null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Message"
      // 20f: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 212: aload 5
      // 214: athrow
      // 215: aload 12
      // 217: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 21a: instanceof okhttp3/internal/ws/RealWebSocket$Close
      // 21d: ifeq 2d9
      // 220: aload 12
      // 222: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 225: astore 11
      // 227: aload 11
      // 229: ifnull 2c9
      // 22c: aload 11
      // 22e: checkcast okhttp3/internal/ws/RealWebSocket$Close
      // 231: astore 11
      // 233: aload 9
      // 235: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 238: aload 9
      // 23a: aload 11
      // 23c: invokevirtual okhttp3/internal/ws/RealWebSocket$Close.getCode ()I
      // 23f: aload 11
      // 241: invokevirtual okhttp3/internal/ws/RealWebSocket$Close.getReason ()Lokio/ByteString;
      // 244: invokevirtual okhttp3/internal/ws/WebSocketWriter.writeClose (ILokio/ByteString;)V
      // 247: aload 8
      // 249: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 24c: checkcast okhttp3/internal/ws/RealWebSocket$Streams
      // 24f: ifnull 27d
      // 252: aload 0
      // 253: getfield okhttp3/internal/ws/RealWebSocket.listener Lokhttp3/WebSocketListener;
      // 256: astore 11
      // 258: aload 0
      // 259: checkcast okhttp3/WebSocket
      // 25c: astore 9
      // 25e: aload 5
      // 260: getfield kotlin/jvm/internal/Ref$IntRef.element I
      // 263: istore 1
      // 264: aload 10
      // 266: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 269: checkcast java/lang/String
      // 26c: astore 5
      // 26e: aload 5
      // 270: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 273: aload 11
      // 275: aload 9
      // 277: iload 1
      // 278: aload 5
      // 27a: invokevirtual okhttp3/WebSocketListener.onClosed (Lokhttp3/WebSocket;ILjava/lang/String;)V
      // 27d: aload 8
      // 27f: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 282: checkcast okhttp3/internal/ws/RealWebSocket$Streams
      // 285: astore 5
      // 287: aload 5
      // 289: ifnull 294
      // 28c: aload 5
      // 28e: checkcast java/io/Closeable
      // 291: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 294: aload 7
      // 296: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 299: checkcast okhttp3/internal/ws/WebSocketReader
      // 29c: astore 5
      // 29e: aload 5
      // 2a0: ifnull 2ab
      // 2a3: aload 5
      // 2a5: checkcast java/io/Closeable
      // 2a8: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 2ab: aload 6
      // 2ad: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 2b0: checkcast okhttp3/internal/ws/WebSocketWriter
      // 2b3: astore 5
      // 2b5: aload 5
      // 2b7: ifnull 2c2
      // 2ba: aload 5
      // 2bc: checkcast java/io/Closeable
      // 2bf: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 2c2: bipush 1
      // 2c3: ireturn
      // 2c4: astore 5
      // 2c6: goto 2f0
      // 2c9: new java/lang/NullPointerException
      // 2cc: astore 5
      // 2ce: aload 5
      // 2d0: ldc_w "null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close"
      // 2d3: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
      // 2d6: aload 5
      // 2d8: athrow
      // 2d9: new java/lang/AssertionError
      // 2dc: astore 5
      // 2de: aload 5
      // 2e0: invokespecial java/lang/AssertionError.<init> ()V
      // 2e3: aload 5
      // 2e5: checkcast java/lang/Throwable
      // 2e8: athrow
      // 2e9: astore 5
      // 2eb: goto 2f0
      // 2ee: astore 5
      // 2f0: aload 8
      // 2f2: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 2f5: checkcast okhttp3/internal/ws/RealWebSocket$Streams
      // 2f8: astore 8
      // 2fa: aload 8
      // 2fc: ifnull 307
      // 2ff: aload 8
      // 301: checkcast java/io/Closeable
      // 304: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 307: aload 7
      // 309: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 30c: checkcast okhttp3/internal/ws/WebSocketReader
      // 30f: astore 7
      // 311: aload 7
      // 313: ifnull 31e
      // 316: aload 7
      // 318: checkcast java/io/Closeable
      // 31b: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 31e: aload 6
      // 320: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 323: checkcast okhttp3/internal/ws/WebSocketWriter
      // 326: astore 6
      // 328: aload 6
      // 32a: ifnull 335
      // 32d: aload 6
      // 32f: checkcast java/io/Closeable
      // 332: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 335: aload 5
      // 337: athrow
      // 338: astore 5
      // 33a: aload 0
      // 33b: monitorexit
      // 33c: aload 5
      // 33e: athrow
   }

   internal fun writePingFrame() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label205: {
         var var2: Boolean;
         try {
            var2 = this.failed;
         } catch (java.lang.Throwable var9) {
            var10000 = var9;
            break label205;
         }

         if (var2) {
            // $VF: monitorexit
            return;
         }

         var var3: WebSocketWriter;
         try {
            var3 = this.writer;
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label205;
         }

         if (var3 == null) {
            // $VF: monitorexit
            return;
         }

         var var1: Int;
         label49: {
            try {
               if (this.awaitingPong) {
                  var1 = this.sentPingCount;
                  break label49;
               }
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label205;
            }

            var1 = -1;
         }

         try {
            this.sentPingCount++;
            this.awaitingPong = true;
         } catch (java.lang.Throwable var6) {
            var10000 = var6;
            break label205;
         }

         // $VF: monitorexit
         if (var1 != -1) {
            var var31: StringBuilder = new StringBuilder();
            var31.append("sent ping but didn't receive pong within ");
            var31.append(this.pingIntervalMillis);
            var31.append("ms (after ");
            var31.append(var1 - 1);
            var31.append(" successful ping/pongs)");
            this.failWebSocket(new SocketTimeoutException(var31.toString()), null);
            return;
         }

         try {
            var3.writePing(ByteString.EMPTY);
         } catch (IOException var5) {
            this.failWebSocket(var5, null);
         }

         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   internal class Close(code: Int, reason: ByteString?, cancelAfterCloseMillis: Long) {
      public final val cancelAfterCloseMillis: Long
      public final val code: Int
      public final val reason: ByteString?

      init {
         this.code = var1;
         this.reason = var2;
         this.cancelAfterCloseMillis = var3;
      }
   }

   companion object Companion private constructor() {
      private const val CANCEL_AFTER_CLOSE_MILLIS: Long
      public const val DEFAULT_MINIMUM_DEFLATE_SIZE: Long
      private const val MAX_QUEUE_SIZE: Long
      private final val ONLY_HTTP1: List<Protocol>

   }

   internal class Message(formatOpcode: Int, data: ByteString) {
      public final val data: ByteString
      public final val formatOpcode: Int

      init {
         this.formatOpcode = var1;
         this.data = var2;
      }
   }

   abstract class Streams : Closeable {
      public final val client: Boolean
      public final val sink: BufferedSink
      public final val source: BufferedSource

      open fun Streams(var1: Boolean, var2: BufferedSource, var3: BufferedSink) {
         this.client = var1;
         this.source = var2;
         this.sink = var3;
      }
   }

   private inner class WriterTask : Task {
      RealWebSocket this$0;

      init {
         this.this$0 = var1;
         var var2: StringBuilder = new StringBuilder();
         var2.append(RealWebSocket.access$getName$p(var1));
         var2.append(" writer");
         super(var2.toString(), false, 2, null);
      }

      public override fun runOnce(): Long {
         var var1: Boolean;
         try {
            var1 = this.this$0.writeOneFrame$okhttp();
         } catch (IOException var3) {
            this.this$0.failWebSocket(var3, null);
            return -1L;
         }

         return if (var1) 0L else -1L;
      }
   }
}
