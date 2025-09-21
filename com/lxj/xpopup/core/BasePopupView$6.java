package com.lxj.xpopup.core;

class BasePopupView$6 implements Runnable {
   final BasePopupView this$0;

   BasePopupView$6(BasePopupView var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      BasePopupView var1 = this.this$0;
      var1.delayDismiss((long)(var1.getAnimationDuration() + 50));
   }
}
