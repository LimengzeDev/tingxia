package kotlin.jvm.internal

abstract class PrimitiveSpreadBuilder<T> {
   private T[] spreads;

   protected final var position: Int
      internal set
   private final val size: Int
   private final val spreads: Array<Any?>

   open fun PrimitiveSpreadBuilder(var1: Int) {
      this.size = var1;
      this.spreads = (T[])(new Object[var1]);
   }

   public fun addSpread(spreadArgument: Any) {
      this.spreads[this.position++] = (T)var1;
   }

   protected abstract fun Any.getSize(): Int {
   }

   protected fun size(): Int {
      var var1: Int = 0;
      var var4: IntIterator = new IntRange(0, this.size - 1).iterator();

      while (var4.hasNext()) {
         var var3: Any = this.spreads[var4.nextInt()];
         var var6: Int;
         if (var3 != null) {
            var6 = this.getSize((T)var3);
         } else {
            var6 = 1;
         }

         var1 += var6;
      }

      return var1;
   }

   protected fun toArray(values: Any, result: Any): Any {
      var var7: IntIterator = new IntRange(0, this.size - 1).iterator();
      var var4: Int = 0;
      var var3: Int = 0;

      while (var7.hasNext()) {
         var var6: Int = var7.nextInt();
         var var8: Any = this.spreads[var6];
         if (this.spreads[var6] != null) {
            var var5: Int = var3;
            if (var4 < var6) {
               var5 = var6 - var4;
               System.arraycopy(var1, var4, var2, var3, var6 - var4);
               var5 = var3 + var5;
            }

            var3 = this.getSize((T)var8);
            System.arraycopy(var8, 0, var2, var5, var3);
            var3 = var5 + var3;
            var4 = var6 + 1;
         }
      }

      if (var4 < this.size) {
         System.arraycopy(var1, var4, var2, var3, this.size - var4);
      }

      return (T)var2;
   }
}
