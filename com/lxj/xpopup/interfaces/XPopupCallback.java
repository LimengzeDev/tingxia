package com.lxj.xpopup.interfaces;

import com.lxj.xpopup.core.BasePopupView;

public interface XPopupCallback {
   void beforeDismiss(BasePopupView var1);

   void beforeShow(BasePopupView var1);

   boolean onBackPressed(BasePopupView var1);

   void onCreated(BasePopupView var1);

   void onDismiss(BasePopupView var1);

   void onDrag(BasePopupView var1, int var2, float var3, boolean var4);

   void onKeyBoardStateChanged(BasePopupView var1, int var2);

   void onShow(BasePopupView var1);
}
