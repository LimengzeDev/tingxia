package com.lxj.xpopup.core;

import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnKeyListener;

class BasePopupView$BackPressListener implements OnKeyListener {
   final BasePopupView this$0;

   BasePopupView$BackPressListener(BasePopupView var1) {
      this.this$0 = var1;
   }

   public boolean onKey(View var1, int var2, KeyEvent var3) {
      return this.this$0.processKeyEvent(var2, var3);
   }
}
