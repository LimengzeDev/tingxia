package okhttp3

import java.io.Closeable
import java.net.ProtocolException
import java.util.concurrent.TimeUnit
import okhttp3.internal.http1.HeadersReader
import okio.Buffer
import okio.BufferedSource
import okio.ByteString
import okio.Okio
import okio.Options
import okio.Source
import okio.Timeout

class MultipartReader(source: BufferedSource, boundary: String) : Closeable {
   @JvmStatic
   public MultipartReader.Companion Companion = new MultipartReader.Companion(null);
   @JvmStatic
   private Options afterBoundaryOptions = Options.Companion
      .of(
         ByteString.Companion.encodeUtf8("\r\n"),
         ByteString.Companion.encodeUtf8("--"),
         ByteString.Companion.encodeUtf8(" "),
         ByteString.Companion.encodeUtf8("\t")
      );

   public final val boundary: String
   private final var closed: Boolean
   private final val crlfDashDashBoundary: ByteString
   private final var currentPart: okhttp3.MultipartReader.PartSource?
   private final val dashDashBoundary: ByteString
   private final var noMoreParts: Boolean
   private final var partCount: Int
   private final val source: BufferedSource

   public constructor(response: ResponseBody)  {
      var var2: BufferedSource = var1.source();
      var var3: MediaType = var1.contentType();
      if (var3 != null) {
         var var4: java.lang.String = var3.parameter("boundary");
         if (var4 != null) {
            this(var2, var4);
            return;
         }
      }

      throw (new ProtocolException("expected the Content-Type to have a boundary parameter")) as java.lang.Throwable;
   }

   init {
      this.source = var1;
      this.boundary = var2;
      this.dashDashBoundary = new Buffer().writeUtf8("--").writeUtf8(var2).readByteString();
      this.crlfDashDashBoundary = new Buffer().writeUtf8("\r\n--").writeUtf8(var2).readByteString();
   }

   private fun currentPartBytesRemaining(maxResult: Long): Long {
      this.source.require((long)this.crlfDashDashBoundary.size());
      var var3: Long = this.source.getBuffer().indexOf(this.crlfDashDashBoundary);
      if (var3 == -1L) {
         var1 = Math.min(var1, this.source.getBuffer().size() - (long)this.crlfDashDashBoundary.size() + 1L);
      } else {
         var1 = Math.min(var1, var3);
      }

      return var1;
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      if (!this.closed) {
         this.closed = true;
         this.currentPart = null as MultipartReader.PartSource;
         this.source.close();
      }
   }

   @Throws(java/io/IOException::class)
   public fun nextPart(): okhttp3.MultipartReader.Part? {
      if (this.closed xor true) {
         if (this.noMoreParts) {
            return null;
         } else {
            if (this.partCount == 0 && this.source.rangeEquals(0L, this.dashDashBoundary)) {
               this.source.skip((long)this.dashDashBoundary.size());
            } else {
               while (true) {
                  var var3: Long = this.currentPartBytesRemaining(8192L);
                  if (var3 == 0L) {
                     this.source.skip((long)this.crlfDashDashBoundary.size());
                     break;
                  }

                  this.source.skip(var3);
               }
            }

            var var1: Boolean = false;

            while (true) {
               var var2: Int = this.source.select(afterBoundaryOptions);
               if (var2 == -1) {
                  throw (new ProtocolException("unexpected characters after boundary")) as java.lang.Throwable;
               }

               if (var2 == 0) {
                  this.partCount++;
                  var var5: Headers = new HeadersReader(this.source).readHeaders();
                  var var6: MultipartReader.PartSource = new MultipartReader.PartSource(this);
                  this.currentPart = var6;
                  return new MultipartReader.Part(var5, Okio.buffer(var6));
               }

               if (var2 == 1) {
                  if (!var1) {
                     if (this.partCount != 0) {
                        this.noMoreParts = true;
                        return null;
                     }

                     throw (new ProtocolException("expected at least 1 part")) as java.lang.Throwable;
                  }

                  throw (new ProtocolException("unexpected characters after boundary")) as java.lang.Throwable;
               }

               if (var2 == 2 || var2 == 3) {
                  var1 = true;
               }
            }
         }
      } else {
         throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
      }
   }

