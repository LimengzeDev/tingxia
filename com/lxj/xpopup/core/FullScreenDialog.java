package com.lxj.xpopup.core;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager.LayoutParams;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.util.FuckRomUtils;
import com.lxj.xpopup.util.XPopupUtils;

public class FullScreenDialog extends Dialog {
   BasePopupView contentView;

   public FullScreenDialog(Context var1) {
      super(var1, R.style._XPopup_TransparentDialog);
   }

   private int getNavigationBarColor() {
      int var1;
      if (this.contentView.popupInfo.navigationBarColor == 0) {
         var1 = XPopup.getNavigationBarColor();
      } else {
         var1 = this.contentView.popupInfo.navigationBarColor;
      }

      return var1;
   }

   private String getResNameById(int var1) {
      try {
         return this.getContext().getResources().getResourceEntryName(var1);
      } catch (Exception var3) {
         return "";
      }
   }

   public void autoSetStatusBarMode() {
      if (!this.contentView.popupInfo.hasStatusBar) {
         ViewGroup var2 = (ViewGroup)this.getWindow().getDecorView();
         this.getWindow().getDecorView().setSystemUiVisibility(var2.getSystemUiVisibility() | 1284);
      }

      if (VERSION.SDK_INT >= 23) {
         View var4 = this.getWindow().getDecorView();
         int var1 = var4.getSystemUiVisibility();
         if (this.isActivityStatusBarLightMode()) {
            var1 |= 8192;
         } else {
            var1 &= -8193;
         }

         var4.setSystemUiVisibility(var1);
      }
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      if (this.isFuckVIVORoom()) {
         var1.setLocation(var1.getX(), var1.getY() + (float)XPopupUtils.getStatusBarHeight());
      }

      return super.dispatchTouchEvent(var1);
   }

   public void hideNavigationBar() {
      ViewGroup var4 = (ViewGroup)this.getWindow().getDecorView();
      int var2 = var4.getChildCount();

      for (int var1 = 0; var1 < var2; var1++) {
         View var5 = var4.getChildAt(var1);
         int var3 = var5.getId();
         if (var3 != -1 && "navigationBarBackground".equals(this.getResNameById(var3))) {
            var5.setVisibility(4);
         }
      }

      var4.setSystemUiVisibility(var4.getSystemUiVisibility() | 4610);
   }

   public boolean isActivityStatusBarLightMode() {
      int var1 = VERSION.SDK_INT;
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 23) {
         var2 = var3;
         if ((((Activity)this.contentView.getContext()).getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            var2 = true;
         }
      }

      return var2;
   }

   public boolean isFuckVIVORoom() {
      boolean var2 = Build.MODEL.contains("Y");
      boolean var3 = false;
      boolean var1;
      if (!var2 && !Build.MODEL.contains("y")) {
         var1 = false;
      } else {
         var1 = true;
      }

      var2 = var3;
      if (FuckRomUtils.isVivo()) {
         if (VERSION.SDK_INT != 26 && VERSION.SDK_INT != 27) {
            return var3;
         }

         var2 = var3;
         if (var1) {
            var2 = true;
         }
      }

      return var2;
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      if (this.getWindow() != null) {
         BasePopupView var3 = this.contentView;
         if (var3 != null && var3.popupInfo != null) {
            if (this.contentView.popupInfo.enableShowWhenAppBackground) {
               if (VERSION.SDK_INT >= 26) {
                  this.getWindow().setType(2038);
               } else {
                  this.getWindow().setType(2003);
               }
            }

            if (this.contentView.popupInfo.keepScreenOn) {
               this.getWindow().addFlags(128);
            }

            this.getWindow().setBackgroundDrawable(null);
            this.getWindow().getDecorView().setPadding(0, 0, 0, 0);
            this.getWindow().setFlags(16777216, 16777216);
            this.getWindow().setSoftInputMode(16);
            this.getWindow().getDecorView().setSystemUiVisibility(1280);
            this.getWindow().setLayout(-1, Math.max(XPopupUtils.getAppHeight(this.getContext()), XPopupUtils.getScreenHeight(this.getContext())));
            if (this.isFuckVIVORoom()) {
               this.getWindow().getDecorView().setTranslationY((float)(-XPopupUtils.getStatusBarHeight()));
            }

            if (VERSION.SDK_INT >= 19 && VERSION.SDK_INT < 21) {
               this.setWindowFlag(201326592, true);
            }

            if (VERSION.SDK_INT >= 21) {
               this.setWindowFlag(201326592, false);
               this.getWindow().setStatusBarColor(0);
               int var2 = this.getNavigationBarColor();
               if (var2 != 0) {
                  this.getWindow().setNavigationBarColor(var2);
               }

               this.getWindow().addFlags(Integer.MIN_VALUE);
            }

            if (VERSION.SDK_INT == 19) {
               this.getWindow().clearFlags(67108864);
            }

            if (!this.contentView.popupInfo.hasNavigationBar) {
               this.hideNavigationBar();
            }

            if (!this.contentView.popupInfo.isRequestFocus) {
               this.getWindow().setFlags(8, 8);
            }

            this.autoSetStatusBarMode();
            this.setContentView(this.contentView);
         }
      }
   }

   public FullScreenDialog setContent(BasePopupView var1) {
      if (var1.getParent() != null) {
         ((ViewGroup)var1.getParent()).removeView(var1);
      }

      this.contentView = var1;
      return this;
   }

   public void setWindowFlag(int var1, boolean var2) {
      LayoutParams var3 = this.getWindow().getAttributes();
      if (var2) {
         var3.flags |= var1;
      } else {
         var3.flags &= ~var1;
      }

      this.getWindow().setAttributes(var3);
   }
}
