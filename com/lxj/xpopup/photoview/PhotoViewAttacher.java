package com.lxj.xpopup.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.View.OnClickListener;
import android.view.View.OnLayoutChangeListener;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.ImageView.ScaleType;

public class PhotoViewAttacher implements OnTouchListener, OnLayoutChangeListener {
   private static float DEFAULT_MAX_SCALE;
   private static float DEFAULT_MID_SCALE;
   private static float DEFAULT_MIN_SCALE;
   private static int DEFAULT_ZOOM_DURATION;
   private static final int HORIZONTAL_EDGE_BOTH = 2;
   private static final int HORIZONTAL_EDGE_LEFT = 0;
   private static final int HORIZONTAL_EDGE_NONE = -1;
   private static final int HORIZONTAL_EDGE_RIGHT = 1;
   private static int SINGLE_TOUCH;
   private static final int VERTICAL_EDGE_BOTH = 2;
   private static final int VERTICAL_EDGE_BOTTOM = 1;
   private static final int VERTICAL_EDGE_NONE = -1;
   private static final int VERTICAL_EDGE_TOP = 0;
   public boolean isBottomEnd;
   public boolean isHorizontal;
   public boolean isLeftEnd;
   private boolean isLongImage;
   public boolean isRightEnd;
   public boolean isTopEnd;
   public boolean isVertical;
   private boolean mAllowParentInterceptOnEdge;
   private final Matrix mBaseMatrix;
   private float mBaseRotation;
   private boolean mBlockParentIntercept;
   private PhotoViewAttacher.FlingRunnable mCurrentFlingRunnable;
   private final RectF mDisplayRect;
   private final Matrix mDrawMatrix;
   private GestureDetector mGestureDetector;
   private int mHorizontalScrollEdge;
   private ImageView mImageView;
   private Interpolator mInterpolator = new AccelerateDecelerateInterpolator();
   private OnLongClickListener mLongClickListener;
   private OnMatrixChangedListener mMatrixChangeListener;
   private final float[] mMatrixValues;
   private float mMaxScale;
   private float mMidScale;
   private float mMinScale;
   private OnClickListener mOnClickListener;
   private OnViewDragListener mOnViewDragListener;
   private OnOutsidePhotoTapListener mOutsidePhotoTapListener;
   private OnPhotoTapListener mPhotoTapListener;
   private OnScaleChangedListener mScaleChangeListener;
   private CustomGestureDetector mScaleDragDetector;
   private ScaleType mScaleType;
   private OnSingleFlingListener mSingleFlingListener;
   private final Matrix mSuppMatrix;
   private int mVerticalScrollEdge;
   private OnViewTapListener mViewTapListener;
   private int mZoomDuration;
   private boolean mZoomEnabled;
   private OnGestureListener onGestureListener;
   float x;
   float y;

