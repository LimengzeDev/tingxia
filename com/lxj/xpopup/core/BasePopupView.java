package com.lxj.xpopup.core;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.Lifecycle.Event;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.animator.BlurAnimator;
import com.lxj.xpopup.animator.EmptyAnimator;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScaleAlphaAnimator;
import com.lxj.xpopup.animator.ScrollScaleAnimator;
import com.lxj.xpopup.animator.ShadowBgAnimator;
import com.lxj.xpopup.animator.TranslateAlphaAnimator;
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.core.BasePopupView.1;
import com.lxj.xpopup.core.BasePopupView.2;
import com.lxj.xpopup.core.BasePopupView.3;
import com.lxj.xpopup.core.BasePopupView.4;
import com.lxj.xpopup.core.BasePopupView.5;
import com.lxj.xpopup.core.BasePopupView.6;
import com.lxj.xpopup.core.BasePopupView.7;
import com.lxj.xpopup.core.BasePopupView.8;
import com.lxj.xpopup.core.BasePopupView.9;
import com.lxj.xpopup.core.BasePopupView.BackPressListener;
import com.lxj.xpopup.core.BasePopupView.ShowSoftInputTask;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.util.XPopupUtils;
import java.util.ArrayList;
import java.util.List;

public abstract class BasePopupView extends FrameLayout implements LifecycleObserver {
   private final Runnable attachTask;
   protected BlurAnimator blurAnimator;
   public FullScreenDialog dialog;
   Runnable dismissWithRunnable;
   protected Runnable doAfterDismissTask;
   protected Runnable doAfterShowTask;
   protected Handler handler;
   private boolean hasModifySoftMode;
   private boolean hasMoveUp;
   private final Runnable initTask;
   protected boolean isCreated;
   protected PopupAnimator popupContentAnimator;
   public PopupInfo popupInfo;
   public PopupStatus popupStatus = PopupStatus.Dismiss;
   private int preSoftMode;
   protected ShadowBgAnimator shadowBgAnimator;
   private ShowSoftInputTask showSoftInputTask;
   private final int touchSlop;
   private float x;
   private float y;

   public BasePopupView(Context var1) {
      super(var1);
      this.isCreated = false;
      this.hasModifySoftMode = false;
      this.preSoftMode = -1;
      this.hasMoveUp = false;
      this.handler = new Handler(Looper.getMainLooper());
      this.attachTask = new 1(this);
      this.initTask = new 2(this);
      this.doAfterShowTask = new 3(this);
      this.doAfterDismissTask = new 8(this);
      if (!(var1 instanceof Application)) {
         this.touchSlop = ViewConfiguration.get(var1).getScaledTouchSlop();
         View var2 = LayoutInflater.from(var1).inflate(this.getInnerLayoutId(), this, false);
         var2.setAlpha(0.0F);
         this.addView(var2);
      } else {
         throw new IllegalArgumentException("XPopup的Context必须是Activity类型！");
      }
   }

   private void attachToHost() {
      if (this.popupInfo != null) {
         if (this.getContext() instanceof FragmentActivity) {
            ((FragmentActivity)this.getContext()).getLifecycle().addObserver(this);
         }

         if (this.popupInfo.isViewMode) {
            ViewGroup var3 = (ViewGroup)((Activity)this.getContext()).getWindow().getDecorView();
            byte var2 = 0;
            int var1 = var2;
            if (VERSION.SDK_INT >= 21) {
               View var4 = var3.findViewById(16908336);
               var1 = var2;
               if (var4 != null) {
                  var1 = var4.getMeasuredHeight();
               }
            }

            if (this.getParent() != null) {
               ((ViewGroup)this.getParent()).removeView(this);
            }

            var3.addView(this, new LayoutParams(-1, var3.getMeasuredHeight() - var1));
         } else {
            if (this.dialog == null) {
               this.dialog = new FullScreenDialog(this.getContext()).setContent(this);
            }

            this.dialog.show();
         }
      } else {
         throw new IllegalArgumentException("如果弹窗对象是复用的，则不要设置isDestroyOnDismiss(true)");
      }
   }

   private void detachFromHost() {
      PopupInfo var1 = this.popupInfo;
      if (var1 != null && var1.isViewMode) {
         ViewGroup var3 = (ViewGroup)this.getParent();
         if (var3 != null) {
            var3.removeView(this);
         }
      } else {
         FullScreenDialog var2 = this.dialog;
         if (var2 != null) {
            var2.dismiss();
         }
      }
   }