   internal companion object Companion private constructor() {
      public final val afterBoundaryOptions: Options

   }

   class Part(headers: Headers, body: BufferedSource) : Closeable {
      public final val body: BufferedSource
      public final val headers: Headers

      init {
         this.headers = var1;
         this.body = var2;
      }

      public override fun close() {
         this.body.close();
      }
   }

   private inner class PartSource : Source {
      MultipartReader this$0;

      private final val timeout: Timeout

      init {
         this.this$0 = var1;
         this.timeout = new Timeout();
      }

      public override fun close() {
         if (MultipartReader.access$getCurrentPart$p(this.this$0) == this) {
            MultipartReader.access$setCurrentPart$p(this.this$0, null as MultipartReader.PartSource);
         }
      }

      public override fun read(sink: Buffer, byteCount: Long): Long {
         var var4: Boolean;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            if (!(MultipartReader.access$getCurrentPart$p(this.this$0) == this)) {
               throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
            } else {
               var var9: Timeout = MultipartReader.access$getSource$p(this.this$0).timeout();
               var var10: Timeout = this.timeout;
               var var5: Long = var9.timeoutNanos();
               var9.timeout(Timeout.Companion.minTimeout(var10.timeoutNanos(), var9.timeoutNanos()), TimeUnit.NANOSECONDS);
               if (var9.hasDeadline()) {
                  var var7: Long = var9.deadlineNanoTime();
                  if (var10.hasDeadline()) {
                     var9.deadlineNanoTime(Math.min(var9.deadlineNanoTime(), var10.deadlineNanoTime()));
                  }

                  label88: {
                     var var38: java.lang.Throwable;
                     label89: {
                        try {
                           var2 = MultipartReader.access$currentPartBytesRemaining(this.this$0, var2);
                        } catch (java.lang.Throwable var12) {
                           var38 = var12;
                           break label89;
                        }

                        if (var2 == 0L) {
                           var2 = -1L;
                           break label88;
                        }

                        label57:
                        try {
                           var2 = MultipartReader.access$getSource$p(this.this$0).read(var1, var2);
                           break label88;
                        } catch (java.lang.Throwable var11) {
                           var38 = var11;
                           break label57;
                        }
                     }

                     var9.timeout(var5, TimeUnit.NANOSECONDS);
                     if (var10.hasDeadline()) {
                        var9.deadlineNanoTime(var7);
                     }

                     throw var38;
                  }

                  var9.timeout(var5, TimeUnit.NANOSECONDS);
                  if (var10.hasDeadline()) {
                     var9.deadlineNanoTime(var7);
                  }

                  return var2;
               } else {
                  if (var10.hasDeadline()) {
                     var9.deadlineNanoTime(var10.deadlineNanoTime());
                  }

                  label90: {
                     var var10000: java.lang.Throwable;
                     label91: {
                        try {
                           var2 = MultipartReader.access$currentPartBytesRemaining(this.this$0, var2);
                        } catch (java.lang.Throwable var14) {
                           var10000 = var14;
                           break label91;
                        }

                        if (var2 == 0L) {
                           var2 = -1L;
                           break label90;
                        }

                        label71:
                        try {
                           var2 = MultipartReader.access$getSource$p(this.this$0).read(var1, var2);
                           break label90;
                        } catch (java.lang.Throwable var13) {
                           var10000 = var13;
                           break label71;
                        }
                     }

                     var9.timeout(var5, TimeUnit.NANOSECONDS);
                     if (var10.hasDeadline()) {
                        var9.clearDeadline();
                     }

                     throw var10000;
                  }

                  var9.timeout(var5, TimeUnit.NANOSECONDS);
                  if (var10.hasDeadline()) {
                     var9.clearDeadline();
                  }

                  return var2;
               }
            }
         } else {
            var var31: StringBuilder = new StringBuilder();
            var31.append("byteCount < 0: ");
            var31.append(var2);
            throw (new IllegalArgumentException(var31.toString().toString())) as java.lang.Throwable;
         }
      }

      public override fun timeout(): Timeout {
         return this.timeout;
      }
   }
}
