package com.scwang.smart.refresh.layout.listener;

import android.view.View;

public interface ScrollBoundaryDecider {
   boolean canLoadMore(View var1);

   boolean canRefresh(View var1);
}
