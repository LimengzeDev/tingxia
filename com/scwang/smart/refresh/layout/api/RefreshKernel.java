package com.scwang.smart.refresh.layout.api;

import android.animation.ValueAnimator;
import com.scwang.smart.refresh.layout.constant.RefreshState;

public interface RefreshKernel {
   ValueAnimator animSpinner(int var1);

   RefreshKernel finishTwoLevel();

   RefreshContent getRefreshContent();

   RefreshLayout getRefreshLayout();

   RefreshKernel moveSpinner(int var1, boolean var2);

   RefreshKernel requestDefaultTranslationContentFor(RefreshComponent var1, boolean var2);

   RefreshKernel requestDrawBackgroundFor(RefreshComponent var1, int var2);

   RefreshKernel requestFloorBottomPullUpToCloseRate(float var1);

   RefreshKernel requestFloorDuration(int var1);

   RefreshKernel requestNeedTouchEventFor(RefreshComponent var1, boolean var2);

   RefreshKernel requestRemeasureHeightFor(RefreshComponent var1);

   RefreshKernel setState(RefreshState var1);

   RefreshKernel startTwoLevel(boolean var1);
}
