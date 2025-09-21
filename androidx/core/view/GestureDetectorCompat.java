package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.Build.VERSION;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.GestureDetector.OnGestureListener;

public final class GestureDetectorCompat {
   private final GestureDetectorCompat.GestureDetectorCompatImpl mImpl;

   public GestureDetectorCompat(Context var1, OnGestureListener var2) {
      this(var1, var2, null);
   }

   public GestureDetectorCompat(Context var1, OnGestureListener var2, Handler var3) {
      if (VERSION.SDK_INT > 17) {
         this.mImpl = new GestureDetectorCompat.GestureDetectorCompatImplJellybeanMr2(var1, var2, var3);
      } else {
         this.mImpl = new GestureDetectorCompat.GestureDetectorCompatImplBase(var1, var2, var3);
      }
   }

   public boolean isLongpressEnabled() {
      return this.mImpl.isLongpressEnabled();
   }

   public boolean onTouchEvent(MotionEvent var1) {
      return this.mImpl.onTouchEvent(var1);
   }

   public void setIsLongpressEnabled(boolean var1) {
      this.mImpl.setIsLongpressEnabled(var1);
   }

   public void setOnDoubleTapListener(OnDoubleTapListener var1) {
      this.mImpl.setOnDoubleTapListener(var1);
   }

   interface GestureDetectorCompatImpl {
      boolean isLongpressEnabled();

      boolean onTouchEvent(MotionEvent var1);

      void setIsLongpressEnabled(boolean var1);

      void setOnDoubleTapListener(OnDoubleTapListener var1);
   }

   static class GestureDetectorCompatImplBase implements GestureDetectorCompat.GestureDetectorCompatImpl {
      private static final int DOUBLE_TAP_TIMEOUT = ViewConfiguration.getDoubleTapTimeout();
      private static final int LONG_PRESS = 2;
      private static final int SHOW_PRESS = 1;
      private static final int TAP = 3;
      private static final int TAP_TIMEOUT = ViewConfiguration.getTapTimeout();
      private boolean mAlwaysInBiggerTapRegion;
      private boolean mAlwaysInTapRegion;
      MotionEvent mCurrentDownEvent;
      boolean mDeferConfirmSingleTap;
      OnDoubleTapListener mDoubleTapListener;
      private int mDoubleTapSlopSquare;
      private float mDownFocusX;
      private float mDownFocusY;
      private final Handler mHandler;
      private boolean mInLongPress;
      private boolean mIsDoubleTapping;
      private boolean mIsLongpressEnabled;
      private float mLastFocusX;
      private float mLastFocusY;
      final OnGestureListener mListener;
      private int mMaximumFlingVelocity;
      private int mMinimumFlingVelocity;
      private MotionEvent mPreviousUpEvent;
      boolean mStillDown;
      private int mTouchSlopSquare;
      private VelocityTracker mVelocityTracker;

      GestureDetectorCompatImplBase(Context var1, OnGestureListener var2, Handler var3) {
         if (var3 != null) {
            this.mHandler = new GestureDetectorCompat.GestureDetectorCompatImplBase.GestureHandler(this, var3);
         } else {
            this.mHandler = new GestureDetectorCompat.GestureDetectorCompatImplBase.GestureHandler(this);
         }

         this.mListener = var2;
         if (var2 instanceof OnDoubleTapListener) {
            this.setOnDoubleTapListener((OnDoubleTapListener)var2);
         }

         this.init(var1);
      }

      private void cancel() {
         this.mHandler.removeMessages(1);
         this.mHandler.removeMessages(2);
         this.mHandler.removeMessages(3);
         this.mVelocityTracker.recycle();
         this.mVelocityTracker = null;
         this.mIsDoubleTapping = false;
         this.mStillDown = false;
         this.mAlwaysInTapRegion = false;
         this.mAlwaysInBiggerTapRegion = false;
         this.mDeferConfirmSingleTap = false;
         if (this.mInLongPress) {
            this.mInLongPress = false;
         }
      }

