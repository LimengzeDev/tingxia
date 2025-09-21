package kotlin.time

import kotlin.math.MathKt

internal const val MAX_MILLIS: Long = 4611686018427387903L
internal const val MAX_NANOS: Long = 4611686018426999999L
private const val MAX_NANOS_IN_MILLIS: Long = 4611686018426L
internal const val NANOS_IN_MILLIS: Int = 1000000
public final val days: Duration
   public final get() {
      return toDuration(var0, DurationUnit.DAYS);
   }

public final val days: Duration
   public final get() {
      return toDuration(var0, DurationUnit.DAYS);
   }

public final val days: Duration
   public final get() {
      return toDuration(var0, DurationUnit.DAYS);
   }

public final val hours: Duration
   public final get() {
      return toDuration(var0, DurationUnit.HOURS);
   }

public final val hours: Duration
   public final get() {
      return toDuration(var0, DurationUnit.HOURS);
   }

public final val hours: Duration
   public final get() {
      return toDuration(var0, DurationUnit.HOURS);
   }

public final val microseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MICROSECONDS);
   }

public final val microseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MICROSECONDS);
   }

public final val microseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MICROSECONDS);
   }

public final val milliseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MILLISECONDS);
   }

public final val milliseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MILLISECONDS);
   }

public final val milliseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MILLISECONDS);
   }

public final val minutes: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MINUTES);
   }

public final val minutes: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MINUTES);
   }

public final val minutes: Duration
   public final get() {
      return toDuration(var0, DurationUnit.MINUTES);
   }

public final val nanoseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.NANOSECONDS);
   }

public final val nanoseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.NANOSECONDS);
   }

public final val nanoseconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.NANOSECONDS);
   }

public final val seconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.SECONDS);
   }

public final val seconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.SECONDS);
   }

public final val seconds: Duration
   public final get() {
      return toDuration(var0, DurationUnit.SECONDS);
   }


@JvmSynthetic
fun `access$durationOf`(var0: Long, var2: Int): Long {
   return durationOf(var0, var2);
}

@JvmSynthetic
fun `access$durationOfMillis`(var0: Long): Long {
   return durationOfMillis(var0);
}

@JvmSynthetic
fun `access$durationOfMillisNormalized`(var0: Long): Long {
   return durationOfMillisNormalized(var0);
}

@JvmSynthetic
fun `access$durationOfNanos`(var0: Long): Long {
   return durationOfNanos(var0);
}

@JvmSynthetic
fun `access$durationOfNanosNormalized`(var0: Long): Long {
   return durationOfNanosNormalized(var0);
}

@JvmSynthetic
fun `access$millisToNanos`(var0: Long): Long {
   return millisToNanos(var0);
}

@JvmSynthetic
fun `access$nanosToMillis`(var0: Long): Long {
   return nanosToMillis(var0);
}

@JvmSynthetic
fun `access$parseDuration`(var0: java.lang.String, var1: Boolean): Long {
   return parseDuration(var0, var1);
}

private fun durationOf(normalValue: Long, unitDiscriminator: Int): Duration {
   return Duration.constructor-impl((var0 shl 1) + (long)var2);
}

private fun durationOfMillis(normalMillis: Long): Duration {
   return Duration.constructor-impl((var0 shl 1) + 1L);
}

private fun durationOfMillisNormalized(millis: Long): Duration {
   if (new LongRange(-4611686018426L, 4611686018426L).contains(var0)) {
      var0 = durationOfNanos(millisToNanos(var0));
   } else {
      var0 = durationOfMillis(RangesKt.coerceIn(var0, -4611686018427387903L, 4611686018427387903L));
   }

   return var0;
}

private fun durationOfNanos(normalNanos: Long): Duration {
   return Duration.constructor-impl(var0 shl 1);
}

private fun durationOfNanosNormalized(nanos: Long): Duration {
   if (new LongRange(-4611686018426999999L, 4611686018426999999L).contains(var0)) {
      var0 = durationOfNanos(var0);
   } else {
      var0 = durationOfMillis(nanosToMillis(var0));
   }

   return var0;
}

