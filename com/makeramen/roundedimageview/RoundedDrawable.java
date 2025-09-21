package com.makeramen.roundedimageview;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Paint.Style;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.widget.ImageView.ScaleType;
import java.util.HashSet;

public class RoundedDrawable extends Drawable {
   public static final int DEFAULT_BORDER_COLOR = -16777216;
   public static final String TAG = "RoundedDrawable";
   private final Bitmap mBitmap;
   private final int mBitmapHeight;
   private final Paint mBitmapPaint;
   private final RectF mBitmapRect;
   private final int mBitmapWidth;
   private ColorStateList mBorderColor;
   private final Paint mBorderPaint;
   private final RectF mBorderRect;
   private float mBorderWidth;
   private final RectF mBounds = new RectF();
   private float mCornerRadius;
   private final boolean[] mCornersRounded;
   private final RectF mDrawableRect = new RectF();
   private boolean mOval;
   private boolean mRebuildShader;
   private ScaleType mScaleType;
   private final Matrix mShaderMatrix;
   private final RectF mSquareCornersRect;
   private TileMode mTileModeX;
   private TileMode mTileModeY;

   public RoundedDrawable(Bitmap var1) {
      RectF var4 = new RectF();
      this.mBitmapRect = var4;
      this.mBorderRect = new RectF();
      this.mShaderMatrix = new Matrix();
      this.mSquareCornersRect = new RectF();
      this.mTileModeX = TileMode.CLAMP;
      this.mTileModeY = TileMode.CLAMP;
      this.mRebuildShader = true;
      this.mCornerRadius = 0.0F;
      this.mCornersRounded = new boolean[]{true, true, true, true};
      this.mOval = false;
      this.mBorderWidth = 0.0F;
      this.mBorderColor = ColorStateList.valueOf(-16777216);
      this.mScaleType = ScaleType.FIT_CENTER;
      this.mBitmap = var1;
      int var3 = var1.getWidth();
      this.mBitmapWidth = var3;
      int var2 = var1.getHeight();
      this.mBitmapHeight = var2;
      var4.set(0.0F, 0.0F, (float)var3, (float)var2);
      Paint var5 = new Paint();
      this.mBitmapPaint = var5;
      var5.setStyle(Style.FILL);
      var5.setAntiAlias(true);
      Paint var6 = new Paint();
      this.mBorderPaint = var6;
      var6.setStyle(Style.STROKE);
      var6.setAntiAlias(true);
      var6.setColor(this.mBorderColor.getColorForState(this.getState(), -16777216));
      var6.setStrokeWidth(this.mBorderWidth);
   }

   private static boolean all(boolean[] var0) {
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         if (var0[var1]) {
            return false;
         }
      }

