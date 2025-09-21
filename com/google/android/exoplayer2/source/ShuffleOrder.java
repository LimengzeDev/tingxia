package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

public interface ShuffleOrder {
   ShuffleOrder cloneAndClear();

   ShuffleOrder cloneAndInsert(int var1, int var2);

   ShuffleOrder cloneAndRemove(int var1, int var2);

   int getFirstIndex();

   int getLastIndex();

   int getLength();

   int getNextIndex(int var1);

   int getPreviousIndex(int var1);

   public static class DefaultShuffleOrder implements ShuffleOrder {
      private final int[] indexInShuffled;
      private final Random random;
      private final int[] shuffled;

      public DefaultShuffleOrder(int var1) {
         this(var1, new Random());
      }

      public DefaultShuffleOrder(int var1, long var2) {
         this(var1, new Random(var2));
      }

      private DefaultShuffleOrder(int var1, Random var2) {
         this(createShuffledList(var1, var2), var2);
      }

      public DefaultShuffleOrder(int[] var1, long var2) {
         this(Arrays.copyOf(var1, var1.length), new Random(var2));
      }

      private DefaultShuffleOrder(int[] var1, Random var2) {
         this.shuffled = var1;
         this.random = var2;
         this.indexInShuffled = new int[var1.length];
         int var3 = 0;

         while (var3 < var1.length) {
            this.indexInShuffled[var1[var3]] = var3++;
         }
      }

      private static int[] createShuffledList(int var0, Random var1) {
         int[] var5 = new int[var0];
         int var2 = 0;

         while (var2 < var0) {
            int var3 = var2 + 1;
            int var4 = var1.nextInt(var3);
            var5[var2] = var5[var4];
            var5[var4] = var2;
            var2 = var3;
         }

         return var5;
      }

      @Override
      public ShuffleOrder cloneAndClear() {
         return new ShuffleOrder.DefaultShuffleOrder(0, new Random(this.random.nextLong()));
      }

      @Override
      public ShuffleOrder cloneAndInsert(int var1, int var2) {
         int[] var8 = new int[var2];
         int[] var7 = new int[var2];
         int var4 = 0;
         int var3 = 0;

         while (var3 < var2) {
            var8[var3] = this.random.nextInt(this.shuffled.length + 1);
            Random var9 = this.random;
            int var5 = var3 + 1;
            int var6 = var9.nextInt(var5);
            var7[var3] = var7[var6];
            var7[var6] = var3 + var1;
            var3 = var5;
         }

         Arrays.sort(var8);
         int[] var13 = new int[this.shuffled.length + var2];
         int var12 = 0;
         var3 = 0;

         while (true) {
            int[] var10 = this.shuffled;
            if (var4 >= var10.length + var2) {
               return new ShuffleOrder.DefaultShuffleOrder(var13, new Random(this.random.nextLong()));
            }

            if (var12 < var2 && var3 == var8[var12]) {
               var13[var4] = var7[var12];
               var12++;
            } else {
               var13[var4] = var10[var3];
               if (var13[var4] >= var1) {
                  var13[var4] += var2;
               }

               var3++;
            }

            var4++;
         }
      }

      @Override
      public ShuffleOrder cloneAndRemove(int var1, int var2) {
         int var6 = var2 - var1;
         int[] var8 = new int[this.shuffled.length - var6];
         int var3 = 0;
         int var4 = 0;

         while (true) {
            int[] var7 = this.shuffled;
            if (var3 >= var7.length) {
               return new ShuffleOrder.DefaultShuffleOrder(var8, new Random(this.random.nextLong()));
            }

            if (var7[var3] >= var1 && var7[var3] < var2) {
               var4++;
            } else {
               int var5;
               if (var7[var3] >= var1) {
                  var5 = var7[var3] - var6;
               } else {
                  var5 = var7[var3];
               }

               var8[var3 - var4] = var5;
            }

            var3++;
         }
      }

      @Override
      public int getFirstIndex() {
         int[] var2 = this.shuffled;
         int var1;
         if (var2.length > 0) {
            var1 = var2[0];
         } else {
            var1 = -1;
         }

         return var1;
      }

      @Override
      public int getLastIndex() {
         int[] var2 = this.shuffled;
         int var1;
         if (var2.length > 0) {
            var1 = var2[var2.length - 1];
         } else {
            var1 = -1;
         }

         return var1;
      }

      @Override
      public int getLength() {
         return this.shuffled.length;
      }

      @Override
      public int getNextIndex(int var1) {
         var1 = this.indexInShuffled[var1] + 1;
         int[] var2 = this.shuffled;
         if (var1 < var2.length) {
            var1 = var2[var1];
         } else {
            var1 = -1;
         }

         return var1;
      }

      @Override
      public int getPreviousIndex(int var1) {
         int var2 = this.indexInShuffled[var1];
         var1 = -1;
         if (--var2 >= 0) {
            var1 = this.shuffled[var2];
         }

         return var1;
      }
   }

   public static final class UnshuffledShuffleOrder implements ShuffleOrder {
      private final int length;

      public UnshuffledShuffleOrder(int var1) {
         this.length = var1;
      }

      @Override
      public ShuffleOrder cloneAndClear() {
         return new ShuffleOrder.UnshuffledShuffleOrder(0);
      }

      @Override
      public ShuffleOrder cloneAndInsert(int var1, int var2) {
         return new ShuffleOrder.UnshuffledShuffleOrder(this.length + var2);
      }

      @Override
      public ShuffleOrder cloneAndRemove(int var1, int var2) {
         return new ShuffleOrder.UnshuffledShuffleOrder(this.length - var2 + var1);
      }

      @Override
      public int getFirstIndex() {
         byte var1;
         if (this.length > 0) {
            var1 = 0;
         } else {
            var1 = -1;
         }

         return var1;
      }

      @Override
      public int getLastIndex() {
         int var1 = this.length;
         if (var1 > 0) {
            var1--;
         } else {
            var1 = -1;
         }

         return var1;
      }

      @Override
      public int getLength() {
         return this.length;
      }

      @Override
      public int getNextIndex(int var1) {
         if (++var1 >= this.length) {
            var1 = -1;
         }

         return var1;
      }

      @Override
      public int getPreviousIndex(int var1) {
         byte var2 = -1;
         int var3 = var1 - 1;
         var1 = var2;
         if (var3 >= 0) {
            var1 = var3;
         }

         return var1;
      }
   }
}
