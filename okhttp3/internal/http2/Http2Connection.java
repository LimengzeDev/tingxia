package okhttp3.internal.http2

import java.io.Closeable
import java.io.IOException
import java.net.Socket
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import java.util.concurrent.TimeUnit
import kotlin.jvm.functions.Function0
import okhttp3.internal.Util
import okhttp3.internal.concurrent.Task
import okhttp3.internal.concurrent.TaskQueue
import okhttp3.internal.concurrent.TaskRunner
import okhttp3.internal.platform.Platform
import okio.Buffer
import okio.BufferedSink
import okio.BufferedSource
import okio.ByteString

class Http2Connection internal constructor(builder: okhttp3.internal.http2.Http2Connection.Builder) : Closeable {
   @JvmStatic
   public int AWAIT_PING = 3;
   @JvmStatic
   public Http2Connection.Companion Companion = new Http2Connection.Companion(null);
   @JvmStatic
   private Settings DEFAULT_SETTINGS;
   @JvmStatic
   public int DEGRADED_PING = 2;
   @JvmStatic
   public int DEGRADED_PONG_TIMEOUT_NS = 1000000000;
   @JvmStatic
   public int INTERVAL_PING = 1;
   @JvmStatic
   public int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;

   private final var awaitPingsSent: Long
   private final var awaitPongsReceived: Long
   internal final val client: Boolean
   internal final val connectionName: String
   private final val currentPushRequests: MutableSet<Int>
   private final var degradedPingsSent: Long
   private final var degradedPongDeadlineNs: Long
   private final var degradedPongsReceived: Long
   private final var intervalPingsSent: Long
   private final var intervalPongsReceived: Long
   private final var isShutdown: Boolean
   internal final var lastGoodStreamId: Int
   internal final val listener: okhttp3.internal.http2.Http2Connection.Listener
   internal final var nextStreamId: Int
   public final val okHttpSettings: Settings
   public final var peerSettings: Settings
      internal set
   private final val pushObserver: PushObserver
   private final val pushQueue: TaskQueue
   public final var readBytesAcknowledged: Long
      private set
   public final var readBytesTotal: Long
      private set
   public final val readerRunnable: okhttp3.internal.http2.Http2Connection.ReaderRunnable
   private final val settingsListenerQueue: TaskQueue
   internal final val socket: Socket
   internal final val streams: MutableMap<Int, Http2Stream>
   private final val taskRunner: TaskRunner
   public final var writeBytesMaximum: Long
      private set
   public final var writeBytesTotal: Long
      private set
   public final val writer: Http2Writer
   private final val writerQueue: TaskQueue

   @JvmStatic
   fun {
      var var0: Settings = new Settings();
      var0.set(7, 65535);
      var0.set(5, 16384);
      DEFAULT_SETTINGS = var0;
   }

   init {
      var var5: Boolean = var1.getClient$okhttp();
      this.client = var5;
      this.listener = var1.getListener$okhttp();
      this.streams = new LinkedHashMap<>();
      var var7: java.lang.String = var1.getConnectionName$okhttp();
      this.connectionName = var7;
      var var2: Byte;
      if (var1.getClient$okhttp()) {
         var2 = 3;
      } else {
         var2 = 2;
      }

      this.nextStreamId = var2;
      var var8: TaskRunner = var1.getTaskRunner$okhttp();
      this.taskRunner = var8;
      var var6: TaskQueue = var8.newQueue();
      this.writerQueue = var6;
      this.pushQueue = var8.newQueue();
      this.settingsListenerQueue = var8.newQueue();
      this.pushObserver = var1.getPushObserver$okhttp();
      var var9: Settings = new Settings();
      if (var1.getClient$okhttp()) {
         var9.set(7, 16777216);
      }

      this.okHttpSettings = var9;
      var var13: Settings = DEFAULT_SETTINGS;
      this.peerSettings = DEFAULT_SETTINGS;
      this.writeBytesMaximum = (long)var13.getInitialWindowSize();
      this.socket = var1.getSocket$okhttp();
      this.writer = new Http2Writer(var1.getSink$okhttp(), var5);
      this.readerRunnable = new Http2Connection.ReaderRunnable(this, new Http2Reader(var1.getSource$okhttp(), var5));
      this.currentPushRequests = new LinkedHashSet<>();
      if (var1.getPingIntervalMillis$okhttp() != 0) {
         var var3: Long = TimeUnit.MILLISECONDS.toNanos((long)var1.getPingIntervalMillis$okhttp());
         var var10: StringBuilder = new StringBuilder();
         var10.append(var7);
         var10.append(" ping");
         var var11: java.lang.String = var10.toString();
         var6.schedule(
            new Task(var11, var11, this, var3) {
               final java.lang.String $name;
               final long $pingIntervalNanos$inlined;
               final Http2Connection this$0;

               {
                  super(var2, false, 2, null);
                  this.$name = var1;
                  this.this$0 = var3;
                  this.$pingIntervalNanos$inlined = var4;
               }

               @Override
               public long runOnce() {
                  // $VF: Couldn't be decompiled
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
                  //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:64)
                  //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:70)
                  //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:266)
                  //   at java.base/java.util.Objects.checkIndex(Objects.java:359)
                  //   at java.base/java.util.ArrayList.remove(ArrayList.java:504)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:279)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
                  //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
                  //
                  // Bytecode:
                  // 00: aload 0
                  // 01: getfield okhttp3/internal/http2/Http2Connection$$special$$inlined$schedule$1.this$0 Lokhttp3/internal/http2/Http2Connection;
                  // 04: astore 4
                  // 06: aload 4
                  // 08: monitorenter
                  // 09: aload 0
                  // 0a: getfield okhttp3/internal/http2/Http2Connection$$special$$inlined$schedule$1.this$0 Lokhttp3/internal/http2/Http2Connection;
                  // 0d: invokestatic okhttp3/internal/http2/Http2Connection.access$getIntervalPongsReceived$p (Lokhttp3/internal/http2/Http2Connection;)J
                  // 10: aload 0
                  // 11: getfield okhttp3/internal/http2/Http2Connection$$special$$inlined$schedule$1.this$0 Lokhttp3/internal/http2/Http2Connection;
                  // 14: invokestatic okhttp3/internal/http2/Http2Connection.access$getIntervalPingsSent$p (Lokhttp3/internal/http2/Http2Connection;)J
                  // 17: lcmp
                  // 18: ifge 20
                  // 1b: bipush 1
                  // 1c: istore 1
                  // 1d: goto 34
                  // 20: aload 0
                  // 21: getfield okhttp3/internal/http2/Http2Connection$$special$$inlined$schedule$1.this$0 Lokhttp3/internal/http2/Http2Connection;
                  // 24: astore 5
                  // 26: aload 5
                  // 28: aload 5
                  // 2a: invokestatic okhttp3/internal/http2/Http2Connection.access$getIntervalPingsSent$p (Lokhttp3/internal/http2/Http2Connection;)J
                  // 2d: lconst_1
                  // 2e: ladd
                  // 2f: invokestatic okhttp3/internal/http2/Http2Connection.access$setIntervalPingsSent$p (Lokhttp3/internal/http2/Http2Connection;J)V
                  // 32: bipush 0
                  // 33: istore 1
                  // 34: aload 4
                  // 36: monitorexit
                  // 37: iload 1
                  // 38: ifeq 4a
                  // 3b: aload 0
                  // 3c: getfield okhttp3/internal/http2/Http2Connection$$special$$inlined$schedule$1.this$0 Lokhttp3/internal/http2/Http2Connection;
                  // 3f: aconst_null
                  // 40: invokestatic okhttp3/internal/http2/Http2Connection.access$failConnection (Lokhttp3/internal/http2/Http2Connection;Ljava/io/IOException;)V
                  // 43: ldc2_w -1
                  // 46: lstore 2
                  // 47: goto 59
                  // 4a: aload 0
                  // 4b: getfield okhttp3/internal/http2/Http2Connection$$special$$inlined$schedule$1.this$0 Lokhttp3/internal/http2/Http2Connection;
                  // 4e: bipush 0
                  // 4f: bipush 1
                  // 50: bipush 0
                  // 51: invokevirtual okhttp3/internal/http2/Http2Connection.writePing (ZII)V
                  // 54: aload 0
                  // 55: getfield okhttp3/internal/http2/Http2Connection$$special$$inlined$schedule$1.$pingIntervalNanos$inlined J
                  // 58: lstore 2
                  // 59: lload 2
                  // 5a: lreturn
                  // 5b: astore 5
                  // 5d: aload 4
                  // 5f: monitorexit
                  // 60: aload 5
                  // 62: athrow
               }
            },
            var3
         );
      }
   }

   private fun failConnection(e: IOException?) {
      this.close$okhttp(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR, var1);
   }