      return true;
   }

   private static boolean any(boolean[] var0) {
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         if (var0[var1]) {
            return true;
         }
      }

      return false;
   }

   public static Bitmap drawableToBitmap(Drawable var0) {
      if (var0 instanceof BitmapDrawable) {
         return ((BitmapDrawable)var0).getBitmap();
      } else {
         int var1 = Math.max(var0.getIntrinsicWidth(), 2);
         int var2 = Math.max(var0.getIntrinsicHeight(), 2);

         Bitmap var3;
         try {
            var3 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
            Canvas var4 = new Canvas(var3);
            var0.setBounds(0, 0, var4.getWidth(), var4.getHeight());
            var0.draw(var4);
         } catch (Exception var5) {
            var5.printStackTrace();
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
         }

         return var3;
      }
   }

   public static RoundedDrawable fromBitmap(Bitmap var0) {
      return var0 != null ? new RoundedDrawable(var0) : null;
   }

   public static Drawable fromDrawable(Drawable var0) {
      Object var3 = var0;
      if (var0 != null) {
         if (var0 instanceof RoundedDrawable) {
            return var0;
         }

         if (var0 instanceof LayerDrawable) {
            LayerDrawable var6 = (LayerDrawable)var0;
            int var2 = var6.getNumberOfLayers();

            for (int var1 = 0; var1 < var2; var1++) {
               var0 = var6.getDrawable(var1);
               var6.setDrawableByLayerId(var6.getId(var1), fromDrawable(var0));
            }

            return var6;
         }

         Bitmap var4 = drawableToBitmap(var0);
         var3 = var0;
         if (var4 != null) {
            var3 = new RoundedDrawable(var4);
         }
      }

      return (Drawable)var3;
   }

   private static boolean only(int var0, boolean[] var1) {
      int var3 = var1.length;
      int var2 = 0;

      while (true) {
         boolean var4 = true;
         if (var2 >= var3) {
            return true;
         }

         boolean var5 = var1[var2];
         if (var2 != var0) {
            var4 = false;
         }

         if (var5 != var4) {
            return false;
         }

         var2++;
      }
   }

   private void redrawBitmapForSquareCorners(Canvas var1) {
      if (!all(this.mCornersRounded)) {
         if (this.mCornerRadius != 0.0F) {
            float var3 = this.mDrawableRect.left;
            float var4 = this.mDrawableRect.top;
            float var2 = this.mDrawableRect.width() + var3;
            float var5 = this.mDrawableRect.height() + var4;
            float var6 = this.mCornerRadius;
            if (!this.mCornersRounded[0]) {
               this.mSquareCornersRect.set(var3, var4, var3 + var6, var4 + var6);
               var1.drawRect(this.mSquareCornersRect, this.mBitmapPaint);
            }

            if (!this.mCornersRounded[1]) {
               this.mSquareCornersRect.set(var2 - var6, var4, var2, var6);
               var1.drawRect(this.mSquareCornersRect, this.mBitmapPaint);
            }

            if (!this.mCornersRounded[2]) {
               this.mSquareCornersRect.set(var2 - var6, var5 - var6, var2, var5);
               var1.drawRect(this.mSquareCornersRect, this.mBitmapPaint);
            }

            if (!this.mCornersRounded[3]) {
               this.mSquareCornersRect.set(var3, var5 - var6, var6 + var3, var5);
               var1.drawRect(this.mSquareCornersRect, this.mBitmapPaint);
            }
         }
      }
   }

   private void redrawBorderForSquareCorners(Canvas var1) {
      if (!all(this.mCornersRounded)) {
         if (this.mCornerRadius != 0.0F) {
            float var3 = this.mDrawableRect.left;
            float var6 = this.mDrawableRect.top;
            float var4 = var3 + this.mDrawableRect.width();
            float var2 = var6 + this.mDrawableRect.height();
            float var5 = this.mCornerRadius;
            float var7 = this.mBorderWidth / 2.0F;
            if (!this.mCornersRounded[0]) {
               var1.drawLine(var3 - var7, var6, var3 + var5, var6, this.mBorderPaint);
               var1.drawLine(var3, var6 - var7, var3, var6 + var5, this.mBorderPaint);
            }

            if (!this.mCornersRounded[1]) {
               var1.drawLine(var4 - var5 - var7, var6, var4, var6, this.mBorderPaint);
               var1.drawLine(var4, var6 - var7, var4, var6 + var5, this.mBorderPaint);
            }

            if (!this.mCornersRounded[2]) {
               var1.drawLine(var4 - var5 - var7, var2, var4 + var7, var2, this.mBorderPaint);
               var1.drawLine(var4, var2 - var5, var4, var2, this.mBorderPaint);
            }

            if (!this.mCornersRounded[3]) {
               var1.drawLine(var3 - var7, var2, var3 + var5, var2, this.mBorderPaint);
               var1.drawLine(var3, var2 - var5, var3, var2, this.mBorderPaint);
            }
         }
      }
   }

   private void updateShaderMatrix() {
      int var6 = <unrepresentable>.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
      if (var6 != 1) {
         if (var6 != 2) {
            if (var6 != 3) {
               if (var6 != 5) {
                  if (var6 != 6) {
                     if (var6 != 7) {
                        this.mBorderRect.set(this.mBitmapRect);
                        this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBounds, ScaleToFit.CENTER);
                        this.mShaderMatrix.mapRect(this.mBorderRect);
                        RectF var7 = this.mBorderRect;
                        float var1 = this.mBorderWidth;
                        var7.inset(var1 / 2.0F, var1 / 2.0F);
                        this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
                     } else {
                        this.mBorderRect.set(this.mBounds);
                        RectF var22 = this.mBorderRect;
                        float var8 = this.mBorderWidth;
                        var22.inset(var8 / 2.0F, var8 / 2.0F);
                        this.mShaderMatrix.reset();
                        this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
                     }
                  } else {
                     this.mBorderRect.set(this.mBitmapRect);
                     this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBounds, ScaleToFit.START);
                     this.mShaderMatrix.mapRect(this.mBorderRect);
                     RectF var23 = this.mBorderRect;
                     float var9 = this.mBorderWidth;
                     var23.inset(var9 / 2.0F, var9 / 2.0F);
                     this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
                  }
               } else {
                  this.mBorderRect.set(this.mBitmapRect);
                  this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBounds, ScaleToFit.END);
                  this.mShaderMatrix.mapRect(this.mBorderRect);
                  RectF var24 = this.mBorderRect;
                  float var10 = this.mBorderWidth;
                  var24.inset(var10 / 2.0F, var10 / 2.0F);
                  this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
               }
            } else {
               this.mShaderMatrix.reset();
               float var11;
               if ((float)this.mBitmapWidth <= this.mBounds.width() && (float)this.mBitmapHeight <= this.mBounds.height()) {
                  var11 = 1.0F;
               } else {
                  var11 = Math.min(this.mBounds.width() / (float)this.mBitmapWidth, this.mBounds.height() / (float)this.mBitmapHeight);
               }

               float var3 = (float)((int)((this.mBounds.width() - (float)this.mBitmapWidth * var11) * 0.5F + 0.5F));
               float var2 = (float)((int)((this.mBounds.height() - (float)this.mBitmapHeight * var11) * 0.5F + 0.5F));
               this.mShaderMatrix.setScale(var11, var11);
               this.mShaderMatrix.postTranslate(var3, var2);
               this.mBorderRect.set(this.mBitmapRect);
               this.mShaderMatrix.mapRect(this.mBorderRect);
               RectF var25 = this.mBorderRect;
               var11 = this.mBorderWidth;
               var25.inset(var11 / 2.0F, var11 / 2.0F);
               this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
            }
         } else {
            this.mBorderRect.set(this.mBounds);
            RectF var26 = this.mBorderRect;
            float var13 = this.mBorderWidth;
            var26.inset(var13 / 2.0F, var13 / 2.0F);
            this.mShaderMatrix.reset();
            float var4 = (float)this.mBitmapWidth;
            float var5 = this.mBorderRect.height();
            float var19 = this.mBorderRect.width();
            var13 = (float)this.mBitmapHeight;
            float var17 = 0.0F;
            if (var4 * var5 > var19 * var13) {
               var19 = this.mBorderRect.height() / (float)this.mBitmapHeight;
               var17 = (this.mBorderRect.width() - (float)this.mBitmapWidth * var19) * 0.5F;
               var13 = 0.0F;
            } else {
               var19 = this.mBorderRect.width() / (float)this.mBitmapWidth;
               var13 = (this.mBorderRect.height() - (float)this.mBitmapHeight * var19) * 0.5F;
            }

            this.mShaderMatrix.setScale(var19, var19);
            Matrix var27 = this.mShaderMatrix;
            var17 = (float)((int)(var17 + 0.5F));
            var19 = this.mBorderWidth;
            var27.postTranslate(var17 + var19 / 2.0F, (float)((int)(var13 + 0.5F)) + var19 / 2.0F);
         }
      } else {
         this.mBorderRect.set(this.mBounds);
         RectF var28 = this.mBorderRect;
         float var16 = this.mBorderWidth;
         var28.inset(var16 / 2.0F, var16 / 2.0F);
         this.mShaderMatrix.reset();
         this.mShaderMatrix
            .setTranslate(
               (float)((int)((this.mBorderRect.width() - (float)this.mBitmapWidth) * 0.5F + 0.5F)),
               (float)((int)((this.mBorderRect.height() - (float)this.mBitmapHeight) * 0.5F + 0.5F))
            );
      }

      this.mDrawableRect.set(this.mBorderRect);
   }

   public void draw(Canvas var1) {
      if (this.mRebuildShader) {
         BitmapShader var3 = new BitmapShader(this.mBitmap, this.mTileModeX, this.mTileModeY);
         if (this.mTileModeX == TileMode.CLAMP && this.mTileModeY == TileMode.CLAMP) {
            var3.setLocalMatrix(this.mShaderMatrix);
         }

         this.mBitmapPaint.setShader(var3);
         this.mRebuildShader = false;
      }

      if (this.mOval) {
         if (this.mBorderWidth > 0.0F) {
            var1.drawOval(this.mDrawableRect, this.mBitmapPaint);
            var1.drawOval(this.mBorderRect, this.mBorderPaint);
         } else {
            var1.drawOval(this.mDrawableRect, this.mBitmapPaint);
         }
      } else if (any(this.mCornersRounded)) {
         float var2 = this.mCornerRadius;
         if (this.mBorderWidth > 0.0F) {
            var1.drawRoundRect(this.mDrawableRect, var2, var2, this.mBitmapPaint);
            var1.drawRoundRect(this.mBorderRect, var2, var2, this.mBorderPaint);
            this.redrawBitmapForSquareCorners(var1);
            this.redrawBorderForSquareCorners(var1);
         } else {
            var1.drawRoundRect(this.mDrawableRect, var2, var2, this.mBitmapPaint);
            this.redrawBitmapForSquareCorners(var1);
         }
      } else {
         var1.drawRect(this.mDrawableRect, this.mBitmapPaint);
         if (this.mBorderWidth > 0.0F) {
            var1.drawRect(this.mBorderRect, this.mBorderPaint);
         }
      }
   }

   public int getAlpha() {
      return this.mBitmapPaint.getAlpha();
   }

   public int getBorderColor() {
      return this.mBorderColor.getDefaultColor();
   }

   public ColorStateList getBorderColors() {
      return this.mBorderColor;
   }

   public float getBorderWidth() {
      return this.mBorderWidth;
   }

   public ColorFilter getColorFilter() {
      return this.mBitmapPaint.getColorFilter();
   }

   public float getCornerRadius() {
      return this.mCornerRadius;
   }

   public float getCornerRadius(int var1) {
      float var2;
      if (this.mCornersRounded[var1]) {
         var2 = this.mCornerRadius;
      } else {
         var2 = 0.0F;
      }

      return var2;
   }

   public int getIntrinsicHeight() {
      return this.mBitmapHeight;
   }

   public int getIntrinsicWidth() {
      return this.mBitmapWidth;
   }

   public int getOpacity() {
      return -3;
   }

   public ScaleType getScaleType() {
      return this.mScaleType;
   }

   public Bitmap getSourceBitmap() {
      return this.mBitmap;
   }

   public TileMode getTileModeX() {
      return this.mTileModeX;
   }

   public TileMode getTileModeY() {
      return this.mTileModeY;
   }

   public boolean isOval() {
      return this.mOval;
   }

   public boolean isStateful() {
      return this.mBorderColor.isStateful();
   }

   protected void onBoundsChange(Rect var1) {
      super.onBoundsChange(var1);
      this.mBounds.set(var1);
      this.updateShaderMatrix();
   }

   protected boolean onStateChange(int[] var1) {
      int var2 = this.mBorderColor.getColorForState(var1, 0);
      if (this.mBorderPaint.getColor() != var2) {
         this.mBorderPaint.setColor(var2);
         return true;
      } else {
         return super.onStateChange(var1);
      }
   }

   public void setAlpha(int var1) {
      this.mBitmapPaint.setAlpha(var1);
      this.invalidateSelf();
   }

   public RoundedDrawable setBorderColor(int var1) {
      return this.setBorderColor(ColorStateList.valueOf(var1));
   }

   public RoundedDrawable setBorderColor(ColorStateList var1) {
      if (var1 == null) {
         var1 = ColorStateList.valueOf(0);
      }

      this.mBorderColor = var1;
      this.mBorderPaint.setColor(var1.getColorForState(this.getState(), -16777216));
      return this;
   }

   public RoundedDrawable setBorderWidth(float var1) {
      this.mBorderWidth = var1;
      this.mBorderPaint.setStrokeWidth(var1);
      return this;
   }

   public void setColorFilter(ColorFilter var1) {
      this.mBitmapPaint.setColorFilter(var1);
      this.invalidateSelf();
   }

   public RoundedDrawable setCornerRadius(float var1) {
      this.setCornerRadius(var1, var1, var1, var1);
      return this;
   }

   public RoundedDrawable setCornerRadius(float var1, float var2, float var3, float var4) {
      HashSet var9 = new HashSet(4);
      var9.add(var1);
      var9.add(var2);
      var9.add(var3);
      var9.add(var4);
      var9.remove(0.0F);
      int var6 = var9.size();
      boolean var8 = true;
      if (var6 > 1) {
         throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
      } else {
         if (!var9.isEmpty()) {
            float var5 = (Float)var9.iterator().next();
            if (Float.isInfinite(var5) || Float.isNaN(var5) || var5 < 0.0F) {
               StringBuilder var13 = new StringBuilder();
               var13.append("Invalid radius value: ");
               var13.append(var5);
               throw new IllegalArgumentException(var13.toString());
            }

            this.mCornerRadius = var5;
         } else {
            this.mCornerRadius = 0.0F;
         }

         boolean[] var14 = this.mCornersRounded;
         boolean var7;
         if (var1 > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         var14[0] = var7;
         if (var2 > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         var14[1] = var7;
         if (var3 > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         var14[2] = var7;
         if (var4 > 0.0F) {
            var7 = var8;
         } else {
            var7 = false;
         }

         var14[3] = var7;
         return this;
      }
   }

   public RoundedDrawable setCornerRadius(int var1, float var2) {
      float var5;
      int var4 = (var5 = var2 - 0.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      if (var4) {
         float var3 = this.mCornerRadius;
         if (var3 != 0.0F && var3 != var2) {
            throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
         }
      }

      if (!var4) {
         if (only(var1, this.mCornersRounded)) {
            this.mCornerRadius = 0.0F;
         }

         this.mCornersRounded[var1] = false;
      } else {
         if (this.mCornerRadius == 0.0F) {
            this.mCornerRadius = var2;
         }

         this.mCornersRounded[var1] = true;
      }

      return this;
   }

   public void setDither(boolean var1) {
      this.mBitmapPaint.setDither(var1);
      this.invalidateSelf();
   }

   public void setFilterBitmap(boolean var1) {
      this.mBitmapPaint.setFilterBitmap(var1);
      this.invalidateSelf();
   }

   public RoundedDrawable setOval(boolean var1) {
      this.mOval = var1;
      return this;
   }

   public RoundedDrawable setScaleType(ScaleType var1) {
      ScaleType var2 = var1;
      if (var1 == null) {
         var2 = ScaleType.FIT_CENTER;
      }

      if (this.mScaleType != var2) {
         this.mScaleType = var2;
         this.updateShaderMatrix();
      }

      return this;
   }

   public RoundedDrawable setTileModeX(TileMode var1) {
      if (this.mTileModeX != var1) {
         this.mTileModeX = var1;
         this.mRebuildShader = true;
         this.invalidateSelf();
      }

      return this;
   }

   public RoundedDrawable setTileModeY(TileMode var1) {
      if (this.mTileModeY != var1) {
         this.mTileModeY = var1;
         this.mRebuildShader = true;
         this.invalidateSelf();
      }

      return this;
   }

   public Bitmap toBitmap() {
      return drawableToBitmap(this);
   }
}
