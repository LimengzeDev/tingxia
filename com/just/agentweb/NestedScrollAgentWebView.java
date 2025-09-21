package com.just.agentweb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;

public class NestedScrollAgentWebView extends AgentWebView implements NestedScrollingChild {
   private NestedScrollingChildHelper mChildHelper;
   private int mLastMotionY;
   private int mNestedYOffset;
   private final int[] mScrollConsumed;
   private final int[] mScrollOffset = new int[2];

   public NestedScrollAgentWebView(Context var1) {
      super(var1);
      this.mScrollConsumed = new int[2];
      this.init();
   }

   public NestedScrollAgentWebView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mScrollConsumed = new int[2];
      this.init();
   }

   private void init() {
      this.mChildHelper = new NestedScrollingChildHelper(this);
      this.setNestedScrollingEnabled(true);
   }

   public boolean dispatchNestedFling(float var1, float var2, boolean var3) {
      return this.mChildHelper.dispatchNestedFling(var1, var2, var3);
   }

   public boolean dispatchNestedPreFling(float var1, float var2) {
      return this.mChildHelper.dispatchNestedPreFling(var1, var2);
   }

   public boolean dispatchNestedPreScroll(int var1, int var2, int[] var3, int[] var4) {
      return this.mChildHelper.dispatchNestedPreScroll(var1, var2, var3, var4);
   }

   public boolean dispatchNestedScroll(int var1, int var2, int var3, int var4, int[] var5) {
      return this.mChildHelper.dispatchNestedScroll(var1, var2, var3, var4, var5);
   }

   public boolean hasNestedScrollingParent() {
      return this.mChildHelper.hasNestedScrollingParent();
   }

   public boolean isNestedScrollingEnabled() {
      return this.mChildHelper.isNestedScrollingEnabled();
   }

   public boolean onTouchEvent(MotionEvent var1) {
      MotionEvent var6 = MotionEvent.obtain(var1);
      int var2 = MotionEventCompat.getActionMasked(var1);
      boolean var5 = false;
      if (var2 == 0) {
         this.mNestedYOffset = 0;
      }

      int var4 = (int)var1.getY();
      var1.offsetLocation(0.0F, (float)this.mNestedYOffset);
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               int var3 = this.mLastMotionY - var4;
               var2 = var3;
               if (this.dispatchNestedPreScroll(0, var3, this.mScrollConsumed, this.mScrollOffset)) {
                  var2 = var3 - this.mScrollConsumed[1];
                  var6.offsetLocation(0.0F, (float)this.mScrollOffset[1]);
                  this.mNestedYOffset = this.mNestedYOffset + this.mScrollOffset[1];
               }

               this.mLastMotionY = var4 - this.mScrollOffset[1];
               var3 = this.getScrollY();
               var3 = Math.max(0, var3 + var2) - var3;
               if (this.dispatchNestedScroll(0, var3, 0, var2 - var3, this.mScrollOffset)) {
                  var2 = this.mLastMotionY;
                  int[] var7 = this.mScrollOffset;
                  this.mLastMotionY = var2 - var7[1];
                  var6.offsetLocation(0.0F, (float)var7[1]);
                  this.mNestedYOffset = this.mNestedYOffset + this.mScrollOffset[1];
               }

               var5 = super.onTouchEvent(var6);
               var6.recycle();
               return var5;
            }

            if (var2 != 3 && var2 != 5) {
               return var5;
            }
         }

         this.stopNestedScroll();
      } else {
         this.mLastMotionY = var4;
         this.startNestedScroll(2);
      }

      return super.onTouchEvent(var1);
   }

   public void setNestedScrollingEnabled(boolean var1) {
      this.mChildHelper.setNestedScrollingEnabled(var1);
   }

   public boolean startNestedScroll(int var1) {
      return this.mChildHelper.startNestedScroll(var1);
   }

   public void stopNestedScroll() {
      this.mChildHelper.stopNestedScroll();
   }
}