   @Throws(java/io/IOException::class)
   private fun newStream(associatedStreamId: Int, requestHeaders: List<Header>, out: Boolean): Http2Stream {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 00: iload 3
      // 01: bipush 1
      // 02: ixor
      // 03: istore 6
      // 05: aload 0
      // 06: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 09: astore 7
      // 0b: aload 7
      // 0d: monitorenter
      // 0e: aload 0
      // 0f: monitorenter
      // 10: aload 0
      // 11: getfield okhttp3/internal/http2/Http2Connection.nextStreamId I
      // 14: ldc_w 1073741823
      // 17: if_icmple 21
      // 1a: aload 0
      // 1b: getstatic okhttp3/internal/http2/ErrorCode.REFUSED_STREAM Lokhttp3/internal/http2/ErrorCode;
      // 1e: invokevirtual okhttp3/internal/http2/Http2Connection.shutdown (Lokhttp3/internal/http2/ErrorCode;)V
      // 21: aload 0
      // 22: getfield okhttp3/internal/http2/Http2Connection.isShutdown Z
      // 25: ifne e1
      // 28: aload 0
      // 29: getfield okhttp3/internal/http2/Http2Connection.nextStreamId I
      // 2c: istore 5
      // 2e: aload 0
      // 2f: iload 5
      // 31: bipush 2
      // 32: iadd
      // 33: putfield okhttp3/internal/http2/Http2Connection.nextStreamId I
      // 36: new okhttp3/internal/http2/Http2Stream
      // 39: astore 8
      // 3b: aload 8
      // 3d: iload 5
      // 3f: aload 0
      // 40: iload 6
      // 42: bipush 0
      // 43: aconst_null
      // 44: invokespecial okhttp3/internal/http2/Http2Stream.<init> (ILokhttp3/internal/http2/Http2Connection;ZZLokhttp3/Headers;)V
      // 47: iload 3
      // 48: ifeq 6e
      // 4b: aload 0
      // 4c: getfield okhttp3/internal/http2/Http2Connection.writeBytesTotal J
      // 4f: aload 0
      // 50: getfield okhttp3/internal/http2/Http2Connection.writeBytesMaximum J
      // 53: lcmp
      // 54: ifge 6e
      // 57: aload 8
      // 59: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteBytesTotal ()J
      // 5c: aload 8
      // 5e: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteBytesMaximum ()J
      // 61: lcmp
      // 62: iflt 68
      // 65: goto 6e
      // 68: bipush 0
      // 69: istore 4
      // 6b: goto 71
      // 6e: bipush 1
      // 6f: istore 4
      // 71: aload 8
      // 73: invokevirtual okhttp3/internal/http2/Http2Stream.isOpen ()Z
      // 76: ifeq 8a
      // 79: aload 0
      // 7a: getfield okhttp3/internal/http2/Http2Connection.streams Ljava/util/Map;
      // 7d: iload 5
      // 7f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 82: aload 8
      // 84: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 89: pop
      // 8a: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 8d: astore 9
      // 8f: aload 0
      // 90: monitorexit
      // 91: iload 1
      // 92: ifne a4
      // 95: aload 0
      // 96: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 99: iload 6
      // 9b: iload 5
      // 9d: aload 2
      // 9e: invokevirtual okhttp3/internal/http2/Http2Writer.headers (ZILjava/util/List;)V
      // a1: goto b8
      // a4: bipush 1
      // a5: aload 0
      // a6: getfield okhttp3/internal/http2/Http2Connection.client Z
      // a9: ixor
      // aa: ifeq ce
      // ad: aload 0
      // ae: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // b1: iload 1
      // b2: iload 5
      // b4: aload 2
      // b5: invokevirtual okhttp3/internal/http2/Http2Writer.pushPromise (IILjava/util/List;)V
      // b8: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // bb: astore 2
      // bc: aload 7
      // be: monitorexit
      // bf: iload 4
      // c1: ifeq cb
      // c4: aload 0
      // c5: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // c8: invokevirtual okhttp3/internal/http2/Http2Writer.flush ()V
      // cb: aload 8
      // cd: areturn
      // ce: new java/lang/IllegalArgumentException
      // d1: astore 2
      // d2: aload 2
      // d3: ldc_w "client streams shouldn't have associated stream IDs"
      // d6: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // d9: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // dc: aload 2
      // dd: checkcast java/lang/Throwable
      // e0: athrow
      // e1: new okhttp3/internal/http2/ConnectionShutdownException
      // e4: astore 2
      // e5: aload 2
      // e6: invokespecial okhttp3/internal/http2/ConnectionShutdownException.<init> ()V
      // e9: aload 2
      // ea: checkcast java/lang/Throwable
      // ed: athrow
      // ee: astore 2
      // ef: aload 0
      // f0: monitorexit
      // f1: aload 2
      // f2: athrow
      // f3: astore 2
      // f4: aload 7
      // f6: monitorexit
      // f7: aload 2
      // f8: athrow
   }

