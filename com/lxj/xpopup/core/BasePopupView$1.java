package com.lxj.xpopup.core;

import com.lxj.xpopup.util.KeyboardUtils;

class BasePopupView$1 implements Runnable {
   final BasePopupView this$0;

   BasePopupView$1(BasePopupView var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      BasePopupView.access$000(this.this$0);
      KeyboardUtils.registerSoftInputChangedListener(this.this$0.getHostWindow(), this.this$0, new BasePopupView$1$1(this));
      this.this$0.init();
   }
}
