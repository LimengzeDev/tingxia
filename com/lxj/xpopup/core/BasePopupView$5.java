package com.lxj.xpopup.core;

import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnUnhandledKeyEventListener;

class BasePopupView$5 implements OnUnhandledKeyEventListener {
   final BasePopupView this$0;

   BasePopupView$5(BasePopupView var1) {
      this.this$0 = var1;
   }

   public boolean onUnhandledKeyEvent(View var1, KeyEvent var2) {
      return this.this$0.processKeyEvent(var2.getKeyCode(), var2);
   }
}
