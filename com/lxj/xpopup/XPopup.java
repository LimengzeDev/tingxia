package com.lxj.xpopup;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Build.VERSION;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.widget.ImageView;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.core.PopupInfo;
import com.lxj.xpopup.core.PositionPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.enums.PopupType;
import com.lxj.xpopup.impl.AttachListPopupView;
import com.lxj.xpopup.impl.BottomListPopupView;
import com.lxj.xpopup.impl.CenterListPopupView;
import com.lxj.xpopup.impl.ConfirmPopupView;
import com.lxj.xpopup.impl.InputConfirmPopupView;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.lxj.xpopup.interfaces.OnCancelListener;
import com.lxj.xpopup.interfaces.OnConfirmListener;
import com.lxj.xpopup.interfaces.OnImageViewerLongPressListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.interfaces.OnSrcViewUpdateListener;
import com.lxj.xpopup.interfaces.XPopupCallback;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import com.lxj.xpopup.util.XPermission;
import java.util.List;

public class XPopup {
   private static int animationDuration = 350;
   public static PointF longClickPoint = null;
   private static int navigationBarColor = 0;
   private static int primaryColor = Color.parseColor("#121212");
   private static int shadowBgColor = Color.parseColor("#7F000000");
   private static int statusBarBgColor = Color.parseColor("#55000000");

   private XPopup() {
   }

   public static void fixLongClick(View var0) {
      var0.setOnTouchListener(new OnTouchListener() {
         public boolean onTouch(View var1, MotionEvent var2) {
            if (var2.getAction() == 0) {
               XPopup.longClickPoint = new PointF(var2.getRawX(), var2.getRawY());
            }

            if ("xpopup".equals(var1.getTag()) && var2.getAction() == 2) {
               var1.getParent().requestDisallowInterceptTouchEvent(true);
            }

            if (var2.getAction() == 1) {
               var1.getParent().requestDisallowInterceptTouchEvent(false);
               var1.setTag(null);
            }

            return false;
         }
      });
      var0.setTag("xpopup");
   }

   public static int getAnimationDuration() {
      return animationDuration;
   }

   public static int getNavigationBarColor() {
      return navigationBarColor;
   }

   public static int getPrimaryColor() {
      return primaryColor;
   }

   public static int getShadowBgColor() {
      return shadowBgColor;
   }

   public static int getStatusBarBgColor() {
      return statusBarBgColor;
   }

   public static void requestOverlayPermission(Context var0, XPermission.SimpleCallback var1) {
      if (VERSION.SDK_INT >= 23) {
         XPermission.create(var0).requestDrawOverlays(var1);
      } else {
         var1.onGranted();
      }
   }

   public static void setAnimationDuration(int var0) {
      if (var0 >= 0) {
         animationDuration = var0;
      }
   }

   public static void setNavigationBarColor(int var0) {
      navigationBarColor = var0;
   }

   public static void setPrimaryColor(int var0) {
      primaryColor = var0;
   }

   public static void setShadowBgColor(int var0) {
      shadowBgColor = var0;
   }

   public static void setStatusBarBgColor(int var0) {
      statusBarBgColor = var0;
   }

   public static class Builder {
      private Context context;
      private final PopupInfo popupInfo = new PopupInfo();

      public Builder(Context var1) {
         this.context = var1;
      }

      public XPopup.Builder animationDuration(int var1) {
         this.popupInfo.animationDuration = var1;
         return this;
      }

      public AttachListPopupView asAttachList(String[] var1, int[] var2, OnSelectListener var3) {
         return this.asAttachList(var1, var2, var3, 0, 0, 17);
      }

      public AttachListPopupView asAttachList(String[] var1, int[] var2, OnSelectListener var3, int var4, int var5) {
         return this.asAttachList(var1, var2, var3, var4, var5, 17);
      }

      public AttachListPopupView asAttachList(String[] var1, int[] var2, OnSelectListener var3, int var4, int var5, int var6) {
         this.popupType(PopupType.AttachView);
         AttachListPopupView var7 = new AttachListPopupView(this.context, var4, var5)
            .setStringData(var1, var2)
            .setContentGravity(var6)
            .setOnSelectListener(var3);
         var7.popupInfo = this.popupInfo;
         return var7;
      }

      public BottomListPopupView asBottomList(CharSequence var1, String[] var2, OnSelectListener var3) {
         return this.asBottomList(var1, var2, null, -1, true, var3);
      }

      public BottomListPopupView asBottomList(CharSequence var1, String[] var2, int[] var3, int var4, OnSelectListener var5) {
         return this.asBottomList(var1, var2, var3, var4, true, var5);
      }

