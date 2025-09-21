package com.google.common.util.concurrent;

import com.google.common.collect.Sets;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AggregateFutureState<OutputT> extends AbstractFuture.TrustedFuture<OutputT> {
   private static final AggregateFutureState.AtomicHelper ATOMIC_HELPER;
   private static final Logger log;
   private volatile int remaining;
   @CheckForNull
   private volatile Set<Throwable> seenExceptions = null;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Class<AggregateFutureState> var2 = AggregateFutureState.class;
      log = Logger.getLogger(var2.getName());
      Object var0 = null;
      boolean var4 = false /* VF: Semaphore variable */;

      Object var1;
      label26:
      try {
         var4 = true;
         var1 = new AggregateFutureState.SafeAtomicHelper(
            AtomicReferenceFieldUpdater.newUpdater(var2, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(var2, "remaining")
         );
         var4 = false;
      } finally {
         if (var4) {
            var1 = new AggregateFutureState.SynchronizedAtomicHelper();
            break label26;
         }
      }

      ATOMIC_HELPER = (AggregateFutureState.AtomicHelper)var1;
      if (var0 != null) {
         log.log(Level.SEVERE, "SafeAtomicHelper is broken!", (Throwable)var0);
      }
   }

   AggregateFutureState(int var1) {
      this.remaining = var1;
   }

   abstract void addInitialException(Set<Throwable> var1);

   final void clearSeenExceptions() {
      this.seenExceptions = null;
   }

   final int decrementRemainingAndGet() {
      return ATOMIC_HELPER.decrementAndGetRemainingCount(this);
   }

   final Set<Throwable> getOrInitSeenExceptions() {
      Set var2 = this.seenExceptions;
      Set var1 = var2;
      if (var2 == null) {
         var1 = Sets.newConcurrentHashSet();
         this.addInitialException(var1);
         ATOMIC_HELPER.compareAndSetSeenExceptions(this, null, var1);
         var1 = this.seenExceptions;
         Objects.requireNonNull(var1);
         var1 = var1;
      }

      return var1;
   }

   private abstract static class AtomicHelper {
      private AtomicHelper() {
      }

      abstract void compareAndSetSeenExceptions(AggregateFutureState<?> var1, @CheckForNull Set<Throwable> var2, Set<Throwable> var3);

      abstract int decrementAndGetRemainingCount(AggregateFutureState<?> var1);
   }

   private static final class SafeAtomicHelper extends AggregateFutureState.AtomicHelper {
      final AtomicIntegerFieldUpdater<AggregateFutureState<?>> remainingCountUpdater;
      final AtomicReferenceFieldUpdater<AggregateFutureState<?>, Set<Throwable>> seenExceptionsUpdater;

      SafeAtomicHelper(AtomicReferenceFieldUpdater var1, AtomicIntegerFieldUpdater var2) {
         this.seenExceptionsUpdater = var1;
         this.remainingCountUpdater = var2;
      }

      @Override
      void compareAndSetSeenExceptions(AggregateFutureState<?> var1, @CheckForNull Set<Throwable> var2, Set<Throwable> var3) {
         this.seenExceptionsUpdater.compareAndSet(var1, var2, var3);
      }

      @Override
      int decrementAndGetRemainingCount(AggregateFutureState<?> var1) {
         return this.remainingCountUpdater.decrementAndGet(var1);
      }
   }

   private static final class SynchronizedAtomicHelper extends AggregateFutureState.AtomicHelper {
      private SynchronizedAtomicHelper() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      void compareAndSetSeenExceptions(AggregateFutureState<?> var1, @CheckForNull Set<Throwable> var2, Set<Throwable> var3) {
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (var1.seenExceptions == var2) {
                  var1.seenExceptions = var3;
               }

               // $VF: monitorexit
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var16 = var10000;

            try {
               // $VF: monitorexit
               throw var16;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               continue;
            }
         }
      }

      @Override
      int decrementAndGetRemainingCount(AggregateFutureState<?> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 0: aload 1
         // 1: monitorenter
         // 2: aload 1
         // 3: invokestatic com/google/common/util/concurrent/AggregateFutureState.access$306 (Lcom/google/common/util/concurrent/AggregateFutureState;)I
         // 6: istore 2
         // 7: aload 1
         // 8: monitorexit
         // 9: iload 2
         // a: ireturn
         // b: astore 3
         // c: aload 1
         // d: monitorexit
         // e: aload 3
         // f: athrow
      }
   }
}
