package kotlin.ranges

import kotlin.jvm.internal.Intrinsics

class CharRange(start: Char, endInclusive: Char) : CharProgression(var1, var2, 1), ClosedRange<Character>, OpenEndRange<Character> {
   @JvmStatic
   public CharRange.Companion Companion = new CharRange.Companion(null);
   @JvmStatic
   private CharRange EMPTY = new CharRange('\u0001', '\u0000');

   public open val endExclusive: Char
      public open get() {
         if (this.getLast() != '\uffff') {
            return (char)(this.getLast() + 1);
         } else {
            throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString());
         }
      }

   public open val endInclusive: Char
      public open get() {
         return this.getLast();
      }

   public open val start: Char
      public open get() {
         return this.getFirst();
      }



   public open operator fun contains(value: Char): Boolean {
      var var2: Boolean;
      if (Intrinsics.compare(this.getFirst(), var1) <= 0 && Intrinsics.compare(var1, this.getLast()) <= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public override operator fun equals(other: Any?): Boolean {
      if (var1 is CharRange) {
         if (this.isEmpty() && (var1 as CharRange).isEmpty()) {
            return true;
         }

         if (this.getFirst() == (var1 as CharRange).getFirst() && this.getLast() == (var1 as CharRange).getLast()) {
            return true;
         }
      }

      return false;
   }

   public override fun hashCode(): Int {
      var var1: Int;
      if (this.isEmpty()) {
         var1 = -1;
      } else {
         var1 = this.getFirst() * 31 + this.getLast();
      }

      return var1;
   }

   public override fun isEmpty(): Boolean {
      var var1: Boolean;
      if (Intrinsics.compare(this.getFirst(), this.getLast()) > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.getFirst());
      var1.append("..");
      var1.append(this.getLast());
      return var1.toString();
   }

   companion object Companion private constructor() {
      public final val EMPTY: CharRange

   }
}
