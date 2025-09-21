package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.customview.widget.ViewDragHelper.Callback;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.animator.ShadowBgAnimator;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.XPopupUtils;

public class PopupDrawerLayout extends FrameLayout {
   ShadowBgAnimator bgAnimator;
   Callback callback;
   boolean canChildScrollLeft;
   float downX;
   float downY;
   ViewDragHelper dragHelper;
   public boolean enableDrag;
   public boolean enableShadow;
   float fraction;
   boolean hasLayout;
   public boolean isDismissOnTouchOutside;
   public boolean isDrawStatusBarShadow;
   boolean isIntercept;
   boolean isToLeft;
   private PopupDrawerLayout.OnCloseListener listener;
   View mChild;
   View placeHolder;
   public PopupPosition position;
   LayoutStatus status = null;
   float ty;
   float x;
   float y;

   public PopupDrawerLayout(Context var1) {
      this(var1, null);
   }

   public PopupDrawerLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public PopupDrawerLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.position = PopupPosition.Left;
      this.isDrawStatusBarShadow = false;
      this.fraction = 0.0F;
      this.enableShadow = true;
      this.enableDrag = true;
      this.hasLayout = false;
      this.isIntercept = false;
      Callback var4 = new Callback(this) {
         final PopupDrawerLayout this$0;

         {
            this.this$0 = var1;
         }

         private void calcFraction(int var1, int var2) {
            if (this.this$0.position == PopupPosition.Left) {
               PopupDrawerLayout var5 = this.this$0;
               var5.fraction = (float)(var5.mChild.getMeasuredWidth() + var1) * 1.0F / (float)this.this$0.mChild.getMeasuredWidth();
               if (var1 == -this.this$0.mChild.getMeasuredWidth() && this.this$0.listener != null && this.this$0.status != LayoutStatus.Close) {
                  this.this$0.status = LayoutStatus.Close;
                  this.this$0.listener.onClose();
               }
            } else if (this.this$0.position == PopupPosition.Right) {
               PopupDrawerLayout var6 = this.this$0;
               var6.fraction = (float)(var6.getMeasuredWidth() - var1) * 1.0F / (float)this.this$0.mChild.getMeasuredWidth();
               if (var1 == this.this$0.getMeasuredWidth() && this.this$0.listener != null && this.this$0.status != LayoutStatus.Close) {
                  this.this$0.status = LayoutStatus.Close;
                  this.this$0.listener.onClose();
               }
            }

            if (this.this$0.enableShadow) {
               PopupDrawerLayout var7 = this.this$0;
               var7.setBackgroundColor(var7.bgAnimator.calculateBgColor(this.this$0.fraction));
            }

            if (this.this$0.listener != null) {
               PopupDrawerLayout.OnCloseListener var8 = this.this$0.listener;
               float var3 = this.this$0.fraction;
               boolean var4;
               if (var2 < 0) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               var8.onDrag(var1, var3, var4);
               if (this.this$0.fraction == 1.0F && this.this$0.status != LayoutStatus.Open) {
                  this.this$0.status = LayoutStatus.Open;
                  this.this$0.listener.onOpen();
               }
            }
         }

         public int clampViewPositionHorizontal(View var1, int var2, int var3) {
            return var1 == this.this$0.placeHolder ? var2 : this.this$0.fixLeft(var2);
         }

         public int getViewHorizontalDragRange(View var1) {
            return 1;
         }

         public void onViewPositionChanged(View var1, int var2, int var3, int var4, int var5) {
            super.onViewPositionChanged(var1, var2, var3, var4, var5);
            if (var1 == this.this$0.placeHolder) {
               this.this$0.placeHolder.layout(0, 0, this.this$0.placeHolder.getMeasuredWidth(), this.this$0.placeHolder.getMeasuredHeight());
               PopupDrawerLayout var6 = this.this$0;
               var2 = var6.fixLeft(var6.mChild.getLeft() + var4);
               this.this$0.mChild.layout(var2, this.this$0.mChild.getTop(), this.this$0.mChild.getMeasuredWidth() + var2, this.this$0.mChild.getBottom());
               this.calcFraction(var2, var4);
            } else {
               this.calcFraction(var2, var4);
            }
         }

         public void onViewReleased(View var1, float var2, float var3) {
            super.onViewReleased(var1, var2, var3);
            if (var1 == this.this$0.placeHolder && var2 == 0.0F) {
               if (this.this$0.isDismissOnTouchOutside) {
                  this.this$0.close();
               }
            } else if (var1 == this.this$0.mChild && this.this$0.isToLeft && !this.this$0.canChildScrollLeft && var2 < -500.0F) {
               this.this$0.close();
            } else {
               int var7;
               label41:
               if (this.this$0.position == PopupPosition.Left) {
                  if (var2 < -1000.0F) {
                     var7 = this.this$0.mChild.getMeasuredWidth();
                  } else {
                     var7 = -this.this$0.mChild.getMeasuredWidth() / 2;
                     if (this.this$0.mChild.getLeft() >= var7) {
                        var7 = 0;
                        break label41;
                     }

                     var7 = this.this$0.mChild.getMeasuredWidth();
                  }

                  var7 = -var7;
               } else if (var2 > 1000.0F) {
                  var7 = this.this$0.getMeasuredWidth();
               } else {
                  var7 = this.this$0.getMeasuredWidth();
                  int var5 = this.this$0.mChild.getMeasuredWidth() / 2;
                  if (var1.getLeft() < var7 - var5) {
                     var7 = this.this$0.getMeasuredWidth() - this.this$0.mChild.getMeasuredWidth();
                  } else {
                     var7 = this.this$0.getMeasuredWidth();
                  }
               }

               this.this$0.dragHelper.smoothSlideViewTo(this.this$0.mChild, var7, var1.getTop());
               ViewCompat.postInvalidateOnAnimation(this.this$0);
            }
         }

         public boolean tryCaptureView(View var1, int var2) {
            ViewDragHelper var4 = this.this$0.dragHelper;
            boolean var3 = true;
            if (var4.continueSettling(true) || this.this$0.status == LayoutStatus.Close) {
               var3 = false;
            }

            return var3;
         }
      };
      this.callback = var4;
      this.isDismissOnTouchOutside = true;
      this.dragHelper = ViewDragHelper.create(this, var4);
   }

   private boolean canScroll(ViewGroup var1, float var2, float var3) {
      return this.canScroll(var1, var2, var3, 0);
   }

   private boolean canScroll(ViewGroup var1, float var2, float var3, int var4) {
      boolean var6 = false;
      boolean var7 = false;

      for (int var5 = 0; var5 < var1.getChildCount(); var5++) {
         View var8 = var1.getChildAt(var5);
         int[] var9 = new int[2];
         var8.getLocationInWindow(var9);
         if (XPopupUtils.isInRect(var2, var3, new Rect(var9[0], var9[1], var9[0] + var8.getWidth(), var9[1] + var8.getHeight())) && var8 instanceof ViewGroup) {
            if (var8 instanceof ViewPager) {
               ViewPager var11 = (ViewPager)var8;
               if (var4 != 0) {
                  return var11.canScrollHorizontally(var4);
               }

               if (!var11.canScrollHorizontally(-1) && !var11.canScrollHorizontally(1)) {
                  return var7;
               }

               return true;
            }

            if (var8 instanceof HorizontalScrollView) {
               HorizontalScrollView var10 = (HorizontalScrollView)var8;
               if (var4 != 0) {
                  return var10.canScrollHorizontally(var4);
               }

               if (var10.canScrollHorizontally(-1) || var10.canScrollHorizontally(1)) {
                  var6 = true;
               }

               return var6;
            }

            return this.canScroll((ViewGroup)var8, var2, var3, var4);
         }
      }

      return false;
   }

   private int fixLeft(int var1) {
      int var2;
      if (this.position == PopupPosition.Left) {
         int var3 = var1;
         if (var1 < -this.mChild.getMeasuredWidth()) {
            var3 = -this.mChild.getMeasuredWidth();
         }

         var2 = var3;
         if (var3 > 0) {
            var2 = 0;
         }
      } else {
         var2 = var1;
         if (this.position == PopupPosition.Right) {
            int var4 = var1;
            if (var1 < this.getMeasuredWidth() - this.mChild.getMeasuredWidth()) {
               var4 = this.getMeasuredWidth() - this.mChild.getMeasuredWidth();
            }

            var2 = var4;
            if (var4 > this.getMeasuredWidth()) {
               var2 = this.getMeasuredWidth();
            }
         }
      }

      return var2;
   }

   public void close() {
      this.post(new Runnable(this) {
         final PopupDrawerLayout this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.dragHelper.abort();
            ViewDragHelper var3 = this.this$0.dragHelper;
            View var2 = this.this$0.mChild;
            int var1;
            if (this.this$0.position == PopupPosition.Left) {
               var1 = -this.this$0.mChild.getMeasuredWidth();
            } else {
               var1 = this.this$0.getMeasuredWidth();
            }

            var3.smoothSlideViewTo(var2, var1, 0);
            ViewCompat.postInvalidateOnAnimation(this.this$0);
         }
      });
   }

   public void computeScroll() {
      super.computeScroll();
      if (this.dragHelper.continueSettling(true)) {
         ViewCompat.postInvalidateOnAnimation(this);
      }
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.ty = this.getTranslationY();
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
   }

   protected void onFinishInflate() {
      super.onFinishInflate();
      this.placeHolder = this.getChildAt(0);
      this.mChild = this.getChildAt(1);
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      if (!this.enableDrag) {
         return super.onInterceptTouchEvent(var1);
      } else if (!this.dragHelper.continueSettling(true) && this.status != LayoutStatus.Close) {
         boolean var4;
         if (var1.getX() < this.x) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.isToLeft = var4;
         this.x = var1.getX();
         this.y = var1.getY();
         int var3 = var1.getAction();
         label42:
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 == 2) {
                  float var2 = Math.abs(this.x - this.downX);
                  if (Math.abs(this.y - this.downY) > var2) {
                     return false;
                  }
                  break label42;
               }

               if (var3 != 3) {
                  break label42;
               }
            }

            this.x = 0.0F;
            this.y = 0.0F;
         } else {
            this.downX = var1.getX();
            this.downY = var1.getY();
         }

         this.canChildScrollLeft = this.canScroll(this, var1.getX(), var1.getY(), 1);
         var4 = this.dragHelper.shouldInterceptTouchEvent(var1);
         this.isIntercept = var4;
         if (this.isToLeft && !this.canChildScrollLeft) {
            return var4;
         } else {
            return !this.canScroll(this, var1.getX(), var1.getY()) ? this.isIntercept : super.onInterceptTouchEvent(var1);
         }
      } else {
         return true;
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      this.placeHolder.layout(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight());
      if (!this.hasLayout) {
         if (this.position == PopupPosition.Left) {
            View var6 = this.mChild;
            var6.layout(-var6.getMeasuredWidth(), 0, 0, this.getMeasuredHeight());
         } else {
            this.mChild.layout(this.getMeasuredWidth(), 0, this.getMeasuredWidth() + this.mChild.getMeasuredWidth(), this.getMeasuredHeight());
         }

         this.hasLayout = true;
      } else {
         View var7 = this.mChild;
         var7.layout(var7.getLeft(), this.mChild.getTop(), this.mChild.getRight(), this.mChild.getMeasuredHeight());
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (!this.enableDrag) {
         return super.onTouchEvent(var1);
      } else if (this.dragHelper.continueSettling(true)) {
         return true;
      } else {
         this.dragHelper.processTouchEvent(var1);
         return true;
      }
   }

   public void open() {
      this.post(new Runnable(this) {
         final PopupDrawerLayout this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            ViewDragHelper var3 = this.this$0.dragHelper;
            View var2 = this.this$0.mChild;
            int var1;
            if (this.this$0.position == PopupPosition.Left) {
               var1 = 0;
            } else {
               var1 = this.this$0.mChild.getLeft() - this.this$0.mChild.getMeasuredWidth();
            }

            var3.smoothSlideViewTo(var2, var1, 0);
            ViewCompat.postInvalidateOnAnimation(this.this$0);
         }
      });
   }

   public void setBgAnimator(ShadowBgAnimator var1) {
      this.bgAnimator = var1;
   }

   public void setDrawerPosition(PopupPosition var1) {
      this.position = var1;
   }

   public void setOnCloseListener(PopupDrawerLayout.OnCloseListener var1) {
      this.listener = var1;
   }

   public interface OnCloseListener {
      void onClose();

      void onDrag(int var1, float var2, boolean var3);

      void onOpen();
   }
}
