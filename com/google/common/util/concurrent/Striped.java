package com.google.common.util.concurrent;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.MapMaker;
import com.google.common.math.IntMath;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@ElementTypesAreNonnullByDefault
public abstract class Striped<L> {
   private static final int ALL_SET = -1;
   private static final int LARGE_LAZY_CUTOFF = 1024;
   private static final Supplier<ReadWriteLock> READ_WRITE_LOCK_SUPPLIER = new Supplier<ReadWriteLock>() {
      public ReadWriteLock get() {
         return new ReentrantReadWriteLock();
      }
   };
   private static final Supplier<ReadWriteLock> WEAK_SAFE_READ_WRITE_LOCK_SUPPLIER = new Supplier<ReadWriteLock>() {
      public ReadWriteLock get() {
         return new Striped.WeakSafeReadWriteLock();
      }
   };

   private Striped() {
   }

   private static int ceilToPowerOfTwo(int var0) {
      return 1 << IntMath.log2(var0, RoundingMode.CEILING);
   }

   static <L> Striped<L> custom(int var0, Supplier<L> var1) {
      return new Striped.CompactStriped<>(var0, var1);
   }

   private static <L> Striped<L> lazy(int var0, Supplier<L> var1) {
      Object var2;
      if (var0 < 1024) {
         var2 = new Striped.SmallLazyStriped(var0, var1);
      } else {
         var2 = new Striped.LargeLazyStriped(var0, var1);
      }

      return (Striped<L>)var2;
   }

   public static Striped<Lock> lazyWeakLock(int var0) {
      return lazy(var0, new Supplier<Lock>() {
         public Lock get() {
            return new ReentrantLock(false);
         }
      });
   }

   public static Striped<ReadWriteLock> lazyWeakReadWriteLock(int var0) {
      return lazy(var0, WEAK_SAFE_READ_WRITE_LOCK_SUPPLIER);
   }

   public static Striped<Semaphore> lazyWeakSemaphore(int var0, int var1) {
      return lazy(var0, new Supplier<Semaphore>(var1) {
         final int val$permits;

         {
            this.val$permits = var1;
         }

         public Semaphore get() {
            return new Semaphore(this.val$permits, false);
         }
      });
   }

   public static Striped<Lock> lock(int var0) {
      return custom(var0, new Supplier<Lock>() {
         public Lock get() {
            return new Striped.PaddedLock();
         }
      });
   }

   public static Striped<ReadWriteLock> readWriteLock(int var0) {
      return custom(var0, READ_WRITE_LOCK_SUPPLIER);
   }

   public static Striped<Semaphore> semaphore(int var0, int var1) {
      return custom(var0, new Supplier<Semaphore>(var1) {
         final int val$permits;

         {
            this.val$permits = var1;
         }

         public Semaphore get() {
            return new Striped.PaddedSemaphore(this.val$permits);
         }
      });
   }

   private static int smear(int var0) {
      var0 ^= var0 >>> 20 ^ var0 >>> 12;
      return var0 >>> 4 ^ var0 >>> 7 ^ var0;
   }

   public Iterable<L> bulkGet(Iterable<? extends Object> var1) {
      ArrayList var6 = Lists.newArrayList(var1);
      if (var6.isEmpty()) {
         return ImmutableList.of();
      } else {
         int[] var5 = new int[var6.size()];

         for (int var2 = 0; var2 < var6.size(); var2++) {
            var5[var2] = this.indexFor(var6.get(var2));
         }

         Arrays.sort(var5);
         int var3 = var5[0];
         var6.set(0, this.getAt(var3));

         for (int var7 = 1; var7 < var6.size(); var7++) {
            int var4 = var5[var7];
            if (var4 == var3) {
               var6.set(var7, var6.get(var7 - 1));
            } else {
               var6.set(var7, this.getAt(var4));
               var3 = var4;
            }
         }

         return Collections.unmodifiableList(var6);
      }
   }

   public abstract L get(Object var1);

   public abstract L getAt(int var1);

   abstract int indexFor(Object var1);

   public abstract int size();

   private static class CompactStriped<L> extends Striped.PowerOfTwoStriped<L> {
      private final Object[] array;

      private CompactStriped(int var1, Supplier<L> var2) {
         super(var1);
         byte var3 = 0;
         boolean var4;
         if (var1 <= 1073741824) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "Stripes must be <= 2^30)");
         this.array = new Object[this.mask + 1];
         var1 = var3;

         while (true) {
            Object[] var5 = this.array;
            if (var1 >= var5.length) {
               return;
            }

            var5[var1] = var2.get();
            var1++;
         }
      }

      @Override
      public L getAt(int var1) {
         return (L)this.array[var1];
      }

