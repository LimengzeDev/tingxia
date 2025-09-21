package com.lxj.xpopup.core;

import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.util.XPopupUtils;

class BasePopupView$3 implements Runnable {
   final BasePopupView this$0;

   BasePopupView$3(BasePopupView var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      this.this$0.popupStatus = PopupStatus.Show;
      this.this$0.onShow();
      BasePopupView var1 = this.this$0;
      if (var1 instanceof FullScreenPopupView) {
         var1.focusAndProcessBackPress();
      }

      if (this.this$0.popupInfo != null && this.this$0.popupInfo.xPopupCallback != null) {
         this.this$0.popupInfo.xPopupCallback.onShow(this.this$0);
      }

      if (this.this$0.getHostWindow() != null
         && XPopupUtils.getDecorViewInvisibleHeight(this.this$0.getHostWindow()) > 0
         && !BasePopupView.access$100(this.this$0)) {
         XPopupUtils.moveUpToKeyboard(XPopupUtils.getDecorViewInvisibleHeight(this.this$0.getHostWindow()), this.this$0);
      }
   }
}
