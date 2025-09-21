package com.lxj.xpopup.core;

import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;

class BasePopupView$2 implements Runnable {
   final BasePopupView this$0;

   BasePopupView$2(BasePopupView var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      if (this.this$0.getHostWindow() != null) {
         if (this.this$0.popupInfo.xPopupCallback != null) {
            this.this$0.popupInfo.xPopupCallback.beforeShow(this.this$0);
         }

         this.this$0.beforeShow();
         BasePopupView var1 = this.this$0;
         if (!(var1 instanceof FullScreenPopupView)) {
            var1.focusAndProcessBackPress();
         }

         var1 = this.this$0;
         if (!(var1 instanceof AttachPopupView)
            && !(var1 instanceof BubbleAttachPopupView)
            && !(var1 instanceof PositionPopupView)
            && !(var1 instanceof PartShadowPopupView)) {
            var1.initAnimator();
            this.this$0.doShowAnimation();
            this.this$0.doAfterShow();
         }
      }
   }
}
