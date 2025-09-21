package com.google.common.util.concurrent;

import com.google.common.math.LongMath;
import java.util.concurrent.TimeUnit;

@ElementTypesAreNonnullByDefault
abstract class SmoothRateLimiter extends RateLimiter {
   double maxPermits;
   private long nextFreeTicketMicros = 0L;
   double stableIntervalMicros;
   double storedPermits;

   private SmoothRateLimiter(RateLimiter.SleepingStopwatch var1) {
      super(var1);
   }

   abstract double coolDownIntervalMicros();

   @Override
   final double doGetRate() {
      return (double)TimeUnit.SECONDS.toMicros(1L) / this.stableIntervalMicros;
   }

   abstract void doSetRate(double var1, double var3);

   @Override
   final void doSetRate(double var1, long var3) {
      this.resync(var3);
      double var5 = (double)TimeUnit.SECONDS.toMicros(1L) / var1;
      this.stableIntervalMicros = var5;
      this.doSetRate(var1, var5);
   }

   @Override
   final long queryEarliestAvailable(long var1) {
      return this.nextFreeTicketMicros;
   }

   @Override
   final long reserveEarliestAvailable(int var1, long var2) {
      this.resync(var2);
      var2 = this.nextFreeTicketMicros;
      double var6 = (double)var1;
      double var4 = Math.min(var6, this.storedPermits);
      long var10 = this.storedPermitsToWaitTime(this.storedPermits, var4);
      long var8 = (long)((var6 - var4) * this.stableIntervalMicros);
      this.nextFreeTicketMicros = LongMath.saturatedAdd(this.nextFreeTicketMicros, var10 + var8);
      this.storedPermits -= var4;
      return var2;
   }

   void resync(long var1) {
      long var5 = this.nextFreeTicketMicros;
      if (var1 > var5) {
         double var3 = (double)(var1 - var5) / this.coolDownIntervalMicros();
         this.storedPermits = Math.min(this.maxPermits, this.storedPermits + var3);
         this.nextFreeTicketMicros = var1;
      }
   }

   abstract long storedPermitsToWaitTime(double var1, double var3);

   static final class SmoothBursty extends SmoothRateLimiter {
      final double maxBurstSeconds;

      SmoothBursty(RateLimiter.SleepingStopwatch var1, double var2) {
         super(var1);
         this.maxBurstSeconds = var2;
      }

      @Override
      double coolDownIntervalMicros() {
         return this.stableIntervalMicros;
      }

      @Override
      void doSetRate(double var1, double var3) {
         var3 = this.maxPermits;
         this.maxPermits = this.maxBurstSeconds * var1;
         if (var3 == Double.POSITIVE_INFINITY) {
            this.storedPermits = this.maxPermits;
         } else {
            var1 = 0.0;
            if (var3 != 0.0) {
               var1 = this.storedPermits * this.maxPermits / var3;
            }

            this.storedPermits = var1;
         }
      }

      @Override
      long storedPermitsToWaitTime(double var1, double var3) {
         return 0L;
      }
   }

   static final class SmoothWarmingUp extends SmoothRateLimiter {
      private double coldFactor;
      private double slope;
      private double thresholdPermits;
      private final long warmupPeriodMicros;

      SmoothWarmingUp(RateLimiter.SleepingStopwatch var1, long var2, TimeUnit var4, double var5) {
         super(var1);
         this.warmupPeriodMicros = var4.toMicros(var2);
         this.coldFactor = var5;
      }

      private double permitsToTime(double var1) {
         return this.stableIntervalMicros + var1 * this.slope;
      }

      @Override
      double coolDownIntervalMicros() {
         return (double)this.warmupPeriodMicros / this.maxPermits;
      }

      @Override
      void doSetRate(double var1, double var3) {
         double var7 = this.maxPermits;
         var1 = this.coldFactor * var3;
         long var9 = this.warmupPeriodMicros;
         double var5 = (double)var9 * 0.5 / var3;
         this.thresholdPermits = var5;
         this.maxPermits = var5 + (double)var9 * 2.0 / (var3 + var1);
         this.slope = (var1 - var3) / (this.maxPermits - this.thresholdPermits);
         if (var7 == Double.POSITIVE_INFINITY) {
            this.storedPermits = 0.0;
         } else {
            if (var7 == 0.0) {
               var1 = this.maxPermits;
            } else {
               var1 = this.storedPermits * this.maxPermits / var7;
            }

            this.storedPermits = var1;
         }
      }

      @Override
      long storedPermitsToWaitTime(double var1, double var3) {
         double var5 = var1 - this.thresholdPermits;
         long var7;
         if (var5 > 0.0) {
            var1 = Math.min(var5, var3);
            var7 = (long)((this.permitsToTime(var5) + this.permitsToTime(var5 - var1)) * var1 / 2.0);
            var3 -= var1;
         } else {
            var7 = 0L;
         }

         return var7 + (long)(this.stableIntervalMicros * var3);
      }
   }
}