      public BottomListPopupView asBottomList(CharSequence var1, String[] var2, int[] var3, int var4, boolean var5, OnSelectListener var6) {
         return this.asBottomList(var1, var2, var3, var4, var5, var6, 0, 0);
      }

      public BottomListPopupView asBottomList(CharSequence var1, String[] var2, int[] var3, int var4, boolean var5, OnSelectListener var6, int var7, int var8) {
         this.popupType(PopupType.Bottom);
         BottomListPopupView var9 = new BottomListPopupView(this.context, var7, var8)
            .setStringData(var1, var2, var3)
            .setCheckedPosition(var4)
            .setOnSelectListener(var6);
         var9.popupInfo = this.popupInfo;
         return var9;
      }

      public BottomListPopupView asBottomList(CharSequence var1, String[] var2, int[] var3, OnSelectListener var4) {
         return this.asBottomList(var1, var2, var3, -1, true, var4);
      }

      public BottomListPopupView asBottomList(CharSequence var1, String[] var2, int[] var3, boolean var4, OnSelectListener var5) {
         return this.asBottomList(var1, var2, var3, -1, var4, var5);
      }

      public CenterListPopupView asCenterList(CharSequence var1, String[] var2, OnSelectListener var3) {
         return this.asCenterList(var1, var2, null, -1, var3);
      }

      public CenterListPopupView asCenterList(CharSequence var1, String[] var2, int[] var3, int var4, OnSelectListener var5) {
         return this.asCenterList(var1, var2, var3, var4, var5, 0, 0);
      }

      public CenterListPopupView asCenterList(CharSequence var1, String[] var2, int[] var3, int var4, OnSelectListener var5, int var6, int var7) {
         this.popupType(PopupType.Center);
         CenterListPopupView var8 = new CenterListPopupView(this.context, var6, var7)
            .setStringData(var1, var2, var3)
            .setCheckedPosition(var4)
            .setOnSelectListener(var5);
         var8.popupInfo = this.popupInfo;
         return var8;
      }

      public CenterListPopupView asCenterList(CharSequence var1, String[] var2, int[] var3, OnSelectListener var4) {
         return this.asCenterList(var1, var2, var3, -1, var4);
      }

      public ConfirmPopupView asConfirm(CharSequence var1, CharSequence var2, OnConfirmListener var3) {
         return this.asConfirm(var1, var2, null, null, var3, null, false, 0);
      }

      public ConfirmPopupView asConfirm(CharSequence var1, CharSequence var2, OnConfirmListener var3, OnCancelListener var4) {
         return this.asConfirm(var1, var2, null, null, var3, var4, false, 0);
      }

      public ConfirmPopupView asConfirm(
         CharSequence var1, CharSequence var2, CharSequence var3, CharSequence var4, OnConfirmListener var5, OnCancelListener var6, boolean var7
      ) {
         return this.asConfirm(var1, var2, var3, var4, var5, var6, var7, 0);
      }

      public ConfirmPopupView asConfirm(
         CharSequence var1, CharSequence var2, CharSequence var3, CharSequence var4, OnConfirmListener var5, OnCancelListener var6, boolean var7, int var8
      ) {
         this.popupType(PopupType.Center);
         ConfirmPopupView var9 = new ConfirmPopupView(this.context, var8);
         var9.setTitleContent(var1, var2, null);
         var9.setCancelText(var3);
         var9.setConfirmText(var4);
         var9.setListener(var5, var6);
         var9.isHideCancel = var7;
         var9.popupInfo = this.popupInfo;
         return var9;
      }

      public BasePopupView asCustom(BasePopupView var1) {
         if (var1 instanceof CenterPopupView) {
            this.popupType(PopupType.Center);
         } else if (var1 instanceof BottomPopupView) {
            this.popupType(PopupType.Bottom);
         } else if (var1 instanceof AttachPopupView) {
            this.popupType(PopupType.AttachView);
         } else if (var1 instanceof ImageViewerPopupView) {
            this.popupType(PopupType.ImageViewer);
         } else if (var1 instanceof PositionPopupView) {
            this.popupType(PopupType.Position);
         }

         var1.popupInfo = this.popupInfo;
         return var1;
      }

      public ImageViewerPopupView asImageViewer(ImageView var1, int var2, List<Object> var3, OnSrcViewUpdateListener var4, XPopupImageLoader var5) {
         return this.asImageViewer(var1, var2, var3, false, true, -1, -1, -1, true, Color.rgb(32, 36, 46), var4, var5, null);
      }

