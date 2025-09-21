package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import android.widget.ImageView.ScaleType;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.R;

public class ImageFilterButton extends AppCompatImageButton {
   private Drawable mAltDrawable;
   private float mCrossfade;
   private Drawable mDrawable;
   private ImageFilterView.ImageMatrix mImageMatrix = new ImageFilterView.ImageMatrix();
   LayerDrawable mLayer;
   Drawable[] mLayers;
   private boolean mOverlay;
   private float mPanX;
   private float mPanY;
   private Path mPath;
   RectF mRect;
   private float mRotate;
   private float mRound;
   private float mRoundPercent;
   ViewOutlineProvider mViewOutlineProvider;
   private float mZoom;

   public ImageFilterButton(Context var1) {
      super(var1);
      this.mCrossfade = 0.0F;
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mLayers = new Drawable[2];
      this.mOverlay = true;
      this.mAltDrawable = null;
      this.mDrawable = null;
      this.mPanX = Float.NaN;
      this.mPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, null);
   }

   public ImageFilterButton(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mCrossfade = 0.0F;
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mLayers = new Drawable[2];
      this.mOverlay = true;
      this.mAltDrawable = null;
      this.mDrawable = null;
      this.mPanX = Float.NaN;
      this.mPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, var2);
   }

   public ImageFilterButton(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mCrossfade = 0.0F;
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mLayers = new Drawable[2];
      this.mOverlay = true;
      this.mAltDrawable = null;
      this.mDrawable = null;
      this.mPanX = Float.NaN;
      this.mPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      this.setPadding(0, 0, 0, 0);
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
            Drawable[] var13 = this.mLayers;
            Drawable var9 = this.getDrawable().mutate();
            this.mDrawable = var9;
            var13[0] = var9;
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
         float var6 = (float)this.getWidth();
         float var7 = (float)this.getHeight();
         float var5;
         if (var9 * var7 < var8 * var6) {
            var5 = var6 / var9;
         } else {
            var5 = var7 / var8;
         }

         var4 *= var5;
         var11.postScale(var4, var4);
         var5 = var9 * var4;
         var4 *= var8;
         var11.postTranslate((var1 * (var6 - var5) + var6 - var5) * 0.5F, (var2 * (var7 - var4) + var7 - var4) * 0.5F);
         var11.postRotate(var3, var6 / 2.0F, var7 / 2.0F);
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
      if (VERSION.SDK_INT < 21 && this.mRound != 0.0F && this.mPath != null) {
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
      Drawable var3 = AppCompatResources.getDrawable(this.getContext(), var1).mutate();
      this.mAltDrawable = var3;
      Drawable[] var2 = this.mLayers;
      var2[0] = this.mDrawable;
      var2[1] = var3;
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
         Drawable var2 = var1.mutate();
         this.mDrawable = var2;
         Drawable[] var3 = this.mLayers;
         var3[0] = var2;
         var3[1] = this.mAltDrawable;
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
                     final ImageFilterButton this$0;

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

            int var3 = this.getWidth();
            int var4 = this.getHeight();
            this.mRect.set(0.0F, 0.0F, (float)var3, (float)var4);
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
                  final ImageFilterButton this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void getOutline(View var1, Outline var2) {
                     int var3 = this.this$0.getWidth();
                     int var4 = this.this$0.getHeight();
                     var2.setRoundRect(0, 0, var3, var4, (float)Math.min(var3, var4) * this.this$0.mRoundPercent / 2.0F);
                  }
               };
               this.mViewOutlineProvider = var5;
               this.setOutlineProvider(var5);
            }

            this.setClipToOutline(true);
         }

         int var3 = this.getWidth();
         int var4 = this.getHeight();
         var1 = (float)Math.min(var3, var4) * this.mRoundPercent / 2.0F;
         this.mRect.set(0.0F, 0.0F, (float)var3, (float)var4);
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
}
