package com.lxj.xpopup.core;

import com.lxj.xpopup.widget.SmartDragLayout;

class BottomPopupView$1 implements SmartDragLayout.OnCloseListener {
   final BottomPopupView this$0;

   BottomPopupView$1(BottomPopupView var1) {
      this.this$0 = var1;
   }

   @Override
   public void onClose() {
      this.this$0.beforeDismiss();
      if (this.this$0.popupInfo.xPopupCallback != null) {
         this.this$0.popupInfo.xPopupCallback.beforeDismiss(this.this$0);
      }

      this.this$0.doAfterDismiss();
   }

   @Override
   public void onDrag(int var1, float var2, boolean var3) {
      if (this.this$0.popupInfo != null) {
         if (this.this$0.popupInfo.xPopupCallback != null) {
            this.this$0.popupInfo.xPopupCallback.onDrag(this.this$0, var1, var2, var3);
         }

         if (this.this$0.popupInfo.hasShadowBg && !this.this$0.popupInfo.hasBlurBg) {
            BottomPopupView var4 = this.this$0;
            var4.setBackgroundColor(var4.shadowBgAnimator.calculateBgColor(var2));
         }
      }
   }

   @Override
   public void onOpen() {
   }
}