   private void passClickThrough(MotionEvent var1) {
      PopupInfo var3 = this.popupInfo;
      if (var3 != null && var3.isClickThrough) {
         if (this.popupInfo.isViewMode) {
            ViewGroup var5 = (ViewGroup)((Activity)this.getContext()).getWindow().getDecorView();

            for (int var2 = 0; var2 < var5.getChildCount(); var2++) {
               View var4 = var5.getChildAt(var2);
               if (var4 != this) {
                  var4.dispatchTouchEvent(var1);
               }
            }
         } else {
            ((Activity)this.getContext()).dispatchTouchEvent(var1);
         }
      }
   }

   protected void applyDarkTheme() {
   }

   protected void applyLightTheme() {
   }

   protected void beforeDismiss() {
   }

   protected void beforeShow() {
   }

   public void delayDismiss(long var1) {
      long var3 = var1;
      if (var1 < 0L) {
         var3 = 0L;
      }

      this.handler.postDelayed(new 7(this), var3);
   }

   public void delayDismissWith(long var1, Runnable var3) {
      this.dismissWithRunnable = var3;
      this.delayDismiss(var1);
   }

   public void destroy() {
      PopupInfo var1 = this.popupInfo;
      if (var1 != null) {
         var1.atView = null;
         this.popupInfo.watchView = null;
         this.popupInfo.xPopupCallback = null;
         if (this.popupInfo.customAnimator != null && this.popupInfo.customAnimator.targetView != null) {
            this.popupInfo.customAnimator.targetView.animate().cancel();
         }

         if (this.popupInfo.isViewMode) {
            this.tryRemoveFragments();
         }

         if (this.popupInfo.isDestroyOnDismiss) {
            this.popupInfo = null;
         }
      }

      FullScreenDialog var2 = this.dialog;
      if (var2 != null) {
         var2.contentView = null;
         this.dialog = null;
      }

      ShadowBgAnimator var3 = this.shadowBgAnimator;
      if (var3 != null && var3.targetView != null) {
         this.shadowBgAnimator.targetView.animate().cancel();
      }

      BlurAnimator var4 = this.blurAnimator;
      if (var4 != null && var4.targetView != null) {
         this.blurAnimator.targetView.animate().cancel();
         if (this.blurAnimator.decorBitmap != null && !this.blurAnimator.decorBitmap.isRecycled()) {
            this.blurAnimator.decorBitmap.recycle();
            this.blurAnimator.decorBitmap = null;
         }
      }
   }

   public void dismiss() {
      this.handler.removeCallbacks(this.attachTask);
      this.handler.removeCallbacks(this.initTask);
      if (this.popupStatus != PopupStatus.Dismissing && this.popupStatus != PopupStatus.Dismiss) {
         this.popupStatus = PopupStatus.Dismissing;
         this.clearFocus();
         PopupInfo var1 = this.popupInfo;
         if (var1 != null && var1.xPopupCallback != null) {
            this.popupInfo.xPopupCallback.beforeDismiss(this);
         }

         this.beforeDismiss();
         this.doDismissAnimation();
         this.doAfterDismiss();
      }
   }

   public void dismissOrHideSoftInput() {
      if (KeyboardUtils.sDecorViewInvisibleHeightPre == 0) {
         this.dismiss();
      } else {
         KeyboardUtils.hideSoftInput(this);
      }
   }

   public void dismissWith(Runnable var1) {
      this.dismissWithRunnable = var1;
      this.dismiss();
   }

   protected void doAfterDismiss() {
      PopupInfo var1 = this.popupInfo;
      if (var1 != null && var1.autoOpenSoftInput && !(this instanceof PartShadowPopupView)) {
         KeyboardUtils.hideSoftInput(this);
      }

      this.handler.removeCallbacks(this.doAfterDismissTask);
      this.handler.postDelayed(this.doAfterDismissTask, (long)this.getAnimationDuration());
   }

   protected void doAfterShow() {
      this.handler.removeCallbacks(this.doAfterShowTask);
      this.handler.postDelayed(this.doAfterShowTask, (long)this.getAnimationDuration());
   }

   protected void doDismissAnimation() {
      PopupInfo var1 = this.popupInfo;
      if (var1 != null) {
         label25: {
            if (var1.hasShadowBg && !this.popupInfo.hasBlurBg) {
               ShadowBgAnimator var2 = this.shadowBgAnimator;
               if (var2 != null) {
                  var2.animateDismiss();
                  break label25;
               }
            }

            if (this.popupInfo.hasBlurBg) {
               BlurAnimator var3 = this.blurAnimator;
               if (var3 != null) {
                  var3.animateDismiss();
               }
            }
         }

         PopupAnimator var4 = this.popupContentAnimator;
         if (var4 != null) {
            var4.animateDismiss();
         }
      }
   }

