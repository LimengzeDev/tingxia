package com.db.chart.model;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.db.chart.Tools;
import java.util.Iterator;

public class LineSet extends ChartSet {
   private static final int DEFAULT_COLOR = -16777216;
   private static final float LINE_THICKNESS = 4.0F;
   private static final String TAG = "chart.model.LineSet";
   private int mBegin;
   private int mColor;
   private float[] mDashedIntervals;
   private int mDashedPhase;
   private int mEnd;
   private int mFillColor;
   private int[] mGradientColors;
   private float[] mGradientPositions;
   private boolean mHasFill;
   private boolean mHasGradientFill;
   private boolean mIsDashed;
   private boolean mIsSmooth;
   private int[] mShadowColor;
   private float mShadowDx;
   private float mShadowDy;
   private float mShadowRadius;
   private float mThickness;

   public LineSet() {
      this.init();
   }

   public LineSet(String[] var1, float[] var2) {
      this.init();
      if (var1 != null && var2 != null) {
         if (var1.length != var2.length) {
            throw new IllegalArgumentException("Arrays size doesn't match.");
         } else {
            int var4 = var1.length;

            for (int var3 = 0; var3 < var4; var3++) {
               this.addPoint(var1[var3], var2[var3]);
            }
         }
      } else {
         throw new IllegalArgumentException("Labels or/and values can't be null.");
      }
   }

   private void init() {
      this.mThickness = Tools.fromDpToPx(4.0F);
      this.mColor = -16777216;
      this.mIsDashed = false;
      this.mDashedIntervals = null;
      this.mDashedPhase = 0;
      this.mIsSmooth = false;
      this.mHasFill = false;
      this.mFillColor = -16777216;
      this.mHasGradientFill = false;
      this.mGradientColors = null;
      this.mGradientPositions = null;
      this.mBegin = 0;
      this.mEnd = 0;
      this.mShadowRadius = 0.0F;
      this.mShadowDx = 0.0F;
      this.mShadowDy = 0.0F;
      this.mShadowColor = new int[4];
   }

   public void addPoint(Point var1) {
      this.addEntry(var1);
   }

   public void addPoint(String var1, float var2) {
      this.addPoint(new Point(var1, var2));
   }

   public LineSet beginAt(int var1) {
      if (var1 >= 0 && var1 <= this.size()) {
         this.mBegin = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Index is negative or greater than set's size.");
      }
   }

   public LineSet endAt(int var1) {
      if (var1 < 0 || var1 > this.size()) {
         throw new IllegalArgumentException("Index is negative or greater than set's size.");
      } else if (var1 >= this.mBegin) {
         this.mEnd = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Index cannot be lesser than the start entry defined in beginAt(index).");
      }
   }

   public int getBegin() {
      return this.mBegin;
   }

   public int getColor() {
      return this.mColor;
   }

   public float[] getDashedIntervals() {
      return this.mDashedIntervals;
   }

   public int getDashedPhase() {
      return this.mDashedPhase;
   }

   public int getEnd() {
      int var2 = this.mEnd;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.size();
      }

      return var1;
   }

   public int getFillColor() {
      return this.mFillColor;
   }

   public int[] getGradientColors() {
      return this.mGradientColors;
   }

   public float[] getGradientPositions() {
      return this.mGradientPositions;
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

   public float getThickness() {
      return this.mThickness;
   }

   public boolean hasFill() {
      return this.mHasFill;
   }

   public boolean hasGradientFill() {
      return this.mHasGradientFill;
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

   public boolean isDashed() {
      return this.mIsDashed;
   }

   public boolean isSmooth() {
      return this.mIsSmooth;
   }

   public LineSet setColor(int var1) {
      this.mColor = var1;
      return this;
   }

   public LineSet setDashed(float[] var1) {
      if (var1 != null) {
         this.mIsDashed = true;
         this.mDashedIntervals = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Argument can't be null.");
      }
   }

   public LineSet setDashedPhase(int var1) {
      this.mDashedPhase = var1;
      return this;
   }

   public LineSet setDotsColor(int var1) {
      Iterator var2 = this.getEntries().iterator();

      while (var2.hasNext()) {
         ((ChartEntry)var2.next()).setColor(var1);
      }

      return this;
   }

   public LineSet setDotsDrawable(Drawable var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Drawable argument can't be null.");
      } else {
         Iterator var2 = this.getEntries().iterator();

         while (var2.hasNext()) {
            ((Point)((ChartEntry)var2.next())).setDrawable(var1);
         }

         return this;
      }
   }

   public LineSet setDotsRadius(float var1) {
      if (var1 < 0.0F) {
         throw new IllegalArgumentException("Dots radius can't be < 0.");
      } else {
         Iterator var2 = this.getEntries().iterator();

         while (var2.hasNext()) {
            ((Point)((ChartEntry)var2.next())).setRadius(var1);
         }

         return this;
      }
   }

   public LineSet setDotsStrokeColor(int var1) {
      Iterator var2 = this.getEntries().iterator();

      while (var2.hasNext()) {
         ((Point)((ChartEntry)var2.next())).setStrokeColor(var1);
      }

      return this;
   }

   public LineSet setDotsStrokeThickness(float var1) {
      if (var1 < 0.0F) {
         throw new IllegalArgumentException("Dots thickness can't be < 0.");
      } else {
         Iterator var2 = this.getEntries().iterator();

         while (var2.hasNext()) {
            ((Point)((ChartEntry)var2.next())).setStrokeThickness(var1);
         }

         return this;
      }
   }

   public LineSet setFill(int var1) {
      this.mHasFill = true;
      this.mFillColor = var1;
      if (this.mColor == -16777216) {
         this.mColor = var1;
      }

      return this;
   }

   public LineSet setGradientFill(int[] var1, float[] var2) {
      if (var1 != null && var1.length != 0) {
         this.mHasGradientFill = true;
         this.mGradientColors = var1;
         this.mGradientPositions = var2;
         if (this.mColor == -16777216) {
            this.mColor = var1[0];
         }

         return this;
      } else {
         throw new IllegalArgumentException("Colors argument can't be null or empty.");
      }
   }

   @Override
   public void setShadow(float var1, float var2, float var3, int var4) {
      super.setShadow(var1, var2, var3, var4);
      this.mShadowRadius = var1;
      this.mShadowDx = var2;
      this.mShadowDy = var3;
      this.mShadowColor[0] = Color.alpha(var4);
      this.mShadowColor[1] = Color.red(var4);
      this.mShadowColor[2] = Color.blue(var4);
      this.mShadowColor[3] = Color.green(var4);
   }

   public LineSet setSmooth(boolean var1) {
      this.mIsSmooth = var1;
      return this;
   }

   public LineSet setThickness(float var1) {
      if (!(var1 < 0.0F)) {
         this.mThickness = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Line thickness can't be <= 0.");
      }
   }
}