   public PhotoViewAttacher(ImageView var1) {
      this.mZoomDuration = DEFAULT_ZOOM_DURATION;
      this.mMinScale = DEFAULT_MIN_SCALE;
      this.mMidScale = DEFAULT_MID_SCALE;
      this.mMaxScale = DEFAULT_MAX_SCALE;
      this.mAllowParentInterceptOnEdge = true;
      this.mBlockParentIntercept = false;
      this.mBaseMatrix = new Matrix();
      this.mDrawMatrix = new Matrix();
      this.mSuppMatrix = new Matrix();
      this.mDisplayRect = new RectF();
      this.mMatrixValues = new float[9];
      this.mHorizontalScrollEdge = 2;
      this.mVerticalScrollEdge = 2;
      this.isRightEnd = false;
      this.mZoomEnabled = true;
      this.isLongImage = false;
      this.mScaleType = ScaleType.FIT_CENTER;
      this.onGestureListener = new OnGestureListener(this) {
         final PhotoViewAttacher this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onDrag(float var1, float var2) {
            if (!this.this$0.mScaleDragDetector.isScaling()) {
               if (this.this$0.mOnViewDragListener != null) {
                  this.this$0.mOnViewDragListener.onDrag(var1, var2);
               }

               this.this$0.mSuppMatrix.postTranslate(var1, var2);
               this.this$0.checkAndDisplayMatrix();
               PhotoViewAttacher var4 = this.this$0;
               boolean var3;
               if (var4.mVerticalScrollEdge == 0 && this.this$0.getScale() != 1.0F) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               var4.isTopEnd = var3;
               var4 = this.this$0;
               if (var4.mVerticalScrollEdge == 1 && this.this$0.getScale() != 1.0F) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               var4.isBottomEnd = var3;
               var4 = this.this$0;
               if (var4.mHorizontalScrollEdge == 0 && this.this$0.getScale() != 1.0F) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               var4.isLeftEnd = var3;
               var4 = this.this$0;
               if (var4.mHorizontalScrollEdge == 1 && this.this$0.getScale() != 1.0F) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               var4.isRightEnd = var3;
               ViewParent var11 = this.this$0.mImageView.getParent();
               if (var11 != null) {
                  if (this.this$0.mAllowParentInterceptOnEdge && !this.this$0.mScaleDragDetector.isScaling() && !this.this$0.mBlockParentIntercept) {
                     if ((this.this$0.mHorizontalScrollEdge != 2 || this.this$0.isLongImage)
                        && (this.this$0.mHorizontalScrollEdge != 0 || !(var1 >= 0.0F) || !this.this$0.isHorizontal)
                        && (this.this$0.mHorizontalScrollEdge != 1 || !(var1 <= 0.0F) || !this.this$0.isHorizontal)) {
                        if ((this.this$0.mVerticalScrollEdge != 2 || !this.this$0.isVertical)
                           && (!this.this$0.isTopEnd || !(var2 > 0.0F) || !this.this$0.isVertical)
                           && (!this.this$0.isBottomEnd || !(var2 < 0.0F) || !this.this$0.isVertical)) {
                           if (this.this$0.isLongImage
                              && (
                                 this.this$0.mVerticalScrollEdge == 0 && var2 > 0.0F && this.this$0.isVertical
                                    || this.this$0.mVerticalScrollEdge == 1 && var2 < 0.0F && this.this$0.isVertical
                              )) {
                              var11.requestDisallowInterceptTouchEvent(false);
                           }
                        } else {
                           var11.requestDisallowInterceptTouchEvent(false);
                        }
                     } else {
                        var11.requestDisallowInterceptTouchEvent(false);
                     }
                  } else if (this.this$0.mHorizontalScrollEdge == 2 && this.this$0.isLongImage && this.this$0.isHorizontal) {
                     var11.requestDisallowInterceptTouchEvent(false);
                  } else if ((this.this$0.mHorizontalScrollEdge == 1 || this.this$0.mHorizontalScrollEdge == 0)
                     && !this.this$0.isLongImage
                     && !this.this$0.isHorizontal) {
                     var11.requestDisallowInterceptTouchEvent(false);
                  } else {
                     var11.requestDisallowInterceptTouchEvent(true);
                  }
               }
            }
         }

         @Override
         public void onFling(float var1, float var2, float var3, float var4) {
            PhotoViewAttacher var6 = this.this$0;
            var6.mCurrentFlingRunnable = var6.new FlingRunnable(var6, var6.mImageView.getContext());
            PhotoViewAttacher.FlingRunnable var8 = this.this$0.mCurrentFlingRunnable;
            PhotoViewAttacher var7 = this.this$0;
            int var5 = var7.getImageViewWidth(var7.mImageView);
            var7 = this.this$0;
            var8.fling(var5, var7.getImageViewHeight(var7.mImageView), (int)var3, (int)var4);
            this.this$0.mImageView.post(this.this$0.mCurrentFlingRunnable);
         }

         @Override
         public void onScale(float var1, float var2, float var3) {
            if (this.this$0.getScale() < this.this$0.mMaxScale || var1 < 1.0F) {
               if (this.this$0.mScaleChangeListener != null) {
                  this.this$0.mScaleChangeListener.onScaleChange(var1, var2, var3);
               }

               this.this$0.mSuppMatrix.postScale(var1, var1, var2, var3);
               this.this$0.checkAndDisplayMatrix();
            }
         }
      };
      this.mImageView = var1;
      var1.setOnTouchListener(this);
      var1.addOnLayoutChangeListener(this);
      if (!var1.isInEditMode()) {
         this.mBaseRotation = 0.0F;
         this.mScaleDragDetector = new CustomGestureDetector(var1.getContext(), this.onGestureListener);
         GestureDetector var2 = new GestureDetector(var1.getContext(), new SimpleOnGestureListener(this) {
            final PhotoViewAttacher this$0;

            {
               this.this$0 = var1;
            }

            public boolean onFling(MotionEvent var1, MotionEvent var2, float var3, float var4) {
               if (this.this$0.mSingleFlingListener != null) {
                  if (this.this$0.getScale() > PhotoViewAttacher.DEFAULT_MIN_SCALE) {
                     return false;
                  }

                  if (var1.getPointerCount() <= PhotoViewAttacher.SINGLE_TOUCH && var2.getPointerCount() <= PhotoViewAttacher.SINGLE_TOUCH) {
                     return this.this$0.mSingleFlingListener.onFling(var1, var2, var3, var4);
                  }
               }

               return false;
            }

            public void onLongPress(MotionEvent var1) {
               if (this.this$0.mLongClickListener != null) {
                  this.this$0.mLongClickListener.onLongClick(this.this$0.mImageView);
               }
            }
         });
         this.mGestureDetector = var2;
         var2.setOnDoubleTapListener(new OnDoubleTapListener(this) {
            final PhotoViewAttacher this$0;

            {
               this.this$0 = var1;
            }

            public boolean onDoubleTap(MotionEvent var1) {
               try {
                  float var3 = this.this$0.getScale();
                  float var2 = var1.getX();
                  float var4 = var1.getY();
                  if (var3 < this.this$0.getMediumScale()) {
                     PhotoViewAttacher var6 = this.this$0;
                     var6.setScale(var6.getMediumScale(), var2, var4, true);
                  } else if (var3 >= this.this$0.getMediumScale() && var3 < this.this$0.getMaximumScale()) {
                     PhotoViewAttacher var8 = this.this$0;
                     var8.setScale(var8.getMaximumScale(), var2, var4, true);
                  } else {
                     PhotoViewAttacher var7 = this.this$0;
                     var7.setScale(var7.getMinimumScale(), var2, var4, true);
                  }
               } catch (ArrayIndexOutOfBoundsException var5) {
               }

               return true;
            }

            public boolean onDoubleTapEvent(MotionEvent var1) {
               return true;
            }

            public boolean onSingleTapConfirmed(MotionEvent var1) {
               if (this.this$0.mOnClickListener != null) {
                  this.this$0.mOnClickListener.onClick(this.this$0.mImageView);
               }

               RectF var4 = this.this$0.getDisplayRect();
               float var2 = var1.getX();
               float var3 = var1.getY();
               if (this.this$0.mViewTapListener != null) {
                  this.this$0.mViewTapListener.onViewTap(this.this$0.mImageView, var2, var3);
               }

               if (var4 != null) {
                  if (var4.contains(var2, var3)) {
                     var2 = (var2 - var4.left) / var4.width();
                     var3 = (var3 - var4.top) / var4.height();
                     if (this.this$0.mPhotoTapListener != null) {
                        this.this$0.mPhotoTapListener.onPhotoTap(this.this$0.mImageView, var2, var3);
                     }

                     return true;
                  }

                  if (this.this$0.mOutsidePhotoTapListener != null) {
                     this.this$0.mOutsidePhotoTapListener.onOutsidePhotoTap(this.this$0.mImageView);
                  }
               }

               return false;
            }
         });
      }
   }