      public ImageViewerPopupView asImageViewer(
         ImageView var1,
         int var2,
         List<Object> var3,
         boolean var4,
         boolean var5,
         int var6,
         int var7,
         int var8,
         boolean var9,
         int var10,
         OnSrcViewUpdateListener var11,
         XPopupImageLoader var12,
         OnImageViewerLongPressListener var13
      ) {
         this.popupType(PopupType.ImageViewer);
         ImageViewerPopupView var14 = new ImageViewerPopupView(this.context)
            .setSrcView(var1, var2)
            .setImageUrls(var3)
            .isInfinite(var4)
            .isShowPlaceholder(var5)
            .setPlaceholderColor(var6)
            .setPlaceholderStrokeColor(var7)
            .setPlaceholderRadius(var8)
            .isShowSaveButton(var9)
            .setBgColor(var10)
            .setSrcViewUpdateListener(var11)
            .setXPopupImageLoader(var12)
            .setLongPressListener(var13);
         var14.popupInfo = this.popupInfo;
         return var14;
      }

      public ImageViewerPopupView asImageViewer(ImageView var1, Object var2, XPopupImageLoader var3) {
         this.popupType(PopupType.ImageViewer);
         ImageViewerPopupView var4 = new ImageViewerPopupView(this.context).setSingleSrcView(var1, var2).setXPopupImageLoader(var3);
         var4.popupInfo = this.popupInfo;
         return var4;
      }

      public ImageViewerPopupView asImageViewer(
         ImageView var1,
         Object var2,
         boolean var3,
         int var4,
         int var5,
         int var6,
         boolean var7,
         int var8,
         XPopupImageLoader var9,
         OnImageViewerLongPressListener var10
      ) {
         this.popupType(PopupType.ImageViewer);
         ImageViewerPopupView var11 = new ImageViewerPopupView(this.context)
            .setSingleSrcView(var1, var2)
            .isInfinite(var3)
            .setPlaceholderColor(var4)
            .setPlaceholderStrokeColor(var5)
            .setPlaceholderRadius(var6)
            .isShowSaveButton(var7)
            .setBgColor(var8)
            .setXPopupImageLoader(var9)
            .setLongPressListener(var10);
         var11.popupInfo = this.popupInfo;
         return var11;
      }

      public InputConfirmPopupView asInputConfirm(CharSequence var1, CharSequence var2, OnInputConfirmListener var3) {
         return this.asInputConfirm(var1, var2, null, null, var3, null, 0);
      }

      public InputConfirmPopupView asInputConfirm(CharSequence var1, CharSequence var2, CharSequence var3, OnInputConfirmListener var4) {
         return this.asInputConfirm(var1, var2, null, var3, var4, null, 0);
      }

      public InputConfirmPopupView asInputConfirm(CharSequence var1, CharSequence var2, CharSequence var3, CharSequence var4, OnInputConfirmListener var5) {
         return this.asInputConfirm(var1, var2, var3, var4, var5, null, 0);
      }

      public InputConfirmPopupView asInputConfirm(
         CharSequence var1, CharSequence var2, CharSequence var3, CharSequence var4, OnInputConfirmListener var5, OnCancelListener var6, int var7
      ) {
         this.popupType(PopupType.Center);
         InputConfirmPopupView var8 = new InputConfirmPopupView(this.context, var7);
         var8.setTitleContent(var1, var2, var4);
         var8.inputContent = var3;
         var8.setListener(var5, var6);
         var8.popupInfo = this.popupInfo;
         return var8;
      }

      public LoadingPopupView asLoading() {
         return this.asLoading(null);
      }

      public LoadingPopupView asLoading(CharSequence var1) {
         return this.asLoading(var1, 0);
      }

      public LoadingPopupView asLoading(CharSequence var1, int var2) {
         this.popupType(PopupType.Center);
         LoadingPopupView var3 = new LoadingPopupView(this.context, var2).setTitle(var1);
         var3.popupInfo = this.popupInfo;
         return var3;
      }

      public XPopup.Builder atView(View var1) {
         this.popupInfo.atView = var1;
         return this;
      }

      public XPopup.Builder autoDismiss(Boolean var1) {
         this.popupInfo.autoDismiss = var1;
         return this;
      }

      public XPopup.Builder autoFocusEditText(boolean var1) {
         this.popupInfo.autoFocusEditText = var1;
         return this;
      }

      public XPopup.Builder autoOpenSoftInput(Boolean var1) {
         this.popupInfo.autoOpenSoftInput = var1;
         return this;
      }

      public XPopup.Builder borderRadius(float var1) {
         this.popupInfo.borderRadius = var1;
         return this;
      }

      public XPopup.Builder customAnimator(PopupAnimator var1) {
         this.popupInfo.customAnimator = var1;
         return this;
      }

      public XPopup.Builder dismissOnBackPressed(Boolean var1) {
         this.popupInfo.isDismissOnBackPressed = var1;
         return this;
      }

      public XPopup.Builder dismissOnTouchOutside(Boolean var1) {
         this.popupInfo.isDismissOnTouchOutside = var1;
         return this;
      }

