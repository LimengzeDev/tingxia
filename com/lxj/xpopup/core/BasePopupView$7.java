package com.lxj.xpopup.core;

class BasePopupView$7 implements Runnable {
   final BasePopupView this$0;

   BasePopupView$7(BasePopupView var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      this.this$0.dismiss();
   }
}
