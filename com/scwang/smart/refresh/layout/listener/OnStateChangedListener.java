package com.scwang.smart.refresh.layout.listener;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;

public interface OnStateChangedListener {
   void onStateChanged(RefreshLayout var1, RefreshState var2, RefreshState var3);
}