   private void cancelFling() {
      PhotoViewAttacher.FlingRunnable var1 = this.mCurrentFlingRunnable;
      if (var1 != null) {
         var1.cancelFling();
         this.mCurrentFlingRunnable = null;
      }
   }

   private void checkAndDisplayMatrix() {
      if (this.checkMatrixBounds()) {
         this.setImageViewMatrix(this.getDrawMatrix());
      }
   }

   private boolean checkMatrixBounds() {
      RectF var6 = this.getDisplayRect(this.getDrawMatrix());
      if (var6 == null) {
         return false;
      } else {
         float var1 = var6.height();
         float var4 = var6.width();
         float var2 = (float)this.getImageViewHeight(this.mImageView);
         float var3 = 0.0F;
         if (var1 <= var2 && var6.top >= 0.0F) {
            int var5 = <unrepresentable>.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (var5 != 2) {
               if (var5 != 3) {
                  var2 = (var2 - var1) / 2.0F;
                  var1 = var6.top;
               } else {
                  var2 -= var1;
                  var1 = var6.top;
               }

               var1 = var2 - var1;
            } else {
               var1 = -var6.top;
            }

            this.mVerticalScrollEdge = 2;
         } else if (var6.top >= 0.0F) {
            this.mVerticalScrollEdge = 0;
            var1 = -var6.top;
         } else if (var6.bottom <= var2) {
            this.mVerticalScrollEdge = 1;
            var1 = var2 - var6.bottom;
         } else {
            this.mVerticalScrollEdge = -1;
            var1 = 0.0F;
         }

         var2 = (float)this.getImageViewWidth(this.mImageView);
         if (var4 <= var2 && var6.left >= 0.0F) {
            int var14 = <unrepresentable>.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (var14 != 2) {
               if (var14 != 3) {
                  var3 = (var2 - var4) / 2.0F;
                  var2 = var6.left;
               } else {
                  var3 = var2 - var4;
                  var2 = var6.left;
               }

               var2 = var3 - var2;
            } else {
               var2 = -var6.left;
            }

            this.mHorizontalScrollEdge = 2;
         } else if (var6.left >= 0.0F) {
            this.mHorizontalScrollEdge = 0;
            var2 = -var6.left;
         } else if (var6.right <= var2) {
            var2 -= var6.right;
            this.mHorizontalScrollEdge = 1;
         } else {
            this.mHorizontalScrollEdge = -1;
            var2 = var3;
         }

         this.mSuppMatrix.postTranslate(var2, var1);
         return true;
      }
   }

