package okio

import java.util.Arrays

internal class Segment {
   @JvmStatic
   public Segment.Companion Companion = new Segment.Companion(null);
   @JvmStatic
   public int SHARE_MINIMUM = 1024;
   @JvmStatic
   public int SIZE = 8192;

   public final val data: ByteArray
   public final var limit: Int
      private set
   public final var next: Segment?
      private set
   public final var owner: Boolean
      private set
   public final var pos: Int
      private set
   public final var prev: Segment?
      private set
   public final var shared: Boolean
      private set

   public constructor()  {
      this.data = new byte[8192];
      this.owner = true;
      this.shared = false;
   }

   public constructor(data: ByteArray, pos: Int, limit: Int, shared: Boolean, owner: Boolean)  {
      this.data = var1;
      this.pos = var2;
      this.limit = var3;
      this.shared = var4;
      this.owner = var5;
   }

   public fun compact() {
      var var6: Segment = this.prev;
      var var1: Boolean;
      if (this.prev != this) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      if (var1) {
         if (var6.owner) {
            var var3: Int = this.limit - this.pos;
            var var8: Segment = this.prev;
            var var4: Int = var8.limit;
            var8 = this.prev;
            if (var8.shared) {
               var1 = 0;
            } else {
               var8 = this.prev;
               var1 = var8.pos;
            }

            if (var3 <= 8192 - var4 + var1) {
               var8 = this.prev;
               this.writeTo(var8, var3);
               this.pop();
               SegmentPool.recycle(this);
            }
         }
      } else {
         throw (new IllegalStateException("cannot compact".toString())) as java.lang.Throwable;
      }
   }

   public fun pop(): Segment? {
      var var1: Segment = this.next;
      if (this.next === this) {
         var1 = null;
      }

      var var2: Segment = this.prev;
      var2.next = this.next;
      var2 = this.next;
      var2.prev = this.prev;
      this.next = null as Segment;
      this.prev = null as Segment;
      return var1;
   }

   public fun push(segment: Segment): Segment {
      var1.prev = this;
      var1.next = this.next;
      var var2: Segment = this.next;
      var2.prev = var1;
      this.next = var1;
      return var1;
   }

   public fun sharedCopy(): Segment {
      this.shared = true;
      return new Segment(this.data, this.pos, this.limit, true, false);
   }

   public fun split(byteCount: Int): Segment {
      var var2: Boolean;
      if (var1 > 0 && var1 <= this.limit - this.pos) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var var3: Segment;
         if (var1 >= 1024) {
            var3 = this.sharedCopy();
         } else {
            var3 = SegmentPool.take();
            ArraysKt.copyInto$default(this.data, var3.data, 0, this.pos, this.pos + var1, 2, null);
         }

         var3.limit = var3.pos + var1;
         this.pos += var1;
         var var7: Segment = this.prev;
         var7.push(var3);
         return var3;
      } else {
         throw (new IllegalArgumentException("byteCount out of range".toString())) as java.lang.Throwable;
      }
   }

   public fun unsharedCopy(): Segment {
      var var2: ByteArray = Arrays.copyOf(this.data, this.data.length);
      return new Segment(var2, this.pos, this.limit, false, true);
   }

   public fun writeTo(sink: Segment, byteCount: Int) {
      if (var1.owner) {
         if (var1.limit + var2 > 8192) {
            if (var1.shared) {
               throw (new IllegalArgumentException()) as java.lang.Throwable;
            }

            if (var1.limit + var2 - var1.pos > 8192) {
               throw (new IllegalArgumentException()) as java.lang.Throwable;
            }

            ArraysKt.copyInto$default(var1.data, var1.data, 0, var1.pos, var1.limit, 2, null);
            var1.limit = var1.limit - var1.pos;
            var1.pos = 0;
         }

         ArraysKt.copyInto(this.data, var1.data, var1.limit, this.pos, this.pos + var2);
         var1.limit += var2;
         this.pos += var2;
      } else {
         throw (new IllegalStateException("only owner can write".toString())) as java.lang.Throwable;
      }
   }

   companion object Companion private constructor() {
      public const val SHARE_MINIMUM: Int
      public const val SIZE: Int

   }
}
