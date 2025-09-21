package kotlin.collections

import java.util.Arrays
import java.util.RandomAccess

private class RingBuffer<T>(vararg buffer: Any, filledSize: Int) : AbstractList<T>, RandomAccess {
   private Object[] buffer;

   private final val buffer: Array<Any?>
   private final val capacity: Int
   public open var size: Int
      private set
   private final var startIndex: Int

   public constructor(capacity: Int) : this(new Object[var1], 0)
   init {
      this.buffer = var1;
      var var3: Boolean;
      if (var2 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (var2 <= var1.length) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.capacity = var1.length;
            this.size = var2;
         } else {
            var var5: StringBuilder = new StringBuilder();
            var5.append("ring buffer filled size: ");
            var5.append(var2);
            var5.append(" cannot be larger than the buffer size: ");
            var5.append(var1.length);
            throw new IllegalArgumentException(var5.toString().toString());
         }
      } else {
         var var6: StringBuilder = new StringBuilder();
         var6.append("ring buffer filled size should not be negative but it is ");
         var6.append(var2);
         throw new IllegalArgumentException(var6.toString().toString());
      }
   }

   private inline fun Int.forward(n: Int): Int {
      return (var1 + var2) % access$getCapacity$p(this);
   }

   public fun add(element: Any) {
      if (!this.isFull()) {
         this.buffer[(this.startIndex + this.size()) % access$getCapacity$p(this)] = var1;
         this.size = this.size() + 1;
      } else {
         throw new IllegalStateException("ring buffer is full");
      }
   }

   public fun expanded(maxCapacity: Int): RingBuffer<Any> {
      var1 = RangesKt.coerceAtMost(this.capacity + (this.capacity shr 1) + 1, var1);
      var var3: Array<Any>;
      if (this.startIndex == 0) {
         var3 = Arrays.copyOf(this.buffer, var1);
      } else {
         var3 = this.toArray(new Object[var1]);
      }

      return new RingBuffer<>(var3, this.size());
   }

   public override operator fun get(index: Int): Any {
      AbstractList.Companion.checkElementIndex$kotlin_stdlib(var1, this.size());
      return (T)this.buffer[(this.startIndex + var1) % access$getCapacity$p(this)];
   }

   public fun isFull(): Boolean {
      var var1: Boolean;
      if (this.size() == this.capacity) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override operator fun iterator(): Iterator<Any> {
      return new AbstractIterator<T>(this) {
         private int count;
         private int index;
         final RingBuffer<T> this$0;

         {
            this.this$0 = var1;
            this.count = var1.size();
            this.index = RingBuffer.access$getStartIndex$p(var1);
         }

         @Override
         protected void computeNext() {
            if (this.count == 0) {
               this.done();
            } else {
               this.setNext((T)RingBuffer.access$getBuffer$p(this.this$0)[this.index]);
               this.index = (this.index + 1) % RingBuffer.access$getCapacity$p(this.this$0);
               this.count--;
            }
         }
      };
   }

   public fun removeFirst(n: Int) {
      var var2: Boolean;
      if (var1 >= 0) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      if (var2) {
         if (var1 <= this.size()) {
            var2 = (boolean)1;
         } else {
            var2 = (boolean)0;
         }

         if (var2) {
            if (var1 > 0) {
               var var7: Int = this.startIndex;
               var2 = (this.startIndex + var1) % access$getCapacity$p(this);
               if (var7 > var2) {
                  ArraysKt.fill(this.buffer, null, var7, this.capacity);
                  ArraysKt.fill(this.buffer, null, 0, var2);
               } else {
                  ArraysKt.fill(this.buffer, null, var7, var2);
               }

               this.startIndex = var2;
               this.size = this.size() - var1;
            }
         } else {
            var var8: StringBuilder = new StringBuilder();
            var8.append("n shouldn't be greater than the buffer size: n = ");
            var8.append(var1);
            var8.append(", size = ");
            var8.append(this.size());
            throw new IllegalArgumentException(var8.toString().toString());
         }
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("n shouldn't be negative but it is ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString().toString());
      }
   }

   protected override fun toArray(): Array<Any?> {
      return this.toArray(new Object[this.size()]);
   }

   protected override fun <T> toArray(array: Array<T>): Array<T> {
      var var8: Array<Any> = var1;
      if (var1.length < this.size()) {
         var8 = Arrays.copyOf(var1, this.size());
      }

      var var7: Int = this.size();
      var var4: Int = this.startIndex;
      var var6: Byte = 0;
      var var2: Int = 0;

      var var3: Int;
      var var5: Int;
      while (true) {
         var3 = var6;
         var5 = var2;
         if (var2 >= var7) {
            break;
         }

         var3 = var6;
         var5 = var2;
         if (var4 >= this.capacity) {
            break;
         }

         var8[var2] = this.buffer[var4];
         var2++;
         var4++;
      }

      while (var5 < var7) {
         var8[var5] = this.buffer[var3];
         var5++;
         var3++;
      }

      if (var8.length > this.size()) {
         var8[this.size()] = null;
      }

      return (T[])var8;
   }
}
