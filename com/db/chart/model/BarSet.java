package com.db.chart.model;

import java.util.Iterator;

public class BarSet extends ChartSet {
   private static final String TAG = "chart.model.BarSet";

   public BarSet() {
   }

   public BarSet(String[] var1, float[] var2) {
      if (var1 != null && var2 != null) {
         if (var1.length != var2.length) {
            throw new IllegalArgumentException("Arrays size doesn't match.");
         } else {
            int var4 = var1.length;

            for (int var3 = 0; var3 < var4; var3++) {
               this.addBar(var1[var3], var2[var3]);
            }
         }
      } else {
         throw new IllegalArgumentException("Labels or/and values can't be null.");
      }
   }

   public void addBar(Bar var1) {
      this.addEntry(var1);
   }

   public void addBar(String var1, float var2) {
      this.addBar(new Bar(var1, var2));
   }

   public int getColor() {
      return this.getEntry(0).getColor();
   }

   public BarSet setColor(int var1) {
      Iterator var2 = this.getEntries().iterator();

      while (var2.hasNext()) {
         ((ChartEntry)var2.next()).setColor(var1);
      }

      return this;
   }

   public BarSet setGradientColor(int[] var1, float[] var2) {
      if (var1 != null && var1.length != 0) {
         Iterator var3 = this.getEntries().iterator();

         while (var3.hasNext()) {
            ((Bar)((ChartEntry)var3.next())).setGradientColor(var1, var2);
         }

         return this;
      } else {
         throw new IllegalArgumentException("Colors argument can't be null or empty.");
      }
   }
}
