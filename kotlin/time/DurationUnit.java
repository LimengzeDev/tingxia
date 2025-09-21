package kotlin.time

import java.util.concurrent.TimeUnit

enum class DurationUnit {
   @JvmStatic
   DAYS(TimeUnit.DAYS),
   @JvmStatic
   HOURS(TimeUnit.HOURS),
   @JvmStatic
   MICROSECONDS(TimeUnit.MICROSECONDS),
   @JvmStatic
   MILLISECONDS(TimeUnit.MILLISECONDS),
   @JvmStatic
   MINUTES(TimeUnit.MINUTES),
   @JvmStatic
   NANOSECONDS(TimeUnit.NANOSECONDS),
   @JvmStatic
   SECONDS(TimeUnit.SECONDS);

   @JvmStatic
   private DurationUnit[] $VALUES = $values();

   internal final val timeUnit: TimeUnit

   init {
      this.timeUnit = var3;
   }
}
