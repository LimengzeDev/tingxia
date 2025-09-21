package com.db.chart.model;

public class Bar extends ChartEntry {
   private static final String TAG = "chart.model.Bar";
   private int[] mGradientColors;
   private float[] mGradientPositions;
   private boolean mHasGradientColor;

   public Bar(String var1, float var2) {
      super(var1, var2);
      this.isVisible = true;
      this.mHasGradientColor = false;
   }

   public int[] getGradientColors() {
      return this.mGradientColors;
   }

   public float[] getGradientPositions() {
      return this.mGradientPositions;
   }

   public boolean hasGradientColor() {
      return this.mHasGradientColor;
   }

   public Bar setGradientColor(int[] var1, float[] var2) {
      if (var1 != null && var1.length != 0) {
         this.mHasGradientColor = true;
         this.mGradientColors = var1;
         this.mGradientPositions = var2;
         return this;
      } else {
         throw new IllegalArgumentException("Colors argument can't be null or empty.");
      }
   }
}
