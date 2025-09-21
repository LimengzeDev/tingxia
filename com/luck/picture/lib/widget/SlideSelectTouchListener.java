package com.luck.picture.lib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnItemTouchListener;

public class SlideSelectTouchListener implements OnItemTouchListener {
   private boolean isActive;
   private int mAutoScrollDistance;
   private int mBottomBoundFrom;
   private int mBottomBoundTo;
   private int mEnd;
   private int mHeaderViewCount;
   private boolean mInBottomSpot;
   private boolean mInTopSpot;
   private int mLastEnd;
   private int mLastStart;
   private float mLastX;
   private float mLastY;
   private int mMaxScrollDistance;
   private RecyclerView mRecyclerView;
   private boolean mScrollAboveTopRegion;
   private boolean mScrollBelowTopRegion;
   private int mScrollDistance;
   private final Runnable mScrollRunnable = new Runnable(this) {
      final SlideSelectTouchListener this$0;

      {
         this.this$0 = var1;
      }

      @Override
      public void run() {
         if (this.this$0.mScroller != null && this.this$0.mScroller.computeScrollOffset()) {
            SlideSelectTouchListener var1 = this.this$0;
            var1.scrollBy(var1.mScrollDistance);
            ViewCompat.postOnAnimation(this.this$0.mRecyclerView, this.this$0.mScrollRunnable);
         }
      }
   };
   private OverScroller mScroller;
   private SlideSelectTouchListener.OnSlideSelectListener mSelectListener;
   private int mStart;
   private int mTopBoundFrom;
   private int mTopBoundTo;
   private int mTouchRegionBottomOffset;
   private int mTouchRegionTopOffset;

   public SlideSelectTouchListener() {
      this.mMaxScrollDistance = 16;
      this.mAutoScrollDistance = (int)(Resources.getSystem().getDisplayMetrics().density * 56.0F);
      this.mTouchRegionTopOffset = 0;
      this.mTouchRegionBottomOffset = 0;
      this.mScrollAboveTopRegion = true;
      this.mScrollBelowTopRegion = true;
      this.reset();
   }

   private void changeSelectedRange(RecyclerView var1, float var2, float var3) {
      View var5 = var1.findChildViewUnder(var2, var3);
      if (var5 != null) {
         int var4 = var1.getChildAdapterPosition(var5) - this.mHeaderViewCount;
         if (var4 != -1 && this.mEnd != var4) {
            this.mEnd = var4;
            this.notifySelectRangeChange();
         }
      }
   }

   private void changeSelectedRange(RecyclerView var1, MotionEvent var2) {
      this.changeSelectedRange(var1, var2.getX(), var2.getY());
   }

   private void initScroller(Context var1) {
      if (this.mScroller == null) {
         this.mScroller = new OverScroller(var1, new LinearInterpolator());
      }
   }

   private void notifySelectRangeChange() {
      if (this.mSelectListener != null) {
         int var1 = this.mStart;
         if (var1 != -1) {
            int var2 = this.mEnd;
            if (var2 != -1) {
               var2 = Math.min(var1, var2);
               var1 = Math.max(this.mStart, this.mEnd);
               if (var2 < 0) {
                  return;
               }

               int var3 = this.mLastStart;
               if (var3 != -1 && this.mLastEnd != -1) {
                  if (var2 > var3) {
                     this.mSelectListener.onSelectChange(var3, var2 - 1, false);
                  } else if (var2 < var3) {
                     this.mSelectListener.onSelectChange(var2, var3 - 1, true);
                  }

                  var3 = this.mLastEnd;
                  if (var1 > var3) {
                     this.mSelectListener.onSelectChange(var3 + 1, var1, true);
                  } else if (var1 < var3) {
                     this.mSelectListener.onSelectChange(var1 + 1, var3, false);
                  }
               } else if (var1 - var2 == 1) {
                  this.mSelectListener.onSelectChange(var2, var2, true);
               } else {
                  this.mSelectListener.onSelectChange(var2, var1, true);
               }

               this.mLastStart = var2;
               this.mLastEnd = var1;
            }
         }
      }
   }

