package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Build.VERSION;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

class ImmersionDelegate implements Runnable {
   private BarProperties mBarProperties;
   private ImmersionBar mImmersionBar;
   private int mNotchHeight;
   private OnBarListener mOnBarListener;

   ImmersionDelegate(Activity var1, Dialog var2) {
      if (this.mImmersionBar == null) {
         this.mImmersionBar = new ImmersionBar(var1, var2);
      }
   }

   ImmersionDelegate(Object var1) {
      if (var1 instanceof Activity) {
         if (this.mImmersionBar == null) {
            this.mImmersionBar = new ImmersionBar((Activity)var1);
         }
      } else if (var1 instanceof Fragment) {
         if (this.mImmersionBar == null) {
            if (var1 instanceof DialogFragment) {
               this.mImmersionBar = new ImmersionBar((DialogFragment)var1);
            } else {
               this.mImmersionBar = new ImmersionBar((Fragment)var1);
            }
         }
      } else if (var1 instanceof android.app.Fragment && this.mImmersionBar == null) {
         if (var1 instanceof android.app.DialogFragment) {
            this.mImmersionBar = new ImmersionBar((android.app.DialogFragment)var1);
         } else {
            this.mImmersionBar = new ImmersionBar((android.app.Fragment)var1);
         }
      }
   }

   private void barChanged(Configuration var1) {
      ImmersionBar var4 = this.mImmersionBar;
      if (var4 != null && var4.initialized() && VERSION.SDK_INT >= 19) {
         OnBarListener var6 = this.mImmersionBar.getBarParams().onBarListener;
         this.mOnBarListener = var6;
         if (var6 != null) {
            Activity var5 = this.mImmersionBar.getActivity();
            if (this.mBarProperties == null) {
               this.mBarProperties = new BarProperties();
            }

            BarProperties var7 = this.mBarProperties;
            boolean var3;
            if (var1.orientation == 1) {
               var3 = true;
            } else {
               var3 = false;
            }

            var7.setPortrait(var3);
            int var2 = var5.getWindowManager().getDefaultDisplay().getRotation();
            if (var2 == 1) {
               this.mBarProperties.setLandscapeLeft(true);
               this.mBarProperties.setLandscapeRight(false);
            } else if (var2 == 3) {
               this.mBarProperties.setLandscapeLeft(false);
               this.mBarProperties.setLandscapeRight(true);
            } else {
               this.mBarProperties.setLandscapeLeft(false);
               this.mBarProperties.setLandscapeRight(false);
            }

            var5.getWindow().getDecorView().post(this);
         }
      }
   }

   public ImmersionBar get() {
      return this.mImmersionBar;
   }

   void onActivityCreated(Configuration var1) {
      this.barChanged(var1);
   }

   void onConfigurationChanged(Configuration var1) {
      ImmersionBar var2 = this.mImmersionBar;
      if (var2 != null) {
         var2.onConfigurationChanged(var1);
         this.barChanged(var1);
      }
   }

   void onDestroy() {
      this.mBarProperties = null;
      this.mOnBarListener = null;
      ImmersionBar var1 = this.mImmersionBar;
      if (var1 != null) {
         var1.onDestroy();
         this.mImmersionBar = null;
      }
   }

   void onResume() {
      ImmersionBar var1 = this.mImmersionBar;
      if (var1 != null) {
         var1.onResume();
      }
   }

   @Override
   public void run() {
      ImmersionBar var3 = this.mImmersionBar;
      if (var3 != null && var3.getActivity() != null) {
         Activity var5 = this.mImmersionBar.getActivity();
         BarConfig var4 = new BarConfig(var5);
         this.mBarProperties.setStatusBarHeight(var4.getStatusBarHeight());
         this.mBarProperties.setNavigationBar(var4.hasNavigationBar());
         this.mBarProperties.setNavigationBarHeight(var4.getNavigationBarHeight());
         this.mBarProperties.setNavigationBarWidth(var4.getNavigationBarWidth());
         this.mBarProperties.setActionBarHeight(var4.getActionBarHeight());
         boolean var2 = NotchUtils.hasNotchScreen(var5);
         this.mBarProperties.setNotchScreen(var2);
         if (var2 && this.mNotchHeight == 0) {
            int var1 = NotchUtils.getNotchHeight(var5);
            this.mNotchHeight = var1;
            this.mBarProperties.setNotchHeight(var1);
         }

         this.mOnBarListener.onBarChange(this.mBarProperties);
      }
   }
}
