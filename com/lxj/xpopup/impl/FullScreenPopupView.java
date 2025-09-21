package com.lxj.xpopup.impl;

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
import com.lxj.xpopup.animator.TranslateAnimator;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.XPopupUtils;

public class FullScreenPopupView extends BasePopupView {
   public ArgbEvaluator argbEvaluator = new ArgbEvaluator();
   protected View contentView;
   int currColor;
   protected FrameLayout fullPopupContainer;
   Paint paint = new Paint();
   Rect shadowRect;

   public FullScreenPopupView(Context var1) {
      super(var1);
      this.currColor = 0;
      this.fullPopupContainer = (FrameLayout)this.findViewById(R.id.fullPopupContainer);
   }

   protected void addInnerContent() {
      View var1 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.fullPopupContainer, false);
      this.contentView = var1;
      this.fullPopupContainer.addView(var1);
   }

   protected void dispatchDraw(Canvas var1) {
      super.dispatchDraw(var1);
      if (this.popupInfo != null && this.popupInfo.hasStatusBarShadow) {
         this.paint.setColor(this.currColor);
         Rect var2 = new Rect(0, 0, this.getMeasuredWidth(), XPopupUtils.getStatusBarHeight());
         this.shadowRect = var2;
         var1.drawRect(var2, this.paint);
      }
   }

   protected void doDismissAnimation() {
      super.doDismissAnimation();
      this.doStatusBarColorTransform(false);
   }

   protected void doShowAnimation() {
      super.doShowAnimation();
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
            final FullScreenPopupView this$0;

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
      return R.layout._xpopup_fullscreen_popup_view;
   }

   protected PopupAnimator getPopupAnimator() {
      return new TranslateAnimator(this.getPopupContentView(), this.getAnimationDuration(), PopupAnimation.TranslateFromBottom);
   }

   protected void initPopupContent() {
      super.initPopupContent();
      if (this.fullPopupContainer.getChildCount() == 0) {
         this.addInnerContent();
      }

      this.getPopupContentView().setTranslationX((float)this.popupInfo.offsetX);
      this.getPopupContentView().setTranslationY((float)this.popupInfo.offsetY);
   }

   protected void onDetachedFromWindow() {
      if (this.popupInfo != null) {
         this.getPopupContentView().setTranslationX((float)this.popupInfo.offsetX);
      }

      if (this.popupInfo != null) {
         this.getPopupContentView().setTranslationY((float)this.popupInfo.offsetY);
      }

      super.onDetachedFromWindow();
   }
}
