package com.google.common.hash;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.math.DoubleMath;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class BloomFilter<T> implements Predicate<T>, Serializable {
   private final BloomFilterStrategies.LockFreeBitArray bits;
   private final Funnel<? super T> funnel;
   private final int numHashFunctions;
   private final BloomFilter.Strategy strategy;

   private BloomFilter(BloomFilterStrategies.LockFreeBitArray var1, int var2, Funnel<? super T> var3, BloomFilter.Strategy var4) {
      boolean var6 = true;
      boolean var5;
      if (var2 > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5, "numHashFunctions (%s) must be > 0", var2);
      if (var2 <= 255) {
         var5 = var6;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5, "numHashFunctions (%s) must be <= 255", var2);
      this.bits = Preconditions.checkNotNull(var1);
      this.numHashFunctions = var2;
      this.funnel = Preconditions.checkNotNull(var3);
      this.strategy = Preconditions.checkNotNull(var4);
   }

   public static <T> BloomFilter<T> create(Funnel<? super T> var0, int var1) {
      return create(var0, (long)var1);
   }

   public static <T> BloomFilter<T> create(Funnel<? super T> var0, int var1, double var2) {
      return create(var0, (long)var1, var2);
   }

   public static <T> BloomFilter<T> create(Funnel<? super T> var0, long var1) {
      return create(var0, var1, 0.03);
   }

   public static <T> BloomFilter<T> create(Funnel<? super T> var0, long var1, double var3) {
      return create(var0, var1, var3, BloomFilterStrategies.MURMUR128_MITZ_64);
   }

   static <T> BloomFilter<T> create(Funnel<? super T> var0, long var1, double var3, BloomFilter.Strategy var5) {
      Preconditions.checkNotNull(var0);
      boolean var8 = true;
      long var17;
      int var6 = (var17 = var1 - 0L) == 0L ? 0 : (var17 < 0L ? -1 : 1);
      boolean var7;
      if (var6 >= 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      Preconditions.checkArgument(var7, "Expected insertions (%s) must be >= 0", var1);
      if (var3 > 0.0) {
         var7 = true;
      } else {
         var7 = false;
      }

      Preconditions.checkArgument(var7, "False positive probability (%s) must be > 0.0", var3);
      if (var3 < 1.0) {
         var7 = var8;
      } else {
         var7 = false;
      }

      Preconditions.checkArgument(var7, "False positive probability (%s) must be < 1.0", var3);
      Preconditions.checkNotNull(var5);
      if (var6 == 0) {
         var1 = 1L;
      }

      long var9 = optimalNumOfBits(var1, var3);
      var6 = optimalNumOfHashFunctions(var1, var9);

      try {
         BloomFilterStrategies.LockFreeBitArray var11 = new BloomFilterStrategies.LockFreeBitArray(var9);
         return new BloomFilter<>(var11, var6, var0, var5);
      } catch (IllegalArgumentException var12) {
         StringBuilder var13 = new StringBuilder(57);
         var13.append("Could not create BloomFilter of ");
         var13.append(var9);
         var13.append(" bits");
         throw new IllegalArgumentException(var13.toString(), var12);
      }
   }

   static long optimalNumOfBits(long var0, double var2) {
      double var4 = var2;
      if (var2 == 0.0) {
         var4 = Double.MIN_VALUE;
      }

      return (long)((double)(-var0) * Math.log(var4) / (Math.log(2.0) * Math.log(2.0)));
   }

   static int optimalNumOfHashFunctions(long var0, long var2) {
      return Math.max(1, (int)Math.round((double)var2 / (double)var0 * Math.log(2.0)));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static <T> BloomFilter<T> readFrom(InputStream var0, Funnel<? super T> var1) throws IOException {
      Preconditions.checkNotNull(var0, "InputStream");
      Preconditions.checkNotNull(var1, "Funnel");
      int var5 = -1;

      byte var2;
      int var3;
      int var4;
      label63: {
         DataInputStream var6;
         try {
            var6 = new DataInputStream(var0);
            var2 = var6.readByte();
         } catch (RuntimeException var13) {
            var14 = var13;
            var4 = -1;
            var3 = -1;
            var2 = (byte)var5;
            break label63;
         }

         label55: {
            label54: {
               try {
                  var3 = UnsignedBytes.toInt(var6.readByte());
               } catch (RuntimeException var12) {
                  var14 = var12;
                  var3 = -1;
                  break label54;
               }

               try {
                  var5 = var6.readInt();
                  break label55;
               } catch (RuntimeException var11) {
                  var14 = var11;
               }
            }

            var4 = -1;
            break label63;
         }

         RuntimeException var10000;
         label64: {
            long[] var7;
            try {
               var15 = BloomFilterStrategies.values()[var2];
               var7 = new long[var5];
            } catch (RuntimeException var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label64;
            }

            for (int var17 = 0; var17 < var5; var17++) {
               try {
                  var7[var17] = var6.readLong();
               } catch (RuntimeException var9) {
                  var10000 = var9;
                  boolean var20 = false;
                  break label64;
               }
            }

            try {
               BloomFilterStrategies.LockFreeBitArray var19 = new BloomFilterStrategies.LockFreeBitArray(var7);
               return new BloomFilter<>(var19, var3, var1, var15);
            } catch (RuntimeException var8) {
               var10000 = var8;
               boolean var21 = false;
            }
         }

         var14 = var10000;
         var4 = var5;
      }

      StringBuilder var16 = new StringBuilder(134);
      var16.append("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ");
      var16.append((int)var2);
      var16.append(" numHashFunctions: ");
      var16.append(var3);
      var16.append(" dataLength: ");
      var16.append(var4);
      throw new IOException(var16.toString(), var14);
   }

   private Object writeReplace() {
      return new BloomFilter.SerialForm<>(this);
   }

   @Deprecated
   @Override
   public boolean apply(@ParametricNullness T var1) {
      return this.mightContain((T)var1);
   }

   public long approximateElementCount() {
      long var5 = this.bits.bitSize();
      double var1 = (double)this.bits.bitCount();
      double var3 = (double)var5;
      return DoubleMath.roundToLong(-Math.log1p(-(var1 / var3)) * var3 / (double)this.numHashFunctions, RoundingMode.HALF_UP);
   }

   long bitSize() {
      return this.bits.bitSize();
   }

   public BloomFilter<T> copy() {
      return new BloomFilter<>(this.bits.copy(), this.numHashFunctions, this.funnel, this.strategy);
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof BloomFilter)) {
         return false;
      } else {
         var1 = var1;
         if (this.numHashFunctions != var1.numHashFunctions
            || !this.funnel.equals(var1.funnel)
            || !this.bits.equals(var1.bits)
            || !this.strategy.equals(var1.strategy)) {
            var2 = false;
         }

         return var2;
      }
   }

   public double expectedFpp() {
      return Math.pow((double)this.bits.bitCount() / (double)this.bitSize(), (double)this.numHashFunctions);
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.numHashFunctions, this.funnel, this.strategy, this.bits);
   }

   public boolean isCompatible(BloomFilter<T> var1) {
      Preconditions.checkNotNull(var1);
      boolean var2;
      if (this != var1
         && this.numHashFunctions == var1.numHashFunctions
         && this.bitSize() == var1.bitSize()
         && this.strategy.equals(var1.strategy)
         && this.funnel.equals(var1.funnel)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean mightContain(@ParametricNullness T var1) {
      return this.strategy.mightContain(var1, this.funnel, this.numHashFunctions, this.bits);
   }

   public boolean put(@ParametricNullness T var1) {
      return this.strategy.put(var1, this.funnel, this.numHashFunctions, this.bits);
   }

   public void putAll(BloomFilter<T> var1) {
      Preconditions.checkNotNull(var1);
      boolean var4;
      if (this != var1) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Cannot combine a BloomFilter with itself.");
      int var2 = this.numHashFunctions;
      int var3 = var1.numHashFunctions;
      if (var2 == var3) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "BloomFilters must have the same number of hash functions (%s != %s)", var2, var3);
      if (this.bitSize() == var1.bitSize()) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "BloomFilters must have the same size underlying bit arrays (%s != %s)", this.bitSize(), var1.bitSize());
      Preconditions.checkArgument(this.strategy.equals(var1.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, var1.strategy);
      Preconditions.checkArgument(this.funnel.equals(var1.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, var1.funnel);
      this.bits.putAll(var1.bits);
   }

   public void writeTo(OutputStream var1) throws IOException {
      DataOutputStream var3 = new DataOutputStream(var1);
      var3.writeByte(SignedBytes.checkedCast((long)this.strategy.ordinal()));
      var3.writeByte(UnsignedBytes.checkedCast((long)this.numHashFunctions));
      var3.writeInt(this.bits.data.length());

      for (int var2 = 0; var2 < this.bits.data.length(); var2++) {
         var3.writeLong(this.bits.data.get(var2));
      }
   }

   private static class SerialForm<T> implements Serializable {
      private static final long serialVersionUID = 1L;
      final long[] data;
      final Funnel<? super T> funnel;
      final int numHashFunctions;
      final BloomFilter.Strategy strategy;

      SerialForm(BloomFilter<T> var1) {
         this.data = BloomFilterStrategies.LockFreeBitArray.toPlainArray(var1.bits.data);
         this.numHashFunctions = var1.numHashFunctions;
         this.funnel = var1.funnel;
         this.strategy = var1.strategy;
      }

      Object readResolve() {
         return new BloomFilter(new BloomFilterStrategies.LockFreeBitArray(this.data), this.numHashFunctions, this.funnel, this.strategy);
      }
   }

   interface Strategy extends Serializable {
      <T> boolean mightContain(@ParametricNullness T var1, Funnel<? super T> var2, int var3, BloomFilterStrategies.LockFreeBitArray var4);

      int ordinal();

      <T> boolean put(@ParametricNullness T var1, Funnel<? super T> var2, int var3, BloomFilterStrategies.LockFreeBitArray var4);
   }
}
