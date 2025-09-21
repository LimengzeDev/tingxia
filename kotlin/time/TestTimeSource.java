package kotlin.time

class TestTimeSource : AbstractLongTimeSource(DurationUnit.NANOSECONDS) {
   private final var reading: Long


   private fun overflow(duration: Duration) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("TestTimeSource will overflow if its reading ");
      var3.append(this.reading);
      var3.append(DurationUnitKt.shortName(this.getUnit()));
      var3.append(" is advanced by ");
      var3.append(Duration.toString-impl(var1));
      var3.append('.');
      throw new IllegalStateException(var3.toString());
   }

   public operator fun plusAssign(duration: Duration) {
      var var11: Long = Duration.toLong-impl(var1, this.getUnit());
      var var5: Long;
      if (var11 != java.lang.Long.MIN_VALUE && var11 != java.lang.Long.MAX_VALUE) {
         var var7: Long = this.reading + var11;
         var5 = this.reading + var11;
         if ((var11 xor this.reading) >= 0L) {
            var5 = var7;
            if ((this.reading xor var7) < 0L) {
               this.overflow-LRDsOJo(var1);
               var5 = var7;
            }
         }
      } else {
         var var13: Double = (double)this.reading + Duration.toDouble-impl(var1, this.getUnit());
         if (var13 > 9.223372E18F || var13 < -9.223372E18F) {
            this.overflow-LRDsOJo(var1);
         }

         var5 = (long)var13;
      }

      this.reading = var5;
   }

   protected override fun read(): Long {
      return this.reading;
   }
}
