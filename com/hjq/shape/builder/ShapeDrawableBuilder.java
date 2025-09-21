package com.hjq.shape.builder;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.hjq.shape.drawable.ExtendStateListDrawable;
import com.hjq.shape.drawable.ShapeDrawable;
import com.hjq.shape.styleable.IShapeDrawableStyleable;

public final class ShapeDrawableBuilder {
   private static final int NO_COLOR = 0;
   private int mAngle;
   private float mBottomLeftRadius;
   private float mBottomRightRadius;
   private float mCenterX;
   private float mCenterY;
   private int mDashGap;
   private int mDashWidth;
   private int mGradientRadius;
   private int mGradientType;
   private int mInnerRadius;
   private float mInnerRadiusRatio;
   private int mLineGravity;
   private int mShadowColor;
   private int mShadowOffsetX;
   private int mShadowOffsetY;
   private int mShadowSize;
   private int mShape;
   private int mShapeHeight;
   private int mShapeWidth;
   private Integer mSolidCheckedColor;
   private int mSolidColor;
   private Integer mSolidDisabledColor;
   private Integer mSolidFocusedColor;
   private int[] mSolidGradientColors;
   private Integer mSolidPressedColor;
   private Integer mSolidSelectedColor;
   private Integer mStrokeCheckedColor;
   private int mStrokeColor;
   private Integer mStrokeDisabledColor;
   private Integer mStrokeFocusedColor;
   private int[] mStrokeGradientColors;
   private Integer mStrokePressedColor;
   private Integer mStrokeSelectedColor;
   private int mStrokeWidth;
   private int mThickness;
   private float mThicknessRatio;
   private float mTopLeftRadius;
   private float mTopRightRadius;
   private boolean mUseLevel;
   private final View mView;