   @Throws(java/lang/InterruptedException::class)
   public fun awaitPong() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:64)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:70)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:266)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:359)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:504)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:279)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield okhttp3/internal/http2/Http2Connection.awaitPongsReceived J
      // 06: aload 0
      // 07: getfield okhttp3/internal/http2/Http2Connection.awaitPingsSent J
      // 0a: lcmp
      // 0b: ifge 18
      // 0e: aload 0
      // 0f: checkcast java/lang/Object
      // 12: invokevirtual java/lang/Object.wait ()V
      // 15: goto 02
      // 18: aload 0
      // 19: monitorexit
      // 1a: return
      // 1b: astore 1
      // 1c: aload 0
      // 1d: monitorexit
      // 1e: aload 1
      // 1f: athrow
   }

   public override fun close() {
      this.close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
   }

   internal fun close(connectionCode: ErrorCode, streamCode: ErrorCode, cause: IOException?) {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var66: StringBuilder = new StringBuilder();
         var66.append("Thread ");
         var var67: Thread = Thread.currentThread();
         var66.append(var67.getName());
         var66.append(" MUST NOT hold lock on ");
         var66.append(this);
         throw (new AssertionError(var66.toString())) as java.lang.Throwable;
      } else {
         try {
            this.shutdown(var1);
         } catch (IOException var11) {
         }

         var var62: Array<Http2Stream> = null as Http2Stream[];
         synchronized (this){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label87: {
            var var6: Boolean;
            try {
               var6 = this.streams.isEmpty();
            } catch (java.lang.Throwable var16) {
               var10000 = var16;
               break label87;
            }

            var var4: Int = 0;
            if (var6 xor true) {
               try {
                  var63 = this.streams.values().toArray(new Http2Stream[0]);
               } catch (java.lang.Throwable var15) {
                  var10000 = var15;
                  break label87;
               }

               if (var63 == null) {
                  try {
                     throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label87;
                  }
               }

               try {
                  var62 = var63 as Http2Stream[];
                  this.streams.clear();
               } catch (java.lang.Throwable var14) {
                  var10000 = var14;
                  break label87;
               }
            }

            try {
               ;
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label87;
            }

            // $VF: monitorexit
            if (var62 != null) {
               for (int var5 = var62.length; var4 < var5; var4++) {
                  var var68: Http2Stream = var62[var4];

                  try {
                     var68.close(var2, var3);
                  } catch (IOException var10) {
                  }
               }
            }

            try {
               this.writer.close();
            } catch (IOException var9) {
            }

            try {
               this.socket.close();
            } catch (IOException var8) {
            }

            this.writerQueue.shutdown();
            this.pushQueue.shutdown();
            this.settingsListenerQueue.shutdown();
            return;
         }

         // $VF: monitorexit
         throw var10000;
      }
   }

   @Throws(java/io/IOException::class)
   public fun flush() {
      this.writer.flush();
   }

   public fun getStream(id: Int): Http2Stream? {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var2: Http2Stream = this.streams.get(var1);
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun isHealthy(nowNs: Long): Boolean {
      synchronized (this){} // $VF: monitorenter 

      label32: {
         var var4: Long;
         label31: {
            var var10000: java.lang.Throwable;
            label36: {
               var var3: Boolean;
               try {
                  var3 = this.isShutdown;
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label36;
               }

               if (var3) {
                  // $VF: monitorexit
                  return false;
               }

               label26:
               try {
                  if (this.degradedPongsReceived >= this.degradedPingsSent) {
                     break label32;
                  }

                  var4 = this.degradedPongDeadlineNs;
                  break label31;
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label26;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         if (var1 >= var4) {
            // $VF: monitorexit
            return false;
         }
      }

      // $VF: monitorexit
      return true;
   }

   @Throws(java/io/IOException::class)
   public fun newStream(requestHeaders: List<Header>, out: Boolean): Http2Stream {
      return this.newStream(0, var1, var2);
   }

   public fun openStreamCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.streams.size();
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   internal fun pushDataLater(streamId: Int, source: BufferedSource, byteCount: Int, inFinished: Boolean) {
      var var7: Buffer = new Buffer();
      var var5: Long = (long)var3;
      var2.require((long)var3);
      var2.read(var7, var5);
      var var9: TaskQueue = this.pushQueue;
      var var8: StringBuilder = new StringBuilder();
      var8.append(this.connectionName);
      var8.append('[');
      var8.append(var1);
      var8.append("] onData");
      var var10: java.lang.String = var8.toString();
      var9.schedule(
         new Task(var10, true, var10, true, this, var1, var7, var3, var4) {
            final Buffer $buffer$inlined;
            final int $byteCount$inlined;
            final boolean $cancelable;
            final boolean $inFinished$inlined;
            final java.lang.String $name;
            final int $streamId$inlined;
            final Http2Connection this$0;

            {
               super(var3, var4);
               this.$name = var1;
               this.$cancelable = var2;
               this.this$0 = var5;
               this.$streamId$inlined = var6;
               this.$buffer$inlined = var7;
               this.$byteCount$inlined = var8;
               this.$inFinished$inlined = var9;
            }

            @Override
            public long runOnce() {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
               //
               // Bytecode:
               // 00: aload 0
               // 01: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.this$0 Lokhttp3/internal/http2/Http2Connection;
               // 04: invokestatic okhttp3/internal/http2/Http2Connection.access$getPushObserver$p (Lokhttp3/internal/http2/Http2Connection;)Lokhttp3/internal/http2/PushObserver;
               // 07: aload 0
               // 08: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.$streamId$inlined I
               // 0b: aload 0
               // 0c: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.$buffer$inlined Lokio/Buffer;
               // 0f: checkcast okio/BufferedSource
               // 12: aload 0
               // 13: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.$byteCount$inlined I
               // 16: aload 0
               // 17: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.$inFinished$inlined Z
               // 1a: invokeinterface okhttp3/internal/http2/PushObserver.onData (ILokio/BufferedSource;IZ)Z 5
               // 1f: istore 1
               // 20: iload 1
               // 21: ifeq 35
               // 24: aload 0
               // 25: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.this$0 Lokhttp3/internal/http2/Http2Connection;
               // 28: invokevirtual okhttp3/internal/http2/Http2Connection.getWriter ()Lokhttp3/internal/http2/Http2Writer;
               // 2b: aload 0
               // 2c: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.$streamId$inlined I
               // 2f: getstatic okhttp3/internal/http2/ErrorCode.CANCEL Lokhttp3/internal/http2/ErrorCode;
               // 32: invokevirtual okhttp3/internal/http2/Http2Writer.rstStream (ILokhttp3/internal/http2/ErrorCode;)V
               // 35: iload 1
               // 36: ifne 40
               // 39: aload 0
               // 3a: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.$inFinished$inlined Z
               // 3d: ifeq 65
               // 40: aload 0
               // 41: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.this$0 Lokhttp3/internal/http2/Http2Connection;
               // 44: astore 3
               // 45: aload 3
               // 46: monitorenter
               // 47: aload 0
               // 48: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.this$0 Lokhttp3/internal/http2/Http2Connection;
               // 4b: invokestatic okhttp3/internal/http2/Http2Connection.access$getCurrentPushRequests$p (Lokhttp3/internal/http2/Http2Connection;)Ljava/util/Set;
               // 4e: aload 0
               // 4f: getfield okhttp3/internal/http2/Http2Connection$pushDataLater$$inlined$execute$1.$streamId$inlined I
               // 52: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
               // 55: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
               // 5a: pop
               // 5b: aload 3
               // 5c: monitorexit
               // 5d: goto 65
               // 60: astore 2
               // 61: aload 3
               // 62: monitorexit
               // 63: aload 2
               // 64: athrow
               // 65: ldc2_w -1
               // 68: lreturn
               // 69: astore 2
               // 6a: goto 65
            }
         },
         0L
      );
   }

   internal fun pushHeadersLater(streamId: Int, requestHeaders: List<Header>, inFinished: Boolean) {
      var var4: TaskQueue = this.pushQueue;
      var var5: StringBuilder = new StringBuilder();
      var5.append(this.connectionName);
      var5.append('[');
      var5.append(var1);
      var5.append("] onHeaders");
      var var6: java.lang.String = var5.toString();
      var4.schedule(
         new Task(var6, true, var6, true, this, var1, var2, var3) {
            final boolean $cancelable;
            final boolean $inFinished$inlined;
            final java.lang.String $name;
            final java.util.List $requestHeaders$inlined;
            final int $streamId$inlined;
            final Http2Connection this$0;

            {
               super(var3, var4);
               this.$name = var1;
               this.$cancelable = var2;
               this.this$0 = var5;
               this.$streamId$inlined = var6;
               this.$requestHeaders$inlined = var7;
               this.$inFinished$inlined = var8;
            }

            @Override
            public long runOnce() {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: parsing failure!
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
               //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
               //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
               //
               // Bytecode:
               // 00: aload 0
               // 01: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.this$0 Lokhttp3/internal/http2/Http2Connection;
               // 04: invokestatic okhttp3/internal/http2/Http2Connection.access$getPushObserver$p (Lokhttp3/internal/http2/Http2Connection;)Lokhttp3/internal/http2/PushObserver;
               // 07: aload 0
               // 08: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.$streamId$inlined I
               // 0b: aload 0
               // 0c: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.$requestHeaders$inlined Ljava/util/List;
               // 0f: aload 0
               // 10: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.$inFinished$inlined Z
               // 13: invokeinterface okhttp3/internal/http2/PushObserver.onHeaders (ILjava/util/List;Z)Z 4
               // 18: istore 1
               // 19: iload 1
               // 1a: ifeq 2e
               // 1d: aload 0
               // 1e: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.this$0 Lokhttp3/internal/http2/Http2Connection;
               // 21: invokevirtual okhttp3/internal/http2/Http2Connection.getWriter ()Lokhttp3/internal/http2/Http2Writer;
               // 24: aload 0
               // 25: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.$streamId$inlined I
               // 28: getstatic okhttp3/internal/http2/ErrorCode.CANCEL Lokhttp3/internal/http2/ErrorCode;
               // 2b: invokevirtual okhttp3/internal/http2/Http2Writer.rstStream (ILokhttp3/internal/http2/ErrorCode;)V
               // 2e: iload 1
               // 2f: ifne 39
               // 32: aload 0
               // 33: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.$inFinished$inlined Z
               // 36: ifeq 5e
               // 39: aload 0
               // 3a: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.this$0 Lokhttp3/internal/http2/Http2Connection;
               // 3d: astore 3
               // 3e: aload 3
               // 3f: monitorenter
               // 40: aload 0
               // 41: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.this$0 Lokhttp3/internal/http2/Http2Connection;
               // 44: invokestatic okhttp3/internal/http2/Http2Connection.access$getCurrentPushRequests$p (Lokhttp3/internal/http2/Http2Connection;)Ljava/util/Set;
               // 47: aload 0
               // 48: getfield okhttp3/internal/http2/Http2Connection$pushHeadersLater$$inlined$execute$1.$streamId$inlined I
               // 4b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
               // 4e: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
               // 53: pop
               // 54: aload 3
               // 55: monitorexit
               // 56: goto 5e
               // 59: astore 2
               // 5a: aload 3
               // 5b: monitorexit
               // 5c: aload 2
               // 5d: athrow
               // 5e: ldc2_w -1
               // 61: lreturn
               // 62: astore 2
               // 63: goto 5e
            }
         },
         0L
      );
   }

   internal fun pushRequestLater(streamId: Int, requestHeaders: List<Header>) {
      label24: {
         synchronized (this){} // $VF: monitorenter 

         label21: {
            try {
               if (this.currentPushRequests.contains(var1)) {
                  this.writeSynResetLater$okhttp(var1, ErrorCode.PROTOCOL_ERROR);
                  break label21;
               }

               this.currentPushRequests.add(var1);
            } catch (java.lang.Throwable var5) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun pushResetLater(streamId: Int, errorCode: ErrorCode) {
      var var3: TaskQueue = this.pushQueue;
      var var4: StringBuilder = new StringBuilder();
      var4.append(this.connectionName);
      var4.append('[');
      var4.append(var1);
      var4.append("] onReset");
      var var5: java.lang.String = var4.toString();
      var3.schedule(new Task(var5, true, var5, true, this, var1, var2) {
         final boolean $cancelable;
         final ErrorCode $errorCode$inlined;
         final java.lang.String $name;
         final int $streamId$inlined;
         final Http2Connection this$0;

         {
            super(var3, var4);
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var5;
            this.$streamId$inlined = var6;
            this.$errorCode$inlined = var7;
         }

         @Override
         public long runOnce() {
            label13: {
               Http2Connection.access$getPushObserver$p(this.this$0).onReset(this.$streamId$inlined, this.$errorCode$inlined);
               var var1: Http2Connection = this.this$0;
               synchronized (this.this$0){} // $VF: monitorenter 

               try {
                  Http2Connection.access$getCurrentPushRequests$p(this.this$0).remove(this.$streamId$inlined);
               } catch (java.lang.Throwable var3) {
                  // $VF: monitorexit
               }

               // $VF: monitorexit
            }
         }
      }, 0L);
   }

   @Throws(java/io/IOException::class)
   public fun pushStream(associatedStreamId: Int, requestHeaders: List<Header>, out: Boolean): Http2Stream {
      if (this.client xor true) {
         return this.newStream(var1, var2, var3);
      } else {
         throw (new IllegalStateException("Client cannot push requests.".toString())) as java.lang.Throwable;
      }
   }

   internal fun pushedStream(streamId: Int): Boolean {
      var var2: Boolean = true;
      if (var1 == 0 || (var1 and 1) != 0) {
         var2 = false;
      }

      return var2;
   }

   internal fun removeStream(streamId: Int): Http2Stream? {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var2: Http2Stream = this.streams.remove(var1);
            this.notifyAll();
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun sendDegradedPingLater() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label28: {
         var var1: Long;
         var var3: Long;
         try {
            var1 = this.degradedPongsReceived;
            var3 = this.degradedPingsSent;
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label28;
         }

         if (var1 < var3) {
            // $VF: monitorexit
            return;
         }

         try {
            this.degradedPingsSent = var3 + 1L;
            this.degradedPongDeadlineNs = System.nanoTime() + (long)1000000000;
         } catch (java.lang.Throwable var7) {
            var10000 = var7;
            break label28;
         }

         // $VF: monitorexit
         var var14: TaskQueue = this.writerQueue;
         var var6: StringBuilder = new StringBuilder();
         var6.append(this.connectionName);
         var6.append(" ping");
         var var15: java.lang.String = var6.toString();
         var14.schedule(new Task(var15, true, var15, true, this) {
            final boolean $cancelable;
            final java.lang.String $name;
            final Http2Connection this$0;

            {
               super(var3, var4);
               this.$name = var1;
               this.$cancelable = var2;
               this.this$0 = var5;
            }

            @Override
            public long runOnce() {
               this.this$0.writePing(false, 2, 0);
               return -1L;
            }
         }, 0L);
         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun setSettings(settings: Settings) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc_w "settings"
      // 04: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 07: aload 0
      // 08: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 0b: astore 2
      // 0c: aload 2
      // 0d: monitorenter
      // 0e: aload 0
      // 0f: monitorenter
      // 10: aload 0
      // 11: getfield okhttp3/internal/http2/Http2Connection.isShutdown Z
      // 14: ifne 34
      // 17: aload 0
      // 18: getfield okhttp3/internal/http2/Http2Connection.okHttpSettings Lokhttp3/internal/http2/Settings;
      // 1b: aload 1
      // 1c: invokevirtual okhttp3/internal/http2/Settings.merge (Lokhttp3/internal/http2/Settings;)V
      // 1f: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 22: astore 3
      // 23: aload 0
      // 24: monitorexit
      // 25: aload 0
      // 26: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 29: aload 1
      // 2a: invokevirtual okhttp3/internal/http2/Http2Writer.settings (Lokhttp3/internal/http2/Settings;)V
      // 2d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 30: astore 1
      // 31: aload 2
      // 32: monitorexit
      // 33: return
      // 34: new okhttp3/internal/http2/ConnectionShutdownException
      // 37: astore 1
      // 38: aload 1
      // 39: invokespecial okhttp3/internal/http2/ConnectionShutdownException.<init> ()V
      // 3c: aload 1
      // 3d: checkcast java/lang/Throwable
      // 40: athrow
      // 41: astore 1
      // 42: aload 0
      // 43: monitorexit
      // 44: aload 1
      // 45: athrow
      // 46: astore 1
      // 47: aload 2
      // 48: monitorexit
      // 49: aload 1
      // 4a: athrow
   }

   @Throws(java/io/IOException::class)
   public fun shutdown(statusCode: ErrorCode) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc_w "statusCode"
      // 04: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 07: aload 0
      // 08: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 0b: astore 4
      // 0d: aload 4
      // 0f: monitorenter
      // 10: aload 0
      // 11: monitorenter
      // 12: aload 0
      // 13: getfield okhttp3/internal/http2/Http2Connection.isShutdown Z
      // 16: istore 3
      // 17: iload 3
      // 18: ifeq 21
      // 1b: aload 0
      // 1c: monitorexit
      // 1d: aload 4
      // 1f: monitorexit
      // 20: return
      // 21: aload 0
      // 22: bipush 1
      // 23: putfield okhttp3/internal/http2/Http2Connection.isShutdown Z
      // 26: aload 0
      // 27: getfield okhttp3/internal/http2/Http2Connection.lastGoodStreamId I
      // 2a: istore 2
      // 2b: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 2e: astore 5
      // 30: aload 0
      // 31: monitorexit
      // 32: aload 0
      // 33: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 36: iload 2
      // 37: aload 1
      // 38: getstatic okhttp3/internal/Util.EMPTY_BYTE_ARRAY [B
      // 3b: invokevirtual okhttp3/internal/http2/Http2Writer.goAway (ILokhttp3/internal/http2/ErrorCode;[B)V
      // 3e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 41: astore 1
      // 42: aload 4
      // 44: monitorexit
      // 45: return
      // 46: astore 1
      // 47: aload 0
      // 48: monitorexit
      // 49: aload 1
      // 4a: athrow
      // 4b: astore 1
      // 4c: aload 4
      // 4e: monitorexit
      // 4f: aload 1
      // 50: athrow
   }

   @Throws(java/io/IOException::class)
   fun start() {
      start$default(this, false, null, 3, null);
   }

   @Throws(java/io/IOException::class)
   fun start(var1: Boolean) {
      start$default(this, var1, null, 2, null);
   }

   @Throws(java/io/IOException::class)
   public fun start(sendConnectionPreface: Boolean, taskRunner: TaskRunner) {
      if (var1) {
         this.writer.connectionPreface();
         this.writer.settings(this.okHttpSettings);
         var var3: Int = this.okHttpSettings.getInitialWindowSize();
         if (var3 != 65535) {
            this.writer.windowUpdate(0, (long)(var3 - 65535));
         }
      }

      var2.newQueue().schedule(new Task(this.readerRunnable, this.connectionName, true, this.connectionName, true) {
         final Function0 $block;
         final boolean $cancelable;
         final java.lang.String $name;

         {
            super(var4, var5);
            this.$block = var1;
            this.$name = var2;
            this.$cancelable = var3;
         }

         @Override
         public long runOnce() {
            this.$block.invoke();
            return -1L;
         }
      }, 0L);
   }

   internal fun updateConnectionFlowControl(read: Long) {
      label17: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var6: Long = this.readBytesTotal + var1;
            this.readBytesTotal += var1;
            var1 = var6 - this.readBytesAcknowledged;
            if (var6 - this.readBytesAcknowledged >= (long)(this.okHttpSettings.getInitialWindowSize() / 2)) {
               this.writeWindowUpdateLater$okhttp(0, var1);
               this.readBytesAcknowledged += var1;
            }
         } catch (java.lang.Throwable var4) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun writeData(streamId: Int, outFinished: Boolean, buffer: Buffer?, byteCount: Long) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 00: lload 4
      // 02: lstore 7
      // 04: lload 4
      // 06: lconst_0
      // 07: lcmp
      // 08: ifne 17
      // 0b: aload 0
      // 0c: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 0f: iload 2
      // 10: iload 1
      // 11: aload 3
      // 12: bipush 0
      // 13: invokevirtual okhttp3/internal/http2/Http2Writer.data (ZILokio/Buffer;I)V
      // 16: return
      // 17: lload 7
      // 19: lconst_0
      // 1a: lcmp
      // 1b: ifle db
      // 1e: aload 0
      // 1f: monitorenter
      // 20: aload 0
      // 21: getfield okhttp3/internal/http2/Http2Connection.writeBytesTotal J
      // 24: lstore 4
      // 26: aload 0
      // 27: getfield okhttp3/internal/http2/Http2Connection.writeBytesMaximum J
      // 2a: lstore 9
      // 2c: lload 4
      // 2e: lload 9
      // 30: lcmp
      // 31: iflt 5e
      // 34: aload 0
      // 35: getfield okhttp3/internal/http2/Http2Connection.streams Ljava/util/Map;
      // 38: iload 1
      // 39: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 41: ifeq 4e
      // 44: aload 0
      // 45: checkcast java/lang/Object
      // 48: invokevirtual java/lang/Object.wait ()V
      // 4b: goto 20
      // 4e: new java/io/IOException
      // 51: astore 3
      // 52: aload 3
      // 53: ldc_w "stream closed"
      // 56: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 59: aload 3
      // 5a: checkcast java/lang/Throwable
      // 5d: athrow
      // 5e: lload 7
      // 60: lload 9
      // 62: lload 4
      // 64: lsub
      // 65: invokestatic java/lang/Math.min (JJ)J
      // 68: l2i
      // 69: aload 0
      // 6a: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 6d: invokevirtual okhttp3/internal/http2/Http2Writer.maxDataLength ()I
      // 70: invokestatic java/lang/Math.min (II)I
      // 73: istore 6
      // 75: aload 0
      // 76: getfield okhttp3/internal/http2/Http2Connection.writeBytesTotal J
      // 79: lstore 4
      // 7b: iload 6
      // 7d: i2l
      // 7e: lstore 9
      // 80: aload 0
      // 81: lload 4
      // 83: lload 9
      // 85: ladd
      // 86: putfield okhttp3/internal/http2/Http2Connection.writeBytesTotal J
      // 89: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 8c: astore 12
      // 8e: aload 0
      // 8f: monitorexit
      // 90: lload 7
      // 92: lload 9
      // 94: lsub
      // 95: lstore 7
      // 97: aload 0
      // 98: getfield okhttp3/internal/http2/Http2Connection.writer Lokhttp3/internal/http2/Http2Writer;
      // 9b: astore 12
      // 9d: iload 2
      // 9e: ifeq ae
      // a1: lload 7
      // a3: lconst_0
      // a4: lcmp
      // a5: ifne ae
      // a8: bipush 1
      // a9: istore 11
      // ab: goto b1
      // ae: bipush 0
      // af: istore 11
      // b1: aload 12
      // b3: iload 11
      // b5: iload 1
      // b6: aload 3
      // b7: iload 6
      // b9: invokevirtual okhttp3/internal/http2/Http2Writer.data (ZILokio/Buffer;I)V
      // bc: goto 17
      // bf: astore 3
      // c0: goto d7
      // c3: astore 3
      // c4: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // c7: invokevirtual java/lang/Thread.interrupt ()V
      // ca: new java/io/InterruptedIOException
      // cd: astore 3
      // ce: aload 3
      // cf: invokespecial java/io/InterruptedIOException.<init> ()V
      // d2: aload 3
      // d3: checkcast java/lang/Throwable
      // d6: athrow
      // d7: aload 0
      // d8: monitorexit
      // d9: aload 3
      // da: athrow
      // db: return
   }

   @Throws(java/io/IOException::class)
   internal fun writeHeaders(streamId: Int, outFinished: Boolean, alternating: List<Header>) {
      this.writer.headers(var2, var1, var3);
   }

   @Throws(java/lang/InterruptedException::class)
   public fun writePing() {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.awaitPingsSent++;
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun writePing(reply: Boolean, payload1: Int, payload2: Int) {
      try {
         this.writer.ping(var1, var2, var3);
      } catch (IOException var5) {
         this.failConnection(var5);
      }
   }

   @Throws(java/lang/InterruptedException::class)
   public fun writePingAndAwaitPong() {
      this.writePing();
      this.awaitPong();
   }

   @Throws(java/io/IOException::class)
   internal fun writeSynReset(streamId: Int, statusCode: ErrorCode) {
      this.writer.rstStream(var1, var2);
   }

   internal fun writeSynResetLater(streamId: Int, errorCode: ErrorCode) {
      var var3: TaskQueue = this.writerQueue;
      var var4: StringBuilder = new StringBuilder();
      var4.append(this.connectionName);
      var4.append('[');
      var4.append(var1);
      var4.append("] writeSynReset");
      var var5: java.lang.String = var4.toString();
      var3.schedule(new Task(var5, true, var5, true, this, var1, var2) {
         final boolean $cancelable;
         final ErrorCode $errorCode$inlined;
         final java.lang.String $name;
         final int $streamId$inlined;
         final Http2Connection this$0;

         {
            super(var3, var4);
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var5;
            this.$streamId$inlined = var6;
            this.$errorCode$inlined = var7;
         }

         @Override
         public long runOnce() {
            try {
               this.this$0.writeSynReset$okhttp(this.$streamId$inlined, this.$errorCode$inlined);
            } catch (IOException var2) {
               Http2Connection.access$failConnection(this.this$0, var2);
            }

            return -1L;
         }
      }, 0L);
   }

   internal fun writeWindowUpdateLater(streamId: Int, unacknowledgedBytesRead: Long) {
      var var4: TaskQueue = this.writerQueue;
      var var5: StringBuilder = new StringBuilder();
      var5.append(this.connectionName);
      var5.append('[');
      var5.append(var1);
      var5.append("] windowUpdate");
      var var6: java.lang.String = var5.toString();
      var4.schedule(new Task(var6, true, var6, true, this, var1, var2) {
         final boolean $cancelable;
         final java.lang.String $name;
         final int $streamId$inlined;
         final long $unacknowledgedBytesRead$inlined;
         final Http2Connection this$0;

         {
            super(var3, var4);
            this.$name = var1;
            this.$cancelable = var2;
            this.this$0 = var5;
            this.$streamId$inlined = var6;
            this.$unacknowledgedBytesRead$inlined = var7;
         }

         @Override
         public long runOnce() {
            try {
               this.this$0.getWriter().windowUpdate(this.$streamId$inlined, this.$unacknowledgedBytesRead$inlined);
            } catch (IOException var2) {
               Http2Connection.access$failConnection(this.this$0, var2);
            }

            return -1L;
         }
      }, 0L);
   }

   class Builder(client: Boolean, taskRunner: TaskRunner) {
      internal final var client: Boolean
      internal final lateinit var connectionName: String
      internal final var listener: okhttp3.internal.http2.Http2Connection.Listener
      internal final var pingIntervalMillis: Int
      internal final var pushObserver: PushObserver
      internal final lateinit var sink: BufferedSink
      internal final lateinit var socket: Socket
      internal final lateinit var source: BufferedSource
      internal final val taskRunner: TaskRunner

      init {
         this.client = var1;
         this.taskRunner = var2;
         this.listener = Http2Connection.Listener.REFUSE_INCOMING_STREAMS;
         this.pushObserver = PushObserver.CANCEL;
      }

      public fun build(): Http2Connection {
         return new Http2Connection(this);
      }

      public fun listener(listener: okhttp3.internal.http2.Http2Connection.Listener): okhttp3.internal.http2.Http2Connection.Builder {
         var var2: Http2Connection.Builder = this;
         this.listener = var1;
         return var2;
      }

      public fun pingIntervalMillis(pingIntervalMillis: Int): okhttp3.internal.http2.Http2Connection.Builder {
         var var2: Http2Connection.Builder = this;
         this.pingIntervalMillis = var1;
         return var2;
      }

      public fun pushObserver(pushObserver: PushObserver): okhttp3.internal.http2.Http2Connection.Builder {
         var var2: Http2Connection.Builder = this;
         this.pushObserver = var1;
         return var2;
      }

      @Throws(java/io/IOException::class)
      fun socket(var1: Socket): Http2Connection.Builder {
         return socket$default(this, var1, null, null, null, 14, null);
      }

      @Throws(java/io/IOException::class)
      fun socket(var1: Socket, var2: java.lang.String): Http2Connection.Builder {
         return socket$default(this, var1, var2, null, null, 12, null);
      }

      @Throws(java/io/IOException::class)
      fun socket(var1: Socket, var2: java.lang.String, var3: BufferedSource): Http2Connection.Builder {
         return socket$default(this, var1, var2, var3, null, 8, null);
      }

      @Throws(java/io/IOException::class)
      public fun socket(socket: Socket, peerName: String, source: BufferedSource, sink: BufferedSink): okhttp3.internal.http2.Http2Connection.Builder {
         var var5: Http2Connection.Builder = this;
         this.socket = var1;
         var var7: java.lang.String;
         if (var5.client) {
            var var6: StringBuilder = new StringBuilder();
            var6.append(Util.okHttpName);
            var6.append(' ');
            var6.append(var2);
            var7 = var6.toString();
         } else {
            var var8: StringBuilder = new StringBuilder();
            var8.append("MockWebServer ");
            var8.append(var2);
            var7 = var8.toString();
         }

         var5.connectionName = var7;
         var5.source = var3;
         var5.sink = var4;
         return var5;
      }
   }

   companion object Companion private constructor() {
      public const val AWAIT_PING: Int
      public final val DEFAULT_SETTINGS: Settings
      public const val DEGRADED_PING: Int
      public const val DEGRADED_PONG_TIMEOUT_NS: Int
      public const val INTERVAL_PING: Int
      public const val OKHTTP_CLIENT_WINDOW_SIZE: Int

   }

   abstract class Listener {
      @JvmStatic
      public Http2Connection.Listener.Companion Companion = new Http2Connection.Listener.Companion(null);
      @JvmStatic
      public Http2Connection.Listener REFUSE_INCOMING_STREAMS = new Http2Connection.Listener() {
         @Override
         public void onStream(Http2Stream var1) throws IOException {
            var1.close(ErrorCode.REFUSED_STREAM, null);
         }
      };

      public open fun onSettings(connection: Http2Connection, settings: Settings) {
      }

      @Throws(java/io/IOException::class)
      public abstract fun onStream(stream: Http2Stream) {
      }

      companion object Companion private constructor() {
         public final val REFUSE_INCOMING_STREAMS: okhttp3.internal.http2.Http2Connection.Listener

      }
   }

   inner class ReaderRunnable internal constructor(reader: Http2Reader) : Http2Reader.Handler, Function0<Unit> {
      Http2Connection this$0;

      internal final val reader: Http2Reader

      init {
         this.this$0 = var1;
         this.reader = var2;
      }

      public override fun ackSettings() {
      }

      public override fun alternateService(streamId: Int, origin: String, protocol: ByteString, host: String, port: Int, maxAge: Long) {
      }

      public fun applyAndAckSettings(clearPrevious: Boolean, settings: Settings) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 000: aload 2
         // 001: ldc "settings"
         // 003: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
         // 006: new kotlin/jvm/internal/Ref$LongRef
         // 009: dup
         // 00a: invokespecial kotlin/jvm/internal/Ref$LongRef.<init> ()V
         // 00d: astore 8
         // 00f: new kotlin/jvm/internal/Ref$ObjectRef
         // 012: dup
         // 013: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
         // 016: astore 9
         // 018: new kotlin/jvm/internal/Ref$ObjectRef
         // 01b: dup
         // 01c: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
         // 01f: astore 10
         // 021: aload 0
         // 022: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 025: invokevirtual okhttp3/internal/http2/Http2Connection.getWriter ()Lokhttp3/internal/http2/Http2Writer;
         // 028: astore 6
         // 02a: aload 6
         // 02c: monitorenter
         // 02d: aload 0
         // 02e: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 031: astore 7
         // 033: aload 7
         // 035: monitorenter
         // 036: aload 0
         // 037: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 03a: invokevirtual okhttp3/internal/http2/Http2Connection.getPeerSettings ()Lokhttp3/internal/http2/Settings;
         // 03d: astore 11
         // 03f: iload 1
         // 040: ifeq 049
         // 043: aload 2
         // 044: astore 5
         // 046: goto 065
         // 049: new okhttp3/internal/http2/Settings
         // 04c: astore 5
         // 04e: aload 5
         // 050: invokespecial okhttp3/internal/http2/Settings.<init> ()V
         // 053: aload 5
         // 055: aload 11
         // 057: invokevirtual okhttp3/internal/http2/Settings.merge (Lokhttp3/internal/http2/Settings;)V
         // 05a: aload 5
         // 05c: aload 2
         // 05d: invokevirtual okhttp3/internal/http2/Settings.merge (Lokhttp3/internal/http2/Settings;)V
         // 060: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 063: astore 12
         // 065: aload 10
         // 067: aload 5
         // 069: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
         // 06c: aload 8
         // 06e: aload 10
         // 070: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
         // 073: checkcast okhttp3/internal/http2/Settings
         // 076: invokevirtual okhttp3/internal/http2/Settings.getInitialWindowSize ()I
         // 079: i2l
         // 07a: aload 11
         // 07c: invokevirtual okhttp3/internal/http2/Settings.getInitialWindowSize ()I
         // 07f: i2l
         // 080: lsub
         // 081: putfield kotlin/jvm/internal/Ref$LongRef.element J
         // 084: aload 8
         // 086: getfield kotlin/jvm/internal/Ref$LongRef.element J
         // 089: lconst_0
         // 08a: lcmp
         // 08b: ifeq 0d2
         // 08e: aload 0
         // 08f: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 092: invokevirtual okhttp3/internal/http2/Http2Connection.getStreams$okhttp ()Ljava/util/Map;
         // 095: invokeinterface java/util/Map.isEmpty ()Z 1
         // 09a: ifeq 0a0
         // 09d: goto 0d2
         // 0a0: aload 0
         // 0a1: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 0a4: invokevirtual okhttp3/internal/http2/Http2Connection.getStreams$okhttp ()Ljava/util/Map;
         // 0a7: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
         // 0ac: bipush 0
         // 0ad: anewarray 165
         // 0b0: invokeinterface java/util/Collection.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; 2
         // 0b5: astore 5
         // 0b7: aload 5
         // 0b9: ifnull 0c6
         // 0bc: aload 5
         // 0be: checkcast [Lokhttp3/internal/http2/Http2Stream;
         // 0c1: astore 5
         // 0c3: goto 0d5
         // 0c6: new java/lang/NullPointerException
         // 0c9: astore 2
         // 0ca: aload 2
         // 0cb: ldc "null cannot be cast to non-null type kotlin.Array<T>"
         // 0cd: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
         // 0d0: aload 2
         // 0d1: athrow
         // 0d2: aconst_null
         // 0d3: astore 5
         // 0d5: aload 9
         // 0d7: aload 5
         // 0d9: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
         // 0dc: aload 0
         // 0dd: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 0e0: aload 10
         // 0e2: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
         // 0e5: checkcast okhttp3/internal/http2/Settings
         // 0e8: invokevirtual okhttp3/internal/http2/Http2Connection.setPeerSettings (Lokhttp3/internal/http2/Settings;)V
         // 0eb: aload 0
         // 0ec: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 0ef: invokestatic okhttp3/internal/http2/Http2Connection.access$getSettingsListenerQueue$p (Lokhttp3/internal/http2/Http2Connection;)Lokhttp3/internal/concurrent/TaskQueue;
         // 0f2: astore 5
         // 0f4: new java/lang/StringBuilder
         // 0f7: astore 11
         // 0f9: aload 11
         // 0fb: invokespecial java/lang/StringBuilder.<init> ()V
         // 0fe: aload 11
         // 100: aload 0
         // 101: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 104: invokevirtual okhttp3/internal/http2/Http2Connection.getConnectionName$okhttp ()Ljava/lang/String;
         // 107: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 10a: pop
         // 10b: aload 11
         // 10d: ldc " onSettings"
         // 10f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 112: pop
         // 113: aload 11
         // 115: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 118: astore 11
         // 11a: new okhttp3/internal/http2/Http2Connection$ReaderRunnable$applyAndAckSettings$$inlined$synchronized$lambda$1
         // 11d: astore 12
         // 11f: aload 12
         // 121: aload 11
         // 123: bipush 1
         // 124: aload 11
         // 126: bipush 1
         // 127: aload 0
         // 128: aload 10
         // 12a: iload 1
         // 12b: aload 2
         // 12c: aload 8
         // 12e: aload 9
         // 130: invokespecial okhttp3/internal/http2/Http2Connection$ReaderRunnable$applyAndAckSettings$$inlined$synchronized$lambda$1.<init> (Ljava/lang/String;ZLjava/lang/String;ZLokhttp3/internal/http2/Http2Connection$ReaderRunnable;Lkotlin/jvm/internal/Ref$ObjectRef;ZLokhttp3/internal/http2/Settings;Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V
         // 133: aload 5
         // 135: aload 12
         // 137: checkcast okhttp3/internal/concurrent/Task
         // 13a: lconst_0
         // 13b: invokevirtual okhttp3/internal/concurrent/TaskQueue.schedule (Lokhttp3/internal/concurrent/Task;J)V
         // 13e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 141: astore 2
         // 142: aload 7
         // 144: monitorexit
         // 145: aload 0
         // 146: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 149: invokevirtual okhttp3/internal/http2/Http2Connection.getWriter ()Lokhttp3/internal/http2/Http2Writer;
         // 14c: aload 10
         // 14e: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
         // 151: checkcast okhttp3/internal/http2/Settings
         // 154: invokevirtual okhttp3/internal/http2/Http2Writer.applyAndAckSettings (Lokhttp3/internal/http2/Settings;)V
         // 157: goto 163
         // 15a: astore 2
         // 15b: aload 0
         // 15c: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 15f: aload 2
         // 160: invokestatic okhttp3/internal/http2/Http2Connection.access$failConnection (Lokhttp3/internal/http2/Http2Connection;Ljava/io/IOException;)V
         // 163: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 166: astore 2
         // 167: aload 6
         // 169: monitorexit
         // 16a: aload 9
         // 16c: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
         // 16f: checkcast [Lokhttp3/internal/http2/Http2Stream;
         // 172: ifnull 1b5
         // 175: aload 9
         // 177: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
         // 17a: checkcast [Lokhttp3/internal/http2/Http2Stream;
         // 17d: astore 6
         // 17f: aload 6
         // 181: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
         // 184: aload 6
         // 186: arraylength
         // 187: istore 4
         // 189: bipush 0
         // 18a: istore 3
         // 18b: iload 3
         // 18c: iload 4
         // 18e: if_icmpge 1b5
         // 191: aload 6
         // 193: iload 3
         // 194: aaload
         // 195: astore 2
         // 196: aload 2
         // 197: monitorenter
         // 198: aload 2
         // 199: aload 8
         // 19b: getfield kotlin/jvm/internal/Ref$LongRef.element J
         // 19e: invokevirtual okhttp3/internal/http2/Http2Stream.addBytesToWriteWindow (J)V
         // 1a1: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 1a4: astore 5
         // 1a6: aload 2
         // 1a7: monitorexit
         // 1a8: iinc 3 1
         // 1ab: goto 18b
         // 1ae: astore 5
         // 1b0: aload 2
         // 1b1: monitorexit
         // 1b2: aload 5
         // 1b4: athrow
         // 1b5: return
         // 1b6: astore 2
         // 1b7: goto 1bb
         // 1ba: astore 2
         // 1bb: aload 7
         // 1bd: monitorexit
         // 1be: aload 2
         // 1bf: athrow
         // 1c0: astore 2
         // 1c1: aload 6
         // 1c3: monitorexit
         // 1c4: aload 2
         // 1c5: athrow
      }

      @Throws(java/io/IOException::class)
      public override fun data(inFinished: Boolean, streamId: Int, source: BufferedSource, length: Int) {
         if (this.this$0.pushedStream$okhttp(var2)) {
            this.this$0.pushDataLater$okhttp(var2, var3, var4, var1);
         } else {
            var var7: Http2Stream = this.this$0.getStream(var2);
            if (var7 == null) {
               this.this$0.writeSynResetLater$okhttp(var2, ErrorCode.PROTOCOL_ERROR);
               var var5: Long = (long)var4;
               this.this$0.updateConnectionFlowControl$okhttp((long)var4);
               var3.skip(var5);
            } else {
               var7.receiveData(var3, var4);
               if (var1) {
                  var7.receiveHeaders(Util.EMPTY_HEADERS, true);
               }
            }
         }
      }

      public override fun goAway(lastGoodStreamId: Int, errorCode: ErrorCode, debugData: ByteString) {
         var3.size();
         var var27: Http2Connection = this.this$0;
         synchronized (this.this$0){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label52: {
            try {
               var29 = this.this$0.getStreams$okhttp().values();
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label52;
            }

            var var4: Int = 0;

            try {
               var30 = var29.toArray(new Http2Stream[0]);
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label52;
            }

            label41:
            if (var30 != null) {
               try {
                  var31 = var30 as Http2Stream[];
                  Http2Connection.access$setShutdown$p(this.this$0, true);
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label41;
               }

               // $VF: monitorexit

               for (int var5 = var31.length; var4 < var5; var4++) {
                  var var28: Http2Stream = var31[var4];
                  if (var31[var4].getId() > var1 && var31[var4].isLocallyInitiated()) {
                     var28.receiveRstStream(ErrorCode.REFUSED_STREAM);
                     this.this$0.removeStream$okhttp(var28.getId());
                  }
               }

               return;
            } else {
               label40:
               try {
                  throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label40;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      public override fun headers(inFinished: Boolean, streamId: Int, associatedStreamId: Int, headerBlock: List<Header>) {
         if (this.this$0.pushedStream$okhttp(var2)) {
            this.this$0.pushHeadersLater$okhttp(var2, var4, var1);
         } else {
            var var6: Http2Connection = this.this$0;
            synchronized (this.this$0){} // $VF: monitorenter 

            var var10000: java.lang.Throwable;
            label61: {
               var var7: Http2Stream;
               try {
                  var7 = this.this$0.getStream(var2);
               } catch (java.lang.Throwable var17) {
                  var10000 = var17;
                  break label61;
               }

               label58:
               if (var7 == null) {
                  var var5: Boolean;
                  try {
                     var5 = Http2Connection.access$isShutdown$p(this.this$0);
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break label58;
                  }

                  if (var5) {
                     // $VF: monitorexit
                     return;
                  }

                  try {
                     var3 = this.this$0.getLastGoodStreamId$okhttp();
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label58;
                  }

                  if (var2 <= var3) {
                     // $VF: monitorexit
                     return;
                  }

                  try {
                     var3 = this.this$0.getNextStreamId$okhttp();
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label58;
                  }

                  if (var2 % 2 == var3 % 2) {
                     // $VF: monitorexit
                     return;
                  }

                  try {
                     var var8: Http2Stream = new Http2Stream(var2, this.this$0, false, var1, Util.toHeaders(var4));
                     this.this$0.setLastGoodStreamId$okhttp(var2);
                     this.this$0.getStreams$okhttp().put(var2, var8);
                     var var58: TaskQueue = Http2Connection.access$getTaskRunner$p(this.this$0).newQueue();
                     var var10: StringBuilder = new StringBuilder();
                     var10.append(this.this$0.getConnectionName$okhttp());
                     var10.append('[');
                     var10.append(var2);
                     var10.append("] onStream");
                     var var59: java.lang.String = var10.toString();
                     var58.schedule(new Task(var59, true, var59, true, var8, this, var7, var2, var4, var1) {
                        final boolean $cancelable;
                        final java.util.List $headerBlock$inlined;
                        final boolean $inFinished$inlined;
                        final java.lang.String $name;
                        final Http2Stream $newStream$inlined;
                        final Http2Stream $stream$inlined;
                        final int $streamId$inlined;
                        final Http2Connection.ReaderRunnable this$0;

                        {
                           super(var3, var4);
                           this.$name = var1;
                           this.$cancelable = var2;
                           this.$newStream$inlined = var5;
                           this.this$0 = var6;
                           this.$stream$inlined = var7;
                           this.$streamId$inlined = var8;
                           this.$headerBlock$inlined = var9;
                           this.$inFinished$inlined = var10;
                        }

                        @Override
                        public long runOnce() {
                           try {
                              this.this$0.this$0.getListener$okhttp().onStream(this.$newStream$inlined);
                           } catch (IOException var5) {
                              var var1: IOException = var5;
                              var var3: Platform = Platform.Companion.get();
                              var var2: StringBuilder = new StringBuilder();
                              var2.append("Http2Connection.Listener failure for ");
                              var2.append(this.this$0.this$0.getConnectionName$okhttp());
                              var3.log(var2.toString(), 4, var5);

                              try {
                                 this.$newStream$inlined.close(ErrorCode.PROTOCOL_ERROR, var1);
                              } catch (IOException var4) {
                              }
                           }

                           return -1L;
                        }
                     }, 0L);
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label58;
                  }

                  // $VF: monitorexit
                  return;
               } else {
                  label57: {
                     try {
                        ;
                     } catch (java.lang.Throwable var16) {
                        var10000 = var16;
                        break label57;
                     }

                     // $VF: monitorexit
                     var7.receiveHeaders(Util.toHeaders(var4), var1);
                     return;
                  }
               }
            }

            // $VF: monitorexit
            throw var10000;
         }
      }

      public open operator fun invoke() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 00: getstatic okhttp3/internal/http2/ErrorCode.INTERNAL_ERROR Lokhttp3/internal/http2/ErrorCode;
         // 03: astore 3
         // 04: getstatic okhttp3/internal/http2/ErrorCode.INTERNAL_ERROR Lokhttp3/internal/http2/ErrorCode;
         // 07: astore 7
         // 09: aconst_null
         // 0a: checkcast java/io/IOException
         // 0d: astore 5
         // 0f: aload 3
         // 10: astore 1
         // 11: aload 5
         // 13: astore 4
         // 15: aload 3
         // 16: astore 2
         // 17: aload 0
         // 18: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.reader Lokhttp3/internal/http2/Http2Reader;
         // 1b: aload 0
         // 1c: checkcast okhttp3/internal/http2/Http2Reader$Handler
         // 1f: invokevirtual okhttp3/internal/http2/Http2Reader.readConnectionPreface (Lokhttp3/internal/http2/Http2Reader$Handler;)V
         // 22: aload 3
         // 23: astore 1
         // 24: aload 5
         // 26: astore 4
         // 28: aload 3
         // 29: astore 2
         // 2a: aload 0
         // 2b: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.reader Lokhttp3/internal/http2/Http2Reader;
         // 2e: bipush 0
         // 2f: aload 0
         // 30: checkcast okhttp3/internal/http2/Http2Reader$Handler
         // 33: invokevirtual okhttp3/internal/http2/Http2Reader.nextFrame (ZLokhttp3/internal/http2/Http2Reader$Handler;)Z
         // 36: ifeq 3c
         // 39: goto 22
         // 3c: aload 3
         // 3d: astore 1
         // 3e: aload 5
         // 40: astore 4
         // 42: aload 3
         // 43: astore 2
         // 44: getstatic okhttp3/internal/http2/ErrorCode.NO_ERROR Lokhttp3/internal/http2/ErrorCode;
         // 47: astore 3
         // 48: aload 3
         // 49: astore 1
         // 4a: aload 5
         // 4c: astore 4
         // 4e: aload 3
         // 4f: astore 2
         // 50: getstatic okhttp3/internal/http2/ErrorCode.CANCEL Lokhttp3/internal/http2/ErrorCode;
         // 53: astore 6
         // 55: aload 3
         // 56: astore 2
         // 57: aload 6
         // 59: astore 1
         // 5a: aload 5
         // 5c: astore 3
         // 5d: goto 7b
         // 60: astore 2
         // 61: goto 90
         // 64: astore 3
         // 65: aload 2
         // 66: astore 1
         // 67: aload 3
         // 68: astore 4
         // 6a: getstatic okhttp3/internal/http2/ErrorCode.PROTOCOL_ERROR Lokhttp3/internal/http2/ErrorCode;
         // 6d: astore 2
         // 6e: aload 2
         // 6f: astore 1
         // 70: aload 3
         // 71: astore 4
         // 73: getstatic okhttp3/internal/http2/ErrorCode.PROTOCOL_ERROR Lokhttp3/internal/http2/ErrorCode;
         // 76: astore 5
         // 78: aload 5
         // 7a: astore 1
         // 7b: aload 0
         // 7c: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 7f: aload 2
         // 80: aload 1
         // 81: aload 3
         // 82: invokevirtual okhttp3/internal/http2/Http2Connection.close$okhttp (Lokhttp3/internal/http2/ErrorCode;Lokhttp3/internal/http2/ErrorCode;Ljava/io/IOException;)V
         // 85: aload 0
         // 86: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.reader Lokhttp3/internal/http2/Http2Reader;
         // 89: checkcast java/io/Closeable
         // 8c: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
         // 8f: return
         // 90: aload 0
         // 91: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.this$0 Lokhttp3/internal/http2/Http2Connection;
         // 94: aload 1
         // 95: aload 7
         // 97: aload 4
         // 99: invokevirtual okhttp3/internal/http2/Http2Connection.close$okhttp (Lokhttp3/internal/http2/ErrorCode;Lokhttp3/internal/http2/ErrorCode;Ljava/io/IOException;)V
         // 9c: aload 0
         // 9d: getfield okhttp3/internal/http2/Http2Connection$ReaderRunnable.reader Lokhttp3/internal/http2/Http2Reader;
         // a0: checkcast java/io/Closeable
         // a3: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
         // a6: aload 2
         // a7: athrow
      }

      public override fun ping(ack: Boolean, payload1: Int, payload2: Int) {
         if (!var1) {
            var var51: TaskQueue = Http2Connection.access$getWriterQueue$p(this.this$0);
            var var58: StringBuilder = new StringBuilder();
            var58.append(this.this$0.getConnectionName$okhttp());
            var58.append(" ping");
            var var59: java.lang.String = var58.toString();
            var51.schedule(new Task(var59, true, var59, true, this, var2, var3) {
               final boolean $cancelable;
               final java.lang.String $name;
               final int $payload1$inlined;
               final int $payload2$inlined;
               final Http2Connection.ReaderRunnable this$0;

               {
                  super(var3, var4);
                  this.$name = var1;
                  this.$cancelable = var2;
                  this.this$0 = var5;
                  this.$payload1$inlined = var6;
                  this.$payload2$inlined = var7;
               }

               @Override
               public long runOnce() {
                  this.this$0.this$0.writePing(true, this.$payload1$inlined, this.$payload2$inlined);
                  return -1L;
               }
            }, 0L);
         } else {
            label58: {
               synchronized (this.this$0){} // $VF: monitorenter 
               var var10000: java.lang.Throwable;
               if (var2 != 1) {
                  if (var2 != 2) {
                     label51: {
                        if (var2 == 3) {
                           var var52: Http2Connection;
                           try {
                              Http2Connection.access$setAwaitPongsReceived$p(this.this$0, Http2Connection.access$getAwaitPongsReceived$p(this.this$0) + 1L);
                              var52 = this.this$0;
                           } catch (java.lang.Throwable var11) {
                              var10000 = var11;
                              break label51;
                           }

                           if (var52 == null) {
                              try {
                                 throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                              } catch (java.lang.Throwable var8) {
                                 var10000 = var8;
                                 break label51;
                              }
                           }

                           try {
                              var52.notifyAll();
                           } catch (java.lang.Throwable var10) {
                              var10000 = var10;
                              break label51;
                           }
                        }

                        label42:
                        try {
                           ;
                        } catch (java.lang.Throwable var9) {
                           var10000 = var9;
                           break label42;
                        }
                     }
                  } else {
                     label53:
                     try {
                        Http2Connection.access$setDegradedPongsReceived$p(this.this$0, 1L + Http2Connection.access$getDegradedPongsReceived$p(this.this$0));
                     } catch (java.lang.Throwable var12) {
                        var10000 = var12;
                        break label53;
                     }
                  }
                  break label58;
               } else {
                  label56:
                  try {
                     Http2Connection.access$setIntervalPongsReceived$p(this.this$0, 1L + Http2Connection.access$getIntervalPongsReceived$p(this.this$0));
                     break label58;
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label56;
                  }
               }

               // $VF: monitorexit
               throw var10000;
            }

            // $VF: monitorexit
         }
      }

      public override fun priority(streamId: Int, streamDependency: Int, weight: Int, exclusive: Boolean) {
      }

      public override fun pushPromise(streamId: Int, promisedStreamId: Int, requestHeaders: List<Header>) {
         this.this$0.pushRequestLater$okhttp(var2, var3);
      }

      public override fun rstStream(streamId: Int, errorCode: ErrorCode) {
         if (this.this$0.pushedStream$okhttp(var1)) {
            this.this$0.pushResetLater$okhttp(var1, var2);
         } else {
            var var3: Http2Stream = this.this$0.removeStream$okhttp(var1);
            if (var3 != null) {
               var3.receiveRstStream(var2);
            }
         }
      }

      public override fun settings(clearPrevious: Boolean, settings: Settings) {
         var var3: TaskQueue = Http2Connection.access$getWriterQueue$p(this.this$0);
         var var4: StringBuilder = new StringBuilder();
         var4.append(this.this$0.getConnectionName$okhttp());
         var4.append(" applyAndAckSettings");
         var var5: java.lang.String = var4.toString();
         var3.schedule(new Task(var5, true, var5, true, this, var1, var2) {
            final boolean $cancelable;
            final boolean $clearPrevious$inlined;
            final java.lang.String $name;
            final Settings $settings$inlined;
            final Http2Connection.ReaderRunnable this$0;

            {
               super(var3, var4);
               this.$name = var1;
               this.$cancelable = var2;
               this.this$0 = var5;
               this.$clearPrevious$inlined = var6;
               this.$settings$inlined = var7;
            }

            @Override
            public long runOnce() {
               this.this$0.applyAndAckSettings(this.$clearPrevious$inlined, this.$settings$inlined);
               return -1L;
            }
         }, 0L);
      }

      public override fun windowUpdate(streamId: Int, windowSizeIncrement: Long) {
         if (var1 == 0) {
            var var22: Http2Connection = this.this$0;
            synchronized (this.this$0){} // $VF: monitorenter 

            var var10000: java.lang.Throwable;
            label39: {
               var var24: Http2Connection;
               try {
                  Http2Connection.access$setWriteBytesMaximum$p(this.this$0, this.this$0.getWriteBytesMaximum() + var2);
                  var24 = this.this$0;
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break label39;
               }

               label36:
               if (var24 != null) {
                  try {
                     var24.notifyAll();
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label36;
                  }

                  // $VF: monitorexit
                  return;
               } else {
                  label30:
                  try {
                     throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                  } catch (java.lang.Throwable var7) {
                     var10000 = var7;
                     break label30;
                  }
               }
            }

            // $VF: monitorexit
            throw var10000;
         } else {
            var var4: Http2Stream = this.this$0.getStream(var1);
            if (var4 != null) {
               synchronized (var4) {
                  var4.addBytesToWriteWindow(var2);
               }
            }
         }
      }
   }
}
