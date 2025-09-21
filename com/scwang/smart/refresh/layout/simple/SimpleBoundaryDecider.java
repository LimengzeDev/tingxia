package com.scwang.smart.refresh.layout.simple;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;
import com.scwang.smart.refresh.layout.util.SmartUtil;

public class SimpleBoundaryDecider implements ScrollBoundaryDecider {
   public ScrollBoundaryDecider boundary;
   public PointF mActionEvent;
   public boolean mEnableLoadMoreWhenContentNotFull = true;

   @Override
   public boolean canLoadMore(View var1) {
      ScrollBoundaryDecider var2 = this.boundary;
      return var2 != null ? var2.canLoadMore(var1) : SmartUtil.canLoadMore(var1, this.mActionEvent, this.mEnableLoadMoreWhenContentNotFull);
   }

   @Override
   public boolean canRefresh(View var1) {
      ScrollBoundaryDecider var2 = this.boundary;
      return var2 != null ? var2.canRefresh(var1) : SmartUtil.canRefresh(var1, this.mActionEvent);
   }
}