   private void processAutoScroll(MotionEvent var1) {
      int var3 = (int)var1.getY();
      int var4 = this.mTopBoundFrom;
      if (var3 >= var4 && var3 <= this.mTopBoundTo) {
         this.mLastX = var1.getX();
         this.mLastY = var1.getY();
         var4 = this.mTopBoundTo;
         float var7 = (float)var4;
         int var5 = this.mTopBoundFrom;
         var7 = (var7 - (float)var5 - ((float)var3 - (float)var5)) / ((float)var4 - (float)var5);
         this.mScrollDistance = (int)((float)this.mMaxScrollDistance * var7 * -1.0F);
         if (!this.mInTopSpot) {
            this.mInTopSpot = true;
            this.startAutoScroll();
         }
      } else if (this.mScrollAboveTopRegion && var3 < var4) {
         this.mLastX = var1.getX();
         this.mLastY = var1.getY();
         this.mScrollDistance = this.mMaxScrollDistance * -1;
         if (!this.mInTopSpot) {
            this.mInTopSpot = true;
            this.startAutoScroll();
         }
      } else if (var3 >= this.mBottomBoundFrom && var3 <= this.mBottomBoundTo) {
         this.mLastX = var1.getX();
         this.mLastY = var1.getY();
         float var2 = (float)var3;
         var3 = this.mBottomBoundFrom;
         var2 = (var2 - (float)var3) / ((float)this.mBottomBoundTo - (float)var3);
         this.mScrollDistance = (int)((float)this.mMaxScrollDistance * var2);
         if (!this.mInBottomSpot) {
            this.mInBottomSpot = true;
            this.startAutoScroll();
         }
      } else if (this.mScrollBelowTopRegion && var3 > this.mBottomBoundTo) {
         this.mLastX = var1.getX();
         this.mLastY = var1.getY();
         this.mScrollDistance = this.mMaxScrollDistance;
         if (!this.mInTopSpot) {
            this.mInTopSpot = true;
            this.startAutoScroll();
         }
      } else {
         this.mInBottomSpot = false;
         this.mInTopSpot = false;
         this.mLastX = Float.MIN_VALUE;
         this.mLastY = Float.MIN_VALUE;
         this.stopAutoScroll();
      }
   }

   private void reset() {
      this.setActive(false);
      SlideSelectTouchListener.OnSlideSelectListener var1 = this.mSelectListener;
      if (var1 != null && var1 instanceof SlideSelectTouchListener.OnAdvancedSlideSelectListener) {
         ((SlideSelectTouchListener.OnAdvancedSlideSelectListener)var1).onSelectionFinished(this.mEnd);
      }

      this.mStart = -1;
      this.mEnd = -1;
      this.mLastStart = -1;
      this.mLastEnd = -1;
      this.mInTopSpot = false;
      this.mInBottomSpot = false;
      this.mLastX = Float.MIN_VALUE;
      this.mLastY = Float.MIN_VALUE;
      this.stopAutoScroll();
   }

   private void scrollBy(int var1) {
      if (var1 > 0) {
         var1 = Math.min(var1, this.mMaxScrollDistance);
      } else {
         var1 = Math.max(var1, -this.mMaxScrollDistance);
      }

      this.mRecyclerView.scrollBy(0, var1);
      float var2 = this.mLastX;
      if (var2 != Float.MIN_VALUE) {
         float var3 = this.mLastY;
         if (var3 != Float.MIN_VALUE) {
            this.changeSelectedRange(this.mRecyclerView, var2, var3);
         }
      }
   }

   public boolean onInterceptTouchEvent(RecyclerView var1, MotionEvent var2) {
      if (this.isActive && var1.getAdapter() != null && var1.getAdapter().getItemCount() != 0) {
         int var3 = var2.getAction();
         if (var3 == 0 || var3 == 5) {
            this.reset();
         }

         this.mRecyclerView = var1;
         var3 = var1.getHeight();
         int var5 = this.mTouchRegionTopOffset;
         this.mTopBoundFrom = var5;
         int var4 = this.mAutoScrollDistance;
         this.mTopBoundTo = var5 + var4;
         var5 = this.mTouchRegionBottomOffset;
         this.mBottomBoundFrom = var3 + var5 - var4;
         this.mBottomBoundTo = var3 + var5;
         return true;
      } else {
         return false;
      }
   }

