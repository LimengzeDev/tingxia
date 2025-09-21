package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import com.lxj.xpopup.R.color;
import com.lxj.xpopup.R.id;
import com.lxj.xpopup.R.layout;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScaleAlphaAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.util.XPopupUtils;

public class CenterPopupView extends BasePopupView {
   protected int bindItemLayoutId;
   protected int bindLayoutId;
   protected FrameLayout centerPopupContainer = (FrameLayout)this.findViewById(id.centerPopupContainer);
   protected View contentView;

   public CenterPopupView(Context var1) {
      super(var1);
   }

   protected void addInnerContent() {
      View var1 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.centerPopupContainer, false);
      this.contentView = var1;
      LayoutParams var2 = (LayoutParams)var1.getLayoutParams();
      var2.gravity = 17;
      this.centerPopupContainer.addView(this.contentView, var2);
   }

   @Override
   protected void applyDarkTheme() {
      super.applyDarkTheme();
      this.centerPopupContainer.setBackground(XPopupUtils.createDrawable(this.getResources().getColor(color._xpopup_dark_color), this.popupInfo.borderRadius));
   }

   @Override
   protected void applyLightTheme() {
      super.applyLightTheme();
      this.centerPopupContainer.setBackground(XPopupUtils.createDrawable(this.getResources().getColor(color._xpopup_light_color), this.popupInfo.borderRadius));
   }

   protected void applyTheme() {
      if (this.bindLayoutId == 0) {
         if (this.popupInfo.isDarkTheme) {
            this.applyDarkTheme();
         } else {
            this.applyLightTheme();
         }
      }
   }

   @Override
   protected int getImplLayoutId() {
      return 0;
   }

   @Override
   protected int getInnerLayoutId() {
      return layout._xpopup_center_popup_view;
   }

   @Override
   protected int getMaxWidth() {
      int var1;
      if (this.popupInfo.maxWidth == 0) {
         var1 = (int)((float)XPopupUtils.getWindowWidth(this.getContext()) * 0.8F);
      } else {
         var1 = this.popupInfo.maxWidth;
      }

      return var1;
   }

   @Override
   protected PopupAnimator getPopupAnimator() {
      return new ScaleAlphaAnimator(this.getPopupContentView(), this.getAnimationDuration(), PopupAnimation.ScaleAlphaFromCenter);
   }

   @Override
   protected void initPopupContent() {
      super.initPopupContent();
      if (this.centerPopupContainer.getChildCount() == 0) {
         this.addInnerContent();
      }

      this.getPopupContentView().setTranslationX((float)this.popupInfo.offsetX);
      this.getPopupContentView().setTranslationY((float)this.popupInfo.offsetY);
      XPopupUtils.applyPopupSize(
         (ViewGroup)this.getPopupContentView(), this.getMaxWidth(), this.getMaxHeight(), this.getPopupWidth(), this.getPopupHeight(), null
      );
   }

   @Override
   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.setTranslationY(0.0F);
   }
}