      public XPopup.Builder enableDrag(boolean var1) {
         this.popupInfo.enableDrag = var1;
         return this;
      }

      public XPopup.Builder enableShowWhenAppBackground(boolean var1) {
         this.popupInfo.enableShowWhenAppBackground = var1;
         return this;
      }

      public XPopup.Builder hasBlurBg(boolean var1) {
         this.popupInfo.hasBlurBg = var1;
         return this;
      }

      public XPopup.Builder hasNavigationBar(boolean var1) {
         this.popupInfo.hasNavigationBar = var1;
         return this;
      }

      public XPopup.Builder hasShadowBg(Boolean var1) {
         this.popupInfo.hasShadowBg = var1;
         return this;
      }

      public XPopup.Builder hasStatusBar(boolean var1) {
         this.popupInfo.hasStatusBar = var1;
         return this;
      }

      public XPopup.Builder hasStatusBarShadow(boolean var1) {
         this.popupInfo.hasStatusBarShadow = var1;
         return this;
      }

      public XPopup.Builder isCenterHorizontal(boolean var1) {
         this.popupInfo.isCenterHorizontal = var1;
         return this;
      }

      public XPopup.Builder isClickThrough(boolean var1) {
         this.popupInfo.isClickThrough = var1;
         return this;
      }

      public XPopup.Builder isDarkTheme(boolean var1) {
         this.popupInfo.isDarkTheme = var1;
         return this;
      }

      public XPopup.Builder isDestroyOnDismiss(boolean var1) {
         this.popupInfo.isDestroyOnDismiss = var1;
         return this;
      }

      public XPopup.Builder isRequestFocus(boolean var1) {
         this.popupInfo.isRequestFocus = var1;
         return this;
      }

      public XPopup.Builder isThreeDrag(boolean var1) {
         this.popupInfo.isThreeDrag = var1;
         return this;
      }

      public XPopup.Builder isViewMode(boolean var1) {
         this.popupInfo.isViewMode = var1;
         return this;
      }

      public XPopup.Builder keepScreenOn(boolean var1) {
         this.popupInfo.keepScreenOn = var1;
         return this;
      }

      public XPopup.Builder maxHeight(int var1) {
         this.popupInfo.maxHeight = var1;
         return this;
      }

      public XPopup.Builder maxWidth(int var1) {
         this.popupInfo.maxWidth = var1;
         return this;
      }

      public XPopup.Builder moveUpToKeyboard(Boolean var1) {
         this.popupInfo.isMoveUpToKeyboard = var1;
         return this;
      }

      public XPopup.Builder navigationBarColor(int var1) {
         this.popupInfo.navigationBarColor = var1;
         return this;
      }

      public XPopup.Builder offsetX(int var1) {
         this.popupInfo.offsetX = var1;
         return this;
      }

      public XPopup.Builder offsetY(int var1) {
         this.popupInfo.offsetY = var1;
         return this;
      }

      public XPopup.Builder popupAnimation(PopupAnimation var1) {
         this.popupInfo.popupAnimation = var1;
         return this;
      }

      public XPopup.Builder popupHeight(int var1) {
         this.popupInfo.popupHeight = var1;
         return this;
      }

      public XPopup.Builder popupPosition(PopupPosition var1) {
         this.popupInfo.popupPosition = var1;
         return this;
      }

      public XPopup.Builder popupType(PopupType var1) {
         this.popupInfo.popupType = var1;
         return this;
      }

      public XPopup.Builder popupWidth(int var1) {
         this.popupInfo.popupWidth = var1;
         return this;
      }

      public XPopup.Builder positionByWindowCenter(boolean var1) {
         this.popupInfo.positionByWindowCenter = var1;
         return this;
      }

      public XPopup.Builder setPopupCallback(XPopupCallback var1) {
         this.popupInfo.xPopupCallback = var1;
         return this;
      }

      public XPopup.Builder shadowBgColor(int var1) {
         this.popupInfo.shadowBgColor = var1;
         return this;
      }

      public XPopup.Builder statusBarBgColor(int var1) {
         this.popupInfo.statusBarBgColor = var1;
         return this;
      }

      public XPopup.Builder watchView(View var1) {
         this.popupInfo.watchView = var1;
         this.popupInfo.watchView.setOnTouchListener(new OnTouchListener(this) {
            final XPopup.Builder this$0;

            {
               this.this$0 = var1;
            }

            public boolean onTouch(View var1, MotionEvent var2) {
               if (var2.getAction() == 0) {
                  this.this$0.popupInfo.touchPoint = new PointF(var2.getRawX(), var2.getRawY());
               }

               return false;
            }
         });
         return this;
      }
   }
}
