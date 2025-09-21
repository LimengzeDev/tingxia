package com.luck.picture.lib.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ScaleGestureDetector.OnScaleGestureListener;

class CustomGestureDetector {
   private static final int INVALID_POINTER_ID = -1;
   private int mActivePointerId = -1;
   private int mActivePointerIndex = 0;
   private final ScaleGestureDetector mDetector;
   private boolean mIsDragging;
   private float mLastTouchX;
   private float mLastTouchY;
   private OnGestureListener mListener;
   private final float mMinimumVelocity;
   private final float mTouchSlop;
   private VelocityTracker mVelocityTracker;

   CustomGestureDetector(Context var1, OnGestureListener var2) {
      ViewConfiguration var3 = ViewConfiguration.get(var1);
      this.mMinimumVelocity = (float)var3.getScaledMinimumFlingVelocity();
      this.mTouchSlop = (float)var3.getScaledTouchSlop();
      this.mListener = var2;
      this.mDetector = new ScaleGestureDetector(
         var1,
         new OnScaleGestureListener(this) {
            private float lastFocusX;
            private float lastFocusY;
            final CustomGestureDetector this$0;

            {
               this.this$0 = var1;
               this.lastFocusY = 0.0F;
            }

            public boolean onScale(ScaleGestureDetector var1) {
               float var2 = var1.getScaleFactor();
               if (!Float.isNaN(var2) && !Float.isInfinite(var2)) {
                  if (var2 >= 0.0F) {
                     this.this$0
                        .mListener
                        .onScale(var2, var1.getFocusX(), var1.getFocusY(), var1.getFocusX() - this.lastFocusX, var1.getFocusY() - this.lastFocusY);
                     this.lastFocusX = var1.getFocusX();
                     this.lastFocusY = var1.getFocusY();
                  }

                  return true;
               } else {
                  return false;
               }
            }

            public boolean onScaleBegin(ScaleGestureDetector var1) {
               this.lastFocusX = var1.getFocusX();
               this.lastFocusY = var1.getFocusY();
               return true;
            }

            public void onScaleEnd(ScaleGestureDetector var1) {
            }
         }
      );
   }

   private float getActiveX(MotionEvent var1) {
      try {
         return var1.getX(this.mActivePointerIndex);
      } catch (Exception var4) {
         return var1.getX();
      }
   }

   private float getActiveY(MotionEvent var1) {
      try {
         return var1.getY(this.mActivePointerIndex);
      } catch (Exception var4) {
         return var1.getY();
      }
   }

   private boolean processTouchEvent(MotionEvent var1) {
      int var6 = var1.getAction() & 0xFF;
      byte var7 = 0;
      if (var6 != 0) {
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  if (var6 == 6) {
                     var6 = Util.getPointerIndex(var1.getAction());
                     if (var1.getPointerId(var6) == this.mActivePointerId) {
                        byte var14;
                        if (var6 == 0) {
                           var14 = 1;
                        } else {
                           var14 = 0;
                        }

                        this.mActivePointerId = var1.getPointerId(var14);
                        this.mLastTouchX = var1.getX(var14);
                        this.mLastTouchY = var1.getY(var14);
                     }
                  }
               } else {
                  this.mActivePointerId = -1;
                  VelocityTracker var10 = this.mVelocityTracker;
                  if (var10 != null) {
                     var10.recycle();
                     this.mVelocityTracker = null;
                  }
               }
            } else {
               float var3 = this.getActiveX(var1);
               float var5 = this.getActiveY(var1);
               float var4 = var3 - this.mLastTouchX;
               float var2 = var5 - this.mLastTouchY;
               if (!this.mIsDragging) {
                  boolean var9;
                  if (Math.sqrt((double)(var4 * var4 + var2 * var2)) >= (double)this.mTouchSlop) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  this.mIsDragging = var9;
               }

               if (this.mIsDragging) {
                  this.mListener.onDrag(var4, var2);
                  this.mLastTouchX = var3;
                  this.mLastTouchY = var5;
                  VelocityTracker var16 = this.mVelocityTracker;
                  if (var16 != null) {
                     var16.addMovement(var1);
                  }
               }
            }
         } else {
            this.mActivePointerId = -1;
            if (this.mIsDragging && this.mVelocityTracker != null) {
               this.mLastTouchX = this.getActiveX(var1);
               this.mLastTouchY = this.getActiveY(var1);
               this.mVelocityTracker.addMovement(var1);
               this.mVelocityTracker.computeCurrentVelocity(1000);
               float var11 = this.mVelocityTracker.getXVelocity();
               float var12 = this.mVelocityTracker.getYVelocity();
               if (Math.max(Math.abs(var11), Math.abs(var12)) >= this.mMinimumVelocity) {
                  this.mListener.onFling(this.mLastTouchX, this.mLastTouchY, -var11, -var12);
               }
            }

            VelocityTracker var17 = this.mVelocityTracker;
            if (var17 != null) {
               var17.recycle();
               this.mVelocityTracker = null;
            }
         }
      } else {
         this.mActivePointerId = var1.getPointerId(0);
         VelocityTracker var18 = VelocityTracker.obtain();
         this.mVelocityTracker = var18;
         if (var18 != null) {
            var18.addMovement(var1);
         }

         this.mLastTouchX = this.getActiveX(var1);
         this.mLastTouchY = this.getActiveY(var1);
         this.mIsDragging = false;
      }

      int var8 = this.mActivePointerId;
      var6 = var7;
      if (var8 != -1) {
         var6 = var8;
      }

      this.mActivePointerIndex = var1.findPointerIndex(var6);
      return true;
   }

   public boolean isDragging() {
      return this.mIsDragging;
   }

   public boolean isScaling() {
      return this.mDetector.isInProgress();
   }

   public boolean onTouchEvent(MotionEvent var1) {
      try {
         this.mDetector.onTouchEvent(var1);
         return this.processTouchEvent(var1);
      } catch (IllegalArgumentException var3) {
         return true;
      }
   }
}
