package kotlin.ranges

private class OpenEndDoubleRange(start: Double, endExclusive: Double) : OpenEndRange<java.lang.Double> {
   private final val _endExclusive: Double
   private final val _start: Double
   public open val endExclusive: Double
      public open get() {
         return this._endExclusive;
      }

   public open val start: Double
      public open get() {
         return this._start;
      }


   init {
      this._start = var1;
      this._endExclusive = var3;
   }

   private fun lessThanOrEquals(a: Double, b: Double): Boolean {
      var var5: Boolean;
      if (var1 <= var3) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public open operator fun contains(value: Double): Boolean {
      var var3: Boolean;
      if (var1 >= this._start && var1 < this._endExclusive) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public override operator fun equals(other: Any?): Boolean {
      if (var1 is OpenEndDoubleRange) {
         if (this.isEmpty() && var1.isEmpty()) {
            return true;
         }

         var1 = var1;
         var var4: Boolean;
         if (this._start == var1._start) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            if (this._endExclusive == var1._endExclusive) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               return true;
            }
         }
      }

      return false;
   }

   public override fun hashCode(): Int {
      var var1: Int;
      if (this.isEmpty()) {
         var1 = -1;
      } else {
         var1 = ClosedDoubleRange$$ExternalSyntheticBackport0.m(this._start) * 31 + ClosedDoubleRange$$ExternalSyntheticBackport0.m(this._endExclusive);
      }

      return var1;
   }

   public override fun isEmpty(): Boolean {
      var var1: Boolean;
      if (!(this._start < this._endExclusive)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append(this._start);
      var1.append("..<");
      var1.append(this._endExclusive);
      return var1.toString();
   }
}