   public ShapeDrawableBuilder(View var1, TypedArray var2, IShapeDrawableStyleable var3) {
      this.mView = var1;
      this.mShape = var2.getInt(var3.getShapeTypeStyleable(), 0);
      this.mShapeWidth = var2.getDimensionPixelSize(var3.getShapeWidthStyleable(), -1);
      this.mShapeHeight = var2.getDimensionPixelSize(var3.getShapeHeightStyleable(), -1);
      this.mSolidColor = var2.getColor(var3.getSolidColorStyleable(), 0);
      if (var2.hasValue(var3.getSolidPressedColorStyleable())) {
         this.mSolidPressedColor = var2.getColor(var3.getSolidPressedColorStyleable(), 0);
      }

      if (var3.getSolidCheckedColorStyleable() > 0 && var2.hasValue(var3.getSolidCheckedColorStyleable())) {
         this.mSolidCheckedColor = var2.getColor(var3.getSolidCheckedColorStyleable(), 0);
      }

      if (var2.hasValue(var3.getSolidDisabledColorStyleable())) {
         this.mSolidDisabledColor = var2.getColor(var3.getSolidDisabledColorStyleable(), 0);
      }

      if (var2.hasValue(var3.getSolidFocusedColorStyleable())) {
         this.mSolidFocusedColor = var2.getColor(var3.getSolidFocusedColorStyleable(), 0);
      }

      if (var2.hasValue(var3.getSolidSelectedColorStyleable())) {
         this.mSolidSelectedColor = var2.getColor(var3.getSolidSelectedColorStyleable(), 0);
      }

      int var4 = var2.getDimensionPixelSize(var3.getRadiusStyleable(), 0);
      this.mTopLeftRadius = (float)var2.getDimensionPixelSize(var3.getTopLeftRadiusStyleable(), var4);
      this.mTopRightRadius = (float)var2.getDimensionPixelSize(var3.getTopRightRadiusStyleable(), var4);
      this.mBottomLeftRadius = (float)var2.getDimensionPixelSize(var3.getBottomLeftRadiusStyleable(), var4);
      this.mBottomRightRadius = (float)var2.getDimensionPixelSize(var3.getBottomRightRadiusStyleable(), var4);
      if (var2.hasValue(var3.getSolidStartColorStyleable()) && var2.hasValue(var3.getSolidEndColorStyleable())) {
         if (var2.hasValue(var3.getSolidCenterColorStyleable())) {
            this.mSolidGradientColors = new int[]{
               var2.getColor(var3.getSolidStartColorStyleable(), 0),
               var2.getColor(var3.getSolidCenterColorStyleable(), 0),
               var2.getColor(var3.getSolidEndColorStyleable(), 0)
            };
         } else {
            this.mSolidGradientColors = new int[]{var2.getColor(var3.getSolidStartColorStyleable(), 0), var2.getColor(var3.getSolidEndColorStyleable(), 0)};
         }
      }

      if (var2.hasValue(var3.getStrokeStartColorStyleable()) && var2.hasValue(var3.getStrokeEndColorStyleable())) {
         if (var2.hasValue(var3.getStrokeCenterColorStyleable())) {
            this.mStrokeGradientColors = new int[]{
               var2.getColor(var3.getStrokeStartColorStyleable(), 0),
               var2.getColor(var3.getStrokeCenterColorStyleable(), 0),
               var2.getColor(var3.getStrokeEndColorStyleable(), 0)
            };
         } else {
            this.mStrokeGradientColors = new int[]{var2.getColor(var3.getStrokeStartColorStyleable(), 0), var2.getColor(var3.getStrokeEndColorStyleable(), 0)};
         }
      }

      this.mUseLevel = var2.getBoolean(var3.getUseLevelStyleable(), false);
      this.mAngle = (int)var2.getFloat(var3.getAngleStyleable(), 0.0F);
      this.mGradientType = var2.getInt(var3.getGradientTypeStyleable(), 0);
      this.mCenterX = var2.getFloat(var3.getCenterXStyleable(), 0.5F);
      this.mCenterY = var2.getFloat(var3.getCenterYStyleable(), 0.5F);
      this.mGradientRadius = var2.getDimensionPixelSize(var3.getGradientRadiusStyleable(), var4);
      this.mStrokeColor = var2.getColor(var3.getStrokeColorStyleable(), 0);
      if (var2.hasValue(var3.getStrokePressedColorStyleable())) {
         this.mStrokePressedColor = var2.getColor(var3.getStrokePressedColorStyleable(), 0);
      }

      if (var3.getStrokeCheckedColorStyleable() > 0 && var2.hasValue(var3.getStrokeCheckedColorStyleable())) {
         this.mStrokeCheckedColor = var2.getColor(var3.getStrokeCheckedColorStyleable(), 0);
      }

      if (var2.hasValue(var3.getStrokeDisabledColorStyleable())) {
         this.mStrokeDisabledColor = var2.getColor(var3.getStrokeDisabledColorStyleable(), 0);
      }

      if (var2.hasValue(var3.getStrokeFocusedColorStyleable())) {
         this.mStrokeFocusedColor = var2.getColor(var3.getStrokeFocusedColorStyleable(), 0);
      }

      if (var2.hasValue(var3.getStrokeSelectedColorStyleable())) {
         this.mStrokeSelectedColor = var2.getColor(var3.getStrokeSelectedColorStyleable(), 0);
      }

      this.mStrokeWidth = var2.getDimensionPixelSize(var3.getStrokeWidthStyleable(), 0);
      this.mDashWidth = var2.getDimensionPixelSize(var3.getDashWidthStyleable(), 0);
      this.mDashGap = var2.getDimensionPixelSize(var3.getDashGapStyleable(), 0);
      this.mShadowSize = var2.getDimensionPixelSize(var3.getShadowSizeStyleable(), 0);
      this.mShadowColor = var2.getColor(var3.getShadowColorStyleable(), 268435456);
      this.mShadowOffsetX = var2.getDimensionPixelOffset(var3.getShadowOffsetXStyleable(), 0);
      this.mShadowOffsetY = var2.getDimensionPixelOffset(var3.getShadowOffsetYStyleable(), 0);
      this.mInnerRadius = var2.getDimensionPixelOffset(var3.getInnerRadiusStyleable(), -1);
      this.mInnerRadiusRatio = var2.getFloat(var3.getInnerRadiusRatioStyleable(), 3.0F);
      this.mThickness = var2.getDimensionPixelOffset(var3.getThicknessStyleable(), -1);
      this.mThicknessRatio = var2.getFloat(var3.getThicknessRatioStyleable(), 9.0F);
      this.mLineGravity = var2.getInt(var3.getLineGravityStyleable(), 17);
   }

