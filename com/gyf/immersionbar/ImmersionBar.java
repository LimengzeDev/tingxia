package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.WindowInsets.Type;
import android.view.WindowManager.LayoutParams;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class ImmersionBar implements ImmersionCallback {
   private int mActionBarHeight;
   private final Activity mActivity;
   private BarConfig mBarConfig;
   private BarParams mBarParams;
   private ViewGroup mContentView;
   private ViewGroup mDecorView;
   private Dialog mDialog;
   private FitsKeyboard mFitsKeyboard;
   private int mFitsStatusBarType;
   private Fragment mFragment;
   private boolean mInitialized;
   private boolean mIsActionBarBelowLOLLIPOP;
   private boolean mIsDialog;
   private boolean mIsDialogFragment;
   private boolean mIsFragment = false;
   private boolean mKeyboardTempEnable;
   private int mNavigationBarHeight;
   private int mNavigationBarWidth;
   private int mPaddingBottom;
   private int mPaddingLeft;
   private int mPaddingRight;
   private int mPaddingTop;
   private ImmersionBar mParentBar;
   private androidx.fragment.app.Fragment mSupportFragment;
   private final Map<String, BarParams> mTagMap;
   private Window mWindow;

   ImmersionBar(Activity var1) {
      this.mIsDialogFragment = false;
      this.mIsDialog = false;
      this.mNavigationBarHeight = 0;
      this.mNavigationBarWidth = 0;
      this.mActionBarHeight = 0;
      this.mFitsKeyboard = null;
      this.mTagMap = new HashMap<>();
      this.mFitsStatusBarType = 0;
      this.mInitialized = false;
      this.mIsActionBarBelowLOLLIPOP = false;
      this.mKeyboardTempEnable = false;
      this.mPaddingLeft = 0;
      this.mPaddingTop = 0;
      this.mPaddingRight = 0;
      this.mPaddingBottom = 0;
      this.mActivity = var1;
      this.initCommonParameter(var1.getWindow());
   }

   ImmersionBar(Activity var1, Dialog var2) {
      this.mIsDialogFragment = false;
      this.mIsDialog = false;
      this.mNavigationBarHeight = 0;
      this.mNavigationBarWidth = 0;
      this.mActionBarHeight = 0;
      this.mFitsKeyboard = null;
      this.mTagMap = new HashMap<>();
      this.mFitsStatusBarType = 0;
      this.mInitialized = false;
      this.mIsActionBarBelowLOLLIPOP = false;
      this.mKeyboardTempEnable = false;
      this.mPaddingLeft = 0;
      this.mPaddingTop = 0;
      this.mPaddingRight = 0;
      this.mPaddingBottom = 0;
      this.mIsDialog = true;
      this.mActivity = var1;
      this.mDialog = var2;
      this.checkInitWithActivity();
      this.initCommonParameter(this.mDialog.getWindow());
   }

   ImmersionBar(DialogFragment var1) {
      this.mIsDialogFragment = false;
      this.mIsDialog = false;
      this.mNavigationBarHeight = 0;
      this.mNavigationBarWidth = 0;
      this.mActionBarHeight = 0;
      this.mFitsKeyboard = null;
      this.mTagMap = new HashMap<>();
      this.mFitsStatusBarType = 0;
      this.mInitialized = false;
      this.mIsActionBarBelowLOLLIPOP = false;
      this.mKeyboardTempEnable = false;
      this.mPaddingLeft = 0;
      this.mPaddingTop = 0;
      this.mPaddingRight = 0;
      this.mPaddingBottom = 0;
      this.mIsDialog = true;
      this.mIsDialogFragment = true;
      this.mActivity = var1.getActivity();
      this.mFragment = var1;
      this.mDialog = var1.getDialog();
      this.checkInitWithActivity();
      this.initCommonParameter(this.mDialog.getWindow());
   }

   ImmersionBar(Fragment var1) {
      this.mIsDialogFragment = false;
      this.mIsDialog = false;
      this.mNavigationBarHeight = 0;
      this.mNavigationBarWidth = 0;
      this.mActionBarHeight = 0;
      this.mFitsKeyboard = null;
      this.mTagMap = new HashMap<>();
      this.mFitsStatusBarType = 0;
      this.mInitialized = false;
      this.mIsActionBarBelowLOLLIPOP = false;
      this.mKeyboardTempEnable = false;
      this.mPaddingLeft = 0;
      this.mPaddingTop = 0;
      this.mPaddingRight = 0;
      this.mPaddingBottom = 0;
      this.mIsFragment = true;
      Activity var2 = var1.getActivity();
      this.mActivity = var2;
      this.mFragment = var1;
      this.checkInitWithActivity();
      this.initCommonParameter(var2.getWindow());
   }

   ImmersionBar(androidx.fragment.app.DialogFragment var1) {
      this.mIsDialogFragment = false;
      this.mIsDialog = false;
      this.mNavigationBarHeight = 0;
      this.mNavigationBarWidth = 0;
      this.mActionBarHeight = 0;
      this.mFitsKeyboard = null;
      this.mTagMap = new HashMap<>();
      this.mFitsStatusBarType = 0;
      this.mInitialized = false;
      this.mIsActionBarBelowLOLLIPOP = false;
      this.mKeyboardTempEnable = false;
      this.mPaddingLeft = 0;
      this.mPaddingTop = 0;
      this.mPaddingRight = 0;
      this.mPaddingBottom = 0;
      this.mIsDialog = true;
      this.mIsDialogFragment = true;
      this.mActivity = var1.getActivity();
      this.mSupportFragment = var1;
      this.mDialog = var1.getDialog();
      this.checkInitWithActivity();
      this.initCommonParameter(this.mDialog.getWindow());
   }

   ImmersionBar(androidx.fragment.app.Fragment var1) {
      this.mIsDialogFragment = false;
      this.mIsDialog = false;
      this.mNavigationBarHeight = 0;
      this.mNavigationBarWidth = 0;
      this.mActionBarHeight = 0;
      this.mFitsKeyboard = null;
      this.mTagMap = new HashMap<>();
      this.mFitsStatusBarType = 0;
      this.mInitialized = false;
      this.mIsActionBarBelowLOLLIPOP = false;
      this.mKeyboardTempEnable = false;
      this.mPaddingLeft = 0;
      this.mPaddingTop = 0;
      this.mPaddingRight = 0;
      this.mPaddingBottom = 0;
      this.mIsFragment = true;
      FragmentActivity var2 = var1.getActivity();
      this.mActivity = var2;
      this.mSupportFragment = var1;
      this.checkInitWithActivity();
      this.initCommonParameter(var2.getWindow());
   }

   private void adjustDarkModeParams() {
      int var1 = ColorUtils.blendARGB(this.mBarParams.statusBarColor, this.mBarParams.statusBarColorTransform, this.mBarParams.statusBarAlpha);
      boolean var2 = this.mBarParams.autoStatusBarDarkModeEnable;
      boolean var3 = true;
      if (var2 && var1 != 0) {
         if (var1 > -4539718) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.statusBarDarkFont(var2, this.mBarParams.autoStatusBarDarkModeAlpha);
      }

      var1 = ColorUtils.blendARGB(this.mBarParams.navigationBarColor, this.mBarParams.navigationBarColorTransform, this.mBarParams.navigationBarAlpha);
      if (this.mBarParams.autoNavigationBarDarkModeEnable && var1 != 0) {
         if (var1 > -4539718) {
            var2 = var3;
         } else {
            var2 = false;
         }

         this.navigationBarDarkIcon(var2, this.mBarParams.autoNavigationBarDarkModeAlpha);
      }
   }

   private void cancelListener() {
      if (this.mActivity != null) {
         FitsKeyboard var1 = this.mFitsKeyboard;
         if (var1 != null) {
            var1.cancel();
            this.mFitsKeyboard = null;
         }

         EMUI3NavigationBarObserver.getInstance().removeOnNavigationBarListener(this);
         NavigationBarObserver.getInstance().removeOnNavigationBarListener(this.mBarParams.onNavigationBarListener);
      }
   }

   public static boolean checkFitsSystemWindows(View var0) {
      if (var0 == null) {
         return false;
      } else if (var0.getFitsSystemWindows()) {
         return true;
      } else {
         if (var0 instanceof ViewGroup) {
            ViewGroup var4 = (ViewGroup)var0;
            int var2 = var4.getChildCount();

            for (int var1 = 0; var1 < var2; var1++) {
               View var3 = var4.getChildAt(var1);
               if (var3 instanceof DrawerLayout && checkFitsSystemWindows(var3)) {
                  return true;
               }

               if (var3.getFitsSystemWindows()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private void checkInitWithActivity() {
      if (this.mParentBar == null) {
         this.mParentBar = with(this.mActivity);
      }

      ImmersionBar var1 = this.mParentBar;
      if (var1 != null && !var1.mInitialized) {
         var1.init();
      }
   }

   public static void destroy(Activity var0, Dialog var1) {
      getRetriever().destroy(var0, var1, false);
   }

   public static void destroy(Activity var0, Dialog var1, boolean var2) {
      getRetriever().destroy(var0, var1, var2);
   }

   public static void destroy(Fragment var0) {
      getRetriever().destroy(var0, false);
   }

   public static void destroy(Fragment var0, boolean var1) {
      getRetriever().destroy(var0, var1);
   }

   public static void destroy(androidx.fragment.app.Fragment var0) {
      getRetriever().destroy(var0, false);
   }

   public static void destroy(androidx.fragment.app.Fragment var0, boolean var1) {
      getRetriever().destroy(var0, var1);
   }

   private void fitsKeyboard() {
      if (VERSION.SDK_INT >= 19) {
         if (!this.mIsFragment) {
            if (this.mBarParams.keyboardEnable) {
               if (this.mFitsKeyboard == null) {
                  this.mFitsKeyboard = new FitsKeyboard(this);
               }

               this.mFitsKeyboard.enable(this.mBarParams.keyboardMode);
            } else {
               FitsKeyboard var1 = this.mFitsKeyboard;
               if (var1 != null) {
                  var1.disable();
               }
            }
         } else {
            ImmersionBar var2 = this.mParentBar;
            if (var2 != null) {
               if (var2.mBarParams.keyboardEnable) {
                  var2 = this.mParentBar;
                  if (var2.mFitsKeyboard == null) {
                     var2.mFitsKeyboard = new FitsKeyboard(var2);
                  }

                  var2 = this.mParentBar;
                  var2.mFitsKeyboard.enable(var2.mBarParams.keyboardMode);
               } else {
                  FitsKeyboard var5 = this.mParentBar.mFitsKeyboard;
                  if (var5 != null) {
                     var5.disable();
                  }
               }
            }
         }
      }
   }

   private void fitsLayoutOverlap() {
      int var1;
      if (this.mBarParams.fitsLayoutOverlapEnable) {
         var1 = this.mBarConfig.getStatusBarHeight();
      } else {
         var1 = 0;
      }

      int var2 = this.mFitsStatusBarType;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               setStatusBarView(this.mActivity, var1, this.mBarParams.statusBarView);
            }
         } else {
            setTitleBarMarginTop(this.mActivity, var1, this.mBarParams.titleBarView);
         }
      } else {
         setTitleBar(this.mActivity, var1, this.mBarParams.titleBarView);
      }
   }

   private void fitsNotchScreen() {
      if (VERSION.SDK_INT >= 28 && !this.mInitialized) {
         try {
            LayoutParams var1 = this.mWindow.getAttributes();
            var1.layoutInDisplayCutoutMode = 1;
            this.mWindow.setAttributes(var1);
         } catch (Exception var2) {
         }
      }
   }

   private void fitsWindows() {
      if (VERSION.SDK_INT >= 19) {
         if (VERSION.SDK_INT >= 21 && !OSUtils.isEMUI3_x()) {
            this.fitsWindowsAboveLOLLIPOP();
         } else {
            this.fitsWindowsBelowLOLLIPOP();
         }

         this.fitsLayoutOverlap();
      }
   }

   private void fitsWindowsAboveLOLLIPOP() {
      if (checkFitsSystemWindows(this.mDecorView.findViewById(16908290))) {
         this.setPadding(0, 0, 0, 0);
      } else {
         int var1;
         if (this.mBarParams.fits && this.mFitsStatusBarType == 4) {
            var1 = this.mBarConfig.getStatusBarHeight();
         } else {
            var1 = 0;
         }

         if (this.mBarParams.isSupportActionBar) {
            var1 = this.mBarConfig.getStatusBarHeight() + this.mActionBarHeight;
         }

         this.setPadding(0, var1, 0, 0);
      }
   }

   private void fitsWindowsBelowLOLLIPOP() {
      if (this.mBarParams.isSupportActionBar) {
         this.mIsActionBarBelowLOLLIPOP = true;
         this.mContentView.post(this);
      } else {
         this.mIsActionBarBelowLOLLIPOP = false;
         this.postFitsWindowsBelowLOLLIPOP();
      }
   }

   private void fitsWindowsEMUI() {
      View var1 = this.mDecorView.findViewById(Constants.IMMERSION_NAVIGATION_BAR_VIEW_ID);
      if (!this.mBarParams.navigationBarEnable || !this.mBarParams.navigationBarWithKitkatEnable) {
         EMUI3NavigationBarObserver.getInstance().removeOnNavigationBarListener(this);
         var1.setVisibility(8);
      } else if (var1 != null) {
         EMUI3NavigationBarObserver.getInstance().addOnNavigationBarListener(this);
         EMUI3NavigationBarObserver.getInstance().register(this.mActivity.getApplication());
      }
   }

   private void fitsWindowsKITKAT() {
      if (checkFitsSystemWindows(this.mDecorView.findViewById(16908290))) {
         this.setPadding(0, 0, 0, 0);
      } else {
         int var1;
         if (this.mBarParams.fits && this.mFitsStatusBarType == 4) {
            var1 = this.mBarConfig.getStatusBarHeight();
         } else {
            var1 = 0;
         }

         int var3 = var1;
         if (this.mBarParams.isSupportActionBar) {
            var3 = this.mBarConfig.getStatusBarHeight() + this.mActionBarHeight;
         }

         int var4;
         label61: {
            if (this.mBarConfig.hasNavigationBar() && this.mBarParams.navigationBarEnable && this.mBarParams.navigationBarWithKitkatEnable) {
               int var2;
               label41: {
                  if (!this.mBarParams.fullScreen) {
                     if (this.mBarConfig.isNavigationAtBottom()) {
                        var2 = this.mBarConfig.getNavigationBarHeight();
                        var1 = 0;
                        break label41;
                     }

                     var1 = this.mBarConfig.getNavigationBarWidth();
                  } else {
                     var1 = 0;
                  }

                  var2 = 0;
               }

               if (!this.mBarParams.hideNavigationBar) {
                  var4 = var2;
                  if (!this.mBarConfig.isNavigationAtBottom()) {
                     var1 = this.mBarConfig.getNavigationBarWidth();
                     var4 = var2;
                  }
                  break label61;
               }

               if (!this.mBarConfig.isNavigationAtBottom()) {
                  var1 = 0;
                  var4 = var2;
                  break label61;
               }
            } else {
               var1 = 0;
            }

            var4 = 0;
         }

         this.setPadding(0, var3, var1, var4);
      }
   }

   public static int getActionBarHeight(Activity var0) {
      return new BarConfig(var0).getActionBarHeight();
   }

   public static int getActionBarHeight(Fragment var0) {
      return var0.getActivity() == null ? 0 : getActionBarHeight(var0.getActivity());
   }

   public static int getActionBarHeight(androidx.fragment.app.Fragment var0) {
      return var0.getActivity() == null ? 0 : getActionBarHeight(var0.getActivity());
   }

   public static int getNavigationBarHeight(Activity var0) {
      return new BarConfig(var0).getNavigationBarHeight();
   }

   public static int getNavigationBarHeight(Fragment var0) {
      return var0.getActivity() == null ? 0 : getNavigationBarHeight(var0.getActivity());
   }

   public static int getNavigationBarHeight(Context var0) {
      GestureUtils.GestureBean var1 = GestureUtils.getGestureBean(var0);
      return var1.isGesture && !var1.checkNavigation ? 0 : BarConfig.getNavigationBarHeightInternal(var0);
   }

   public static int getNavigationBarHeight(androidx.fragment.app.Fragment var0) {
      return var0.getActivity() == null ? 0 : getNavigationBarHeight(var0.getActivity());
   }

   public static int getNavigationBarWidth(Activity var0) {
      return new BarConfig(var0).getNavigationBarWidth();
   }

   public static int getNavigationBarWidth(Fragment var0) {
      return var0.getActivity() == null ? 0 : getNavigationBarWidth(var0.getActivity());
   }

   public static int getNavigationBarWidth(Context var0) {
      GestureUtils.GestureBean var1 = GestureUtils.getGestureBean(var0);
      return var1.isGesture && !var1.checkNavigation ? 0 : BarConfig.getNavigationBarWidthInternal(var0);
   }

   public static int getNavigationBarWidth(androidx.fragment.app.Fragment var0) {
      return var0.getActivity() == null ? 0 : getNavigationBarWidth(var0.getActivity());
   }

   public static int getNotchHeight(Activity var0) {
      return NotchUtils.getNotchHeight(var0);
   }

   public static int getNotchHeight(Fragment var0) {
      return var0.getActivity() == null ? 0 : getNotchHeight(var0.getActivity());
   }

   public static int getNotchHeight(androidx.fragment.app.Fragment var0) {
      return var0.getActivity() == null ? 0 : getNotchHeight(var0.getActivity());
   }

   public static void getNotchHeight(Activity var0, NotchCallback var1) {
      NotchUtils.getNotchHeight(var0, var1);
   }

   public static void getNotchHeight(Fragment var0, NotchCallback var1) {
      if (var0.getActivity() != null) {
         getNotchHeight(var0.getActivity(), var1);
      }
   }

   public static void getNotchHeight(androidx.fragment.app.Fragment var0, NotchCallback var1) {
      if (var0.getActivity() != null) {
         getNotchHeight(var0.getActivity(), var1);
      }
   }

   private static RequestManagerRetriever getRetriever() {
      return RequestManagerRetriever.getInstance();
   }

   public static int getStatusBarHeight(Activity var0) {
      return new BarConfig(var0).getStatusBarHeight();
   }

   public static int getStatusBarHeight(Fragment var0) {
      return var0.getActivity() == null ? 0 : getStatusBarHeight(var0.getActivity());
   }

   public static int getStatusBarHeight(Context var0) {
      return BarConfig.getInternalDimensionSize(var0, "status_bar_height");
   }

   public static int getStatusBarHeight(androidx.fragment.app.Fragment var0) {
      return var0.getActivity() == null ? 0 : getStatusBarHeight(var0.getActivity());
   }

   public static boolean hasNavigationBar(Activity var0) {
      return new BarConfig(var0).hasNavigationBar();
   }

   public static boolean hasNavigationBar(Fragment var0) {
      return var0.getActivity() == null ? false : hasNavigationBar(var0.getActivity());
   }

   public static boolean hasNavigationBar(Context var0) {
      boolean var1;
      if (getNavigationBarHeight(var0) > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean hasNavigationBar(androidx.fragment.app.Fragment var0) {
      return var0.getActivity() == null ? false : hasNavigationBar(var0.getActivity());
   }

   public static boolean hasNotchScreen(Activity var0) {
      return NotchUtils.hasNotchScreen(var0);
   }

   public static boolean hasNotchScreen(Fragment var0) {
      return var0.getActivity() == null ? false : hasNotchScreen(var0.getActivity());
   }

   public static boolean hasNotchScreen(View var0) {
      return NotchUtils.hasNotchScreen(var0);
   }

   public static boolean hasNotchScreen(androidx.fragment.app.Fragment var0) {
      return var0.getActivity() == null ? false : hasNotchScreen(var0.getActivity());
   }

   private void hideBarAboveR() {
      if (VERSION.SDK_INT >= 30) {
         WindowInsetsController var2 = this.mContentView.getWindowInsetsController();
         if (var2 != null) {
            int var1 = <unrepresentable>.$SwitchMap$com$gyf$immersionbar$BarHide[this.mBarParams.barHide.ordinal()];
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 != 3) {
                     if (var1 == 4) {
                        var2.show(Type.statusBars());
                        var2.show(Type.navigationBars());
                     }
                  } else {
                     var2.hide(Type.navigationBars());
                  }
               } else {
                  var2.hide(Type.statusBars());
               }
            } else {
               var2.hide(Type.statusBars());
               var2.hide(Type.navigationBars());
            }

            var2.setSystemBarsBehavior(2);
         }
      }
   }

   private int hideBarBelowR(int var1) {
      if (VERSION.SDK_INT >= 30) {
         return var1;
      } else {
         int var2 = var1;
         if (VERSION.SDK_INT >= 16) {
            var2 = <unrepresentable>.$SwitchMap$com$gyf$immersionbar$BarHide[this.mBarParams.barHide.ordinal()];
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        var2 = var1;
                     } else {
                        var2 = var1 | 0;
                     }
                  } else {
                     var2 = var1 | 514;
                  }
               } else {
                  var2 = var1 | 1028;
               }
            } else {
               var2 = var1 | 518;
            }
         }

         return var2 | 4096;
      }
   }

   public static void hideStatusBar(Window var0) {
      var0.setFlags(1024, 1024);
   }

   private int initBarAboveLOLLIPOP(int var1) {
      if (!this.mInitialized) {
         this.mBarParams.defaultNavigationBarColor = this.mWindow.getNavigationBarColor();
      }

      int var2 = var1 | 1024;
      var1 = var2;
      if (this.mBarParams.fullScreen) {
         var1 = var2;
         if (this.mBarParams.navigationBarEnable) {
            var1 = var2 | 512;
         }
      }

      this.mWindow.clearFlags(67108864);
      if (this.mBarConfig.hasNavigationBar()) {
         this.mWindow.clearFlags(134217728);
      }

      this.mWindow.addFlags(Integer.MIN_VALUE);
      if (this.mBarParams.statusBarColorEnabled) {
         if (VERSION.SDK_INT >= 29) {
            this.mWindow.setStatusBarContrastEnforced(false);
         }

         this.mWindow
            .setStatusBarColor(ColorUtils.blendARGB(this.mBarParams.statusBarColor, this.mBarParams.statusBarColorTransform, this.mBarParams.statusBarAlpha));
      } else {
         this.mWindow.setStatusBarColor(ColorUtils.blendARGB(this.mBarParams.statusBarColor, 0, this.mBarParams.statusBarAlpha));
      }

      if (this.mBarParams.navigationBarEnable) {
         if (VERSION.SDK_INT >= 29) {
            this.mWindow.setNavigationBarContrastEnforced(false);
         }

         this.mWindow
            .setNavigationBarColor(
               ColorUtils.blendARGB(this.mBarParams.navigationBarColor, this.mBarParams.navigationBarColorTransform, this.mBarParams.navigationBarAlpha)
            );
      } else {
         this.mWindow.setNavigationBarColor(this.mBarParams.defaultNavigationBarColor);
      }

      return var1;
   }

   private void initBarBelowLOLLIPOP() {
      this.mWindow.addFlags(67108864);
      this.setupStatusBarView();
      if (this.mBarConfig.hasNavigationBar() || OSUtils.isEMUI3_x()) {
         if (this.mBarParams.navigationBarEnable && this.mBarParams.navigationBarWithKitkatEnable) {
            this.mWindow.addFlags(134217728);
         } else {
            this.mWindow.clearFlags(134217728);
         }

         if (this.mNavigationBarHeight == 0) {
            this.mNavigationBarHeight = this.mBarConfig.getNavigationBarHeight();
         }

         if (this.mNavigationBarWidth == 0) {
            this.mNavigationBarWidth = this.mBarConfig.getNavigationBarWidth();
         }

         this.setupNavBarView();
      }
   }

   private void initCommonParameter(Window var1) {
      this.mWindow = var1;
      this.mBarParams = new BarParams();
      ViewGroup var2 = (ViewGroup)this.mWindow.getDecorView();
      this.mDecorView = var2;
      this.mContentView = (ViewGroup)var2.findViewById(16908290);
   }

   private static boolean isEmpty(String var0) {
      boolean var1;
      if (var0 != null && var0.trim().length() != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isGesture(Fragment var0) {
      Context var1;
      if (VERSION.SDK_INT >= 23) {
         var1 = var0.getContext();
      } else {
         var1 = null;
      }

      return var1 == null ? false : isGesture(var1);
   }

   public static boolean isGesture(Context var0) {
      return GestureUtils.getGestureBean(var0).isGesture;
   }

   public static boolean isGesture(androidx.fragment.app.Fragment var0) {
      Context var1 = var0.getContext();
      return var1 == null ? false : isGesture(var1);
   }

   public static boolean isNavigationAtBottom(Activity var0) {
      return new BarConfig(var0).isNavigationAtBottom();
   }

   public static boolean isNavigationAtBottom(Fragment var0) {
      return var0.getActivity() == null ? false : isNavigationAtBottom(var0.getActivity());
   }

   public static boolean isNavigationAtBottom(androidx.fragment.app.Fragment var0) {
      return var0.getActivity() == null ? false : isNavigationAtBottom(var0.getActivity());
   }

   public static boolean isSupportNavigationIconDark() {
      boolean var0;
      if (!OSUtils.isMIUI6Later() && VERSION.SDK_INT < 26) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   public static boolean isSupportStatusBarDarkFont() {
      boolean var0;
      if (!OSUtils.isMIUI6Later() && !OSUtils.isFlymeOS4Later() && VERSION.SDK_INT < 23) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   private void postFitsWindowsBelowLOLLIPOP() {
      this.fitsWindowsKITKAT();
      if (!this.mIsFragment && OSUtils.isEMUI3_x()) {
         this.fitsWindowsEMUI();
      }
   }

   private void setBarDarkFontAboveR() {
      if (VERSION.SDK_INT >= 30) {
         this.setStatusBarDarkFontAboveR();
         this.setNavigationIconDarkAboveR();
      }
   }

   public static void setFitsSystemWindows(Activity var0) {
      setFitsSystemWindows(var0, true);
   }

   public static void setFitsSystemWindows(Activity var0, boolean var1) {
      if (var0 != null) {
         setFitsSystemWindows(((ViewGroup)var0.findViewById(16908290)).getChildAt(0), var1);
      }
   }

   public static void setFitsSystemWindows(Fragment var0) {
      if (var0 != null) {
         setFitsSystemWindows(var0.getActivity());
      }
   }

   public static void setFitsSystemWindows(Fragment var0, boolean var1) {
      if (var0 != null) {
         setFitsSystemWindows(var0.getActivity(), var1);
      }
   }

   private static void setFitsSystemWindows(View var0, boolean var1) {
      if (var0 != null) {
         if (var0 instanceof ViewGroup) {
            ViewGroup var2 = (ViewGroup)var0;
            if (var2 instanceof DrawerLayout) {
               setFitsSystemWindows(var2.getChildAt(0), var1);
            } else {
               var2.setFitsSystemWindows(var1);
               var2.setClipToPadding(true);
            }
         } else {
            var0.setFitsSystemWindows(var1);
         }
      }
   }

   public static void setFitsSystemWindows(androidx.fragment.app.Fragment var0) {
      if (var0 != null) {
         setFitsSystemWindows(var0.getActivity());
      }
   }

   public static void setFitsSystemWindows(androidx.fragment.app.Fragment var0, boolean var1) {
      if (var0 != null) {
         setFitsSystemWindows(var0.getActivity(), var1);
      }
   }

   private int setNavigationIconDark(int var1) {
      int var2 = var1;
      if (VERSION.SDK_INT >= 26) {
         var2 = var1;
         if (this.mBarParams.navigationBarDarkIcon) {
            var2 = var1 | 16;
         }
      }

      return var2;
   }

   private void setNavigationIconDarkAboveR() {
      WindowInsetsController var1 = this.mContentView.getWindowInsetsController();
      if (this.mBarParams.navigationBarDarkIcon) {
         var1.setSystemBarsAppearance(16, 16);
      } else {
         var1.setSystemBarsAppearance(0, 16);
      }
   }

   private void setPadding(int var1, int var2, int var3, int var4) {
      ViewGroup var5 = this.mContentView;
      if (var5 != null) {
         var5.setPadding(var1, var2, var3, var4);
      }

      this.mPaddingLeft = var1;
      this.mPaddingTop = var2;
      this.mPaddingRight = var3;
      this.mPaddingBottom = var4;
   }

   private void setSpecialBarDarkMode() {
      if (OSUtils.isMIUI6Later()) {
         SpecialBarFontUtils.setMIUIBarDark(this.mWindow, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.mBarParams.statusBarDarkFont);
         if (this.mBarParams.navigationBarEnable) {
            SpecialBarFontUtils.setMIUIBarDark(this.mWindow, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", this.mBarParams.navigationBarDarkIcon);
         }
      }

      if (OSUtils.isFlymeOS4Later()) {
         if (this.mBarParams.flymeOSStatusBarFontColor != 0) {
            SpecialBarFontUtils.setStatusBarDarkIcon(this.mActivity, this.mBarParams.flymeOSStatusBarFontColor);
         } else {
            SpecialBarFontUtils.setStatusBarDarkIcon(this.mActivity, this.mBarParams.statusBarDarkFont);
         }
      }
   }

   private int setStatusBarDarkFont(int var1) {
      int var2 = var1;
      if (VERSION.SDK_INT >= 23) {
         var2 = var1;
         if (this.mBarParams.statusBarDarkFont) {
            var2 = var1 | 8192;
         }
      }

      return var2;
   }

   private void setStatusBarDarkFontAboveR() {
      WindowInsetsController var1 = this.mContentView.getWindowInsetsController();
      if (this.mBarParams.statusBarDarkFont) {
         if (this.mWindow != null) {
            this.unsetSystemUiFlag(8192);
         }

         var1.setSystemBarsAppearance(8, 8);
      } else {
         var1.setSystemBarsAppearance(0, 8);
      }
   }

   public static void setStatusBarView(Activity var0, int var1, View... var2) {
      if (VERSION.SDK_INT >= 19) {
         if (var0 == null) {
            return;
         }

         int var3 = var1;
         if (var1 < 0) {
            var3 = 0;
         }

         for (View var6 : var2) {
            if (var6 != null) {
               Integer var5 = (Integer)var6.getTag(R.id.immersion_fits_layout_overlap);
               Integer var7 = var5;
               if (var5 == null) {
                  var7 = 0;
               }

               if (var7 != var3) {
                  var6.setTag(R.id.immersion_fits_layout_overlap, var3);
                  android.view.ViewGroup.LayoutParams var10 = var6.getLayoutParams();
                  android.view.ViewGroup.LayoutParams var8 = var10;
                  if (var10 == null) {
                     var8 = new android.view.ViewGroup.LayoutParams(-1, 0);
                  }

                  var8.height = var3;
                  var6.setLayoutParams(var8);
               }
            }
         }
      }
   }

   public static void setStatusBarView(Activity var0, View... var1) {
      setStatusBarView(var0, getStatusBarHeight(var0), var1);
   }

   public static void setStatusBarView(Fragment var0, int var1, View... var2) {
      if (var0 != null) {
         setStatusBarView(var0.getActivity(), var1, var2);
      }
   }

   public static void setStatusBarView(Fragment var0, View... var1) {
      if (var0 != null) {
         setStatusBarView(var0.getActivity(), var1);
      }
   }

   public static void setStatusBarView(androidx.fragment.app.Fragment var0, int var1, View... var2) {
      if (var0 != null) {
         setStatusBarView(var0.getActivity(), var1, var2);
      }
   }

   public static void setStatusBarView(androidx.fragment.app.Fragment var0, View... var1) {
      if (var0 != null) {
         setStatusBarView(var0.getActivity(), var1);
      }
   }

   public static void setTitleBar(Activity var0, int var1, View... var2) {
      if (VERSION.SDK_INT >= 19) {
         if (var0 == null) {
            return;
         }

         int var3 = var1;
         if (var1 < 0) {
            var3 = 0;
         }

         for (View var7 : var2) {
            if (var7 != null) {
               Integer var5 = (Integer)var7.getTag(R.id.immersion_fits_layout_overlap);
               Integer var8 = var5;
               if (var5 == null) {
                  var8 = 0;
               }

               if (var8 != var3) {
                  var7.setTag(R.id.immersion_fits_layout_overlap, var3);
                  android.view.ViewGroup.LayoutParams var6 = var7.getLayoutParams();
                  android.view.ViewGroup.LayoutParams var10 = var6;
                  if (var6 == null) {
                     var10 = new android.view.ViewGroup.LayoutParams(-1, -2);
                  }

                  if (var10.height != -2 && var10.height != -1) {
                     var10.height = var10.height + (var3 - var8);
                     var7.setPadding(var7.getPaddingLeft(), var7.getPaddingTop() + var3 - var8, var7.getPaddingRight(), var7.getPaddingBottom());
                     var7.setLayoutParams(var10);
                  } else {
                     var7.post(
                        new Runnable(var10, var7, var3, var8) {
                           final Integer val$finalFitsHeight;
                           final android.view.ViewGroup.LayoutParams val$finalLayoutParams;
                           final int val$statusBarHeight;
                           final View val$v;

                           {
                              this.val$finalLayoutParams = var1;
                              this.val$v = var2;
                              this.val$statusBarHeight = var3;
                              this.val$finalFitsHeight = var4;
                           }

                           @Override
                           public void run() {
                              this.val$finalLayoutParams.height = this.val$v.getHeight() + this.val$statusBarHeight - this.val$finalFitsHeight;
                              View var1 = this.val$v;
                              var1.setPadding(
                                 var1.getPaddingLeft(),
                                 this.val$v.getPaddingTop() + this.val$statusBarHeight - this.val$finalFitsHeight,
                                 this.val$v.getPaddingRight(),
                                 this.val$v.getPaddingBottom()
                              );
                              this.val$v.setLayoutParams(this.val$finalLayoutParams);
                           }
                        }
                     );
                  }
               }
            }
         }
      }
   }

   public static void setTitleBar(Activity var0, View... var1) {
      setTitleBar(var0, getStatusBarHeight(var0), var1);
   }

   public static void setTitleBar(Fragment var0, int var1, View... var2) {
      if (var0 != null) {
         setTitleBar(var0.getActivity(), var1, var2);
      }
   }

   public static void setTitleBar(Fragment var0, View... var1) {
      if (var0 != null) {
         setTitleBar(var0.getActivity(), var1);
      }
   }

   public static void setTitleBar(androidx.fragment.app.Fragment var0, int var1, View... var2) {
      if (var0 != null) {
         setTitleBar(var0.getActivity(), var1, var2);
      }
   }

   public static void setTitleBar(androidx.fragment.app.Fragment var0, View... var1) {
      if (var0 != null) {
         setTitleBar(var0.getActivity(), var1);
      }
   }

   public static void setTitleBarMarginTop(Activity var0, int var1, View... var2) {
      if (VERSION.SDK_INT >= 19) {
         if (var0 == null) {
            return;
         }

         int var3 = var1;
         if (var1 < 0) {
            var3 = 0;
         }

         for (View var7 : var2) {
            if (var7 != null) {
               Integer var5 = (Integer)var7.getTag(R.id.immersion_fits_layout_overlap);
               Integer var8 = var5;
               if (var5 == null) {
                  var8 = 0;
               }

               if (var8 != var3) {
                  var7.setTag(R.id.immersion_fits_layout_overlap, var3);
                  android.view.ViewGroup.LayoutParams var6 = var7.getLayoutParams();
                  var5 = var6;
                  if (var6 == null) {
                     var5 = new MarginLayoutParams(-1, -2);
                  }

                  MarginLayoutParams var11 = (MarginLayoutParams)var5;
                  var11.setMargins(var11.leftMargin, var11.topMargin + var3 - var8, var11.rightMargin, var11.bottomMargin);
                  var7.setLayoutParams(var11);
               }
            }
         }
      }
   }

   public static void setTitleBarMarginTop(Activity var0, View... var1) {
      setTitleBarMarginTop(var0, getStatusBarHeight(var0), var1);
   }

   public static void setTitleBarMarginTop(Fragment var0, int var1, View... var2) {
      if (var0 != null) {
         setTitleBarMarginTop(var0.getActivity(), var1, var2);
      }
   }

   public static void setTitleBarMarginTop(Fragment var0, View... var1) {
      if (var0 != null) {
         setTitleBarMarginTop(var0.getActivity(), var1);
      }
   }

   public static void setTitleBarMarginTop(androidx.fragment.app.Fragment var0, int var1, View... var2) {
      if (var0 != null) {
         setTitleBarMarginTop(var0.getActivity(), var1, var2);
      }
   }

   public static void setTitleBarMarginTop(androidx.fragment.app.Fragment var0, View... var1) {
      if (var0 != null) {
         setTitleBarMarginTop(var0.getActivity(), var1);
      }
   }

   private void setupNavBarView() {
      View var2 = this.mDecorView.findViewById(Constants.IMMERSION_NAVIGATION_BAR_VIEW_ID);
      View var1 = var2;
      if (var2 == null) {
         var1 = new View(this.mActivity);
         var1.setId(Constants.IMMERSION_NAVIGATION_BAR_VIEW_ID);
         this.mDecorView.addView(var1);
      }

      android.widget.FrameLayout.LayoutParams var3;
      if (this.mBarConfig.isNavigationAtBottom()) {
         var3 = new android.widget.FrameLayout.LayoutParams(-1, this.mBarConfig.getNavigationBarHeight());
         var3.gravity = 80;
      } else {
         var3 = new android.widget.FrameLayout.LayoutParams(this.mBarConfig.getNavigationBarWidth(), -1);
         var3.gravity = 8388613;
      }

      var1.setLayoutParams(var3);
      var1.setBackgroundColor(
         ColorUtils.blendARGB(this.mBarParams.navigationBarColor, this.mBarParams.navigationBarColorTransform, this.mBarParams.navigationBarAlpha)
      );
      if (this.mBarParams.navigationBarEnable && this.mBarParams.navigationBarWithKitkatEnable && !this.mBarParams.hideNavigationBar) {
         var1.setVisibility(0);
      } else {
         var1.setVisibility(8);
      }
   }

   private void setupStatusBarView() {
      View var2 = this.mDecorView.findViewById(Constants.IMMERSION_STATUS_BAR_VIEW_ID);
      View var1 = var2;
      if (var2 == null) {
         var1 = new View(this.mActivity);
         android.widget.FrameLayout.LayoutParams var3 = new android.widget.FrameLayout.LayoutParams(-1, this.mBarConfig.getStatusBarHeight());
         var3.gravity = 48;
         var1.setLayoutParams(var3);
         var1.setVisibility(0);
         var1.setId(Constants.IMMERSION_STATUS_BAR_VIEW_ID);
         this.mDecorView.addView(var1);
      }

      if (this.mBarParams.statusBarColorEnabled) {
         var1.setBackgroundColor(ColorUtils.blendARGB(this.mBarParams.statusBarColor, this.mBarParams.statusBarColorTransform, this.mBarParams.statusBarAlpha));
      } else {
         var1.setBackgroundColor(ColorUtils.blendARGB(this.mBarParams.statusBarColor, 0, this.mBarParams.statusBarAlpha));
      }
   }

   public static void showStatusBar(Window var0) {
      var0.clearFlags(1024);
   }

   private void transformView() {
      if (this.mBarParams.viewMap.size() != 0) {
         for (Entry var1 : this.mBarParams.viewMap.entrySet()) {
            View var4 = (View)var1.getKey();
            Map var5 = (Map)var1.getValue();
            Integer var2 = this.mBarParams.statusBarColor;
            Integer var6 = this.mBarParams.statusBarColorTransform;

            for (Entry var7 : var5.entrySet()) {
               var2 = (Integer)var7.getKey();
               var6 = (Integer)var7.getValue();
            }

            if (var4 != null) {
               if (Math.abs(this.mBarParams.viewAlpha - 0.0F) == 0.0F) {
                  var4.setBackgroundColor(ColorUtils.blendARGB(var2, var6, this.mBarParams.statusBarAlpha));
               } else {
                  var4.setBackgroundColor(ColorUtils.blendARGB(var2, var6, this.mBarParams.viewAlpha));
               }
            }
         }
      }
   }

   private void updateBarConfig() {
      BarConfig var1 = new BarConfig(this.mActivity);
      this.mBarConfig = var1;
      if (!this.mInitialized || this.mIsActionBarBelowLOLLIPOP) {
         this.mActionBarHeight = var1.getActionBarHeight();
      }
   }

   private void updateBarParams() {
      this.adjustDarkModeParams();
      if (VERSION.SDK_INT >= 19) {
         if (!this.mInitialized || this.mIsFragment) {
            this.updateBarConfig();
         }

         ImmersionBar var1 = this.mParentBar;
         if (var1 != null) {
            if (this.mIsFragment) {
               var1.mBarParams = this.mBarParams;
            }

            if (this.mIsDialog && var1.mKeyboardTempEnable) {
               var1.mBarParams.keyboardEnable = false;
            }
         }
      }
   }

   public static ImmersionBar with(Activity var0) {
      return getRetriever().get(var0, false);
   }

   public static ImmersionBar with(Activity var0, Dialog var1) {
      return getRetriever().get(var0, var1, false);
   }

   public static ImmersionBar with(Activity var0, Dialog var1, boolean var2) {
      return getRetriever().get(var0, var1, var2);
   }

   public static ImmersionBar with(Activity var0, boolean var1) {
      return getRetriever().get(var0, var1);
   }

   public static ImmersionBar with(DialogFragment var0) {
      return getRetriever().get(var0, false);
   }

   public static ImmersionBar with(DialogFragment var0, boolean var1) {
      return getRetriever().get(var0, var1);
   }

   public static ImmersionBar with(Fragment var0) {
      return getRetriever().get(var0, false);
   }

   public static ImmersionBar with(Fragment var0, boolean var1) {
      return getRetriever().get(var0, var1);
   }

   public static ImmersionBar with(androidx.fragment.app.DialogFragment var0) {
      return getRetriever().get(var0, false);
   }

   public static ImmersionBar with(androidx.fragment.app.DialogFragment var0, boolean var1) {
      return getRetriever().get(var0, var1);
   }

   public static ImmersionBar with(androidx.fragment.app.Fragment var0) {
      return getRetriever().get(var0, false);
   }

   public static ImmersionBar with(androidx.fragment.app.Fragment var0, boolean var1) {
      return getRetriever().get(var0, var1);
   }

   public ImmersionBar addTag(String var1) {
      if (!isEmpty(var1)) {
         BarParams var2 = this.mBarParams.clone();
         this.mTagMap.put(var1, var2);
         return this;
      } else {
         throw new IllegalArgumentException("tag不能为空");
      }
   }

   public ImmersionBar addViewSupportTransformColor(View var1) {
      return this.addViewSupportTransformColorInt(var1, this.mBarParams.statusBarColorTransform);
   }

   public ImmersionBar addViewSupportTransformColor(View var1, int var2) {
      return this.addViewSupportTransformColorInt(var1, ContextCompat.getColor(this.mActivity, var2));
   }

   public ImmersionBar addViewSupportTransformColor(View var1, int var2, int var3) {
      return this.addViewSupportTransformColorInt(var1, ContextCompat.getColor(this.mActivity, var2), ContextCompat.getColor(this.mActivity, var3));
   }

   public ImmersionBar addViewSupportTransformColor(View var1, String var2) {
      return this.addViewSupportTransformColorInt(var1, Color.parseColor(var2));
   }

   public ImmersionBar addViewSupportTransformColor(View var1, String var2, String var3) {
      return this.addViewSupportTransformColorInt(var1, Color.parseColor(var2), Color.parseColor(var3));
   }

   public ImmersionBar addViewSupportTransformColorInt(View var1, int var2) {
      if (var1 != null) {
         HashMap var3 = new HashMap();
         var3.put(this.mBarParams.statusBarColor, var2);
         this.mBarParams.viewMap.put(var1, var3);
         return this;
      } else {
         throw new IllegalArgumentException("View参数不能为空");
      }
   }

   public ImmersionBar addViewSupportTransformColorInt(View var1, int var2, int var3) {
      if (var1 != null) {
         HashMap var4 = new HashMap();
         var4.put(var2, var3);
         this.mBarParams.viewMap.put(var1, var4);
         return this;
      } else {
         throw new IllegalArgumentException("View参数不能为空");
      }
   }

   public ImmersionBar applySystemFits(boolean var1) {
      this.mBarParams.fitsLayoutOverlapEnable = var1 ^ true;
      setFitsSystemWindows(this.mActivity, var1);
      return this;
   }

   public ImmersionBar autoDarkModeEnable(boolean var1) {
      return this.autoDarkModeEnable(var1, 0.2F);
   }

   public ImmersionBar autoDarkModeEnable(boolean var1, float var2) {
      this.mBarParams.autoStatusBarDarkModeEnable = var1;
      this.mBarParams.autoStatusBarDarkModeAlpha = var2;
      this.mBarParams.autoNavigationBarDarkModeEnable = var1;
      this.mBarParams.autoNavigationBarDarkModeAlpha = var2;
      return this;
   }

   public ImmersionBar autoNavigationBarDarkModeEnable(boolean var1) {
      return this.autoNavigationBarDarkModeEnable(var1, 0.2F);
   }

   public ImmersionBar autoNavigationBarDarkModeEnable(boolean var1, float var2) {
      this.mBarParams.autoNavigationBarDarkModeEnable = var1;
      this.mBarParams.autoNavigationBarDarkModeAlpha = var2;
      return this;
   }

   public ImmersionBar autoStatusBarDarkModeEnable(boolean var1) {
      return this.autoStatusBarDarkModeEnable(var1, 0.2F);
   }

   public ImmersionBar autoStatusBarDarkModeEnable(boolean var1, float var2) {
      this.mBarParams.autoStatusBarDarkModeEnable = var1;
      this.mBarParams.autoStatusBarDarkModeAlpha = var2;
      return this;
   }

   public ImmersionBar barAlpha(float var1) {
      this.mBarParams.statusBarAlpha = var1;
      this.mBarParams.statusBarTempAlpha = var1;
      this.mBarParams.navigationBarAlpha = var1;
      this.mBarParams.navigationBarTempAlpha = var1;
      return this;
   }

   public ImmersionBar barColor(int var1) {
      return this.barColorInt(ContextCompat.getColor(this.mActivity, var1));
   }

   public ImmersionBar barColor(int var1, float var2) {
      return this.barColorInt(ContextCompat.getColor(this.mActivity, var1), (float)var1);
   }

   public ImmersionBar barColor(int var1, int var2, float var3) {
      return this.barColorInt(ContextCompat.getColor(this.mActivity, var1), ContextCompat.getColor(this.mActivity, var2), var3);
   }

   public ImmersionBar barColor(String var1) {
      return this.barColorInt(Color.parseColor(var1));
   }

   public ImmersionBar barColor(String var1, float var2) {
      return this.barColorInt(Color.parseColor(var1), var2);
   }

   public ImmersionBar barColor(String var1, String var2, float var3) {
      return this.barColorInt(Color.parseColor(var1), Color.parseColor(var2), var3);
   }

   public ImmersionBar barColorInt(int var1) {
      this.mBarParams.statusBarColor = var1;
      this.mBarParams.navigationBarColor = var1;
      return this;
   }

   public ImmersionBar barColorInt(int var1, float var2) {
      this.mBarParams.statusBarColor = var1;
      this.mBarParams.navigationBarColor = var1;
      this.mBarParams.statusBarAlpha = var2;
      this.mBarParams.navigationBarAlpha = var2;
      return this;
   }

   public ImmersionBar barColorInt(int var1, int var2, float var3) {
      this.mBarParams.statusBarColor = var1;
      this.mBarParams.navigationBarColor = var1;
      this.mBarParams.statusBarColorTransform = var2;
      this.mBarParams.navigationBarColorTransform = var2;
      this.mBarParams.statusBarAlpha = var3;
      this.mBarParams.navigationBarAlpha = var3;
      return this;
   }

   public ImmersionBar barColorTransform(int var1) {
      return this.barColorTransformInt(ContextCompat.getColor(this.mActivity, var1));
   }

   public ImmersionBar barColorTransform(String var1) {
      return this.barColorTransformInt(Color.parseColor(var1));
   }

   public ImmersionBar barColorTransformInt(int var1) {
      this.mBarParams.statusBarColorTransform = var1;
      this.mBarParams.navigationBarColorTransform = var1;
      return this;
   }

   public ImmersionBar barEnable(boolean var1) {
      this.mBarParams.barEnable = var1;
      return this;
   }

   public ImmersionBar fitsLayoutOverlapEnable(boolean var1) {
      this.mBarParams.fitsLayoutOverlapEnable = var1;
      return this;
   }

   void fitsParentBarKeyboard() {
      ImmersionBar var1 = this.mParentBar;
      if (var1 != null) {
         FitsKeyboard var2 = var1.mFitsKeyboard;
         if (var2 != null) {
            var2.disable();
            this.mParentBar.mFitsKeyboard.resetKeyboardHeight();
         }
      }
   }

   public ImmersionBar fitsSystemWindows(boolean var1) {
      this.mBarParams.fits = var1;
      if (this.mBarParams.fits) {
         if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 4;
         }
      } else {
         this.mFitsStatusBarType = 0;
      }

      return this;
   }

   public ImmersionBar fitsSystemWindows(boolean var1, int var2) {
      return this.fitsSystemWindowsInt(var1, ContextCompat.getColor(this.mActivity, var2));
   }

   public ImmersionBar fitsSystemWindows(boolean var1, int var2, int var3, float var4) {
      return this.fitsSystemWindowsInt(var1, ContextCompat.getColor(this.mActivity, var2), ContextCompat.getColor(this.mActivity, var3), var4);
   }

   public ImmersionBar fitsSystemWindowsInt(boolean var1, int var2) {
      return this.fitsSystemWindowsInt(var1, var2, -16777216, 0.0F);
   }

   public ImmersionBar fitsSystemWindowsInt(boolean var1, int var2, int var3, float var4) {
      this.mBarParams.fits = var1;
      this.mBarParams.contentColor = var2;
      this.mBarParams.contentColorTransform = var3;
      this.mBarParams.contentAlpha = var4;
      if (this.mBarParams.fits) {
         if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 4;
         }
      } else {
         this.mFitsStatusBarType = 0;
      }

      this.mContentView
         .setBackgroundColor(ColorUtils.blendARGB(this.mBarParams.contentColor, this.mBarParams.contentColorTransform, this.mBarParams.contentAlpha));
      return this;
   }

   public ImmersionBar flymeOSStatusBarFontColor(int var1) {
      this.mBarParams.flymeOSStatusBarFontColor = ContextCompat.getColor(this.mActivity, var1);
      BarParams var2 = this.mBarParams;
      var2.flymeOSStatusBarFontTempColor = var2.flymeOSStatusBarFontColor;
      return this;
   }

   public ImmersionBar flymeOSStatusBarFontColor(String var1) {
      this.mBarParams.flymeOSStatusBarFontColor = Color.parseColor(var1);
      BarParams var2 = this.mBarParams;
      var2.flymeOSStatusBarFontTempColor = var2.flymeOSStatusBarFontColor;
      return this;
   }

   public ImmersionBar flymeOSStatusBarFontColorInt(int var1) {
      this.mBarParams.flymeOSStatusBarFontColor = var1;
      BarParams var2 = this.mBarParams;
      var2.flymeOSStatusBarFontTempColor = var2.flymeOSStatusBarFontColor;
      return this;
   }

   public ImmersionBar fullScreen(boolean var1) {
      this.mBarParams.fullScreen = var1;
      return this;
   }

   int getActionBarHeight() {
      return this.mActionBarHeight;
   }

   Activity getActivity() {
      return this.mActivity;
   }

   BarConfig getBarConfig() {
      if (this.mBarConfig == null) {
         this.mBarConfig = new BarConfig(this.mActivity);
      }

      return this.mBarConfig;
   }

   public BarParams getBarParams() {
      return this.mBarParams;
   }

   Fragment getFragment() {
      return this.mFragment;
   }

   int getPaddingBottom() {
      return this.mPaddingBottom;
   }

   int getPaddingLeft() {
      return this.mPaddingLeft;
   }

   int getPaddingRight() {
      return this.mPaddingRight;
   }

   int getPaddingTop() {
      return this.mPaddingTop;
   }

   androidx.fragment.app.Fragment getSupportFragment() {
      return this.mSupportFragment;
   }

   public ImmersionBar getTag(String var1) {
      if (!isEmpty(var1)) {
         BarParams var2 = this.mTagMap.get(var1);
         if (var2 != null) {
            this.mBarParams = var2.clone();
         }

         return this;
      } else {
         throw new IllegalArgumentException("tag不能为空");
      }
   }

   Window getWindow() {
      return this.mWindow;
   }

   public ImmersionBar hideBar(BarHide var1) {
      this.mBarParams.barHide = var1;
      if (VERSION.SDK_INT == 19 || OSUtils.isEMUI3_x()) {
         BarParams var3 = this.mBarParams;
         boolean var2;
         if (var3.barHide != BarHide.FLAG_HIDE_NAVIGATION_BAR && this.mBarParams.barHide != BarHide.FLAG_HIDE_BAR) {
            var2 = false;
         } else {
            var2 = true;
         }

         var3.hideNavigationBar = var2;
      }

      return this;
   }

   public void init() {
      if (VERSION.SDK_INT >= 19 && this.mBarParams.barEnable) {
         this.updateBarParams();
         this.setBar();
         this.fitsWindows();
         this.fitsKeyboard();
         this.transformView();
         this.mInitialized = true;
      }
   }

   boolean initialized() {
      return this.mInitialized;
   }

   boolean isDialogFragment() {
      return this.mIsDialogFragment;
   }

   boolean isFragment() {
      return this.mIsFragment;
   }

   public ImmersionBar keyboardEnable(boolean var1) {
      return this.keyboardEnable(var1, this.mBarParams.keyboardMode);
   }

   public ImmersionBar keyboardEnable(boolean var1, int var2) {
      this.mBarParams.keyboardEnable = var1;
      this.mBarParams.keyboardMode = var2;
      this.mKeyboardTempEnable = var1;
      return this;
   }

   public ImmersionBar keyboardMode(int var1) {
      this.mBarParams.keyboardMode = var1;
      return this;
   }

   public ImmersionBar navigationBarAlpha(float var1) {
      this.mBarParams.navigationBarAlpha = var1;
      this.mBarParams.navigationBarTempAlpha = var1;
      return this;
   }

   public ImmersionBar navigationBarColor(int var1) {
      return this.navigationBarColorInt(ContextCompat.getColor(this.mActivity, var1));
   }

   public ImmersionBar navigationBarColor(int var1, float var2) {
      return this.navigationBarColorInt(ContextCompat.getColor(this.mActivity, var1), var2);
   }

   public ImmersionBar navigationBarColor(int var1, int var2, float var3) {
      return this.navigationBarColorInt(ContextCompat.getColor(this.mActivity, var1), ContextCompat.getColor(this.mActivity, var2), var3);
   }

   public ImmersionBar navigationBarColor(String var1) {
      return this.navigationBarColorInt(Color.parseColor(var1));
   }

   public ImmersionBar navigationBarColor(String var1, float var2) {
      return this.navigationBarColorInt(Color.parseColor(var1), var2);
   }

   public ImmersionBar navigationBarColor(String var1, String var2, float var3) {
      return this.navigationBarColorInt(Color.parseColor(var1), Color.parseColor(var2), var3);
   }

   public ImmersionBar navigationBarColorInt(int var1) {
      this.mBarParams.navigationBarColor = var1;
      return this;
   }

   public ImmersionBar navigationBarColorInt(int var1, float var2) {
      this.mBarParams.navigationBarColor = var1;
      this.mBarParams.navigationBarAlpha = var2;
      return this;
   }

   public ImmersionBar navigationBarColorInt(int var1, int var2, float var3) {
      this.mBarParams.navigationBarColor = var1;
      this.mBarParams.navigationBarColorTransform = var2;
      this.mBarParams.navigationBarAlpha = var3;
      return this;
   }

   public ImmersionBar navigationBarColorTransform(int var1) {
      return this.navigationBarColorTransformInt(ContextCompat.getColor(this.mActivity, var1));
   }

   public ImmersionBar navigationBarColorTransform(String var1) {
      return this.navigationBarColorTransformInt(Color.parseColor(var1));
   }

   public ImmersionBar navigationBarColorTransformInt(int var1) {
      this.mBarParams.navigationBarColorTransform = var1;
      return this;
   }

   public ImmersionBar navigationBarDarkIcon(boolean var1) {
      return this.navigationBarDarkIcon(var1, 0.2F);
   }

   public ImmersionBar navigationBarDarkIcon(boolean var1, float var2) {
      this.mBarParams.navigationBarDarkIcon = var1;
      if (var1 && !isSupportNavigationIconDark()) {
         this.mBarParams.navigationBarAlpha = var2;
      } else {
         BarParams var3 = this.mBarParams;
         var3.navigationBarAlpha = var3.navigationBarTempAlpha;
      }

      return this;
   }

   public ImmersionBar navigationBarEnable(boolean var1) {
      this.mBarParams.navigationBarEnable = var1;
      return this;
   }

   public ImmersionBar navigationBarWithEMUI3Enable(boolean var1) {
      if (OSUtils.isEMUI3_x()) {
         this.mBarParams.navigationBarWithEMUI3Enable = var1;
         this.mBarParams.navigationBarWithKitkatEnable = var1;
      }

      return this;
   }

   public ImmersionBar navigationBarWithKitkatEnable(boolean var1) {
      this.mBarParams.navigationBarWithKitkatEnable = var1;
      return this;
   }

   void onConfigurationChanged(Configuration var1) {
      this.updateBarConfig();
      if (!OSUtils.isEMUI3_x() && VERSION.SDK_INT != 19) {
         this.fitsWindows();
      } else if (this.mInitialized && !this.mIsFragment && this.mBarParams.navigationBarWithKitkatEnable) {
         this.init();
      } else {
         this.fitsWindows();
      }
   }

   void onDestroy() {
      this.cancelListener();
      if (this.mIsDialog) {
         ImmersionBar var1 = this.mParentBar;
         if (var1 != null) {
            var1.mBarParams.keyboardEnable = var1.mKeyboardTempEnable;
            if (this.mParentBar.mBarParams.barHide != BarHide.FLAG_SHOW_BAR) {
               this.mParentBar.setBar();
            }
         }
      }

      this.mInitialized = false;
   }

   @Override
   public void onNavigationBarChange(boolean var1, NavigationBarType var2) {
      View var6 = this.mDecorView.findViewById(Constants.IMMERSION_NAVIGATION_BAR_VIEW_ID);
      if (var6 != null) {
         int var3;
         int var4;
         label41: {
            this.mBarConfig = new BarConfig(this.mActivity);
            var3 = this.mContentView.getPaddingBottom();
            var4 = this.mContentView.getPaddingRight();
            if (!var1) {
               var6.setVisibility(8);
            } else {
               var6.setVisibility(0);
               if (!checkFitsSystemWindows(this.mDecorView.findViewById(16908290))) {
                  if (this.mNavigationBarHeight == 0) {
                     this.mNavigationBarHeight = this.mBarConfig.getNavigationBarHeight();
                  }

                  if (this.mNavigationBarWidth == 0) {
                     this.mNavigationBarWidth = this.mBarConfig.getNavigationBarWidth();
                  }

                  if (!this.mBarParams.hideNavigationBar) {
                     android.widget.FrameLayout.LayoutParams var7 = (android.widget.FrameLayout.LayoutParams)var6.getLayoutParams();
                     if (this.mBarConfig.isNavigationAtBottom()) {
                        var7.gravity = 80;
                        var7.height = this.mNavigationBarHeight;
                        if (!this.mBarParams.fullScreen) {
                           var3 = this.mNavigationBarHeight;
                        } else {
                           var3 = 0;
                        }

                        var4 = 0;
                     } else {
                        var7.gravity = 8388613;
                        var7.width = this.mNavigationBarWidth;
                        if (!this.mBarParams.fullScreen) {
                           var3 = this.mNavigationBarWidth;
                        } else {
                           var3 = 0;
                        }

                        byte var5 = 0;
                        var4 = var3;
                        var3 = var5;
                     }

                     var6.setLayoutParams(var7);
                  }
                  break label41;
               }
            }

            var3 = 0;
            var4 = 0;
         }

         this.setPadding(0, this.mContentView.getPaddingTop(), var4, var3);
      }
   }

   void onResume() {
      this.updateBarConfig();
      if (!this.mIsFragment && this.mInitialized && this.mBarParams != null) {
         if (OSUtils.isEMUI3_x() && this.mBarParams.navigationBarWithEMUI3Enable) {
            this.init();
         } else if (this.mBarParams.barHide != BarHide.FLAG_SHOW_BAR) {
            this.setBar();
         }
      }
   }

   public ImmersionBar removeSupportAllView() {
      if (this.mBarParams.viewMap.size() != 0) {
         this.mBarParams.viewMap.clear();
      }

      return this;
   }

   public ImmersionBar removeSupportView(View var1) {
      if (var1 != null) {
         Map var2 = this.mBarParams.viewMap.get(var1);
         if (var2 != null && var2.size() != 0) {
            this.mBarParams.viewMap.remove(var1);
         }

         return this;
      } else {
         throw new IllegalArgumentException("View参数不能为空");
      }
   }

   public ImmersionBar reset() {
      this.mBarParams = new BarParams();
      this.mFitsStatusBarType = 0;
      return this;
   }

   @Override
   public void run() {
      this.postFitsWindowsBelowLOLLIPOP();
   }

   void setBar() {
      int var2 = VERSION.SDK_INT;
      int var1 = 256;
      if (var2 >= 21 && !OSUtils.isEMUI3_x()) {
         this.fitsNotchScreen();
         var1 = this.setNavigationIconDark(this.setStatusBarDarkFont(this.initBarAboveLOLLIPOP(256)));
         this.setBarDarkFontAboveR();
      } else {
         this.initBarBelowLOLLIPOP();
      }

      var1 = this.hideBarBelowR(var1);
      this.mDecorView.setSystemUiVisibility(var1);
      this.setSpecialBarDarkMode();
      this.hideBarAboveR();
      if (this.mBarParams.onNavigationBarListener != null) {
         NavigationBarObserver.getInstance().register(this.mActivity.getApplication());
      }
   }

   public ImmersionBar setOnBarListener(OnBarListener var1) {
      if (var1 != null) {
         if (this.mBarParams.onBarListener == null) {
            this.mBarParams.onBarListener = var1;
         }
      } else if (this.mBarParams.onBarListener != null) {
         this.mBarParams.onBarListener = null;
      }

      return this;
   }

   public ImmersionBar setOnKeyboardListener(OnKeyboardListener var1) {
      if (this.mBarParams.onKeyboardListener == null) {
         this.mBarParams.onKeyboardListener = var1;
      }

      return this;
   }

   public ImmersionBar setOnNavigationBarListener(OnNavigationBarListener var1) {
      if (var1 != null) {
         if (this.mBarParams.onNavigationBarListener == null) {
            this.mBarParams.onNavigationBarListener = var1;
            NavigationBarObserver.getInstance().addOnNavigationBarListener(this.mBarParams.onNavigationBarListener);
         }
      } else if (this.mBarParams.onNavigationBarListener != null) {
         NavigationBarObserver.getInstance().removeOnNavigationBarListener(this.mBarParams.onNavigationBarListener);
         this.mBarParams.onNavigationBarListener = null;
      }

      return this;
   }

   public ImmersionBar statusBarAlpha(float var1) {
      this.mBarParams.statusBarAlpha = var1;
      this.mBarParams.statusBarTempAlpha = var1;
      return this;
   }

   public ImmersionBar statusBarColor(int var1) {
      return this.statusBarColorInt(ContextCompat.getColor(this.mActivity, var1));
   }

   public ImmersionBar statusBarColor(int var1, float var2) {
      return this.statusBarColorInt(ContextCompat.getColor(this.mActivity, var1), var2);
   }

   public ImmersionBar statusBarColor(int var1, int var2, float var3) {
      return this.statusBarColorInt(ContextCompat.getColor(this.mActivity, var1), ContextCompat.getColor(this.mActivity, var2), var3);
   }

   public ImmersionBar statusBarColor(String var1) {
      return this.statusBarColorInt(Color.parseColor(var1));
   }

   public ImmersionBar statusBarColor(String var1, float var2) {
      return this.statusBarColorInt(Color.parseColor(var1), var2);
   }

   public ImmersionBar statusBarColor(String var1, String var2, float var3) {
      return this.statusBarColorInt(Color.parseColor(var1), Color.parseColor(var2), var3);
   }

   public ImmersionBar statusBarColorInt(int var1) {
      this.mBarParams.statusBarColor = var1;
      return this;
   }

   public ImmersionBar statusBarColorInt(int var1, float var2) {
      this.mBarParams.statusBarColor = var1;
      this.mBarParams.statusBarAlpha = var2;
      return this;
   }

   public ImmersionBar statusBarColorInt(int var1, int var2, float var3) {
      this.mBarParams.statusBarColor = var1;
      this.mBarParams.statusBarColorTransform = var2;
      this.mBarParams.statusBarAlpha = var3;
      return this;
   }

   public ImmersionBar statusBarColorTransform(int var1) {
      return this.statusBarColorTransformInt(ContextCompat.getColor(this.mActivity, var1));
   }

   public ImmersionBar statusBarColorTransform(String var1) {
      return this.statusBarColorTransformInt(Color.parseColor(var1));
   }

   public ImmersionBar statusBarColorTransformEnable(boolean var1) {
      this.mBarParams.statusBarColorEnabled = var1;
      return this;
   }

   public ImmersionBar statusBarColorTransformInt(int var1) {
      this.mBarParams.statusBarColorTransform = var1;
      return this;
   }

   public ImmersionBar statusBarDarkFont(boolean var1) {
      return this.statusBarDarkFont(var1, 0.2F);
   }

   public ImmersionBar statusBarDarkFont(boolean var1, float var2) {
      this.mBarParams.statusBarDarkFont = var1;
      if (var1 && !isSupportStatusBarDarkFont()) {
         this.mBarParams.statusBarAlpha = var2;
      } else {
         BarParams var3 = this.mBarParams;
         var3.flymeOSStatusBarFontColor = var3.flymeOSStatusBarFontTempColor;
         var3 = this.mBarParams;
         var3.statusBarAlpha = var3.statusBarTempAlpha;
      }

      return this;
   }

   public ImmersionBar statusBarView(int var1) {
      return this.statusBarView(this.mActivity.findViewById(var1));
   }

   public ImmersionBar statusBarView(int var1, View var2) {
      return this.statusBarView(var2.findViewById(var1));
   }

   public ImmersionBar statusBarView(View var1) {
      if (var1 == null) {
         return this;
      } else {
         this.mBarParams.statusBarView = var1;
         if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 3;
         }

         return this;
      }
   }

   public ImmersionBar supportActionBar(boolean var1) {
      this.mBarParams.isSupportActionBar = var1;
      return this;
   }

   public ImmersionBar titleBar(int var1) {
      return this.titleBar(var1, true);
   }

   public ImmersionBar titleBar(int var1, View var2) {
      return this.titleBar(var2.findViewById(var1), true);
   }

   public ImmersionBar titleBar(int var1, View var2, boolean var3) {
      return this.titleBar(var2.findViewById(var1), var3);
   }

   public ImmersionBar titleBar(int var1, boolean var2) {
      androidx.fragment.app.Fragment var3 = this.mSupportFragment;
      if (var3 != null && var3.getView() != null) {
         return this.titleBar(this.mSupportFragment.getView().findViewById(var1), var2);
      } else {
         Fragment var4 = this.mFragment;
         return var4 != null && var4.getView() != null
            ? this.titleBar(this.mFragment.getView().findViewById(var1), var2)
            : this.titleBar(this.mActivity.findViewById(var1), var2);
      }
   }

   public ImmersionBar titleBar(View var1) {
      return var1 == null ? this : this.titleBar(var1, true);
   }

   public ImmersionBar titleBar(View var1, boolean var2) {
      if (var1 == null) {
         return this;
      } else {
         if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 1;
         }

         this.mBarParams.titleBarView = var1;
         this.mBarParams.statusBarColorEnabled = var2;
         return this;
      }
   }

   public ImmersionBar titleBarMarginTop(int var1) {
      androidx.fragment.app.Fragment var2 = this.mSupportFragment;
      if (var2 != null && var2.getView() != null) {
         return this.titleBarMarginTop(this.mSupportFragment.getView().findViewById(var1));
      } else {
         Fragment var3 = this.mFragment;
         return var3 != null && var3.getView() != null
            ? this.titleBarMarginTop(this.mFragment.getView().findViewById(var1))
            : this.titleBarMarginTop(this.mActivity.findViewById(var1));
      }
   }

   public ImmersionBar titleBarMarginTop(int var1, View var2) {
      return this.titleBarMarginTop(var2.findViewById(var1));
   }

   public ImmersionBar titleBarMarginTop(View var1) {
      if (var1 == null) {
         return this;
      } else {
         if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 2;
         }

         this.mBarParams.titleBarView = var1;
         return this;
      }
   }

   public ImmersionBar transparentBar() {
      this.mBarParams.statusBarColor = 0;
      this.mBarParams.navigationBarColor = 0;
      this.mBarParams.fullScreen = true;
      return this;
   }

   public ImmersionBar transparentNavigationBar() {
      this.mBarParams.navigationBarColor = 0;
      this.mBarParams.fullScreen = true;
      return this;
   }

   public ImmersionBar transparentStatusBar() {
      this.mBarParams.statusBarColor = 0;
      return this;
   }

   protected void unsetSystemUiFlag(int var1) {
      View var2 = this.mWindow.getDecorView();
      var2.setSystemUiVisibility(~var1 & var2.getSystemUiVisibility());
   }

   public ImmersionBar viewAlpha(float var1) {
      this.mBarParams.viewAlpha = var1;
      return this;
   }
}
