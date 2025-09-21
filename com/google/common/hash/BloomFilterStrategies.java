package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.common.math.LongMath;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
enum BloomFilterStrategies implements BloomFilter.Strategy {
   MURMUR128_MITZ_32 {
      @Override
      public <T> boolean mightContain(@ParametricNullness T var1, Funnel<? super T> var2, int var3, BloomFilterStrategies.LockFreeBitArray var4) {
         long var12 = var4.bitSize();
         long var10 = Hashing.murmur3_128().hashObject(var1, var2).asLong();
         int var8 = (int)var10;
         int var9 = (int)(var10 >>> 32);

         for (int var5 = 1; var5 <= var3; var5++) {
            int var7 = var5 * var9 + var8;
            int var6 = var7;
            if (var7 < 0) {
               var6 = ~var7;
            }

            if (!var4.get((long)var6 % var12)) {
               return false;
            }
         }

         return true;
      }

      @Override
      public <T> boolean put(@ParametricNullness T var1, Funnel<? super T> var2, int var3, BloomFilterStrategies.LockFreeBitArray var4) {
         long var12 = var4.bitSize();
         long var10 = Hashing.murmur3_128().hashObject(var1, var2).asLong();
         int var9 = (int)var10;
         int var8 = (int)(var10 >>> 32);
         int var5 = 1;

         boolean var14;
         for (var14 = false; var5 <= var3; var5++) {
            int var7 = var5 * var8 + var9;
            int var6 = var7;
            if (var7 < 0) {
               var6 = ~var7;
            }

            var14 |= var4.set((long)var6 % var12);
         }

         return var14;
      }
   },
   MURMUR128_MITZ_64 {
      private long lowerEight(byte[] var1) {
         return Longs.fromBytes(var1[7], var1[6], var1[5], var1[4], var1[3], var1[2], var1[1], var1[0]);
      }

      private long upperEight(byte[] var1) {
         return Longs.fromBytes(var1[15], var1[14], var1[13], var1[12], var1[11], var1[10], var1[9], var1[8]);
      }

      @Override
      public <T> boolean mightContain(@ParametricNullness T var1, Funnel<? super T> var2, int var3, BloomFilterStrategies.LockFreeBitArray var4) {
         long var8 = var4.bitSize();
         var1 = Hashing.murmur3_128().hashObject(var1, var2).getBytesInternal();
         long var6 = this.lowerEight(var1);
         long var10 = this.upperEight(var1);

         for (int var5 = 0; var5 < var3; var5++) {
            if (!var4.get((Long.MAX_VALUE & var6) % var8)) {
               return false;
            }

            var6 += var10;
         }

         return true;
      }

      @Override
      public <T> boolean put(@ParametricNullness T var1, Funnel<? super T> var2, int var3, BloomFilterStrategies.LockFreeBitArray var4) {
         long var8 = var4.bitSize();
         var1 = Hashing.murmur3_128().hashObject(var1, var2).getBytesInternal();
         long var6 = this.lowerEight(var1);
         long var10 = this.upperEight(var1);
         int var5 = 0;

         boolean var12;
         for (var12 = false; var5 < var3; var5++) {
            var12 |= var4.set((Long.MAX_VALUE & var6) % var8);
            var6 += var10;
         }

         return var12;
      }
   };
   private static final BloomFilterStrategies[] $VALUES = $values();

   private BloomFilterStrategies() {
   }

   static final class LockFreeBitArray {
      private static final int LONG_ADDRESSABLE_BITS = 6;
      private final LongAddable bitCount;
      final AtomicLongArray data;

      LockFreeBitArray(long var1) {
         boolean var3;
         if (var1 > 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3, "data length is zero!");
         this.data = new AtomicLongArray(Ints.checkedCast(LongMath.divide(var1, 64L, RoundingMode.CEILING)));
         this.bitCount = LongAddables.create();
      }

      LockFreeBitArray(long[] var1) {
         int var3 = var1.length;
         int var2 = 0;
         boolean var4;
         if (var3 > 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "data length is zero!");
         this.data = new AtomicLongArray(var1);
         this.bitCount = LongAddables.create();
         long var5 = 0L;

         for (int var7 = var1.length; var2 < var7; var2++) {
            var5 += (long)Long.bitCount(var1[var2]);
         }

         this.bitCount.add(var5);
      }

      public static long[] toPlainArray(AtomicLongArray var0) {
         int var2 = var0.length();
         long[] var3 = new long[var2];

         for (int var1 = 0; var1 < var2; var1++) {
            var3[var1] = var0.get(var1);
         }

         return var3;
      }

      long bitCount() {
         return this.bitCount.sum();
      }

      long bitSize() {
         return (long)this.data.length() * 64L;
      }

      BloomFilterStrategies.LockFreeBitArray copy() {
         return new BloomFilterStrategies.LockFreeBitArray(toPlainArray(this.data));
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         if (var1 instanceof BloomFilterStrategies.LockFreeBitArray) {
            var1 = var1;
            return Arrays.equals(toPlainArray(this.data), toPlainArray(var1.data));
         } else {
            return false;
         }
      }

      boolean get(long var1) {
         long var4 = this.data.get((int)(var1 >>> 6));
         boolean var3;
         if ((1L << (int)var1 & var4) != 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      @Override
      public int hashCode() {
         return Arrays.hashCode(toPlainArray(this.data));
      }

      void putAll(BloomFilterStrategies.LockFreeBitArray var1) {
         boolean var11;
         if (this.data.length() == var1.data.length()) {
            var11 = true;
         } else {
            var11 = false;
         }

         Preconditions.checkArgument(var11, "BitArrays must be of equal length (%s != %s)", this.data.length(), var1.data.length());

         for (int var2 = 0; var2 < this.data.length(); var2++) {
            long var9 = var1.data.get(var2);

            boolean var3;
            long var5;
            long var7;
            while (true) {
               var7 = this.data.get(var2);
               var5 = var7 | var9;
               if (var7 == var5) {
                  var3 = 0;
                  break;
               }

               if (this.data.compareAndSet(var2, var7, var5)) {
                  var3 = 1;
                  break;
               }
            }

            if (var3) {
               var3 = Long.bitCount(var5);
               int var4 = Long.bitCount(var7);
               this.bitCount.add((long)(var3 - var4));
            }
         }
      }

      boolean set(long var1) {
         if (this.get(var1)) {
            return false;
         } else {
            int var3 = (int)(var1 >>> 6);
            int var4 = (int)var1;

            long var5;
            do {
               var5 = this.data.get(var3);
               var1 = var5 | 1L << var4;
               if (var5 == var1) {
                  return false;
               }
            } while (!this.data.compareAndSet(var3, var5, var1));

            this.bitCount.increment();
            return true;
         }
      }
   }
}