   public Drawable buildBackgroundDrawable() {
      Integer var3 = this.mSolidPressedColor;
      boolean var2 = false;
      boolean var1;
      if (var3 == null
         && this.mSolidCheckedColor == null
         && this.mSolidDisabledColor == null
         && this.mSolidFocusedColor == null
         && this.mSolidSelectedColor == null) {
         var1 = false;
      } else {
         var1 = true;
      }

      if (this.mStrokePressedColor != null
         || this.mStrokeCheckedColor != null
         || this.mStrokeDisabledColor != null
         || this.mStrokeFocusedColor != null
         || this.mStrokeSelectedColor != null) {
         var2 = true;
      }

      if (!this.isSolidGradientColors() && !this.isStrokeGradientColors() && this.mSolidColor == 0 && !var1 && this.mStrokeColor == 0 && !var2) {
         return null;
      } else {
         Drawable var6 = this.mView.getBackground();
         ShapeDrawable var7;
         if (var6 instanceof ExtendStateListDrawable) {
            var7 = this.convertShapeDrawable(((ExtendStateListDrawable)var6).getDefaultDrawable());
         } else {
            var7 = this.convertShapeDrawable(var6);
         }

         this.refreshShapeDrawable(var7, null, null);
         if (!var1 && !var2) {
            return var7;
         } else {
            ExtendStateListDrawable var4 = new ExtendStateListDrawable();
            if (this.mSolidPressedColor != null || this.mStrokePressedColor != null) {
               ShapeDrawable var5 = this.convertShapeDrawable(var4.getPressedDrawable());
               this.refreshShapeDrawable(var5, this.mSolidPressedColor, this.mStrokePressedColor);
               var4.setPressedDrawable(var5);
            }

            if (this.mSolidCheckedColor != null || this.mStrokeCheckedColor != null) {
               ShapeDrawable var8 = this.convertShapeDrawable(var4.getCheckDrawable());
               this.refreshShapeDrawable(var8, this.mSolidCheckedColor, this.mStrokeCheckedColor);
               var4.setCheckDrawable(var8);
            }

            if (this.mSolidDisabledColor != null || this.mStrokeDisabledColor != null) {
               ShapeDrawable var9 = this.convertShapeDrawable(var4.getDisabledDrawable());
               this.refreshShapeDrawable(var9, this.mSolidDisabledColor, this.mStrokeDisabledColor);
               var4.setDisabledDrawable(var9);
            }

            if (this.mSolidFocusedColor != null || this.mStrokeFocusedColor != null) {
               ShapeDrawable var10 = this.convertShapeDrawable(var4.getFocusedDrawable());
               this.refreshShapeDrawable(var10, this.mSolidFocusedColor, this.mStrokeFocusedColor);
               var4.setFocusedDrawable(var10);
            }

            if (this.mSolidSelectedColor != null || this.mStrokeSelectedColor != null) {
               ShapeDrawable var11 = this.convertShapeDrawable(var4.getSelectDrawable());
               this.refreshShapeDrawable(var11, this.mSolidSelectedColor, this.mStrokeSelectedColor);
               var4.setSelectDrawable(var11);
            }

            var4.setDefaultDrawable(var7);
            return var4;
         }
      }
   }

   public void clearSolidGradientColors() {
      this.mSolidGradientColors = null;
   }

   public void clearStrokeGradientColors() {
      this.mStrokeGradientColors = null;
   }

   public ShapeDrawable convertShapeDrawable(Drawable var1) {
      return var1 instanceof ShapeDrawable ? (ShapeDrawable)var1 : new ShapeDrawable();
   }

   public int getAngle() {
      return this.mAngle;
   }

   public float getBottomLeftRadius() {
      return this.mBottomLeftRadius;
   }

   public float getBottomRightRadius() {
      return this.mBottomRightRadius;
   }

   public float getCenterX() {
      return this.mCenterX;
   }

   public float getCenterY() {
      return this.mCenterY;
   }

   public int getDashGap() {
      return this.mDashGap;
   }

   public int getDashWidth() {
      return this.mDashWidth;
   }

   public int getGradientRadius() {
      return this.mGradientRadius;
   }

   public int getGradientType() {
      return this.mGradientType;
   }

   public int getInnerRadius() {
      return this.mInnerRadius;
   }

   public float getInnerRadiusRatio() {
      return this.mInnerRadiusRatio;
   }

   public int getShadowColor() {
      return this.mShadowColor;
   }

   public int getShadowOffsetX() {
      return this.mShadowOffsetX;
   }

   public int getShadowOffsetY() {
      return this.mShadowOffsetY;
   }

   public int getShadowSize() {
      return this.mShadowSize;
   }

   public int getShape() {
      return this.mShape;
   }

   public int getShapeHeight() {
      return this.mShapeHeight;
   }

   public int getShapeWidth() {
      return this.mShapeWidth;
   }

   public Integer getSolidCheckedColor() {
      return this.mSolidCheckedColor;
   }

   public int getSolidColor() {
      return this.mSolidColor;
   }

   public Integer getSolidDisabledColor() {
      return this.mSolidDisabledColor;
   }

   public Integer getSolidFocusedColor() {
      return this.mSolidFocusedColor;
   }

   public int[] getSolidGradientColors() {
      return this.mSolidGradientColors;
   }

   public Integer getSolidPressedColor() {
      return this.mSolidPressedColor;
   }

