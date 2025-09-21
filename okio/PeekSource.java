package okio

internal class PeekSource(upstream: BufferedSource) : Source {
   private final val buffer: Buffer
   private final var closed: Boolean
   private final var expectedPos: Int
   private final var expectedSegment: Segment?
   private final var pos: Long
   private final val upstream: BufferedSource

   init {
      this.upstream = var1;
      var var3: Buffer = var1.getBuffer();
      this.buffer = var3;
      this.expectedSegment = var3.head;
      var var2: Int;
      if (var3.head != null) {
         var2 = var3.head.pos;
      } else {
         var2 = -1;
      }

      this.expectedPos = var2;
   }

   public override fun close() {
      this.closed = true;
   }

   public override fun read(sink: Buffer, byteCount: Long): Long {
      var var14: Long;
      var var6: Byte = (byte)(if ((var14 = var2 - 0L) == 0L) 0 else (if (var14 < 0L) -1 else 1));
      var var4: Boolean;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (!(this.closed xor true)) {
            throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
         } else {
            label41: {
               if (this.expectedSegment != null) {
                  var4 = false;
                  if (this.expectedSegment != this.buffer.head) {
                     break label41;
                  }

                  var var7: Int = this.expectedPos;
                  var var12: Segment = this.buffer.head;
                  var4 = false;
                  if (var7 != var12.pos) {
                     break label41;
                  }
               }

               var4 = true;
            }

            if (var4) {
               if (var6 == 0) {
                  return 0L;
               } else if (!this.upstream.request(this.pos + 1L)) {
                  return -1L;
               } else {
                  if (this.expectedSegment == null && this.buffer.head != null) {
                     this.expectedSegment = this.buffer.head;
                     var var13: Segment = this.buffer.head;
                     this.expectedPos = var13.pos;
                  }

                  var2 = Math.min(var2, this.buffer.size() - this.pos);
                  this.buffer.copyTo(var1, this.pos, var2);
                  this.pos += var2;
                  return var2;
               }
            } else {
               throw (new IllegalStateException("Peek source is invalid because upstream source was used".toString())) as java.lang.Throwable;
            }
         }
      } else {
         var var9: StringBuilder = new StringBuilder();
         var9.append("byteCount < 0: ");
         var9.append(var2);
         throw (new IllegalArgumentException(var9.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun timeout(): Timeout {
      return this.upstream.timeout();
   }
}
