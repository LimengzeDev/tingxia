package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ViewCompat;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.util.XPopupUtils;

public class SmartDragLayout extends LinearLayout implements NestedScrollingParent {
   private View child;
   boolean dismissOnTouchOutside;
   int duration;
   boolean enableDrag = true;
   boolean isScrollUp;
   boolean isThreeDrag;
   boolean isUserClose;
   int lastHeight;
   private SmartDragLayout.OnCloseListener listener;
   int maxY;
   int minY;
   OverScroller scroller;
   LayoutStatus status;
   float touchX;
   float touchY;
   VelocityTracker tracker;

   public SmartDragLayout(Context var1) {
      this(var1, null);
   }

   public SmartDragLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public SmartDragLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.dismissOnTouchOutside = true;
      this.isUserClose = false;
      this.isThreeDrag = false;
      this.status = LayoutStatus.Close;
      this.duration = 400;
      if (this.enableDrag) {
         this.scroller = new OverScroller(var1);
      }
   }

   private void finishScroll() {
      if (this.enableDrag) {
         int var4;
         if (this.isScrollUp) {
            var4 = this.maxY - this.minY;
         } else {
            var4 = (this.maxY - this.minY) * 2;
         }

         var4 /= 3;
         if (this.getScrollY() > var4) {
            var4 = this.maxY;
         } else {
            var4 = this.minY;
         }

         var4 -= this.getScrollY();
         if (this.isThreeDrag) {
            var4 = this.maxY / 3;
            float var1 = (float)this.getScrollY();
            float var3 = (float)var4;
            float var2 = 2.5F * var3;
            int var5;
            if (var1 > var2) {
               var4 = this.maxY;
               var5 = this.getScrollY();
            } else if ((float)this.getScrollY() <= var2 && (float)this.getScrollY() > var3 * 1.5F) {
               var4 *= 2;
               var5 = this.getScrollY();
            } else if (this.getScrollY() > var4) {
               var5 = this.getScrollY();
            } else {
               var4 = this.minY;
               var5 = this.getScrollY();
            }

            var4 -= var5;
         }

         this.scroller.startScroll(this.getScrollX(), this.getScrollY(), 0, var4, this.duration);
         ViewCompat.postInvalidateOnAnimation(this);
      }
   }

   public void close() {
      this.isUserClose = true;
      this.post(new Runnable(this) {
         final SmartDragLayout this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.scroller.abortAnimation();
            SmartDragLayout var1 = this.this$0;
            var1.smoothScroll(var1.minY - this.this$0.getScrollY(), false);
            this.this$0.status = LayoutStatus.Closing;
         }
      });
   }

   public void computeScroll() {
      super.computeScroll();
      if (this.scroller.computeScrollOffset()) {
         this.scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
         ViewCompat.postInvalidateOnAnimation(this);
      }
   }

   public void dismissOnTouchOutside(boolean var1) {
      this.dismissOnTouchOutside = var1;
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      this.isUserClose = true;
      return super.dispatchTouchEvent(var1);
   }

   public void enableDrag(boolean var1) {
      this.enableDrag = var1;
   }

   public int getNestedScrollAxes() {
      return 2;
   }

   public void isThreeDrag(boolean var1) {
      this.isThreeDrag = var1;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.isScrollUp = false;
      this.isUserClose = false;
      this.setTranslationY(0.0F);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      this.maxY = this.child.getMeasuredHeight();
      this.minY = 0;
      var2 = this.getMeasuredWidth() / 2 - this.child.getMeasuredWidth() / 2;
      this.child.layout(var2, this.getMeasuredHeight(), this.child.getMeasuredWidth() + var2, this.getMeasuredHeight() + this.maxY);
      if (this.status == LayoutStatus.Open) {
         if (this.isThreeDrag) {
            this.scrollTo(this.getScrollX(), this.getScrollY() - (this.lastHeight - this.maxY));
         } else {
            this.scrollTo(this.getScrollX(), this.getScrollY() - (this.lastHeight - this.maxY));
         }
      }

      this.lastHeight = this.maxY;
   }

   public boolean onNestedFling(View var1, float var2, float var3, boolean var4) {
      boolean var5;
      if (this.getScrollY() > this.minY && this.getScrollY() < this.maxY) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5 && var3 < -1500.0F && !this.isThreeDrag) {
         this.close();
      }

      return false;
   }

   public boolean onNestedPreFling(View var1, float var2, float var3) {
      return false;
   }

   public void onNestedPreScroll(View var1, int var2, int var3, int[] var4) {
      if (var3 > 0) {
         var2 = this.getScrollY() + var3;
         if (var2 < this.maxY) {
            var4[1] = var3;
         }

         this.scrollTo(this.getScrollX(), var2);
      }
   }

   public void onNestedScroll(View var1, int var2, int var3, int var4, int var5) {
      this.scrollTo(this.getScrollX(), this.getScrollY() + var5);
   }

   public void onNestedScrollAccepted(View var1, View var2, int var3) {
      this.scroller.abortAnimation();
   }

   public boolean onStartNestedScroll(View var1, View var2, int var3) {
      boolean var4;
      if (var3 == 2 && this.enableDrag) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public void onStopNestedScroll(View var1) {
      this.finishScroll();
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if ((!this.enableDrag || !this.scroller.computeScrollOffset()) && this.status != LayoutStatus.Close) {
         int var2 = var1.getAction();
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 == 2) {
                  if (this.enableDrag) {
                     VelocityTracker var6 = this.tracker;
                     if (var6 != null) {
                        var6.addMovement(var1);
                        this.tracker.computeCurrentVelocity(1000);
                        var2 = (int)(var1.getY() - this.touchY);
                        this.scrollTo(this.getScrollX(), this.getScrollY() - var2);
                        this.touchY = var1.getY();
                        return true;
                     }
                  }

                  return true;
               }

               if (var2 != 3) {
                  return true;
               }
            }

            Rect var3 = new Rect();
            this.child.getGlobalVisibleRect(var3);
            if (!XPopupUtils.isInRect(var1.getRawX(), var1.getRawY(), var3)
               && this.dismissOnTouchOutside
               && (float)Math.sqrt(Math.pow((double)(var1.getX() - this.touchX), 2.0) + Math.pow((double)(var1.getY() - this.touchY), 2.0))
                  < (float)ViewConfiguration.get(this.getContext()).getScaledTouchSlop()) {
               this.performClick();
            }

            if (this.enableDrag) {
               VelocityTracker var4 = this.tracker;
               if (var4 != null) {
                  if (var4.getYVelocity() > 1500.0F && !this.isThreeDrag) {
                     this.close();
                  } else {
                     this.finishScroll();
                  }

                  this.tracker = null;
               }
            }
         } else {
            if (this.enableDrag) {
               VelocityTracker var7 = this.tracker;
               if (var7 != null) {
                  var7.clear();
               }

               this.tracker = VelocityTracker.obtain();
            }

            this.touchX = var1.getX();
            this.touchY = var1.getY();
         }

         return true;
      } else {
         this.touchX = 0.0F;
         this.touchY = 0.0F;
         return true;
      }
   }

   public void onViewAdded(View var1) {
      super.onViewAdded(var1);
      this.child = var1;
   }

   public void open() {
      this.post(new Runnable(this) {
         final SmartDragLayout this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            int var2 = this.this$0.maxY - this.this$0.getScrollY();
            SmartDragLayout var3 = this.this$0;
            int var1 = var2;
            if (var3.enableDrag) {
               var1 = var2;
               if (this.this$0.isThreeDrag) {
                  var1 = var2 / 3;
               }
            }

            var3.smoothScroll(var1, true);
            this.this$0.status = LayoutStatus.Opening;
         }
      });
   }

   public void scrollTo(int var1, int var2) {
      int var5 = this.maxY;
      int var4 = var2;
      if (var2 > var5) {
         var4 = var5;
      }

      int var6 = this.minY;
      var2 = var4;
      if (var4 < var6) {
         var2 = var6;
      }

      float var3 = (float)(var2 - var6) * 1.0F / (float)(var5 - var6);
      boolean var7;
      if (var2 > this.getScrollY()) {
         var7 = true;
      } else {
         var7 = false;
      }

      this.isScrollUp = var7;
      if (this.listener != null) {
         if (this.isUserClose && var3 == 0.0F && this.status != LayoutStatus.Close) {
            this.status = LayoutStatus.Close;
            this.listener.onClose();
         } else if (var3 == 1.0F && this.status != LayoutStatus.Open) {
            this.status = LayoutStatus.Open;
            this.listener.onOpen();
         }

         this.listener.onDrag(var2, var3, this.isScrollUp);
      }

      super.scrollTo(var1, var2);
   }

   public void setDuration(int var1) {
      this.duration = var1;
   }

   public void setOnCloseListener(SmartDragLayout.OnCloseListener var1) {
      this.listener = var1;
   }

   public void smoothScroll(int var1, boolean var2) {
      this.post(new Runnable(this, var1, var2) {
         final SmartDragLayout this$0;
         final int val$dy;
         final boolean val$isOpen;

         {
            this.this$0 = var1;
            this.val$dy = var2;
            this.val$isOpen = var3;
         }

         @Override
         public void run() {
            OverScroller var5 = this.this$0.scroller;
            int var3 = this.this$0.getScrollX();
            int var4 = this.this$0.getScrollY();
            int var2 = this.val$dy;
            float var1;
            if (this.val$isOpen) {
               var1 = (float)this.this$0.duration;
            } else {
               var1 = (float)this.this$0.duration * 0.8F;
            }

            var5.startScroll(var3, var4, 0, var2, (int)var1);
            ViewCompat.postInvalidateOnAnimation(this.this$0);
         }
      });
   }

   public interface OnCloseListener {
      void onClose();

      void onDrag(int var1, float var2, boolean var3);

      void onOpen();
   }
}
