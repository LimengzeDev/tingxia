package kotlin.time

private fun checkInfiniteSumDefined(longNs: Long, duration: Duration, durationNs: Long): Long {
   if (Duration.isInfinite-impl(var2) && (var0 xor var4) < 0L) {
      throw new IllegalArgumentException("Summing infinities of different signs");
   } else {
      return var0;
   }
}

private inline fun Long.isSaturated(): Boolean {
   var var2: Boolean;
   if ((var0 - 1L or 1L) == java.lang.Long.MAX_VALUE) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

internal fun saturatingAdd(longNs: Long, duration: Duration): Long {
   var var8: Long = Duration.getInWholeNanoseconds-impl(var2);
   var var4: Boolean;
   if ((var0 - 1L or 1L) == java.lang.Long.MAX_VALUE) {
      var4 = true;
   } else {
      var4 = false;
   }

   if (var4) {
      return checkInfiniteSumDefined-PjuGub4(var0, var2, var8);
   } else {
      if ((1L or var8 - 1L) == java.lang.Long.MAX_VALUE) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         return saturatingAddInHalves-pTJri5U(var0, var2);
      } else {
         var2 = var0 + var8;
         if (((var0 xor var0 + var8) and (var8 xor var0 + var8)) < 0L) {
            var2 = java.lang.Long.MAX_VALUE;
            if (var0 < 0L) {
               var2 = java.lang.Long.MIN_VALUE;
            }

            return var2;
         } else {
            return var2;
         }
      }
   }
}

private fun saturatingAddInHalves(longNs: Long, duration: Duration): Long {
   var var5: Long = Duration.div-UwyO8pc(var2, 2);
   var var4: Boolean;
   if ((Duration.getInWholeNanoseconds-impl(var5) - 1L or 1L) == java.lang.Long.MAX_VALUE) {
      var4 = true;
   } else {
      var4 = false;
   }

   return if (var4)
      (long)((double)var0 + Duration.toDouble-impl(var2, DurationUnit.NANOSECONDS))
      else
      saturatingAdd-pTJri5U(saturatingAdd-pTJri5U(var0, var5), Duration.minus-LRDsOJo(var2, var5));
}

internal fun saturatingDiff(valueNs: Long, originNs: Long): Duration {
   var var4: Boolean;
   if ((1L or var2 - 1L) == java.lang.Long.MAX_VALUE) {
      var4 = true;
   } else {
      var4 = false;
   }

   return if (var4) Duration.unaryMinus-UwyO8pc(DurationKt.toDuration(var2, DurationUnit.DAYS)) else saturatingFiniteDiff(var0, var2);
}

private fun saturatingFiniteDiff(value1Ns: Long, value2Ns: Long): Duration {
   var var4: Long = var0 - var2;
   if (((var0 - var2 xor var0) and (var0 - var2 xor var2).inv()) < 0L) {
      var4 = (long)1000000;
      var var6: Long = var0 / (long)1000000;
      var var8: Long = var2 / (long)1000000;
      var var13: Duration.Companion = Duration.Companion;
      var6 = DurationKt.toDuration(var6 - var8, DurationUnit.MILLISECONDS);
      var13 = Duration.Companion;
      return Duration.plus-LRDsOJo(var6, DurationKt.toDuration(var0 % var4 - var2 % var4, DurationUnit.NANOSECONDS));
   } else {
      var var10: Duration.Companion = Duration.Companion;
      return DurationKt.toDuration(var4, DurationUnit.NANOSECONDS);
   }
}

internal fun saturatingOriginsDiff(origin1Ns: Long, origin2Ns: Long): Duration {
   var var4: Boolean;
   if ((var2 - 1L or 1L) == java.lang.Long.MAX_VALUE) {
      var4 = true;
   } else {
      var4 = false;
   }

   if (var4) {
      return if (var0 == var2) Duration.Companion.getZERO-UwyO8pc() else Duration.unaryMinus-UwyO8pc(DurationKt.toDuration(var2, DurationUnit.DAYS));
   } else {
      if ((1L or var0 - 1L) == java.lang.Long.MAX_VALUE) {
         var4 = true;
      } else {
         var4 = false;
      }

      return if (var4) DurationKt.toDuration(var0, DurationUnit.DAYS) else saturatingFiniteDiff(var0, var2);
   }
}

