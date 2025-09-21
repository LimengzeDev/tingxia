package com.hjq.shape.drawable;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;

public class ShapeState extends ConstantState {
   public float mCenterX;
   public float mCenterY;
   public int mChangingConfigurations;
   public ShapeGradientOrientation mGradientOrientation;
   public float mGradientRadius;
   public int mGradientType;
   public boolean mHasSolidColor;
   public boolean mHasStrokeColor;
   public int mHeight;
   public int mInnerRadius;
   public float mInnerRadiusRatio;
   public int mLineGravity;
   public boolean mOpaque;
   public Rect mPadding;
   public float[] mPositions;
   public float mRadius;
   public float[] mRadiusArray;
   public int mShadowColor;
   public int mShadowOffsetX;
   public int mShadowOffsetY;
   public int mShadowSize;
   public int mShapeType = 0;
   public int mSolidColor;
   public int[] mSolidColors;
   public int mStrokeColor;
   public int[] mStrokeColors;
   public float mStrokeDashGap;
   public float mStrokeDashWidth;
   public int mStrokeWidth;
   public int[] mTempSolidColors;
   public float[] mTempSolidPositions;
   public int[] mTempStrokeColors;
   public float[] mTempStrokePositions;
   public int mThickness;
   public float mThicknessRatio;
   public boolean mUseLevel;
   public boolean mUseLevelForShape;
   public int mWidth;

   public ShapeState() {
      this.mGradientType = 0;
      this.mGradientOrientation = ShapeGradientOrientation.TOP_BOTTOM;
      this.mStrokeWidth = -1;
      this.mWidth = -1;
      this.mHeight = -1;
      this.mCenterX = 0.5F;
      this.mCenterY = 0.5F;
      this.mGradientRadius = 0.5F;
      this.mLineGravity = 17;
   }

   public ShapeState(ShapeState var1) {
      this.mGradientType = 0;
      this.mGradientOrientation = ShapeGradientOrientation.TOP_BOTTOM;
      this.mStrokeWidth = -1;
      this.mWidth = -1;
      this.mHeight = -1;
      this.mCenterX = 0.5F;
      this.mCenterY = 0.5F;
      this.mGradientRadius = 0.5F;
      this.mLineGravity = 17;
      this.mChangingConfigurations = var1.mChangingConfigurations;
      this.mShapeType = var1.mShapeType;
      this.mGradientType = var1.mGradientType;
      this.mGradientOrientation = var1.mGradientOrientation;
      int[] var2 = var1.mSolidColors;
      if (var2 != null) {
         this.mSolidColors = (int[])var2.clone();
      }

      var2 = var1.mStrokeColors;
      if (var2 != null) {
         this.mStrokeColors = (int[])var2.clone();
      }

      float[] var4 = var1.mPositions;
      if (var4 != null) {
         this.mPositions = (float[])var4.clone();
      }

      this.mHasSolidColor = var1.mHasSolidColor;
      this.mHasStrokeColor = var1.mHasStrokeColor;
      this.mSolidColor = var1.mSolidColor;
      this.mStrokeWidth = var1.mStrokeWidth;
      this.mStrokeColor = var1.mStrokeColor;
      this.mStrokeDashWidth = var1.mStrokeDashWidth;
      this.mStrokeDashGap = var1.mStrokeDashGap;
      this.mRadius = var1.mRadius;
      float[] var5 = var1.mRadiusArray;
      if (var5 != null) {
         this.mRadiusArray = (float[])var5.clone();
      }

      if (var1.mPadding != null) {
         this.mPadding = new Rect(var1.mPadding);
      }

      this.mWidth = var1.mWidth;
      this.mHeight = var1.mHeight;
      this.mInnerRadiusRatio = var1.mInnerRadiusRatio;
      this.mThicknessRatio = var1.mThicknessRatio;
      this.mInnerRadius = var1.mInnerRadius;
      this.mThickness = var1.mThickness;
      this.mCenterX = var1.mCenterX;
      this.mCenterY = var1.mCenterY;
      this.mGradientRadius = var1.mGradientRadius;
      this.mUseLevel = var1.mUseLevel;
      this.mUseLevelForShape = var1.mUseLevelForShape;
      this.mOpaque = var1.mOpaque;
      this.mShadowSize = var1.mShadowSize;
      this.mShadowColor = var1.mShadowColor;
      this.mShadowOffsetX = var1.mShadowOffsetX;
      this.mShadowOffsetY = var1.mShadowOffsetY;
      this.mLineGravity = var1.mLineGravity;
   }

