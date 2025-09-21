package okio

import java.util.concurrent.atomic.AtomicReference

internal object SegmentPool private constructor() {
   @JvmStatic
   public SegmentPool INSTANCE = new SegmentPool();
   @JvmStatic
   private AtomicReference<Segment>[] hashBuckets;

   private final val HASH_BUCKET_COUNT: Int
   private final val LOCK: Segment = new Segment(new byte[0], 0, 0, false, false)
   public final val MAX_SIZE: Int = 65536
   public final val byteCount: Int
      public final get() {
         var var1: Segment = this.firstRef().get();
         return if (var1 != null) var1.limit else 0;
      }

   private final val hashBuckets: Array<AtomicReference<Segment?>>

   @JvmStatic
   fun {
      var var0: Int = 0;
      var var1: Int = Integer.highestOneBit(Runtime.getRuntime().availableProcessors() * 2 - 1);
      HASH_BUCKET_COUNT = var1;

      var var2: Array<AtomicReference>;
      for (var2 = new AtomicReference[var1]; var0 < var1; var0++) {
         var2[var0] = new AtomicReference();
      }

      hashBuckets = var2;
   }


   private fun firstRef(): AtomicReference<Segment?> {
      var var2: Thread = Thread.currentThread();
      return hashBuckets[(int)(var2.getId() and (long)HASH_BUCKET_COUNT - 1L)];
   }

   @JvmStatic
   public fun recycle(segment: Segment) {
      var var1: Boolean;
      if (var0.next == null && var0.prev == null) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      if (var1) {
         if (!var0.shared) {
            var var3: AtomicReference = INSTANCE.firstRef();
            var var2: Segment = var3.get() as Segment;
            if (var2 != LOCK) {
               if (var2 != null) {
                  var1 = var2.limit;
               } else {
                  var1 = 0;
               }

               if (var1 < MAX_SIZE) {
                  var0.next = var2;
                  var0.pos = 0;
                  var0.limit = var1 + 8192;
                  if (!var3.compareAndSet(var2, var0)) {
                     var0.next = null as Segment;
                  }
               }
            }
         }
      } else {
         throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
      }
   }

   @JvmStatic
   public fun take(): Segment {
      var var2: AtomicReference = INSTANCE.firstRef();
      var var0: Segment = LOCK;
      var var1: Segment = var2.getAndSet(LOCK);
      if (var1 === var0) {
         return new Segment();
      } else if (var1 == null) {
         var2.set(null);
         return new Segment();
      } else {
         var2.set(var1.next);
         var1.next = null as Segment;
         var1.limit = 0;
         return var1;
      }
   }
}
