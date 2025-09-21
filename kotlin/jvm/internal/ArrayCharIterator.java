package kotlin.jvm.internal

import java.util.NoSuchElementException

private class ArrayCharIterator(array: CharArray) : CharIterator {
   private final val array: CharArray
   private final var index: Int

   init {
      this.array = var1;
   }

   public override operator fun hasNext(): Boolean {
      var var1: Boolean;
      if (this.index < this.array.length) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override fun nextChar(): Char {
      var var2: Int;
      var var3: CharArray;
      try {
         var3 = this.array;
         var2 = this.index++;
      } catch (ArrayIndexOutOfBoundsException var4) {
         this.index--;
         throw new NoSuchElementException(var4.getMessage());
      }

      return var3[var2];
   }
}