   private void computeOpacity() {
      if (this.mShapeType != 0) {
         this.mOpaque = false;
      } else if (this.mRadius > 0.0F || this.mRadiusArray != null) {
         this.mOpaque = false;
      } else if (this.mShadowSize > 0) {
         this.mOpaque = false;
      } else if (this.mStrokeWidth > 0 && !isOpaque(this.mStrokeColor)) {
         this.mOpaque = false;
      } else if (this.mHasSolidColor) {
         this.mOpaque = isOpaque(this.mSolidColor);
      } else {
         int[] var3 = this.mSolidColors;
         if (var3 != null) {
            int var2 = var3.length;

            for (int var1 = 0; var1 < var2; var1++) {
               if (!isOpaque(var3[var1])) {
                  this.mOpaque = false;
                  return;
               }
            }
         }

         if (this.mHasStrokeColor) {
            this.mOpaque = isOpaque(this.mStrokeColor);
         } else {
            var3 = this.mStrokeColors;
            if (var3 != null) {
               int var5 = var3.length;

               for (int var4 = 0; var4 < var5; var4++) {
                  if (!isOpaque(var3[var4])) {
                     this.mOpaque = false;
                     return;
                  }
               }
            }

            this.mOpaque = true;
         }
      }
   }

   private static boolean isOpaque(int var0) {
      boolean var1;
      if ((var0 >> 24 & 0xFF) == 255) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int getChangingConfigurations() {
      return this.mChangingConfigurations;
   }

   public Drawable newDrawable() {
      return new ShapeDrawable(this);
   }

   public Drawable newDrawable(Resources var1) {
      return new ShapeDrawable(this);
   }

   public void setCornerRadii(float[] var1) {
      this.mRadiusArray = var1;
      if (var1 == null) {
         this.mRadius = 0.0F;
      }
   }

   public void setCornerRadius(float var1) {
      float var2 = var1;
      if (var1 < 0.0F) {
         var2 = 0.0F;
      }

      this.mRadius = var2;
      this.mRadiusArray = null;
   }

   public void setGradientCenter(float var1, float var2) {
      this.mCenterX = var1;
      this.mCenterY = var2;
   }

   public void setGradientRadius(float var1) {
      this.mGradientRadius = var1;
   }

   public void setGradientType(int var1) {
      this.mGradientType = var1;
   }

   public void setShadowColor(int var1) {
      this.mShadowColor = var1;
   }

   public void setShadowOffsetX(int var1) {
      this.mShadowOffsetX = var1;
   }

   public void setShadowOffsetY(int var1) {
      this.mShadowOffsetY = var1;
   }

   public void setShadowSize(int var1) {
      this.mShadowSize = var1;
   }

   public void setShape(int var1) {
      this.mShapeType = var1;
      this.computeOpacity();
   }

   public void setSize(int var1, int var2) {
      this.mWidth = var1;
      this.mHeight = var2;
   }

   public void setSolidColor(int var1) {
      this.mHasSolidColor = true;
      this.mSolidColor = var1;
      this.mSolidColors = null;
      this.computeOpacity();
   }

   public void setSolidColor(int... var1) {
      if (var1 == null) {
         this.mSolidColor = 0;
         this.mHasSolidColor = true;
         this.computeOpacity();
      } else {
         if (var1.length == 1) {
            this.mHasSolidColor = true;
            this.mSolidColor = var1[0];
            this.mSolidColors = null;
         } else {
            this.mHasSolidColor = false;
            this.mSolidColor = 0;
            this.mSolidColors = var1;
         }

         this.computeOpacity();
      }
   }

   public void setStrokeColor(int... var1) {
      if (var1 == null) {
         this.mStrokeColor = 0;
         this.mHasStrokeColor = true;
         this.computeOpacity();
      } else {
         if (var1.length == 1) {
            this.mHasStrokeColor = true;
            this.mStrokeColor = var1[0];
            this.mStrokeColors = null;
         } else {
            this.mHasStrokeColor = false;
            this.mStrokeColor = 0;
            this.mStrokeColors = var1;
         }

         this.computeOpacity();
      }
   }

   public void setStrokeDash(float var1, float var2) {
      this.mStrokeDashWidth = var1;
      this.mStrokeDashGap = var2;
      this.computeOpacity();
   }

   public void setStrokeWidth(int var1) {
      this.mStrokeWidth = var1;
      this.computeOpacity();
   }
}
