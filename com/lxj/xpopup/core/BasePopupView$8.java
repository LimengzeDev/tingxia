package com.lxj.xpopup.core;

import android.view.View;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.util.KeyboardUtils;

class BasePopupView$8 implements Runnable {
   final BasePopupView this$0;

   BasePopupView$8(BasePopupView var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      this.this$0.popupStatus = PopupStatus.Dismiss;
      if (this.this$0.popupInfo != null) {
         if (this.this$0.popupInfo.autoOpenSoftInput) {
            BasePopupView var1 = this.this$0;
            if (var1 instanceof PartShadowPopupView) {
               KeyboardUtils.hideSoftInput(var1);
            }
         }

         this.this$0.onDismiss();
         XPopup.longClickPoint = null;
         if (this.this$0.popupInfo.xPopupCallback != null) {
            this.this$0.popupInfo.xPopupCallback.onDismiss(this.this$0);
         }

         if (this.this$0.dismissWithRunnable != null) {
            this.this$0.dismissWithRunnable.run();
            this.this$0.dismissWithRunnable = null;
         }

         if (this.this$0.popupInfo.isRequestFocus && this.this$0.popupInfo.isViewMode && this.this$0.getWindowDecorView() != null) {
            View var2 = this.this$0.getWindowDecorView().findViewById(16908290);
            if (var2 != null) {
               var2.setFocusable(true);
               var2.setFocusableInTouchMode(true);
            }
         }

         BasePopupView.access$200(this.this$0);
      }
   }
}