   private RectF getDisplayRect(Matrix var1) {
      Drawable var2 = this.mImageView.getDrawable();
      if (var2 != null) {
         this.mDisplayRect.set(0.0F, 0.0F, (float)var2.getIntrinsicWidth(), (float)var2.getIntrinsicHeight());
         var1.mapRect(this.mDisplayRect);
         return this.mDisplayRect;
      } else {
         return null;
      }
   }

   private Matrix getDrawMatrix() {
      this.mDrawMatrix.set(this.mBaseMatrix);
      this.mDrawMatrix.postConcat(this.mSuppMatrix);
      return this.mDrawMatrix;
   }

   private int getImageViewHeight(ImageView var1) {
      return var1.getHeight() - var1.getPaddingTop() - var1.getPaddingBottom();
   }

   private int getImageViewWidth(ImageView var1) {
      return var1.getWidth() - var1.getPaddingLeft() - var1.getPaddingRight();
   }

   private void resetMatrix() {
      this.mSuppMatrix.reset();
      this.setRotationBy(this.mBaseRotation);
      this.setImageViewMatrix(this.getDrawMatrix());
      this.checkMatrixBounds();
   }

   private void setImageViewMatrix(Matrix var1) {
      this.mImageView.setImageMatrix(var1);
      if (this.mMatrixChangeListener != null) {
         RectF var2 = this.getDisplayRect(var1);
         if (var2 != null) {
            this.mMatrixChangeListener.onMatrixChanged(var2);
         }
      }
   }