   public void onRequestDisallowInterceptTouchEvent(boolean var1) {
   }

   public void onTouchEvent(RecyclerView var1, MotionEvent var2) {
      if (!this.isActive) {
         this.reset();
      } else {
         int var3 = var2.getAction();
         if (var3 != 1) {
            if (var3 == 2) {
               if (!this.mInTopSpot && !this.mInBottomSpot) {
                  this.changeSelectedRange(var1, var2);
               }

               this.processAutoScroll(var2);
               return;
            }

            if (var3 != 3 && var3 != 6) {
               return;
            }
         }

         this.reset();
      }
   }

   public void setActive(boolean var1) {
      this.isActive = var1;
   }

   public SlideSelectTouchListener setRecyclerViewHeaderCount(int var1) {
      this.mHeaderViewCount = var1;
      return this;
   }

   public void startAutoScroll() {
      RecyclerView var1 = this.mRecyclerView;
      if (var1 != null) {
         this.initScroller(var1.getContext());
         if (this.mScroller.isFinished()) {
            this.mRecyclerView.removeCallbacks(this.mScrollRunnable);
            OverScroller var2 = this.mScroller;
            var2.startScroll(0, var2.getCurrY(), 0, 5000, 100000);
            ViewCompat.postOnAnimation(this.mRecyclerView, this.mScrollRunnable);
         }
      }
   }

   public void startSlideSelection(int var1) {
      this.setActive(true);
      this.mStart = var1;
      this.mEnd = var1;
      this.mLastStart = var1;
      this.mLastEnd = var1;
      SlideSelectTouchListener.OnSlideSelectListener var2 = this.mSelectListener;
      if (var2 != null && var2 instanceof SlideSelectTouchListener.OnAdvancedSlideSelectListener) {
         ((SlideSelectTouchListener.OnAdvancedSlideSelectListener)var2).onSelectionStarted(var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void stopAutoScroll() {
      Exception var10000;
      label27: {
         OverScroller var1;
         try {
            var1 = this.mScroller;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var10001 = false;
            break label27;
         }

         if (var1 == null) {
            return;
         }

         try {
            if (!var1.isFinished()) {
               this.mRecyclerView.removeCallbacks(this.mScrollRunnable);
               this.mScroller.abortAnimation();
            }

            return;
         } catch (Exception var2) {
            var10000 = var2;
            boolean var5 = false;
         }
      }

      Exception var4 = var10000;
      var4.printStackTrace();
   }

   public SlideSelectTouchListener withBottomOffset(int var1) {
      this.mTouchRegionBottomOffset = var1;
      return this;
   }

   public SlideSelectTouchListener withMaxScrollDistance(int var1) {
      this.mMaxScrollDistance = var1;
      return this;
   }

   public SlideSelectTouchListener withScrollAboveTopRegion(boolean var1) {
      this.mScrollAboveTopRegion = var1;
      return this;
   }

   public SlideSelectTouchListener withScrollBelowTopRegion(boolean var1) {
      this.mScrollBelowTopRegion = var1;
      return this;
   }

   public SlideSelectTouchListener withSelectListener(SlideSelectTouchListener.OnSlideSelectListener var1) {
      this.mSelectListener = var1;
      return this;
   }

   public SlideSelectTouchListener withTopOffset(int var1) {
      this.mTouchRegionTopOffset = var1;
      return this;
   }

   public SlideSelectTouchListener withTouchRegion(int var1) {
      this.mAutoScrollDistance = var1;
      return this;
   }

   public interface OnAdvancedSlideSelectListener extends SlideSelectTouchListener.OnSlideSelectListener {
      void onSelectionFinished(int var1);

      void onSelectionStarted(int var1);
   }

   public interface OnSlideSelectListener {
      void onSelectChange(int var1, int var2, boolean var3);
   }
}
