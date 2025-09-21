package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class RateLimiter {
   @CheckForNull
   private volatile Object mutexDoNotUseDirectly;
   private final RateLimiter.SleepingStopwatch stopwatch;

   RateLimiter(RateLimiter.SleepingStopwatch var1) {
      this.stopwatch = Preconditions.checkNotNull(var1);
   }

   private boolean canAcquire(long var1, long var3) {
      boolean var5;
      if (this.queryEarliestAvailable(var1) - var3 <= var1) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private static void checkPermits(int var0) {
      boolean var1;
      if (var0 > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "Requested permits (%s) must be positive", var0);
   }

   public static RateLimiter create(double var0) {
      return create(var0, RateLimiter.SleepingStopwatch.createFromSystemTimer());
   }

   public static RateLimiter create(double var0, long var2, TimeUnit var4) {
      boolean var5;
      if (var2 >= 0L) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5, "warmupPeriod must not be negative: %s", var2);
      return create(var0, var2, var4, 3.0, RateLimiter.SleepingStopwatch.createFromSystemTimer());
   }

   static RateLimiter create(double var0, long var2, TimeUnit var4, double var5, RateLimiter.SleepingStopwatch var7) {
      SmoothRateLimiter.SmoothWarmingUp var8 = new SmoothRateLimiter.SmoothWarmingUp(var7, var2, var4, var5);
      var8.setRate(var0);
      return var8;
   }

   static RateLimiter create(double var0, RateLimiter.SleepingStopwatch var2) {
      SmoothRateLimiter.SmoothBursty var3 = new SmoothRateLimiter.SmoothBursty(var2, 1.0);
      var3.setRate(var0);
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Object mutex() {
      Object var2 = this.mutexDoNotUseDirectly;
      if (var2 == null) {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label150: {
            try {
               var2 = this.mutexDoNotUseDirectly;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label150;
            }

            Object var1 = var2;
            if (var2 == null) {
               try {
                  var1 = new Object();
                  this.mutexDoNotUseDirectly = var1;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var25 = false;
                  break label150;
               }
            }

            label137:
            try {
               // $VF: monitorexit
               return var1;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var26 = false;
               break label137;
            }
         }

         while (true) {
            Throwable var23 = var10000;

            try {
               // $VF: monitorexit
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var27 = false;
               continue;
            }
         }
      } else {
         return var2;
      }
   }

   public double acquire() {
      return this.acquire(1);
   }

   public double acquire(int var1) {
      long var2 = this.reserve(var1);
      this.stopwatch.sleepMicrosUninterruptibly(var2);
      return (double)var2 * 1.0 / (double)TimeUnit.SECONDS.toMicros(1L);
   }

   abstract double doGetRate();

   abstract void doSetRate(double var1, long var3);

   public final double getRate() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial com/google/common/util/concurrent/RateLimiter.mutex ()Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: invokevirtual com/google/common/util/concurrent/RateLimiter.doGetRate ()D
      // 0b: dstore 1
      // 0c: aload 3
      // 0d: monitorexit
      // 0e: dload 1
      // 0f: dreturn
      // 10: astore 4
      // 12: aload 3
      // 13: monitorexit
      // 14: aload 4
      // 16: athrow
   }

   abstract long queryEarliestAvailable(long var1);

   final long reserve(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: iload 1
      // 01: invokestatic com/google/common/util/concurrent/RateLimiter.checkPermits (I)V
      // 04: aload 0
      // 05: invokespecial com/google/common/util/concurrent/RateLimiter.mutex ()Ljava/lang/Object;
      // 08: astore 5
      // 0a: aload 5
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: iload 1
      // 0f: aload 0
      // 10: getfield com/google/common/util/concurrent/RateLimiter.stopwatch Lcom/google/common/util/concurrent/RateLimiter$SleepingStopwatch;
      // 13: invokevirtual com/google/common/util/concurrent/RateLimiter$SleepingStopwatch.readMicros ()J
      // 16: invokevirtual com/google/common/util/concurrent/RateLimiter.reserveAndGetWaitLength (IJ)J
      // 19: lstore 2
      // 1a: aload 5
      // 1c: monitorexit
      // 1d: lload 2
      // 1e: lreturn
      // 1f: astore 4
      // 21: aload 5
      // 23: monitorexit
      // 24: aload 4
      // 26: athrow
   }

   final long reserveAndGetWaitLength(int var1, long var2) {
      return Math.max(this.reserveEarliestAvailable(var1, var2) - var2, 0L);
   }

   abstract long reserveEarliestAvailable(int var1, long var2);

   public final void setRate(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: dload 1
      // 01: dconst_0
      // 02: dcmpl
      // 03: ifle 12
      // 06: dload 1
      // 07: invokestatic java/lang/Double.isNaN (D)Z
      // 0a: ifne 12
      // 0d: bipush 1
      // 0e: istore 3
      // 0f: goto 14
      // 12: bipush 0
      // 13: istore 3
      // 14: iload 3
      // 15: ldc "rate must be positive"
      // 17: invokestatic com/google/common/base/Preconditions.checkArgument (ZLjava/lang/Object;)V
      // 1a: aload 0
      // 1b: invokespecial com/google/common/util/concurrent/RateLimiter.mutex ()Ljava/lang/Object;
      // 1e: astore 5
      // 20: aload 5
      // 22: monitorenter
      // 23: aload 0
      // 24: dload 1
      // 25: aload 0
      // 26: getfield com/google/common/util/concurrent/RateLimiter.stopwatch Lcom/google/common/util/concurrent/RateLimiter$SleepingStopwatch;
      // 29: invokevirtual com/google/common/util/concurrent/RateLimiter$SleepingStopwatch.readMicros ()J
      // 2c: invokevirtual com/google/common/util/concurrent/RateLimiter.doSetRate (DJ)V
      // 2f: aload 5
      // 31: monitorexit
      // 32: return
      // 33: astore 4
      // 35: aload 5
      // 37: monitorexit
      // 38: aload 4
      // 3a: athrow
   }

   @Override
   public String toString() {
      return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", this.getRate());
   }

   public boolean tryAcquire() {
      return this.tryAcquire(1, 0L, TimeUnit.MICROSECONDS);
   }

   public boolean tryAcquire(int var1) {
      return this.tryAcquire(var1, 0L, TimeUnit.MICROSECONDS);
   }

   public boolean tryAcquire(int param1, long param2, TimeUnit param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 4
      // 02: lload 2
      // 03: invokevirtual java/util/concurrent/TimeUnit.toMicros (J)J
      // 06: lconst_0
      // 07: invokestatic java/lang/Math.max (JJ)J
      // 0a: lstore 2
      // 0b: iload 1
      // 0c: invokestatic com/google/common/util/concurrent/RateLimiter.checkPermits (I)V
      // 0f: aload 0
      // 10: invokespecial com/google/common/util/concurrent/RateLimiter.mutex ()Ljava/lang/Object;
      // 13: astore 7
      // 15: aload 7
      // 17: monitorenter
      // 18: aload 0
      // 19: getfield com/google/common/util/concurrent/RateLimiter.stopwatch Lcom/google/common/util/concurrent/RateLimiter$SleepingStopwatch;
      // 1c: invokevirtual com/google/common/util/concurrent/RateLimiter$SleepingStopwatch.readMicros ()J
      // 1f: lstore 5
      // 21: aload 0
      // 22: lload 5
      // 24: lload 2
      // 25: invokespecial com/google/common/util/concurrent/RateLimiter.canAcquire (JJ)Z
      // 28: ifne 30
      // 2b: aload 7
      // 2d: monitorexit
      // 2e: bipush 0
      // 2f: ireturn
      // 30: aload 0
      // 31: iload 1
      // 32: lload 5
      // 34: invokevirtual com/google/common/util/concurrent/RateLimiter.reserveAndGetWaitLength (IJ)J
      // 37: lstore 2
      // 38: aload 7
      // 3a: monitorexit
      // 3b: aload 0
      // 3c: getfield com/google/common/util/concurrent/RateLimiter.stopwatch Lcom/google/common/util/concurrent/RateLimiter$SleepingStopwatch;
      // 3f: lload 2
      // 40: invokevirtual com/google/common/util/concurrent/RateLimiter$SleepingStopwatch.sleepMicrosUninterruptibly (J)V
      // 43: bipush 1
      // 44: ireturn
      // 45: astore 4
      // 47: aload 7
      // 49: monitorexit
      // 4a: aload 4
      // 4c: athrow
   }

   public boolean tryAcquire(long var1, TimeUnit var3) {
      return this.tryAcquire(1, var1, var3);
   }

   abstract static class SleepingStopwatch {
      protected SleepingStopwatch() {
      }

      public static RateLimiter.SleepingStopwatch createFromSystemTimer() {
         return new RateLimiter.SleepingStopwatch() {
            final Stopwatch stopwatch = Stopwatch.createStarted();

            @Override
            protected long readMicros() {
               return this.stopwatch.elapsed(TimeUnit.MICROSECONDS);
            }

            @Override
            protected void sleepMicrosUninterruptibly(long var1) {
               if (var1 > 0L) {
                  Uninterruptibles.sleepUninterruptibly(var1, TimeUnit.MICROSECONDS);
               }
            }
         };
      }

      protected abstract long readMicros();

      protected abstract void sleepMicrosUninterruptibly(long var1);
   }
}