@Deprecated(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = ["kotlin.time.Duration.Companion.days"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getDays$annotations`(var0: Double) {
}

@Deprecated(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = ["kotlin.time.Duration.Companion.days"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getDays$annotations`(var0: Int) {
}

@Deprecated(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = ["kotlin.time.Duration.Companion.days"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getDays$annotations`(var0: Long) {
}

@Deprecated(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = ["kotlin.time.Duration.Companion.hours"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getHours$annotations`(var0: Double) {
}

@Deprecated(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = ["kotlin.time.Duration.Companion.hours"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getHours$annotations`(var0: Int) {
}

@Deprecated(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = ["kotlin.time.Duration.Companion.hours"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getHours$annotations`(var0: Long) {
}

@Deprecated(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = ["kotlin.time.Duration.Companion.microseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMicroseconds$annotations`(var0: Double) {
}

@Deprecated(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = ["kotlin.time.Duration.Companion.microseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMicroseconds$annotations`(var0: Int) {
}

@Deprecated(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = ["kotlin.time.Duration.Companion.microseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMicroseconds$annotations`(var0: Long) {
}

@Deprecated(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = ["kotlin.time.Duration.Companion.milliseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMilliseconds$annotations`(var0: Double) {
}

@Deprecated(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = ["kotlin.time.Duration.Companion.milliseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMilliseconds$annotations`(var0: Int) {
}

@Deprecated(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = ["kotlin.time.Duration.Companion.milliseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMilliseconds$annotations`(var0: Long) {
}

@Deprecated(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = ["kotlin.time.Duration.Companion.minutes"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMinutes$annotations`(var0: Double) {
}

@Deprecated(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = ["kotlin.time.Duration.Companion.minutes"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMinutes$annotations`(var0: Int) {
}

@Deprecated(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = ["kotlin.time.Duration.Companion.minutes"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getMinutes$annotations`(var0: Long) {
}

@Deprecated(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = ["kotlin.time.Duration.Companion.nanoseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getNanoseconds$annotations`(var0: Double) {
}

@Deprecated(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = ["kotlin.time.Duration.Companion.nanoseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getNanoseconds$annotations`(var0: Int) {
}

@Deprecated(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = ["kotlin.time.Duration.Companion.nanoseconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getNanoseconds$annotations`(var0: Long) {
}

@Deprecated(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = ["kotlin.time.Duration.Companion.seconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getSeconds$annotations`(var0: Double) {
}

@Deprecated(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = ["kotlin.time.Duration.Companion.seconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getSeconds$annotations`(var0: Int) {
}

@Deprecated(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = ["kotlin.time.Duration.Companion.seconds"]))
@DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
@JvmSynthetic
fun `getSeconds$annotations`(var0: Long) {
}

private fun millisToNanos(millis: Long): Long {
   return var0 * (long)1000000;
}

private fun nanosToMillis(nanos: Long): Long {
   return var0 / (long)1000000;
}

private fun parseDuration(value: String, strictIso: Boolean): Duration {
   var var7: Int = var0.length();
   if (var7 == 0) {
      throw new IllegalArgumentException("The string is empty");
   } else {
      var var11: Long = Duration.Companion.getZERO-UwyO8pc();
      var var5: Char = var0.charAt(0);
      var var32: Int;
      if (var5 != '+' && var5 != '-') {
         var32 = 0;
      } else {
         var32 = 1;
      }

      var var8: Boolean;
      if (var32 > 0) {
         var8 = 1;
      } else {
         var8 = 0;
      }

      var var25: Boolean;
      if (var8 && StringsKt.startsWith$default(var0, '-', false, 2, null)) {
         var25 = 1;
      } else {
         var25 = 0;
      }

      if (var7 <= var32) {
         throw new IllegalArgumentException("No components");
      } else {
         var var9: Char = var0.charAt(var32);
         var var3: Char = '9';
         var var2: Char = '0';
         if (var9 != 'P') {
            var var43: Boolean = (boolean)var25;
            if (var1) {
               throw new IllegalArgumentException();
            }

            if (StringsKt.regionMatches(var0, var32, "Infinity", 0, Math.max(var7 - var32, 8), true)) {
               var11 = Duration.Companion.getINFINITE-UwyO8pc();
               var8 = (boolean)var25;
            } else {
               var var10: Boolean = (boolean)(var8 xor true);
               var var34: Boolean;
               if (var8 && var0.charAt(var32) == '(' && StringsKt.last(var0) == ')') {
                  var25 = var32 + 1;
                  var32 = var7 - 1;
                  if (var25 == var7 - 1) {
                     throw new IllegalArgumentException("No components");
                  }

                  var34 = true;
               } else {
                  var25 = var32;
                  var32 = var7;
                  var34 = var10;
               }

               var var54: DurationUnit = null;
               var10 = false;
               var var13: Long = var11;

               while (true) {
                  var11 = var13;
                  var8 = var43;
                  if (var25 >= var32) {
                     break;
                  }

                  var8 = var25;
                  if (var10) {
                     var8 = var25;
                     if (var34) {
                        while (true) {
                           var8 = var25;
                           if (var25 >= var0.length()) {
                              break;
                           }

                           if (var0.charAt(var25) == ' ') {
                              var10 = true;
                           } else {
                              var10 = false;
                           }

                           var8 = var25;
                           if (!var10) {
                              break;
                           }

                           var25++;
                        }
                     }
                  }

                  for (var25 = var8; var25 < var0.length(); var25++) {
                     var2 = var0.charAt(var25);
                     if (!new CharRange('0', '9').contains(var2) && var2 != '.') {
                        var10 = false;
                     } else {
                        var10 = true;
                     }

                     if (!var10) {
                        break;
                     }
                  }

                  var var59: java.lang.String = var0.substring(var8, var25);
                  var var19: java.lang.CharSequence = var59;
                  var var29: Boolean;
                  if (var59.length() == 0) {
                     var29 = 1;
                  } else {
                     var29 = 0;
                  }

                  if (var29) {
                     throw new IllegalArgumentException();
                  }

                  var8 = var8 + var59.length();

                  for (var29 = var8; var29 < var0.length(); var29++) {
                     if (!new CharRange('a', 'z').contains(var0.charAt(var29))) {
                        break;
                     }
                  }

                  var var57: java.lang.String = var0.substring(var8, var29);
                  var25 = var8 + var57.length();
                  var var58: DurationUnit = DurationUnitKt.durationUnitByShortName(var57);
                  if (var54 != null && var54.compareTo(var58) <= 0) {
                     throw new IllegalArgumentException("Unexpected order of duration components");
                  }

                  var8 = StringsKt.indexOf$default(var19, '.', 0, false, 6, null);
                  if (var8 > 0) {
                     var var55: java.lang.String = var59.substring(0, var8);
                     var11 = Duration.plus-LRDsOJo(var13, toDuration(java.lang.Long.parseLong(var55), var58));
                     var var56: java.lang.String = var59.substring(var8);
                     var13 = Duration.plus-LRDsOJo(var11, toDuration(java.lang.Double.parseDouble(var56), var58));
                     if (var25 < var32) {
                        throw new IllegalArgumentException("Fractional component must be last");
                     }
                  } else {
                     var13 = Duration.plus-LRDsOJo(var13, toDuration(java.lang.Long.parseLong(var59), var58));
                  }

                  var54 = var58;
                  var10 = true;
               }
            }
         } else {
            if (++var32 == var7) {
               throw new IllegalArgumentException();
            }

            var1 = false;
            var var15: DurationUnit = null;

            while (var32 < var7) {
               if (var0.charAt(var32) == 'T') {
                  if (var1 || ++var32 == var7) {
                     throw new IllegalArgumentException();
                  }

                  var1 = true;
               } else {
                  for (var8 = var32; var8 < var0.length(); var3 = '9') {
                     var var4: Char = var0.charAt(var8);
                     var var42: Boolean;
                     if (!new CharRange(var2, var3).contains(var4) && !StringsKt.contains$default("+-.", var4, false, 2, null)) {
                        var42 = false;
                     } else {
                        var42 = true;
                     }

                     if (!var42) {
                        break;
                     }

                     var8++;
                     var2 = '0';
                  }

                  var var17: java.lang.String = var0.substring(var32, var8);
                  var var18: java.lang.CharSequence = var17;
                  var var36: Boolean;
                  if (var17.length() == 0) {
                     var36 = 1;
                  } else {
                     var36 = 0;
                  }

                  if (var36) {
                     throw new IllegalArgumentException();
                  }

                  var32 += var17.length();
                  var var16: java.lang.CharSequence = var0;
                  if (var32 < 0 || var32 > StringsKt.getLastIndex(var0)) {
                     var var20: StringBuilder = new StringBuilder();
                     var20.append("Missing unit for value ");
                     var20.append(var17);
                     throw new IllegalArgumentException(var20.toString());
                  }

                  var2 = var16.charAt(var32);
                  var32++;
                  var var53: DurationUnit = DurationUnitKt.durationUnitByIsoChar(var2, var1);
                  if (var15 != null && var15.compareTo(var53) <= 0) {
                     throw new IllegalArgumentException("Unexpected order of duration components");
                  }

                  var36 = StringsKt.indexOf$default(var18, '.', 0, false, 6, null);
                  if (var53 === DurationUnit.SECONDS && var36 > 0) {
                     var var50: java.lang.String = var17.substring(0, var36);
                     var11 = Duration.plus-LRDsOJo(var11, toDuration(parseOverLongIsoComponent(var50), var53));
                     var var51: java.lang.String = var17.substring(var36);
                     var11 = Duration.plus-LRDsOJo(var11, toDuration(java.lang.Double.parseDouble(var51), var53));
                  } else {
                     var11 = Duration.plus-LRDsOJo(var11, toDuration(parseOverLongIsoComponent(var17), var53));
                  }

                  var15 = var53;
                  var2 = '0';
                  var3 = '9';
               }
            }

            var8 = (boolean)var25;
         }

         var var49: Long = var11;
         if (var8) {
            var49 = Duration.unaryMinus-UwyO8pc(var11);
         }

         return var49;
      }
   }
}

private fun parseOverLongIsoComponent(value: String): Long {
   var var2: Int = var0.length();
   var var1: Byte;
   if (var2 > 0 && StringsKt.contains$default("+-", var0.charAt(0), false, 2, null)) {
      var1 = 1;
   } else {
      var1 = 0;
   }

   if (var2 - var1 > 16) {
      label52: {
         var var5: java.lang.Iterable = new IntRange(var1, StringsKt.getLastIndex(var0));
         if (var5 !is java.util.Collection || !(var5 as java.util.Collection).isEmpty()) {
            var var8: java.util.Iterator = var5.iterator();

            while (var8.hasNext()) {
               if (!new CharRange('0', '9').contains(var0.charAt((var8 as IntIterator).nextInt()))) {
                  var7 = false;
                  break label52;
               }
            }
         }

         var7 = true;
      }

      if (var7) {
         var var3: Long;
         if (var0.charAt(0) == '-') {
            var3 = java.lang.Long.MIN_VALUE;
         } else {
            var3 = java.lang.Long.MAX_VALUE;
         }

         return var3;
      }
   }

   var var9: java.lang.String = var0;
   if (StringsKt.startsWith$default(var0, "+", false, 2, null)) {
      var9 = StringsKt.drop(var0, 1);
   }

   return java.lang.Long.parseLong(var9);
}

private inline fun String.skipWhile(startIndex: Int, predicate: (Char) -> Boolean): Int {
   while (var1 < var0.length() && var2.invoke(var0.charAt(var1))) {
      var1++;
   }

   return var1;
}

private inline fun String.substringWhile(startIndex: Int, predicate: (Char) -> Boolean): String {
   var var3: Int = var1;

   while (var3 < var0.length() && var2.invoke(var0.charAt(var3))) {
      var3++;
   }

   var0 = var0.substring(var1, var3);
   return var0;
}

public inline operator fun Double.times(duration: Duration): Duration {
   return Duration.times-UwyO8pc(var2, var0);
}

public inline operator fun Int.times(duration: Duration): Duration {
   return Duration.times-UwyO8pc(var1, var0);
}

public fun Double.toDuration(unit: DurationUnit): Duration {
   var var3: Double = DurationUnitKt.convertDurationUnit(var0, var2, DurationUnit.NANOSECONDS);
   if (java.lang.Double.isNaN(var3) xor true) {
      var var5: Long = MathKt.roundToLong(var3);
      if (new LongRange(-4611686018426999999L, 4611686018426999999L).contains(var5)) {
         var5 = durationOfNanos(var5);
      } else {
         var5 = durationOfMillisNormalized(MathKt.roundToLong(DurationUnitKt.convertDurationUnit(var0, var2, DurationUnit.MILLISECONDS)));
      }

      return var5;
   } else {
      throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
   }
}

public fun Int.toDuration(unit: DurationUnit): Duration {
   var var2: Long;
   if (var1.compareTo(DurationUnit.SECONDS) <= 0) {
      var2 = durationOfNanos(DurationUnitKt.convertDurationUnitOverflow((long)var0, var1, DurationUnit.NANOSECONDS));
   } else {
      var2 = toDuration((long)var0, var1);
   }

   return var2;
}

public fun Long.toDuration(unit: DurationUnit): Duration {
   var var3: Long = DurationUnitKt.convertDurationUnitOverflow(4611686018426999999L, DurationUnit.NANOSECONDS, var2);
   return if (new LongRange(-var3, var3).contains(var0))
      durationOfNanos(DurationUnitKt.convertDurationUnitOverflow(var0, var2, DurationUnit.NANOSECONDS))
      else
      durationOfMillis(
         RangesKt.coerceIn(DurationUnitKt.convertDurationUnit(var0, var2, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)
      );
}

