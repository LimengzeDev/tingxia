package com.scwang.smart.refresh.layout.api;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.MotionEvent;
import android.view.View;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;

public interface RefreshContent {
   boolean canLoadMore();

   boolean canRefresh();

   View getScrollableView();

   View getView();

   void moveSpinner(int var1, int var2, int var3);

   void onActionDown(MotionEvent var1);

   AnimatorUpdateListener scrollContentWhenFinished(int var1);

   void setEnableLoadMoreWhenContentNotFull(boolean var1);

   void setScrollBoundaryDecider(ScrollBoundaryDecider var1);

   void setUpComponent(RefreshKernel var1, View var2, View var3);
}