      private void cancelTaps() {
         this.mHandler.removeMessages(1);
         this.mHandler.removeMessages(2);
         this.mHandler.removeMessages(3);
         this.mIsDoubleTapping = false;
         this.mAlwaysInTapRegion = false;
         this.mAlwaysInBiggerTapRegion = false;
         this.mDeferConfirmSingleTap = false;
         if (this.mInLongPress) {
            this.mInLongPress = false;
         }
      }

      private void init(Context var1) {
         if (var1 != null) {
            if (this.mListener != null) {
               this.mIsLongpressEnabled = true;
               ViewConfiguration var4 = ViewConfiguration.get(var1);
               int var3 = var4.getScaledTouchSlop();
               int var2 = var4.getScaledDoubleTapSlop();
               this.mMinimumFlingVelocity = var4.getScaledMinimumFlingVelocity();
               this.mMaximumFlingVelocity = var4.getScaledMaximumFlingVelocity();
               this.mTouchSlopSquare = var3 * var3;
               this.mDoubleTapSlopSquare = var2 * var2;
            } else {
               throw new IllegalArgumentException("OnGestureListener must not be null");
            }
         } else {
            throw new IllegalArgumentException("Context must not be null");
         }
      }

      private boolean isConsideredDoubleTap(MotionEvent var1, MotionEvent var2, MotionEvent var3) {
         boolean var7 = this.mAlwaysInBiggerTapRegion;
         boolean var6 = false;
         if (!var7) {
            return false;
         } else if (var3.getEventTime() - var2.getEventTime() > (long)DOUBLE_TAP_TIMEOUT) {
            return false;
         } else {
            int var4 = (int)var1.getX() - (int)var3.getX();
            int var5 = (int)var1.getY() - (int)var3.getY();
            if (var4 * var4 + var5 * var5 < this.mDoubleTapSlopSquare) {
               var6 = true;
            }

            return var6;
         }
      }

      void dispatchLongPress() {
         this.mHandler.removeMessages(3);
         this.mDeferConfirmSingleTap = false;
         this.mInLongPress = true;
         this.mListener.onLongPress(this.mCurrentDownEvent);
      }

      @Override
      public boolean isLongpressEnabled() {
         return this.mIsLongpressEnabled;
      }

      @Override
      public boolean onTouchEvent(MotionEvent var1) {
         int var6 = var1.getAction();
         if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
         }

         this.mVelocityTracker.addMovement(var1);
         int var10 = var6 & 0xFF;
         boolean var12 = false;
         boolean var24;
         if (var10 == 6) {
            var24 = 1;
         } else {
            var24 = 0;
         }

         int var7;
         if (var24) {
            var7 = var1.getActionIndex();
         } else {
            var7 = -1;
         }

         int var9 = var1.getPointerCount();
         int var8 = 0;
         float var3 = 0.0F;

         float var2;
         for (var2 = 0.0F; var8 < var9; var8++) {
            if (var7 != var8) {
               var3 += var1.getX(var8);
               var2 += var1.getY(var8);
            }
         }

         if (var24) {
            var24 = var9 - 1;
         } else {
            var24 = var9;
         }

