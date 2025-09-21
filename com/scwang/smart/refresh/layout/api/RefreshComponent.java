package com.scwang.smart.refresh.layout.api;

import android.view.View;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.listener.OnStateChangedListener;

public interface RefreshComponent extends OnStateChangedListener {
   SpinnerStyle getSpinnerStyle();

   View getView();

   boolean isSupportHorizontalDrag();

   int onFinish(RefreshLayout var1, boolean var2);

   void onHorizontalDrag(float var1, int var2, int var3);

   void onInitialized(RefreshKernel var1, int var2, int var3);

   void onMoving(boolean var1, float var2, int var3, int var4, int var5);

   void onReleased(RefreshLayout var1, int var2, int var3);

   void onStartAnimator(RefreshLayout var1, int var2, int var3);

   void setPrimaryColors(int... var1);
}
