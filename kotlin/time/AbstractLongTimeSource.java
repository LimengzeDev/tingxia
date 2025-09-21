package kotlin.time

abstract class AbstractLongTimeSource : TimeSource.WithComparableMarks {
   protected final val unit: DurationUnit

   open fun AbstractLongTimeSource(var1: DurationUnit) {
      this.unit = var1;
   }

   public override fun markNow(): ComparableTimeMark {
      return new AbstractLongTimeSource.LongTimeMark(this.read(), this, Duration.Companion.getZERO-UwyO8pc(), null);
   }

   protected abstract fun read(): Long {
   }

   private class LongTimeMark(startedAt: Long, timeSource: AbstractLongTimeSource, offset: Duration) : AbstractLongTimeSource.LongTimeMark(var1, var3, var4),
      ComparableTimeMark {
      private long offset;

      private final val offset: Duration
      private final val startedAt: Long
      private final val timeSource: AbstractLongTimeSource

      fun LongTimeMark(var1: Long, var3: AbstractLongTimeSource, var4: Long) {
         this.startedAt = var1;
         this.timeSource = var3;
         this.offset = var4;
      }

      override fun compareTo(var1: ComparableTimeMark): Int {
         return ComparableTimeMark.DefaultImpls.compareTo(this, var1);
      }

      internal fun effectiveDuration(): Duration {
         if (Duration.isInfinite-impl(this.offset)) {
            return this.offset;
         } else {
            var var13: DurationUnit = this.timeSource.getUnit();
            if (var13.compareTo(DurationUnit.MILLISECONDS) >= 0) {
               return Duration.plus-LRDsOJo(DurationKt.toDuration(this.startedAt, var13), this.offset);
            } else {
               var var11: Long = DurationUnitKt.convertDurationUnit(1L, DurationUnit.MILLISECONDS, var13);
               var var9: Long = this.startedAt;
               var var5: Long = this.startedAt / var11;
               var var7: Long = this.offset;
               var var3: Long = Duration.getInWholeSeconds-impl(this.offset);
               var var1: Int = Duration.getNanosecondsComponent-impl(var7);
               var var2: Int = var1 / 1000000;
               var7 = DurationKt.toDuration(var9 % var11, var13);
               var var17: Duration.Companion = Duration.Companion;
               var7 = Duration.plus-LRDsOJo(var7, DurationKt.toDuration(var1 % 1000000, DurationUnit.NANOSECONDS));
               var var18: Duration.Companion = Duration.Companion;
               var5 = Duration.plus-LRDsOJo(var7, DurationKt.toDuration(var5 + (long)var2, DurationUnit.MILLISECONDS));
               var var19: Duration.Companion = Duration.Companion;
               return Duration.plus-LRDsOJo(var5, DurationKt.toDuration(var3, DurationUnit.SECONDS));
            }
         }
      }

      public override fun elapsedNow(): Duration {
         var var1: Long;
         if (Duration.isInfinite-impl(this.offset)) {
            var1 = Duration.unaryMinus-UwyO8pc(this.offset);
         } else {
            var1 = Duration.minus-LRDsOJo(DurationKt.toDuration(this.timeSource.read() - this.startedAt, this.timeSource.getUnit()), this.offset);
         }

         return var1;
      }

      public override operator fun equals(other: Any?): Boolean {
         var var2: Boolean;
         if (var1 is AbstractLongTimeSource.LongTimeMark
            && this.timeSource == (var1 as AbstractLongTimeSource.LongTimeMark).timeSource
            && Duration.equals-impl0(this.minus-UwyO8pc(var1 as ComparableTimeMark), Duration.Companion.getZERO-UwyO8pc())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      override fun hasNotPassedNow(): Boolean {
         return ComparableTimeMark.DefaultImpls.hasNotPassedNow(this);
      }

      override fun hasPassedNow(): Boolean {
         return ComparableTimeMark.DefaultImpls.hasPassedNow(this);
      }

      public override fun hashCode(): Int {
         return Duration.hashCode-impl(this.effectiveDuration-UwyO8pc$kotlin_stdlib());
      }

      override fun `minus-LRDsOJo`(var1: Long): ComparableTimeMark {
         return ComparableTimeMark.DefaultImpls.minus-LRDsOJo(this, var1);
      }

      public override operator fun minus(other: ComparableTimeMark): Duration {
         if (var1 is AbstractLongTimeSource.LongTimeMark) {
            var var7: AbstractLongTimeSource.LongTimeMark = var1 as AbstractLongTimeSource.LongTimeMark;
            if (this.timeSource == (var1 as AbstractLongTimeSource.LongTimeMark).timeSource) {
               if (Duration.equals-impl0(this.offset, var7.offset) && Duration.isInfinite-impl(this.offset)) {
                  return Duration.Companion.getZERO-UwyO8pc();
               }

               var var2: Long = Duration.minus-LRDsOJo(this.offset, var7.offset);
               var var4: Long = DurationKt.toDuration(this.startedAt - var7.startedAt, this.timeSource.getUnit());
               if (Duration.equals-impl0(var4, Duration.unaryMinus-UwyO8pc(var2))) {
                  var2 = Duration.Companion.getZERO-UwyO8pc();
               } else {
                  var2 = Duration.plus-LRDsOJo(var4, var2);
               }

               return var2;
            }
         }

         var var9: StringBuilder = new StringBuilder();
         var9.append("Subtracting or comparing time marks from different time sources is not possible: ");
         var9.append(this);
         var9.append(" and ");
         var9.append(var1);
         throw new IllegalArgumentException(var9.toString());
      }

      public override operator fun plus(duration: Duration): ComparableTimeMark {
         return new AbstractLongTimeSource.LongTimeMark(this.startedAt, this.timeSource, Duration.plus-LRDsOJo(this.offset, var1), null);
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("LongTimeMark(");
         var1.append(this.startedAt);
         var1.append(DurationUnitKt.shortName(this.timeSource.getUnit()));
         var1.append(" + ");
         var1.append(Duration.toString-impl(this.offset));
         var1.append(" (=");
         var1.append(Duration.toString-impl(this.effectiveDuration-UwyO8pc$kotlin_stdlib()));
         var1.append("), ");
         var1.append(this.timeSource);
         var1.append(')');
         return var1.toString();
      }
   }
}