         float var4 = (float)var24;
         var3 /= var4;
         var4 = var2 / var4;
         boolean var11;
         if (var10 != 0) {
            if (var10 != 1) {
               if (var10 != 2) {
                  if (var10 != 3) {
                     if (var10 != 5) {
                        if (var10 != 6) {
                           var11 = var12;
                        } else {
                           this.mLastFocusX = var3;
                           this.mDownFocusX = var3;
                           this.mLastFocusY = var4;
                           this.mDownFocusY = var4;
                           this.mVelocityTracker.computeCurrentVelocity(1000, (float)this.mMaximumFlingVelocity);
                           var7 = var1.getActionIndex();
                           var24 = var1.getPointerId(var7);
                           var3 = this.mVelocityTracker.getXVelocity(var24);
                           var2 = this.mVelocityTracker.getYVelocity(var24);
                           var24 = 0;

                           while (true) {
                              var11 = var12;
                              if (var24 >= var9) {
                                 break;
                              }

                              if (var24 != var7) {
                                 var8 = var1.getPointerId(var24);
                                 if (this.mVelocityTracker.getXVelocity(var8) * var3 + this.mVelocityTracker.getYVelocity(var8) * var2 < 0.0F) {
                                    this.mVelocityTracker.clear();
                                    var11 = var12;
                                    break;
                                 }
                              }

                              var24++;
                           }
                        }
                     } else {
                        this.mLastFocusX = var3;
                        this.mDownFocusX = var3;
                        this.mLastFocusY = var4;
                        this.mDownFocusY = var4;
                        this.cancelTaps();
                        var11 = var12;
                     }
                  } else {
                     this.cancel();
                     var11 = var12;
                  }
               } else if (this.mInLongPress) {
                  var11 = var12;
               } else {
                  var2 = this.mLastFocusX - var3;
                  float var5 = this.mLastFocusY - var4;
                  if (this.mIsDoubleTapping) {
                     var11 = false | this.mDoubleTapListener.onDoubleTapEvent(var1);
                  } else if (this.mAlwaysInTapRegion) {
                     var7 = (int)(var3 - this.mDownFocusX);
                     var24 = (int)(var4 - this.mDownFocusY);
                     var24 = var7 * var7 + var24 * var24;
                     if (var24 > this.mTouchSlopSquare) {
                        var12 = this.mListener.onScroll(this.mCurrentDownEvent, var1, var2, var5);
                        this.mLastFocusX = var3;
                        this.mLastFocusY = var4;
                        this.mAlwaysInTapRegion = false;
                        this.mHandler.removeMessages(3);
                        this.mHandler.removeMessages(1);
                        this.mHandler.removeMessages(2);
                     } else {
                        var12 = false;
                     }

                     var11 = var12;
                     if (var24 > this.mTouchSlopSquare) {
                        this.mAlwaysInBiggerTapRegion = false;
                        var11 = var12;
                     }
                  } else {
                     if (!(Math.abs(var2) >= 1.0F) && !(Math.abs(var5) >= 1.0F)) {
                        return var12;
                     }

                     var11 = this.mListener.onScroll(this.mCurrentDownEvent, var1, var2, var5);
                     this.mLastFocusX = var3;
                     this.mLastFocusY = var4;
                  }
               }
            } else {
               this.mStillDown = false;
               MotionEvent var13 = MotionEvent.obtain(var1);
               if (this.mIsDoubleTapping) {
                  var11 = this.mDoubleTapListener.onDoubleTapEvent(var1) | false;
               } else {
                  label173: {
                     if (this.mInLongPress) {
                        this.mHandler.removeMessages(3);
                        this.mInLongPress = false;
                     } else {
                        if (this.mAlwaysInTapRegion) {
                           var11 = this.mListener.onSingleTapUp(var1);
                           if (this.mDeferConfirmSingleTap) {
                              OnDoubleTapListener var39 = this.mDoubleTapListener;
                              if (var39 != null) {
                                 var39.onSingleTapConfirmed(var1);
                              }
                           }
                           break label173;
                        }

                        VelocityTracker var14 = this.mVelocityTracker;
                        var24 = var1.getPointerId(0);
                        var14.computeCurrentVelocity(1000, (float)this.mMaximumFlingVelocity);
                        var3 = var14.getYVelocity(var24);
                        var2 = var14.getXVelocity(var24);
                        if (Math.abs(var3) > (float)this.mMinimumFlingVelocity || Math.abs(var2) > (float)this.mMinimumFlingVelocity) {
                           var11 = this.mListener.onFling(this.mCurrentDownEvent, var1, var2, var3);
                           break label173;
                        }
                     }

                     var11 = false;
                  }
               }

               var1 = this.mPreviousUpEvent;
               if (var1 != null) {
                  var1.recycle();
               }

               this.mPreviousUpEvent = var13;
               VelocityTracker var16 = this.mVelocityTracker;
               if (var16 != null) {
                  var16.recycle();
                  this.mVelocityTracker = null;
               }

               this.mIsDoubleTapping = false;
               this.mDeferConfirmSingleTap = false;
               this.mHandler.removeMessages(1);
               this.mHandler.removeMessages(2);
            }
         } else {
            label131: {
               if (this.mDoubleTapListener != null) {
                  var11 = this.mHandler.hasMessages(3);
                  if (var11) {
                     this.mHandler.removeMessages(3);
                  }

                  MotionEvent var37 = this.mCurrentDownEvent;
                  if (var37 != null) {
                     MotionEvent var40 = this.mPreviousUpEvent;
                     if (var40 != null && var11 && this.isConsideredDoubleTap(var37, var40, var1)) {
                        this.mIsDoubleTapping = true;
                        var31 = this.mDoubleTapListener.onDoubleTap(this.mCurrentDownEvent) | false | this.mDoubleTapListener.onDoubleTapEvent(var1);
                        break label131;
                     }
                  }

                  this.mHandler.sendEmptyMessageDelayed(3, (long)DOUBLE_TAP_TIMEOUT);
               }

               var31 = false;
            }

            this.mLastFocusX = var3;
            this.mDownFocusX = var3;
            this.mLastFocusY = var4;
            this.mDownFocusY = var4;
            MotionEvent var38 = this.mCurrentDownEvent;
            if (var38 != null) {
               var38.recycle();
            }

            this.mCurrentDownEvent = MotionEvent.obtain(var1);
            this.mAlwaysInTapRegion = true;
            this.mAlwaysInBiggerTapRegion = true;
            this.mStillDown = true;
            this.mInLongPress = false;
            this.mDeferConfirmSingleTap = false;
            if (this.mIsLongpressEnabled) {
               this.mHandler.removeMessages(2);
               this.mHandler
                  .sendEmptyMessageAtTime(2, this.mCurrentDownEvent.getDownTime() + (long)TAP_TIMEOUT + (long)ViewConfiguration.getLongPressTimeout());
            }

            this.mHandler.sendEmptyMessageAtTime(1, this.mCurrentDownEvent.getDownTime() + (long)TAP_TIMEOUT);
            var11 = var31 | this.mListener.onDown(var1);
         }