   private void updateBaseMatrix(Drawable var1) {
      if (var1 != null) {
         float var2 = (float)this.getImageViewWidth(this.mImageView);
         float var3 = (float)this.getImageViewHeight(this.mImageView);
         int var8 = var1.getIntrinsicWidth();
         int var9 = var1.getIntrinsicHeight();
         this.mBaseMatrix.reset();
         float var4 = (float)var8;
         float var7 = var2 / var4;
         float var5 = (float)var9;
         float var6 = var3 / var5;
         if (this.mScaleType == ScaleType.CENTER) {
            this.mBaseMatrix.postTranslate((var2 - var4) / 2.0F, (var3 - var5) / 2.0F);
         } else if (this.mScaleType == ScaleType.CENTER_CROP) {
            var6 = Math.max(var7, var6);
            this.mBaseMatrix.postScale(var6, var6);
            this.mBaseMatrix.postTranslate((var2 - var4 * var6) / 2.0F, (var3 - var5 * var6) / 2.0F);
         } else if (this.mScaleType == ScaleType.CENTER_INSIDE) {
            var6 = Math.min(1.0F, Math.min(var7, var6));
            this.mBaseMatrix.postScale(var6, var6);
            this.mBaseMatrix.postTranslate((var2 - var4 * var6) / 2.0F, (var3 - var5 * var6) / 2.0F);
         } else {
            RectF var11 = new RectF(0.0F, 0.0F, var4, var5);
            RectF var10 = new RectF(0.0F, 0.0F, var2, var3);
            if ((int)this.mBaseRotation % 180 != 0) {
               var11 = new RectF(0.0F, 0.0F, var5, var4);
            }

            var8 = <unrepresentable>.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (var8 != 1) {
               if (var8 != 2) {
                  if (var8 != 3) {
                     if (var8 == 4) {
                        this.mBaseMatrix.setRectToRect(var11, var10, ScaleToFit.FILL);
                     }
                  } else {
                     this.mBaseMatrix.setRectToRect(var11, var10, ScaleToFit.END);
                  }
               } else {
                  this.mBaseMatrix.setRectToRect(var11, var10, ScaleToFit.START);
               }
            } else if (var5 * 1.0F / var4 > var3 * 1.0F / var2) {
               this.isLongImage = true;
               this.mBaseMatrix.setRectToRect(var11, new RectF(0.0F, 0.0F, var2, var5 * var7), ScaleToFit.START);
            } else {
               this.mBaseMatrix.setRectToRect(var11, var10, ScaleToFit.CENTER);
            }
         }

         this.resetMatrix();
      }
   }

   public void getDisplayMatrix(Matrix var1) {
      var1.set(this.getDrawMatrix());
   }

   public RectF getDisplayRect() {
      this.checkMatrixBounds();
      return this.getDisplayRect(this.getDrawMatrix());
   }

   public Matrix getImageMatrix() {
      return this.mDrawMatrix;
   }

   public float getMaximumScale() {
      return this.mMaxScale;
   }

   public float getMediumScale() {
      return this.mMidScale;
   }

   public float getMinimumScale() {
      return this.mMinScale;
   }

   public float getScale() {
      return (float)Math.sqrt(
         (double)((float)Math.pow((double)this.getValue(this.mSuppMatrix, 0), 2.0) + (float)Math.pow((double)this.getValue(this.mSuppMatrix, 3), 2.0))
      );
   }

   public ScaleType getScaleType() {
      return this.mScaleType;
   }

