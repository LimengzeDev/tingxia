package com.lxj.xpopup.core;

import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.util.KeyboardUtils;
import com.lxj.xpopup.util.XPopupUtils;

class BasePopupView$1$1 implements KeyboardUtils.OnSoftInputChangedListener {
   final BasePopupView$1 this$1;

   BasePopupView$1$1(BasePopupView$1 var1) {
      this.this$1 = var1;
   }

   @Override
   public void onSoftInputChanged(int var1) {
      this.this$1.this$0.onKeyboardHeightChange(var1);
      if (this.this$1.this$0.popupInfo != null && this.this$1.this$0.popupInfo.xPopupCallback != null) {
         this.this$1.this$0.popupInfo.xPopupCallback.onKeyBoardStateChanged(this.this$1.this$0, var1);
      }

      if (var1 == 0) {
         XPopupUtils.moveDown(this.this$1.this$0);
         BasePopupView.access$102(this.this$1.this$0, false);
      } else {
         if (BasePopupView.access$100(this.this$1.this$0)) {
            return;
         }

         if (this.this$1.this$0 instanceof FullScreenPopupView && this.this$1.this$0.popupStatus == PopupStatus.Showing) {
            return;
         }

         if (this.this$1.this$0 instanceof PartShadowPopupView && this.this$1.this$0.popupStatus == PopupStatus.Showing) {
            return;
         }

         XPopupUtils.moveUpToKeyboard(var1, this.this$1.this$0);
         BasePopupView.access$102(this.this$1.this$0, true);
      }
   }
}