         return var11;
      }

      @Override
      public void setIsLongpressEnabled(boolean var1) {
         this.mIsLongpressEnabled = var1;
      }

      @Override
      public void setOnDoubleTapListener(OnDoubleTapListener var1) {
         this.mDoubleTapListener = var1;
      }

      private class GestureHandler extends Handler {
         final GestureDetectorCompat.GestureDetectorCompatImplBase this$0;

         GestureHandler(GestureDetectorCompat.GestureDetectorCompatImplBase var1) {
            this.this$0 = var1;
         }

         GestureHandler(GestureDetectorCompat.GestureDetectorCompatImplBase var1, Handler var2) {
            super(var2.getLooper());
            this.this$0 = var1;
         }

         public void handleMessage(Message var1) {
            int var2 = var1.what;
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Unknown message ");
                     var3.append(var1);
                     throw new RuntimeException(var3.toString());
                  }

                  if (this.this$0.mDoubleTapListener != null) {
                     if (!this.this$0.mStillDown) {
                        this.this$0.mDoubleTapListener.onSingleTapConfirmed(this.this$0.mCurrentDownEvent);
                     } else {
                        this.this$0.mDeferConfirmSingleTap = true;
                     }
                  }
               } else {
                  this.this$0.dispatchLongPress();
               }
            } else {
               this.this$0.mListener.onShowPress(this.this$0.mCurrentDownEvent);
            }
         }
      }
   }

   static class GestureDetectorCompatImplJellybeanMr2 implements GestureDetectorCompat.GestureDetectorCompatImpl {
      private final GestureDetector mDetector;

      GestureDetectorCompatImplJellybeanMr2(Context var1, OnGestureListener var2, Handler var3) {
         this.mDetector = new GestureDetector(var1, var2, var3);
      }

      @Override
      public boolean isLongpressEnabled() {
         return this.mDetector.isLongpressEnabled();
      }

      @Override
      public boolean onTouchEvent(MotionEvent var1) {
         return this.mDetector.onTouchEvent(var1);
      }

      @Override
      public void setIsLongpressEnabled(boolean var1) {
         this.mDetector.setIsLongpressEnabled(var1);
      }

      @Override
      public void setOnDoubleTapListener(OnDoubleTapListener var1) {
         this.mDetector.setOnDoubleTapListener(var1);
      }
   }
}