   public void getSuppMatrix(Matrix var1) {
      var1.set(this.mSuppMatrix);
   }

   public float getValue(Matrix var1, int var2) {
      var1.getValues(this.mMatrixValues);
      return this.mMatrixValues[var2];
   }

   @Deprecated
   public boolean isZoomEnabled() {
      return this.mZoomEnabled;
   }

   public boolean isZoomable() {
      return this.mZoomEnabled;
   }

   public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (var2 != var6 || var3 != var7 || var4 != var8 || var5 != var9) {
         this.updateBaseMatrix(this.mImageView.getDrawable());
      }
   }

   public boolean onTouch(View var1, MotionEvent var2) {
      boolean var10 = this.mZoomEnabled;
      boolean var9 = false;
      boolean var8 = false;
      boolean var7 = var9;
      if (var10) {
         var7 = var9;
         if (Util.hasDrawable((ImageView)var1)) {
            label106: {
               label117: {
                  int var5 = var2.getAction();
                  label103:
                  if (var5 != 0) {
                     if (var5 != 1) {
                        if (var5 == 2) {
                           float var4 = Math.abs(var2.getX() - this.x);
                           float var3 = Math.abs(var2.getY() - this.y);
                           if (this.isLongImage) {
                              if (var3 > var4) {
                                 var7 = true;
                              } else {
                                 var7 = false;
                              }

                              this.isVertical = var7;
                              if (var4 > var3 * 2.0F) {
                                 var7 = true;
                              } else {
                                 var7 = false;
                              }

                              this.isHorizontal = var7;
                           } else {
                              if ((double)this.getScale() != 1.0 && var3 > var4) {
                                 var7 = true;
                              } else {
                                 var7 = false;
                              }

                              this.isVertical = var7;
                              if ((double)this.getScale() != 1.0 && var4 > var3 * 2.0F) {
                                 var7 = true;
                              } else {
                                 var7 = false;
                              }

                              this.isHorizontal = var7;
                           }
                           break label103;
                        }

                        if (var5 != 3) {
                           break label103;
                        }
                     }

                     this.isTopEnd = false;
                     if (this.getScale() < this.mMinScale) {
                        RectF var11 = this.getDisplayRect();
                        if (var11 != null) {
                           var1.post(new PhotoViewAttacher.AnimatedZoomRunnable(this, this.getScale(), this.mMinScale, var11.centerX(), var11.centerY()));
                           break label117;
                        }
                     } else if (this.getScale() > this.mMaxScale) {
                        RectF var26 = this.getDisplayRect();
                        if (var26 != null) {
                           var1.post(new PhotoViewAttacher.AnimatedZoomRunnable(this, this.getScale(), this.mMaxScale, var26.centerX(), var26.centerY()));
                           break label117;
                        }
                     }
                  } else {
                     this.x = var2.getX();
                     this.y = var2.getY();
                     ViewParent var12 = var1.getParent();
                     this.cancelFling();
                     if (var12 != null) {
                        var12.requestDisallowInterceptTouchEvent(true);
                     }
                  }

                  var7 = false;
                  break label106;
               }

               var7 = true;
            }

            CustomGestureDetector var13 = this.mScaleDragDetector;
            if (var13 == null) {
               var8 = var7;
            } else {
               var10 = var13.isScaling();
               var7 = this.mScaleDragDetector.isDragging();
               var9 = this.mScaleDragDetector.onTouchEvent(var2);
               boolean var15;
               if (!var10 && !this.mScaleDragDetector.isScaling()) {
                  var15 = true;
               } else {
                  var15 = false;
               }

               boolean var6;
               if (!var7 && !this.mScaleDragDetector.isDragging()) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               var7 = var8;
               if (var15) {
                  var7 = var8;
                  if (var6) {
                     var7 = true;
                  }
               }

               this.mBlockParentIntercept = var7;
               var8 = var9;
            }

            GestureDetector var14 = this.mGestureDetector;
            var7 = var8;
            if (var14 != null) {
               var7 = var8;
               if (var14.onTouchEvent(var2)) {
                  var7 = true;
               }
            }
         }
      }

      return var7;
   }

   public void setAllowParentInterceptOnEdge(boolean var1) {
      this.mAllowParentInterceptOnEdge = var1;
   }

   public void setBaseRotation(float var1) {
      this.mBaseRotation = var1 % 360.0F;
      this.update();
      this.setRotationBy(this.mBaseRotation);
      this.checkAndDisplayMatrix();
   }

   public boolean setDisplayMatrix(Matrix var1) {
      if (var1 != null) {
         if (this.mImageView.getDrawable() == null) {
            return false;
         } else {
            this.mSuppMatrix.set(var1);
            this.checkAndDisplayMatrix();
            return true;
         }
      } else {
         throw new IllegalArgumentException("Matrix cannot be null");
      }
   }

   public void setMaximumScale(float var1) {
      Util.checkZoomLevels(this.mMinScale, this.mMidScale, var1);
      this.mMaxScale = var1;
   }

   public void setMediumScale(float var1) {
      Util.checkZoomLevels(this.mMinScale, var1, this.mMaxScale);
      this.mMidScale = var1;
   }

   public void setMinimumScale(float var1) {
      Util.checkZoomLevels(var1, this.mMidScale, this.mMaxScale);
      this.mMinScale = var1;
   }

   public void setOnClickListener(OnClickListener var1) {
      this.mOnClickListener = var1;
   }

   public void setOnDoubleTapListener(OnDoubleTapListener var1) {
      this.mGestureDetector.setOnDoubleTapListener(var1);
   }

   public void setOnLongClickListener(OnLongClickListener var1) {
      this.mLongClickListener = var1;
   }

   public void setOnMatrixChangeListener(OnMatrixChangedListener var1) {
      this.mMatrixChangeListener = var1;
   }

   public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener var1) {
      this.mOutsidePhotoTapListener = var1;
   }

   public void setOnPhotoTapListener(OnPhotoTapListener var1) {
      this.mPhotoTapListener = var1;
   }

   public void setOnScaleChangeListener(OnScaleChangedListener var1) {
      this.mScaleChangeListener = var1;
   }

   public void setOnSingleFlingListener(OnSingleFlingListener var1) {
      this.mSingleFlingListener = var1;
   }

   public void setOnViewDragListener(OnViewDragListener var1) {
      this.mOnViewDragListener = var1;
   }

   public void setOnViewTapListener(OnViewTapListener var1) {
      this.mViewTapListener = var1;
   }

   public void setRotationBy(float var1) {
      this.mSuppMatrix.postRotate(var1 % 360.0F);
      this.checkAndDisplayMatrix();
   }

   public void setRotationTo(float var1) {
      this.mSuppMatrix.setRotate(var1 % 360.0F);
      this.checkAndDisplayMatrix();
   }

   public void setScale(float var1) {
      this.setScale(var1, false);
   }

   public void setScale(float var1, float var2, float var3, boolean var4) {
      if (var4) {
         this.mImageView.post(new PhotoViewAttacher.AnimatedZoomRunnable(this, this.getScale(), var1, var2, var3));
      } else {
         this.mSuppMatrix.setScale(var1, var1, var2, var3);
         this.checkAndDisplayMatrix();
      }
   }

   public void setScale(float var1, boolean var2) {
      this.setScale(var1, (float)(this.mImageView.getRight() / 2), (float)(this.mImageView.getBottom() / 2), var2);
   }

   public void setScaleLevels(float var1, float var2, float var3) {
      Util.checkZoomLevels(var1, var2, var3);
      this.mMinScale = var1;
      this.mMidScale = var2;
      this.mMaxScale = var3;
   }

   public void setScaleType(ScaleType var1) {
      if (Util.isSupportedScaleType(var1) && var1 != this.mScaleType) {
         this.mScaleType = var1;
         this.update();
      }
   }

   public void setZoomInterpolator(Interpolator var1) {
      this.mInterpolator = var1;
   }

   public void setZoomTransitionDuration(int var1) {
      this.mZoomDuration = var1;
   }

   public void setZoomable(boolean var1) {
      this.mZoomEnabled = var1;
      this.update();
   }

   public void update() {
      if (this.mZoomEnabled) {
         this.updateBaseMatrix(this.mImageView.getDrawable());
      } else {
         this.resetMatrix();
      }
   }

   private class AnimatedZoomRunnable implements Runnable {
      private final float mFocalX;
      private final float mFocalY;
      private final long mStartTime;
      private final float mZoomEnd;
      private final float mZoomStart;
      final PhotoViewAttacher this$0;

      public AnimatedZoomRunnable(PhotoViewAttacher var1, float var2, float var3, float var4, float var5) {
         this.this$0 = var1;
         this.mFocalX = var4;
         this.mFocalY = var5;
         this.mStartTime = System.currentTimeMillis();
         this.mZoomStart = var2;
         this.mZoomEnd = var3;
      }

      private float interpolate() {
         float var1 = Math.min(1.0F, (float)(System.currentTimeMillis() - this.mStartTime) * 1.0F / (float)this.this$0.mZoomDuration);
         return this.this$0.mInterpolator.getInterpolation(var1);
      }

      @Override
      public void run() {
         float var1 = this.interpolate();
         float var2 = this.mZoomStart;
         var2 = (var2 + (this.mZoomEnd - var2) * var1) / this.this$0.getScale();
         this.this$0.onGestureListener.onScale(var2, this.mFocalX, this.mFocalY);
         if (var1 < 1.0F) {
            Compat.postOnAnimation(this.this$0.mImageView, this);
         }
      }
   }

   private class FlingRunnable implements Runnable {
      private int mCurrentX;
      private int mCurrentY;
      private final OverScroller mScroller;
      final PhotoViewAttacher this$0;

      public FlingRunnable(PhotoViewAttacher var1, Context var2) {
         this.this$0 = var1;
         this.mScroller = new OverScroller(var2);
      }

      public void cancelFling() {
         this.mScroller.forceFinished(true);
      }

      public void fling(int var1, int var2, int var3, int var4) {
         RectF var10 = this.this$0.getDisplayRect();
         if (var10 != null) {
            int var8 = Math.round(-var10.left);
            float var5 = (float)var1;
            int var6;
            int var7;
            if (var5 < var10.width()) {
               var7 = Math.round(var10.width() - var5);
               var6 = 0;
            } else {
               var7 = var8;
               var6 = var8;
            }

            int var9 = Math.round(-var10.top);
            var5 = (float)var2;
            if (var5 < var10.height()) {
               var2 = Math.round(var10.height() - var5);
               var1 = 0;
            } else {
               var1 = var9;
               var2 = var9;
            }

            this.mCurrentX = var8;
            this.mCurrentY = var9;
            if (var8 != var7 || var9 != var2) {
               this.mScroller.fling(var8, var9, var3, var4, var6, var7, var1, var2, 0, 0);
            }
         }
      }

      @Override
      public void run() {
         if (!this.mScroller.isFinished()) {
            if (this.mScroller.computeScrollOffset()) {
               int var1 = this.mScroller.getCurrX();
               int var2 = this.mScroller.getCurrY();
               this.this$0.mSuppMatrix.postTranslate((float)(this.mCurrentX - var1), (float)(this.mCurrentY - var2));
               this.this$0.checkAndDisplayMatrix();
               this.mCurrentX = var1;
               this.mCurrentY = var2;
               Compat.postOnAnimation(this.this$0.mImageView, this);
            }
         }
      }
   }
}