      @Override
      public int size() {
         return this.array.length;
      }
   }

   static class LargeLazyStriped<L> extends Striped.PowerOfTwoStriped<L> {
      final ConcurrentMap<Integer, L> locks;
      final int size;
      final Supplier<L> supplier;

      LargeLazyStriped(int var1, Supplier<L> var2) {
         super(var1);
         if (this.mask == -1) {
            var1 = Integer.MAX_VALUE;
         } else {
            var1 = this.mask + 1;
         }

         this.size = var1;
         this.supplier = var2;
         this.locks = new MapMaker().weakValues().makeMap();
      }

      @Override
      public L getAt(int var1) {
         if (this.size != Integer.MAX_VALUE) {
            Preconditions.checkElementIndex(var1, this.size());
         }

         Object var2 = this.locks.get(Integer.valueOf(var1));
         if (var2 != null) {
            return (L)var2;
         } else {
            var2 = this.supplier.get();
            return MoreObjects.firstNonNull(this.locks.putIfAbsent(var1, (L)var2), (L)var2);
         }
      }

      @Override
      public int size() {
         return this.size;
      }
   }

   private static class PaddedLock extends ReentrantLock {
      long unused1;
      long unused2;
      long unused3;

      PaddedLock() {
         super(false);
      }
   }

   private static class PaddedSemaphore extends Semaphore {
      long unused1;
      long unused2;
      long unused3;

      PaddedSemaphore(int var1) {
         super(var1, false);
      }
   }

   private abstract static class PowerOfTwoStriped<L> extends Striped<L> {
      final int mask;

      PowerOfTwoStriped(int var1) {
         boolean var2;
         if (var1 > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "Stripes must be positive");
         if (var1 > 1073741824) {
            var1 = -1;
         } else {
            var1 = Striped.ceilToPowerOfTwo(var1) - 1;
         }

         this.mask = var1;
      }

      @Override
      public final L get(Object var1) {
         return this.getAt(this.indexFor(var1));
      }

      @Override
      final int indexFor(Object var1) {
         return Striped.smear(var1.hashCode()) & this.mask;
      }
   }

   static class SmallLazyStriped<L> extends Striped.PowerOfTwoStriped<L> {
      final AtomicReferenceArray<Striped.SmallLazyStriped.ArrayReference<? extends L>> locks;
      final ReferenceQueue<L> queue = new ReferenceQueue<>();
      final int size;
      final Supplier<L> supplier;

      SmallLazyStriped(int var1, Supplier<L> var2) {
         super(var1);
         if (this.mask == -1) {
            var1 = Integer.MAX_VALUE;
         } else {
            var1 = this.mask + 1;
         }

         this.size = var1;
         this.locks = new AtomicReferenceArray<>(var1);
         this.supplier = var2;
      }

      private void drainQueue() {
         while (true) {
            Reference var1 = this.queue.poll();
            if (var1 == null) {
               return;
            }

            Striped.SmallLazyStriped.ArrayReference var2 = (Striped.SmallLazyStriped.ArrayReference)var1;
            this.locks.compareAndSet(var2.index, var2, null);
         }
      }

      @Override
      public L getAt(int var1) {
         if (this.size != Integer.MAX_VALUE) {
            Preconditions.checkElementIndex(var1, this.size());
         }

         Striped.SmallLazyStriped.ArrayReference var3 = this.locks.get(var1);
         Object var2;
         if (var3 == null) {
            var2 = null;
         } else {
            var2 = var3.get();
         }

         if (var2 != null) {
            return (L)var2;
         } else {
            Object var4 = this.supplier.get();
            Striped.SmallLazyStriped.ArrayReference var5 = new Striped.SmallLazyStriped.ArrayReference<>(var4, var1, this.queue);

            while (!this.locks.compareAndSet(var1, var3, var5)) {
               var3 = this.locks.get(var1);
               if (var3 == null) {
                  var2 = null;
               } else {
                  var2 = var3.get();
               }

               if (var2 != null) {
                  return (L)var2;
               }
            }

            this.drainQueue();
            return (L)var4;
         }
      }

      @Override
      public int size() {
         return this.size;
      }

      private static final class ArrayReference<L> extends WeakReference<L> {
         final int index;

         ArrayReference(L var1, int var2, ReferenceQueue<L> var3) {
            super((L)var1, var3);
            this.index = var2;
         }
      }
   }

   private static final class WeakSafeCondition extends ForwardingCondition {
      private final Condition delegate;
      private final Striped.WeakSafeReadWriteLock strongReference;

      WeakSafeCondition(Condition var1, Striped.WeakSafeReadWriteLock var2) {
         this.delegate = var1;
         this.strongReference = var2;
      }

      @Override
      Condition delegate() {
         return this.delegate;
      }
   }

   private static final class WeakSafeLock extends ForwardingLock {
      private final Lock delegate;
      private final Striped.WeakSafeReadWriteLock strongReference;

      WeakSafeLock(Lock var1, Striped.WeakSafeReadWriteLock var2) {
         this.delegate = var1;
         this.strongReference = var2;
      }

      @Override
      Lock delegate() {
         return this.delegate;
      }

      @Override
      public Condition newCondition() {
         return new Striped.WeakSafeCondition(this.delegate.newCondition(), this.strongReference);
      }
   }

   private static final class WeakSafeReadWriteLock implements ReadWriteLock {
      private final ReadWriteLock delegate = new ReentrantReadWriteLock();

      WeakSafeReadWriteLock() {
      }

      @Override
      public Lock readLock() {
         return new Striped.WeakSafeLock(this.delegate.readLock(), this);
      }

      @Override
      public Lock writeLock() {
         return new Striped.WeakSafeLock(this.delegate.writeLock(), this);
      }
   }
}
