package com.lxj.xpopup.core;

import android.view.View;
import com.lxj.xpopup.util.KeyboardUtils;

class BasePopupView$ShowSoftInputTask implements Runnable {
   View focusView;

   public BasePopupView$ShowSoftInputTask(View var1) {
      this.focusView = var1;
   }

   @Override
   public void run() {
      View var1 = this.focusView;
      if (var1 != null) {
         KeyboardUtils.showSoftInput(var1);
      }
   }
}
