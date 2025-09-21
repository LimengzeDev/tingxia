package com.db.chart.model;

import android.graphics.drawable.Drawable;
import com.db.chart.Tools;

public class Point extends ChartEntry {
   private static final int DEFAULT_COLOR = -16777216;
   private static final float DOTS_RADIUS = 3.0F;
   private static final float DOTS_THICKNESS = 4.0F;
   private static final String TAG = "chart.model.Point";
   private Drawable mDrawable;
   private boolean mHasStroke;
   private float mRadius;
   private int mStrokeColor;
   private float mStrokeThickness;

   public Point(String var1, float var2) {
      super(var1, var2);
      this.isVisible = false;
      this.mRadius = Tools.fromDpToPx(4.0F);
      this.mHasStroke = false;
      this.mStrokeThickness = Tools.fromDpToPx(3.0F);
      this.mStrokeColor = -16777216;
      this.mDrawable = null;
   }

   public Drawable getDrawable() {
      return this.mDrawable;
   }

   public float getRadius() {
      return this.mRadius;
   }

   public int getStrokeColor() {
      return this.mStrokeColor;
   }

   public float getStrokeThickness() {
      return this.mStrokeThickness;
   }

   public boolean hasStroke() {
      return this.mHasStroke;
   }

   public Point setDrawable(Drawable var1) {
      if (var1 != null) {
         this.isVisible = true;
         this.mDrawable = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Drawable argument can't be null.");
      }
   }

   public Point setRadius(float var1) {
      if (!(var1 < 0.0F)) {
         this.isVisible = true;
         this.mRadius = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Dot radius can't be < 0.");
      }
   }

   public Point setStrokeColor(int var1) {
      this.isVisible = true;
      this.mHasStroke = true;
      this.mStrokeColor = var1;
      return this;
   }

   public Point setStrokeThickness(float var1) {
      if (!(var1 < 0.0F)) {
         this.isVisible = true;
         this.mHasStroke = true;
         this.mStrokeThickness = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Grid thickness < 0.");
      }
   }
}
