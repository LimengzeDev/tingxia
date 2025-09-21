package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.lxj.xpopup.R.id;
import com.lxj.xpopup.R.layout;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.core.BottomPopupView.1;
import com.lxj.xpopup.core.BottomPopupView.2;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.SmartDragLayout;

public class BottomPopupView extends BasePopupView {
   protected SmartDragLayout bottomPopupContainer = (SmartDragLayout)this.findViewById(id.bottomPopupContainer);

   public BottomPopupView(Context var1) {
      super(var1);
   }

   protected void addInnerContent() {
      View var1 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.bottomPopupContainer, false);
      this.bottomPopupContainer.addView(var1);
   }

   @Override
   public void dismiss() {
      if (this.popupInfo != null) {
         if (this.popupStatus != PopupStatus.Dismissing) {
            this.popupStatus = PopupStatus.Dismissing;
            if (this.popupInfo.autoOpenSoftInput) {
               KeyboardUtils.hideSoftInput(this);
            }

            this.clearFocus();
            this.bottomPopupContainer.close();
         }
      }
   }

   @Override
   protected void doAfterDismiss() {
      if (this.popupInfo != null && this.popupInfo.autoOpenSoftInput) {
         KeyboardUtils.hideSoftInput(this);
      }

      this.handler.removeCallbacks(this.doAfterDismissTask);
      this.handler.postDelayed(this.doAfterDismissTask, 0L);
   }

   @Override
   public void doDismissAnimation() {
      if (this.popupInfo.hasBlurBg && this.blurAnimator != null) {
         this.blurAnimator.animateDismiss();
      }

      this.bottomPopupContainer.close();
   }

   @Override
   public void doShowAnimation() {
      if (this.popupInfo.hasBlurBg && this.blurAnimator != null) {
         this.blurAnimator.animateShow();
      }

      this.bottomPopupContainer.open();
   }

   @Override
   protected int getImplLayoutId() {
      return 0;
   }

   @Override
   protected int getInnerLayoutId() {
      return layout._xpopup_bottom_popup_view;
   }

   @Override
   protected int getMaxWidth() {
      int var1;
      if (this.popupInfo.maxWidth == 0) {
         var1 = XPopupUtils.getWindowWidth(this.getContext());
      } else {
         var1 = this.popupInfo.maxWidth;
      }

      return var1;
   }

   @Override
   protected PopupAnimator getPopupAnimator() {
      return null;
   }

   @Override
   protected void initPopupContent() {
      super.initPopupContent();
      if (this.bottomPopupContainer.getChildCount() == 0) {
         this.addInnerContent();
      }

      this.bottomPopupContainer.setDuration(this.getAnimationDuration());
      this.bottomPopupContainer.enableDrag(this.popupInfo.enableDrag);
      this.bottomPopupContainer.dismissOnTouchOutside(this.popupInfo.isDismissOnTouchOutside);
      this.bottomPopupContainer.isThreeDrag(this.popupInfo.isThreeDrag);
      this.getPopupImplView().setTranslationX((float)this.popupInfo.offsetX);
      this.getPopupImplView().setTranslationY((float)this.popupInfo.offsetY);
      XPopupUtils.applyPopupSize(
         (ViewGroup)this.getPopupContentView(), this.getMaxWidth(), this.getMaxHeight(), this.getPopupWidth(), this.getPopupHeight(), null
      );
      this.bottomPopupContainer.setOnCloseListener(new 1(this));
      this.bottomPopupContainer.setOnClickListener(new 2(this));
   }
}
