package com.google.android.exoplayer2.upstream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SlidingPercentile {
   private static final Comparator<SlidingPercentile.Sample> INDEX_COMPARATOR = SlidingPercentile$$ExternalSyntheticLambda0.INSTANCE;
   private static final int MAX_RECYCLED_SAMPLES = 5;
   private static final int SORT_ORDER_BY_INDEX = 1;
   private static final int SORT_ORDER_BY_VALUE = 0;
   private static final int SORT_ORDER_NONE = -1;
   private static final Comparator<SlidingPercentile.Sample> VALUE_COMPARATOR = SlidingPercentile$$ExternalSyntheticLambda1.INSTANCE;
   private int currentSortOrder;
   private final int maxWeight;
   private int nextSampleIndex;
   private int recycledSampleCount;
   private final SlidingPercentile.Sample[] recycledSamples;
   private final ArrayList<SlidingPercentile.Sample> samples;
   private int totalWeight;

   public SlidingPercentile(int var1) {
      this.maxWeight = var1;
      this.recycledSamples = new SlidingPercentile.Sample[5];
      this.samples = new ArrayList<>();
      this.currentSortOrder = -1;
   }

   private void ensureSortedByIndex() {
      if (this.currentSortOrder != 1) {
         Collections.sort(this.samples, INDEX_COMPARATOR);
         this.currentSortOrder = 1;
      }
   }

   private void ensureSortedByValue() {
      if (this.currentSortOrder != 0) {
         Collections.sort(this.samples, VALUE_COMPARATOR);
         this.currentSortOrder = 0;
      }
   }

   public void addSample(int var1, float var2) {
      this.ensureSortedByIndex();
      int var3 = this.recycledSampleCount;
      SlidingPercentile.Sample var12;
      if (var3 > 0) {
         SlidingPercentile.Sample[] var4 = this.recycledSamples;
         this.recycledSampleCount = --var3;
         var12 = var4[var3];
      } else {
         var12 = new SlidingPercentile.Sample();
      }

      var3 = this.nextSampleIndex++;
      var12.index = var3;
      var12.weight = var1;
      var12.value = var2;
      this.samples.add(var12);
      this.totalWeight += var1;

      while (true) {
         var3 = this.totalWeight;
         var1 = this.maxWeight;
         if (var3 <= var1) {
            return;
         }

         var1 = var3 - var1;
         SlidingPercentile.Sample var5 = this.samples.get(0);
         if (var5.weight <= var1) {
            this.totalWeight = this.totalWeight - var5.weight;
            this.samples.remove(0);
            var1 = this.recycledSampleCount;
            if (var1 < 5) {
               SlidingPercentile.Sample[] var13 = this.recycledSamples;
               this.recycledSampleCount = var1 + 1;
               var13[var1] = var5;
            }
         } else {
            var5.weight -= var1;
            this.totalWeight -= var1;
         }
      }
   }

   public float getPercentile(float var1) {
      this.ensureSortedByValue();
      float var2 = (float)this.totalWeight;
      int var4 = 0;

      for (int var3 = 0; var4 < this.samples.size(); var4++) {
         SlidingPercentile.Sample var5 = this.samples.get(var4);
         var3 += var5.weight;
         if ((float)var3 >= var1 * var2) {
            return var5.value;
         }
      }

      if (this.samples.isEmpty()) {
         var1 = Float.NaN;
      } else {
         ArrayList var7 = this.samples;
         var1 = ((SlidingPercentile.Sample)var7.get(var7.size() - 1)).value;
      }

      return var1;
   }

   public void reset() {
      this.samples.clear();
      this.currentSortOrder = -1;
      this.nextSampleIndex = 0;
      this.totalWeight = 0;
   }

   private static class Sample {
      public int index;
      public float value;
      public int weight;

      private Sample() {
      }
   }
}
