package okhttp3.internal.http2

import java.io.EOFException
import java.io.IOException
import java.io.InterruptedIOException
import java.net.SocketTimeoutException
import java.util.ArrayDeque
import okhttp3.Headers
import okhttp3.internal.Util
import okio.AsyncTimeout
import okio.Buffer
import okio.BufferedSource
import okio.Sink
import okio.Source
import okio.Timeout

class Http2Stream internal constructor(id: Int, connection: Http2Connection, outFinished: Boolean, inFinished: Boolean, headers: Headers?) {
   @JvmStatic
   public Http2Stream.Companion Companion = new Http2Stream.Companion(null);
   @JvmStatic
   public long EMIT_BUFFER_SIZE = 16384L;

   public final val connection: Http2Connection
   internal final var errorCode: ErrorCode?
      internal final get() {
         label13: {
            synchronized (this){} // $VF: monitorenter 

            try {
               var var1: ErrorCode = this.errorCode;
            } catch (java.lang.Throwable var2) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

   internal final var errorException: IOException?
   private final var hasResponseHeaders: Boolean
   private final val headersQueue: ArrayDeque<Headers>
   public final val id: Int
   public final val isLocallyInitiated: Boolean
      public final get() {
         var var2: Boolean;
         if ((this.id and 1) == 1) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (this.connection.getClient$okhttp() == var2) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

   public final val isOpen: Boolean
      public final get() {
         synchronized (this){} // $VF: monitorenter 

         label49: {
            var var1: Boolean;
            label48: {
               var var10000: java.lang.Throwable;
               label53: {
                  var var2: ErrorCode;
                  try {
                     var2 = this.errorCode;
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break label53;
                  }

                  if (var2 != null) {
                     // $VF: monitorexit
                     return false;
                  }

                  try {
                     if (!this.source.getFinished$okhttp() && !this.source.getClosed$okhttp()) {
                        break label49;
                     }
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label53;
                  }

                  try {
                     if (!this.sink.getFinished() && !this.sink.getClosed()) {
                        break label49;
                     }
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break label53;
                  }

                  label37:
                  try {
                     var1 = this.hasResponseHeaders;
                     break label48;
                  } catch (java.lang.Throwable var3) {
                     var10000 = var3;
                     break label37;
                  }
               }

               // $VF: monitorexit
               throw var10000;
            }

            if (var1) {
               // $VF: monitorexit
               return false;
            }
         }

         // $VF: monitorexit
         return true;
      }

   public final var readBytesAcknowledged: Long
      internal final set(<set-?>) {
         this.readBytesAcknowledged = var1;
      }

   public final var readBytesTotal: Long
      internal final set(<set-?>) {
         this.readBytesTotal = var1;
      }

   internal final val readTimeout: okhttp3.internal.http2.Http2Stream.StreamTimeout
   internal final val sink: okhttp3.internal.http2.Http2Stream.FramingSink
   internal final val source: okhttp3.internal.http2.Http2Stream.FramingSource
   public final var writeBytesMaximum: Long
      internal final set(<set-?>) {
         this.writeBytesMaximum = var1;
      }

   public final var writeBytesTotal: Long
      internal final set(<set-?>) {
         this.writeBytesTotal = var1;
      }

   internal final val writeTimeout: okhttp3.internal.http2.Http2Stream.StreamTimeout

   init {
      this.id = var1;
      this.connection = var2;
      this.writeBytesMaximum = (long)var2.getPeerSettings().getInitialWindowSize();
      var var6: ArrayDeque = new ArrayDeque();
      this.headersQueue = var6;
      this.source = new Http2Stream.FramingSource((long)this, (boolean)((long)var2.getOkHttpSettings().getInitialWindowSize()), var4);
      this.sink = new Http2Stream.FramingSink((boolean)this, var3);
      this.readTimeout = new Http2Stream.StreamTimeout(this);
      this.writeTimeout = new Http2Stream.StreamTimeout(this);
      if (var5 != null) {
         if (!(this.isLocallyInitiated() xor true)) {
            throw (new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString())) as java.lang.Throwable;
         }

         var6.add(var5);
      } else if (!this.isLocallyInitiated()) {
         throw (new IllegalStateException("remotely-initiated streams should have headers".toString())) as java.lang.Throwable;
      }
   }

   private fun closeInternal(errorCode: ErrorCode, errorException: IOException?): Boolean {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var19: StringBuilder = new StringBuilder();
         var19.append("Thread ");
         var var20: Thread = Thread.currentThread();
         var19.append(var20.getName());
         var19.append(" MUST NOT hold lock on ");
         var19.append(this);
         throw (new AssertionError(var19.toString())) as java.lang.Throwable;
      } else {
         synchronized (this){} // $VF: monitorenter 

         label43: {
            var var10000: java.lang.Throwable;
            label49: {
               var var4: ErrorCode;
               try {
                  var4 = this.errorCode;
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label49;
               }

               if (var4 != null) {
                  // $VF: monitorexit
                  return false;
               }

               label37: {
                  var var3: Boolean;
                  try {
                     if (!this.source.getFinished$okhttp()) {
                        break label37;
                     }

                     var3 = this.sink.getFinished();
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break label49;
                  }

                  if (var3) {
                     // $VF: monitorexit
                     return false;
                  }
               }

               label31:
               try {
                  this.errorCode = var1;
                  this.errorException = var2;
                  this.notifyAll();
                  break label43;
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label31;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         this.connection.removeStream$okhttp(this.id);
         return true;
      }
   }

   public fun addBytesToWriteWindow(delta: Long) {
      this.writeBytesMaximum += var1;
      if (var1 > 0L) {
         this.notifyAll();
      }
   }

   @Throws(java/io/IOException::class)
   internal fun cancelStreamIfNecessary() {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var4: StringBuilder = new StringBuilder();
         var4.append("Thread ");
         var var12: Thread = Thread.currentThread();
         var4.append(var12.getName());
         var4.append(" MUST NOT hold lock on ");
         var4.append(this);
         throw (new AssertionError(var4.toString())) as java.lang.Throwable;
      } else {
         synchronized (this){} // $VF: monitorenter 

         var var1: Boolean;
         var var2: Boolean;
         label48: {
            var var10000: java.lang.Throwable;
            label47: {
               label46: {
                  label45: {
                     try {
                        if (!this.source.getFinished$okhttp() && this.source.getClosed$okhttp() && (this.sink.getFinished() || this.sink.getClosed())) {
                           break label45;
                        }
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break label47;
                     }

                     var1 = false;
                     break label46;
                  }

                  var1 = true;
               }

               label33:
               try {
                  var2 = this.isOpen();
                  break label48;
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label33;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         if (var1) {
            this.close(ErrorCode.CANCEL, null);
         } else if (!var2) {
            this.connection.removeStream$okhttp(this.id);
         }
      }
   }

   @Throws(java/io/IOException::class)
   internal fun checkOutNotClosed() {
      if (!this.sink.getClosed()) {
         if (!this.sink.getFinished()) {
            if (this.errorCode != null) {
               var var1: Any = this.errorException;
               if (this.errorException == null) {
                  var1 = this.errorCode;
                  var1 = new StreamResetException((ErrorCode)var1);
               }

               throw var1 as java.lang.Throwable;
            }
         } else {
            throw (new IOException("stream finished")) as java.lang.Throwable;
         }
      } else {
         throw (new IOException("stream closed")) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public fun close(rstStatusCode: ErrorCode, errorException: IOException?) {
      if (this.closeInternal(var1, var2)) {
         this.connection.writeSynReset$okhttp(this.id, var1);
      }
   }

   public fun closeLater(errorCode: ErrorCode) {
      if (this.closeInternal(var1, null)) {
         this.connection.writeSynResetLater$okhttp(this.id, var1);
      }
   }

   public fun enqueueTrailers(trailers: Headers) {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label45: {
         var var3: Boolean;
         try {
            var3 = this.sink.getFinished();
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label45;
         }

         var var2: Boolean = true;
         label42:
         if (var3 xor true) {
            label38: {
               try {
                  if (var1.size() != 0) {
                     break label38;
                  }
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label42;
               }

               var2 = false;
            }

            label33:
            if (var2) {
               try {
                  this.sink.setTrailers(var1);
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break label33;
               }

               // $VF: monitorexit
               return;
            } else {
               label32:
               try {
                  throw (new IllegalArgumentException("trailers.size() == 0".toString())) as java.lang.Throwable;
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label32;
               }
            }
         } else {
            label41:
            try {
               throw (new IllegalStateException("already finished".toString())) as java.lang.Throwable;
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label41;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   public fun getSink(): Sink {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label39: {
         var var1: Boolean;
         label38: {
            label37: {
               try {
                  if (!this.hasResponseHeaders && !this.isLocallyInitiated()) {
                     break label37;
                  }
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label39;
               }

               var1 = true;
               break label38;
            }

            var1 = false;
         }

         label28:
         if (var1) {
            try {
               ;
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label28;
            }

            // $VF: monitorexit
            return this.sink;
         } else {
            label27:
            try {
               throw (new IllegalStateException("reply before requesting the sink".toString())) as java.lang.Throwable;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label27;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   public fun getSource(): Source {
      return this.source;
   }

   public fun readTimeout(): Timeout {
      return this.readTimeout;
   }

   @Throws(java/io/IOException::class)
   public fun receiveData(source: BufferedSource, length: Int) {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var4: StringBuilder = new StringBuilder();
         var4.append("Thread ");
         var var3: Thread = Thread.currentThread();
         var4.append(var3.getName());
         var4.append(" MUST NOT hold lock on ");
         var4.append(this);
         throw (new AssertionError(var4.toString())) as java.lang.Throwable;
      } else {
         this.source.receive$okhttp(var1, (long)var2);
      }
   }

   public fun receiveHeaders(headers: Headers, inFinished: Boolean) {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var36: StringBuilder = new StringBuilder();
         var36.append("Thread ");
         var var3: Thread = Thread.currentThread();
         var36.append(var3.getName());
         var36.append(" MUST NOT hold lock on ");
         var36.append(this);
         throw (new AssertionError(var36.toString())) as java.lang.Throwable;
      } else {
         synchronized (this){} // $VF: monitorenter 

         label54: {
            var var10000: java.lang.Throwable;
            label60: {
               label52: {
                  label51: {
                     try {
                        if (!this.hasResponseHeaders) {
                           break label51;
                        }
                     } catch (java.lang.Throwable var8) {
                        var10000 = var8;
                        break label60;
                     }

                     if (var2) {
                        try {
                           this.source.setTrailers(var1);
                           break label52;
                        } catch (java.lang.Throwable var7) {
                           var10000 = var7;
                           break label60;
                        }
                     }
                  }

                  try {
                     this.hasResponseHeaders = true;
                     this.headersQueue.add(var1);
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break label60;
                  }
               }

               if (var2) {
                  try {
                     this.source.setFinished$okhttp(true);
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label60;
                  }
               }

               label38:
               try {
                  var2 = this.isOpen();
                  this.notifyAll();
                  break label54;
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break label38;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         if (!var2) {
            this.connection.removeStream$okhttp(this.id);
         }
      }
   }

   public fun receiveRstStream(errorCode: ErrorCode) {
      label17: {
         synchronized (this){} // $VF: monitorenter 

         try {
            if (this.errorCode == null) {
               this.errorCode = var1;
               this.notifyAll();
            }
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun takeHeaders(): Headers {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield okhttp3/internal/http2/Http2Stream.readTimeout Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      // 06: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.enter ()V
      // 09: aload 0
      // 0a: getfield okhttp3/internal/http2/Http2Stream.headersQueue Ljava/util/ArrayDeque;
      // 0d: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 10: ifeq 21
      // 13: aload 0
      // 14: getfield okhttp3/internal/http2/Http2Stream.errorCode Lokhttp3/internal/http2/ErrorCode;
      // 17: ifnonnull 21
      // 1a: aload 0
      // 1b: invokevirtual okhttp3/internal/http2/Http2Stream.waitForIo$okhttp ()V
      // 1e: goto 09
      // 21: aload 0
      // 22: getfield okhttp3/internal/http2/Http2Stream.readTimeout Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      // 25: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.exitAndThrowIfTimedOut ()V
      // 28: aload 0
      // 29: getfield okhttp3/internal/http2/Http2Stream.headersQueue Ljava/util/ArrayDeque;
      // 2c: checkcast java/util/Collection
      // 2f: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 34: bipush 1
      // 35: ixor
      // 36: ifeq 51
      // 39: aload 0
      // 3a: getfield okhttp3/internal/http2/Http2Stream.headersQueue Ljava/util/ArrayDeque;
      // 3d: invokevirtual java/util/ArrayDeque.removeFirst ()Ljava/lang/Object;
      // 40: astore 1
      // 41: aload 1
      // 42: ldc_w "headersQueue.removeFirst()"
      // 45: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 48: aload 1
      // 49: checkcast okhttp3/Headers
      // 4c: astore 1
      // 4d: aload 0
      // 4e: monitorexit
      // 4f: aload 1
      // 50: areturn
      // 51: aload 0
      // 52: getfield okhttp3/internal/http2/Http2Stream.errorException Ljava/io/IOException;
      // 55: astore 1
      // 56: aload 1
      // 57: ifnull 62
      // 5a: aload 1
      // 5b: checkcast java/lang/Throwable
      // 5e: astore 1
      // 5f: goto 77
      // 62: aload 0
      // 63: getfield okhttp3/internal/http2/Http2Stream.errorCode Lokhttp3/internal/http2/ErrorCode;
      // 66: astore 1
      // 67: aload 1
      // 68: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 6b: new okhttp3/internal/http2/StreamResetException
      // 6e: dup
      // 6f: aload 1
      // 70: invokespecial okhttp3/internal/http2/StreamResetException.<init> (Lokhttp3/internal/http2/ErrorCode;)V
      // 73: astore 1
      // 74: goto 5a
      // 77: aload 1
      // 78: athrow
      // 79: astore 1
      // 7a: aload 0
      // 7b: getfield okhttp3/internal/http2/Http2Stream.readTimeout Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
      // 7e: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.exitAndThrowIfTimedOut ()V
      // 81: aload 1
      // 82: athrow
      // 83: astore 1
      // 84: aload 0
      // 85: monitorexit
      // 86: aload 1
      // 87: athrow
   }

   @Throws(java/io/IOException::class)
   public fun trailers(): Headers {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label77: {
         var var61: Headers;
         label78: {
            try {
               if (this.source.getFinished$okhttp() && this.source.getReceiveBuffer().exhausted() && this.source.getReadBuffer().exhausted()) {
                  var61 = this.source.getTrailers();
                  break label78;
               }
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label77;
            }

            label62: {
               try {
                  if (this.errorCode != null) {
                     var58 = this.errorException;
                     break label62;
                  }
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label77;
               }

               try {
                  throw (new IllegalStateException("too early; can't read the trailers yet")) as java.lang.Throwable;
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label77;
               }
            }

            if (var58 == null) {
               try {
                  var var59: ErrorCode = this.errorCode;
                  var58 = new StreamResetException(var59);
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label77;
               }
            }

            try {
               var60 = var58 as java.lang.Throwable;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label77;
            }

            try {
               throw var60;
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label77;
            }
         }

         if (var61 == null) {
            try {
               var61 = Util.EMPTY_HEADERS;
            } catch (java.lang.Throwable var2) {
               var10000 = var2;
               break label77;
            }
         }

         // $VF: monitorexit
         return var61;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/InterruptedIOException::class)
   internal fun waitForIo() {
      try {
         this.wait();
      } catch (InterruptedException var2) {
         Thread.currentThread().interrupt();
         throw (new InterruptedIOException()) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public fun writeHeaders(responseHeaders: List<Header>, outFinished: Boolean, flushHeaders: Boolean) {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         var var43: StringBuilder = new StringBuilder();
         var43.append("Thread ");
         var var40: Thread = Thread.currentThread();
         var43.append(var40.getName());
         var43.append(" MUST NOT hold lock on ");
         var43.append(this);
         throw (new AssertionError(var43.toString())) as java.lang.Throwable;
      } else {
         synchronized (this){} // $VF: monitorenter 

         label67: {
            var var10000: java.lang.Throwable;
            label73: {
               try {
                  this.hasResponseHeaders = true;
               } catch (java.lang.Throwable var12) {
                  var10000 = var12;
                  break label73;
               }

               if (var2) {
                  try {
                     this.sink.setFinished(true);
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label73;
                  }
               }

               label59:
               try {
                  break label67;
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label59;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         var var4: Boolean = var3;
         if (!var3) {
            var var42: Http2Connection = this.connection;
            synchronized (this.connection){} // $VF: monitorenter 

            label52: {
               var var44: java.lang.Throwable;
               label51: {
                  label50: {
                     label49: {
                        try {
                           if (this.connection.getWriteBytesTotal() >= this.connection.getWriteBytesMaximum()) {
                              break label49;
                           }
                        } catch (java.lang.Throwable var9) {
                           var44 = var9;
                           break label51;
                        }

                        var3 = false;
                        break label50;
                     }

                     var3 = true;
                  }

                  label43:
                  try {
                     break label52;
                  } catch (java.lang.Throwable var8) {
                     var44 = var8;
                     break label43;
                  }
               }

               // $VF: monitorexit
               throw var44;
            }

            // $VF: monitorexit
            var4 = var3;
         }

         this.connection.writeHeaders$okhttp(this.id, var2, var1);
         if (var4) {
            this.connection.flush();
         }
      }
   }

   public fun writeTimeout(): Timeout {
      return this.writeTimeout;
   }

   companion object Companion private constructor() {
      internal const val EMIT_BUFFER_SIZE: Long

   }

   internal inner class FramingSink(finished: Boolean) : Sink {
      Http2Stream this$0;

      public final var closed: Boolean
         internal set
      public final var finished: Boolean
         internal set
      private final val sendBuffer: Buffer
      public final var trailers: Headers?
         internal set

      init {
         this.this$0 = var1;
         this.finished = var2;
         this.sendBuffer = new Buffer();
      }

      @Throws(java/io/IOException::class)
      private fun emitFrame(outFinishedOnLastFrame: Boolean) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 04: astore 4
         // 06: aload 4
         // 08: monitorenter
         // 09: aload 0
         // 0a: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 0d: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteTimeout$okhttp ()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
         // 10: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.enter ()V
         // 13: aload 0
         // 14: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 17: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteBytesTotal ()J
         // 1a: aload 0
         // 1b: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 1e: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteBytesMaximum ()J
         // 21: lcmp
         // 22: iflt 47
         // 25: aload 0
         // 26: getfield okhttp3/internal/http2/Http2Stream$FramingSink.finished Z
         // 29: ifne 47
         // 2c: aload 0
         // 2d: getfield okhttp3/internal/http2/Http2Stream$FramingSink.closed Z
         // 30: ifne 47
         // 33: aload 0
         // 34: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 37: invokevirtual okhttp3/internal/http2/Http2Stream.getErrorCode$okhttp ()Lokhttp3/internal/http2/ErrorCode;
         // 3a: ifnonnull 47
         // 3d: aload 0
         // 3e: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 41: invokevirtual okhttp3/internal/http2/Http2Stream.waitForIo$okhttp ()V
         // 44: goto 13
         // 47: aload 0
         // 48: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 4b: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteTimeout$okhttp ()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
         // 4e: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.exitAndThrowIfTimedOut ()V
         // 51: aload 0
         // 52: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 55: invokevirtual okhttp3/internal/http2/Http2Stream.checkOutNotClosed$okhttp ()V
         // 58: aload 0
         // 59: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 5c: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteBytesMaximum ()J
         // 5f: aload 0
         // 60: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 63: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteBytesTotal ()J
         // 66: lsub
         // 67: aload 0
         // 68: getfield okhttp3/internal/http2/Http2Stream$FramingSink.sendBuffer Lokio/Buffer;
         // 6b: invokevirtual okio/Buffer.size ()J
         // 6e: invokestatic java/lang/Math.min (JJ)J
         // 71: lstore 2
         // 72: aload 0
         // 73: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // 76: astore 5
         // 78: aload 5
         // 7a: aload 5
         // 7c: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteBytesTotal ()J
         // 7f: lload 2
         // 80: ladd
         // 81: invokevirtual okhttp3/internal/http2/Http2Stream.setWriteBytesTotal$okhttp (J)V
         // 84: iload 1
         // 85: ifeq 99
         // 88: lload 2
         // 89: aload 0
         // 8a: getfield okhttp3/internal/http2/Http2Stream$FramingSink.sendBuffer Lokio/Buffer;
         // 8d: invokevirtual okio/Buffer.size ()J
         // 90: lcmp
         // 91: ifne 99
         // 94: bipush 1
         // 95: istore 1
         // 96: goto 9b
         // 99: bipush 0
         // 9a: istore 1
         // 9b: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 9e: astore 5
         // a0: aload 4
         // a2: monitorexit
         // a3: aload 0
         // a4: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // a7: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteTimeout$okhttp ()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
         // aa: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.enter ()V
         // ad: aload 0
         // ae: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // b1: invokevirtual okhttp3/internal/http2/Http2Stream.getConnection ()Lokhttp3/internal/http2/Http2Connection;
         // b4: aload 0
         // b5: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // b8: invokevirtual okhttp3/internal/http2/Http2Stream.getId ()I
         // bb: iload 1
         // bc: aload 0
         // bd: getfield okhttp3/internal/http2/Http2Stream$FramingSink.sendBuffer Lokio/Buffer;
         // c0: lload 2
         // c1: invokevirtual okhttp3/internal/http2/Http2Connection.writeData (IZLokio/Buffer;J)V
         // c4: aload 0
         // c5: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // c8: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteTimeout$okhttp ()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
         // cb: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.exitAndThrowIfTimedOut ()V
         // ce: return
         // cf: astore 4
         // d1: aload 0
         // d2: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // d5: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteTimeout$okhttp ()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
         // d8: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.exitAndThrowIfTimedOut ()V
         // db: aload 4
         // dd: athrow
         // de: astore 5
         // e0: aload 0
         // e1: getfield okhttp3/internal/http2/Http2Stream$FramingSink.this$0 Lokhttp3/internal/http2/Http2Stream;
         // e4: invokevirtual okhttp3/internal/http2/Http2Stream.getWriteTimeout$okhttp ()Lokhttp3/internal/http2/Http2Stream$StreamTimeout;
         // e7: invokevirtual okhttp3/internal/http2/Http2Stream$StreamTimeout.exitAndThrowIfTimedOut ()V
         // ea: aload 5
         // ec: athrow
         // ed: astore 5
         // ef: aload 4
         // f1: monitorexit
         // f2: aload 5
         // f4: athrow
      }

      @Throws(java/io/IOException::class)
      public override fun close() {
         var var4: Http2Stream = this.this$0;
         if (Util.assertionsEnabled && Thread.holdsLock(this.this$0)) {
            var var6: StringBuilder = new StringBuilder();
            var6.append("Thread ");
            var var35: Thread = Thread.currentThread();
            var6.append(var35.getName());
            var6.append(" MUST NOT hold lock on ");
            var6.append(var4);
            throw (new AssertionError(var6.toString())) as java.lang.Throwable;
         } else {
            label303: {
               var4 = this.this$0;
               synchronized (this.this$0){} // $VF: monitorenter 

               var var28: Boolean;
               label86: {
                  var var10000: java.lang.Throwable;
                  label92: {
                     try {
                        var28 = this.closed;
                     } catch (java.lang.Throwable var10) {
                        var10000 = var10;
                        break label92;
                     }

                     if (var28) {
                        // $VF: monitorexit
                        return;
                     }

                     label80: {
                        label79: {
                           try {
                              if (this.this$0.getErrorCode$okhttp() == null) {
                                 break label79;
                              }
                           } catch (java.lang.Throwable var9) {
                              var10000 = var9;
                              break label92;
                           }

                           var28 = false;
                           break label80;
                        }

                        var28 = true;
                     }

                     label73:
                     try {
                        break label86;
                     } catch (java.lang.Throwable var8) {
                        var10000 = var8;
                        break label73;
                     }
                  }

                  // $VF: monitorexit
                  throw var10000;
               }

               // $VF: monitorexit
               if (!this.this$0.getSink$okhttp().finished) {
                  var var1: Boolean;
                  if (this.sendBuffer.size() > 0L) {
                     var1 = 1;
                  } else {
                     var1 = 0;
                  }

                  var var2: Boolean;
                  if (this.trailers != null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (!var2) {
                     if (var1) {
                        while (this.sendBuffer.size() > 0L) {
                           this.emitFrame(true);
                        }
                     } else if (var28) {
                        this.this$0.getConnection().writeData(this.this$0.getId(), true, null, 0L);
                     }
                  } else {
                     while (this.sendBuffer.size() > 0L) {
                        this.emitFrame(false);
                     }

                     var var33: Http2Connection = this.this$0.getConnection();
                     var1 = this.this$0.getId();
                     var var30: Headers = this.trailers;
                     var33.writeHeaders$okhttp(var1, var28, Util.toHeaderList(var30));
                  }
               }

               var4 = this.this$0;
               synchronized (this.this$0){} // $VF: monitorenter 

               try {
                  this.closed = true;
               } catch (java.lang.Throwable var7) {
                  // $VF: monitorexit
               }

               // $VF: monitorexit
            }
         }
      }

      @Throws(java/io/IOException::class)
      public override fun flush() {
         var var1: Http2Stream = this.this$0;
         if (Util.assertionsEnabled && Thread.holdsLock(this.this$0)) {
            var var3: StringBuilder = new StringBuilder();
            var3.append("Thread ");
            var var6: Thread = Thread.currentThread();
            var3.append(var6.getName());
            var3.append(" MUST NOT hold lock on ");
            var3.append(var1);
            throw (new AssertionError(var3.toString())) as java.lang.Throwable;
         } else {
            synchronized (this.this$0) {
               this.this$0.checkOutNotClosed$okhttp();
            }

            while (this.sendBuffer.size() > 0L) {
               this.emitFrame(false);
               this.this$0.getConnection().flush();
            }
         }
      }

      public override fun timeout(): Timeout {
         return this.this$0.getWriteTimeout$okhttp();
      }

      @Throws(java/io/IOException::class)
      public override fun write(source: Buffer, byteCount: Long) {
         var var4: Http2Stream = this.this$0;
         if (Util.assertionsEnabled && Thread.holdsLock(this.this$0)) {
            var var6: StringBuilder = new StringBuilder();
            var6.append("Thread ");
            var var5: Thread = Thread.currentThread();
            var6.append(var5.getName());
            var6.append(" MUST NOT hold lock on ");
            var6.append(var4);
            throw (new AssertionError(var6.toString())) as java.lang.Throwable;
         } else {
            this.sendBuffer.write(var1, var2);

            while (this.sendBuffer.size() >= 16384L) {
               this.emitFrame(false);
            }
         }
      }
   }

   inner class FramingSource internal constructor(maxByteCount: Long, finished: Boolean) : Source {
      Http2Stream this$0;

      internal final var closed: Boolean
      internal final var finished: Boolean
      private final val maxByteCount: Long
      public final val readBuffer: Buffer
      public final val receiveBuffer: Buffer
      public final var trailers: Headers?
         internal set

      init {
         this.this$0 = var1;
         this.maxByteCount = var2;
         this.finished = var4;
         this.receiveBuffer = new Buffer();
         this.readBuffer = new Buffer();
      }

      private fun updateConnectionFlowControl(read: Long) {
         var var5: Http2Stream = this.this$0;
         if (Util.assertionsEnabled && Thread.holdsLock(this.this$0)) {
            var var3: StringBuilder = new StringBuilder();
            var3.append("Thread ");
            var var4: Thread = Thread.currentThread();
            var3.append(var4.getName());
            var3.append(" MUST NOT hold lock on ");
            var3.append(var5);
            throw (new AssertionError(var3.toString())) as java.lang.Throwable;
         } else {
            this.this$0.getConnection().updateConnectionFlowControl$okhttp(var1);
         }
      }

      @Throws(java/io/IOException::class)
      public override fun close() {
         var var3: Http2Stream = this.this$0;
         synchronized (this.this$0){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label31: {
            var var1: Long;
            var var4: Http2Stream;
            try {
               this.closed = true;
               var1 = this.readBuffer.size();
               this.readBuffer.clear();
               var4 = this.this$0;
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label31;
            }

            label28:
            if (var4 != null) {
               try {
                  var4.notifyAll();
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label28;
               }

               // $VF: monitorexit
               if (var1 > 0L) {
                  this.updateConnectionFlowControl(var1);
               }

               this.this$0.cancelStreamIfNecessary$okhttp();
               return;
            } else {
               label27:
               try {
                  throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label27;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      @Throws(java/io/IOException::class)
      public override fun read(sink: Buffer, byteCount: Long): Long {
         var var4: Boolean;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var var127: StringBuilder = new StringBuilder();
            var127.append("byteCount < 0: ");
            var127.append(var2);
            throw (new IllegalArgumentException(var127.toString().toString())) as java.lang.Throwable;
         } else {
            while (true) {
               var var11: IOException = null as IOException;
               var var12: Http2Stream = this.this$0;
               synchronized (this.this$0){} // $VF: monitorenter 

               var var10000: java.lang.Throwable;
               label131: {
                  try {
                     this.this$0.getReadTimeout$okhttp().enter();
                  } catch (java.lang.Throwable var23) {
                     var10000 = var23;
                     break label131;
                  }

                  label132: {
                     label119: {
                        try {
                           if (this.this$0.getErrorCode$okhttp() == null) {
                              break label119;
                           }

                           var11 = this.this$0.getErrorException$okhttp();
                        } catch (java.lang.Throwable var22) {
                           var10000 = var22;
                           break label132;
                        }

                        if (var11 == null) {
                           try {
                              var var129: ErrorCode = this.this$0.getErrorCode$okhttp();
                              var11 = new StreamResetException(var129);
                           } catch (java.lang.Throwable var18) {
                              var10000 = var18;
                              break label132;
                           }
                        }
                     }

                     var var5: Long;
                     label113: {
                        label112: {
                           label133: {
                              label110: {
                                 var var7: Long;
                                 var var9: Long;
                                 try {
                                    if (this.closed) {
                                       break label112;
                                    }

                                    if (this.readBuffer.size() <= 0L) {
                                       break label110;
                                    }

                                    var7 = this.readBuffer.read(var1, Math.min(var2, this.readBuffer.size()));
                                    this.this$0.setReadBytesTotal$okhttp(this.this$0.getReadBytesTotal() + var7);
                                    var9 = this.this$0.getReadBytesTotal() - this.this$0.getReadBytesAcknowledged();
                                 } catch (java.lang.Throwable var21) {
                                    var10000 = var21;
                                    break label132;
                                 }

                                 var5 = var7;
                                 if (var11 == null) {
                                    var5 = var7;

                                    try {
                                       if (var9 < (long)(this.this$0.getConnection().getOkHttpSettings().getInitialWindowSize() / 2)) {
                                          break label133;
                                       }

                                       this.this$0.getConnection().writeWindowUpdateLater$okhttp(this.this$0.getId(), var9);
                                       this.this$0.setReadBytesAcknowledged$okhttp(this.this$0.getReadBytesTotal());
                                    } catch (java.lang.Throwable var20) {
                                       var10000 = var20;
                                       break label132;
                                    }

                                    var5 = var7;
                                 }
                                 break label133;
                              }

                              label95: {
                                 try {
                                    if (this.finished) {
                                       break label95;
                                    }
                                 } catch (java.lang.Throwable var19) {
                                    var10000 = var19;
                                    break label132;
                                 }

                                 if (var11 == null) {
                                    try {
                                       this.this$0.waitForIo$okhttp();
                                    } catch (java.lang.Throwable var17) {
                                       var10000 = var17;
                                       break label132;
                                    }

                                    var5 = -1L;
                                    var4 = true;
                                    break label113;
                                 }
                              }

                              var5 = -1L;
                           }

                           var4 = false;
                           break label113;
                        }

                        try {
                           throw (new IOException("stream closed")) as java.lang.Throwable;
                        } catch (java.lang.Throwable var16) {
                           var10000 = var16;
                           break label132;
                        }
                     }

                     try {
                        this.this$0.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                     } catch (java.lang.Throwable var15) {
                        var10000 = var15;
                        break label131;
                     }

                     // $VF: monitorexit
                     if (!var4) {
                        if (var5 != -1L) {
                           this.updateConnectionFlowControl(var5);
                           return var5;
                        }

                        if (var11 == null) {
                           return -1L;
                        }

                        throw var11 as java.lang.Throwable;
                     }
                     continue;
                  }

                  var var124: java.lang.Throwable = var10000;

                  label74:
                  try {
                     this.this$0.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                     throw var124;
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label74;
                  }
               }

               // $VF: monitorexit
               throw var10000;
            }
         }
      }

      @Throws(java/io/IOException::class)
      internal fun receive(source: BufferedSource, byteCount: Long) {
         var var11: Http2Stream = this.this$0;
         var var6: Long = var2;
         if (Util.assertionsEnabled) {
            if (Thread.holdsLock(this.this$0)) {
               var var116: StringBuilder = new StringBuilder();
               var116.append("Thread ");
               var var106: Thread = Thread.currentThread();
               var116.append(var106.getName());
               var116.append(" MUST NOT hold lock on ");
               var116.append(var11);
               throw (new AssertionError(var116.toString())) as java.lang.Throwable;
            }

            var6 = var2;
         }

         while (var6 > 0L) {
            var11 = this.this$0;
            synchronized (this.this$0){} // $VF: monitorenter 

            var var4: Boolean;
            var var10: Boolean;
            label114: {
               var var10000: java.lang.Throwable;
               label122: {
                  var var8: Long;
                  try {
                     var10 = this.finished;
                     var8 = this.readBuffer.size();
                     var2 = this.maxByteCount;
                  } catch (java.lang.Throwable var21) {
                     var10000 = var21;
                     break label122;
                  }

                  if (var8 + var6 > var2) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  label109:
                  try {
                     break label114;
                  } catch (java.lang.Throwable var20) {
                     var10000 = var20;
                     break label109;
                  }
               }

               // $VF: monitorexit
               throw var10000;
            }

            // $VF: monitorexit
            if (var4) {
               var1.skip(var6);
               this.this$0.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
               return;
            }

            if (var10) {
               var1.skip(var6);
               return;
            }

            var2 = var1.read(this.receiveBuffer, var6);
            if (var2 != -1L) {
               var var111: Long = var6 - var2;
               var11 = this.this$0;
               synchronized (this.this$0){} // $VF: monitorenter 

               var var117: java.lang.Throwable;
               label748: {
                  label125: {
                     try {
                        if (this.closed) {
                           var2 = this.receiveBuffer.size();
                           this.receiveBuffer.clear();
                           break label125;
                        }
                     } catch (java.lang.Throwable var19) {
                        var117 = var19;
                        break label748;
                     }

                     label89: {
                        label88: {
                           try {
                              if (this.readBuffer.size() == 0L) {
                                 break label88;
                              }
                           } catch (java.lang.Throwable var18) {
                              var117 = var18;
                              break label748;
                           }

                           var4 = false;
                           break label89;
                        }

                        var4 = true;
                     }

                     try {
                        this.readBuffer.writeAll(this.receiveBuffer);
                     } catch (java.lang.Throwable var17) {
                        var117 = var17;
                        break label748;
                     }

                     if (var4) {
                        var var114: Http2Stream;
                        try {
                           var114 = this.this$0;
                        } catch (java.lang.Throwable var16) {
                           var117 = var16;
                           break label748;
                        }

                        if (var114 == null) {
                           try {
                              throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                           } catch (java.lang.Throwable var13) {
                              var117 = var13;
                              break label748;
                           }
                        }

                        try {
                           var114.notifyAll();
                        } catch (java.lang.Throwable var15) {
                           var117 = var15;
                           break label748;
                        }
                     }

                     var2 = 0L;
                  }

                  try {
                     ;
                  } catch (java.lang.Throwable var14) {
                     var117 = var14;
                     break label748;
                  }

                  // $VF: monitorexit
                  var6 = var111;
                  if (var2 > 0L) {
                     this.updateConnectionFlowControl(var2);
                     var6 = var111;
                  }
                  continue;
               }

               // $VF: monitorexit
               throw var117;
            }

            throw (new EOFException()) as java.lang.Throwable;
         }
      }

      public override fun timeout(): Timeout {
         return this.this$0.getReadTimeout$okhttp();
      }
   }

   internal inner class StreamTimeout : AsyncTimeout {
      Http2Stream this$0;


      @Throws(java/io/IOException::class)
      public fun exitAndThrowIfTimedOut() {
         if (this.exit()) {
            throw this.newTimeoutException(null) as java.lang.Throwable;
         }
      }

      protected override fun newTimeoutException(cause: IOException?): IOException {
         var var2: SocketTimeoutException = new SocketTimeoutException("timeout");
         if (var1 != null) {
            var2.initCause(var1);
         }

         return var2;
      }

      protected override fun timedOut() {
         this.this$0.closeLater(ErrorCode.CANCEL);
         this.this$0.getConnection().sendDegradedPingLater$okhttp();
      }
   }
}