   public Integer getSolidSelectedColor() {
      return this.mSolidSelectedColor;
   }

   public Integer getStrokeCheckedColor() {
      return this.mStrokeCheckedColor;
   }

   public int getStrokeColor() {
      return this.mStrokeColor;
   }

   public Integer getStrokeDisabledColor() {
      return this.mStrokeDisabledColor;
   }

   public Integer getStrokeFocusedColor() {
      return this.mStrokeFocusedColor;
   }

   public int[] getStrokeGradientColors() {
      return this.mStrokeGradientColors;
   }

   public Integer getStrokePressedColor() {
      return this.mStrokePressedColor;
   }

   public Integer getStrokeSelectedColor() {
      return this.mStrokeSelectedColor;
   }

   public int getStrokeWidth() {
      return this.mStrokeWidth;
   }

   public int getThickness() {
      return this.mThickness;
   }

   public float getThicknessRatio() {
      return this.mThicknessRatio;
   }

   public float getTopLeftRadius() {
      return this.mTopLeftRadius;
   }

   public float getTopRightRadius() {
      return this.mTopRightRadius;
   }

   public void intoBackground() {
      Drawable var1 = this.buildBackgroundDrawable();
      if (this.isDashLineEnable() || this.isShadowEnable()) {
         this.mView.setLayerType(1, null);
      }

      this.mView.setBackground(var1);
   }

