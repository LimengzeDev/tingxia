package okhttp3.internal.cache2

import java.io.File
import java.io.IOException
import java.io.RandomAccessFile
import java.nio.channels.FileChannel
import okio.Buffer
import okio.ByteString
import okio.Source
import okio.Timeout

class Relay private constructor(file: RandomAccessFile?, upstream: Source?, upstreamPos: Long, metadata: ByteString, bufferMaxSize: Long) {
   @JvmStatic
   public Relay.Companion Companion = new Relay.Companion(null);
   @JvmStatic
   private long FILE_HEADER_SIZE = 32L;
   @JvmStatic
   public ByteString PREFIX_CLEAN = ByteString.Companion.encodeUtf8("OkHttp cache v1\n");
   @JvmStatic
   public ByteString PREFIX_DIRTY = ByteString.Companion.encodeUtf8("OkHttp DIRTY :(\n");
   @JvmStatic
   private int SOURCE_FILE = 2;
   @JvmStatic
   private int SOURCE_UPSTREAM = 1;

   public final val buffer: Buffer
   public final val bufferMaxSize: Long
   public final var complete: Boolean
      internal set
   public final var file: RandomAccessFile?
      internal set
   public final val isClosed: Boolean
      public final get() {
         var var1: Boolean;
         if (this.file == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   private final val metadata: ByteString
   public final var sourceCount: Int
      internal set
   public final var upstream: Source?
      internal set
   public final val upstreamBuffer: Buffer
   public final var upstreamPos: Long
      internal set
   public final var upstreamReader: Thread?
      internal set

   init {
      this.file = var1;
      this.upstream = var2;
      this.upstreamPos = var3;
      this.metadata = var5;
      this.bufferMaxSize = var6;
      this.upstreamBuffer = new Buffer();
      var var8: Boolean;
      if (this.upstream == null) {
         var8 = true;
      } else {
         var8 = false;
      }

      this.complete = var8;
      this.buffer = new Buffer();
   }

   @Throws(java/io/IOException::class)
   private fun writeHeader(prefix: ByteString, upstreamSize: Long, metadataSize: Long) {
      var var7: Buffer = new Buffer();
      var7.write(var1);
      var7.writeLong(var2);
      var7.writeLong(var4);
      var var6: Boolean;
      if (var7.size() == 32L) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         var var8: RandomAccessFile = this.file;
         var var9: FileChannel = var8.getChannel();
         new FileOperator(var9).write(0L, var7, 32L);
      } else {
         throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   private fun writeMetadata(upstreamSize: Long) {
      var var3: Buffer = new Buffer();
      var3.write(this.metadata);
      var var4: RandomAccessFile = this.file;
      var var5: FileChannel = var4.getChannel();
      new FileOperator(var5).write(32L + var1, var3, (long)this.metadata.size());
   }

   @Throws(java/io/IOException::class)
   public fun commit(upstreamSize: Long) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.ClassCastException: class org.jetbrains.java.decompiler.modules.decompiler.exps.MonitorExprent cannot be cast to class org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent (org.jetbrains.java.decompiler.modules.decompiler.exps.MonitorExprent and org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent are in unnamed module of loader 'app')
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:279)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 00: aload 0
      // 01: lload 1
      // 02: invokespecial okhttp3/internal/cache2/Relay.writeMetadata (J)V
      // 05: aload 0
      // 06: getfield okhttp3/internal/cache2/Relay.file Ljava/io/RandomAccessFile;
      // 09: astore 3
      // 0a: aload 3
      // 0b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 0e: aload 3
      // 0f: invokevirtual java/io/RandomAccessFile.getChannel ()Ljava/nio/channels/FileChannel;
      // 12: bipush 0
      // 13: invokevirtual java/nio/channels/FileChannel.force (Z)V
      // 16: aload 0
      // 17: getstatic okhttp3/internal/cache2/Relay.PREFIX_CLEAN Lokio/ByteString;
      // 1a: lload 1
      // 1b: aload 0
      // 1c: getfield okhttp3/internal/cache2/Relay.metadata Lokio/ByteString;
      // 1f: invokevirtual okio/ByteString.size ()I
      // 22: i2l
      // 23: invokespecial okhttp3/internal/cache2/Relay.writeHeader (Lokio/ByteString;JJ)V
      // 26: aload 0
      // 27: getfield okhttp3/internal/cache2/Relay.file Ljava/io/RandomAccessFile;
      // 2a: astore 3
      // 2b: aload 3
      // 2c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 2f: aload 3
      // 30: invokevirtual java/io/RandomAccessFile.getChannel ()Ljava/nio/channels/FileChannel;
      // 33: bipush 0
      // 34: invokevirtual java/nio/channels/FileChannel.force (Z)V
      // 37: aload 0
      // 38: monitorenter
      // 39: aload 0
      // 3a: bipush 1
      // 3b: putfield okhttp3/internal/cache2/Relay.complete Z
      // 3e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 41: astore 3
      // 42: aload 0
      // 43: monitorexit
      // 44: aload 0
      // 45: getfield okhttp3/internal/cache2/Relay.upstream Lokio/Source;
      // 48: astore 3
      // 49: aload 3
      // 4a: ifnull 54
      // 4d: aload 3
      // 4e: checkcast java/io/Closeable
      // 51: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
      // 54: aload 0
      // 55: aconst_null
      // 56: checkcast okio/Source
      // 59: putfield okhttp3/internal/cache2/Relay.upstream Lokio/Source;
      // 5c: return
      // 5d: astore 3
      // 5e: aload 0
      // 5f: monitorexit
      // 60: aload 3
      // 61: athrow
   }

   public fun metadata(): ByteString {
      return this.metadata;
   }

   public fun newSource(): Source? {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label28: {
         var var1: RandomAccessFile;
         try {
            var1 = this.file;
         } catch (java.lang.Throwable var3) {
            var10000 = var3;
            break label28;
         }

         if (var1 == null) {
            // $VF: monitorexit
            return null;
         }

         try {
            this.sourceCount++;
         } catch (java.lang.Throwable var2) {
            var10000 = var2;
            break label28;
         }

         // $VF: monitorexit
         return new Relay.RelaySource(this);
      }

      // $VF: monitorexit
      throw var10000;
   }

   companion object Companion private constructor() {
      private const val FILE_HEADER_SIZE: Long
      public final val PREFIX_CLEAN: ByteString
      public final val PREFIX_DIRTY: ByteString
      private const val SOURCE_FILE: Int
      private const val SOURCE_UPSTREAM: Int


      @Throws(java/io/IOException::class)
      public fun edit(file: File, upstream: Source, metadata: ByteString, bufferMaxSize: Long): Relay {
         var var6: RandomAccessFile = new RandomAccessFile(var1, "rw");
         var var7: Relay = new Relay(var6, var2, 0L, var3, var4, null);
         var6.setLength(0L);
         Relay.access$writeHeader(var7, Relay.PREFIX_DIRTY, -1L, -1L);
         return var7;
      }

      @Throws(java/io/IOException::class)
      public fun read(file: File): Relay {
         var var8: RandomAccessFile = new RandomAccessFile(var1, "rw");
         var var6: FileChannel = var8.getChannel();
         var var9: FileOperator = new FileOperator(var6);
         var var7: Buffer = new Buffer();
         var9.read(0L, var7, 32L);
         if (!(var7.readByteString((long)Relay.PREFIX_CLEAN.size()) == Relay.PREFIX_CLEAN xor true)) {
            var var4: Long = var7.readLong();
            var var2: Long = var7.readLong();
            var7 = new Buffer();
            var9.read(var4 + 32L, var7, var2);
            return new Relay(var8, null, var4, var7.readByteString(), 0L, null);
         } else {
            throw (new IOException("unreadable cache file")) as java.lang.Throwable;
         }
      }
   }

   internal inner class RelaySource : Source {
      Relay this$0;

      private final var fileOperator: FileOperator?
      private final var sourcePos: Long
      private final val timeout: Timeout


      @Throws(java/io/IOException::class)
      public override fun close() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.ClassCastException: class org.jetbrains.java.decompiler.modules.decompiler.exps.MonitorExprent cannot be cast to class org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent (org.jetbrains.java.decompiler.modules.decompiler.exps.MonitorExprent and org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent are in unnamed module of loader 'app')
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:279)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield okhttp3/internal/cache2/Relay$RelaySource.fileOperator Lokhttp3/internal/cache2/FileOperator;
         // 04: ifnonnull 08
         // 07: return
         // 08: aload 0
         // 09: aconst_null
         // 0a: checkcast okhttp3/internal/cache2/FileOperator
         // 0d: putfield okhttp3/internal/cache2/Relay$RelaySource.fileOperator Lokhttp3/internal/cache2/FileOperator;
         // 10: aconst_null
         // 11: checkcast java/io/RandomAccessFile
         // 14: astore 1
         // 15: aload 0
         // 16: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 19: astore 2
         // 1a: aload 2
         // 1b: monitorenter
         // 1c: aload 0
         // 1d: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 20: astore 3
         // 21: aload 3
         // 22: aload 3
         // 23: invokevirtual okhttp3/internal/cache2/Relay.getSourceCount ()I
         // 26: bipush 1
         // 27: isub
         // 28: invokevirtual okhttp3/internal/cache2/Relay.setSourceCount (I)V
         // 2b: aload 0
         // 2c: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 2f: invokevirtual okhttp3/internal/cache2/Relay.getSourceCount ()I
         // 32: ifne 48
         // 35: aload 0
         // 36: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 39: invokevirtual okhttp3/internal/cache2/Relay.getFile ()Ljava/io/RandomAccessFile;
         // 3c: astore 1
         // 3d: aload 0
         // 3e: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 41: aconst_null
         // 42: checkcast java/io/RandomAccessFile
         // 45: invokevirtual okhttp3/internal/cache2/Relay.setFile (Ljava/io/RandomAccessFile;)V
         // 48: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 4b: astore 3
         // 4c: aload 2
         // 4d: monitorexit
         // 4e: aload 1
         // 4f: ifnull 59
         // 52: aload 1
         // 53: checkcast java/io/Closeable
         // 56: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/io/Closeable;)V
         // 59: return
         // 5a: astore 1
         // 5b: aload 2
         // 5c: monitorexit
         // 5d: aload 1
         // 5e: athrow
      }

