package com.lxj.xpopup.core;

import android.graphics.PointF;
import android.view.View;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.enums.PopupType;
import com.lxj.xpopup.interfaces.XPopupCallback;

public class PopupInfo {
   public int animationDuration;
   public View atView;
   public Boolean autoDismiss;
   public boolean autoFocusEditText;
   public Boolean autoOpenSoftInput;
   public float borderRadius;
   public PopupAnimator customAnimator;
   public Boolean enableDrag;
   public boolean enableShowWhenAppBackground;
   public Boolean hasBlurBg;
   public Boolean hasNavigationBar;
   public Boolean hasShadowBg;
   public Boolean hasStatusBar;
   public Boolean hasStatusBarShadow;
   public boolean isCenterHorizontal;
   public boolean isClickThrough;
   public boolean isDarkTheme;
   public boolean isDestroyOnDismiss;
   public Boolean isDismissOnBackPressed;
   public Boolean isDismissOnTouchOutside;
   public Boolean isMoveUpToKeyboard;
   public boolean isRequestFocus;
   public boolean isThreeDrag;
   public boolean isViewMode;
   public boolean keepScreenOn;
   public int maxHeight;
   public int maxWidth;
   public int navigationBarColor;
   public int offsetX;
   public int offsetY;
   public PopupAnimation popupAnimation;
   public int popupHeight;
   public PopupPosition popupPosition;
   public PopupType popupType = null;
   public int popupWidth;
   public boolean positionByWindowCenter;
   public int shadowBgColor;
   public int statusBarBgColor;
   public PointF touchPoint;
   public View watchView;
   public XPopupCallback xPopupCallback;

   public PopupInfo() {
      Boolean var1 = true;
      this.isDismissOnBackPressed = var1;
      this.isDismissOnTouchOutside = var1;
      this.autoDismiss = var1;
      this.hasShadowBg = var1;
      Boolean var2 = false;
      this.hasBlurBg = var2;
      this.atView = null;
      this.watchView = null;
      this.popupAnimation = null;
      this.customAnimator = null;
      this.touchPoint = null;
      this.borderRadius = 15.0F;
      this.autoOpenSoftInput = var2;
      this.isMoveUpToKeyboard = var1;
      this.popupPosition = null;
      this.hasStatusBarShadow = var2;
      this.hasStatusBar = var1;
      this.hasNavigationBar = var1;
      this.navigationBarColor = 0;
      this.enableDrag = var1;
      this.isCenterHorizontal = false;
      this.isRequestFocus = true;
      this.autoFocusEditText = true;
      this.isClickThrough = false;
      this.isDarkTheme = false;
      this.enableShowWhenAppBackground = false;
      this.isThreeDrag = false;
      this.isDestroyOnDismiss = false;
      this.positionByWindowCenter = false;
      this.isViewMode = false;
      this.keepScreenOn = false;
      this.shadowBgColor = 0;
      this.animationDuration = -1;
      this.statusBarBgColor = 0;
   }

   public View getAtView() {
      return this.atView;
   }
}