   protected void doShowAnimation() {
      PopupInfo var1 = this.popupInfo;
      if (var1 != null) {
         label25: {
            if (var1.hasShadowBg && !this.popupInfo.hasBlurBg) {
               ShadowBgAnimator var2 = this.shadowBgAnimator;
               if (var2 != null) {
                  var2.animateShow();
                  break label25;
               }
            }

            if (this.popupInfo.hasBlurBg) {
               BlurAnimator var3 = this.blurAnimator;
               if (var3 != null) {
                  var3.animateShow();
               }
            }
         }

         PopupAnimator var4 = this.popupContentAnimator;
         if (var4 != null) {
            var4.animateShow();
         }
      }
   }

   public void focusAndProcessBackPress() {
      PopupInfo var2 = this.popupInfo;
      if (var2 != null && var2.isRequestFocus) {
         this.setFocusableInTouchMode(true);
         this.setFocusable(true);
         this.requestFocus();
         if (VERSION.SDK_INT >= 28) {
            this.addOnUnhandledKeyEventListener(new 4(this));
         } else {
            this.setOnKeyListener(new BackPressListener(this));
         }

         ArrayList var4 = new ArrayList();
         XPopupUtils.findAllEditText(var4, (ViewGroup)this.getPopupContentView());
         if (var4.size() > 0) {
            if (this.popupInfo.isViewMode) {
               this.preSoftMode = this.getHostWindow().getAttributes().softInputMode;
               this.getHostWindow().setSoftInputMode(16);
               this.hasModifySoftMode = true;
            }

            for (int var1 = 0; var1 < var4.size(); var1++) {
               EditText var3 = (EditText)var4.get(var1);
               if (VERSION.SDK_INT >= 28) {
                  var3.addOnUnhandledKeyEventListener(new 5(this));
               } else if (!XPopupUtils.hasSetKeyListener(var3)) {
                  var3.setOnKeyListener(new BackPressListener(this));
               }

               if (var1 == 0) {
                  if (this.popupInfo.autoFocusEditText) {
                     var3.setFocusable(true);
                     var3.setFocusableInTouchMode(true);
                     var3.requestFocus();
                     if (this.popupInfo.autoOpenSoftInput) {
                        this.showSoftInput(var3);
                     }
                  } else if (this.popupInfo.autoOpenSoftInput) {
                     this.showSoftInput(this);
                  }
               }
            }
         } else if (this.popupInfo.autoOpenSoftInput) {
            this.showSoftInput(this);
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected PopupAnimator genAnimatorByPopupType() {
      PopupInfo var1 = this.popupInfo;
      if (var1 != null && var1.popupAnimation != null) {
         switch (9.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupInfo.popupAnimation.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
               return new ScaleAlphaAnimator(this.getPopupContentView(), this.getAnimationDuration(), this.popupInfo.popupAnimation);
            case 6:
            case 7:
            case 8:
            case 9:
               return new TranslateAlphaAnimator(this.getPopupContentView(), this.getAnimationDuration(), this.popupInfo.popupAnimation);
            case 10:
            case 11:
            case 12:
            case 13:
               return new TranslateAnimator(this.getPopupContentView(), this.getAnimationDuration(), this.popupInfo.popupAnimation);
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
               return new ScrollScaleAnimator(this.getPopupContentView(), this.getAnimationDuration(), this.popupInfo.popupAnimation);
            case 22:
               return new EmptyAnimator(this.getPopupContentView(), this.getAnimationDuration());
            default:
               return null;
         }
      } else {
         return null;
      }
   }

   public int getAnimationDuration() {
      PopupInfo var2 = this.popupInfo;
      if (var2 == null) {
         return 0;
      } else if (var2.popupAnimation == PopupAnimation.NoAnimation) {
         return 1;
      } else {
         int var1;
         if (this.popupInfo.animationDuration >= 0) {
            var1 = this.popupInfo.animationDuration;
         } else {
            var1 = XPopup.getAnimationDuration() + 1;
         }

         return var1;
      }
   }

   public Window getHostWindow() {
      PopupInfo var1 = this.popupInfo;
      if (var1 != null && var1.isViewMode) {
         return ((Activity)this.getContext()).getWindow();
      } else {
         FullScreenDialog var2 = this.dialog;
         Window var3;
         if (var2 == null) {
            var3 = null;
         } else {
            var3 = var2.getWindow();
         }

         return var3;
      }
   }

   protected int getImplLayoutId() {
      return -1;
   }

   protected abstract int getInnerLayoutId();

   protected List<String> getInternalFragmentNames() {
      return null;
   }

   protected int getMaxHeight() {
      return this.popupInfo.maxHeight;
   }

   protected int getMaxWidth() {
      return this.popupInfo.maxWidth;
   }

   protected PopupAnimator getPopupAnimator() {
      return null;
   }

   public View getPopupContentView() {
      return this.getChildAt(0);
   }

   protected int getPopupHeight() {
      return this.popupInfo.popupHeight;
   }

   public View getPopupImplView() {
      return ((ViewGroup)this.getPopupContentView()).getChildAt(0);
   }

   protected int getPopupWidth() {
      return this.popupInfo.popupWidth;
   }

   public int getShadowBgColor() {
      PopupInfo var2 = this.popupInfo;
      int var1;
      if (var2 != null && var2.shadowBgColor != 0) {
         var1 = this.popupInfo.shadowBgColor;
      } else {
         var1 = XPopup.getShadowBgColor();
      }

      return var1;
   }

   public int getStatusBarBgColor() {
      PopupInfo var2 = this.popupInfo;
      int var1;
      if (var2 != null && var2.statusBarBgColor != 0) {
         var1 = this.popupInfo.statusBarBgColor;
      } else {
         var1 = XPopup.getStatusBarBgColor();
      }

      return var1;
   }

   protected View getWindowDecorView() {
      return this.getHostWindow() == null ? null : (ViewGroup)this.getHostWindow().getDecorView();
   }

   protected void init() {
      if (this.shadowBgAnimator == null) {
         this.shadowBgAnimator = new ShadowBgAnimator(this, this.getAnimationDuration(), this.getShadowBgColor());
      }

      if (this.popupInfo.hasBlurBg) {
         BlurAnimator var1 = new BlurAnimator(this, this.getShadowBgColor());
         this.blurAnimator = var1;
         var1.hasShadowBg = this.popupInfo.hasShadowBg;
         this.blurAnimator.decorBitmap = XPopupUtils.view2Bitmap(XPopupUtils.context2Activity(this).getWindow().getDecorView());
      }

      if (this instanceof AttachPopupView || this instanceof BubbleAttachPopupView || this instanceof PartShadowPopupView || this instanceof PositionPopupView) {
         this.initPopupContent();
      } else if (!this.isCreated) {
         this.initPopupContent();
      }

      if (!this.isCreated) {
         this.isCreated = true;
         this.onCreate();
         if (this.popupInfo.xPopupCallback != null) {
            this.popupInfo.xPopupCallback.onCreated(this);
         }
      }

      this.handler.postDelayed(this.initTask, 10L);
   }

   protected void initAnimator() {
      this.getPopupContentView().setAlpha(1.0F);
      if (this.popupInfo.customAnimator != null) {
         PopupAnimator var1 = this.popupInfo.customAnimator;
         this.popupContentAnimator = var1;
         var1.targetView = this.getPopupContentView();
      } else {
         PopupAnimator var2 = this.genAnimatorByPopupType();
         this.popupContentAnimator = var2;
         if (var2 == null) {
            this.popupContentAnimator = this.getPopupAnimator();
         }
      }

      if (this.popupInfo.hasShadowBg) {
         this.shadowBgAnimator.initAnimator();
      }

      if (this.popupInfo.hasBlurBg) {
         BlurAnimator var3 = this.blurAnimator;
         if (var3 != null) {
            var3.initAnimator();
         }
      }

      PopupAnimator var4 = this.popupContentAnimator;
      if (var4 != null) {
         var4.initAnimator();
      }
   }

   protected void initPopupContent() {
   }

   public boolean isDismiss() {
      boolean var1;
      if (this.popupStatus == PopupStatus.Dismiss) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isShow() {
      boolean var1;
      if (this.popupStatus != PopupStatus.Dismiss) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void onCreate() {
   }

   @OnLifecycleEvent(Event.ON_DESTROY)
   public void onDestroy() {
      this.onDetachedFromWindow();
      this.detachFromHost();
      this.destroy();
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.handler.removeCallbacksAndMessages(null);
      if (this.popupInfo != null) {
         if (this.getWindowDecorView() != null) {
            KeyboardUtils.removeLayoutChangeListener(this.getWindowDecorView(), this);
         }

         if (this.popupInfo.isViewMode && this.hasModifySoftMode) {
            this.getHostWindow().setSoftInputMode(this.preSoftMode);
            this.hasModifySoftMode = false;
         }

         if (this.popupInfo.isDestroyOnDismiss) {
            this.destroy();
         }
      }

      if (this.getContext() != null && this.getContext() instanceof FragmentActivity) {
         ((FragmentActivity)this.getContext()).getLifecycle().removeObserver(this);
      }

      this.popupStatus = PopupStatus.Dismiss;
      this.showSoftInputTask = null;
      this.hasMoveUp = false;
   }

   protected void onDismiss() {
   }

   protected void onKeyboardHeightChange(int var1) {
   }

   protected void onShow() {
   }

   public boolean onTouchEvent(MotionEvent var1) {
      Rect var8 = new Rect();
      Rect var7 = new Rect();
      this.getPopupContentView().getGlobalVisibleRect(var8);
      if (!XPopupUtils.isInRect(var1.getX(), var1.getY(), var8)) {
         int var6 = var1.getAction();
         if (var6 != 0) {
            if (var6 == 1 || var6 == 2 || var6 == 3) {
               float var3 = var1.getX();
               float var4 = this.x;
               float var5 = var1.getY();
               float var2 = this.y;
               var2 = (float)Math.sqrt(Math.pow((double)(var3 - var4), 2.0) + Math.pow((double)(var5 - var2), 2.0));
               if (!XPopupUtils.isInRect(var1.getX(), var1.getY(), var7)) {
                  this.passClickThrough(var1);
               }

               if (var2 < (float)this.touchSlop) {
                  PopupInfo var9 = this.popupInfo;
                  if (var9 != null && var9.isDismissOnTouchOutside) {
                     this.dismiss();
                     this.getPopupImplView().getGlobalVisibleRect(var7);
                  }
               }

               this.x = 0.0F;
               this.y = 0.0F;
            }
         } else {
            this.x = var1.getX();
            this.y = var1.getY();
            this.passClickThrough(var1);
         }
      }

      return true;
   }

   protected boolean processKeyEvent(int var1, KeyEvent var2) {
      if (var1 == 4 && var2.getAction() == 1) {
         PopupInfo var3 = this.popupInfo;
         if (var3 != null) {
            if (var3.isDismissOnBackPressed && (this.popupInfo.xPopupCallback == null || !this.popupInfo.xPopupCallback.onBackPressed(this))) {
               this.dismissOrHideSoftInput();
            }

            return true;
         }
      }

      return false;
   }

   public BasePopupView show() {
      Activity var1 = XPopupUtils.context2Activity(this);
      if (var1 != null
         && !var1.isFinishing()
         && this.popupInfo != null
         && this.popupStatus != PopupStatus.Showing
         && this.popupStatus != PopupStatus.Dismissing) {
         this.popupStatus = PopupStatus.Showing;
         if (this.popupInfo.isRequestFocus) {
            KeyboardUtils.hideSoftInput(var1.getWindow());
         }

         if (!this.popupInfo.isViewMode) {
            FullScreenDialog var2 = this.dialog;
            if (var2 != null && var2.isShowing()) {
               return this;
            }
         }

         this.handler.post(this.attachTask);
      }

      return this;
   }

   protected void showSoftInput(View var1) {
      if (this.popupInfo != null) {
         ShowSoftInputTask var2 = this.showSoftInputTask;
         if (var2 == null) {
            this.showSoftInputTask = new ShowSoftInputTask(var1);
         } else {
            this.handler.removeCallbacks(var2);
         }

         this.handler.postDelayed(this.showSoftInputTask, 10L);
      }
   }

   public void smartDismiss() {
      this.handler.post(new 6(this));
   }

   public void toggle() {
      if (this.isShow()) {
         this.dismiss();
      } else {
         this.show();
      }
   }

   protected void tryRemoveFragments() {
      if (this.getContext() instanceof FragmentActivity) {
         FragmentManager var3 = ((FragmentActivity)this.getContext()).getSupportFragmentManager();
         List var4 = var3.getFragments();
         List var2 = this.getInternalFragmentNames();
         if (var4 != null && var4.size() > 0 && var2 != null) {
            for (int var1 = 0; var1 < var4.size(); var1++) {
               if (var2.contains(((Fragment)var4.get(var1)).getClass().getSimpleName())) {
                  var3.beginTransaction().remove((Fragment)var4.get(var1)).commitAllowingStateLoss();
               }
            }
         }
      }
   }
}
