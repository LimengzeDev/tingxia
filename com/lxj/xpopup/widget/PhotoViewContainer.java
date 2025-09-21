package com.lxj.xpopup.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.customview.widget.ViewDragHelper.Callback;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.lxj.xpopup.interfaces.OnDragChangeListener;
import com.lxj.xpopup.photoview.PhotoView;

public class PhotoViewContainer extends FrameLayout {
   private static final String TAG = "PhotoViewContainer";
   private int HideTopThreshold = 80;
   Callback cb;
   private OnDragChangeListener dragChangeListener;
   private ViewDragHelper dragHelper;
   public boolean isReleasing = false;
   boolean isVertical = false;
   private int maxOffset;
   private float touchX;
   private float touchY;
   public ViewPager viewPager;

   public PhotoViewContainer(Context var1) {
      this(var1, null);
   }

   public PhotoViewContainer(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public PhotoViewContainer(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.cb = new Callback(this) {
         final PhotoViewContainer this$0;

         {
            this.this$0 = var1;
         }

         public int clampViewPositionVertical(View var1, int var2, int var3) {
            var2 = this.this$0.viewPager.getTop() + var3 / 2;
            return var2 >= 0 ? Math.min(var2, this.this$0.maxOffset) : -Math.min(-var2, this.this$0.maxOffset);
         }

         public int getViewVerticalDragRange(View var1) {
            return 1;
         }

         public void onViewPositionChanged(View var1, int var2, int var3, int var4, int var5) {
            super.onViewPositionChanged(var1, var2, var3, var4, var5);
            if (var1 != this.this$0.viewPager) {
               this.this$0.viewPager.offsetTopAndBottom(var5);
            }

            float var6 = (float)Math.abs(var3) * 1.0F / (float)this.this$0.maxOffset;
            float var7 = 1.0F - 0.2F * var6;
            this.this$0.viewPager.setScaleX(var7);
            this.this$0.viewPager.setScaleY(var7);
            var1.setScaleX(var7);
            var1.setScaleY(var7);
            if (this.this$0.dragChangeListener != null) {
               this.this$0.dragChangeListener.onDragChange(var5, var7, var6);
            }
         }

         public void onViewReleased(View var1, float var2, float var3) {
            super.onViewReleased(var1, var2, var3);
            if (Math.abs(var1.getTop()) > this.this$0.HideTopThreshold) {
               if (this.this$0.dragChangeListener != null) {
                  this.this$0.dragChangeListener.onRelease();
               }
            } else {
               this.this$0.dragHelper.smoothSlideViewTo(this.this$0.viewPager, 0, 0);
               this.this$0.dragHelper.smoothSlideViewTo(var1, 0, 0);
               ViewCompat.postInvalidateOnAnimation(this.this$0);
            }
         }

         public boolean tryCaptureView(View var1, int var2) {
            return this.this$0.isReleasing ^ true;
         }
      };
      this.init();
   }

   private View getCurrentImageView() {
      ViewPager var1 = this.viewPager;
      FrameLayout var2 = (FrameLayout)var1.getChildAt(var1.getCurrentItem());
      return var2 == null ? null : var2.getChildAt(0);
   }

   private void init() {
      this.HideTopThreshold = this.dip2px((float)this.HideTopThreshold);
      this.dragHelper = ViewDragHelper.create(this, this.cb);
      this.setBackgroundColor(0);
   }

   private boolean isTopOrBottomEnd() {
      View var3 = this.getCurrentImageView();
      boolean var2 = var3 instanceof PhotoView;
      boolean var1 = false;
      if (!var2) {
         SubsamplingScaleImageView var5 = (SubsamplingScaleImageView)var3;
         return false;
      } else {
         PhotoView var4 = (PhotoView)var3;
         if (var4.attacher.isTopEnd || var4.attacher.isBottomEnd) {
            var1 = true;
         }

         return var1;
      }
   }

   public void computeScroll() {
      super.computeScroll();
      if (this.dragHelper.continueSettling(false)) {
         ViewCompat.postInvalidateOnAnimation(this);
      }
   }

   public int dip2px(float var1) {
      return (int)(var1 * this.getContext().getResources().getDisplayMetrics().density + 0.5F);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public boolean dispatchTouchEvent(MotionEvent var1) {
      int var6 = var1.getPointerCount();
      boolean var7 = true;
      if (var6 > 1) {
         return super.dispatchTouchEvent(var1);
      } else {
         try {
            var6 = var1.getAction();
         } catch (Exception var13) {
            boolean var10001 = false;
            return super.dispatchTouchEvent(var1);
         }

         if (var6 != 0) {
            if (var6 != 1) {
               if (var6 == 2) {
                  label42: {
                     try {
                        float var2 = var1.getX();
                        float var5 = this.touchX;
                        float var3 = var1.getY();
                        float var4 = this.touchY;
                        this.viewPager.dispatchTouchEvent(var1);
                        if (Math.abs(var3 - var4) > Math.abs(var2 - var5)) {
                           break label42;
                        }
                     } catch (Exception var10) {
                        boolean var16 = false;
                        return super.dispatchTouchEvent(var1);
                     }

                     var7 = false;
                  }

                  try {
                     this.isVertical = var7;
                     this.touchX = var1.getX();
                     this.touchY = var1.getY();
                  } catch (Exception var9) {
                     boolean var17 = false;
                  }

                  return super.dispatchTouchEvent(var1);
               }

               if (var6 != 3) {
                  return super.dispatchTouchEvent(var1);
               }
            }

            try {
               this.touchX = 0.0F;
               this.touchY = 0.0F;
               this.isVertical = false;
            } catch (Exception var11) {
               boolean var15 = false;
            }
         } else {
            try {
               this.touchX = var1.getX();
               this.touchY = var1.getY();
            } catch (Exception var12) {
               boolean var18 = false;
            }
         }

         return super.dispatchTouchEvent(var1);
      }
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.isReleasing = false;
   }

   protected void onFinishInflate() {
      super.onFinishInflate();
      this.viewPager = (ViewPager)this.getChildAt(0);
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      boolean var5 = this.dragHelper.shouldInterceptTouchEvent(var1);
      int var2 = var1.getPointerCount();
      boolean var4 = false;
      if (var2 > 1 && var1.getAction() == 2) {
         return false;
      } else if (this.isTopOrBottomEnd() && this.isVertical) {
         return true;
      } else {
         boolean var3 = var4;
         if (var5) {
            var3 = var4;
            if (this.isVertical) {
               var3 = true;
            }
         }

         return var3;
      }
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.maxOffset = this.getHeight() / 3;
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (var1.getPointerCount() > 1) {
         return false;
      } else {
         try {
            this.dragHelper.processTouchEvent(var1);
         } catch (Exception var2) {
         }

         return true;
      }
   }

   public void setOnDragChangeListener(OnDragChangeListener var1) {
      this.dragChangeListener = var1;
   }
}
