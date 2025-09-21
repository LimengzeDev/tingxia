package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

@ElementTypesAreNonnullByDefault
abstract class InterruptibleTask<T> extends AtomicReference<Runnable> implements Runnable {
   private static final Runnable DONE = new InterruptibleTask.DoNothingRunnable();
   private static final int MAX_BUSY_WAIT_SPINS = 1000;
   private static final Runnable PARKED = new InterruptibleTask.DoNothingRunnable();

   private void waitForInterrupt(Thread var1) {
      Runnable var6 = this.get();
      InterruptibleTask.Blocker var7 = null;
      boolean var2 = false;
      int var3 = 0;

      while (true) {
         boolean var5 = var6 instanceof InterruptibleTask.Blocker;
         if (!var5 && var6 != PARKED) {
            if (var2) {
               var1.interrupt();
            }

            return;
         }

         if (var5) {
            var7 = (InterruptibleTask.Blocker)var6;
         }

         int var4;
         var4 = var3 + 1;
         label40:
         if (var4 > 1000) {
            Runnable var8 = PARKED;
            if (var6 != var8) {
               var10 = var2;
               if (!this.compareAndSet(var6, var8)) {
                  break label40;
               }
            }

            if (!Thread.interrupted() && !var2) {
               var2 = false;
            } else {
               var2 = true;
            }

            LockSupport.park(var7);
            var10 = var2;
         } else {
            Thread.yield();
            var10 = var2;
         }

         var6 = this.get();
         var2 = var10;
         var3 = var4;
      }
   }

   abstract void afterRanInterruptiblyFailure(Throwable var1);

   abstract void afterRanInterruptiblySuccess(@ParametricNullness T var1);

   final void interruptTask() {
      Runnable var1 = this.get();
      if (var1 instanceof Thread) {
         InterruptibleTask.Blocker var2 = new InterruptibleTask.Blocker(this);
         var2.setOwner(Thread.currentThread());
         if (this.compareAndSet(var1, var2)) {
            try {
               ((Thread)var1).interrupt();
            } finally {
               if (this.getAndSet(DONE) == PARKED) {
                  LockSupport.unpark((Thread)var1);
               }
            }
         }
      }
   }

   abstract boolean isDone();

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      Thread var3 = Thread.currentThread();
      Object var2 = null;
      if (this.compareAndSet(null, var3)) {
         boolean var1 = this.isDone() ^ true;
         if (var1) {
            try {
               var2 = this.runInterruptibly();
            } catch (Throwable var5) {
               if (!this.compareAndSet(var3, DONE)) {
                  this.waitForInterrupt(var3);
               }

               if (var1) {
                  this.afterRanInterruptiblyFailure(var5);
               }

               return;
            }
         }

         if (!this.compareAndSet(var3, DONE)) {
            this.waitForInterrupt(var3);
         }

         if (var1) {
            this.afterRanInterruptiblySuccess(NullnessCasts.uncheckedCastNullableTToT((T)var2));
         }
      }
   }

   @ParametricNullness
   abstract T runInterruptibly() throws Exception;

   abstract String toPendingString();

   @Override
   public final String toString() {
      Runnable var1 = this.get();
      String var4;
      if (var1 == DONE) {
         var4 = "running=[DONE]";
      } else if (var1 instanceof InterruptibleTask.Blocker) {
         var4 = "running=[INTERRUPTED]";
      } else if (var1 instanceof Thread) {
         String var5 = ((Thread)var1).getName();
         StringBuilder var2 = new StringBuilder(String.valueOf(var5).length() + 21);
         var2.append("running=[RUNNING ON ");
         var2.append(var5);
         var2.append("]");
         var4 = var2.toString();
      } else {
         var4 = "running=[NOT STARTED YET]";
      }

      String var3 = this.toPendingString();
      StringBuilder var6 = new StringBuilder(String.valueOf(var4).length() + 2 + String.valueOf(var3).length());
      var6.append(var4);
      var6.append(", ");
      var6.append(var3);
      return var6.toString();
   }

   static final class Blocker extends AbstractOwnableSynchronizer implements Runnable {
      private final InterruptibleTask<?> task;

      private Blocker(InterruptibleTask<?> var1) {
         this.task = var1;
      }

      private void setOwner(Thread var1) {
         super.setExclusiveOwnerThread(var1);
      }

      @Override
      public void run() {
      }

      @Override
      public String toString() {
         return this.task.toString();
      }
   }

   private static final class DoNothingRunnable implements Runnable {
      private DoNothingRunnable() {
      }

      @Override
      public void run() {
      }
   }
}
