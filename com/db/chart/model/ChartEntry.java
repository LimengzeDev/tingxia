package com.db.chart.model;

import android.graphics.Color;

public abstract class ChartEntry {
   private static final int DEFAULT_COLOR = -16777216;
   boolean isVisible;
   private int mColor;
   private final String mLabel;
   private int[] mShadowColor;
   private float mShadowDx;
   private float mShadowDy;
   private float mShadowRadius;
   private float mValue;
   private float mX;
   private float mY;

   ChartEntry(String var1, float var2) {
      this.mLabel = var1;
      this.mValue = var2;
      this.mColor = -16777216;
      this.mShadowRadius = 0.0F;
      this.mShadowDx = 0.0F;
      this.mShadowDy = 0.0F;
      this.mShadowColor = new int[4];
   }

   public int getColor() {
      return this.mColor;
   }

   public String getLabel() {
      return this.mLabel;
   }

   public int[] getShadowColor() {
      return this.mShadowColor;
   }

   public float getShadowDx() {
      return this.mShadowDx;
   }

   public float getShadowDy() {
      return this.mShadowDy;
   }

   public float getShadowRadius() {
      return this.mShadowRadius;
   }

   public float getValue() {
      return this.mValue;
   }

   public float getX() {
      return this.mX;
   }

   public float getY() {
      return this.mY;
   }

   public boolean hasShadow() {
      boolean var1;
      if (this.mShadowRadius != 0.0F) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isVisible() {
      return this.isVisible;
   }

   public void setColor(int var1) {
      this.isVisible = true;
      this.mColor = var1;
   }

   public void setCoordinates(float var1, float var2) {
      this.mX = var1;
      this.mY = var2;
   }

   public void setShadow(float var1, float var2, float var3, int var4) {
      this.mShadowRadius = var1;
      this.mShadowDx = var2;
      this.mShadowDy = var3;
      this.mShadowColor[0] = Color.alpha(var4);
      this.mShadowColor[1] = Color.red(var4);
      this.mShadowColor[2] = Color.blue(var4);
      this.mShadowColor[3] = Color.green(var4);
   }

   public void setValue(float var1) {
      this.mValue = var1;
   }

   public void setVisible(boolean var1) {
      this.isVisible = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Label=");
      var1.append(this.mLabel);
      var1.append(" \n");
      var1.append("Value=");
      var1.append(this.mValue);
      var1.append("\n");
      var1.append("X = ");
      var1.append(this.mX);
      var1.append("\n");
      var1.append("Y = ");
      var1.append(this.mY);
      return var1.toString();
   }
}
