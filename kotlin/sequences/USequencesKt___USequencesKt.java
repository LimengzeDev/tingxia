package kotlin.sequences

// $VF: Class flags could not be determined
internal class USequencesKt___USequencesKt {
   open fun USequencesKt___USequencesKt() {
   }

   @JvmStatic
   public fun Sequence<UByte>.sum(): UInt {
      var var2: java.util.Iterator = var0.iterator();
      var var1: Int = 0;

      while (var2.hasNext()) {
         var1 = UInt.constructor-impl(var1 + UInt.constructor-impl((var2.next() as UByte).unbox-impl() and 255));
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<UInt>.sum(): UInt {
      var var2: java.util.Iterator = var0.iterator();
      var var1: Int = 0;

      while (var2.hasNext()) {
         var1 = UInt.constructor-impl(var1 + (var2.next() as UInt).unbox-impl());
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<ULong>.sum(): ULong {
      var var3: java.util.Iterator = var0.iterator();
      var var1: Long = 0L;

      while (var3.hasNext()) {
         var1 = ULong.constructor-impl(var1 + (var3.next() as ULong).unbox-impl());
      }

      return var1;
   }

   @JvmStatic
   public fun Sequence<UShort>.sum(): UInt {
      var var2: java.util.Iterator = var0.iterator();
      var var1: Int = 0;

      while (var2.hasNext()) {
         var1 = UInt.constructor-impl(var1 + UInt.constructor-impl((var2.next() as UShort).unbox-impl() and '\uffff'));
      }

      return var1;
   }
}
