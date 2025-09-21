package com.gyf.immersionbar;

import android.view.View;
import java.util.HashMap;
import java.util.Map;

public class BarParams implements Cloneable {
   public float autoNavigationBarDarkModeAlpha;
   public boolean autoNavigationBarDarkModeEnable;
   public float autoStatusBarDarkModeAlpha;
   public boolean autoStatusBarDarkModeEnable;
   public boolean barEnable;
   public BarHide barHide;
   public float contentAlpha;
   public int contentColor;
   public int contentColorTransform;
   public int defaultNavigationBarColor;
   public boolean fits;
   public boolean fitsLayoutOverlapEnable;
   public int flymeOSStatusBarFontColor;
   public int flymeOSStatusBarFontTempColor;
   public boolean fullScreen;
   public boolean hideNavigationBar;
   public boolean isSupportActionBar;
   public boolean keyboardEnable;
   public int keyboardMode;
   public float navigationBarAlpha;
   public int navigationBarColor;
   public int navigationBarColorTransform;
   public boolean navigationBarDarkIcon;
   public boolean navigationBarEnable;
   public float navigationBarTempAlpha;
   public boolean navigationBarWithEMUI3Enable;
   public boolean navigationBarWithKitkatEnable;
   OnBarListener onBarListener;
   OnKeyboardListener onKeyboardListener;
   OnNavigationBarListener onNavigationBarListener;
   public float statusBarAlpha;
   public int statusBarColor = 0;
   public boolean statusBarColorEnabled;
   public int statusBarColorTransform;
   public boolean statusBarDarkFont;
   public float statusBarTempAlpha;
   public View statusBarView;
   public View titleBarView;
   public float viewAlpha;
   Map<View, Map<Integer, Integer>> viewMap;

   public BarParams() {
      this.navigationBarColor = -16777216;
      this.defaultNavigationBarColor = -16777216;
      this.statusBarAlpha = 0.0F;
      this.statusBarTempAlpha = 0.0F;
      this.navigationBarAlpha = 0.0F;
      this.navigationBarTempAlpha = 0.0F;
      this.fullScreen = false;
      this.hideNavigationBar = false;
      this.barHide = BarHide.FLAG_SHOW_BAR;
      this.statusBarDarkFont = false;
      this.navigationBarDarkIcon = false;
      this.autoStatusBarDarkModeEnable = false;
      this.autoNavigationBarDarkModeEnable = false;
      this.autoStatusBarDarkModeAlpha = 0.0F;
      this.autoNavigationBarDarkModeAlpha = 0.0F;
      this.statusBarColorEnabled = true;
      this.statusBarColorTransform = -16777216;
      this.navigationBarColorTransform = -16777216;
      this.viewMap = new HashMap<>();
      this.viewAlpha = 0.0F;
      this.contentColor = 0;
      this.contentColorTransform = -16777216;
      this.contentAlpha = 0.0F;
      this.fits = false;
      this.fitsLayoutOverlapEnable = true;
      this.isSupportActionBar = false;
      this.keyboardEnable = false;
      this.keyboardMode = 18;
      this.navigationBarEnable = true;
      this.navigationBarWithKitkatEnable = true;
      this.navigationBarWithEMUI3Enable = true;
      this.barEnable = true;
   }

   protected BarParams clone() {
      BarParams var1;
      try {
         var1 = (BarParams)super.clone();
      } catch (CloneNotSupportedException var2) {
         var1 = null;
      }

      return var1;
   }
}