      @Throws(java/io/IOException::class)
      public override fun read(sink: Buffer, byteCount: Long): Long {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 000: aload 1
         // 001: ldc "sink"
         // 003: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
         // 006: aload 0
         // 007: getfield okhttp3/internal/cache2/Relay$RelaySource.fileOperator Lokhttp3/internal/cache2/FileOperator;
         // 00a: astore 9
         // 00c: bipush 1
         // 00d: istore 5
         // 00f: aload 9
         // 011: ifnull 01a
         // 014: bipush 1
         // 015: istore 4
         // 017: goto 01d
         // 01a: bipush 0
         // 01b: istore 4
         // 01d: iload 4
         // 01f: ifeq 2d2
         // 022: aload 0
         // 023: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 026: astore 9
         // 028: aload 9
         // 02a: monitorenter
         // 02b: aload 0
         // 02c: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 02f: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamPos ()J
         // 032: lstore 6
         // 034: aload 0
         // 035: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 038: lload 6
         // 03a: lcmp
         // 03b: ifeq 096
         // 03e: aload 0
         // 03f: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 042: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamPos ()J
         // 045: aload 0
         // 046: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 049: invokevirtual okhttp3/internal/cache2/Relay.getBuffer ()Lokio/Buffer;
         // 04c: invokevirtual okio/Buffer.size ()J
         // 04f: lsub
         // 050: lstore 6
         // 052: aload 0
         // 053: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 056: lload 6
         // 058: lcmp
         // 059: ifge 062
         // 05c: bipush 2
         // 05d: istore 4
         // 05f: goto 0d1
         // 062: lload 2
         // 063: aload 0
         // 064: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 067: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamPos ()J
         // 06a: aload 0
         // 06b: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 06e: lsub
         // 06f: invokestatic java/lang/Math.min (JJ)J
         // 072: lstore 2
         // 073: aload 0
         // 074: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 077: invokevirtual okhttp3/internal/cache2/Relay.getBuffer ()Lokio/Buffer;
         // 07a: aload 1
         // 07b: aload 0
         // 07c: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 07f: lload 6
         // 081: lsub
         // 082: lload 2
         // 083: invokevirtual okio/Buffer.copyTo (Lokio/Buffer;JJ)Lokio/Buffer;
         // 086: pop
         // 087: aload 0
         // 088: aload 0
         // 089: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 08c: lload 2
         // 08d: ladd
         // 08e: putfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 091: aload 9
         // 093: monitorexit
         // 094: lload 2
         // 095: lreturn
         // 096: aload 0
         // 097: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 09a: invokevirtual okhttp3/internal/cache2/Relay.getComplete ()Z
         // 09d: istore 8
         // 09f: iload 8
         // 0a1: ifeq 0ab
         // 0a4: aload 9
         // 0a6: monitorexit
         // 0a7: ldc2_w -1
         // 0aa: lreturn
         // 0ab: aload 0
         // 0ac: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 0af: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamReader ()Ljava/lang/Thread;
         // 0b2: ifnull 0c3
         // 0b5: aload 0
         // 0b6: getfield okhttp3/internal/cache2/Relay$RelaySource.timeout Lokio/Timeout;
         // 0b9: aload 0
         // 0ba: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 0bd: invokevirtual okio/Timeout.waitUntilNotified (Ljava/lang/Object;)V
         // 0c0: goto 02b
         // 0c3: aload 0
         // 0c4: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 0c7: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 0ca: invokevirtual okhttp3/internal/cache2/Relay.setUpstreamReader (Ljava/lang/Thread;)V
         // 0cd: iload 5
         // 0cf: istore 4
         // 0d1: aload 9
         // 0d3: monitorexit
         // 0d4: iload 4
         // 0d6: bipush 2
         // 0d7: if_icmpne 111
         // 0da: lload 2
         // 0db: aload 0
         // 0dc: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 0df: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamPos ()J
         // 0e2: aload 0
         // 0e3: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 0e6: lsub
         // 0e7: invokestatic java/lang/Math.min (JJ)J
         // 0ea: lstore 2
         // 0eb: aload 0
         // 0ec: getfield okhttp3/internal/cache2/Relay$RelaySource.fileOperator Lokhttp3/internal/cache2/FileOperator;
         // 0ef: astore 9
         // 0f1: aload 9
         // 0f3: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
         // 0f6: aload 9
         // 0f8: aload 0
         // 0f9: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 0fc: ldc2_w 32
         // 0ff: ladd
         // 100: aload 1
         // 101: lload 2
         // 102: invokevirtual okhttp3/internal/cache2/FileOperator.read (JLokio/Buffer;J)V
         // 105: aload 0
         // 106: aload 0
         // 107: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 10a: lload 2
         // 10b: ladd
         // 10c: putfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 10f: lload 2
         // 110: lreturn
         // 111: aload 0
         // 112: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 115: invokevirtual okhttp3/internal/cache2/Relay.getUpstream ()Lokio/Source;
         // 118: astore 9
         // 11a: aload 9
         // 11c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
         // 11f: aload 9
         // 121: aload 0
         // 122: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 125: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamBuffer ()Lokio/Buffer;
         // 128: aload 0
         // 129: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 12c: invokevirtual okhttp3/internal/cache2/Relay.getBufferMaxSize ()J
         // 12f: invokeinterface okio/Source.read (Lokio/Buffer;J)J 4
         // 134: lstore 6
         // 136: lload 6
         // 138: ldc2_w -1
         // 13b: lcmp
         // 13c: ifne 192
         // 13f: aload 0
         // 140: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 143: astore 1
         // 144: aload 1
         // 145: aload 1
         // 146: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamPos ()J
         // 149: invokevirtual okhttp3/internal/cache2/Relay.commit (J)V
         // 14c: aload 0
         // 14d: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 150: astore 1
         // 151: aload 1
         // 152: monitorenter
         // 153: aload 0
         // 154: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 157: aconst_null
         // 158: checkcast java/lang/Thread
         // 15b: invokevirtual okhttp3/internal/cache2/Relay.setUpstreamReader (Ljava/lang/Thread;)V
         // 15e: aload 0
         // 15f: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 162: astore 9
         // 164: aload 9
         // 166: ifnull 17c
         // 169: aload 9
         // 16b: checkcast java/lang/Object
         // 16e: invokevirtual java/lang/Object.notifyAll ()V
         // 171: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 174: astore 9
         // 176: aload 1
         // 177: monitorexit
         // 178: ldc2_w -1
         // 17b: lreturn
         // 17c: new java/lang/NullPointerException
         // 17f: astore 9
         // 181: aload 9
         // 183: ldc "null cannot be cast to non-null type java.lang.Object"
         // 185: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
         // 188: aload 9
         // 18a: athrow
         // 18b: astore 9
         // 18d: aload 1
         // 18e: monitorexit
         // 18f: aload 9
         // 191: athrow
         // 192: lload 6
         // 194: lload 2
         // 195: invokestatic java/lang/Math.min (JJ)J
         // 198: lstore 2
         // 199: aload 0
         // 19a: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 19d: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamBuffer ()Lokio/Buffer;
         // 1a0: aload 1
         // 1a1: lconst_0
         // 1a2: lload 2
         // 1a3: invokevirtual okio/Buffer.copyTo (Lokio/Buffer;JJ)Lokio/Buffer;
         // 1a6: pop
         // 1a7: aload 0
         // 1a8: aload 0
         // 1a9: getfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 1ac: lload 2
         // 1ad: ladd
         // 1ae: putfield okhttp3/internal/cache2/Relay$RelaySource.sourcePos J
         // 1b1: aload 0
         // 1b2: getfield okhttp3/internal/cache2/Relay$RelaySource.fileOperator Lokhttp3/internal/cache2/FileOperator;
         // 1b5: astore 1
         // 1b6: aload 1
         // 1b7: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
         // 1ba: aload 1
         // 1bb: aload 0
         // 1bc: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 1bf: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamPos ()J
         // 1c2: ldc2_w 32
         // 1c5: ladd
         // 1c6: aload 0
         // 1c7: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 1ca: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamBuffer ()Lokio/Buffer;
         // 1cd: invokevirtual okio/Buffer.clone ()Lokio/Buffer;
         // 1d0: lload 6
         // 1d2: invokevirtual okhttp3/internal/cache2/FileOperator.write (JLokio/Buffer;J)V
         // 1d5: aload 0
         // 1d6: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 1d9: astore 1
         // 1da: aload 1
         // 1db: monitorenter
         // 1dc: aload 0
         // 1dd: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 1e0: invokevirtual okhttp3/internal/cache2/Relay.getBuffer ()Lokio/Buffer;
         // 1e3: aload 0
         // 1e4: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 1e7: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamBuffer ()Lokio/Buffer;
         // 1ea: lload 6
         // 1ec: invokevirtual okio/Buffer.write (Lokio/Buffer;J)V
         // 1ef: aload 0
         // 1f0: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 1f3: invokevirtual okhttp3/internal/cache2/Relay.getBuffer ()Lokio/Buffer;
         // 1f6: invokevirtual okio/Buffer.size ()J
         // 1f9: aload 0
         // 1fa: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 1fd: invokevirtual okhttp3/internal/cache2/Relay.getBufferMaxSize ()J
         // 200: lcmp
         // 201: ifle 220
         // 204: aload 0
         // 205: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 208: invokevirtual okhttp3/internal/cache2/Relay.getBuffer ()Lokio/Buffer;
         // 20b: aload 0
         // 20c: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 20f: invokevirtual okhttp3/internal/cache2/Relay.getBuffer ()Lokio/Buffer;
         // 212: invokevirtual okio/Buffer.size ()J
         // 215: aload 0
         // 216: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 219: invokevirtual okhttp3/internal/cache2/Relay.getBufferMaxSize ()J
         // 21c: lsub
         // 21d: invokevirtual okio/Buffer.skip (J)V
         // 220: aload 0
         // 221: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 224: astore 9
         // 226: aload 9
         // 228: aload 9
         // 22a: invokevirtual okhttp3/internal/cache2/Relay.getUpstreamPos ()J
         // 22d: lload 6
         // 22f: ladd
         // 230: invokevirtual okhttp3/internal/cache2/Relay.setUpstreamPos (J)V
         // 233: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 236: astore 9
         // 238: aload 1
         // 239: monitorexit
         // 23a: aload 0
         // 23b: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 23e: astore 1
         // 23f: aload 1
         // 240: monitorenter
         // 241: aload 0
         // 242: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 245: aconst_null
         // 246: checkcast java/lang/Thread
         // 249: invokevirtual okhttp3/internal/cache2/Relay.setUpstreamReader (Ljava/lang/Thread;)V
         // 24c: aload 0
         // 24d: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 250: astore 9
         // 252: aload 9
         // 254: ifnull 268
         // 257: aload 9
         // 259: checkcast java/lang/Object
         // 25c: invokevirtual java/lang/Object.notifyAll ()V
         // 25f: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 262: astore 9
         // 264: aload 1
         // 265: monitorexit
         // 266: lload 2
         // 267: lreturn
         // 268: new java/lang/NullPointerException
         // 26b: astore 9
         // 26d: aload 9
         // 26f: ldc "null cannot be cast to non-null type java.lang.Object"
         // 271: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
         // 274: aload 9
         // 276: athrow
         // 277: astore 9
         // 279: aload 1
         // 27a: monitorexit
         // 27b: aload 9
         // 27d: athrow
         // 27e: astore 9
         // 280: aload 1
         // 281: monitorexit
         // 282: aload 9
         // 284: athrow
         // 285: astore 9
         // 287: aload 0
         // 288: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 28b: astore 1
         // 28c: aload 1
         // 28d: monitorenter
         // 28e: aload 0
         // 28f: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 292: aconst_null
         // 293: checkcast java/lang/Thread
         // 296: invokevirtual okhttp3/internal/cache2/Relay.setUpstreamReader (Ljava/lang/Thread;)V
         // 299: aload 0
         // 29a: getfield okhttp3/internal/cache2/Relay$RelaySource.this$0 Lokhttp3/internal/cache2/Relay;
         // 29d: astore 10
         // 29f: aload 10
         // 2a1: ifnonnull 2b3
         // 2a4: new java/lang/NullPointerException
         // 2a7: astore 9
         // 2a9: aload 9
         // 2ab: ldc "null cannot be cast to non-null type java.lang.Object"
         // 2ad: invokespecial java/lang/NullPointerException.<init> (Ljava/lang/String;)V
         // 2b0: aload 9
         // 2b2: athrow
         // 2b3: aload 10
         // 2b5: checkcast java/lang/Object
         // 2b8: invokevirtual java/lang/Object.notifyAll ()V
         // 2bb: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 2be: astore 10
         // 2c0: aload 1
         // 2c1: monitorexit
         // 2c2: aload 9
         // 2c4: athrow
         // 2c5: astore 9
         // 2c7: aload 1
         // 2c8: monitorexit
         // 2c9: aload 9
         // 2cb: athrow
         // 2cc: astore 1
         // 2cd: aload 9
         // 2cf: monitorexit
         // 2d0: aload 1
         // 2d1: athrow
         // 2d2: new java/lang/IllegalStateException
         // 2d5: dup
         // 2d6: ldc "Check failed."
         // 2d8: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
         // 2db: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
         // 2de: checkcast java/lang/Throwable
         // 2e1: athrow
      }

      public override fun timeout(): Timeout {
         return this.timeout;
      }
   }
}