   public boolean isDashLineEnable() {
      boolean var1;
      if (this.mDashGap > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isShadowEnable() {
      boolean var1;
      if (this.mShadowSize > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSolidGradientColors() {
      int[] var2 = this.mSolidGradientColors;
      boolean var1;
      if (var2 != null && var2.length > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isStrokeGradientColors() {
      int[] var2 = this.mStrokeGradientColors;
      boolean var1;
      if (var2 != null && var2.length > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isUseLevel() {
      return this.mUseLevel;
   }

   public void refreshShapeDrawable(ShapeDrawable var1, Integer var2, Integer var3) {
      var1.setShape(this.mShape)
         .setSize(this.mShapeWidth, this.mShapeHeight)
         .setRadius(this.mTopLeftRadius, this.mTopRightRadius, this.mBottomLeftRadius, this.mBottomRightRadius)
         .setUseLevel(this.mUseLevel)
         .setStrokeWidth(this.mStrokeWidth)
         .setStrokeDash((float)this.mDashWidth, (float)this.mDashGap);
      var1.setGradientAngle(this.mAngle)
         .setGradientType(this.mGradientType)
         .setGradientRadius((float)this.mGradientRadius)
         .setGradientCenter(this.mCenterX, this.mCenterY);
      var1.setShadowSize(this.mShadowSize).setShadowColor(this.mShadowColor).setShadowOffsetX(this.mShadowOffsetX).setShadowOffsetY(this.mShadowOffsetY);
      var1.setInnerRadiusRatio(this.mInnerRadiusRatio).setInnerRadius(this.mInnerRadius).setThicknessRatio(this.mThicknessRatio).setThickness(this.mThickness);
      var1.setLineGravity(this.mLineGravity);
      if (var2 != null) {
         var1.setSolidColor(var2);
      } else if (this.isSolidGradientColors()) {
         var1.setSolidColor(this.mSolidGradientColors);
      } else {
         var1.setSolidColor(this.mSolidColor);
      }

      if (var3 != null) {
         var1.setStrokeColor(var3);
      } else if (this.isStrokeGradientColors()) {
         var1.setStrokeColor(this.mStrokeGradientColors);
      } else {
         var1.setStrokeColor(this.mStrokeColor);
      }
   }

   public ShapeDrawableBuilder setAngle(int var1) {
      this.mAngle = var1;
      return this;
   }

   public ShapeDrawableBuilder setBottomLeftRadius(float var1) {
      this.mBottomLeftRadius = var1;
      return this;
   }

   public ShapeDrawableBuilder setBottomRightRadius(float var1) {
      this.mBottomRightRadius = var1;
      return this;
   }

   public ShapeDrawableBuilder setCenterX(float var1) {
      this.mCenterX = var1;
      return this;
   }

   public ShapeDrawableBuilder setCenterY(float var1) {
      this.mCenterY = var1;
      return this;
   }

   public ShapeDrawableBuilder setDashGap(int var1) {
      this.mDashGap = var1;
      return this;
   }

   public ShapeDrawableBuilder setDashWidth(int var1) {
      this.mDashWidth = var1;
      return this;
   }

   public ShapeDrawableBuilder setGradientRadius(int var1) {
      this.mGradientRadius = var1;
      return this;
   }

   public ShapeDrawableBuilder setGradientType(int var1) {
      this.mGradientType = var1;
      return this;
   }

   public ShapeDrawableBuilder setInnerRadius(int var1) {
      this.mInnerRadius = var1;
      return this;
   }

   public ShapeDrawableBuilder setInnerRadiusRatio(float var1) {
      this.mInnerRadiusRatio = var1;
      return this;
   }

   public ShapeDrawableBuilder setRadius(float var1) {
      return this.setRadius(var1, var1, var1, var1);
   }

   public ShapeDrawableBuilder setRadius(float var1, float var2, float var3, float var4) {
      this.mTopLeftRadius = var1;
      this.mTopRightRadius = var2;
      this.mBottomLeftRadius = var3;
      this.mBottomRightRadius = var4;
      return this;
   }

   public ShapeDrawableBuilder setShadowColor(int var1) {
      this.mShadowColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setShadowOffsetX(int var1) {
      this.mShadowOffsetX = var1;
      return this;
   }

   public ShapeDrawableBuilder setShadowOffsetY(int var1) {
      this.mShadowOffsetY = var1;
      return this;
   }

   public ShapeDrawableBuilder setShadowSize(int var1) {
      this.mShadowSize = var1;
      return this;
   }

   public ShapeDrawableBuilder setShape(int var1) {
      this.mShape = var1;
      return this;
   }

   public ShapeDrawableBuilder setShapeHeight(int var1) {
      this.mShapeHeight = var1;
      return this;
   }

   public ShapeDrawableBuilder setShapeWidth(int var1) {
      this.mShapeWidth = var1;
      return this;
   }

   public ShapeDrawableBuilder setSolidCheckedColor(Integer var1) {
      this.mSolidCheckedColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setSolidColor(int var1) {
      this.mSolidColor = var1;
      this.clearSolidGradientColors();
      return this;
   }

   public ShapeDrawableBuilder setSolidDisabledColor(Integer var1) {
      this.mSolidDisabledColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setSolidFocusedColor(Integer var1) {
      this.mSolidFocusedColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setSolidGradientColors(int var1, int var2) {
      return this.setSolidGradientColors(new int[]{var1, var2});
   }

   public ShapeDrawableBuilder setSolidGradientColors(int var1, int var2, int var3) {
      return this.setSolidGradientColors(new int[]{var1, var2, var3});
   }

   public ShapeDrawableBuilder setSolidGradientColors(int[] var1) {
      this.mSolidGradientColors = var1;
      return this;
   }

   public ShapeDrawableBuilder setSolidPressedColor(Integer var1) {
      this.mSolidPressedColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setSolidSelectedColor(Integer var1) {
      this.mSolidSelectedColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setStrokeCheckedColor(Integer var1) {
      this.mStrokeCheckedColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setStrokeColor(int var1) {
      this.mStrokeColor = var1;
      this.clearStrokeGradientColors();
      return this;
   }

   public ShapeDrawableBuilder setStrokeDisabledColor(Integer var1) {
      this.mStrokeDisabledColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setStrokeFocusedColor(Integer var1) {
      this.mStrokeFocusedColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setStrokeGradientColors(int var1, int var2) {
      return this.setStrokeGradientColors(new int[]{var1, var2});
   }

   public ShapeDrawableBuilder setStrokeGradientColors(int var1, int var2, int var3) {
      return this.setStrokeGradientColors(new int[]{var1, var2, var3});
   }

   public ShapeDrawableBuilder setStrokeGradientColors(int[] var1) {
      this.mStrokeGradientColors = var1;
      return this;
   }

   public ShapeDrawableBuilder setStrokePressedColor(Integer var1) {
      this.mStrokePressedColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setStrokeSelectedColor(Integer var1) {
      this.mStrokeSelectedColor = var1;
      return this;
   }

   public ShapeDrawableBuilder setStrokeWidth(int var1) {
      this.mStrokeWidth = var1;
      return this;
   }

   public ShapeDrawableBuilder setThickness(int var1) {
      this.mThickness = var1;
      return this;
   }

   public ShapeDrawableBuilder setThicknessRatio(float var1) {
      this.mThicknessRatio = var1;
      return this;
   }

   public ShapeDrawableBuilder setTopLeftRadius(float var1) {
      this.mTopLeftRadius = var1;
      return this;
   }

   public ShapeDrawableBuilder setTopRightRadius(float var1) {
      this.mTopRightRadius = var1;
      return this;
   }

   public ShapeDrawableBuilder setUseLevel(boolean var1) {
      this.mUseLevel = var1;
      return this;
   }
}
