package com.gyf.immersionbar;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.View;
import android.view.Window;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.FrameLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

class FitsKeyboard implements OnGlobalLayoutListener {
   private View mChildView;
   private View mContentView;
   private View mDecorView;
   private ImmersionBar mImmersionBar;
   private boolean mIsAddListener;
   private int mPaddingBottom;
   private int mPaddingLeft = 0;
   private int mPaddingRight;
   private int mPaddingTop = 0;
   private int mTempKeyboardHeight;
   private Window mWindow;

   FitsKeyboard(ImmersionBar var1) {
      this.mPaddingRight = 0;
      this.mPaddingBottom = 0;
      this.mImmersionBar = var1;
      Window var2 = var1.getWindow();
      this.mWindow = var2;
      View var8 = var2.getDecorView();
      this.mDecorView = var8;
      FrameLayout var9 = (FrameLayout)var8.findViewById(16908290);
      if (var1.isDialogFragment()) {
         Fragment var3 = var1.getSupportFragment();
         if (var3 != null) {
            this.mChildView = var3.getView();
         } else {
            android.app.Fragment var4 = var1.getFragment();
            if (var4 != null) {
               this.mChildView = var4.getView();
            }
         }
      } else {
         View var5 = var9.getChildAt(0);
         this.mChildView = var5;
         if (var5 != null && var5 instanceof DrawerLayout) {
            this.mChildView = ((DrawerLayout)var5).getChildAt(0);
         }
      }

      View var6 = this.mChildView;
      if (var6 != null) {
         this.mPaddingLeft = var6.getPaddingLeft();
         this.mPaddingTop = this.mChildView.getPaddingTop();
         this.mPaddingRight = this.mChildView.getPaddingRight();
         this.mPaddingBottom = this.mChildView.getPaddingBottom();
      }

      View var10 = this.mChildView;
      Object var7 = var9;
      if (var10 != null) {
         var7 = var10;
      }

      this.mContentView = (View)var7;
   }

   void cancel() {
      if (VERSION.SDK_INT >= 19 && this.mIsAddListener) {
         this.mDecorView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
         this.mIsAddListener = false;
      }
   }

   void disable() {
      if (VERSION.SDK_INT >= 19 && this.mIsAddListener) {
         if (this.mChildView != null) {
            this.mContentView.setPadding(this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom);
         } else {
            this.mContentView
               .setPadding(
                  this.mImmersionBar.getPaddingLeft(),
                  this.mImmersionBar.getPaddingTop(),
                  this.mImmersionBar.getPaddingRight(),
                  this.mImmersionBar.getPaddingBottom()
               );
         }
      }
   }

   void enable(int var1) {
      if (VERSION.SDK_INT >= 19) {
         this.mWindow.setSoftInputMode(var1);
         if (!this.mIsAddListener) {
            this.mDecorView.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.mIsAddListener = true;
         }
      }
   }

   public void onGlobalLayout() {
      ImmersionBar var10 = this.mImmersionBar;
      if (var10 != null && var10.getBarParams() != null && this.mImmersionBar.getBarParams().keyboardEnable) {
         BarConfig var16 = this.mImmersionBar.getBarConfig();
         int var3;
         if (var16.isNavigationAtBottom()) {
            var3 = var16.getNavigationBarHeight();
         } else {
            var3 = var16.getNavigationBarWidth();
         }

         Rect var11 = new Rect();
         this.mDecorView.getWindowVisibleDisplayFrame(var11);
         int var1 = this.mContentView.getHeight() - var11.bottom;
         if (var1 != this.mTempKeyboardHeight) {
            this.mTempKeyboardHeight = var1;
            boolean var9 = ImmersionBar.checkFitsSystemWindows(this.mWindow.getDecorView().findViewById(16908290));
            boolean var7 = true;
            boolean var6 = true;
            boolean var8 = true;
            byte var4 = 0;
            if (!var9) {
               if (this.mChildView != null) {
                  int var2 = var1;
                  if (this.mImmersionBar.getBarParams().isSupportActionBar) {
                     var2 = var1 + this.mImmersionBar.getActionBarHeight() + var16.getStatusBarHeight();
                  }

                  var1 = var2;
                  if (this.mImmersionBar.getBarParams().fits) {
                     var1 = var2 + var16.getStatusBarHeight();
                  }

                  if (var1 > var3) {
                     var2 = this.mPaddingBottom + var1;
                     var6 = var8;
                  } else {
                     var2 = 0;
                     var6 = false;
                  }

                  this.mContentView.setPadding(this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, var2);
               } else {
                  int var5 = this.mImmersionBar.getPaddingBottom();
                  int var15 = var1 - var3;
                  if (var15 > var3) {
                     var1 = var15 + var3;
                     var6 = var7;
                  } else {
                     var6 = false;
                     var1 = var5;
                  }

                  this.mContentView
                     .setPadding(this.mImmersionBar.getPaddingLeft(), this.mImmersionBar.getPaddingTop(), this.mImmersionBar.getPaddingRight(), var1);
                  var1 = var15;
               }
            } else {
               var1 -= var3;
               if (var1 <= var3) {
                  var6 = false;
               }
            }

            if (var1 < 0) {
               var1 = var4;
            }

            if (this.mImmersionBar.getBarParams().onKeyboardListener != null) {
               this.mImmersionBar.getBarParams().onKeyboardListener.onKeyboardChange(var6, var1);
            }

            if (!var6 && this.mImmersionBar.getBarParams().barHide != BarHide.FLAG_SHOW_BAR) {
               this.mImmersionBar.setBar();
            }

            if (!var6) {
               this.mImmersionBar.fitsParentBarKeyboard();
            }
         }
      }
   }

   void resetKeyboardHeight() {
      this.mTempKeyboardHeight = 0;
   }
}
