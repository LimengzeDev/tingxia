package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Path.Direction;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.R;

public class ImageFilterView extends AppCompatImageView {
   private Drawable mAltDrawable;
   private float mCrossfade;
   private Drawable mDrawable;
   private ImageFilterView.ImageMatrix mImageMatrix = new ImageFilterView.ImageMatrix();
   LayerDrawable mLayer;
   Drawable[] mLayers;
   private boolean mOverlay = true;
   float mPanX;
   float mPanY;
   private Path mPath;
   RectF mRect;
   float mRotate;
   private float mRound;
   private float mRoundPercent;
   ViewOutlineProvider mViewOutlineProvider;
   float mZoom;

   public ImageFilterView(Context var1) {
      super(var1);
      this.mAltDrawable = null;
      this.mDrawable = null;
      this.mCrossfade = 0.0F;
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mLayers = new Drawable[2];
      this.mPanX = Float.NaN;
      this.mPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, null);
   }

   public ImageFilterView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mAltDrawable = null;
      this.mDrawable = null;
      this.mCrossfade = 0.0F;
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mLayers = new Drawable[2];
      this.mPanX = Float.NaN;
      this.mPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, var2);
   }

   public ImageFilterView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mAltDrawable = null;
      this.mDrawable = null;
      this.mCrossfade = 0.0F;
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mLayers = new Drawable[2];
      this.mPanX = Float.NaN;
      this.mPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      if (var2 != null) {
         TypedArray var6 = this.getContext().obtainStyledAttributes(var2, R.styleable.ImageFilterView);
         int var4 = var6.getIndexCount();
         this.mAltDrawable = var6.getDrawable(R.styleable.ImageFilterView_altSrc);

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            if (var5 == R.styleable.ImageFilterView_crossfade) {
               this.mCrossfade = var6.getFloat(var5, 0.0F);
            } else if (var5 == R.styleable.ImageFilterView_warmth) {
               this.setWarmth(var6.getFloat(var5, 0.0F));
            } else if (var5 == R.styleable.ImageFilterView_saturation) {
               this.setSaturation(var6.getFloat(var5, 0.0F));
            } else if (var5 == R.styleable.ImageFilterView_contrast) {
               this.setContrast(var6.getFloat(var5, 0.0F));
            } else if (var5 == R.styleable.ImageFilterView_brightness) {
               this.setBrightness(var6.getFloat(var5, 0.0F));
            } else if (var5 == R.styleable.ImageFilterView_round) {
               if (VERSION.SDK_INT >= 21) {
                  this.setRound(var6.getDimension(var5, 0.0F));
               }
            } else if (var5 == R.styleable.ImageFilterView_roundPercent) {
               if (VERSION.SDK_INT >= 21) {
                  this.setRoundPercent(var6.getFloat(var5, 0.0F));
               }
            } else if (var5 == R.styleable.ImageFilterView_overlay) {
               this.setOverlay(var6.getBoolean(var5, this.mOverlay));
            } else if (var5 == R.styleable.ImageFilterView_imagePanX) {
               this.setImagePanX(var6.getFloat(var5, this.mPanX));
            } else if (var5 == R.styleable.ImageFilterView_imagePanY) {
               this.setImagePanY(var6.getFloat(var5, this.mPanY));
            } else if (var5 == R.styleable.ImageFilterView_imageRotate) {
               this.setImageRotate(var6.getFloat(var5, this.mRotate));
            } else if (var5 == R.styleable.ImageFilterView_imageZoom) {
               this.setImageZoom(var6.getFloat(var5, this.mZoom));
            }
         }

         var6.recycle();
         Drawable var7 = this.getDrawable();
         this.mDrawable = var7;
         if (this.mAltDrawable != null && var7 != null) {
            Drawable[] var9 = this.mLayers;
            Drawable var13 = this.getDrawable().mutate();
            this.mDrawable = var13;
            var9[0] = var13;
            this.mLayers[1] = this.mAltDrawable.mutate();
            LayerDrawable var10 = new LayerDrawable(this.mLayers);
            this.mLayer = var10;
            var10.getDrawable(1).setAlpha((int)(this.mCrossfade * 255.0F));
            if (!this.mOverlay) {
               this.mLayer.getDrawable(0).setAlpha((int)((1.0F - this.mCrossfade) * 255.0F));
            }

            super.setImageDrawable(this.mLayer);
         } else {
            Drawable var11 = this.getDrawable();
            this.mDrawable = var11;
            if (var11 != null) {
               Drawable[] var8 = this.mLayers;
               Drawable var12 = var11.mutate();
               this.mDrawable = var12;
               var8[0] = var12;
            }
         }
      }
   }

   private void setMatrix() {
      if (!Float.isNaN(this.mPanX) || !Float.isNaN(this.mPanY) || !Float.isNaN(this.mZoom) || !Float.isNaN(this.mRotate)) {
         boolean var10 = Float.isNaN(this.mPanX);
         float var3 = 0.0F;
         float var1;
         if (var10) {
            var1 = 0.0F;
         } else {
            var1 = this.mPanX;
         }

         float var2;
         if (Float.isNaN(this.mPanY)) {
            var2 = 0.0F;
         } else {
            var2 = this.mPanY;
         }

         float var4;
         if (Float.isNaN(this.mZoom)) {
            var4 = 1.0F;
         } else {
            var4 = this.mZoom;
         }

         if (!Float.isNaN(this.mRotate)) {
            var3 = this.mRotate;
         }

         Matrix var11 = new Matrix();
         var11.reset();
         float var9 = (float)this.getDrawable().getIntrinsicWidth();
         float var8 = (float)this.getDrawable().getIntrinsicHeight();
         float var7 = (float)this.getWidth();
         float var6 = (float)this.getHeight();
         float var5;
         if (var9 * var6 < var8 * var7) {
            var5 = var7 / var9;
         } else {
            var5 = var6 / var8;
         }

         var5 = var4 * var5;
         var11.postScale(var5, var5);
         var4 = var9 * var5;
         var5 *= var8;
         var11.postTranslate((var1 * (var7 - var4) + var7 - var4) * 0.5F, (var2 * (var6 - var5) + var6 - var5) * 0.5F);
         var11.postRotate(var3, var7 / 2.0F, var6 / 2.0F);
         this.setImageMatrix(var11);
         this.setScaleType(ScaleType.MATRIX);
      }
   }

   private void setOverlay(boolean var1) {
      this.mOverlay = var1;
   }

   private void updateViewMatrix() {
      if (Float.isNaN(this.mPanX) && Float.isNaN(this.mPanY) && Float.isNaN(this.mZoom) && Float.isNaN(this.mRotate)) {
         this.setScaleType(ScaleType.FIT_CENTER);
      } else {
         this.setMatrix();
      }
   }

   public void draw(Canvas var1) {
      boolean var2;
      if (VERSION.SDK_INT < 21 && this.mRoundPercent != 0.0F && this.mPath != null) {
         var2 = true;
         var1.save();
         var1.clipPath(this.mPath);
      } else {
         var2 = false;
      }

      super.draw(var1);
      if (var2) {
         var1.restore();
      }
   }

   public float getBrightness() {
      return this.mImageMatrix.mBrightness;
   }

   public float getContrast() {
      return this.mImageMatrix.mContrast;
   }

   public float getCrossfade() {
      return this.mCrossfade;
   }

   public float getImagePanX() {
      return this.mPanX;
   }

   public float getImagePanY() {
      return this.mPanY;
   }

   public float getImageRotate() {
      return this.mRotate;
   }

   public float getImageZoom() {
      return this.mZoom;
   }

   public float getRound() {
      return this.mRound;
   }

   public float getRoundPercent() {
      return this.mRoundPercent;
   }

   public float getSaturation() {
      return this.mImageMatrix.mSaturation;
   }

   public float getWarmth() {
      return this.mImageMatrix.mWarmth;
   }

   public void layout(int var1, int var2, int var3, int var4) {
      super.layout(var1, var2, var3, var4);
      this.setMatrix();
   }

   public void setAltImageResource(int var1) {
      Drawable var2 = AppCompatResources.getDrawable(this.getContext(), var1).mutate();
      this.mAltDrawable = var2;
      Drawable[] var3 = this.mLayers;
      var3[0] = this.mDrawable;
      var3[1] = var2;
      LayerDrawable var4 = new LayerDrawable(this.mLayers);
      this.mLayer = var4;
      super.setImageDrawable(var4);
      this.setCrossfade(this.mCrossfade);
   }

   public void setBrightness(float var1) {
      this.mImageMatrix.mBrightness = var1;
      this.mImageMatrix.updateMatrix(this);
   }

   public void setContrast(float var1) {
      this.mImageMatrix.mContrast = var1;
      this.mImageMatrix.updateMatrix(this);
   }

   public void setCrossfade(float var1) {
      this.mCrossfade = var1;
      if (this.mLayers != null) {
         if (!this.mOverlay) {
            this.mLayer.getDrawable(0).setAlpha((int)((1.0F - this.mCrossfade) * 255.0F));
         }

         this.mLayer.getDrawable(1).setAlpha((int)(this.mCrossfade * 255.0F));
         super.setImageDrawable(this.mLayer);
      }
   }

   @Override
   public void setImageDrawable(Drawable var1) {
      if (this.mAltDrawable != null && var1 != null) {
         var1 = var1.mutate();
         this.mDrawable = var1;
         Drawable[] var2 = this.mLayers;
         var2[0] = var1;
         var2[1] = this.mAltDrawable;
         LayerDrawable var4 = new LayerDrawable(this.mLayers);
         this.mLayer = var4;
         super.setImageDrawable(var4);
         this.setCrossfade(this.mCrossfade);
      } else {
         super.setImageDrawable(var1);
      }
   }

   public void setImagePanX(float var1) {
      this.mPanX = var1;
      this.updateViewMatrix();
   }

   public void setImagePanY(float var1) {
      this.mPanY = var1;
      this.updateViewMatrix();
   }

   @Override
   public void setImageResource(int var1) {
      if (this.mAltDrawable != null) {
         Drawable var2 = AppCompatResources.getDrawable(this.getContext(), var1).mutate();
         this.mDrawable = var2;
         Drawable[] var3 = this.mLayers;
         var3[0] = var2;
         var3[1] = this.mAltDrawable;
         LayerDrawable var4 = new LayerDrawable(this.mLayers);
         this.mLayer = var4;
         super.setImageDrawable(var4);
         this.setCrossfade(this.mCrossfade);
      } else {
         super.setImageResource(var1);
      }
   }

   public void setImageRotate(float var1) {
      this.mRotate = var1;
      this.updateViewMatrix();
   }

   public void setImageZoom(float var1) {
      this.mZoom = var1;
      this.updateViewMatrix();
   }

   public void setRound(float var1) {
      if (Float.isNaN(var1)) {
         this.mRound = var1;
         var1 = this.mRoundPercent;
         this.mRoundPercent = -1.0F;
         this.setRoundPercent(var1);
      } else {
         boolean var2;
         if (this.mRound != var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.mRound = var1;
         if (var1 != 0.0F) {
            if (this.mPath == null) {
               this.mPath = new Path();
            }

            if (this.mRect == null) {
               this.mRect = new RectF();
            }

            if (VERSION.SDK_INT >= 21) {
               if (this.mViewOutlineProvider == null) {
                  ViewOutlineProvider var5 = new ViewOutlineProvider(this) {
                     final ImageFilterView this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void getOutline(View var1, Outline var2) {
                        var2.setRoundRect(0, 0, this.this$0.getWidth(), this.this$0.getHeight(), this.this$0.mRound);
                     }
                  };
                  this.mViewOutlineProvider = var5;
                  this.setOutlineProvider(var5);
               }

               this.setClipToOutline(true);
            }

            int var4 = this.getWidth();
            int var3 = this.getHeight();
            this.mRect.set(0.0F, 0.0F, (float)var4, (float)var3);
            this.mPath.reset();
            Path var9 = this.mPath;
            RectF var6 = this.mRect;
            var1 = this.mRound;
            var9.addRoundRect(var6, var1, var1, Direction.CW);
         } else if (VERSION.SDK_INT >= 21) {
            this.setClipToOutline(false);
         }

         if (var2 && VERSION.SDK_INT >= 21) {
            this.invalidateOutline();
         }
      }
   }

   public void setRoundPercent(float var1) {
      boolean var2;
      if (this.mRoundPercent != var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mRoundPercent = var1;
      if (var1 != 0.0F) {
         if (this.mPath == null) {
            this.mPath = new Path();
         }

         if (this.mRect == null) {
            this.mRect = new RectF();
         }

         if (VERSION.SDK_INT >= 21) {
            if (this.mViewOutlineProvider == null) {
               ViewOutlineProvider var5 = new ViewOutlineProvider(this) {
                  final ImageFilterView this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void getOutline(View var1, Outline var2) {
                     int var4 = this.this$0.getWidth();
                     int var3 = this.this$0.getHeight();
                     var2.setRoundRect(0, 0, var4, var3, (float)Math.min(var4, var3) * this.this$0.mRoundPercent / 2.0F);
                  }
               };
               this.mViewOutlineProvider = var5;
               this.setOutlineProvider(var5);
            }

            this.setClipToOutline(true);
         }

         int var4 = this.getWidth();
         int var3 = this.getHeight();
         var1 = (float)Math.min(var4, var3) * this.mRoundPercent / 2.0F;
         this.mRect.set(0.0F, 0.0F, (float)var4, (float)var3);
         this.mPath.reset();
         this.mPath.addRoundRect(this.mRect, var1, var1, Direction.CW);
      } else if (VERSION.SDK_INT >= 21) {
         this.setClipToOutline(false);
      }

      if (var2 && VERSION.SDK_INT >= 21) {
         this.invalidateOutline();
      }
   }

   public void setSaturation(float var1) {
      this.mImageMatrix.mSaturation = var1;
      this.mImageMatrix.updateMatrix(this);
   }

   public void setWarmth(float var1) {
      this.mImageMatrix.mWarmth = var1;
      this.mImageMatrix.updateMatrix(this);
   }

   static class ImageMatrix {
      float[] m = new float[20];
      float mBrightness;
      ColorMatrix mColorMatrix = new ColorMatrix();
      float mContrast;
      float mSaturation;
      ColorMatrix mTmpColorMatrix = new ColorMatrix();
      float mWarmth;

      ImageMatrix() {
         this.mBrightness = 1.0F;
         this.mSaturation = 1.0F;
         this.mContrast = 1.0F;
         this.mWarmth = 1.0F;
      }

      private void brightness(float var1) {
         float[] var2 = this.m;
         var2[0] = var1;
         var2[1] = 0.0F;
         var2[2] = 0.0F;
         var2[3] = 0.0F;
         var2[4] = 0.0F;
         var2[5] = 0.0F;
         var2[6] = var1;
         var2[7] = 0.0F;
         var2[8] = 0.0F;
         var2[9] = 0.0F;
         var2[10] = 0.0F;
         var2[11] = 0.0F;
         var2[12] = var1;
         var2[13] = 0.0F;
         var2[14] = 0.0F;
         var2[15] = 0.0F;
         var2[16] = 0.0F;
         var2[17] = 0.0F;
         var2[18] = 1.0F;
         var2[19] = 0.0F;
      }

      private void saturation(float var1) {
         float var4 = 1.0F - var1;
         float var3 = 0.2999F * var4;
         float var2 = 0.587F * var4;
         var4 *= 0.114F;
         float[] var5 = this.m;
         var5[0] = var3 + var1;
         var5[1] = var2;
         var5[2] = var4;
         var5[3] = 0.0F;
         var5[4] = 0.0F;
         var5[5] = var3;
         var5[6] = var2 + var1;
         var5[7] = var4;
         var5[8] = 0.0F;
         var5[9] = 0.0F;
         var5[10] = var3;
         var5[11] = var2;
         var5[12] = var4 + var1;
         var5[13] = 0.0F;
         var5[14] = 0.0F;
         var5[15] = 0.0F;
         var5[16] = 0.0F;
         var5[17] = 0.0F;
         var5[18] = 1.0F;
         var5[19] = 0.0F;
      }

      private void warmth(float var1) {
         float var4 = var1;
         if (var1 <= 0.0F) {
            var4 = 0.01F;
         }

         var1 = 5000.0F / var4 / 100.0F;
         float var5;
         if (var1 > 66.0F) {
            double var2 = (double)(var1 - 60.0F);
            var5 = (float)Math.pow(var2, -0.13320476F) * 329.69873F;
            var4 = (float)Math.pow(var2, 0.075514846F) * 288.12216F;
         } else {
            var4 = (float)Math.log((double)var1) * 99.4708F - 161.11957F;
            var5 = 255.0F;
         }

         if (var1 < 66.0F) {
            if (var1 > 19.0F) {
               var1 = (float)Math.log((double)(var1 - 10.0F)) * 138.51773F - 305.0448F;
            } else {
               var1 = 0.0F;
            }
         } else {
            var1 = 255.0F;
         }

         var5 = Math.min(255.0F, Math.max(var5, 0.0F));
         var4 = Math.min(255.0F, Math.max(var4, 0.0F));
         var1 = Math.min(255.0F, Math.max(var1, 0.0F));
         float var8 = (float)Math.log((double)50.0F);
         float var7 = (float)Math.log((double)40.0F);
         float var6 = Math.min(255.0F, Math.max(255.0F, 0.0F));
         var8 = Math.min(255.0F, Math.max(var8 * 99.4708F - 161.11957F, 0.0F));
         var7 = Math.min(255.0F, Math.max(var7 * 138.51773F - 305.0448F, 0.0F));
         var5 /= var6;
         var4 /= var8;
         var1 /= var7;
         float[] var9 = this.m;
         var9[0] = var5;
         var9[1] = 0.0F;
         var9[2] = 0.0F;
         var9[3] = 0.0F;
         var9[4] = 0.0F;
         var9[5] = 0.0F;
         var9[6] = var4;
         var9[7] = 0.0F;
         var9[8] = 0.0F;
         var9[9] = 0.0F;
         var9[10] = 0.0F;
         var9[11] = 0.0F;
         var9[12] = var1;
         var9[13] = 0.0F;
         var9[14] = 0.0F;
         var9[15] = 0.0F;
         var9[16] = 0.0F;
         var9[17] = 0.0F;
         var9[18] = 1.0F;
         var9[19] = 0.0F;
      }

      void updateMatrix(ImageView var1) {
         this.mColorMatrix.reset();
         float var2 = this.mSaturation;
         boolean var4 = true;
         boolean var3;
         if (var2 != 1.0F) {
            this.saturation(var2);
            this.mColorMatrix.set(this.m);
            var3 = true;
         } else {
            var3 = false;
         }

         var2 = this.mContrast;
         if (var2 != 1.0F) {
            this.mTmpColorMatrix.setScale(var2, var2, var2, 1.0F);
            this.mColorMatrix.postConcat(this.mTmpColorMatrix);
            var3 = true;
         }

         var2 = this.mWarmth;
         if (var2 != 1.0F) {
            this.warmth(var2);
            this.mTmpColorMatrix.set(this.m);
            this.mColorMatrix.postConcat(this.mTmpColorMatrix);
            var3 = true;
         }

         var2 = this.mBrightness;
         if (var2 != 1.0F) {
            this.brightness(var2);
            this.mTmpColorMatrix.set(this.m);
            this.mColorMatrix.postConcat(this.mTmpColorMatrix);
            var3 = var4;
         }

         if (var3) {
            var1.setColorFilter(new ColorMatrixColorFilter(this.mColorMatrix));
         } else {
            var1.clearColorFilter();
         }
      }
   }
}
