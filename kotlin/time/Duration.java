package kotlin.time

import com.drake.net.tag.NetTag.CacheValidTime..ExternalSyntheticBackport0
import kotlin.contracts.InvocationKind
import kotlin.jvm.internal.Intrinsics
import kotlin.math.MathKt

@JvmInline
inline class Duration : java.lang.Comparable<Duration> {
   @JvmStatic
   public Duration.Companion Companion = new Duration.Companion(null);
   @JvmStatic
   private long INFINITE = DurationKt.access$durationOfMillis(4611686018427387903L);
   @JvmStatic
   private long NEG_INFINITE = DurationKt.access$durationOfMillis(-4611686018427387903L);
   @JvmStatic
   private long ZERO = constructor-impl(0L);

   public final val absoluteValue: Duration
      public final get() {
         var var2: Long = var0;
         if (isNegative-impl(var0)) {
            var2 = unaryMinus-UwyO8pc(var0);
         }

         return var2;
      }

   internal final val hoursComponent: Int
      internal final get() {
         var var2: Int;
         if (isInfinite-impl(var0)) {
            var2 = 0;
         } else {
            var2 = (int)(getInWholeHours-impl(var0) % (long)24);
         }

         return var2;
      }

   public final val inDays: Double
      public final get() {
         return toDouble-impl(var0, DurationUnit.DAYS);
      }

   public final val inHours: Double
      public final get() {
         return toDouble-impl(var0, DurationUnit.HOURS);
      }

   public final val inMicroseconds: Double
      public final get() {
         return toDouble-impl(var0, DurationUnit.MICROSECONDS);
      }

   public final val inMilliseconds: Double
      public final get() {
         return toDouble-impl(var0, DurationUnit.MILLISECONDS);
      }

   public final val inMinutes: Double
      public final get() {
         return toDouble-impl(var0, DurationUnit.MINUTES);
      }

   public final val inNanoseconds: Double
      public final get() {
         return toDouble-impl(var0, DurationUnit.NANOSECONDS);
      }

   public final val inSeconds: Double
      public final get() {
         return toDouble-impl(var0, DurationUnit.SECONDS);
      }

   public final val inWholeDays: Long
      public final get() {
         return toLong-impl(var0, DurationUnit.DAYS);
      }

   public final val inWholeHours: Long
      public final get() {
         return toLong-impl(var0, DurationUnit.HOURS);
      }

   public final val inWholeMicroseconds: Long
      public final get() {
         return toLong-impl(var0, DurationUnit.MICROSECONDS);
      }

   public final val inWholeMilliseconds: Long
      public final get() {
         if (isInMillis-impl(var0) && isFinite-impl(var0)) {
            var0 = getValue-impl(var0);
         } else {
            var0 = toLong-impl(var0, DurationUnit.MILLISECONDS);
         }

         return var0;
      }

   public final val inWholeMinutes: Long
      public final get() {
         return toLong-impl(var0, DurationUnit.MINUTES);
      }

   public final val inWholeNanoseconds: Long
      public final get() {
         var var2: Long = getValue-impl(var0);
         if (isInNanos-impl(var0)) {
            var0 = var2;
         } else if (var2 > 9223372036854L) {
            var0 = java.lang.Long.MAX_VALUE;
         } else if (var2 < -9223372036854L) {
            var0 = java.lang.Long.MIN_VALUE;
         } else {
            var0 = DurationKt.access$millisToNanos(var2);
         }

         return var0;
      }

   public final val inWholeSeconds: Long
      public final get() {
         return toLong-impl(var0, DurationUnit.SECONDS);
      }

   internal final val minutesComponent: Int
      internal final get() {
         var var2: Int;
         if (isInfinite-impl(var0)) {
            var2 = 0;
         } else {
            var2 = (int)(getInWholeMinutes-impl(var0) % (long)60);
         }

         return var2;
      }

   internal final val nanosecondsComponent: Int
      internal final get() {
         var var2: Int;
         if (isInfinite-impl(var0)) {
            var2 = 0;
         } else {
            if (isInMillis-impl(var0)) {
               var0 = DurationKt.access$millisToNanos(getValue-impl(var0) % (long)1000);
            } else {
               var0 = getValue-impl(var0) % (long)1000000000;
            }

            var2 = (int)var0;
         }

         return var2;
      }

   private final val rawValue: Long
   internal final val secondsComponent: Int
      internal final get() {
         var var2: Int;
         if (isInfinite-impl(var0)) {
            var2 = 0;
         } else {
            var2 = (int)(getInWholeSeconds-impl(var0) % (long)60);
         }

         return var2;
      }

   private final val storageUnit: DurationUnit
      private final get() {
         var var2: DurationUnit;
         if (isInNanos-impl(var0)) {
            var2 = DurationUnit.NANOSECONDS;
         } else {
            var2 = DurationUnit.MILLISECONDS;
         }

         return var2;
      }

   private final val unitDiscriminator: Int
      private final inline get() {
         return (int)var0 and 1;
      }

   private final val value: Long
      private final get() {
         return var0 shr 1;
      }


   @JvmStatic
   private fun addValuesMixedRanges(thisMillis: Long, otherNanos: Long): Duration {
      var0 = DurationKt.access$nanosToMillis(var4);
      var2 = var2 + var0;
      if (new LongRange(-4611686018426L, 4611686018426L).contains(var2 + var0)) {
         var0 = DurationKt.access$durationOfNanos(DurationKt.access$millisToNanos(var2) + (var4 - DurationKt.access$millisToNanos(var0)));
      } else {
         var0 = DurationKt.access$durationOfMillis(RangesKt.coerceIn(var2, -4611686018427387903L, 4611686018427387903L));
      }

      return var0;
   }

   @JvmStatic
   private fun StringBuilder.appendFractional(whole: Int, fractional: Int, fractionalSize: Int, unit: String, isoZeroes: Boolean) {
      var2.append(var3);
      if (var4 != 0) {
         var2.append('.');
         var var9: java.lang.CharSequence = StringsKt.padStart(java.lang.String.valueOf(var4), var5, '0');
         var4 = var9.length() - 1;
         var3 = -1;
         if (var4 >= 0) {
            var3 = var4;

            while (true) {
               var var8: Int = var3 - 1;
               var var14: Boolean;
               if (var9.charAt(var3) != '0') {
                  var14 = true;
               } else {
                  var14 = false;
               }

               if (var14) {
                  break;
               }

               if (var8 < 0) {
                  var3 = -1;
                  break;
               }

               var3 = var8;
            }
         }

         if (!var7 && ++var3 < 3) {
            var2.append(var9, 0, var3);
         } else {
            var2.append(var9, 0, (var3 + 2) / 3 * 3);
         }
      }

      var2.append(var6);
   }

   @JvmStatic
   public open operator fun compareTo(other: Duration): Int {
      if ((var0 xor var2) >= 0L && ((int)(var0 xor var2) and 1) != 0) {
         var var5: Int = ((int)var0 and 1) - ((int)var2 and 1);
         var var4: Int = ((int)var0 and 1) - ((int)var2 and 1);
         if (isNegative-impl(var0)) {
            var4 = -var5;
         }

         return var4;
      } else {
         return Intrinsics.compare(var0, var2);
      }
   }

   @JvmStatic
   fun `constructor-impl`(var0: Long): Long {
      if (DurationJvmKt.getDurationAssertionsEnabled()) {
         if (isInNanos-impl(var0)) {
            if (!new LongRange(-4611686018426999999L, 4611686018426999999L).contains(getValue-impl(var0))) {
               var var2: StringBuilder = new StringBuilder();
               var2.append(getValue-impl(var0));
               var2.append(" ns is out of nanoseconds range");
               throw new AssertionError(var2.toString());
            }
         } else {
            if (!new LongRange(-4611686018427387903L, 4611686018427387903L).contains(getValue-impl(var0))) {
               var var4: StringBuilder = new StringBuilder();
               var4.append(getValue-impl(var0));
               var4.append(" ms is out of milliseconds range");
               throw new AssertionError(var4.toString());
            }

            if (new LongRange(-4611686018426L, 4611686018426L).contains(getValue-impl(var0))) {
               var var3: StringBuilder = new StringBuilder();
               var3.append(getValue-impl(var0));
               var3.append(" ms is denormalized");
               throw new AssertionError(var3.toString());
            }
         }
      }

      return var0;
   }

   @JvmStatic
   public operator fun div(other: Duration): Double {
      var var4: DurationUnit = ComparisonsKt.maxOf(getStorageUnit-impl(var0), getStorageUnit-impl(var2));
      return toDouble-impl(var0, var4) / toDouble-impl(var2, var4);
   }

   @JvmStatic
   public operator fun div(scale: Double): Duration {
      var var5: Int = MathKt.roundToInt(var2);
      var var4: Boolean;
      if ((double)var5 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4 && var5 != 0) {
         return div-UwyO8pc(var0, var5);
      } else {
         var var6: DurationUnit = getStorageUnit-impl(var0);
         return DurationKt.toDuration(toDouble-impl(var0, var6) / var2, var6);
      }
   }

   @JvmStatic
   public operator fun div(scale: Int): Duration {
      if (var2 == 0) {
         if (isPositive-impl(var0)) {
            var0 = INFINITE;
         } else {
            if (!isNegative-impl(var0)) {
               throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
            }

            var0 = NEG_INFINITE;
         }

         return var0;
      } else if (isInNanos-impl(var0)) {
         return DurationKt.access$durationOfNanos(getValue-impl(var0) / (long)var2);
      } else {
         label24:
         if (isInfinite-impl(var0)) {
            return times-UwyO8pc(var0, MathKt.getSign(var2));
         } else {
            var var3: Long = getValue-impl(var0);
            return if (new LongRange(-4611686018426L, 4611686018426L).contains(var3 / (long)var2))
               DurationKt.access$durationOfNanos(
                  DurationKt.access$millisToNanos(var3 / (long)var2)
                     + DurationKt.access$millisToNanos(getValue-impl(var0) - var3 / (long)var2 * (long)var2) / (long)var2
               )
               else
               DurationKt.access$durationOfMillis(var3 / (long)var2);
         }
      }
   }

   @JvmStatic
   public open operator fun equals(other: Any?): Boolean {
      if (var2 !is Duration) {
         return false;
      } else {
         return var0 == (var2 as Duration).unbox-impl();
      }
   }

   @JvmStatic
   fun `equals-impl0`(var0: Long, var2: Long): Boolean {
      var var4: Boolean;
      if (var0 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   @JvmStatic
   public open fun hashCode(): Int {
      return ExternalSyntheticBackport0.m(var0);
   }

   @JvmStatic
   public fun isFinite(): Boolean {
      return isInfinite-impl(var0) xor true;
   }

   @JvmStatic
   private fun isInMillis(): Boolean {
      var var2: Int = (int)var0;
      var var3: Boolean = true;
      if ((var2 and 1) != 1) {
         var3 = false;
      }

      return var3;
   }

   @JvmStatic
   private fun isInNanos(): Boolean {
      var var2: Int = (int)var0;
      var var3: Boolean = true;
      if ((var2 and 1) != 0) {
         var3 = false;
      }

      return var3;
   }

   @JvmStatic
   public fun isInfinite(): Boolean {
      var var2: Boolean;
      if (var0 != INFINITE && var0 != NEG_INFINITE) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @JvmStatic
   public fun isNegative(): Boolean {
      var var2: Boolean;
      if (var0 < 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @JvmStatic
   public fun isPositive(): Boolean {
      var var2: Boolean;
      if (var0 > 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @JvmStatic
   public operator fun minus(other: Duration): Duration {
      return plus-LRDsOJo(var0, unaryMinus-UwyO8pc(var2));
   }

   @JvmStatic
   public operator fun plus(other: Duration): Duration {
      if (isInfinite-impl(var0)) {
         if (!isFinite-impl(var2) && (var2 xor var0) < 0L) {
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
         } else {
            return var0;
         }
      } else if (isInfinite-impl(var2)) {
         return var2;
      } else {
         if (((int)var0 and 1) == ((int)var2 and 1)) {
            var2 = getValue-impl(var0) + getValue-impl(var2);
            if (isInNanos-impl(var0)) {
               var0 = DurationKt.access$durationOfNanosNormalized(var2);
            } else {
               var0 = DurationKt.access$durationOfMillisNormalized(var2);
            }
         } else if (isInMillis-impl(var0)) {
            var0 = addValuesMixedRanges-UwyO8pc(var0, getValue-impl(var0), getValue-impl(var2));
         } else {
            var0 = addValuesMixedRanges-UwyO8pc(var0, getValue-impl(var2), getValue-impl(var0));
         }

         return var0;
      }
   }

   @JvmStatic
   public operator fun times(scale: Double): Duration {
      var var5: Int = MathKt.roundToInt(var2);
      var var4: Boolean;
      if ((double)var5 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         return times-UwyO8pc(var0, var5);
      } else {
         var var6: DurationUnit = getStorageUnit-impl(var0);
         return DurationKt.toDuration(toDouble-impl(var0, var6) * var2, var6);
      }
   }

   @JvmStatic
   public operator fun times(scale: Int): Duration {
      if (isInfinite-impl(var0)) {
         if (var2 != 0) {
            if (var2 <= 0) {
               var0 = unaryMinus-UwyO8pc(var0);
            }

            return var0;
         } else {
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
         }
      } else if (var2 == 0) {
         return ZERO;
      } else {
         var var5: Long = getValue-impl(var0);
         var var3: Long = (long)var2;
         var var7: Long = var5 * (long)var2;
         if (isInNanos-impl(var0)) {
            if (new LongRange(-2147483647L, 2147483647L).contains(var5)) {
               var0 = DurationKt.access$durationOfNanos(var7);
            } else if (var7 / var3 == var5) {
               var0 = DurationKt.access$durationOfNanosNormalized(var7);
            } else {
               var7 = DurationKt.access$nanosToMillis(var5);
               var var9: Long = DurationKt.access$millisToNanos(var7);
               var0 = var7 * var3;
               var9 = DurationKt.access$nanosToMillis((var5 - var9) * var3) + var7 * var3;
               if (var0 / var3 == var7 && (var9 xor var0) >= 0L) {
                  var0 = DurationKt.access$durationOfMillis(RangesKt.coerceIn(var9, new LongRange(-4611686018427387903L, 4611686018427387903L)));
               } else if (MathKt.getSign(var5) * MathKt.getSign(var2) > 0) {
                  var0 = INFINITE;
               } else {
                  var0 = NEG_INFINITE;
               }
            }
         } else if (var7 / var3 == var5) {
            var0 = DurationKt.access$durationOfMillis(RangesKt.coerceIn(var7, new LongRange(-4611686018427387903L, 4611686018427387903L)));
         } else if (MathKt.getSign(var5) * MathKt.getSign(var2) > 0) {
            var0 = INFINITE;
         } else {
            var0 = NEG_INFINITE;
         }

         return var0;
      }
   }

   @JvmStatic
   public inline fun <T> toComponents(action: (Long, Int) -> T): T {
      contract {
         callsInPlace(action, InvocationKind.EXACTLY_ONCE)
      }

      return (T)var2.invoke(getInWholeSeconds-impl(var0), getNanosecondsComponent-impl(var0));
   }

   @JvmStatic
   public inline fun <T> toComponents(action: (Long, Int, Int) -> T): T {
      contract {
         callsInPlace(action, InvocationKind.EXACTLY_ONCE)
      }

      return (T)var2.invoke(getInWholeMinutes-impl(var0), getSecondsComponent-impl(var0), getNanosecondsComponent-impl(var0));
   }

   @JvmStatic
   public inline fun <T> toComponents(action: (Long, Int, Int, Int) -> T): T {
      contract {
         callsInPlace(action, InvocationKind.EXACTLY_ONCE)
      }

      return (T)var2.invoke(getInWholeHours-impl(var0), getMinutesComponent-impl(var0), getSecondsComponent-impl(var0), getNanosecondsComponent-impl(var0));
   }

   @JvmStatic
   public inline fun <T> toComponents(action: (Long, Int, Int, Int, Int) -> T): T {
      contract {
         callsInPlace(action, InvocationKind.EXACTLY_ONCE)
      }

      return (T)var2.invoke(
         getInWholeDays-impl(var0),
         getHoursComponent-impl(var0),
         getMinutesComponent-impl(var0),
         getSecondsComponent-impl(var0),
         getNanosecondsComponent-impl(var0)
      );
   }

   @JvmStatic
   public fun toDouble(unit: DurationUnit): Double {
      var var3: Double;
      if (var0 == INFINITE) {
         var3 = java.lang.Double.POSITIVE_INFINITY;
      } else if (var0 == NEG_INFINITE) {
         var3 = java.lang.Double.NEGATIVE_INFINITY;
      } else {
         var3 = DurationUnitKt.convertDurationUnit((double)getValue-impl(var0), getStorageUnit-impl(var0), var2);
      }

      return var3;
   }

   @JvmStatic
   public fun toInt(unit: DurationUnit): Int {
      return (int)RangesKt.coerceIn(toLong-impl(var0, var2), -2147483648L, 2147483647L);
   }

   @JvmStatic
   public fun toIsoString(): String {
      var var13: StringBuilder = new StringBuilder();
      if (isNegative-impl(var0)) {
         var13.append('-');
      }

      var13.append("PT");
      var var11: Long = getAbsoluteValue-UwyO8pc(var0);
      var var9: Long = getInWholeHours-impl(var11);
      var var6: Int = getMinutesComponent-impl(var11);
      var var8: Int = getSecondsComponent-impl(var11);
      var var7: Int = getNanosecondsComponent-impl(var11);
      if (isInfinite-impl(var0)) {
         var9 = 9999999999999L;
      }

      var var2: Boolean;
      if (var9 != 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      var var3: Boolean;
      if (var8 == 0 && var7 == 0) {
         var3 = false;
      } else {
         var3 = true;
      }

      var var4: Boolean = true;
      if (var6 == 0) {
         if (var3 && var2) {
            var4 = true;
         } else {
            var4 = false;
         }
      }

      if (var2) {
         var13.append(var9);
         var13.append('H');
      }

      if (var4) {
         var13.append(var6);
         var13.append('M');
      }

      if (var3 || !var2 && !var4) {
         appendFractional-impl(var0, var13, var8, var7, 9, "S", true);
      }

      var var14: java.lang.String = var13.toString();
      return var14;
   }

   @JvmStatic
   public fun toLong(unit: DurationUnit): Long {
      if (var0 == INFINITE) {
         var0 = java.lang.Long.MAX_VALUE;
      } else if (var0 == NEG_INFINITE) {
         var0 = java.lang.Long.MIN_VALUE;
      } else {
         var0 = DurationUnitKt.convertDurationUnit(getValue-impl(var0), getStorageUnit-impl(var0), var2);
      }

      return var0;
   }

   @Deprecated(message = "Use inWholeMilliseconds property instead.", replaceWith = @ReplaceWith(expression = "this.inWholeMilliseconds", imports = []))
   @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
   @JvmStatic
   public fun toLongMilliseconds(): Long {
      return getInWholeMilliseconds-impl(var0);
   }

   @Deprecated(message = "Use inWholeNanoseconds property instead.", replaceWith = @ReplaceWith(expression = "this.inWholeNanoseconds", imports = []))
   @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.5")
   @JvmStatic
   public fun toLongNanoseconds(): Long {
      return getInWholeNanoseconds-impl(var0);
   }

   @JvmStatic
   public open fun toString(): String {
      var var17: java.lang.String;
      if (var0 == 0L) {
         var17 = "0s";
      } else if (var0 == INFINITE) {
         var17 = "Infinity";
      } else if (var0 == NEG_INFINITE) {
         var17 = "-Infinity";
      } else {
         var var12: Boolean = isNegative-impl(var0);
         var var20: StringBuilder = new StringBuilder();
         if (var12) {
            var20.append('-');
         }

         var var13: Long = getAbsoluteValue-UwyO8pc(var0);
         var var15: Long = getInWholeDays-impl(var13);
         var var11: Int = getHoursComponent-impl(var13);
         var var10: Int = getMinutesComponent-impl(var13);
         var var9: Int = getSecondsComponent-impl(var13);
         var var8: Int = getNanosecondsComponent-impl(var13);
         var var3: Int = 0;
         var var4: Boolean;
         if (var15 != 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         var var5: Boolean;
         if (var11 != 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         var var6: Boolean;
         if (var10 != 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         var var7: Boolean;
         if (var9 == 0 && var8 == 0) {
            var7 = false;
         } else {
            var7 = true;
         }

         if (var4) {
            var20.append(var15);
            var20.append('d');
            var3 = 1;
         }

         var var2: Int;
         label120: {
            if (!var5) {
               var2 = var3;
               if (!var4) {
                  break label120;
               }

               if (!var6) {
                  var2 = var3;
                  if (!var7) {
                     break label120;
                  }
               }
            }

            if (var3 > 0) {
               var20.append(' ');
            }

            var20.append(var11);
            var20.append('h');
            var2 = var3 + 1;
         }

         label121: {
            if (!var6) {
               var3 = var2;
               if (!var7) {
                  break label121;
               }

               if (!var5) {
                  var3 = var2;
                  if (!var4) {
                     break label121;
                  }
               }
            }

            if (var2 > 0) {
               var20.append(' ');
            }

            var20.append(var10);
            var20.append('m');
            var3 = var2 + 1;
         }

         var2 = var3;
         if (var7) {
            if (var3 > 0) {
               var20.append(' ');
            }

            if (var9 != 0 || var4 || var5 || var6) {
               appendFractional-impl(var0, var20, var9, var8, 9, "s", false);
            } else if (var8 >= 1000000) {
               appendFractional-impl(var0, var20, var8 / 1000000, var8 % 1000000, 6, "ms", false);
            } else if (var8 >= 1000) {
               appendFractional-impl(var0, var20, var8 / 1000, var8 % 1000, 3, "us", false);
            } else {
               var20.append(var8);
               var20.append("ns");
            }

            var2 = var3 + 1;
         }

         if (var12 && var2 > 1) {
            var20.insert(1, '(').append(')');
         }

         var17 = var20.toString();
      }

      return var17;
   }

   @JvmStatic
   public fun toString(unit: DurationUnit, decimals: Int): String {
      var var6: Boolean;
      if (var3 >= 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         var var4: Double = toDouble-impl(var0, var2);
         if (java.lang.Double.isInfinite(var4)) {
            return java.lang.String.valueOf(var4);
         } else {
            var var7: StringBuilder = new StringBuilder();
            var7.append(DurationJvmKt.formatToExactDecimals(var4, RangesKt.coerceAtMost(var3, 12)));
            var7.append(DurationUnitKt.shortName(var2));
            return var7.toString();
         }
      } else {
         var var8: StringBuilder = new StringBuilder();
         var8.append("decimals must be not negative, but was ");
         var8.append(var3);
         throw new IllegalArgumentException(var8.toString().toString());
      }
   }

   @JvmStatic
   public operator fun unaryMinus(): Duration {
      return DurationKt.access$durationOf(-getValue-impl(var0), (int)var0 and 1);
   }

   fun `compareTo-LRDsOJo`(var1: Long): Int {
      return compareTo-LRDsOJo(this.rawValue, var1);
   }

   override fun equals(var1: Any): Boolean {
      return equals-impl(this.rawValue, var1);
   }

   override fun hashCode(): Int {
      return hashCode-impl(this.rawValue);
   }

   override fun toString(): java.lang.String {
      return toString-impl(this.rawValue);
   }

   companion object Companion private constructor() {
      public final val INFINITE: Duration
      internal final val NEG_INFINITE: Duration
      public final val ZERO: Duration
      public final val days: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.DAYS);
         }

      public final val days: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.DAYS);
         }

      public final val days: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.DAYS);
         }

      public final val hours: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.HOURS);
         }

      public final val hours: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.HOURS);
         }

      public final val hours: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.HOURS);
         }

      public final val microseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MICROSECONDS);
         }

      public final val microseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MICROSECONDS);
         }

      public final val microseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MICROSECONDS);
         }

      public final val milliseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MILLISECONDS);
         }

      public final val milliseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MILLISECONDS);
         }

      public final val milliseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MILLISECONDS);
         }

      public final val minutes: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MINUTES);
         }

      public final val minutes: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MINUTES);
         }

      public final val minutes: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.MINUTES);
         }

      public final val nanoseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.NANOSECONDS);
         }

      public final val nanoseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.NANOSECONDS);
         }

      public final val nanoseconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.NANOSECONDS);
         }

      public final val seconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.SECONDS);
         }

      public final val seconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.SECONDS);
         }

      public final val seconds: Duration
         public final inline get() {
            return DurationKt.toDuration(var1, DurationUnit.SECONDS);
         }



      public fun convert(value: Double, sourceUnit: DurationUnit, targetUnit: DurationUnit): Double {
         return DurationUnitKt.convertDurationUnit(var1, var3, var4);
      }

      @Deprecated(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = ["kotlin.time.Duration.Companion.days"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun days(value: Double): Duration {
         return DurationKt.toDuration(var1, DurationUnit.DAYS);
      }

      @Deprecated(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = ["kotlin.time.Duration.Companion.days"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun days(value: Int): Duration {
         return DurationKt.toDuration(var1, DurationUnit.DAYS);
      }

      @Deprecated(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = ["kotlin.time.Duration.Companion.days"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun days(value: Long): Duration {
         return DurationKt.toDuration(var1, DurationUnit.DAYS);
      }

      @Deprecated(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = ["kotlin.time.Duration.Companion.hours"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun hours(value: Double): Duration {
         return DurationKt.toDuration(var1, DurationUnit.HOURS);
      }

      @Deprecated(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = ["kotlin.time.Duration.Companion.hours"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun hours(value: Int): Duration {
         return DurationKt.toDuration(var1, DurationUnit.HOURS);
      }

      @Deprecated(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = ["kotlin.time.Duration.Companion.hours"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun hours(value: Long): Duration {
         return DurationKt.toDuration(var1, DurationUnit.HOURS);
      }

      @Deprecated(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = ["kotlin.time.Duration.Companion.microseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun microseconds(value: Double): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MICROSECONDS);
      }

      @Deprecated(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = ["kotlin.time.Duration.Companion.microseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun microseconds(value: Int): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MICROSECONDS);
      }

      @Deprecated(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = ["kotlin.time.Duration.Companion.microseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun microseconds(value: Long): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MICROSECONDS);
      }

      @Deprecated(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = ["kotlin.time.Duration.Companion.milliseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun milliseconds(value: Double): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MILLISECONDS);
      }

      @Deprecated(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = ["kotlin.time.Duration.Companion.milliseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun milliseconds(value: Int): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MILLISECONDS);
      }

      @Deprecated(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = ["kotlin.time.Duration.Companion.milliseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun milliseconds(value: Long): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MILLISECONDS);
      }

      @Deprecated(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = ["kotlin.time.Duration.Companion.minutes"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun minutes(value: Double): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MINUTES);
      }

      @Deprecated(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = ["kotlin.time.Duration.Companion.minutes"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun minutes(value: Int): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MINUTES);
      }

      @Deprecated(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = ["kotlin.time.Duration.Companion.minutes"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun minutes(value: Long): Duration {
         return DurationKt.toDuration(var1, DurationUnit.MINUTES);
      }

      @Deprecated(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = ["kotlin.time.Duration.Companion.nanoseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun nanoseconds(value: Double): Duration {
         return DurationKt.toDuration(var1, DurationUnit.NANOSECONDS);
      }

      @Deprecated(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = ["kotlin.time.Duration.Companion.nanoseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun nanoseconds(value: Int): Duration {
         return DurationKt.toDuration(var1, DurationUnit.NANOSECONDS);
      }

      @Deprecated(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = ["kotlin.time.Duration.Companion.nanoseconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun nanoseconds(value: Long): Duration {
         return DurationKt.toDuration(var1, DurationUnit.NANOSECONDS);
      }

      public fun parse(value: String): Duration {
         try {
            return DurationKt.access$parseDuration(var1, false);
         } catch (IllegalArgumentException var6) {
            var var5: StringBuilder = new StringBuilder();
            var5.append("Invalid duration string format: '");
            var5.append(var1);
            var5.append("'.");
            throw new IllegalArgumentException(var5.toString(), var6);
         }
      }

      public fun parseIsoString(value: String): Duration {
         try {
            return DurationKt.access$parseDuration(var1, true);
         } catch (IllegalArgumentException var6) {
            var var4: StringBuilder = new StringBuilder();
            var4.append("Invalid ISO duration string format: '");
            var4.append(var1);
            var4.append("'.");
            throw new IllegalArgumentException(var4.toString(), var6);
         }
      }

      public fun parseIsoStringOrNull(value: String): Duration? {
         try {
            var3 = Duration.box-impl(DurationKt.access$parseDuration(var1, true));
         } catch (IllegalArgumentException var2) {
            var3 = null;
         }

         return var3;
      }

      public fun parseOrNull(value: String): Duration? {
         try {
            var3 = Duration.box-impl(DurationKt.access$parseDuration(var1, false));
         } catch (IllegalArgumentException var2) {
            var3 = null;
         }

         return var3;
      }

      @Deprecated(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = ["kotlin.time.Duration.Companion.seconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun seconds(value: Double): Duration {
         return DurationKt.toDuration(var1, DurationUnit.SECONDS);
      }

      @Deprecated(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = ["kotlin.time.Duration.Companion.seconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun seconds(value: Int): Duration {
         return DurationKt.toDuration(var1, DurationUnit.SECONDS);
      }

      @Deprecated(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = ["kotlin.time.Duration.Companion.seconds"]))
      @DeprecatedSinceKotlin(errorSince = "1.8", warningSince = "1.6")
      public fun seconds(value: Long): Duration {
         return DurationKt.toDuration(var1, DurationUnit.SECONDS);
      }
   }
}
