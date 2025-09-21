package com.lxj.xpopup.core;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.lxj.xpopup.R;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.PopupDrawerLayout;

public abstract class DrawerPopupView extends BasePopupView {
   public ArgbEvaluator argbEvaluator;
   int currColor;
   int defaultColor;
   protected FrameLayout drawerContentContainer;
   protected PopupDrawerLayout drawerLayout;
   float mFraction = 0.0F;
   Paint paint = new Paint();
   Rect shadowRect;

   public DrawerPopupView(Context var1) {
      super(var1);
      this.argbEvaluator = new ArgbEvaluator();
      this.currColor = 0;
      this.defaultColor = 0;
      this.drawerLayout = (PopupDrawerLayout)this.findViewById(R.id.drawerLayout);
      this.drawerContentContainer = (FrameLayout)this.findViewById(R.id.drawerContentContainer);
      View var2 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.drawerContentContainer, false);
      this.drawerContentContainer.addView(var2);
   }

   public void dismiss() {
      if (this.popupInfo != null) {
         if (this.popupStatus != PopupStatus.Dismissing) {
            this.popupStatus = PopupStatus.Dismissing;
            if (this.popupInfo.autoOpenSoftInput) {
               KeyboardUtils.hideSoftInput(this);
            }

            this.clearFocus();
            this.doStatusBarColorTransform(false);
            this.drawerLayout.close();
         }
      }
   }

   protected void dispatchDraw(Canvas var1) {
      super.dispatchDraw(var1);
      if (this.popupInfo != null && this.popupInfo.hasStatusBarShadow) {
         if (this.shadowRect == null) {
            this.shadowRect = new Rect(0, 0, this.getMeasuredWidth(), XPopupUtils.getStatusBarHeight());
         }

         this.paint.setColor((Integer)this.argbEvaluator.evaluate(this.mFraction, this.defaultColor, this.getStatusBarBgColor()));
         var1.drawRect(this.shadowRect, this.paint);
      }
   }

   protected void doAfterDismiss() {
      if (this.popupInfo != null && this.popupInfo.autoOpenSoftInput) {
         KeyboardUtils.hideSoftInput(this);
      }

      this.handler.removeCallbacks(this.doAfterDismissTask);
      this.handler.postDelayed(this.doAfterDismissTask, 0L);
   }

   public void doDismissAnimation() {
   }

   public void doShowAnimation() {
      this.drawerLayout.open();
      this.doStatusBarColorTransform(true);
   }

   public void doStatusBarColorTransform(boolean var1) {
      if (this.popupInfo != null && this.popupInfo.hasStatusBarShadow) {
         ArgbEvaluator var4 = this.argbEvaluator;
         int var3 = 0;
         int var2;
         if (var1) {
            var2 = 0;
         } else {
            var2 = this.getStatusBarBgColor();
         }

         if (var1) {
            var3 = this.getStatusBarBgColor();
         }

         ValueAnimator var5 = ValueAnimator.ofObject(var4, new Object[]{var2, var3});
         var5.addUpdateListener(new AnimatorUpdateListener(this) {
            final DrawerPopupView this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               this.this$0.currColor = (Integer)var1.getAnimatedValue();
               this.this$0.postInvalidate();
            }
         });
         var5.setDuration((long)this.getAnimationDuration()).start();
      }
   }

   protected int getInnerLayoutId() {
      return R.layout._xpopup_drawer_popup_view;
   }

   protected PopupAnimator getPopupAnimator() {
      return null;
   }

   public View getPopupImplView() {
      return this.drawerContentContainer.getChildAt(0);
   }

   protected void initPopupContent() {
      super.initPopupContent();
      this.drawerLayout.setBgAnimator(this.shadowBgAnimator);
      this.drawerLayout.enableShadow = this.popupInfo.hasShadowBg;
      this.drawerLayout.isDismissOnTouchOutside = this.popupInfo.isDismissOnTouchOutside;
      this.drawerLayout.setOnCloseListener(new PopupDrawerLayout.OnCloseListener(this) {
         final DrawerPopupView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onClose() {
            this.this$0.beforeDismiss();
            if (this.this$0.popupInfo != null && this.this$0.popupInfo.xPopupCallback != null) {
               this.this$0.popupInfo.xPopupCallback.beforeDismiss(this.this$0);
            }

            this.this$0.doAfterDismiss();
         }

         @Override
         public void onDrag(int var1, float var2, boolean var3) {
            this.this$0.drawerLayout.isDrawStatusBarShadow = this.this$0.popupInfo.hasStatusBarShadow;
            if (this.this$0.popupInfo != null && this.this$0.popupInfo.xPopupCallback != null) {
               this.this$0.popupInfo.xPopupCallback.onDrag(this.this$0, var1, var2, var3);
            }

            this.this$0.mFraction = var2;
            this.this$0.postInvalidate();
         }

         @Override
         public void onOpen() {
         }
      });
      this.getPopupImplView().setTranslationX((float)this.popupInfo.offsetX);
      this.getPopupImplView().setTranslationY((float)this.popupInfo.offsetY);
      PopupDrawerLayout var2 = this.drawerLayout;
      PopupPosition var1;
      if (this.popupInfo.popupPosition == null) {
         var1 = PopupPosition.Left;
      } else {
         var1 = this.popupInfo.popupPosition;
      }

      var2.setDrawerPosition(var1);
      this.drawerLayout.enableDrag = this.popupInfo.enableDrag;
   }
}
